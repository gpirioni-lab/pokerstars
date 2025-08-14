package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public final class zzgiw extends zzgfw {
    private static final zzggu zza;
    private static final zzggu zzb;

    static {
        Class<zzgir> cls = zzgir.class;
        zza = zzggu.zzb(zzgis.zza, cls, zzgik.class);
        zzb = zzggu.zzb(zzgit.zza, cls, zzgag.class);
    }

    public zzgiw() {
        super(zzgmf.class, new zzgiu(zzgag.class));
    }

    public static void zzh(boolean z10) throws GeneralSecurityException {
        zzgar.zze(new zzgiw(), true);
        int i10 = zzgjq.zza;
        zzgjq.zzc(zzggi.zzc());
        zzggg.zza().zze(zza);
        zzggg.zza().zze(zzb);
    }

    public static final void zzm(zzgmf zzgmf) throws GeneralSecurityException {
        zzgpm.zzb(zzgmf.zza(), 0);
        if (zzgmf.zzh().zzd() >= 16) {
            zzo(zzgmf.zzg());
            return;
        }
        throw new GeneralSecurityException("key too short");
    }

    static /* bridge */ /* synthetic */ zzgfu zzn(int i10, int i11, int i12, int i13) {
        zzgmh zzd = zzgmi.zzd();
        zzgmk zzc = zzgml.zzc();
        zzc.zzb(i12);
        zzc.zza(i11);
        zzd.zzb((zzgml) zzc.zzal());
        zzd.zza(i10);
        return new zzgfu((zzgmi) zzd.zzal(), i13);
    }

    /* access modifiers changed from: private */
    public static void zzo(zzgml zzgml) throws GeneralSecurityException {
        if (zzgml.zza() >= 10) {
            int zzg = zzgml.zzg() - 2;
            if (zzg != 1) {
                if (zzg != 2) {
                    if (zzg != 3) {
                        if (zzg != 4) {
                            if (zzg != 5) {
                                throw new GeneralSecurityException("unknown hash type");
                            } else if (zzgml.zza() > 28) {
                                throw new GeneralSecurityException("tag size too big");
                            }
                        } else if (zzgml.zza() > 64) {
                            throw new GeneralSecurityException("tag size too big");
                        }
                    } else if (zzgml.zza() > 32) {
                        throw new GeneralSecurityException("tag size too big");
                    }
                } else if (zzgml.zza() > 48) {
                    throw new GeneralSecurityException("tag size too big");
                }
            } else if (zzgml.zza() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            throw new GeneralSecurityException("tag size too small");
        }
    }

    public final zzgfv zza() {
        return new zzgiv(this, zzgmi.class);
    }

    public final zzgmp zzb() {
        return zzgmp.SYMMETRIC;
    }

    public final /* synthetic */ zzgta zzc(zzgqi zzgqi) throws zzgsc {
        return zzgmf.zzf(zzgqi, zzgrc.zza());
    }

    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
    }

    public final /* bridge */ /* synthetic */ void zze(zzgta zzgta) throws GeneralSecurityException {
        zzm((zzgmf) zzgta);
    }

    public final int zzf() {
        return 2;
    }
}
