package com.geocomply.workmanager;

import androidx.annotation.NonNull;
import com.geocomply.internal.onCreate;
import com.geocomply.workmanager.datatypes.WorkInfo;
import java.util.Collections;
import java.util.List;

public abstract class WorkContinuation {
    public static WorkContinuation combine(@NonNull List<WorkContinuation> list) {
        return list.get(0).valueOf(list);
    }

    public abstract boolean cancelWorkContinuation();

    public abstract void enqueue();

    public abstract onCreate.valueOf<List<WorkInfo>> getWorkInfosLiveData();

    public abstract boolean startWorkContinuation();

    public abstract boolean stopWorkContinuation();

    public final WorkContinuation then(@NonNull OneTimeWorkRequest oneTimeWorkRequest) {
        return then((List<OneTimeWorkRequest>) Collections.singletonList(oneTimeWorkRequest));
    }

    public abstract WorkContinuation then(@NonNull List<OneTimeWorkRequest> list);

    /* access modifiers changed from: protected */
    public abstract WorkContinuation valueOf(@NonNull List<WorkContinuation> list);
}
