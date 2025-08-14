package com.google.android.gms.internal.ads;

final class zzaju implements zzajn {
    final /* synthetic */ zzajw zza;
    private final zzfa zzb = new zzfa(new byte[4], 4);

    public zzaju(zzajw zzajw) {
        this.zza = zzajw;
    }

    public final void zza(zzfb zzfb) {
        if (zzfb.zzl() == 0 && (zzfb.zzl() & 128) != 0) {
            zzfb.zzH(6);
            int zza2 = zzfb.zza() / 4;
            for (int i10 = 0; i10 < zza2; i10++) {
                zzfb.zzB(this.zzb, 4);
                int zzd = this.zzb.zzd(16);
                this.zzb.zzl(3);
                if (zzd == 0) {
                    this.zzb.zzl(13);
                } else {
                    int zzd2 = this.zzb.zzd(13);
                    if (this.zza.zzf.get(zzd2) == null) {
                        zzajw zzajw = this.zza;
                        zzajw.zzf.put(zzd2, new zzajo(new zzajv(zzajw, zzd2)));
                        zzajw zzajw2 = this.zza;
                        zzajw2.zzl = zzajw2.zzl + 1;
                    }
                }
            }
            this.zza.zzf.remove(0);
        }
    }

    public final void zzb(zzfi zzfi, zzabe zzabe, zzaka zzaka) {
    }
}
