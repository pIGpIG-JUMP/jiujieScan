package com.jiujie.scamqode.p003ui.main;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.recyclerview.widget.RecyclerView;
import com.jiujie.scamqode.C1092R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class PendingScanAdapter extends RecyclerView.Adapter<ViewHolder> {
    private List<PendingScanItem> items;
    private OnItemClickListener listener;
    private int selectedPosition = -1;

    public interface OnItemClickListener {
        void onDeleteClick(PendingScanItem item);

        void onItemClick(PendingScanItem item);
    }

    public PendingScanAdapter(List<PendingScanItem> items, OnItemClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setSelectedPosition(int position) {
        int previousPosition = this.selectedPosition;
        this.selectedPosition = position;
        if (previousPosition != -1 && previousPosition < this.items.size()) {
            notifyItemChanged(previousPosition);
        }
        int i = this.selectedPosition;
        if (i != -1 && i < this.items.size()) {
            notifyItemChanged(this.selectedPosition);
        }
    }

    public int getSelectedPosition() {
        return this.selectedPosition;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(C1092R.layout.item_pending_scan, parent, false);
        return new ViewHolder(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        PendingScanItem item = this.items.get(position);
        holder.bind(item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        private TextView tvCreateTime;
        private TextView tvCustomerName;
        private TextView tvOrderNumber;
        private TextView tvPieceCount;
        private TextView tvProductName;
        private TextView tvRemainingCount;
        private TextView tvScannedCount;

        public ViewHolder(View itemView) {
            super(itemView);
            this.tvOrderNumber = (TextView) itemView.findViewById(C1092R.id.tv_order_number);
            this.tvCustomerName = (TextView) itemView.findViewById(C1092R.id.tv_customer_name);
            this.tvProductName = (TextView) itemView.findViewById(C1092R.id.tv_product_name);
            this.tvPieceCount = (TextView) itemView.findViewById(C1092R.id.tv_piece_count);
            this.tvScannedCount = (TextView) itemView.findViewById(C1092R.id.tv_scanned_count);
            this.tvRemainingCount = (TextView) itemView.findViewById(C1092R.id.tv_remaining_count);
            this.tvCreateTime = (TextView) itemView.findViewById(C1092R.id.tv_create_time);
            itemView.setOnClickListener(new View.OnClickListener() { // from class: com.jiujie.scamqode.ui.main.-$$Lambda$PendingScanAdapter$ViewHolder$TnOAapXIMQNhuHHnzforhlCTC4Q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$new$0$PendingScanAdapter$ViewHolder(view);
                }
            });
        }

        public /* synthetic */ void lambda$new$0$PendingScanAdapter$ViewHolder(View v) {
            int position = getAdapterPosition();
            if (position != -1 && position < PendingScanAdapter.this.items.size()) {
                PendingScanAdapter.this.setSelectedPosition(position);
                if (PendingScanAdapter.this.listener != null) {
                    PendingScanAdapter.this.listener.onItemClick((PendingScanItem) PendingScanAdapter.this.items.get(position));
                }
            }
        }

        public void bind(PendingScanItem item) {
            this.tvOrderNumber.setText(item.getOrderNumber());
            this.tvCustomerName.setText("客户：" + item.getCustomerName());
            this.tvProductName.setText(item.getProductName());
            this.tvPieceCount.setText("总件数: " + item.getPieceCount());
            this.tvScannedCount.setText("已扫: " + item.getScannedCount());
            this.tvRemainingCount.setText("剩余: " + item.getRemainingCount());
            boolean isSelected = getAdapterPosition() == PendingScanAdapter.this.selectedPosition;
            if (isSelected) {
                if (item.isCompleted()) {
                    this.itemView.setBackgroundResource(C1092R.drawable.shape_pending_scan_selected_green);
                } else {
                    this.itemView.setBackgroundResource(C1092R.drawable.shape_pending_scan_selected);
                }
            } else if (item.isCompleted()) {
                this.itemView.setBackgroundColor(Color.parseColor("#C8E6C9"));
            } else {
                this.itemView.setBackgroundColor(-1);
            }
            if (item.isCompleted()) {
                this.tvRemainingCount.setTextColor(Color.parseColor("#4CAF50"));
            } else {
                this.tvRemainingCount.setTextColor(SupportMenu.CATEGORY_MASK);
            }
            SimpleDateFormat sdf = new SimpleDateFormat("MM-dd HH:mm", Locale.getDefault());
            String timeStr = sdf.format(new Date(item.getCreateTime()));
            this.tvCreateTime.setText(timeStr);
        }
    }
}
