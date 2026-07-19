package com.lcw.library.imagepicker.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.lcw.library.imagepicker.C1230R;
import com.lcw.library.imagepicker.data.MediaFolder;
import com.lcw.library.imagepicker.manager.ConfigManager;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ImageFoldersAdapter extends RecyclerView.Adapter<ViewHolder> {
    private Context mContext;
    private int mCurrentImageFolderIndex;
    private OnImageFolderChangeListener mImageFolderChangeListener;
    private List<MediaFolder> mMediaFolderList;

    public interface OnImageFolderChangeListener {
        void onImageFolderChange(View view, int i);
    }

    public ImageFoldersAdapter(Context context, List<MediaFolder> mediaFolderList, int position) {
        this.mContext = context;
        this.mMediaFolderList = mediaFolderList;
        this.mCurrentImageFolderIndex = position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(this.mContext).inflate(C1230R.layout.item_recyclerview_folder, (ViewGroup) null));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, final int position) {
        MediaFolder mediaFolder = this.mMediaFolderList.get(position);
        String folderCover = mediaFolder.getFolderCover();
        String folderName = mediaFolder.getFolderName();
        int imageSize = mediaFolder.getMediaFileList().size();
        if (!TextUtils.isEmpty(folderName)) {
            holder.mFolderName.setText(folderName);
        }
        holder.mImageSize.setText(String.format(this.mContext.getString(C1230R.string.image_num), Integer.valueOf(imageSize)));
        if (this.mCurrentImageFolderIndex == position) {
            holder.mImageFolderCheck.setVisibility(0);
        } else {
            holder.mImageFolderCheck.setVisibility(8);
        }
        try {
            ConfigManager.getInstance().getImageLoader().loadImage(holder.mImageCover, folderCover);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.mImageFolderChangeListener != null) {
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.lcw.library.imagepicker.adapter.ImageFoldersAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ImageFoldersAdapter.this.mCurrentImageFolderIndex = position;
                    ImageFoldersAdapter.this.notifyDataSetChanged();
                    ImageFoldersAdapter.this.mImageFolderChangeListener.onImageFolderChange(view, position);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<MediaFolder> list = this.mMediaFolderList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        private TextView mFolderName;
        private ImageView mImageCover;
        private ImageView mImageFolderCheck;
        private TextView mImageSize;

        public ViewHolder(View itemView) {
            super(itemView);
            this.mImageCover = (ImageView) itemView.findViewById(C1230R.id.iv_item_imageCover);
            this.mFolderName = (TextView) itemView.findViewById(C1230R.id.tv_item_folderName);
            this.mImageSize = (TextView) itemView.findViewById(C1230R.id.tv_item_imageSize);
            this.mImageFolderCheck = (ImageView) itemView.findViewById(C1230R.id.iv_item_check);
        }
    }

    public void setOnImageFolderChangeListener(OnImageFolderChangeListener onItemClickListener) {
        this.mImageFolderChangeListener = onItemClickListener;
    }
}
