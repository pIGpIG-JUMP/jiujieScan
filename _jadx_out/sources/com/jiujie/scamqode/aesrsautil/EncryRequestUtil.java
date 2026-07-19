package com.jiujie.scamqode.aesrsautil;

import com.google.gson.Gson;
import com.jiujie.scamqode.p003ui.main.KeyValuePair;
import java.util.ArrayList;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public class EncryRequestUtil {
    public static final String clientPrivateKey = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAKHQyLXiU1Type90rl5HtYg8HAMt45Z0Y9/iHTaeXioOCio1NquflINcX+o4s22X8DrvtRdBmoXasryYvCQu7QfEmCD7d7syi1D0k7E0132xH/m/7cwA+EZSRiyA7MkN3W3y3haSScBLVIgp2PY/yirfrgFSbBW5hWSEw+Xz5Mk7AgMBAAECgYEAoJBReNlZIuObb93x3698G/C5QxZXzEU1jUQLBNVkToqb34Hp+6ZfcXFJ41ncARVQ1MpigO8h60w1KxrLJYRCwWxuc9DNSD1nId2xMI3s4Cs76jO7s4dNkY/aZ8BbCpJJSqMhepjZ9WEuEM1q11fRxaRKuHCbkAUUZyeCb7SygYECQQDQ2xdjx2DLU17L2olY5o4lKYe3XF2qFiiEPepGxlnN0cpP3KLarrk+LcqRqHjnAinm9rrRUIPuuMuoubbnQRRbAkEAxldug+orpBrrhMYLFfQr2Qq2qI/DyMQdpEnIIhAICrhgIyqnbXv3bSEARH1onyf9O0Jw13ZAZ0l7eAjtWaW0oQJAXZnC2sHQ/G6prlyLb18sVzVMkH2BsKdrkxCYfQ2J07bwn2f3SGBDvr0Q6sSBIq6SjuMGiKY36nXBOCW69drxvwJAXZwYQdQ8oqg97h1WUBc8tqQyz12C5veAkfBsr37nfL/GR/KysJ6oiW3g5XJW9X73KofSIC7keJsa1e1IsF3f4QJAXieOuDloPXivmLUhGTpMxwHK5qjDrwbBRf//sJBxH5ZEipM/ZYmqMEnFy3/dWD73vr5bRo0pb/M+zykBAX3D0g==";
    public static final String serverPublicKey = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCtpHhwL4W7MqRQDcsdDCQtxKDBUs0dethgSRnPR8zGXjuCgI/fPe++0vH8V61mWV2ALVpy5RDVOxklhvEd15LYVyaZQZeldzhvFK7yIHassvUSd45O0x49J4RtkTf2tQ55kXQP3bSf2KX5Xo/SSQupFnRCuq1hGag/sqlqGIlK0wIDAQAB";

    public static ArrayList<KeyValuePair> encryRequestData(TreeMap<String, Object> params, String aesKey) throws Exception {
        String sign = EncryUtil.handleRSA(params, clientPrivateKey);
        params.put("sign", sign);
        String info = new Gson().toJson(params);
        String data = AES.encryptToBase64(ConvertUtils.stringToHexString(info), aesKey);
        String encryptkey = RSA.encrypt(aesKey, serverPublicKey);
        ArrayList<KeyValuePair> connectDatas = new ArrayList<>();
        connectDatas.add(new KeyValuePair("key", encryptkey));
        connectDatas.add(new KeyValuePair("data", data));
        return connectDatas;
    }
}
