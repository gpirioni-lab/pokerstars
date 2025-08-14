package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

final class zzgtd<T> implements zzgtt<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzguu.zzi();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzgta zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzgso zzm;
    private final zzguk zzn;
    private final zzgrd zzo;
    private final zzgtf zzp;
    private final zzgsv zzq;

    private zzgtd(int[] iArr, Object[] objArr, int i10, int i11, zzgta zzgta, int i12, boolean z10, int[] iArr2, int i13, int i14, zzgtf zzgtf, zzgso zzgso, zzguk zzguk, zzgrd zzgrd, zzgsv zzgsv) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i10;
        this.zzf = i11;
        this.zzi = zzgta instanceof zzgrq;
        boolean z11 = false;
        if (zzgrd != null && zzgrd.zzh(zzgta)) {
            z11 = true;
        }
        this.zzh = z11;
        this.zzj = iArr2;
        this.zzk = i13;
        this.zzl = i14;
        this.zzp = zzgtf;
        this.zzm = zzgso;
        this.zzn = zzguk;
        this.zzo = zzgrd;
        this.zzg = zzgta;
        this.zzq = zzgsv;
    }

    private final Object zzA(Object obj, int i10) {
        zzgtt zzx = zzx(i10);
        int zzu = zzu(i10) & 1048575;
        if (!zzN(obj, i10)) {
            return zzx.zze();
        }
        Object object = zzb.getObject(obj, (long) zzu);
        if (zzQ(object)) {
            return object;
        }
        Object zze2 = zzx.zze();
        if (object != null) {
            zzx.zzg(zze2, object);
        }
        return zze2;
    }

    private final Object zzB(Object obj, int i10, int i11) {
        zzgtt zzx = zzx(i11);
        if (!zzR(obj, i10, i11)) {
            return zzx.zze();
        }
        Object object = zzb.getObject(obj, (long) (zzu(i11) & 1048575));
        if (zzQ(object)) {
            return object;
        }
        Object zze2 = zzx.zze();
        if (object != null) {
            zzx.zzg(zze2, object);
        }
        return zze2;
    }

    private static Field zzC(Class cls, String str) {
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

    private static void zzD(Object obj) {
        if (!zzQ(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzE(Object obj, Object obj2, int i10) {
        if (zzN(obj2, i10)) {
            Unsafe unsafe = zzb;
            long zzu = (long) (zzu(i10) & 1048575);
            Object object = unsafe.getObject(obj2, zzu);
            if (object != null) {
                zzgtt zzx = zzx(i10);
                if (!zzN(obj, i10)) {
                    if (!zzQ(object)) {
                        unsafe.putObject(obj, zzu, object);
                    } else {
                        Object zze2 = zzx.zze();
                        zzx.zzg(zze2, object);
                        unsafe.putObject(obj, zzu, zze2);
                    }
                    zzH(obj, i10);
                    return;
                }
                Object object2 = unsafe.getObject(obj, zzu);
                if (!zzQ(object2)) {
                    Object zze3 = zzx.zze();
                    zzx.zzg(zze3, object2);
                    unsafe.putObject(obj, zzu, zze3);
                    object2 = zze3;
                }
                zzx.zzg(object2, object);
                return;
            }
            int i11 = this.zzc[i10];
            String obj3 = obj2.toString();
            throw new IllegalStateException("Source subfield " + i11 + " is present but null: " + obj3);
        }
    }

    private final void zzF(Object obj, Object obj2, int i10) {
        int i11 = this.zzc[i10];
        if (zzR(obj2, i11, i10)) {
            Unsafe unsafe = zzb;
            long zzu = (long) (zzu(i10) & 1048575);
            Object object = unsafe.getObject(obj2, zzu);
            if (object != null) {
                zzgtt zzx = zzx(i10);
                if (!zzR(obj, i11, i10)) {
                    if (!zzQ(object)) {
                        unsafe.putObject(obj, zzu, object);
                    } else {
                        Object zze2 = zzx.zze();
                        zzx.zzg(zze2, object);
                        unsafe.putObject(obj, zzu, zze2);
                    }
                    zzI(obj, i11, i10);
                    return;
                }
                Object object2 = unsafe.getObject(obj, zzu);
                if (!zzQ(object2)) {
                    Object zze3 = zzx.zze();
                    zzx.zzg(zze3, object2);
                    unsafe.putObject(obj, zzu, zze3);
                    object2 = zze3;
                }
                zzx.zzg(object2, object);
                return;
            }
            int i12 = this.zzc[i10];
            String obj3 = obj2.toString();
            throw new IllegalStateException("Source subfield " + i12 + " is present but null: " + obj3);
        }
    }

    private final void zzG(Object obj, int i10, zzgtl zzgtl) throws IOException {
        if (zzM(i10)) {
            zzguu.zzv(obj, (long) (i10 & 1048575), zzgtl.zzs());
        } else if (this.zzi) {
            zzguu.zzv(obj, (long) (i10 & 1048575), zzgtl.zzr());
        } else {
            zzguu.zzv(obj, (long) (i10 & 1048575), zzgtl.zzp());
        }
    }

    private final void zzH(Object obj, int i10) {
        int zzr = zzr(i10);
        long j10 = (long) (1048575 & zzr);
        if (j10 != 1048575) {
            zzguu.zzt(obj, j10, (1 << (zzr >>> 20)) | zzguu.zzd(obj, j10));
        }
    }

    private final void zzI(Object obj, int i10, int i11) {
        zzguu.zzt(obj, (long) (zzr(i11) & 1048575), i10);
    }

    private final void zzJ(Object obj, int i10, Object obj2) {
        zzb.putObject(obj, (long) (zzu(i10) & 1048575), obj2);
        zzH(obj, i10);
    }

    private final void zzK(Object obj, int i10, int i11, Object obj2) {
        zzb.putObject(obj, (long) (zzu(i11) & 1048575), obj2);
        zzI(obj, i10, i11);
    }

    private final boolean zzL(Object obj, Object obj2, int i10) {
        return zzN(obj, i10) == zzN(obj2, i10);
    }

    private static boolean zzM(int i10) {
        return (i10 & 536870912) != 0;
    }

    private final boolean zzN(Object obj, int i10) {
        int zzr = zzr(i10);
        long j10 = (long) (zzr & 1048575);
        if (j10 == 1048575) {
            int zzu = zzu(i10);
            long j11 = (long) (zzu & 1048575);
            switch (zzt(zzu)) {
                case 0:
                    if (Double.doubleToRawLongBits(zzguu.zzb(obj, j11)) != 0) {
                        return true;
                    }
                    return false;
                case 1:
                    if (Float.floatToRawIntBits(zzguu.zzc(obj, j11)) != 0) {
                        return true;
                    }
                    return false;
                case 2:
                    if (zzguu.zzf(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 3:
                    if (zzguu.zzf(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 4:
                    if (zzguu.zzd(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 5:
                    if (zzguu.zzf(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 6:
                    if (zzguu.zzd(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 7:
                    return zzguu.zzz(obj, j11);
                case 8:
                    Object zzh2 = zzguu.zzh(obj, j11);
                    if (zzh2 instanceof String) {
                        if (!((String) zzh2).isEmpty()) {
                            return true;
                        }
                        return false;
                    } else if (!(zzh2 instanceof zzgqi)) {
                        throw new IllegalArgumentException();
                    } else if (!zzgqi.zzb.equals(zzh2)) {
                        return true;
                    } else {
                        return false;
                    }
                case 9:
                    if (zzguu.zzh(obj, j11) != null) {
                        return true;
                    }
                    return false;
                case 10:
                    if (!zzgqi.zzb.equals(zzguu.zzh(obj, j11))) {
                        return true;
                    }
                    return false;
                case 11:
                    if (zzguu.zzd(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 12:
                    if (zzguu.zzd(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 13:
                    if (zzguu.zzd(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 14:
                    if (zzguu.zzf(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 15:
                    if (zzguu.zzd(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 16:
                    if (zzguu.zzf(obj, j11) != 0) {
                        return true;
                    }
                    return false;
                case 17:
                    if (zzguu.zzh(obj, j11) != null) {
                        return true;
                    }
                    return false;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            if ((zzguu.zzd(obj, j10) & (1 << (zzr >>> 20))) != 0) {
                return true;
            }
            return false;
        }
    }

    private final boolean zzO(Object obj, int i10, int i11, int i12, int i13) {
        return i11 == 1048575 ? zzN(obj, i10) : (i12 & i13) != 0;
    }

    private static boolean zzP(Object obj, int i10, zzgtt zzgtt) {
        return zzgtt.zzk(zzguu.zzh(obj, (long) (i10 & 1048575)));
    }

    private static boolean zzQ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzgrq) {
            return ((zzgrq) obj).zzaY();
        }
        return true;
    }

    private final boolean zzR(Object obj, int i10, int i11) {
        if (zzguu.zzd(obj, (long) (zzr(i11) & 1048575)) == i10) {
            return true;
        }
        return false;
    }

    private static boolean zzS(Object obj, long j10) {
        return ((Boolean) zzguu.zzh(obj, j10)).booleanValue();
    }

    private static final void zzT(int i10, Object obj, zzgqy zzgqy) throws IOException {
        if (obj instanceof String) {
            zzgqy.zzF(i10, (String) obj);
        } else {
            zzgqy.zzd(i10, (zzgqi) obj);
        }
    }

    static zzgul zzd(Object obj) {
        zzgrq zzgrq = (zzgrq) obj;
        zzgul zzgul = zzgrq.zzc;
        if (zzgul != zzgul.zzc()) {
            return zzgul;
        }
        zzgul zzf2 = zzgul.zzf();
        zzgrq.zzc = zzf2;
        return zzf2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:120:0x024e  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0251  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0269  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x026c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static com.google.android.gms.internal.ads.zzgtd zzl(java.lang.Class r30, com.google.android.gms.internal.ads.zzgsx r31, com.google.android.gms.internal.ads.zzgtf r32, com.google.android.gms.internal.ads.zzgso r33, com.google.android.gms.internal.ads.zzguk r34, com.google.android.gms.internal.ads.zzgrd r35, com.google.android.gms.internal.ads.zzgsv r36) {
        /*
            r0 = r31
            boolean r1 = r0 instanceof com.google.android.gms.internal.ads.zzgtk
            if (r1 == 0) goto L_0x03e8
            com.google.android.gms.internal.ads.zzgtk r0 = (com.google.android.gms.internal.ads.zzgtk) r0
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
            com.google.android.gms.internal.ads.zzgta r15 = r0.zza()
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
            if (r4 >= r2) goto L_0x03c3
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
            java.lang.reflect.Field r2 = zzC(r15, r2)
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
            java.lang.reflect.Field r13 = zzC(r15, r13)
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
            java.lang.reflect.Field r13 = zzC(r15, r13)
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
            java.lang.reflect.Field r5 = zzC(r15, r5)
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
            r13 = r3 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L_0x039a
            r13 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x039b
        L_0x039a:
            r13 = 0
        L_0x039b:
            r3 = r3 & 2048(0x800, float:2.87E-42)
            if (r3 == 0) goto L_0x03a2
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x03a3
        L_0x03a2:
            r3 = 0
        L_0x03a3:
            int r6 = r6 << 20
            r5 = r5 | r13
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
        L_0x03c3:
            r27 = r13
            r29 = r14
            com.google.android.gms.internal.ads.zzgtd r1 = new com.google.android.gms.internal.ads.zzgtd
            com.google.android.gms.internal.ads.zzgta r14 = r0.zza()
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
        L_0x03e8:
            com.google.android.gms.internal.ads.zzguh r0 = (com.google.android.gms.internal.ads.zzguh) r0
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgtd.zzl(java.lang.Class, com.google.android.gms.internal.ads.zzgsx, com.google.android.gms.internal.ads.zzgtf, com.google.android.gms.internal.ads.zzgso, com.google.android.gms.internal.ads.zzguk, com.google.android.gms.internal.ads.zzgrd, com.google.android.gms.internal.ads.zzgsv):com.google.android.gms.internal.ads.zzgtd");
    }

    private static double zzn(Object obj, long j10) {
        return ((Double) zzguu.zzh(obj, j10)).doubleValue();
    }

    private static float zzo(Object obj, long j10) {
        return ((Float) zzguu.zzh(obj, j10)).floatValue();
    }

    private static int zzp(Object obj, long j10) {
        return ((Integer) zzguu.zzh(obj, j10)).intValue();
    }

    private final int zzq(int i10) {
        if (i10 < this.zze || i10 > this.zzf) {
            return -1;
        }
        return zzs(i10, 0);
    }

    private final int zzr(int i10) {
        return this.zzc[i10 + 2];
    }

    private final int zzs(int i10, int i11) {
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

    private static int zzt(int i10) {
        return (i10 >>> 20) & 255;
    }

    private final int zzu(int i10) {
        return this.zzc[i10 + 1];
    }

    private static long zzv(Object obj, long j10) {
        return ((Long) zzguu.zzh(obj, j10)).longValue();
    }

    private final zzgru zzw(int i10) {
        int i11 = i10 / 3;
        return (zzgru) this.zzd[i11 + i11 + 1];
    }

    private final zzgtt zzx(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        zzgtt zzgtt = (zzgtt) this.zzd[i12];
        if (zzgtt != null) {
            return zzgtt;
        }
        zzgtt zzb2 = zzgti.zza().zzb((Class) this.zzd[i12 + 1]);
        this.zzd[i12] = zzb2;
        return zzb2;
    }

    private final Object zzy(Object obj, int i10, Object obj2, zzguk zzguk, Object obj3) {
        int i11 = this.zzc[i10];
        Object zzh2 = zzguu.zzh(obj, (long) (zzu(i10) & 1048575));
        if (zzh2 == null || zzw(i10) == null) {
            return obj2;
        }
        zzgsu zzgsu = (zzgsu) zzh2;
        zzgst zzgst = (zzgst) zzz(i10);
        throw null;
    }

    private final Object zzz(int i10) {
        int i11 = i10 / 3;
        return this.zzd[i11 + i11];
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x0380, code lost:
        r1 = r1 + r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x039e, code lost:
        r0 = r0 + (r1 * r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x0417, code lost:
        r1 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:206:0x05c4, code lost:
        r2 = r2 + r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:207:0x05c5, code lost:
        r12 = r12 + r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:0x0676, code lost:
        r0 = r0 + r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:239:0x06e0, code lost:
        r0 = r0 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:255:0x0764, code lost:
        r1 = r1 + r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x0765, code lost:
        r12 = r12 + r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:260:0x077a, code lost:
        r0 = r0 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:264:0x0791, code lost:
        r0 = r0 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:0x0795, code lost:
        r11 = r11 + 3;
        r0 = r14;
        r1 = r15;
        r9 = 1048575;
        r10 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zza(java.lang.Object r19) {
        /*
            r18 = this;
            r6 = r18
            r7 = r19
            sun.misc.Unsafe r8 = zzb
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r10 = 0
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r1 = 0
            r11 = 0
            r12 = 0
        L_0x0010:
            int[] r2 = r6.zzc
            int r2 = r2.length
            r3 = 0
            if (r11 >= r2) goto L_0x079f
            int r2 = r6.zzu(r11)
            int r4 = zzt(r2)
            int[] r5 = r6.zzc
            r13 = r5[r11]
            int r14 = r11 + 2
            r5 = r5[r14]
            r14 = r5 & r9
            r15 = 17
            r16 = 1
            if (r4 > r15) goto L_0x0042
            if (r14 == r0) goto L_0x003b
            if (r14 != r9) goto L_0x0034
            r0 = 0
            goto L_0x0039
        L_0x0034:
            long r0 = (long) r14
            int r0 = r8.getInt(r7, r0)
        L_0x0039:
            r1 = r0
            r0 = r14
        L_0x003b:
            int r5 = r5 >>> 20
            int r5 = r16 << r5
            r14 = r0
            r15 = r1
            goto L_0x0045
        L_0x0042:
            r14 = r0
            r15 = r1
            r5 = 0
        L_0x0045:
            r0 = r2 & r9
            com.google.android.gms.internal.ads.zzgri r1 = com.google.android.gms.internal.ads.zzgri.DOUBLE_LIST_PACKED
            int r1 = r1.zza()
            if (r4 < r1) goto L_0x0054
            com.google.android.gms.internal.ads.zzgri r1 = com.google.android.gms.internal.ads.zzgri.SINT64_LIST_PACKED
            r1.zza()
        L_0x0054:
            long r1 = (long) r0
            r17 = 63
            switch(r4) {
                case 0: goto L_0x077e;
                case 1: goto L_0x0767;
                case 2: goto L_0x0748;
                case 3: goto L_0x072b;
                case 4: goto L_0x070e;
                case 5: goto L_0x06f9;
                case 6: goto L_0x06e4;
                case 7: goto L_0x06cd;
                case 8: goto L_0x0695;
                case 9: goto L_0x0679;
                case 10: goto L_0x0651;
                case 11: goto L_0x0633;
                case 12: goto L_0x0615;
                case 13: goto L_0x0600;
                case 14: goto L_0x05eb;
                case 15: goto L_0x05c8;
                case 16: goto L_0x05a3;
                case 17: goto L_0x0585;
                case 18: goto L_0x0578;
                case 19: goto L_0x056d;
                case 20: goto L_0x054b;
                case 21: goto L_0x052f;
                case 22: goto L_0x0513;
                case 23: goto L_0x0508;
                case 24: goto L_0x04fc;
                case 25: goto L_0x04e0;
                case 26: goto L_0x047d;
                case 27: goto L_0x043c;
                case 28: goto L_0x0409;
                case 29: goto L_0x03ef;
                case 30: goto L_0x03d5;
                case 31: goto L_0x03c9;
                case 32: goto L_0x03bd;
                case 33: goto L_0x03a3;
                case 34: goto L_0x0383;
                case 35: goto L_0x036a;
                case 36: goto L_0x0353;
                case 37: goto L_0x033c;
                case 38: goto L_0x0325;
                case 39: goto L_0x030e;
                case 40: goto L_0x02f6;
                case 41: goto L_0x02de;
                case 42: goto L_0x02c4;
                case 43: goto L_0x02ac;
                case 44: goto L_0x0294;
                case 45: goto L_0x027c;
                case 46: goto L_0x0264;
                case 47: goto L_0x024c;
                case 48: goto L_0x0234;
                case 49: goto L_0x020b;
                case 50: goto L_0x01dc;
                case 51: goto L_0x01ce;
                case 52: goto L_0x01c0;
                case 53: goto L_0x01aa;
                case 54: goto L_0x0194;
                case 55: goto L_0x017e;
                case 56: goto L_0x0170;
                case 57: goto L_0x0162;
                case 58: goto L_0x0154;
                case 59: goto L_0x0123;
                case 60: goto L_0x010f;
                case 61: goto L_0x00f0;
                case 62: goto L_0x00da;
                case 63: goto L_0x00c4;
                case 64: goto L_0x00b6;
                case 65: goto L_0x00a8;
                case 66: goto L_0x008d;
                case 67: goto L_0x0072;
                case 68: goto L_0x005c;
                default: goto L_0x005a;
            }
        L_0x005a:
            goto L_0x0795
        L_0x005c:
            boolean r0 = r6.zzR(r7, r13, r11)
            if (r0 == 0) goto L_0x0795
            java.lang.Object r0 = r8.getObject(r7, r1)
            com.google.android.gms.internal.ads.zzgta r0 = (com.google.android.gms.internal.ads.zzgta) r0
            com.google.android.gms.internal.ads.zzgtt r1 = r6.zzx(r11)
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzw(r13, r0, r1)
            goto L_0x0582
        L_0x0072:
            boolean r0 = r6.zzR(r7, r13, r11)
            if (r0 == 0) goto L_0x0795
            long r0 = zzv(r7, r1)
            int r2 = r13 << 3
            long r3 = r0 + r0
            long r0 = r0 >> r17
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r2)
            long r0 = r0 ^ r3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzB(r0)
            goto L_0x05c4
        L_0x008d:
            boolean r0 = r6.zzR(r7, r13, r11)
            if (r0 == 0) goto L_0x0795
            int r0 = zzp(r7, r1)
            int r1 = r13 << 3
            int r2 = r0 + r0
            int r0 = r0 >> 31
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            r0 = r0 ^ r2
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            goto L_0x0764
        L_0x00a8:
            boolean r0 = r6.zzR(r7, r13, r11)
            if (r0 == 0) goto L_0x0795
            int r0 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            goto L_0x0791
        L_0x00b6:
            boolean r0 = r6.zzR(r7, r13, r11)
            if (r0 == 0) goto L_0x0795
            int r0 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            goto L_0x077a
        L_0x00c4:
            boolean r0 = r6.zzR(r7, r13, r11)
            if (r0 == 0) goto L_0x0795
            int r0 = zzp(r7, r1)
            int r1 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzx(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0764
        L_0x00da:
            boolean r0 = r6.zzR(r7, r13, r11)
            if (r0 == 0) goto L_0x0795
            int r0 = zzp(r7, r1)
            int r1 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0764
        L_0x00f0:
            boolean r0 = r6.zzR(r7, r13, r11)
            if (r0 == 0) goto L_0x0795
            java.lang.Object r0 = r8.getObject(r7, r1)
            com.google.android.gms.internal.ads.zzgqi r0 = (com.google.android.gms.internal.ads.zzgqi) r0
            int r1 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzf
            int r0 = r0.zzd()
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r2 = r2 + r0
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0676
        L_0x010f:
            boolean r0 = r6.zzR(r7, r13, r11)
            if (r0 == 0) goto L_0x0795
            java.lang.Object r0 = r8.getObject(r7, r1)
            com.google.android.gms.internal.ads.zzgtt r1 = r6.zzx(r11)
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzh(r13, r0, r1)
            goto L_0x0582
        L_0x0123:
            boolean r0 = r6.zzR(r7, r13, r11)
            if (r0 == 0) goto L_0x0795
            java.lang.Object r0 = r8.getObject(r7, r1)
            boolean r1 = r0 instanceof com.google.android.gms.internal.ads.zzgqi
            if (r1 == 0) goto L_0x0146
            com.google.android.gms.internal.ads.zzgqi r0 = (com.google.android.gms.internal.ads.zzgqi) r0
            int r1 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzf
            int r0 = r0.zzd()
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r2 = r2 + r0
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0676
        L_0x0146:
            java.lang.String r0 = (java.lang.String) r0
            int r1 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzz(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0764
        L_0x0154:
            boolean r0 = r6.zzR(r7, r13, r11)
            if (r0 == 0) goto L_0x0795
            int r0 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            goto L_0x06e0
        L_0x0162:
            boolean r0 = r6.zzR(r7, r13, r11)
            if (r0 == 0) goto L_0x0795
            int r0 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            goto L_0x077a
        L_0x0170:
            boolean r0 = r6.zzR(r7, r13, r11)
            if (r0 == 0) goto L_0x0795
            int r0 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            goto L_0x0791
        L_0x017e:
            boolean r0 = r6.zzR(r7, r13, r11)
            if (r0 == 0) goto L_0x0795
            int r0 = zzp(r7, r1)
            int r1 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzx(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0764
        L_0x0194:
            boolean r0 = r6.zzR(r7, r13, r11)
            if (r0 == 0) goto L_0x0795
            long r0 = zzv(r7, r1)
            int r2 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzB(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r2)
            goto L_0x0764
        L_0x01aa:
            boolean r0 = r6.zzR(r7, r13, r11)
            if (r0 == 0) goto L_0x0795
            long r0 = zzv(r7, r1)
            int r2 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzB(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r2)
            goto L_0x0764
        L_0x01c0:
            boolean r0 = r6.zzR(r7, r13, r11)
            if (r0 == 0) goto L_0x0795
            int r0 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            goto L_0x077a
        L_0x01ce:
            boolean r0 = r6.zzR(r7, r13, r11)
            if (r0 == 0) goto L_0x0795
            int r0 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            goto L_0x0791
        L_0x01dc:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.lang.Object r1 = r6.zzz(r11)
            com.google.android.gms.internal.ads.zzgsu r0 = (com.google.android.gms.internal.ads.zzgsu) r0
            com.google.android.gms.internal.ads.zzgst r1 = (com.google.android.gms.internal.ads.zzgst) r1
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x0795
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto L_0x01fe
            goto L_0x0795
        L_0x01fe:
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            r0.getKey()
            r0.getValue()
            throw r3
        L_0x020b:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            com.google.android.gms.internal.ads.zzgtt r1 = r6.zzx(r11)
            int r2 = com.google.android.gms.internal.ads.zzgtv.zza
            int r2 = r0.size()
            if (r2 != 0) goto L_0x021f
            r4 = 0
            goto L_0x0231
        L_0x021f:
            r3 = 0
            r4 = 0
        L_0x0221:
            if (r3 >= r2) goto L_0x0231
            java.lang.Object r5 = r0.get(r3)
            com.google.android.gms.internal.ads.zzgta r5 = (com.google.android.gms.internal.ads.zzgta) r5
            int r5 = com.google.android.gms.internal.ads.zzgqx.zzw(r13, r5, r1)
            int r4 = r4 + r5
            int r3 = r3 + 1
            goto L_0x0221
        L_0x0231:
            int r12 = r12 + r4
            goto L_0x0795
        L_0x0234:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzj(r0)
            if (r0 <= 0) goto L_0x0795
            int r1 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0380
        L_0x024c:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzi(r0)
            if (r0 <= 0) goto L_0x0795
            int r1 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0380
        L_0x0264:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zze(r0)
            if (r0 <= 0) goto L_0x0795
            int r1 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0380
        L_0x027c:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzc(r0)
            if (r0 <= 0) goto L_0x0795
            int r1 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0380
        L_0x0294:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zza(r0)
            if (r0 <= 0) goto L_0x0795
            int r1 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0380
        L_0x02ac:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzk(r0)
            if (r0 <= 0) goto L_0x0795
            int r1 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0380
        L_0x02c4:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r1 = com.google.android.gms.internal.ads.zzgtv.zza
            int r0 = r0.size()
            if (r0 <= 0) goto L_0x0795
            int r1 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0380
        L_0x02de:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzc(r0)
            if (r0 <= 0) goto L_0x0795
            int r1 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0380
        L_0x02f6:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zze(r0)
            if (r0 <= 0) goto L_0x0795
            int r1 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0380
        L_0x030e:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzf(r0)
            if (r0 <= 0) goto L_0x0795
            int r1 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0380
        L_0x0325:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzl(r0)
            if (r0 <= 0) goto L_0x0795
            int r1 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0380
        L_0x033c:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzg(r0)
            if (r0 <= 0) goto L_0x0795
            int r1 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0380
        L_0x0353:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzc(r0)
            if (r0 <= 0) goto L_0x0795
            int r1 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0380
        L_0x036a:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zze(r0)
            if (r0 <= 0) goto L_0x0795
            int r1 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
        L_0x0380:
            int r1 = r1 + r2
            goto L_0x0764
        L_0x0383:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r1 = com.google.android.gms.internal.ads.zzgtv.zza
            int r1 = r0.size()
            if (r1 != 0) goto L_0x0394
        L_0x0391:
            r0 = 0
            goto L_0x0582
        L_0x0394:
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzj(r0)
            int r2 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r2)
        L_0x039e:
            int r1 = r1 * r2
            int r0 = r0 + r1
            goto L_0x0582
        L_0x03a3:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r1 = com.google.android.gms.internal.ads.zzgtv.zza
            int r1 = r0.size()
            if (r1 != 0) goto L_0x03b2
            goto L_0x0391
        L_0x03b2:
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzi(r0)
            int r2 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r2)
            goto L_0x039e
        L_0x03bd:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzd(r13, r0, r10)
            goto L_0x0582
        L_0x03c9:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzb(r13, r0, r10)
            goto L_0x0582
        L_0x03d5:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r1 = com.google.android.gms.internal.ads.zzgtv.zza
            int r1 = r0.size()
            if (r1 != 0) goto L_0x03e4
            goto L_0x0391
        L_0x03e4:
            int r0 = com.google.android.gms.internal.ads.zzgtv.zza(r0)
            int r2 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r2)
            goto L_0x039e
        L_0x03ef:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r1 = com.google.android.gms.internal.ads.zzgtv.zza
            int r1 = r0.size()
            if (r1 != 0) goto L_0x03fe
            goto L_0x0391
        L_0x03fe:
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzk(r0)
            int r2 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r2)
            goto L_0x039e
        L_0x0409:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r1 = com.google.android.gms.internal.ads.zzgtv.zza
            int r1 = r0.size()
            if (r1 != 0) goto L_0x041a
        L_0x0417:
            r1 = 0
            goto L_0x0765
        L_0x041a:
            int r2 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r2)
            int r1 = r1 * r2
            r2 = 0
        L_0x0423:
            int r3 = r0.size()
            if (r2 >= r3) goto L_0x0765
            java.lang.Object r3 = r0.get(r2)
            com.google.android.gms.internal.ads.zzgqi r3 = (com.google.android.gms.internal.ads.zzgqi) r3
            int r3 = r3.zzd()
            int r4 = com.google.android.gms.internal.ads.zzgqx.zzA(r3)
            int r4 = r4 + r3
            int r1 = r1 + r4
            int r2 = r2 + 1
            goto L_0x0423
        L_0x043c:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            com.google.android.gms.internal.ads.zzgtt r1 = r6.zzx(r11)
            int r2 = com.google.android.gms.internal.ads.zzgtv.zza
            int r2 = r0.size()
            if (r2 != 0) goto L_0x0450
            r3 = 0
            goto L_0x047a
        L_0x0450:
            int r3 = r13 << 3
            int r3 = com.google.android.gms.internal.ads.zzgqx.zzA(r3)
            int r3 = r3 * r2
            r4 = 0
        L_0x0459:
            if (r4 >= r2) goto L_0x047a
            java.lang.Object r5 = r0.get(r4)
            boolean r13 = r5 instanceof com.google.android.gms.internal.ads.zzgsg
            if (r13 == 0) goto L_0x0470
            com.google.android.gms.internal.ads.zzgsg r5 = (com.google.android.gms.internal.ads.zzgsg) r5
            int r5 = r5.zza()
            int r13 = com.google.android.gms.internal.ads.zzgqx.zzA(r5)
            int r13 = r13 + r5
            int r3 = r3 + r13
            goto L_0x0477
        L_0x0470:
            com.google.android.gms.internal.ads.zzgta r5 = (com.google.android.gms.internal.ads.zzgta) r5
            int r5 = com.google.android.gms.internal.ads.zzgqx.zzy(r5, r1)
            int r3 = r3 + r5
        L_0x0477:
            int r4 = r4 + 1
            goto L_0x0459
        L_0x047a:
            int r12 = r12 + r3
            goto L_0x0795
        L_0x047d:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r1 = com.google.android.gms.internal.ads.zzgtv.zza
            int r1 = r0.size()
            if (r1 != 0) goto L_0x048e
            r2 = 0
            goto L_0x05c5
        L_0x048e:
            int r2 = r13 << 3
            boolean r3 = r0 instanceof com.google.android.gms.internal.ads.zzgsi
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r2)
            int r2 = r2 * r1
            if (r3 == 0) goto L_0x04be
            com.google.android.gms.internal.ads.zzgsi r0 = (com.google.android.gms.internal.ads.zzgsi) r0
            r3 = 0
        L_0x049d:
            if (r3 >= r1) goto L_0x05c5
            java.lang.Object r4 = r0.zzf(r3)
            boolean r5 = r4 instanceof com.google.android.gms.internal.ads.zzgqi
            if (r5 == 0) goto L_0x04b4
            com.google.android.gms.internal.ads.zzgqi r4 = (com.google.android.gms.internal.ads.zzgqi) r4
            int r4 = r4.zzd()
            int r5 = com.google.android.gms.internal.ads.zzgqx.zzA(r4)
            int r5 = r5 + r4
            int r2 = r2 + r5
            goto L_0x04bb
        L_0x04b4:
            java.lang.String r4 = (java.lang.String) r4
            int r4 = com.google.android.gms.internal.ads.zzgqx.zzz(r4)
            int r2 = r2 + r4
        L_0x04bb:
            int r3 = r3 + 1
            goto L_0x049d
        L_0x04be:
            r3 = 0
        L_0x04bf:
            if (r3 >= r1) goto L_0x05c5
            java.lang.Object r4 = r0.get(r3)
            boolean r5 = r4 instanceof com.google.android.gms.internal.ads.zzgqi
            if (r5 == 0) goto L_0x04d6
            com.google.android.gms.internal.ads.zzgqi r4 = (com.google.android.gms.internal.ads.zzgqi) r4
            int r4 = r4.zzd()
            int r5 = com.google.android.gms.internal.ads.zzgqx.zzA(r4)
            int r5 = r5 + r4
            int r2 = r2 + r5
            goto L_0x04dd
        L_0x04d6:
            java.lang.String r4 = (java.lang.String) r4
            int r4 = com.google.android.gms.internal.ads.zzgqx.zzz(r4)
            int r2 = r2 + r4
        L_0x04dd:
            int r3 = r3 + 1
            goto L_0x04bf
        L_0x04e0:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r1 = com.google.android.gms.internal.ads.zzgtv.zza
            int r0 = r0.size()
            if (r0 != 0) goto L_0x04f0
            goto L_0x0391
        L_0x04f0:
            int r1 = r13 << 3
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            int r1 = r1 + 1
            int r0 = r0 * r1
            goto L_0x0582
        L_0x04fc:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzb(r13, r0, r10)
            goto L_0x0582
        L_0x0508:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzd(r13, r0, r10)
            goto L_0x0582
        L_0x0513:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r1 = com.google.android.gms.internal.ads.zzgtv.zza
            int r1 = r0.size()
            if (r1 != 0) goto L_0x0523
            goto L_0x0391
        L_0x0523:
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzf(r0)
            int r2 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r2)
            goto L_0x039e
        L_0x052f:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r1 = com.google.android.gms.internal.ads.zzgtv.zza
            int r1 = r0.size()
            if (r1 != 0) goto L_0x053f
            goto L_0x0391
        L_0x053f:
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzl(r0)
            int r2 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r2)
            goto L_0x039e
        L_0x054b:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r1 = com.google.android.gms.internal.ads.zzgtv.zza
            int r1 = r0.size()
            if (r1 != 0) goto L_0x055b
            goto L_0x0417
        L_0x055b:
            int r1 = com.google.android.gms.internal.ads.zzgtv.zzg(r0)
            int r0 = r0.size()
            int r2 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r2)
            int r0 = r0 * r2
            goto L_0x0764
        L_0x056d:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzb(r13, r0, r10)
            goto L_0x0582
        L_0x0578:
            java.lang.Object r0 = r8.getObject(r7, r1)
            java.util.List r0 = (java.util.List) r0
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzd(r13, r0, r10)
        L_0x0582:
            int r12 = r12 + r0
            goto L_0x0795
        L_0x0585:
            r0 = r18
            r3 = r1
            r1 = r19
            r2 = r11
            r9 = r3
            r3 = r14
            r4 = r15
            boolean r0 = r0.zzO(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0795
            java.lang.Object r0 = r8.getObject(r7, r9)
            com.google.android.gms.internal.ads.zzgta r0 = (com.google.android.gms.internal.ads.zzgta) r0
            com.google.android.gms.internal.ads.zzgtt r1 = r6.zzx(r11)
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzw(r13, r0, r1)
            goto L_0x0582
        L_0x05a3:
            r9 = r1
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.zzO(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0795
            long r0 = r8.getLong(r7, r9)
            int r2 = r13 << 3
            long r3 = r0 + r0
            long r0 = r0 >> r17
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r2)
            long r0 = r0 ^ r3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzB(r0)
        L_0x05c4:
            int r2 = r2 + r0
        L_0x05c5:
            int r12 = r12 + r2
            goto L_0x0795
        L_0x05c8:
            r9 = r1
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.zzO(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0795
            int r0 = r8.getInt(r7, r9)
            int r1 = r13 << 3
            int r2 = r0 + r0
            int r0 = r0 >> 31
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            r0 = r0 ^ r2
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            goto L_0x0764
        L_0x05eb:
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.zzO(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0795
            int r0 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            goto L_0x0791
        L_0x0600:
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.zzO(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0795
            int r0 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            goto L_0x077a
        L_0x0615:
            r9 = r1
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.zzO(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0795
            int r0 = r8.getInt(r7, r9)
            int r1 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzx(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0764
        L_0x0633:
            r9 = r1
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.zzO(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0795
            int r0 = r8.getInt(r7, r9)
            int r1 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0764
        L_0x0651:
            r9 = r1
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.zzO(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0795
            java.lang.Object r0 = r8.getObject(r7, r9)
            com.google.android.gms.internal.ads.zzgqi r0 = (com.google.android.gms.internal.ads.zzgqi) r0
            int r1 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzf
            int r0 = r0.zzd()
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r2 = r2 + r0
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
        L_0x0676:
            int r0 = r0 + r2
            goto L_0x0582
        L_0x0679:
            r9 = r1
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.zzO(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0795
            java.lang.Object r0 = r8.getObject(r7, r9)
            com.google.android.gms.internal.ads.zzgtt r1 = r6.zzx(r11)
            int r0 = com.google.android.gms.internal.ads.zzgtv.zzh(r13, r0, r1)
            goto L_0x0582
        L_0x0695:
            r9 = r1
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.zzO(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0795
            java.lang.Object r0 = r8.getObject(r7, r9)
            boolean r1 = r0 instanceof com.google.android.gms.internal.ads.zzgqi
            if (r1 == 0) goto L_0x06bf
            com.google.android.gms.internal.ads.zzgqi r0 = (com.google.android.gms.internal.ads.zzgqi) r0
            int r1 = r13 << 3
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzf
            int r0 = r0.zzd()
            int r2 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            int r2 = r2 + r0
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0676
        L_0x06bf:
            java.lang.String r0 = (java.lang.String) r0
            int r1 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzz(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0764
        L_0x06cd:
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.zzO(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0795
            int r0 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
        L_0x06e0:
            int r0 = r0 + 1
            goto L_0x0582
        L_0x06e4:
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.zzO(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0795
            int r0 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            goto L_0x077a
        L_0x06f9:
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.zzO(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0795
            int r0 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
            goto L_0x0791
        L_0x070e:
            r9 = r1
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.zzO(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0795
            int r0 = r8.getInt(r7, r9)
            int r1 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzx(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r1)
            goto L_0x0764
        L_0x072b:
            r9 = r1
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.zzO(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0795
            long r0 = r8.getLong(r7, r9)
            int r2 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzB(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r2)
            goto L_0x0764
        L_0x0748:
            r9 = r1
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.zzO(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0795
            long r0 = r8.getLong(r7, r9)
            int r2 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzB(r0)
            int r1 = com.google.android.gms.internal.ads.zzgqx.zzA(r2)
        L_0x0764:
            int r1 = r1 + r0
        L_0x0765:
            int r12 = r12 + r1
            goto L_0x0795
        L_0x0767:
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.zzO(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0795
            int r0 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
        L_0x077a:
            int r0 = r0 + 4
            goto L_0x0582
        L_0x077e:
            r0 = r18
            r1 = r19
            r2 = r11
            r3 = r14
            r4 = r15
            boolean r0 = r0.zzO(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0795
            int r0 = r13 << 3
            int r0 = com.google.android.gms.internal.ads.zzgqx.zzA(r0)
        L_0x0791:
            int r0 = r0 + 8
            goto L_0x0582
        L_0x0795:
            int r11 = r11 + 3
            r0 = r14
            r1 = r15
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r10 = 0
            goto L_0x0010
        L_0x079f:
            com.google.android.gms.internal.ads.zzguk r0 = r6.zzn
            java.lang.Object r1 = r0.zzd(r7)
            int r0 = r0.zza(r1)
            int r12 = r12 + r0
            boolean r0 = r6.zzh
            if (r0 != 0) goto L_0x07af
            return r12
        L_0x07af:
            com.google.android.gms.internal.ads.zzgrd r0 = r6.zzo
            r0.zza(r7)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgtd.zza(java.lang.Object):int");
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
            int r3 = r9.zzu(r1)
            int[] r4 = r9.zzc
            r4 = r4[r1]
            r5 = 1048575(0xfffff, float:1.469367E-39)
            r5 = r5 & r3
            int r3 = zzt(r3)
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
            boolean r3 = r9.zzR(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            java.lang.Object r3 = com.google.android.gms.internal.ads.zzguu.zzh(r10, r5)
            int r2 = r2 * 53
            int r3 = r3.hashCode()
            goto L_0x0201
        L_0x0033:
            boolean r3 = r9.zzR(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            long r3 = zzv(r10, r5)
            byte[] r5 = com.google.android.gms.internal.ads.zzgsa.zzd
            goto L_0x020f
        L_0x0043:
            boolean r3 = r9.zzR(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            int r3 = zzp(r10, r5)
            goto L_0x0201
        L_0x0051:
            boolean r3 = r9.zzR(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            long r3 = zzv(r10, r5)
            byte[] r5 = com.google.android.gms.internal.ads.zzgsa.zzd
            goto L_0x020f
        L_0x0061:
            boolean r3 = r9.zzR(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            int r3 = zzp(r10, r5)
            goto L_0x0201
        L_0x006f:
            boolean r3 = r9.zzR(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            int r3 = zzp(r10, r5)
            goto L_0x0201
        L_0x007d:
            boolean r3 = r9.zzR(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            int r3 = zzp(r10, r5)
            goto L_0x0201
        L_0x008b:
            boolean r3 = r9.zzR(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.ads.zzguu.zzh(r10, r5)
            int r3 = r3.hashCode()
            goto L_0x0201
        L_0x009d:
            boolean r3 = r9.zzR(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            java.lang.Object r3 = com.google.android.gms.internal.ads.zzguu.zzh(r10, r5)
            int r2 = r2 * 53
            int r3 = r3.hashCode()
            goto L_0x0201
        L_0x00af:
            boolean r3 = r9.zzR(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.ads.zzguu.zzh(r10, r5)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.hashCode()
            goto L_0x0201
        L_0x00c3:
            boolean r3 = r9.zzR(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            boolean r3 = zzS(r10, r5)
            int r3 = com.google.android.gms.internal.ads.zzgsa.zza(r3)
            goto L_0x0201
        L_0x00d5:
            boolean r3 = r9.zzR(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            int r3 = zzp(r10, r5)
            goto L_0x0201
        L_0x00e3:
            boolean r3 = r9.zzR(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            long r3 = zzv(r10, r5)
            byte[] r5 = com.google.android.gms.internal.ads.zzgsa.zzd
            goto L_0x020f
        L_0x00f3:
            boolean r3 = r9.zzR(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            int r3 = zzp(r10, r5)
            goto L_0x0201
        L_0x0101:
            boolean r3 = r9.zzR(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            long r3 = zzv(r10, r5)
            byte[] r5 = com.google.android.gms.internal.ads.zzgsa.zzd
            goto L_0x020f
        L_0x0111:
            boolean r3 = r9.zzR(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            long r3 = zzv(r10, r5)
            byte[] r5 = com.google.android.gms.internal.ads.zzgsa.zzd
            goto L_0x020f
        L_0x0121:
            boolean r3 = r9.zzR(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            float r3 = zzo(r10, r5)
            int r3 = java.lang.Float.floatToIntBits(r3)
            goto L_0x0201
        L_0x0133:
            boolean r3 = r9.zzR(r10, r4, r1)
            if (r3 == 0) goto L_0x0214
            int r2 = r2 * 53
            double r3 = zzn(r10, r5)
            long r3 = java.lang.Double.doubleToLongBits(r3)
            byte[] r5 = com.google.android.gms.internal.ads.zzgsa.zzd
            goto L_0x020f
        L_0x0147:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.ads.zzguu.zzh(r10, r5)
            int r3 = r3.hashCode()
            goto L_0x0201
        L_0x0153:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.ads.zzguu.zzh(r10, r5)
            int r3 = r3.hashCode()
            goto L_0x0201
        L_0x015f:
            java.lang.Object r3 = com.google.android.gms.internal.ads.zzguu.zzh(r10, r5)
            if (r3 == 0) goto L_0x01b2
            int r7 = r3.hashCode()
            goto L_0x01b2
        L_0x016a:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.ads.zzguu.zzf(r10, r5)
            byte[] r5 = com.google.android.gms.internal.ads.zzgsa.zzd
            goto L_0x020f
        L_0x0174:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.ads.zzguu.zzd(r10, r5)
            goto L_0x0201
        L_0x017c:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.ads.zzguu.zzf(r10, r5)
            byte[] r5 = com.google.android.gms.internal.ads.zzgsa.zzd
            goto L_0x020f
        L_0x0186:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.ads.zzguu.zzd(r10, r5)
            goto L_0x0201
        L_0x018e:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.ads.zzguu.zzd(r10, r5)
            goto L_0x0201
        L_0x0196:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.ads.zzguu.zzd(r10, r5)
            goto L_0x0201
        L_0x019d:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.ads.zzguu.zzh(r10, r5)
            int r3 = r3.hashCode()
            goto L_0x0201
        L_0x01a8:
            java.lang.Object r3 = com.google.android.gms.internal.ads.zzguu.zzh(r10, r5)
            if (r3 == 0) goto L_0x01b2
            int r7 = r3.hashCode()
        L_0x01b2:
            int r2 = r2 * 53
            int r2 = r2 + r7
            goto L_0x0214
        L_0x01b6:
            int r2 = r2 * 53
            java.lang.Object r3 = com.google.android.gms.internal.ads.zzguu.zzh(r10, r5)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.hashCode()
            goto L_0x0201
        L_0x01c3:
            int r2 = r2 * 53
            boolean r3 = com.google.android.gms.internal.ads.zzguu.zzz(r10, r5)
            int r3 = com.google.android.gms.internal.ads.zzgsa.zza(r3)
            goto L_0x0201
        L_0x01ce:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.ads.zzguu.zzd(r10, r5)
            goto L_0x0201
        L_0x01d5:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.ads.zzguu.zzf(r10, r5)
            byte[] r5 = com.google.android.gms.internal.ads.zzgsa.zzd
            goto L_0x020f
        L_0x01de:
            int r2 = r2 * 53
            int r3 = com.google.android.gms.internal.ads.zzguu.zzd(r10, r5)
            goto L_0x0201
        L_0x01e5:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.ads.zzguu.zzf(r10, r5)
            byte[] r5 = com.google.android.gms.internal.ads.zzgsa.zzd
            goto L_0x020f
        L_0x01ee:
            int r2 = r2 * 53
            long r3 = com.google.android.gms.internal.ads.zzguu.zzf(r10, r5)
            byte[] r5 = com.google.android.gms.internal.ads.zzgsa.zzd
            goto L_0x020f
        L_0x01f7:
            int r2 = r2 * 53
            float r3 = com.google.android.gms.internal.ads.zzguu.zzc(r10, r5)
            int r3 = java.lang.Float.floatToIntBits(r3)
        L_0x0201:
            int r2 = r2 + r3
            goto L_0x0214
        L_0x0203:
            int r2 = r2 * 53
            double r3 = com.google.android.gms.internal.ads.zzguu.zzb(r10, r5)
            long r3 = java.lang.Double.doubleToLongBits(r3)
            byte[] r5 = com.google.android.gms.internal.ads.zzgsa.zzd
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
            com.google.android.gms.internal.ads.zzguk r0 = r9.zzn
            java.lang.Object r0 = r0.zzd(r10)
            int r0 = r0.hashCode()
            int r2 = r2 + r0
            boolean r0 = r9.zzh
            if (r0 != 0) goto L_0x022a
            return r2
        L_0x022a:
            com.google.android.gms.internal.ads.zzgrd r0 = r9.zzo
            r0.zza(r10)
            r10 = 0
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgtd.zzb(java.lang.Object):int");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v15, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v19, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v25, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v29, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v34, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v14, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v15, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v16, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v44, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v18, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v48, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v19, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v52, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v20, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v21, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v59, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v23, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v24, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v62, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v25, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v63, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v26, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v64, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v27, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v66, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v67, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v29, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v68, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v30, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v69, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v32, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v72, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v33, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v74, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v28, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v30, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v13, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v75, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v31, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v14, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v23, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v76, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v15, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v32, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v24, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v25, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v26, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v83, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v16, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v33, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v27, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v29, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v92, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v34, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v96, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v97, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v98, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v100, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v102, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v35, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v18, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v47, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v104, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v19, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v107, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v49, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v20, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v37, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v50, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v51, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v52, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v54, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v21, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v38, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v57, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v58, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v60, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v62, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v65, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v68, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v69, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v23, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v24, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v71, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v72, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v73, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v74, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v37, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v75, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v76, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v77, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v78, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v79, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v69, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v80, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v81, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v25, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v26, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v44, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v125, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v27, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v27, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v130, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v131, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v136, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v30, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v29, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v137, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v32, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r21v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v30, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v140, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v31, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v32, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v33, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v33, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v34, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v34, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v144, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v35, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v47, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v146, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v147, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v148, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v150, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v152, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v37, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v154, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v155, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v156, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v38, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v158, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v160, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v48, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v55, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v164, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v165, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v167, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v31, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v173, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v32, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v175, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v43, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v33, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v176, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v177, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v84, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v67, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v178, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v58, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v179, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v59, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v180, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v45, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v34, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v60, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v184, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v61, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v188, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v62, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v46, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v189, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v36, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v63, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v47, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v191, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v192, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v48, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v38, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v65, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v193, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v194, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v197, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v49, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v200, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v201, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v204, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v135, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v205, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v206, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v207, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v209, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v211, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v214, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v41, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v51, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v215, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v52, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v42, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v217, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v218, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v219, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v220, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v221, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v53, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v43, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v54, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v44, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v222, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v223, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v224, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v55, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v45, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v225, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v56, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v46, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v228, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v76, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v81, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v51, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v48, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v59, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v232, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v92, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v109, resolved type: byte} */
    /* JADX WARNING: type inference failed for: r3v73, types: [int] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:227:0x05ef  */
    /* JADX WARNING: Removed duplicated region for block: B:544:0x078e A[SYNTHETIC] */
    final int zzc(java.lang.Object r34, byte[] r35, int r36, int r37, int r38, com.google.android.gms.internal.ads.zzgpu r39) throws java.io.IOException {
        /*
            r33 = this;
            r6 = r33
            r7 = r34
            r15 = r35
            r14 = r37
            r13 = r38
            r12 = r39
            zzD(r34)
            sun.misc.Unsafe r11 = zzb
            r10 = -1
            r16 = 0
            r0 = r36
            r1 = -1
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 1048575(0xfffff, float:1.469367E-39)
        L_0x001d:
            if (r0 >= r14) goto L_0x0c05
            int r3 = r0 + 1
            byte r0 = r15[r0]
            if (r0 >= 0) goto L_0x002e
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzi(r0, r15, r3, r12)
            int r3 = r12.zza
            r8 = r3
            r3 = r0
            goto L_0x002f
        L_0x002e:
            r8 = r0
        L_0x002f:
            int r0 = r8 >>> 3
            r9 = 3
            if (r0 <= r1) goto L_0x0044
            int r2 = r2 / r9
            int r1 = r6.zze
            if (r0 < r1) goto L_0x0042
            int r1 = r6.zzf
            if (r0 > r1) goto L_0x0042
            int r1 = r6.zzs(r0, r2)
            goto L_0x0048
        L_0x0042:
            r1 = -1
            goto L_0x0048
        L_0x0044:
            int r1 = r6.zzq(r0)
        L_0x0048:
            r2 = r1
            r18 = 0
            if (r2 != r10) goto L_0x005c
            r2 = r3
            r20 = r4
            r17 = r5
            r9 = r8
            r4 = r11
            r5 = r12
            r8 = r13
            r14 = 0
            r19 = -1
            r3 = r0
            goto L_0x0bab
        L_0x005c:
            r1 = r8 & 7
            int[] r10 = r6.zzc
            int r20 = r2 + 1
            r9 = r10[r20]
            r20 = r0
            int r0 = zzt(r9)
            r17 = 1048575(0xfffff, float:1.469367E-39)
            r13 = r9 & r17
            long r13 = (long) r13
            r21 = r8
            r22 = 0
            java.lang.String r8 = ""
            r26 = r8
            r8 = 17
            if (r0 > r8) goto L_0x0342
            int r8 = r2 + 2
            r8 = r10[r8]
            int r10 = r8 >>> 20
            r24 = 1
            int r28 = r24 << r10
            r10 = 1048575(0xfffff, float:1.469367E-39)
            r8 = r8 & r10
            if (r8 == r5) goto L_0x009f
            if (r5 == r10) goto L_0x0092
            long r5 = (long) r5
            r11.putInt(r7, r5, r4)
        L_0x0092:
            if (r8 != r10) goto L_0x0096
            r4 = 0
            goto L_0x009b
        L_0x0096:
            long r4 = (long) r8
            int r4 = r11.getInt(r7, r4)
        L_0x009b:
            r6 = r4
            r17 = r8
            goto L_0x00a2
        L_0x009f:
            r6 = r4
            r17 = r5
        L_0x00a2:
            switch(r0) {
                case 0: goto L_0x0300;
                case 1: goto L_0x02e7;
                case 2: goto L_0x02b6;
                case 3: goto L_0x02b6;
                case 4: goto L_0x0292;
                case 5: goto L_0x026a;
                case 6: goto L_0x0256;
                case 7: goto L_0x023c;
                case 8: goto L_0x01ec;
                case 9: goto L_0x01af;
                case 10: goto L_0x018e;
                case 11: goto L_0x0292;
                case 12: goto L_0x013e;
                case 13: goto L_0x0256;
                case 14: goto L_0x026a;
                case 15: goto L_0x0116;
                case 16: goto L_0x00f0;
                default: goto L_0x00a5;
            }
        L_0x00a5:
            r10 = r2
            r9 = r3
            r8 = r20
            r20 = r21
            r0 = 3
            r3 = r33
            if (r1 != r0) goto L_0x0328
            java.lang.Object r0 = r3.zzA(r7, r10)
            int r1 = r8 << 3
            r13 = r1 | 4
            com.google.android.gms.internal.ads.zzgtt r1 = r3.zzx(r10)
            r4 = r8
            r2 = r20
            r8 = r0
            r5 = r9
            r14 = 1048575(0xfffff, float:1.469367E-39)
            r9 = r1
            r1 = r10
            r19 = -1
            r10 = r35
            r20 = r4
            r4 = r11
            r11 = r5
            r5 = r12
            r12 = r37
            r5 = r37
            r14 = r39
            int r8 = com.google.android.gms.internal.ads.zzgpv.zzl(r8, r9, r10, r11, r12, r13, r14)
            r3.zzJ(r7, r1, r0)
            r0 = r6 | r28
            r13 = r38
            r12 = r39
            r6 = r3
            r11 = r4
            r14 = r5
            r5 = r17
            r10 = -1
            r4 = r0
            r3 = r2
            r0 = r8
            r2 = r1
            r1 = r20
            goto L_0x001d
        L_0x00f0:
            if (r1 != 0) goto L_0x0110
            int r8 = com.google.android.gms.internal.ads.zzgpv.zzk(r15, r3, r12)
            long r0 = r12.zzb
            long r4 = com.google.android.gms.internal.ads.zzgqq.zzG(r0)
            r9 = r20
            r0 = r11
            r1 = r34
            r10 = r2
            r2 = r13
            r0.putLong(r1, r2, r4)
            r4 = r6 | r28
            r6 = r33
            r14 = r37
            r13 = r38
            r0 = r8
            goto L_0x0130
        L_0x0110:
            r5 = r37
            r1 = r2
            r0 = r3
            goto L_0x0185
        L_0x0116:
            r10 = r2
            r9 = r20
            if (r1 != 0) goto L_0x0138
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r3, r12)
            int r1 = r12.zza
            int r1 = com.google.android.gms.internal.ads.zzgqq.zzF(r1)
            r11.putInt(r7, r13, r1)
            r4 = r6 | r28
            r6 = r33
            r14 = r37
            r13 = r38
        L_0x0130:
            r1 = r9
            r2 = r10
            r5 = r17
        L_0x0134:
            r3 = r21
            goto L_0x0325
        L_0x0138:
            r5 = r37
            r0 = r3
            r20 = r9
            goto L_0x0184
        L_0x013e:
            r10 = r2
            r8 = r20
            if (r1 != 0) goto L_0x017f
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r3, r12)
            int r1 = r12.zza
            r5 = r33
            com.google.android.gms.internal.ads.zzgru r2 = r5.zzw(r10)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r9
            if (r3 == 0) goto L_0x0179
            if (r2 == 0) goto L_0x0179
            boolean r2 = r2.zza(r1)
            if (r2 == 0) goto L_0x015d
            goto L_0x0179
        L_0x015d:
            com.google.android.gms.internal.ads.zzgul r2 = zzd(r34)
            long r3 = (long) r1
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r9 = r21
            r2.zzj(r9, r1)
            r14 = r37
            r13 = r38
            r4 = r6
            r1 = r8
            r3 = r9
            r2 = r10
            r10 = -1
            r6 = r5
            r5 = r17
            goto L_0x001d
        L_0x0179:
            r9 = r21
            r11.putInt(r7, r13, r1)
            goto L_0x01a1
        L_0x017f:
            r5 = r37
            r0 = r3
            r20 = r8
        L_0x0184:
            r1 = r10
        L_0x0185:
            r4 = r11
            r2 = r21
            r19 = -1
            r3 = r33
            goto L_0x0333
        L_0x018e:
            r5 = r33
            r10 = r2
            r8 = r20
            r9 = r21
            r0 = 2
            if (r1 != r0) goto L_0x01df
            int r0 = com.google.android.gms.internal.ads.zzgpv.zza(r15, r3, r12)
            java.lang.Object r1 = r12.zzc
            r11.putObject(r7, r13, r1)
        L_0x01a1:
            r4 = r6 | r28
            r14 = r37
            r13 = r38
            r6 = r5
            r1 = r8
            r3 = r9
            r2 = r10
            r5 = r17
            goto L_0x0325
        L_0x01af:
            r5 = r33
            r10 = r2
            r8 = r20
            r9 = r21
            r0 = 2
            if (r1 != r0) goto L_0x01df
            java.lang.Object r13 = r5.zzA(r7, r10)
            com.google.android.gms.internal.ads.zzgtt r1 = r5.zzx(r10)
            r0 = r13
            r2 = r35
            r4 = r37
            r14 = r5
            r5 = r39
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzm(r0, r1, r2, r3, r4, r5)
            r14.zzJ(r7, r10, r13)
            r4 = r6 | r28
            r13 = r38
            r1 = r8
            r3 = r9
            r2 = r10
            r6 = r14
            r5 = r17
            r10 = -1
            r14 = r37
            goto L_0x001d
        L_0x01df:
            r0 = r3
            r3 = r5
            r20 = r8
            r2 = r9
            r1 = r10
            r4 = r11
            r19 = -1
            r5 = r37
            goto L_0x0333
        L_0x01ec:
            r4 = r33
            r10 = r2
            r8 = r20
            r20 = r21
            r0 = 2
            if (r1 != r0) goto L_0x028c
            boolean r0 = zzM(r9)
            if (r0 == 0) goto L_0x0217
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r3, r12)
            int r1 = r12.zza
            if (r1 < 0) goto L_0x0212
            if (r1 != 0) goto L_0x020b
            r2 = r26
            r12.zzc = r2
            goto L_0x0230
        L_0x020b:
            java.lang.String r2 = com.google.android.gms.internal.ads.zzguz.zzh(r15, r0, r1)
            r12.zzc = r2
            goto L_0x022f
        L_0x0212:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzf()
            throw r0
        L_0x0217:
            r2 = r26
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r3, r12)
            int r1 = r12.zza
            if (r1 < 0) goto L_0x0237
            if (r1 != 0) goto L_0x0226
            r12.zzc = r2
            goto L_0x0230
        L_0x0226:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = com.google.android.gms.internal.ads.zzgsa.zzb
            r2.<init>(r15, r0, r1, r3)
            r12.zzc = r2
        L_0x022f:
            int r0 = r0 + r1
        L_0x0230:
            java.lang.Object r1 = r12.zzc
            r11.putObject(r7, r13, r1)
            goto L_0x02a5
        L_0x0237:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzf()
            throw r0
        L_0x023c:
            r4 = r33
            r10 = r2
            r8 = r20
            r20 = r21
            if (r1 != 0) goto L_0x028c
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzk(r15, r3, r12)
            long r1 = r12.zzb
            int r3 = (r1 > r22 ? 1 : (r1 == r22 ? 0 : -1))
            if (r3 == 0) goto L_0x0251
            r1 = 1
            goto L_0x0252
        L_0x0251:
            r1 = 0
        L_0x0252:
            com.google.android.gms.internal.ads.zzguu.zzp(r7, r13, r1)
            goto L_0x02a5
        L_0x0256:
            r4 = r33
            r10 = r2
            r8 = r20
            r20 = r21
            r0 = 5
            if (r1 != r0) goto L_0x028c
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzb(r15, r3)
            r11.putInt(r7, r13, r0)
            int r0 = r3 + 4
            goto L_0x02a5
        L_0x026a:
            r4 = r33
            r10 = r2
            r8 = r20
            r20 = r21
            r0 = 1
            if (r1 != r0) goto L_0x028c
            long r21 = com.google.android.gms.internal.ads.zzgpv.zzn(r15, r3)
            r0 = r11
            r1 = r34
            r9 = r3
            r2 = r13
            r13 = r4
            r4 = r21
            r0.putLong(r1, r2, r4)
            int r0 = r9 + 8
            r4 = r6 | r28
            r14 = r37
            r1 = r8
            goto L_0x02d8
        L_0x028c:
            r5 = r37
            r0 = r3
            r3 = r4
            goto L_0x032b
        L_0x0292:
            r4 = r33
            r10 = r2
            r9 = r3
            r8 = r20
            r20 = r21
            if (r1 != 0) goto L_0x02e3
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r9, r12)
            int r1 = r12.zza
            r11.putInt(r7, r13, r1)
        L_0x02a5:
            r1 = r6 | r28
            r14 = r37
            r13 = r38
            r6 = r4
            r2 = r10
            r5 = r17
            r3 = r20
            r10 = -1
            r4 = r1
            r1 = r8
            goto L_0x001d
        L_0x02b6:
            r4 = r33
            r10 = r2
            r9 = r3
            r8 = r20
            r20 = r21
            if (r1 != 0) goto L_0x02e3
            int r9 = com.google.android.gms.internal.ads.zzgpv.zzk(r15, r9, r12)
            long r2 = r12.zzb
            r0 = r11
            r1 = r34
            r21 = r2
            r2 = r13
            r13 = r4
            r4 = r21
            r0.putLong(r1, r2, r4)
            r4 = r6 | r28
            r14 = r37
            r1 = r8
            r0 = r9
        L_0x02d8:
            r2 = r10
            r6 = r13
            r5 = r17
            r3 = r20
            r10 = -1
            r13 = r38
            goto L_0x001d
        L_0x02e3:
            r5 = r37
            r3 = r4
            goto L_0x032a
        L_0x02e7:
            r10 = r2
            r9 = r3
            r8 = r20
            r20 = r21
            r0 = 5
            r3 = r33
            if (r1 != r0) goto L_0x0328
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzb(r15, r9)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            com.google.android.gms.internal.ads.zzguu.zzs(r7, r13, r0)
            int r0 = r9 + 4
            goto L_0x0318
        L_0x0300:
            r10 = r2
            r9 = r3
            r8 = r20
            r20 = r21
            r0 = 1
            r3 = r33
            if (r1 != r0) goto L_0x0328
            long r0 = com.google.android.gms.internal.ads.zzgpv.zzn(r15, r9)
            double r0 = java.lang.Double.longBitsToDouble(r0)
            com.google.android.gms.internal.ads.zzguu.zzr(r7, r13, r0)
            int r0 = r9 + 8
        L_0x0318:
            r4 = r6 | r28
            r14 = r37
            r13 = r38
            r6 = r3
            r1 = r8
            r2 = r10
            r5 = r17
            r3 = r20
        L_0x0325:
            r10 = -1
            goto L_0x001d
        L_0x0328:
            r5 = r37
        L_0x032a:
            r0 = r9
        L_0x032b:
            r1 = r10
            r4 = r11
            r2 = r20
            r19 = -1
            r20 = r8
        L_0x0333:
            r8 = r38
            r14 = r1
            r9 = r2
            r5 = r12
            r2 = r0
            r31 = r6
            r6 = r3
            r3 = r20
            r20 = r31
            goto L_0x0bab
        L_0x0342:
            r8 = r2
            r17 = r5
            r24 = r20
            r2 = r26
            r19 = -1
            r5 = r37
            r20 = r4
            r4 = r11
            r31 = r21
            r21 = r3
            r3 = r6
            r6 = r31
            r11 = 27
            r26 = 10
            if (r0 != r11) goto L_0x03b7
            r11 = 2
            if (r1 != r11) goto L_0x03ab
            java.lang.Object r0 = r4.getObject(r7, r13)
            com.google.android.gms.internal.ads.zzgrz r0 = (com.google.android.gms.internal.ads.zzgrz) r0
            boolean r1 = r0.zzc()
            if (r1 != 0) goto L_0x0380
            int r1 = r0.size()
            if (r1 != 0) goto L_0x0375
            r1 = 10
            goto L_0x0379
        L_0x0375:
            int r26 = r1 + r1
            r1 = r26
        L_0x0379:
            com.google.android.gms.internal.ads.zzgrz r0 = r0.zzd(r1)
            r4.putObject(r7, r13, r0)
        L_0x0380:
            r13 = r0
            com.google.android.gms.internal.ads.zzgtt r0 = r3.zzx(r8)
            r1 = r8
            r8 = r0
            r9 = r6
            r10 = r35
            r0 = r24
            r11 = r21
            r2 = r12
            r12 = r37
            r14 = r39
            int r8 = com.google.android.gms.internal.ads.zzgpv.zze(r8, r9, r10, r11, r12, r13, r14)
            r13 = r38
            r12 = r2
            r11 = r4
            r14 = r5
            r5 = r17
            r4 = r20
            r10 = -1
            r2 = r1
            r1 = r0
            r0 = r8
            r31 = r6
            r6 = r3
            r3 = r31
            goto L_0x001d
        L_0x03ab:
            r28 = r4
            r4 = r5
            r2 = r8
            r8 = r12
            r12 = r21
            r5 = r3
            r3 = r24
            goto L_0x0921
        L_0x03b7:
            r11 = r24
            r3 = 49
            if (r0 > r3) goto L_0x08e9
            long r9 = (long) r9
            sun.misc.Unsafe r3 = zzb
            java.lang.Object r24 = r3.getObject(r7, r13)
            r28 = r4
            r4 = r24
            com.google.android.gms.internal.ads.zzgrz r4 = (com.google.android.gms.internal.ads.zzgrz) r4
            boolean r24 = r4.zzc()
            if (r24 != 0) goto L_0x03ea
            int r24 = r4.size()
            if (r24 != 0) goto L_0x03db
            r24 = r2
            r2 = 10
            goto L_0x03e1
        L_0x03db:
            int r26 = r24 + r24
            r24 = r2
            r2 = r26
        L_0x03e1:
            com.google.android.gms.internal.ads.zzgrz r2 = r4.zzd(r2)
            r3.putObject(r7, r13, r2)
            r13 = r2
            goto L_0x03ed
        L_0x03ea:
            r24 = r2
            r13 = r4
        L_0x03ed:
            switch(r0) {
                case 18: goto L_0x0851;
                case 19: goto L_0x07f8;
                case 20: goto L_0x07ac;
                case 21: goto L_0x07ac;
                case 22: goto L_0x077d;
                case 23: goto L_0x0731;
                case 24: goto L_0x06e4;
                case 25: goto L_0x0683;
                case 26: goto L_0x05ba;
                case 27: goto L_0x0580;
                case 28: goto L_0x0520;
                case 29: goto L_0x077d;
                case 30: goto L_0x04ce;
                case 31: goto L_0x06e4;
                case 32: goto L_0x0731;
                case 33: goto L_0x046d;
                case 34: goto L_0x041b;
                case 35: goto L_0x0851;
                case 36: goto L_0x07f8;
                case 37: goto L_0x07ac;
                case 38: goto L_0x07ac;
                case 39: goto L_0x077d;
                case 40: goto L_0x0731;
                case 41: goto L_0x06e4;
                case 42: goto L_0x0683;
                case 43: goto L_0x077d;
                case 44: goto L_0x04ce;
                case 45: goto L_0x06e4;
                case 46: goto L_0x0731;
                case 47: goto L_0x046d;
                case 48: goto L_0x041b;
                default: goto L_0x03f0;
            }
        L_0x03f0:
            r10 = r33
            r7 = r5
            r14 = r8
            r9 = r11
            r8 = r12
            r12 = r21
            r11 = r28
            r0 = 3
            if (r1 != r0) goto L_0x08c9
            com.google.android.gms.internal.ads.zzgtt r21 = r10.zzx(r14)
            r0 = r6 & -8
            r22 = r0 | 4
            r0 = r21
            r1 = r35
            r2 = r12
            r3 = r37
            r4 = r22
            r5 = r39
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzc(r0, r1, r2, r3, r4, r5)
            java.lang.Object r1 = r8.zzc
            r13.add(r1)
            goto L_0x08ab
        L_0x041b:
            r0 = 2
            if (r1 != r0) goto L_0x0442
            com.google.android.gms.internal.ads.zzgsp r13 = (com.google.android.gms.internal.ads.zzgsp) r13
            r14 = r21
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r14, r12)
            int r1 = r12.zza
            int r1 = r1 + r0
        L_0x0429:
            if (r0 >= r1) goto L_0x0439
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzk(r15, r0, r12)
            long r2 = r12.zzb
            long r2 = com.google.android.gms.internal.ads.zzgqq.zzG(r2)
            r13.zzg(r2)
            goto L_0x0429
        L_0x0439:
            if (r0 != r1) goto L_0x043d
            goto L_0x04bc
        L_0x043d:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzj()
            throw r0
        L_0x0442:
            r14 = r21
            if (r1 != 0) goto L_0x04ca
            com.google.android.gms.internal.ads.zzgsp r13 = (com.google.android.gms.internal.ads.zzgsp) r13
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzk(r15, r14, r12)
            long r1 = r12.zzb
            long r1 = com.google.android.gms.internal.ads.zzgqq.zzG(r1)
            r13.zzg(r1)
        L_0x0455:
            if (r0 >= r5) goto L_0x04bc
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r0, r12)
            int r2 = r12.zza
            if (r6 != r2) goto L_0x04bc
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzk(r15, r1, r12)
            long r1 = r12.zzb
            long r1 = com.google.android.gms.internal.ads.zzgqq.zzG(r1)
            r13.zzg(r1)
            goto L_0x0455
        L_0x046d:
            r14 = r21
            r0 = 2
            if (r1 != r0) goto L_0x0493
            com.google.android.gms.internal.ads.zzgrr r13 = (com.google.android.gms.internal.ads.zzgrr) r13
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r14, r12)
            int r1 = r12.zza
            int r1 = r1 + r0
        L_0x047b:
            if (r0 >= r1) goto L_0x048b
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r0, r12)
            int r2 = r12.zza
            int r2 = com.google.android.gms.internal.ads.zzgqq.zzF(r2)
            r13.zzh(r2)
            goto L_0x047b
        L_0x048b:
            if (r0 != r1) goto L_0x048e
            goto L_0x04bc
        L_0x048e:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzj()
            throw r0
        L_0x0493:
            if (r1 != 0) goto L_0x04ca
            com.google.android.gms.internal.ads.zzgrr r13 = (com.google.android.gms.internal.ads.zzgrr) r13
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r14, r12)
            int r1 = r12.zza
            int r1 = com.google.android.gms.internal.ads.zzgqq.zzF(r1)
            r13.zzh(r1)
        L_0x04a4:
            if (r0 >= r5) goto L_0x04bc
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r0, r12)
            int r2 = r12.zza
            if (r6 != r2) goto L_0x04bc
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r1, r12)
            int r1 = r12.zza
            int r1 = com.google.android.gms.internal.ads.zzgqq.zzF(r1)
            r13.zzh(r1)
            goto L_0x04a4
        L_0x04bc:
            r10 = r33
            r7 = r5
            r9 = r11
            r11 = r28
            r31 = r14
            r14 = r8
            r8 = r12
            r12 = r31
            goto L_0x08ca
        L_0x04ca:
            r10 = r33
            r7 = r5
            goto L_0x0515
        L_0x04ce:
            r14 = r21
            r0 = 2
            if (r1 != r0) goto L_0x04df
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzf(r15, r14, r13, r12)
            r10 = r33
            r21 = r0
            r7 = r5
            r9 = r28
            goto L_0x04f5
        L_0x04df:
            if (r1 != 0) goto L_0x0512
            r0 = r6
            r1 = r35
            r2 = r14
            r10 = r33
            r3 = r37
            r9 = r28
            r4 = r13
            r7 = r5
            r5 = r39
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzj(r0, r1, r2, r3, r4, r5)
            r21 = r0
        L_0x04f5:
            com.google.android.gms.internal.ads.zzgru r3 = r10.zzw(r8)
            r4 = 0
            com.google.android.gms.internal.ads.zzguk r5 = r10.zzn
            r0 = r34
            r1 = r11
            r2 = r13
            com.google.android.gms.internal.ads.zzgtv.zzo(r0, r1, r2, r3, r4, r5)
            r0 = r21
        L_0x0505:
            r31 = r14
            r14 = r8
            r8 = r12
            r12 = r31
            r32 = r11
            r11 = r9
            r9 = r32
            goto L_0x08ca
        L_0x0512:
            r7 = r5
            r10 = r33
        L_0x0515:
            r9 = r11
            r11 = r28
            r31 = r14
            r14 = r8
            r8 = r12
            r12 = r31
            goto L_0x08c9
        L_0x0520:
            r10 = r33
            r7 = r5
            r14 = r21
            r9 = r28
            r0 = 2
            if (r1 != r0) goto L_0x05ad
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r14, r12)
            int r1 = r12.zza
            if (r1 < 0) goto L_0x057b
            int r2 = r15.length
            int r2 = r2 - r0
            if (r1 > r2) goto L_0x0576
            if (r1 != 0) goto L_0x053e
            com.google.android.gms.internal.ads.zzgqi r1 = com.google.android.gms.internal.ads.zzgqi.zzb
            r13.add(r1)
            goto L_0x0546
        L_0x053e:
            com.google.android.gms.internal.ads.zzgqi r2 = com.google.android.gms.internal.ads.zzgqi.zzv(r15, r0, r1)
            r13.add(r2)
        L_0x0545:
            int r0 = r0 + r1
        L_0x0546:
            if (r0 >= r7) goto L_0x0505
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r0, r12)
            int r2 = r12.zza
            if (r6 != r2) goto L_0x0505
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r1, r12)
            int r1 = r12.zza
            if (r1 < 0) goto L_0x0571
            int r2 = r15.length
            int r2 = r2 - r0
            if (r1 > r2) goto L_0x056c
            if (r1 != 0) goto L_0x0564
            com.google.android.gms.internal.ads.zzgqi r1 = com.google.android.gms.internal.ads.zzgqi.zzb
            r13.add(r1)
            goto L_0x0546
        L_0x0564:
            com.google.android.gms.internal.ads.zzgqi r2 = com.google.android.gms.internal.ads.zzgqi.zzv(r15, r0, r1)
            r13.add(r2)
            goto L_0x0545
        L_0x056c:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzj()
            throw r0
        L_0x0571:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzf()
            throw r0
        L_0x0576:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzj()
            throw r0
        L_0x057b:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzf()
            throw r0
        L_0x0580:
            r10 = r33
            r7 = r5
            r14 = r21
            r9 = r28
            r0 = 2
            if (r1 != r0) goto L_0x05ad
            com.google.android.gms.internal.ads.zzgtt r0 = r10.zzx(r8)
            r5 = r8
            r8 = r0
            r4 = r9
            r9 = r6
            r3 = r10
            r10 = r35
            r2 = r11
            r11 = r14
            r0 = r12
            r12 = r37
            r1 = r14
            r14 = r39
            int r8 = com.google.android.gms.internal.ads.zzgpv.zze(r8, r9, r10, r11, r12, r13, r14)
            r12 = r1
            r9 = r2
            r10 = r3
            r11 = r4
            r14 = r5
            r31 = r8
            r8 = r0
            r0 = r31
            goto L_0x08ca
        L_0x05ad:
            r31 = r14
            r14 = r8
            r8 = r12
            r12 = r31
            r32 = r11
            r11 = r9
            r9 = r32
            goto L_0x08c9
        L_0x05ba:
            r3 = r33
            r7 = r5
            r5 = r8
            r2 = r11
            r0 = r12
            r12 = r21
            r4 = r28
            r8 = 2
            if (r1 != r8) goto L_0x067c
            r25 = 536870912(0x20000000, double:2.652494739E-315)
            long r8 = r9 & r25
            int r1 = (r8 > r22 ? 1 : (r8 == r22 ? 0 : -1))
            if (r1 != 0) goto L_0x061a
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r12, r0)
            int r8 = r0.zza
            if (r8 < 0) goto L_0x0615
            if (r8 != 0) goto L_0x05e0
            r11 = r24
            r13.add(r11)
            goto L_0x05ed
        L_0x05e0:
            r11 = r24
            java.lang.String r9 = new java.lang.String
            java.nio.charset.Charset r10 = com.google.android.gms.internal.ads.zzgsa.zzb
            r9.<init>(r15, r1, r8, r10)
            r13.add(r9)
        L_0x05ec:
            int r1 = r1 + r8
        L_0x05ed:
            if (r1 >= r7) goto L_0x078e
            int r8 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r1, r0)
            int r9 = r0.zza
            if (r6 != r9) goto L_0x078e
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r8, r0)
            int r8 = r0.zza
            if (r8 < 0) goto L_0x0610
            if (r8 != 0) goto L_0x0605
            r13.add(r11)
            goto L_0x05ed
        L_0x0605:
            java.lang.String r9 = new java.lang.String
            java.nio.charset.Charset r10 = com.google.android.gms.internal.ads.zzgsa.zzb
            r9.<init>(r15, r1, r8, r10)
            r13.add(r9)
            goto L_0x05ec
        L_0x0610:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzf()
            throw r0
        L_0x0615:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzf()
            throw r0
        L_0x061a:
            r11 = r24
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r12, r0)
            int r8 = r0.zza
            if (r8 < 0) goto L_0x0677
            if (r8 != 0) goto L_0x062a
            r13.add(r11)
            goto L_0x063d
        L_0x062a:
            int r9 = r1 + r8
            boolean r10 = com.google.android.gms.internal.ads.zzguz.zzj(r15, r1, r9)
            if (r10 == 0) goto L_0x0672
            java.lang.String r10 = new java.lang.String
            java.nio.charset.Charset r14 = com.google.android.gms.internal.ads.zzgsa.zzb
            r10.<init>(r15, r1, r8, r14)
            r13.add(r10)
        L_0x063c:
            r1 = r9
        L_0x063d:
            if (r1 >= r7) goto L_0x078e
            int r8 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r1, r0)
            int r9 = r0.zza
            if (r6 != r9) goto L_0x078e
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r8, r0)
            int r8 = r0.zza
            if (r8 < 0) goto L_0x066d
            if (r8 != 0) goto L_0x0655
            r13.add(r11)
            goto L_0x063d
        L_0x0655:
            int r9 = r1 + r8
            boolean r10 = com.google.android.gms.internal.ads.zzguz.zzj(r15, r1, r9)
            if (r10 == 0) goto L_0x0668
            java.lang.String r10 = new java.lang.String
            java.nio.charset.Charset r14 = com.google.android.gms.internal.ads.zzgsa.zzb
            r10.<init>(r15, r1, r8, r14)
            r13.add(r10)
            goto L_0x063c
        L_0x0668:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzd()
            throw r0
        L_0x066d:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzf()
            throw r0
        L_0x0672:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzd()
            throw r0
        L_0x0677:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzf()
            throw r0
        L_0x067c:
            r8 = r0
            r9 = r2
            r10 = r3
            r11 = r4
            r14 = r5
            goto L_0x08c9
        L_0x0683:
            r3 = r33
            r7 = r5
            r5 = r8
            r2 = r11
            r0 = r12
            r12 = r21
            r4 = r28
            r8 = 2
            if (r1 != r8) goto L_0x06b5
            com.google.android.gms.internal.ads.zzgpw r13 = (com.google.android.gms.internal.ads.zzgpw) r13
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r12, r0)
            int r8 = r0.zza
            int r8 = r8 + r1
        L_0x0699:
            if (r1 >= r8) goto L_0x06ac
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzk(r15, r1, r0)
            long r9 = r0.zzb
            int r11 = (r9 > r22 ? 1 : (r9 == r22 ? 0 : -1))
            if (r11 == 0) goto L_0x06a7
            r9 = 1
            goto L_0x06a8
        L_0x06a7:
            r9 = 0
        L_0x06a8:
            r13.zze(r9)
            goto L_0x0699
        L_0x06ac:
            if (r1 != r8) goto L_0x06b0
            goto L_0x078e
        L_0x06b0:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzj()
            throw r0
        L_0x06b5:
            if (r1 != 0) goto L_0x067c
            com.google.android.gms.internal.ads.zzgpw r13 = (com.google.android.gms.internal.ads.zzgpw) r13
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzk(r15, r12, r0)
            long r8 = r0.zzb
            int r10 = (r8 > r22 ? 1 : (r8 == r22 ? 0 : -1))
            if (r10 == 0) goto L_0x06c5
            r8 = 1
            goto L_0x06c6
        L_0x06c5:
            r8 = 0
        L_0x06c6:
            r13.zze(r8)
        L_0x06c9:
            if (r1 >= r7) goto L_0x078e
            int r8 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r1, r0)
            int r9 = r0.zza
            if (r6 != r9) goto L_0x078e
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzk(r15, r8, r0)
            long r8 = r0.zzb
            int r10 = (r8 > r22 ? 1 : (r8 == r22 ? 0 : -1))
            if (r10 == 0) goto L_0x06df
            r8 = 1
            goto L_0x06e0
        L_0x06df:
            r8 = 0
        L_0x06e0:
            r13.zze(r8)
            goto L_0x06c9
        L_0x06e4:
            r3 = r33
            r7 = r5
            r5 = r8
            r2 = r11
            r0 = r12
            r12 = r21
            r4 = r28
            r8 = 2
            if (r1 != r8) goto L_0x070f
            com.google.android.gms.internal.ads.zzgrr r13 = (com.google.android.gms.internal.ads.zzgrr) r13
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r12, r0)
            int r8 = r0.zza
            int r8 = r8 + r1
        L_0x06fa:
            if (r1 >= r8) goto L_0x0706
            int r9 = com.google.android.gms.internal.ads.zzgpv.zzb(r15, r1)
            r13.zzh(r9)
            int r1 = r1 + 4
            goto L_0x06fa
        L_0x0706:
            if (r1 != r8) goto L_0x070a
            goto L_0x078e
        L_0x070a:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzj()
            throw r0
        L_0x070f:
            r8 = 5
            if (r1 != r8) goto L_0x067c
            com.google.android.gms.internal.ads.zzgrr r13 = (com.google.android.gms.internal.ads.zzgrr) r13
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzb(r15, r12)
            r13.zzh(r1)
            int r1 = r12 + 4
        L_0x071d:
            if (r1 >= r7) goto L_0x078e
            int r8 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r1, r0)
            int r9 = r0.zza
            if (r6 != r9) goto L_0x078e
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzb(r15, r8)
            r13.zzh(r1)
            int r1 = r8 + 4
            goto L_0x071d
        L_0x0731:
            r3 = r33
            r7 = r5
            r5 = r8
            r2 = r11
            r0 = r12
            r12 = r21
            r4 = r28
            r8 = 2
            if (r1 != r8) goto L_0x075b
            com.google.android.gms.internal.ads.zzgsp r13 = (com.google.android.gms.internal.ads.zzgsp) r13
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r12, r0)
            int r8 = r0.zza
            int r8 = r8 + r1
        L_0x0747:
            if (r1 >= r8) goto L_0x0753
            long r9 = com.google.android.gms.internal.ads.zzgpv.zzn(r15, r1)
            r13.zzg(r9)
            int r1 = r1 + 8
            goto L_0x0747
        L_0x0753:
            if (r1 != r8) goto L_0x0756
            goto L_0x078e
        L_0x0756:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzj()
            throw r0
        L_0x075b:
            r8 = 1
            if (r1 != r8) goto L_0x067c
            com.google.android.gms.internal.ads.zzgsp r13 = (com.google.android.gms.internal.ads.zzgsp) r13
            long r8 = com.google.android.gms.internal.ads.zzgpv.zzn(r15, r12)
            r13.zzg(r8)
            int r1 = r12 + 8
        L_0x0769:
            if (r1 >= r7) goto L_0x078e
            int r8 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r1, r0)
            int r9 = r0.zza
            if (r6 != r9) goto L_0x078e
            long r9 = com.google.android.gms.internal.ads.zzgpv.zzn(r15, r8)
            r13.zzg(r9)
            int r1 = r8 + 8
            goto L_0x0769
        L_0x077d:
            r3 = r33
            r7 = r5
            r5 = r8
            r2 = r11
            r0 = r12
            r12 = r21
            r4 = r28
            r8 = 2
            if (r1 != r8) goto L_0x0796
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzf(r15, r12, r13, r0)
        L_0x078e:
            r8 = r0
            r0 = r1
            r9 = r2
            r10 = r3
            r11 = r4
            r14 = r5
            goto L_0x08ca
        L_0x0796:
            if (r1 != 0) goto L_0x067c
            r8 = r0
            r0 = r6
            r1 = r35
            r9 = r2
            r2 = r12
            r10 = r3
            r3 = r37
            r11 = r4
            r4 = r13
            r14 = r5
            r5 = r39
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzj(r0, r1, r2, r3, r4, r5)
            goto L_0x08ca
        L_0x07ac:
            r10 = r33
            r7 = r5
            r14 = r8
            r9 = r11
            r8 = r12
            r12 = r21
            r11 = r28
            r0 = 2
            if (r1 != r0) goto L_0x07d7
            com.google.android.gms.internal.ads.zzgsp r13 = (com.google.android.gms.internal.ads.zzgsp) r13
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r12, r8)
            int r1 = r8.zza
            int r1 = r1 + r0
        L_0x07c2:
            if (r0 >= r1) goto L_0x07ce
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzk(r15, r0, r8)
            long r2 = r8.zzb
            r13.zzg(r2)
            goto L_0x07c2
        L_0x07ce:
            if (r0 != r1) goto L_0x07d2
            goto L_0x08ca
        L_0x07d2:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzj()
            throw r0
        L_0x07d7:
            if (r1 != 0) goto L_0x08c9
            com.google.android.gms.internal.ads.zzgsp r13 = (com.google.android.gms.internal.ads.zzgsp) r13
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzk(r15, r12, r8)
            long r1 = r8.zzb
            r13.zzg(r1)
        L_0x07e4:
            if (r0 >= r7) goto L_0x08ca
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r0, r8)
            int r2 = r8.zza
            if (r6 != r2) goto L_0x08ca
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzk(r15, r1, r8)
            long r1 = r8.zzb
            r13.zzg(r1)
            goto L_0x07e4
        L_0x07f8:
            r10 = r33
            r7 = r5
            r14 = r8
            r9 = r11
            r8 = r12
            r12 = r21
            r11 = r28
            r0 = 2
            if (r1 != r0) goto L_0x0827
            com.google.android.gms.internal.ads.zzgrj r13 = (com.google.android.gms.internal.ads.zzgrj) r13
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r12, r8)
            int r1 = r8.zza
            int r1 = r1 + r0
        L_0x080e:
            if (r0 >= r1) goto L_0x081e
            int r2 = com.google.android.gms.internal.ads.zzgpv.zzb(r15, r0)
            float r2 = java.lang.Float.intBitsToFloat(r2)
            r13.zze(r2)
            int r0 = r0 + 4
            goto L_0x080e
        L_0x081e:
            if (r0 != r1) goto L_0x0822
            goto L_0x08ca
        L_0x0822:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzj()
            throw r0
        L_0x0827:
            r0 = 5
            if (r1 != r0) goto L_0x08c9
            com.google.android.gms.internal.ads.zzgrj r13 = (com.google.android.gms.internal.ads.zzgrj) r13
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzb(r15, r12)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r13.zze(r0)
            int r3 = r12 + 4
        L_0x0839:
            if (r3 >= r7) goto L_0x08a9
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r3, r8)
            int r1 = r8.zza
            if (r6 != r1) goto L_0x08a9
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzb(r15, r0)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r13.zze(r1)
            int r3 = r0 + 4
            goto L_0x0839
        L_0x0851:
            r10 = r33
            r7 = r5
            r14 = r8
            r9 = r11
            r8 = r12
            r12 = r21
            r11 = r28
            r0 = 2
            if (r1 != r0) goto L_0x087f
            com.google.android.gms.internal.ads.zzgqz r13 = (com.google.android.gms.internal.ads.zzgqz) r13
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r12, r8)
            int r1 = r8.zza
            int r1 = r1 + r0
        L_0x0867:
            if (r0 >= r1) goto L_0x0877
            long r2 = com.google.android.gms.internal.ads.zzgpv.zzn(r15, r0)
            double r2 = java.lang.Double.longBitsToDouble(r2)
            r13.zze(r2)
            int r0 = r0 + 8
            goto L_0x0867
        L_0x0877:
            if (r0 != r1) goto L_0x087a
            goto L_0x08ca
        L_0x087a:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzj()
            throw r0
        L_0x087f:
            r0 = 1
            if (r1 != r0) goto L_0x08c9
            com.google.android.gms.internal.ads.zzgqz r13 = (com.google.android.gms.internal.ads.zzgqz) r13
            long r0 = com.google.android.gms.internal.ads.zzgpv.zzn(r15, r12)
            double r0 = java.lang.Double.longBitsToDouble(r0)
            r13.zze(r0)
            int r3 = r12 + 8
        L_0x0891:
            if (r3 >= r7) goto L_0x08a9
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r3, r8)
            int r1 = r8.zza
            if (r6 != r1) goto L_0x08a9
            long r1 = com.google.android.gms.internal.ads.zzgpv.zzn(r15, r0)
            double r1 = java.lang.Double.longBitsToDouble(r1)
            r13.zze(r1)
            int r3 = r0 + 8
            goto L_0x0891
        L_0x08a9:
            r0 = r3
            goto L_0x08ca
        L_0x08ab:
            if (r0 >= r7) goto L_0x08ca
            int r2 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r0, r8)
            int r1 = r8.zza
            if (r6 != r1) goto L_0x08ca
            r0 = r21
            r1 = r35
            r3 = r37
            r4 = r22
            r5 = r39
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzc(r0, r1, r2, r3, r4, r5)
            java.lang.Object r1 = r8.zzc
            r13.add(r1)
            goto L_0x08ab
        L_0x08c9:
            r0 = r12
        L_0x08ca:
            if (r0 == r12) goto L_0x08dd
            r13 = r38
            r3 = r6
            r12 = r8
            r1 = r9
            r6 = r10
            r2 = r14
            r5 = r17
            r4 = r20
            r10 = -1
            r14 = r7
            r7 = r34
            goto L_0x001d
        L_0x08dd:
            r7 = r34
            r2 = r0
            r5 = r8
            r3 = r9
            r4 = r11
            r8 = r38
            r9 = r6
            r6 = r10
            goto L_0x0bab
        L_0x08e9:
            r28 = r4
            r7 = r5
            r3 = r11
            r5 = r33
            r11 = r2
            r2 = r8
            r8 = r12
            r12 = r21
            r4 = 50
            if (r0 != r4) goto L_0x092c
            r4 = 2
            if (r1 != r4) goto L_0x091e
            sun.misc.Unsafe r0 = zzb
            java.lang.Object r1 = r5.zzz(r2)
            r7 = r34
            java.lang.Object r2 = r0.getObject(r7, r13)
            boolean r3 = com.google.android.gms.internal.ads.zzgsv.zza(r2)
            if (r3 == 0) goto L_0x091b
            com.google.android.gms.internal.ads.zzgsu r3 = com.google.android.gms.internal.ads.zzgsu.zza()
            com.google.android.gms.internal.ads.zzgsu r3 = r3.zzb()
            com.google.android.gms.internal.ads.zzgsv.zzb(r3, r2)
            r0.putObject(r7, r13, r3)
        L_0x091b:
            com.google.android.gms.internal.ads.zzgst r1 = (com.google.android.gms.internal.ads.zzgst) r1
            throw r18
        L_0x091e:
            r4 = r7
            r7 = r34
        L_0x0921:
            r14 = r2
            r9 = r6
            r2 = r12
            r4 = r28
            r6 = r5
            r5 = r8
            r8 = r38
            goto L_0x0bab
        L_0x092c:
            r4 = r7
            r7 = r34
            int r21 = r2 + 2
            sun.misc.Unsafe r4 = zzb
            r10 = r10[r21]
            r21 = r4
            r4 = 1048575(0xfffff, float:1.469367E-39)
            r10 = r10 & r4
            long r4 = (long) r10
            switch(r0) {
                case 51: goto L_0x0b6f;
                case 52: goto L_0x0b49;
                case 53: goto L_0x0b24;
                case 54: goto L_0x0b24;
                case 55: goto L_0x0b02;
                case 56: goto L_0x0adf;
                case 57: goto L_0x0abc;
                case 58: goto L_0x0a8a;
                case 59: goto L_0x0a44;
                case 60: goto L_0x0a0c;
                case 61: goto L_0x09eb;
                case 62: goto L_0x0b02;
                case 63: goto L_0x09b4;
                case 64: goto L_0x0abc;
                case 65: goto L_0x0adf;
                case 66: goto L_0x0993;
                case 67: goto L_0x0971;
                case 68: goto L_0x0949;
                default: goto L_0x093f;
            }
        L_0x093f:
            r21 = r6
            r5 = r8
            r10 = r12
            r4 = r28
            r6 = r33
            goto L_0x0b95
        L_0x0949:
            r0 = 3
            if (r1 != r0) goto L_0x093f
            r5 = r33
            java.lang.Object r0 = r5.zzB(r7, r3, r2)
            r1 = r6 & -8
            r13 = r1 | 4
            com.google.android.gms.internal.ads.zzgtt r9 = r5.zzx(r2)
            r4 = r8
            r8 = r0
            r10 = r35
            r11 = r12
            r1 = r12
            r12 = r37
            r14 = r39
            int r8 = com.google.android.gms.internal.ads.zzgpv.zzl(r8, r9, r10, r11, r12, r13, r14)
            r5.zzK(r7, r3, r2, r0)
            r10 = r1
            r21 = r6
            r0 = r8
            goto L_0x0a06
        L_0x0971:
            r10 = r12
            r31 = r4
            r5 = r33
            r4 = r8
            r8 = r31
            if (r1 != 0) goto L_0x0a3c
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzk(r15, r10, r4)
            long r11 = r4.zzb
            long r11 = com.google.android.gms.internal.ads.zzgqq.zzG(r11)
            java.lang.Long r1 = java.lang.Long.valueOf(r11)
            r12 = r21
            r12.putObject(r7, r13, r1)
            r12.putInt(r7, r8, r3)
            goto L_0x0a04
        L_0x0993:
            r10 = r12
            r12 = r21
            r31 = r4
            r5 = r33
            r4 = r8
            r8 = r31
            if (r1 != 0) goto L_0x0a3c
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r10, r4)
            int r1 = r4.zza
            int r1 = com.google.android.gms.internal.ads.zzgqq.zzF(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r12.putObject(r7, r13, r1)
            r12.putInt(r7, r8, r3)
            goto L_0x0a04
        L_0x09b4:
            r10 = r12
            r12 = r21
            r31 = r4
            r5 = r33
            r4 = r8
            r8 = r31
            if (r1 != 0) goto L_0x0a3c
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r10, r4)
            int r1 = r4.zza
            com.google.android.gms.internal.ads.zzgru r11 = r5.zzw(r2)
            if (r11 == 0) goto L_0x09e0
            boolean r11 = r11.zza(r1)
            if (r11 == 0) goto L_0x09d3
            goto L_0x09e0
        L_0x09d3:
            com.google.android.gms.internal.ads.zzgul r8 = zzd(r34)
            long r11 = (long) r1
            java.lang.Long r1 = java.lang.Long.valueOf(r11)
            r8.zzj(r6, r1)
            goto L_0x0a04
        L_0x09e0:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r12.putObject(r7, r13, r1)
            r12.putInt(r7, r8, r3)
            goto L_0x0a04
        L_0x09eb:
            r10 = r12
            r12 = r21
            r0 = 2
            r31 = r4
            r5 = r33
            r4 = r8
            r8 = r31
            if (r1 != r0) goto L_0x0a3c
            int r0 = com.google.android.gms.internal.ads.zzgpv.zza(r15, r10, r4)
            java.lang.Object r1 = r4.zzc
            r12.putObject(r7, r13, r1)
            r12.putInt(r7, r8, r3)
        L_0x0a04:
            r21 = r6
        L_0x0a06:
            r6 = r5
            r5 = r4
            r4 = r28
            goto L_0x0b96
        L_0x0a0c:
            r5 = r33
            r4 = r8
            r10 = r12
            r0 = 2
            if (r1 != r0) goto L_0x0a3a
            java.lang.Object r8 = r5.zzB(r7, r3, r2)
            com.google.android.gms.internal.ads.zzgtt r1 = r5.zzx(r2)
            r0 = r8
            r9 = r2
            r2 = r35
            r11 = r3
            r3 = r10
            r12 = r37
            r13 = r4
            r14 = r28
            r4 = r37
            r21 = r6
            r6 = r5
            r5 = r39
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzm(r0, r1, r2, r3, r4, r5)
            r6.zzK(r7, r11, r9, r8)
            r2 = r9
            r3 = r11
            r5 = r13
            r4 = r14
            goto L_0x0b96
        L_0x0a3a:
            r12 = r37
        L_0x0a3c:
            r21 = r6
            r6 = r5
            r5 = r4
            r4 = r28
            goto L_0x0b95
        L_0x0a44:
            r0 = r2
            r29 = r4
            r5 = r8
            r10 = r12
            r12 = r21
            r4 = r28
            r2 = 2
            r8 = r37
            r21 = r6
            r6 = r33
            if (r1 != r2) goto L_0x0ab9
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r10, r5)
            int r2 = r5.zza
            if (r2 != 0) goto L_0x0a64
            r12.putObject(r7, r13, r11)
        L_0x0a61:
            r13 = r29
            goto L_0x0a83
        L_0x0a64:
            r11 = 536870912(0x20000000, float:1.0842022E-19)
            r9 = r9 & r11
            if (r9 == 0) goto L_0x0a77
            int r9 = r1 + r2
            boolean r9 = com.google.android.gms.internal.ads.zzguz.zzj(r15, r1, r9)
            if (r9 == 0) goto L_0x0a72
            goto L_0x0a77
        L_0x0a72:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzd()
            throw r0
        L_0x0a77:
            java.lang.String r9 = new java.lang.String
            java.nio.charset.Charset r11 = com.google.android.gms.internal.ads.zzgsa.zzb
            r9.<init>(r15, r1, r2, r11)
            r12.putObject(r7, r13, r9)
            int r1 = r1 + r2
            goto L_0x0a61
        L_0x0a83:
            r12.putInt(r7, r13, r3)
            r2 = r0
            r0 = r1
            goto L_0x0b96
        L_0x0a8a:
            r0 = r2
            r10 = r12
            r12 = r21
            r21 = r6
            r6 = r33
            r31 = r4
            r5 = r8
            r8 = r31
            r4 = r28
            if (r1 != 0) goto L_0x0ab9
            int r1 = com.google.android.gms.internal.ads.zzgpv.zzk(r15, r10, r5)
            r2 = r0
            r36 = r1
            long r0 = r5.zzb
            int r11 = (r0 > r22 ? 1 : (r0 == r22 ? 0 : -1))
            if (r11 == 0) goto L_0x0aab
            r27 = 1
            goto L_0x0aad
        L_0x0aab:
            r27 = 0
        L_0x0aad:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r27)
            r12.putObject(r7, r13, r0)
            r12.putInt(r7, r8, r3)
            goto L_0x0b46
        L_0x0ab9:
            r2 = r0
            goto L_0x0b95
        L_0x0abc:
            r10 = r12
            r12 = r21
            r0 = 5
            r21 = r6
            r6 = r33
            r31 = r4
            r5 = r8
            r8 = r31
            r4 = r28
            if (r1 != r0) goto L_0x0b95
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzb(r15, r10)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r12.putObject(r7, r13, r0)
            int r0 = r10 + 4
            r12.putInt(r7, r8, r3)
            goto L_0x0b96
        L_0x0adf:
            r10 = r12
            r12 = r21
            r0 = 1
            r21 = r6
            r6 = r33
            r31 = r4
            r5 = r8
            r8 = r31
            r4 = r28
            if (r1 != r0) goto L_0x0b95
            long r0 = com.google.android.gms.internal.ads.zzgpv.zzn(r15, r10)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r12.putObject(r7, r13, r0)
            int r0 = r10 + 8
            r12.putInt(r7, r8, r3)
            goto L_0x0b96
        L_0x0b02:
            r10 = r12
            r12 = r21
            r21 = r6
            r6 = r33
            r31 = r4
            r5 = r8
            r8 = r31
            r4 = r28
            if (r1 != 0) goto L_0x0b95
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzh(r15, r10, r5)
            int r1 = r5.zza
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r12.putObject(r7, r13, r1)
            r12.putInt(r7, r8, r3)
            goto L_0x0b96
        L_0x0b24:
            r10 = r12
            r12 = r21
            r21 = r6
            r6 = r33
            r31 = r4
            r5 = r8
            r8 = r31
            r4 = r28
            if (r1 != 0) goto L_0x0b95
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzk(r15, r10, r5)
            r36 = r0
            long r0 = r5.zzb
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r12.putObject(r7, r13, r0)
            r12.putInt(r7, r8, r3)
        L_0x0b46:
            r0 = r36
            goto L_0x0b96
        L_0x0b49:
            r10 = r12
            r12 = r21
            r0 = 5
            r21 = r6
            r6 = r33
            r31 = r4
            r5 = r8
            r8 = r31
            r4 = r28
            if (r1 != r0) goto L_0x0b95
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzb(r15, r10)
            float r0 = java.lang.Float.intBitsToFloat(r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r12.putObject(r7, r13, r0)
            int r0 = r10 + 4
            r12.putInt(r7, r8, r3)
            goto L_0x0b96
        L_0x0b6f:
            r10 = r12
            r12 = r21
            r0 = 1
            r21 = r6
            r6 = r33
            r31 = r4
            r5 = r8
            r8 = r31
            r4 = r28
            if (r1 != r0) goto L_0x0b95
            long r0 = com.google.android.gms.internal.ads.zzgpv.zzn(r15, r10)
            double r0 = java.lang.Double.longBitsToDouble(r0)
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            r12.putObject(r7, r13, r0)
            int r0 = r10 + 8
            r12.putInt(r7, r8, r3)
            goto L_0x0b96
        L_0x0b95:
            r0 = r10
        L_0x0b96:
            if (r0 == r10) goto L_0x0ba5
            r14 = r37
            r13 = r38
            r1 = r3
            r11 = r4
            r12 = r5
            r5 = r17
            r4 = r20
            goto L_0x0134
        L_0x0ba5:
            r8 = r38
            r14 = r2
            r9 = r21
            r2 = r0
        L_0x0bab:
            if (r9 != r8) goto L_0x0bbb
            if (r8 == 0) goto L_0x0bbb
            r12 = r4
            r10 = r9
            r5 = r17
            r4 = r20
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r9 = r2
            goto L_0x0c10
        L_0x0bbb:
            boolean r0 = r6.zzh
            if (r0 == 0) goto L_0x0be4
            com.google.android.gms.internal.ads.zzgrc r0 = r5.zzd
            com.google.android.gms.internal.ads.zzgrc r1 = com.google.android.gms.internal.ads.zzgrc.zza
            if (r0 == r1) goto L_0x0be4
            com.google.android.gms.internal.ads.zzgta r1 = r6.zzg
            com.google.android.gms.internal.ads.zzgro r0 = r0.zzc(r1, r3)
            if (r0 != 0) goto L_0x0be0
            com.google.android.gms.internal.ads.zzgul r10 = zzd(r34)
            r0 = r9
            r1 = r35
            r11 = r3
            r3 = r37
            r12 = r4
            r4 = r10
            r5 = r39
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzg(r0, r1, r2, r3, r4, r5)
            goto L_0x0bf5
        L_0x0be0:
            r0 = r7
            com.google.android.gms.internal.ads.zzgrn r0 = (com.google.android.gms.internal.ads.zzgrn) r0
            throw r18
        L_0x0be4:
            r11 = r3
            r12 = r4
            com.google.android.gms.internal.ads.zzgul r4 = zzd(r34)
            r0 = r9
            r1 = r35
            r3 = r37
            r5 = r39
            int r0 = com.google.android.gms.internal.ads.zzgpv.zzg(r0, r1, r2, r3, r4, r5)
        L_0x0bf5:
            r13 = r8
            r3 = r9
            r1 = r11
            r11 = r12
            r2 = r14
            r5 = r17
            r4 = r20
            r10 = -1
            r14 = r37
            r12 = r39
            goto L_0x001d
        L_0x0c05:
            r20 = r4
            r17 = r5
            r12 = r11
            r8 = r13
            r9 = r0
            r10 = r3
            r0 = 1048575(0xfffff, float:1.469367E-39)
        L_0x0c10:
            if (r5 == r0) goto L_0x0c16
            long r0 = (long) r5
            r12.putInt(r7, r0, r4)
        L_0x0c16:
            int r0 = r6.zzk
            r11 = r0
        L_0x0c19:
            int r0 = r6.zzl
            if (r11 >= r0) goto L_0x0c30
            int[] r0 = r6.zzj
            r2 = r0[r11]
            r3 = 0
            com.google.android.gms.internal.ads.zzguk r4 = r6.zzn
            r0 = r33
            r1 = r34
            r5 = r34
            r0.zzy(r1, r2, r3, r4, r5)
            int r11 = r11 + 1
            goto L_0x0c19
        L_0x0c30:
            if (r8 != 0) goto L_0x0c3c
            r0 = r37
            if (r9 != r0) goto L_0x0c37
            goto L_0x0c42
        L_0x0c37:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzg()
            throw r0
        L_0x0c3c:
            r0 = r37
            if (r9 > r0) goto L_0x0c43
            if (r10 != r8) goto L_0x0c43
        L_0x0c42:
            return r9
        L_0x0c43:
            com.google.android.gms.internal.ads.zzgsc r0 = com.google.android.gms.internal.ads.zzgsc.zzg()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgtd.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.ads.zzgpu):int");
    }

    public final Object zze() {
        return ((zzgrq) this.zzg).zzaD();
    }

    public final void zzf(Object obj) {
        if (zzQ(obj)) {
            if (obj instanceof zzgrq) {
                zzgrq zzgrq = (zzgrq) obj;
                zzgrq.zzaV(Integer.MAX_VALUE);
                zzgrq.zza = 0;
                zzgrq.zzaT();
            }
            int length = this.zzc.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int zzu = zzu(i10);
                int i11 = 1048575 & zzu;
                int zzt = zzt(zzu);
                long j10 = (long) i11;
                if (zzt != 9) {
                    if (zzt == 60 || zzt == 68) {
                        if (zzR(obj, this.zzc[i10], i10)) {
                            zzx(i10).zzf(zzb.getObject(obj, j10));
                        }
                    } else {
                        switch (zzt) {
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
                                    ((zzgsu) object).zzc();
                                    unsafe.putObject(obj, j10, object);
                                    break;
                                } else {
                                    continue;
                                }
                        }
                    }
                }
                if (zzN(obj, i10)) {
                    zzx(i10).zzf(zzb.getObject(obj, j10));
                }
            }
            this.zzn.zzm(obj);
            if (this.zzh) {
                this.zzo.zze(obj);
            }
        }
    }

    public final void zzg(Object obj, Object obj2) {
        zzD(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.zzc.length; i10 += 3) {
            int zzu = zzu(i10);
            int i11 = this.zzc[i10];
            long j10 = (long) (1048575 & zzu);
            switch (zzt(zzu)) {
                case 0:
                    if (!zzN(obj2, i10)) {
                        break;
                    } else {
                        zzguu.zzr(obj, j10, zzguu.zzb(obj2, j10));
                        zzH(obj, i10);
                        break;
                    }
                case 1:
                    if (!zzN(obj2, i10)) {
                        break;
                    } else {
                        zzguu.zzs(obj, j10, zzguu.zzc(obj2, j10));
                        zzH(obj, i10);
                        break;
                    }
                case 2:
                    if (!zzN(obj2, i10)) {
                        break;
                    } else {
                        zzguu.zzu(obj, j10, zzguu.zzf(obj2, j10));
                        zzH(obj, i10);
                        break;
                    }
                case 3:
                    if (!zzN(obj2, i10)) {
                        break;
                    } else {
                        zzguu.zzu(obj, j10, zzguu.zzf(obj2, j10));
                        zzH(obj, i10);
                        break;
                    }
                case 4:
                    if (!zzN(obj2, i10)) {
                        break;
                    } else {
                        zzguu.zzt(obj, j10, zzguu.zzd(obj2, j10));
                        zzH(obj, i10);
                        break;
                    }
                case 5:
                    if (!zzN(obj2, i10)) {
                        break;
                    } else {
                        zzguu.zzu(obj, j10, zzguu.zzf(obj2, j10));
                        zzH(obj, i10);
                        break;
                    }
                case 6:
                    if (!zzN(obj2, i10)) {
                        break;
                    } else {
                        zzguu.zzt(obj, j10, zzguu.zzd(obj2, j10));
                        zzH(obj, i10);
                        break;
                    }
                case 7:
                    if (!zzN(obj2, i10)) {
                        break;
                    } else {
                        zzguu.zzp(obj, j10, zzguu.zzz(obj2, j10));
                        zzH(obj, i10);
                        break;
                    }
                case 8:
                    if (!zzN(obj2, i10)) {
                        break;
                    } else {
                        zzguu.zzv(obj, j10, zzguu.zzh(obj2, j10));
                        zzH(obj, i10);
                        break;
                    }
                case 9:
                    zzE(obj, obj2, i10);
                    break;
                case 10:
                    if (!zzN(obj2, i10)) {
                        break;
                    } else {
                        zzguu.zzv(obj, j10, zzguu.zzh(obj2, j10));
                        zzH(obj, i10);
                        break;
                    }
                case 11:
                    if (!zzN(obj2, i10)) {
                        break;
                    } else {
                        zzguu.zzt(obj, j10, zzguu.zzd(obj2, j10));
                        zzH(obj, i10);
                        break;
                    }
                case 12:
                    if (!zzN(obj2, i10)) {
                        break;
                    } else {
                        zzguu.zzt(obj, j10, zzguu.zzd(obj2, j10));
                        zzH(obj, i10);
                        break;
                    }
                case 13:
                    if (!zzN(obj2, i10)) {
                        break;
                    } else {
                        zzguu.zzt(obj, j10, zzguu.zzd(obj2, j10));
                        zzH(obj, i10);
                        break;
                    }
                case 14:
                    if (!zzN(obj2, i10)) {
                        break;
                    } else {
                        zzguu.zzu(obj, j10, zzguu.zzf(obj2, j10));
                        zzH(obj, i10);
                        break;
                    }
                case 15:
                    if (!zzN(obj2, i10)) {
                        break;
                    } else {
                        zzguu.zzt(obj, j10, zzguu.zzd(obj2, j10));
                        zzH(obj, i10);
                        break;
                    }
                case 16:
                    if (!zzN(obj2, i10)) {
                        break;
                    } else {
                        zzguu.zzu(obj, j10, zzguu.zzf(obj2, j10));
                        zzH(obj, i10);
                        break;
                    }
                case 17:
                    zzE(obj, obj2, i10);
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
                    int i12 = zzgtv.zza;
                    zzguu.zzv(obj, j10, zzgsv.zzb(zzguu.zzh(obj, j10), zzguu.zzh(obj2, j10)));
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
                    if (!zzR(obj2, i11, i10)) {
                        break;
                    } else {
                        zzguu.zzv(obj, j10, zzguu.zzh(obj2, j10));
                        zzI(obj, i11, i10);
                        break;
                    }
                case 60:
                    zzF(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!zzR(obj2, i11, i10)) {
                        break;
                    } else {
                        zzguu.zzv(obj, j10, zzguu.zzh(obj2, j10));
                        zzI(obj, i11, i10);
                        break;
                    }
                case 68:
                    zzF(obj, obj2, i10);
                    break;
            }
        }
        zzgtv.zzq(this.zzn, obj, obj2);
        if (this.zzh) {
            this.zzo.zza(obj2);
            throw null;
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(12:178|177|179|180|(0)|183|(0)|173|159|160|210|203) */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x05e5, code lost:
        r15 = r9;
        r5 = r11;
        r4 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x0616, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:182:0x0621, code lost:
        r4 = r10.zzc(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:185:0x062c, code lost:
        r0 = r7.zzk;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x0630, code lost:
        if (r0 < r7.zzl) goto L_0x0632;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x0632, code lost:
        r4 = zzy(r18, r7.zzj[r0], r4, r10, r18);
        r0 = r0 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:189:0x0644, code lost:
        if (r4 != null) goto L_0x0646;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x0646, code lost:
        r10.zzn(r9, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:216:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:220:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0183, code lost:
        r13 = r4;
        r11 = r5;
        r14 = r6;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:179:0x061c */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x0621 A[Catch:{ all -> 0x0616 }] */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x0659 A[LOOP:5: B:197:0x0655->B:199:0x0659, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:201:0x066d  */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x062c A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzh(java.lang.Object r18, com.google.android.gms.internal.ads.zzgtl r19, com.google.android.gms.internal.ads.zzgrc r20) throws java.io.IOException {
        /*
            r17 = this;
            r7 = r17
            r15 = r18
            r0 = r19
            r6 = r20
            r20.getClass()
            zzD(r18)
            com.google.android.gms.internal.ads.zzguk r14 = r7.zzn
            com.google.android.gms.internal.ads.zzgrd r5 = r7.zzo
            r16 = 0
            r4 = r16
            r8 = r4
        L_0x0017:
            int r2 = r19.zzc()     // Catch:{ all -> 0x064d }
            int r1 = r7.zzq(r2)     // Catch:{ all -> 0x064d }
            if (r1 >= 0) goto L_0x00b6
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
            r5 = r14
            r6 = r18
            java.lang.Object r4 = r1.zzy(r2, r3, r4, r5, r6)
            int r0 = r0 + 1
            goto L_0x0028
        L_0x003e:
            if (r4 == 0) goto L_0x0649
            r14.zzn(r15, r4)
            return
        L_0x0044:
            boolean r1 = r7.zzh     // Catch:{ all -> 0x00b1 }
            if (r1 != 0) goto L_0x004b
            r11 = r16
            goto L_0x0052
        L_0x004b:
            com.google.android.gms.internal.ads.zzgta r1 = r7.zzg     // Catch:{ all -> 0x00b1 }
            java.lang.Object r1 = r5.zzc(r6, r1, r2)     // Catch:{ all -> 0x00b1 }
            r11 = r1
        L_0x0052:
            if (r11 == 0) goto L_0x0070
            if (r8 != 0) goto L_0x005b
            com.google.android.gms.internal.ads.zzgrh r1 = r5.zzb(r15)     // Catch:{ all -> 0x064d }
            goto L_0x005c
        L_0x005b:
            r1 = r8
        L_0x005c:
            r8 = r5
            r9 = r18
            r10 = r19
            r12 = r20
            r13 = r1
            r3 = r14
            r14 = r4
            r2 = r15
            r15 = r3
            java.lang.Object r4 = r8.zzd(r9, r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x00ac }
            r8 = r1
        L_0x006d:
            r15 = r2
            r14 = r3
            goto L_0x0017
        L_0x0070:
            r3 = r14
            r2 = r15
            r3.zzq(r0)     // Catch:{ all -> 0x00ac }
            if (r4 != 0) goto L_0x007c
            java.lang.Object r1 = r3.zzc(r2)     // Catch:{ all -> 0x00ac }
            r4 = r1
        L_0x007c:
            boolean r1 = r3.zzp(r4, r0)     // Catch:{ all -> 0x00a7 }
            if (r1 != 0) goto L_0x006d
            int r0 = r7.zzk
        L_0x0084:
            int r1 = r7.zzl
            if (r0 >= r1) goto L_0x009f
            int[] r1 = r7.zzj
            r5 = r1[r0]
            r1 = r17
            r9 = r2
            r2 = r18
            r10 = r3
            r3 = r5
            r5 = r10
            r6 = r18
            java.lang.Object r4 = r1.zzy(r2, r3, r4, r5, r6)
            int r0 = r0 + 1
            r2 = r9
            r3 = r10
            goto L_0x0084
        L_0x009f:
            r9 = r2
            r10 = r3
            if (r4 == 0) goto L_0x0649
            r10.zzn(r9, r4)
            return
        L_0x00a7:
            r0 = move-exception
            r9 = r2
            r10 = r3
            goto L_0x0652
        L_0x00ac:
            r0 = move-exception
            r9 = r2
            r10 = r3
            goto L_0x064b
        L_0x00b1:
            r0 = move-exception
            r10 = r14
            r9 = r15
            goto L_0x064b
        L_0x00b6:
            r10 = r14
            r9 = r15
            int r3 = r7.zzu(r1)     // Catch:{ all -> 0x064a }
            int r11 = zzt(r3)     // Catch:{ zzgsb -> 0x0618 }
            r12 = 1048575(0xfffff, float:1.469367E-39)
            switch(r11) {
                case 0: goto L_0x05d5;
                case 1: goto L_0x05c4;
                case 2: goto L_0x05b3;
                case 3: goto L_0x05a2;
                case 4: goto L_0x0591;
                case 5: goto L_0x0580;
                case 6: goto L_0x056e;
                case 7: goto L_0x055c;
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
            if (r13 != 0) goto L_0x05ee
            java.lang.Object r1 = r10.zzc(r9)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05ec
        L_0x00d1:
            java.lang.Object r3 = r7.zzB(r9, r2, r1)     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzgta r3 = (com.google.android.gms.internal.ads.zzgta) r3     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzgtt r11 = r7.zzx(r1)     // Catch:{ zzgsb -> 0x0618 }
            r0.zzt(r3, r11, r6)     // Catch:{ zzgsb -> 0x0618 }
            r7.zzK(r9, r2, r1, r3)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x00e3:
            r3 = r3 & r12
            long r11 = r19.zzn()     // Catch:{ zzgsb -> 0x0618 }
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch:{ zzgsb -> 0x0618 }
            long r12 = (long) r3     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzguu.zzv(r9, r12, r11)     // Catch:{ zzgsb -> 0x0618 }
            r7.zzI(r9, r2, r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x00f5:
            r3 = r3 & r12
            int r11 = r19.zzi()     // Catch:{ zzgsb -> 0x0618 }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ zzgsb -> 0x0618 }
            long r12 = (long) r3     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzguu.zzv(r9, r12, r11)     // Catch:{ zzgsb -> 0x0618 }
            r7.zzI(r9, r2, r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x0107:
            r3 = r3 & r12
            long r11 = r19.zzm()     // Catch:{ zzgsb -> 0x0618 }
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch:{ zzgsb -> 0x0618 }
            long r12 = (long) r3     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzguu.zzv(r9, r12, r11)     // Catch:{ zzgsb -> 0x0618 }
            r7.zzI(r9, r2, r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x0118:
            r3 = r3 & r12
            int r11 = r19.zzh()     // Catch:{ zzgsb -> 0x0618 }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ zzgsb -> 0x0618 }
            long r12 = (long) r3     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzguu.zzv(r9, r12, r11)     // Catch:{ zzgsb -> 0x0618 }
            r7.zzI(r9, r2, r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x0129:
            int r11 = r19.zze()     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzgru r13 = r7.zzw(r1)     // Catch:{ zzgsb -> 0x0618 }
            if (r13 == 0) goto L_0x0141
            boolean r13 = r13.zza(r11)     // Catch:{ zzgsb -> 0x0618 }
            if (r13 == 0) goto L_0x013a
            goto L_0x0141
        L_0x013a:
            java.lang.Object r4 = com.google.android.gms.internal.ads.zzgtv.zzp(r9, r2, r11, r4, r10)     // Catch:{ zzgsb -> 0x0618 }
            r15 = r9
            goto L_0x05e9
        L_0x0141:
            r3 = r3 & r12
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ zzgsb -> 0x0618 }
            long r12 = (long) r3     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzguu.zzv(r9, r12, r11)     // Catch:{ zzgsb -> 0x0618 }
            r7.zzI(r9, r2, r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x014e:
            r3 = r3 & r12
            int r11 = r19.zzj()     // Catch:{ zzgsb -> 0x0618 }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ zzgsb -> 0x0618 }
            long r12 = (long) r3     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzguu.zzv(r9, r12, r11)     // Catch:{ zzgsb -> 0x0618 }
            r7.zzI(r9, r2, r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x015f:
            r3 = r3 & r12
            com.google.android.gms.internal.ads.zzgqi r11 = r19.zzp()     // Catch:{ zzgsb -> 0x0618 }
            long r12 = (long) r3     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzguu.zzv(r9, r12, r11)     // Catch:{ zzgsb -> 0x0618 }
            r7.zzI(r9, r2, r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x016c:
            java.lang.Object r3 = r7.zzB(r9, r2, r1)     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzgta r3 = (com.google.android.gms.internal.ads.zzgta) r3     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzgtt r11 = r7.zzx(r1)     // Catch:{ zzgsb -> 0x0618 }
            r0.zzu(r3, r11, r6)     // Catch:{ zzgsb -> 0x0618 }
            r7.zzK(r9, r2, r1, r3)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x017d:
            r7.zzG(r9, r3, r0)     // Catch:{ zzgsb -> 0x0618 }
            r7.zzI(r9, r2, r1)     // Catch:{ zzgsb -> 0x0618 }
        L_0x0183:
            r13 = r4
            r11 = r5
            r14 = r6
            goto L_0x05e5
        L_0x0188:
            r3 = r3 & r12
            boolean r11 = r19.zzN()     // Catch:{ zzgsb -> 0x0618 }
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)     // Catch:{ zzgsb -> 0x0618 }
            long r12 = (long) r3     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzguu.zzv(r9, r12, r11)     // Catch:{ zzgsb -> 0x0618 }
            r7.zzI(r9, r2, r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x0199:
            r3 = r3 & r12
            int r11 = r19.zzf()     // Catch:{ zzgsb -> 0x0618 }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ zzgsb -> 0x0618 }
            long r12 = (long) r3     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzguu.zzv(r9, r12, r11)     // Catch:{ zzgsb -> 0x0618 }
            r7.zzI(r9, r2, r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x01aa:
            r3 = r3 & r12
            long r11 = r19.zzk()     // Catch:{ zzgsb -> 0x0618 }
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch:{ zzgsb -> 0x0618 }
            long r12 = (long) r3     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzguu.zzv(r9, r12, r11)     // Catch:{ zzgsb -> 0x0618 }
            r7.zzI(r9, r2, r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x01bb:
            r3 = r3 & r12
            int r11 = r19.zzg()     // Catch:{ zzgsb -> 0x0618 }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ zzgsb -> 0x0618 }
            long r12 = (long) r3     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzguu.zzv(r9, r12, r11)     // Catch:{ zzgsb -> 0x0618 }
            r7.zzI(r9, r2, r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x01cc:
            r3 = r3 & r12
            long r11 = r19.zzo()     // Catch:{ zzgsb -> 0x0618 }
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch:{ zzgsb -> 0x0618 }
            long r12 = (long) r3     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzguu.zzv(r9, r12, r11)     // Catch:{ zzgsb -> 0x0618 }
            r7.zzI(r9, r2, r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x01dd:
            r3 = r3 & r12
            long r11 = r19.zzl()     // Catch:{ zzgsb -> 0x0618 }
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch:{ zzgsb -> 0x0618 }
            long r12 = (long) r3     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzguu.zzv(r9, r12, r11)     // Catch:{ zzgsb -> 0x0618 }
            r7.zzI(r9, r2, r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x01ee:
            r3 = r3 & r12
            float r11 = r19.zzb()     // Catch:{ zzgsb -> 0x0618 }
            java.lang.Float r11 = java.lang.Float.valueOf(r11)     // Catch:{ zzgsb -> 0x0618 }
            long r12 = (long) r3     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzguu.zzv(r9, r12, r11)     // Catch:{ zzgsb -> 0x0618 }
            r7.zzI(r9, r2, r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x01ff:
            r3 = r3 & r12
            double r11 = r19.zza()     // Catch:{ zzgsb -> 0x0618 }
            java.lang.Double r11 = java.lang.Double.valueOf(r11)     // Catch:{ zzgsb -> 0x0618 }
            long r12 = (long) r3     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzguu.zzv(r9, r12, r11)     // Catch:{ zzgsb -> 0x0618 }
            r7.zzI(r9, r2, r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x0211:
            java.lang.Object r2 = r7.zzz(r1)     // Catch:{ zzgsb -> 0x0618 }
            int r1 = r7.zzu(r1)     // Catch:{ zzgsb -> 0x0618 }
            r1 = r1 & r12
            long r11 = (long) r1     // Catch:{ zzgsb -> 0x0618 }
            java.lang.Object r1 = com.google.android.gms.internal.ads.zzguu.zzh(r9, r11)     // Catch:{ zzgsb -> 0x0618 }
            if (r1 == 0) goto L_0x0237
            boolean r3 = com.google.android.gms.internal.ads.zzgsv.zza(r1)     // Catch:{ zzgsb -> 0x0618 }
            if (r3 == 0) goto L_0x0242
            com.google.android.gms.internal.ads.zzgsu r3 = com.google.android.gms.internal.ads.zzgsu.zza()     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzgsu r3 = r3.zzb()     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzgsv.zzb(r3, r1)     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzguu.zzv(r9, r11, r3)     // Catch:{ zzgsb -> 0x0618 }
            r1 = r3
            goto L_0x0242
        L_0x0237:
            com.google.android.gms.internal.ads.zzgsu r1 = com.google.android.gms.internal.ads.zzgsu.zza()     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzgsu r1 = r1.zzb()     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzguu.zzv(r9, r11, r1)     // Catch:{ zzgsb -> 0x0618 }
        L_0x0242:
            com.google.android.gms.internal.ads.zzgsu r1 = (com.google.android.gms.internal.ads.zzgsu) r1     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzgst r2 = (com.google.android.gms.internal.ads.zzgst) r2     // Catch:{ zzgsb -> 0x0618 }
            throw r16     // Catch:{ zzgsb -> 0x0618 }
        L_0x0247:
            r2 = r3 & r12
            com.google.android.gms.internal.ads.zzgtt r1 = r7.zzx(r1)     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzgso r3 = r7.zzm     // Catch:{ zzgsb -> 0x0618 }
            long r11 = (long) r2     // Catch:{ zzgsb -> 0x0618 }
            java.util.List r2 = r3.zza(r9, r11)     // Catch:{ zzgsb -> 0x0618 }
            r0.zzC(r2, r1, r6)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x0259:
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x0618 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x0618 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x0618 }
            r0.zzJ(r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x0267:
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x0618 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x0618 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x0618 }
            r0.zzI(r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x0275:
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x0618 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x0618 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x0618 }
            r0.zzH(r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x0283:
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x0618 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x0618 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x0618 }
            r0.zzG(r1)     // Catch:{ zzgsb -> 0x0618 }
            goto L_0x0183
        L_0x0291:
            com.google.android.gms.internal.ads.zzgso r11 = r7.zzm     // Catch:{ zzgsb -> 0x0618 }
            r3 = r3 & r12
            long r12 = (long) r3     // Catch:{ zzgsb -> 0x0618 }
            java.util.List r3 = r11.zza(r9, r12)     // Catch:{ zzgsb -> 0x0618 }
            r0.zzy(r3)     // Catch:{ zzgsb -> 0x0618 }
            com.google.android.gms.internal.ads.zzgru r11 = r7.zzw(r1)     // Catch:{ zzgsb -> 0x0618 }
            r1 = r18
            r13 = r4
            r4 = r11
            r11 = r5
            r5 = r13
            r14 = r6
            r6 = r10
            java.lang.Object r4 = com.google.android.gms.internal.ads.zzgtv.zzo(r1, r2, r3, r4, r5, r6)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x0613
        L_0x02ae:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzL(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x02bf:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzv(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x02d0:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzz(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x02e1:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzA(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x02f2:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzD(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x0303:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzM(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x0314:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzE(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x0325:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzB(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x0336:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzx(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x0347:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzJ(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x0358:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzI(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x0369:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzH(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x037a:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzG(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x038b:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r4 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r3 = r3 & r12
            long r5 = (long) r3     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r3 = r4.zza(r9, r5)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzy(r3)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzgru r4 = r7.zzw(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r1 = r18
            r5 = r13
            r6 = r10
            java.lang.Object r4 = com.google.android.gms.internal.ads.zzgtv.zzo(r1, r2, r3, r4, r5, r6)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x0613
        L_0x03a7:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzL(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x03b8:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzw(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x03c9:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgtt r1 = r7.zzx(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            com.google.android.gms.internal.ads.zzgso r3 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            long r4 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r2 = r3.zza(r9, r4)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzF(r2, r1, r14)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x03de:
            r13 = r4
            r11 = r5
            r14 = r6
            boolean r1 = zzM(r3)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            if (r1 == 0) goto L_0x03f9
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r0
            com.google.android.gms.internal.ads.zzgqr r2 = (com.google.android.gms.internal.ads.zzgqr) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r3 = 1
            r2.zzK(r1, r3)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x03f9:
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r0
            com.google.android.gms.internal.ads.zzgqr r2 = (com.google.android.gms.internal.ads.zzgqr) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r3 = 0
            r2.zzK(r1, r3)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x040b:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzv(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x041c:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzz(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x042d:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzA(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x043e:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzD(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x044f:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzM(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x0460:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzE(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x0471:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzB(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x0482:
            r13 = r4
            r11 = r5
            r14 = r6
            com.google.android.gms.internal.ads.zzgso r1 = r7.zzm     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            java.util.List r1 = r1.zza(r9, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzx(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x0493:
            r13 = r4
            r11 = r5
            r14 = r6
            java.lang.Object r2 = r7.zzA(r9, r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzgta r2 = (com.google.android.gms.internal.ads.zzgta) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzgtt r3 = r7.zzx(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzt(r2, r3, r14)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r7.zzJ(r9, r1, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x04a8:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            long r3 = r19.zzn()     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            long r5 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzguu.zzu(r9, r5, r3)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r7.zzH(r9, r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x04ba:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            int r3 = r19.zzi()     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            long r4 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzguu.zzt(r9, r4, r3)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r7.zzH(r9, r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x04cc:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            long r3 = r19.zzm()     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            long r5 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzguu.zzu(r9, r5, r3)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r7.zzH(r9, r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x04de:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            int r3 = r19.zzh()     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            long r4 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzguu.zzt(r9, r4, r3)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r7.zzH(r9, r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x04f0:
            r13 = r4
            r11 = r5
            r14 = r6
            int r4 = r19.zze()     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzgru r5 = r7.zzw(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            if (r5 == 0) goto L_0x050a
            boolean r5 = r5.zza(r4)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            if (r5 == 0) goto L_0x0504
            goto L_0x050a
        L_0x0504:
            java.lang.Object r4 = com.google.android.gms.internal.ads.zzgtv.zzp(r9, r2, r4, r13, r10)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x0613
        L_0x050a:
            r2 = r3 & r12
            long r2 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzguu.zzt(r9, r2, r4)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r7.zzH(r9, r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x0515:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            int r3 = r19.zzj()     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            long r4 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzguu.zzt(r9, r4, r3)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r7.zzH(r9, r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x0527:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            com.google.android.gms.internal.ads.zzgqi r3 = r19.zzp()     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            long r4 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzguu.zzv(r9, r4, r3)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r7.zzH(r9, r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x0539:
            r13 = r4
            r11 = r5
            r14 = r6
            java.lang.Object r2 = r7.zzA(r9, r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzgta r2 = (com.google.android.gms.internal.ads.zzgta) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzgtt r3 = r7.zzx(r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r0.zzu(r2, r3, r14)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r7.zzJ(r9, r1, r2)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x054e:
            r13 = r4
            r11 = r5
            r14 = r6
            r7.zzG(r9, r3, r0)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r7.zzH(r9, r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x0559:
            r0 = move-exception
            goto L_0x0651
        L_0x055c:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            boolean r3 = r19.zzN()     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            long r4 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzguu.zzp(r9, r4, r3)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r7.zzH(r9, r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x056e:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            int r3 = r19.zzf()     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            long r4 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzguu.zzt(r9, r4, r3)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r7.zzH(r9, r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x0580:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            long r3 = r19.zzk()     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            long r5 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzguu.zzu(r9, r5, r3)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r7.zzH(r9, r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x0591:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            int r3 = r19.zzg()     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            long r4 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzguu.zzt(r9, r4, r3)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r7.zzH(r9, r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x05a2:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            long r3 = r19.zzo()     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            long r5 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzguu.zzu(r9, r5, r3)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r7.zzH(r9, r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x05b3:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            long r3 = r19.zzl()     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            long r5 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzguu.zzu(r9, r5, r3)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r7.zzH(r9, r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x05c4:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            float r3 = r19.zzb()     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            long r4 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzguu.zzs(r9, r4, r3)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r7.zzH(r9, r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            goto L_0x05e5
        L_0x05d5:
            r13 = r4
            r11 = r5
            r14 = r6
            r2 = r3 & r12
            double r3 = r19.zza()     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            long r5 = (long) r2     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            com.google.android.gms.internal.ads.zzguu.zzr(r9, r5, r3)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
            r7.zzH(r9, r1)     // Catch:{ zzgsb -> 0x061b, all -> 0x0559 }
        L_0x05e5:
            r15 = r9
            r5 = r11
            r4 = r13
        L_0x05e8:
            r6 = r14
        L_0x05e9:
            r14 = r10
            goto L_0x0017
        L_0x05ec:
            r4 = r1
            goto L_0x05ef
        L_0x05ee:
            r4 = r13
        L_0x05ef:
            boolean r1 = r10.zzp(r4, r0)     // Catch:{ zzgsb -> 0x061c }
            if (r1 != 0) goto L_0x0613
            int r0 = r7.zzk
        L_0x05f7:
            int r1 = r7.zzl
            if (r0 >= r1) goto L_0x060d
            int[] r1 = r7.zzj
            r3 = r1[r0]
            r1 = r17
            r2 = r18
            r5 = r10
            r6 = r18
            java.lang.Object r4 = r1.zzy(r2, r3, r4, r5, r6)
            int r0 = r0 + 1
            goto L_0x05f7
        L_0x060d:
            if (r4 == 0) goto L_0x0649
            r10.zzn(r9, r4)
            return
        L_0x0613:
            r15 = r9
            r5 = r11
            goto L_0x05e8
        L_0x0616:
            r0 = move-exception
            goto L_0x0652
        L_0x0618:
            r13 = r4
            r11 = r5
            r14 = r6
        L_0x061b:
            r4 = r13
        L_0x061c:
            r10.zzq(r0)     // Catch:{ all -> 0x0616 }
            if (r4 != 0) goto L_0x0626
            java.lang.Object r1 = r10.zzc(r9)     // Catch:{ all -> 0x0616 }
            r4 = r1
        L_0x0626:
            boolean r1 = r10.zzp(r4, r0)     // Catch:{ all -> 0x0616 }
            if (r1 != 0) goto L_0x0613
            int r0 = r7.zzk
        L_0x062e:
            int r1 = r7.zzl
            if (r0 >= r1) goto L_0x0644
            int[] r1 = r7.zzj
            r3 = r1[r0]
            r1 = r17
            r2 = r18
            r5 = r10
            r6 = r18
            java.lang.Object r4 = r1.zzy(r2, r3, r4, r5, r6)
            int r0 = r0 + 1
            goto L_0x062e
        L_0x0644:
            if (r4 == 0) goto L_0x0649
            r10.zzn(r9, r4)
        L_0x0649:
            return
        L_0x064a:
            r0 = move-exception
        L_0x064b:
            r13 = r4
            goto L_0x0651
        L_0x064d:
            r0 = move-exception
            r13 = r4
            r10 = r14
            r9 = r15
        L_0x0651:
            r4 = r13
        L_0x0652:
            int r1 = r7.zzk
            r8 = r1
        L_0x0655:
            int r1 = r7.zzl
            if (r8 >= r1) goto L_0x066b
            int[] r1 = r7.zzj
            r3 = r1[r8]
            r1 = r17
            r2 = r18
            r5 = r10
            r6 = r18
            java.lang.Object r4 = r1.zzy(r2, r3, r4, r5, r6)
            int r8 = r8 + 1
            goto L_0x0655
        L_0x066b:
            if (r4 == 0) goto L_0x0670
            r10.zzn(r9, r4)
        L_0x0670:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgtd.zzh(java.lang.Object, com.google.android.gms.internal.ads.zzgtl, com.google.android.gms.internal.ads.zzgrc):void");
    }

    public final void zzi(Object obj, byte[] bArr, int i10, int i11, zzgpu zzgpu) throws IOException {
        zzc(obj, bArr, i10, i11, 0, zzgpu);
    }

    public final boolean zzj(Object obj, Object obj2) {
        boolean z10;
        int length = this.zzc.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int zzu = zzu(i10);
            long j10 = (long) (zzu & 1048575);
            switch (zzt(zzu)) {
                case 0:
                    if (zzL(obj, obj2, i10) && Double.doubleToLongBits(zzguu.zzb(obj, j10)) == Double.doubleToLongBits(zzguu.zzb(obj2, j10))) {
                        continue;
                    }
                case 1:
                    if (zzL(obj, obj2, i10) && Float.floatToIntBits(zzguu.zzc(obj, j10)) == Float.floatToIntBits(zzguu.zzc(obj2, j10))) {
                        continue;
                    }
                case 2:
                    if (zzL(obj, obj2, i10) && zzguu.zzf(obj, j10) == zzguu.zzf(obj2, j10)) {
                        continue;
                    }
                case 3:
                    if (zzL(obj, obj2, i10) && zzguu.zzf(obj, j10) == zzguu.zzf(obj2, j10)) {
                        continue;
                    }
                case 4:
                    if (zzL(obj, obj2, i10) && zzguu.zzd(obj, j10) == zzguu.zzd(obj2, j10)) {
                        continue;
                    }
                case 5:
                    if (zzL(obj, obj2, i10) && zzguu.zzf(obj, j10) == zzguu.zzf(obj2, j10)) {
                        continue;
                    }
                case 6:
                    if (zzL(obj, obj2, i10) && zzguu.zzd(obj, j10) == zzguu.zzd(obj2, j10)) {
                        continue;
                    }
                case 7:
                    if (zzL(obj, obj2, i10) && zzguu.zzz(obj, j10) == zzguu.zzz(obj2, j10)) {
                        continue;
                    }
                case 8:
                    if (zzL(obj, obj2, i10) && zzgtv.zzs(zzguu.zzh(obj, j10), zzguu.zzh(obj2, j10))) {
                        continue;
                    }
                case 9:
                    if (zzL(obj, obj2, i10) && zzgtv.zzs(zzguu.zzh(obj, j10), zzguu.zzh(obj2, j10))) {
                        continue;
                    }
                case 10:
                    if (zzL(obj, obj2, i10) && zzgtv.zzs(zzguu.zzh(obj, j10), zzguu.zzh(obj2, j10))) {
                        continue;
                    }
                case 11:
                    if (zzL(obj, obj2, i10) && zzguu.zzd(obj, j10) == zzguu.zzd(obj2, j10)) {
                        continue;
                    }
                case 12:
                    if (zzL(obj, obj2, i10) && zzguu.zzd(obj, j10) == zzguu.zzd(obj2, j10)) {
                        continue;
                    }
                case 13:
                    if (zzL(obj, obj2, i10) && zzguu.zzd(obj, j10) == zzguu.zzd(obj2, j10)) {
                        continue;
                    }
                case 14:
                    if (zzL(obj, obj2, i10) && zzguu.zzf(obj, j10) == zzguu.zzf(obj2, j10)) {
                        continue;
                    }
                case 15:
                    if (zzL(obj, obj2, i10) && zzguu.zzd(obj, j10) == zzguu.zzd(obj2, j10)) {
                        continue;
                    }
                case 16:
                    if (zzL(obj, obj2, i10) && zzguu.zzf(obj, j10) == zzguu.zzf(obj2, j10)) {
                        continue;
                    }
                case 17:
                    if (zzL(obj, obj2, i10) && zzgtv.zzs(zzguu.zzh(obj, j10), zzguu.zzh(obj2, j10))) {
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
                    z10 = zzgtv.zzs(zzguu.zzh(obj, j10), zzguu.zzh(obj2, j10));
                    break;
                case 50:
                    z10 = zzgtv.zzs(zzguu.zzh(obj, j10), zzguu.zzh(obj2, j10));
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
                    long zzr = (long) (zzr(i10) & 1048575);
                    if (zzguu.zzd(obj, zzr) == zzguu.zzd(obj2, zzr) && zzgtv.zzs(zzguu.zzh(obj, j10), zzguu.zzh(obj2, j10))) {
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
        if (!this.zzh) {
            return true;
        }
        this.zzo.zza(obj);
        this.zzo.zza(obj2);
        throw null;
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
            int zzu = zzu(i15);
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
            if ((268435456 & zzu) != 0 && !zzO(obj, i15, i11, i10, i19)) {
                return false;
            }
            int zzt = zzt(zzu);
            if (zzt != 9 && zzt != 17) {
                if (zzt != 27) {
                    if (zzt == 60 || zzt == 68) {
                        if (zzR(obj2, i16, i15) && !zzP(obj2, zzu, zzx(i15))) {
                            return false;
                        }
                    } else if (zzt != 49) {
                        if (zzt == 50 && !((zzgsu) zzguu.zzh(obj2, (long) (zzu & 1048575))).isEmpty()) {
                            zzgst zzgst = (zzgst) zzz(i15);
                            throw null;
                        }
                    }
                }
                List list = (List) zzguu.zzh(obj2, (long) (zzu & 1048575));
                if (!list.isEmpty()) {
                    zzgtt zzx = zzx(i15);
                    for (int i20 = 0; i20 < list.size(); i20++) {
                        if (!zzx.zzk(list.get(i20))) {
                            return false;
                        }
                    }
                    continue;
                } else {
                    continue;
                }
            } else if (zzO(obj, i15, i11, i10, i19) && !zzP(obj2, zzu, zzx(i15))) {
                return false;
            }
            i14++;
            i12 = i11;
            i13 = i10;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zza(obj2);
        throw null;
    }

    public final void zzm(Object obj, zzgqy zzgqy) throws IOException {
        int i10;
        int i11;
        int i12;
        int i13;
        Object obj2 = obj;
        zzgqy zzgqy2 = zzgqy;
        if (!this.zzh) {
            int length = this.zzc.length;
            Unsafe unsafe = zzb;
            int i14 = 1048575;
            int i15 = 1048575;
            int i16 = 0;
            int i17 = 0;
            while (i17 < length) {
                int zzu = zzu(i17);
                int[] iArr = this.zzc;
                int i18 = iArr[i17];
                int zzt = zzt(zzu);
                if (zzt <= 17) {
                    int i19 = iArr[i17 + 2];
                    int i20 = i19 & i14;
                    if (i20 != i15) {
                        if (i20 == i14) {
                            i13 = 0;
                        } else {
                            i13 = unsafe.getInt(obj2, (long) i20);
                        }
                        i16 = i13;
                        i15 = i20;
                    }
                    i11 = i15;
                    i10 = i16;
                    i12 = 1 << (i19 >>> 20);
                } else {
                    i11 = i15;
                    i10 = i16;
                    i12 = 0;
                }
                long j10 = (long) (zzu & i14);
                switch (zzt) {
                    case 0:
                        long j11 = j10;
                        if (!zzO(obj, i17, i11, i10, i12)) {
                            break;
                        } else {
                            zzgqy2.zzf(i18, zzguu.zzb(obj2, j11));
                            break;
                        }
                    case 1:
                        long j12 = j10;
                        if (!zzO(obj, i17, i11, i10, i12)) {
                            break;
                        } else {
                            zzgqy2.zzo(i18, zzguu.zzc(obj2, j12));
                            break;
                        }
                    case 2:
                        long j13 = j10;
                        if (!zzO(obj, i17, i11, i10, i12)) {
                            break;
                        } else {
                            zzgqy2.zzt(i18, unsafe.getLong(obj2, j13));
                            break;
                        }
                    case 3:
                        long j14 = j10;
                        if (!zzO(obj, i17, i11, i10, i12)) {
                            break;
                        } else {
                            zzgqy2.zzJ(i18, unsafe.getLong(obj2, j14));
                            break;
                        }
                    case 4:
                        long j15 = j10;
                        if (!zzO(obj, i17, i11, i10, i12)) {
                            break;
                        } else {
                            zzgqy2.zzr(i18, unsafe.getInt(obj2, j15));
                            break;
                        }
                    case 5:
                        long j16 = j10;
                        if (!zzO(obj, i17, i11, i10, i12)) {
                            break;
                        } else {
                            zzgqy2.zzm(i18, unsafe.getLong(obj2, j16));
                            break;
                        }
                    case 6:
                        long j17 = j10;
                        if (!zzO(obj, i17, i11, i10, i12)) {
                            break;
                        } else {
                            zzgqy2.zzk(i18, unsafe.getInt(obj2, j17));
                            break;
                        }
                    case 7:
                        long j18 = j10;
                        if (!zzO(obj, i17, i11, i10, i12)) {
                            break;
                        } else {
                            zzgqy2.zzb(i18, zzguu.zzz(obj2, j18));
                            break;
                        }
                    case 8:
                        long j19 = j10;
                        if (!zzO(obj, i17, i11, i10, i12)) {
                            break;
                        } else {
                            zzT(i18, unsafe.getObject(obj2, j19), zzgqy2);
                            break;
                        }
                    case 9:
                        long j20 = j10;
                        if (!zzO(obj, i17, i11, i10, i12)) {
                            break;
                        } else {
                            zzgqy2.zzv(i18, unsafe.getObject(obj2, j20), zzx(i17));
                            break;
                        }
                    case 10:
                        long j21 = j10;
                        if (!zzO(obj, i17, i11, i10, i12)) {
                            break;
                        } else {
                            zzgqy2.zzd(i18, (zzgqi) unsafe.getObject(obj2, j21));
                            break;
                        }
                    case 11:
                        long j22 = j10;
                        if (!zzO(obj, i17, i11, i10, i12)) {
                            break;
                        } else {
                            zzgqy2.zzH(i18, unsafe.getInt(obj2, j22));
                            break;
                        }
                    case 12:
                        long j23 = j10;
                        if (!zzO(obj, i17, i11, i10, i12)) {
                            break;
                        } else {
                            zzgqy2.zzi(i18, unsafe.getInt(obj2, j23));
                            break;
                        }
                    case 13:
                        long j24 = j10;
                        if (!zzO(obj, i17, i11, i10, i12)) {
                            break;
                        } else {
                            zzgqy2.zzw(i18, unsafe.getInt(obj2, j24));
                            break;
                        }
                    case 14:
                        long j25 = j10;
                        if (!zzO(obj, i17, i11, i10, i12)) {
                            break;
                        } else {
                            zzgqy2.zzy(i18, unsafe.getLong(obj2, j25));
                            break;
                        }
                    case 15:
                        long j26 = j10;
                        if (!zzO(obj, i17, i11, i10, i12)) {
                            break;
                        } else {
                            zzgqy2.zzA(i18, unsafe.getInt(obj2, j26));
                            break;
                        }
                    case 16:
                        long j27 = j10;
                        if (!zzO(obj, i17, i11, i10, i12)) {
                            break;
                        } else {
                            zzgqy2.zzC(i18, unsafe.getLong(obj2, j27));
                            break;
                        }
                    case 17:
                        long j28 = j10;
                        if (!zzO(obj, i17, i11, i10, i12)) {
                            break;
                        } else {
                            zzgqy2.zzq(i18, unsafe.getObject(obj2, j28), zzx(i17));
                            break;
                        }
                    case 18:
                        zzgtv.zzu(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, false);
                        break;
                    case 19:
                        zzgtv.zzy(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, false);
                        break;
                    case 20:
                        zzgtv.zzA(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, false);
                        break;
                    case 21:
                        zzgtv.zzG(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, false);
                        break;
                    case 22:
                        zzgtv.zzz(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, false);
                        break;
                    case 23:
                        zzgtv.zzx(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, false);
                        break;
                    case 24:
                        zzgtv.zzw(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, false);
                        break;
                    case 25:
                        zzgtv.zzt(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, false);
                        break;
                    case 26:
                        int i21 = this.zzc[i17];
                        List list = (List) unsafe.getObject(obj2, j10);
                        int i22 = zzgtv.zza;
                        if (list != null && !list.isEmpty()) {
                            zzgqy2.zzG(i21, list);
                            break;
                        }
                    case 27:
                        int i23 = this.zzc[i17];
                        List list2 = (List) unsafe.getObject(obj2, j10);
                        zzgtt zzx = zzx(i17);
                        int i24 = zzgtv.zza;
                        if (list2 != null && !list2.isEmpty()) {
                            for (int i25 = 0; i25 < list2.size(); i25++) {
                                zzgqy2.zzv(i23, list2.get(i25), zzx);
                            }
                            break;
                        }
                    case 28:
                        int i26 = this.zzc[i17];
                        List list3 = (List) unsafe.getObject(obj2, j10);
                        int i27 = zzgtv.zza;
                        if (list3 != null && !list3.isEmpty()) {
                            zzgqy2.zze(i26, list3);
                            break;
                        }
                    case 29:
                        zzgtv.zzF(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, false);
                        break;
                    case 30:
                        zzgtv.zzv(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, false);
                        break;
                    case 31:
                        zzgtv.zzB(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, false);
                        break;
                    case 32:
                        zzgtv.zzC(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, false);
                        break;
                    case 33:
                        zzgtv.zzD(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, false);
                        break;
                    case 34:
                        zzgtv.zzE(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, false);
                        break;
                    case 35:
                        zzgtv.zzu(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, true);
                        break;
                    case 36:
                        zzgtv.zzy(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, true);
                        break;
                    case 37:
                        zzgtv.zzA(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, true);
                        break;
                    case 38:
                        zzgtv.zzG(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, true);
                        break;
                    case 39:
                        zzgtv.zzz(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, true);
                        break;
                    case 40:
                        zzgtv.zzx(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, true);
                        break;
                    case 41:
                        zzgtv.zzw(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, true);
                        break;
                    case 42:
                        zzgtv.zzt(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, true);
                        break;
                    case 43:
                        zzgtv.zzF(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, true);
                        break;
                    case 44:
                        zzgtv.zzv(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, true);
                        break;
                    case 45:
                        zzgtv.zzB(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, true);
                        break;
                    case 46:
                        zzgtv.zzC(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, true);
                        break;
                    case 47:
                        zzgtv.zzD(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, true);
                        break;
                    case 48:
                        zzgtv.zzE(this.zzc[i17], (List) unsafe.getObject(obj2, j10), zzgqy2, true);
                        break;
                    case 49:
                        int i28 = this.zzc[i17];
                        List list4 = (List) unsafe.getObject(obj2, j10);
                        zzgtt zzx2 = zzx(i17);
                        int i29 = zzgtv.zza;
                        if (list4 != null && !list4.isEmpty()) {
                            for (int i30 = 0; i30 < list4.size(); i30++) {
                                zzgqy2.zzq(i28, list4.get(i30), zzx2);
                            }
                            break;
                        }
                    case 50:
                        if (unsafe.getObject(obj2, j10) == null) {
                            break;
                        } else {
                            zzgst zzgst = (zzgst) zzz(i17);
                            throw null;
                        }
                    case 51:
                        if (!zzR(obj2, i18, i17)) {
                            break;
                        } else {
                            zzgqy2.zzf(i18, zzn(obj2, j10));
                            break;
                        }
                    case 52:
                        if (!zzR(obj2, i18, i17)) {
                            break;
                        } else {
                            zzgqy2.zzo(i18, zzo(obj2, j10));
                            break;
                        }
                    case 53:
                        if (!zzR(obj2, i18, i17)) {
                            break;
                        } else {
                            zzgqy2.zzt(i18, zzv(obj2, j10));
                            break;
                        }
                    case 54:
                        if (!zzR(obj2, i18, i17)) {
                            break;
                        } else {
                            zzgqy2.zzJ(i18, zzv(obj2, j10));
                            break;
                        }
                    case 55:
                        if (!zzR(obj2, i18, i17)) {
                            break;
                        } else {
                            zzgqy2.zzr(i18, zzp(obj2, j10));
                            break;
                        }
                    case 56:
                        if (!zzR(obj2, i18, i17)) {
                            break;
                        } else {
                            zzgqy2.zzm(i18, zzv(obj2, j10));
                            break;
                        }
                    case 57:
                        if (!zzR(obj2, i18, i17)) {
                            break;
                        } else {
                            zzgqy2.zzk(i18, zzp(obj2, j10));
                            break;
                        }
                    case 58:
                        if (!zzR(obj2, i18, i17)) {
                            break;
                        } else {
                            zzgqy2.zzb(i18, zzS(obj2, j10));
                            break;
                        }
                    case 59:
                        if (!zzR(obj2, i18, i17)) {
                            break;
                        } else {
                            zzT(i18, unsafe.getObject(obj2, j10), zzgqy2);
                            break;
                        }
                    case 60:
                        if (!zzR(obj2, i18, i17)) {
                            break;
                        } else {
                            zzgqy2.zzv(i18, unsafe.getObject(obj2, j10), zzx(i17));
                            break;
                        }
                    case 61:
                        if (!zzR(obj2, i18, i17)) {
                            break;
                        } else {
                            zzgqy2.zzd(i18, (zzgqi) unsafe.getObject(obj2, j10));
                            break;
                        }
                    case 62:
                        if (!zzR(obj2, i18, i17)) {
                            break;
                        } else {
                            zzgqy2.zzH(i18, zzp(obj2, j10));
                            break;
                        }
                    case 63:
                        if (!zzR(obj2, i18, i17)) {
                            break;
                        } else {
                            zzgqy2.zzi(i18, zzp(obj2, j10));
                            break;
                        }
                    case 64:
                        if (!zzR(obj2, i18, i17)) {
                            break;
                        } else {
                            zzgqy2.zzw(i18, zzp(obj2, j10));
                            break;
                        }
                    case 65:
                        if (!zzR(obj2, i18, i17)) {
                            break;
                        } else {
                            zzgqy2.zzy(i18, zzv(obj2, j10));
                            break;
                        }
                    case 66:
                        if (!zzR(obj2, i18, i17)) {
                            break;
                        } else {
                            zzgqy2.zzA(i18, zzp(obj2, j10));
                            break;
                        }
                    case 67:
                        if (!zzR(obj2, i18, i17)) {
                            break;
                        } else {
                            zzgqy2.zzC(i18, zzv(obj2, j10));
                            break;
                        }
                    case 68:
                        if (!zzR(obj2, i18, i17)) {
                            break;
                        } else {
                            zzgqy2.zzq(i18, unsafe.getObject(obj2, j10), zzx(i17));
                            break;
                        }
                }
                i17 += 3;
                i15 = i11;
                i16 = i10;
                i14 = 1048575;
            }
            zzguk zzguk = this.zzn;
            zzguk.zzr(zzguk.zzd(obj2), zzgqy2);
            return;
        }
        this.zzo.zza(obj2);
        throw null;
    }
}
