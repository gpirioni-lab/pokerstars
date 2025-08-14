package com.geocomply.client.worker;

import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.geocomply.client.getCode;
import com.geocomply.workmanager.OneTimeWorkRequest;
import com.geocomply.workmanager.Worker;
import com.geocomply.workmanager.datatypes.Data;
import com.geocomply.workmanager.datatypes.WorkerParameters;

public class CollectDataFinalStageWorker extends Worker {
    private static Handler getCode;
    private static Object valueOf$6b43543f;

    public CollectDataFinalStageWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static OneTimeWorkRequest values$70034a73(@NonNull Handler handler, @NonNull Object obj) {
        Class<CollectDataFinalStageWorker> cls = CollectDataFinalStageWorker.class;
        getCode = handler;
        valueOf$6b43543f = obj;
        return (OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(cls).addTag(cls.getSimpleName())).build();
    }

    public Worker.Result doWork() {
        Throwable cause;
        Class<String> cls = String.class;
        Handler handler = getCode;
        Object obj = valueOf$6b43543f;
        try {
            ((Class) getCode.CancelReason(41 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 10024 - Color.argb(0, 0, 0, 0), (char) (12278 - TextUtils.getTrimmedLength("")))).getMethod("values", new Class[]{cls}).invoke((Object) null, new Object[]{"Collect device info successfully"});
            Data inputData = getInputData();
            for (String next : inputData.getKeyValueMap().keySet()) {
                long j10 = inputData.getLong(next, -99);
                if (j10 != -99) {
                    try {
                        Object[] objArr = new Object[3];
                        objArr[2] = Long.valueOf(j10);
                        objArr[1] = next;
                        objArr[0] = handler;
                        ((Class) getCode.CancelReason(63 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 11026, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 30573))).getMethod("BuildConfig", new Class[]{Handler.class, cls, Long.TYPE}).invoke((Object) null, objArr);
                    } catch (Throwable th2) {
                        if (cause != null) {
                            throw cause;
                        }
                        throw th2;
                    }
                }
            }
            handler.sendEmptyMessage(116);
            try {
                ((Class) getCode.CancelReason(30 - View.MeasureSpec.makeMeasureSpec(0, 0), TextUtils.lastIndexOf("", '0', 0, 0) + 727, (char) (ViewConfiguration.getTouchSlop() >> 8))).getMethod("DisabledBluetoothException", (Class[]) null).invoke(obj, (Object[]) null);
                return Worker.Result.success();
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th3;
            }
        } finally {
            cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
        }
    }
}
