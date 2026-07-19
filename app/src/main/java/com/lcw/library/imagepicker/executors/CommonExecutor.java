package com.lcw.library.imagepicker.executors;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public class CommonExecutor {
    private static volatile CommonExecutor mCommonExecutor;
    private ExecutorService mExecutorService = Executors.newCachedThreadPool(new ThreadFactory() { // from class: com.lcw.library.imagepicker.executors.CommonExecutor.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("CommonExecutor");
            return thread;
        }
    });

    private CommonExecutor() {
    }

    public static CommonExecutor getInstance() {
        if (mCommonExecutor == null) {
            synchronized (CommonExecutor.class) {
                if (mCommonExecutor == null) {
                    mCommonExecutor = new CommonExecutor();
                }
            }
        }
        return mCommonExecutor;
    }

    public void execute(Runnable runnable) {
        this.mExecutorService.execute(runnable);
    }
}
