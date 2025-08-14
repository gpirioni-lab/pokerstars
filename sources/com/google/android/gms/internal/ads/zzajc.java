package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.common.primitives.UnsignedBytes;
import net.sf.scuba.smartcards.ISO7816;

public final class zzajc implements zzaio {
    private final zzfb zza;
    private final zzabu zzb;
    @Nullable
    private final String zzc;
    private zzace zzd;
    private String zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    private boolean zzi;
    private long zzj;
    private int zzk;
    private long zzl;

    public zzajc() {
        this((String) null);
    }

    public final void zza(zzfb zzfb) {
        boolean z10;
        boolean z11;
        zzdy.zzb(this.zzd);
        while (zzfb.zza() > 0) {
            int i10 = this.zzf;
            if (i10 == 0) {
                byte[] zzI = zzfb.zzI();
                int zzc2 = zzfb.zzc();
                int zzd2 = zzfb.zzd();
                while (true) {
                    if (zzc2 >= zzd2) {
                        zzfb.zzG(zzd2);
                        break;
                    }
                    byte b10 = zzI[zzc2];
                    if ((b10 & UnsignedBytes.MAX_VALUE) == 255) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!this.zzi || (b10 & ISO7816.INS_CREATE_FILE) != 224) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    this.zzi = z10;
                    if (z11) {
                        zzfb.zzG(zzc2 + 1);
                        this.zzi = false;
                        this.zza.zzI()[1] = zzI[zzc2];
                        this.zzg = 2;
                        this.zzf = 1;
                        break;
                    }
                    zzc2++;
                }
            } else if (i10 != 1) {
                int min = Math.min(zzfb.zza(), this.zzk - this.zzg);
                this.zzd.zzq(zzfb, min);
                int i11 = this.zzg + min;
                this.zzg = i11;
                int i12 = this.zzk;
                if (i11 >= i12) {
                    long j10 = this.zzl;
                    if (j10 != C.TIME_UNSET) {
                        this.zzd.zzs(j10, 1, i12, 0, (zzacd) null);
                        this.zzl += this.zzj;
                    }
                    this.zzg = 0;
                    this.zzf = 0;
                }
            } else {
                int min2 = Math.min(zzfb.zza(), 4 - this.zzg);
                zzfb.zzC(this.zza.zzI(), this.zzg, min2);
                int i13 = this.zzg + min2;
                this.zzg = i13;
                if (i13 >= 4) {
                    this.zza.zzG(0);
                    if (!this.zzb.zza(this.zza.zzf())) {
                        this.zzg = 0;
                        this.zzf = 1;
                    } else {
                        zzabu zzabu = this.zzb;
                        this.zzk = zzabu.zzc;
                        if (!this.zzh) {
                            this.zzj = (((long) zzabu.zzg) * 1000000) / ((long) zzabu.zzd);
                            zzak zzak = new zzak();
                            zzak.zzH(this.zze);
                            zzak.zzS(this.zzb.zzb);
                            zzak.zzL(4096);
                            zzak.zzw(this.zzb.zze);
                            zzak.zzT(this.zzb.zzd);
                            zzak.zzK(this.zzc);
                            this.zzd.zzk(zzak.zzY());
                            this.zzh = true;
                        }
                        this.zza.zzG(0);
                        this.zzd.zzq(this.zza, 4);
                        this.zzf = 2;
                    }
                }
            }
        }
    }

    public final void zzb(zzabe zzabe, zzaka zzaka) {
        zzaka.zzc();
        this.zze = zzaka.zzb();
        this.zzd = zzabe.zzv(zzaka.zza(), 1);
    }

    public final void zzc(boolean z10) {
    }

    public final void zzd(long j10, int i10) {
        if (j10 != C.TIME_UNSET) {
            this.zzl = j10;
        }
    }

    public final void zze() {
        this.zzf = 0;
        this.zzg = 0;
        this.zzi = false;
        this.zzl = C.TIME_UNSET;
    }

    public zzajc(@Nullable String str) {
        this.zzf = 0;
        zzfb zzfb = new zzfb(4);
        this.zza = zzfb;
        zzfb.zzI()[0] = -1;
        this.zzb = new zzabu();
        this.zzl = C.TIME_UNSET;
        this.zzc = str;
    }
}
