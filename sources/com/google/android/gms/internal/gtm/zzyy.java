package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

final class zzyy implements zzzh {
    private final zzyu zza;
    private final zzzy zzb;
    private final boolean zzc;
    private final zzwu zzd;

    private zzyy(zzzy zzzy, zzwu zzwu, zzyu zzyu) {
        this.zzb = zzzy;
        this.zzc = zzwu.zzi(zzyu);
        this.zzd = zzwu;
        this.zza = zzyu;
    }

    static zzyy zzc(zzzy zzzy, zzwu zzwu, zzyu zzyu) {
        return new zzyy(zzzy, zzwu, zzyu);
    }

    public final int zza(Object obj) {
        zzzy zzzy = this.zzb;
        int zzb2 = zzzy.zzb(zzzy.zzd(obj));
        if (this.zzc) {
            return zzb2 + this.zzd.zzb(obj).zzc();
        }
        return zzb2;
    }

    public final int zzb(Object obj) {
        int hashCode = this.zzb.zzd(obj).hashCode();
        if (this.zzc) {
            return (hashCode * 53) + this.zzd.zzb(obj).zza.hashCode();
        }
        return hashCode;
    }

    public final Object zze() {
        zzyu zzyu = this.zza;
        if (zzyu instanceof zzxj) {
            return ((zzxj) zzyu).zzad();
        }
        return zzyu.zzau().zzE();
    }

    public final void zzf(Object obj) {
        this.zzb.zzm(obj);
        this.zzd.zzf(obj);
    }

    public final void zzg(Object obj, Object obj2) {
        zzzj.zzD(this.zzb, obj, obj2);
        if (this.zzc) {
            zzzj.zzC(this.zzd, obj, obj2);
        }
    }

    public final void zzh(Object obj, zzzg zzzg, zzwt zzwt) throws IOException {
        boolean z10;
        zzzy zzzy = this.zzb;
        zzwu zzwu = this.zzd;
        Object zzc2 = zzzy.zzc(obj);
        zzwy zzc3 = zzwu.zzc(obj);
        while (zzzg.zzc() != Integer.MAX_VALUE) {
            int zzd2 = zzzg.zzd();
            if (zzd2 != 11) {
                if ((zzd2 & 7) == 2) {
                    Object zzd3 = zzwu.zzd(zzwt, this.zza, zzd2 >>> 3);
                    if (zzd3 != null) {
                        zzwu.zzg(zzzg, zzd3, zzwt, zzc3);
                    } else {
                        z10 = zzzy.zzp(zzc2, zzzg);
                    }
                } else {
                    z10 = zzzg.zzQ();
                }
                if (!z10) {
                    zzzy.zzn(obj, zzc2);
                    return;
                }
            } else {
                int i10 = 0;
                Object obj2 = null;
                zzud zzud = null;
                while (true) {
                    try {
                        if (zzzg.zzc() == Integer.MAX_VALUE) {
                            break;
                        }
                        int zzd4 = zzzg.zzd();
                        if (zzd4 == 16) {
                            i10 = zzzg.zzj();
                            obj2 = zzwu.zzd(zzwt, this.zza, i10);
                        } else if (zzd4 == 26) {
                            if (obj2 != null) {
                                zzwu.zzg(zzzg, obj2, zzwt, zzc3);
                            } else {
                                zzud = zzzg.zzp();
                            }
                        } else if (!zzzg.zzQ()) {
                            break;
                        }
                    } catch (Throwable th2) {
                        zzzy.zzn(obj, zzc2);
                        throw th2;
                    }
                }
                if (zzzg.zzd() != 12) {
                    throw zzxu.zzb();
                } else if (zzud != null) {
                    if (obj2 != null) {
                        zzwu.zzh(zzud, obj2, zzwt, zzc3);
                    } else {
                        zzzy.zzk(zzc2, i10, zzud);
                    }
                }
            }
        }
        zzzy.zzn(obj, zzc2);
    }

