package com.google.android.gms.internal.ads;

import java.util.List;

public final class zzgxp extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgxp zzb;
    private zzgrz zzA = zzgrq.zzaN();
    private zzgwa zzB;
    private String zzC = "";
    private zzgvs zzD;
    private zzgrz zzE = zzgrq.zzaN();
    private zzgwt zzF;
    private int zzG;
    private zzgrz zzH = zzgrq.zzaN();
    private zzgrz zzI = zzgrq.zzaN();
    private byte zzJ = 2;
    private int zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private zzgvw zzj;
    private zzgrz zzk = zzgrq.zzaN();
    private zzgrz zzl = zzgrq.zzaN();
    private String zzm = "";
    private zzgxc zzn;
    private boolean zzo;
    private zzgrz zzp = zzgrq.zzaN();
    private String zzq = "";
    private boolean zzr;
    private boolean zzs;
    private zzgqi zzt = zzgqi.zzb;
    private zzgxk zzu;
    private boolean zzv;
    private String zzw = "";
    private zzgrz zzx = zzgrq.zzaN();
    private zzgrz zzy = zzgrq.zzaN();
    private zzgxo zzz;

    static {
        zzgxp zzgxp = new zzgxp();
        zzb = zzgxp;
        zzgrq.zzaU(zzgxp.class, zzgxp);
    }

    private zzgxp() {
    }

    public static zzgvu zza() {
        return (zzgvu) zzb.zzaA();
    }

    static /* synthetic */ void zzg(zzgxp zzgxp, String str) {
        str.getClass();
        zzgxp.zzd |= 4;
        zzgxp.zzg = str;
    }

    static /* synthetic */ void zzh(zzgxp zzgxp, String str) {
        str.getClass();
        zzgxp.zzd |= 8;
        zzgxp.zzh = str;
    }

    static /* synthetic */ void zzi(zzgxp zzgxp, zzgvw zzgvw) {
        zzgvw.getClass();
        zzgxp.zzj = zzgvw;
        zzgxp.zzd |= 32;
    }

    static /* synthetic */ void zzj(zzgxp zzgxp, zzgxi zzgxi) {
        zzgxi.getClass();
        zzgrz zzgrz = zzgxp.zzk;
        if (!zzgrz.zzc()) {
            zzgxp.zzk = zzgrq.zzaO(zzgrz);
        }
        zzgxp.zzk.add(zzgxi);
    }

    static /* synthetic */ void zzk(zzgxp zzgxp, String str) {
        zzgxp.zzd |= 64;
        zzgxp.zzm = str;
    }

    static /* synthetic */ void zzl(zzgxp zzgxp) {
        zzgxp.zzd &= -65;
        zzgxp.zzm = zzb.zzm;
    }

    static /* synthetic */ void zzm(zzgxp zzgxp, zzgxc zzgxc) {
        zzgxc.getClass();
        zzgxp.zzn = zzgxc;
        zzgxp.zzd |= 128;
    }

    static /* synthetic */ void zzn(zzgxp zzgxp, zzgxk zzgxk) {
        zzgxk.getClass();
        zzgxp.zzu = zzgxk;
        zzgxp.zzd |= 8192;
    }

    static /* synthetic */ void zzo(zzgxp zzgxp, Iterable iterable) {
        zzgrz zzgrz = zzgxp.zzx;
        if (!zzgrz.zzc()) {
            zzgxp.zzx = zzgrq.zzaO(zzgrz);
        }
        zzgpr.zzav(iterable, zzgxp.zzx);
    }

    static /* synthetic */ void zzp(zzgxp zzgxp, Iterable iterable) {
        zzgrz zzgrz = zzgxp.zzy;
        if (!zzgrz.zzc()) {
            zzgxp.zzy = zzgrq.zzaO(zzgrz);
        }
        zzgpr.zzav(iterable, zzgxp.zzy);
    }

    static /* synthetic */ void zzq(zzgxp zzgxp, int i10) {
        zzgxp.zze = i10 - 1;
        zzgxp.zzd |= 1;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzJ);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u001f\u0000\u0001\u0001\u001f\u001f\u0000\t\u0001\u0001ဈ\u0002\u0002ဈ\u0003\u0003ဈ\u0004\u0004Л\u0005ဇ\b\u0006\u001a\u0007ဈ\t\bဇ\n\tဇ\u000b\n᠌\u0000\u000b᠌\u0001\fဉ\u0005\rဈ\u0006\u000eဉ\u0007\u000fည\f\u0010\u001b\u0011ဉ\r\u0012ဇ\u000e\u0013ဈ\u000f\u0014\u001a\u0015\u001a\u0016ဉ\u0010\u0017\u001b\u0018ဉ\u0011\u0019ဈ\u0012\u001aဉ\u0013\u001b\u001b\u001cဉ\u0014\u001d᠌\u0015\u001e\u001b\u001f\u001b", new Object[]{"zzd", "zzg", "zzh", "zzi", "zzk", zzgxi.class, "zzo", "zzp", "zzq", "zzr", "zzs", "zze", zzgxd.zza, "zzf", zzgvt.zza, "zzj", "zzm", "zzn", "zzt", "zzl", zzgxt.class, "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", zzgxz.class, "zzB", "zzC", "zzD", "zzE", zzgwe.class, "zzF", "zzG", zzgxm.zza, "zzH", zzgww.class, "zzI", zzgwz.class});
        } else if (i11 == 3) {
            return new zzgxp();
        } else {
            if (i11 == 4) {
                return new zzgvu((zzgvk) null);
            }
            if (i11 == 5) {
                return zzb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzJ = b10;
            return null;
        }
    }

    public final String zzd() {
        return this.zzm;
    }

    public final String zze() {
        return this.zzg;
    }

    public final List zzf() {
        return this.zzk;
    }
}
