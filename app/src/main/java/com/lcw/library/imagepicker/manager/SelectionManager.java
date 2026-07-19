package com.lcw.library.imagepicker.manager;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SelectionManager {
    private static volatile SelectionManager mSelectionManager;
    private ArrayList<String> mSelectImagePaths = new ArrayList<>();
    private int mMaxCount = 1;

    private SelectionManager() {
    }

    public static SelectionManager getInstance() {
        if (mSelectionManager == null) {
            synchronized (SelectionManager.class) {
                if (mSelectionManager == null) {
                    mSelectionManager = new SelectionManager();
                }
            }
        }
        return mSelectionManager;
    }

    public void setMaxCount(int maxCount) {
        this.mMaxCount = maxCount;
    }

    public int getMaxCount() {
        return this.mMaxCount;
    }

    public ArrayList<String> getSelectPaths() {
        return this.mSelectImagePaths;
    }

    public boolean addImageToSelectList(String imagePath) {
        if (this.mSelectImagePaths.contains(imagePath)) {
            return this.mSelectImagePaths.remove(imagePath);
        }
        if (this.mSelectImagePaths.size() < this.mMaxCount) {
            return this.mSelectImagePaths.add(imagePath);
        }
        return false;
    }

    public void addImagePathsToSelectList(List<String> imagePaths) {
        if (imagePaths != null) {
            for (int i = 0; i < imagePaths.size(); i++) {
                String imagePath = imagePaths.get(i);
                if (!this.mSelectImagePaths.contains(imagePath) && this.mSelectImagePaths.size() < this.mMaxCount) {
                    this.mSelectImagePaths.add(imagePath);
                }
            }
        }
    }

    public boolean isImageSelect(String imagePath) {
        if (this.mSelectImagePaths.contains(imagePath)) {
            return true;
        }
        return false;
    }

    public boolean isCanChoose() {
        if (getSelectPaths().size() < this.mMaxCount) {
            return true;
        }
        return false;
    }

    public void removeAll() {
        this.mSelectImagePaths.clear();
    }
}
