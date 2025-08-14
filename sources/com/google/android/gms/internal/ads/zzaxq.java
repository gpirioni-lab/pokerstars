package com.google.android.gms.internal.ads;

public final class zzaxq extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzaxq zzb;
    private int zzd;
    private int zze;
    private int zzf = 1000;
    private zzayg zzg;
    private zzayi zzh;
    private zzgrz zzi = zzgrq.zzaN();
    private zzayk zzj;
    private zzazu zzk;
    private zzazk zzl;
    private zzayy zzm;
    private zzaza zzn;
    private zzgrz zzo = zzgrq.zzaN();

    static {
        zzaxq zzaxq = new zzaxq();
        zzb = zzaxq;
        zzgrq.zzaU(zzaxq.class, zzaxq);
    }

    private zzaxq() {
    }

    public static zzaxq zzc() {
        return zzb;
    }

    static /* synthetic */ void zze(zzaxq zzaxq, zzaxo zzaxo) {
        zzaxq.zze = zzaxo.zza();
        zzaxq.zzd |= 1;
    }

    static /* synthetic */ void zzf(zzaxq zzaxq, zzayi zzayi) {
        zzayi.getClass();
        zzaxq.zzh = zzayi;
        zzaxq.zzd |= 8;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u000b\u0000\u0001\u0007\u0011\u000b\u0000\u0002\u0000\u0007᠌\u0000\b᠌\u0001\tဉ\u0002\nဉ\u0003\u000b\u001b\fဉ\u0004\rဉ\u0005\u000eဉ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011\u001b", new Object[]{"zzd", "zze", zzaxn.zza, "zzf", zzayr.zza, "zzg", "zzh", "zzi", zzaye.class, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", zzbag.class});
        } else if (i11 == 3) {
            return new zzaxq();
        } else {
            if (i11 == 4) {
                return new zzaxp((zzaxl) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzayi zzd() {
        zzayi zzayi = this.zzh;
        return zzayi == null ? zzayi.zzc() : zzayi;
    }
}
