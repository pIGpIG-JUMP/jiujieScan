package com.jiujie.scamqode;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.jiujie.scamqode.aesrsautil.AES;
import com.jiujie.scamqode.aesrsautil.ConvertUtils;
import com.jiujie.scamqode.aesrsautil.EncryRequestUtil;
import com.jiujie.scamqode.aesrsautil.SecureRandomUtil;
import com.jiujie.scamqode.p003ui.main.KeyValuePair;
import com.jiujie.scamqode.p003ui.main.SharedPreferencesUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.TreeMap;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class AliyunOssUtilWithCallback {
    private static final String TAG = "AliyunOssUtilWithCallback";
    Context mContext;
    Handler mHandle;
    String permissionName = "android.permission.WRITE_EXTERNAL_STORAGE";

    /* JADX INFO: renamed from: sp */
    protected SharedPreferencesUtil f222sp;

    public interface AliyunOssUtilListener {
        void downloadFinish(String fileName, int result);
    }

    public AliyunOssUtilWithCallback(Context context, Handler handlerUI) {
        this.mHandle = handlerUI;
        this.mContext = context;
        this.f222sp = SharedPreferencesUtil.getInstance(context);
    }

    public void downloadVideo(final String downloadUrl, final String fileName) {
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.AliyunOssUtilWithCallback.1
            @Override // java.lang.Runnable
            public void run() {
                if (Build.VERSION.SDK_INT >= 29) {
                    if (!downloadUrl.contains("http://")) {
                        AliyunOssUtilWithCallback.this.downloadQ("http://hk-oss-koreanletter.oss-cn-hongkong.aliyuncs.com/" + downloadUrl, fileName);
                        return;
                    } else {
                        AliyunOssUtilWithCallback.this.downloadQ(downloadUrl, fileName);
                        return;
                    }
                }
                if (!downloadUrl.contains("http://")) {
                    AliyunOssUtilWithCallback.this.download("http://hk-oss-koreanletter.oss-cn-hongkong.aliyuncs.com/" + downloadUrl, fileName);
                } else {
                    AliyunOssUtilWithCallback.this.download(downloadUrl, fileName);
                }
            }
        }).start();
    }

    public void downloadMp3(final String downloadUrl) {
        final String fileName = getFileName(downloadUrl);
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.AliyunOssUtilWithCallback.2
            @Override // java.lang.Runnable
            public void run() {
                if (Build.VERSION.SDK_INT >= 29) {
                    if (!downloadUrl.contains("http://")) {
                        AliyunOssUtilWithCallback.this.downloadQ("http://hk-oss-koreanletter.oss-cn-hongkong.aliyuncs.com/" + downloadUrl, fileName);
                        return;
                    } else {
                        AliyunOssUtilWithCallback.this.downloadQ(downloadUrl, fileName);
                        return;
                    }
                }
                if (!downloadUrl.contains("http://")) {
                    AliyunOssUtilWithCallback.this.download("http://hk-oss-koreanletter.oss-cn-hongkong.aliyuncs.com/" + downloadUrl, fileName);
                } else {
                    AliyunOssUtilWithCallback.this.download(downloadUrl, fileName);
                }
            }
        }).start();
    }

    public void requestPermission(Activity context) {
        Log.i(TAG, "请求读写权限 SDK_INT: " + Build.VERSION.SDK_INT + ", M: 23");
        if (Build.VERSION.SDK_INT >= 23) {
            Log.i(TAG, "请求读写权限 1");
            if (ContextCompat.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                ActivityCompat.requestPermissions(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, 0);
                Log.i(TAG, "请求读写权限 2");
            }
        }
    }

    private boolean isExternalStorageWritable() {
        return Environment.getExternalStorageState() == "mounted";
    }

    private boolean isExternalStorageReadable() {
        return Environment.getExternalStorageState() == "mounted" || Environment.getExternalStorageState() == "mounted_ro";
    }

    public void downloadQ(String downloadUrl, String fileName) {
        Log.i("downloadQ", downloadUrl);
        Log.i("downloadQ fileName", fileName);
        try {
            URL url = new URL(downloadUrl);
            URLConnection conn = url.openConnection();
            InputStream is = conn.getInputStream();
            int contentLength = conn.getContentLength();
            Log.i(TAG, "contentLength = " + contentLength);
            String dirName = this.mContext.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath();
            if (Build.VERSION.SDK_INT >= 29) {
                Log.i(TAG, "Environment.isExternalStorageLegacy() = " + Environment.isExternalStorageLegacy());
            }
            File file = new File(dirName);
            if (!file.exists()) {
                file.mkdir();
                Log.i(TAG, "创建文件：" + dirName);
            }
            String fileNameOut = dirName + "/" + fileName;
            Log.i(TAG, "fileNameOut: " + fileNameOut);
            File file1 = new File(fileNameOut);
            if (file1.exists()) {
                file1.delete();
            }
            byte[] bs = new byte[1024];
            OutputStream os = new FileOutputStream(fileNameOut);
            while (true) {
                int len = is.read(bs);
                if (len != -1) {
                    os.write(bs, 0, len);
                } else {
                    Log.e(TAG, "download-finish");
                    is.close();
                    Message message = Message.obtain();
                    message.arg1 = 1;
                    message.obj = fileName;
                    this.mHandle.sendMessage(message);
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            Message message2 = Message.obtain();
            message2.arg1 = 0;
            message2.obj = fileName;
            this.mHandle.sendMessage(message2);
        }
    }

    public void download(String downloadUrl, String fileName) {
        try {
            try {
                URL url = new URL(downloadUrl);
                URLConnection conn = url.openConnection();
                InputStream is = conn.getInputStream();
                int contentLength = conn.getContentLength();
                Log.i(TAG, "contentLength = " + contentLength);
                String dirName = Environment.getExternalStorageDirectory() + "/.japanese/";
                Log.i(TAG, "dirName = " + dirName);
                File file = new File(dirName);
                if (!file.exists()) {
                    file.mkdir();
                    Log.i(TAG, "创建文件：" + dirName);
                }
                File nomedia = new File(dirName + "/.nomedia");
                if (!nomedia.exists()) {
                    try {
                        nomedia.createNewFile();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                String fileNameOut = dirName + fileName;
                Log.i(TAG, "fileNameOut: " + fileNameOut);
                File file1 = new File(fileNameOut);
                if (file1.exists()) {
                    file1.delete();
                }
                byte[] bs = new byte[1024];
                OutputStream os = new FileOutputStream(fileNameOut);
                while (true) {
                    int len = is.read(bs);
                    String fileNameOut2 = fileNameOut;
                    if (len != -1) {
                        os.write(bs, 0, len);
                        fileNameOut = fileNameOut2;
                    } else {
                        Log.e(TAG, "download-finish");
                        is.close();
                        Message message = Message.obtain();
                        message.arg1 = 1;
                        message.obj = fileName;
                        this.mHandle.sendMessage(message);
                        return;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
                Message message2 = Message.obtain();
                message2.arg1 = 0;
                message2.obj = fileName;
                this.mHandle.sendMessage(message2);
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public String getFileName(String downloadUrl) {
        Log.i(TAG, "downloadUrl: " + downloadUrl);
        String fileName = "";
        try {
            int loc = downloadUrl.indexOf("?Expires");
            String fileName2 = downloadUrl.substring(0, loc);
            fileName = fileName2.replace("%20", StringUtils.SPACE);
            if (fileName.contains("http://")) {
                fileName = fileName.replace("http://hk-oss-koreanletter.oss-cn-hongkong.aliyuncs.com/", "");
            }
            if (fileName.contains("https://")) {
                fileName = fileName.replace("https://hk-oss-koreanletter.oss-cn-hongkong.aliyuncs.com/postFeed/", "");
            }
            if (fileName.contains("postFeed/")) {
                fileName = fileName.replace("postFeed/", "");
            }
            Log.i(TAG, "fileName: " + fileName);
        } catch (Exception e) {
            e.printStackTrace();
            Message message = Message.obtain();
            message.arg1 = 0;
            message.obj = fileName;
            this.mHandle.sendMessage(message);
        }
        return fileName;
    }

    public boolean hasPermission(Context context, String permission) {
        int perm = context.checkCallingOrSelfPermission(permission);
        return perm == 0;
    }

    public void downloadExactFile(String fileName) throws Exception {
        if (fileName == null) {
            return;
        }
        final String aesKey = SecureRandomUtil.getRandom(16);
        TreeMap<String, Object> params = new TreeMap<>();
        params.put("accessToken", this.f222sp.getToken());
        params.put("userId", this.f222sp.getUserId());
        params.put("fileName", fileName);
        ArrayList<KeyValuePair> connectDatas = null;
        try {
            connectDatas = EncryRequestUtil.encryRequestData(params, aesKey);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Handler handler = new Handler() { // from class: com.jiujie.scamqode.AliyunOssUtilWithCallback.3
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                if (msg.arg1 == 0) {
                    Log.d(AliyunOssUtilWithCallback.TAG, "连接失败 connect error");
                    return;
                }
                if (msg.arg1 == 1) {
                    String result = (String) msg.obj;
                    Log.d(AliyunOssUtilWithCallback.TAG, result);
                    try {
                        JSONObject jasonObject = new JSONObject(result);
                        int status = jasonObject.getInt(NotificationCompat.CATEGORY_MESSAGE);
                        Log.d(AliyunOssUtilWithCallback.TAG, "msg: " + status);
                        if (status == 10094) {
                            String encryptData = jasonObject.getString("data");
                            String data = ConvertUtils.hexStringToString(AES.decryptFromBase64(encryptData, aesKey));
                            JSONObject decodeData = new JSONObject(data);
                            String fileDownloadUrl = decodeData.getString("data");
                            Log.i(AliyunOssUtilWithCallback.TAG, "oriDownloadUrls: " + fileDownloadUrl);
                            AliyunOssUtilWithCallback.this.downloadMp3(fileDownloadUrl);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        };
        NetworkUtil.postRequest(connectDatas, NetworkUtil.connectURL() + "/chaojia_ssm_app/appGetRes/getDownloadFileUrl.do", handler);
    }
}
