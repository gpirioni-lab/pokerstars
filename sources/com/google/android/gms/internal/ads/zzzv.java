package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;

public final class zzzv {
    @Nullable
    private final Handler zza;
    @Nullable
    private final zzzw zzb;

    public zzzv(@Nullable Handler handler, @Nullable zzzw zzzw) {
        this.zza = zzzw == null ? null : handler;
        this.zzb = zzzw;
    }

    public final void zza(String str, long j10, long j11) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzzr(this, str, j10, j11));
        }
    }

    public final void zzb(String str) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzzu(this, str));
        }
    }

    public final void zzc(zzid zzid) {
        zzid.zza();
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzzq(this, zzid));
        }
    }

    public final void zzd(int i10, long j10) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzzl(this, i10, j10));
        }
    }

    public final void zze(zzid zzid) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzzp(this, zzid));
        }
    }

    public final void zzf(zzam zzam, @Nullable zzie zzie) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzzs(this, zzam, zzie));
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzg(String str, long j10, long j11) {
        zzzw zzzw = this.zzb;
        int i10 = zzfk.zza;
        zzzw.zzo(str, j10, j11);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzh(String str) {
        zzzw zzzw = this.zzb;
        int i10 = zzfk.zza;
        zzzw.zzp(str);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzi(zzid zzid) {
        zzid.zza();
        zzzw zzzw = this.zzb;
        int i10 = zzfk.zza;
        zzzw.zzq(zzid);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzj(int i10, long j10) {
        zzzw zzzw = this.zzb;
        int i11 = zzfk.zza;
        zzzw.zzk(i10, j10);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzk(zzid zzid) {
        zzzw zzzw = this.zzb;
        int i10 = zzfk.zza;
        zzzw.zzr(zzid);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzl(zzam zzam, zzie zzie) {
        int i10 = zzfk.zza;
        this.zzb.zzt(zzam, zzie);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzm(Object obj, long j10) {
        zzzw zzzw = this.zzb;
        int i10 = zzfk.zza;
        zzzw.zzl(obj, j10);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzn(long j10, int i10) {
        zzzw zzzw = this.zzb;
        int i11 = zzfk.zza;
        zzzw.zzs(j10, i10);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzo(Exception exc) {
        zzzw zzzw = this.zzb;
        int i10 = zzfk.zza;
        zzzw.zzn(exc);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzp(zzdn zzdn) {
        zzzw zzzw = this.zzb;
        int i10 = zzfk.zza;
        zzzw.zzu(zzdn);
    }

    public final void zzq(Object obj) {
        if (this.zza != null) {
            this.zza.post(new zzzm(this, obj, SystemClock.elapsedRealtime()));
        }
    }

    public final void zzr(long j10, int i10) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzzo(this, j10, i10));
        }
    }

    public final void zzs(Exception exc) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzzn(this, exc));
        }
    }

    public final void zzt(zzdn zzdn) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzzt(this, zzdn));
        }
    }
}