    public final void zzi(Object obj, byte[] bArr, int i10, int i11, zztp zztp) throws IOException {
        zzxj zzxj = (zzxj) obj;
        zzzz zzzz = zzxj.zzc;
        if (zzzz == zzzz.zzc()) {
            zzzz = zzzz.zzf();
            zzxj.zzc = zzzz;
        }
        zzwy zzT = ((zzxf) obj).zzT();
        Object obj2 = null;
        while (i10 < i11) {
            int zzj = zztq.zzj(bArr, i10, zztp);
            int i12 = zztp.zza;
            if (i12 == 11) {
                int i13 = 0;
                zzud zzud = null;
                while (zzj < i11) {
                    zzj = zztq.zzj(bArr, zzj, zztp);
                    int i14 = zztp.zza;
                    int i15 = i14 >>> 3;
                    int i16 = i14 & 7;
                    if (i15 != 2) {
                        if (i15 == 3) {
                            if (obj2 != null) {
                                zzxh zzxh = (zzxh) obj2;
                                zzj = zztq.zzd(zzzd.zza().zzb(zzxh.zzc.getClass()), bArr, zzj, i11, zztp);
                                zzT.zzk(zzxh.zzd, zztp.zzc);
                            } else if (i16 == 2) {
                                zzj = zztq.zza(bArr, zzj, zztp);
                                zzud = (zzud) zztp.zzc;
                            }
                        }
                    } else if (i16 == 0) {
                        zzj = zztq.zzj(bArr, zzj, zztp);
                        i13 = zztp.zza;
                        obj2 = this.zzd.zzd(zztp.zzd, this.zza, i13);
                    }
                    if (i14 == 12) {
                        break;
                    }
                    zzj = zztq.zzp(i14, bArr, zzj, i11, zztp);
                }
                if (zzud != null) {
                    zzzz.zzj((i13 << 3) | 2, zzud);
                }
                i10 = zzj;
            } else if ((i12 & 7) == 2) {
                Object zzd2 = this.zzd.zzd(zztp.zzd, this.zza, i12 >>> 3);
                if (zzd2 != null) {
                    zzxh zzxh2 = (zzxh) zzd2;
                    i10 = zztq.zzd(zzzd.zza().zzb(zzxh2.zzc.getClass()), bArr, zzj, i11, zztp);
                    zzT.zzk(zzxh2.zzd, zztp.zzc);
                } else {
                    i10 = zztq.zzi(i12, bArr, zzj, i11, zzzz, zztp);
                }
                obj2 = zzd2;
            } else {
                i10 = zztq.zzp(i12, bArr, zzj, i11, zztp);
            }
        }
        if (i10 != i11) {
            throw zzxu.zzg();
        }
    }

    public final boolean zzj(Object obj, Object obj2) {
        if (!this.zzb.zzd(obj).equals(this.zzb.zzd(obj2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zzb(obj).equals(this.zzd.zzb(obj2));
        }
        return true;
    }

    public final boolean zzk(Object obj) {
        return this.zzd.zzb(obj).zzm();
    }

    public final void zzm(Object obj, zzur zzur) throws IOException {
        Iterator zzg = this.zzd.zzb(obj).zzg();
        while (zzg.hasNext()) {
            Map.Entry entry = (Map.Entry) zzg.next();
            zzwx zzwx = (zzwx) entry.getKey();
            if (zzwx.zze() != zzaap.MESSAGE || zzwx.zzg()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            zzwx.zzf();
            if (entry instanceof zzxx) {
                zzur.zzw(zzwx.zza(), ((zzxx) entry).zza().zzb());
            } else {
                zzur.zzw(zzwx.zza(), entry.getValue());
            }
        }
        zzzy zzzy = this.zzb;
        zzzy.zzr(zzzy.zzd(obj), zzur);
    }
}
