package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

final class zzzj {
    public static final /* synthetic */ int zza = 0;
    private static final Class zzb;
    private static final zzzy zzc;
    private static final zzzy zzd = new zzaaa();

    static {
        Class<?> cls;
        Class<?> cls2;
        zzzy zzzy = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zzb = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                zzzy = (zzzy) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused3) {
            }
        }
        zzc = zzzy;
    }

    static Object zzA(Object obj, int i10, List list, zzxn zzxn, Object obj2, zzzy zzzy) {
        if (zzxn == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                int intValue = ((Integer) list.get(i12)).intValue();
                if (zzxn.zza(intValue)) {
                    if (i12 != i11) {
                        list.set(i11, Integer.valueOf(intValue));
                    }
                    i11++;
                } else {
                    obj2 = zzB(obj, i10, intValue, obj2, zzzy);
                }
            }
            if (i11 != size) {
                list.subList(i11, size).clear();
                return obj2;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = ((Integer) it.next()).intValue();
                if (!zzxn.zza(intValue2)) {
                    obj2 = zzB(obj, i10, intValue2, obj2, zzzy);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    static Object zzB(Object obj, int i10, int i11, Object obj2, zzzy zzzy) {
        if (obj2 == null) {
            obj2 = zzzy.zzc(obj);
        }
        zzzy.zzl(obj2, i10, (long) i11);
        return obj2;
    }

    static void zzC(zzwu zzwu, Object obj, Object obj2) {
        zzwy zzb2 = zzwu.zzb(obj2);
        if (!zzb2.zza.isEmpty()) {
            zzwu.zzc(obj).zzj(zzb2);
        }
    }

    static void zzD(zzzy zzzy, Object obj, Object obj2) {
        zzzy.zzo(obj, zzzy.zze(zzzy.zzd(obj), zzzy.zzd(obj2)));
    }

    public static void zzE(Class cls) {
        Class cls2;
        if (!zzxj.class.isAssignableFrom(cls) && (cls2 = zzb) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean zzF(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static void zzG(int i10, List list, zzur zzur, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzur.zzc(i10, list, z10);
        }
    }

    public static void zzH(int i10, List list, zzur zzur) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzur.zze(i10, list);
        }
    }

    public static void zzI(int i10, List list, zzur zzur, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzur.zzg(i10, list, z10);
        }
    }

    public static void zzJ(int i10, List list, zzur zzur, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzur.zzj(i10, list, z10);
        }
    }

    public static void zzK(int i10, List list, zzur zzur, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzur.zzl(i10, list, z10);
        }
    }

    public static void zzL(int i10, List list, zzur zzur, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzur.zzn(i10, list, z10);
        }
    }

    public static void zzM(int i10, List list, zzur zzur, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzur.zzp(i10, list, z10);
        }
    }

    public static void zzN(int i10, List list, zzur zzur, zzzh zzzh) throws IOException {
        if (list != null && !list.isEmpty()) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                zzur.zzq(i10, list.get(i11), zzzh);
            }
        }
    }

    public static void zzO(int i10, List list, zzur zzur, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzur.zzs(i10, list, z10);
        }
    }

    public static void zzP(int i10, List list, zzur zzur, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzur.zzu(i10, list, z10);
        }
    }

    public static void zzQ(int i10, List list, zzur zzur, zzzh zzzh) throws IOException {
        if (list != null && !list.isEmpty()) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                zzur.zzv(i10, list.get(i11), zzzh);
            }
        }
    }

    public static void zzR(int i10, List list, zzur zzur, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzur.zzy(i10, list, z10);
        }
    }

    public static void zzS(int i10, List list, zzur zzur, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzur.zzA(i10, list, z10);
        }
    }

    public static void zzT(int i10, List list, zzur zzur, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzur.zzC(i10, list, z10);
        }
    }

    public static void zzU(int i10, List list, zzur zzur, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzur.zzE(i10, list, z10);
        }
    }

    public static void zzV(int i10, List list, zzur zzur) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzur.zzH(i10, list);
        }
    }

    public static void zzW(int i10, List list, zzur zzur, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzur.zzJ(i10, list, z10);
        }
    }

    public static void zzX(int i10, List list, zzur zzur, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzur.zzL(i10, list, z10);
        }
    }

    static int zza(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzuq.zzD(i10 << 3) + 1);
    }

    static int zzb(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzD = size * zzuq.zzD(i10 << 3);
        for (int i11 = 0; i11 < list.size(); i11++) {
            int zzd2 = ((zzud) list.get(i11)).zzd();
            zzD += zzuq.zzD(zzd2) + zzd2;
        }
        return zzD;
    }

    static int zzc(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzd(list) + (size * zzuq.zzD(i10 << 3));
    }

    static int zzd(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzxk) {
            zzxk zzxk = (zzxk) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzuq.zzz(zzxk.zze(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zzuq.zzz(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zze(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzuq.zzD(i10 << 3) + 4);
    }

    static int zzf(List list) {
        return list.size() * 4;
    }

    static int zzg(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzuq.zzD(i10 << 3) + 8);
    }

    static int zzh(List list) {
        return list.size() * 8;
    }

    static int zzi(int i10, List list, zzzh zzzh) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += zzuq.zzy(i10, (zzyu) list.get(i12), zzzh);
        }
        return i11;
    }

    static int zzj(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzk(list) + (size * zzuq.zzD(i10 << 3));
    }

    static int zzk(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzxk) {
            zzxk zzxk = (zzxk) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzuq.zzz(zzxk.zze(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zzuq.zzz(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzl(int i10, List list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        return zzm(list) + (list.size() * zzuq.zzD(i10 << 3));
    }

    static int zzm(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzyj) {
            zzyj zzyj = (zzyj) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzuq.zzE(zzyj.zze(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zzuq.zzE(((Long) list.get(i11)).longValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzn(int i10, Object obj, zzzh zzzh) {
        if (obj instanceof zzya) {
            int i11 = zzuq.zzf;
            int zza2 = ((zzya) obj).zza();
            return zzuq.zzD(i10 << 3) + zzuq.zzD(zza2) + zza2;
        }
        return zzuq.zzD(i10 << 3) + zzuq.zzB((zzyu) obj, zzzh);
    }

    static int zzo(int i10, List list, zzzh zzzh) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzD = zzuq.zzD(i10 << 3) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            if (obj instanceof zzya) {
                int zza2 = ((zzya) obj).zza();
                zzD += zzuq.zzD(zza2) + zza2;
            } else {
                zzD += zzuq.zzB((zzyu) obj, zzzh);
            }
        }
        return zzD;
    }

    static int zzp(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzq(list) + (size * zzuq.zzD(i10 << 3));
    }

    static int zzq(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzxk) {
            zzxk zzxk = (zzxk) list;
            i10 = 0;
            while (i11 < size) {
                int zze = zzxk.zze(i11);
                i10 += zzuq.zzD((zze >> 31) ^ (zze + zze));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                int intValue = ((Integer) list.get(i11)).intValue();
                i12 = i10 + zzuq.zzD((intValue >> 31) ^ (intValue + intValue));
                i11++;
            }
        }
        return i10;
    }

    static int zzr(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzs(list) + (size * zzuq.zzD(i10 << 3));
    }

    static int zzs(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzyj) {
            zzyj zzyj = (zzyj) list;
            i10 = 0;
            while (i11 < size) {
                long zze = zzyj.zze(i11);
                i10 += zzuq.zzE((zze >> 63) ^ (zze + zze));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                long longValue = ((Long) list.get(i11)).longValue();
                i12 = i10 + zzuq.zzE((longValue >> 63) ^ (longValue + longValue));
                i11++;
            }
        }
        return i10;
    }

    static int zzt(int i10, List list) {
        int zzC;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        boolean z10 = list instanceof zzyc;
        int zzD = zzuq.zzD(i10 << 3) * size;
        if (z10) {
            zzyc zzyc = (zzyc) list;
            while (i11 < size) {
                Object zzf = zzyc.zzf(i11);
                if (zzf instanceof zzud) {
                    int zzd2 = ((zzud) zzf).zzd();
                    zzD += zzuq.zzD(zzd2) + zzd2;
                } else {
                    zzD += zzuq.zzC((String) zzf);
                }
                i11++;
            }
        } else {
            while (i11 < size) {
                Object obj = list.get(i11);
                if (obj instanceof zzud) {
                    int zzd3 = ((zzud) obj).zzd();
                    zzC = zzD + zzuq.zzD(zzd3) + zzd3;
                } else {
                    zzC = zzD + zzuq.zzC((String) obj);
                }
                i11++;
            }
        }
        return zzD;
    }

    static int zzu(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzv(list) + (size * zzuq.zzD(i10 << 3));
    }

    static int zzv(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzxk) {
            zzxk zzxk = (zzxk) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzuq.zzD(zzxk.zze(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zzuq.zzD(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzw(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzx(list) + (size * zzuq.zzD(i10 << 3));
    }

    static int zzx(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzyj) {
            zzyj zzyj = (zzyj) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzuq.zzE(zzyj.zze(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zzuq.zzE(((Long) list.get(i11)).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static zzzy zzy() {
        return zzc;
    }

    public static zzzy zzz() {
        return zzd;
    }
}
