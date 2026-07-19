package devliving.online.securedpreferencestore;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.security.KeyPairGeneratorSpec;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.jiujie.scamqode.aesrsautil.ConfigureEncryptAndDecrypt;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes.dex */
public class EncryptionManager {
    private static final String AES_KEY_ALIAS_NAME = "aes_key";
    private static final String BLOCK_MODE_CBC = "CBC";
    private static final String BLOCK_MODE_ECB = "ECB";
    private static final String BLOCK_MODE_GCM = "GCM";
    private static final String DEFAULT_CHARSET = "UTF-8";
    protected static final String DEFAULT_KEY_ALIAS_PREFIX = "sps";
    private static final String ENCRYPTION_PADDING_NONE = "NoPadding";
    private static final String ENCRYPTION_PADDING_PKCS7 = "PKCS7Padding";
    private static final String ENCRYPTION_PADDING_RSA_PKCS1 = "PKCS1Padding";
    private static final String IS_COMPAT_MODE_KEY_ALIAS_NAME = "data_in_compat";
    private static final String KEY_ALGORITHM_AES = "AES";
    private static final String KEY_ALGORITHM_RSA = "RSA";
    private static final String MAC_ALGORITHM_HMAC_SHA256 = "HmacSHA256";
    private static final String MAC_KEY_ALIAS_NAME = "mac_key";
    protected static final String OVERRIDING_KEY_ALIAS_PREFIX_NAME = "OverridingAlias";
    private static final String RSA_KEY_ALIAS_NAME = "rsa_key";
    private final int AES_BIT_LENGTH;
    private final String AES_CIPHER;
    private final String AES_CIPHER_COMPAT;
    protected final String AES_KEY_ALIAS;
    private final String BOUNCY_CASTLE_PROVIDER;
    private final int COMPAT_IV_LENGTH;
    private final String DELIMITER;
    private final int GCM_TAG_LENGTH;
    protected final String IS_COMPAT_MODE_KEY_ALIAS;
    private final int IV_LENGTH;
    private final String KEYSTORE_PROVIDER;
    private final int MAC_BIT_LENGTH;
    private final String MAC_CIPHER;
    protected final String MAC_KEY_ALIAS;
    private final int RSA_BIT_LENGTH;
    private final String RSA_CIPHER;
    private final String RSA_KEY_ALIAS;
    private final byte[] SHIFTING_KEY;
    private final String SSL_PROVIDER;
    private SecretKey aesKey;
    private boolean isCompatMode;
    private Context mContext;
    private String mKeyAliasPrefix;
    SharedPreferences mPrefs;
    SecuredPreferenceStore.KeyStoreRecoveryNotifier mRecoveryHandler;
    private KeyStore mStore;
    private SecretKey macKey;
    private RSAPrivateKey privateKey;
    private RSAPublicKey publicKey;

