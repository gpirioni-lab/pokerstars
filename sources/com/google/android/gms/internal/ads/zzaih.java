package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.primitives.SignedBytes;

public final class zzaih implements zzaio {
    private final zzfa zza;
    private final zzfb zzb;
    @Nullable
    private final String zzc;
    private String zzd;
    private zzace zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    private long zzi;
    private zzam zzj;
    private int zzk;
    private long zzl;

    public zzaih() {
        this((String) null);
    }

    public final void zza(zzfb zzfb) {
        int zzl2;
        boolean z10;
        byte b10;
        boolean z11;
        zzdy.zzb(this.zze);
        while (zzfb.zza() > 0) {
            int i10 = this.zzf;
            if (i10 == 0) {
                while (true) {
                    if (zzfb.zza() <= 0) {
                        break;
                    } else if (!this.zzh) {
                        if (zzfb.zzl() == 172) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        this.zzh = z11;
                    } else {
                        zzl2 = zzfb.zzl();
                        if (zzl2 == 172) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        this.zzh = z10;
                        b10 = SignedBytes.MAX_POWER_OF_TWO;
                        if (zzl2 == 64) {
                            break;
                        } else if (zzl2 == 65) {
                            zzl2 = 65;
                            break;
                        }
                    }
                }
                this.zzf = 1;
                zzfb zzfb2 = this.zzb;
                zzfb2.zzI()[0] = -84;
                byte[] zzI = zzfb2.zzI();
                if (zzl2 == 65) {
                    b10 = 65;
                }
                zzI[1] = b10;
                this.zzg = 2;
            } else if (i10 != 1) {
                int min = Math.min(zzfb.zza(), this.zzk - this.zzg);
                this.zze.zzq(zzfb, min);
                int i11 = this.zzg + min;
                this.zzg = i11;
                int i12 = this.zzk;
                if (i11 == i12) {
                    long j10 = this.zzl;
                    if (j10 != C.TIME_UNSET) {
                        this.zze.zzs(j10, 1, i12, 0, (zzacd) null);
                        this.zzl += this.zzi;
                    }
                    this.zzf = 0;
                }
            } else {
                byte[] zzI2 = this.zzb.zzI();
                int min2 = Math.min(zzfb.zza(), 16 - this.zzg);
                zzfb.zzC(zzI2, this.zzg, min2);
                int i13 = this.zzg + min2;
                this.zzg = i13;
                if (i13 == 16) {
                    this.zza.zzj(0);
                    zzaae zza2 = zzaaf.zza(this.zza);
                    zzam zzam = this.zzj;
                    if (zzam == null || zzam.zzz != 2 || zza2.zza != zzam.zzA || !MimeTypes.AUDIO_AC4.equals(zzam.zzm)) {
                        zzak zzak = new zzak();
                        zzak.zzH(this.zzd);
                        zzak.zzS(MimeTypes.AUDIO_AC4);
                        zzak.zzw(2);
                        zzak.zzT(zza2.zza);
                        zzak.zzK(this.zzc);
                        zzam zzY = zzak.zzY();
                        this.zzj = zzY;
                        this.zze.zzk(zzY);
                    }
                    this.zzk = zza2.zzb;
                    this.zzi = (((long) zza2.zzc) * 1000000) / ((long) this.zzj.zzA);
                    this.zzb.zzG(0);
                    this.zze.zzq(this.zzb, 16);
                    this.zzf = 2;
                }
            }
        }
    }

    public final void zzb(zzabe zzabe, zzaka zzaka) {
        zzaka.zzc();
        this.zzd = zzaka.zzb();
        this.zze = zzabe.zzv(zzaka.zza(), 1);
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
        this.zzh = false;
        this.zzl = C.TIME_UNSET;
    }

    public zzaih(@Nullable String str) {
        zzfa zzfa = new zzfa(new byte[16], 16);
        this.zza = zzfa;
        this.zzb = new zzfb(zzfa.zza);
        this.zzf = 0;
        this.zzg = 0;
        this.zzh = false;
        this.zzl = C.TIME_UNSET;
        this.zzc = str;
    }
}
