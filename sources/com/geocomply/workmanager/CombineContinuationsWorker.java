package com.geocomply.workmanager;

import android.content.Context;
import androidx.annotation.NonNull;
import com.geocomply.workmanager.Worker;
import com.geocomply.workmanager.datatypes.WorkerParameters;

public class CombineContinuationsWorker extends Worker {
    public CombineContinuationsWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public Worker.Result doWork() {
        return Worker.Result.success(getInputData());
    }
}
