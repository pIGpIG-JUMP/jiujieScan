package com.jiujie.scamqode;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.tabs.TabLayout;
import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;
import com.jiujie.scamqode.p003ui.main.PendingScanFillEvent;
import com.jiujie.scamqode.p003ui.main.SectionsPagerAdapter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes5.dex */
public class MainActivity extends AppCompatActivity {
    private static final long SCAN_COOLDOWN_MS = 1000;
    boolean aBoolean = false;
    String DB_PATH = "/data/data/com.jiujie.scamqode/databases/";
    String DB_NAME = "scamcodeDB";
    private String lastScannedBarcode = null;
    private long lastScanTime = 0;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        setContentView(C1092R.layout.activity_main);
        SectionsPagerAdapter sectionsPagerAdapter = new SectionsPagerAdapter(this, getSupportFragmentManager());
        ViewPager viewPager = (ViewPager) findViewById(C1092R.id.view_pager);
        viewPager.setAdapter(sectionsPagerAdapter);
        TabLayout tabs = (TabLayout) findViewById(C1092R.id.tabs);
        tabs.setupWithViewPager(viewPager);
        FloatingActionButton fab = (FloatingActionButton) findViewById(C1092R.id.fab);
        createDB();
        handlePendingScanIntent();
        fab.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.MainActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Snackbar.make(view, "Replace with your own action", 0).setAction("Action", (View.OnClickListener) null).show();
            }
        });
        boolean hasrefuse = ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.CAMERA");
        Log.i("hasrefuse", String.valueOf(hasrefuse));
        if (!hasrefuse) {
            if (ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") != 0) {
                ActivityCompat.requestPermissions(this, new String[]{"android.permission.CAMERA"}, 200);
                return;
            }
            return;
        }
        showPermissionDialog();
    }

    private void createDB() {
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.MainActivity.2
            @Override // java.lang.Runnable
            public void run() {
                System.out.println("检查 SQLite 数据库文件是否存在---" + MainActivity.this.DB_PATH + MainActivity.this.DB_NAME);
                if (!new File(MainActivity.this.DB_PATH + MainActivity.this.DB_NAME).exists()) {
                    File f = new File(MainActivity.this.DB_PATH);
                    if (!f.exists()) {
                        f.mkdir();
                    }
                    System.out.println("检查 SQLite 数据库文件是否存在");
                    try {
                        InputStream is = MainActivity.this.getBaseContext().getAssets().open(MainActivity.this.DB_NAME);
                        OutputStream os = new FileOutputStream(MainActivity.this.DB_PATH + MainActivity.this.DB_NAME);
                        byte[] buffer = new byte[1024];
                        while (true) {
                            int length = is.read(buffer);
                            if (length > 0) {
                                os.write(buffer, 0, length);
                            } else {
                                os.flush();
                                os.close();
                                is.close();
                                return;
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }).start();
    }

    void showPermissionDialog() {
        AlertDialog dialog = new AlertDialog.Builder(this).setTitle(getString(C1092R.string.error)).setMessage(getString(C1092R.string.need_permission)).setNegativeButton(getString(C1092R.string.cancel), new DialogInterface.OnClickListener() { // from class: com.jiujie.scamqode.MainActivity.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog2, int which) {
                dialog2.dismiss();
            }
        }).setPositiveButton(getString(C1092R.string.setting), new DialogInterface.OnClickListener() { // from class: com.jiujie.scamqode.MainActivity.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog2, int which) {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.addFlags(268435456);
                Uri uri = Uri.fromParts("package", MainActivity.this.getPackageName(), null);
                intent.setData(uri);
                MainActivity.this.startActivity(intent);
            }
        }).create();
        dialog.show();
        dialog.getButton(-1).setTextColor(getResources().getColor(C1092R.color.colorPink));
        dialog.getButton(-2).setTextColor(-7829368);
    }

    public void initPermission() {
        boolean hasrefuse = ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.READ_EXTERNAL_STORAGE");
        Log.i("hasrefuse", String.valueOf(hasrefuse));
        if (!hasrefuse && ContextCompat.checkSelfPermission(this, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, 201);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        IntentResult result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);
        if (result == null || result.getContents() == null) {
            super.onActivityResult(requestCode, resultCode, data);
            getSupportFragmentManager().getFragments();
            if (getSupportFragmentManager().getFragments().size() > 0) {
                List<Fragment> fragments = getSupportFragmentManager().getFragments();
                for (Fragment mFragment : fragments) {
                    mFragment.onActivityResult(requestCode, resultCode, data);
                }
                return;
            }
            return;
        }
        String barcode = result.getContents();
        long currentTime = System.currentTimeMillis();
        if (barcode.equals(this.lastScannedBarcode) && currentTime - this.lastScanTime < 1000) {
            Log.w("MainActivity", "忽略重复扫码: " + barcode);
            return;
        }
        this.lastScannedBarcode = barcode;
        this.lastScanTime = currentTime;
        EventBus.getDefault().post(new FirstAEvent(barcode));
    }

    private void handlePendingScanIntent() {
        Intent intent = getIntent();
        if (intent != null && intent.getBooleanExtra("isFromPendingList", false)) {
            String orderNumber = intent.getStringExtra("orderNumber");
            String customerName = intent.getStringExtra("customerName");
            String productName = intent.getStringExtra("productName");
            String orderDate = intent.getStringExtra("orderDate");
            int pieceCount = intent.getIntExtra("pieceCount", 0);
            long pendingScanItemId = intent.getLongExtra("pendingScanItemId", -1L);
            if (orderNumber != null) {
                Log.i("MainActivity", "收到待扫码参数: " + orderNumber + ", " + customerName + ", " + productName);
                PendingScanFillEvent event = new PendingScanFillEvent(orderNumber, customerName, productName, orderDate, pieceCount, pendingScanItemId);
                EventBus.getDefault().post(event);
                Log.i("MainActivity", "已发送PendingScanFillEvent: " + event.toString());
            }
        }
    }
}
