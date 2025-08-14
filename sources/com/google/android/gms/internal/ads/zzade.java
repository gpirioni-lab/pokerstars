package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;

final class zzade extends zzadj {
    private static final int[] zzb = {5512, 11025, 22050, 44100};
    private boolean zzc;
    private boolean zzd;
    private int zze;

    public zzade(zzace zzace) {
        super(zzace);
    }

    /* access modifiers changed from: protected */
    public final boolean zza(zzfb zzfb) throws zzadi {
        String str;
        if (!this.zzc) {
            int zzl = zzfb.zzl();
            int i10 = zzl >> 4;
            this.zze = i10;
            if (i10 == 2) {
                int i11 = zzb[(zzl >> 2) & 3];
                zzak zzak = new zzak();
                zzak.zzS(MimeTypes.AUDIO_MPEG);
                zzak.zzw(1);
                zzak.zzT(i11);
                this.zza.zzk(zzak.zzY());
                this.zzd = true;
            } else if (i10 == 7 || i10 == 8) {
                zzak zzak2 = new zzak();
                if (i10 == 7) {
                    str = MimeTypes.AUDIO_ALAW;
                } else {
                    str = MimeTypes.AUDIO_MLAW;
                }
                zzak2.zzS(str);
                zzak2.zzw(1);
                zzak2.zzT(8000);
                this.zza.zzk(zzak2.zzY());
                this.zzd = true;
            } else if (i10 != 10) {
                throw new zzadi("Audio format not supported: " + i10);
            }
            this.zzc = true;
        } else {
            zzfb.zzH(1);
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public final boolean zzb(zzfb zzfb, long j10) throws zzcd {
        if (this.zze == 2) {
            int zza = zzfb.zza();
            this.zza.zzq(zzfb, zza);
            this.zza.zzs(j10, 1, zza, 0, (zzacd) null);
            return true;
        }
        int zzl = zzfb.zzl();
        if (zzl == 0 && !this.zzd) {
            int zza2 = zzfb.zza();
            byte[] bArr = new byte[zza2];
            zzfb.zzC(bArr, 0, zza2);
            zzzy zza3 = zzzz.zza(bArr);
            zzak zzak = new zzak();
            zzak.zzS(MimeTypes.AUDIO_AAC);
            zzak.zzx(zza3.zzc);
            zzak.zzw(zza3.zzb);
            zzak.zzT(zza3.zza);
            zzak.zzI(Collections.singletonList(bArr));
            this.zza.zzk(zzak.zzY());
            this.zzd = true;
            return false;
        } else if (this.zze == 10 && zzl != 1) {
            return false;
        } else {
            int zza4 = zzfb.zza();
            this.zza.zzq(zzfb, zza4);
            this.zza.zzs(j10, 1, zza4, 0, (zzacd) null);
            return true;
        }
    }
}
