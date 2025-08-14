package com.google.android.gms.internal.ads;

import java.io.IOException;

final class zzgte implements zzgtt {
    private final zzgta zza;
    private final zzguk zzb;
    private final boolean zzc;
    private final zzgrd zzd;

    private zzgte(zzguk zzguk, zzgrd zzgrd, zzgta zzgta) {
        this.zzb = zzguk;
        this.zzc = zzgrd.zzh(zzgta);
        this.zzd = zzgrd;
        this.zza = zzgta;
    }

    static zzgte zzc(zzguk zzguk, zzgrd zzgrd, zzgta zzgta) {
        return new zzgte(zzguk, zzgrd, zzgta);
    }

    public final int zza(Object obj) {
        zzguk zzguk = this.zzb;
        int zzb2 = zzguk.zzb(zzguk.zzd(obj));
        if (!this.zzc) {
            return zzb2;
        }
        this.zzd.zza(obj);
        throw null;
    }

    public final int zzb(Object obj) {
        int hashCode = this.zzb.zzd(obj).hashCode();
        if (!this.zzc) {
            return hashCode;
        }
        this.zzd.zza(obj);
        throw null;
    }

    public final Object zze() {
        zzgta zzgta = this.zza;
        if (zzgta instanceof zzgrq) {
            return ((zzgrq) zzgta).zzaD();
        }
        return zzgta.zzaP().zzan();
    }

    public final void zzf(Object obj) {
        this.zzb.zzm(obj);
        this.zzd.zze(obj);
    }

    public final void zzg(Object obj, Object obj2) {
        zzgtv.zzq(this.zzb, obj, obj2);
        if (this.zzc) {
            this.zzd.zza(obj2);
            throw null;
        }
    }

    public final void zzh(Object obj, zzgtl zzgtl, zzgrc zzgrc) throws IOException {
        boolean z10;
        zzguk zzguk = this.zzb;
        zzgrd zzgrd = this.zzd;
        Object zzc2 = zzguk.zzc(obj);
        zzgrh zzb2 = zzgrd.zzb(obj);
        while (zzgtl.zzc() != Integer.MAX_VALUE) {
            int zzd2 = zzgtl.zzd();
            if (zzd2 != 11) {
                if ((zzd2 & 7) == 2) {
                    Object zzc3 = zzgrd.zzc(zzgrc, this.zza, zzd2 >>> 3);
                    if (zzc3 != null) {
                        zzgrd.zzf(zzgtl, zzc3, zzgrc, zzb2);
                    } else {
                        z10 = zzguk.zzp(zzc2, zzgtl);
                    }
                } else {
                    z10 = zzgtl.zzO();
                }
                if (!z10) {
                    zzguk.zzn(obj, zzc2);
                    return;
                }
            } else {
                int i10 = 0;
                Object obj2 = null;
                zzgqi zzgqi = null;
                while (true) {
                    try {
                        if (zzgtl.zzc() == Integer.MAX_VALUE) {
                            break;
                        }
                        int zzd3 = zzgtl.zzd();
                        if (zzd3 == 16) {
                            i10 = zzgtl.zzj();
                            obj2 = zzgrd.zzc(zzgrc, this.zza, i10);
                        } else if (zzd3 == 26) {
                            if (obj2 != null) {
                                zzgrd.zzf(zzgtl, obj2, zzgrc, zzb2);
                            } else {
                                zzgqi = zzgtl.zzp();
                            }
                        } else if (!zzgtl.zzO()) {
                            break;
                        }
                    } catch (Throwable th2) {
                        zzguk.zzn(obj, zzc2);
                        throw th2;
                    }
                }
                if (zzgtl.zzd() != 12) {
                    throw zzgsc.zzb();
                } else if (zzgqi != null) {
                    if (obj2 != null) {
                        zzgrd.zzg(zzgqi, obj2, zzgrc, zzb2);
                    } else {
                        zzguk.zzk(zzc2, i10, zzgqi);
                    }
                }
            }
        }
        zzguk.zzn(obj, zzc2);
    }

    public final void zzi(Object obj, byte[] bArr, int i10, int i11, zzgpu zzgpu) throws IOException {
        zzgrq zzgrq = (zzgrq) obj;
        if (zzgrq.zzc == zzgul.zzc()) {
            zzgrq.zzc = zzgul.zzf();
        }
        zzgrn zzgrn = (zzgrn) obj;
        throw null;
    }

    public final boolean zzj(Object obj, Object obj2) {
        if (!this.zzb.zzd(obj).equals(this.zzb.zzd(obj2))) {
            return false;
        }
        if (!this.zzc) {
            return true;
        }
        this.zzd.zza(obj);
        this.zzd.zza(obj2);
        throw null;
    }

    public final boolean zzk(Object obj) {
        this.zzd.zza(obj);
        throw null;
    }

    public final void zzm(Object obj, zzgqy zzgqy) throws IOException {
        this.zzd.zza(obj);
        throw null;
    }
}
