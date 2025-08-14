package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

final class zzgtv {
    public static final /* synthetic */ int zza = 0;
    private static final Class zzb;
    private static final zzguk zzc;
    private static final zzguk zzd = new zzgum();

    static {
        Class<?> cls;
        Class<?> cls2;
        zzguk zzguk = null;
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
                zzguk = (zzguk) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused3) {
            }
        }
        zzc = zzguk;
    }

    public static void zzA(int i10, List list, zzgqy zzgqy, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgqy.zzu(i10, list, z10);
        }
    }

    public static void zzB(int i10, List list, zzgqy zzgqy, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgqy.zzx(i10, list, z10);
        }
    }

    public static void zzC(int i10, List list, zzgqy zzgqy, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgqy.zzz(i10, list, z10);
        }
    }

    public static void zzD(int i10, List list, zzgqy zzgqy, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgqy.zzB(i10, list, z10);
        }
    }

    public static void zzE(int i10, List list, zzgqy zzgqy, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgqy.zzD(i10, list, z10);
        }
    }

    public static void zzF(int i10, List list, zzgqy zzgqy, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgqy.zzI(i10, list, z10);
        }
    }

    public static void zzG(int i10, List list, zzgqy zzgqy, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgqy.zzK(i10, list, z10);
        }
    }

    static int zza(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgrr) {
            zzgrr zzgrr = (zzgrr) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzgqx.zzx(zzgrr.zze(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zzgqx.zzx(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzb(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgqx.zzA(i10 << 3) + 4);
    }

    static int zzc(List list) {
        return list.size() * 4;
    }

    static int zzd(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgqx.zzA(i10 << 3) + 8);
    }

    static int zze(List list) {
        return list.size() * 8;
    }

    static int zzf(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgrr) {
            zzgrr zzgrr = (zzgrr) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzgqx.zzx(zzgrr.zze(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zzgqx.zzx(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzg(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgsp) {
            zzgsp zzgsp = (zzgsp) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzgqx.zzB(zzgsp.zze(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zzgqx.zzB(((Long) list.get(i11)).longValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzh(int i10, Object obj, zzgtt zzgtt) {
        if (obj instanceof zzgsg) {
            int i11 = zzgqx.zzf;
            int zza2 = ((zzgsg) obj).zza();
            return zzgqx.zzA(i10 << 3) + zzgqx.zzA(zza2) + zza2;
        }
        return zzgqx.zzA(i10 << 3) + zzgqx.zzy((zzgta) obj, zzgtt);
    }

    static int zzi(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgrr) {
            zzgrr zzgrr = (zzgrr) list;
            i10 = 0;
            while (i11 < size) {
                int zze = zzgrr.zze(i11);
                i10 += zzgqx.zzA((zze >> 31) ^ (zze + zze));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                int intValue = ((Integer) list.get(i11)).intValue();
                i12 = i10 + zzgqx.zzA((intValue >> 31) ^ (intValue + intValue));
                i11++;
            }
        }
        return i10;
    }

    static int zzj(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgsp) {
            zzgsp zzgsp = (zzgsp) list;
            i10 = 0;
            while (i11 < size) {
                long zze = zzgsp.zze(i11);
                i10 += zzgqx.zzB((zze >> 63) ^ (zze + zze));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                long longValue = ((Long) list.get(i11)).longValue();
                i12 = i10 + zzgqx.zzB((longValue >> 63) ^ (longValue + longValue));
                i11++;
            }
        }
        return i10;
    }

    static int zzk(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgrr) {
            zzgrr zzgrr = (zzgrr) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzgqx.zzA(zzgrr.zze(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zzgqx.zzA(((Integer) list.get(i11)).intValue());
                i11++;
            }
        }
        return i10;
    }

    static int zzl(List list) {
        int i10;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgsp) {
            zzgsp zzgsp = (zzgsp) list;
            i10 = 0;
            while (i11 < size) {
                i10 += zzgqx.zzB(zzgsp.zze(i11));
                i11++;
            }
        } else {
            int i12 = 0;
            while (i11 < size) {
                i12 = i10 + zzgqx.zzB(((Long) list.get(i11)).longValue());
                i11++;
            }
        }
        return i10;
    }

    public static zzguk zzm() {
        return zzc;
    }

    public static zzguk zzn() {
        return zzd;
    }

    static Object zzo(Object obj, int i10, List list, zzgru zzgru, Object obj2, zzguk zzguk) {
        if (zzgru == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                int intValue = ((Integer) list.get(i12)).intValue();
                if (zzgru.zza(intValue)) {
                    if (i12 != i11) {
                        list.set(i11, Integer.valueOf(intValue));
                    }
                    i11++;
                } else {
                    obj2 = zzp(obj, i10, intValue, obj2, zzguk);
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
                if (!zzgru.zza(intValue2)) {
                    obj2 = zzp(obj, i10, intValue2, obj2, zzguk);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    static Object zzp(Object obj, int i10, int i11, Object obj2, zzguk zzguk) {
        if (obj2 == null) {
            obj2 = zzguk.zzc(obj);
        }
        zzguk.zzl(obj2, i10, (long) i11);
        return obj2;
    }

    static void zzq(zzguk zzguk, Object obj, Object obj2) {
        zzguk.zzo(obj, zzguk.zze(zzguk.zzd(obj), zzguk.zzd(obj2)));
    }

    public static void zzr(Class cls) {
        Class cls2;
        if (!zzgrq.class.isAssignableFrom(cls) && (cls2 = zzb) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean zzs(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static void zzt(int i10, List list, zzgqy zzgqy, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgqy.zzc(i10, list, z10);
        }
    }

    public static void zzu(int i10, List list, zzgqy zzgqy, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgqy.zzg(i10, list, z10);
        }
    }

    public static void zzv(int i10, List list, zzgqy zzgqy, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgqy.zzj(i10, list, z10);
        }
    }

    public static void zzw(int i10, List list, zzgqy zzgqy, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgqy.zzl(i10, list, z10);
        }
    }

    public static void zzx(int i10, List list, zzgqy zzgqy, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgqy.zzn(i10, list, z10);
        }
    }

    public static void zzy(int i10, List list, zzgqy zzgqy, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgqy.zzp(i10, list, z10);
        }
    }

    public static void zzz(int i10, List list, zzgqy zzgqy, boolean z10) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgqy.zzs(i10, list, z10);
        }
    }
}
