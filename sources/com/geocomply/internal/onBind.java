package com.geocomply.internal;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.geocomply.internal.onCreate;
import com.geocomply.workmanager.OneTimeWorkRequest;
import com.geocomply.workmanager.WorkContinuation;
import com.geocomply.workmanager.WorkManager;
import com.geocomply.workmanager.WorkRequest;
import com.geocomply.workmanager.datatypes.ExistingWorkPolicy;
import com.geocomply.workmanager.datatypes.ObserversOnOpt;
import com.geocomply.workmanager.datatypes.WorkInfo;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;

public final class onBind extends WorkManager {
    private static onBind getCode;
    private static final Object values = new Object();
    private final Context BuildConfig;
    private final onCreate CancelReason;
    private final onDestroy valueOf;

    /* renamed from: com.geocomply.internal.onBind$4  reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] valueOf;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.geocomply.workmanager.datatypes.ObserversOnOpt[] r0 = com.geocomply.workmanager.datatypes.ObserversOnOpt.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                valueOf = r0
                com.geocomply.workmanager.datatypes.ObserversOnOpt r1 = com.geocomply.workmanager.datatypes.ObserversOnOpt.IO     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = valueOf     // Catch:{ NoSuchFieldError -> 0x001d }
                com.geocomply.workmanager.datatypes.ObserversOnOpt r1 = com.geocomply.workmanager.datatypes.ObserversOnOpt.NETWORK     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = valueOf     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.geocomply.workmanager.datatypes.ObserversOnOpt r1 = com.geocomply.workmanager.datatypes.ObserversOnOpt.MAIN     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.onBind.AnonymousClass4.<clinit>():void");
        }
    }

    private onBind(@NonNull Context context, @NonNull BaseFinalStageWorker baseFinalStageWorker) {
        Context applicationContext = context.getApplicationContext();
        this.BuildConfig = applicationContext;
        onCreate oncreate = new onCreate();
        this.CancelReason = oncreate;
        this.valueOf = new onDestroy(applicationContext, oncreate, baseFinalStageWorker);
    }

    public static void BuildConfig(@NonNull Context context, @NonNull BaseFinalStageWorker baseFinalStageWorker) {
        synchronized (values) {
            if (getCode == null) {
                getCode = new onBind(context.getApplicationContext(), baseFinalStageWorker);
            }
        }
    }

    public static onBind values() {
        return getCode;
    }

    public final boolean CancelReason(String str) {
        return this.valueOf.CancelReason(str);
    }

    public final WorkContinuation beginUniqueWork(String str, ExistingWorkPolicy existingWorkPolicy, List<OneTimeWorkRequest> list) {
        if (!list.isEmpty()) {
            return new setEventHandler(this, str, existingWorkPolicy, list);
        }
        throw new IllegalArgumentException("beginUniqueWork needs at least one OneTimeWorkRequest.");
    }

    public final WorkContinuation beginWith(@NonNull List<OneTimeWorkRequest> list) {
        if (!list.isEmpty()) {
            return new setEventHandler(this, list);
        }
        throw new IllegalArgumentException("beginWith needs at least one OneTimeWorkRequest.");
    }

    public final void cancelAllWork() {
        this.valueOf.valueOf(RequestGeolocationByCarbonAPIWorker.CancelReason(this));
    }

    public final void cancelAllWorkByTag(@NonNull String str) {
        this.valueOf.valueOf(RequestGeolocationByCarbonAPIWorker.values(str, this));
    }

    public final void cancelUniqueWork(@NonNull String str) {
        this.valueOf.valueOf(RequestGeolocationByCarbonAPIWorker.BuildConfig(str, this));
    }

    public final void cancelWorkById(@NonNull UUID uuid) {
        this.valueOf.valueOf(RequestGeolocationByCarbonAPIWorker.CancelReason(uuid, this));
    }

    public final void enqueue(@NonNull List<? extends WorkRequest> list) {
        if (!list.isEmpty()) {
            new setEventHandler(this, list).enqueue();
            return;
        }
        throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
    }

    public final onCreate getCode() {
        return this.CancelReason;
    }

    public final boolean getCode(String str) {
        if (this.CancelReason.BuildConfig(str) == WorkInfo.State.RUNNING) {
            this.CancelReason.BuildConfig(WorkInfo.State.ENQUEUED, str);
        }
        return this.valueOf.values(str);
    }

    public final onCreate.valueOf<List<WorkInfo>> values(List<String> list, ObserversOnOpt observersOnOpt) {
        return this.CancelReason.BuildConfig(list, BuildConfig(observersOnOpt, Looper.myLooper()));
    }

    public final onDestroy BuildConfig() {
        return this.valueOf;
    }

    public final onCreate.valueOf<WorkInfo> BuildConfig(String str) {
        return this.CancelReason.values(str, BuildConfig(ObserversOnOpt.IO, Looper.myLooper()));
    }

    private Executor BuildConfig(ObserversOnOpt observersOnOpt, Looper looper) {
        int i10 = AnonymousClass4.valueOf[observersOnOpt.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return this.valueOf.values().BuildConfig();
            }
            if (i10 != 3) {
                return null;
            }
        } else if (looper != Looper.getMainLooper()) {
            return this.valueOf.values().BuildConfig();
        }
        return this.valueOf.values().values();
    }
}
