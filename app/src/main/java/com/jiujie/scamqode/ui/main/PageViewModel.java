package com.jiujie.scamqode.ui.main;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;

/* JADX INFO: loaded from: classes4.dex */
public class PageViewModel extends ViewModel {
    private MutableLiveData<Integer> mIndex;
    private LiveData<String> mText;

    public PageViewModel() {
        this.mIndex = new MutableLiveData<>();
        this.mText = Transformations.map(this.mIndex, index -> "");
    }

    public void setIndex(int index) {
        this.mIndex.setValue(Integer.valueOf(index));
    }

    public LiveData<String> getText() {
        return this.mText;
    }
}
