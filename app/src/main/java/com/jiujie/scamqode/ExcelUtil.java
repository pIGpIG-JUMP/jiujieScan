package com.jiujie.scamqode;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.FileUtils;
import android.util.Log;
import android.webkit.MimeTypeMap;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.jiujie.scamqode.ui.main.BasicInfo;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import jxl.Workbook;
import jxl.WorkbookSettings;
import jxl.format.Alignment;
import jxl.format.Border;
import jxl.format.BorderLineStyle;
import jxl.format.Colour;
import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableFont;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes5.dex */
public class ExcelUtil {
    private static final String UTF8_ENCODING = "UTF-8";
    private static WritableFont arial14font = null;
    private static WritableCellFormat arial14format = null;
    private static WritableFont arial10font = null;
    private static WritableCellFormat arial10format = null;
    private static WritableFont arial12font = null;
    private static WritableCellFormat arial12format = null;

    private static void format() {
        try {
            WritableFont writableFont = new WritableFont(WritableFont.ARIAL, 14, WritableFont.BOLD);
            arial14font = writableFont;
            writableFont.setColour(Colour.LIGHT_BLUE);
            WritableCellFormat writableCellFormat = new WritableCellFormat(arial14font);
            arial14format = writableCellFormat;
            writableCellFormat.setAlignment(Alignment.CENTRE);
            arial14format.setBorder(Border.ALL, BorderLineStyle.THIN);
            arial14format.setBackground(Colour.VERY_LIGHT_YELLOW);
            arial10font = new WritableFont(WritableFont.ARIAL, 10, WritableFont.BOLD);
            WritableCellFormat writableCellFormat2 = new WritableCellFormat(arial10font);
            arial10format = writableCellFormat2;
            writableCellFormat2.setAlignment(Alignment.CENTRE);
            arial10format.setBorder(Border.ALL, BorderLineStyle.THIN);
            arial10format.setBackground(Colour.GRAY_25);
            arial12font = new WritableFont(WritableFont.ARIAL, 10);
            arial12format = new WritableCellFormat(arial12font);
            arial10format.setAlignment(Alignment.CENTRE);
            arial12format.setBorder(Border.ALL, BorderLineStyle.THIN);
        } catch (WriteException e) {
            e.printStackTrace();
        }
    }

