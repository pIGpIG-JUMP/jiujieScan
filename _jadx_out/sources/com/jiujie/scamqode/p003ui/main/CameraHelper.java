package com.jiujie.scamqode.p003ui.main;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class CameraHelper {
    public static final int REQUEST_CAMERA = 1001;
    public static final int REQUEST_GALLERY = 1002;
    private static final String TAG = "CameraHelper";
    private Context context;
    private String currentPhotoPath;

    public interface CameraCallback {
        void onError(String error);

        void onPhotoTaken(Bitmap bitmap, String photoPath);
    }

    public CameraHelper(Context context) {
        this.context = context;
    }

    public Intent takePhoto(Activity activity) {
        File photoFile;
        try {
            Intent takePictureIntent = new Intent("android.media.action.IMAGE_CAPTURE");
            if (takePictureIntent.resolveActivity(activity.getPackageManager()) != null && (photoFile = createImageFile()) != null) {
                Uri photoURI = FileProvider.getUriForFile(this.context, this.context.getPackageName() + ".fileprovider", photoFile);
                takePictureIntent.putExtra("output", photoURI);
                return takePictureIntent;
            }
            return null;
        } catch (Exception e) {
            Log.e(TAG, "启动相机失败", e);
            return null;
        }
    }

    public Intent selectFromGallery() {
        Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        return intent;
    }

    private File createImageFile() throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        String imageFileName = "ORDER_" + timeStamp + "_";
        File storageDir = this.context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        if (storageDir == null) {
            storageDir = new File(this.context.getFilesDir(), "pictures");
            if (!storageDir.exists()) {
                storageDir.mkdirs();
            }
        }
        File image = File.createTempFile(imageFileName, ".jpg", storageDir);
        this.currentPhotoPath = image.getAbsolutePath();
        return image;
    }

    public void handleCameraResult(CameraCallback callback) {
        String str = this.currentPhotoPath;
        if (str == null) {
            callback.onError("图片路径为空");
            return;
        }
        try {
            Bitmap bitmap = loadBitmapFromFile(str);
            if (bitmap != null) {
                callback.onPhotoTaken(bitmap, this.currentPhotoPath);
            } else {
                callback.onError("无法加载图片");
            }
        } catch (Exception e) {
            Log.e(TAG, "处理拍照结果失败", e);
            callback.onError("处理图片失败: " + e.getMessage());
        }
    }

    public void handleGalleryResult(Intent data, CameraCallback callback) {
        if (data == null || data.getData() == null) {
            callback.onError("未选择图片");
            return;
        }
        try {
            Uri selectedImage = data.getData();
            Bitmap bitmap = loadBitmapFromUri(selectedImage);
            if (bitmap != null) {
                String realPathFromURI = getRealPathFromURI(selectedImage);
                this.currentPhotoPath = realPathFromURI;
                callback.onPhotoTaken(bitmap, realPathFromURI);
            } else {
                callback.onError("无法加载图片");
            }
        } catch (Exception e) {
            Log.e(TAG, "处理相册选择结果失败", e);
            callback.onError("处理图片失败: " + e.getMessage());
        }
    }

    private Bitmap loadBitmapFromFile(String filePath) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(filePath, options);
            options.inSampleSize = calculateInSampleSize(options, 1024, 768);
            options.inJustDecodeBounds = false;
            return BitmapFactory.decodeFile(filePath, options);
        } catch (Exception e) {
            Log.e(TAG, "从文件加载图片失败", e);
            return null;
        }
    }

    private Bitmap loadBitmapFromUri(Uri uri) {
        try {
            Log.i(TAG, "开始从URI加载图片: " + uri.toString());
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(this.context.getContentResolver().openInputStream(uri), null, options);
            Log.i(TAG, "图片原始信息 - 尺寸: " + options.outWidth + "x" + options.outHeight + ", 格式: " + options.outMimeType);
            if (options.outMimeType != null) {
                String mimeType = options.outMimeType.toLowerCase();
                Log.i(TAG, "检测到图片格式: " + mimeType);
                if (!mimeType.equals("image/jpeg") && !mimeType.equals("image/png") && !mimeType.equals("image/bmp")) {
                    Log.w(TAG, "不支持的图片格式: " + mimeType + "，将进行格式转换");
                }
            }
            Log.i(TAG, "保持原始尺寸: " + options.outWidth + "x" + options.outHeight + ", 宽高比: " + String.format("%.2f", Float.valueOf(options.outWidth / options.outHeight)));
            options.inSampleSize = calculateInSampleSize(options, options.outWidth, options.outHeight);
            options.inJustDecodeBounds = false;
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            Bitmap bitmap = BitmapFactory.decodeStream(this.context.getContentResolver().openInputStream(uri), null, options);
            if (bitmap != null) {
                Log.i(TAG, "图片加载成功 - 尺寸: " + bitmap.getWidth() + "x" + bitmap.getHeight() + ", 配置: " + bitmap.getConfig());
                Bitmap bitmap2 = ensureCompatibleFormat(bitmap);
                Log.i(TAG, "格式转换后 - 尺寸: " + bitmap2.getWidth() + "x" + bitmap2.getHeight() + ", 配置: " + bitmap2.getConfig());
                return bitmap2;
            }
            Log.e(TAG, "图片加载失败");
            return bitmap;
        } catch (Exception e) {
            Log.e(TAG, "从URI加载图片失败", e);
            return null;
        }
    }

    private Bitmap ensureCompatibleFormat(Bitmap originalBitmap) {
        try {
            if (originalBitmap == null) {
                Log.e(TAG, "原始图片为空");
                return null;
            }
            Log.i(TAG, "开始格式转换 - 原始配置: " + originalBitmap.getConfig());
            if (originalBitmap.getConfig() == Bitmap.Config.ARGB_8888) {
                Log.i(TAG, "图片格式已兼容，无需转换");
                return originalBitmap;
            }
            Bitmap compatibleBitmap = Bitmap.createBitmap(originalBitmap.getWidth(), originalBitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(compatibleBitmap);
            canvas.drawBitmap(originalBitmap, 0.0f, 0.0f, (Paint) null);
            Log.i(TAG, "格式转换完成 - 新配置: " + compatibleBitmap.getConfig());
            if (compatibleBitmap != originalBitmap) {
                originalBitmap.recycle();
            }
            return compatibleBitmap;
        } catch (Exception e) {
            Log.e(TAG, "格式转换失败", e);
            return originalBitmap;
        }
    }

    private int calculateInSampleSize(BitmapFactory.Options options, int reqWidth, int reqHeight) {
        int height = options.outHeight;
        int width = options.outWidth;
        int inSampleSize = 1;
        if (height > reqHeight || width > reqWidth) {
            int halfHeight = height / 2;
            int halfWidth = width / 2;
            while (halfHeight / inSampleSize >= reqHeight && halfWidth / inSampleSize >= reqWidth) {
                inSampleSize *= 2;
            }
        }
        return inSampleSize;
    }

    private String getRealPathFromURI(Uri uri) {
        try {
            return uri.getPath();
        } catch (Exception e) {
            Log.e(TAG, "获取真实路径失败", e);
            return null;
        }
    }

    public void deleteTempPhoto() {
        if (this.currentPhotoPath != null) {
            File file = new File(this.currentPhotoPath);
            if (file.exists()) {
                boolean deleted = file.delete();
                Log.i(TAG, "删除临时图片: " + (deleted ? "成功" : "失败"));
            }
        }
    }

    public String getCurrentPhotoPath() {
        return this.currentPhotoPath;
    }

    public void release() {
        deleteTempPhoto();
        this.currentPhotoPath = null;
        Log.i(TAG, "相机助手资源已释放");
    }
}
