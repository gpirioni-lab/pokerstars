package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

final class zzsz implements zzuc, zzqu {
    final /* synthetic */ zztb zza;
    private final Object zzb;
    private zzub zzc;
    private zzqt zzd;

    public zzsz(zztb zztb, Object obj) {
        this.zza = zztb;
        this.zzc = zztb.zze((zzts) null);
        this.zzd = zztb.zzc((zzts) null);
        this.zzb = obj;
    }

    private final zzto zzf(zzto zzto) {
        zztb zztb = this.zza;
        Object obj = this.zzb;
        long j10 = zzto.zzc;
        zztb.zzx(obj, j10);
        zztb zztb2 = this.zza;
        Object obj2 = this.zzb;
        long j11 = zzto.zzd;
        zztb2.zzx(obj2, j11);
        if (j10 == zzto.zzc && j11 == zzto.zzd) {
            return zzto;
        }
        return new zzto(1, zzto.zza, zzto.zzb, 0, (Object) null, j10, j11);
    }

    private final boolean zzg(int i10, @Nullable zzts zzts) {
        zzts zzts2;
        if (zzts != null) {
            zzts2 = this.zza.zzy(this.zzb, zzts);
            if (zzts2 == null) {
                return false;
            }
        } else {
            zzts2 = null;
        }
        this.zza.zzw(this.zzb, 0);
        zzub zzub = this.zzc;
        int i11 = zzub.zza;
        if (!zzfk.zzD(zzub.zzb, zzts2)) {
            this.zzc = this.zza.zzf(0, zzts2);
        }
        zzqt zzqt = this.zzd;
        int i12 = zzqt.zza;
        if (zzfk.zzD(zzqt.zzb, zzts2)) {
            return true;
        }
        this.zzd = this.zza.zzd(0, zzts2);
        return true;
    }

    public final void zzac(int i10, @Nullable zzts zzts, zzto zzto) {
        if (zzg(0, zzts)) {
            this.zzc.zzc(zzf(zzto));
        }
    }

    public final void zzad(int i10, @Nullable zzts zzts, zztj zztj, zzto zzto) {
        if (zzg(0, zzts)) {
            this.zzc.zzd(zztj, zzf(zzto));
        }
    }

    public final void zzae(int i10, @Nullable zzts zzts, zztj zztj, zzto zzto) {
        if (zzg(0, zzts)) {
            this.zzc.zze(zztj, zzf(zzto));
        }
    }

    public final void zzaf(int i10, @Nullable zzts zzts, zztj zztj, zzto zzto, IOException iOException, boolean z10) {
        if (zzg(0, zzts)) {
            this.zzc.zzf(zztj, zzf(zzto), iOException, z10);
        }
    }

    public final void zzag(int i10, @Nullable zzts zzts, zztj zztj, zzto zzto) {
        if (zzg(0, zzts)) {
            this.zzc.zzg(zztj, zzf(zzto));
        }
    }
}
