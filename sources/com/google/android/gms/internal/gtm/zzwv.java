package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.util.List;
import java.util.Map;

final class zzwv extends zzwu {
    zzwv() {
    }

    /* access modifiers changed from: package-private */
    public final int zza(Map.Entry entry) {
        return ((zzxg) entry.getKey()).zzb;
    }

    /* access modifiers changed from: package-private */
    public final zzwy zzb(Object obj) {
        return ((zzxf) obj).zza;
    }

    /* access modifiers changed from: package-private */
    public final zzwy zzc(Object obj) {
        return ((zzxf) obj).zzT();
    }

    /* access modifiers changed from: package-private */
    public final Object zzd(zzwt zzwt, zzyu zzyu, int i10) {
        return zzwt.zzb(zzyu, i10);
    }

    /* access modifiers changed from: package-private */
    public final Object zze(Object obj, zzzg zzzg, Object obj2, zzwt zzwt, zzwy zzwy, Object obj3, zzzy zzzy) throws IOException {
        Object obj4;
        Object zzf;
        zzxh zzxh = (zzxh) obj2;
        zzxg zzxg = zzxh.zzd;
        int i10 = zzxg.zzb;
        zzaao zzaao = zzxg.zzc;
        if (zzaao != zzaao.ENUM) {
            switch (zzaao.ordinal()) {
                case 0:
                    obj4 = Double.valueOf(zzzg.zza());
                    break;
                case 1:
                    obj4 = Float.valueOf(zzzg.zzb());
                    break;
                case 2:
                    obj4 = Long.valueOf(zzzg.zzl());
                    break;
                case 3:
                    obj4 = Long.valueOf(zzzg.zzo());
                    break;
                case 4:
                    obj4 = Integer.valueOf(zzzg.zzg());
                    break;
                case 5:
                    obj4 = Long.valueOf(zzzg.zzk());
                    break;
                case 6:
                    obj4 = Integer.valueOf(zzzg.zzf());
                    break;
                case 7:
                    obj4 = Boolean.valueOf(zzzg.zzP());
                    break;
                case 8:
                    obj4 = zzzg.zzt();
                    break;
                case 9:
                    zzxg zzxg2 = zzxh.zzd;
                    if (!zzxg2.zzd) {
                        Object zzf2 = zzwy.zzf(zzxg2);
                        if (zzf2 instanceof zzxj) {
                            zzzh zzb = zzzd.zza().zzb(zzf2.getClass());
                            if (!((zzxj) zzf2).zzaq()) {
                                Object zze = zzb.zze();
                                zzb.zzg(zze, zzf2);
                                zzwy.zzk(zzxh.zzd, zze);
                                zzf2 = zze;
                            }
                            zzzg.zzv(zzf2, zzb, zzwt);
                            return obj3;
                        }
                    }
                    obj4 = zzzg.zzr(zzxh.zzc.getClass(), zzwt);
                    break;
                case 10:
                    zzxg zzxg3 = zzxh.zzd;
                    if (!zzxg3.zzd) {
                        Object zzf3 = zzwy.zzf(zzxg3);
                        if (zzf3 instanceof zzxj) {
                            zzzh zzb2 = zzzd.zza().zzb(zzf3.getClass());
                            if (!((zzxj) zzf3).zzaq()) {
                                Object zze2 = zzb2.zze();
                                zzb2.zzg(zze2, zzf3);
                                zzwy.zzk(zzxh.zzd, zze2);
                                zzf3 = zze2;
                            }
                            zzzg.zzw(zzf3, zzb2, zzwt);
                            return obj3;
                        }
                    }
                    obj4 = zzzg.zzs(zzxh.zzc.getClass(), zzwt);
                    break;
                case 11:
                    obj4 = zzzg.zzp();
                    break;
                case 12:
                    obj4 = Integer.valueOf(zzzg.zzj());
                    break;
                case 13:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 14:
                    obj4 = Integer.valueOf(zzzg.zzh());
                    break;
                case 15:
                    obj4 = Long.valueOf(zzzg.zzm());
                    break;
                case 16:
                    obj4 = Integer.valueOf(zzzg.zzi());
                    break;
                case 17:
                    obj4 = Long.valueOf(zzzg.zzn());
                    break;
                default:
                    obj4 = null;
                    break;
            }
        } else {
            int zzg = zzzg.zzg();
            if (zzxh.zzd.zza.zza(zzg) == null) {
                return zzzj.zzB(obj, i10, zzg, obj3, zzzy);
            }
            obj4 = Integer.valueOf(zzg);
        }
        zzxg zzxg4 = zzxh.zzd;
        if (zzxg4.zzd) {
            zzwy.zzh(zzxg4, obj4);
        } else {
            int ordinal = zzxg4.zzc.ordinal();
            if ((ordinal == 9 || ordinal == 10) && (zzf = zzwy.zzf(zzxh.zzd)) != null) {
                byte[] bArr = zzxs.zzd;
                obj4 = ((zzyu) zzf).zzav().zzx((zzyu) obj4).zzE();
            }
            zzwy.zzk(zzxh.zzd, obj4);
        }
        return obj3;
    }

    /* access modifiers changed from: package-private */
    public final void zzf(Object obj) {
        ((zzxf) obj).zza.zzi();
    }

    /* access modifiers changed from: package-private */
    public final void zzg(zzzg zzzg, Object obj, zzwt zzwt, zzwy zzwy) throws IOException {
        zzxh zzxh = (zzxh) obj;
        zzwy.zzk(zzxh.zzd, zzzg.zzs(zzxh.zzc.getClass(), zzwt));
    }

