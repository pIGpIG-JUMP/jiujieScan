package com.jiujie.scamqode.p003ui.main;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;

/* JADX INFO: loaded from: classes4.dex */
public class PageViewModel extends ViewModel {
    private MutableLiveData<Integer> mIndex;
    private LiveData<String> mText;

    public PageViewModel() {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.mIndex = mutableLiveData;
        this.mText = Transformations.map(mutableLiveData, new Function<Integer, String>() { // from class: com.jiujie.scamqode.ui.main.PageViewModel.1
            @Override // androidx.arch.core.util.Function
            public String apply(Integer input) {
                return "";
            }
        });
    }

    public void setIndex(int index) {
        this.mIndex.setValue(Integer.valueOf(index));
    }

    public LiveData<String> getText() {
        return this.mText;
    }
}
