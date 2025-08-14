package com.google.android.gms.analytics;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.analytics.HitBuilders;
import com.google.android.gms.internal.gtm.zzfc;
import java.lang.Thread;
import java.util.ArrayList;

@VisibleForTesting
public class ExceptionReporter implements Thread.UncaughtExceptionHandler {
    @Nullable
    private final Thread.UncaughtExceptionHandler zza;
    private final Tracker zzb;
    private final Context zzc;
    @Nullable
    private ExceptionParser zzd;
    @Nullable
    private GoogleAnalytics zze;

    public ExceptionReporter(@NonNull Tracker tracker, @Nullable Thread.UncaughtExceptionHandler uncaughtExceptionHandler, @NonNull Context context) {
        String str;
        if (tracker == null) {
            throw new NullPointerException("tracker cannot be null");
        } else if (context != null) {
            this.zza = uncaughtExceptionHandler;
            this.zzb = tracker;
            this.zzd = new StandardExceptionParser(context, new ArrayList());
            this.zzc = context.getApplicationContext();
            if (uncaughtExceptionHandler == null) {
                str = "null";
            } else {
                str = uncaughtExceptionHandler.getClass().getName();
            }
            zzfc.zzd("ExceptionReporter created, original handler is ".concat(str));
        } else {
            throw new NullPointerException("context cannot be null");
        }
    }

    @Nullable
    public ExceptionParser getExceptionParser() {
        return this.zzd;
    }

    public void setExceptionParser(@Nullable ExceptionParser exceptionParser) {
        this.zzd = exceptionParser;
    }

    public void uncaughtException(@NonNull Thread thread, @NonNull Throwable th2) {
        String str;
        String str2;
        if (this.zzd != null) {
            if (thread != null) {
                str2 = thread.getName();
            } else {
                str2 = null;
            }
            str = this.zzd.getDescription(str2, th2);
        } else {
            str = "UncaughtException";
        }
        zzfc.zzd("Reporting uncaught exception: ".concat(String.valueOf(str)));
        Tracker tracker = this.zzb;
        HitBuilders.ExceptionBuilder exceptionBuilder = new HitBuilders.ExceptionBuilder();
        exceptionBuilder.setDescription(str);
        exceptionBuilder.setFatal(true);
        tracker.send(exceptionBuilder.build());
        if (this.zze == null) {
            this.zze = GoogleAnalytics.getInstance(this.zzc);
        }
        GoogleAnalytics googleAnalytics = this.zze;
        googleAnalytics.dispatchLocalHits();
        googleAnalytics.zzb().zzf().zzn();
        if (this.zza != null) {
            zzfc.zzd("Passing exception to the original handler");
            this.zza.uncaughtException(thread, th2);
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final Thread.UncaughtExceptionHandler zza() {
        return this.zza;
    }
}
