package com.geocomply.provider.predict.worker;

import android.content.Context;
import android.graphics.ImageFormat;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.geocomply.client.getCode;
import com.geocomply.workmanager.OneTimeWorkRequest;
import com.geocomply.workmanager.Worker;
import com.geocomply.workmanager.datatypes.Data;
import com.geocomply.workmanager.datatypes.WorkerParameters;
import java.util.concurrent.TimeUnit;

public class WarmUpLocationProvidersWorker extends Worker {
    @VisibleForTesting
    private static Handler values;

    public WarmUpLocationProvidersWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static OneTimeWorkRequest BuildConfig(@NonNull Handler handler, long j10, String str) {
        Class<WarmUpLocationProvidersWorker> cls = WarmUpLocationProvidersWorker.class;
        values = handler;
        return (OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(cls).setInitialDelay(j10, TimeUnit.MILLISECONDS).setInputData(new Data.Builder().putString("ANDROID_EXTRA_WARM_UP_SOURCE", str).build())).addTag(cls.getSimpleName())).build();
    }

    public Worker.Result doWork() {
        Throwable cause;
        Class<String> cls = String.class;
        String string = getInputData().getString("ANDROID_EXTRA_WARM_UP_SOURCE");
        StringBuilder sb2 = new StringBuilder("WarmUpLocationProvidersWorker:");
        sb2.append(string);
        sb2.append(": doWork warm up location provider");
        try {
            ((Class) getCode.CancelReason(TextUtils.getTrimmedLength("") + 41, (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 10023, (char) (ImageFormat.getBitsPerPixel(0) + 12279))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{sb2.toString()});
            if (values != null) {
                Context applicationContext = getApplicationContext();
                Handler handler = values;
                try {
                    Object[] objArr = new Object[3];
                    objArr[2] = string;
                    objArr[1] = handler;
                    objArr[0] = applicationContext;
                    ((Class) getCode.CancelReason(66 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), ExpandableListView.getPackedPositionType(0) + 10353, (char) (TextUtils.getOffsetAfter("", 0) + 63011))).getMethod("BuildConfig", new Class[]{Context.class, Handler.class, cls}).invoke((Object) null, objArr);
                } catch (Throwable th2) {
                    if (cause != null) {
                        throw cause;
                    }
                    throw th2;
                }
            }
            return Worker.Result.success();
        } finally {
            cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
        }
    }
}
