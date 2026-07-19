package com.jiujie.scamqode;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.text.TextUtils;
import com.jiujie.scamqode.ui.main.KeyValuePair;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes5.dex */
public class NetworkUtil {
    public static final String ADMOB_BANNER_ID = "ca-app-pub-9029280693156514/2937165430";
    public static final String ADMOB_SCREEN_ID = "ca-app-pub-9029280693156514/1535140778";
    private static String CONNECT_URL = "http://116.62.17.66:8080";
    private static final String TAG = "NetworkUtil";
    private static OkHttpClient client = new OkHttpClient.Builder().readTimeout(30, TimeUnit.SECONDS).writeTimeout(30, TimeUnit.SECONDS).connectTimeout(30, TimeUnit.SECONDS).build();
    private static final int maxLoadTimes = 5;
    private static int retryTimes;

    static /* synthetic */ int access$008() {
        int i = retryTimes;
        retryTimes = i + 1;
        return i;
    }

    public static String connectURL() {
        return CONNECT_URL;
    }

    public static void setConnectUrl(String url) {
        if (!TextUtils.isEmpty(url)) {
            CONNECT_URL = url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
            Log.i(TAG, "服务器地址已设置: " + CONNECT_URL);
        }
    }

    public static String modifyClockInDataUrl() {
        return CONNECT_URL + "/mycloud_maneger_web/modifyClockInData.do";
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.jiujie.scamqode.NetworkUtil$1] */
    public static void postRequest(final ArrayList<KeyValuePair> datas, final String url, final Handler handler) {
        Log.d(TAG, "开始发送请求" + datas);
        retryTimes = 0;
        new Thread() { // from class: com.jiujie.scamqode.NetworkUtil.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                FormBody.Builder formBody = new FormBody.Builder();
                for (KeyValuePair data : datas) {
                    Log.d(NetworkUtil.TAG, "请求数据, " + data.Key + ":" + data.Value);
                    formBody.add(data.Key, data.Value);
                }
                Request request = new Request.Builder().url(url).post(formBody.build()).build();
                try {
                    Log.d(NetworkUtil.TAG, "请求体" + request.toString());
                    NetworkUtil.client.newCall(request).enqueue(new Callback() { // from class: com.jiujie.scamqode.NetworkUtil.1.1
                        @Override // okhttp3.Callback
                        public void onFailure(Call call, IOException e) {
                            Log.i(NetworkUtil.TAG, "异步请求返回参数" + e.toString());
                            if ((e instanceof SocketTimeoutException) && NetworkUtil.retryTimes < 5) {
                                NetworkUtil.access$008();
                                Log.i(NetworkUtil.TAG, "第" + NetworkUtil.retryTimes + "次请求");
                                NetworkUtil.client.newCall(call.request()).enqueue(this);
                                return;
                            }
                            Log.i(NetworkUtil.TAG, "请求失败: " + e);
                            Message message = Message.obtain();
                            message.arg1 = 0;
                            message.obj = e.getMessage();
                            handler.sendMessage(message);
                        }

                        @Override // okhttp3.Callback
                        public void onResponse(Call call, Response response) throws IOException {
                            String result = response.body() != null ? response.body().string() : "";
                            Log.i(NetworkUtil.TAG, "服务端返回, code=" + response.code() + ", body=" + result);
                            Message message = Message.obtain();
                            if (response.isSuccessful()) {
                                message.arg1 = 1;
                                message.obj = result;
                            } else {
                                message.arg1 = 0;
                                message.obj = "HTTP " + response.code() + ": " + result;
                            }
                            handler.sendMessage(message);
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }.start();
    }
}