    public EncryptionManager(Context context, SharedPreferences prefStore, SecuredPreferenceStore.KeyStoreRecoveryNotifier recoveryNotifier) throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException, KeyStoreException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        this(context, prefStore, null, null, recoveryNotifier);
    }

    public EncryptionManager(Context context, SharedPreferences prefStore, String keyAliasPrefix, byte[] bitShiftingKey, SecuredPreferenceStore.KeyStoreRecoveryNotifier recoveryHandler) throws Exception {
        this.RSA_BIT_LENGTH = 2048;
        this.AES_BIT_LENGTH = 256;
        this.MAC_BIT_LENGTH = 256;
        this.GCM_TAG_LENGTH = 128;
        this.COMPAT_IV_LENGTH = 16;
        this.IV_LENGTH = 12;
        this.KEYSTORE_PROVIDER = "AndroidKeyStore";
        this.SSL_PROVIDER = "AndroidOpenSSL";
        this.BOUNCY_CASTLE_PROVIDER = "BC";
        this.DELIMITER = "]";
        this.RSA_CIPHER = ConfigureEncryptAndDecrypt.RSA_ALGORITHM;
        this.AES_CIPHER = "AES/GCM/NoPadding";
        this.AES_CIPHER_COMPAT = "AES/CBC/PKCS7Padding";
        this.MAC_CIPHER = MAC_ALGORITHM_HMAC_SHA256;
        this.isCompatMode = false;
        this.SHIFTING_KEY = bitShiftingKey;
        String keyAliasPrefix2 = prefStore.getString(getHashed(OVERRIDING_KEY_ALIAS_PREFIX_NAME), keyAliasPrefix);
        String str = keyAliasPrefix2 != null ? keyAliasPrefix2 : DEFAULT_KEY_ALIAS_PREFIX;
        this.mKeyAliasPrefix = str;
        String str2 = String.format("%s_%s", str, IS_COMPAT_MODE_KEY_ALIAS_NAME);
        this.IS_COMPAT_MODE_KEY_ALIAS = str2;
        this.RSA_KEY_ALIAS = String.format("%s_%s", this.mKeyAliasPrefix, RSA_KEY_ALIAS_NAME);
        this.AES_KEY_ALIAS = String.format("%s_%s", this.mKeyAliasPrefix, AES_KEY_ALIAS_NAME);
        this.MAC_KEY_ALIAS = String.format("%s_%s", this.mKeyAliasPrefix, MAC_KEY_ALIAS_NAME);
        String isCompatKey = getHashed(str2);
        this.isCompatMode = prefStore.getBoolean(isCompatKey, Build.VERSION.SDK_INT < 23);
        this.mRecoveryHandler = recoveryHandler;
        this.mContext = context;
        this.mPrefs = prefStore;
        loadKeyStore();
        boolean tryAgain = false;
        try {
            setup(context, prefStore, bitShiftingKey);
        } catch (Exception ex) {
            if (!isRecoverableError(ex)) {
                throw ex;
            }
            tryAgain = tryRecovery(ex);
        }
        if (tryAgain) {
            setup(context, prefStore, bitShiftingKey);
        }
    }

    <T extends Exception> boolean isRecoverableError(T error) {
        return (error instanceof KeyStoreException) || (error instanceof UnrecoverableEntryException) || (error instanceof InvalidKeyException) || (error instanceof IllegalStateException) || ((error instanceof IOException) && error.getCause() != null && (error.getCause() instanceof BadPaddingException));
    }

    void setup(Context context, SharedPreferences prefStore, byte[] seed) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException, UnrecoverableEntryException {
        boolean keyGenerated = generateKey(context, seed, prefStore);
        if (keyGenerated) {
            this.mPrefs.edit().putString(getHashed(OVERRIDING_KEY_ALIAS_PREFIX_NAME), this.mKeyAliasPrefix).commit();
        }
        loadKey(prefStore);
    }

    <T extends Exception> boolean tryRecovery(T e) {
        SecuredPreferenceStore.KeyStoreRecoveryNotifier keyStoreRecoveryNotifier = this.mRecoveryHandler;
        return keyStoreRecoveryNotifier != null && keyStoreRecoveryNotifier.onRecoveryRequired(e, this.mStore, keyAliases());
    }

    List<String> keyAliases() {
        return Arrays.asList(this.AES_KEY_ALIAS, this.RSA_KEY_ALIAS);
    }

    public EncryptedData tryEncrypt(byte[] bytes) throws Exception {
        EncryptedData result = null;
        boolean tryAgain = false;
        try {
            result = encrypt(bytes);
        } catch (Exception ex) {
            if (!isRecoverableError(ex)) {
                throw ex;
            }
            tryAgain = tryRecovery(ex);
        }
        if (tryAgain) {
            setup(this.mContext, this.mPrefs, null);
            EncryptedData result2 = encrypt(bytes);
            return result2;
        }
        return result;
    }

    public void tryEncrypt(BufferedInputStream fileIn, BufferedOutputStream fileOut) throws Exception {
        boolean tryAgain = false;
        try {
            encrypt(fileIn, fileOut);
        } catch (Exception ex) {
            if (!isRecoverableError(ex)) {
                throw ex;
            }
            tryAgain = tryRecovery(ex);
        }
        if (tryAgain) {
            setup(this.mContext, this.mPrefs, null);
            encrypt(fileIn, fileOut);
        }
    }

    public void tryDecrypt(BufferedInputStream fileIn, BufferedOutputStream fileOut) throws Exception {
        boolean tryAgain = false;
        try {
            decrypt(fileIn, fileOut);
        } catch (Exception ex) {
            if (!isRecoverableError(ex)) {
                throw ex;
            }
            tryAgain = tryRecovery(ex);
        }
        if (tryAgain) {
            setup(this.mContext, this.mPrefs, null);
            decrypt(fileIn, fileOut);
        }
    }

    public byte[] tryDecrypt(EncryptedData data) throws Exception {
        byte[] result = null;
        boolean tryAgain = false;
        try {
            result = decrypt(data);
        } catch (Exception ex) {
            if (!isRecoverableError(ex)) {
                throw ex;
            }
            tryAgain = tryRecovery(ex);
        }
        if (tryAgain) {
            setup(this.mContext, this.mPrefs, null);
            byte[] result2 = decrypt(data);
            return result2;
        }
        return result;
    }

    public EncryptedData encrypt(byte[] bytes) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, IOException, NoSuchProviderException, InvalidAlgorithmParameterException {
        if (bytes != null && bytes.length > 0) {
            byte[] IV = getIV();
            if (this.isCompatMode) {
                return encryptAESCompat(bytes, IV);
            }
            return encryptAES(bytes, IV);
        }
        return null;
    }

    public byte[] decrypt(EncryptedData data) throws BadPaddingException, InvalidMacException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        if (data != null && data.encryptedData != null) {
            if (this.isCompatMode) {
                return decryptAESCompat(data);
            }
            return decryptAES(data);
        }
        return null;
    }

    String encrypt(String text) throws Exception {
        if (text != null && text.length() > 0) {
            EncryptedData encrypted = tryEncrypt(text.getBytes("UTF-8"));
            return encodeEncryptedData(encrypted);
        }
        return null;
    }

    String decrypt(String text) throws Exception {
        if (text != null && text.length() > 0) {
            EncryptedData encryptedData = decodeEncryptedText(text);
            byte[] decrypted = tryDecrypt(encryptedData);
            return new String(decrypted, 0, decrypted.length, "UTF-8");
        }
        return null;
    }

    public void encrypt(BufferedInputStream fileIn, BufferedOutputStream fileOut) throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        byte[] IV = getIV();
        Cipher cipher = this.isCompatMode ? getCipherAESCompat(IV, true) : getCipherAES(IV, true);
        CipherOutputStream cipherOut = new CipherOutputStream(fileOut, cipher);
        fileOut.write(IV);
        byte[] buffer = new byte[4096];
        while (true) {
            int read = fileIn.read(buffer);
            if (read != -1) {
                cipherOut.write(buffer, 0, read);
            } else {
                cipherOut.flush();
                cipherOut.close();
                fileIn.close();
                return;
            }
        }
    }

    public void decrypt(BufferedInputStream fileIn, BufferedOutputStream fileOut) throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        int IVLength = this.isCompatMode ? 16 : 12;
        byte[] IV = new byte[IVLength];
        int read = fileIn.read(IV, 0, IVLength);
        if (read == -1 || read != IVLength) {
            throw new IllegalArgumentException("Unexpected encryption state");
        }
        Cipher cipher = this.isCompatMode ? getCipherAESCompat(IV, false) : getCipherAES(IV, false);
        CipherInputStream cipherIn = new CipherInputStream(fileIn, cipher);
        byte[] buffer = new byte[4096];
        while (true) {
            int read2 = cipherIn.read(buffer);
            if (read2 != -1) {
                fileOut.write(buffer, 0, read2);
            } else {
                fileOut.flush();
                fileOut.close();
                cipherIn.close();
                return;
            }
        }
    }

    public static String getHashed(String text) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] result = digest.digest(text.getBytes("UTF-8"));
        return toHex(result);
    }

    static String toHex(byte[] data) {
        StringBuilder sb = new StringBuilder();
        for (byte b : data) {
            sb.append(String.format("%02X", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    public static String base64Encode(byte[] data) {
        return Base64.encodeToString(data, 2);
    }

    public static byte[] base64Decode(String text) {
        return Base64.decode(text, 2);
    }

    String encodeEncryptedData(EncryptedData data) {
        if (data.mac != null) {
            return base64Encode(data.f265IV) + "]" + base64Encode(data.encryptedData) + "]" + base64Encode(data.mac);
        }
        return base64Encode(data.f265IV) + "]" + base64Encode(data.encryptedData);
    }

    EncryptedData decodeEncryptedText(String text) {
        EncryptedData result = new EncryptedData();
        String[] parts = text.split("]");
        result.f265IV = base64Decode(parts[0]);
        result.encryptedData = base64Decode(parts[1]);
        if (parts.length > 2) {
            result.mac = base64Decode(parts[2]);
        }
        return result;
    }

    void loadKeyStore() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        this.mStore = keyStore;
        keyStore.load(null);
    }

    byte[] getIV() throws UnsupportedEncodingException {
        byte[] iv;
        if (!this.isCompatMode) {
            iv = new byte[12];
        } else {
            iv = new byte[16];
        }
        SecureRandom rng = new SecureRandom();
        rng.nextBytes(iv);
        return iv;
    }

    Cipher getCipherAES(byte[] IV, boolean modeEncrypt) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(modeEncrypt ? 1 : 2, this.aesKey, new GCMParameterSpec(128, IV));
        return cipher;
    }

    EncryptedData encryptAES(byte[] bytes, byte[] IV) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
        Cipher cipher = getCipherAES(IV, true);
        EncryptedData result = new EncryptedData();
        result.f265IV = cipher.getIV();
        result.encryptedData = cipher.doFinal(bytes);
        return result;
    }

    byte[] decryptAES(EncryptedData encryptedData) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
        Cipher cipher = getCipherAES(encryptedData.f265IV, false);
        return cipher.doFinal(encryptedData.encryptedData);
    }

    Cipher getCipherAESCompat(byte[] IV, boolean modeEncrypt) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        Cipher c = Cipher.getInstance("AES/CBC/PKCS7Padding", "BC");
        c.init(modeEncrypt ? 1 : 2, this.aesKey, new IvParameterSpec(IV));
        return c;
    }

    EncryptedData encryptAESCompat(byte[] bytes, byte[] IV) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
        Cipher c = getCipherAESCompat(IV, true);
        EncryptedData result = new EncryptedData();
        result.f265IV = c.getIV();
        result.encryptedData = c.doFinal(bytes);
        result.mac = computeMac(result.getDataForMacComputation());
        return result;
    }

    byte[] decryptAESCompat(EncryptedData encryptedData) throws BadPaddingException, InvalidMacException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
        if (verifyMac(encryptedData.mac, encryptedData.getDataForMacComputation())) {
            Cipher c = getCipherAESCompat(encryptedData.f265IV, false);
            return c.doFinal(encryptedData.encryptedData);
        }
        throw new InvalidMacException();
    }

    void loadKey(SharedPreferences prefStore) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, KeyStoreException, NoSuchProviderException, UnrecoverableEntryException {
        if (!this.isCompatMode) {
            if (this.mStore.containsAlias(this.AES_KEY_ALIAS) && this.mStore.entryInstanceOf(this.AES_KEY_ALIAS, KeyStore.SecretKeyEntry.class)) {
                KeyStore.SecretKeyEntry entry = (KeyStore.SecretKeyEntry) this.mStore.getEntry(this.AES_KEY_ALIAS, null);
                this.aesKey = entry.getSecretKey();
                return;
            }
            return;
        }
        this.aesKey = getFallbackAESKey(prefStore);
        this.macKey = getMacKey(prefStore);
    }

    boolean generateKey(Context context, byte[] seed, SharedPreferences prefStore) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException, UnrecoverableEntryException {
        if (!this.isCompatMode) {
            boolean keyGenerated = generateAESKey(seed);
            return keyGenerated;
        }
        boolean keyGenerated2 = generateRSAKeys(context, seed);
        loadRSAKeys();
        boolean keyGenerated3 = generateFallbackAESKey(prefStore, seed) || keyGenerated2;
        boolean keyGenerated4 = generateMacKey(prefStore, seed) || keyGenerated3;
        return keyGenerated4;
    }

    boolean generateAESKey(byte[] seed) throws NoSuchAlgorithmException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        if (this.mStore.containsAlias(this.AES_KEY_ALIAS)) {
            return false;
        }
        KeyGenerator keyGen = KeyGenerator.getInstance(KEY_ALGORITHM_AES, "AndroidKeyStore");
        KeyGenParameterSpec spec = new KeyGenParameterSpec.Builder(this.AES_KEY_ALIAS, 3).setCertificateSubject(new X500Principal("CN = Secured Preference Store, O = Devliving Online")).setCertificateSerialNumber(BigInteger.ONE).setKeySize(256).setBlockModes(BLOCK_MODE_GCM).setEncryptionPaddings(ENCRYPTION_PADDING_NONE).setRandomizedEncryptionRequired(false).build();
        if (seed != null && seed.length > 0) {
            SecureRandom random = new SecureRandom(seed);
            keyGen.init(spec, random);
        } else {
            keyGen.init(spec);
        }
        keyGen.generateKey();
        return true;
    }

    boolean generateFallbackAESKey(SharedPreferences prefStore, byte[] seed) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, KeyStoreException, NoSuchProviderException, UnrecoverableEntryException {
        String key = getHashed(this.AES_KEY_ALIAS);
        if (!prefStore.contains(key)) {
            KeyGenerator keyGen = KeyGenerator.getInstance(KEY_ALGORITHM_AES);
            if (seed != null && seed.length > 0) {
                SecureRandom random = new SecureRandom(seed);
                keyGen.init(256, random);
            } else {
                keyGen.init(256);
            }
            SecretKey sKey = keyGen.generateKey();
            byte[] shiftedEncodedKey = xorWithKey(sKey.getEncoded(), this.SHIFTING_KEY);
            byte[] encryptedData = RSAEncrypt(shiftedEncodedKey);
            String AESKey = base64Encode(encryptedData);
            boolean result = prefStore.edit().putString(key, AESKey).commit();
            String isCompatKey = getHashed(this.IS_COMPAT_MODE_KEY_ALIAS);
            prefStore.edit().putBoolean(isCompatKey, true).apply();
            return result;
        }
        return false;
    }

    boolean generateMacKey(SharedPreferences prefStore, byte[] seed) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, KeyStoreException, NoSuchProviderException, UnrecoverableEntryException {
        SecureRandom rng;
        String key = getHashed(this.MAC_KEY_ALIAS);
        if (!prefStore.contains(key)) {
            byte[] randomBytes = new byte[32];
            if (seed != null && seed.length > 0) {
                rng = new SecureRandom(seed);
            } else {
                rng = new SecureRandom();
            }
            rng.nextBytes(randomBytes);
            byte[] encryptedKey = RSAEncrypt(randomBytes);
            String macKey = base64Encode(encryptedKey);
            return prefStore.edit().putString(key, macKey).commit();
        }
        return false;
    }

    private byte[] xorWithKey(byte[] a, byte[] key) {
        if (key == null || key.length == 0) {
            return a;
        }
        byte[] out = new byte[a.length];
        for (int i = 0; i < a.length; i++) {
            out[i] = (byte) (a[i] ^ key[i % key.length]);
        }
        return out;
    }

    SecretKey getFallbackAESKey(SharedPreferences prefStore) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, NoSuchProviderException {
        String key = getHashed(this.AES_KEY_ALIAS);
        String base64Value = prefStore.getString(key, null);
        if (base64Value == null) {
            return null;
        }
        byte[] encryptedData = base64Decode(base64Value);
        byte[] shiftedEncodedKey = RSADecrypt(encryptedData);
        byte[] keyData = xorWithKey(shiftedEncodedKey, this.SHIFTING_KEY);
        return new SecretKeySpec(keyData, KEY_ALGORITHM_AES);
    }

    SecretKey getMacKey(SharedPreferences prefStore) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, NoSuchProviderException {
        String key = getHashed(this.MAC_KEY_ALIAS);
        String base64 = prefStore.getString(key, null);
        if (base64 == null) {
            return null;
        }
        byte[] encryptedKey = base64Decode(base64);
        byte[] keyData = RSADecrypt(encryptedKey);
        return new SecretKeySpec(keyData, MAC_ALGORITHM_HMAC_SHA256);
    }

    void loadRSAKeys() throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        if (this.mStore.containsAlias(this.RSA_KEY_ALIAS) && this.mStore.entryInstanceOf(this.RSA_KEY_ALIAS, KeyStore.PrivateKeyEntry.class)) {
            KeyStore.PrivateKeyEntry entry = (KeyStore.PrivateKeyEntry) this.mStore.getEntry(this.RSA_KEY_ALIAS, null);
            this.publicKey = (RSAPublicKey) entry.getCertificate().getPublicKey();
            this.privateKey = (RSAPrivateKey) entry.getPrivateKey();
        }
    }

    boolean generateRSAKeys(Context context, byte[] seed) throws NoSuchAlgorithmException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPairGeneratorSpec spec;
        if (!this.mStore.containsAlias(this.RSA_KEY_ALIAS)) {
            KeyPairGenerator keyGen = KeyPairGenerator.getInstance(KEY_ALGORITHM_RSA, "AndroidKeyStore");
            Calendar start = Calendar.getInstance();
            start.add(11, -26);
            Calendar end = Calendar.getInstance();
            end.add(1, 100);
            if (Build.VERSION.SDK_INT >= 19) {
                spec = new KeyPairGeneratorSpec.Builder(context).setAlias(this.RSA_KEY_ALIAS).setKeySize(2048).setKeyType(KEY_ALGORITHM_RSA).setSerialNumber(BigInteger.ONE).setSubject(new X500Principal("CN = Secured Preference Store, O = Devliving Online")).setStartDate(start.getTime()).setEndDate(end.getTime()).build();
            } else {
                spec = new KeyPairGeneratorSpec.Builder(context).setAlias(this.RSA_KEY_ALIAS).setSerialNumber(BigInteger.ONE).setSubject(new X500Principal("CN = Secured Preference Store, O = Devliving Online")).setStartDate(start.getTime()).setEndDate(end.getTime()).build();
            }
            if (seed != null && seed.length > 0) {
                SecureRandom random = new SecureRandom(seed);
                keyGen.initialize(spec, random);
            } else {
                keyGen.initialize(spec);
            }
            keyGen.generateKeyPair();
            return true;
        }
        return false;
    }

    byte[] computeMac(byte[] data) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac HmacSha256 = Mac.getInstance(MAC_ALGORITHM_HMAC_SHA256);
        HmacSha256.init(this.macKey);
        return HmacSha256.doFinal(data);
    }

    boolean verifyMac(byte[] mac, byte[] data) throws NoSuchAlgorithmException, InvalidKeyException {
        if (mac == null || data == null) {
            return false;
        }
        byte[] actualMac = computeMac(data);
        if (actualMac.length != mac.length) {
            return false;
        }
        int result = 0;
        for (int i = 0; i < actualMac.length; i++) {
            result |= actualMac[i] ^ mac[i];
        }
        return result == 0;
    }

    byte[] RSAEncrypt(byte[] bytes) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, KeyStoreException, NoSuchProviderException, UnrecoverableEntryException {
        Cipher cipher = Cipher.getInstance(ConfigureEncryptAndDecrypt.RSA_ALGORITHM, "AndroidOpenSSL");
        cipher.init(1, this.publicKey);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        CipherOutputStream cipherOutputStream = new CipherOutputStream(outputStream, cipher);
        cipherOutputStream.write(bytes);
        cipherOutputStream.close();
        return outputStream.toByteArray();
    }

    byte[] RSADecrypt(byte[] bytes) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, NoSuchProviderException {
        Cipher cipher = Cipher.getInstance(ConfigureEncryptAndDecrypt.RSA_ALGORITHM, "AndroidOpenSSL");
        cipher.init(2, this.privateKey);
        CipherInputStream cipherInputStream = new CipherInputStream(new ByteArrayInputStream(bytes), cipher);
        ArrayList<Byte> values = new ArrayList<>();
        while (true) {
            int nextByte = cipherInputStream.read();
            if (nextByte == -1) {
                break;
            }
            values.add(Byte.valueOf((byte) nextByte));
        }
        byte[] dbytes = new byte[values.size()];
        for (int i = 0; i < dbytes.length; i++) {
            dbytes[i] = values.get(i).byteValue();
        }
        cipherInputStream.close();
        return dbytes;
    }

    public static class EncryptedData {

        /* JADX INFO: renamed from: IV */
        byte[] f265IV;
        byte[] encryptedData;
        byte[] mac;

        public EncryptedData() {
            this.f265IV = null;
            this.encryptedData = null;
            this.mac = null;
        }

        public EncryptedData(byte[] IV, byte[] encryptedData, byte[] mac) {
            this.f265IV = IV;
            this.encryptedData = encryptedData;
            this.mac = mac;
        }

        public byte[] getIV() {
            return this.f265IV;
        }

        public void setIV(byte[] IV) {
            this.f265IV = IV;
        }

        public byte[] getEncryptedData() {
            return this.encryptedData;
        }

        public void setEncryptedData(byte[] encryptedData) {
            this.encryptedData = encryptedData;
        }

        public byte[] getMac() {
            return this.mac;
        }

        public void setMac(byte[] mac) {
            this.mac = mac;
        }

        byte[] getDataForMacComputation() {
            byte[] bArr = this.f265IV;
            byte[] combinedData = new byte[bArr.length + this.encryptedData.length];
            System.arraycopy(bArr, 0, combinedData, 0, bArr.length);
            byte[] bArr2 = this.encryptedData;
            System.arraycopy(bArr2, 0, combinedData, this.f265IV.length, bArr2.length);
            return combinedData;
        }
    }

    public class InvalidMacException extends GeneralSecurityException {
        public InvalidMacException() {
            super("Invalid Mac, failed to verify integrity.");
        }
    }
}
