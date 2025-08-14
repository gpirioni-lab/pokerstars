package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.Nullable;

public final class zzox {
    @Nullable
    private final Handler zza;
    @Nullable
    private final zzoy zzb;

    public zzox(@Nullable Handler handler, @Nullable zzoy zzoy) {
        this.zza = zzoy == null ? null : handler;
        this.zzb = zzoy;
    }

    public final void zza(Exception exc) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzon(this, exc));
        }
    }

    public final void zzb(Exception exc) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzot(this, exc));
        }
    }

    public final void zzc(String str, long j10, long j11) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzos(this, str, j10, j11));
        }
    }

    public final void zzd(String str) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzou(this, str));
        }
    }

    public final void zze(zzid zzid) {
        zzid.zza();
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzoo(this, zzid));
        }
    }

    public final void zzf(zzid zzid) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzop(this, zzid));
        }
    }

    public final void zzg(zzam zzam, @Nullable zzie zzie) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzov(this, zzam, zzie));
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzh(Exception exc) {
        zzoy zzoy = this.zzb;
        int i10 = zzfk.zza;
        zzoy.zzb(exc);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzi(Exception exc) {
        zzoy zzoy = this.zzb;
        int i10 = zzfk.zza;
        zzoy.zzi(exc);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzj(String str, long j10, long j11) {
        zzoy zzoy = this.zzb;
        int i10 = zzfk.zza;
        zzoy.zzc(str, j10, j11);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzk(String str) {
        zzoy zzoy = this.zzb;
        int i10 = zzfk.zza;
        zzoy.zzd(str);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzl(zzid zzid) {
        zzid.zza();
        zzoy zzoy = this.zzb;
        int i10 = zzfk.zza;
        zzoy.zze(zzid);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzm(zzid zzid) {
        zzoy zzoy = this.zzb;
        int i10 = zzfk.zza;
        zzoy.zzf(zzid);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzn(zzam zzam, zzie zzie) {
        int i10 = zzfk.zza;
        this.zzb.zzg(zzam, zzie);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzo(long j10) {
        zzoy zzoy = this.zzb;
        int i10 = zzfk.zza;
        zzoy.zzh(j10);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzp(boolean z10) {
        zzoy zzoy = this.zzb;
        int i10 = zzfk.zza;
        zzoy.zzm(z10);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzq(int i10, long j10, long j11) {
        zzoy zzoy = this.zzb;
        int i11 = zzfk.zza;
        zzoy.zzj(i10, j10, j11);
    }

    public final void zzr(long j10) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzoq(this, j10));
        }
    }

    public final void zzs(boolean z10) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzor(this, z10));
        }
    }

    public final void zzt(int i10, long j10, long j11) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzow(this, i10, j10, j11));
        }
    }
}
