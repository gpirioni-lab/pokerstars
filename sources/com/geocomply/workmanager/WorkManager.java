package com.geocomply.workmanager;

import android.content.Context;
import androidx.annotation.NonNull;
import com.geocomply.internal.BaseFinalStageWorker;
import com.geocomply.internal.onBind;
import com.geocomply.internal.onStartCommand;
import com.geocomply.workmanager.datatypes.ExistingWorkPolicy;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public abstract class WorkManager {
    protected WorkManager() {
    }

    public static WorkManager getInstance() {
        if (onBind.values() != null) {
            return onBind.values();
        }
        throw new IllegalStateException("WorkManager is not initialized properly.");
    }

    public final WorkContinuation beginUniqueWork(String str, ExistingWorkPolicy existingWorkPolicy, OneTimeWorkRequest oneTimeWorkRequest) {
        return beginUniqueWork(str, existingWorkPolicy, (List<OneTimeWorkRequest>) Collections.singletonList(oneTimeWorkRequest));
    }

    public abstract WorkContinuation beginUniqueWork(String str, ExistingWorkPolicy existingWorkPolicy, List<OneTimeWorkRequest> list);

    public final WorkContinuation beginWith(OneTimeWorkRequest oneTimeWorkRequest) {
        return beginWith((List<OneTimeWorkRequest>) Collections.singletonList(oneTimeWorkRequest));
    }

    public abstract WorkContinuation beginWith(@NonNull List<OneTimeWorkRequest> list);

    public abstract void cancelAllWork();

    public abstract void cancelAllWorkByTag(String str);

    public abstract void cancelUniqueWork(String str);

    public abstract void cancelWorkById(UUID uuid);

    public final void enqueue(@NonNull WorkRequest workRequest) {
        enqueue((List<? extends WorkRequest>) Collections.singletonList(workRequest));
    }

    public abstract void enqueue(@NonNull List<? extends WorkRequest> list);

    public static WorkManager getInstance(@NonNull Context context) {
        if (onBind.values() == null) {
            onBind.BuildConfig(context, (BaseFinalStageWorker) onStartCommand.getCode());
        }
        return onBind.values();
    }
}
