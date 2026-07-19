package jxl.biff.drawing;

import java.util.ArrayList;
import java.util.Iterator;
import jxl.biff.IntegerHelper;
import jxl.biff.StringHelper;
import jxl.common.Logger;

/* JADX INFO: loaded from: classes.dex */
class Opt extends EscherAtom {
    private static Logger logger = Logger.getLogger(Opt.class);
    private byte[] data;
    private int numProperties;
    private ArrayList properties;

    static final class Property {
        boolean blipId;
        boolean complex;

        /* JADX INFO: renamed from: id */
        int f283id;
        String stringValue;
        int value;

        public Property(int i, boolean bl, boolean co, int v) {
            this.f283id = i;
            this.blipId = bl;
            this.complex = co;
            this.value = v;
        }

        public Property(int i, boolean bl, boolean co, int v, String s) {
            this.f283id = i;
            this.blipId = bl;
            this.complex = co;
            this.value = v;
            this.stringValue = s;
        }
    }

    public Opt(EscherRecordData erd) {
        super(erd);
        this.numProperties = getInstance();
        readProperties();
    }

    private void readProperties() {
        this.properties = new ArrayList();
        int pos = 0;
        byte[] bytes = getBytes();
        for (int i = 0; i < this.numProperties; i++) {
            int val = IntegerHelper.getInt(bytes[pos], bytes[pos + 1]);
            int id = val & 16383;
            int value = IntegerHelper.getInt(bytes[pos + 2], bytes[pos + 3], bytes[pos + 4], bytes[pos + 5]);
            boolean z = false;
            boolean z2 = (val & 16384) != 0;
            if ((32768 & val) != 0) {
                z = true;
            }
            pos += 6;
            this.properties.add(new Property(id, z2, z, value));
        }
        for (Property p : this.properties) {
            if (p.complex) {
                p.stringValue = StringHelper.getUnicodeString(bytes, p.value / 2, pos);
                pos += p.value;
            }
        }
    }

    public Opt() {
        super(EscherRecordType.OPT);
        this.properties = new ArrayList();
        setVersion(3);
    }

    @Override // jxl.biff.drawing.EscherAtom, jxl.biff.drawing.EscherRecord
    byte[] getData() {
        int size = this.properties.size();
        this.numProperties = size;
        setInstance(size);
        this.data = new byte[this.numProperties * 6];
        int pos = 0;
        for (Property p : this.properties) {
            int val = p.f283id & 16383;
            if (p.blipId) {
                val |= 16384;
            }
            if (p.complex) {
                val |= 32768;
            }
            IntegerHelper.getTwoBytes(val, this.data, pos);
            IntegerHelper.getFourBytes(p.value, this.data, pos + 2);
            pos += 6;
        }
        for (Property p2 : this.properties) {
            if (p2.complex && p2.stringValue != null) {
                byte[] newData = new byte[this.data.length + (p2.stringValue.length() * 2)];
                byte[] bArr = this.data;
                System.arraycopy(bArr, 0, newData, 0, bArr.length);
                StringHelper.getUnicodeBytes(p2.stringValue, newData, this.data.length);
                this.data = newData;
            }
        }
        return setHeaderData(this.data);
    }

    void addProperty(int id, boolean blip, boolean complex, int val) {
        Property p = new Property(id, blip, complex, val);
        this.properties.add(p);
    }

    void addProperty(int id, boolean blip, boolean complex, int val, String s) {
        Property p = new Property(id, blip, complex, val, s);
        this.properties.add(p);
    }

    Property getProperty(int id) {
        boolean found = false;
        Property p = null;
        Iterator i = this.properties.iterator();
        while (i.hasNext() && !found) {
            p = (Property) i.next();
            if (p.f283id == id) {
                found = true;
            }
        }
        if (found) {
            return p;
        }
        return null;
    }
}