    /* access modifiers changed from: package-private */
    public final void zzh(zzud zzud, Object obj, zzwt zzwt, zzwy zzwy) throws IOException {
        zzxh zzxh = (zzxh) obj;
        zzyt zzau = zzxh.zzc.zzau();
        zzua zzua = (zzua) zzud;
        zzuj zzH = zzuj.zzH(zzua.zza, 0, zzua.zzd(), true);
        zzau.zzy(zzH, zzwt);
        zzwy.zzk(zzxh.zzd, zzau.zzE());
        zzH.zzz(0);
    }

    /* access modifiers changed from: package-private */
    public final boolean zzi(zzyu zzyu) {
        return zzyu instanceof zzxf;
    }

    /* access modifiers changed from: package-private */
    public final void zzj(zzur zzur, Map.Entry entry) throws IOException {
        zzxg zzxg = (zzxg) entry.getKey();
        if (zzxg.zzd) {
            zzaao zzaao = zzaao.DOUBLE;
            switch (zzxg.zzc.ordinal()) {
                case 0:
                    zzzj.zzI(zzxg.zzb, (List) entry.getValue(), zzur, false);
                    return;
                case 1:
                    zzzj.zzM(zzxg.zzb, (List) entry.getValue(), zzur, false);
                    return;
                case 2:
                    zzzj.zzP(zzxg.zzb, (List) entry.getValue(), zzur, false);
                    return;
                case 3:
                    zzzj.zzX(zzxg.zzb, (List) entry.getValue(), zzur, false);
                    return;
                case 4:
                    zzzj.zzO(zzxg.zzb, (List) entry.getValue(), zzur, false);
                    return;
                case 5:
                    zzzj.zzL(zzxg.zzb, (List) entry.getValue(), zzur, false);
                    return;
                case 6:
                    zzzj.zzK(zzxg.zzb, (List) entry.getValue(), zzur, false);
                    return;
                case 7:
                    zzzj.zzG(zzxg.zzb, (List) entry.getValue(), zzur, false);
                    return;
                case 8:
                    zzzj.zzV(zzxg.zzb, (List) entry.getValue(), zzur);
                    return;
                case 9:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        zzzj.zzN(zzxg.zzb, (List) entry.getValue(), zzur, zzzd.zza().zzb(list.get(0).getClass()));
                        return;
                    }
                    return;
                case 10:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        zzzj.zzQ(zzxg.zzb, (List) entry.getValue(), zzur, zzzd.zza().zzb(list2.get(0).getClass()));
                        return;
                    }
                    return;
                case 11:
                    zzzj.zzH(zzxg.zzb, (List) entry.getValue(), zzur);
                    return;
                case 12:
                    zzzj.zzW(zzxg.zzb, (List) entry.getValue(), zzur, false);
                    return;
                case 13:
                    zzzj.zzO(zzxg.zzb, (List) entry.getValue(), zzur, false);
                    return;
                case 14:
                    zzzj.zzR(zzxg.zzb, (List) entry.getValue(), zzur, false);
                    return;
                case 15:
                    zzzj.zzS(zzxg.zzb, (List) entry.getValue(), zzur, false);
                    return;
                case 16:
                    zzzj.zzT(zzxg.zzb, (List) entry.getValue(), zzur, false);
                    return;
                case 17:
                    zzzj.zzU(zzxg.zzb, (List) entry.getValue(), zzur, false);
                    return;
                default:
                    return;
            }
        } else {
            zzaao zzaao2 = zzaao.DOUBLE;
            switch (zzxg.zzc.ordinal()) {
                case 0:
                    zzur.zzf(zzxg.zzb, ((Double) entry.getValue()).doubleValue());
                    return;
                case 1:
                    zzur.zzo(zzxg.zzb, ((Float) entry.getValue()).floatValue());
                    return;
                case 2:
                    zzur.zzt(zzxg.zzb, ((Long) entry.getValue()).longValue());
                    return;
                case 3:
                    zzur.zzK(zzxg.zzb, ((Long) entry.getValue()).longValue());
                    return;
                case 4:
                    zzur.zzr(zzxg.zzb, ((Integer) entry.getValue()).intValue());
                    return;
                case 5:
                    zzur.zzm(zzxg.zzb, ((Long) entry.getValue()).longValue());
                    return;
                case 6:
                    zzur.zzk(zzxg.zzb, ((Integer) entry.getValue()).intValue());
                    return;
                case 7:
                    zzur.zzb(zzxg.zzb, ((Boolean) entry.getValue()).booleanValue());
                    return;
                case 8:
                    zzur.zzG(zzxg.zzb, (String) entry.getValue());
                    return;
                case 9:
                    zzur.zzq(zzxg.zzb, entry.getValue(), zzzd.zza().zzb(entry.getValue().getClass()));
                    return;
                case 10:
                    zzur.zzv(zzxg.zzb, entry.getValue(), zzzd.zza().zzb(entry.getValue().getClass()));
                    return;
                case 11:
                    zzur.zzd(zzxg.zzb, (zzud) entry.getValue());
                    return;
                case 12:
                    zzur.zzI(zzxg.zzb, ((Integer) entry.getValue()).intValue());
                    return;
                case 13:
                    zzur.zzr(zzxg.zzb, ((Integer) entry.getValue()).intValue());
                    return;
                case 14:
                    zzur.zzx(zzxg.zzb, ((Integer) entry.getValue()).intValue());
                    return;
                case 15:
                    zzur.zzz(zzxg.zzb, ((Long) entry.getValue()).longValue());
                    return;
                case 16:
                    zzur.zzB(zzxg.zzb, ((Integer) entry.getValue()).intValue());
                    return;
                case 17:
                    zzur.zzD(zzxg.zzb, ((Long) entry.getValue()).longValue());
                    return;
                default:
                    return;
            }
        }
    }
}
