package com.jiujie.scamqode;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes5.dex */
public class AliyunOssUtil {
    private static final String TAG = "AliyunOssUtil";
    String permissionName = "android.permission.WRITE_EXTERNAL_STORAGE";

    public static void downloadMp3(final String downloadUrl) {
        final String fileName = getFileName(downloadUrl);
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.AliyunOssUtil.1
            @Override // java.lang.Runnable
            public void run() {
                if (!downloadUrl.contains("http://")) {
                    AliyunOssUtil.download("http://hk-oss-koreanletter.oss-cn-hongkong.aliyuncs.com/" + downloadUrl, fileName);
                } else {
                    AliyunOssUtil.download(downloadUrl, fileName);
                }
            }
        }).start();
    }

    public static void requestPermission(Activity context) {
        boolean hasrefuse = ActivityCompat.shouldShowRequestPermissionRationale(context, "android.permission.WRITE_EXTERNAL_STORAGE");
        if (!hasrefuse) {
            Log.i(TAG, "请求读写权限 SDK_INT: " + Build.VERSION.SDK_INT + ", M: 23");
            if (Build.VERSION.SDK_INT >= 23) {
                Log.i(TAG, "请求读写权限 1");
                if (ContextCompat.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    ActivityCompat.requestPermissions(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, 0);
                    Log.i(TAG, "请求读写权限 2");
                }
            }
        }
    }

    public static void download(String downloadUrl, String fileName) {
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
                try {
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
                        if (len == -1) {
                            Log.e(TAG, "download-finish");
                            is.close();
                            return;
                        } else {
                            os.write(bs, 0, len);
                            fileNameOut = fileNameOut2;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                }
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    public static String getFileName(String downloadUrl) {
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
        }
        return fileName;
    }

    public static boolean hasPermission(Context context, String permission) {
        int perm = context.checkCallingOrSelfPermission(permission);
        return perm == 0;
    }
}
