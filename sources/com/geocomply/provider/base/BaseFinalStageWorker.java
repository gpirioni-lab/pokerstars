package com.geocomply.provider.base;

import android.content.Context;
import android.graphics.Color;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.geocomply.client.getCode;
import com.geocomply.workmanager.OneTimeWorkRequest;
import com.geocomply.workmanager.Worker;
import com.geocomply.workmanager.datatypes.WorkerParameters;

public class BaseFinalStageWorker extends Worker {
    public BaseFinalStageWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static OneTimeWorkRequest getCode() {
        Class<BaseFinalStageWorker> cls = BaseFinalStageWorker.class;
        return (OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(cls).addTag(cls.getSimpleName())).build();
    }

    public Worker.Result doWork() {
        StringBuilder sb2 = new StringBuilder("BaseFinalStageWorker with jobID : ");
        sb2.append(getId());
        try {
            ((Class) getCode.CancelReason(Color.green(0) + 41, 10023 - MotionEvent.axisFromString(""), (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 12278))).getMethod("values", new Class[]{String.class}).invoke((Object) null, new Object[]{sb2.toString()});
            return Worker.Result.success(getInputData());
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
