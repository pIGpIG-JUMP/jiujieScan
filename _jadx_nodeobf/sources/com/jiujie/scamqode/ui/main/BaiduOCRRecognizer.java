package com.jiujie.scamqode.ui.main;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.jiujie.scamqode.R;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.UByte;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes4.dex */
public class BaiduOCRRecognizer {
    private static final String BAIDU_OCR_URL = "https://aip.baidubce.com/rest/2.0/ocr/v1/accurate_basic";
    private static final int MAX_RETRY_COUNT = 3;
    private static final long RETRY_DELAY_MS = 2000;
    private static final String TAG = "BaiduOCRRecognizer";
    private String accessToken;
    private String apiKey;
    private String appId;
    private Context context;
    private String secretKey;
    private OkHttpClient httpClient = new OkHttpClient();
    private Gson gson = new Gson();

    public interface OCRResultCallback {
        void onError(String error);

        void onProgress(String message);

        void onSuccess(OrderInfo orderInfo);
    }

    private interface TokenCallback {
        void onTokenReceived(String token);
    }

    public enum DocumentType {
        SALES_ORDER("销售订单", "广西九界贸易有限公司销售订单"),
        SALES_OUTBOUND("销售出库单", "广西九界贸易有限公司销售出库单"),
        OTHER_OUTBOUND("其他出库单", "广西九界贸易有限公司其他出库单"),
        TRANSFER_ORDER("调拨单", "广西九界贸易有限公司调拨单"),
        BEYOND_TRANSFER("超越调拨单", "同价调拨"),
        PRODUCT_SALES("商品销售单", "商品销售单"),
        UNKNOWN("未知类型", "");

        private final String displayName;
        private final String headerText;

        DocumentType(String displayName, String headerText) {
            this.displayName = displayName;
            this.headerText = headerText;
        }

        public String getDisplayName() {
            return this.displayName;
        }

        public String getHeaderText() {
            return this.headerText;
        }
    }

    public static class ProductInfo {
        public int bottleCount;
        public int pieceCount;
        public String productCode;
        public String productName;
        public String specification;

        public ProductInfo() {
            this.productName = "";
            this.specification = "";
            this.pieceCount = 0;
            this.bottleCount = 0;
            this.productCode = "";
        }

        public ProductInfo(String productName, String specification, int pieceCount, int bottleCount) {
            this.productName = productName;
            this.specification = specification;
            this.pieceCount = pieceCount;
            this.bottleCount = bottleCount;
            this.productCode = "";
        }

        public ProductInfo(String productName, String specification, int pieceCount, int bottleCount, String productCode) {
            this.productName = productName;
            this.specification = specification;
            this.pieceCount = pieceCount;
            this.bottleCount = bottleCount;
            this.productCode = productCode;
        }

        public String toString() {
            return "ProductInfo{productName='" + this.productName + "', specification='" + this.specification + "', pieceCount=" + this.pieceCount + ", bottleCount=" + this.bottleCount + ", productCode='" + this.productCode + "'}";
        }
    }

    public static class OrderInfo {
        public String orderNumber = "";
        public String customerName = "";
        public String productName = "";
        public int pieceCount = 0;
        public List<ProductInfo> products = new ArrayList();

        public String toString() {
            return "OrderInfo{orderNumber='" + this.orderNumber + "', customerName='" + this.customerName + "', productName='" + this.productName + "', pieceCount=" + this.pieceCount + ", products=" + this.products + '}';
        }
    }

    public BaiduOCRRecognizer(Context context) {
        this.context = context;
        this.apiKey = context.getString(R.string.baidu_ocr_api_key);
        this.secretKey = context.getString(R.string.baidu_ocr_secret_key);
        this.appId = context.getString(R.string.baidu_ocr_app_id);
        Log.i(TAG, "百度OCR识别器已创建");
        Log.i(TAG, "API Key: " + this.apiKey);
        Log.i(TAG, "App ID: " + this.appId);
    }

    public void recognizeOrder(Bitmap bitmap, OCRResultCallback callback) {
        if (bitmap == null) {
            callback.onError("图片为空");
        } else if (this.apiKey.equals("YOUR_API_KEY") || this.secretKey.equals("YOUR_SECRET_KEY") || this.appId.equals("YOUR_APP_ID")) {
            callback.onError("请先在strings.xml中配置百度OCR API Key、Secret Key和App ID");
        } else {
            performBaiduOCRRecognition(bitmap, callback);
        }
    }

