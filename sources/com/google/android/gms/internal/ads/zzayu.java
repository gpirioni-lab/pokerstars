package com.google.android.gms.internal.ads;

public final class zzayu extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzayu zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private int zzg;
    private int zzh = 1000;
    private zzbae zzi;
    /* access modifiers changed from: private */
    public zzgry zzj = zzgrq.zzaL();
    private zzaym zzk;
    private zzayp zzl;
    private zzazi zzm;
    private zzaxq zzn;
    private zzazs zzo;
    private zzbaz zzp;
    private zzaxz zzq;

    static {
        zzayu zzayu = new zzayu();
        zzb = zzayu;
        zzgrq.zzaU(zzayu.class, zzayu);
    }

    private zzayu() {
    }

    public static zzayt zzd() {
        return (zzayt) zzb.zzaA();
    }

    static /* synthetic */ void zzg(zzayu zzayu, String str) {
        str.getClass();
        zzayu.zzd |= 2;
        zzayu.zzf = str;
    }

    static /* synthetic */ void zzh(zzayu zzayu, Iterable iterable) {
        zzgry zzgry = zzayu.zzj;
        if (!zzgry.zzc()) {
            zzayu.zzj = zzgrq.zzaM(zzgry);
        }
        zzgpr.zzav(iterable, zzayu.zzj);
    }

    static /* synthetic */ void zzj(zzayu zzayu, zzaym zzaym) {
        zzaym.getClass();
        zzayu.zzk = zzaym;
        zzayu.zzd |= 32;
    }

    static /* synthetic */ void zzk(zzayu zzayu, zzaxq zzaxq) {
        zzaxq.getClass();
        zzayu.zzn = zzaxq;
        zzayu.zzd |= 256;
    }

    static /* synthetic */ void zzl(zzayu zzayu, zzazs zzazs) {
        zzazs.getClass();
        zzayu.zzo = zzazs;
        zzayu.zzd |= 512;
    }

    static /* synthetic */ void zzm(zzayu zzayu, zzbaz zzbaz) {
        zzbaz.getClass();
        zzayu.zzp = zzbaz;
        zzayu.zzd |= 1024;
    }

    static /* synthetic */ void zzn(zzayu zzayu, zzaxz zzaxz) {
        zzaxz.getClass();
        zzayu.zzq = zzaxz;
        zzayu.zzd |= 2048;
    }

    public final zzaxq zza() {
        zzaxq zzaxq = this.zzn;
        return zzaxq == null ? zzaxq.zzc() : zzaxq;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\r\u0000\u0001\t\u0015\r\u0000\u0001\u0000\tင\u0000\nဈ\u0001\u000bဋ\u0002\f᠌\u0003\rဉ\u0004\u000e\u0015\u000fဉ\u0005\u0010ဉ\u0006\u0011ဉ\u0007\u0012ဉ\b\u0013ဉ\t\u0014ဉ\n\u0015ဉ\u000b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", zzayr.zza, "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq"});
        } else if (i11 == 3) {
            return new zzayu();
        } else {
            if (i11 == 4) {
                return new zzayt((zzaxl) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzaym zzc() {
        zzaym zzaym = this.zzk;
        return zzaym == null ? zzaym.zzc() : zzaym;
    }

    public final String zzf() {
        return this.zzf;
    }
}
