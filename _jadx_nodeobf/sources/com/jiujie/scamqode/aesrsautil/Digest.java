package com.jiujie.scamqode.aesrsautil;

import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class Digest {
    public static final String ENCODE = "UTF-8";
    private static final String TAG = "Digest";

    public static String signMD5(String aValue, String encoding) {
        try {
            byte[] input = aValue.getBytes(encoding);
            MessageDigest md = MessageDigest.getInstance("MD5");
            return ConvertUtils.toHex(md.digest(input));
        } catch (UnsupportedEncodingException e) {
            Log.e(TAG, e.getMessage());
            return null;
        } catch (NoSuchAlgorithmException e2) {
            Log.e(TAG, e2.getMessage());
            return null;
        }
    }

    public static String hmacSign(String aValue) {
        try {
            byte[] input = aValue.getBytes();
            MessageDigest md = MessageDigest.getInstance("MD5");
            return ConvertUtils.toHex(md.digest(input));
        } catch (NoSuchAlgorithmException e) {
            Log.e(TAG, e.getMessage());
            return null;
        }
    }

    public static String hmacSign(String aValue, String aKey) {
        return hmacSign(aValue, aKey, "UTF-8");
    }

    public static String hmacSign(String aValue, String aKey, String encoding) {
        byte[] keyb;
        byte[] keyb2;
        byte[] k_ipad = new byte[64];
        byte[] k_opad = new byte[64];
        try {
            keyb = aKey.getBytes(encoding);
            keyb2 = aValue.getBytes(encoding);
        } catch (UnsupportedEncodingException e) {
            byte[] keyb3 = aKey.getBytes();
            keyb = keyb3;
            keyb2 = aValue.getBytes();
        }
        Arrays.fill(k_ipad, keyb.length, 64, (byte) 54);
        Arrays.fill(k_opad, keyb.length, 64, (byte) 92);
        for (int i = 0; i < keyb.length; i++) {
            k_ipad[i] = (byte) (keyb[i] ^ 54);
            k_opad[i] = (byte) (keyb[i] ^ 92);
        }
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            md.update(k_ipad);
            md.update(keyb2);
            byte[] dg = md.digest();
            md.reset();
            md.update(k_opad);
            md.update(dg, 0, 16);
            byte[] dg2 = md.digest();
            return ConvertUtils.toHex(dg2);
        } catch (NoSuchAlgorithmException e2) {
            Log.e(TAG, e2.getMessage());
            return null;
        }
    }

    public static String hmacSHASign(String aValue, String aKey, String encoding) {
        byte[] keyb;
        byte[] keyb2;
        byte[] k_ipad = new byte[64];
        byte[] k_opad = new byte[64];
        try {
            keyb = aKey.getBytes(encoding);
            keyb2 = aValue.getBytes(encoding);
        } catch (UnsupportedEncodingException e) {
            byte[] keyb3 = aKey.getBytes();
            keyb = keyb3;
            keyb2 = aValue.getBytes();
        }
        Arrays.fill(k_ipad, keyb.length, 64, (byte) 54);
        Arrays.fill(k_opad, keyb.length, 64, (byte) 92);
        for (int i = 0; i < keyb.length; i++) {
            k_ipad[i] = (byte) (keyb[i] ^ 54);
            k_opad[i] = (byte) (keyb[i] ^ 92);
        }
        try {
            MessageDigest md = MessageDigest.getInstance("SHA");
            md.update(k_ipad);
            md.update(keyb2);
            byte[] dg = md.digest();
            md.reset();
            md.update(k_opad);
            md.update(dg, 0, 20);
            byte[] dg2 = md.digest();
            return ConvertUtils.toHex(dg2);
        } catch (NoSuchAlgorithmException e2) {
            Log.e(TAG, e2.getMessage());
            return null;
        }
    }

    public static String digest(String aValue) {
        return digest(aValue, "UTF-8");
    }

    public static String digest(String aValue, String encoding) {
        byte[] value;
        String aValue2 = aValue.trim();
        try {
            value = aValue2.getBytes(encoding);
        } catch (UnsupportedEncodingException e) {
            value = aValue2.getBytes();
        }
        try {
            MessageDigest md = MessageDigest.getInstance("SHA");
            return ConvertUtils.toHex(md.digest(value));
        } catch (NoSuchAlgorithmException e2) {
            Log.e(TAG, e2.getMessage());
            return null;
        }
    }

    public static String digest(String aValue, String alg, String encoding) {
        byte[] value;
        String aValue2 = aValue.trim();
        try {
            value = aValue2.getBytes(encoding);
        } catch (UnsupportedEncodingException e) {
            value = aValue2.getBytes();
        }
        try {
            MessageDigest md = MessageDigest.getInstance(alg);
            return ConvertUtils.toHex(md.digest(value));
        } catch (NoSuchAlgorithmException e2) {
            Log.e(TAG, e2.getMessage());
            return null;
        }
    }

    public static String udpSign(String aValue) {
        try {
            byte[] input = aValue.getBytes("UTF-8");
            MessageDigest md = MessageDigest.getInstance("SHA1");
            return new String(Base64.encode(md.digest(input)), "UTF-8");
        } catch (Exception e) {
            return null;
        }
    }
}
