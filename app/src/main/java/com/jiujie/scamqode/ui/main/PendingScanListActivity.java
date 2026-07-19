package com.jiujie.scamqode.ui.main;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jiujie.scamqode.MainActivity;
import com.jiujie.scamqode.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PendingScanListActivity extends AppCompatActivity implements PendingScanAdapter.OnItemClickListener {
    private static final String TAG = "PendingScanListActivity";
    private PendingScanAdapter adapter;
    private Button btnClearCompleted;
    private Button btnRefresh;
    private PendingScanDao pendingScanDao;
    private List<PendingScanItem> pendingScanItems;
    private BroadcastReceiver pendingUpdateReceiver;
    private RecyclerView recyclerView;
    private StudentDataBase studentDb;
    private LinearLayout tvEmpty;
    private TextView tvStats;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pending_scan_list);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("待扫码列表");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        initViews();
        initDatabase();
        initRecyclerView();
        loadData();
        registerPendingUpdateReceiver();
    }

    private void initViews() {
        this.recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.tvStats = (TextView) findViewById(R.id.tv_stats);
        this.btnClearCompleted = (Button) findViewById(R.id.btn_clear_completed);
        this.btnRefresh = (Button) findViewById(R.id.btn_refresh);
        this.tvEmpty = (LinearLayout) findViewById(R.id.tv_empty);
        this.btnClearCompleted.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$QcI5N0Ku-NzmKmpNkp5mbIEJkNw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PendingScanListActivity.this.lambda$initViews$0$PendingScanListActivity(view);
            }
        });
        this.btnRefresh.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$MPwHu1p86lz4gtJnZC4vM1xihMg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PendingScanListActivity.this.lambda$initViews$1$PendingScanListActivity(view);
            }
        });
        this.btnRefresh.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$MEUr005RjLIh5eMtG7VN7SGuiWc
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return PendingScanListActivity.this.lambda$initViews$2$PendingScanListActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initViews$0$PendingScanListActivity(View v) {
        clearCompletedItems();
    }

    public /* synthetic */ void lambda$initViews$1$PendingScanListActivity(View v) {
        refreshData();
    }

    public /* synthetic */ boolean lambda$initViews$2$PendingScanListActivity(View v) {
        cleanDuplicateItems();
        return true;
    }

    private void initDatabase() {
        StudentDataBase database = StudentDataBase.getDatabase(this);
        this.studentDb = database;
        this.pendingScanDao = database.pendingScanDao();
    }

    private void initRecyclerView() {
        this.pendingScanItems = new ArrayList();
        this.adapter = new PendingScanAdapter(this.pendingScanItems, this);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.recyclerView.setAdapter(this.adapter);
        this.recyclerView.setItemAnimator(null);
        float buttonWidth = getResources().getDisplayMetrics().density * 60.0f;
        ItemTouchHelper.SimpleCallback swipeToDeleteCallback = new AnonymousClass1(0, 4, buttonWidth);
        new ItemTouchHelper(swipeToDeleteCallback).attachToRecyclerView(this.recyclerView);
    }

    /* JADX INFO: renamed from: com.jiujie.scamqode.ui.main.PendingScanListActivity$1, reason: invalid class name */
    class AnonymousClass1 extends ItemTouchHelper.SimpleCallback {
        private final Paint backgroundPaint;
        private final RectF[] lastDeleteRect;
        private final int[] openedPosition;
        private final Paint textPaint;
        final /* synthetic */ float val$buttonWidth;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int dragDirs, int swipeDirs, final float val$buttonWidth) {
            super(dragDirs, swipeDirs);
            this.val$buttonWidth = val$buttonWidth;
            this.backgroundPaint = createBackgroundPaint();
            this.textPaint = createTextPaint();
            this.lastDeleteRect = new RectF[1];
            this.openedPosition = new int[]{-1};
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public float getSwipeThreshold(RecyclerView.ViewHolder viewHolder) {
            return 0.2f;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public float getSwipeEscapeVelocity(float defaultValue) {
            return defaultValue;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
            return false;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
            final int position = viewHolder.getAdapterPosition();
            if (position < 0 || position >= PendingScanListActivity.this.pendingScanItems.size()) {
                PendingScanListActivity.this.adapter.notifyDataSetChanged();
            } else {
                final PendingScanItem item = (PendingScanItem) PendingScanListActivity.this.pendingScanItems.get(position);
                new AlertDialog.Builder(PendingScanListActivity.this).setTitle("删除确认").setMessage("确定删除该记录？").setPositiveButton("删除", new DialogInterface.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$1$1osEAnCFNBa9p7ylPLeUvoeIDqs
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        AnonymousClass1.this.lambda$onSwiped$3$PendingScanListActivity$1(item, position, dialogInterface, i);
                    }
                }).setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$1$duKWYnXvhy_wuGHB7XnLc44B6ow
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        AnonymousClass1.this.lambda$onSwiped$4$PendingScanListActivity$1(position, dialogInterface, i);
                    }
                }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$1$TCkL9dueNw4C6fy7N_-F3z5HDj0
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        AnonymousClass1.this.lambda$onSwiped$5$PendingScanListActivity$1(position, dialogInterface);
                    }
                }).show();
            }
        }

        public /* synthetic */ void lambda$onSwiped$3$PendingScanListActivity$1(final PendingScanItem item, final int position, DialogInterface d, int w) {
            new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$1$3rfaPaBbFm__H-4uVT_O9TcPKqA
                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass1.this.lambda$onSwiped$2$PendingScanListActivity$1(item, position);
                }
            }).start();
        }

        public /* synthetic */ void lambda$onSwiped$2$PendingScanListActivity$1(PendingScanItem item, final int position) {
            try {
                PendingScanListActivity.this.pendingScanDao.deletePendingScanItemById(item.getId());
                PendingScanListActivity.this.runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$1$L5lhKP5HGwZdw2u-oV67LDtynLg
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass1.this.lambda$onSwiped$0$PendingScanListActivity$1();
                    }
                });
            } catch (Exception e) {
                PendingScanListActivity.this.runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$1$SsuDTlMkz-sgWij59w2XqvI8YmM
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass1.this.lambda$onSwiped$1$PendingScanListActivity$1(position);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onSwiped$0$PendingScanListActivity$1() {
            PendingScanListActivity.this.loadData();
        }

        public /* synthetic */ void lambda$onSwiped$1$PendingScanListActivity$1(int position) {
            PendingScanListActivity.this.adapter.notifyItemChanged(position);
        }

        public /* synthetic */ void lambda$onSwiped$4$PendingScanListActivity$1(int position, DialogInterface d, int w) {
            PendingScanListActivity.this.adapter.notifyItemChanged(position);
        }

        public /* synthetic */ void lambda$onSwiped$5$PendingScanListActivity$1(int position, DialogInterface dialog) {
            PendingScanListActivity.this.adapter.notifyItemChanged(position);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            super.clearView(recyclerView, viewHolder);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onChildDraw(Canvas c, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float dX, float dY, int actionState, boolean isCurrentlyActive) {
            View itemView = viewHolder.itemView;
            int position = viewHolder.getAdapterPosition();
            float right = itemView.getRight();
            float top = itemView.getTop();
            float bottom = itemView.getBottom();
            float clampedDx = dX;
            float f = this.val$buttonWidth;
            if (clampedDx < (-f)) {
                clampedDx = -f;
            }
            if (clampedDx > 0.0f) {
                clampedDx = 0.0f;
            }
            if (actionState == 1) {
                itemView.setTranslationX(clampedDx);
                RectF bg = new RectF(right - this.val$buttonWidth, top, right, bottom);
                c.drawRect(bg, this.backgroundPaint);
                float textWidth = this.textPaint.measureText("删除");
                float textX = (right - (this.val$buttonWidth / 2.0f)) - (textWidth / 2.0f);
                float textY = (top + ((bottom - top) / 2.0f)) - ((this.textPaint.ascent() + this.textPaint.descent()) / 2.0f);
                c.drawText("删除", textX, textY, this.textPaint);
                this.lastDeleteRect[0] = bg;
                if (!isCurrentlyActive) {
                    float fAbs = Math.abs(dX);
                    float f2 = this.val$buttonWidth;
                    if (fAbs <= 0.35f * f2) {
                        int[] iArr = this.openedPosition;
                        if (iArr[0] == position) {
                            iArr[0] = -1;
                            itemView.setTranslationX(0.0f);
                            return;
                        }
                        return;
                    }
                    this.openedPosition[0] = position;
                    itemView.setTranslationX(-f2);
                    return;
                }
                return;
            }
            if (this.openedPosition[0] == position) {
                itemView.setTranslationX(-f);
                RectF bg2 = new RectF(right - this.val$buttonWidth, top, right, bottom);
                c.drawRect(bg2, this.backgroundPaint);
                float textWidth2 = this.textPaint.measureText("删除");
                float textX2 = (right - (this.val$buttonWidth / 2.0f)) - (textWidth2 / 2.0f);
                float textY2 = (((bottom - top) / 2.0f) + top) - ((this.textPaint.ascent() + this.textPaint.descent()) / 2.0f);
                c.drawText("删除", textX2, textY2, this.textPaint);
                this.lastDeleteRect[0] = bg2;
                return;
            }
            itemView.setTranslationX(0.0f);
        }

        private Paint createBackgroundPaint() {
            Paint p = new Paint();
            p.setColor(Color.parseColor("#F44336"));
            p.setStyle(Paint.Style.FILL);
            return p;
        }

        private Paint createTextPaint() {
            Paint p = new Paint(1);
            p.setColor(-1);
            p.setTextSize(42.0f);
            return p;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadData() {
        Log.i(TAG, "开始加载待扫码数据");
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$Sb0ch9FpyMkGrOn-Q21fTd2s6Fw
            @Override // java.lang.Runnable
            public final void run() {
                PendingScanListActivity.this.lambda$loadData$5$PendingScanListActivity();
            }
        }).start();
    }

    public /* synthetic */ void lambda$loadData$5$PendingScanListActivity() {
        try {
            final List<PendingScanItem> items = this.pendingScanDao.getDistinctPendingScanItems();
            Log.i(TAG, "从数据库加载到 " + items.size() + " 个去重后的项目");
            runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$DtuyYB5L5tSoNuAdZWC_3U9UcJ4
                @Override // java.lang.Runnable
                public final void run() {
                    PendingScanListActivity.this.lambda$loadData$3$PendingScanListActivity(items);
                }
            });
        } catch (Exception e) {
            Log.e(TAG, "加载数据失败", e);
            e.printStackTrace();
            runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$s9mi3ovjGc_Clr-PeNohHvdSvLI
                @Override // java.lang.Runnable
                public final void run() {
                    PendingScanListActivity.this.lambda$loadData$4$PendingScanListActivity(e);
                }
            });
        }
    }

    public /* synthetic */ void lambda$loadData$3$PendingScanListActivity(List items) {
        this.pendingScanItems.clear();
        this.pendingScanItems.addAll(items);
        this.adapter.notifyDataSetChanged();
        updateStats();
        updateEmptyState();
        Log.i(TAG, "UI更新完成，当前显示 " + this.pendingScanItems.size() + " 个项目");
    }

    public /* synthetic */ void lambda$loadData$4$PendingScanListActivity(Exception e) {
        Toast.makeText(this, "加载数据失败: " + e.getMessage(), 0).show();
    }

    private void updateStats() {
        int totalCount = this.pendingScanItems.size();
        int completedCount = 0;
        int incompleteCount = 0;
        for (PendingScanItem item : this.pendingScanItems) {
            if (item.isCompleted()) {
                completedCount++;
            } else {
                incompleteCount++;
            }
        }
        this.tvStats.setText(String.format("总计: %d | 已完成: %d | 待扫码: %d", Integer.valueOf(totalCount), Integer.valueOf(completedCount), Integer.valueOf(incompleteCount)));
    }

    private void updateEmptyState() {
        if (this.pendingScanItems.isEmpty()) {
            this.tvEmpty.setVisibility(0);
            this.recyclerView.setVisibility(8);
        } else {
            this.tvEmpty.setVisibility(8);
            this.recyclerView.setVisibility(0);
        }
    }

    private void clearCompletedItems() {
        new AlertDialog.Builder(this).setTitle("确认清理").setMessage("确定要清理所有数据吗？此操作不可恢复！").setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$0-YvjcMpmwLTbP-WuO3BCKEzYVU
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PendingScanListActivity.this.lambda$clearCompletedItems$9$PendingScanListActivity(dialogInterface, i);
            }
        }).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    public /* synthetic */ void lambda$clearCompletedItems$9$PendingScanListActivity(DialogInterface dialog, int which) {
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$yAYCAbo1__Y1xuksPbbIzjxA-r0
            @Override // java.lang.Runnable
            public final void run() {
                PendingScanListActivity.this.lambda$clearCompletedItems$8$PendingScanListActivity();
            }
        }).start();
    }

    public /* synthetic */ void lambda$clearCompletedItems$8$PendingScanListActivity() {
        try {
            final int totalCount = this.pendingScanItems.size();
            this.pendingScanDao.clearAll();
            runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$RlhsO8F-P1ax_Rd5K4kn_jjAQ_I
                @Override // java.lang.Runnable
                public final void run() {
                    PendingScanListActivity.this.lambda$clearCompletedItems$6$PendingScanListActivity(totalCount);
                }
            });
        } catch (Exception e) {
            Log.e(TAG, "清理全部数据失败", e);
            runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$bso2FdAY0hTH68oRhmVnNbG0oFA
                @Override // java.lang.Runnable
                public final void run() {
                    PendingScanListActivity.this.lambda$clearCompletedItems$7$PendingScanListActivity(e);
                }
            });
        }
    }

    public /* synthetic */ void lambda$clearCompletedItems$6$PendingScanListActivity(int totalCount) {
        Toast.makeText(this, "已清理 " + totalCount + " 条数据", 0).show();
        loadData();
    }

    public /* synthetic */ void lambda$clearCompletedItems$7$PendingScanListActivity(Exception e) {
        Toast.makeText(this, "清理失败: " + e.getMessage(), 0).show();
    }

    private void refreshData() {
        Toast.makeText(this, "正在刷新...", 0).show();
        loadData();
    }

    @Override // com.jiujie.scamqode.ui.main.PendingScanAdapter.OnItemClickListener
    public void onItemClick(PendingScanItem item) {
        Log.i(TAG, "点击项目: " + item.getOrderNumber());
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.putExtra("isFromPendingList", true);
        intent.putExtra("orderNumber", item.getOrderNumber());
        intent.putExtra("customerName", item.getCustomerName());
        intent.putExtra("productName", item.getProductName());
        intent.putExtra("orderDate", item.getOrderDate());
        intent.putExtra("pieceCount", item.getPieceCount());
        intent.putExtra("pendingScanItemId", item.getId());
        startActivity(intent);
        finish();
        Toast.makeText(this, "正在跳转到扫码界面...", 0).show();
    }

    @Override // com.jiujie.scamqode.ui.main.PendingScanAdapter.OnItemClickListener
    public void onDeleteClick(final PendingScanItem item) {
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$4l6HyrXGZ3-8u_YU7pTke4XtquQ
            @Override // java.lang.Runnable
            public final void run() {
                PendingScanListActivity.this.lambda$onDeleteClick$12$PendingScanListActivity(item);
            }
        }).start();
    }

    public /* synthetic */ void lambda$onDeleteClick$12$PendingScanListActivity(PendingScanItem item) {
        try {
            this.pendingScanDao.deletePendingScanItemById(item.getId());
            runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$SDYL1LsKg0ByFU5Py-_y6r1OFnA
                @Override // java.lang.Runnable
                public final void run() {
                    PendingScanListActivity.this.lambda$onDeleteClick$10$PendingScanListActivity();
                }
            });
        } catch (Exception e) {
            Log.e(TAG, "删除项目失败", e);
            runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$DW4hrvhAxH1awVERD_Bn3Dg_PCg
                @Override // java.lang.Runnable
                public final void run() {
                    PendingScanListActivity.this.lambda$onDeleteClick$11$PendingScanListActivity(e);
                }
            });
        }
    }

    public /* synthetic */ void lambda$onDeleteClick$10$PendingScanListActivity() {
        Toast.makeText(this, "已删除项目", 0).show();
        loadData();
    }

    public /* synthetic */ void lambda$onDeleteClick$11$PendingScanListActivity(Exception e) {
        Toast.makeText(this, "删除失败: " + e.getMessage(), 0).show();
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        loadData();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "Activity销毁，数据库连接由Room自动管理");
        BroadcastReceiver broadcastReceiver = this.pendingUpdateReceiver;
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (Exception e) {
            }
        }
    }

    private void registerPendingUpdateReceiver() {
        if (this.pendingUpdateReceiver != null) {
            return;
        }
        this.pendingUpdateReceiver = new BroadcastReceiver() { // from class: com.jiujie.scamqode.ui.main.PendingScanListActivity.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                String action = intent != null ? intent.getAction() : null;
                if ("com.jiujie.scamqode.PENDING_SCAN_UPDATED".equals(action)) {
                    Log.i(PendingScanListActivity.TAG, "收到待扫码列表更新广播，刷新数据");
                    PendingScanListActivity.this.loadData();
                }
            }
        };
        IntentFilter filter = new IntentFilter("com.jiujie.scamqode.PENDING_SCAN_UPDATED");
        registerReceiver(this.pendingUpdateReceiver, filter);
    }

    private void cleanDuplicateItems() {
        Log.i(TAG, "开始清理重复记录");
        new Thread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$YMX482XaUkKsQJ0m9VttErI0dAE
            @Override // java.lang.Runnable
            public final void run() {
                PendingScanListActivity.this.lambda$cleanDuplicateItems$15$PendingScanListActivity();
            }
        }).start();
    }

    public /* synthetic */ void lambda$cleanDuplicateItems$15$PendingScanListActivity() {
        try {
            final int removedCount = this.pendingScanDao.removeDuplicateItems();
            runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$TSTyetYrveI5MzMa1BkNN-0X7p0
                @Override // java.lang.Runnable
                public final void run() {
                    PendingScanListActivity.this.lambda$cleanDuplicateItems$13$PendingScanListActivity(removedCount);
                }
            });
        } catch (Exception e) {
            Log.e(TAG, "清理重复记录失败", e);
            runOnUiThread(new Runnable() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanListActivity$27pXQlh4thAgdN2XeQhoTQUHoY0
                @Override // java.lang.Runnable
                public final void run() {
                    PendingScanListActivity.this.lambda$cleanDuplicateItems$14$PendingScanListActivity(e);
                }
            });
        }
    }

    public /* synthetic */ void lambda$cleanDuplicateItems$13$PendingScanListActivity(int removedCount) {
        Toast.makeText(this, "已清理 " + removedCount + " 条重复记录", 0).show();
        loadData();
        Log.i(TAG, "重复记录清理完成，已移除 " + removedCount + " 条记录");
    }

    public /* synthetic */ void lambda$cleanDuplicateItems$14$PendingScanListActivity(Exception e) {
        Toast.makeText(this, "清理失败: " + e.getMessage(), 0).show();
    }
}
