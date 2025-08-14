package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.tasks.TaskCompletionSource;

@SuppressLint({"RestrictedApi"})
@TargetApi(18)
final class zzfpk {
    /* access modifiers changed from: private */
    public static final zzfpx zzb = new zzfpx("OverlayDisplayService");
    private static final Intent zzc = new Intent("com.google.android.play.core.lmd.BIND_OVERLAY_DISPLAY_SERVICE").setPackage("com.android.vending");
    @VisibleForTesting
    @Nullable
    final zzfqi zza;
    /* access modifiers changed from: private */
    public final String zzd;

    zzfpk(Context context) {
        if (zzfql.zza(context)) {
            this.zza = new zzfqi(context.getApplicationContext(), zzb, "OverlayDisplayService", zzc, zzfpf.zza, (zzfqd) null);
        } else {
            this.zza = null;
        }
        this.zzd = context.getPackageName();
    }

    /* access modifiers changed from: package-private */
    public final void zzc() {
        if (this.zza != null) {
            zzb.zzc("unbind LMD display overlay service", new Object[0]);
            this.zza.zzu();
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzd(zzfpb zzfpb, zzfpp zzfpp) {
        if (this.zza == null) {
            zzb.zza("error: %s", "Play Store not found.");
            return;
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.zza.zzs(new zzfph(this, taskCompletionSource, zzfpb, zzfpp, taskCompletionSource), taskCompletionSource);
    }

    /* access modifiers changed from: package-private */
    public final void zze(zzfpm zzfpm, zzfpp zzfpp) {
        if (this.zza == null) {
            zzb.zza("error: %s", "Play Store not found.");
        } else if (zzfpm.zzg() == null) {
            zzb.zza("Failed to convert OverlayDisplayShowRequest when to create a new session: appId cannot be null.", new Object[0]);
            zzfpn zzc2 = zzfpo.zzc();
            zzc2.zzb(8160);
            zzfpp.zza(zzc2.zzc());
        } else {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.zza.zzs(new zzfpg(this, taskCompletionSource, zzfpm, zzfpp, taskCompletionSource), taskCompletionSource);
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzf(zzfpr zzfpr, zzfpp zzfpp, int i10) {
        if (this.zza == null) {
            zzb.zza("error: %s", "Play Store not found.");
            return;
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.zza.zzs(new zzfpi(this, taskCompletionSource, zzfpr, i10, zzfpp, taskCompletionSource), taskCompletionSource);
    }
}
