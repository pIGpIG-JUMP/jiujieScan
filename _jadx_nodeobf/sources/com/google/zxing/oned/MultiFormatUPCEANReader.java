package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class MultiFormatUPCEANReader extends OneDReader {
    private static final UPCEANReader[] EMPTY_READER_ARRAY = new UPCEANReader[0];
    private final UPCEANReader[] readers;

    public MultiFormatUPCEANReader(Map<DecodeHintType, ?> hints) {
        Collection<BarcodeFormat> possibleFormats = hints == null ? null : (Collection) hints.get(DecodeHintType.POSSIBLE_FORMATS);
        Collection<UPCEANReader> readers = new ArrayList<>();
        if (possibleFormats != null) {
            if (possibleFormats.contains(BarcodeFormat.EAN_13)) {
                readers.add(new EAN13Reader());
            } else if (possibleFormats.contains(BarcodeFormat.UPC_A)) {
                readers.add(new UPCAReader());
            }
            if (possibleFormats.contains(BarcodeFormat.EAN_8)) {
                readers.add(new EAN8Reader());
            }
            if (possibleFormats.contains(BarcodeFormat.UPC_E)) {
                readers.add(new UPCEReader());
            }
        }
        if (readers.isEmpty()) {
            readers.add(new EAN13Reader());
            readers.add(new EAN8Reader());
            readers.add(new UPCEReader());
        }
        this.readers = (UPCEANReader[]) readers.toArray(EMPTY_READER_ARRAY);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:17:0x003a A[Catch: ReaderException -> 0x007c, TRY_ENTER, TRY_LEAVE, TryCatch #2 {ReaderException -> 0x007c, blocks: (B:5:0x0015, B:27:0x0055, B:17:0x003a), top: B:44:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    @Override // com.google.zxing.oned.OneDReader
    public Result decodeRow(int rowNumber, BitArray row, Map<DecodeHintType, ?> hints) throws NotFoundException {
        int i;
        Collection<BarcodeFormat> possibleFormats;
        int i2;
        int[] startGuardPattern = UPCEANReader.findStartGuardPattern(row);
        UPCEANReader[] uPCEANReaderArr = this.readers;
        int length = uPCEANReaderArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i4 < length) {
            UPCEANReader reader = uPCEANReaderArr[i4];
            try {
                Result result = reader.decodeRow(rowNumber, row, startGuardPattern, hints);
                if (result.getBarcodeFormat() == BarcodeFormat.EAN_13) {
                    try {
                        if (result.getText().charAt(i3) == '0') {
                            i = 1;
                        } else {
                            i = i3;
                        }
                        if (hints == 0) {
                            possibleFormats = null;
                        } else {
                            possibleFormats = (Collection) hints.get(DecodeHintType.POSSIBLE_FORMATS);
                        }
                        if (possibleFormats != null || possibleFormats.contains(BarcodeFormat.UPC_A)) {
                            i2 = 1;
                        } else {
                            i2 = i3;
                        }
                        if (i == 0 && i2 != 0) {
                            try {
                                Result resultUPCA = new Result(result.getText().substring(1), result.getRawBytes(), result.getResultPoints(), BarcodeFormat.UPC_A);
                                resultUPCA.putAllMetadata(result.getResultMetadata());
                                return resultUPCA;
                            } catch (ReaderException e) {
                            }
                        } else {
                            return result;
                        }
                    } catch (ReaderException e2) {
                    }
                } else {
                    i = i3;
                    if (hints == 0) {
                        possibleFormats = null;
                    } else {
                        possibleFormats = (Collection) hints.get(DecodeHintType.POSSIBLE_FORMATS);
                    }
                    if (possibleFormats != null) {
                        i2 = 1;
                    } else {
                        i2 = 1;
                    }
                    if (i == 0) {
                    }
                    return result;
                }
            } catch (ReaderException e3) {
            }
            i4++;
            startGuardPattern = startGuardPattern;
            i3 = 0;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.oned.OneDReader, com.google.zxing.Reader
    public void reset() {
        for (Reader reader : this.readers) {
            reader.reset();
        }
    }
}
