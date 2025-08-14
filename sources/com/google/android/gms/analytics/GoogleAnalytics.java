package com.google.android.gms.analytics;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzbx;
import com.google.android.gms.internal.gtm.zzev;
import com.google.android.gms.internal.gtm.zzew;
import com.google.android.gms.internal.gtm.zzfb;
import com.google.android.gms.internal.gtm.zzfc;
import com.google.android.gms.internal.gtm.zzfs;
import com.google.android.gms.internal.gtm.zzft;
import com.google.android.gms.internal.gtm.zzfv;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@VisibleForTesting
public final class GoogleAnalytics extends zza {
    @Nullable
    private static List zzb = new ArrayList();
    private boolean zzc;
    private final Set zzd = new HashSet();
    private boolean zze;
    private boolean zzf;
    private volatile boolean zzg;
    private boolean zzh;

    @VisibleForTesting
    public GoogleAnalytics(zzbx zzbx) {
        super(zzbx);
    }

    @NonNull
    public static GoogleAnalytics getInstance(@NonNull Context context) {
        return zzbx.zzg(context).zzc();
    }

    public static void zzf() {
        synchronized (GoogleAnalytics.class) {
            List<Runnable> list = zzb;
            if (list != null) {
                for (Runnable run : list) {
                    run.run();
                }
                zzb = null;
            }
        }
    }

    public void dispatchLocalHits() {
        zzb().zzf().zzc();
    }

    @TargetApi(14)
    public void enableAutoActivityReports(@NonNull Application application) {
        if (!this.zze) {
            application.registerActivityLifecycleCallbacks(new zze(this));
            this.zze = true;
        }
    }

    public boolean getAppOptOut() {
        return this.zzg;
    }

    @NonNull
    @Deprecated
    public Logger getLogger() {
        return zzfc.zza();
    }

    public boolean isDryRunEnabled() {
        return this.zzf;
    }

    @NonNull
    public Tracker newTracker(int i10) {
        Tracker tracker;
        zzft zzft;
        synchronized (this) {
            tracker = new Tracker(zzb(), (String) null, (zzfb) null);
            if (i10 > 0 && (zzft = (zzft) new zzfs(zzb()).zza(i10)) != null) {
                tracker.zzm(zzft);
            }
            tracker.zzW();
        }
        return tracker;
    }

    public void reportActivityStart(@NonNull Activity activity) {
        if (!this.zze) {
            zzh(activity);
        }
    }

    public void reportActivityStop(@NonNull Activity activity) {
        if (!this.zze) {
            zzi(activity);
        }
    }

    public void setAppOptOut(boolean z10) {
        this.zzg = z10;
        if (this.zzg) {
            zzb().zzf().zzg();
        }
    }

    public void setDryRun(boolean z10) {
        this.zzf = z10;
    }

    public void setLocalDispatchPeriod(int i10) {
        zzb().zzf().zzl(i10);
    }

    @Deprecated
    public void setLogger(@NonNull Logger logger) {
        zzfc.zzc(logger);
        if (!this.zzh) {
            zzev zzev = zzew.zzc;
            Log.i((String) zzev.zzb(), "GoogleAnalytics.setLogger() is deprecated. To enable debug logging, please run:\nadb shell setprop log.tag." + ((String) zzev.zzb()) + " DEBUG");
            this.zzh = true;
        }
    }

    public final void zzg() {
        zzfv zzq = zzb().zzq();
        zzq.zzf();
        if (zzq.zze()) {
            setDryRun(zzq.zzc());
        }
        zzq.zzf();
        this.zzc = true;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zzh(Activity activity) {
        for (zzv zza : this.zzd) {
            zza.zza(activity);
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zzi(Activity activity) {
        for (zzv zzb2 : this.zzd) {
            zzb2.zzb(activity);
        }
    }

    public final boolean zzj() {
        return this.zzc;
    }

    /* access modifiers changed from: package-private */
    public final void zzk(zzv zzv) {
        this.zzd.add(zzv);
        Context zza = zzb().zza();
        if (zza instanceof Application) {
            enableAutoActivityReports((Application) zza);
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzl(zzv zzv) {
        this.zzd.remove(zzv);
    }

    @NonNull
    public Tracker newTracker(@NonNull String str) {
        Tracker tracker;
        synchronized (this) {
            tracker = new Tracker(zzb(), str, (zzfb) null);
            tracker.zzW();
        }
        return tracker;
    }
}
