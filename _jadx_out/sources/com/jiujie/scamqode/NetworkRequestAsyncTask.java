package com.jiujie.scamqode;

import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes5.dex */
public class NetworkRequestAsyncTask extends AsyncTask<String, Void, String> {
    public static final int CONNECTION_TIMEOUT = 15000;
    public static final int READ_TIMEOUT = 15000;
    public static final String REQUEST_METHOD = "GET";
    public static final String TAG = "NetworkRequestAsyncTask";

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public String doInBackground(String... params) {
        String stringUrl = params[0];
        if (TextUtils.isEmpty(stringUrl)) {
            return null;
        }
        Log.d(TAG, "开始请求应用信息:" + stringUrl);
        try {
            URL myUrl = new URL(stringUrl);
            HttpURLConnection connection = (HttpURLConnection) myUrl.openConnection();
            connection.setRequestMethod(REQUEST_METHOD);
            connection.setReadTimeout(15000);
            connection.setConnectTimeout(15000);
            connection.connect();
            InputStreamReader streamReader = new InputStreamReader(connection.getInputStream());
            BufferedReader reader = new BufferedReader(streamReader);
            StringBuilder stringBuilder = new StringBuilder();
            while (true) {
                String inputLine = reader.readLine();
                if (inputLine != null) {
                    stringBuilder.append(inputLine);
                } else {
                    reader.close();
                    streamReader.close();
                    String httpResult = stringBuilder.toString();
                    return httpResult;
                }
            }
        } catch (IOException e) {
            Log.e(TAG, "请求应用信息错误", e);
            return null;
        }
    }
}
