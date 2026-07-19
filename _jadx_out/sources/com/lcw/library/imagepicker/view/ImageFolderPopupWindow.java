package com.lcw.library.imagepicker.view;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lcw.library.imagepicker.C1230R;
import com.lcw.library.imagepicker.adapter.ImageFoldersAdapter;
import com.lcw.library.imagepicker.data.MediaFolder;
import com.lcw.library.imagepicker.utils.Utils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ImageFolderPopupWindow extends PopupWindow {
    private static final int DEFAULT_IMAGE_FOLDER_SELECT = 0;
    private Context mContext;
    private ImageFoldersAdapter mImageFoldersAdapter;
    private List<MediaFolder> mMediaFolderList;
    private RecyclerView mRecyclerView;

    public ImageFolderPopupWindow(Context context, List<MediaFolder> mediaFolderList) {
        this.mContext = context;
        this.mMediaFolderList = mediaFolderList;
        initView();
    }

    private void initView() {
        View view = LayoutInflater.from(this.mContext).inflate(C1230R.layout.window_image_folders, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C1230R.id.rv_main_imageFolders);
        this.mRecyclerView = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        ImageFoldersAdapter imageFoldersAdapter = new ImageFoldersAdapter(this.mContext, this.mMediaFolderList, 0);
        this.mImageFoldersAdapter = imageFoldersAdapter;
        this.mRecyclerView.setAdapter(imageFoldersAdapter);
        initPopupWindow(view);
    }

    private void initPopupWindow(View view) {
        setContentView(view);
        int[] screenSize = Utils.getScreenSize(this.mContext);
        setWidth(screenSize[0]);
        setHeight((int) (((double) screenSize[1]) * 0.6d));
        setBackgroundDrawable(new ColorDrawable());
        setOutsideTouchable(true);
        setFocusable(true);
        setTouchInterceptor(new View.OnTouchListener() { // from class: com.lcw.library.imagepicker.view.ImageFolderPopupWindow.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 4) {
                    ImageFolderPopupWindow.this.dismiss();
                    return false;
                }
                return false;
            }
        });
    }

    public ImageFoldersAdapter getAdapter() {
        return this.mImageFoldersAdapter;
    }
}
