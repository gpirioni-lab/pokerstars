package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;

public final class zzvn extends zzcw {
    private static final Object zzc = new Object();
    private static final zzbp zzd;
    private final long zze;
    private final long zzf;
    private final boolean zzg;
    @Nullable
    private final zzbp zzh;
    @Nullable
    private final zzbf zzi;

    static {
        zzar zzar = new zzar();
        zzar.zza("SinglePeriodTimeline");
        zzar.zzb(Uri.EMPTY);
        zzd = zzar.zzc();
    }

    public zzvn(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, @Nullable Object obj, zzbp zzbp, @Nullable zzbf zzbf) {
        this.zze = j13;
        this.zzf = j14;
        this.zzg = z10;
        zzbp.getClass();
        this.zzh = zzbp;
        this.zzi = zzbf;
    }

    public final int zza(Object obj) {
        return zzc.equals(obj) ? 0 : -1;
    }

    public final int zzb() {
        return 1;
    }

    public final int zzc() {
        return 1;
    }

    public final zzct zzd(int i10, zzct zzct, boolean z10) {
        Object obj;
        zzdy.zza(i10, 0, 1);
        if (z10) {
            obj = zzc;
        } else {
            obj = null;
        }
        zzct.zzl((Object) null, obj, 0, this.zze, 0, zzd.zza, false);
        return zzct;
    }

    public final zzcv zze(int i10, zzcv zzcv, long j10) {
        zzdy.zza(i10, 0, 1);
        zzcv.zza(zzcv.zza, this.zzh, (Object) null, C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, this.zzg, false, this.zzi, 0, this.zzf, 0, 0, 0);
        return zzcv;
    }

    public final Object zzf(int i10) {
        zzdy.zza(i10, 0, 1);
        return zzc;
    }
}
