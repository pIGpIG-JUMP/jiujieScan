package com.jiujie.scamqode.aesrsautil;

import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import java.util.TreeMap;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes3.dex */
public class EncryUtil {
    private static final String TAG = "EncryUtil";

    public static String handleRSA(TreeMap<String, Object> map, String privateKey) {
        StringBuffer sbuffer = new StringBuffer();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            sbuffer.append(entry.getValue());
        }
        String signTemp = sbuffer.toString();
        if (!StringUtils.isNotEmpty(privateKey)) {
            return "";
        }
        String sign = RSA.sign(signTemp, privateKey);
        return sign;
    }

    public static boolean checkDecryptAndSign(String data, String encrypt_key, String clientPublicKey, String serverPrivateKey) throws Exception {
        try {
            String AESKey = RSA.decrypt(encrypt_key, serverPrivateKey);
            String realData = ConvertUtils.hexStringToString(AES.decryptFromBase64(data, AESKey));
            TreeMap<String, String> map = (TreeMap) new Gson().fromJson(realData, new TypeToken<TreeMap<String, String>>() { // from class: com.jiujie.scamqode.aesrsautil.EncryUtil.1
            }.getType());
            String sign = StringUtils.trimToEmpty(map.get("sign"));
            StringBuffer signData = new StringBuffer();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!StringUtils.equals(entry.getKey(), "sign")) {
                    signData.append(entry.getValue() == null ? "" : entry.getValue());
                }
            }
            boolean result = RSA.checkSign(signData.toString(), sign, clientPublicKey);
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, e.getMessage());
            return false;
        }
    }

    public static String handleHmac(TreeMap<String, String> map, String hmacKey) {
        StringBuffer sbuffer = new StringBuffer();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sbuffer.append(entry.getValue());
        }
        String hmacTemp = sbuffer.toString();
        if (!StringUtils.isNotEmpty(hmacKey)) {
            return "";
        }
        String hmac = Digest.hmacSHASign(hmacTemp, hmacKey, "UTF-8");
        return hmac;
    }
}
