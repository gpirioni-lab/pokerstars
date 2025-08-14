package com.google.android.gms.analytics;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.gtm.zzax;
import com.google.android.gms.internal.gtm.zzbc;
import com.google.android.gms.internal.gtm.zzfu;
import java.lang.Thread;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

@VisibleForTesting
@SuppressLint({"StaticFieldLeak"})
public final class zzr {
    private static volatile zzr zza;
    private final Context zzb;
    /* access modifiers changed from: private */
    public final List zzc = new CopyOnWriteArrayList();
    private final zzg zzd = new zzg();
    private final zzn zze = new zzn(this);
    private volatile zzax zzf;
    /* access modifiers changed from: private */
    public Thread.UncaughtExceptionHandler zzg;

    @VisibleForTesting
    zzr(Context context) {
        Context applicationContext = context.getApplicationContext();
        Preconditions.checkNotNull(applicationContext);
        this.zzb = applicationContext;
    }

    public static zzr zzb(Context context) {
        Preconditions.checkNotNull(context);
        if (zza == null) {
            synchronized (zzr.class) {
                if (zza == null) {
                    zza = new zzr(context);
                }
            }
        }
        return zza;
    }

    public static void zzh() {
        if (!(Thread.currentThread() instanceof zzq)) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    public final Context zza() {
        return this.zzb;
    }

    public final zzax zzc() {
        if (this.zzf == null) {
            synchronized (this) {
                if (this.zzf == null) {
                    zzax zzax = new zzax();
                    PackageManager packageManager = this.zzb.getPackageManager();
                    String packageName = this.zzb.getPackageName();
                    zzax.zzi(packageName);
                    zzax.zzj(packageManager.getInstallerPackageName(packageName));
                    String str = null;
                    try {
                        PackageInfo packageInfo = packageManager.getPackageInfo(this.zzb.getPackageName(), 0);
                        if (packageInfo != null) {
                            CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                            if (!TextUtils.isEmpty(applicationLabel)) {
                                packageName = applicationLabel.toString();
                            }
                            str = packageInfo.versionName;
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        Log.e("GAv4", "Error retrieving package info: appName set to " + packageName);
                    }
                    zzax.zzk(packageName);
                    zzax.zzl(str);
                    this.zzf = zzax;
                }
            }
        }
        return this.zzf;
    }

    public final zzbc zzd() {
        DisplayMetrics displayMetrics = this.zzb.getResources().getDisplayMetrics();
        zzbc zzbc = new zzbc();
        zzbc.zze(zzfu.zzd(Locale.getDefault()));
        zzbc.zza = displayMetrics.widthPixels;
        zzbc.zzb = displayMetrics.heightPixels;
        return zzbc;
    }

    public final Future zzg(Callable callable) {
        Preconditions.checkNotNull(callable);
        if (!(Thread.currentThread() instanceof zzq)) {
            return this.zze.submit(callable);
        }
        FutureTask futureTask = new FutureTask(callable);
        futureTask.run();
        return futureTask;
    }

    public final void zzi(Runnable runnable) {
        Preconditions.checkNotNull(runnable);
        this.zze.submit(runnable);
    }

    public final void zzj(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.zzg = uncaughtExceptionHandler;
    }

    /* access modifiers changed from: package-private */
    public final void zzk(zzh zzh) {
        if (zzh.zzl()) {
            throw new IllegalStateException("Measurement prototype can't be submitted");
        } else if (!zzh.zzm()) {
            zzh zzh2 = new zzh(zzh);
            zzh2.zzi();
            this.zze.execute(new zzl(this, zzh2));
        } else {
            throw new IllegalStateException("Measurement can only be submitted once");
        }
    }
}