    private void performBaiduOCRRecognition(Bitmap bitmap, final OCRResultCallback callback) {
        String imageBase64;
        try {
            callback.onProgress("正在使用百度OCR识别图片...");
            Log.i(TAG, "开始处理图片，原始尺寸: " + bitmap.getWidth() + "x" + bitmap.getHeight());
            Log.i(TAG, "原始图片配置: " + bitmap.getConfig());
            Log.i(TAG, "图片是否可回收: " + bitmap.isRecycled());
            Log.i(TAG, "开始测试图片转换...");
            try {
                imageBase64 = bitmapToBase64(bitmap);
                Log.i(TAG, "图片转换成功");
            } catch (Exception e) {
                Log.e(TAG, "图片转换失败，尝试简化方案", e);
                imageBase64 = simpleBitmapToBase64(bitmap);
            }
            final String finalImageBase64 = imageBase64;
            Log.i(TAG, "Base64编码完成，长度: " + finalImageBase64.length());
            getAccessToken(new TokenCallback() { // from class: com.jiujie.scamqode.ui.main.BaiduOCRRecognizer.1
                @Override // com.jiujie.scamqode.ui.main.BaiduOCRRecognizer.TokenCallback
                public void onTokenReceived(String token) {
                    if (token != null) {
                        BaiduOCRRecognizer.this.accessToken = token;
                        Log.i(BaiduOCRRecognizer.TAG, "访问令牌获取成功，开始执行OCR请求");
                        BaiduOCRRecognizer.this.executeOCRRequest(finalImageBase64, callback);
                    } else {
                        Log.e(BaiduOCRRecognizer.TAG, "获取百度OCR访问令牌失败");
                        callback.onError("获取百度OCR访问令牌失败");
                    }
                }
            });
        } catch (Exception e2) {
            Log.e(TAG, "百度OCR识别初始化失败", e2);
            Log.e(TAG, "异常详情: " + e2.getClass().getSimpleName() + " - " + e2.getMessage());
            e2.printStackTrace();
            callback.onError("百度OCR识别初始化失败: " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeOCRRequest(String imageBase64, OCRResultCallback callback) {
        executeOCRRequestWithRetry(imageBase64, callback, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeOCRRequestWithRetry(String imageBase64, OCRResultCallback callback, int retryCount) {
        Log.i(TAG, "开始执行OCR请求 (重试次数: " + retryCount + ")");
        Log.i(TAG, "Base64编码前60个字符: " + imageBase64.substring(0, Math.min(60, imageBase64.length())));
        Log.i(TAG, "Base64编码后60个字符: " + imageBase64.substring(Math.max(0, imageBase64.length() - 60)));
        Log.i(TAG, "Base64编码总长度: " + imageBase64.length());
        if (imageBase64.contains(StringUtils.LF) || imageBase64.contains(StringUtils.CR) || imageBase64.contains(StringUtils.SPACE)) {
            Log.w(TAG, "Base64编码包含特殊字符，可能影响OCR识别");
        }
        String requestBody = "image=" + imageBase64 + "&detect_direction=true&paragraph=true&probability=true";
        Log.i(TAG, "OCR请求参数长度: " + requestBody.length());
        Log.i(TAG, "访问令牌: " + this.accessToken);
        RequestBody body = RequestBody.create(MediaType.parse("application/x-www-form-urlencoded"), requestBody);
        String ocrUrl = "https://aip.baidubce.com/rest/2.0/ocr/v1/accurate_basic?access_token=" + this.accessToken;
        Log.i(TAG, "OCR请求URL: " + ocrUrl);
        Request request = new Request.Builder().url(ocrUrl).post(body).build();
        this.httpClient.newCall(request).enqueue(new AnonymousClass2(callback, retryCount, imageBase64));
    }

    /* JADX INFO: renamed from: com.jiujie.scamqode.ui.main.BaiduOCRRecognizer$2, reason: invalid class name */
    class AnonymousClass2 implements Callback {
        final /* synthetic */ OCRResultCallback val$callback;
        final /* synthetic */ String val$imageBase64;
        final /* synthetic */ int val$retryCount;

        AnonymousClass2(final OCRResultCallback val$callback, final int val$retryCount, final String val$imageBase64) {
            this.val$callback = val$callback;
            this.val$retryCount = val$retryCount;
            this.val$imageBase64 = val$imageBase64;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e) {
            Log.e(BaiduOCRRecognizer.TAG, "百度OCR请求失败", e);
            this.val$callback.onError("百度OCR请求失败: " + e.getMessage());
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            Log.i(BaiduOCRRecognizer.TAG, "OCR响应状态码: " + response.code());
            if (response.isSuccessful()) {
                String responseBody = response.body().string();
                Log.i(BaiduOCRRecognizer.TAG, "百度OCR响应: " + responseBody);
                try {
                    JsonObject jsonResponse = JsonParser.parseString(responseBody).getAsJsonObject();
                    if (jsonResponse.has("words_result")) {
                        StringBuilder recognizedText = new StringBuilder();
                        JsonArray wordsResult = jsonResponse.getAsJsonArray("words_result");
                        Log.i(BaiduOCRRecognizer.TAG, "识别到 " + wordsResult.size() + " 个文本块");
                        for (int i = 0; i < wordsResult.size(); i++) {
                            JsonObject word = wordsResult.get(i).getAsJsonObject();
                            String text = word.get("words").getAsString();
                            recognizedText.append(text).append(StringUtils.LF);
                        }
                        String fullText = recognizedText.toString();
                        Log.i(BaiduOCRRecognizer.TAG, "=== 百度OCR识别结果 ===");
                        Log.i(BaiduOCRRecognizer.TAG, "识别到的完整文本: " + fullText);
                        String cleanedText = BaiduOCRRecognizer.this.cleanOCRText(fullText);
                        Log.i(BaiduOCRRecognizer.TAG, "=== 数据清洗后 ===");
                        Log.i(BaiduOCRRecognizer.TAG, "清洗后的文本: " + cleanedText);
                        OrderInfo orderInfo = BaiduOCRRecognizer.this.extractOrderInfoFromText(fullText, cleanedText);
                        if (BaiduOCRRecognizer.this.validateOrderInfo(orderInfo)) {
                            this.val$callback.onProgress("百度OCR识别完成");
                            this.val$callback.onSuccess(orderInfo);
                        } else {
                            this.val$callback.onError("未能识别到有效的订单信息，请确保图片清晰且包含订单信息");
                        }
                        return;
                    }
                    if (jsonResponse.has("error_code")) {
                        int errorCode = jsonResponse.get("error_code").getAsInt();
                        String errorMsg = jsonResponse.has("error_msg") ? jsonResponse.get("error_msg").getAsString() : "未知错误";
                        Log.e(BaiduOCRRecognizer.TAG, "百度OCR API错误: " + errorCode + " - " + errorMsg);
                        if (!BaiduOCRRecognizer.this.isBillingError(errorCode)) {
                            if (!BaiduOCRRecognizer.this.shouldRetry(errorCode) || this.val$retryCount >= 3) {
                                String userFriendlyError = BaiduOCRRecognizer.this.getErrorMessage(errorCode, errorMsg);
                                this.val$callback.onError(userFriendlyError);
                                return;
                            }
                            Log.i(BaiduOCRRecognizer.TAG, "准备重试OCR请求，延迟 2000ms");
                            this.val$callback.onProgress("遇到频率限制，正在重试... (" + (this.val$retryCount + 1) + "/3)");
                            Handler handler = new Handler(Looper.getMainLooper());
                            final String str = this.val$imageBase64;
                            final OCRResultCallback oCRResultCallback = this.val$callback;
                            final int i2 = this.val$retryCount;
                            handler.postDelayed(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BaiduOCRRecognizer$2$jgnkBswwu0d554gL3-yTcooexjg
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.lambda$onResponse$0$BaiduOCRRecognizer$2(str, oCRResultCallback, i2);
                                }
                            }, BaiduOCRRecognizer.RETRY_DELAY_MS);
                            return;
                        }
                        Log.e(BaiduOCRRecognizer.TAG, "检测到欠费相关错误，不进行重试");
                        String billingTip = BaiduOCRRecognizer.this.getBillingErrorTip();
                        this.val$callback.onError(billingTip);
                        return;
                    }
                    Log.e(BaiduOCRRecognizer.TAG, "OCR响应中没有words_result字段");
                    this.val$callback.onError("百度OCR识别失败: " + jsonResponse.toString());
                    return;
                } catch (Exception e) {
                    Log.e(BaiduOCRRecognizer.TAG, "解析百度OCR响应失败", e);
                    this.val$callback.onError("解析百度OCR响应失败: " + e.getMessage());
                    return;
                }
            }
            Log.e(BaiduOCRRecognizer.TAG, "OCR请求失败，状态码: " + response.code());
            this.val$callback.onError("百度OCR请求失败，状态码: " + response.code());
        }

        public /* synthetic */ void lambda$onResponse$0$BaiduOCRRecognizer$2(String imageBase64, OCRResultCallback callback, int retryCount) {
            BaiduOCRRecognizer.this.executeOCRRequestWithRetry(imageBase64, callback, retryCount + 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldRetry(int errorCode) {
        return errorCode == 18 || errorCode == 19;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isBillingError(int errorCode) {
        return errorCode == 18 || errorCode == 19;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getBillingErrorTip() {
        return "💡 账户余额不足提示：\n\n当前账户欠费0.95元，需要充值才能继续使用OCR服务。\n\n充值步骤：\n1. 登录百度智能云控制台\n2. 进入费用中心\n3. 充值至少0.95元（建议充值10-20元）\n\n费用说明：\n• 通用文字识别：0.002元/次\n• 0.95元可识别约475次\n• 建议充值10-20元用于日常使用";
    }

    private void getAccessToken(final TokenCallback callback) {
        Log.i(TAG, "开始获取访问令牌");
        String url = "https://aip.baidubce.com/oauth/2.0/token?grant_type=client_credentials&client_id=" + this.apiKey + "&client_secret=" + this.secretKey;
        Log.i(TAG, "访问令牌请求URL: " + url);
        Request request = new Request.Builder().url(url).build();
        this.httpClient.newCall(request).enqueue(new Callback() { // from class: com.jiujie.scamqode.ui.main.BaiduOCRRecognizer.3
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException e) {
                Log.e(BaiduOCRRecognizer.TAG, "获取访问令牌失败", e);
                callback.onTokenReceived(null);
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                Log.i(BaiduOCRRecognizer.TAG, "访问令牌响应状态码: " + response.code());
                if (response.isSuccessful()) {
                    String responseBody = response.body().string();
                    Log.i(BaiduOCRRecognizer.TAG, "访问令牌响应内容: " + responseBody);
                    try {
                        JsonObject jsonResponse = JsonParser.parseString(responseBody).getAsJsonObject();
                        String token = jsonResponse.get("access_token").getAsString();
                        Log.i(BaiduOCRRecognizer.TAG, "获取访问令牌成功");
                        callback.onTokenReceived(token);
                        return;
                    } catch (Exception e) {
                        Log.e(BaiduOCRRecognizer.TAG, "解析访问令牌响应失败", e);
                        callback.onTokenReceived(null);
                        return;
                    }
                }
                Log.e(BaiduOCRRecognizer.TAG, "获取访问令牌失败，状态码: " + response.code());
                callback.onTokenReceived(null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getErrorMessage(int errorCode, String errorMsg) {
        switch (errorCode) {
            case 18:
                return "API请求频率限制已达到，可能原因：\n1. 账户欠费（需要充值）\n2. 免费额度已用完\n3. 请求过于频繁\n\n建议：\n• 检查账户余额并充值\n• 等待1-2分钟后重试\n• 避免连续快速拍照";
            case 19:
                return "API调用量超出限制，可能原因：\n1. 账户欠费（需要充值）\n2. 免费额度已用完\n3. 日调用量超限\n\n建议：\n• 检查账户余额并充值\n• 等待明天重置后重试";
            case 100:
                return "API密钥无效，请检查配置";
            case 110:
                return "访问令牌无效或过期，正在重新获取...";
            case 216100:
                return "图片格式不支持，请使用JPG或PNG格式";
            case 216101:
                return "图片大小超出限制，请压缩图片后重试";
            case 216102:
                return "图片内容为空或无法识别";
            case 216200:
                return "图片中未检测到文字内容";
            case 216201:
                return "图片格式错误，请检查：\n1. 图片格式是否为JPG、PNG、BMP\n2. 图片是否损坏或无法读取\n3. 图片大小是否过大\n\n建议：\n• 重新拍照或选择图片\n• 确保图片清晰且格式正确\n• 尝试压缩图片后重试";
            default:
                return "OCR识别失败 (错误码: " + errorCode + "): " + errorMsg;
        }
    }

    private String bitmapToBase64(Bitmap bitmap) {
        try {
            Log.i(TAG, "开始转换图片为Base64");
            if (bitmap == null) {
                Log.e(TAG, "输入Bitmap为空");
                throw new RuntimeException("输入Bitmap为空");
            }
            if (bitmap.isRecycled()) {
                Log.e(TAG, "输入Bitmap已被回收");
                throw new RuntimeException("输入Bitmap已被回收");
            }
            Log.i(TAG, "输入图片尺寸: " + bitmap.getWidth() + "x" + bitmap.getHeight());
            Log.i(TAG, "输入图片配置: " + bitmap.getConfig());
            Bitmap processedBitmap = preprocessImage(bitmap);
            if (processedBitmap == null) {
                Log.e(TAG, "图片预处理失败，processedBitmap为空");
                throw new RuntimeException("图片预处理失败");
            }
            Log.i(TAG, "预处理后图片尺寸: " + processedBitmap.getWidth() + "x" + processedBitmap.getHeight());
            Log.i(TAG, "预处理后图片配置: " + processedBitmap.getConfig());
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            boolean compressResult = processedBitmap.compress(Bitmap.CompressFormat.JPEG, 80, outputStream);
            Log.i(TAG, "图片压缩结果(JPEG-80%): " + compressResult);
            byte[] byteArray = outputStream.toByteArray();
            Log.i(TAG, "压缩后字节数组长度: " + byteArray.length);
            if (byteArray.length > 4194304) {
                Log.w(TAG, "图片过大，重新压缩为70%质量");
                outputStream.reset();
                processedBitmap.compress(Bitmap.CompressFormat.JPEG, 70, outputStream);
                byteArray = outputStream.toByteArray();
                Log.i(TAG, "重新压缩后大小: " + byteArray.length + " bytes");
                if (byteArray.length > 4194304) {
                    Log.w(TAG, "图片仍然过大，压缩为60%质量");
                    outputStream.reset();
                    processedBitmap.compress(Bitmap.CompressFormat.JPEG, 60, outputStream);
                    byteArray = outputStream.toByteArray();
                    Log.i(TAG, "最终压缩后大小: " + byteArray.length + " bytes");
                    if (byteArray.length > 4194304) {
                        Log.w(TAG, "图片仍然过大，压缩为50%质量");
                        outputStream.reset();
                        processedBitmap.compress(Bitmap.CompressFormat.JPEG, 50, outputStream);
                        byteArray = outputStream.toByteArray();
                        Log.i(TAG, "最终压缩后大小: " + byteArray.length + " bytes");
                    }
                }
            }
            if (byteArray.length == 0) {
                Log.e(TAG, "图片数据为空");
                throw new RuntimeException("图片数据为空");
            }
            if (byteArray.length >= 4) {
                String header = String.format("%02X%02X%02X%02X", Integer.valueOf(byteArray[0] & UByte.MAX_VALUE), Integer.valueOf(byteArray[1] & UByte.MAX_VALUE), Integer.valueOf(byteArray[2] & UByte.MAX_VALUE), Integer.valueOf(byteArray[3] & UByte.MAX_VALUE));
                Log.i(TAG, "图片头部信息: " + header);
                if (!isValidImageFormat(byteArray)) {
                    Log.w(TAG, "图片格式不支持，尝试重新生成");
                    byte[] regeneratedData = regenerateImageData(processedBitmap);
                    if (regeneratedData != null && regeneratedData.length > 0) {
                        byteArray = regeneratedData;
                        Log.i(TAG, "重新生成后大小: " + byteArray.length + " bytes");
                        if (byteArray.length >= 4) {
                            String regeneratedHeader = String.format("%02X%02X%02X%02X", Integer.valueOf(byteArray[0] & UByte.MAX_VALUE), Integer.valueOf(byteArray[1] & UByte.MAX_VALUE), Integer.valueOf(byteArray[2] & UByte.MAX_VALUE), Integer.valueOf(byteArray[3] & UByte.MAX_VALUE));
                            Log.i(TAG, "重新生成后头部信息: " + regeneratedHeader);
                            if (!isValidImageFormat(byteArray)) {
                                Log.e(TAG, "重新生成后格式仍然不支持");
                                throw new RuntimeException("图片格式不支持，仅支持jpg/jpeg/png/bmp格式");
                            }
                        }
                    }
                }
                if (byteArray.length >= 4) {
                    String finalHeader = String.format("%02X%02X%02X%02X", Integer.valueOf(byteArray[0] & UByte.MAX_VALUE), Integer.valueOf(byteArray[1] & UByte.MAX_VALUE), Integer.valueOf(byteArray[2] & UByte.MAX_VALUE), Integer.valueOf(byteArray[3] & UByte.MAX_VALUE));
                    Log.i(TAG, "最终图片头部信息: " + finalHeader);
                }
            }
            String base64Result = Base64.encodeToString(byteArray, 2);
            Log.i(TAG, "Base64编码完成，长度: " + base64Result.length());
            try {
                base64Result = URLEncoder.encode(base64Result, "utf-8");
                Log.i(TAG, "URL编码完成，长度: " + base64Result.length());
                return base64Result;
            } catch (Exception urlException) {
                Log.w(TAG, "URL编码失败，使用原始Base64", urlException);
                return base64Result;
            }
        } catch (Exception e) {
            Log.e(TAG, "图片转换失败", e);
            Log.e(TAG, "异常详情: " + e.getClass().getSimpleName() + " - " + e.getMessage());
            e.printStackTrace();
            try {
                Log.i(TAG, "尝试备用压缩方案");
                if (bitmap == null || bitmap.isRecycled()) {
                    Log.e(TAG, "原始Bitmap无效，无法进行备用压缩");
                    throw new RuntimeException("原始Bitmap无效");
                }
                ByteArrayOutputStream outputStream2 = new ByteArrayOutputStream();
                boolean compressResult2 = bitmap.compress(Bitmap.CompressFormat.JPEG, 85, outputStream2);
                Log.i(TAG, "备用压缩结果(JPEG): " + compressResult2);
                byte[] byteArray2 = outputStream2.toByteArray();
                Log.i(TAG, "备用压缩后大小: " + byteArray2.length + " bytes");
                if (byteArray2.length == 0) {
                    Log.e(TAG, "备用压缩结果为空");
                    throw new RuntimeException("备用压缩结果为空");
                }
                String base64Result2 = Base64.encodeToString(byteArray2, 2);
                try {
                    base64Result2 = URLEncoder.encode(base64Result2, "utf-8");
                    Log.i(TAG, "备用方案 - URL编码完成，长度: " + base64Result2.length());
                    return base64Result2;
                } catch (Exception urlException2) {
                    Log.w(TAG, "备用方案 - URL编码失败，使用原始Base64", urlException2);
                    return base64Result2;
                }
            } catch (Exception fallbackException) {
                Log.e(TAG, "备用压缩也失败", fallbackException);
                Log.e(TAG, "备用异常详情: " + fallbackException.getClass().getSimpleName() + " - " + fallbackException.getMessage());
                fallbackException.printStackTrace();
                throw new RuntimeException("图片转换完全失败: " + e.getMessage());
            }
        }
    }

    private byte[] regenerateImageData(Bitmap bitmap) {
        try {
            Log.i(TAG, "重新生成图片数据，确保格式兼容");
            Bitmap.Config config = Bitmap.Config.RGB_565;
            Bitmap cleanBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), config);
            Canvas canvas = new Canvas(cleanBitmap);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            boolean compressResult = cleanBitmap.compress(Bitmap.CompressFormat.JPEG, 70, outputStream);
            Log.i(TAG, "重新生成压缩结果: " + compressResult);
            byte[] byteArray = outputStream.toByteArray();
            Log.i(TAG, "重新生成后大小: " + byteArray.length + " bytes");
            if (cleanBitmap != bitmap) {
                cleanBitmap.recycle();
            }
            return byteArray;
        } catch (Exception e) {
            Log.e(TAG, "重新生成图片数据失败", e);
            return null;
        }
    }

    private String simpleBitmapToBase64(Bitmap bitmap) {
        try {
            Log.i(TAG, "使用简化方案转换图片");
            if (bitmap == null || bitmap.isRecycled()) {
                throw new RuntimeException("Bitmap无效");
            }
            Log.i(TAG, "简化方案 - 图片尺寸: " + bitmap.getWidth() + "x" + bitmap.getHeight());
            Log.i(TAG, "简化方案 - 图片配置: " + bitmap.getConfig());
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            boolean compressResult = bitmap.compress(Bitmap.CompressFormat.JPEG, 80, outputStream);
            Log.i(TAG, "简化方案 - 压缩结果(JPEG-80%): " + compressResult);
            byte[] byteArray = outputStream.toByteArray();
            Log.i(TAG, "简化方案 - 压缩后大小: " + byteArray.length + " bytes");
            if (byteArray.length > 4194304) {
                Log.w(TAG, "简化方案 - 图片过大，重新压缩为70%");
                outputStream.reset();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 70, outputStream);
                byteArray = outputStream.toByteArray();
                Log.i(TAG, "简化方案 - 重新压缩后大小: " + byteArray.length + " bytes");
                if (byteArray.length > 4194304) {
                    Log.w(TAG, "简化方案 - 图片仍然过大，压缩为60%");
                    outputStream.reset();
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 60, outputStream);
                    byteArray = outputStream.toByteArray();
                    Log.i(TAG, "简化方案 - 最终压缩后大小: " + byteArray.length + " bytes");
                }
            }
            if (byteArray.length == 0) {
                throw new RuntimeException("压缩结果为空");
            }
            String base64Result = Base64.encodeToString(byteArray, 2);
            Log.i(TAG, "简化方案 - Base64编码完成，长度: " + base64Result.length());
            try {
                base64Result = URLEncoder.encode(base64Result, "utf-8");
                Log.i(TAG, "简化方案 - URL编码完成，长度: " + base64Result.length());
                return base64Result;
            } catch (Exception urlException) {
                Log.w(TAG, "简化方案 - URL编码失败，使用原始Base64", urlException);
                return base64Result;
            }
        } catch (Exception e) {
            Log.e(TAG, "简化方案也失败", e);
            throw new RuntimeException("简化方案失败: " + e.getMessage());
        }
    }

    private boolean isValidImageFormat(byte[] imageData) {
        if (imageData == null || imageData.length < 4) {
            return false;
        }
        if ((imageData[0] & UByte.MAX_VALUE) == 255 && (imageData[1] & UByte.MAX_VALUE) == 216) {
            Log.i(TAG, "验证通过 - JPEG格式");
            return true;
        }
        if ((imageData[0] & UByte.MAX_VALUE) == 137 && (imageData[1] & UByte.MAX_VALUE) == 80 && (imageData[2] & UByte.MAX_VALUE) == 78 && (imageData[3] & UByte.MAX_VALUE) == 71) {
            Log.i(TAG, "验证通过 - PNG格式");
            return true;
        }
        if ((imageData[0] & UByte.MAX_VALUE) == 66 && (imageData[1] & UByte.MAX_VALUE) == 77) {
            Log.i(TAG, "验证通过 - BMP格式");
            return true;
        }
        Log.w(TAG, "验证失败 - 不支持的图片格式");
        return false;
    }

    private boolean isCompatibleImageFormat(byte[] imageData) {
        if (imageData == null || imageData.length < 4) {
            return false;
        }
        if ((imageData[0] & UByte.MAX_VALUE) == 255 && (imageData[1] & UByte.MAX_VALUE) == 216) {
            Log.i(TAG, "检测到JPEG格式");
            return true;
        }
        if ((imageData[0] & UByte.MAX_VALUE) == 137 && (imageData[1] & UByte.MAX_VALUE) == 80 && (imageData[2] & UByte.MAX_VALUE) == 78 && (imageData[3] & UByte.MAX_VALUE) == 71) {
            Log.i(TAG, "检测到PNG格式");
            return true;
        }
        if ((imageData[0] & UByte.MAX_VALUE) == 66 && (imageData[1] & UByte.MAX_VALUE) == 77) {
            Log.i(TAG, "检测到BMP格式");
            return true;
        }
        Log.w(TAG, "检测到不兼容的图片格式");
        return false;
    }

    private Bitmap preprocessImage(Bitmap originalBitmap) {
        try {
            Log.i(TAG, "开始图片预处理（百度OCR优化版）");
            Log.i(TAG, "原始图片尺寸: " + originalBitmap.getWidth() + "x" + originalBitmap.getHeight());
            Log.i(TAG, "原始图片配置: " + originalBitmap.getConfig());
            int width = originalBitmap.getWidth();
            int height = originalBitmap.getHeight();
            Log.i(TAG, "图片尺寸保持 - 原始: " + width + "x" + height + ", 宽高比: " + String.format("%.2f", Float.valueOf(width / height)));
            Log.i(TAG, "图片尺寸保持不变，只进行格式和压缩优化");
            Log.i(TAG, "强制转换为标准RGB格式，确保百度OCR兼容性");
            Bitmap.Config config = Bitmap.Config.RGB_565;
            Bitmap newBitmap = Bitmap.createBitmap(originalBitmap.getWidth(), originalBitmap.getHeight(), config);
            Canvas canvas = new Canvas(newBitmap);
            canvas.drawBitmap(originalBitmap, 0.0f, 0.0f, (Paint) null);
            if (originalBitmap != originalBitmap) {
                originalBitmap.recycle();
            }
            Log.i(TAG, "RGB格式转换完成: " + newBitmap.getConfig());
            if (!newBitmap.isRecycled()) {
                Log.i(TAG, "图片预处理完成，最终尺寸: " + newBitmap.getWidth() + "x" + newBitmap.getHeight());
                Log.i(TAG, "最终图片配置: " + newBitmap.getConfig());
                return newBitmap;
            }
            Log.e(TAG, "图片已被回收，使用原始图片");
            return originalBitmap;
        } catch (Exception e) {
            Log.e(TAG, "图片预处理失败", e);
            return originalBitmap;
        }
    }

    private DocumentType identifyDocumentType(String text) {
        if (text.contains("XS-CY-")) {
            Log.i(TAG, "根据单据编号识别为商品销售单 (XS-CY-)");
            return DocumentType.PRODUCT_SALES;
        }
        if (text.contains("商品销售单")) {
            Log.i(TAG, "识别到单据类型: 商品销售单");
            return DocumentType.PRODUCT_SALES;
        }
        for (DocumentType type : DocumentType.values()) {
            if (type != DocumentType.UNKNOWN && type != DocumentType.PRODUCT_SALES && text.contains(type.getHeaderText())) {
                Log.i(TAG, "识别到单据类型: " + type.getDisplayName());
                return type;
            }
        }
        if (text.contains("XD-")) {
            Log.i(TAG, "根据单据编号识别为销售订单");
            return DocumentType.SALES_ORDER;
        }
        if (text.contains("QT-")) {
            Log.i(TAG, "根据单据编号识别为其他出库单");
            return DocumentType.OTHER_OUTBOUND;
        }
        if (text.contains("TB-CY-")) {
            Log.i(TAG, "根据单据编号识别为超越调拨单");
            return DocumentType.BEYOND_TRANSFER;
        }
        if (text.contains("TB-")) {
            Log.i(TAG, "根据单据编号识别为调拨单");
            return DocumentType.TRANSFER_ORDER;
        }
        Log.w(TAG, "无法识别单据类型，默认为未知类型");
        return DocumentType.UNKNOWN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String cleanOCRText(String text) {
        String cleanedText;
        if (text == null || text.trim().isEmpty()) {
            return text;
        }
        Log.i(TAG, "开始数据清洗");
        Log.i(TAG, "=== 清洗前的原始文本 ===");
        Log.i(TAG, text);
        DocumentType documentType = identifyDocumentType(text);
        String cleanedText2 = mergeYearFormat(fixCommonOCRErrors(text, documentType));
        switch (AnonymousClass4.$SwitchMap$com$jiujie$scamqode$ui$main$BaiduOCRRecognizer$DocumentType[documentType.ordinal()]) {
            case 1:
            case 2:
                cleanedText = cleanSalesDocument(cleanedText2);
                break;
            case 3:
                Log.i(TAG, "=== 商品销售单清洗前 ===");
                Log.i(TAG, cleanedText2);
                cleanedText = cleanProductSalesDocument(cleanedText2);
                break;
            case 4:
                cleanedText = cleanOtherOutboundDocument(cleanedText2);
                break;
            case 5:
                cleanedText = cleanTransferDocument(cleanedText2);
                break;
            case 6:
                cleanedText = cleanBeyondTransferDocument(cleanedText2);
                break;
            default:
                cleanedText = cleanDefaultDocument(cleanedText2);
                break;
        }
        Log.i(TAG, "=== 清洗后的文本 ===");
        Log.i(TAG, cleanedText);
        return cleanedText;
    }

    /* JADX INFO: renamed from: com.jiujie.scamqode.ui.main.BaiduOCRRecognizer$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$jiujie$scamqode$ui$main$BaiduOCRRecognizer$DocumentType;

        static {
            int[] iArr = new int[DocumentType.values().length];
            $SwitchMap$com$jiujie$scamqode$ui$main$BaiduOCRRecognizer$DocumentType = iArr;
            try {
                iArr[DocumentType.SALES_ORDER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$jiujie$scamqode$ui$main$BaiduOCRRecognizer$DocumentType[DocumentType.SALES_OUTBOUND.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$jiujie$scamqode$ui$main$BaiduOCRRecognizer$DocumentType[DocumentType.PRODUCT_SALES.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$jiujie$scamqode$ui$main$BaiduOCRRecognizer$DocumentType[DocumentType.OTHER_OUTBOUND.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$jiujie$scamqode$ui$main$BaiduOCRRecognizer$DocumentType[DocumentType.TRANSFER_ORDER.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$jiujie$scamqode$ui$main$BaiduOCRRecognizer$DocumentType[DocumentType.BEYOND_TRANSFER.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
        }
    }

    private String cleanSalesDocument(String text) {
        Log.i(TAG, "执行销售单据清洗策略");
        return cleanDocumentByPatterns(text, false, false);
    }

    private String cleanProductSalesDocument(String text) {
        StringBuilder filteredText;
        CharSequence charSequence;
        CharSequence charSequence2;
        String[] patternsToRemove;
        String cleanedText;
        String str;
        StringBuilder filteredText2;
        String str2;
        String str3;
        String str4;
        String str5 = TAG;
        Log.i(TAG, "执行商品销售单清洗策略");
        Log.i(TAG, "原始文本长度: " + text.length());
        String[] patternsToRemove2 = {"订货热线[：:]?\\s*[^\\n\\r]*", "热线[：:]?\\s*[^\\n\\r]*", "附加说明[：:]?\\s*[^\\n\\r]*", "说明[：:]?\\s*[^\\n\\r]*", "转账[，,]?\\s*[^\\n\\r]*", "货到付款[^\\n\\r]*", "开单日期[：:]?\\s*[^\\n\\r]*", "^单据编号[：:]?", "^单据编号[：:]?\\s*", "收货地址[：:]?", "收货人[：:]?", "联系电话[：:]?", "第\\d+页[，,]?共\\d+页", "页码[：:]?", "制单人[：:]?", "经手人[：:]?", "[壹贰叁肆伍陆柒捌玖拾佰仟万亿整]+元整", "[壹贰叁肆伍陆柒捌玖拾佰仟万亿整]+元", "\\d+\\.\\d{2}元", "0\\.00", "发货仓库", "条形码", "商品名称", "编码", "规格", "单位", "数里", "单价", "金额", "赠品", "件数", "^京东-南宁$", "^仓$", "小计", "合计", "审核[：:]?", "发货[：:]?", "送货人[：:]?", "客户签收[：:]?", "^卢琴$", "^黄彬强$", "^否$", "\\(白色联：存根红色联：财务蓝色联：仓库绿色联：回单结算黄色联：客户\\)", "^cy$", "\\d{20,}"};
        String cleanedText2 = text;
        for (String pattern : patternsToRemove2) {
            String beforeClean = cleanedText2;
            cleanedText2 = cleanedText2.replaceAll(pattern, "");
            if (!beforeClean.equals(cleanedText2)) {
                Log.d(TAG, "匹配到模式并移除: " + pattern);
            }
        }
        String cleanedText3 = cleanedText2.replaceAll("\\n\\s*\\n", "\\n").trim();
        String[] lines = cleanedText3.split("\\n");
        StringBuilder filteredText3 = new StringBuilder();
        Set<Integer> customerLines = new HashSet<>();
        Set<Integer> orderNumberLines = new HashSet<>();
        int i = 0;
        while (true) {
            String str6 = "件";
            String str7 = "*";
            if (i >= lines.length) {
                break;
            }
            String trimmedLine = lines[i].trim();
            if (trimmedLine.isEmpty()) {
                patternsToRemove = patternsToRemove2;
                cleanedText = cleanedText3;
                filteredText2 = filteredText3;
                str2 = str5;
            } else {
                patternsToRemove = patternsToRemove2;
                cleanedText = cleanedText3;
                if (trimmedLine.contains("客户")) {
                    filteredText2 = filteredText3;
                    if (trimmedLine.contains("九界")) {
                        str = str5;
                    } else {
                        customerLines.add(Integer.valueOf(i));
                        int j = i + 1;
                        while (true) {
                            str = str5;
                            if (j >= lines.length || j >= i + 4) {
                                break;
                            }
                            String nextLine = lines[j].trim();
                            if (nextLine.isEmpty()) {
                                str3 = str6;
                                str4 = str7;
                            } else {
                                if (nextLine.contains(str6)) {
                                    break;
                                }
                                str3 = str6;
                                if (!nextLine.contains("盒") && !nextLine.contains("ml") && !nextLine.contains(str7) && !nextLine.contains("度") && !nextLine.matches(".*\\d+度.*") && !nextLine.contains("XS-CY-") && !nextLine.contains("XD-") && !nextLine.contains("JT") && !nextLine.contains("编码") && !nextLine.contains("规格") && !nextLine.contains("单价")) {
                                    customerLines.add(Integer.valueOf(j));
                                    str4 = str7;
                                    if (nextLine.length() > 2 && nextLine.length() < 50) {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                            j++;
                            str5 = str;
                            str6 = str3;
                            str7 = str4;
                        }
                    }
                } else {
                    str = str5;
                    filteredText2 = filteredText3;
                }
                if (!trimmedLine.contains("XS-CY-") && !trimmedLine.contains("XD-") && !trimmedLine.contains("QT-") && !trimmedLine.contains("TB-")) {
                    str2 = str;
                } else if (trimmedLine.contains("客户")) {
                    str2 = str;
                } else {
                    orderNumberLines.add(Integer.valueOf(i));
                    str2 = str;
                    Log.i(str2, "标记单据编号行[" + i + "]: " + trimmedLine);
                }
            }
            i++;
            str5 = str2;
            filteredText3 = filteredText2;
            patternsToRemove2 = patternsToRemove;
            cleanedText3 = cleanedText;
        }
        String cleanedText4 = cleanedText3;
        StringBuilder filteredText4 = filteredText3;
        CharSequence charSequence3 = "件";
        CharSequence charSequence4 = "*";
        String str8 = str5;
        int i2 = 0;
        while (i2 < lines.length) {
            String trimmedLine2 = lines[i2].trim();
            if (trimmedLine2.isEmpty()) {
                filteredText = filteredText4;
                charSequence2 = charSequence3;
                charSequence = charSequence4;
            } else if (customerLines.contains(Integer.valueOf(i2))) {
                filteredText = filteredText4;
                filteredText.append(trimmedLine2).append(StringUtils.LF);
                Log.i(str8, "保留客户信息行[" + i2 + "]: " + trimmedLine2);
                charSequence2 = charSequence3;
                charSequence = charSequence4;
            } else {
                filteredText = filteredText4;
                if (orderNumberLines.contains(Integer.valueOf(i2))) {
                    filteredText.append(trimmedLine2).append(StringUtils.LF);
                    Log.i(str8, "保留单据编号行[" + i2 + "]: " + trimmedLine2);
                    charSequence2 = charSequence3;
                    charSequence = charSequence4;
                } else if (trimmedLine2.contains("度") && trimmedLine2.matches(".*\\d+度.*")) {
                    filteredText.append(trimmedLine2).append(StringUtils.LF);
                    Log.i(str8, "保留产品信息: " + trimmedLine2);
                    charSequence2 = charSequence3;
                    charSequence = charSequence4;
                } else {
                    if (trimmedLine2.contains("ml")) {
                        charSequence = charSequence4;
                        if (trimmedLine2.contains(charSequence)) {
                            filteredText.append(trimmedLine2).append(StringUtils.LF);
                            Log.i(str8, "保留规格信息: " + trimmedLine2);
                            charSequence2 = charSequence3;
                        }
                    } else {
                        charSequence = charSequence4;
                    }
                    if (trimmedLine2.matches("^[A-Z]\\d{4,}.*")) {
                        filteredText.append(trimmedLine2).append(StringUtils.LF);
                        Log.i(str8, "保留编码信息: " + trimmedLine2);
                        charSequence2 = charSequence3;
                    } else {
                        charSequence2 = charSequence3;
                        if (trimmedLine2.contains(charSequence2) && !trimmedLine2.contains("价") && !trimmedLine2.contains("量")) {
                            filteredText.append(trimmedLine2).append(StringUtils.LF);
                            Log.i(str8, "保留件数信息: " + trimmedLine2);
                        } else if (trimmedLine2.matches("^\\d+$") && !trimmedLine2.contains(".")) {
                            int num = Integer.parseInt(trimmedLine2);
                            if (num < 1000) {
                                filteredText.append(trimmedLine2).append(StringUtils.LF);
                                Log.i(str8, "保留数量: " + trimmedLine2);
                            }
                        }
                    }
                }
            }
            i2++;
            filteredText4 = filteredText;
            charSequence4 = charSequence;
            charSequence3 = charSequence2;
        }
        String finalCleanedText = filteredText4.toString().trim();
        Log.i(str8, "商品销售单清洗完成");
        Log.i(str8, "原始长度: " + text.length() + " 字符");
        Log.i(str8, "中间清洗后: " + cleanedText4.length() + " 字符");
        Log.i(str8, "最终过滤后: " + finalCleanedText.length() + " 字符");
        Log.i(str8, "=== 清洗后文本内容 ===");
        Log.i(str8, finalCleanedText);
        return finalCleanedText;
    }

    private String cleanOtherOutboundDocument(String text) {
        Log.i(TAG, "执行其他出库单清洗策略（保留备注）");
        return cleanDocumentByPatterns(text, true, false);
    }

    private String cleanTransferDocument(String text) {
        Log.i(TAG, "执行调拨单清洗策略（保留调入仓库）");
        return cleanDocumentByPatterns(text, false, true);
    }

    private String cleanBeyondTransferDocument(String text) {
        Log.i(TAG, "执行超越调拨单清洗策略（使用调拨单方法，不拼接）");
        return cleanDocumentByPatterns(text, false, true);
    }

    private String cleanBeyondTransferByPatterns(String text) {
        Log.i(TAG, "开始超越调拨单专门清洗");
        String[] patternsToRemove = {"调出仓库[：:]?\\s*[^\\n\\r]*", "调出[：:]?\\s*[^\\n\\r]*", "货品编码[：:]?\\s*[^\\n\\r]*", "编码[：:]?\\s*[^\\n\\r]*", "调出单价[：:]?\\s*[^\\n\\r]*", "调入单价[：:]?\\s*[^\\n\\r]*", "第\\d+页，共\\d+页", "第\\d+页共\\d+页", "单据类型[：:]?\\s*[^\\n\\r]*", "同价调拨", "超越", "日期[：:]?\\s*[^\\n\\r]*", "单号[：:]?\\s*[^\\n\\r]*", "调入仓库[：:]?\\s*[^\\n\\r]*", "物流码[：:]?\\s*[^\\n\\r]*", "规格[：:]?\\s*[^\\n\\r]*", "单位[：:]?\\s*[^\\n\\r]*", "数里[：:]?\\s*[^\\n\\r]*", "件数[：:]?\\s*[^\\n\\r]*", "合计[：:]?\\s*[^\\n\\r]*", "配送[：:]?\\s*[^\\n\\r]*", "\\d{4}-\\d{1,2}-\\d{1,2}", "^[\\u4e00-\\u9fa5]{2,4}$", "审核人[：:]?\\s*[^\\n\\r]*", "审核[：:]?\\s*[^\\n\\r]*", "发货[：:]?\\s*[^\\n\\r]*", "发货人[：:]?\\s*[^\\n\\r]*", "送货人[：:]?\\s*[^\\n\\r]*", "送货[：:]?\\s*[^\\n\\r]*", "经手人[：:]?\\s*[^\\n\\r]*", "经手[：:]?\\s*[^\\n\\r]*", "客户签收[：:]?\\s*[^\\n\\r]*", "签收[：:]?\\s*[^\\n\\r]*", "联系人[：:]?\\s*[^\\n\\r]*", "联系[：:]?\\s*[^\\n\\r]*", "单据日期[：:]?\\s*[^\\n\\r]*", "制单人[：:]?\\s*[^\\n\\r]*", "制单[：:]?\\s*[^\\n\\r]*", "业务员[：:]?\\s*[^\\n\\r]*", "业务[：:]?\\s*[^\\n\\r]*", "告知[：:]?\\s*[^\\n\\r]*", "高端白酒[：:]?\\s*[^\\n\\r]*", "概不退换[：:]?\\s*[^\\n\\r]*", "验货[：:]?\\s*[^\\n\\r]*", "已结款[：:]?\\s*[^\\n\\r]*", "点前送到[：:]?\\s*[^\\n\\r]*", "第\\d+页共\\d+页", "京东-南宁", "京东-南宁仓", "\\d+\\.\\d{2}(?![件瓶盒])", "[零一二三四五六七八九十百千万亿]+元整", "^\\d+$", "\\d+\\.\\d{2}$", "[零一二三四五六七八九十百千万亿]+元"};
        String[] lines = text.split("\\n");
        StringBuilder result = new StringBuilder();
        for (String line : lines) {
            String trimmedLine = line.trim();
            if (!trimmedLine.isEmpty()) {
                boolean shouldRemove = false;
                if (trimmedLine.matches(".*TB-.*") || trimmedLine.matches(".*XD-.*") || trimmedLine.matches(".*XS-CY-.*") || trimmedLine.matches(".*QT-.*")) {
                    Log.i(TAG, "保留单据编号: " + trimmedLine);
                    shouldRemove = false;
                } else if (trimmedLine.contains("京东") && trimmedLine.contains("仓")) {
                    Log.i(TAG, "保留调入仓库值: " + trimmedLine);
                    shouldRemove = false;
                } else {
                    for (String pattern : patternsToRemove) {
                        if (trimmedLine.matches(pattern)) {
                            shouldRemove = true;
                            Log.i(TAG, "移除行（模式匹配）: " + trimmedLine);
                            break;
                        }
                    }
                    if (!shouldRemove && (trimmedLine.contains("审核人") || trimmedLine.contains("发货") || trimmedLine.contains("送货人") || trimmedLine.contains("经手人") || trimmedLine.contains("客户签收") || trimmedLine.contains("联系人") || trimmedLine.contains("单据日期") || trimmedLine.contains("制单人") || trimmedLine.contains("业务员") || trimmedLine.contains("告知") || trimmedLine.contains("高端白酒") || trimmedLine.contains("概不退换") || trimmedLine.contains("验货") || trimmedLine.contains("已结款") || trimmedLine.contains("点前送到") || trimmedLine.contains("调出仓库") || trimmedLine.contains("货品编码") || trimmedLine.contains("调出单价") || trimmedLine.contains("调入单价") || trimmedLine.contains("单据类型") || trimmedLine.contains("同价调拨") || trimmedLine.contains("超越") || trimmedLine.contains("日期") || trimmedLine.contains("单号") || trimmedLine.contains("调入仓库") || trimmedLine.contains("物流码") || trimmedLine.contains("规格") || trimmedLine.contains("单位") || trimmedLine.contains("数里") || trimmedLine.contains("件数") || trimmedLine.contains("合计") || trimmedLine.contains("配送") || trimmedLine.matches("第\\d+页，共\\d+页") || trimmedLine.matches("第\\d+页共\\d+页") || trimmedLine.matches("\\d{4}-\\d{1,2}-\\d{1,2}") || trimmedLine.matches("^[\\u4e00-\\u9fa5]{2,4}$"))) {
                        shouldRemove = true;
                        Log.i(TAG, "移除行（字段匹配）: " + trimmedLine);
                    }
                }
                if (!shouldRemove) {
                    if (trimmedLine.contains("品名") || trimmedLine.contains("商品") || trimmedLine.contains("名称")) {
                        if (!trimmedLine.contains("度")) {
                            Log.i(TAG, "移除产品名称行（不包含度字）: " + trimmedLine);
                        } else {
                            result.append(trimmedLine).append("\\n");
                            Log.i(TAG, "保留产品名称行（包含度字）: " + trimmedLine);
                        }
                    } else if (!trimmedLine.contains("度") || !trimmedLine.matches(".*\\d+度.*")) {
                        result.append(trimmedLine).append("\\n");
                    } else {
                        result.append(trimmedLine).append("\\n");
                        Log.i(TAG, "保留带'度'的产品行（直接匹配）: " + trimmedLine);
                    }
                }
            }
        }
        String finalResult = mergeProductNames(result.toString().trim());
        Log.i(TAG, "超越调拨单清洗完成，原始长度: " + text.length() + ", 清洗后长度: " + finalResult.length());
        return finalResult;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c6 A[Catch: Exception -> 0x0101, TryCatch #0 {Exception -> 0x0101, blocks: (B:3:0x0004, B:4:0x0015, B:6:0x0018, B:9:0x0027, B:37:0x00cd, B:10:0x002c, B:12:0x0034, B:14:0x003c, B:16:0x0044, B:18:0x004a, B:20:0x004f, B:22:0x005d, B:24:0x0065, B:26:0x006d, B:28:0x007b, B:35:0x008b, B:36:0x00c6, B:38:0x00d0), top: B:43:0x0004 }] */
    private String mergeProductNamesConservative(String text) {
        try {
            Log.i(TAG, "开始保守商品名称拼接");
            String[] lines = text.split("\\n");
            StringBuilder result = new StringBuilder();
            int i = 0;
            while (i < lines.length) {
                String line = lines[i].trim();
                if (line.isEmpty()) {
                    result.append(StringUtils.LF);
                } else if (line.contains("度") && line.matches(".*\\d+度.*") && line.contains("（") && !line.contains("）") && i + 1 < lines.length) {
                    String nextLine = lines[i + 1].trim();
                    if (nextLine.contains("）") && (nextLine.contains("ml") || nextLine.contains("*"))) {
                        boolean hasCode = nextLine.matches(".*[A-Z]\\d+.*");
                        boolean hasQuantity = nextLine.contains("件") || nextLine.contains("盒");
                        if (!hasCode && !hasQuantity) {
                            String mergedLine = line + nextLine;
                            result.append(mergedLine).append(StringUtils.LF);
                            Log.i(TAG, "保守拼接: " + line + " + " + nextLine);
                            i++;
                        } else {
                            result.append(line).append(StringUtils.LF);
                        }
                    } else {
                        result.append(line).append(StringUtils.LF);
                    }
                } else {
                    result.append(line).append(StringUtils.LF);
                }
                i++;
            }
            String mergedText = result.toString().trim();
            Log.i(TAG, "保守拼接完成，原始长度: " + text.length() + ", 拼接后长度: " + mergedText.length());
            return mergedText;
        } catch (Exception e) {
            Log.e(TAG, "保守商品名称拼接失败", e);
            return text;
        }
    }

    private String mergeProductNamesIfNeeded(String text) {
        try {
            Log.i(TAG, "开始智能商品名称拼接");
            String[] lines = text.split("\\n");
            StringBuilder result = new StringBuilder();
            int i = 0;
            while (i < lines.length) {
                String line = lines[i].trim();
                if (line.isEmpty()) {
                    result.append(StringUtils.LF);
                } else if (line.contains("度")) {
                    result.append(line);
                    boolean hasSpec = line.contains("ml") || line.contains("*") || line.contains("L");
                    if (!hasSpec && i + 1 < lines.length) {
                        String nextLine = lines[i + 1].trim();
                        if (nextLine.contains("ml") || nextLine.contains("*") || nextLine.contains("L")) {
                            boolean hasCode = nextLine.matches(".*[A-Z]\\d+.*");
                            boolean hasQuantity = nextLine.contains("件") || nextLine.contains("盒");
                            if (!hasCode && !hasQuantity) {
                                result.append(nextLine);
                                i++;
                                Log.i(TAG, "智能拼接: " + line + " + " + nextLine);
                            }
                        }
                    }
                    result.append(StringUtils.LF);
                } else {
                    result.append(line).append(StringUtils.LF);
                }
                i++;
            }
            String mergedText = result.toString().trim();
            Log.i(TAG, "智能拼接完成，原始长度: " + text.length() + ", 拼接后长度: " + mergedText.length());
            return mergedText;
        } catch (Exception e) {
            Log.e(TAG, "智能商品名称拼接失败", e);
            return text;
        }
    }

    private String mergeProductNamesSimple(String text) {
        try {
            Log.i(TAG, "开始简单商品名称拼接");
            String[] lines = text.split("\\n");
            StringBuilder result = new StringBuilder();
            int i = 0;
            while (i < lines.length) {
                String line = lines[i].trim();
                if (line.isEmpty()) {
                    result.append(StringUtils.LF);
                } else if (line.contains("度")) {
                    result.append(line);
                    if (i + 1 < lines.length) {
                        String nextLine = lines[i + 1].trim();
                        if ((nextLine.contains("ml") || nextLine.contains("*") || nextLine.contains("L")) && !nextLine.matches(".*[A-Z]\\d+.*") && !nextLine.contains("件") && !nextLine.contains("盒") && !nextLine.equals("盒") && !nextLine.matches("\\d+件\\d+盒")) {
                            result.append(nextLine);
                            i++;
                        }
                    }
                    result.append(StringUtils.LF);
                } else {
                    result.append(line).append(StringUtils.LF);
                }
                i++;
            }
            String mergedText = result.toString().trim();
            Log.i(TAG, "简单拼接完成，原始长度: " + text.length() + ", 拼接后长度: " + mergedText.length());
            return mergedText;
        } catch (Exception e) {
            Log.e(TAG, "简单商品名称拼接失败", e);
            return text;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0098  */
    private String mergeProductNames(String text) {
        Log.i(TAG, "开始合并商品品名");
        String[] lines = text.split("\\n");
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < lines.length) {
            String line = lines[i].trim();
            if (!line.isEmpty()) {
                if (!line.contains("度") || !line.matches(".*\\d+度.*") || !line.contains("（") || line.contains("）") || i + 1 >= lines.length) {
                    result.append(line).append("\\n");
                } else {
                    String nextLine = lines[i + 1].trim();
                    if (!nextLine.contains("）") || (!nextLine.contains("ml") && !nextLine.contains("*"))) {
                        result.append(line).append("\\n");
                    } else {
                        String mergedLine = line + nextLine;
                        result.append(mergedLine).append("\\n");
                        Log.i(TAG, "合并换行分割的商品品名: " + mergedLine);
                        i++;
                    }
                }
            }
            i++;
        }
        String mergedResult = result.toString().trim();
        Log.i(TAG, "商品品名合并完成");
        return mergedResult;
    }

    private String cleanDefaultDocument(String text) {
        Log.i(TAG, "执行默认清洗策略");
        return cleanDocumentByPatterns(text, false, false);
    }

    private String cleanDocumentByPatterns(String text, boolean preserveRemark, boolean preserveWarehouse) {
        Log.i(TAG, "开始根据模式清洗文档，保留备注: " + preserveRemark + ", 保留仓库: " + preserveWarehouse);
        String[] patternsToRemove = {"审核人[：:]?\\s*[^\\n\\r]*", "审核[：:]?\\s*[^\\n\\r]*", "发货[：:]?\\s*[^\\n\\r]*", "发货人[：:]?\\s*[^\\n\\r]*", "送货人[：:]?\\s*[^\\n\\r]*", "送货[：:]?\\s*[^\\n\\r]*", "经手人[：:]?\\s*[^\\n\\r]*", "经手[：:]?\\s*[^\\n\\r]*", "客户签收[：:]?\\s*[^\\n\\r]*", "签收[：:]?\\s*[^\\n\\r]*", "联系人[：:]?\\s*[^\\n\\r]*", "联系[：:]?\\s*[^\\n\\r]*", "单据日期[：:]?\\s*[^\\n\\r]*", "单据日期[：:]?\\s*\\d{4}-\\d{1,2}-\\d{1,2}", "日期[：:]?\\s*\\d{4}-\\d{1,2}-\\d{1,2}", "仓库[：:]?\\s*[^\\n\\r]*", "仓库[：:]?\\s*京东[^\\n\\r]*", "制单人[：:]?\\s*[^\\n\\r]*", "制单[：:]?\\s*[^\\n\\r]*", "业务员[：:]?\\s*[^\\n\\r]*", "业务[：:]?\\s*[^\\n\\r]*", "备注[：:]?\\s*[^\\n\\r]*", "备注：已结款[^\\n\\r]*", "\\d{4}\\.\\d{1,2}\\.\\d{1,2}", "\\d{4}-\\d{1,2}-\\d{1,2}(?!.*XD)(?!.*XS-CY)", "\\d{4}/\\d{1,2}/\\d{1,2}", "告知[：:]?\\s*[^\\n\\r]*", "高端白酒一经售出[^\\n\\r]*", "概不退换[^\\n\\r]*", "当场验货[^\\n\\r]*", "验货无误后[^\\n\\r]*", "已结款[，,]?\\s*\\d{20,}", "上午\\d{1,2}点前送到", "下午\\d{1,2}点前送到", "\\d{1,2}点前送到", "^[\\u4e00-\\u9fa5]{1,3}$", "第\\d+页共\\d+页", "京东-南宁", "京东-南宁仓", "\\d+\\.\\d{2}(?![件瓶盒])", "[零一二三四五六七八九十百千万亿整]+元整", "[壹贰叁肆伍陆柒捌玖拾]+[零壹贰叁肆伍陆柒捌玖拾佰仟万亿]+元整", "[壹贰叁肆伍陆柒捌玖拾佰仟万亿零]+元整", "^\\d+$", "\\d+\\.\\d{2}$", "[零一二三四五六七八九十百千万亿整]+元", "^[\\u4e00-\\u9fa5]{1,2}\\d{4,}$", "出库类别[：:]?\\s*[^\\n\\r]*", "配送[：:]?\\s*[^\\n\\r]*", "存货编码[：:]?\\s*[^\\n\\r]*", "规格型号[：:]?\\s*[^\\n\\r]*", "计量单位[：:]?\\s*[^\\n\\r]*"};
        String cleanedText = mergeYearFormat(text);
        String[] lines = cleanedText.split("\\n");
        StringBuilder result = new StringBuilder();
        boolean isOtherOutboundOrder = cleanedText.contains("QT-");
        boolean isTransferOrder = cleanedText.contains("TB-");
        Log.i(TAG, "是否其他出库单: " + isOtherOutboundOrder);
        Log.i(TAG, "是否调拨单: " + isTransferOrder);
        for (int lineIdx = 0; lineIdx < lines.length; lineIdx++) {
            String line = lines[lineIdx];
            String trimmedLine = line.trim();
            if (!trimmedLine.isEmpty()) {
                Log.d(TAG, "处理第" + lineIdx + "行: [" + trimmedLine + "]");
                boolean shouldRemove = false;
                if (trimmedLine.matches(".*XD-.*") || trimmedLine.matches(".*XS-CY-.*")) {
                    Log.i(TAG, "保留销售订单号: " + trimmedLine);
                    shouldRemove = false;
                } else if (isOtherOutboundOrder && trimmedLine.contains("备注")) {
                    Log.i(TAG, "保留其他出库单备注信息: " + trimmedLine);
                    shouldRemove = false;
                } else if (isTransferOrder && trimmedLine.contains("调入仓库")) {
                    Log.i(TAG, "保留调拨单调入仓库信息: " + trimmedLine);
                    shouldRemove = false;
                } else {
                    for (String pattern : patternsToRemove) {
                        if (trimmedLine.matches(pattern)) {
                            shouldRemove = true;
                            Log.i(TAG, "移除行（模式匹配: " + pattern + "）: " + trimmedLine);
                            break;
                        }
                    }
                    if (!shouldRemove && (trimmedLine.contains("审核人") || trimmedLine.contains("发货") || trimmedLine.contains("送货人") || trimmedLine.contains("经手人") || trimmedLine.contains("客户签收") || trimmedLine.contains("联系人") || trimmedLine.contains("单据日期") || trimmedLine.contains("制单人") || trimmedLine.contains("业务员") || trimmedLine.contains("告知") || trimmedLine.contains("高端白酒") || trimmedLine.contains("概不退换") || trimmedLine.contains("验货") || trimmedLine.contains("已结款") || trimmedLine.contains("点前送到"))) {
                        shouldRemove = true;
                        Log.i(TAG, "移除行（关键字匹配）: " + trimmedLine);
                    }
                    if (!isTransferOrder && trimmedLine.contains("仓库")) {
                        Log.i(TAG, "移除仓库行: " + trimmedLine);
                        shouldRemove = true;
                    }
                    if (!isOtherOutboundOrder && trimmedLine.contains("备注")) {
                        shouldRemove = true;
                        Log.i(TAG, "移除备注行: " + trimmedLine);
                    }
                }
                if (!shouldRemove) {
                    if (trimmedLine.contains("品名") || trimmedLine.contains("商品") || trimmedLine.contains("名称")) {
                        if (trimmedLine.contains("度")) {
                            result.append(trimmedLine).append(StringUtils.LF);
                            Log.i(TAG, "保留产品名称行（包含度字）: " + trimmedLine);
                        } else {
                            Log.i(TAG, "移除产品名称行（不包含度字）: " + trimmedLine);
                        }
                    } else if (trimmedLine.contains("度") && trimmedLine.matches(".*\\d+度.*")) {
                        result.append(trimmedLine).append(StringUtils.LF);
                        Log.i(TAG, "保留带'度'的产品行（直接匹配）: " + trimmedLine);
                    } else {
                        result.append(trimmedLine).append(StringUtils.LF);
                        Log.d(TAG, "保留其他行: " + trimmedLine);
                    }
                }
            }
        }
        String finalResult = removeContentAfterChineseAmount(result.toString().trim());
        Log.i(TAG, "数据清洗完成，原始长度: " + text.length() + ", 清洗后长度: " + finalResult.length());
        return finalResult;
    }

    private String fixCommonOCRErrors(String text, DocumentType documentType) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        if (documentType == DocumentType.PRODUCT_SALES) {
            String[] lines = text.split("\\n");
            StringBuilder fixedText = new StringBuilder();
            for (String line : lines) {
                if (line.contains("茅台王子")) {
                    String fixedLine = line.replace("63度", "53度");
                    if (!fixedLine.equals(line)) {
                        Log.i(TAG, "修正茅台王子度数: " + line + " -> " + fixedLine);
                    }
                    fixedText.append(fixedLine).append(StringUtils.LF);
                } else {
                    fixedText.append(line).append(StringUtils.LF);
                }
            }
            text = fixedText.toString();
            if (text.contains("茅台王子") && text.contains("53度")) {
                Log.i(TAG, "已修正茅台王子度数识别错误");
            }
        }
        return text;
    }

    private String mergeYearFormat(String text) {
        String text2 = text.replaceAll("【\\s*\\n\\s*", "【").replaceAll("\\s*\\n\\s*】", "】").replaceAll("(【[^】]*)\\n(\\d{4}】)", "$1$2");
        Log.i(TAG, "年份格式处理完成");
        return text2;
    }

    private String removeContentAfterChineseAmount(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        String[] lines = text.split("\\n");
        StringBuilder result = new StringBuilder();
        Pattern.compile(".*[零一二三四五六七八九十百千万亿壹贰叁肆伍陆柒捌玖拾佰仟万]+[零一二三四五六七八九十百千万亿壹贰叁肆伍陆柒捌玖拾佰仟万]+元.*");
        for (String line : lines) {
            String trimmedLine = line.trim();
            if (!trimmedLine.matches(".*ml.*") && !trimmedLine.matches(".*度.*") && trimmedLine.matches(".*[零一二三四五六七八九十百千万亿壹贰叁肆伍陆柒捌玖拾佰仟万]{2,}.*[元整]{1,}.*")) {
                Log.i(TAG, "检测到大写金额，移除该行及后续内容: " + trimmedLine);
                break;
            }
            if (0 == 0) {
                result.append(trimmedLine).append(StringUtils.LF);
            }
        }
        String finalText = result.toString().trim();
        if (!finalText.equals(text.trim())) {
            Log.i(TAG, "已移除大写金额后的内容");
        }
        return finalText;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public OrderInfo extractOrderInfoFromText(String originalText, String cleanedText) {
        OrderInfo orderInfo = new OrderInfo();
        try {
            Log.i(TAG, "开始解析订单信息");
            Log.i(TAG, "原始文本（前500字符）: " + originalText.substring(0, Math.min(500, originalText.length())));
            Log.i(TAG, "清洗后文本（前500字符）: " + cleanedText.substring(0, Math.min(500, cleanedText.length())));
            orderInfo.orderNumber = extractOrderNumber(originalText);
            Log.i(TAG, "提取到订单号: " + orderInfo.orderNumber);
            orderInfo.customerName = extractCustomerName(originalText);
            Log.i(TAG, "提取到客户名: " + orderInfo.customerName);
            orderInfo.products = extractProductInfo(cleanedText);
            Log.i(TAG, "提取到产品数量: " + orderInfo.products.size());
            if (!orderInfo.products.isEmpty()) {
                ProductInfo firstProduct = orderInfo.products.get(0);
                orderInfo.productName = firstProduct.productName;
                orderInfo.pieceCount = firstProduct.pieceCount;
            }
            Log.i(TAG, "订单信息解析完成: " + orderInfo.toString());
        } catch (Exception e) {
            Log.e(TAG, "解析订单信息失败", e);
        }
        return orderInfo;
    }

    private String extractOrderNumber(String text) {
        Pattern pattern = Pattern.compile("(XD-[A-Za-z0-9-]+)");
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            String orderNumber = matcher.group(1).trim();
            Log.i(TAG, "找到销售订单号(XD): " + orderNumber);
            return orderNumber;
        }
        Pattern pattern2 = Pattern.compile("(XS-CY-[A-Za-z0-9-]+)");
        Matcher matcher2 = pattern2.matcher(text);
        if (matcher2.find()) {
            String orderNumber2 = matcher2.group(1).trim();
            Log.i(TAG, "找到销售订单号(XS-CY): " + orderNumber2);
            return orderNumber2;
        }
        Pattern pattern3 = Pattern.compile("订单[号]?[:：]?\\s*([A-Za-z0-9-]+)");
        Matcher matcher3 = pattern3.matcher(text);
        if (matcher3.find()) {
            String orderNumber3 = matcher3.group(1).trim();
            Log.i(TAG, "找到订单号(订单格式): " + orderNumber3);
            return orderNumber3;
        }
        Pattern pattern4 = Pattern.compile("(TB-[A-Za-z0-9-]+)");
        Matcher matcher4 = pattern4.matcher(text);
        if (matcher4.find()) {
            String orderNumber4 = matcher4.group(1).trim();
            Log.i(TAG, "找到调拨单号(TB): " + orderNumber4);
            return orderNumber4;
        }
        Pattern pattern5 = Pattern.compile("(QT-[A-Za-z0-9-]+)");
        Matcher matcher5 = pattern5.matcher(text);
        if (matcher5.find()) {
            String orderNumber5 = matcher5.group(1).trim();
            Log.i(TAG, "找到其他出库单号(QT): " + orderNumber5);
            return orderNumber5;
        }
        Pattern pattern6 = Pattern.compile("销售单号[:：]?\\s*([A-Za-z0-9-]+)");
        Matcher matcher6 = pattern6.matcher(text);
        if (matcher6.find()) {
            String orderNumber6 = matcher6.group(1).trim();
            Log.i(TAG, "找到销售单号: " + orderNumber6);
            return orderNumber6;
        }
        Pattern pattern7 = Pattern.compile("单据编号[:：]?\\s*([A-Za-z0-9-]+)");
        Matcher matcher7 = pattern7.matcher(text);
        if (matcher7.find()) {
            String orderNumber7 = matcher7.group(1).trim();
            Log.i(TAG, "找到单据编号: " + orderNumber7);
            return orderNumber7;
        }
        Pattern pattern8 = Pattern.compile("\\b(\\d{6,})\\b");
        Matcher matcher8 = pattern8.matcher(text);
        if (matcher8.find()) {
            String orderNumber8 = matcher8.group(1).trim();
            Log.i(TAG, "找到数字订单号: " + orderNumber8);
            return orderNumber8;
        }
        Log.w(TAG, "未找到任何订单号");
        return "";
    }

    private String extractCustomerName(String text) {
        if (text.contains("TB-CY-")) {
            String warehouseFromTransfer = extractWarehouseFromTransfer(text);
            if (!warehouseFromTransfer.isEmpty()) {
                Log.i(TAG, "从超越调拨单调入仓库中提取到仓库信息: " + warehouseFromTransfer);
                return warehouseFromTransfer;
            }
        }
        if (text.contains("TB-") && !text.contains("TB-CY-")) {
            String warehouseFromTransfer2 = extractWarehouseFromTransfer(text);
            if (!warehouseFromTransfer2.isEmpty()) {
                Log.i(TAG, "从调拨单调入仓库中提取到仓库信息: " + warehouseFromTransfer2);
                return warehouseFromTransfer2;
            }
        }
        if (text.contains("QT-")) {
            String customerFromRemark = extractCustomerFromRemark(text);
            if (!customerFromRemark.isEmpty()) {
                Log.i(TAG, "从备注中提取到客户信息: " + customerFromRemark);
                return customerFromRemark;
            }
        }
        if (text.contains("商品销售单") || text.contains("XS-CY-")) {
            Log.i(TAG, "检测到商品销售单，开始提取客户信息");
            String customerFromProductSales = extractCustomerFromProductSales(text);
            if (!customerFromProductSales.isEmpty()) {
                Log.i(TAG, "从商品销售单提取到客户信息: " + customerFromProductSales);
                return customerFromProductSales;
            }
        }
        Pattern pattern = Pattern.compile("[客户喜户][:：]\\s*([^\\s\\n]+)");
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            String customerName = matcher.group(1).trim();
            if (!customerName.contains("广西九界贸易有限公司")) {
                Log.i(TAG, "从客户模式提取到客户信息: " + customerName);
                return customerName;
            }
        }
        Pattern pattern2 = Pattern.compile("户[:：]\\s*([^\\s\\n]+)");
        Matcher matcher2 = pattern2.matcher(text);
        if (matcher2.find()) {
            String customerName2 = matcher2.group(1).trim();
            if (!customerName2.contains("广西九界贸易有限公司")) {
                Log.i(TAG, "从备用模式提取到客户信息: " + customerName2);
                return customerName2;
            }
        }
        Log.w(TAG, "未找到客户信息，文本内容: " + text);
        return "";
    }

    private String extractCustomerFromProductSales(String text) {
        String str;
        String str2;
        String str3 = text;
        String str4 = "";
        String str5 = TAG;
        try {
            Log.i(TAG, "开始从商品销售单提取客户信息");
            String[] lines = str3.split("\\n");
            int i = 0;
            while (true) {
                str = str4;
                String str6 = "度";
                if (i < lines.length) {
                    try {
                        String line = lines[i].trim();
                        String str7 = str5;
                        try {
                            if (line.contains("客户") && !line.contains("九界")) {
                                if (i + 1 < lines.length) {
                                    String customerName = lines[i + 1].trim();
                                    if (!customerName.isEmpty() && !customerName.contains("广西九界贸易有限公司") && !customerName.contains("件") && !customerName.contains("盒") && !customerName.contains("ml") && !customerName.contains("*") && !customerName.contains("度") && !customerName.contains("XS-CY-") && !customerName.contains("XD-") && !customerName.contains("编码") && !customerName.contains("规格") && !customerName.contains("单价") && !customerName.matches(".*\\d+度.*")) {
                                        try {
                                            Log.i(str7, "从客户字段下一行找到客户信息: " + customerName);
                                            return customerName;
                                        } catch (Exception e) {
                                            e = e;
                                            str2 = str7;
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i++;
                            str3 = text;
                            str5 = str7;
                            str4 = str;
                        } catch (Exception e2) {
                            e = e2;
                            str2 = str7;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        str2 = str5;
                    }
                } else {
                    String str8 = str5;
                    boolean foundProductInfo = false;
                    int i2 = 0;
                    while (true) {
                        str2 = str8;
                        if (i2 < lines.length) {
                            try {
                                String line2 = lines[i2].trim();
                                if (line2.contains(str6) && line2.matches(".*\\d+度.*")) {
                                    foundProductInfo = true;
                                } else if (foundProductInfo && !line2.isEmpty() && !line2.contains("件") && !line2.contains("盒") && !line2.contains("ml") && !line2.contains("*") && !line2.contains(str6) && !line2.contains("XS-CY-") && !line2.contains("XD-") && !line2.contains("编码") && !line2.contains("规格") && !line2.contains("单价") && !line2.matches(".*\\d+度.*") && !line2.contains("广西九界贸易有限公司") && line2.length() < 100) {
                                    Log.i(str2, "从商品销售单表格下方找到客户信息: " + line2);
                                    return line2;
                                }
                                try {
                                    i2++;
                                    str8 = str2;
                                    lines = lines;
                                    str6 = str6;
                                } catch (Exception e4) {
                                    e = e4;
                                }
                            } catch (Exception e5) {
                                e = e5;
                                str2 = str2;
                            }
                        } else {
                            str2 = str2;
                            Pattern pattern = Pattern.compile("客户\\s*([^\\n\\r]+)");
                            try {
                                Matcher matcher = pattern.matcher(text);
                                if (matcher.find()) {
                                    String customerName2 = matcher.group(1).trim();
                                    if (!customerName2.contains("广西九界贸易有限公司")) {
                                        Log.i(str2, "从客户字段找到客户信息: " + customerName2);
                                        return customerName2;
                                    }
                                }
                                Log.w(str2, "未从商品销售单中找到客户信息");
                                return str;
                            } catch (Exception e6) {
                                e = e6;
                            }
                        }
                    }
                }
                Log.e(str2, "从商品销售单中提取客户信息失败", e);
                return str;
            }
        } catch (Exception e7) {
            e = e7;
            str = str4;
        }
    }

    private String extractWarehouseFromTransfer(String text) {
        try {
            Pattern pattern = Pattern.compile("调入仓库[:：]\\s*([^\\n\\r\\s]+)");
            Matcher matcher = pattern.matcher(text);
            if (matcher.find()) {
                String warehouse = matcher.group(1).trim();
                Log.i(TAG, "找到调入仓库信息: " + warehouse);
                return warehouse;
            }
            String[] lines = text.split("\\n");
            for (int i = 0; i < lines.length; i++) {
                String line = lines[i].trim();
                if (line.contains("调入仓库") && i + 1 < lines.length) {
                    String customerName = lines[i + 1].trim();
                    if (!customerName.isEmpty()) {
                        Log.i(TAG, "从调入仓库下一行找到客户名称: " + customerName);
                        return customerName;
                    }
                }
            }
            Log.w(TAG, "未找到调入仓库信息");
            return "";
        } catch (Exception e) {
            Log.e(TAG, "从调拨单中提取仓库信息失败", e);
            return "";
        }
    }

    private String extractCustomerFromRemark(String text) {
        try {
            Pattern pattern = Pattern.compile("备注[:：]\\s*([^\\n\\r]+)");
            Matcher matcher = pattern.matcher(text);
            if (matcher.find()) {
                String remark = matcher.group(1).trim();
                Log.i(TAG, "找到备注信息: " + remark);
                Log.i(TAG, "从备注中提取到完整信息: " + remark);
                return remark;
            }
            Log.w(TAG, "未找到备注信息");
            return "";
        } catch (Exception e) {
            Log.e(TAG, "从备注中提取客户信息失败", e);
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x055d A[Catch: Exception -> 0x05c4, LOOP:5: B:105:0x0557->B:107:0x055d, LOOP_END, TryCatch #4 {Exception -> 0x05c4, blocks: (B:108:0x05a2, B:104:0x0536, B:105:0x0557, B:107:0x055d), top: B:125:0x0536 }] */
    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0111 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0526 A[EDGE_INSN: B:130:0x0526->B:101:0x0526 BREAK  A[LOOP:1: B:34:0x0109->B:98:0x050c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x005e A[Catch: Exception -> 0x0027, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0027, blocks: (B:5:0x001c, B:16:0x005e, B:20:0x0093, B:22:0x00a2, B:25:0x00b2, B:27:0x00b8, B:28:0x00bd, B:31:0x00ce, B:40:0x0136, B:42:0x0142, B:46:0x014e, B:55:0x01f5, B:57:0x0211, B:58:0x0227, B:64:0x02de, B:66:0x02e4, B:69:0x031b, B:70:0x0340, B:71:0x0368, B:74:0x0384), top: B:122:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0093 A[Catch: Exception -> 0x0027, TRY_ENTER, TryCatch #2 {Exception -> 0x0027, blocks: (B:5:0x001c, B:16:0x005e, B:20:0x0093, B:22:0x00a2, B:25:0x00b2, B:27:0x00b8, B:28:0x00bd, B:31:0x00ce, B:40:0x0136, B:42:0x0142, B:46:0x014e, B:55:0x01f5, B:57:0x0211, B:58:0x0227, B:64:0x02de, B:66:0x02e4, B:69:0x031b, B:70:0x0340, B:71:0x0368, B:74:0x0384), top: B:122:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00a2 A[Catch: Exception -> 0x0027, TryCatch #2 {Exception -> 0x0027, blocks: (B:5:0x001c, B:16:0x005e, B:20:0x0093, B:22:0x00a2, B:25:0x00b2, B:27:0x00b8, B:28:0x00bd, B:31:0x00ce, B:40:0x0136, B:42:0x0142, B:46:0x014e, B:55:0x01f5, B:57:0x0211, B:58:0x0227, B:64:0x02de, B:66:0x02e4, B:69:0x031b, B:70:0x0340, B:71:0x0368, B:74:0x0384), top: B:122:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ce A[Catch: Exception -> 0x0027, TRY_LEAVE, TryCatch #2 {Exception -> 0x0027, blocks: (B:5:0x001c, B:16:0x005e, B:20:0x0093, B:22:0x00a2, B:25:0x00b2, B:27:0x00b8, B:28:0x00bd, B:31:0x00ce, B:40:0x0136, B:42:0x0142, B:46:0x014e, B:55:0x01f5, B:57:0x0211, B:58:0x0227, B:64:0x02de, B:66:0x02e4, B:69:0x031b, B:70:0x0340, B:71:0x0368, B:74:0x0384), top: B:122:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00e0 A[Catch: Exception -> 0x05ca, TRY_ENTER, TryCatch #0 {Exception -> 0x05ca, blocks: (B:3:0x000f, B:12:0x002c, B:13:0x0056, B:18:0x008d, B:33:0x00e0, B:34:0x0109), top: B:118:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0136 A[Catch: Exception -> 0x0027, TRY_ENTER, TryCatch #2 {Exception -> 0x0027, blocks: (B:5:0x001c, B:16:0x005e, B:20:0x0093, B:22:0x00a2, B:25:0x00b2, B:27:0x00b8, B:28:0x00bd, B:31:0x00ce, B:40:0x0136, B:42:0x0142, B:46:0x014e, B:55:0x01f5, B:57:0x0211, B:58:0x0227, B:64:0x02de, B:66:0x02e4, B:69:0x031b, B:70:0x0340, B:71:0x0368, B:74:0x0384), top: B:122:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:46:0x014e A[Catch: Exception -> 0x0027, TRY_LEAVE, TryCatch #2 {Exception -> 0x0027, blocks: (B:5:0x001c, B:16:0x005e, B:20:0x0093, B:22:0x00a2, B:25:0x00b2, B:27:0x00b8, B:28:0x00bd, B:31:0x00ce, B:40:0x0136, B:42:0x0142, B:46:0x014e, B:55:0x01f5, B:57:0x0211, B:58:0x0227, B:64:0x02de, B:66:0x02e4, B:69:0x031b, B:70:0x0340, B:71:0x0368, B:74:0x0384), top: B:122:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:52:0x01c5 A[Catch: Exception -> 0x0522, TRY_LEAVE, TryCatch #5 {Exception -> 0x0522, blocks: (B:37:0x0111, B:38:0x0133, B:49:0x0194, B:50:0x01bf, B:52:0x01c5, B:61:0x025b, B:75:0x03a4, B:79:0x03bc), top: B:127:0x0111 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x01f5 A[Catch: Exception -> 0x0027, TRY_ENTER, TryCatch #2 {Exception -> 0x0027, blocks: (B:5:0x001c, B:16:0x005e, B:20:0x0093, B:22:0x00a2, B:25:0x00b2, B:27:0x00b8, B:28:0x00bd, B:31:0x00ce, B:40:0x0136, B:42:0x0142, B:46:0x014e, B:55:0x01f5, B:57:0x0211, B:58:0x0227, B:64:0x02de, B:66:0x02e4, B:69:0x031b, B:70:0x0340, B:71:0x0368, B:74:0x0384), top: B:122:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0211 A[Catch: Exception -> 0x0027, LOOP:4: B:56:0x020f->B:57:0x0211, LOOP_END, TryCatch #2 {Exception -> 0x0027, blocks: (B:5:0x001c, B:16:0x005e, B:20:0x0093, B:22:0x00a2, B:25:0x00b2, B:27:0x00b8, B:28:0x00bd, B:31:0x00ce, B:40:0x0136, B:42:0x0142, B:46:0x014e, B:55:0x01f5, B:57:0x0211, B:58:0x0227, B:64:0x02de, B:66:0x02e4, B:69:0x031b, B:70:0x0340, B:71:0x0368, B:74:0x0384), top: B:122:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0253  */
    /* JADX WARN: Code duplicated, block: B:72:0x0380  */
    /* JADX WARN: Code duplicated, block: B:74:0x0384 A[Catch: Exception -> 0x0027, TRY_LEAVE, TryCatch #2 {Exception -> 0x0027, blocks: (B:5:0x001c, B:16:0x005e, B:20:0x0093, B:22:0x00a2, B:25:0x00b2, B:27:0x00b8, B:28:0x00bd, B:31:0x00ce, B:40:0x0136, B:42:0x0142, B:46:0x014e, B:55:0x01f5, B:57:0x0211, B:58:0x0227, B:64:0x02de, B:66:0x02e4, B:69:0x031b, B:70:0x0340, B:71:0x0368, B:74:0x0384), top: B:122:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:78:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:86:0x040e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0469 A[Catch: Exception -> 0x0507, TryCatch #1 {Exception -> 0x0507, blocks: (B:81:0x03c1, B:83:0x0406, B:87:0x0410, B:88:0x0469, B:90:0x04c4, B:94:0x04ce), top: B:120:0x03c1 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x04cc  */
    private List<ProductInfo> extractProductInfo(String text) {
        List<ProductInfo> products;
        boolean isProductSales;
        List<String> productNames;
        int i;
        Map<String, ProductInfo> productMap;
        String[] lines;
        Iterator<String> it;
        String str;
        List<ProductInfo> products2;
        String str2;
        String productName;
        List<Integer> productLineIndices;
        int i2;
        int occurrenceIndex;
        int productLineIndex;
        String productContext;
        String specification;
        String productCode;
        int pieceCount;
        int bottleCount;
        String str3;
        String productKey;
        ProductInfo existingProduct;
        List<ProductInfo> products3;
        String str4;
        String str5;
        StringBuilder contextBuilder;
        int start;
        int end;
        int i3;
        String line;
        String productName2;
        String specification2;
        int pieceCount2;
        int bottleCount2;
        BaiduOCRRecognizer baiduOCRRecognizer = this;
        String str6 = ")";
        String str7 = "第 ";
        List<ProductInfo> products4 = new ArrayList<>();
        try {
            Log.i(TAG, "开始提取产品信息，支持多个带'度'的产品");
            if (text.contains("商品销售单")) {
                isProductSales = true;
                productNames = extractAllProductNamesWithDegree(text);
                Log.i(TAG, "=== 产品名称提取结果 ===");
                Log.i(TAG, "找到 " + productNames.size() + " 个带'度'的产品");
                for (i = 0; i < productNames.size(); i++) {
                    Log.i(TAG, "产品 " + (i + 1) + ": [" + productNames.get(i) + "]");
                }
                if (productNames.isEmpty()) {
                    Log.w(TAG, "未找到带'度'的产品，使用原有逻辑");
                    productName2 = smartProductNameRecognition(text);
                    if (!productName2.isEmpty()) {
                        specification2 = extractSpecification(text);
                        pieceCount2 = extractPieceCount(text);
                        bottleCount2 = extractBottleCount(text);
                        if (pieceCount2 == 0) {
                            pieceCount2 = baiduOCRRecognizer.calculatePieceCountFromSpecAndQuantity(specification2, bottleCount2);
                        }
                        products4.add(new ProductInfo(productName2, specification2, pieceCount2, bottleCount2));
                    }
                    products = products4;
                } else if (isProductSales) {
                    products4.addAll(baiduOCRRecognizer.extractProductSalesDetails(text, productNames).values());
                    products = products4;
                } else {
                    Log.i(TAG, "处理非商品销售单模式，产品数量: " + productNames.size());
                    productMap = new HashMap<>();
                    lines = text.split("\\n");
                    it = productNames.iterator();
                    while (true) {
                        str = ", 规格: ";
                        if (it.hasNext()) {
                            break;
                            break;
                        }
                        productName = it.next();
                        Log.i(TAG, "处理产品: " + productName);
                        productLineIndices = new ArrayList<>();
                        i2 = 0;
                        while (i2 < lines.length) {
                            line = lines[i2].trim();
                            if (line.equals(productName)) {
                                productLineIndices.add(Integer.valueOf(i2));
                                Log.i(TAG, "找到产品行（精确匹配）: " + i2 + ", 行内容: [" + line + "], 产品名: [" + productName + "]");
                            } else {
                                productLineIndices.add(Integer.valueOf(i2));
                                Log.i(TAG, "找到产品行（精确匹配）: " + i2 + ", 行内容: [" + line + "], 产品名: [" + productName + "]");
                            }
                            i2++;
                            isProductSales = isProductSales;
                            productNames = productNames;
                        }
                        boolean isProductSales2 = isProductSales;
                        List<String> productNames2 = productNames;
                        Log.i(TAG, "产品 [" + productName + "] 找到 " + productLineIndices.size() + " 次出现");
                        occurrenceIndex = 0;
                        while (occurrenceIndex < productLineIndices.size()) {
                            productLineIndex = productLineIndices.get(occurrenceIndex).intValue();
                            Log.i(TAG, "处理第 " + (occurrenceIndex + 1) + " 次出现，行号: " + productLineIndex);
                            productContext = text;
                            if (productLineIndex >= 0) {
                                contextBuilder = new StringBuilder();
                                start = Math.max(0, productLineIndex - 2);
                                end = Math.min(lines.length, productLineIndex + 5);
                                i3 = start;
                                while (i3 < end) {
                                    contextBuilder.append(lines[i3]).append(StringUtils.LF);
                                    i3++;
                                    start = start;
                                    productLineIndex = productLineIndex;
                                }
                                String productContext2 = contextBuilder.toString();
                                Log.i(TAG, "产品上下文 " + (occurrenceIndex + 1) + ": " + productContext2);
                                productContext = productContext2;
                            }
                            specification = baiduOCRRecognizer.extractSpecification(productContext);
                            Log.i(TAG, "提取的规格: " + specification);
                            productCode = baiduOCRRecognizer.extractProductCode(productContext);
                            Log.i(TAG, "提取的产品编码: " + productCode);
                            pieceCount = baiduOCRRecognizer.extractPieceCount(productContext);
                            bottleCount = baiduOCRRecognizer.extractBottleCount(productContext);
                            String[] lines2 = lines;
                            Log.i(TAG, str7 + (occurrenceIndex + 1) + " 次出现 - 提取的件数: " + pieceCount);
                            Log.i(TAG, str7 + (occurrenceIndex + 1) + " 次出现 - 提取的瓶数: " + bottleCount);
                            int calculatedPieceCount = 0;
                            if (bottleCount > 0) {
                                str3 = str7;
                                if (pieceCount == 0) {
                                    Log.w(TAG, "无法计算件数: 瓶数=" + bottleCount + ", 规格=" + specification);
                                }
                            } else {
                                str3 = str7;
                                if (pieceCount == 0) {
                                    Log.w(TAG, "无法计算件数: 瓶数=" + bottleCount + ", 规格=" + specification);
                                }
                            }
                            productKey = baiduOCRRecognizer.buildProductKey(productName, specification, productCode);
                            existingProduct = baiduOCRRecognizer.findProductByKey(productMap, productName, specification, productCode);
                            String str8 = str6;
                            if (existingProduct != null) {
                                int totalPieceCount = existingProduct.pieceCount + pieceCount;
                                products3 = products4;
                                int totalBottleCount = existingProduct.bottleCount + bottleCount;
                                Log.i(TAG, "=== 合并相同产品 ===");
                                Log.i(TAG, "产品名称: [" + productName + "]");
                                Log.i(TAG, "规格: [" + specification + "]");
                                StringBuilder sbAppend = new StringBuilder().append("编码: [");
                                if (productCode != null) {
                                    str5 = "无";
                                } else {
                                    str5 = "无";
                                }
                                Log.i(TAG, sbAppend.append(str5).append("]").toString());
                                Log.i(TAG, "原件数: " + existingProduct.pieceCount);
                                Log.i(TAG, "新增件数: " + pieceCount);
                                Log.i(TAG, "合计件数: " + totalPieceCount);
                                existingProduct.pieceCount = totalPieceCount;
                                existingProduct.bottleCount = totalBottleCount;
                            } else {
                                products3 = products4;
                                productMap.put(productKey, new ProductInfo(productName, specification, pieceCount, bottleCount, productCode));
                                Log.i(TAG, "=== 添加新产品 ===");
                                Log.i(TAG, "产品名称: [" + productName + "]");
                                Log.i(TAG, "规格: [" + specification + "]");
                                StringBuilder sbAppend2 = new StringBuilder().append("编码: [");
                                if (productCode != null) {
                                    str4 = "无";
                                } else {
                                    str4 = "无";
                                }
                                Log.i(TAG, sbAppend2.append(str4).append("]").toString());
                                Log.i(TAG, "件数: " + pieceCount);
                            }
                            occurrenceIndex++;
                            baiduOCRRecognizer = this;
                            productLineIndices = productLineIndices;
                            it = it;
                            lines = lines2;
                            str7 = str3;
                            str6 = str8;
                            str = str;
                            products4 = products3;
                        }
                        baiduOCRRecognizer = this;
                        isProductSales = isProductSales2;
                        productNames = productNames2;
                        Log.e(TAG, "提取产品信息失败", e);
                    }
                    products2 = products4;
                    str2 = ", 规格: ";
                    products = products2;
                    products.addAll(productMap.values());
                    Log.i(TAG, "产品合并完成，最终产品数量: " + products.size());
                    for (ProductInfo product : products) {
                        String str9 = str2;
                        Log.i(TAG, "最终产品: " + product.productName + str9 + product.specification + ", 件数: " + product.pieceCount + ", 瓶数: " + product.bottleCount);
                        str2 = str9;
                    }
                }
                Log.i(TAG, "产品信息提取完成，共 " + products.size() + " 个产品");
            } else {
                try {
                    if (text.contains("XS-CY-")) {
                        isProductSales = true;
                    } else {
                        isProductSales = false;
                    }
                    productNames = extractAllProductNamesWithDegree(text);
                    Log.i(TAG, "=== 产品名称提取结果 ===");
                    Log.i(TAG, "找到 " + productNames.size() + " 个带'度'的产品");
                    while (i < productNames.size()) {
                        Log.i(TAG, "产品 " + (i + 1) + ": [" + productNames.get(i) + "]");
                    }
                    if (productNames.isEmpty()) {
                        Log.w(TAG, "未找到带'度'的产品，使用原有逻辑");
                        productName2 = smartProductNameRecognition(text);
                        if (!productName2.isEmpty()) {
                            specification2 = extractSpecification(text);
                            pieceCount2 = extractPieceCount(text);
                            bottleCount2 = extractBottleCount(text);
                            if (pieceCount2 == 0 && bottleCount2 > 0 && !specification2.isEmpty()) {
                                pieceCount2 = baiduOCRRecognizer.calculatePieceCountFromSpecAndQuantity(specification2, bottleCount2);
                            }
                            products4.add(new ProductInfo(productName2, specification2, pieceCount2, bottleCount2));
                        }
                        products = products4;
                    } else if (isProductSales) {
                        products4.addAll(baiduOCRRecognizer.extractProductSalesDetails(text, productNames).values());
                        products = products4;
                    } else {
                        Log.i(TAG, "处理非商品销售单模式，产品数量: " + productNames.size());
                        productMap = new HashMap<>();
                        lines = text.split("\\n");
                        it = productNames.iterator();
                        while (true) {
                            str = ", 规格: ";
                            if (it.hasNext()) {
                                break;
                            }
                            try {
                                productName = it.next();
                                Log.i(TAG, "处理产品: " + productName);
                                productLineIndices = new ArrayList<>();
                                i2 = 0;
                                while (i2 < lines.length) {
                                    line = lines[i2].trim();
                                    if (line.equals(productName) || line.startsWith(productName)) {
                                        productLineIndices.add(Integer.valueOf(i2));
                                        Log.i(TAG, "找到产品行（精确匹配）: " + i2 + ", 行内容: [" + line + "], 产品名: [" + productName + "]");
                                    }
                                    i2++;
                                    isProductSales = isProductSales;
                                    productNames = productNames;
                                }
                                boolean isProductSales3 = isProductSales;
                                List<String> productNames3 = productNames;
                                Log.i(TAG, "产品 [" + productName + "] 找到 " + productLineIndices.size() + " 次出现");
                                occurrenceIndex = 0;
                                while (occurrenceIndex < productLineIndices.size()) {
                                    productLineIndex = productLineIndices.get(occurrenceIndex).intValue();
                                    Log.i(TAG, "处理第 " + (occurrenceIndex + 1) + " 次出现，行号: " + productLineIndex);
                                    productContext = text;
                                    if (productLineIndex >= 0) {
                                        contextBuilder = new StringBuilder();
                                        start = Math.max(0, productLineIndex - 2);
                                        end = Math.min(lines.length, productLineIndex + 5);
                                        i3 = start;
                                        while (i3 < end) {
                                            contextBuilder.append(lines[i3]).append(StringUtils.LF);
                                            i3++;
                                            start = start;
                                            productLineIndex = productLineIndex;
                                        }
                                        String productContext3 = contextBuilder.toString();
                                        Log.i(TAG, "产品上下文 " + (occurrenceIndex + 1) + ": " + productContext3);
                                        productContext = productContext3;
                                    }
                                    specification = baiduOCRRecognizer.extractSpecification(productContext);
                                    Log.i(TAG, "提取的规格: " + specification);
                                    productCode = baiduOCRRecognizer.extractProductCode(productContext);
                                    Log.i(TAG, "提取的产品编码: " + productCode);
                                    pieceCount = baiduOCRRecognizer.extractPieceCount(productContext);
                                    bottleCount = baiduOCRRecognizer.extractBottleCount(productContext);
                                    String[] lines3 = lines;
                                    Log.i(TAG, str7 + (occurrenceIndex + 1) + " 次出现 - 提取的件数: " + pieceCount);
                                    Log.i(TAG, str7 + (occurrenceIndex + 1) + " 次出现 - 提取的瓶数: " + bottleCount);
                                    int calculatedPieceCount2 = 0;
                                    if (bottleCount > 0 || specification.isEmpty()) {
                                        str3 = str7;
                                        if (pieceCount == 0) {
                                            Log.w(TAG, "无法计算件数: 瓶数=" + bottleCount + ", 规格=" + specification);
                                        }
                                    } else {
                                        calculatedPieceCount2 = baiduOCRRecognizer.calculatePieceCountFromSpecAndQuantity(specification, bottleCount);
                                        str3 = str7;
                                        Log.i(TAG, "根据瓶数和规格计算的件数: " + calculatedPieceCount2 + " (瓶数: " + bottleCount + str + specification + str6);
                                        if (pieceCount <= 0) {
                                            pieceCount = calculatedPieceCount2;
                                            Log.i(TAG, "未识别到件数，使用计算件数: " + pieceCount);
                                        } else if (pieceCount == calculatedPieceCount2) {
                                            Log.i(TAG, "件数验证通过: 识别件数(" + pieceCount + ") = 计算件数(" + calculatedPieceCount2 + str6);
                                        } else {
                                            Log.w(TAG, "件数验证失败: 识别件数(" + pieceCount + ") ≠ 计算件数(" + calculatedPieceCount2 + "), 使用计算件数");
                                            pieceCount = calculatedPieceCount2;
                                        }
                                    }
                                    productKey = baiduOCRRecognizer.buildProductKey(productName, specification, productCode);
                                    existingProduct = baiduOCRRecognizer.findProductByKey(productMap, productName, specification, productCode);
                                    String str10 = str6;
                                    if (existingProduct != null) {
                                        int totalPieceCount2 = existingProduct.pieceCount + pieceCount;
                                        products3 = products4;
                                        try {
                                            int totalBottleCount2 = existingProduct.bottleCount + bottleCount;
                                            Log.i(TAG, "=== 合并相同产品 ===");
                                            Log.i(TAG, "产品名称: [" + productName + "]");
                                            Log.i(TAG, "规格: [" + specification + "]");
                                            StringBuilder sbAppend3 = new StringBuilder().append("编码: [");
                                            if (productCode != null || productCode.isEmpty()) {
                                                str5 = "无";
                                            } else {
                                                str5 = productCode;
                                            }
                                            Log.i(TAG, sbAppend3.append(str5).append("]").toString());
                                            Log.i(TAG, "原件数: " + existingProduct.pieceCount);
                                            Log.i(TAG, "新增件数: " + pieceCount);
                                            Log.i(TAG, "合计件数: " + totalPieceCount2);
                                            existingProduct.pieceCount = totalPieceCount2;
                                            existingProduct.bottleCount = totalBottleCount2;
                                        } catch (Exception e) {
                                            e = e;
                                            products = products3;
                                        }
                                    } else {
                                        products3 = products4;
                                        productMap.put(productKey, new ProductInfo(productName, specification, pieceCount, bottleCount, productCode));
                                        Log.i(TAG, "=== 添加新产品 ===");
                                        Log.i(TAG, "产品名称: [" + productName + "]");
                                        Log.i(TAG, "规格: [" + specification + "]");
                                        StringBuilder sbAppend4 = new StringBuilder().append("编码: [");
                                        if (productCode != null || productCode.isEmpty()) {
                                            str4 = "无";
                                        } else {
                                            str4 = productCode;
                                        }
                                        Log.i(TAG, sbAppend4.append(str4).append("]").toString());
                                        Log.i(TAG, "件数: " + pieceCount);
                                    }
                                    occurrenceIndex++;
                                    baiduOCRRecognizer = this;
                                    productLineIndices = productLineIndices;
                                    it = it;
                                    lines = lines3;
                                    str7 = str3;
                                    str6 = str10;
                                    str = str;
                                    products4 = products3;
                                }
                                baiduOCRRecognizer = this;
                                isProductSales = isProductSales3;
                                productNames = productNames3;
                            } catch (Exception e2) {
                                e = e2;
                                products = products4;
                            }
                            Log.e(TAG, "提取产品信息失败", e);
                        }
                        products2 = products4;
                        str2 = ", 规格: ";
                        try {
                            products = products2;
                            try {
                                products.addAll(productMap.values());
                                Log.i(TAG, "产品合并完成，最终产品数量: " + products.size());
                                while (r0.hasNext()) {
                                    String str11 = str2;
                                    Log.i(TAG, "最终产品: " + product.productName + str11 + product.specification + ", 件数: " + product.pieceCount + ", 瓶数: " + product.bottleCount);
                                    str2 = str11;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                Log.e(TAG, "提取产品信息失败", e);
                            }
                        } catch (Exception e4) {
                            e = e4;
                            products = products2;
                            Log.e(TAG, "提取产品信息失败", e);
                        }
                    }
                    Log.i(TAG, "产品信息提取完成，共 " + products.size() + " 个产品");
                } catch (Exception e5) {
                    e = e5;
                    products = products4;
                }
            }
        } catch (Exception e6) {
            e = e6;
            products = products4;
        }
        return products;
    }

    private List<String> extractAllProductNamesWithDegree(String text) {
        String mergedText;
        List<String> productNames = new ArrayList<>();
        try {
            Log.i(TAG, "开始提取所有带'度'的产品名称");
            Log.i(TAG, "识别文本内容: " + text);
            boolean isProductSales = text.contains("商品销售单") || text.contains("XS-CY-");
            try {
                if (!isProductSales) {
                    if (text.contains("TB-CY-")) {
                        mergedText = mergeProductNamesIfNeeded(text);
                    } else {
                        mergedText = mergeProductNamesConservative(text);
                    }
                    Log.i(TAG, "合并后的文本: " + mergedText);
                    Pattern pattern1 = Pattern.compile("品名[：:]?\\s*([^\\n\\r]*度[^\\n\\r]*)");
                    Matcher matcher1 = pattern1.matcher(mergedText);
                    while (matcher1.find()) {
                        String productName = matcher1.group(1).trim();
                        if (!productName.isEmpty()) {
                            productNames.add(productName);
                            Log.i(TAG, "找到带'度'的产品（品名模式）: " + productName);
                        }
                    }
                    if (productNames.isEmpty()) {
                        Log.i(TAG, "未找到品名模式，尝试直接匹配带'度'的行");
                        String[] lines = mergedText.split("\\n");
                        for (String line : lines) {
                            String trimmedLine = line.trim();
                            Log.d(TAG, "检查行: " + trimmedLine);
                            if (trimmedLine.contains("度")) {
                                String productName2 = trimmedLine.replaceAll("^[XZP]\\w+\\s*", "").trim();
                                if (!productName2.isEmpty() && !productNames.contains(productName2)) {
                                    productNames.add(productName2);
                                    Log.i(TAG, "找到带'度'的产品（直接匹配）: " + productName2);
                                }
                            }
                        }
                    }
                    if (productNames.isEmpty()) {
                        Log.i(TAG, "尝试更宽泛的匹配模式");
                        Pattern broadPattern = Pattern.compile("([^\\n\\r]*\\d+度[^\\n\\r]*)");
                        Matcher broadMatcher = broadPattern.matcher(text);
                        while (broadMatcher.find()) {
                            String candidate = broadMatcher.group(1).trim();
                            if (!candidate.isEmpty() && !candidate.contains("销售") && !candidate.contains("订单") && !candidate.contains("客户") && !candidate.contains("京东") && candidate.length() > 5 && !productNames.contains(candidate)) {
                                productNames.add(candidate);
                                Log.i(TAG, "找到带'度'的产品（宽泛匹配）: " + candidate);
                            }
                        }
                    }
                } else {
                    Log.i(TAG, "检测到商品销售单，使用特殊提取逻辑");
                    extractProductSalesNames(text, productNames);
                }
                Log.i(TAG, "提取完成，共找到 " + productNames.size() + " 个带'度'的产品: " + productNames);
            } catch (Exception e) {
                e = e;
                Log.e(TAG, "提取带'度'的产品名称失败", e);
            }
        } catch (Exception e2) {
            e = e2;
        }
        return productNames;
    }

    private void extractProductSalesNames(String text, List<String> productNames) {
        String[] lines = text.split("\\n");
        int i = 0;
        while (i < lines.length) {
            String line = lines[i].trim();
            if (line.contains("度") && line.matches(".*\\d+度.*")) {
                String currentProduct = line;
                Log.i(TAG, "找到产品行[" + i + "]: " + line);
                for (int k = 1; k <= 2 && i + k < lines.length; k++) {
                    String lookahead = lines[i + k].trim();
                    boolean hasMlSpec = lookahead.toLowerCase().contains("ml") && lookahead.contains("*");
                    if (hasMlSpec) {
                        currentProduct = currentProduct + StringUtils.SPACE + lookahead;
                        Log.i(TAG, "合并规格信息(lookahead=" + k + "): " + currentProduct);
                        i += k;
                        break;
                    }
                }
                productNames.add(currentProduct);
                Log.i(TAG, "添加产品: " + currentProduct);
            }
            i++;
        }
        int i2 = productNames.size();
        if (i2 > 1) {
            Map<String, Integer> productMap = new HashMap<>();
            for (String productName : productNames) {
                productMap.put(productName, Integer.valueOf(productMap.getOrDefault(productName, 0).intValue() + 1));
            }
            productNames.clear();
            for (Map.Entry<String, Integer> entry : productMap.entrySet()) {
                if (entry.getValue().intValue() > 1) {
                    Log.i(TAG, "合并重复产品: " + entry.getKey() + " (出现" + entry.getValue() + "次)");
                }
                productNames.add(entry.getKey());
            }
        }
    }

    private Map<String, ProductInfo> extractProductSalesDetails(String text, List<String> productNames) {
        Map<String, ProductInfo> productMap = new HashMap<>();
        String[] lines = text.split("\\n");
        Log.i(TAG, "开始提取商品销售单详细信息");
        int i = 0;
        while (i < lines.length) {
            String line = lines[i].trim();
            if (line.contains("度") && line.matches(".*\\d+度.*")) {
                String productName = line;
                int pieceCount = 0;
                String specification = "";
                Log.i(TAG, "找到产品行[" + i + "]: " + line);
                for (int k = 1; k <= 2 && i + k < lines.length; k++) {
                    String lookahead = lines[i + k].trim();
                    boolean hasMlSpec = lookahead.toLowerCase().contains("ml") && lookahead.contains("*");
                    if (hasMlSpec) {
                        productName = productName + StringUtils.SPACE + lookahead;
                        specification = lookahead;
                        Log.i(TAG, "合并规格信息(lookahead=" + k + "): " + productName);
                        i += k;
                        break;
                    }
                }
                for (int j = i + 1; j < lines.length && j < i + 10; j++) {
                    String searchLine = lines[j].trim();
                    if (searchLine.contains("件") && searchLine.matches(".*\\d+件.*")) {
                        Pattern pattern = Pattern.compile("(\\d+)件");
                        Matcher matcher = pattern.matcher(searchLine);
                        if (!matcher.find()) {
                            break;
                        }
                        pieceCount = Integer.parseInt(matcher.group(1));
                        Log.i(TAG, "在行[" + j + "]找到件数: " + pieceCount);
                        break;
                    }
                    if (searchLine.contains("度") && searchLine.matches(".*\\d+度.*")) {
                        break;
                    }
                }
                if (productMap.containsKey(productName)) {
                    ProductInfo existing = productMap.get(productName);
                    existing.pieceCount += pieceCount;
                    Log.i(TAG, "合并相同产品: " + productName + ", 原件数: " + (existing.pieceCount - pieceCount) + ", 新增件数: " + pieceCount + ", 合计: " + existing.pieceCount);
                } else {
                    ProductInfo newProduct = new ProductInfo();
                    newProduct.productName = productName;
                    newProduct.specification = specification;
                    newProduct.pieceCount = pieceCount;
                    newProduct.bottleCount = 0;
                    newProduct.productCode = "";
                    productMap.put(productName, newProduct);
                    Log.i(TAG, "添加新产品: " + productName + ", 件数: " + pieceCount);
                }
            }
            i++;
        }
        Log.i(TAG, "商品销售单产品提取完成，共 " + productMap.size() + " 个唯一产品");
        return productMap;
    }

    private String smartProductNameRecognition(String text) {
        try {
            Pattern pattern = Pattern.compile("京东-南宁\\|([^规格]+)规格");
            Matcher matcher = pattern.matcher(text);
            if (matcher.find()) {
                String candidateName = matcher.group(1).trim();
                Log.i(TAG, "候选产品名: " + candidateName);
                String[] knownProducts = this.context.getResources().getStringArray(R.array.items);
                String bestMatch = findBestMatch(candidateName, knownProducts);
                if (bestMatch != null) {
                    Log.i(TAG, "匹配到产品: " + bestMatch);
                    return bestMatch;
                }
            }
            Pattern pattern2 = Pattern.compile("品名[:：]?\\s*([^\\s\\n]+)");
            Matcher matcher2 = pattern2.matcher(text);
            if (matcher2.find()) {
                return matcher2.group(1).trim();
            }
            return "";
        } catch (Exception e) {
            Log.e(TAG, "智能产品名识别失败", e);
            return "";
        }
    }

    private String findBestMatch(String candidate, String[] knownProducts) {
        int bestScore = 0;
        String bestMatch = null;
        for (String product : knownProducts) {
            int score = calculateMatchScore(candidate, product);
            if (score > bestScore && score >= 2) {
                bestScore = score;
                bestMatch = product;
            }
        }
        return bestMatch;
    }

    private int calculateMatchScore(String candidate, String product) {
        int score = 0;
        String lowerCandidate = candidate.toLowerCase();
        String lowerProduct = product.toLowerCase();
        for (char c : lowerCandidate.toCharArray()) {
            if (lowerProduct.contains(String.valueOf(c))) {
                score++;
            }
        }
        return score;
    }

    private String extractSpecification(String text) {
        Pattern pattern = Pattern.compile("规格[:：]?\\s*([^\\s\\n]+)");
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            return matcher.group(1).trim();
        }
        Pattern pattern2 = Pattern.compile("(\\d+ml\\*\\d+(?:瓶|盒))");
        Matcher matcher2 = pattern2.matcher(text);
        if (matcher2.find()) {
            String spec = matcher2.group(1).trim();
            Log.i(TAG, "从文本中提取规格: " + spec);
            return spec;
        }
        Pattern pattern3 = Pattern.compile("(\\d+ml\\*\\d+)");
        Matcher matcher3 = pattern3.matcher(text);
        if (matcher3.find()) {
            String spec2 = matcher3.group(1).trim();
            Log.i(TAG, "从文本中提取规格（简化）: " + spec2);
            return spec2;
        }
        return "";
    }

    private int extractPieceCount(String text) {
        Pattern pattern = Pattern.compile("(\\d+)\\s*件");
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        Pattern pattern2 = Pattern.compile("件数[:：]?\\s*(\\d+)");
        Matcher matcher2 = pattern2.matcher(text);
        if (matcher2.find()) {
            return Integer.parseInt(matcher2.group(1));
        }
        return 0;
    }

    private int extractBottleCount(String text) {
        Pattern pattern = Pattern.compile("瓶数[:：]?\\s*(\\d+)");
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        Pattern pattern2 = Pattern.compile("(\\d+)ml\\*?(\\d+)(?:瓶|盒)");
        Matcher matcher2 = pattern2.matcher(text);
        if (matcher2.find()) {
            int bottlesPerPiece = Integer.parseInt(matcher2.group(2));
            Pattern pattern3 = Pattern.compile("(\\d+)\\s*件");
            Matcher pieceMatcher = pattern3.matcher(text);
            if (pieceMatcher.find()) {
                int pieces = Integer.parseInt(pieceMatcher.group(1));
                int totalBottles = pieces * bottlesPerPiece;
                Log.i(TAG, "从规格和件数计算瓶数: " + pieces + "件 × " + bottlesPerPiece + "瓶/件 = " + totalBottles + "瓶");
                return totalBottles;
            }
        }
        Pattern pattern4 = Pattern.compile("\\b(\\d{1,2})\\b");
        Matcher matcher3 = pattern4.matcher(text);
        if (!matcher3.find()) {
            return 0;
        }
        int num = Integer.parseInt(matcher3.group(1));
        if (num >= 1900 && num <= 2100) {
            Log.i(TAG, "忽略可能的年份数字: " + num);
            return 0;
        }
        return num;
    }

    private int calculatePieceCountFromSpecAndQuantity(String specification, int totalBottles) {
        int bottlesPerPiece;
        try {
            Log.i(TAG, "开始计算件数: 规格=" + specification + ", 总瓶数=" + totalBottles);
            Pattern pattern = Pattern.compile("(\\d+)ml\\*?(\\d+)(?:盒|瓶|件)?");
            Matcher matcher = pattern.matcher(specification);
            if (!matcher.find()) {
                Log.w(TAG, "无法解析规格格式: " + specification + "，尝试其他模式");
                Pattern pattern2 = Pattern.compile("\\*(\\d+)");
                Matcher matcher2 = pattern2.matcher(specification);
                if (matcher2.find() && (bottlesPerPiece = Integer.parseInt(matcher2.group(1))) > 0) {
                    int calculatedPieces = totalBottles / bottlesPerPiece;
                    Log.i(TAG, "备用模式计算: " + totalBottles + "瓶 ÷ " + bottlesPerPiece + "瓶/件 = " + calculatedPieces + "件");
                    return calculatedPieces;
                }
            } else {
                int volume = Integer.parseInt(matcher.group(1));
                int bottlesPerPiece2 = Integer.parseInt(matcher.group(2));
                Log.i(TAG, "解析规格成功: 容量=" + volume + "ml, 每件瓶数=" + bottlesPerPiece2);
                if (bottlesPerPiece2 <= 0) {
                    Log.w(TAG, "每件瓶数为0，无法计算件数");
                } else {
                    int calculatedPieces2 = totalBottles / bottlesPerPiece2;
                    int remainder = totalBottles % bottlesPerPiece2;
                    Log.i(TAG, "件数计算: " + totalBottles + "瓶 ÷ " + bottlesPerPiece2 + "瓶/件 = " + calculatedPieces2 + "件 (余" + remainder + "瓶)");
                    if (remainder > 0) {
                        Log.w(TAG, "注意: 有余数" + remainder + "瓶，可能规格解析有误或数据不完整");
                    }
                    return calculatedPieces2;
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "计算件数失败: " + e.getMessage(), e);
        }
        Log.w(TAG, "件数计算失败，返回0");
        return 0;
    }

    private String extractProductCode(String text) {
        try {
            String[] lines = text.split("\\n");
            Pattern pattern = Pattern.compile("([XZ]\\w{2,5}|P\\d{5}|[A-Z]\\d{4,5})");
            for (int i = lines.length - 1; i >= 0; i--) {
                String line = lines[i].trim();
                Matcher matcher = pattern.matcher(line);
                if (matcher.find()) {
                    String productCode = matcher.group(1).trim();
                    Log.i(TAG, "找到产品编码（从后往前，行" + i + "）: " + productCode);
                    return productCode;
                }
            }
            Pattern pattern2 = Pattern.compile("([A-Z]{1,2}\\d{3,6})");
            for (int i2 = lines.length - 1; i2 >= 0; i2--) {
                String line2 = lines[i2].trim();
                Matcher matcher2 = pattern2.matcher(line2);
                if (matcher2.find()) {
                    String productCode2 = matcher2.group(1).trim();
                    Log.i(TAG, "找到产品编码(其他格式，行" + i2 + "): " + productCode2);
                    return productCode2;
                }
            }
            Log.w(TAG, "未找到产品编码");
            return "";
        } catch (Exception e) {
            Log.e(TAG, "提取产品编码失败", e);
            return "";
        }
    }

    private String buildProductKey(String productName, String specification, String productCode) {
        StringBuilder key = new StringBuilder(productName != null ? productName : "");
        if (specification != null && !specification.isEmpty()) {
            key.append("|").append(specification);
        }
        if (productCode != null && !productCode.isEmpty()) {
            key.append("|").append(productCode);
        }
        return key.toString();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0063  */
    /* JADX WARN: Code duplicated, block: B:46:0x0070  */
    /* JADX WARN: Code duplicated, block: B:50:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0079 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x0083  */
    /* JADX WARN: Code duplicated, block: B:65:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0008 A[SYNTHETIC] */
    private ProductInfo findProductByKey(Map<String, ProductInfo> productMap, String productName, String specification, String productCode) {
        boolean nameMatch;
        boolean spec1Empty;
        boolean specMatch;
        for (ProductInfo existing : productMap.values()) {
            boolean code1Empty = productCode == null || productCode.isEmpty();
            boolean code2Empty = existing.productCode == null || existing.productCode.isEmpty();
            if (!code1Empty && !code2Empty) {
                if (productCode.equals(existing.productCode)) {
                    if (productName != null) {
                    }
                    if (nameMatch) {
                        if (specification != null) {
                            spec1Empty = true;
                        } else {
                            spec1Empty = true;
                        }
                        if (existing.specification != null) {
                        }
                        if (!spec1Empty) {
                            if (!spec1Empty) {
                                specMatch = false;
                            } else {
                                specMatch = false;
                            }
                        } else if (!spec1Empty) {
                            specMatch = false;
                        } else {
                            specMatch = false;
                        }
                        if (nameMatch) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            } else if (code1Empty != code2Empty) {
                continue;
            } else {
                nameMatch = (productName != null && existing.productName == null) || (productName != null && productName.equals(existing.productName));
                if (nameMatch) {
                    if (specification != null || specification.isEmpty()) {
                        spec1Empty = true;
                    } else {
                        spec1Empty = false;
                    }
                    boolean spec2Empty = existing.specification != null || existing.specification.isEmpty();
                    if (!spec1Empty && spec2Empty) {
                        specMatch = true;
                    } else if (!spec1Empty || spec2Empty) {
                        specMatch = false;
                    } else {
                        specMatch = specification.equals(existing.specification);
                    }
                    if (nameMatch && specMatch) {
                        return existing;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean validateOrderInfo(OrderInfo orderInfo) {
        return (orderInfo == null || (orderInfo.orderNumber.isEmpty() && orderInfo.customerName.isEmpty() && orderInfo.products.isEmpty())) ? false : true;
    }
}
