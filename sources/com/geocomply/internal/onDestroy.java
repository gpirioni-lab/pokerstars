package com.geocomply.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.geocomply.internal.WarmUpLocationProvidersWorker;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class onDestroy {
    private final onCreate BuildConfig;
    private final Map<String, WarmUpLocationProvidersWorker> CancelReason = new HashMap();
    private final Object getCode = new Object();
    private final BaseFinalStageWorker getMessage;
    private final Context valueOf;
    private final Set<String> values = new HashSet();

    protected onDestroy(Context context, onCreate oncreate, BaseFinalStageWorker baseFinalStageWorker) {
        this.valueOf = context;
        this.BuildConfig = oncreate;
        this.getMessage = baseFinalStageWorker;
    }

    public final boolean BuildConfig(@NonNull String str) {
        synchronized (this.getCode) {
            this.values.add(str);
            WarmUpLocationProvidersWorker remove = this.CancelReason.remove(str);
            if (remove == null) {
                return false;
            }
            remove.CancelReason(true);
            return true;
        }
    }

    public final boolean CancelReason(@NonNull String str) {
        synchronized (this.getCode) {
            if (this.CancelReason.containsKey(str)) {
                return false;
            }
            WarmUpLocationProvidersWorker BuildConfig2 = new WarmUpLocationProvidersWorker.BuildConfig(this.valueOf, this.BuildConfig, str).BuildConfig();
            this.CancelReason.put(str, BuildConfig2);
            this.getMessage.BuildConfig().execute(BuildConfig2);
            return true;
        }
    }

    public final void valueOf(@NonNull Runnable runnable) {
        this.getMessage.CancelReason().execute(runnable);
    }

    public final BaseFinalStageWorker values() {
        return this.getMessage;
    }

    public final boolean values(@NonNull String str) {
        synchronized (this.getCode) {
            WarmUpLocationProvidersWorker remove = this.CancelReason.remove(str);
            if (remove == null) {
                return false;
            }
            remove.CancelReason(false);
            return true;
        }
    }
}
