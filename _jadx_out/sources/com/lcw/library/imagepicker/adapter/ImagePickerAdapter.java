package com.lcw.library.imagepicker.adapter;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.lcw.library.imagepicker.C1230R;
import com.lcw.library.imagepicker.data.MediaFile;
import com.lcw.library.imagepicker.manager.ConfigManager;
import com.lcw.library.imagepicker.manager.SelectionManager;
import com.lcw.library.imagepicker.utils.Utils;
import com.lcw.library.imagepicker.view.SquareImageView;
import com.lcw.library.imagepicker.view.SquareRelativeLayout;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ImagePickerAdapter extends RecyclerView.Adapter<BaseHolder> {
    private boolean isShowCamera = ConfigManager.getInstance().isShowCamera();
    private Context mContext;
    private List<MediaFile> mMediaFileList;
    private OnItemClickListener mOnItemClickListener;

    public interface OnItemClickListener {
        void onMediaCheck(View view, int i);

        void onMediaClick(View view, int i);
    }

    public ImagePickerAdapter(Context context, List<MediaFile> mediaFiles) {
        this.mContext = context;
        this.mMediaFileList = mediaFiles;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (this.isShowCamera) {
            if (position == 0) {
                return 1;
            }
            position--;
        }
        if (this.mMediaFileList.get(position).getDuration() > 0) {
            return 3;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<MediaFile> list = this.mMediaFileList;
        if (list == null) {
            return 0;
        }
        boolean z = this.isShowCamera;
        int size = list.size();
        return z ? size + 1 : size;
    }

    public MediaFile getMediaFile(int position) {
        if (this.isShowCamera) {
            if (position == 0) {
                return null;
            }
            return this.mMediaFileList.get(position - 1);
        }
        return this.mMediaFileList.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        if (viewType == 1) {
            View view = LayoutInflater.from(this.mContext).inflate(C1230R.layout.item_recyclerview_camera, (ViewGroup) null);
            return new BaseHolder(view);
        }
        if (viewType == 2) {
            View view2 = LayoutInflater.from(this.mContext).inflate(C1230R.layout.item_recyclerview_image, (ViewGroup) null);
            return new ImageHolder(view2);
        }
        if (viewType == 3) {
            View view3 = LayoutInflater.from(this.mContext).inflate(C1230R.layout.item_recyclerview_video, (ViewGroup) null);
            return new VideoHolder(view3);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseHolder holder, final int position) {
        int itemType = getItemViewType(position);
        MediaFile mediaFile = getMediaFile(position);
        switch (itemType) {
            case 2:
            case 3:
                MediaHolder mediaHolder = (MediaHolder) holder;
                bindMedia(mediaHolder, mediaFile);
                break;
        }
        if (this.mOnItemClickListener != null) {
            holder.mSquareRelativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.lcw.library.imagepicker.adapter.ImagePickerAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ImagePickerAdapter.this.mOnItemClickListener.onMediaClick(view, position);
                }
            });
            if (holder instanceof MediaHolder) {
                ((MediaHolder) holder).mImageCheck.setOnClickListener(new View.OnClickListener() { // from class: com.lcw.library.imagepicker.adapter.ImagePickerAdapter.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        ImagePickerAdapter.this.mOnItemClickListener.onMediaCheck(view, position);
                    }
                });
            }
        }
    }

    private void bindMedia(MediaHolder mediaHolder, MediaFile mediaFile) {
        String imagePath = mediaFile.getPath();
        if (SelectionManager.getInstance().isImageSelect(imagePath)) {
            mediaHolder.mImageView.setColorFilter(Color.parseColor("#77000000"));
            mediaHolder.mImageCheck.setImageDrawable(this.mContext.getResources().getDrawable(C1230R.mipmap.icon_image_checked));
        } else {
            mediaHolder.mImageView.setColorFilter((ColorFilter) null);
            mediaHolder.mImageCheck.setImageDrawable(this.mContext.getResources().getDrawable(C1230R.mipmap.icon_image_check));
        }
        try {
            ConfigManager.getInstance().getImageLoader().loadImage(mediaHolder.mImageView, imagePath);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (mediaHolder instanceof ImageHolder) {
            String suffix = imagePath.substring(imagePath.lastIndexOf(".") + 1);
            if (suffix.toUpperCase().equals("GIF")) {
                ((ImageHolder) mediaHolder).mImageGif.setVisibility(0);
            } else {
                ((ImageHolder) mediaHolder).mImageGif.setVisibility(8);
            }
        }
        if (mediaHolder instanceof VideoHolder) {
            String duration = Utils.getVideoDuration(mediaFile.getDuration());
            ((VideoHolder) mediaHolder).mVideoDuration.setText(duration);
        }
    }

    class ImageHolder extends MediaHolder {
        public ImageView mImageGif;

        public ImageHolder(View itemView) {
            super(itemView);
            this.mImageGif = (ImageView) itemView.findViewById(C1230R.id.iv_item_gif);
        }
    }

    class VideoHolder extends MediaHolder {
        private TextView mVideoDuration;

        public VideoHolder(View itemView) {
            super(itemView);
            this.mVideoDuration = (TextView) itemView.findViewById(C1230R.id.tv_item_videoDuration);
        }
    }

    class MediaHolder extends BaseHolder {
        public ImageView mImageCheck;
        public SquareImageView mImageView;

        public MediaHolder(View itemView) {
            super(itemView);
            this.mImageView = (SquareImageView) itemView.findViewById(C1230R.id.iv_item_image);
            this.mImageCheck = (ImageView) itemView.findViewById(C1230R.id.iv_item_check);
        }
    }

    class BaseHolder extends RecyclerView.ViewHolder {
        public SquareRelativeLayout mSquareRelativeLayout;

        public BaseHolder(View itemView) {
            super(itemView);
            this.mSquareRelativeLayout = (SquareRelativeLayout) itemView.findViewById(C1230R.id.srl_item);
        }
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.mOnItemClickListener = onItemClickListener;
    }
}