    public static void initExcel(String fileName) {
        format();
        WritableWorkbook workbook = null;
        try {
            try {
                try {
                    File file = new File(fileName);
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    workbook = Workbook.createWorkbook(file);
                    WritableSheet sheet = workbook.createSheet("sheet1", 0);
                    sheet.setRowView(20, 340);
                    workbook.write();
                    if (workbook != null) {
                        workbook.close();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                if (workbook != null) {
                    workbook.close();
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    workbook.close();
                } catch (Exception e3) {
                    e3.printStackTrace();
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

    public static <T> void writeObjListToExcel(List<T> list, final String str, final Context context, String str2, String str3, String str4, String str5) {
        if (list == null || list.size() <= 0) {
            return;
        }
        WritableWorkbook writableWorkbookCreateWorkbook = null;
        InputStream fileInputStream = null;
        try {
            try {
                try {
                    new WorkbookSettings().setEncoding("UTF-8");
                    fileInputStream = new FileInputStream(new File(str));
                    writableWorkbookCreateWorkbook = Workbook.createWorkbook(new File(str), Workbook.getWorkbook(fileInputStream));
                    int i = 0;
                    WritableSheet sheet = writableWorkbookCreateWorkbook.getSheet(0);
                    sheet.addCell(new Label(0, 0, "商品信息采集表"));
                    sheet.addCell(new Label(0, 2, "物流码"));
                    sheet.addCell(new Label(1, 2, "商家单号"));
                    sheet.addCell(new Label(2, 2, "时间"));
                    sheet.addCell(new Label(3, 2, "采集时间"));
                    int i2 = 0;
                    while (i2 < list.size()) {
                        BasicInfo basicInfo = (BasicInfo) list.get(i2);
                        sheet.addCell(new Label(i, i2 + 3, basicInfo.getBarCode()));
                        sheet.addCell(new Label(1, i2 + 3, basicInfo.getCommodityRemarks()));
                        sheet.addCell(new Label(2, i2 + 3, basicInfo.getReserved2()));
                        sheet.addCell(new Label(3, i2 + 3, basicInfo.getReserved1()));
                        sheet.setRowView(i2 + 3, 350);
                        i2++;
                        i = 0;
                    }
                    writableWorkbookCreateWorkbook.write();
                    Log.i("导出Excel成功", str);
                    Toast.makeText(context, "导出Excel成功" + str, 0).show();
                    if (writableWorkbookCreateWorkbook != null) {
                        try {
                            writableWorkbookCreateWorkbook.close();
                            new Thread(new Runnable() { // from class: com.jiujie.scamqode.ExcelUtil.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    Uri uri;
                                    File file = new File(str);
                                    int currentapiVersion = Build.VERSION.SDK_INT;
                                    if (currentapiVersion >= 24) {
                                        uri = FileProvider.getUriForFile(context, "com.jiujie.scamqode.fileprovider", file);
                                    } else {
                                        uri = Uri.fromFile(file);
                                    }
                                    Log.i("filefile", String.valueOf(file));
                                    Intent shareIntent = new Intent("android.intent.action.SEND");
                                    shareIntent.setFlags(1);
                                    shareIntent.setType("*/*");
                                    shareIntent.putExtra("android.intent.extra.STREAM", uri);
                                    context.startActivity(Intent.createChooser(shareIntent, "分享到："));
                                }
                            }).start();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    fileInputStream.close();
                } catch (Throwable th) {
                    if (writableWorkbookCreateWorkbook != null) {
                        try {
                            writableWorkbookCreateWorkbook.close();
                            new Thread(new Runnable() { // from class: com.jiujie.scamqode.ExcelUtil.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    Uri uri;
                                    File file = new File(str);
                                    int currentapiVersion = Build.VERSION.SDK_INT;
                                    if (currentapiVersion >= 24) {
                                        uri = FileProvider.getUriForFile(context, "com.jiujie.scamqode.fileprovider", file);
                                    } else {
                                        uri = Uri.fromFile(file);
                                    }
                                    Log.i("filefile", String.valueOf(file));
                                    Intent shareIntent = new Intent("android.intent.action.SEND");
                                    shareIntent.setFlags(1);
                                    shareIntent.setType("*/*");
                                    shareIntent.putExtra("android.intent.extra.STREAM", uri);
                                    context.startActivity(Intent.createChooser(shareIntent, "分享到："));
                                }
                            }).start();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    if (fileInputStream == null) {
                        throw th;
                    }
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (IOException e3) {
                        e3.printStackTrace();
                        throw th;
                    }
                }
            } catch (Exception e4) {
                e4.printStackTrace();
                if (writableWorkbookCreateWorkbook != null) {
                    try {
                        writableWorkbookCreateWorkbook.close();
                        new Thread(new Runnable() { // from class: com.jiujie.scamqode.ExcelUtil.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Uri uri;
                                File file = new File(str);
                                int currentapiVersion = Build.VERSION.SDK_INT;
                                if (currentapiVersion >= 24) {
                                    uri = FileProvider.getUriForFile(context, "com.jiujie.scamqode.fileprovider", file);
                                } else {
                                    uri = Uri.fromFile(file);
                                }
                                Log.i("filefile", String.valueOf(file));
                                Intent shareIntent = new Intent("android.intent.action.SEND");
                                shareIntent.setFlags(1);
                                shareIntent.setType("*/*");
                                shareIntent.putExtra("android.intent.extra.STREAM", uri);
                                context.startActivity(Intent.createChooser(shareIntent, "分享到："));
                            }
                        }).start();
                    } catch (Exception e5) {
                        e5.printStackTrace();
                    }
                }
                if (fileInputStream == null) {
                } else {
                    fileInputStream.close();
                }
            }
        } catch (IOException e6) {
            e6.printStackTrace();
        }
    }

    public static File uriToFileApiQ(Uri uri, Context context) {
        File file = null;
        if (uri == null) {
            return null;
        }
        if (uri.getScheme().equals("file")) {
            File file2 = new File(uri.getPath());
            return file2;
        }
        if (!uri.getScheme().equals("content")) {
            return null;
        }
        ContentResolver contentResolver = context.getContentResolver();
        String displayName = (System.currentTimeMillis() + Math.round((Math.random() + 1.0d) * 1000.0d)) + "." + MimeTypeMap.getSingleton().getExtensionFromMimeType(contentResolver.getType(uri));
        try {
            InputStream is = contentResolver.openInputStream(uri);
            File cache = new File(context.getCacheDir().getAbsolutePath(), displayName);
            FileOutputStream fos = new FileOutputStream(cache);
            FileUtils.copy(is, fos);
            file = cache;
            fos.close();
            is.close();
            return file;
        } catch (IOException e) {
            e.printStackTrace();
            return file;
        }
    }
}
