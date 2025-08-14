package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;

public final class zzaie implements zzaio {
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

    public zzaie() {
        this((String) null);
    }

    public final void zza(zzfb zzfb) {
        boolean z10;
        boolean z11;
        zzdy.zzb(this.zze);
        while (zzfb.zza() > 0) {
            int i10 = this.zzf;
            if (i10 == 0) {
                while (true) {
                    if (zzfb.zza() <= 0) {
                        break;
                    } else if (!this.zzh) {
                        if (zzfb.zzl() == 11) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        this.zzh = z11;
                    } else {
                        int zzl2 = zzfb.zzl();
                        if (zzl2 == 119) {
                            this.zzh = false;
                            this.zzf = 1;
                            zzfb zzfb2 = this.zzb;
                            zzfb2.zzI()[0] = 11;
                            zzfb2.zzI()[1] = 119;
                            this.zzg = 2;
                            break;
                        }
                        if (zzl2 == 11) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        this.zzh = z10;
                    }
                }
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
                byte[] zzI = this.zzb.zzI();
                int min2 = Math.min(zzfb.zza(), 128 - this.zzg);
                zzfb.zzC(zzI, this.zzg, min2);
                int i13 = this.zzg + min2;
                this.zzg = i13;
                if (i13 == 128) {
                    this.zza.zzj(0);
                    zzaab zze2 = zzaac.zze(this.zza);
                    zzam zzam = this.zzj;
                    if (zzam == null || zze2.zzc != zzam.zzz || zze2.zzb != zzam.zzA || !zzfk.zzD(zze2.zza, zzam.zzm)) {
                        zzak zzak = new zzak();
                        zzak.zzH(this.zzd);
                        zzak.zzS(zze2.zza);
                        zzak.zzw(zze2.zzc);
                        zzak.zzT(zze2.zzb);
                        zzak.zzK(this.zzc);
                        zzak.zzO(zze2.zzf);
                        if (MimeTypes.AUDIO_AC3.equals(zze2.zza)) {
                            zzak.zzv(zze2.zzf);
                        }
                        zzam zzY = zzak.zzY();
                        this.zzj = zzY;
                        this.zze.zzk(zzY);
                    }
                    this.zzk = zze2.zzd;
                    this.zzi = (((long) zze2.zze) * 1000000) / ((long) this.zzj.zzA);
                    this.zzb.zzG(0);
                    this.zze.zzq(this.zzb, 128);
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

    public zzaie(@Nullable String str) {
        zzfa zzfa = new zzfa(new byte[128], 128);
        this.zza = zzfa;
        this.zzb = new zzfb(zzfa.zza);
        this.zzf = 0;
        this.zzl = C.TIME_UNSET;
        this.zzc = str;
    }
}
