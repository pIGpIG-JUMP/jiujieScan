package com.jiujie.scamqode;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import androidx.core.content.ContextCompat;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class ImageSaveUtil {
    public static Uri saveAlbum(Context context, Bitmap bitmap, Bitmap.CompressFormat format, int quality, boolean recycle) {
        String suffix;
        Uri contentUri;
        if (Bitmap.CompressFormat.JPEG == format) {
            suffix = "JPG";
        } else {
            suffix = format.name();
        }
        String fileName = System.currentTimeMillis() + "_" + quality + "." + suffix;
        if (Build.VERSION.SDK_INT < 29) {
            if (!isGranted(context)) {
                Log.e("ImageUtils", "save to album need storage permission");
                return null;
            }
            File picDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
            File destFile = new File(picDir, fileName);
            if (!save(bitmap, destFile, format, quality, recycle) || !destFile.exists()) {
                return null;
            }
            Uri uri = Uri.parse("file://" + destFile.getAbsolutePath());
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(uri);
            context.sendBroadcast(intent);
            return uri;
        }
        if (Environment.getExternalStorageState().equals("mounted")) {
            contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else {
            contentUri = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", fileName);
        contentValues.put("mime_type", "image/*");
        contentValues.put("relative_path", Environment.DIRECTORY_DCIM + "/");
        contentValues.put("is_pending", (Integer) 1);
        Uri uri2 = context.getContentResolver().insert(contentUri, contentValues);
        if (uri2 == null) {
            return null;
        }
        OutputStream os = null;
        try {
            os = context.getContentResolver().openOutputStream(uri2);
            bitmap.compress(format, quality, os);
            contentValues.clear();
            contentValues.put("is_pending", (Integer) 0);
            return uri2;
        } catch (Exception e) {
            e.printStackTrace();
            context.getContentResolver().delete(uri2, null, null);
            return null;
        } finally {
            if (os != null) {
                try {
                    os.close();
                } catch (IOException e2) {
                }
            }
        }
    }

    public static Uri saveAlbumIMG(Context context, Bitmap bitmap, Bitmap.CompressFormat format, int quality, boolean recycle) {
        String suffix;
        Uri contentUri;
        if (Bitmap.CompressFormat.JPEG == format) {
            suffix = "JPG";
        } else {
            suffix = format.name();
        }
        String fileName = System.currentTimeMillis() + "_" + quality + "." + suffix;
        if (Build.VERSION.SDK_INT < 29) {
            if (!isGranted(context)) {
                Log.e("ImageUtils", "save to album need storage permission");
                return null;
            }
            File picDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
            File destFile = new File(picDir, fileName);
            if (!save(bitmap, destFile, format, quality, recycle) || !destFile.exists()) {
                return null;
            }
            Uri uri = Uri.parse("file://" + destFile.getAbsolutePath());
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(uri);
            context.sendBroadcast(intent);
            return uri;
        }
        if (Environment.getExternalStorageState().equals("mounted")) {
            contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else {
            contentUri = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", fileName);
        contentValues.put("mime_type", "image/*");
        contentValues.put("relative_path", Environment.DIRECTORY_DCIM + "/");
        contentValues.put("is_pending", (Integer) 1);
        Uri uri2 = context.getContentResolver().insert(contentUri, contentValues);
        if (uri2 == null) {
            return null;
        }
        OutputStream os = null;
        try {
            os = context.getContentResolver().openOutputStream(uri2);
            bitmap.compress(format, quality, os);
            contentValues.clear();
            contentValues.put("is_pending", (Integer) 0);
            context.getContentResolver().update(uri2, contentValues, null, null);
            return uri2;
        } catch (Exception e) {
            e.printStackTrace();
            context.getContentResolver().delete(uri2, null, null);
            return null;
        } finally {
            if (os != null) {
                try {
                    os.close();
                } catch (IOException e2) {
                }
            }
        }
    }

    public static boolean save(Bitmap bitmap, File file, Bitmap.CompressFormat format, int quality, boolean recycle) {
        if (isEmptyBitmap(bitmap)) {
            Log.e("ImageUtils", "bitmap is empty.");
            return false;
        }
        if (bitmap.isRecycled()) {
            Log.e("ImageUtils", "bitmap is recycled.");
            return false;
        }
        if (!createFile(file, true)) {
            Log.e("ImageUtils", "create or delete file <$file> failed.");
            return false;
        }
        OutputStream os = null;
        boolean ret = false;
        try {
            try {
                os = new BufferedOutputStream(new FileOutputStream(file));
                ret = bitmap.compress(format, quality, os);
                if (recycle && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                os.close();
            } catch (IOException e) {
                e.printStackTrace();
                if (os != null) {
                    try {
                        os.close();
                    } catch (IOException ignored) {
                    }
                }
            }
            return ret;
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    os.close();
                } catch (IOException e3) {
                }
            }
            if (th instanceof RuntimeException) {
                throw (RuntimeException) th;
            }
            if (th instanceof Error) {
                throw (Error) th;
            }
            throw new RuntimeException(th);
        }
    }

    private static boolean isEmptyBitmap(Bitmap bitmap) {
        return bitmap == null || bitmap.isRecycled() || bitmap.getWidth() == 0 || bitmap.getHeight() == 0;
    }

    private static boolean createFile(File file, boolean isDeleteOldFile) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            if (isDeleteOldFile) {
                if (!file.delete()) {
                    return false;
                }
            } else {
                return file.isFile();
            }
        }
        if (!createDir(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            return false;
        }
    }

    private static boolean createDir(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isDirectory();
        }
        return file.mkdirs();
    }

    private static boolean isGranted(Context context) {
        return Build.VERSION.SDK_INT < 23 || ContextCompat.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }
}
