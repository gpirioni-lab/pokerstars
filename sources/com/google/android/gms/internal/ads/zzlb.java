package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import java.io.IOException;

final class zzlb implements zzuc, zzqu {
    final /* synthetic */ zzlf zza;
    private final zzld zzb;

    public zzlb(zzlf zzlf, zzld zzld) {
        this.zza = zzlf;
        this.zzb = zzld;
    }

    @Nullable
    private final Pair zzf(int i10, @Nullable zzts zzts) {
        zzts zzts2;
        zzts zzts3 = null;
        if (zzts != null) {
            zzld zzld = this.zzb;
            int i11 = 0;
            while (true) {
                if (i11 >= zzld.zzc.size()) {
                    zzts2 = null;
                    break;
                } else if (((zzts) zzld.zzc.get(i11)).zzd == zzts.zzd) {
                    zzts2 = zzts.zzc(Pair.create(zzld.zzb, zzts.zza));
                    break;
                } else {
                    i11++;
                }
            }
            if (zzts2 == null) {
                return null;
            }
            zzts3 = zzts2;
        }
        return Pair.create(Integer.valueOf(this.zzb.zzd), zzts3);
    }

    public final void zzac(int i10, @Nullable zzts zzts, zzto zzto) {
        Pair zzf = zzf(0, zzts);
        if (zzf != null) {
            this.zza.zzi.zzh(new zzkz(this, zzf, zzto));
        }
    }

    public final void zzad(int i10, @Nullable zzts zzts, zztj zztj, zzto zzto) {
        Pair zzf = zzf(0, zzts);
        if (zzf != null) {
            this.zza.zzi.zzh(new zzky(this, zzf, zztj, zzto));
        }
    }

    public final void zzae(int i10, @Nullable zzts zzts, zztj zztj, zzto zzto) {
        Pair zzf = zzf(0, zzts);
        if (zzf != null) {
            this.zza.zzi.zzh(new zzkx(this, zzf, zztj, zzto));
        }
    }

    public final void zzaf(int i10, @Nullable zzts zzts, zztj zztj, zzto zzto, IOException iOException, boolean z10) {
        Pair zzf = zzf(0, zzts);
        if (zzf != null) {
            this.zza.zzi.zzh(new zzkw(this, zzf, zztj, zzto, iOException, z10));
        }
    }

    public final void zzag(int i10, @Nullable zzts zzts, zztj zztj, zzto zzto) {
        Pair zzf = zzf(0, zzts);
        if (zzf != null) {
            this.zza.zzi.zzh(new zzla(this, zzf, zztj, zzto));
        }
    }
}
