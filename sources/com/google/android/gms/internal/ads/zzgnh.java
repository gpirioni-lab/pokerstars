package com.google.android.gms.internal.ads;

public final class zzgnh extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgnh zzb;
    private String zzd = "";
    /* access modifiers changed from: private */
    public int zze;
    /* access modifiers changed from: private */
    public int zzf;
    /* access modifiers changed from: private */
    public int zzg;

    static {
        zzgnh zzgnh = new zzgnh();
        zzb = zzgnh;
        zzgrq.zzaU(zzgnh.class, zzgnh);
    }

    private zzgnh() {
    }

    public static zzgng zza() {
        return (zzgng) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzgnh zzgnh, String str) {
        str.getClass();
        zzgnh.zzd = str;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzd", "zze", "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzgnh();
        } else {
            if (i11 == 4) {
                return new zzgng((zzgne) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
