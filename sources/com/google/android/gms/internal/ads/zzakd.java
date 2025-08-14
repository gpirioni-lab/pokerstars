package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;

final class zzakd {
    private final List zza;
    private final zzace[] zzb;

    public zzakd(List list) {
        this.zza = list;
        this.zzb = new zzace[list.size()];
    }

    public final void zza(long j10, zzfb zzfb) {
        if (zzfb.zza() >= 9) {
            int zzf = zzfb.zzf();
            int zzf2 = zzfb.zzf();
            int zzl = zzfb.zzl();
            if (zzf == 434 && zzf2 == 1195456820 && zzl == 3) {
                zzaao.zzb(j10, zzfb, this.zzb);
            }
        }
    }

    public final void zzb(zzabe zzabe, zzaka zzaka) {
        for (int i10 = 0; i10 < this.zzb.length; i10++) {
            zzaka.zzc();
            zzace zzv = zzabe.zzv(zzaka.zza(), 3);
            zzam zzam = (zzam) this.zza.get(i10);
            String str = zzam.zzm;
            boolean z10 = true;
            if (!MimeTypes.APPLICATION_CEA608.equals(str) && !MimeTypes.APPLICATION_CEA708.equals(str)) {
                z10 = false;
            }
            zzdy.zze(z10, "Invalid closed caption MIME type provided: ".concat(String.valueOf(str)));
            zzak zzak = new zzak();
            zzak.zzH(zzaka.zzb());
            zzak.zzS(str);
            zzak.zzU(zzam.zze);
            zzak.zzK(zzam.zzd);
            zzak.zzu(zzam.zzE);
            zzak.zzI(zzam.zzo);
            zzv.zzk(zzak.zzY());
            this.zzb[i10] = zzv;
        }
    }
}
