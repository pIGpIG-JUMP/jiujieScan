package devliving.online.securedpreferencestore;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes.dex */
public class SecuredPreferenceStore implements SharedPreferences {
    private static final String DEFAULT_PREF_FILE_NAME = "SPS_file";
    private static final int[] VERSIONS_WITH_BREAKING_CHANGES = {10};
    static final String VERSION_KEY = "VERSION";
    private static SecuredPreferenceStore mInstance;
    private static RecoveryHandler mRecoveryHandler;
    private final String[] RESERVED_KEYS;
    private EncryptionManager mEncryptionManager;
    private SharedPreferences mPrefs;

    public interface KeyStoreRecoveryNotifier {
        boolean onRecoveryRequired(Exception exc, KeyStore keyStore, List<String> list);
    }

    private SecuredPreferenceStore(Context appContext, String storeName, String keyPrefix, byte[] bitShiftingKey) throws Exception {
        Logger.m44d("Creating store instance");
        String fileName = storeName != null ? storeName : DEFAULT_PREF_FILE_NAME;
        SharedPreferences sharedPreferences = appContext.getSharedPreferences(fileName, 0);
        this.mPrefs = sharedPreferences;
        int mRunningVersion = sharedPreferences.getInt(VERSION_KEY, 9);
        if (mRunningVersion < 14) {
            new MigrationHelper(appContext, storeName, keyPrefix, bitShiftingKey).migrate(mRunningVersion, 14);
        }
        EncryptionManager encryptionManager = new EncryptionManager(appContext, this.mPrefs, keyPrefix, bitShiftingKey, new KeyStoreRecoveryNotifier() { // from class: devliving.online.securedpreferencestore.SecuredPreferenceStore.1
            @Override // devliving.online.securedpreferencestore.SecuredPreferenceStore.KeyStoreRecoveryNotifier
            public boolean onRecoveryRequired(Exception e, KeyStore keyStore, List<String> keyAliases) {
                if (SecuredPreferenceStore.mRecoveryHandler != null) {
                    return SecuredPreferenceStore.mRecoveryHandler.recover(e, keyStore, keyAliases, SecuredPreferenceStore.this.mPrefs);
                }
                throw new RuntimeException(e);
            }
        });
        this.mEncryptionManager = encryptionManager;
        this.RESERVED_KEYS = new String[]{VERSION_KEY, "OverridingAlias", encryptionManager.IS_COMPAT_MODE_KEY_ALIAS, this.mEncryptionManager.MAC_KEY_ALIAS, this.mEncryptionManager.AES_KEY_ALIAS};
    }

    public static void setRecoveryHandler(RecoveryHandler recoveryHandler) {
        mRecoveryHandler = recoveryHandler;
    }

    public static synchronized SecuredPreferenceStore getSharedInstance() {
        SecuredPreferenceStore securedPreferenceStore;
        securedPreferenceStore = mInstance;
        if (securedPreferenceStore == null) {
            throw new IllegalStateException("Must call init() before using the store");
        }
        return securedPreferenceStore;
    }

