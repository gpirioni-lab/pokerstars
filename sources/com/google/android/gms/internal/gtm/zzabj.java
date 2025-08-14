package com.google.android.gms.internal.gtm;

public final class zzabj extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzabj zza;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private int zzl;
    private boolean zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzp;
    private boolean zzq;
    private boolean zzr;

    static {
        zzabj zzabj = new zzabj();
        zza = zzabj;
        zzxj.zzan(zzabj.class, zzabj);
    }

    private zzabj() {
    }

    public static zzabj zze() {
        return zza;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzxj.zzak(zza, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bင\u0007\tဇ\b\nဇ\t\u000bဇ\u000b\fဇ\r\rဇ\f\u000eဇ\n", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzp", "zzr", "zzq", "zzo"});
        } else if (i11 == 3) {
            return new zzabj();
        } else {
            if (i11 == 4) {
                return new zzabi((zzaaz) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}
