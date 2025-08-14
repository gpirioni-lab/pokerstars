package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.plaid.internal.f;

public abstract class zzcw {
    public static final zzcw zza = new zzcr();
    public static final zzn zzb = zzcq.zza;
    private static final String zzc = Integer.toString(0, 36);
    private static final String zzd = Integer.toString(1, 36);
    private static final String zze = Integer.toString(2, 36);

    protected zzcw() {
    }

    public final boolean equals(@Nullable Object obj) {
        int zzh;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcw)) {
            return false;
        }
        zzcw zzcw = (zzcw) obj;
        if (zzcw.zzc() == zzc() && zzcw.zzb() == zzb()) {
            zzcv zzcv = new zzcv();
            zzct zzct = new zzct();
            zzcv zzcv2 = new zzcv();
            zzct zzct2 = new zzct();
            for (int i10 = 0; i10 < zzc(); i10++) {
                if (!zze(i10, zzcv, 0).equals(zzcw.zze(i10, zzcv2, 0))) {
                    return false;
                }
            }
            for (int i11 = 0; i11 < zzb(); i11++) {
                if (!zzd(i11, zzct, true).equals(zzcw.zzd(i11, zzct2, true))) {
                    return false;
                }
            }
            int zzg = zzg(true);
            if (zzg == zzcw.zzg(true) && (zzh = zzh(true)) == zzcw.zzh(true)) {
                while (zzg != zzh) {
                    int zzj = zzj(zzg, 0, true);
                    if (zzj != zzcw.zzj(zzg, 0, true)) {
                        return false;
                    }
                    zzg = zzj;
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        zzcv zzcv = new zzcv();
        zzct zzct = new zzct();
        int zzc2 = zzc() + f.SDK_ASSET_ICON_PROGRESS_VALUE;
        for (int i10 = 0; i10 < zzc(); i10++) {
            zzc2 = (zzc2 * 31) + zze(i10, zzcv, 0).hashCode();
        }
        int zzb2 = (zzc2 * 31) + zzb();
        for (int i11 = 0; i11 < zzb(); i11++) {
            zzb2 = (zzb2 * 31) + zzd(i11, zzct, true).hashCode();
        }
        int zzg = zzg(true);
        while (zzg != -1) {
            zzb2 = (zzb2 * 31) + zzg;
            zzg = zzj(zzg, 0, true);
        }
        return zzb2;
    }

    public abstract int zza(Object obj);

    public abstract int zzb();

    public abstract int zzc();

    public abstract zzct zzd(int i10, zzct zzct, boolean z10);

    public abstract zzcv zze(int i10, zzcv zzcv, long j10);

    public abstract Object zzf(int i10);

    public int zzg(boolean z10) {
        return zzo() ? -1 : 0;
    }

    public int zzh(boolean z10) {
        if (zzo()) {
            return -1;
        }
        return zzc() - 1;
    }

    public final int zzi(int i10, zzct zzct, zzcv zzcv, int i11, boolean z10) {
        int i12 = zzd(i10, zzct, false).zzd;
        if (zze(i12, zzcv, 0).zzq != i10) {
            return i10 + 1;
        }
        int zzj = zzj(i12, i11, z10);
        if (zzj == -1) {
            return -1;
        }
        return zze(zzj, zzcv, 0).zzp;
    }

    public int zzj(int i10, int i11, boolean z10) {
        if (i11 != 0) {
            if (i11 == 1) {
                return i10;
            }
            if (i11 != 2) {
                throw new IllegalStateException();
            } else if (i10 == zzh(z10)) {
                return zzg(z10);
            } else {
                return i10 + 1;
            }
        } else if (i10 == zzh(z10)) {
            return -1;
        } else {
            return i10 + 1;
        }
    }

    public int zzk(int i10, int i11, boolean z10) {
        if (i10 == zzg(false)) {
            return -1;
        }
        return i10 - 1;
    }

    public final Pair zzl(zzcv zzcv, zzct zzct, int i10, long j10) {
        Pair zzm = zzm(zzcv, zzct, i10, j10, 0);
        zzm.getClass();
        return zzm;
    }

    @Nullable
    public final Pair zzm(zzcv zzcv, zzct zzct, int i10, long j10, long j11) {
        zzdy.zza(i10, 0, zzc());
        zze(i10, zzcv, j11);
        if (j10 == C.TIME_UNSET) {
            long j12 = zzcv.zzn;
            j10 = 0;
        }
        int i11 = zzcv.zzp;
        zzd(i11, zzct, false);
        while (i11 < zzcv.zzq) {
            long j13 = zzct.zzf;
            int i12 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
            if (i12 == 0) {
                break;
            }
            int i13 = i11 + 1;
            long j14 = zzd(i13, zzct, false).zzf;
            if (i12 < 0) {
                break;
            }
            i11 = i13;
        }
        zzd(i11, zzct, true);
        long j15 = zzct.zzf;
        long j16 = zzct.zze;
        if (j16 != C.TIME_UNSET) {
            j10 = Math.min(j10, j16 - 1);
        }
        long max = Math.max(0, j10);
        Object obj = zzct.zzc;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public zzct zzn(Object obj, zzct zzct) {
        return zzd(zza(obj), zzct, true);
    }

    public final boolean zzo() {
        return zzc() == 0;
    }
}