    public static void init(Context appContext, String storeName, String keyPrefix, byte[] bitShiftingKey, RecoveryHandler recoveryHandler) throws NoSuchPaddingException, NoSuchAlgorithmException, MigrationFailedException, IOException, InvalidKeyException, CertificateException, KeyStoreException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        if (mInstance != null) {
            Logger.m51w("init called when there already is a non-null instance of the class");
        } else {
            setRecoveryHandler(recoveryHandler);
            mInstance = new SecuredPreferenceStore(appContext, storeName, keyPrefix, bitShiftingKey);
        }
    }

    public static void init(Context appContext, RecoveryHandler recoveryHandler) throws NoSuchPaddingException, NoSuchAlgorithmException, MigrationFailedException, IOException, InvalidKeyException, CertificateException, KeyStoreException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        init(appContext, DEFAULT_PREF_FILE_NAME, null, null, recoveryHandler);
    }

    public EncryptionManager getEncryptionManager() {
        return this.mEncryptionManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isReservedKey(String key) {
        return Arrays.asList(this.RESERVED_KEYS).contains(key);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isReservedHashedKey(String hashedKey) {
        for (String key : this.RESERVED_KEYS) {
            try {
                if (hashedKey.equals(EncryptionManager.getHashed(key))) {
                    return true;
                }
            } catch (UnsupportedEncodingException e) {
                Logger.m46e(e);
            } catch (NoSuchAlgorithmException e2) {
                Logger.m46e(e2);
            }
        }
        return false;
    }

    @Override // android.content.SharedPreferences
    public Map<String, Object> getAll() {
        Map<String, ?> all = this.mPrefs.getAll();
        Map<String, Object> dAll = new HashMap<>(all.size());
        if (all.size() > 0) {
            for (String key : all.keySet()) {
                if (!key.equals(VERSION_KEY) && !isReservedHashedKey(key)) {
                    try {
                        Object value = all.get(key);
                        dAll.put(key, this.mEncryptionManager.decrypt((String) value));
                    } catch (Exception e) {
                        Logger.m46e(e);
                    }
                }
            }
        }
        return dAll;
    }

    @Override // android.content.SharedPreferences
    public String getString(String key, String defValue) {
        if (!isReservedKey(key)) {
            try {
                String hashedKey = EncryptionManager.getHashed(key);
                String value = this.mPrefs.getString(hashedKey, null);
                if (value != null) {
                    return this.mEncryptionManager.decrypt(value);
                }
            } catch (Exception e) {
                Logger.m46e(e);
            }
        }
        return defValue;
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String key, Set<String> defValues) {
        if (!isReservedKey(key)) {
            try {
                String hashedKey = EncryptionManager.getHashed(key);
                Set<String> eSet = this.mPrefs.getStringSet(hashedKey, null);
                if (eSet != null) {
                    Set<String> dSet = new HashSet<>(eSet.size());
                    for (String val : eSet) {
                        dSet.add(this.mEncryptionManager.decrypt(val));
                    }
                    return dSet;
                }
            } catch (Exception e) {
                Logger.m46e(e);
            }
        }
        return defValues;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String key, int defValue) {
        String value = getString(key, null);
        if (value != null) {
            return Integer.parseInt(value);
        }
        return defValue;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String key, long defValue) {
        String value = getString(key, null);
        if (value != null) {
            return Long.parseLong(value);
        }
        return defValue;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String key, float defValue) {
        String value = getString(key, null);
        if (value != null) {
            return Float.parseFloat(value);
        }
        return defValue;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String key, boolean defValue) {
        String value = getString(key, null);
        if (value != null) {
            return Boolean.parseBoolean(value);
        }
        return defValue;
    }

    public byte[] getBytes(String key) {
        String val = getString(key, null);
        if (val == null) {
            return null;
        }
        return EncryptionManager.base64Decode(val);
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String key) {
        try {
            String hashedKey = EncryptionManager.getHashed(key);
            return this.mPrefs.contains(hashedKey);
        } catch (Exception e) {
            Logger.m46e(e);
            return false;
        }
    }

    @Override // android.content.SharedPreferences
    public Editor edit() {
        return new Editor();
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        SharedPreferences sharedPreferences = this.mPrefs;
        if (sharedPreferences != null) {
            sharedPreferences.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        }
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        SharedPreferences sharedPreferences = this.mPrefs;
        if (sharedPreferences != null) {
            sharedPreferences.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        }
    }

    public class Editor implements SharedPreferences.Editor {
        SharedPreferences.Editor mEditor;

        public Editor() {
            this.mEditor = SecuredPreferenceStore.this.mPrefs.edit();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String key, String value) {
            if (SecuredPreferenceStore.this.isReservedKey(key)) {
                Logger.m47e("Trying to store value for a reserved key, value: " + value);
                return this;
            }
            try {
                String hashedKey = EncryptionManager.getHashed(key);
                String evalue = SecuredPreferenceStore.this.mEncryptionManager.encrypt(value);
                this.mEditor.putString(hashedKey, evalue);
            } catch (Exception e) {
                Logger.m46e(e);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String key, Set<String> values) {
            if (SecuredPreferenceStore.this.isReservedKey(key)) {
                Logger.m47e("Trying to store value for a reserved key, value: " + values);
                return this;
            }
            try {
                String hashedKey = EncryptionManager.getHashed(key);
                Set<String> eSet = new HashSet<>(values.size());
                for (String val : values) {
                    eSet.add(SecuredPreferenceStore.this.mEncryptionManager.encrypt(val));
                }
                this.mEditor.putStringSet(hashedKey, eSet);
            } catch (Exception e) {
                Logger.m46e(e);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String key, int value) {
            String val = Integer.toString(value);
            return putString(key, val);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String key, long value) {
            String val = Long.toString(value);
            return putString(key, val);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String key, float value) {
            String val = Float.toString(value);
            return putString(key, val);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String key, boolean value) {
            String val = Boolean.toString(value);
            return putString(key, val);
        }

        public SharedPreferences.Editor putBytes(String key, byte[] bytes) {
            if (bytes != null) {
                String val = EncryptionManager.base64Encode(bytes);
                return putString(key, val);
            }
            return remove(key);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String key) {
            if (SecuredPreferenceStore.this.isReservedKey(key)) {
                Logger.m47e("Trying to remove value for a reserved key");
                return this;
            }
            try {
                String hashedKey = EncryptionManager.getHashed(key);
                this.mEditor.remove(hashedKey);
            } catch (Exception e) {
                Logger.m46e(e);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            for (String key : SecuredPreferenceStore.this.mPrefs.getAll().keySet()) {
                if (!key.equals(SecuredPreferenceStore.VERSION_KEY) && !SecuredPreferenceStore.this.isReservedHashedKey(key)) {
                    this.mEditor.remove(key);
                }
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return this.mEditor.commit();
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            this.mEditor.apply();
        }
    }

    private class MigrationHelper {
        byte[] bitShiftKey;
        String keyPrefix;
        Context mContext;
        String storeName;

        public MigrationHelper(Context context, String storeName, String keyPrefix, byte[] bitShiftKey) {
            this.storeName = storeName;
            this.keyPrefix = keyPrefix;
            this.bitShiftKey = bitShiftKey;
            this.mContext = context;
        }

        void migrateToV10() throws Exception {
            NoSuchPaddingException e;
            IllegalBlockSizeException e2;
            BadPaddingException e3;
            CertificateException e4;
            UnrecoverableEntryException e5;
            NoSuchProviderException e6;
            NoSuchAlgorithmException e7;
            KeyStoreException e8;
            InvalidKeyException e9;
            InvalidAlgorithmParameterException e10;
            IOException e11;
            UnsupportedEncodingException e12;
            EncryptionManager.InvalidMacException e13;
            SharedPreferences prefToRead;
            String str;
            if (this.storeName == null && this.keyPrefix == null && this.bitShiftKey == null) {
                return;
            }
            boolean prefixChanged = false;
            SharedPreferences prefToRead2 = this.mContext.getSharedPreferences(SecuredPreferenceStore.DEFAULT_PREF_FILE_NAME, 0);
            SharedPreferences prefToWrite = prefToRead2;
            boolean filenameChanged = false;
            String str2 = this.storeName;
            if (str2 != null && !str2.equals(SecuredPreferenceStore.DEFAULT_PREF_FILE_NAME)) {
                prefToWrite = this.mContext.getSharedPreferences(this.storeName, 0);
                filenameChanged = true;
            }
            try {
                String storedPrefix = prefToWrite.getString(EncryptionManager.getHashed("OverridingAlias"), null);
                if (storedPrefix == null && (str = this.keyPrefix) != null && !str.equals("sps")) {
                    prefixChanged = true;
                }
                if ((filenameChanged || prefixChanged) && prefToRead2.getAll().size() > 0) {
                    try {
                        EncryptionManager readCrypto = new EncryptionManager(this.mContext, prefToRead2, null);
                        EncryptionManager writeCrypto = new EncryptionManager(this.mContext, prefToWrite, this.keyPrefix, this.bitShiftKey, null);
                        Map<String, ?> allData = prefToRead2.getAll();
                        SharedPreferences.Editor editor = prefToWrite.edit();
                        for (Map.Entry<String, ?> entry : allData.entrySet()) {
                            String hashedKey = entry.getKey();
                            storedPrefix = storedPrefix;
                            try {
                                if (!hashedKey.equals(EncryptionManager.getHashed(readCrypto.AES_KEY_ALIAS)) && !hashedKey.equals(EncryptionManager.getHashed(readCrypto.IS_COMPAT_MODE_KEY_ALIAS)) && !hashedKey.equals(EncryptionManager.getHashed(readCrypto.MAC_KEY_ALIAS)) && entry.getValue() != null) {
                                    if (entry.getValue() instanceof Set) {
                                        Set<String> eValues = (Set) entry.getValue();
                                        Set<String> eValues2 = new HashSet<>();
                                        for (String value : eValues) {
                                            Set<String> values = eValues;
                                            String dValue = readCrypto.decrypt(value);
                                            SharedPreferences prefToRead3 = prefToRead2;
                                            try {
                                                Set<String> eValues3 = eValues2;
                                                eValues3.add(writeCrypto.encrypt(dValue));
                                                eValues2 = eValues3;
                                                eValues = values;
                                                prefToRead2 = prefToRead3;
                                            } catch (EncryptionManager.InvalidMacException e14) {
                                                e13 = e14;
                                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e13);
                                            } catch (UnsupportedEncodingException e15) {
                                                e12 = e15;
                                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e12);
                                            } catch (IOException e16) {
                                                e11 = e16;
                                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e11);
                                            } catch (InvalidAlgorithmParameterException e17) {
                                                e10 = e17;
                                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e10);
                                            } catch (InvalidKeyException e18) {
                                                e9 = e18;
                                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e9);
                                            } catch (KeyStoreException e19) {
                                                e8 = e19;
                                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e8);
                                            } catch (NoSuchAlgorithmException e20) {
                                                e7 = e20;
                                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e7);
                                            } catch (NoSuchProviderException e21) {
                                                e6 = e21;
                                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e6);
                                            } catch (UnrecoverableEntryException e22) {
                                                e5 = e22;
                                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e5);
                                            } catch (CertificateException e23) {
                                                e4 = e23;
                                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e4);
                                            } catch (BadPaddingException e24) {
                                                e3 = e24;
                                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e3);
                                            } catch (IllegalBlockSizeException e25) {
                                                e2 = e25;
                                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e2);
                                            } catch (NoSuchPaddingException e26) {
                                                e = e26;
                                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e);
                                            }
                                        }
                                        prefToRead = prefToRead2;
                                        Set<String> values2 = eValues2;
                                        editor.putStringSet(hashedKey, values2);
                                    } else {
                                        prefToRead = prefToRead2;
                                        if (entry.getValue() instanceof String) {
                                            String dValue2 = readCrypto.decrypt((String) entry.getValue());
                                            editor.putString(hashedKey, writeCrypto.encrypt(dValue2));
                                        } else {
                                            Logger.m47e("Found a value that is not String or Set, key: " + hashedKey + ", value: " + entry.getValue());
                                        }
                                    }
                                    prefToRead2 = prefToRead;
                                }
                            } catch (EncryptionManager.InvalidMacException e27) {
                                e13 = e27;
                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e13);
                            } catch (UnsupportedEncodingException e28) {
                                e12 = e28;
                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e12);
                            } catch (IOException e29) {
                                e11 = e29;
                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e11);
                            } catch (InvalidAlgorithmParameterException e30) {
                                e10 = e30;
                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e10);
                            } catch (InvalidKeyException e31) {
                                e9 = e31;
                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e9);
                            } catch (KeyStoreException e32) {
                                e8 = e32;
                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e8);
                            } catch (NoSuchAlgorithmException e33) {
                                e7 = e33;
                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e7);
                            } catch (NoSuchProviderException e34) {
                                e6 = e34;
                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e6);
                            } catch (UnrecoverableEntryException e35) {
                                e5 = e35;
                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e5);
                            } catch (CertificateException e36) {
                                e4 = e36;
                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e4);
                            } catch (BadPaddingException e37) {
                                e3 = e37;
                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e3);
                            } catch (IllegalBlockSizeException e38) {
                                e2 = e38;
                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e2);
                            } catch (NoSuchPaddingException e39) {
                                e = e39;
                                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Encryption/Hashing Error", e);
                            }
                        }
                        if (editor.commit()) {
                            editor.putInt(SecuredPreferenceStore.VERSION_KEY, 10).apply();
                            cleanupPref(SecuredPreferenceStore.DEFAULT_PREF_FILE_NAME);
                        }
                    } catch (EncryptionManager.InvalidMacException e40) {
                        e13 = e40;
                    } catch (UnsupportedEncodingException e41) {
                        e12 = e41;
                    } catch (IOException e42) {
                        e11 = e42;
                    } catch (InvalidAlgorithmParameterException e43) {
                        e10 = e43;
                    } catch (InvalidKeyException e44) {
                        e9 = e44;
                    } catch (KeyStoreException e45) {
                        e8 = e45;
                    } catch (NoSuchAlgorithmException e46) {
                        e7 = e46;
                    } catch (NoSuchProviderException e47) {
                        e6 = e47;
                    } catch (UnrecoverableEntryException e48) {
                        e5 = e48;
                    } catch (CertificateException e49) {
                        e4 = e49;
                    } catch (BadPaddingException e50) {
                        e3 = e50;
                    } catch (IllegalBlockSizeException e51) {
                        e2 = e51;
                    } catch (NoSuchPaddingException e52) {
                        e = e52;
                    }
                }
            } catch (UnsupportedEncodingException e53) {
                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Failed to hash a key", e53);
            } catch (NoSuchAlgorithmException e54) {
                throw SecuredPreferenceStore.this.new MigrationFailedException("Migration to Version: 0.7.0: Failed to hash a key", e54);
            }
        }

        void migrate(int fromVersion, int toVersion) throws Exception {
            if (fromVersion < toVersion) {
                for (int version : SecuredPreferenceStore.VERSIONS_WITH_BREAKING_CHANGES) {
                    if (fromVersion < version) {
                        migrate(version);
                        fromVersion = version;
                    }
                }
                SecuredPreferenceStore.this.mPrefs.edit().putInt(SecuredPreferenceStore.VERSION_KEY, toVersion).apply();
            }
        }

        void migrate(int toVersion) throws Exception {
            if (toVersion == 10) {
                Logger.m44d("Migrating to: " + toVersion);
                migrateToV10();
            }
        }

        void cleanupPref(String storeName) {
            SharedPreferences prefs = this.mContext.getSharedPreferences(storeName, 0);
            if (prefs.getAll().size() > 0) {
                prefs.edit().clear().commit();
            }
            if (Build.VERSION.SDK_INT >= 24) {
                this.mContext.deleteSharedPreferences(storeName);
                return;
            }
            try {
                new File(this.mContext.getCacheDir().getParent() + "/shared_prefs/" + storeName + ".xml").delete();
            } catch (Exception e) {
                Logger.m51w("Unable to remove store file completely");
            }
        }
    }

    public class MigrationFailedException extends Exception {
        public MigrationFailedException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}
