package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.util.MimeTypes;

final class zzadk extends zzadj {
    private final zzfb zzb = new zzfb(zzfy.zza);
    private final zzfb zzc = new zzfb(4);
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    public zzadk(zzace zzace) {
        super(zzace);
    }

    /* access modifiers changed from: protected */
    public final boolean zza(zzfb zzfb) throws zzadi {
        int zzl = zzfb.zzl();
        int i10 = zzl >> 4;
        int i11 = zzl & 15;
        if (i11 == 7) {
            this.zzg = i10;
            if (i10 != 5) {
                return true;
            }
            return false;
        }
        throw new zzadi("Video format not supported: " + i11);
    }

    /* access modifiers changed from: protected */
    public final boolean zzb(zzfb zzfb, long j10) throws zzcd {
        int i10;
        int zzl = zzfb.zzl();
        long zzg2 = (long) zzfb.zzg();
        if (zzl == 0) {
            if (!this.zze) {
                zzfb zzfb2 = new zzfb(new byte[zzfb.zza()]);
                zzfb.zzC(zzfb2.zzI(), 0, zzfb.zza());
                zzaag zza = zzaag.zza(zzfb2);
                this.zzd = zza.zzb;
                zzak zzak = new zzak();
                zzak.zzS(MimeTypes.VIDEO_H264);
                zzak.zzx(zza.zzi);
                zzak.zzX(zza.zzc);
                zzak.zzF(zza.zzd);
                zzak.zzP(zza.zzh);
                zzak.zzI(zza.zza);
                this.zza.zzk(zzak.zzY());
                this.zze = true;
                return false;
            }
        } else if (zzl == 1 && this.zze) {
            if (this.zzg == 1) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            if (!this.zzf && i10 == 0) {
                return false;
            }
            byte[] zzI = this.zzc.zzI();
            zzI[0] = 0;
            zzI[1] = 0;
            zzI[2] = 0;
            int i11 = 4 - this.zzd;
            int i12 = 0;
            while (zzfb.zza() > 0) {
                zzfb.zzC(this.zzc.zzI(), i11, this.zzd);
                this.zzc.zzG(0);
                int zzo = this.zzc.zzo();
                this.zzb.zzG(0);
                this.zza.zzq(this.zzb, 4);
                this.zza.zzq(zzfb, zzo);
                i12 = i12 + 4 + zzo;
            }
            this.zza.zzs(j10 + (zzg2 * 1000), i10, i12, 0, (zzacd) null);
            this.zzf = true;
            return true;
        }
        return false;
    }
}
