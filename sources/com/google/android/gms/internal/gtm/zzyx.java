package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

final class zzyx<T> implements zzzh<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzaai.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzyu zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzyi zzm;
    private final zzzy zzn;
    private final zzwu zzo;
    private final int zzp;
    private final zzza zzq;
    private final zzyp zzr;

    private zzyx(int[] iArr, Object[] objArr, int i10, int i11, zzyu zzyu, int i12, boolean z10, int[] iArr2, int i13, int i14, zzza zzza, zzyi zzyi, zzzy zzzy, zzwu zzwu, zzyp zzyp) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i10;
        this.zzf = i11;
        this.zzi = zzyu instanceof zzxj;
        this.zzp = i12;
        boolean z11 = false;
        if (zzwu != null && zzwu.zzi(zzyu)) {
            z11 = true;
        }
        this.zzh = z11;
        this.zzj = iArr2;
        this.zzk = i13;
        this.zzl = i14;
        this.zzq = zzza;
        this.zzm = zzyi;
        this.zzn = zzzy;
        this.zzo = zzwu;
        this.zzg = zzyu;
        this.zzr = zzyp;
    }

    private static long zzA(Object obj, long j10) {
        return ((Long) zzaai.zzf(obj, j10)).longValue();
    }

    private final zzxn zzB(int i10) {
        int i11 = i10 / 3;
        return (zzxn) this.zzd[i11 + i11 + 1];
    }

    private final zzzh zzC(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        zzzh zzzh = (zzzh) this.zzd[i12];
        if (zzzh != null) {
            return zzzh;
        }
        zzzh zzb2 = zzzd.zza().zzb((Class) this.zzd[i12 + 1]);
        this.zzd[i12] = zzb2;
        return zzb2;
    }

    private final Object zzD(Object obj, int i10, Object obj2, zzzy zzzy, Object obj3) {
        int i11 = this.zzc[i10];
        Object zzf2 = zzaai.zzf(obj, (long) (zzz(i10) & 1048575));
        if (zzf2 == null || zzB(i10) == null) {
            return obj2;
        }
        zzyo zzyo = (zzyo) zzf2;
        zzyn zzyn = (zzyn) zzE(i10);
        throw null;
    }

    private final Object zzE(int i10) {
        int i11 = i10 / 3;
        return this.zzd[i11 + i11];
    }

    private final Object zzF(Object obj, int i10) {
        zzzh zzC = zzC(i10);
        int zzz = zzz(i10) & 1048575;
        if (!zzS(obj, i10)) {
            return zzC.zze();
        }
        Object object = zzb.getObject(obj, (long) zzz);
        if (zzV(object)) {
            return object;
        }
        Object zze2 = zzC.zze();
        if (object != null) {
            zzC.zzg(zze2, object);
        }
        return zze2;
    }

    private final Object zzG(Object obj, int i10, int i11) {
        zzzh zzC = zzC(i11);
        if (!zzW(obj, i10, i11)) {
            return zzC.zze();
        }
        Object object = zzb.getObject(obj, (long) (zzz(i11) & 1048575));
        if (zzV(object)) {
            return object;
        }
        Object zze2 = zzC.zze();
        if (object != null) {
            zzC.zzg(zze2, object);
        }
        return zze2;
    }

    private static Field zzH(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static void zzI(Object obj) {
        if (!zzV(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzJ(Object obj, Object obj2, int i10) {
        if (zzS(obj2, i10)) {
            Unsafe unsafe = zzb;
            long zzz = (long) (zzz(i10) & 1048575);
            Object object = unsafe.getObject(obj2, zzz);
            if (object != null) {
                zzzh zzC = zzC(i10);
                if (!zzS(obj, i10)) {
                    if (!zzV(object)) {
                        unsafe.putObject(obj, zzz, object);
                    } else {
                        Object zze2 = zzC.zze();
                        zzC.zzg(zze2, object);
                        unsafe.putObject(obj, zzz, zze2);
                    }
                    zzM(obj, i10);
                    return;
                }
                Object object2 = unsafe.getObject(obj, zzz);
                if (!zzV(object2)) {
                    Object zze3 = zzC.zze();
                    zzC.zzg(zze3, object2);
                    unsafe.putObject(obj, zzz, zze3);
                    object2 = zze3;
                }
                zzC.zzg(object2, object);
                return;
            }
            int i11 = this.zzc[i10];
            String obj3 = obj2.toString();
            throw new IllegalStateException("Source subfield " + i11 + " is present but null: " + obj3);
        }
    }

    private final void zzK(Object obj, Object obj2, int i10) {
        int i11 = this.zzc[i10];
        if (zzW(obj2, i11, i10)) {
            Unsafe unsafe = zzb;
            long zzz = (long) (zzz(i10) & 1048575);
            Object object = unsafe.getObject(obj2, zzz);
            if (object != null) {
                zzzh zzC = zzC(i10);
                if (!zzW(obj, i11, i10)) {
                    if (!zzV(object)) {
                        unsafe.putObject(obj, zzz, object);
                    } else {
                        Object zze2 = zzC.zze();
                        zzC.zzg(zze2, object);
                        unsafe.putObject(obj, zzz, zze2);
                    }
                    zzN(obj, i11, i10);
                    return;
                }
                Object object2 = unsafe.getObject(obj, zzz);
                if (!zzV(object2)) {
                    Object zze3 = zzC.zze();
                    zzC.zzg(zze3, object2);
                    unsafe.putObject(obj, zzz, zze3);
                    object2 = zze3;
                }
                zzC.zzg(object2, object);
                return;
            }
            int i12 = this.zzc[i10];
            String obj3 = obj2.toString();
            throw new IllegalStateException("Source subfield " + i12 + " is present but null: " + obj3);
        }
    }

    private final void zzL(Object obj, int i10, zzzg zzzg) throws IOException {
        if (zzR(i10)) {
            zzaai.zzs(obj, (long) (i10 & 1048575), zzzg.zzu());
        } else if (this.zzi) {
            zzaai.zzs(obj, (long) (i10 & 1048575), zzzg.zzt());
        } else {
            zzaai.zzs(obj, (long) (i10 & 1048575), zzzg.zzp());
        }
    }

    private final void zzM(Object obj, int i10) {
        int zzw = zzw(i10);
        long j10 = (long) (1048575 & zzw);
        if (j10 != 1048575) {
            zzaai.zzq(obj, j10, (1 << (zzw >>> 20)) | zzaai.zzc(obj, j10));
        }
    }

    private final void zzN(Object obj, int i10, int i11) {
        zzaai.zzq(obj, (long) (zzw(i11) & 1048575), i10);
    }

    private final void zzO(Object obj, int i10, Object obj2) {
        zzb.putObject(obj, (long) (zzz(i10) & 1048575), obj2);
        zzM(obj, i10);
    }

    private final void zzP(Object obj, int i10, int i11, Object obj2) {
        zzb.putObject(obj, (long) (zzz(i11) & 1048575), obj2);
        zzN(obj, i10, i11);
    }

    private final boolean zzQ(Object obj, Object obj2, int i10) {
        return zzS(obj, i10) == zzS(obj2, i10);
    }

    private static boolean zzR(int i10) {
        return (i10 & 536870912) != 0;
    }

    private final boolean zzS(Object obj, int i10) {
        int zzw = zzw(i10);
        long j10 = (long) (zzw & 1048575);
        if (j10 == 1048575) {
            int zzz = zzz(i10);
            long j11 = (long) (zzz & 1048575);
            switch (zzy(zzz)) {
                case 0:
                    if (Double.doubleToRawLongBits(zzaai.zza(obj, j11)) != 0) {
                        return true;
                    }
                    return false;
                case 1:
                    if (Float.floatToRawIntBits(zzaai.zzb(obj, j11)) != 0) {
                        return true;
                    }
                    return false;
                case 2:
                    if (zzaai.zzd(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 3:
                    if (zzaai.zzd(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 4:
                    if (zzaai.zzc(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 5:
                    if (zzaai.zzd(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 6:
                    if (zzaai.zzc(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 7:
                    return zzaai.zzw(obj, j11);
                case 8:
                    Object zzf2 = zzaai.zzf(obj, j11);
                    if (zzf2 instanceof String) {
                        if (!((String) zzf2).isEmpty()) {
                            return true;
                        }
                        return false;
                    } else if (!(zzf2 instanceof zzud)) {
                        throw new IllegalArgumentException();
                    } else if (!zzud.zzb.equals(zzf2)) {
                        return true;
                    } else {
                        return false;
                    }
                case 9:
                    if (zzaai.zzf(obj, j11) != null) {
                        return true;
                    }
                    return false;
                case 10:
                    if (!zzud.zzb.equals(zzaai.zzf(obj, j11))) {
                        return true;
                    }
                    return false;
                case 11:
                    if (zzaai.zzc(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 12:
                    if (zzaai.zzc(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 13:
                    if (zzaai.zzc(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 14:
                    if (zzaai.zzd(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 15:
                    if (zzaai.zzc(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 16:
                    if (zzaai.zzd(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 17:
                    if (zzaai.zzf(obj, j11) != null) {
                        return true;
                    }
                    return false;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            if ((zzaai.zzc(obj, j10) & (1 << (zzw >>> 20))) != 0) {
                return true;
            }
            return false;
        }
    }

    private final boolean zzT(Object obj, int i10, int i11, int i12, int i13) {
        return i11 == 1048575 ? zzS(obj, i10) : (i12 & i13) != 0;
    }

    private static boolean zzU(Object obj, int i10, zzzh zzzh) {
        return zzzh.zzk(zzaai.zzf(obj, (long) (i10 & 1048575)));
    }

    private static boolean zzV(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzxj) {
            return ((zzxj) obj).zzaq();
        }
        return true;
    }

    private final boolean zzW(Object obj, int i10, int i11) {
        if (zzaai.zzc(obj, (long) (zzw(i11) & 1048575)) == i10) {
            return true;
        }
        return false;
    }

    private static boolean zzX(Object obj, long j10) {
        return ((Boolean) zzaai.zzf(obj, j10)).booleanValue();
    }

    private final void zzY(zzur zzur, int i10, Object obj, int i11) throws IOException {
        if (obj != null) {
            zzyn zzyn = (zzyn) zzE(i11);
            throw null;
        }
    }

    private static final void zzZ(int i10, Object obj, zzur zzur) throws IOException {
        if (obj instanceof String) {
            zzur.zzG(i10, (String) obj);
        } else {
            zzur.zzd(i10, (zzud) obj);
        }
    }

    static zzzz zzd(Object obj) {
        zzxj zzxj = (zzxj) obj;
        zzzz zzzz = zzxj.zzc;
        if (zzzz != zzzz.zzc()) {
            return zzzz;
        }
        zzzz zzf2 = zzzz.zzf();
        zzxj.zzc = zzf2;
        return zzf2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:120:0x024e  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0251  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0269  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x026c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static com.google.android.gms.internal.gtm.zzyx zzl(java.lang.Class r30, com.google.android.gms.internal.gtm.zzyr r31, com.google.android.gms.internal.gtm.zzza r32, com.google.android.gms.internal.gtm.zzyi r33, com.google.android.gms.internal.gtm.zzzy r34, com.google.android.gms.internal.gtm.zzwu r35, com.google.android.gms.internal.gtm.zzyp r36) {
        /*
            r0 = r31
            boolean r1 = r0 instanceof com.google.android.gms.internal.gtm.zzzf
            if (r1 == 0) goto L_0x03df
            com.google.android.gms.internal.gtm.zzzf r0 = (com.google.android.gms.internal.gtm.zzzf) r0
            java.lang.String r1 = r0.zzd()
            int r2 = r1.length()
            r3 = 0
            char r4 = r1.charAt(r3)
            r5 = 55296(0xd800, float:7.7486E-41)
            if (r4 < r5) goto L_0x0025
            r4 = 1
        L_0x001b:
            int r7 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r5) goto L_0x0026
            r4 = r7
            goto L_0x001b
        L_0x0025:
            r7 = 1
        L_0x0026:
            int r4 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r5) goto L_0x0045
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L_0x0032:
            int r10 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r5) goto L_0x0042
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            int r4 = r4 << r9
            r7 = r7 | r4
            int r9 = r9 + 13
            r4 = r10
            goto L_0x0032
        L_0x0042:
            int r4 = r4 << r9
            r7 = r7 | r4
            r4 = r10
        L_0x0045:
            if (r7 != 0) goto L_0x0056
            int[] r7 = zza
            r17 = r7
            r7 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            goto L_0x0166
        L_0x0056:
            int r7 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r5) goto L_0x0075
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r9 = 13
        L_0x0062:
            int r10 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r5) goto L_0x0072
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            int r7 = r7 << r9
            r4 = r4 | r7
            int r9 = r9 + 13
            r7 = r10
            goto L_0x0062
        L_0x0072:
            int r7 = r7 << r9
            r4 = r4 | r7
            r7 = r10
        L_0x0075:
            int r9 = r7 + 1
            char r7 = r1.charAt(r7)
            if (r7 < r5) goto L_0x0094
            r7 = r7 & 8191(0x1fff, float:1.1478E-41)
            r10 = 13
        L_0x0081:
            int r11 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r5) goto L_0x0091
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            int r9 = r9 << r10
            r7 = r7 | r9
            int r10 = r10 + 13
            r9 = r11
            goto L_0x0081
        L_0x0091:
            int r9 = r9 << r10
            r7 = r7 | r9
            r9 = r11
        L_0x0094:
            int r10 = r9 + 1
            char r9 = r1.charAt(r9)
            if (r9 < r5) goto L_0x00b3
            r9 = r9 & 8191(0x1fff, float:1.1478E-41)
            r11 = 13
        L_0x00a0:
            int r12 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r5) goto L_0x00b0
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            int r10 = r10 << r11
            r9 = r9 | r10
            int r11 = r11 + 13
            r10 = r12
            goto L_0x00a0
        L_0x00b0:
            int r10 = r10 << r11
            r9 = r9 | r10
            r10 = r12
        L_0x00b3:
            int r11 = r10 + 1
            char r10 = r1.charAt(r10)
            if (r10 < r5) goto L_0x00d2
            r10 = r10 & 8191(0x1fff, float:1.1478E-41)
            r12 = 13
        L_0x00bf:
            int r13 = r11 + 1
            char r11 = r1.charAt(r11)
            if (r11 < r5) goto L_0x00cf
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            int r11 = r11 << r12
            r10 = r10 | r11
            int r12 = r12 + 13
            r11 = r13
            goto L_0x00bf
        L_0x00cf:
            int r11 = r11 << r12
            r10 = r10 | r11
            r11 = r13
        L_0x00d2:
            int r12 = r11 + 1
            char r11 = r1.charAt(r11)
            if (r11 < r5) goto L_0x00f1
            r11 = r11 & 8191(0x1fff, float:1.1478E-41)
            r13 = 13
        L_0x00de:
            int r14 = r12 + 1
            char r12 = r1.charAt(r12)
            if (r12 < r5) goto L_0x00ee
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            int r12 = r12 << r13
            r11 = r11 | r12
            int r13 = r13 + 13
            r12 = r14
            goto L_0x00de
        L_0x00ee:
            int r12 = r12 << r13
            r11 = r11 | r12
            r12 = r14
        L_0x00f1:
            int r13 = r12 + 1
            char r12 = r1.charAt(r12)
            if (r12 < r5) goto L_0x0110
            r12 = r12 & 8191(0x1fff, float:1.1478E-41)
            r14 = 13
        L_0x00fd:
            int r15 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r5) goto L_0x010d
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            int r13 = r13 << r14
            r12 = r12 | r13
            int r14 = r14 + 13
            r13 = r15
            goto L_0x00fd
        L_0x010d:
            int r13 = r13 << r14
            r12 = r12 | r13
            r13 = r15
        L_0x0110:
            int r14 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r5) goto L_0x0131
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            r15 = 13
        L_0x011c:
            int r16 = r14 + 1
            char r14 = r1.charAt(r14)
            if (r14 < r5) goto L_0x012d
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            int r14 = r14 << r15
            r13 = r13 | r14
            int r15 = r15 + 13
            r14 = r16
            goto L_0x011c
        L_0x012d:
            int r14 = r14 << r15
            r13 = r13 | r14
            r14 = r16
        L_0x0131:
            int r15 = r14 + 1
            char r14 = r1.charAt(r14)
            if (r14 < r5) goto L_0x0154
            r14 = r14 & 8191(0x1fff, float:1.1478E-41)
            r16 = 13
        L_0x013d:
            int r17 = r15 + 1
            char r15 = r1.charAt(r15)
            if (r15 < r5) goto L_0x014f
            r15 = r15 & 8191(0x1fff, float:1.1478E-41)
            int r15 = r15 << r16
            r14 = r14 | r15
            int r16 = r16 + 13
            r15 = r17
            goto L_0x013d
        L_0x014f:
            int r15 = r15 << r16
            r14 = r14 | r15
            r15 = r17
        L_0x0154:
            int r16 = r14 + r12
            int r13 = r16 + r13
            int r16 = r4 + r4
            int r16 = r16 + r7
            int[] r7 = new int[r13]
            r17 = r7
            r13 = r9
            r18 = r14
            r7 = r4
            r14 = r10
            r4 = r15
        L_0x0166:
            sun.misc.Unsafe r9 = zzb
            java.lang.Object[] r10 = r0.zze()
            com.google.android.gms.internal.gtm.zzyu r15 = r0.zza()
            java.lang.Class r15 = r15.getClass()
            int r19 = r18 + r12
            int r12 = r11 + r11
            int r11 = r11 * 3
            int[] r11 = new int[r11]
            java.lang.Object[] r12 = new java.lang.Object[r12]
            r22 = r18
            r23 = r19
            r20 = 0
            r21 = 0
        L_0x0186:
            if (r4 >= r2) goto L_0x03ba
            int r24 = r4 + 1
            char r4 = r1.charAt(r4)
            if (r4 < r5) goto L_0x01ae
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r3 = r24
            r24 = 13
        L_0x0196:
            int r25 = r3 + 1
            char r3 = r1.charAt(r3)
            if (r3 < r5) goto L_0x01a8
            r3 = r3 & 8191(0x1fff, float:1.1478E-41)
            int r3 = r3 << r24
            r4 = r4 | r3
            int r24 = r24 + 13
            r3 = r25
            goto L_0x0196
        L_0x01a8:
            int r3 = r3 << r24
            r4 = r4 | r3
            r3 = r25
            goto L_0x01b0
        L_0x01ae:
            r3 = r24
        L_0x01b0:
            int r24 = r3 + 1
            char r3 = r1.charAt(r3)
            if (r3 < r5) goto L_0x01d6
            r3 = r3 & 8191(0x1fff, float:1.1478E-41)
            r8 = r24
            r24 = 13
        L_0x01be:
            int r25 = r8 + 1
            char r8 = r1.charAt(r8)
            if (r8 < r5) goto L_0x01d0
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            int r8 = r8 << r24
            r3 = r3 | r8
            int r24 = r24 + 13
            r8 = r25
            goto L_0x01be
        L_0x01d0:
            int r8 = r8 << r24
            r3 = r3 | r8
            r8 = r25
            goto L_0x01d8
        L_0x01d6:
            r8 = r24
        L_0x01d8:
            r6 = r3 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L_0x01e2
            int r6 = r20 + 1
            r17[r20] = r21
            r20 = r6
        L_0x01e2:
            r6 = r3 & 255(0xff, float:3.57E-43)
            r5 = 51
            if (r6 < r5) goto L_0x0284
            int r5 = r8 + 1
            char r8 = r1.charAt(r8)
            r26 = r2
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r8 < r2) goto L_0x0213
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            r28 = 13
        L_0x01f9:
            int r29 = r5 + 1
            char r5 = r1.charAt(r5)
            if (r5 < r2) goto L_0x020e
            r2 = r5 & 8191(0x1fff, float:1.1478E-41)
            int r2 = r2 << r28
            r8 = r8 | r2
            int r28 = r28 + 13
            r5 = r29
            r2 = 55296(0xd800, float:7.7486E-41)
            goto L_0x01f9
        L_0x020e:
            int r2 = r5 << r28
            r8 = r8 | r2
            r5 = r29
        L_0x0213:
            int r2 = r6 + -51
            r28 = r5
            r5 = 9
            if (r2 == r5) goto L_0x023a
            r5 = 17
            if (r2 != r5) goto L_0x0220
            goto L_0x023a
        L_0x0220:
            r5 = 12
            if (r2 != r5) goto L_0x0247
            int r2 = r0.zzc()
            r5 = 1
            if (r2 == r5) goto L_0x022f
            r2 = r3 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L_0x0247
        L_0x022f:
            int r2 = r21 / 3
            int r2 = r2 + r2
            int r2 = r2 + r5
            int r5 = r16 + 1
            r16 = r10[r16]
            r12[r2] = r16
            goto L_0x0245
        L_0x023a:
            int r2 = r21 / 3
            int r2 = r2 + r2
            r5 = 1
            int r2 = r2 + r5
            int r5 = r16 + 1
            r16 = r10[r16]
            r12[r2] = r16
        L_0x0245:
            r16 = r5
        L_0x0247:
            int r8 = r8 + r8
            r2 = r10[r8]
            boolean r5 = r2 instanceof java.lang.reflect.Field
            if (r5 == 0) goto L_0x0251
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            goto L_0x0259
        L_0x0251:
            java.lang.String r2 = (java.lang.String) r2
            java.lang.reflect.Field r2 = zzH(r15, r2)
            r10[r8] = r2
        L_0x0259:
            r5 = r13
            r29 = r14
            long r13 = r9.objectFieldOffset(r2)
            int r2 = (int) r13
            int r8 = r8 + 1
            r13 = r10[r8]
            boolean r14 = r13 instanceof java.lang.reflect.Field
            if (r14 == 0) goto L_0x026c
            java.lang.reflect.Field r13 = (java.lang.reflect.Field) r13
            goto L_0x0274
        L_0x026c:
            java.lang.String r13 = (java.lang.String) r13
            java.lang.reflect.Field r13 = zzH(r15, r13)
            r10[r8] = r13
        L_0x0274:
            long r13 = r9.objectFieldOffset(r13)
            int r8 = (int) r13
            r27 = r5
            r24 = r8
            r25 = r28
            r8 = 0
            r28 = r1
            goto L_0x0385
        L_0x0284:
            r26 = r2
            r5 = r13
            r29 = r14
            int r2 = r16 + 1
            r13 = r10[r16]
            java.lang.String r13 = (java.lang.String) r13
            java.lang.reflect.Field r13 = zzH(r15, r13)
            r14 = 9
            if (r6 == r14) goto L_0x0306
            r14 = 17
            if (r6 != r14) goto L_0x029d
            goto L_0x0306
        L_0x029d:
            r14 = 27
            if (r6 == r14) goto L_0x02f6
            r14 = 49
            if (r6 != r14) goto L_0x02a6
            goto L_0x02f6
        L_0x02a6:
            r14 = 12
            if (r6 == r14) goto L_0x02de
            r14 = 30
            if (r6 == r14) goto L_0x02de
            r14 = 44
            if (r6 != r14) goto L_0x02b3
            goto L_0x02de
        L_0x02b3:
            r14 = 50
            if (r6 != r14) goto L_0x02da
            int r14 = r22 + 1
            r17[r22] = r21
            int r22 = r21 / 3
            int r27 = r2 + 1
            r2 = r10[r2]
            int r22 = r22 + r22
            r12[r22] = r2
            r2 = r3 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L_0x02d6
            int r22 = r22 + 1
            int r2 = r27 + 1
            r27 = r10[r27]
            r12[r22] = r27
            r27 = r5
            r22 = r14
            goto L_0x02dc
        L_0x02d6:
            r22 = r14
            r2 = r27
        L_0x02da:
            r27 = r5
        L_0x02dc:
            r5 = 1
            goto L_0x0313
        L_0x02de:
            int r14 = r0.zzc()
            r27 = r5
            r5 = 1
            if (r14 == r5) goto L_0x02eb
            r14 = r3 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L_0x0313
        L_0x02eb:
            int r14 = r21 / 3
            int r14 = r14 + r14
            int r14 = r14 + r5
            int r24 = r2 + 1
            r2 = r10[r2]
            r12[r14] = r2
            goto L_0x0303
        L_0x02f6:
            r27 = r5
            r5 = 1
            int r14 = r21 / 3
            int r14 = r14 + r14
            int r14 = r14 + r5
            int r24 = r2 + 1
            r2 = r10[r2]
            r12[r14] = r2
        L_0x0303:
            r2 = r24
            goto L_0x0313
        L_0x0306:
            r27 = r5
            r5 = 1
            int r14 = r21 / 3
            int r14 = r14 + r14
            int r14 = r14 + r5
            java.lang.Class r24 = r13.getType()
            r12[r14] = r24
        L_0x0313:
            long r13 = r9.objectFieldOffset(r13)
            int r14 = (int) r13
            r13 = r3 & 4096(0x1000, float:5.74E-42)
            r24 = 1048575(0xfffff, float:1.469367E-39)
            if (r13 == 0) goto L_0x036e
            r13 = 17
            if (r6 > r13) goto L_0x036e
            int r13 = r8 + 1
            char r8 = r1.charAt(r8)
            r5 = 55296(0xd800, float:7.7486E-41)
            if (r8 < r5) goto L_0x0348
            r8 = r8 & 8191(0x1fff, float:1.1478E-41)
            r24 = 13
        L_0x0332:
            int r25 = r13 + 1
            char r13 = r1.charAt(r13)
            if (r13 < r5) goto L_0x0344
            r13 = r13 & 8191(0x1fff, float:1.1478E-41)
            int r13 = r13 << r24
            r8 = r8 | r13
            int r24 = r24 + 13
            r13 = r25
            goto L_0x0332
        L_0x0344:
            int r13 = r13 << r24
            r8 = r8 | r13
            goto L_0x034a
        L_0x0348:
            r25 = r13
        L_0x034a:
            int r13 = r7 + r7
            int r24 = r8 / 32
            int r13 = r13 + r24
            r5 = r10[r13]
            r28 = r1
            boolean r1 = r5 instanceof java.lang.reflect.Field
            if (r1 == 0) goto L_0x035b
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5
            goto L_0x0363
        L_0x035b:
            java.lang.String r5 = (java.lang.String) r5
            java.lang.reflect.Field r5 = zzH(r15, r5)
            r10[r13] = r5
        L_0x0363:
            r13 = r2
            long r1 = r9.objectFieldOffset(r5)
            int r2 = (int) r1
            int r8 = r8 % 32
            r24 = r2
            goto L_0x0374
        L_0x036e:
            r28 = r1
            r13 = r2
            r25 = r8
            r8 = 0
        L_0x0374:
            r1 = 18
            if (r6 < r1) goto L_0x0382
            r1 = 49
            if (r6 > r1) goto L_0x0382
            int r1 = r23 + 1
            r17[r23] = r14
            r23 = r1
        L_0x0382:
            r16 = r13
            r2 = r14
        L_0x0385:
            int r1 = r21 + 1
            r11[r21] = r4
            int r4 = r1 + 1
            r5 = r3 & 512(0x200, float:7.175E-43)
            if (r5 == 0) goto L_0x0392
            r5 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x0393
        L_0x0392:
            r5 = 0
        L_0x0393:
            r3 = r3 & 256(0x100, float:3.59E-43)
            if (r3 == 0) goto L_0x039a
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x039b
        L_0x039a:
            r3 = 0
        L_0x039b:
            int r6 = r6 << 20
            r3 = r3 | r5
            r3 = r3 | r6
            r2 = r2 | r3
            r11[r1] = r2
            int r21 = r4 + 1
            int r1 = r8 << 20
            r1 = r1 | r24
            r11[r4] = r1
            r4 = r25
            r2 = r26
            r13 = r27
            r1 = r28
            r14 = r29
            r3 = 0
            r5 = 55296(0xd800, float:7.7486E-41)
            goto L_0x0186
        L_0x03ba:
            r27 = r13
            r29 = r14
            com.google.android.gms.internal.gtm.zzyx r1 = new com.google.android.gms.internal.gtm.zzyx
            com.google.android.gms.internal.gtm.zzyu r14 = r0.zza()
            int r15 = r0.zzc()
            r16 = 0
            r9 = r1
            r10 = r11
            r11 = r12
            r12 = r27
            r13 = r29
            r20 = r32
            r21 = r33
            r22 = r34
            r23 = r35
            r24 = r36
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return r1
        L_0x03df:
            com.google.android.gms.internal.gtm.zzzv r0 = (com.google.android.gms.internal.gtm.zzzv) r0
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzyx.zzl(java.lang.Class, com.google.android.gms.internal.gtm.zzyr, com.google.android.gms.internal.gtm.zzza, com.google.android.gms.internal.gtm.zzyi, com.google.android.gms.internal.gtm.zzzy, com.google.android.gms.internal.gtm.zzwu, com.google.android.gms.internal.gtm.zzyp):com.google.android.gms.internal.gtm.zzyx");
    }

    private static double zzn(Object obj, long j10) {
        return ((Double) zzaai.zzf(obj, j10)).doubleValue();
    }

    private static float zzo(Object obj, long j10) {
        return ((Float) zzaai.zzf(obj, j10)).floatValue();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x032f, code lost:
        r4 = r4 + r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x03a0, code lost:
        r6 = r6 + r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x04ae, code lost:
        r3 = r3 + r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x0561, code lost:
        r3 = r3 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x0570, code lost:
        r3 = r3 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:0x0574, code lost:
        r5 = r5 + 3;
        r3 = 1048575;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00f4, code lost:
        r3 = r3 + r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x01b2, code lost:
        r3 = r3 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01c2, code lost:
        r3 = r3 + 8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int zzp(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            sun.misc.Unsafe r2 = zzb
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r5 = 0
            r6 = 0
            r7 = 1048575(0xfffff, float:1.469367E-39)
            r8 = 0
        L_0x000f:
            int[] r9 = r0.zzc
            int r9 = r9.length
            if (r5 >= r9) goto L_0x057b
            int r9 = r0.zzz(r5)
            int[] r10 = r0.zzc
            r11 = r10[r5]
            int r12 = zzy(r9)
            r13 = 17
            r14 = 1
            if (r12 > r13) goto L_0x0038
            int r13 = r5 + 2
            r10 = r10[r13]
            r13 = r10 & r3
            int r10 = r10 >>> 20
            if (r13 == r7) goto L_0x0035
            long r7 = (long) r13
            int r8 = r2.getInt(r1, r7)
            r7 = r13
        L_0x0035:
            int r10 = r14 << r10
            goto L_0x0039
        L_0x0038:
            r10 = 0
        L_0x0039:
            r9 = r9 & r3
            long r3 = (long) r9
            r9 = 63
            switch(r12) {
                case 0: goto L_0x0565;
                case 1: goto L_0x0556;
                case 2: goto L_0x0540;
                case 3: goto L_0x052c;
                case 4: goto L_0x0518;
                case 5: goto L_0x050c;
                case 6: goto L_0x0500;
                case 7: goto L_0x04f2;
                case 8: goto L_0x04c4;
                case 9: goto L_0x04b1;
                case 10: goto L_0x0492;
                case 11: goto L_0x047d;
                case 12: goto L_0x0468;
                case 13: goto L_0x045b;
                case 14: goto L_0x044e;
                case 15: goto L_0x0434;
                case 16: goto L_0x041a;
                case 17: goto L_0x0406;
                case 18: goto L_0x03f8;
                case 19: goto L_0x03ec;
                case 20: goto L_0x03e0;
                case 21: goto L_0x03d4;
                case 22: goto L_0x03c8;
                case 23: goto L_0x03bc;
                case 24: goto L_0x03b0;
                case 25: goto L_0x03a4;
                case 26: goto L_0x0396;
                case 27: goto L_0x0387;
                case 28: goto L_0x037c;
                case 29: goto L_0x0370;
                case 30: goto L_0x0364;
                case 31: goto L_0x0358;
                case 32: goto L_0x034c;
                case 33: goto L_0x0340;
                case 34: goto L_0x0334;
                case 35: goto L_0x0319;
                case 36: goto L_0x0302;
                case 37: goto L_0x02eb;
                case 38: goto L_0x02d4;
                case 39: goto L_0x02bd;
                case 40: goto L_0x02a5;
                case 41: goto L_0x028d;
                case 42: goto L_0x0273;
                case 43: goto L_0x025b;
                case 44: goto L_0x0243;
                case 45: goto L_0x022b;
                case 46: goto L_0x0213;
                case 47: goto L_0x01fb;
                case 48: goto L_0x01e3;
                case 49: goto L_0x01d3;
                case 50: goto L_0x01c6;
                case 51: goto L_0x01b6;
                case 52: goto L_0x01a6;
                case 53: goto L_0x0190;
                case 54: goto L_0x017a;
                case 55: goto L_0x0164;
                case 56: goto L_0x0157;
                case 57: goto L_0x014a;
                case 58: goto L_0x013b;
                case 59: goto L_0x010b;
                case 60: goto L_0x00f7;
                case 61: goto L_0x00d7;
                case 62: goto L_0x00c1;
                case 63: goto L_0x00ab;
                case 64: goto L_0x009d;
                case 65: goto L_0x008f;
                case 66: goto L_0x0074;
                case 67: goto L_0x0058;
                case 68: goto L_0x0042;
                default: goto L_0x0040;
            }
        L_0x0040:
            goto L_0x03a1
        L_0x0042:
            boolean r9 = r0.zzW(r1, r11, r5)
            if (r9 == 0) goto L_0x03a1
            java.lang.Object r3 = r2.getObject(r1, r3)
            com.google.android.gms.internal.gtm.zzyu r3 = (com.google.android.gms.internal.gtm.zzyu) r3
            com.google.android.gms.internal.gtm.zzzh r4 = r0.zzC(r5)
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzy(r11, r3, r4)
            goto L_0x03a0
        L_0x0058:
            boolean r10 = r0.zzW(r1, r11, r5)
            if (r10 == 0) goto L_0x03a1
            long r3 = zzA(r1, r3)
            int r10 = r11 << 3
            long r11 = r3 + r3
            long r3 = r3 >> r9
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r10)
            long r3 = r3 ^ r11
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzE(r3)
            int r9 = r9 + r3
            int r6 = r6 + r9
            goto L_0x03a1
        L_0x0074:
            boolean r9 = r0.zzW(r1, r11, r5)
            if (r9 == 0) goto L_0x03a1
            int r3 = zzq(r1, r3)
            int r4 = r11 << 3
            int r9 = r3 + r3
            int r3 = r3 >> 31
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            r3 = r3 ^ r9
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            goto L_0x0330
        L_0x008f:
            boolean r3 = r0.zzW(r1, r11, r5)
            if (r3 == 0) goto L_0x03a1
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            goto L_0x01c2
        L_0x009d:
            boolean r3 = r0.zzW(r1, r11, r5)
            if (r3 == 0) goto L_0x03a1
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            goto L_0x01b2
        L_0x00ab:
            boolean r9 = r0.zzW(r1, r11, r5)
            if (r9 == 0) goto L_0x03a1
            int r3 = zzq(r1, r3)
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzz(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0330
        L_0x00c1:
            boolean r9 = r0.zzW(r1, r11, r5)
            if (r9 == 0) goto L_0x03a1
            int r3 = zzq(r1, r3)
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0330
        L_0x00d7:
            boolean r9 = r0.zzW(r1, r11, r5)
            if (r9 == 0) goto L_0x03a1
            java.lang.Object r3 = r2.getObject(r1, r3)
            com.google.android.gms.internal.gtm.zzud r3 = (com.google.android.gms.internal.gtm.zzud) r3
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzf
            int r3 = r3.zzd()
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r9 = r9 + r3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
        L_0x00f4:
            int r3 = r3 + r9
            goto L_0x03a0
        L_0x00f7:
            boolean r9 = r0.zzW(r1, r11, r5)
            if (r9 == 0) goto L_0x03a1
            java.lang.Object r3 = r2.getObject(r1, r3)
            com.google.android.gms.internal.gtm.zzzh r4 = r0.zzC(r5)
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzn(r11, r3, r4)
            goto L_0x03a0
        L_0x010b:
            boolean r9 = r0.zzW(r1, r11, r5)
            if (r9 == 0) goto L_0x03a1
            java.lang.Object r3 = r2.getObject(r1, r3)
            boolean r4 = r3 instanceof com.google.android.gms.internal.gtm.zzud
            if (r4 == 0) goto L_0x012d
            com.google.android.gms.internal.gtm.zzud r3 = (com.google.android.gms.internal.gtm.zzud) r3
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzf
            int r3 = r3.zzd()
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r9 = r9 + r3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x00f4
        L_0x012d:
            java.lang.String r3 = (java.lang.String) r3
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzC(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0330
        L_0x013b:
            boolean r3 = r0.zzW(r1, r11, r5)
            if (r3 == 0) goto L_0x03a1
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r3 = r3 + r14
            goto L_0x03a0
        L_0x014a:
            boolean r3 = r0.zzW(r1, r11, r5)
            if (r3 == 0) goto L_0x03a1
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            goto L_0x01b2
        L_0x0157:
            boolean r3 = r0.zzW(r1, r11, r5)
            if (r3 == 0) goto L_0x03a1
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            goto L_0x01c2
        L_0x0164:
            boolean r9 = r0.zzW(r1, r11, r5)
            if (r9 == 0) goto L_0x03a1
            int r3 = zzq(r1, r3)
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzz(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0330
        L_0x017a:
            boolean r9 = r0.zzW(r1, r11, r5)
            if (r9 == 0) goto L_0x03a1
            long r3 = zzA(r1, r3)
            int r9 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzE(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r9)
            goto L_0x0330
        L_0x0190:
            boolean r9 = r0.zzW(r1, r11, r5)
            if (r9 == 0) goto L_0x03a1
            long r3 = zzA(r1, r3)
            int r9 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzE(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r9)
            goto L_0x0330
        L_0x01a6:
            boolean r3 = r0.zzW(r1, r11, r5)
            if (r3 == 0) goto L_0x03a1
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
        L_0x01b2:
            int r3 = r3 + 4
            goto L_0x03a0
        L_0x01b6:
            boolean r3 = r0.zzW(r1, r11, r5)
            if (r3 == 0) goto L_0x03a1
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
        L_0x01c2:
            int r3 = r3 + 8
            goto L_0x03a0
        L_0x01c6:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.lang.Object r4 = r0.zzE(r5)
            com.google.android.gms.internal.gtm.zzyp.zza(r11, r3, r4)
            goto L_0x03a1
        L_0x01d3:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            com.google.android.gms.internal.gtm.zzzh r4 = r0.zzC(r5)
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzi(r11, r3, r4)
            goto L_0x03a0
        L_0x01e3:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzs(r3)
            if (r3 <= 0) goto L_0x03a1
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x032f
        L_0x01fb:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzq(r3)
            if (r3 <= 0) goto L_0x03a1
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x032f
        L_0x0213:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzh(r3)
            if (r3 <= 0) goto L_0x03a1
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x032f
        L_0x022b:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzf(r3)
            if (r3 <= 0) goto L_0x03a1
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x032f
        L_0x0243:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzd(r3)
            if (r3 <= 0) goto L_0x03a1
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x032f
        L_0x025b:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzv(r3)
            if (r3 <= 0) goto L_0x03a1
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x032f
        L_0x0273:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r4 = com.google.android.gms.internal.gtm.zzzj.zza
            int r3 = r3.size()
            if (r3 <= 0) goto L_0x03a1
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x032f
        L_0x028d:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzf(r3)
            if (r3 <= 0) goto L_0x03a1
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x032f
        L_0x02a5:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzh(r3)
            if (r3 <= 0) goto L_0x03a1
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x032f
        L_0x02bd:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzk(r3)
            if (r3 <= 0) goto L_0x03a1
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x032f
        L_0x02d4:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzx(r3)
            if (r3 <= 0) goto L_0x03a1
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x032f
        L_0x02eb:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzm(r3)
            if (r3 <= 0) goto L_0x03a1
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x032f
        L_0x0302:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzf(r3)
            if (r3 <= 0) goto L_0x03a1
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x032f
        L_0x0319:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzh(r3)
            if (r3 <= 0) goto L_0x03a1
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
        L_0x032f:
            int r4 = r4 + r9
        L_0x0330:
            int r4 = r4 + r3
            int r6 = r6 + r4
            goto L_0x03a1
        L_0x0334:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            r9 = 0
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzr(r11, r3, r9)
            goto L_0x03a0
        L_0x0340:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzp(r11, r3, r9)
            goto L_0x03a0
        L_0x034c:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzg(r11, r3, r9)
            goto L_0x03a0
        L_0x0358:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zze(r11, r3, r9)
            goto L_0x03a0
        L_0x0364:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzc(r11, r3, r9)
            goto L_0x03a0
        L_0x0370:
            r9 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzu(r11, r3, r9)
            goto L_0x03a0
        L_0x037c:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzb(r11, r3)
            goto L_0x03a0
        L_0x0387:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            com.google.android.gms.internal.gtm.zzzh r4 = r0.zzC(r5)
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzo(r11, r3, r4)
            goto L_0x03a0
        L_0x0396:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzt(r11, r3)
        L_0x03a0:
            int r6 = r6 + r3
        L_0x03a1:
            r12 = 0
            goto L_0x0574
        L_0x03a4:
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            r12 = 0
            int r3 = com.google.android.gms.internal.gtm.zzzj.zza(r11, r3, r12)
            goto L_0x0403
        L_0x03b0:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zze(r11, r3, r12)
            goto L_0x0403
        L_0x03bc:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzg(r11, r3, r12)
            goto L_0x0403
        L_0x03c8:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzj(r11, r3, r12)
            goto L_0x0403
        L_0x03d4:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzw(r11, r3, r12)
            goto L_0x0403
        L_0x03e0:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzl(r11, r3, r12)
            goto L_0x0403
        L_0x03ec:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zze(r11, r3, r12)
            goto L_0x0403
        L_0x03f8:
            r12 = 0
            java.lang.Object r3 = r2.getObject(r1, r3)
            java.util.List r3 = (java.util.List) r3
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzg(r11, r3, r12)
        L_0x0403:
            int r6 = r6 + r3
            goto L_0x0574
        L_0x0406:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0574
            java.lang.Object r3 = r2.getObject(r1, r3)
            com.google.android.gms.internal.gtm.zzyu r3 = (com.google.android.gms.internal.gtm.zzyu) r3
            com.google.android.gms.internal.gtm.zzzh r4 = r0.zzC(r5)
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzy(r11, r3, r4)
            goto L_0x0403
        L_0x041a:
            r12 = 0
            r10 = r10 & r8
            if (r10 == 0) goto L_0x0574
            long r3 = r2.getLong(r1, r3)
            int r10 = r11 << 3
            long r14 = r3 + r3
            long r3 = r3 >> r9
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r10)
            long r3 = r3 ^ r14
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzE(r3)
            int r9 = r9 + r3
            int r6 = r6 + r9
            goto L_0x0574
        L_0x0434:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0574
            int r3 = r2.getInt(r1, r3)
            int r4 = r11 << 3
            int r9 = r3 + r3
            int r3 = r3 >> 31
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            r3 = r3 ^ r9
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            goto L_0x0553
        L_0x044e:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0574
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            goto L_0x0570
        L_0x045b:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0574
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            goto L_0x0561
        L_0x0468:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0574
            int r3 = r2.getInt(r1, r3)
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzz(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0553
        L_0x047d:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0574
            int r3 = r2.getInt(r1, r3)
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0553
        L_0x0492:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0574
            java.lang.Object r3 = r2.getObject(r1, r3)
            com.google.android.gms.internal.gtm.zzud r3 = (com.google.android.gms.internal.gtm.zzud) r3
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzf
            int r3 = r3.zzd()
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r9 = r9 + r3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
        L_0x04ae:
            int r3 = r3 + r9
            goto L_0x0403
        L_0x04b1:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0574
            java.lang.Object r3 = r2.getObject(r1, r3)
            com.google.android.gms.internal.gtm.zzzh r4 = r0.zzC(r5)
            int r3 = com.google.android.gms.internal.gtm.zzzj.zzn(r11, r3, r4)
            goto L_0x0403
        L_0x04c4:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0574
            java.lang.Object r3 = r2.getObject(r1, r3)
            boolean r4 = r3 instanceof com.google.android.gms.internal.gtm.zzud
            if (r4 == 0) goto L_0x04e5
            com.google.android.gms.internal.gtm.zzud r3 = (com.google.android.gms.internal.gtm.zzud) r3
            int r4 = r11 << 3
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzf
            int r3 = r3.zzd()
            int r9 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r9 = r9 + r3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x04ae
        L_0x04e5:
            java.lang.String r3 = (java.lang.String) r3
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzC(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0553
        L_0x04f2:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0574
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            int r3 = r3 + r14
            goto L_0x0403
        L_0x0500:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0574
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            goto L_0x0561
        L_0x050c:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0574
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
            goto L_0x0570
        L_0x0518:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0574
            int r3 = r2.getInt(r1, r3)
            int r4 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzz(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0553
        L_0x052c:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0574
            long r3 = r2.getLong(r1, r3)
            int r9 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzE(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r9)
            goto L_0x0553
        L_0x0540:
            r12 = 0
            r9 = r8 & r10
            if (r9 == 0) goto L_0x0574
            long r3 = r2.getLong(r1, r3)
            int r9 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzE(r3)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r9)
        L_0x0553:
            int r4 = r4 + r3
            int r6 = r6 + r4
            goto L_0x0574
        L_0x0556:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0574
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
        L_0x0561:
            int r3 = r3 + 4
            goto L_0x0403
        L_0x0565:
            r12 = 0
            r3 = r8 & r10
            if (r3 == 0) goto L_0x0574
            int r3 = r11 << 3
            int r3 = com.google.android.gms.internal.gtm.zzuq.zzD(r3)
        L_0x0570:
            int r3 = r3 + 8
            goto L_0x0403
        L_0x0574:
            int r5 = r5 + 3
            r3 = 1048575(0xfffff, float:1.469367E-39)
            goto L_0x000f
        L_0x057b:
            r12 = 0
            com.google.android.gms.internal.gtm.zzzy r2 = r0.zzn
            java.lang.Object r3 = r2.zzd(r1)
            int r2 = r2.zza(r3)
            int r6 = r6 + r2
            boolean r2 = r0.zzh
            if (r2 == 0) goto L_0x05d9
            com.google.android.gms.internal.gtm.zzwu r2 = r0.zzo
            com.google.android.gms.internal.gtm.zzwy r1 = r2.zzb(r1)
            r4 = 0
        L_0x0592:
            com.google.android.gms.internal.gtm.zzzu r2 = r1.zza
            int r2 = r2.zzb()
            if (r4 >= r2) goto L_0x05b2
            com.google.android.gms.internal.gtm.zzzu r2 = r1.zza
            java.util.Map$Entry r2 = r2.zzg(r4)
            java.lang.Object r3 = r2.getKey()
            com.google.android.gms.internal.gtm.zzwx r3 = (com.google.android.gms.internal.gtm.zzwx) r3
            java.lang.Object r2 = r2.getValue()
            int r2 = com.google.android.gms.internal.gtm.zzwy.zzb(r3, r2)
            int r12 = r12 + r2
            int r4 = r4 + 1
            goto L_0x0592
        L_0x05b2:
            com.google.android.gms.internal.gtm.zzzu r1 = r1.zza
            java.lang.Iterable r1 = r1.zzc()
            java.util.Iterator r1 = r1.iterator()
        L_0x05bc:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x05d8
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            com.google.android.gms.internal.gtm.zzwx r3 = (com.google.android.gms.internal.gtm.zzwx) r3
            java.lang.Object r2 = r2.getValue()
            int r2 = com.google.android.gms.internal.gtm.zzwy.zzb(r3, r2)
            int r12 = r12 + r2
            goto L_0x05bc
        L_0x05d8:
            int r6 = r6 + r12
        L_0x05d9:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzyx.zzp(java.lang.Object):int");
    }

    private static int zzq(Object obj, long j10) {
        return ((Integer) zzaai.zzf(obj, j10)).intValue();
    }

    private final int zzr(Object obj, byte[] bArr, int i10, int i11, int i12, long j10, zztp zztp) throws IOException {
        Unsafe unsafe = zzb;
        Object zzE = zzE(i12);
        Object object = unsafe.getObject(obj, j10);
        if (zzyp.zzb(object)) {
            zzyo zzb2 = zzyo.zza().zzb();
            zzyp.zzc(zzb2, object);
            unsafe.putObject(obj, j10, zzb2);
        }
        zzyn zzyn = (zzyn) zzE;
        throw null;
    }

    private final int zzs(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, zztp zztp) throws IOException {
        Object obj2 = obj;
        byte[] bArr2 = bArr;
        int i18 = i10;
        int i19 = i12;
        int i20 = i13;
        int i21 = i14;
        long j11 = j10;
        int i22 = i17;
        zztp zztp2 = zztp;
        Unsafe unsafe = zzb;
        long j12 = (long) (this.zzc[i22 + 2] & 1048575);
        switch (i16) {
            case 51:
                if (i21 == 1) {
                    unsafe.putObject(obj2, j11, Double.valueOf(Double.longBitsToDouble(zztq.zzq(bArr, i10))));
                    int i23 = i18 + 8;
                    unsafe.putInt(obj2, j12, i20);
                    return i23;
                }
                break;
            case 52:
                if (i21 == 5) {
                    unsafe.putObject(obj2, j11, Float.valueOf(Float.intBitsToFloat(zztq.zzb(bArr, i10))));
                    int i24 = i18 + 4;
                    unsafe.putInt(obj2, j12, i20);
                    return i24;
                }
                break;
            case 53:
            case 54:
                if (i21 == 0) {
                    int zzm2 = zztq.zzm(bArr2, i18, zztp2);
                    unsafe.putObject(obj2, j11, Long.valueOf(zztp2.zzb));
                    unsafe.putInt(obj2, j12, i20);
                    return zzm2;
                }
                break;
            case 55:
            case 62:
                if (i21 == 0) {
                    int zzj2 = zztq.zzj(bArr2, i18, zztp2);
                    unsafe.putObject(obj2, j11, Integer.valueOf(zztp2.zza));
                    unsafe.putInt(obj2, j12, i20);
                    return zzj2;
                }
                break;
            case 56:
            case 65:
                if (i21 == 1) {
                    unsafe.putObject(obj2, j11, Long.valueOf(zztq.zzq(bArr, i10)));
                    int i25 = i18 + 8;
                    unsafe.putInt(obj2, j12, i20);
                    return i25;
                }
                break;
            case 57:
            case 64:
                if (i21 == 5) {
                    unsafe.putObject(obj2, j11, Integer.valueOf(zztq.zzb(bArr, i10)));
                    int i26 = i18 + 4;
                    unsafe.putInt(obj2, j12, i20);
                    return i26;
                }
                break;
            case 58:
                if (i21 == 0) {
                    int zzm3 = zztq.zzm(bArr2, i18, zztp2);
                    unsafe.putObject(obj2, j11, Boolean.valueOf(zztp2.zzb != 0));
                    unsafe.putInt(obj2, j12, i20);
                    return zzm3;
                }
                break;
            case 59:
                if (i21 == 2) {
                    int zzj3 = zztq.zzj(bArr2, i18, zztp2);
                    int i27 = zztp2.zza;
                    if (i27 == 0) {
                        unsafe.putObject(obj2, j11, "");
                    } else if ((i15 & 536870912) == 0 || zzaan.zzf(bArr2, zzj3, zzj3 + i27)) {
                        unsafe.putObject(obj2, j11, new String(bArr2, zzj3, i27, zzxs.zzb));
                        zzj3 += i27;
                    } else {
                        throw zzxu.zzd();
                    }
                    unsafe.putInt(obj2, j12, i20);
                    return zzj3;
                }
                break;
            case 60:
                if (i21 == 2) {
                    Object zzG = zzG(obj2, i20, i22);
                    int zzo2 = zztq.zzo(zzG, zzC(i22), bArr, i10, i11, zztp);
                    zzP(obj2, i20, i22, zzG);
                    return zzo2;
                }
                break;
            case 61:
                if (i21 == 2) {
                    int zza2 = zztq.zza(bArr2, i18, zztp2);
                    unsafe.putObject(obj2, j11, zztp2.zzc);
                    unsafe.putInt(obj2, j12, i20);
                    return zza2;
                }
                break;
            case 63:
                if (i21 == 0) {
                    int zzj4 = zztq.zzj(bArr2, i18, zztp2);
                    int i28 = zztp2.zza;
                    zzxn zzB = zzB(i22);
                    if (zzB == null || zzB.zza(i28)) {
                        unsafe.putObject(obj2, j11, Integer.valueOf(i28));
                        unsafe.putInt(obj2, j12, i20);
                    } else {
                        zzd(obj).zzj(i19, Long.valueOf((long) i28));
                    }
                    return zzj4;
                }
                break;
            case 66:
                if (i21 == 0) {
                    int zzj5 = zztq.zzj(bArr2, i18, zztp2);
                    unsafe.putObject(obj2, j11, Integer.valueOf(zzuj.zzF(zztp2.zza)));
                    unsafe.putInt(obj2, j12, i20);
                    return zzj5;
                }
                break;
            case 67:
                if (i21 == 0) {
                    int zzm4 = zztq.zzm(bArr2, i18, zztp2);
                    unsafe.putObject(obj2, j11, Long.valueOf(zzuj.zzG(zztp2.zzb)));
                    unsafe.putInt(obj2, j12, i20);
                    return zzm4;
                }
                break;
            case 68:
                if (i21 == 3) {
                    Object zzG2 = zzG(obj2, i20, i22);
                    int zzn2 = zztq.zzn(zzG2, zzC(i22), bArr, i10, i11, (i19 & -8) | 4, zztp);
                    zzP(obj2, i20, i22, zzG2);
                    return zzn2;
                }
                break;
        }
        return i18;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:282:?, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:283:?, code lost:
        return r2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0214  */
    /* JADX WARNING: Removed duplicated region for block: B:244:0x017a A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:248:0x0443 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:253:0x0443 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x014b  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01c6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int zzt(java.lang.Object r16, byte[] r17, int r18, int r19, int r20, int r21, int r22, int r23, long r24, int r26, long r27, com.google.android.gms.internal.gtm.zztp r29) throws java.io.IOException {
        /*
            r15 = this;
            r0 = r15
            r1 = r16
            r3 = r17
            r4 = r18
            r5 = r19
            r2 = r20
            r6 = r22
            r8 = r23
            r9 = r27
            r7 = r29
            sun.misc.Unsafe r11 = zzb
            java.lang.Object r12 = r11.getObject(r1, r9)
            com.google.android.gms.internal.gtm.zzxr r12 = (com.google.android.gms.internal.gtm.zzxr) r12
            boolean r13 = r12.zzc()
            if (r13 != 0) goto L_0x0032
            int r13 = r12.size()
            if (r13 != 0) goto L_0x002a
            r13 = 10
            goto L_0x002b
        L_0x002a:
            int r13 = r13 + r13
        L_0x002b:
            com.google.android.gms.internal.gtm.zzxr r12 = r12.zzd(r13)
            r11.putObject(r1, r9, r12)
        L_0x0032:
            r9 = 5
            r10 = 0
            r13 = 1
            r14 = 2
            switch(r26) {
                case 18: goto L_0x03d5;
                case 19: goto L_0x0388;
                case 20: goto L_0x0345;
                case 21: goto L_0x0345;
                case 22: goto L_0x032c;
                case 23: goto L_0x02eb;
                case 24: goto L_0x02aa;
                case 25: goto L_0x0251;
                case 26: goto L_0x019e;
                case 27: goto L_0x0185;
                case 28: goto L_0x012b;
                case 29: goto L_0x032c;
                case 30: goto L_0x00fa;
                case 31: goto L_0x02aa;
                case 32: goto L_0x02eb;
                case 33: goto L_0x00ab;
                case 34: goto L_0x005c;
                case 35: goto L_0x03d5;
                case 36: goto L_0x0388;
                case 37: goto L_0x0345;
                case 38: goto L_0x0345;
                case 39: goto L_0x032c;
                case 40: goto L_0x02eb;
                case 41: goto L_0x02aa;
                case 42: goto L_0x0251;
                case 43: goto L_0x032c;
                case 44: goto L_0x00fa;
                case 45: goto L_0x02aa;
                case 46: goto L_0x02eb;
                case 47: goto L_0x00ab;
                case 48: goto L_0x005c;
                default: goto L_0x003a;
            }
        L_0x003a:
            r1 = 3
            if (r6 != r1) goto L_0x0443
            com.google.android.gms.internal.gtm.zzzh r1 = r15.zzC(r8)
            r6 = r2 & -8
            r6 = r6 | 4
            r21 = r1
            r22 = r17
            r23 = r18
            r24 = r19
            r25 = r6
            r26 = r29
            int r4 = com.google.android.gms.internal.gtm.zztq.zzc(r21, r22, r23, r24, r25, r26)
            java.lang.Object r8 = r7.zzc
            r12.add(r8)
            goto L_0x0421
        L_0x005c:
            if (r6 != r14) goto L_0x0080
            com.google.android.gms.internal.gtm.zzyj r12 = (com.google.android.gms.internal.gtm.zzyj) r12
            int r1 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x0067:
            if (r1 >= r2) goto L_0x0077
            int r1 = com.google.android.gms.internal.gtm.zztq.zzm(r3, r1, r7)
            long r4 = r7.zzb
            long r4 = com.google.android.gms.internal.gtm.zzuj.zzG(r4)
            r12.zzf(r4)
            goto L_0x0067
        L_0x0077:
            if (r1 != r2) goto L_0x007b
            goto L_0x0444
        L_0x007b:
            com.google.android.gms.internal.gtm.zzxu r1 = com.google.android.gms.internal.gtm.zzxu.zzj()
            throw r1
        L_0x0080:
            if (r6 != 0) goto L_0x0443
            com.google.android.gms.internal.gtm.zzyj r12 = (com.google.android.gms.internal.gtm.zzyj) r12
            int r1 = com.google.android.gms.internal.gtm.zztq.zzm(r3, r4, r7)
            long r8 = r7.zzb
            long r8 = com.google.android.gms.internal.gtm.zzuj.zzG(r8)
            r12.zzf(r8)
        L_0x0091:
            if (r1 >= r5) goto L_0x00aa
            int r4 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x009c
            goto L_0x00aa
        L_0x009c:
            int r1 = com.google.android.gms.internal.gtm.zztq.zzm(r3, r4, r7)
            long r8 = r7.zzb
            long r8 = com.google.android.gms.internal.gtm.zzuj.zzG(r8)
            r12.zzf(r8)
            goto L_0x0091
        L_0x00aa:
            return r1
        L_0x00ab:
            if (r6 != r14) goto L_0x00cf
            com.google.android.gms.internal.gtm.zzxk r12 = (com.google.android.gms.internal.gtm.zzxk) r12
            int r1 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x00b6:
            if (r1 >= r2) goto L_0x00c6
            int r1 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r1, r7)
            int r4 = r7.zza
            int r4 = com.google.android.gms.internal.gtm.zzuj.zzF(r4)
            r12.zzh(r4)
            goto L_0x00b6
        L_0x00c6:
            if (r1 != r2) goto L_0x00ca
            goto L_0x0444
        L_0x00ca:
            com.google.android.gms.internal.gtm.zzxu r1 = com.google.android.gms.internal.gtm.zzxu.zzj()
            throw r1
        L_0x00cf:
            if (r6 != 0) goto L_0x0443
            com.google.android.gms.internal.gtm.zzxk r12 = (com.google.android.gms.internal.gtm.zzxk) r12
            int r1 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r4, r7)
            int r4 = r7.zza
            int r4 = com.google.android.gms.internal.gtm.zzuj.zzF(r4)
            r12.zzh(r4)
        L_0x00e0:
            if (r1 >= r5) goto L_0x00f9
            int r4 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x00eb
            goto L_0x00f9
        L_0x00eb:
            int r1 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r4, r7)
            int r4 = r7.zza
            int r4 = com.google.android.gms.internal.gtm.zzuj.zzF(r4)
            r12.zzh(r4)
            goto L_0x00e0
        L_0x00f9:
            return r1
        L_0x00fa:
            if (r6 != r14) goto L_0x0101
            int r2 = com.google.android.gms.internal.gtm.zztq.zzf(r3, r4, r12, r7)
            goto L_0x0112
        L_0x0101:
            if (r6 != 0) goto L_0x0443
            r2 = r20
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r12
            r7 = r29
            int r2 = com.google.android.gms.internal.gtm.zztq.zzl(r2, r3, r4, r5, r6, r7)
        L_0x0112:
            com.google.android.gms.internal.gtm.zzxn r3 = r15.zzB(r8)
            r4 = 0
            com.google.android.gms.internal.gtm.zzzy r5 = r0.zzn
            r22 = r16
            r23 = r21
            r24 = r12
            r25 = r3
            r26 = r4
            r27 = r5
            com.google.android.gms.internal.gtm.zzzj.zzA(r22, r23, r24, r25, r26, r27)
        L_0x0128:
            r1 = r2
            goto L_0x0444
        L_0x012b:
            if (r6 != r14) goto L_0x0443
            int r1 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r4, r7)
            int r4 = r7.zza
            if (r4 < 0) goto L_0x0180
            int r6 = r3.length
            int r6 = r6 - r1
            if (r4 > r6) goto L_0x017b
            if (r4 != 0) goto L_0x0141
            com.google.android.gms.internal.gtm.zzud r4 = com.google.android.gms.internal.gtm.zzud.zzb
            r12.add(r4)
            goto L_0x0149
        L_0x0141:
            com.google.android.gms.internal.gtm.zzud r6 = com.google.android.gms.internal.gtm.zzud.zzl(r3, r1, r4)
            r12.add(r6)
        L_0x0148:
            int r1 = r1 + r4
        L_0x0149:
            if (r1 >= r5) goto L_0x017a
            int r4 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x0154
            goto L_0x017a
        L_0x0154:
            int r1 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r4, r7)
            int r4 = r7.zza
            if (r4 < 0) goto L_0x0175
            int r6 = r3.length
            int r6 = r6 - r1
            if (r4 > r6) goto L_0x0170
            if (r4 != 0) goto L_0x0168
            com.google.android.gms.internal.gtm.zzud r4 = com.google.android.gms.internal.gtm.zzud.zzb
            r12.add(r4)
            goto L_0x0149
        L_0x0168:
            com.google.android.gms.internal.gtm.zzud r6 = com.google.android.gms.internal.gtm.zzud.zzl(r3, r1, r4)
            r12.add(r6)
            goto L_0x0148
        L_0x0170:
            com.google.android.gms.internal.gtm.zzxu r1 = com.google.android.gms.internal.gtm.zzxu.zzj()
            throw r1
        L_0x0175:
            com.google.android.gms.internal.gtm.zzxu r1 = com.google.android.gms.internal.gtm.zzxu.zzf()
            throw r1
        L_0x017a:
            return r1
        L_0x017b:
            com.google.android.gms.internal.gtm.zzxu r1 = com.google.android.gms.internal.gtm.zzxu.zzj()
            throw r1
        L_0x0180:
            com.google.android.gms.internal.gtm.zzxu r1 = com.google.android.gms.internal.gtm.zzxu.zzf()
            throw r1
        L_0x0185:
            if (r6 != r14) goto L_0x0443
            com.google.android.gms.internal.gtm.zzzh r1 = r15.zzC(r8)
            r21 = r1
            r22 = r20
            r23 = r17
            r24 = r18
            r25 = r19
            r26 = r12
            r27 = r29
            int r1 = com.google.android.gms.internal.gtm.zztq.zze(r21, r22, r23, r24, r25, r26, r27)
            return r1
        L_0x019e:
            if (r6 != r14) goto L_0x0443
            r8 = 536870912(0x20000000, double:2.652494739E-315)
            long r8 = r24 & r8
            java.lang.String r1 = ""
            int r6 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r6 != 0) goto L_0x01f1
            int r4 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r4, r7)
            int r6 = r7.zza
            if (r6 < 0) goto L_0x01ec
            if (r6 != 0) goto L_0x01b9
            r12.add(r1)
            goto L_0x01c4
        L_0x01b9:
            java.lang.String r8 = new java.lang.String
            java.nio.charset.Charset r9 = com.google.android.gms.internal.gtm.zzxs.zzb
            r8.<init>(r3, r4, r6, r9)
            r12.add(r8)
        L_0x01c3:
            int r4 = r4 + r6
        L_0x01c4:
            if (r4 >= r5) goto L_0x0443
            int r6 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r4, r7)
            int r8 = r7.zza
            if (r2 != r8) goto L_0x0443
            int r4 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r6, r7)
            int r6 = r7.zza
            if (r6 < 0) goto L_0x01e7
            if (r6 != 0) goto L_0x01dc
            r12.add(r1)
            goto L_0x01c4
        L_0x01dc:
            java.lang.String r8 = new java.lang.String
            java.nio.charset.Charset r9 = com.google.android.gms.internal.gtm.zzxs.zzb
            r8.<init>(r3, r4, r6, r9)
            r12.add(r8)
            goto L_0x01c3
        L_0x01e7:
            com.google.android.gms.internal.gtm.zzxu r1 = com.google.android.gms.internal.gtm.zzxu.zzf()
            throw r1
        L_0x01ec:
            com.google.android.gms.internal.gtm.zzxu r1 = com.google.android.gms.internal.gtm.zzxu.zzf()
            throw r1
        L_0x01f1:
            int r4 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r4, r7)
            int r6 = r7.zza
            if (r6 < 0) goto L_0x024c
            if (r6 != 0) goto L_0x01ff
            r12.add(r1)
            goto L_0x0212
        L_0x01ff:
            int r8 = r4 + r6
            boolean r9 = com.google.android.gms.internal.gtm.zzaan.zzf(r3, r4, r8)
            if (r9 == 0) goto L_0x0247
            java.lang.String r9 = new java.lang.String
            java.nio.charset.Charset r10 = com.google.android.gms.internal.gtm.zzxs.zzb
            r9.<init>(r3, r4, r6, r10)
            r12.add(r9)
        L_0x0211:
            r4 = r8
        L_0x0212:
            if (r4 >= r5) goto L_0x0443
            int r6 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r4, r7)
            int r8 = r7.zza
            if (r2 != r8) goto L_0x0443
            int r4 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r6, r7)
            int r6 = r7.zza
            if (r6 < 0) goto L_0x0242
            if (r6 != 0) goto L_0x022a
            r12.add(r1)
            goto L_0x0212
        L_0x022a:
            int r8 = r4 + r6
            boolean r9 = com.google.android.gms.internal.gtm.zzaan.zzf(r3, r4, r8)
            if (r9 == 0) goto L_0x023d
            java.lang.String r9 = new java.lang.String
            java.nio.charset.Charset r10 = com.google.android.gms.internal.gtm.zzxs.zzb
            r9.<init>(r3, r4, r6, r10)
            r12.add(r9)
            goto L_0x0211
        L_0x023d:
            com.google.android.gms.internal.gtm.zzxu r1 = com.google.android.gms.internal.gtm.zzxu.zzd()
            throw r1
        L_0x0242:
            com.google.android.gms.internal.gtm.zzxu r1 = com.google.android.gms.internal.gtm.zzxu.zzf()
            throw r1
        L_0x0247:
            com.google.android.gms.internal.gtm.zzxu r1 = com.google.android.gms.internal.gtm.zzxu.zzd()
            throw r1
        L_0x024c:
            com.google.android.gms.internal.gtm.zzxu r1 = com.google.android.gms.internal.gtm.zzxu.zzf()
            throw r1
        L_0x0251:
            r1 = 0
            if (r6 != r14) goto L_0x0279
            com.google.android.gms.internal.gtm.zzts r12 = (com.google.android.gms.internal.gtm.zzts) r12
            int r2 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r4, r7)
            int r4 = r7.zza
            int r4 = r4 + r2
        L_0x025d:
            if (r2 >= r4) goto L_0x0270
            int r2 = com.google.android.gms.internal.gtm.zztq.zzm(r3, r2, r7)
            long r5 = r7.zzb
            int r8 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r8 == 0) goto L_0x026b
            r5 = 1
            goto L_0x026c
        L_0x026b:
            r5 = 0
        L_0x026c:
            r12.zze(r5)
            goto L_0x025d
        L_0x0270:
            if (r2 != r4) goto L_0x0274
            goto L_0x0128
        L_0x0274:
            com.google.android.gms.internal.gtm.zzxu r1 = com.google.android.gms.internal.gtm.zzxu.zzj()
            throw r1
        L_0x0279:
            if (r6 != 0) goto L_0x0443
            com.google.android.gms.internal.gtm.zzts r12 = (com.google.android.gms.internal.gtm.zzts) r12
            int r4 = com.google.android.gms.internal.gtm.zztq.zzm(r3, r4, r7)
            long r8 = r7.zzb
            int r6 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r6 == 0) goto L_0x0289
            r6 = 1
            goto L_0x028a
        L_0x0289:
            r6 = 0
        L_0x028a:
            r12.zze(r6)
        L_0x028d:
            if (r4 >= r5) goto L_0x02a9
            int r6 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r4, r7)
            int r8 = r7.zza
            if (r2 == r8) goto L_0x0298
            goto L_0x02a9
        L_0x0298:
            int r4 = com.google.android.gms.internal.gtm.zztq.zzm(r3, r6, r7)
            long r8 = r7.zzb
            int r6 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r6 == 0) goto L_0x02a4
            r6 = 1
            goto L_0x02a5
        L_0x02a4:
            r6 = 0
        L_0x02a5:
            r12.zze(r6)
            goto L_0x028d
        L_0x02a9:
            return r4
        L_0x02aa:
            if (r6 != r14) goto L_0x02ca
            com.google.android.gms.internal.gtm.zzxk r12 = (com.google.android.gms.internal.gtm.zzxk) r12
            int r1 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x02b5:
            if (r1 >= r2) goto L_0x02c1
            int r4 = com.google.android.gms.internal.gtm.zztq.zzb(r3, r1)
            r12.zzh(r4)
            int r1 = r1 + 4
            goto L_0x02b5
        L_0x02c1:
            if (r1 != r2) goto L_0x02c5
            goto L_0x0444
        L_0x02c5:
            com.google.android.gms.internal.gtm.zzxu r1 = com.google.android.gms.internal.gtm.zzxu.zzj()
            throw r1
        L_0x02ca:
            if (r6 != r9) goto L_0x0443
            com.google.android.gms.internal.gtm.zzxk r12 = (com.google.android.gms.internal.gtm.zzxk) r12
            int r1 = com.google.android.gms.internal.gtm.zztq.zzb(r17, r18)
            r12.zzh(r1)
        L_0x02d5:
            int r1 = r4 + 4
            if (r1 >= r5) goto L_0x02ea
            int r4 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x02e2
            goto L_0x02ea
        L_0x02e2:
            int r1 = com.google.android.gms.internal.gtm.zztq.zzb(r3, r4)
            r12.zzh(r1)
            goto L_0x02d5
        L_0x02ea:
            return r1
        L_0x02eb:
            if (r6 != r14) goto L_0x030b
            com.google.android.gms.internal.gtm.zzyj r12 = (com.google.android.gms.internal.gtm.zzyj) r12
            int r1 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x02f6:
            if (r1 >= r2) goto L_0x0302
            long r4 = com.google.android.gms.internal.gtm.zztq.zzq(r3, r1)
            r12.zzf(r4)
            int r1 = r1 + 8
            goto L_0x02f6
        L_0x0302:
            if (r1 != r2) goto L_0x0306
            goto L_0x0444
        L_0x0306:
            com.google.android.gms.internal.gtm.zzxu r1 = com.google.android.gms.internal.gtm.zzxu.zzj()
            throw r1
        L_0x030b:
            if (r6 != r13) goto L_0x0443
            com.google.android.gms.internal.gtm.zzyj r12 = (com.google.android.gms.internal.gtm.zzyj) r12
            long r8 = com.google.android.gms.internal.gtm.zztq.zzq(r17, r18)
            r12.zzf(r8)
        L_0x0316:
            int r1 = r4 + 8
            if (r1 >= r5) goto L_0x032b
            int r4 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x0323
            goto L_0x032b
        L_0x0323:
            long r8 = com.google.android.gms.internal.gtm.zztq.zzq(r3, r4)
            r12.zzf(r8)
            goto L_0x0316
        L_0x032b:
            return r1
        L_0x032c:
            if (r6 != r14) goto L_0x0334
            int r1 = com.google.android.gms.internal.gtm.zztq.zzf(r3, r4, r12, r7)
            goto L_0x0444
        L_0x0334:
            if (r6 != 0) goto L_0x0443
            r21 = r17
            r22 = r18
            r23 = r19
            r24 = r12
            r25 = r29
            int r1 = com.google.android.gms.internal.gtm.zztq.zzl(r20, r21, r22, r23, r24, r25)
            return r1
        L_0x0345:
            if (r6 != r14) goto L_0x0365
            com.google.android.gms.internal.gtm.zzyj r12 = (com.google.android.gms.internal.gtm.zzyj) r12
            int r1 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x0350:
            if (r1 >= r2) goto L_0x035c
            int r1 = com.google.android.gms.internal.gtm.zztq.zzm(r3, r1, r7)
            long r4 = r7.zzb
            r12.zzf(r4)
            goto L_0x0350
        L_0x035c:
            if (r1 != r2) goto L_0x0360
            goto L_0x0444
        L_0x0360:
            com.google.android.gms.internal.gtm.zzxu r1 = com.google.android.gms.internal.gtm.zzxu.zzj()
            throw r1
        L_0x0365:
            if (r6 != 0) goto L_0x0443
            com.google.android.gms.internal.gtm.zzyj r12 = (com.google.android.gms.internal.gtm.zzyj) r12
            int r1 = com.google.android.gms.internal.gtm.zztq.zzm(r3, r4, r7)
            long r8 = r7.zzb
            r12.zzf(r8)
        L_0x0372:
            if (r1 >= r5) goto L_0x0387
            int r4 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x037d
            goto L_0x0387
        L_0x037d:
            int r1 = com.google.android.gms.internal.gtm.zztq.zzm(r3, r4, r7)
            long r8 = r7.zzb
            r12.zzf(r8)
            goto L_0x0372
        L_0x0387:
            return r1
        L_0x0388:
            if (r6 != r14) goto L_0x03ac
            com.google.android.gms.internal.gtm.zzxa r12 = (com.google.android.gms.internal.gtm.zzxa) r12
            int r1 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x0393:
            if (r1 >= r2) goto L_0x03a3
            int r4 = com.google.android.gms.internal.gtm.zztq.zzb(r3, r1)
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r12.zze(r4)
            int r1 = r1 + 4
            goto L_0x0393
        L_0x03a3:
            if (r1 != r2) goto L_0x03a7
            goto L_0x0444
        L_0x03a7:
            com.google.android.gms.internal.gtm.zzxu r1 = com.google.android.gms.internal.gtm.zzxu.zzj()
            throw r1
        L_0x03ac:
            if (r6 != r9) goto L_0x0443
            com.google.android.gms.internal.gtm.zzxa r12 = (com.google.android.gms.internal.gtm.zzxa) r12
            int r1 = com.google.android.gms.internal.gtm.zztq.zzb(r17, r18)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r12.zze(r1)
        L_0x03bb:
            int r1 = r4 + 4
            if (r1 >= r5) goto L_0x03d4
            int r4 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x03c8
            goto L_0x03d4
        L_0x03c8:
            int r1 = com.google.android.gms.internal.gtm.zztq.zzb(r3, r4)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r12.zze(r1)
            goto L_0x03bb
        L_0x03d4:
            return r1
        L_0x03d5:
            if (r6 != r14) goto L_0x03f8
            com.google.android.gms.internal.gtm.zzwq r12 = (com.google.android.gms.internal.gtm.zzwq) r12
            int r1 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r4, r7)
            int r2 = r7.zza
            int r2 = r2 + r1
        L_0x03e0:
            if (r1 >= r2) goto L_0x03f0
            long r4 = com.google.android.gms.internal.gtm.zztq.zzq(r3, r1)
            double r4 = java.lang.Double.longBitsToDouble(r4)
            r12.zze(r4)
            int r1 = r1 + 8
            goto L_0x03e0
        L_0x03f0:
            if (r1 != r2) goto L_0x03f3
            goto L_0x0444
        L_0x03f3:
            com.google.android.gms.internal.gtm.zzxu r1 = com.google.android.gms.internal.gtm.zzxu.zzj()
            throw r1
        L_0x03f8:
            if (r6 != r13) goto L_0x0443
            com.google.android.gms.internal.gtm.zzwq r12 = (com.google.android.gms.internal.gtm.zzwq) r12
            long r8 = com.google.android.gms.internal.gtm.zztq.zzq(r17, r18)
            double r8 = java.lang.Double.longBitsToDouble(r8)
            r12.zze(r8)
        L_0x0407:
            int r1 = r4 + 8
            if (r1 >= r5) goto L_0x0420
            int r4 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r1, r7)
            int r6 = r7.zza
            if (r2 == r6) goto L_0x0414
            goto L_0x0420
        L_0x0414:
            long r8 = com.google.android.gms.internal.gtm.zztq.zzq(r3, r4)
            double r8 = java.lang.Double.longBitsToDouble(r8)
            r12.zze(r8)
            goto L_0x0407
        L_0x0420:
            return r1
        L_0x0421:
            if (r4 >= r5) goto L_0x0442
            int r8 = com.google.android.gms.internal.gtm.zztq.zzj(r3, r4, r7)
            int r9 = r7.zza
            if (r2 == r9) goto L_0x042c
            goto L_0x0442
        L_0x042c:
            r21 = r1
            r22 = r17
            r23 = r8
            r24 = r19
            r25 = r6
            r26 = r29
            int r4 = com.google.android.gms.internal.gtm.zztq.zzc(r21, r22, r23, r24, r25, r26)
            java.lang.Object r8 = r7.zzc
            r12.add(r8)
            goto L_0x0421
        L_0x0442:
            return r4
        L_0x0443:
            r1 = r4
        L_0x0444:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzyx.zzt(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, com.google.android.gms.internal.gtm.zztp):int");
    }

    private final int zzu(int i10) {
        if (i10 < this.zze || i10 > this.zzf) {
            return -1;
        }
        return zzx(i10, 0);
    }

    private final int zzv(int i10, int i11) {
        if (i10 < this.zze || i10 > this.zzf) {
            return -1;
        }
        return zzx(i10, i11);
    }

    private final int zzw(int i10) {
        return this.zzc[i10 + 2];
    }

    private final int zzx(int i10, int i11) {
        int length = (this.zzc.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = this.zzc[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private static int zzy(int i10) {
        return (i10 >>> 20) & 255;
    }

    private final int zzz(int i10) {
        return this.zzc[i10 + 1];
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x032a, code lost:
        r5 = r5 + r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x0424, code lost:
        r4 = r4 + r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x04a6, code lost:
        r4 = r4 + r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x04f8, code lost:
        r4 = r4 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x0563, code lost:
        r4 = r4 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x0573, code lost:
        r4 = r4 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:195:0x0577, code lost:
        r2 = r2 + 3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zza(java.lang.Object r12) {
        /*
            r11 = this;
            com.google.android.gms.internal.gtm.zzaao r0 = com.google.android.gms.internal.gtm.zzaao.DOUBLE
            int r0 = r11.zzp
            int r0 = r0 + -1
            if (r0 == 0) goto L_0x0587
            sun.misc.Unsafe r0 = zzb
            r1 = 0
            r2 = 0
            r3 = 0
        L_0x000d:
            int[] r4 = r11.zzc
            int r4 = r4.length
            if (r2 >= r4) goto L_0x057b
            int r4 = r11.zzz(r2)
            int r5 = zzy(r4)
            int[] r6 = r11.zzc
            r6 = r6[r2]
            r7 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r4 & r7
            com.google.android.gms.internal.gtm.zzwz r7 = com.google.android.gms.internal.gtm.zzwz.DOUBLE_LIST_PACKED
            int r7 = r7.zza()
            if (r5 < r7) goto L_0x0038
            com.google.android.gms.internal.gtm.zzwz r7 = com.google.android.gms.internal.gtm.zzwz.SINT64_LIST_PACKED
            int r7 = r7.zza()
            if (r5 > r7) goto L_0x0038
            int[] r7 = r11.zzc
            int r8 = r2 + 2
            r7 = r7[r8]
        L_0x0038:
            long r7 = (long) r4
            r4 = 63
            switch(r5) {
                case 0: goto L_0x0567;
                case 1: goto L_0x0557;
                case 2: goto L_0x0540;
                case 3: goto L_0x052b;
                case 4: goto L_0x0516;
                case 5: goto L_0x0509;
                case 6: goto L_0x04fc;
                case 7: goto L_0x04ec;
                case 8: goto L_0x04bd;
                case 9: goto L_0x04a9;
                case 10: goto L_0x0489;
                case 11: goto L_0x0473;
                case 12: goto L_0x045d;
                case 13: goto L_0x044f;
                case 14: goto L_0x0441;
                case 15: goto L_0x0426;
                case 16: goto L_0x040a;
                case 17: goto L_0x03f5;
                case 18: goto L_0x03e8;
                case 19: goto L_0x03dd;
                case 20: goto L_0x03d2;
                case 21: goto L_0x03c7;
                case 22: goto L_0x03bc;
                case 23: goto L_0x03b1;
                case 24: goto L_0x03a6;
                case 25: goto L_0x039b;
                case 26: goto L_0x0390;
                case 27: goto L_0x0381;
                case 28: goto L_0x0375;
                case 29: goto L_0x0369;
                case 30: goto L_0x035d;
                case 31: goto L_0x0351;
                case 32: goto L_0x0345;
                case 33: goto L_0x0339;
                case 34: goto L_0x032d;
                case 35: goto L_0x0314;
                case 36: goto L_0x02fd;
                case 37: goto L_0x02e6;
                case 38: goto L_0x02cf;
                case 39: goto L_0x02b8;
                case 40: goto L_0x02a0;
                case 41: goto L_0x0288;
                case 42: goto L_0x026e;
                case 43: goto L_0x0256;
                case 44: goto L_0x023e;
                case 45: goto L_0x0226;
                case 46: goto L_0x020e;
                case 47: goto L_0x01f6;
                case 48: goto L_0x01de;
                case 49: goto L_0x01ce;
                case 50: goto L_0x01c1;
                case 51: goto L_0x01b3;
                case 52: goto L_0x01a5;
                case 53: goto L_0x018f;
                case 54: goto L_0x0179;
                case 55: goto L_0x0163;
                case 56: goto L_0x0155;
                case 57: goto L_0x0147;
                case 58: goto L_0x0139;
                case 59: goto L_0x0108;
                case 60: goto L_0x00f4;
                case 61: goto L_0x00d5;
                case 62: goto L_0x00bf;
                case 63: goto L_0x00a9;
                case 64: goto L_0x009b;
                case 65: goto L_0x008d;
                case 66: goto L_0x0072;
                case 67: goto L_0x0056;
                case 68: goto L_0x0040;
                default: goto L_0x003e;
            }
        L_0x003e:
            goto L_0x0577
        L_0x0040:
            boolean r4 = r11.zzW(r12, r6, r2)
            if (r4 == 0) goto L_0x0577
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            com.google.android.gms.internal.gtm.zzyu r4 = (com.google.android.gms.internal.gtm.zzyu) r4
            com.google.android.gms.internal.gtm.zzzh r5 = r11.zzC(r2)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzy(r6, r4, r5)
            goto L_0x03f2
        L_0x0056:
            boolean r5 = r11.zzW(r12, r6, r2)
            if (r5 == 0) goto L_0x0577
            long r7 = zzA(r12, r7)
            int r5 = r6 << 3
            long r9 = r7 + r7
            long r6 = r7 >> r4
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            long r5 = r9 ^ r6
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzE(r5)
            goto L_0x0424
        L_0x0072:
            boolean r4 = r11.zzW(r12, r6, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = zzq(r12, r7)
            int r5 = r6 << 3
            int r6 = r4 + r4
            int r4 = r4 >> 31
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            r4 = r4 ^ r6
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0554
        L_0x008d:
            boolean r4 = r11.zzW(r12, r6, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0573
        L_0x009b:
            boolean r4 = r11.zzW(r12, r6, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0563
        L_0x00a9:
            boolean r4 = r11.zzW(r12, r6, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = zzq(r12, r7)
            int r5 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzz(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x0554
        L_0x00bf:
            boolean r4 = r11.zzW(r12, r6, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = zzq(r12, r7)
            int r5 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x0554
        L_0x00d5:
            boolean r4 = r11.zzW(r12, r6, r2)
            if (r4 == 0) goto L_0x0577
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            com.google.android.gms.internal.gtm.zzud r4 = (com.google.android.gms.internal.gtm.zzud) r4
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzf
            int r4 = r4.zzd()
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r6 = r6 + r4
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x04a6
        L_0x00f4:
            boolean r4 = r11.zzW(r12, r6, r2)
            if (r4 == 0) goto L_0x0577
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            com.google.android.gms.internal.gtm.zzzh r5 = r11.zzC(r2)
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzn(r6, r4, r5)
            goto L_0x03f2
        L_0x0108:
            boolean r4 = r11.zzW(r12, r6, r2)
            if (r4 == 0) goto L_0x0577
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            boolean r5 = r4 instanceof com.google.android.gms.internal.gtm.zzud
            if (r5 == 0) goto L_0x012b
            com.google.android.gms.internal.gtm.zzud r4 = (com.google.android.gms.internal.gtm.zzud) r4
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzf
            int r4 = r4.zzd()
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r6 = r6 + r4
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x04a6
        L_0x012b:
            java.lang.String r4 = (java.lang.String) r4
            int r5 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzC(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x0554
        L_0x0139:
            boolean r4 = r11.zzW(r12, r6, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x04f8
        L_0x0147:
            boolean r4 = r11.zzW(r12, r6, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0563
        L_0x0155:
            boolean r4 = r11.zzW(r12, r6, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0573
        L_0x0163:
            boolean r4 = r11.zzW(r12, r6, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = zzq(r12, r7)
            int r5 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzz(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x0554
        L_0x0179:
            boolean r4 = r11.zzW(r12, r6, r2)
            if (r4 == 0) goto L_0x0577
            long r4 = zzA(r12, r7)
            int r6 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzE(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r6)
            goto L_0x0554
        L_0x018f:
            boolean r4 = r11.zzW(r12, r6, r2)
            if (r4 == 0) goto L_0x0577
            long r4 = zzA(r12, r7)
            int r6 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzE(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r6)
            goto L_0x0554
        L_0x01a5:
            boolean r4 = r11.zzW(r12, r6, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0563
        L_0x01b3:
            boolean r4 = r11.zzW(r12, r6, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0573
        L_0x01c1:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.lang.Object r5 = r11.zzE(r2)
            com.google.android.gms.internal.gtm.zzyp.zza(r6, r4, r5)
            goto L_0x0577
        L_0x01ce:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.android.gms.internal.gtm.zzzh r5 = r11.zzC(r2)
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzi(r6, r4, r5)
            goto L_0x03f2
        L_0x01de:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzs(r4)
            if (r4 <= 0) goto L_0x0577
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x032a
        L_0x01f6:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzq(r4)
            if (r4 <= 0) goto L_0x0577
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x032a
        L_0x020e:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzh(r4)
            if (r4 <= 0) goto L_0x0577
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x032a
        L_0x0226:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzf(r4)
            if (r4 <= 0) goto L_0x0577
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x032a
        L_0x023e:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzd(r4)
            if (r4 <= 0) goto L_0x0577
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x032a
        L_0x0256:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzv(r4)
            if (r4 <= 0) goto L_0x0577
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x032a
        L_0x026e:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r5 = com.google.android.gms.internal.gtm.zzzj.zza
            int r4 = r4.size()
            if (r4 <= 0) goto L_0x0577
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x032a
        L_0x0288:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzf(r4)
            if (r4 <= 0) goto L_0x0577
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x032a
        L_0x02a0:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzh(r4)
            if (r4 <= 0) goto L_0x0577
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x032a
        L_0x02b8:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzk(r4)
            if (r4 <= 0) goto L_0x0577
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x032a
        L_0x02cf:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzx(r4)
            if (r4 <= 0) goto L_0x0577
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x032a
        L_0x02e6:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzm(r4)
            if (r4 <= 0) goto L_0x0577
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x032a
        L_0x02fd:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzf(r4)
            if (r4 <= 0) goto L_0x0577
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x032a
        L_0x0314:
            java.lang.Object r4 = r0.getObject(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzh(r4)
            if (r4 <= 0) goto L_0x0577
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
        L_0x032a:
            int r5 = r5 + r6
            goto L_0x0554
        L_0x032d:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzr(r6, r4, r1)
            goto L_0x03f2
        L_0x0339:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzp(r6, r4, r1)
            goto L_0x03f2
        L_0x0345:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzg(r6, r4, r1)
            goto L_0x03f2
        L_0x0351:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zze(r6, r4, r1)
            goto L_0x03f2
        L_0x035d:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzc(r6, r4, r1)
            goto L_0x03f2
        L_0x0369:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzu(r6, r4, r1)
            goto L_0x03f2
        L_0x0375:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzb(r6, r4)
            goto L_0x03f2
        L_0x0381:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            com.google.android.gms.internal.gtm.zzzh r5 = r11.zzC(r2)
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzo(r6, r4, r5)
            goto L_0x03f2
        L_0x0390:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzt(r6, r4)
            goto L_0x03f2
        L_0x039b:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zza(r6, r4, r1)
            goto L_0x03f2
        L_0x03a6:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zze(r6, r4, r1)
            goto L_0x03f2
        L_0x03b1:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzg(r6, r4, r1)
            goto L_0x03f2
        L_0x03bc:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzj(r6, r4, r1)
            goto L_0x03f2
        L_0x03c7:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzw(r6, r4, r1)
            goto L_0x03f2
        L_0x03d2:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzl(r6, r4, r1)
            goto L_0x03f2
        L_0x03dd:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zze(r6, r4, r1)
            goto L_0x03f2
        L_0x03e8:
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            java.util.List r4 = (java.util.List) r4
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzg(r6, r4, r1)
        L_0x03f2:
            int r3 = r3 + r4
            goto L_0x0577
        L_0x03f5:
            boolean r4 = r11.zzS(r12, r2)
            if (r4 == 0) goto L_0x0577
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            com.google.android.gms.internal.gtm.zzyu r4 = (com.google.android.gms.internal.gtm.zzyu) r4
            com.google.android.gms.internal.gtm.zzzh r5 = r11.zzC(r2)
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzy(r6, r4, r5)
            goto L_0x03f2
        L_0x040a:
            boolean r5 = r11.zzS(r12, r2)
            if (r5 == 0) goto L_0x0577
            long r7 = com.google.android.gms.internal.gtm.zzaai.zzd(r12, r7)
            int r5 = r6 << 3
            long r9 = r7 + r7
            long r6 = r7 >> r4
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            long r5 = r9 ^ r6
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzE(r5)
        L_0x0424:
            int r4 = r4 + r5
            goto L_0x03f2
        L_0x0426:
            boolean r4 = r11.zzS(r12, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = com.google.android.gms.internal.gtm.zzaai.zzc(r12, r7)
            int r5 = r6 << 3
            int r6 = r4 + r4
            int r4 = r4 >> 31
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            r4 = r4 ^ r6
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0554
        L_0x0441:
            boolean r4 = r11.zzS(r12, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0573
        L_0x044f:
            boolean r4 = r11.zzS(r12, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0563
        L_0x045d:
            boolean r4 = r11.zzS(r12, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = com.google.android.gms.internal.gtm.zzaai.zzc(r12, r7)
            int r5 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzz(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x0554
        L_0x0473:
            boolean r4 = r11.zzS(r12, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = com.google.android.gms.internal.gtm.zzaai.zzc(r12, r7)
            int r5 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x0554
        L_0x0489:
            boolean r4 = r11.zzS(r12, r2)
            if (r4 == 0) goto L_0x0577
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            com.google.android.gms.internal.gtm.zzud r4 = (com.google.android.gms.internal.gtm.zzud) r4
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzf
            int r4 = r4.zzd()
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r6 = r6 + r4
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
        L_0x04a6:
            int r4 = r4 + r6
            goto L_0x03f2
        L_0x04a9:
            boolean r4 = r11.zzS(r12, r2)
            if (r4 == 0) goto L_0x0577
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            com.google.android.gms.internal.gtm.zzzh r5 = r11.zzC(r2)
            int r4 = com.google.android.gms.internal.gtm.zzzj.zzn(r6, r4, r5)
            goto L_0x03f2
        L_0x04bd:
            boolean r4 = r11.zzS(r12, r2)
            if (r4 == 0) goto L_0x0577
            java.lang.Object r4 = com.google.android.gms.internal.gtm.zzaai.zzf(r12, r7)
            boolean r5 = r4 instanceof com.google.android.gms.internal.gtm.zzud
            if (r5 == 0) goto L_0x04df
            com.google.android.gms.internal.gtm.zzud r4 = (com.google.android.gms.internal.gtm.zzud) r4
            int r5 = r6 << 3
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzf
            int r4 = r4.zzd()
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            int r6 = r6 + r4
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x04a6
        L_0x04df:
            java.lang.String r4 = (java.lang.String) r4
            int r5 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzC(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x0554
        L_0x04ec:
            boolean r4 = r11.zzS(r12, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
        L_0x04f8:
            int r4 = r4 + 1
            goto L_0x03f2
        L_0x04fc:
            boolean r4 = r11.zzS(r12, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0563
        L_0x0509:
            boolean r4 = r11.zzS(r12, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0573
        L_0x0516:
            boolean r4 = r11.zzS(r12, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = com.google.android.gms.internal.gtm.zzaai.zzc(r12, r7)
            int r5 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzz(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            goto L_0x0554
        L_0x052b:
            boolean r4 = r11.zzS(r12, r2)
            if (r4 == 0) goto L_0x0577
            long r4 = com.google.android.gms.internal.gtm.zzaai.zzd(r12, r7)
            int r6 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzE(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r6)
            goto L_0x0554
        L_0x0540:
            boolean r4 = r11.zzS(r12, r2)
            if (r4 == 0) goto L_0x0577
            long r4 = com.google.android.gms.internal.gtm.zzaai.zzd(r12, r7)
            int r6 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzE(r4)
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r6)
        L_0x0554:
            int r5 = r5 + r4
            int r3 = r3 + r5
            goto L_0x0577
        L_0x0557:
            boolean r4 = r11.zzS(r12, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
        L_0x0563:
            int r4 = r4 + 4
            goto L_0x03f2
        L_0x0567:
            boolean r4 = r11.zzS(r12, r2)
            if (r4 == 0) goto L_0x0577
            int r4 = r6 << 3
            int r4 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
        L_0x0573:
            int r4 = r4 + 8
            goto L_0x03f2
        L_0x0577:
            int r2 = r2 + 3
            goto L_0x000d
        L_0x057b:
            com.google.android.gms.internal.gtm.zzzy r0 = r11.zzn
            java.lang.Object r12 = r0.zzd(r12)
            int r12 = r0.zza(r12)
            int r3 = r3 + r12
            return r3
        L_0x0587:
            int r12 = r11.zzp(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzyx.zza(java.lang.Object):int");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x01b2, code lost:
        r2 = (r2 * 53) + r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0201, code lost:
        r2 = r2 + r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x020f, code lost:
        r2 = r2 + ((int) (r3 ^ (r3 >>> 32)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0214, code lost:
        r1 = r1 + 3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zzb(java.lang.Object r10) {
        /*
            r9 = this;
            int[] r0 = r9.zzc
            int r0 = r0.length
            r1 = 0
            r2 = 0
        L_0x0005:
            if (r1 >= r0) goto L_0x0218
            int r3 = r9.zzz(r1)
            int[] r4 = r9.zzc
            r4 = r4[r1]
            r5 = 1048575(0xfffff, float:1.469367E-39)
            r5 = r5 & r3
            int r3 = zzy(r3)
            long r5 = (long) r5
            r7 = 37
            r8 = 32
            switch(r3) {
                case 0: goto L_0x0203;
                case 1: goto L_0x01f7;
                case 2: goto L_0x01ee;
                case 3: goto L_0x01e5;
                case 4: goto L_0x01de;
                case 5: goto L_0x01d5;
                case 6: goto L_0x01ce;
                case 7: goto L_0x01c3;
                case 8: goto L_0x01b6;
                case 9: goto L_0x01a8;
                case 10: goto L_0x019d;
                case 11: goto L_0x0196;
                case 12: goto L_0x018e;
                case 13: goto L_0x0186;
                case 14: goto L_0x017c;
                case 15: goto L_0x0174;
                case 16: goto L_0x016a;
                case 17: goto L_0x015f;
                case 18: goto L_0x0153;
                case 19: goto L_0x0153;
                case 20: goto L_0x0153;
                case 21: goto L_0x0153;
                case 22: goto L_0x0153;
                case 23: goto L_0x0153;
                case 24: goto L_0x0153;
                case 25: goto L_0x0153;
                case 26: goto L_0x0153;
                case 27: goto L_0x0153;
                case 28: goto L_0x0153;
                case 29: goto L_0x0153;
                case 30: goto L_0x0153;
                case 31: goto L_0x0153;
                case 32: goto L_0x0153;
                case 33: goto L_0x0153;
                case 34: goto L_0x0153;
                case 35: goto L_0x0153;
                case 36: goto L_0x0153;
                case 37: goto L_0x0153;
                case 38: goto L_0x0153;
                case 39: goto L_0x0153;
                case 40: goto L_0x0153;
                case 41: goto L_0x0153;
                case 42: goto L_0x0153;
                case 43: goto L_0x0153;
                case 44: goto L_0x0153;
                case 45: goto L_0x0153;
                case 46: goto L_0x0153;
                case 47: goto L_0x0153;
                case 48: goto L_0x0153;
                case 49: goto L_0x0153;
                case 50: goto L_0x0147;
                case 51: goto L_0x0133;
                case 52: goto L_0x0121;
                case 53: goto L_0x0111;
                case 54: goto L_0x0101;
                case 55: goto L_0x00f3;
                case 56: goto L_0x00e3;
                case 57: goto L_0x00d5;
                case 58: goto L_0x00c3;
                case 59: goto L_0x00af;
                case 60: goto L_0x009d;
                case 61: goto L_0x008b;
                case 62: goto L_0x007d;
                case 63: goto L_0x006f;
                case 64: goto L_0x0061;
                case 65: goto L_0x0051;
                case 66: goto L_0x0043;
                case 67: goto L_0x0033;
                case 68: goto L_0x0021;
                default: goto L_0x001f;
            }
        L_0x001f:
            goto L_0x0214
        L_0x0021:
            boolean r3 = r9.zzW(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            java.lang.Object r3 = com.google.android.gms.internal.gtm.zzaai.zzf(r10, r5)
            int r2 = r2 * 53
            int r3 = r3.hashCode()
            goto L_0x0201
        L_0x0033:
            boolean r3 = r9.zzW(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            long r3 = zzA(r10, r5)
            byte[] r5 = com.google.android.gms.internal.gtm.zzxs.zzd
            goto L_0x020f
        L_0x0043:
            boolean r3 = r9.zzW(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            int r3 = zzq(r10, r5)
            goto L_0x0201
        L_0x0051:
            boolean r3 = r9.zzW(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            long r3 = zzA(r10, r5)
            byte[] r5 = com.google.android.gms.internal.gtm.zzxs.zzd
            goto L_0x020f
        L_0x0061:
            boolean r3 = r9.zzW(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            int r3 = zzq(r10, r5)
            goto L_0x0201
        L_0x006f:
            boolean r3 = r9.zzW(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            int r3 = zzq(r10, r5)
            goto L_0x0201
        L_0x007d:
            boolean r3 = r9.zzW(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            int r3 = zzq(r10, r5)
            goto L_0x0201
        L_0x008b:
            boolean r3 = r9.zzW(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.gtm.zzaai.zzf(r10, r5)
            int r3 = r3.hashCode()
            goto L_0x0201
        L_0x009d:
            boolean r3 = r9.zzW(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            java.lang.Object r3 = com.google.android.gms.internal.gtm.zzaai.zzf(r10, r5)
            int r2 = r2 * 53
            int r3 = r3.hashCode()
            goto L_0x0201
        L_0x00af:
            boolean r3 = r9.zzW(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.gtm.zzaai.zzf(r10, r5)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.hashCode()
            goto L_0x0201
        L_0x00c3:
            boolean r3 = r9.zzW(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            boolean r3 = zzX(r10, r5)
            int r3 = com.google.android.gms.internal.gtm.zzxs.zza(r3)
            goto L_0x0201
        L_0x00d5:
            boolean r3 = r9.zzW(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            int r3 = zzq(r10, r5)
            goto L_0x0201
        L_0x00e3:
            boolean r3 = r9.zzW(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            long r3 = zzA(r10, r5)
            byte[] r5 = com.google.android.gms.internal.gtm.zzxs.zzd
            goto L_0x020f
        L_0x00f3:
            boolean r3 = r9.zzW(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            int r3 = zzq(r10, r5)
            goto L_0x0201
        L_0x0101:
            boolean r3 = r9.zzW(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            long r3 = zzA(r10, r5)
            byte[] r5 = com.google.android.gms.internal.gtm.zzxs.zzd
            goto L_0x020f
        L_0x0111:
            boolean r3 = r9.zzW(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            long r3 = zzA(r10, r5)
            byte[] r5 = com.google.android.gms.internal.gtm.zzxs.zzd
            goto L_0x020f
        L_0x0121:
            boolean r3 = r9.zzW(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            float r3 = zzo(r10, r5)
            int r3 = java.lang.Float.floatToIntBits(r3)
            goto L_0x0201
        L_0x0133:
            boolean r3 = r9.zzW(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            double r3 = zzn(r10, r5)
            long r3 = java.lang.Double.doubleToLongBits(r3)
            byte[] r5 = com.google.android.gms.internal.gtm.zzxs.zzd
            goto L_0x020f
        L_0x0147:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.gtm.zzaai.zzf(r10, r5)
            int r3 = r3.hashCode()
            goto L_0x0201
        L_0x0153:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.gtm.zzaai.zzf(r10, r5)
            int r3 = r3.hashCode()
            goto L_0x0201
        L_0x015f:
            java.lang.Object r3 = com.google.android.gms.internal.gtm.zzaai.zzf(r10, r5)
            if (r3 == 0) goto L_0x01b2
            int r7 = r3.hashCode()
            goto L_0x01b2
        L_0x016a:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.gtm.zzaai.zzd(r10, r5)
            byte[] r5 = com.google.android.gms.internal.gtm.zzxs.zzd
            goto L_0x020f
        L_0x0174:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.gtm.zzaai.zzc(r10, r5)
            goto L_0x0201
        L_0x017c:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.gtm.zzaai.zzd(r10, r5)
            byte[] r5 = com.google.android.gms.internal.gtm.zzxs.zzd
            goto L_0x020f
        L_0x0186:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.gtm.zzaai.zzc(r10, r5)
            goto L_0x0201
        L_0x018e:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.gtm.zzaai.zzc(r10, r5)
            goto L_0x0201
        L_0x0196:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.gtm.zzaai.zzc(r10, r5)
            goto L_0x0201
        L_0x019d:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.gtm.zzaai.zzf(r10, r5)
            int r3 = r3.hashCode()
            goto L_0x0201
        L_0x01a8:
            java.lang.Object r3 = com.google.android.gms.internal.gtm.zzaai.zzf(r10, r5)
            if (r3 == 0) goto L_0x01b2
            int r7 = r3.hashCode()
        L_0x01b2:
            int r2 = r2 * 53
            int r2 = r2 + r7
            goto L_0x0214
        L_0x01b6:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.gtm.zzaai.zzf(r10, r5)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.hashCode()
            goto L_0x0201
        L_0x01c3:
            int r2 = r2 * 53
            boolean r3 = com.google.android.gms.internal.gtm.zzaai.zzw(r10, r5)
            int r3 = com.google.android.gms.internal.gtm.zzxs.zza(r3)
            goto L_0x0201
        L_0x01ce:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.gtm.zzaai.zzc(r10, r5)
            goto L_0x0201
        L_0x01d5:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.gtm.zzaai.zzd(r10, r5)
            byte[] r5 = com.google.android.gms.internal.gtm.zzxs.zzd
            goto L_0x020f
        L_0x01de:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.gtm.zzaai.zzc(r10, r5)
            goto L_0x0201
        L_0x01e5:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.gtm.zzaai.zzd(r10, r5)
            byte[] r5 = com.google.android.gms.internal.gtm.zzxs.zzd
            goto L_0x020f
        L_0x01ee:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.gtm.zzaai.zzd(r10, r5)
            byte[] r5 = com.google.android.gms.internal.gtm.zzxs.zzd
            goto L_0x020f
        L_0x01f7:
            int r2 = r2 * 53
            float r3 = com.google.android.gms.internal.gtm.zzaai.zzb(r10, r5)
            int r3 = java.lang.Float.floatToIntBits(r3)
        L_0x0201:
            int r2 = r2 + r3
            goto L_0x0214
        L_0x0203:
            int r2 = r2 * 53
            double r3 = com.google.android.gms.internal.gtm.zzaai.zza(r10, r5)
            long r3 = java.lang.Double.doubleToLongBits(r3)
            byte[] r5 = com.google.android.gms.internal.gtm.zzxs.zzd
        L_0x020f:
            long r5 = r3 >>> r8
            long r3 = r3 ^ r5
            int r4 = (int) r3
            int r2 = r2 + r4
        L_0x0214:
            int r1 = r1 + 3
            goto L_0x0005
        L_0x0218:
            int r2 = r2 * 53
            com.google.android.gms.internal.gtm.zzzy r0 = r9.zzn
            java.lang.Object r0 = r0.zzd(r10)
            int r0 = r0.hashCode()
            int r2 = r2 + r0
            boolean r0 = r9.zzh
            if (r0 == 0) goto L_0x0238
            int r2 = r2 * 53
            com.google.android.gms.internal.gtm.zzwu r0 = r9.zzo
            com.google.android.gms.internal.gtm.zzwy r10 = r0.zzb(r10)
            com.google.android.gms.internal.gtm.zzzu r10 = r10.zza
            int r10 = r10.hashCode()
            int r2 = r2 + r10
        L_0x0238:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzyx.zzb(java.lang.Object):int");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v15, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v54, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v29, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v28, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v33, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v36, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v29, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v15, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v30, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v31, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v32, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v30, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v32, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v33, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v34, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v30, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v35, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v36, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v38, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v38, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v39, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v41, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v40, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v41, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v27, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v34, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v35, resolved type: byte} */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0325, code lost:
        if (r0 != r15) goto L_0x0327;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x0342, code lost:
        r8 = r36;
        r7 = r38;
        r3 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x036c, code lost:
        if (r0 != r15) goto L_0x0327;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0390, code lost:
        if (r0 != r15) goto L_0x0327;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x052a, code lost:
        r3 = r3 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x053b, code lost:
        r3 = r3 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x016b, code lost:
        r0 = r13 | r7;
        r13 = r37;
        r3 = r6;
        r1 = r11;
        r6 = r26;
        r8 = -1;
        r11 = r38;
        r32 = r5;
        r5 = r0;
        r0 = r2;
        r2 = r32;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x017e, code lost:
        r12 = r5;
        r36 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x024d, code lost:
        r0 = r3 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0250, code lost:
        r12 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0251, code lost:
        r36 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x026a, code lost:
        r5 = r13 | r7;
        r13 = r37;
        r2 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x026f, code lost:
        r1 = r11;
        r3 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0272, code lost:
        r6 = r26;
        r8 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0275, code lost:
        r11 = r38;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0279, code lost:
        r12 = r6;
        r36 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x027c, code lost:
        r8 = r36;
        r7 = r38;
        r31 = r10;
        r21 = r11;
        r25 = r12;
        r17 = r13;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zzc(java.lang.Object r34, byte[] r35, int r36, int r37, int r38, com.google.android.gms.internal.gtm.zztp r39) throws java.io.IOException {
        /*
            r33 = this;
            r15 = r33
            r14 = r34
            r12 = r35
            r13 = r37
            r11 = r38
            r9 = r39
            zzI(r34)
            sun.misc.Unsafe r10 = zzb
            r8 = -1
            r16 = 0
            r0 = r36
            r1 = -1
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 1048575(0xfffff, float:1.469367E-39)
        L_0x001d:
            if (r0 >= r13) goto L_0x0584
            int r3 = r0 + 1
            byte r0 = r12[r0]
            if (r0 >= 0) goto L_0x002e
            int r0 = com.google.android.gms.internal.gtm.zztq.zzk(r0, r12, r3, r9)
            int r3 = r9.zza
            r4 = r3
            r3 = r0
            goto L_0x002f
        L_0x002e:
            r4 = r0
        L_0x002f:
            int r0 = r4 >>> 3
            r7 = 3
            if (r0 <= r1) goto L_0x003a
            int r2 = r2 / r7
            int r1 = r15.zzv(r0, r2)
            goto L_0x003e
        L_0x003a:
            int r1 = r15.zzu(r0)
        L_0x003e:
            r2 = r1
            r18 = 0
            if (r2 != r8) goto L_0x0055
            r21 = r0
            r8 = r4
            r17 = r5
            r26 = r6
            r31 = r10
            r7 = r11
            r20 = -1
            r24 = 1
            r25 = 0
            goto L_0x0393
        L_0x0055:
            r8 = r4 & 7
            int[] r7 = r15.zzc
            int r21 = r2 + 1
            r1 = r7[r21]
            int r11 = zzy(r1)
            r17 = r0
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r1 & r13
            long r13 = (long) r0
            r0 = 17
            r23 = r4
            r4 = 2
            if (r11 > r0) goto L_0x028e
            int r0 = r2 + 2
            r0 = r7[r0]
            int r7 = r0 >>> 20
            r22 = 1
            int r7 = r22 << r7
            r24 = r13
            r13 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r0 & r13
            if (r0 == r6) goto L_0x0097
            if (r6 == r13) goto L_0x008b
            long r13 = (long) r6
            r6 = r34
            r10.putInt(r6, r13, r5)
            goto L_0x008d
        L_0x008b:
            r6 = r34
        L_0x008d:
            long r13 = (long) r0
            int r5 = r10.getInt(r6, r13)
            r26 = r0
            r13 = r5
            r14 = r6
            goto L_0x009c
        L_0x0097:
            r14 = r34
            r13 = r5
            r26 = r6
        L_0x009c:
            r0 = 5
            switch(r11) {
                case 0: goto L_0x0255;
                case 1: goto L_0x023b;
                case 2: goto L_0x021c;
                case 3: goto L_0x021c;
                case 4: goto L_0x020b;
                case 5: goto L_0x01f1;
                case 6: goto L_0x01e1;
                case 7: goto L_0x01c8;
                case 8: goto L_0x01aa;
                case 9: goto L_0x0183;
                case 10: goto L_0x0159;
                case 11: goto L_0x020b;
                case 12: goto L_0x0121;
                case 13: goto L_0x01e1;
                case 14: goto L_0x01f1;
                case 15: goto L_0x00fe;
                case 16: goto L_0x00d3;
                default: goto L_0x00a0;
            }
        L_0x00a0:
            r6 = r2
            r11 = r17
            r0 = 3
            r2 = 1
            if (r8 != r0) goto L_0x0279
            java.lang.Object r8 = r15.zzF(r14, r6)
            int r0 = r11 << 3
            r5 = r0 | 4
            com.google.android.gms.internal.gtm.zzzh r1 = r15.zzC(r6)
            r0 = r8
            r2 = r35
            r4 = r37
            r12 = r6
            r36 = r23
            r6 = r39
            int r0 = com.google.android.gms.internal.gtm.zztq.zzn(r0, r1, r2, r3, r4, r5, r6)
            r15.zzO(r14, r12, r8)
            r5 = r13 | r7
            r3 = r36
            r13 = r37
            r1 = r11
            r2 = r12
            r6 = r26
            r8 = -1
            r12 = r35
            goto L_0x0275
        L_0x00d3:
            if (r8 != 0) goto L_0x00f9
            int r6 = com.google.android.gms.internal.gtm.zztq.zzm(r12, r3, r9)
            long r0 = r9.zzb
            long r4 = com.google.android.gms.internal.gtm.zzuj.zzG(r0)
            r11 = r17
            r0 = r10
            r1 = r34
            r8 = r2
            r2 = r24
            r36 = r6
            r6 = r23
            r0.putLong(r1, r2, r4)
            r5 = r13 | r7
            r0 = r36
            r13 = r37
            r3 = r6
            r2 = r8
            r1 = r11
            goto L_0x0272
        L_0x00f9:
            r11 = r17
            r12 = r2
            goto L_0x0251
        L_0x00fe:
            r5 = r2
            r11 = r17
            r6 = r23
            if (r8 != 0) goto L_0x017e
            int r0 = com.google.android.gms.internal.gtm.zztq.zzj(r12, r3, r9)
            int r1 = r9.zza
            int r1 = com.google.android.gms.internal.gtm.zzuj.zzF(r1)
            r2 = r24
            r10.putInt(r14, r2, r1)
            r1 = r13 | r7
            r13 = r37
            r2 = r5
            r3 = r6
            r6 = r26
            r8 = -1
            r5 = r1
            r1 = r11
            goto L_0x0275
        L_0x0121:
            r5 = r2
            r11 = r17
            r6 = r23
            r0 = r24
            if (r8 != 0) goto L_0x017e
            int r2 = com.google.android.gms.internal.gtm.zztq.zzj(r12, r3, r9)
            int r3 = r9.zza
            com.google.android.gms.internal.gtm.zzxn r4 = r15.zzB(r5)
            if (r4 == 0) goto L_0x0155
            boolean r4 = r4.zza(r3)
            if (r4 == 0) goto L_0x013d
            goto L_0x0155
        L_0x013d:
            com.google.android.gms.internal.gtm.zzzz r0 = zzd(r34)
            long r3 = (long) r3
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r0.zzj(r6, r1)
            r0 = r2
            r2 = r5
            r3 = r6
            r1 = r11
            r5 = r13
            r6 = r26
            r8 = -1
            r13 = r37
            goto L_0x0275
        L_0x0155:
            r10.putInt(r14, r0, r3)
            goto L_0x016b
        L_0x0159:
            r5 = r2
            r11 = r17
            r6 = r23
            r0 = r24
            if (r8 != r4) goto L_0x017e
            int r2 = com.google.android.gms.internal.gtm.zztq.zza(r12, r3, r9)
            java.lang.Object r3 = r9.zzc
            r10.putObject(r14, r0, r3)
        L_0x016b:
            r0 = r13 | r7
            r13 = r37
            r3 = r6
            r1 = r11
            r6 = r26
            r8 = -1
            r11 = r38
            r32 = r5
            r5 = r0
            r0 = r2
            r2 = r32
            goto L_0x001d
        L_0x017e:
            r12 = r5
            r36 = r6
            goto L_0x0253
        L_0x0183:
            r5 = r2
            r11 = r17
            r6 = r23
            if (r8 != r4) goto L_0x01a5
            java.lang.Object r8 = r15.zzF(r14, r5)
            com.google.android.gms.internal.gtm.zzzh r1 = r15.zzC(r5)
            r0 = r8
            r2 = r35
            r4 = r37
            r23 = r6
            r6 = r5
            r5 = r39
            int r0 = com.google.android.gms.internal.gtm.zztq.zzo(r0, r1, r2, r3, r4, r5)
            r15.zzO(r14, r6, r8)
            goto L_0x026a
        L_0x01a5:
            r23 = r6
            r12 = r5
            goto L_0x0251
        L_0x01aa:
            r6 = r2
            r11 = r17
            r27 = r24
            if (r8 != r4) goto L_0x0250
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r0 & r1
            if (r0 != 0) goto L_0x01bb
            int r0 = com.google.android.gms.internal.gtm.zztq.zzg(r12, r3, r9)
            goto L_0x01bf
        L_0x01bb:
            int r0 = com.google.android.gms.internal.gtm.zztq.zzh(r12, r3, r9)
        L_0x01bf:
            java.lang.Object r1 = r9.zzc
            r4 = r27
            r10.putObject(r14, r4, r1)
            goto L_0x026a
        L_0x01c8:
            r6 = r2
            r11 = r17
            r4 = r24
            if (r8 != 0) goto L_0x0250
            int r0 = com.google.android.gms.internal.gtm.zztq.zzm(r12, r3, r9)
            long r1 = r9.zzb
            int r3 = (r1 > r18 ? 1 : (r1 == r18 ? 0 : -1))
            if (r3 == 0) goto L_0x01db
            r1 = 1
            goto L_0x01dc
        L_0x01db:
            r1 = 0
        L_0x01dc:
            com.google.android.gms.internal.gtm.zzaai.zzm(r14, r4, r1)
            goto L_0x026a
        L_0x01e1:
            r6 = r2
            r11 = r17
            r4 = r24
            if (r8 != r0) goto L_0x0250
            int r0 = com.google.android.gms.internal.gtm.zztq.zzb(r12, r3)
            r10.putInt(r14, r4, r0)
            goto L_0x024d
        L_0x01f1:
            r6 = r2
            r11 = r17
            r4 = r24
            r0 = 1
            if (r8 != r0) goto L_0x0250
            long r17 = com.google.android.gms.internal.gtm.zztq.zzq(r12, r3)
            r0 = r10
            r1 = r34
            r8 = r3
            r2 = r4
            r4 = r17
            r0.putLong(r1, r2, r4)
            int r0 = r8 + 8
            goto L_0x026a
        L_0x020b:
            r6 = r2
            r11 = r17
            r4 = r24
            if (r8 != 0) goto L_0x0250
            int r0 = com.google.android.gms.internal.gtm.zztq.zzj(r12, r3, r9)
            int r1 = r9.zza
            r10.putInt(r14, r4, r1)
            goto L_0x026a
        L_0x021c:
            r6 = r2
            r11 = r17
            r4 = r24
            if (r8 != 0) goto L_0x0250
            int r8 = com.google.android.gms.internal.gtm.zztq.zzm(r12, r3, r9)
            long r2 = r9.zzb
            r0 = r10
            r1 = r34
            r17 = r2
            r2 = r4
            r4 = r17
            r0.putLong(r1, r2, r4)
            r5 = r13 | r7
            r13 = r37
            r2 = r6
            r0 = r8
            goto L_0x026f
        L_0x023b:
            r6 = r2
            r11 = r17
            r4 = r24
            if (r8 != r0) goto L_0x0250
            int r0 = com.google.android.gms.internal.gtm.zztq.zzb(r12, r3)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            com.google.android.gms.internal.gtm.zzaai.zzp(r14, r4, r0)
        L_0x024d:
            int r0 = r3 + 4
            goto L_0x026a
        L_0x0250:
            r12 = r6
        L_0x0251:
            r36 = r23
        L_0x0253:
            r2 = 1
            goto L_0x027c
        L_0x0255:
            r6 = r2
            r11 = r17
            r4 = r24
            r2 = 1
            if (r8 != r2) goto L_0x0279
            long r0 = com.google.android.gms.internal.gtm.zztq.zzq(r12, r3)
            double r0 = java.lang.Double.longBitsToDouble(r0)
            com.google.android.gms.internal.gtm.zzaai.zzo(r14, r4, r0)
            int r0 = r3 + 8
        L_0x026a:
            r5 = r13 | r7
            r13 = r37
            r2 = r6
        L_0x026f:
            r1 = r11
            r3 = r23
        L_0x0272:
            r6 = r26
            r8 = -1
        L_0x0275:
            r11 = r38
            goto L_0x001d
        L_0x0279:
            r12 = r6
            r36 = r23
        L_0x027c:
            r8 = r36
            r7 = r38
            r31 = r10
            r21 = r11
            r25 = r12
            r17 = r13
            r20 = -1
            r24 = 1
            goto L_0x0393
        L_0x028e:
            r12 = r2
            r29 = r13
            r13 = r17
            r36 = r23
            r2 = 1
            r14 = r34
            r0 = 27
            if (r11 != r0) goto L_0x02f5
            if (r8 != r4) goto L_0x02e4
            r0 = r29
            java.lang.Object r2 = r10.getObject(r14, r0)
            com.google.android.gms.internal.gtm.zzxr r2 = (com.google.android.gms.internal.gtm.zzxr) r2
            boolean r4 = r2.zzc()
            if (r4 != 0) goto L_0x02bd
            int r4 = r2.size()
            if (r4 != 0) goto L_0x02b5
            r4 = 10
            goto L_0x02b6
        L_0x02b5:
            int r4 = r4 + r4
        L_0x02b6:
            com.google.android.gms.internal.gtm.zzxr r2 = r2.zzd(r4)
            r10.putObject(r14, r0, r2)
        L_0x02bd:
            r7 = r2
            com.google.android.gms.internal.gtm.zzzh r0 = r15.zzC(r12)
            r1 = r36
            r2 = r35
            r4 = r37
            r17 = r5
            r5 = r7
            r26 = r6
            r6 = r39
            int r0 = com.google.android.gms.internal.gtm.zztq.zze(r0, r1, r2, r3, r4, r5, r6)
            r3 = r36
            r11 = r38
            r2 = r12
            r1 = r13
            r5 = r17
            r6 = r26
            r8 = -1
            r12 = r35
            r13 = r37
            goto L_0x001d
        L_0x02e4:
            r17 = r5
            r26 = r6
            r15 = r3
            r31 = r10
            r25 = r12
            r21 = r13
            r20 = -1
            r24 = 1
            goto L_0x036f
        L_0x02f5:
            r17 = r5
            r26 = r6
            r22 = r29
            r0 = 49
            if (r11 > r0) goto L_0x0348
            long r6 = (long) r1
            r0 = r33
            r24 = 1
            r1 = r34
            r2 = r35
            r5 = r3
            r4 = r37
            r15 = r5
            r5 = r36
            r27 = r6
            r6 = r13
            r7 = r8
            r20 = -1
            r8 = r12
            r31 = r10
            r9 = r27
            r25 = r12
            r21 = r13
            r12 = r22
            r14 = r39
            int r0 = r0.zzt(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r14)
            if (r0 == r15) goto L_0x0342
        L_0x0327:
            r15 = r33
            r14 = r34
            r12 = r35
            r3 = r36
            r13 = r37
            r11 = r38
            r9 = r39
            r5 = r17
            r1 = r21
            r2 = r25
            r6 = r26
            r10 = r31
            r8 = -1
            goto L_0x001d
        L_0x0342:
            r8 = r36
            r7 = r38
            r3 = r0
            goto L_0x0393
        L_0x0348:
            r15 = r3
            r31 = r10
            r25 = r12
            r21 = r13
            r20 = -1
            r24 = 1
            r0 = 50
            if (r11 != r0) goto L_0x0375
            if (r8 != r4) goto L_0x036f
            r0 = r33
            r1 = r34
            r2 = r35
            r3 = r15
            r4 = r37
            r5 = r25
            r6 = r22
            r8 = r39
            int r0 = r0.zzr(r1, r2, r3, r4, r5, r6, r8)
            if (r0 == r15) goto L_0x0342
            goto L_0x0327
        L_0x036f:
            r8 = r36
            r7 = r38
            r3 = r15
            goto L_0x0393
        L_0x0375:
            r0 = r33
            r9 = r1
            r1 = r34
            r2 = r35
            r3 = r15
            r4 = r37
            r5 = r36
            r6 = r21
            r7 = r8
            r8 = r9
            r9 = r11
            r10 = r22
            r12 = r25
            r13 = r39
            int r0 = r0.zzs(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            if (r0 == r15) goto L_0x0342
            goto L_0x0327
        L_0x0393:
            if (r8 != r7) goto L_0x03a2
            if (r7 == 0) goto L_0x03a2
            r9 = r33
            r12 = r34
            r15 = r37
            r6 = r3
            r5 = r17
            goto L_0x0590
        L_0x03a2:
            r9 = r33
            boolean r0 = r9.zzh
            if (r0 == 0) goto L_0x0554
            r10 = r39
            com.google.android.gms.internal.gtm.zzwt r0 = r10.zzd
            com.google.android.gms.internal.gtm.zzwt r1 = com.google.android.gms.internal.gtm.zzwt.zza
            if (r0 == r1) goto L_0x054d
            com.google.android.gms.internal.gtm.zzyu r1 = r9.zzg
            com.google.android.gms.internal.gtm.zzzy r2 = r9.zzn
            r11 = r21
            com.google.android.gms.internal.gtm.zzxh r6 = r0.zzb(r1, r11)
            if (r6 != 0) goto L_0x03d4
            com.google.android.gms.internal.gtm.zzzz r4 = zzd(r34)
            r0 = r8
            r1 = r35
            r2 = r3
            r3 = r37
            r5 = r39
            int r0 = com.google.android.gms.internal.gtm.zztq.zzi(r0, r1, r2, r3, r4, r5)
            r12 = r34
            r14 = r35
            r15 = r37
            goto L_0x056e
        L_0x03d4:
            r12 = r34
            r0 = r12
            com.google.android.gms.internal.gtm.zzxf r0 = (com.google.android.gms.internal.gtm.zzxf) r0
            r0.zzT()
            com.google.android.gms.internal.gtm.zzwy r13 = r0.zza
            com.google.android.gms.internal.gtm.zzxg r1 = r6.zzd
            com.google.android.gms.internal.gtm.zzaao r1 = r1.zzc
            com.google.android.gms.internal.gtm.zzaao r4 = com.google.android.gms.internal.gtm.zzaao.ENUM
            r5 = 0
            if (r1 != r4) goto L_0x040a
            r14 = r35
            int r3 = com.google.android.gms.internal.gtm.zztq.zzj(r14, r3, r10)
            com.google.android.gms.internal.gtm.zzxg r1 = r6.zzd
            com.google.android.gms.internal.gtm.zzxm r1 = r1.zza
            int r4 = r10.zza
            com.google.android.gms.internal.gtm.zzxl r1 = r1.zza(r4)
            if (r1 != 0) goto L_0x0403
            int r1 = r10.zza
            com.google.android.gms.internal.gtm.zzzj.zzB(r0, r11, r1, r5, r2)
            r15 = r37
        L_0x0400:
            r0 = r3
            goto L_0x056e
        L_0x0403:
            int r0 = r10.zza
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            goto L_0x0440
        L_0x040a:
            r14 = r35
            int r0 = r1.ordinal()
            switch(r0) {
                case 0: goto L_0x052d;
                case 1: goto L_0x051c;
                case 2: goto L_0x050f;
                case 3: goto L_0x050f;
                case 4: goto L_0x0502;
                case 5: goto L_0x04f7;
                case 6: goto L_0x04ec;
                case 7: goto L_0x04d8;
                case 8: goto L_0x04cf;
                case 9: goto L_0x0484;
                case 10: goto L_0x0444;
                case 11: goto L_0x043a;
                case 12: goto L_0x0502;
                case 13: goto L_0x0432;
                case 14: goto L_0x04ec;
                case 15: goto L_0x04f7;
                case 16: goto L_0x0423;
                case 17: goto L_0x0414;
                default: goto L_0x0413;
            }
        L_0x0413:
            goto L_0x0440
        L_0x0414:
            int r3 = com.google.android.gms.internal.gtm.zztq.zzm(r14, r3, r10)
            long r0 = r10.zzb
            long r0 = com.google.android.gms.internal.gtm.zzuj.zzG(r0)
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            goto L_0x0440
        L_0x0423:
            int r3 = com.google.android.gms.internal.gtm.zztq.zzj(r14, r3, r10)
            int r0 = r10.zza
            int r0 = com.google.android.gms.internal.gtm.zzuj.zzF(r0)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            goto L_0x0440
        L_0x0432:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Shouldn't reach here."
            r0.<init>(r1)
            throw r0
        L_0x043a:
            int r3 = com.google.android.gms.internal.gtm.zztq.zza(r14, r3, r10)
            java.lang.Object r5 = r10.zzc
        L_0x0440:
            r15 = r37
            goto L_0x053d
        L_0x0444:
            com.google.android.gms.internal.gtm.zzzd r0 = com.google.android.gms.internal.gtm.zzzd.zza()
            com.google.android.gms.internal.gtm.zzyu r1 = r6.zzc
            java.lang.Class r1 = r1.getClass()
            com.google.android.gms.internal.gtm.zzzh r1 = r0.zzb(r1)
            com.google.android.gms.internal.gtm.zzxg r0 = r6.zzd
            boolean r2 = r0.zzd
            if (r2 == 0) goto L_0x0467
            r15 = r37
            int r0 = com.google.android.gms.internal.gtm.zztq.zzd(r1, r14, r3, r15, r10)
            com.google.android.gms.internal.gtm.zzxg r1 = r6.zzd
            java.lang.Object r2 = r10.zzc
            r13.zzh(r1, r2)
            goto L_0x056e
        L_0x0467:
            r15 = r37
            java.lang.Object r0 = r13.zzf(r0)
            if (r0 != 0) goto L_0x0478
            java.lang.Object r0 = r1.zze()
            com.google.android.gms.internal.gtm.zzxg r2 = r6.zzd
            r13.zzk(r2, r0)
        L_0x0478:
            r2 = r35
            r4 = r37
            r5 = r39
            int r0 = com.google.android.gms.internal.gtm.zztq.zzo(r0, r1, r2, r3, r4, r5)
            goto L_0x056e
        L_0x0484:
            r15 = r37
            int r0 = r11 << 3
            r5 = r0 | 4
            com.google.android.gms.internal.gtm.zzzd r0 = com.google.android.gms.internal.gtm.zzzd.zza()
            com.google.android.gms.internal.gtm.zzyu r1 = r6.zzc
            java.lang.Class r1 = r1.getClass()
            com.google.android.gms.internal.gtm.zzzh r1 = r0.zzb(r1)
            com.google.android.gms.internal.gtm.zzxg r0 = r6.zzd
            boolean r2 = r0.zzd
            if (r2 == 0) goto L_0x04b4
            r0 = r1
            r1 = r35
            r2 = r3
            r3 = r37
            r4 = r5
            r5 = r39
            int r0 = com.google.android.gms.internal.gtm.zztq.zzc(r0, r1, r2, r3, r4, r5)
            com.google.android.gms.internal.gtm.zzxg r1 = r6.zzd
            java.lang.Object r2 = r10.zzc
            r13.zzh(r1, r2)
            goto L_0x056e
        L_0x04b4:
            java.lang.Object r0 = r13.zzf(r0)
            if (r0 != 0) goto L_0x04c3
            java.lang.Object r0 = r1.zze()
            com.google.android.gms.internal.gtm.zzxg r2 = r6.zzd
            r13.zzk(r2, r0)
        L_0x04c3:
            r2 = r35
            r4 = r37
            r6 = r39
            int r0 = com.google.android.gms.internal.gtm.zztq.zzn(r0, r1, r2, r3, r4, r5, r6)
            goto L_0x056e
        L_0x04cf:
            r15 = r37
            int r3 = com.google.android.gms.internal.gtm.zztq.zzg(r14, r3, r10)
            java.lang.Object r5 = r10.zzc
            goto L_0x053d
        L_0x04d8:
            r15 = r37
            int r3 = com.google.android.gms.internal.gtm.zztq.zzm(r14, r3, r10)
            long r0 = r10.zzb
            int r2 = (r0 > r18 ? 1 : (r0 == r18 ? 0 : -1))
            if (r2 == 0) goto L_0x04e6
            r1 = 1
            goto L_0x04e7
        L_0x04e6:
            r1 = 0
        L_0x04e7:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)
            goto L_0x053d
        L_0x04ec:
            r15 = r37
            int r0 = com.google.android.gms.internal.gtm.zztq.zzb(r14, r3)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            goto L_0x052a
        L_0x04f7:
            r15 = r37
            long r0 = com.google.android.gms.internal.gtm.zztq.zzq(r14, r3)
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            goto L_0x053b
        L_0x0502:
            r15 = r37
            int r3 = com.google.android.gms.internal.gtm.zztq.zzj(r14, r3, r10)
            int r0 = r10.zza
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            goto L_0x053d
        L_0x050f:
            r15 = r37
            int r3 = com.google.android.gms.internal.gtm.zztq.zzm(r14, r3, r10)
            long r0 = r10.zzb
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            goto L_0x053d
        L_0x051c:
            r15 = r37
            int r0 = com.google.android.gms.internal.gtm.zztq.zzb(r14, r3)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            java.lang.Float r5 = java.lang.Float.valueOf(r0)
        L_0x052a:
            int r3 = r3 + 4
            goto L_0x053d
        L_0x052d:
            r15 = r37
            long r0 = com.google.android.gms.internal.gtm.zztq.zzq(r14, r3)
            double r0 = java.lang.Double.longBitsToDouble(r0)
            java.lang.Double r5 = java.lang.Double.valueOf(r0)
        L_0x053b:
            int r3 = r3 + 8
        L_0x053d:
            com.google.android.gms.internal.gtm.zzxg r0 = r6.zzd
            boolean r1 = r0.zzd
            if (r1 == 0) goto L_0x0548
            r13.zzh(r0, r5)
            goto L_0x0400
        L_0x0548:
            r13.zzk(r0, r5)
            goto L_0x0400
        L_0x054d:
            r12 = r34
            r14 = r35
            r15 = r37
            goto L_0x055c
        L_0x0554:
            r12 = r34
            r14 = r35
            r15 = r37
            r10 = r39
        L_0x055c:
            r11 = r21
            com.google.android.gms.internal.gtm.zzzz r4 = zzd(r34)
            r0 = r8
            r1 = r35
            r2 = r3
            r3 = r37
            r5 = r39
            int r0 = com.google.android.gms.internal.gtm.zztq.zzi(r0, r1, r2, r3, r4, r5)
        L_0x056e:
            r3 = r8
            r1 = r11
            r13 = r15
            r5 = r17
            r2 = r25
            r6 = r26
            r8 = -1
            r11 = r7
            r15 = r9
            r9 = r10
            r10 = r31
            r32 = r14
            r14 = r12
            r12 = r32
            goto L_0x001d
        L_0x0584:
            r17 = r5
            r26 = r6
            r31 = r10
            r7 = r11
            r12 = r14
            r9 = r15
            r15 = r13
            r6 = r0
            r8 = r3
        L_0x0590:
            r0 = r26
            r1 = 1048575(0xfffff, float:1.469367E-39)
            if (r0 == r1) goto L_0x059d
            long r0 = (long) r0
            r2 = r31
            r2.putInt(r12, r0, r5)
        L_0x059d:
            int r0 = r9.zzk
            r10 = r0
        L_0x05a0:
            int r0 = r9.zzl
            if (r10 >= r0) goto L_0x05b7
            int[] r0 = r9.zzj
            r2 = r0[r10]
            r3 = 0
            com.google.android.gms.internal.gtm.zzzy r4 = r9.zzn
            r0 = r33
            r1 = r34
            r5 = r34
            r0.zzD(r1, r2, r3, r4, r5)
            int r10 = r10 + 1
            goto L_0x05a0
        L_0x05b7:
            if (r7 != 0) goto L_0x05c1
            if (r6 != r15) goto L_0x05bc
            goto L_0x05c5
        L_0x05bc:
            com.google.android.gms.internal.gtm.zzxu r0 = com.google.android.gms.internal.gtm.zzxu.zzg()
            throw r0
        L_0x05c1:
            if (r6 > r15) goto L_0x05c6
            if (r8 != r7) goto L_0x05c6
        L_0x05c5:
            return r6
        L_0x05c6:
            com.google.android.gms.internal.gtm.zzxu r0 = com.google.android.gms.internal.gtm.zzxu.zzg()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzyx.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.gtm.zztp):int");
    }

    public final Object zze() {
        return ((zzxj) this.zzg).zzad();
    }

    public final void zzf(Object obj) {
        if (zzV(obj)) {
            if (obj instanceof zzxj) {
                zzxj zzxj = (zzxj) obj;
                zzxj.zzao(Integer.MAX_VALUE);
                zzxj.zzb = 0;
                zzxj.zzam();
            }
            int length = this.zzc.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int zzz = zzz(i10);
                int i11 = 1048575 & zzz;
                int zzy = zzy(zzz);
                long j10 = (long) i11;
                if (zzy != 9) {
                    if (zzy == 60 || zzy == 68) {
                        if (zzW(obj, this.zzc[i10], i10)) {
                            zzC(i10).zzf(zzb.getObject(obj, j10));
                        }
                    } else {
                        switch (zzy) {
                            case 17:
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.zzm.zzb(obj, j10);
                                continue;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j10);
                                if (object != null) {
                                    ((zzyo) object).zzc();
                                    unsafe.putObject(obj, j10, object);
                                    break;
                                } else {
                                    continue;
                                }
                        }
                    }
                }
                if (zzS(obj, i10)) {
                    zzC(i10).zzf(zzb.getObject(obj, j10));
                }
            }
            this.zzn.zzm(obj);
            if (this.zzh) {
                this.zzo.zzf(obj);
            }
        }
    }

    public final void zzg(Object obj, Object obj2) {
        zzI(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.zzc.length; i10 += 3) {
            int zzz = zzz(i10);
            int i11 = this.zzc[i10];
            long j10 = (long) (1048575 & zzz);
            switch (zzy(zzz)) {
                case 0:
                    if (!zzS(obj2, i10)) {
                        break;
                    } else {
                        zzaai.zzo(obj, j10, zzaai.zza(obj2, j10));
                        zzM(obj, i10);
                        break;
                    }
                case 1:
                    if (!zzS(obj2, i10)) {
                        break;
                    } else {
                        zzaai.zzp(obj, j10, zzaai.zzb(obj2, j10));
                        zzM(obj, i10);
                        break;
                    }
                case 2:
                    if (!zzS(obj2, i10)) {
                        break;
                    } else {
                        zzaai.zzr(obj, j10, zzaai.zzd(obj2, j10));
                        zzM(obj, i10);
                        break;
                    }
                case 3:
                    if (!zzS(obj2, i10)) {
                        break;
                    } else {
                        zzaai.zzr(obj, j10, zzaai.zzd(obj2, j10));
                        zzM(obj, i10);
                        break;
                    }
                case 4:
                    if (!zzS(obj2, i10)) {
                        break;
                    } else {
                        zzaai.zzq(obj, j10, zzaai.zzc(obj2, j10));
                        zzM(obj, i10);
                        break;
                    }
                case 5:
                    if (!zzS(obj2, i10)) {
                        break;
                    } else {
                        zzaai.zzr(obj, j10, zzaai.zzd(obj2, j10));
                        zzM(obj, i10);
                        break;
                    }
                case 6:
                    if (!zzS(obj2, i10)) {
                        break;
                    } else {
                        zzaai.zzq(obj, j10, zzaai.zzc(obj2, j10));
                        zzM(obj, i10);
                        break;
                    }
                case 7:
                    if (!zzS(obj2, i10)) {
                        break;
                    } else {
                        zzaai.zzm(obj, j10, zzaai.zzw(obj2, j10));
                        zzM(obj, i10);
                        break;
                    }
                case 8:
                    if (!zzS(obj2, i10)) {
                        break;
                    } else {
                        zzaai.zzs(obj, j10, zzaai.zzf(obj2, j10));
                        zzM(obj, i10);
                        break;
                    }
                case 9:
                    zzJ(obj, obj2, i10);
                    break;
                case 10:
                    if (!zzS(obj2, i10)) {
                        break;
                    } else {
                        zzaai.zzs(obj, j10, zzaai.zzf(obj2, j10));
                        zzM(obj, i10);
                        break;
                    }
                case 11:
                    if (!zzS(obj2, i10)) {
                        break;
                    } else {
                        zzaai.zzq(obj, j10, zzaai.zzc(obj2, j10));
                        zzM(obj, i10);
                        break;
                    }
                case 12:
                    if (!zzS(obj2, i10)) {
                        break;
                    } else {
                        zzaai.zzq(obj, j10, zzaai.zzc(obj2, j10));
                        zzM(obj, i10);
                        break;
                    }
                case 13:
                    if (!zzS(obj2, i10)) {
                        break;
                    } else {
                        zzaai.zzq(obj, j10, zzaai.zzc(obj2, j10));
                        zzM(obj, i10);
                        break;
                    }
                case 14:
                    if (!zzS(obj2, i10)) {
                        break;
                    } else {
                        zzaai.zzr(obj, j10, zzaai.zzd(obj2, j10));
                        zzM(obj, i10);
                        break;
                    }
                case 15:
                    if (!zzS(obj2, i10)) {
                        break;
                    } else {
                        zzaai.zzq(obj, j10, zzaai.zzc(obj2, j10));
                        zzM(obj, i10);
                        break;
                    }
                case 16:
                    if (!zzS(obj2, i10)) {
                        break;
                    } else {
                        zzaai.zzr(obj, j10, zzaai.zzd(obj2, j10));
                        zzM(obj, i10);
                        break;
                    }
                case 17:
                    zzJ(obj, obj2, i10);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzm.zzc(obj, obj2, j10);
                    break;
                case 50:
                    int i12 = zzzj.zza;
                    zzaai.zzs(obj, j10, zzyp.zzc(zzaai.zzf(obj, j10), zzaai.zzf(obj2, j10)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (!zzW(obj2, i11, i10)) {
                        break;
                    } else {
                        zzaai.zzs(obj, j10, zzaai.zzf(obj2, j10));
                        zzN(obj, i11, i10);
                        break;
                    }
                case 60:
                    zzK(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!zzW(obj2, i11, i10)) {
                        break;
                    } else {
                        zzaai.zzs(obj, j10, zzaai.zzf(obj2, j10));
                        zzN(obj, i11, i10);
                        break;
                    }
                case 68:
                    zzK(obj, obj2, i10);
                    break;
            }
        }
        zzzj.zzD(this.zzn, obj, obj2);
        if (this.zzh) {
            zzzj.zzC(this.zzo, obj, obj2);
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x05e2, code lost:
        r15 = r9;
        r5 = r11;
        r6 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x05e5, code lost:
        r14 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x060d, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:?, code lost:
        r10.zzq(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x0615, code lost:
        if (r13 == null) goto L_0x0617;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x0617, code lost:
        r13 = r10.zzc(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x0620, code lost:
        if (r10.zzp(r13, r0) == false) goto L_0x0622;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x0622, code lost:
        r0 = r7.zzk;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x0626, code lost:
        if (r0 < r7.zzl) goto L_0x0628;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x0628, code lost:
        zzD(r18, r7.zzj[r0], r13, r10, r18);
        r0 = r0 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x063a, code lost:
        if (r13 != null) goto L_0x063c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x063c, code lost:
        r10.zzn(r9, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0183, code lost:
        r13 = r4;
        r11 = r5;
        r14 = r6;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:168:0x0612 */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x064d A[LOOP:5: B:185:0x0649->B:187:0x064d, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x0661  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzh(java.lang.Object r18, com.google.android.gms.internal.gtm.zzzg r19, com.google.android.gms.internal.gtm.zzwt r20) throws java.io.IOException {
        /*
            r17 = this;
            r7 = r17
            r15 = r18
            r0 = r19
            r6 = r20
            r20.getClass()
            zzI(r18)
            com.google.android.gms.internal.gtm.zzzy r14 = r7.zzn
            com.google.android.gms.internal.gtm.zzwu r5 = r7.zzo
            r16 = 0
            r8 = r16
            r13 = r8
        L_0x0017:
            int r2 = r19.zzc()     // Catch:{ all -> 0x0643 }
            int r1 = r7.zzu(r2)     // Catch:{ all -> 0x0643 }
            if (r1 >= 0) goto L_0x00b5
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r1) goto L_0x0044
            int r0 = r7.zzk
        L_0x0028:
            int r1 = r7.zzl
            if (r0 >= r1) goto L_0x003e
            int[] r1 = r7.zzj
            r3 = r1[r0]
            r1 = r17
            r2 = r18
            r4 = r13
            r5 = r14
            r6 = r18
            r1.zzD(r2, r3, r4, r5, r6)
            int r0 = r0 + 1
            goto L_0x0028
        L_0x003e:
            if (r13 == 0) goto L_0x063f
            r14.zzn(r15, r13)
            return
        L_0x0044:
            boolean r1 = r7.zzh     // Catch:{ all -> 0x0643 }
            if (r1 != 0) goto L_0x004b
            r11 = r16
            goto L_0x0052
        L_0x004b:
            com.google.android.gms.internal.gtm.zzyu r1 = r7.zzg     // Catch:{ all -> 0x0643 }
            java.lang.Object r1 = r5.zzd(r6, r1, r2)     // Catch:{ all -> 0x0643 }
            r11 = r1
        L_0x0052:
            if (r11 == 0) goto L_0x0071
            if (r8 != 0) goto L_0x005b
            com.google.android.gms.internal.gtm.zzwy r1 = r5.zzc(r15)     // Catch:{ all -> 0x0643 }
            goto L_0x005c
        L_0x005b:
            r1 = r8
        L_0x005c:
            r8 = r5
            r9 = r18
            r10 = r19
            r12 = r20
            r4 = r13
            r13 = r1
            r3 = r14
            r14 = r4
            r2 = r15
            r15 = r3
            java.lang.Object r13 = r8.zze(r9, r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x00b0 }
            r8 = r1
        L_0x006e:
            r15 = r2
            r14 = r3
            goto L_0x0017
        L_0x0071:
            r4 = r13
            r3 = r14
            r2 = r15
            r3.zzq(r0)     // Catch:{ all -> 0x00b0 }
            if (r4 != 0) goto L_0x007f
            java.lang.Object r1 = r3.zzc(r2)     // Catch:{ all -> 0x00b0 }
            r13 = r1
            goto L_0x0080
        L_0x007f:
            r13 = r4
        L_0x0080:
            boolean r1 = r3.zzp(r13, r0)     // Catch:{ all -> 0x00ab }
            if (r1 != 0) goto L_0x006e
            int r0 = r7.zzk
        L_0x0088:
            int r1 = r7.zzl
            if (r0 >= r1) goto L_0x00a3
            int[] r1 = r7.zzj
            r4 = r1[r0]
            r1 = r17
            r9 = r2
            r2 = r18
            r10 = r3
            r3 = r4
            r4 = r13
            r5 = r10
            r6 = r18
            r1.zzD(r2, r3, r4, r5, r6)
            int r0 = r0 + 1
            r2 = r9
            r3 = r10
            goto L_0x0088
        L_0x00a3:
            r9 = r2
            r10 = r3
            if (r13 == 0) goto L_0x063f
            r10.zzn(r9, r13)
            return
        L_0x00ab:
            r0 = move-exception
            r9 = r2
            r10 = r3
            goto L_0x0646
        L_0x00b0:
            r0 = move-exception
            r9 = r2
            r10 = r3
            goto L_0x0641
        L_0x00b5:
            r4 = r13
            r10 = r14
            r9 = r15
            int r3 = r7.zzz(r1)     // Catch:{ all -> 0x0640 }
            int r11 = zzy(r3)     // Catch:{ zzxt -> 0x060f }
            r12 = 1048575(0xfffff, float:1.469367E-39)
            switch(r11) {
                case 0: goto L_0x05d2;
                case 1: goto L_0x05c1;
                case 2: goto L_0x05b0;
                case 3: goto L_0x059f;
                case 4: goto L_0x058e;
                case 5: goto L_0x057d;
                case 6: goto L_0x056b;
                case 7: goto L_0x0559;
                case 8: goto L_0x054e;
                case 9: goto L_0x0539;
                case 10: goto L_0x0527;
                case 11: goto L_0x0515;
                case 12: goto L_0x04f0;
                case 13: goto L_0x04de;
                case 14: goto L_0x04cc;
                case 15: goto L_0x04ba;
                case 16: goto L_0x04a8;
                case 17: goto L_0x0493;
                case 18: goto L_0x0482;
                case 19: goto L_0x0471;
                case 20: goto L_0x0460;
                case 21: goto L_0x044f;
                case 22: goto L_0x043e;
                case 23: goto L_0x042d;
                case 24: goto L_0x041c;
                case 25: goto L_0x040b;
                case 26: goto L_0x03de;
                case 27: goto L_0x03c9;
                case 28: goto L_0x03b8;
                case 29: goto L_0x03a7;
                case 30: goto L_0x038b;
                case 31: goto L_0x037a;
                case 32: goto L_0x0369;
                case 33: goto L_0x0358;
                case 34: goto L_0x0347;
                case 35: goto L_0x0336;
                case 36: goto L_0x0325;
                case 37: goto L_0x0314;
                case 38: goto L_0x0303;
                case 39: goto L_0x02f2;
                case 40: goto L_0x02e1;
                case 41: goto L_0x02d0;
                case 42: goto L_0x02bf;
                case 43: goto L_0x02ae;
                case 44: goto L_0x0291;
                case 45: goto L_0x0283;
                case 46: goto L_0x0275;
                case 47: goto L_0x0267;
                case 48: goto L_0x0259;
                case 49: goto L_0x0247;
                case 50: goto L_0x0211;
                case 51: goto L_0x01ff;
                case 52: goto L_0x01ee;
                case 53: goto L_0x01dd;
                case 54: goto L_0x01cc;
                case 55: goto L_0x01bb;
                case 56: goto L_0x01aa;
                case 57: goto L_0x0199;
                case 58: goto L_0x0188;
                case 59: goto L_0x017d;
                case 60: goto L_0x016c;
                case 61: goto L_0x015f;
                case 62: goto L_0x014e;
                case 63: goto L_0x0129;
                case 64: goto L_0x0118;
                case 65: goto L_0x0107;
                case 66: goto L_0x00f5;
                case 67: goto L_0x00e3;
                case 68: goto L_0x00d1;
                default: goto L_0x00c6;
            }
        L_0x00c6:
            r13 = r4
            r11 = r5
            r14 = r6
            if (r13 != 0) goto L_0x05e9
            java.lang.Object r1 = r10.zzc(r9)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e8
        L_0x00d1:
            java.lang.Object r3 = r7.zzG(r9, r2, r1)     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzyu r3 = (com.google.android.gms.internal.gtm.zzyu) r3     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzzh r11 = r7.zzC(r1)     // Catch:{ zzxt -> 0x060f }
            r0.zzv(r3, r11, r6)     // Catch:{ zzxt -> 0x060f }
            r7.zzP(r9, r2, r1, r3)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x00e3:
            r3 = r3 & r12
            long r11 = r19.zzn()     // Catch:{ zzxt -> 0x060f }
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch:{ zzxt -> 0x060f }
            long r12 = (long) r3     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzaai.zzs(r9, r12, r11)     // Catch:{ zzxt -> 0x060f }
            r7.zzN(r9, r2, r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x00f5:
            r3 = r3 & r12
            int r11 = r19.zzi()     // Catch:{ zzxt -> 0x060f }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ zzxt -> 0x060f }
            long r12 = (long) r3     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzaai.zzs(r9, r12, r11)     // Catch:{ zzxt -> 0x060f }
            r7.zzN(r9, r2, r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x0107:
            r3 = r3 & r12
            long r11 = r19.zzm()     // Catch:{ zzxt -> 0x060f }
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch:{ zzxt -> 0x060f }
            long r12 = (long) r3     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzaai.zzs(r9, r12, r11)     // Catch:{ zzxt -> 0x060f }
            r7.zzN(r9, r2, r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x0118:
            r3 = r3 & r12
            int r11 = r19.zzh()     // Catch:{ zzxt -> 0x060f }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ zzxt -> 0x060f }
            long r12 = (long) r3     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzaai.zzs(r9, r12, r11)     // Catch:{ zzxt -> 0x060f }
            r7.zzN(r9, r2, r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x0129:
            int r11 = r19.zze()     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzxn r13 = r7.zzB(r1)     // Catch:{ zzxt -> 0x060f }
            if (r13 == 0) goto L_0x0141
            boolean r13 = r13.zza(r11)     // Catch:{ zzxt -> 0x060f }
            if (r13 == 0) goto L_0x013a
            goto L_0x0141
        L_0x013a:
            java.lang.Object r13 = com.google.android.gms.internal.gtm.zzzj.zzB(r9, r2, r11, r4, r10)     // Catch:{ zzxt -> 0x060f }
            r15 = r9
            goto L_0x05e5
        L_0x0141:
            r3 = r3 & r12
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ zzxt -> 0x060f }
            long r12 = (long) r3     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzaai.zzs(r9, r12, r11)     // Catch:{ zzxt -> 0x060f }
            r7.zzN(r9, r2, r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x014e:
            r3 = r3 & r12
            int r11 = r19.zzj()     // Catch:{ zzxt -> 0x060f }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ zzxt -> 0x060f }
            long r12 = (long) r3     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzaai.zzs(r9, r12, r11)     // Catch:{ zzxt -> 0x060f }
            r7.zzN(r9, r2, r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x015f:
            r3 = r3 & r12
            com.google.android.gms.internal.gtm.zzud r11 = r19.zzp()     // Catch:{ zzxt -> 0x060f }
            long r12 = (long) r3     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzaai.zzs(r9, r12, r11)     // Catch:{ zzxt -> 0x060f }
            r7.zzN(r9, r2, r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x016c:
            java.lang.Object r3 = r7.zzG(r9, r2, r1)     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzyu r3 = (com.google.android.gms.internal.gtm.zzyu) r3     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzzh r11 = r7.zzC(r1)     // Catch:{ zzxt -> 0x060f }
            r0.zzw(r3, r11, r6)     // Catch:{ zzxt -> 0x060f }
            r7.zzP(r9, r2, r1, r3)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x017d:
            r7.zzL(r9, r3, r0)     // Catch:{ zzxt -> 0x060f }
            r7.zzN(r9, r2, r1)     // Catch:{ zzxt -> 0x060f }
        L_0x0183:
            r13 = r4
            r11 = r5
            r14 = r6
            goto L_0x05e2
        L_0x0188:
            r3 = r3 & r12
            boolean r11 = r19.zzP()     // Catch:{ zzxt -> 0x060f }
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)     // Catch:{ zzxt -> 0x060f }
            long r12 = (long) r3     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzaai.zzs(r9, r12, r11)     // Catch:{ zzxt -> 0x060f }
            r7.zzN(r9, r2, r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x0199:
            r3 = r3 & r12
            int r11 = r19.zzf()     // Catch:{ zzxt -> 0x060f }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ zzxt -> 0x060f }
            long r12 = (long) r3     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzaai.zzs(r9, r12, r11)     // Catch:{ zzxt -> 0x060f }
            r7.zzN(r9, r2, r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x01aa:
            r3 = r3 & r12
            long r11 = r19.zzk()     // Catch:{ zzxt -> 0x060f }
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch:{ zzxt -> 0x060f }
            long r12 = (long) r3     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzaai.zzs(r9, r12, r11)     // Catch:{ zzxt -> 0x060f }
            r7.zzN(r9, r2, r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x01bb:
            r3 = r3 & r12
            int r11 = r19.zzg()     // Catch:{ zzxt -> 0x060f }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ zzxt -> 0x060f }
            long r12 = (long) r3     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzaai.zzs(r9, r12, r11)     // Catch:{ zzxt -> 0x060f }
            r7.zzN(r9, r2, r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x01cc:
            r3 = r3 & r12
            long r11 = r19.zzo()     // Catch:{ zzxt -> 0x060f }
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch:{ zzxt -> 0x060f }
            long r12 = (long) r3     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzaai.zzs(r9, r12, r11)     // Catch:{ zzxt -> 0x060f }
            r7.zzN(r9, r2, r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x01dd:
            r3 = r3 & r12
            long r11 = r19.zzl()     // Catch:{ zzxt -> 0x060f }
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch:{ zzxt -> 0x060f }
            long r12 = (long) r3     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzaai.zzs(r9, r12, r11)     // Catch:{ zzxt -> 0x060f }
            r7.zzN(r9, r2, r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x01ee:
            r3 = r3 & r12
            float r11 = r19.zzb()     // Catch:{ zzxt -> 0x060f }
            java.lang.Float r11 = java.lang.Float.valueOf(r11)     // Catch:{ zzxt -> 0x060f }
            long r12 = (long) r3     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzaai.zzs(r9, r12, r11)     // Catch:{ zzxt -> 0x060f }
            r7.zzN(r9, r2, r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x01ff:
            r3 = r3 & r12
            double r11 = r19.zza()     // Catch:{ zzxt -> 0x060f }
            java.lang.Double r11 = java.lang.Double.valueOf(r11)     // Catch:{ zzxt -> 0x060f }
            long r12 = (long) r3     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzaai.zzs(r9, r12, r11)     // Catch:{ zzxt -> 0x060f }
            r7.zzN(r9, r2, r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x0211:
            java.lang.Object r2 = r7.zzE(r1)     // Catch:{ zzxt -> 0x060f }
            int r1 = r7.zzz(r1)     // Catch:{ zzxt -> 0x060f }
            r1 = r1 & r12
            long r11 = (long) r1     // Catch:{ zzxt -> 0x060f }
            java.lang.Object r1 = com.google.android.gms.internal.gtm.zzaai.zzf(r9, r11)     // Catch:{ zzxt -> 0x060f }
            if (r1 == 0) goto L_0x0237
            boolean r3 = com.google.android.gms.internal.gtm.zzyp.zzb(r1)     // Catch:{ zzxt -> 0x060f }
            if (r3 == 0) goto L_0x0242
            com.google.android.gms.internal.gtm.zzyo r3 = com.google.android.gms.internal.gtm.zzyo.zza()     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzyo r3 = r3.zzb()     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzyp.zzc(r3, r1)     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzaai.zzs(r9, r11, r3)     // Catch:{ zzxt -> 0x060f }
            r1 = r3
            goto L_0x0242
        L_0x0237:
            com.google.android.gms.internal.gtm.zzyo r1 = com.google.android.gms.internal.gtm.zzyo.zza()     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzyo r1 = r1.zzb()     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzaai.zzs(r9, r11, r1)     // Catch:{ zzxt -> 0x060f }
        L_0x0242:
            com.google.android.gms.internal.gtm.zzyo r1 = (com.google.android.gms.internal.gtm.zzyo) r1     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzyn r2 = (com.google.android.gms.internal.gtm.zzyn) r2     // Catch:{ zzxt -> 0x060f }
            throw r16     // Catch:{ zzxt -> 0x060f }
        L_0x0247:
            r2 = r3 & r12
            com.google.android.gms.internal.gtm.zzzh r1 = r7.zzC(r1)     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzyi r3 = r7.zzm     // Catch:{ zzxt -> 0x060f }
            long r11 = (long) r2     // Catch:{ zzxt -> 0x060f }
            java.util.List r2 = r3.zza(r9, r11)     // Catch:{ zzxt -> 0x060f }
            r0.zzE(r2, r1, r6)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x0259:
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x060f }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x060f }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x060f }
            r0.zzL(r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x0267:
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x060f }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x060f }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x060f }
            r0.zzK(r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x0275:
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x060f }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x060f }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x060f }
            r0.zzJ(r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x0283:
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x060f }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x060f }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x060f }
            r0.zzI(r1)     // Catch:{ zzxt -> 0x060f }
            goto L_0x0183
        L_0x0291:
            com.google.android.gms.internal.gtm.zzyi r11 = r7.zzm     // Catch:{ zzxt -> 0x060f }
            r3 = r3 & r12
            long r12 = (long) r3     // Catch:{ zzxt -> 0x060f }
            java.util.List r3 = r11.zza(r9, r12)     // Catch:{ zzxt -> 0x060f }
            r0.zzA(r3)     // Catch:{ zzxt -> 0x060f }
            com.google.android.gms.internal.gtm.zzxn r11 = r7.zzB(r1)     // Catch:{ zzxt -> 0x060f }
            r1 = r18
            r13 = r4
            r4 = r11
            r11 = r5
            r5 = r13
            r14 = r6
            r6 = r10
            java.lang.Object r13 = com.google.android.gms.internal.gtm.zzzj.zzA(r1, r2, r3, r4, r5, r6)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x02ae:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzN(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x02bf:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzx(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x02d0:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzB(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x02e1:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzC(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x02f2:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzF(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x0303:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzO(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x0314:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzG(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x0325:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzD(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x0336:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzz(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x0347:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzL(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x0358:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzK(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x0369:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzJ(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x037a:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzI(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x038b:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r4 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r3 = r3 & r12
            long r5 = (long) r3     // Catch:{ zzxt -> 0x0612 }
            java.util.List r3 = r4.zza(r9, r5)     // Catch:{ zzxt -> 0x0612 }
            r0.zzA(r3)     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzxn r4 = r7.zzB(r1)     // Catch:{ zzxt -> 0x0612 }
            r1 = r18
            r5 = r13
            r6 = r10
            java.lang.Object r13 = com.google.android.gms.internal.gtm.zzzj.zzA(r1, r2, r3, r4, r5, r6)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x03a7:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzN(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x03b8:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzy(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x03c9:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzzh r1 = r7.zzC(r1)     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            com.google.android.gms.internal.gtm.zzyi r3 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            long r4 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r2 = r3.zza(r9, r4)     // Catch:{ zzxt -> 0x0612 }
            r0.zzH(r2, r1, r14)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x03de:
            r13 = r4
            r11 = r5
            r14 = r6
            boolean r1 = zzR(r3)     // Catch:{ zzxt -> 0x0612 }
            if (r1 == 0) goto L_0x03f9
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r2 = r0
            com.google.android.gms.internal.gtm.zzuk r2 = (com.google.android.gms.internal.gtm.zzuk) r2     // Catch:{ zzxt -> 0x0612 }
            r3 = 1
            r2.zzM(r1, r3)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x03f9:
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r2 = r0
            com.google.android.gms.internal.gtm.zzuk r2 = (com.google.android.gms.internal.gtm.zzuk) r2     // Catch:{ zzxt -> 0x0612 }
            r3 = 0
            r2.zzM(r1, r3)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x040b:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzx(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x041c:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzB(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x042d:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzC(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x043e:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzF(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x044f:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzO(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x0460:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzG(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x0471:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzD(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x0482:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.gtm.zzyi r1 = r7.zzm     // Catch:{ zzxt -> 0x0612 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzxt -> 0x0612 }
            r0.zzz(r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x0493:
            r13 = r4
            r11 = r5
            r14 = r6
            java.lang.Object r2 = r7.zzF(r9, r1)     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzyu r2 = (com.google.android.gms.internal.gtm.zzyu) r2     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzzh r3 = r7.zzC(r1)     // Catch:{ zzxt -> 0x0612 }
            r0.zzv(r2, r3, r14)     // Catch:{ zzxt -> 0x0612 }
            r7.zzO(r9, r1, r2)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x04a8:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            long r3 = r19.zzn()     // Catch:{ zzxt -> 0x0612 }
            long r5 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzaai.zzr(r9, r5, r3)     // Catch:{ zzxt -> 0x0612 }
            r7.zzM(r9, r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x04ba:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            int r3 = r19.zzi()     // Catch:{ zzxt -> 0x0612 }
            long r4 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzaai.zzq(r9, r4, r3)     // Catch:{ zzxt -> 0x0612 }
            r7.zzM(r9, r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x04cc:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            long r3 = r19.zzm()     // Catch:{ zzxt -> 0x0612 }
            long r5 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzaai.zzr(r9, r5, r3)     // Catch:{ zzxt -> 0x0612 }
            r7.zzM(r9, r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x04de:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            int r3 = r19.zzh()     // Catch:{ zzxt -> 0x0612 }
            long r4 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzaai.zzq(r9, r4, r3)     // Catch:{ zzxt -> 0x0612 }
            r7.zzM(r9, r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x04f0:
            r13 = r4
            r11 = r5
            r14 = r6
            int r4 = r19.zze()     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzxn r5 = r7.zzB(r1)     // Catch:{ zzxt -> 0x0612 }
            if (r5 == 0) goto L_0x050a
            boolean r5 = r5.zza(r4)     // Catch:{ zzxt -> 0x0612 }
            if (r5 == 0) goto L_0x0504
            goto L_0x050a
        L_0x0504:
            java.lang.Object r13 = com.google.android.gms.internal.gtm.zzzj.zzB(r9, r2, r4, r13, r10)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x050a:
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzaai.zzq(r9, r2, r4)     // Catch:{ zzxt -> 0x0612 }
            r7.zzM(r9, r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x0515:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            int r3 = r19.zzj()     // Catch:{ zzxt -> 0x0612 }
            long r4 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzaai.zzq(r9, r4, r3)     // Catch:{ zzxt -> 0x0612 }
            r7.zzM(r9, r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x0527:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            com.google.android.gms.internal.gtm.zzud r3 = r19.zzp()     // Catch:{ zzxt -> 0x0612 }
            long r4 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzaai.zzs(r9, r4, r3)     // Catch:{ zzxt -> 0x0612 }
            r7.zzM(r9, r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x0539:
            r13 = r4
            r11 = r5
            r14 = r6
            java.lang.Object r2 = r7.zzF(r9, r1)     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzyu r2 = (com.google.android.gms.internal.gtm.zzyu) r2     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzzh r3 = r7.zzC(r1)     // Catch:{ zzxt -> 0x0612 }
            r0.zzw(r2, r3, r14)     // Catch:{ zzxt -> 0x0612 }
            r7.zzO(r9, r1, r2)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x054e:
            r13 = r4
            r11 = r5
            r14 = r6
            r7.zzL(r9, r3, r0)     // Catch:{ zzxt -> 0x0612 }
            r7.zzM(r9, r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x0559:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            boolean r3 = r19.zzP()     // Catch:{ zzxt -> 0x0612 }
            long r4 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzaai.zzm(r9, r4, r3)     // Catch:{ zzxt -> 0x0612 }
            r7.zzM(r9, r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x056b:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            int r3 = r19.zzf()     // Catch:{ zzxt -> 0x0612 }
            long r4 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzaai.zzq(r9, r4, r3)     // Catch:{ zzxt -> 0x0612 }
            r7.zzM(r9, r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x057d:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            long r3 = r19.zzk()     // Catch:{ zzxt -> 0x0612 }
            long r5 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzaai.zzr(r9, r5, r3)     // Catch:{ zzxt -> 0x0612 }
            r7.zzM(r9, r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x058e:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            int r3 = r19.zzg()     // Catch:{ zzxt -> 0x0612 }
            long r4 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzaai.zzq(r9, r4, r3)     // Catch:{ zzxt -> 0x0612 }
            r7.zzM(r9, r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x059f:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            long r3 = r19.zzo()     // Catch:{ zzxt -> 0x0612 }
            long r5 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzaai.zzr(r9, r5, r3)     // Catch:{ zzxt -> 0x0612 }
            r7.zzM(r9, r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x05b0:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            long r3 = r19.zzl()     // Catch:{ zzxt -> 0x0612 }
            long r5 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzaai.zzr(r9, r5, r3)     // Catch:{ zzxt -> 0x0612 }
            r7.zzM(r9, r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x05c1:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            float r3 = r19.zzb()     // Catch:{ zzxt -> 0x0612 }
            long r4 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzaai.zzp(r9, r4, r3)     // Catch:{ zzxt -> 0x0612 }
            r7.zzM(r9, r1)     // Catch:{ zzxt -> 0x0612 }
            goto L_0x05e2
        L_0x05d2:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            double r3 = r19.zza()     // Catch:{ zzxt -> 0x0612 }
            long r5 = (long) r2     // Catch:{ zzxt -> 0x0612 }
            com.google.android.gms.internal.gtm.zzaai.zzo(r9, r5, r3)     // Catch:{ zzxt -> 0x0612 }
            r7.zzM(r9, r1)     // Catch:{ zzxt -> 0x0612 }
        L_0x05e2:
            r15 = r9
            r5 = r11
            r6 = r14
        L_0x05e5:
            r14 = r10
            goto L_0x0017
        L_0x05e8:
            r13 = r1
        L_0x05e9:
            boolean r1 = r10.zzp(r13, r0)     // Catch:{ zzxt -> 0x0612 }
            if (r1 != 0) goto L_0x05e2
            int r0 = r7.zzk
        L_0x05f1:
            int r1 = r7.zzl
            if (r0 >= r1) goto L_0x0607
            int[] r1 = r7.zzj
            r3 = r1[r0]
            r1 = r17
            r2 = r18
            r4 = r13
            r5 = r10
            r6 = r18
            r1.zzD(r2, r3, r4, r5, r6)
            int r0 = r0 + 1
            goto L_0x05f1
        L_0x0607:
            if (r13 == 0) goto L_0x063f
            r10.zzn(r9, r13)
            return
        L_0x060d:
            r0 = move-exception
            goto L_0x0646
        L_0x060f:
            r13 = r4
            r11 = r5
            r14 = r6
        L_0x0612:
            r10.zzq(r0)     // Catch:{ all -> 0x060d }
            if (r13 != 0) goto L_0x061c
            java.lang.Object r1 = r10.zzc(r9)     // Catch:{ all -> 0x060d }
            r13 = r1
        L_0x061c:
            boolean r1 = r10.zzp(r13, r0)     // Catch:{ all -> 0x060d }
            if (r1 != 0) goto L_0x05e2
            int r0 = r7.zzk
        L_0x0624:
            int r1 = r7.zzl
            if (r0 >= r1) goto L_0x063a
            int[] r1 = r7.zzj
            r3 = r1[r0]
            r1 = r17
            r2 = r18
            r4 = r13
            r5 = r10
            r6 = r18
            r1.zzD(r2, r3, r4, r5, r6)
            int r0 = r0 + 1
            goto L_0x0624
        L_0x063a:
            if (r13 == 0) goto L_0x063f
            r10.zzn(r9, r13)
        L_0x063f:
            return
        L_0x0640:
            r0 = move-exception
        L_0x0641:
            r13 = r4
            goto L_0x0646
        L_0x0643:
            r0 = move-exception
            r10 = r14
            r9 = r15
        L_0x0646:
            int r1 = r7.zzk
            r8 = r1
        L_0x0649:
            int r1 = r7.zzl
            if (r8 >= r1) goto L_0x065f
            int[] r1 = r7.zzj
            r3 = r1[r8]
            r1 = r17
            r2 = r18
            r4 = r13
            r5 = r10
            r6 = r18
            r1.zzD(r2, r3, r4, r5, r6)
            int r8 = r8 + 1
            goto L_0x0649
        L_0x065f:
            if (r13 == 0) goto L_0x0664
            r10.zzn(r9, r13)
        L_0x0664:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzyx.zzh(java.lang.Object, com.google.android.gms.internal.gtm.zzzg, com.google.android.gms.internal.gtm.zzwt):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v12, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v3, resolved type: byte} */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x02e6, code lost:
        if (r0 != r15) goto L_0x02a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x030a, code lost:
        if (r0 != r15) goto L_0x02a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x019a, code lost:
        r5 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x01fe, code lost:
        r6 = r6 | r22;
        r2 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0201, code lost:
        r1 = r19;
        r8 = 1048575;
        r9 = -1;
        r13 = r32;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x020b, code lost:
        r2 = r5;
        r27 = r10;
        r22 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x02a3, code lost:
        if (r0 != r15) goto L_0x02a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x02b9, code lost:
        r2 = r0;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzi(java.lang.Object r29, byte[] r30, int r31, int r32, com.google.android.gms.internal.gtm.zztp r33) throws java.io.IOException {
        /*
            r28 = this;
            r15 = r28
            r14 = r29
            r12 = r30
            r13 = r32
            r11 = r33
            com.google.android.gms.internal.gtm.zzaao r0 = com.google.android.gms.internal.gtm.zzaao.DOUBLE
            int r0 = r15.zzp
            r9 = -1
            int r0 = r0 + r9
            if (r0 == 0) goto L_0x0350
            zzI(r29)
            sun.misc.Unsafe r10 = zzb
            r16 = 0
            r8 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r31
            r1 = -1
            r2 = 0
            r6 = 0
            r7 = 1048575(0xfffff, float:1.469367E-39)
        L_0x0024:
            if (r0 >= r13) goto L_0x0333
            int r3 = r0 + 1
            byte r0 = r12[r0]
            if (r0 >= 0) goto L_0x0036
            int r0 = com.google.android.gms.internal.gtm.zztq.zzk(r0, r12, r3, r11)
            int r3 = r11.zza
            r4 = r0
            r17 = r3
            goto L_0x0039
        L_0x0036:
            r17 = r0
            r4 = r3
        L_0x0039:
            int r5 = r17 >>> 3
            if (r5 <= r1) goto L_0x0044
            int r2 = r2 / 3
            int r0 = r15.zzv(r5, r2)
            goto L_0x0048
        L_0x0044:
            int r0 = r15.zzu(r5)
        L_0x0048:
            r2 = r0
            if (r2 != r9) goto L_0x0056
            r2 = r4
            r19 = r5
            r27 = r10
            r18 = -1
            r22 = 0
            goto L_0x030d
        L_0x0056:
            r3 = r17 & 7
            int[] r0 = r15.zzc
            int r1 = r2 + 1
            r1 = r0[r1]
            int r13 = zzy(r1)
            r9 = r1 & r8
            long r8 = (long) r9
            r31 = r5
            r5 = 17
            r20 = r1
            if (r13 > r5) goto L_0x0214
            int r5 = r2 + 2
            r0 = r0[r5]
            int r5 = r0 >>> 20
            r1 = 1
            int r22 = r1 << r5
            r5 = 1048575(0xfffff, float:1.469367E-39)
            r0 = r0 & r5
            r19 = r2
            if (r0 == r7) goto L_0x008d
            if (r7 == r5) goto L_0x0084
            long r1 = (long) r7
            r10.putInt(r14, r1, r6)
        L_0x0084:
            if (r0 == r5) goto L_0x008c
            long r1 = (long) r0
            int r1 = r10.getInt(r14, r1)
            r6 = r1
        L_0x008c:
            r7 = r0
        L_0x008d:
            r0 = 5
            switch(r13) {
                case 0: goto L_0x01e6;
                case 1: goto L_0x01ce;
                case 2: goto L_0x01b1;
                case 3: goto L_0x01b1;
                case 4: goto L_0x019d;
                case 5: goto L_0x017e;
                case 6: goto L_0x016a;
                case 7: goto L_0x014d;
                case 8: goto L_0x012d;
                case 9: goto L_0x010a;
                case 10: goto L_0x00f5;
                case 11: goto L_0x019d;
                case 12: goto L_0x00e1;
                case 13: goto L_0x016a;
                case 14: goto L_0x017e;
                case 15: goto L_0x00c9;
                case 16: goto L_0x009b;
                default: goto L_0x0091;
            }
        L_0x0091:
            r5 = r4
            r13 = r19
            r24 = 1048575(0xfffff, float:1.469367E-39)
            r19 = r31
            goto L_0x020b
        L_0x009b:
            if (r3 != 0) goto L_0x00be
            int r13 = com.google.android.gms.internal.gtm.zztq.zzm(r12, r4, r11)
            long r0 = r11.zzb
            long r20 = com.google.android.gms.internal.gtm.zzuj.zzG(r0)
            r0 = r10
            r1 = r29
            r4 = r19
            r2 = r8
            r19 = r31
            r8 = r4
            r24 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r20
            r0.putLong(r1, r2, r4)
            r6 = r6 | r22
            r2 = r8
            r0 = r13
            goto L_0x0201
        L_0x00be:
            r8 = r19
            r24 = 1048575(0xfffff, float:1.469367E-39)
            r19 = r31
            r5 = r4
            r13 = r8
            goto L_0x020b
        L_0x00c9:
            r13 = r19
            r24 = 1048575(0xfffff, float:1.469367E-39)
            r19 = r31
            if (r3 != 0) goto L_0x019a
            int r0 = com.google.android.gms.internal.gtm.zztq.zzj(r12, r4, r11)
            int r1 = r11.zza
            int r1 = com.google.android.gms.internal.gtm.zzuj.zzF(r1)
            r10.putInt(r14, r8, r1)
            goto L_0x01fe
        L_0x00e1:
            r13 = r19
            r24 = 1048575(0xfffff, float:1.469367E-39)
            r19 = r31
            if (r3 != 0) goto L_0x019a
            int r0 = com.google.android.gms.internal.gtm.zztq.zzj(r12, r4, r11)
            int r1 = r11.zza
            r10.putInt(r14, r8, r1)
            goto L_0x01fe
        L_0x00f5:
            r13 = r19
            r0 = 2
            r24 = 1048575(0xfffff, float:1.469367E-39)
            r19 = r31
            if (r3 != r0) goto L_0x019a
            int r0 = com.google.android.gms.internal.gtm.zztq.zza(r12, r4, r11)
            java.lang.Object r1 = r11.zzc
            r10.putObject(r14, r8, r1)
            goto L_0x01fe
        L_0x010a:
            r13 = r19
            r0 = 2
            r24 = 1048575(0xfffff, float:1.469367E-39)
            r19 = r31
            if (r3 != r0) goto L_0x019a
            java.lang.Object r8 = r15.zzF(r14, r13)
            com.google.android.gms.internal.gtm.zzzh r1 = r15.zzC(r13)
            r0 = r8
            r2 = r30
            r3 = r4
            r4 = r32
            r5 = r33
            int r0 = com.google.android.gms.internal.gtm.zztq.zzo(r0, r1, r2, r3, r4, r5)
            r15.zzO(r14, r13, r8)
            goto L_0x01fe
        L_0x012d:
            r13 = r19
            r0 = 2
            r24 = 1048575(0xfffff, float:1.469367E-39)
            r19 = r31
            if (r3 != r0) goto L_0x019a
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r20 & r0
            if (r0 != 0) goto L_0x0142
            int r0 = com.google.android.gms.internal.gtm.zztq.zzg(r12, r4, r11)
            goto L_0x0146
        L_0x0142:
            int r0 = com.google.android.gms.internal.gtm.zztq.zzh(r12, r4, r11)
        L_0x0146:
            java.lang.Object r1 = r11.zzc
            r10.putObject(r14, r8, r1)
            goto L_0x01fe
        L_0x014d:
            r13 = r19
            r24 = 1048575(0xfffff, float:1.469367E-39)
            r19 = r31
            if (r3 != 0) goto L_0x019a
            int r0 = com.google.android.gms.internal.gtm.zztq.zzm(r12, r4, r11)
            long r1 = r11.zzb
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x0164
            r1 = 1
            goto L_0x0165
        L_0x0164:
            r1 = 0
        L_0x0165:
            com.google.android.gms.internal.gtm.zzaai.zzm(r14, r8, r1)
            goto L_0x01fe
        L_0x016a:
            r13 = r19
            r24 = 1048575(0xfffff, float:1.469367E-39)
            r19 = r31
            if (r3 != r0) goto L_0x019a
            int r0 = com.google.android.gms.internal.gtm.zztq.zzb(r12, r4)
            r10.putInt(r14, r8, r0)
            int r0 = r4 + 4
            goto L_0x01fe
        L_0x017e:
            r13 = r19
            r0 = 1
            r24 = 1048575(0xfffff, float:1.469367E-39)
            r19 = r31
            if (r3 != r0) goto L_0x019a
            long r20 = com.google.android.gms.internal.gtm.zztq.zzq(r12, r4)
            r0 = r10
            r1 = r29
            r2 = r8
            r8 = r4
            r4 = r20
            r0.putLong(r1, r2, r4)
            int r0 = r8 + 8
            goto L_0x01fe
        L_0x019a:
            r5 = r4
            goto L_0x020b
        L_0x019d:
            r5 = r4
            r13 = r19
            r24 = 1048575(0xfffff, float:1.469367E-39)
            r19 = r31
            if (r3 != 0) goto L_0x020b
            int r0 = com.google.android.gms.internal.gtm.zztq.zzj(r12, r5, r11)
            int r1 = r11.zza
            r10.putInt(r14, r8, r1)
            goto L_0x01fe
        L_0x01b1:
            r5 = r4
            r13 = r19
            r24 = 1048575(0xfffff, float:1.469367E-39)
            r19 = r31
            if (r3 != 0) goto L_0x020b
            int r17 = com.google.android.gms.internal.gtm.zztq.zzm(r12, r5, r11)
            long r4 = r11.zzb
            r0 = r10
            r1 = r29
            r2 = r8
            r0.putLong(r1, r2, r4)
            r6 = r6 | r22
            r2 = r13
            r0 = r17
            goto L_0x0201
        L_0x01ce:
            r5 = r4
            r13 = r19
            r24 = 1048575(0xfffff, float:1.469367E-39)
            r19 = r31
            if (r3 != r0) goto L_0x020b
            int r0 = com.google.android.gms.internal.gtm.zztq.zzb(r12, r5)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            com.google.android.gms.internal.gtm.zzaai.zzp(r14, r8, r0)
            int r0 = r5 + 4
            goto L_0x01fe
        L_0x01e6:
            r5 = r4
            r13 = r19
            r0 = 1
            r24 = 1048575(0xfffff, float:1.469367E-39)
            r19 = r31
            if (r3 != r0) goto L_0x020b
            long r0 = com.google.android.gms.internal.gtm.zztq.zzq(r12, r5)
            double r0 = java.lang.Double.longBitsToDouble(r0)
            com.google.android.gms.internal.gtm.zzaai.zzo(r14, r8, r0)
            int r0 = r5 + 8
        L_0x01fe:
            r6 = r6 | r22
            r2 = r13
        L_0x0201:
            r1 = r19
            r8 = 1048575(0xfffff, float:1.469367E-39)
            r9 = -1
            r13 = r32
            goto L_0x0024
        L_0x020b:
            r2 = r5
            r27 = r10
            r22 = r13
            r18 = -1
            goto L_0x030d
        L_0x0214:
            r19 = r31
            r5 = r4
            r24 = 1048575(0xfffff, float:1.469367E-39)
            r4 = r2
            r0 = 27
            if (r13 != r0) goto L_0x026b
            r0 = 2
            if (r3 != r0) goto L_0x025e
            java.lang.Object r0 = r10.getObject(r14, r8)
            com.google.android.gms.internal.gtm.zzxr r0 = (com.google.android.gms.internal.gtm.zzxr) r0
            boolean r1 = r0.zzc()
            if (r1 != 0) goto L_0x023f
            int r1 = r0.size()
            if (r1 != 0) goto L_0x0237
            r1 = 10
            goto L_0x0238
        L_0x0237:
            int r1 = r1 + r1
        L_0x0238:
            com.google.android.gms.internal.gtm.zzxr r0 = r0.zzd(r1)
            r10.putObject(r14, r8, r0)
        L_0x023f:
            r8 = r0
            com.google.android.gms.internal.gtm.zzzh r0 = r15.zzC(r4)
            r1 = r17
            r2 = r30
            r3 = r5
            r22 = r4
            r4 = r32
            r5 = r8
            r8 = r6
            r6 = r33
            int r0 = com.google.android.gms.internal.gtm.zztq.zze(r0, r1, r2, r3, r4, r5, r6)
            r13 = r32
            r6 = r8
            r1 = r19
            r2 = r22
            goto L_0x032d
        L_0x025e:
            r22 = r4
            r15 = r5
            r25 = r6
            r26 = r7
            r27 = r10
            r18 = -1
            goto L_0x02e9
        L_0x026b:
            r22 = r4
            r0 = 49
            if (r13 > r0) goto L_0x02bb
            r1 = r20
            long r1 = (long) r1
            r0 = r28
            r20 = r1
            r1 = r29
            r2 = r30
            r4 = r3
            r3 = r5
            r31 = r4
            r4 = r32
            r15 = r5
            r5 = r17
            r25 = r6
            r6 = r19
            r26 = r7
            r7 = r31
            r23 = r8
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r8 = r22
            r27 = r10
            r18 = -1
            r9 = r20
            r11 = r13
            r12 = r23
            r14 = r33
            int r0 = r0.zzt(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r14)
            if (r0 == r15) goto L_0x02b9
        L_0x02a5:
            r15 = r28
            r14 = r29
            r12 = r30
            r13 = r32
            r11 = r33
            r1 = r19
            r2 = r22
            r6 = r25
            r7 = r26
            goto L_0x032b
        L_0x02b9:
            r2 = r0
            goto L_0x02ea
        L_0x02bb:
            r31 = r3
            r15 = r5
            r25 = r6
            r26 = r7
            r23 = r8
            r27 = r10
            r1 = r20
            r18 = -1
            r0 = 50
            if (r13 != r0) goto L_0x02ef
            r7 = r31
            r0 = 2
            if (r7 != r0) goto L_0x02e9
            r0 = r28
            r1 = r29
            r2 = r30
            r3 = r15
            r4 = r32
            r5 = r22
            r6 = r23
            r8 = r33
            int r0 = r0.zzr(r1, r2, r3, r4, r5, r6, r8)
            if (r0 == r15) goto L_0x02b9
            goto L_0x02a5
        L_0x02e9:
            r2 = r15
        L_0x02ea:
            r6 = r25
            r7 = r26
            goto L_0x030d
        L_0x02ef:
            r7 = r31
            r0 = r28
            r8 = r1
            r1 = r29
            r2 = r30
            r3 = r15
            r4 = r32
            r5 = r17
            r6 = r19
            r9 = r13
            r10 = r23
            r12 = r22
            r13 = r33
            int r0 = r0.zzs(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            if (r0 == r15) goto L_0x02b9
            goto L_0x02a5
        L_0x030d:
            com.google.android.gms.internal.gtm.zzzz r4 = zzd(r29)
            r0 = r17
            r1 = r30
            r3 = r32
            r5 = r33
            int r0 = com.google.android.gms.internal.gtm.zztq.zzi(r0, r1, r2, r3, r4, r5)
            r15 = r28
            r14 = r29
            r12 = r30
            r13 = r32
            r11 = r33
            r1 = r19
            r2 = r22
        L_0x032b:
            r10 = r27
        L_0x032d:
            r8 = 1048575(0xfffff, float:1.469367E-39)
            r9 = -1
            goto L_0x0024
        L_0x0333:
            r25 = r6
            r27 = r10
            r1 = 1048575(0xfffff, float:1.469367E-39)
            if (r7 == r1) goto L_0x0346
            long r1 = (long) r7
            r3 = r29
            r6 = r25
            r4 = r27
            r4.putInt(r3, r1, r6)
        L_0x0346:
            r4 = r32
            if (r0 != r4) goto L_0x034b
            return
        L_0x034b:
            com.google.android.gms.internal.gtm.zzxu r0 = com.google.android.gms.internal.gtm.zzxu.zzg()
            throw r0
        L_0x0350:
            r4 = r13
            r3 = r14
            r5 = 0
            r0 = r28
            r1 = r29
            r2 = r30
            r3 = r31
            r4 = r32
            r6 = r33
            r0.zzc(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzyx.zzi(java.lang.Object, byte[], int, int, com.google.android.gms.internal.gtm.zztp):void");
    }

    public final boolean zzj(Object obj, Object obj2) {
        boolean z10;
        int length = this.zzc.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int zzz = zzz(i10);
            long j10 = (long) (zzz & 1048575);
            switch (zzy(zzz)) {
                case 0:
                    if (zzQ(obj, obj2, i10) && Double.doubleToLongBits(zzaai.zza(obj, j10)) == Double.doubleToLongBits(zzaai.zza(obj2, j10))) {
                        continue;
                    }
                case 1:
                    if (zzQ(obj, obj2, i10) && Float.floatToIntBits(zzaai.zzb(obj, j10)) == Float.floatToIntBits(zzaai.zzb(obj2, j10))) {
                        continue;
                    }
                case 2:
                    if (zzQ(obj, obj2, i10) && zzaai.zzd(obj, j10) == zzaai.zzd(obj2, j10)) {
                        continue;
                    }
                case 3:
                    if (zzQ(obj, obj2, i10) && zzaai.zzd(obj, j10) == zzaai.zzd(obj2, j10)) {
                        continue;
                    }
                case 4:
                    if (zzQ(obj, obj2, i10) && zzaai.zzc(obj, j10) == zzaai.zzc(obj2, j10)) {
                        continue;
                    }
                case 5:
                    if (zzQ(obj, obj2, i10) && zzaai.zzd(obj, j10) == zzaai.zzd(obj2, j10)) {
                        continue;
                    }
                case 6:
                    if (zzQ(obj, obj2, i10) && zzaai.zzc(obj, j10) == zzaai.zzc(obj2, j10)) {
                        continue;
                    }
                case 7:
                    if (zzQ(obj, obj2, i10) && zzaai.zzw(obj, j10) == zzaai.zzw(obj2, j10)) {
                        continue;
                    }
                case 8:
                    if (zzQ(obj, obj2, i10) && zzzj.zzF(zzaai.zzf(obj, j10), zzaai.zzf(obj2, j10))) {
                        continue;
                    }
                case 9:
                    if (zzQ(obj, obj2, i10) && zzzj.zzF(zzaai.zzf(obj, j10), zzaai.zzf(obj2, j10))) {
                        continue;
                    }
                case 10:
                    if (zzQ(obj, obj2, i10) && zzzj.zzF(zzaai.zzf(obj, j10), zzaai.zzf(obj2, j10))) {
                        continue;
                    }
                case 11:
                    if (zzQ(obj, obj2, i10) && zzaai.zzc(obj, j10) == zzaai.zzc(obj2, j10)) {
                        continue;
                    }
                case 12:
                    if (zzQ(obj, obj2, i10) && zzaai.zzc(obj, j10) == zzaai.zzc(obj2, j10)) {
                        continue;
                    }
                case 13:
                    if (zzQ(obj, obj2, i10) && zzaai.zzc(obj, j10) == zzaai.zzc(obj2, j10)) {
                        continue;
                    }
                case 14:
                    if (zzQ(obj, obj2, i10) && zzaai.zzd(obj, j10) == zzaai.zzd(obj2, j10)) {
                        continue;
                    }
                case 15:
                    if (zzQ(obj, obj2, i10) && zzaai.zzc(obj, j10) == zzaai.zzc(obj2, j10)) {
                        continue;
                    }
                case 16:
                    if (zzQ(obj, obj2, i10) && zzaai.zzd(obj, j10) == zzaai.zzd(obj2, j10)) {
                        continue;
                    }
                case 17:
                    if (zzQ(obj, obj2, i10) && zzzj.zzF(zzaai.zzf(obj, j10), zzaai.zzf(obj2, j10))) {
                        continue;
                    }
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    z10 = zzzj.zzF(zzaai.zzf(obj, j10), zzaai.zzf(obj2, j10));
                    break;
                case 50:
                    z10 = zzzj.zzF(zzaai.zzf(obj, j10), zzaai.zzf(obj2, j10));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long zzw = (long) (zzw(i10) & 1048575);
                    if (zzaai.zzc(obj, zzw) == zzaai.zzc(obj2, zzw) && zzzj.zzF(zzaai.zzf(obj, j10), zzaai.zzf(obj2, j10))) {
                        continue;
                    }
            }
            if (!z10) {
                return false;
            }
        }
        if (!this.zzn.zzd(obj).equals(this.zzn.zzd(obj2))) {
            return false;
        }
        if (this.zzh) {
            return this.zzo.zzb(obj).equals(this.zzo.zzb(obj2));
        }
        return true;
    }

    public final boolean zzk(Object obj) {
        int i10;
        int i11;
        Object obj2 = obj;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i14 < this.zzk) {
            int i15 = this.zzj[i14];
            int i16 = this.zzc[i15];
            int zzz = zzz(i15);
            int i17 = this.zzc[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i12) {
                if (i18 != 1048575) {
                    i13 = zzb.getInt(obj2, (long) i18);
                }
                i10 = i13;
                i11 = i18;
            } else {
                i11 = i12;
                i10 = i13;
            }
            if ((268435456 & zzz) != 0 && !zzT(obj, i15, i11, i10, i19)) {
                return false;
            }
            int zzy = zzy(zzz);
            if (zzy != 9 && zzy != 17) {
                if (zzy != 27) {
                    if (zzy == 60 || zzy == 68) {
                        if (zzW(obj2, i16, i15) && !zzU(obj2, zzz, zzC(i15))) {
                            return false;
                        }
                    } else if (zzy != 49) {
                        if (zzy == 50 && !((zzyo) zzaai.zzf(obj2, (long) (zzz & 1048575))).isEmpty()) {
                            zzyn zzyn = (zzyn) zzE(i15);
                            throw null;
                        }
                    }
                }
                List list = (List) zzaai.zzf(obj2, (long) (zzz & 1048575));
                if (!list.isEmpty()) {
                    zzzh zzC = zzC(i15);
                    for (int i20 = 0; i20 < list.size(); i20++) {
                        if (!zzC.zzk(list.get(i20))) {
                            return false;
                        }
                    }
                    continue;
                } else {
                    continue;
                }
            } else if (zzT(obj, i15, i11, i10, i19) && !zzU(obj2, zzz, zzC(i15))) {
                return false;
            }
            i14++;
            i12 = i11;
            i13 = i10;
        }
        if (!this.zzh || this.zzo.zzb(obj2).zzm()) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: java.util.Map$Entry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v144, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v23, resolved type: java.util.Map$Entry} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x0510  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x055a  */
    /* JADX WARNING: Removed duplicated region for block: B:338:0x09ec  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzm(java.lang.Object r18, com.google.android.gms.internal.gtm.zzur r19) throws java.io.IOException {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            com.google.android.gms.internal.gtm.zzaao r3 = com.google.android.gms.internal.gtm.zzaao.DOUBLE
            int r3 = r0.zzp
            int r3 = r3 + -1
            r5 = 1
            r6 = 0
            r7 = 1048575(0xfffff, float:1.469367E-39)
            if (r3 == 0) goto L_0x052f
            boolean r3 = r0.zzh
            if (r3 == 0) goto L_0x0030
            com.google.android.gms.internal.gtm.zzwu r3 = r0.zzo
            com.google.android.gms.internal.gtm.zzwy r3 = r3.zzb(r1)
            com.google.android.gms.internal.gtm.zzzu r8 = r3.zza
            boolean r8 = r8.isEmpty()
            if (r8 != 0) goto L_0x0030
            java.util.Iterator r3 = r3.zzg()
            java.lang.Object r8 = r3.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            goto L_0x0032
        L_0x0030:
            r3 = 0
            r8 = 0
        L_0x0032:
            int[] r9 = r0.zzc
            int r9 = r9.length
            r10 = 0
        L_0x0036:
            if (r10 >= r9) goto L_0x050e
            int r11 = r0.zzz(r10)
            int[] r12 = r0.zzc
            r12 = r12[r10]
        L_0x0040:
            if (r8 == 0) goto L_0x005e
            com.google.android.gms.internal.gtm.zzwu r13 = r0.zzo
            int r13 = r13.zza(r8)
            if (r13 > r12) goto L_0x005e
            com.google.android.gms.internal.gtm.zzwu r13 = r0.zzo
            r13.zzj(r2, r8)
            boolean r8 = r3.hasNext()
            if (r8 == 0) goto L_0x005c
            java.lang.Object r8 = r3.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            goto L_0x0040
        L_0x005c:
            r8 = 0
            goto L_0x0040
        L_0x005e:
            int r13 = zzy(r11)
            switch(r13) {
                case 0: goto L_0x04fb;
                case 1: goto L_0x04eb;
                case 2: goto L_0x04db;
                case 3: goto L_0x04cb;
                case 4: goto L_0x04bb;
                case 5: goto L_0x04ab;
                case 6: goto L_0x049b;
                case 7: goto L_0x048a;
                case 8: goto L_0x0479;
                case 9: goto L_0x0464;
                case 10: goto L_0x0451;
                case 11: goto L_0x0440;
                case 12: goto L_0x042f;
                case 13: goto L_0x041e;
                case 14: goto L_0x040d;
                case 15: goto L_0x03fc;
                case 16: goto L_0x03eb;
                case 17: goto L_0x03d6;
                case 18: goto L_0x03c5;
                case 19: goto L_0x03b4;
                case 20: goto L_0x03a3;
                case 21: goto L_0x0392;
                case 22: goto L_0x0381;
                case 23: goto L_0x0370;
                case 24: goto L_0x035f;
                case 25: goto L_0x034e;
                case 26: goto L_0x033d;
                case 27: goto L_0x0328;
                case 28: goto L_0x0317;
                case 29: goto L_0x0306;
                case 30: goto L_0x02f5;
                case 31: goto L_0x02e4;
                case 32: goto L_0x02d3;
                case 33: goto L_0x02c2;
                case 34: goto L_0x02b1;
                case 35: goto L_0x02a0;
                case 36: goto L_0x028f;
                case 37: goto L_0x027e;
                case 38: goto L_0x026d;
                case 39: goto L_0x025c;
                case 40: goto L_0x024b;
                case 41: goto L_0x023a;
                case 42: goto L_0x0229;
                case 43: goto L_0x0218;
                case 44: goto L_0x0207;
                case 45: goto L_0x01f6;
                case 46: goto L_0x01e5;
                case 47: goto L_0x01d4;
                case 48: goto L_0x01c3;
                case 49: goto L_0x01ae;
                case 50: goto L_0x01a3;
                case 51: goto L_0x0192;
                case 52: goto L_0x0181;
                case 53: goto L_0x0170;
                case 54: goto L_0x015f;
                case 55: goto L_0x014e;
                case 56: goto L_0x013d;
                case 57: goto L_0x012c;
                case 58: goto L_0x011b;
                case 59: goto L_0x010a;
                case 60: goto L_0x00f5;
                case 61: goto L_0x00e2;
                case 62: goto L_0x00d1;
                case 63: goto L_0x00c0;
                case 64: goto L_0x00af;
                case 65: goto L_0x009e;
                case 66: goto L_0x008d;
                case 67: goto L_0x007c;
                case 68: goto L_0x0067;
                default: goto L_0x0065;
            }
        L_0x0065:
            goto L_0x050a
        L_0x0067:
            boolean r13 = r0.zzW(r1, r12, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            com.google.android.gms.internal.gtm.zzzh r13 = r0.zzC(r10)
            r2.zzq(r12, r11, r13)
            goto L_0x050a
        L_0x007c:
            boolean r13 = r0.zzW(r1, r12, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = zzA(r1, r13)
            r2.zzD(r12, r13)
            goto L_0x050a
        L_0x008d:
            boolean r13 = r0.zzW(r1, r12, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = zzq(r1, r13)
            r2.zzB(r12, r11)
            goto L_0x050a
        L_0x009e:
            boolean r13 = r0.zzW(r1, r12, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = zzA(r1, r13)
            r2.zzz(r12, r13)
            goto L_0x050a
        L_0x00af:
            boolean r13 = r0.zzW(r1, r12, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = zzq(r1, r13)
            r2.zzx(r12, r11)
            goto L_0x050a
        L_0x00c0:
            boolean r13 = r0.zzW(r1, r12, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = zzq(r1, r13)
            r2.zzi(r12, r11)
            goto L_0x050a
        L_0x00d1:
            boolean r13 = r0.zzW(r1, r12, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = zzq(r1, r13)
            r2.zzI(r12, r11)
            goto L_0x050a
        L_0x00e2:
            boolean r13 = r0.zzW(r1, r12, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            com.google.android.gms.internal.gtm.zzud r11 = (com.google.android.gms.internal.gtm.zzud) r11
            r2.zzd(r12, r11)
            goto L_0x050a
        L_0x00f5:
            boolean r13 = r0.zzW(r1, r12, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            com.google.android.gms.internal.gtm.zzzh r13 = r0.zzC(r10)
            r2.zzv(r12, r11, r13)
            goto L_0x050a
        L_0x010a:
            boolean r13 = r0.zzW(r1, r12, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            zzZ(r12, r11, r2)
            goto L_0x050a
        L_0x011b:
            boolean r13 = r0.zzW(r1, r12, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            boolean r11 = zzX(r1, r13)
            r2.zzb(r12, r11)
            goto L_0x050a
        L_0x012c:
            boolean r13 = r0.zzW(r1, r12, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = zzq(r1, r13)
            r2.zzk(r12, r11)
            goto L_0x050a
        L_0x013d:
            boolean r13 = r0.zzW(r1, r12, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = zzA(r1, r13)
            r2.zzm(r12, r13)
            goto L_0x050a
        L_0x014e:
            boolean r13 = r0.zzW(r1, r12, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = zzq(r1, r13)
            r2.zzr(r12, r11)
            goto L_0x050a
        L_0x015f:
            boolean r13 = r0.zzW(r1, r12, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = zzA(r1, r13)
            r2.zzK(r12, r13)
            goto L_0x050a
        L_0x0170:
            boolean r13 = r0.zzW(r1, r12, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = zzA(r1, r13)
            r2.zzt(r12, r13)
            goto L_0x050a
        L_0x0181:
            boolean r13 = r0.zzW(r1, r12, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            float r11 = zzo(r1, r13)
            r2.zzo(r12, r11)
            goto L_0x050a
        L_0x0192:
            boolean r13 = r0.zzW(r1, r12, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            double r13 = zzn(r1, r13)
            r2.zzf(r12, r13)
            goto L_0x050a
        L_0x01a3:
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            r0.zzY(r2, r12, r11, r10)
            goto L_0x050a
        L_0x01ae:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzh r13 = r0.zzC(r10)
            com.google.android.gms.internal.gtm.zzzj.zzN(r12, r11, r2, r13)
            goto L_0x050a
        L_0x01c3:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzU(r12, r11, r2, r5)
            goto L_0x050a
        L_0x01d4:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzT(r12, r11, r2, r5)
            goto L_0x050a
        L_0x01e5:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzS(r12, r11, r2, r5)
            goto L_0x050a
        L_0x01f6:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzR(r12, r11, r2, r5)
            goto L_0x050a
        L_0x0207:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzJ(r12, r11, r2, r5)
            goto L_0x050a
        L_0x0218:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzW(r12, r11, r2, r5)
            goto L_0x050a
        L_0x0229:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzG(r12, r11, r2, r5)
            goto L_0x050a
        L_0x023a:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzK(r12, r11, r2, r5)
            goto L_0x050a
        L_0x024b:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzL(r12, r11, r2, r5)
            goto L_0x050a
        L_0x025c:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzO(r12, r11, r2, r5)
            goto L_0x050a
        L_0x026d:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzX(r12, r11, r2, r5)
            goto L_0x050a
        L_0x027e:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzP(r12, r11, r2, r5)
            goto L_0x050a
        L_0x028f:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzM(r12, r11, r2, r5)
            goto L_0x050a
        L_0x02a0:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzI(r12, r11, r2, r5)
            goto L_0x050a
        L_0x02b1:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzU(r12, r11, r2, r6)
            goto L_0x050a
        L_0x02c2:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzT(r12, r11, r2, r6)
            goto L_0x050a
        L_0x02d3:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzS(r12, r11, r2, r6)
            goto L_0x050a
        L_0x02e4:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzR(r12, r11, r2, r6)
            goto L_0x050a
        L_0x02f5:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzJ(r12, r11, r2, r6)
            goto L_0x050a
        L_0x0306:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzW(r12, r11, r2, r6)
            goto L_0x050a
        L_0x0317:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzH(r12, r11, r2)
            goto L_0x050a
        L_0x0328:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzh r13 = r0.zzC(r10)
            com.google.android.gms.internal.gtm.zzzj.zzQ(r12, r11, r2, r13)
            goto L_0x050a
        L_0x033d:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzV(r12, r11, r2)
            goto L_0x050a
        L_0x034e:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzG(r12, r11, r2, r6)
            goto L_0x050a
        L_0x035f:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzK(r12, r11, r2, r6)
            goto L_0x050a
        L_0x0370:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzL(r12, r11, r2, r6)
            goto L_0x050a
        L_0x0381:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzO(r12, r11, r2, r6)
            goto L_0x050a
        L_0x0392:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzX(r12, r11, r2, r6)
            goto L_0x050a
        L_0x03a3:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzP(r12, r11, r2, r6)
            goto L_0x050a
        L_0x03b4:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzM(r12, r11, r2, r6)
            goto L_0x050a
        L_0x03c5:
            int[] r12 = r0.zzc
            r12 = r12[r10]
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            java.util.List r11 = (java.util.List) r11
            com.google.android.gms.internal.gtm.zzzj.zzI(r12, r11, r2, r6)
            goto L_0x050a
        L_0x03d6:
            boolean r13 = r0.zzS(r1, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            com.google.android.gms.internal.gtm.zzzh r13 = r0.zzC(r10)
            r2.zzq(r12, r11, r13)
            goto L_0x050a
        L_0x03eb:
            boolean r13 = r0.zzS(r1, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = com.google.android.gms.internal.gtm.zzaai.zzd(r1, r13)
            r2.zzD(r12, r13)
            goto L_0x050a
        L_0x03fc:
            boolean r13 = r0.zzS(r1, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = com.google.android.gms.internal.gtm.zzaai.zzc(r1, r13)
            r2.zzB(r12, r11)
            goto L_0x050a
        L_0x040d:
            boolean r13 = r0.zzS(r1, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = com.google.android.gms.internal.gtm.zzaai.zzd(r1, r13)
            r2.zzz(r12, r13)
            goto L_0x050a
        L_0x041e:
            boolean r13 = r0.zzS(r1, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = com.google.android.gms.internal.gtm.zzaai.zzc(r1, r13)
            r2.zzx(r12, r11)
            goto L_0x050a
        L_0x042f:
            boolean r13 = r0.zzS(r1, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = com.google.android.gms.internal.gtm.zzaai.zzc(r1, r13)
            r2.zzi(r12, r11)
            goto L_0x050a
        L_0x0440:
            boolean r13 = r0.zzS(r1, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = com.google.android.gms.internal.gtm.zzaai.zzc(r1, r13)
            r2.zzI(r12, r11)
            goto L_0x050a
        L_0x0451:
            boolean r13 = r0.zzS(r1, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            com.google.android.gms.internal.gtm.zzud r11 = (com.google.android.gms.internal.gtm.zzud) r11
            r2.zzd(r12, r11)
            goto L_0x050a
        L_0x0464:
            boolean r13 = r0.zzS(r1, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            com.google.android.gms.internal.gtm.zzzh r13 = r0.zzC(r10)
            r2.zzv(r12, r11, r13)
            goto L_0x050a
        L_0x0479:
            boolean r13 = r0.zzS(r1, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            java.lang.Object r11 = com.google.android.gms.internal.gtm.zzaai.zzf(r1, r13)
            zzZ(r12, r11, r2)
            goto L_0x050a
        L_0x048a:
            boolean r13 = r0.zzS(r1, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            boolean r11 = com.google.android.gms.internal.gtm.zzaai.zzw(r1, r13)
            r2.zzb(r12, r11)
            goto L_0x050a
        L_0x049b:
            boolean r13 = r0.zzS(r1, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = com.google.android.gms.internal.gtm.zzaai.zzc(r1, r13)
            r2.zzk(r12, r11)
            goto L_0x050a
        L_0x04ab:
            boolean r13 = r0.zzS(r1, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = com.google.android.gms.internal.gtm.zzaai.zzd(r1, r13)
            r2.zzm(r12, r13)
            goto L_0x050a
        L_0x04bb:
            boolean r13 = r0.zzS(r1, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            int r11 = com.google.android.gms.internal.gtm.zzaai.zzc(r1, r13)
            r2.zzr(r12, r11)
            goto L_0x050a
        L_0x04cb:
            boolean r13 = r0.zzS(r1, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = com.google.android.gms.internal.gtm.zzaai.zzd(r1, r13)
            r2.zzK(r12, r13)
            goto L_0x050a
        L_0x04db:
            boolean r13 = r0.zzS(r1, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            long r13 = com.google.android.gms.internal.gtm.zzaai.zzd(r1, r13)
            r2.zzt(r12, r13)
            goto L_0x050a
        L_0x04eb:
            boolean r13 = r0.zzS(r1, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            float r11 = com.google.android.gms.internal.gtm.zzaai.zzb(r1, r13)
            r2.zzo(r12, r11)
            goto L_0x050a
        L_0x04fb:
            boolean r13 = r0.zzS(r1, r10)
            if (r13 == 0) goto L_0x050a
            r11 = r11 & r7
            long r13 = (long) r11
            double r13 = com.google.android.gms.internal.gtm.zzaai.zza(r1, r13)
            r2.zzf(r12, r13)
        L_0x050a:
            int r10 = r10 + 3
            goto L_0x0036
        L_0x050e:
            if (r8 == 0) goto L_0x0525
            com.google.android.gms.internal.gtm.zzwu r5 = r0.zzo
            r5.zzj(r2, r8)
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x0523
            java.lang.Object r5 = r3.next()
            r8 = r5
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            goto L_0x050e
        L_0x0523:
            r8 = 0
            goto L_0x050e
        L_0x0525:
            com.google.android.gms.internal.gtm.zzzy r3 = r0.zzn
            java.lang.Object r1 = r3.zzd(r1)
            r3.zzs(r1, r2)
            return
        L_0x052f:
            boolean r3 = r0.zzh
            if (r3 == 0) goto L_0x054c
            com.google.android.gms.internal.gtm.zzwu r3 = r0.zzo
            com.google.android.gms.internal.gtm.zzwy r3 = r3.zzb(r1)
            com.google.android.gms.internal.gtm.zzzu r8 = r3.zza
            boolean r8 = r8.isEmpty()
            if (r8 != 0) goto L_0x054c
            java.util.Iterator r3 = r3.zzg()
            java.lang.Object r8 = r3.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            goto L_0x054e
        L_0x054c:
            r3 = 0
            r8 = 0
        L_0x054e:
            int[] r9 = r0.zzc
            int r9 = r9.length
            sun.misc.Unsafe r10 = zzb
            r11 = 0
            r12 = 1048575(0xfffff, float:1.469367E-39)
            r13 = 0
        L_0x0558:
            if (r11 >= r9) goto L_0x09ea
            int r14 = r0.zzz(r11)
            int[] r15 = r0.zzc
            r4 = r15[r11]
            int r6 = zzy(r14)
            r5 = 17
            if (r6 > r5) goto L_0x057e
            int r5 = r11 + 2
            r5 = r15[r5]
            r15 = r5 & r7
            if (r15 == r12) goto L_0x0578
            long r12 = (long) r15
            int r13 = r10.getInt(r1, r12)
            r12 = r15
        L_0x0578:
            int r5 = r5 >>> 20
            r15 = 1
            int r5 = r15 << r5
            goto L_0x057f
        L_0x057e:
            r5 = 0
        L_0x057f:
            if (r8 == 0) goto L_0x059d
            com.google.android.gms.internal.gtm.zzwu r15 = r0.zzo
            int r15 = r15.zza(r8)
            if (r15 > r4) goto L_0x059d
            com.google.android.gms.internal.gtm.zzwu r15 = r0.zzo
            r15.zzj(r2, r8)
            boolean r8 = r3.hasNext()
            if (r8 == 0) goto L_0x059b
            java.lang.Object r8 = r3.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            goto L_0x057f
        L_0x059b:
            r8 = 0
            goto L_0x057f
        L_0x059d:
            r14 = r14 & r7
            long r14 = (long) r14
            switch(r6) {
                case 0: goto L_0x09d7;
                case 1: goto L_0x09c9;
                case 2: goto L_0x09bb;
                case 3: goto L_0x09ad;
                case 4: goto L_0x099f;
                case 5: goto L_0x0991;
                case 6: goto L_0x0983;
                case 7: goto L_0x0975;
                case 8: goto L_0x0966;
                case 9: goto L_0x0953;
                case 10: goto L_0x0942;
                case 11: goto L_0x0933;
                case 12: goto L_0x0924;
                case 13: goto L_0x0915;
                case 14: goto L_0x0906;
                case 15: goto L_0x08f7;
                case 16: goto L_0x08e8;
                case 17: goto L_0x08d5;
                case 18: goto L_0x08c4;
                case 19: goto L_0x08b3;
                case 20: goto L_0x08a2;
                case 21: goto L_0x0891;
                case 22: goto L_0x0880;
                case 23: goto L_0x086f;
                case 24: goto L_0x085e;
                case 25: goto L_0x084d;
                case 26: goto L_0x083d;
                case 27: goto L_0x0829;
                case 28: goto L_0x0819;
                case 29: goto L_0x0808;
                case 30: goto L_0x07f7;
                case 31: goto L_0x07e6;
                case 32: goto L_0x07d5;
                case 33: goto L_0x07c4;
                case 34: goto L_0x07b3;
                case 35: goto L_0x07a3;
                case 36: goto L_0x0793;
                case 37: goto L_0x0783;
                case 38: goto L_0x0773;
                case 39: goto L_0x0763;
                case 40: goto L_0x0753;
                case 41: goto L_0x0743;
                case 42: goto L_0x0733;
                case 43: goto L_0x0723;
                case 44: goto L_0x0713;
                case 45: goto L_0x0703;
                case 46: goto L_0x06f3;
                case 47: goto L_0x06e3;
                case 48: goto L_0x06d3;
                case 49: goto L_0x06c0;
                case 50: goto L_0x06b7;
                case 51: goto L_0x06a8;
                case 52: goto L_0x0699;
                case 53: goto L_0x068a;
                case 54: goto L_0x067b;
                case 55: goto L_0x066c;
                case 56: goto L_0x065d;
                case 57: goto L_0x064e;
                case 58: goto L_0x063f;
                case 59: goto L_0x0630;
                case 60: goto L_0x061d;
                case 61: goto L_0x060d;
                case 62: goto L_0x05ff;
                case 63: goto L_0x05f1;
                case 64: goto L_0x05e3;
                case 65: goto L_0x05d5;
                case 66: goto L_0x05c7;
                case 67: goto L_0x05b9;
                case 68: goto L_0x05a7;
                default: goto L_0x05a2;
            }
        L_0x05a2:
            r6 = 1
        L_0x05a3:
            r16 = 0
            goto L_0x09e4
        L_0x05a7:
            boolean r5 = r0.zzW(r1, r4, r11)
            if (r5 == 0) goto L_0x05a2
            java.lang.Object r5 = r10.getObject(r1, r14)
            com.google.android.gms.internal.gtm.zzzh r6 = r0.zzC(r11)
            r2.zzq(r4, r5, r6)
            goto L_0x05a2
        L_0x05b9:
            boolean r5 = r0.zzW(r1, r4, r11)
            if (r5 == 0) goto L_0x05a2
            long r5 = zzA(r1, r14)
            r2.zzD(r4, r5)
            goto L_0x05a2
        L_0x05c7:
            boolean r5 = r0.zzW(r1, r4, r11)
            if (r5 == 0) goto L_0x05a2
            int r5 = zzq(r1, r14)
            r2.zzB(r4, r5)
            goto L_0x05a2
        L_0x05d5:
            boolean r5 = r0.zzW(r1, r4, r11)
            if (r5 == 0) goto L_0x05a2
            long r5 = zzA(r1, r14)
            r2.zzz(r4, r5)
            goto L_0x05a2
        L_0x05e3:
            boolean r5 = r0.zzW(r1, r4, r11)
            if (r5 == 0) goto L_0x05a2
            int r5 = zzq(r1, r14)
            r2.zzx(r4, r5)
            goto L_0x05a2
        L_0x05f1:
            boolean r5 = r0.zzW(r1, r4, r11)
            if (r5 == 0) goto L_0x05a2
            int r5 = zzq(r1, r14)
            r2.zzi(r4, r5)
            goto L_0x05a2
        L_0x05ff:
            boolean r5 = r0.zzW(r1, r4, r11)
            if (r5 == 0) goto L_0x05a2
            int r5 = zzq(r1, r14)
            r2.zzI(r4, r5)
            goto L_0x05a2
        L_0x060d:
            boolean r5 = r0.zzW(r1, r4, r11)
            if (r5 == 0) goto L_0x05a2
            java.lang.Object r5 = r10.getObject(r1, r14)
            com.google.android.gms.internal.gtm.zzud r5 = (com.google.android.gms.internal.gtm.zzud) r5
            r2.zzd(r4, r5)
            goto L_0x05a2
        L_0x061d:
            boolean r5 = r0.zzW(r1, r4, r11)
            if (r5 == 0) goto L_0x05a2
            java.lang.Object r5 = r10.getObject(r1, r14)
            com.google.android.gms.internal.gtm.zzzh r6 = r0.zzC(r11)
            r2.zzv(r4, r5, r6)
            goto L_0x05a2
        L_0x0630:
            boolean r5 = r0.zzW(r1, r4, r11)
            if (r5 == 0) goto L_0x05a2
            java.lang.Object r5 = r10.getObject(r1, r14)
            zzZ(r4, r5, r2)
            goto L_0x05a2
        L_0x063f:
            boolean r5 = r0.zzW(r1, r4, r11)
            if (r5 == 0) goto L_0x05a2
            boolean r5 = zzX(r1, r14)
            r2.zzb(r4, r5)
            goto L_0x05a2
        L_0x064e:
            boolean r5 = r0.zzW(r1, r4, r11)
            if (r5 == 0) goto L_0x05a2
            int r5 = zzq(r1, r14)
            r2.zzk(r4, r5)
            goto L_0x05a2
        L_0x065d:
            boolean r5 = r0.zzW(r1, r4, r11)
            if (r5 == 0) goto L_0x05a2
            long r5 = zzA(r1, r14)
            r2.zzm(r4, r5)
            goto L_0x05a2
        L_0x066c:
            boolean r5 = r0.zzW(r1, r4, r11)
            if (r5 == 0) goto L_0x05a2
            int r5 = zzq(r1, r14)
            r2.zzr(r4, r5)
            goto L_0x05a2
        L_0x067b:
            boolean r5 = r0.zzW(r1, r4, r11)
            if (r5 == 0) goto L_0x05a2
            long r5 = zzA(r1, r14)
            r2.zzK(r4, r5)
            goto L_0x05a2
        L_0x068a:
            boolean r5 = r0.zzW(r1, r4, r11)
            if (r5 == 0) goto L_0x05a2
            long r5 = zzA(r1, r14)
            r2.zzt(r4, r5)
            goto L_0x05a2
        L_0x0699:
            boolean r5 = r0.zzW(r1, r4, r11)
            if (r5 == 0) goto L_0x05a2
            float r5 = zzo(r1, r14)
            r2.zzo(r4, r5)
            goto L_0x05a2
        L_0x06a8:
            boolean r5 = r0.zzW(r1, r4, r11)
            if (r5 == 0) goto L_0x05a2
            double r5 = zzn(r1, r14)
            r2.zzf(r4, r5)
            goto L_0x05a2
        L_0x06b7:
            java.lang.Object r5 = r10.getObject(r1, r14)
            r0.zzY(r2, r4, r5, r11)
            goto L_0x05a2
        L_0x06c0:
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.gtm.zzzh r6 = r0.zzC(r11)
            com.google.android.gms.internal.gtm.zzzj.zzN(r4, r5, r2, r6)
            goto L_0x05a2
        L_0x06d3:
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            r6 = 1
            com.google.android.gms.internal.gtm.zzzj.zzU(r4, r5, r2, r6)
            goto L_0x05a3
        L_0x06e3:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.gtm.zzzj.zzT(r4, r5, r2, r6)
            goto L_0x05a3
        L_0x06f3:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.gtm.zzzj.zzS(r4, r5, r2, r6)
            goto L_0x05a3
        L_0x0703:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.gtm.zzzj.zzR(r4, r5, r2, r6)
            goto L_0x05a3
        L_0x0713:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.gtm.zzzj.zzJ(r4, r5, r2, r6)
            goto L_0x05a3
        L_0x0723:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.gtm.zzzj.zzW(r4, r5, r2, r6)
            goto L_0x05a3
        L_0x0733:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.gtm.zzzj.zzG(r4, r5, r2, r6)
            goto L_0x05a3
        L_0x0743:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.gtm.zzzj.zzK(r4, r5, r2, r6)
            goto L_0x05a3
        L_0x0753:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.gtm.zzzj.zzL(r4, r5, r2, r6)
            goto L_0x05a3
        L_0x0763:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.gtm.zzzj.zzO(r4, r5, r2, r6)
            goto L_0x05a3
        L_0x0773:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.gtm.zzzj.zzX(r4, r5, r2, r6)
            goto L_0x05a3
        L_0x0783:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.gtm.zzzj.zzP(r4, r5, r2, r6)
            goto L_0x05a3
        L_0x0793:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.gtm.zzzj.zzM(r4, r5, r2, r6)
            goto L_0x05a3
        L_0x07a3:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.gtm.zzzj.zzI(r4, r5, r2, r6)
            goto L_0x05a3
        L_0x07b3:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            r14 = 0
            com.google.android.gms.internal.gtm.zzzj.zzU(r4, r5, r2, r14)
            goto L_0x05a3
        L_0x07c4:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.gtm.zzzj.zzT(r5, r14, r2, r4)
            goto L_0x05a3
        L_0x07d5:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.gtm.zzzj.zzS(r5, r14, r2, r4)
            goto L_0x05a3
        L_0x07e6:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.gtm.zzzj.zzR(r5, r14, r2, r4)
            goto L_0x05a3
        L_0x07f7:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.gtm.zzzj.zzJ(r5, r14, r2, r4)
            goto L_0x05a3
        L_0x0808:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.gtm.zzzj.zzW(r5, r14, r2, r4)
            goto L_0x05a3
        L_0x0819:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.gtm.zzzj.zzH(r4, r5, r2)
            goto L_0x05a3
        L_0x0829:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.gtm.zzzh r14 = r0.zzC(r11)
            com.google.android.gms.internal.gtm.zzzj.zzQ(r4, r5, r2, r14)
            goto L_0x05a3
        L_0x083d:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            com.google.android.gms.internal.gtm.zzzj.zzV(r4, r5, r2)
            goto L_0x05a3
        L_0x084d:
            r6 = 1
            int[] r4 = r0.zzc
            r4 = r4[r11]
            java.lang.Object r5 = r10.getObject(r1, r14)
            java.util.List r5 = (java.util.List) r5
            r14 = 0
            com.google.android.gms.internal.gtm.zzzj.zzG(r4, r5, r2, r14)
            goto L_0x05a3
        L_0x085e:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.gtm.zzzj.zzK(r5, r14, r2, r4)
            goto L_0x05a3
        L_0x086f:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.gtm.zzzj.zzL(r5, r14, r2, r4)
            goto L_0x05a3
        L_0x0880:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.gtm.zzzj.zzO(r5, r14, r2, r4)
            goto L_0x05a3
        L_0x0891:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.gtm.zzzj.zzX(r5, r14, r2, r4)
            goto L_0x05a3
        L_0x08a2:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.gtm.zzzj.zzP(r5, r14, r2, r4)
            goto L_0x05a3
        L_0x08b3:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.gtm.zzzj.zzM(r5, r14, r2, r4)
            goto L_0x05a3
        L_0x08c4:
            r4 = 0
            r6 = 1
            int[] r5 = r0.zzc
            r5 = r5[r11]
            java.lang.Object r14 = r10.getObject(r1, r14)
            java.util.List r14 = (java.util.List) r14
            com.google.android.gms.internal.gtm.zzzj.zzI(r5, r14, r2, r4)
            goto L_0x05a3
        L_0x08d5:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x09e4
            java.lang.Object r5 = r10.getObject(r1, r14)
            com.google.android.gms.internal.gtm.zzzh r14 = r0.zzC(r11)
            r2.zzq(r4, r5, r14)
            goto L_0x09e4
        L_0x08e8:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x09e4
            long r14 = r10.getLong(r1, r14)
            r2.zzD(r4, r14)
            goto L_0x09e4
        L_0x08f7:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x09e4
            int r5 = r10.getInt(r1, r14)
            r2.zzB(r4, r5)
            goto L_0x09e4
        L_0x0906:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x09e4
            long r14 = r10.getLong(r1, r14)
            r2.zzz(r4, r14)
            goto L_0x09e4
        L_0x0915:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x09e4
            int r5 = r10.getInt(r1, r14)
            r2.zzx(r4, r5)
            goto L_0x09e4
        L_0x0924:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x09e4
            int r5 = r10.getInt(r1, r14)
            r2.zzi(r4, r5)
            goto L_0x09e4
        L_0x0933:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x09e4
            int r5 = r10.getInt(r1, r14)
            r2.zzI(r4, r5)
            goto L_0x09e4
        L_0x0942:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x09e4
            java.lang.Object r5 = r10.getObject(r1, r14)
            com.google.android.gms.internal.gtm.zzud r5 = (com.google.android.gms.internal.gtm.zzud) r5
            r2.zzd(r4, r5)
            goto L_0x09e4
        L_0x0953:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x09e4
            java.lang.Object r5 = r10.getObject(r1, r14)
            com.google.android.gms.internal.gtm.zzzh r14 = r0.zzC(r11)
            r2.zzv(r4, r5, r14)
            goto L_0x09e4
        L_0x0966:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x09e4
            java.lang.Object r5 = r10.getObject(r1, r14)
            zzZ(r4, r5, r2)
            goto L_0x09e4
        L_0x0975:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x09e4
            boolean r5 = com.google.android.gms.internal.gtm.zzaai.zzw(r1, r14)
            r2.zzb(r4, r5)
            goto L_0x09e4
        L_0x0983:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x09e4
            int r5 = r10.getInt(r1, r14)
            r2.zzk(r4, r5)
            goto L_0x09e4
        L_0x0991:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x09e4
            long r14 = r10.getLong(r1, r14)
            r2.zzm(r4, r14)
            goto L_0x09e4
        L_0x099f:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x09e4
            int r5 = r10.getInt(r1, r14)
            r2.zzr(r4, r5)
            goto L_0x09e4
        L_0x09ad:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x09e4
            long r14 = r10.getLong(r1, r14)
            r2.zzK(r4, r14)
            goto L_0x09e4
        L_0x09bb:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x09e4
            long r14 = r10.getLong(r1, r14)
            r2.zzt(r4, r14)
            goto L_0x09e4
        L_0x09c9:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x09e4
            float r5 = com.google.android.gms.internal.gtm.zzaai.zzb(r1, r14)
            r2.zzo(r4, r5)
            goto L_0x09e4
        L_0x09d7:
            r6 = 1
            r16 = 0
            r5 = r5 & r13
            if (r5 == 0) goto L_0x09e4
            double r14 = com.google.android.gms.internal.gtm.zzaai.zza(r1, r14)
            r2.zzf(r4, r14)
        L_0x09e4:
            int r11 = r11 + 3
            r5 = 1
            r6 = 0
            goto L_0x0558
        L_0x09ea:
            if (r8 == 0) goto L_0x0a01
            com.google.android.gms.internal.gtm.zzwu r4 = r0.zzo
            r4.zzj(r2, r8)
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x09ff
            java.lang.Object r4 = r3.next()
            r8 = r4
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            goto L_0x09ea
        L_0x09ff:
            r8 = 0
            goto L_0x09ea
        L_0x0a01:
            com.google.android.gms.internal.gtm.zzzy r3 = r0.zzn
            java.lang.Object r1 = r3.zzd(r1)
            r3.zzs(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzyx.zzm(java.lang.Object, com.google.android.gms.internal.gtm.zzur):void");
    }
}
