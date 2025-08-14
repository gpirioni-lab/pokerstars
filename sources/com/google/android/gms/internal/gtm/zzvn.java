package com.google.android.gms.internal.gtm;

public final class zzvn extends zzxf {
    private static final zzxp zzd = new zzxp<Integer, zzwc>() {
        public /* bridge */ /* synthetic */ Object zzb(Object obj) {
            throw null;
        }
    };
    /* access modifiers changed from: private */
    public static final zzvn zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    private int zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;
    private zzxr zzn = zzze.zze();
    private boolean zzo;
    private boolean zzp = true;
    private boolean zzq;
    private boolean zzr;
    private int zzs;
    private zzxo zzt = zzxk.zzf();
    private zzxr zzu = zzze.zze();
    private zzvm zzv;
    private zzxr zzw = zzze.zze();
    private int zzx;
    private byte zzy = 2;

    static {
        zzvn zzvn = new zzvn();
        zze = zzvn;
        zzxj.zzan(zzvn.class, zzvn);
    }

    private zzvn() {
    }

    public static zzvn zze() {
        return zze;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzy);
        }
        byte b10 = 1;
        if (i11 == 2) {
            zzxn zzxn = zzwb.zza;
            return new zzzf(zze, "\u0001\u0012\u0000\u0001\u0001ϧ\u0012\u0000\u0004\u0002\u0001᠌\u0000\u0002ဇ\u0001\u0003ဇ\u0005\u0005ဇ\u0003\u0006᠌\u0002\nဇ\u0006\u000b\u001b\fဇ\u0007\rဇ\b\u000eဇ\t\u000fဇ\u0004\u0010ဇ\n\u0011᠌\u000b\u0012᠌\r\u0013ࠞ\u0014\u001b\u0015ᐉ\fϧЛ", new Object[]{"zzf", "zzg", zzvq.zza, "zzh", "zzl", "zzj", "zzi", zzvv.zza, "zzm", "zzn", zzwe.class, "zzo", "zzp", "zzq", "zzk", "zzr", "zzs", zzvy.zza, "zzx", zzxn, "zzt", zzxn, "zzu", zzvt.class, "zzv", "zzw", zzwp.class});
        } else if (i11 == 3) {
            return new zzvn();
        } else {
            if (i11 == 4) {
                return new zzvo((zzus) null);
            }
            if (i11 == 5) {
                return zze;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzy = b10;
            return null;
        }
    }
}
