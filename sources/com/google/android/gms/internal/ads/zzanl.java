package com.google.android.gms.internal.ads;

public final class zzanl extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzanl zzb;
    private int zzd;
    private String zze = "";
    private long zzf;
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private long zzj;
    private long zzk;
    private String zzl = "";
    private long zzm;
    private String zzn = "";
    private String zzo = "";
    private zzgrz zzp = zzgrq.zzaN();
    private int zzq;

    static {
        zzanl zzanl = new zzanl();
        zzb = zzanl;
        zzgrq.zzaU(zzanl.class, zzanl);
    }

    private zzanl() {
    }

    public static zzanh zza() {
        return (zzanh) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzanl zzanl, long j10) {
        zzanl.zzd |= 2;
        zzanl.zzf = j10;
    }

    static /* synthetic */ void zze(zzanl zzanl, String str) {
        str.getClass();
        zzanl.zzd |= 4;
        zzanl.zzg = str;
    }

    static /* synthetic */ void zzf(zzanl zzanl, String str) {
        str.getClass();
        zzanl.zzd |= 8;
        zzanl.zzh = str;
    }

    static /* synthetic */ void zzg(zzanl zzanl, String str) {
        zzanl.zzd |= 16;
        zzanl.zzi = str;
    }

    static /* synthetic */ void zzh(zzanl zzanl, String str) {
        zzanl.zzd |= 1024;
        zzanl.zzo = str;
    }

    static /* synthetic */ void zzi(zzanl zzanl, String str) {
        str.getClass();
        zzanl.zzd |= 1;
        zzanl.zze = str;
    }

    static /* synthetic */ void zzj(zzanl zzanl, int i10) {
        zzanl.zzq = i10 - 1;
        zzanl.zzd |= 2048;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဈ\u0007\tဂ\b\nဈ\t\u000bဈ\n\f\u001b\r᠌\u000b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", zzanj.class, "zzq", zzank.zza});
        } else if (i11 == 3) {
            return new zzanl();
        } else {
            if (i11 == 4) {
                return new zzanh((zzang) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
