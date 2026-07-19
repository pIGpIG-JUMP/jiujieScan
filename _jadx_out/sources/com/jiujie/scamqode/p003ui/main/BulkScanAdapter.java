package com.jiujie.scamqode.p003ui.main;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.jiujie.scamqode.C1092R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class BulkScanAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static final String TAG = "BulkScanAdapter";
    private static final int TYPE_HEADER = 2;
    private static final int TYPE_ITEM = 0;
    private static final int TYPE_LOADING = 1;
    private String currentOrderNumber;
    private OnItemClickListener itemClickListener;
    private OnLoadMoreListener loadMoreListener;
    private boolean isLoading = false;
    private boolean hasMoreData = true;
    private int totalCount = 0;
    private final List<BasicInfo> dataList = new ArrayList();
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("MM-dd HH:mm:ss", Locale.getDefault());

    public interface OnItemClickListener {
        void onItemClick(BasicInfo item);
    }

    public interface OnLoadMoreListener {
        void onLoadMore();
    }

    public void setOnLoadMoreListener(OnLoadMoreListener listener) {
        this.loadMoreListener = listener;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.itemClickListener = listener;
    }

    public void setCurrentOrderNumber(String orderNumber) {
        this.currentOrderNumber = orderNumber;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public void addData(List<BasicInfo> newData) {
        int startPosition = this.dataList.size();
        this.dataList.addAll(newData);
        notifyItemRangeInserted(startPosition, newData.size());
    }

    public void addSingleData(BasicInfo newData) {
        this.dataList.add(0, newData);
        notifyItemInserted(0);
    }

    public void setLoading(boolean loading) {
        if (this.isLoading != loading) {
            this.isLoading = loading;
            if (loading) {
                notifyItemInserted(this.dataList.size());
            } else {
                notifyItemRemoved(this.dataList.size());
            }
        }
    }

    public void setHasMoreData(boolean hasMore) {
        this.hasMoreData = hasMore;
    }

    public void clearData() {
        this.dataList.clear();
        notifyDataSetChanged();
    }

    public void refreshData(List<BasicInfo> newData) {
        this.dataList.clear();
        this.dataList.addAll(newData);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (position != 0 || this.currentOrderNumber == null) {
            return position == this.dataList.size() + (this.currentOrderNumber != null ? 1 : 0) ? 1 : 0;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        switch (viewType) {
            case 1:
                View loadingView = inflater.inflate(C1092R.layout.item_loading, parent, false);
                return new LoadingViewHolder(loadingView);
            case 2:
                View headerView = inflater.inflate(C1092R.layout.item_scan_header, parent, false);
                return new HeaderViewHolder(headerView);
            default:
                View itemView = inflater.inflate(C1092R.layout.item_scan_record, parent, false);
                return new ScanRecordViewHolder(itemView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof HeaderViewHolder) {
            ((HeaderViewHolder) holder).bind(this.currentOrderNumber, this.totalCount);
            return;
        }
        if (holder instanceof LoadingViewHolder) {
            ((LoadingViewHolder) holder).bind(this.isLoading, this.hasMoreData);
            return;
        }
        if (holder instanceof ScanRecordViewHolder) {
            int dataPosition = position - (this.currentOrderNumber != null ? 1 : 0);
            if (dataPosition >= 0 && dataPosition < this.dataList.size()) {
                BasicInfo item = this.dataList.get(dataPosition);
                ((ScanRecordViewHolder) holder).bind(item, dataPosition + 1);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int count = this.dataList.size();
        if (this.currentOrderNumber != null) {
            count++;
        }
        return (this.hasMoreData || this.isLoading) ? count + 1 : count;
    }

    private static class HeaderViewHolder extends RecyclerView.ViewHolder {
        private final TextView orderNumberText;
        private final TextView totalCountText;

        public HeaderViewHolder(View itemView) {
            super(itemView);
            this.orderNumberText = (TextView) itemView.findViewById(C1092R.id.tv_order_number);
            this.totalCountText = (TextView) itemView.findViewById(C1092R.id.tv_total_count);
        }

        public void bind(String orderNumber, int totalCount) {
            this.orderNumberText.setText("订单号: " + orderNumber);
            this.totalCountText.setText("总记录: " + totalCount + " 条");
        }
    }

    private static class LoadingViewHolder extends RecyclerView.ViewHolder {
        private final TextView loadingText;

        public LoadingViewHolder(View itemView) {
            super(itemView);
            this.loadingText = (TextView) itemView.findViewById(C1092R.id.tv_loading);
        }

        public void bind(boolean isLoading, boolean hasMoreData) {
            if (isLoading) {
                this.loadingText.setText("正在加载...");
            } else if (hasMoreData) {
                this.loadingText.setText("点击加载更多");
            } else {
                this.loadingText.setText("没有更多数据");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class ScanRecordViewHolder extends RecyclerView.ViewHolder {
        private final TextView barcodeText;
        private final TextView indexText;
        private final TextView productNameText;
        private final TextView quantityText;
        private final TextView supplierText;
        private final TextView timeText;

        public ScanRecordViewHolder(View itemView) {
            super(itemView);
            this.indexText = (TextView) itemView.findViewById(C1092R.id.tv_index);
            this.barcodeText = (TextView) itemView.findViewById(C1092R.id.tv_barcode);
            this.productNameText = (TextView) itemView.findViewById(C1092R.id.tv_product_name);
            this.supplierText = (TextView) itemView.findViewById(C1092R.id.tv_supplier);
            this.timeText = (TextView) itemView.findViewById(C1092R.id.tv_time);
            this.quantityText = (TextView) itemView.findViewById(C1092R.id.tv_quantity);
            itemView.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$BulkScanAdapter$ScanRecordViewHolder$4i5BqxNaPmq3u8d8ml8SBLSyYNg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$new$0$BulkScanAdapter$ScanRecordViewHolder(view);
                }
            });
        }

        public /* synthetic */ void lambda$new$0$BulkScanAdapter$ScanRecordViewHolder(View v) {
            int position = getAdapterPosition();
            int dataPosition = position - (BulkScanAdapter.this.currentOrderNumber != null ? 1 : 0);
            if (dataPosition >= 0 && dataPosition < BulkScanAdapter.this.dataList.size() && BulkScanAdapter.this.itemClickListener != null) {
                BulkScanAdapter.this.itemClickListener.onItemClick((BasicInfo) BulkScanAdapter.this.dataList.get(dataPosition));
            }
        }

        public void bind(BasicInfo item, int index) {
            this.indexText.setText(String.valueOf(index));
            this.barcodeText.setText(item.getBarCode());
            this.productNameText.setText(item.getCommodityName());
            this.supplierText.setText(item.getReserved2());
            this.quantityText.setText(item.getCommodityLong());
            try {
                String timeStr = item.getReserved1();
                if (timeStr != null && timeStr.contains("未上传")) {
                    String timestamp = timeStr.replace("未上传", "");
                    long timestampLong = Long.parseLong(timestamp);
                    Date date = new Date(timestampLong);
                    this.timeText.setText(BulkScanAdapter.this.dateFormat.format(date));
                } else {
                    this.timeText.setText("未知时间");
                }
            } catch (Exception e) {
                this.timeText.setText("时间解析错误");
            }
        }
    }

    public void checkLoadMore(int lastVisiblePosition) {
        if (!this.isLoading && this.hasMoreData && this.loadMoreListener != null && lastVisiblePosition >= getItemCount() - 5) {
            this.loadMoreListener.onLoadMore();
        }
    }

    public int getDataCount() {
        return this.dataList.size();
    }

    public BasicInfo getItem(int position) {
        int dataPosition = position - (this.currentOrderNumber != null ? 1 : 0);
        if (dataPosition >= 0 && dataPosition < this.dataList.size()) {
            return this.dataList.get(dataPosition);
        }
        return null;
    }
}
