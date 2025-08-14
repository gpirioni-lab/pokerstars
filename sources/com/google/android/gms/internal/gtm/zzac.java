package com.google.android.gms.internal.gtm;

import java.util.List;

public final class zzac extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzac zza;
    private int zzd;
    private zzxr zze = zzxj.zzah();
    private zzxr zzf = zzxj.zzah();
    private zzxr zzg = zzxj.zzah();
    private zzxr zzh = zzxj.zzah();
    private zzxr zzi = zzxj.zzah();
    private zzxr zzj = zzxj.zzah();
    private zzxr zzk = zzxj.zzah();
    private zzxr zzl = zzxj.zzah();
    private String zzm = "";
    private String zzn = "";
    private String zzo = SessionDescription.SUPPORTED_SDP_VERSION;
    private String zzp = "";
    private zzs zzq;
    private float zzr;
    private boolean zzs;
    private zzxr zzt = zzxj.zzah();
    private int zzu;
    private byte zzv = 2;

    static {
        zzac zzac = new zzac();
        zza = zzac;
        zzxj.zzan(zzac.class, zzac);
    }

    private zzac() {
    }

    public static zzac zzk() {
        return zza;
    }

    public static zzac zzl(byte[] bArr, zzwt zzwt) throws zzxu {
        return (zzac) zzxj.zzaf(zza, bArr, zzwt);
    }

    public final int zza() {
        return this.zzi.size();
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        Class<zzu> cls = zzu.class;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzv);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzxj.zzak(zza, "\u0001\u0011\u0000\u0001\u0001\u0013\u0011\u0000\t\u0005\u0001\u001a\u0002Л\u0003Л\u0004Л\u0005Л\u0006Л\u0007\u001b\tဈ\u0000\nဈ\u0001\fဈ\u0002\rဈ\u0003\u000eဉ\u0004\u000fခ\u0005\u0010\u001a\u0011င\u0007\u0012ဇ\u0006\u0013\u001a", new Object[]{"zzd", "zzf", "zzg", zzam.class, "zzh", zzaa.class, "zzi", cls, "zzj", cls, "zzk", cls, "zzl", zzae.class, "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzt", "zzu", "zzs", "zze"});
        } else if (i11 == 3) {
            return new zzac();
        } else {
            if (i11 == 4) {
                return new zzab((zzn) null);
            }
            if (i11 == 5) {
                return zza;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzv = b10;
            return null;
        }
    }

    public final int zzc() {
        return this.zzk.size();
    }

    public final int zzd() {
        return this.zzu;
    }

    public final int zze() {
        return this.zzj.size();
    }

    public final int zzf() {
        return this.zzg.size();
    }

    public final zzu zzg(int i10) {
        return (zzu) this.zzi.get(i10);
    }

    public final zzu zzh(int i10) {
        return (zzu) this.zzk.get(i10);
    }

    public final zzu zzi(int i10) {
        return (zzu) this.zzj.get(i10);
    }

    public final zzam zzm(int i10) {
        return (zzam) this.zzg.get(i10);
    }

    public final String zzn() {
        return this.zzp;
    }

    public final List zzo() {
        return this.zzf;
    }

    public final List zzp() {
        return this.zzh;
    }

    public final List zzq() {
        return this.zzl;
    }

    public final List zzr() {
        return this.zzg;
    }
}
