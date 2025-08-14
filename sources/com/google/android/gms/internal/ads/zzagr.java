package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

final class zzagr {
    private static final byte[] zza = "OpusHead".getBytes(zzfqu.zzc);

    static {
        int i10 = zzfk.zza;
    }

    @Nullable
    public static zzbz zza(zzagh zzagh) {
        zzfo zzfo;
        zzagi zzb = zzagh.zzb(Atom.TYPE_hdlr);
        zzagi zzb2 = zzagh.zzb(Atom.TYPE_keys);
        zzagi zzb3 = zzagh.zzb(Atom.TYPE_ilst);
        if (zzb == null || zzb2 == null || zzb3 == null || zzh(zzb.zza) != 1835299937) {
            return null;
        }
        zzfb zzfb = zzb2.zza;
        zzfb.zzG(12);
        int zzf = zzfb.zzf();
        String[] strArr = new String[zzf];
        for (int i10 = 0; i10 < zzf; i10++) {
            int zzf2 = zzfb.zzf();
            zzfb.zzH(4);
            strArr[i10] = zzfb.zzy(zzf2 - 8, zzfqu.zzc);
        }
        zzfb zzfb2 = zzb3.zza;
        zzfb2.zzG(8);
        ArrayList arrayList = new ArrayList();
        while (zzfb2.zza() > 8) {
            int zzc = zzfb2.zzc();
            int zzf3 = zzfb2.zzf();
            int zzf4 = zzfb2.zzf() - 1;
            if (zzf4 < 0 || zzf4 >= zzf) {
                zzes.zzf("AtomParsers", "Skipped metadata with unknown key index: " + zzf4);
            } else {
                String str = strArr[zzf4];
                int i11 = zzc + zzf3;
                int i12 = zzagy.zzb;
                while (true) {
                    int zzc2 = zzfb2.zzc();
                    if (zzc2 >= i11) {
                        zzfo = null;
                        break;
                    }
                    int zzf5 = zzfb2.zzf();
                    if (zzfb2.zzf() == 1684108385) {
                        int zzf6 = zzfb2.zzf();
                        int zzf7 = zzfb2.zzf();
                        int i13 = zzf5 - 16;
                        byte[] bArr = new byte[i13];
                        zzfb2.zzC(bArr, 0, i13);
                        zzfo = new zzfo(str, bArr, zzf7, zzf6);
                        break;
                    }
                    zzfb2.zzG(zzc2 + zzf5);
                }
                if (zzfo != null) {
                    arrayList.add(zzfo);
                }
            }
            zzfb2.zzG(zzc + zzf3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new zzbz((List) arrayList);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00bb, code lost:
        if (r7 != 13) goto L_0x00de;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.zzbz zzb(com.google.android.gms.internal.ads.zzagi r14) {
        /*
            com.google.android.gms.internal.ads.zzfb r14 = r14.zza
            r0 = 8
            r14.zzG(r0)
            com.google.android.gms.internal.ads.zzbz r1 = new com.google.android.gms.internal.ads.zzbz
            r2 = 0
            com.google.android.gms.internal.ads.zzby[] r3 = new com.google.android.gms.internal.ads.zzby[r2]
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1.<init>(r4, r3)
        L_0x0014:
            int r3 = r14.zza()
            if (r3 < r0) goto L_0x00f6
            int r3 = r14.zzc()
            int r6 = r14.zzf()
            int r7 = r14.zzf()
            r8 = 1835365473(0x6d657461, float:4.4382975E27)
            r9 = 0
            if (r7 != r8) goto L_0x0082
            r14.zzG(r3)
            int r7 = r3 + r6
            r14.zzH(r0)
            zze(r14)
        L_0x0037:
            int r8 = r14.zzc()
            if (r8 >= r7) goto L_0x007c
            int r8 = r14.zzc()
            int r10 = r14.zzf()
            int r11 = r14.zzf()
            r12 = 1768715124(0x696c7374, float:1.7865732E25)
            if (r11 != r12) goto L_0x0077
            r14.zzG(r8)
            int r8 = r8 + r10
            r14.zzH(r0)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L_0x005a:
            int r10 = r14.zzc()
            if (r10 >= r8) goto L_0x006a
            com.google.android.gms.internal.ads.zzby r10 = com.google.android.gms.internal.ads.zzagy.zza(r14)
            if (r10 == 0) goto L_0x005a
            r7.add(r10)
            goto L_0x005a
        L_0x006a:
            boolean r8 = r7.isEmpty()
            if (r8 == 0) goto L_0x0071
            goto L_0x007c
        L_0x0071:
            com.google.android.gms.internal.ads.zzbz r9 = new com.google.android.gms.internal.ads.zzbz
            r9.<init>((java.util.List) r7)
            goto L_0x007c
        L_0x0077:
            int r8 = r8 + r10
            r14.zzG(r8)
            goto L_0x0037
        L_0x007c:
            com.google.android.gms.internal.ads.zzbz r1 = r1.zzd(r9)
            goto L_0x00f0
        L_0x0082:
            r8 = 1936553057(0x736d7461, float:1.8813092E31)
            if (r7 != r8) goto L_0x00e3
            r14.zzG(r3)
            int r7 = r3 + r6
            r8 = 12
            r14.zzH(r8)
        L_0x0091:
            int r10 = r14.zzc()
            if (r10 >= r7) goto L_0x00de
            int r10 = r14.zzc()
            int r11 = r14.zzf()
            int r12 = r14.zzf()
            r13 = 1935766900(0x73617574, float:1.7862687E31)
            if (r12 != r13) goto L_0x00d9
            r7 = 14
            if (r11 >= r7) goto L_0x00ad
            goto L_0x00de
        L_0x00ad:
            r7 = 5
            r14.zzH(r7)
            int r7 = r14.zzl()
            r10 = 1123024896(0x42f00000, float:120.0)
            if (r7 == r8) goto L_0x00be
            r8 = 13
            if (r7 == r8) goto L_0x00c2
            goto L_0x00de
        L_0x00be:
            if (r7 != r8) goto L_0x00c2
            r10 = 1131413504(0x43700000, float:240.0)
        L_0x00c2:
            r7 = 1
            r14.zzH(r7)
            int r8 = r14.zzl()
            com.google.android.gms.internal.ads.zzbz r9 = new com.google.android.gms.internal.ads.zzbz
            com.google.android.gms.internal.ads.zzby[] r7 = new com.google.android.gms.internal.ads.zzby[r7]
            com.google.android.gms.internal.ads.zzafi r11 = new com.google.android.gms.internal.ads.zzafi
            r11.<init>((float) r10, (int) r8)
            r7[r2] = r11
            r9.<init>(r4, r7)
            goto L_0x00de
        L_0x00d9:
            int r10 = r10 + r11
            r14.zzG(r10)
            goto L_0x0091
        L_0x00de:
            com.google.android.gms.internal.ads.zzbz r1 = r1.zzd(r9)
            goto L_0x00f0
        L_0x00e3:
            r8 = -1451722374(0xffffffffa978797a, float:-5.5172426E-14)
            if (r7 != r8) goto L_0x00f0
            com.google.android.gms.internal.ads.zzbz r7 = zzl(r14)
            com.google.android.gms.internal.ads.zzbz r1 = r1.zzd(r7)
        L_0x00f0:
            int r3 = r3 + r6
            r14.zzG(r3)
            goto L_0x0014
        L_0x00f6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzagr.zzb(com.google.android.gms.internal.ads.zzagi):com.google.android.gms.internal.ads.zzbz");
    }

    public static zzfu zzc(zzfb zzfb) {
        long j10;
        long j11;
        zzfb.zzG(8);
        if (zzagj.zze(zzfb.zzf()) == 0) {
            j11 = zzfb.zzt();
            j10 = zzfb.zzt();
        } else {
            j11 = zzfb.zzs();
            j10 = zzfb.zzs();
        }
        return new zzfu(j11, j10, zzfb.zzt());
    }

    /* JADX WARNING: Removed duplicated region for block: B:364:0x07f8  */
    /* JADX WARNING: Removed duplicated region for block: B:379:0x08a2  */
    /* JADX WARNING: Removed duplicated region for block: B:440:0x0a4d  */
    /* JADX WARNING: Removed duplicated region for block: B:480:0x0b2f A[LOOP:11: B:480:0x0b2f->B:484:0x0b39, LOOP_START, PHI: r21 
      PHI: (r21v8 int) = (r21v7 int), (r21v9 int) binds: [B:479:0x0b2d, B:484:0x0b39] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:487:0x0b42  */
    /* JADX WARNING: Removed duplicated region for block: B:498:0x0b95  */
    /* JADX WARNING: Removed duplicated region for block: B:502:0x0be2  */
    /* JADX WARNING: Removed duplicated region for block: B:503:0x0be5  */
    /* JADX WARNING: Removed duplicated region for block: B:508:0x0c08  */
    /* JADX WARNING: Removed duplicated region for block: B:509:0x0c20  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:602:0x0e98  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x013a  */
    /* JADX WARNING: Removed duplicated region for block: B:610:0x0ea5 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:636:0x0b24 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0172  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List zzd(com.google.android.gms.internal.ads.zzagh r60, com.google.android.gms.internal.ads.zzabq r61, long r62, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzad r64, boolean r65, boolean r66, com.google.android.gms.internal.ads.zzfqw r67) throws com.google.android.gms.internal.ads.zzcd {
        /*
            r0 = r60
            r1 = r61
            r12 = r64
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            r15 = 0
        L_0x000c:
            java.util.List r2 = r0.zzc
            int r2 = r2.size()
            if (r15 >= r2) goto L_0x0ead
            java.util.List r2 = r0.zzc
            java.lang.Object r2 = r2.get(r15)
            r11 = r2
            com.google.android.gms.internal.ads.zzagh r11 = (com.google.android.gms.internal.ads.zzagh) r11
            int r2 = r11.zzd
            r3 = 1953653099(0x7472616b, float:7.681346E31)
            if (r2 == r3) goto L_0x0029
            r1 = r13
            r31 = r15
            goto L_0x0e9a
        L_0x0029:
            r2 = 1836476516(0x6d766864, float:4.7662196E27)
            com.google.android.gms.internal.ads.zzagi r2 = r0.zzb(r2)
            r2.getClass()
            r10 = 1835297121(0x6d646961, float:4.4181236E27)
            com.google.android.gms.internal.ads.zzagh r3 = r11.zza(r10)
            r3.getClass()
            r4 = 1751411826(0x68646c72, float:4.3148E24)
            com.google.android.gms.internal.ads.zzagi r4 = r3.zzb(r4)
            r4.getClass()
            com.google.android.gms.internal.ads.zzfb r4 = r4.zza
            int r4 = zzh(r4)
            int r9 = zzf(r4)
            java.lang.String r6 = "AtomParsers"
            r31 = r15
            r14 = 0
            r8 = -1
            if (r9 != r8) goto L_0x0064
            r1 = r67
            r2 = r6
            r3 = r11
            r34 = r13
            r0 = -1
        L_0x0061:
            r5 = 0
            goto L_0x0899
        L_0x0064:
            r4 = 1953196132(0x746b6864, float:7.46037E31)
            com.google.android.gms.internal.ads.zzagi r4 = r11.zzb(r4)
            r4.getClass()
            com.google.android.gms.internal.ads.zzfb r4 = r4.zza
            r5 = 8
            r4.zzG(r5)
            int r21 = r4.zzf()
            int r21 = com.google.android.gms.internal.ads.zzagj.zze(r21)
            if (r21 != 0) goto L_0x0080
            goto L_0x0082
        L_0x0080:
            r5 = 16
        L_0x0082:
            r4.zzH(r5)
            int r5 = r4.zzf()
            r10 = 4
            r4.zzH(r10)
            int r25 = r4.zzc()
            r10 = 0
        L_0x0092:
            if (r21 != 0) goto L_0x0096
            r7 = 4
            goto L_0x0098
        L_0x0096:
            r7 = 8
        L_0x0098:
            r28 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r10 >= r7) goto L_0x00c0
            byte[] r7 = r4.zzI()
            int r30 = r25 + r10
            byte r7 = r7[r30]
            if (r7 == r8) goto L_0x00bd
            if (r21 != 0) goto L_0x00b0
            long r32 = r4.zzt()
            goto L_0x00b4
        L_0x00b0:
            long r32 = r4.zzu()
        L_0x00b4:
            int r7 = (r32 > r14 ? 1 : (r32 == r14 ? 0 : -1))
            if (r7 != 0) goto L_0x00b9
            goto L_0x00c3
        L_0x00b9:
            r10 = r9
            r8 = r32
            goto L_0x00c6
        L_0x00bd:
            int r10 = r10 + 1
            goto L_0x0092
        L_0x00c0:
            r4.zzH(r7)
        L_0x00c3:
            r10 = r9
            r8 = r28
        L_0x00c6:
            r7 = 16
            r4.zzH(r7)
            int r23 = r4.zzf()
            int r7 = r4.zzf()
            r14 = 4
            r4.zzH(r14)
            int r14 = r4.zzf()
            int r4 = r4.zzf()
            r15 = 65536(0x10000, float:9.18355E-41)
            r0 = -65536(0xffffffffffff0000, float:NaN)
            if (r23 != 0) goto L_0x00f7
            if (r7 != r15) goto L_0x00f5
            if (r14 != r0) goto L_0x00f3
            if (r4 != 0) goto L_0x00ee
            r0 = 90
            goto L_0x011b
        L_0x00ee:
            r7 = 65536(0x10000, float:9.18355E-41)
            r14 = -65536(0xffffffffffff0000, float:NaN)
            goto L_0x00f5
        L_0x00f3:
            r7 = 65536(0x10000, float:9.18355E-41)
        L_0x00f5:
            r23 = 0
        L_0x00f7:
            if (r23 != 0) goto L_0x010b
            if (r7 != r0) goto L_0x0107
            if (r14 != r15) goto L_0x0102
            if (r4 != 0) goto L_0x0103
            r0 = 270(0x10e, float:3.78E-43)
            goto L_0x011b
        L_0x0102:
            r15 = r14
        L_0x0103:
            r7 = 0
            r14 = -65536(0xffffffffffff0000, float:NaN)
            goto L_0x010f
        L_0x0107:
            r15 = r14
            r14 = r7
            r7 = 0
            goto L_0x010f
        L_0x010b:
            r15 = r14
            r14 = r7
            r7 = r23
        L_0x010f:
            if (r7 != r0) goto L_0x011a
            if (r14 != 0) goto L_0x011a
            if (r15 != 0) goto L_0x011a
            if (r4 != r0) goto L_0x011a
            r0 = 180(0xb4, float:2.52E-43)
            goto L_0x011b
        L_0x011a:
            r0 = 0
        L_0x011b:
            com.google.android.gms.internal.ads.zzagq r14 = new com.google.android.gms.internal.ads.zzagq
            r14.<init>(r5, r8, r0)
            int r0 = (r62 > r28 ? 1 : (r62 == r28 ? 0 : -1))
            if (r0 != 0) goto L_0x012b
            long r4 = r14.zzb
            r34 = r4
            goto L_0x012d
        L_0x012b:
            r34 = r62
        L_0x012d:
            com.google.android.gms.internal.ads.zzfb r0 = r2.zza
            com.google.android.gms.internal.ads.zzfu r0 = zzc(r0)
            long r8 = r0.zzc
            int r0 = (r34 > r28 ? 1 : (r34 == r28 ? 0 : -1))
            if (r0 != 0) goto L_0x013a
            goto L_0x0145
        L_0x013a:
            r36 = 1000000(0xf4240, double:4.940656E-318)
            r38 = r8
            long r4 = com.google.android.gms.internal.ads.zzfk.zzq(r34, r36, r38)
            r28 = r4
        L_0x0145:
            r0 = 1835626086(0x6d696e66, float:4.515217E27)
            com.google.android.gms.internal.ads.zzagh r2 = r3.zza(r0)
            r2.getClass()
            r15 = 1937007212(0x7374626c, float:1.9362132E31)
            com.google.android.gms.internal.ads.zzagh r2 = r2.zza(r15)
            r2.getClass()
            r4 = 1835296868(0x6d646864, float:4.418049E27)
            com.google.android.gms.internal.ads.zzagi r3 = r3.zzb(r4)
            r3.getClass()
            com.google.android.gms.internal.ads.zzfb r3 = r3.zza
            android.util.Pair r7 = zzj(r3)
            r3 = 1937011556(0x73747364, float:1.9367383E31)
            com.google.android.gms.internal.ads.zzagi r2 = r2.zzb(r3)
            if (r2 == 0) goto L_0x0ea5
            com.google.android.gms.internal.ads.zzfb r5 = r2.zza
            int r4 = r14.zza
            int r3 = r14.zzc
            java.lang.Object r2 = r7.second
            java.lang.String r2 = (java.lang.String) r2
            r0 = 12
            r5.zzG(r0)
            int r0 = r5.zzf()
            com.google.android.gms.internal.ads.zzagn r15 = new com.google.android.gms.internal.ads.zzagn
            r15.<init>(r0)
            r34 = r13
            r13 = 0
        L_0x0191:
            if (r13 >= r0) goto L_0x0839
            r23 = r0
            int r0 = r5.zzc()
            int r1 = r5.zzf()
            if (r1 <= 0) goto L_0x01a5
            r25 = r3
            r26 = r6
            r3 = 1
            goto L_0x01aa
        L_0x01a5:
            r25 = r3
            r26 = r6
            r3 = 0
        L_0x01aa:
            java.lang.String r6 = "childAtomSize must be positive"
            com.google.android.gms.internal.ads.zzabf.zzb(r3, r6)
            int r3 = r5.zzf()
            r6 = 1635148593(0x61766331, float:2.840654E20)
            r30 = r7
            r7 = 1701733238(0x656e6376, float:7.035987E22)
            if (r3 == r6) goto L_0x03a4
            r6 = 1635148595(0x61766333, float:2.8406544E20)
            if (r3 == r6) goto L_0x03a4
            if (r3 == r7) goto L_0x03a4
            r6 = 1831958048(0x6d317620, float:3.4326032E27)
            if (r3 == r6) goto L_0x03a4
            r6 = 1836070006(0x6d703476, float:4.646239E27)
            if (r3 == r6) goto L_0x03a4
            r6 = 1752589105(0x68766331, float:4.6541277E24)
            if (r3 == r6) goto L_0x03a4
            r6 = 1751479857(0x68657631, float:4.3344087E24)
            if (r3 == r6) goto L_0x03a4
            r6 = 1932670515(0x73323633, float:1.4119387E31)
            if (r3 == r6) goto L_0x03a4
            r6 = 1211250227(0x48323633, float:182488.8)
            if (r3 == r6) goto L_0x03a4
            r6 = 1987063864(0x76703038, float:1.21789965E33)
            if (r3 == r6) goto L_0x03a4
            r6 = 1987063865(0x76703039, float:1.2178997E33)
            if (r3 == r6) goto L_0x03a4
            r6 = 1635135537(0x61763031, float:2.8383572E20)
            if (r3 == r6) goto L_0x03a4
            r6 = 1685479798(0x64766176, float:1.8179687E22)
            if (r3 == r6) goto L_0x03a4
            r6 = 1685479729(0x64766131, float:1.817961E22)
            if (r3 == r6) goto L_0x03a4
            r6 = 1685481573(0x64766865, float:1.8181686E22)
            if (r3 == r6) goto L_0x03a4
            r6 = 1685481521(0x64766831, float:1.8181627E22)
            if (r3 != r6) goto L_0x0207
            goto L_0x03a4
        L_0x0207:
            r6 = 1836069985(0x6d703461, float:4.6462328E27)
            if (r3 == r6) goto L_0x0368
            r6 = 1701733217(0x656e6361, float:7.0359778E22)
            if (r3 == r6) goto L_0x0368
            r6 = 1633889587(0x61632d33, float:2.6191674E20)
            if (r3 == r6) goto L_0x0368
            r6 = 1700998451(0x65632d33, float:6.7050686E22)
            if (r3 == r6) goto L_0x0368
            r6 = 1633889588(0x61632d34, float:2.6191676E20)
            if (r3 == r6) goto L_0x0368
            r6 = 1835823201(0x6d6c7061, float:4.573395E27)
            if (r3 == r6) goto L_0x0368
            r6 = 1685353315(0x64747363, float:1.803728E22)
            if (r3 == r6) goto L_0x0368
            r6 = 1685353317(0x64747365, float:1.8037282E22)
            if (r3 == r6) goto L_0x0368
            r6 = 1685353320(0x64747368, float:1.8037286E22)
            if (r3 == r6) goto L_0x0368
            r6 = 1685353324(0x6474736c, float:1.803729E22)
            if (r3 == r6) goto L_0x0368
            r6 = 1685353336(0x64747378, float:1.8037304E22)
            if (r3 == r6) goto L_0x0368
            r6 = 1935764850(0x73616d72, float:1.7860208E31)
            if (r3 == r6) goto L_0x0368
            r6 = 1935767394(0x73617762, float:1.7863284E31)
            if (r3 == r6) goto L_0x0368
            r6 = 1819304813(0x6c70636d, float:1.1624469E27)
            if (r3 == r6) goto L_0x0368
            r6 = 1936684916(0x736f7774, float:1.89725E31)
            if (r3 == r6) goto L_0x0368
            r6 = 1953984371(0x74776f73, float:7.841539E31)
            if (r3 == r6) goto L_0x0368
            r6 = 778924082(0x2e6d7032, float:5.398721E-11)
            if (r3 == r6) goto L_0x0368
            r6 = 778924083(0x2e6d7033, float:5.3987214E-11)
            if (r3 == r6) goto L_0x0368
            r6 = 1835557169(0x6d686131, float:4.4948762E27)
            if (r3 == r6) goto L_0x0368
            r6 = 1835560241(0x6d686d31, float:4.495783E27)
            if (r3 == r6) goto L_0x0368
            r6 = 1634492771(0x616c6163, float:2.7252807E20)
            if (r3 == r6) goto L_0x0368
            r6 = 1634492791(0x616c6177, float:2.7252842E20)
            if (r3 == r6) goto L_0x0368
            r6 = 1970037111(0x756c6177, float:2.9964816E32)
            if (r3 == r6) goto L_0x0368
            r6 = 1332770163(0x4f707573, float:4.03422899E9)
            if (r3 == r6) goto L_0x0368
            r6 = 1716281667(0x664c6143, float:2.4128923E23)
            if (r3 != r6) goto L_0x028a
            r38 = r2
            r36 = r8
            goto L_0x036c
        L_0x028a:
            r6 = 1414810956(0x54544d4c, float:3.64731957E12)
            if (r3 == r6) goto L_0x02e1
            r6 = 1954034535(0x74783367, float:7.865797E31)
            if (r3 == r6) goto L_0x02e1
            r6 = 2004251764(0x77767474, float:4.998699E33)
            if (r3 == r6) goto L_0x02e1
            r6 = 1937010800(0x73747070, float:1.9366469E31)
            if (r3 == r6) goto L_0x02e1
            r6 = 1664495672(0x63363038, float:3.360782E21)
            if (r3 != r6) goto L_0x02a4
            goto L_0x02e1
        L_0x02a4:
            r6 = 1835365492(0x6d657474, float:4.4383032E27)
            if (r3 != r6) goto L_0x02b0
            r3 = 1835365492(0x6d657474, float:4.4383032E27)
            zzp(r5, r3, r0, r4, r15)
            goto L_0x02c8
        L_0x02b0:
            r6 = 1667329389(0x63616d6d, float:4.1584024E21)
            if (r3 != r6) goto L_0x02c8
            com.google.android.gms.internal.ads.zzak r3 = new com.google.android.gms.internal.ads.zzak
            r3.<init>()
            r3.zzG(r4)
            java.lang.String r6 = "application/x-camera-motion"
            r3.zzS(r6)
            com.google.android.gms.internal.ads.zzam r3 = r3.zzY()
            r15.zzb = r3
        L_0x02c8:
            r36 = r1
            r38 = r2
            r3 = r4
            r21 = r8
            r18 = r10
            r45 = r11
            r20 = r13
            r16 = r14
            r4 = r25
            r2 = r26
            r42 = r30
            r30 = r0
            goto L_0x0365
        L_0x02e1:
            int r6 = r0 + 16
            r5.zzG(r6)
            r6 = 1414810956(0x54544d4c, float:3.64731957E12)
            r35 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r3 != r6) goto L_0x02fa
            java.lang.String r3 = "application/ttml+xml"
        L_0x02f2:
            r6 = 0
            r57 = r8
            r7 = r35
            r36 = r57
            goto L_0x0334
        L_0x02fa:
            r6 = 1954034535(0x74783367, float:7.865797E31)
            if (r3 != r6) goto L_0x0319
            int r3 = r1 + -16
            byte[] r6 = new byte[r3]
            r7 = 0
            r5.zzC(r6, r7, r3)
            com.google.android.gms.internal.ads.zzfud r3 = com.google.android.gms.internal.ads.zzfud.zzm(r6)
            java.lang.String r6 = "application/x-quicktime-tx3g"
            r57 = r6
            r6 = r3
            r3 = r57
            r58 = r8
            r7 = r35
            r36 = r58
            goto L_0x0334
        L_0x0319:
            r6 = 2004251764(0x77767474, float:4.998699E33)
            if (r3 != r6) goto L_0x0321
            java.lang.String r3 = "application/x-mp4-vtt"
            goto L_0x02f2
        L_0x0321:
            r6 = 1937010800(0x73747070, float:1.9366469E31)
            if (r3 != r6) goto L_0x032e
            java.lang.String r3 = "application/ttml+xml"
            r36 = r8
            r6 = 0
            r7 = 0
            goto L_0x0334
        L_0x032e:
            r7 = 1
            r15.zzd = r7
            java.lang.String r3 = "application/x-mp4-cea-608"
            goto L_0x02f2
        L_0x0334:
            com.google.android.gms.internal.ads.zzak r9 = new com.google.android.gms.internal.ads.zzak
            r9.<init>()
            r9.zzG(r4)
            r9.zzS(r3)
            r9.zzK(r2)
            r9.zzW(r7)
            r9.zzI(r6)
            com.google.android.gms.internal.ads.zzam r3 = r9.zzY()
            r15.zzb = r3
            r38 = r2
            r3 = r4
            r18 = r10
            r45 = r11
            r20 = r13
            r16 = r14
            r4 = r25
            r2 = r26
            r42 = r30
            r21 = r36
            r30 = r0
            r36 = r1
        L_0x0365:
            r14 = r5
            r5 = r15
            goto L_0x03a1
        L_0x0368:
            r36 = r8
            r38 = r2
        L_0x036c:
            r2 = r5
            r9 = r25
            r7 = r4
            r8 = 2
            r4 = r0
            r16 = r14
            r6 = 0
            r14 = r5
            r5 = r1
            r41 = r26
            r6 = r7
            r43 = r7
            r42 = r30
            r12 = 16
            r7 = r38
            r21 = r36
            r8 = r66
            r18 = r10
            r10 = r9
            r9 = r64
            r44 = r10
            r10 = r15
            r45 = r11
            r11 = r13
            zzo(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r30 = r0
            r36 = r1
            r20 = r13
            r5 = r15
            r2 = r41
            r3 = r43
            r4 = r44
        L_0x03a1:
            r0 = -1
            goto L_0x0816
        L_0x03a4:
            r38 = r2
            r43 = r4
            r21 = r8
            r18 = r10
            r45 = r11
            r16 = r14
            r44 = r25
            r41 = r26
            r42 = r30
            r12 = 16
            r14 = r5
            int r2 = r0 + 16
            r14.zzG(r2)
            r14.zzH(r12)
            int r2 = r14.zzp()
            int r4 = r14.zzp()
            r5 = 50
            r14.zzH(r5)
            int r5 = r14.zzc()
            if (r3 != r7) goto L_0x040a
            android.util.Pair r3 = zzk(r14, r0, r1)
            if (r3 == 0) goto L_0x03fe
            java.lang.Object r6 = r3.first
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r8 = r64
            r9 = 16
            if (r8 != 0) goto L_0x03ea
            r7 = 0
            goto L_0x03f4
        L_0x03ea:
            java.lang.Object r7 = r3.second
            com.google.android.gms.internal.ads.zzahh r7 = (com.google.android.gms.internal.ads.zzahh) r7
            java.lang.String r7 = r7.zzb
            com.google.android.gms.internal.ads.zzad r7 = r8.zzb(r7)
        L_0x03f4:
            com.google.android.gms.internal.ads.zzahh[] r10 = r15.zza
            java.lang.Object r3 = r3.second
            com.google.android.gms.internal.ads.zzahh r3 = (com.google.android.gms.internal.ads.zzahh) r3
            r10[r13] = r3
            r3 = r6
            goto L_0x0406
        L_0x03fe:
            r8 = r64
            r9 = 16
            r7 = r8
            r3 = 1701733238(0x656e6376, float:7.035987E22)
        L_0x0406:
            r14.zzG(r5)
            goto L_0x040f
        L_0x040a:
            r8 = r64
            r9 = 16
            r7 = r8
        L_0x040f:
            r6 = 1831958048(0x6d317620, float:3.4326032E27)
            if (r3 != r6) goto L_0x041c
            java.lang.String r6 = "video/mpeg"
            r57 = r6
            r6 = r3
            r3 = r57
            goto L_0x0426
        L_0x041c:
            r6 = 1211250227(0x48323633, float:182488.8)
            if (r3 != r6) goto L_0x0424
            java.lang.String r3 = "video/3gpp"
            goto L_0x0426
        L_0x0424:
            r6 = r3
            r3 = 0
        L_0x0426:
            r10 = 1065353216(0x3f800000, float:1.0)
            r11 = r5
            r24 = r7
            r20 = r13
            r7 = -1
            r8 = 0
            r9 = 0
            r12 = 1065353216(0x3f800000, float:1.0)
            r13 = -1
            r17 = 0
            r19 = 0
            r25 = 0
            r26 = -1
            r46 = -1
            r5 = r3
            r3 = 0
        L_0x043f:
            int r10 = r11 - r0
            if (r10 >= r1) goto L_0x077e
            r14.zzG(r11)
            int r10 = r14.zzc()
            int r30 = r14.zzf()
            if (r30 != 0) goto L_0x0466
            int r30 = r14.zzc()
            r35 = r8
            int r8 = r30 - r0
            if (r8 != r1) goto L_0x0464
            r30 = r0
            r36 = r1
            r51 = r2
            r50 = r4
            goto L_0x0788
        L_0x0464:
            r8 = 0
            goto L_0x046a
        L_0x0466:
            r35 = r8
            r8 = r30
        L_0x046a:
            if (r8 <= 0) goto L_0x0472
            r30 = r0
            r36 = r1
            r0 = 1
            goto L_0x0477
        L_0x0472:
            r30 = r0
            r36 = r1
            r0 = 0
        L_0x0477:
            java.lang.String r1 = "childAtomSize must be positive"
            com.google.android.gms.internal.ads.zzabf.zzb(r0, r1)
            int r0 = r14.zzf()
            r1 = 1635148611(0x61766343, float:2.8406573E20)
            r37 = r12
            if (r0 != r1) goto L_0x04c5
            if (r5 != 0) goto L_0x048b
            r0 = 1
            goto L_0x048c
        L_0x048b:
            r0 = 0
        L_0x048c:
            r1 = 0
            com.google.android.gms.internal.ads.zzabf.zzb(r0, r1)
            int r10 = r10 + 8
            r14.zzG(r10)
            com.google.android.gms.internal.ads.zzaag r0 = com.google.android.gms.internal.ads.zzaag.zza(r14)
            java.util.List r5 = r0.zza
            int r7 = r0.zzb
            r15.zzc = r7
            if (r3 != 0) goto L_0x04a4
            float r12 = r0.zzh
            goto L_0x04a6
        L_0x04a4:
            r12 = r37
        L_0x04a6:
            java.lang.String r7 = r0.zzi
            int r9 = r0.zze
            int r10 = r0.zzf
            int r0 = r0.zzg
            java.lang.String r13 = "video/avc"
        L_0x04b0:
            r51 = r2
            r50 = r4
            r25 = r5
            r48 = r6
            r46 = r10
            r5 = r13
            r49 = r15
            r2 = r41
            r13 = r9
            r9 = r7
            r7 = r0
        L_0x04c2:
            r0 = -1
            goto L_0x076b
        L_0x04c5:
            r1 = 0
            r12 = 1752589123(0x68766343, float:4.6541328E24)
            if (r0 != r12) goto L_0x04f4
            if (r5 != 0) goto L_0x04cf
            r0 = 1
            goto L_0x04d0
        L_0x04cf:
            r0 = 0
        L_0x04d0:
            com.google.android.gms.internal.ads.zzabf.zzb(r0, r1)
            int r10 = r10 + 8
            r14.zzG(r10)
            com.google.android.gms.internal.ads.zzabr r0 = com.google.android.gms.internal.ads.zzabr.zza(r14)
            java.util.List r5 = r0.zza
            int r7 = r0.zzb
            r15.zzc = r7
            if (r3 != 0) goto L_0x04e7
            float r12 = r0.zzf
            goto L_0x04e9
        L_0x04e7:
            r12 = r37
        L_0x04e9:
            java.lang.String r7 = r0.zzg
            int r9 = r0.zzc
            int r10 = r0.zzd
            int r0 = r0.zze
            java.lang.String r13 = "video/hevc"
            goto L_0x04b0
        L_0x04f4:
            r12 = 1685480259(0x64766343, float:1.8180206E22)
            if (r0 == r12) goto L_0x0745
            r12 = 1685485123(0x64767643, float:1.8185683E22)
            if (r0 != r12) goto L_0x0500
            goto L_0x0745
        L_0x0500:
            r12 = 1987076931(0x76706343, float:1.21891066E33)
            if (r0 != r12) goto L_0x054f
            if (r5 != 0) goto L_0x0509
            r0 = 1
            goto L_0x050a
        L_0x0509:
            r0 = 0
        L_0x050a:
            com.google.android.gms.internal.ads.zzabf.zzb(r0, r1)
            int r10 = r10 + 12
            r14.zzG(r10)
            r12 = 2
            r14.zzH(r12)
            int r0 = r14.zzl()
            r5 = 1
            r0 = r0 & r5
            int r7 = r14.zzl()
            int r10 = r14.zzl()
            int r7 = com.google.android.gms.internal.ads.zzs.zza(r7)
            if (r5 == r0) goto L_0x052c
            r0 = 2
            goto L_0x052d
        L_0x052c:
            r0 = 1
        L_0x052d:
            int r10 = com.google.android.gms.internal.ads.zzs.zzb(r10)
            r13 = 1987063864(0x76703038, float:1.21789965E33)
            if (r6 != r13) goto L_0x0539
            java.lang.String r13 = "video/x-vnd.on2.vp8"
            goto L_0x053b
        L_0x0539:
            java.lang.String r13 = "video/x-vnd.on2.vp9"
        L_0x053b:
            r46 = r0
            r51 = r2
            r50 = r4
            r48 = r6
            r5 = r13
            r49 = r15
            r12 = r37
            r2 = r41
            r0 = -1
            r13 = r7
            r7 = r10
            goto L_0x076b
        L_0x054f:
            r12 = 1635135811(0x61763143, float:2.8384055E20)
            if (r0 != r12) goto L_0x0560
            if (r5 != 0) goto L_0x0558
            r0 = 1
            goto L_0x0559
        L_0x0558:
            r0 = 0
        L_0x0559:
            com.google.android.gms.internal.ads.zzabf.zzb(r0, r1)
            java.lang.String r0 = "video/av01"
            r5 = r0
            goto L_0x0582
        L_0x0560:
            r12 = 1668050025(0x636c6c69, float:4.3612434E21)
            if (r0 != r12) goto L_0x0590
            if (r17 != 0) goto L_0x056b
            java.nio.ByteBuffer r17 = zzn()
        L_0x056b:
            r0 = r17
            r10 = 21
            r0.position(r10)
            short r10 = r14.zzz()
            r0.putShort(r10)
            short r10 = r14.zzz()
            r0.putShort(r10)
            r17 = r0
        L_0x0582:
            r51 = r2
            r50 = r4
            r48 = r6
            r49 = r15
            r12 = r37
            r2 = r41
            goto L_0x04c2
        L_0x0590:
            r12 = 1835295606(0x6d646376, float:4.4176764E27)
            if (r0 != r12) goto L_0x060b
            if (r17 != 0) goto L_0x059b
            java.nio.ByteBuffer r17 = zzn()
        L_0x059b:
            r0 = r17
            short r10 = r14.zzz()
            short r12 = r14.zzz()
            short r1 = r14.zzz()
            r47 = r3
            short r3 = r14.zzz()
            r48 = r6
            short r6 = r14.zzz()
            r49 = r15
            short r15 = r14.zzz()
            r50 = r4
            short r4 = r14.zzz()
            r51 = r2
            short r2 = r14.zzz()
            long r52 = r14.zzt()
            long r54 = r14.zzt()
            r56 = r9
            r9 = 1
            r0.position(r9)
            r0.putShort(r6)
            r0.putShort(r15)
            r0.putShort(r10)
            r0.putShort(r12)
            r0.putShort(r1)
            r0.putShort(r3)
            r0.putShort(r4)
            r0.putShort(r2)
            r1 = 10000(0x2710, double:4.9407E-320)
            long r1 = r52 / r1
            int r2 = (int) r1
            short r1 = (short) r2
            r0.putShort(r1)
            r1 = 10000(0x2710, double:4.9407E-320)
            long r1 = r54 / r1
            int r2 = (int) r1
            short r1 = (short) r2
            r0.putShort(r1)
            r17 = r0
        L_0x0601:
            r12 = r37
            r2 = r41
            r3 = r47
            r9 = r56
            goto L_0x04c2
        L_0x060b:
            r51 = r2
            r47 = r3
            r50 = r4
            r48 = r6
            r56 = r9
            r49 = r15
            r1 = 1681012275(0x64323633, float:1.3149704E22)
            if (r0 != r1) goto L_0x0629
            if (r5 != 0) goto L_0x0620
            r0 = 1
            goto L_0x0621
        L_0x0620:
            r0 = 0
        L_0x0621:
            r1 = 0
            com.google.android.gms.internal.ads.zzabf.zzb(r0, r1)
            java.lang.String r0 = "video/3gpp"
            r5 = r0
            goto L_0x0601
        L_0x0629:
            r1 = 0
            r2 = 1702061171(0x65736473, float:7.183675E22)
            if (r0 != r2) goto L_0x0653
            if (r5 != 0) goto L_0x0633
            r0 = 1
            goto L_0x0634
        L_0x0633:
            r0 = 0
        L_0x0634:
            com.google.android.gms.internal.ads.zzabf.zzb(r0, r1)
            com.google.android.gms.internal.ads.zzagl r0 = zzm(r14, r10)
            java.lang.String r1 = r0.zza
            byte[] r2 = r0.zzb
            if (r2 == 0) goto L_0x064f
            com.google.android.gms.internal.ads.zzfud r2 = com.google.android.gms.internal.ads.zzfud.zzm(r2)
            r19 = r0
            r5 = r1
            r25 = r2
            goto L_0x0601
        L_0x064f:
            r19 = r0
            r5 = r1
            goto L_0x0601
        L_0x0653:
            r1 = 1885434736(0x70617370, float:2.7909473E29)
            if (r0 != r1) goto L_0x0671
            int r10 = r10 + 8
            r14.zzG(r10)
            int r0 = r14.zzo()
            int r1 = r14.zzo()
            float r0 = (float) r0
            float r1 = (float) r1
            float r0 = r0 / r1
            r12 = r0
            r2 = r41
            r9 = r56
            r0 = -1
            r3 = 1
            goto L_0x076b
        L_0x0671:
            r1 = 1937126244(0x73763364, float:1.9506033E31)
            if (r0 != r1) goto L_0x067d
            byte[] r0 = zzs(r14, r10, r8)
            r35 = r0
            goto L_0x0601
        L_0x067d:
            r1 = 1936995172(0x73743364, float:1.9347576E31)
            if (r0 != r1) goto L_0x06d0
            int r0 = r14.zzl()
            r1 = 3
            r14.zzH(r1)
            if (r0 != 0) goto L_0x0741
            int r0 = r14.zzl()
            if (r0 == 0) goto L_0x06c3
            r2 = 1
            if (r0 == r2) goto L_0x06b6
            r2 = 2
            if (r0 == r2) goto L_0x06a9
            if (r0 == r1) goto L_0x069c
            goto L_0x0741
        L_0x069c:
            r12 = r37
            r2 = r41
            r3 = r47
            r9 = r56
            r0 = -1
            r26 = 3
            goto L_0x076b
        L_0x06a9:
            r12 = r37
            r2 = r41
            r3 = r47
            r9 = r56
            r0 = -1
            r26 = 2
            goto L_0x076b
        L_0x06b6:
            r12 = r37
            r2 = r41
            r3 = r47
            r9 = r56
            r0 = -1
            r26 = 1
            goto L_0x076b
        L_0x06c3:
            r12 = r37
            r2 = r41
            r3 = r47
            r9 = r56
            r0 = -1
            r26 = 0
            goto L_0x076b
        L_0x06d0:
            r1 = 1668246642(0x636f6c72, float:4.4165861E21)
            if (r0 != r1) goto L_0x0741
            r0 = -1
            if (r13 != r0) goto L_0x073e
            if (r7 != r0) goto L_0x0734
            int r1 = r14.zzf()
            r2 = 1852009592(0x6e636c78, float:1.7596057E28)
            if (r1 == r2) goto L_0x0700
            r2 = 1852009571(0x6e636c63, float:1.7596032E28)
            if (r1 != r2) goto L_0x06e9
            goto L_0x0700
        L_0x06e9:
            java.lang.String r1 = com.google.android.gms.internal.ads.zzagj.zzf(r1)
            java.lang.String r2 = "Unsupported color type: "
            java.lang.String r1 = r2.concat(r1)
            r2 = r41
            com.google.android.gms.internal.ads.zzes.zzf(r2, r1)
            r12 = r37
            r3 = r47
            r9 = r56
            r7 = -1
            goto L_0x073c
        L_0x0700:
            r2 = r41
            int r1 = r14.zzp()
            int r3 = r14.zzp()
            r4 = 2
            r14.zzH(r4)
            r4 = 19
            if (r8 != r4) goto L_0x0720
            int r6 = r14.zzl()
            r6 = r6 & 128(0x80, float:1.794E-43)
            if (r6 == 0) goto L_0x071c
            r4 = 1
            goto L_0x071d
        L_0x071c:
            r4 = 0
        L_0x071d:
            r8 = 19
            goto L_0x0721
        L_0x0720:
            r4 = 0
        L_0x0721:
            int r1 = com.google.android.gms.internal.ads.zzs.zza(r1)
            r6 = 1
            if (r6 == r4) goto L_0x072a
            r4 = 2
            goto L_0x072b
        L_0x072a:
            r4 = 1
        L_0x072b:
            int r3 = com.google.android.gms.internal.ads.zzs.zzb(r3)
            r13 = r1
            r7 = r3
            r46 = r4
            goto L_0x0765
        L_0x0734:
            r2 = r41
            r12 = r37
            r3 = r47
            r9 = r56
        L_0x073c:
            r13 = -1
            goto L_0x076b
        L_0x073e:
            r2 = r41
            goto L_0x0765
        L_0x0741:
            r2 = r41
            r0 = -1
            goto L_0x0765
        L_0x0745:
            r51 = r2
            r47 = r3
            r50 = r4
            r48 = r6
            r56 = r9
            r49 = r15
            r2 = r41
            r0 = -1
            com.google.android.gms.internal.ads.zzaax r1 = com.google.android.gms.internal.ads.zzaax.zza(r14)
            if (r1 == 0) goto L_0x0765
            java.lang.String r1 = r1.zza
            java.lang.String r3 = "video/dolby-vision"
            r9 = r1
            r5 = r3
            r12 = r37
            r3 = r47
            goto L_0x076b
        L_0x0765:
            r12 = r37
            r3 = r47
            r9 = r56
        L_0x076b:
            int r11 = r11 + r8
            r41 = r2
            r0 = r30
            r8 = r35
            r1 = r36
            r6 = r48
            r15 = r49
            r4 = r50
            r2 = r51
            goto L_0x043f
        L_0x077e:
            r30 = r0
            r36 = r1
            r51 = r2
            r50 = r4
            r35 = r8
        L_0x0788:
            r56 = r9
            r37 = r12
            r49 = r15
            r2 = r41
            r0 = -1
            if (r5 != 0) goto L_0x079b
            r3 = r43
            r4 = r44
            r5 = r49
            goto L_0x0816
        L_0x079b:
            com.google.android.gms.internal.ads.zzak r1 = new com.google.android.gms.internal.ads.zzak
            r1.<init>()
            r3 = r43
            r1.zzG(r3)
            r1.zzS(r5)
            r9 = r56
            r1.zzx(r9)
            r4 = r51
            r1.zzX(r4)
            r4 = r50
            r1.zzF(r4)
            r10 = r37
            r1.zzP(r10)
            r4 = r44
            r1.zzR(r4)
            r5 = r35
            r1.zzQ(r5)
            r5 = r26
            r1.zzV(r5)
            r5 = r25
            r1.zzI(r5)
            r8 = r24
            r1.zzB(r8)
            r5 = r46
            if (r13 != r0) goto L_0x07e5
            if (r5 != r0) goto L_0x07e3
            if (r7 != r0) goto L_0x07e2
            if (r17 == 0) goto L_0x07f6
            r5 = -1
            r7 = -1
            goto L_0x07e3
        L_0x07e2:
            r5 = -1
        L_0x07e3:
            r8 = -1
            goto L_0x07e6
        L_0x07e5:
            r8 = r13
        L_0x07e6:
            com.google.android.gms.internal.ads.zzs r6 = new com.google.android.gms.internal.ads.zzs
            if (r17 == 0) goto L_0x07ef
            byte[] r9 = r17.array()
            goto L_0x07f0
        L_0x07ef:
            r9 = 0
        L_0x07f0:
            r6.<init>(r8, r5, r7, r9)
            r1.zzy(r6)
        L_0x07f6:
            if (r19 == 0) goto L_0x080e
            long r5 = r19.zzc
            int r5 = com.google.android.gms.internal.ads.zzfwl.zzc(r5)
            r1.zzv(r5)
            long r5 = r19.zzd
            int r5 = com.google.android.gms.internal.ads.zzfwl.zzc(r5)
            r1.zzO(r5)
        L_0x080e:
            com.google.android.gms.internal.ads.zzam r1 = r1.zzY()
            r5 = r49
            r5.zzb = r1
        L_0x0816:
            int r1 = r30 + r36
            r14.zzG(r1)
            int r13 = r20 + 1
            r1 = r61
            r12 = r64
            r6 = r2
            r15 = r5
            r5 = r14
            r14 = r16
            r10 = r18
            r8 = r21
            r0 = r23
            r2 = r38
            r7 = r42
            r11 = r45
            r57 = r4
            r4 = r3
            r3 = r57
            goto L_0x0191
        L_0x0839:
            r2 = r6
            r42 = r7
            r21 = r8
            r18 = r10
            r45 = r11
            r16 = r14
            r5 = r15
            r0 = -1
            r1 = 1701082227(0x65647473, float:6.742798E22)
            r3 = r45
            com.google.android.gms.internal.ads.zzagh r1 = r3.zza(r1)
            if (r1 == 0) goto L_0x0862
            android.util.Pair r1 = zzi(r1)
            if (r1 == 0) goto L_0x0862
            java.lang.Object r4 = r1.first
            long[] r4 = (long[]) r4
            java.lang.Object r1 = r1.second
            long[] r1 = (long[]) r1
            r30 = r1
            goto L_0x0865
        L_0x0862:
            r4 = 0
            r30 = 0
        L_0x0865:
            com.google.android.gms.internal.ads.zzam r1 = r5.zzb
            if (r1 != 0) goto L_0x086d
            r1 = r67
            goto L_0x0061
        L_0x086d:
            com.google.android.gms.internal.ads.zzahg r1 = new com.google.android.gms.internal.ads.zzahg
            int r17 = r16.zza
            r6 = r42
            java.lang.Object r6 = r6.first
            java.lang.Long r6 = (java.lang.Long) r6
            long r19 = r6.longValue()
            com.google.android.gms.internal.ads.zzam r6 = r5.zzb
            int r7 = r5.zzd
            com.google.android.gms.internal.ads.zzahh[] r8 = r5.zza
            int r5 = r5.zzc
            r16 = r1
            r23 = r28
            r25 = r6
            r26 = r7
            r27 = r8
            r28 = r5
            r29 = r4
            r16.<init>(r17, r18, r19, r21, r23, r25, r26, r27, r28, r29, r30)
            r5 = r1
            r1 = r67
        L_0x0899:
            java.lang.Object r4 = r1.apply(r5)
            r6 = r4
            com.google.android.gms.internal.ads.zzahg r6 = (com.google.android.gms.internal.ads.zzahg) r6
            if (r6 == 0) goto L_0x0e98
            r4 = 1835297121(0x6d646961, float:4.4181236E27)
            com.google.android.gms.internal.ads.zzagh r3 = r3.zza(r4)
            r3.getClass()
            r4 = 1835626086(0x6d696e66, float:4.515217E27)
            com.google.android.gms.internal.ads.zzagh r3 = r3.zza(r4)
            r3.getClass()
            r4 = 1937007212(0x7374626c, float:1.9362132E31)
            com.google.android.gms.internal.ads.zzagh r3 = r3.zza(r4)
            r3.getClass()
            r4 = 1937011578(0x7374737a, float:1.936741E31)
            com.google.android.gms.internal.ads.zzagi r4 = r3.zzb(r4)
            if (r4 == 0) goto L_0x08d1
            com.google.android.gms.internal.ads.zzago r5 = new com.google.android.gms.internal.ads.zzago
            com.google.android.gms.internal.ads.zzam r7 = r6.zzf
            r5.<init>(r4, r7)
            goto L_0x08df
        L_0x08d1:
            r4 = 1937013298(0x73747a32, float:1.9369489E31)
            com.google.android.gms.internal.ads.zzagi r4 = r3.zzb(r4)
            if (r4 == 0) goto L_0x0e90
            com.google.android.gms.internal.ads.zzagp r5 = new com.google.android.gms.internal.ads.zzagp
            r5.<init>(r4)
        L_0x08df:
            int r4 = r5.zzb()
            if (r4 != 0) goto L_0x08fb
            com.google.android.gms.internal.ads.zzahj r0 = new com.google.android.gms.internal.ads.zzahj
            r2 = 0
            long[] r7 = new long[r2]
            int[] r8 = new int[r2]
            r9 = 0
            long[] r10 = new long[r2]
            int[] r11 = new int[r2]
            r12 = 0
            r5 = r0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
        L_0x08f7:
            r1 = r34
            goto L_0x0e8c
        L_0x08fb:
            r7 = 1937007471(0x7374636f, float:1.9362445E31)
            com.google.android.gms.internal.ads.zzagi r7 = r3.zzb(r7)
            if (r7 != 0) goto L_0x0911
            r7 = 1668232756(0x636f3634, float:4.4126776E21)
            com.google.android.gms.internal.ads.zzagi r7 = r3.zzb(r7)
            r7.getClass()
            r8 = r7
            r7 = 1
            goto L_0x0913
        L_0x0911:
            r8 = r7
            r7 = 0
        L_0x0913:
            com.google.android.gms.internal.ads.zzfb r8 = r8.zza
            r9 = 1937011555(0x73747363, float:1.9367382E31)
            com.google.android.gms.internal.ads.zzagi r9 = r3.zzb(r9)
            r9.getClass()
            com.google.android.gms.internal.ads.zzfb r9 = r9.zza
            r10 = 1937011827(0x73747473, float:1.9367711E31)
            com.google.android.gms.internal.ads.zzagi r10 = r3.zzb(r10)
            r10.getClass()
            com.google.android.gms.internal.ads.zzfb r10 = r10.zza
            r11 = 1937011571(0x73747373, float:1.9367401E31)
            com.google.android.gms.internal.ads.zzagi r11 = r3.zzb(r11)
            if (r11 == 0) goto L_0x0939
            com.google.android.gms.internal.ads.zzfb r11 = r11.zza
            goto L_0x093a
        L_0x0939:
            r11 = 0
        L_0x093a:
            r12 = 1668576371(0x63747473, float:4.5093966E21)
            com.google.android.gms.internal.ads.zzagi r3 = r3.zzb(r12)
            if (r3 == 0) goto L_0x0946
            com.google.android.gms.internal.ads.zzfb r3 = r3.zza
            goto L_0x0947
        L_0x0946:
            r3 = 0
        L_0x0947:
            com.google.android.gms.internal.ads.zzagk r12 = new com.google.android.gms.internal.ads.zzagk
            r12.<init>(r9, r8, r7)
            r7 = 12
            r10.zzG(r7)
            int r8 = r10.zzo()
            int r8 = r8 + r0
            int r9 = r10.zzo()
            int r13 = r10.zzo()
            if (r3 == 0) goto L_0x0968
            r3.zzG(r7)
            int r14 = r3.zzo()
            goto L_0x0969
        L_0x0968:
            r14 = 0
        L_0x0969:
            if (r11 == 0) goto L_0x097c
            r11.zzG(r7)
            int r7 = r11.zzo()
            if (r7 <= 0) goto L_0x097a
            int r15 = r11.zzo()
            int r15 = r15 + r0
            goto L_0x097e
        L_0x097a:
            r11 = 0
            goto L_0x097d
        L_0x097c:
            r7 = 0
        L_0x097d:
            r15 = -1
        L_0x097e:
            int r0 = r5.zza()
            com.google.android.gms.internal.ads.zzam r1 = r6.zzf
            java.lang.String r1 = r1.zzm
            r16 = r9
            r9 = -1
            if (r0 == r9) goto L_0x0a2e
            java.lang.String r9 = "audio/raw"
            boolean r9 = r9.equals(r1)
            if (r9 != 0) goto L_0x09a3
            java.lang.String r9 = "audio/g711-mlaw"
            boolean r9 = r9.equals(r1)
            if (r9 != 0) goto L_0x09a3
            java.lang.String r9 = "audio/g711-alaw"
            boolean r1 = r9.equals(r1)
            if (r1 == 0) goto L_0x0a2e
        L_0x09a3:
            if (r8 != 0) goto L_0x0a2e
            if (r14 != 0) goto L_0x0a2d
            if (r7 != 0) goto L_0x0a2d
            int r1 = r12.zza
            long[] r2 = new long[r1]
            int[] r3 = new int[r1]
        L_0x09af:
            boolean r5 = r12.zza()
            if (r5 == 0) goto L_0x09c0
            int r5 = r12.zzb
            long r7 = r12.zzd
            r2[r5] = r7
            int r7 = r12.zzc
            r3[r5] = r7
            goto L_0x09af
        L_0x09c0:
            long r7 = (long) r13
            r5 = 8192(0x2000, float:1.14794E-41)
            int r5 = r5 / r0
            r9 = 0
            r10 = 0
        L_0x09c6:
            if (r9 >= r1) goto L_0x09d4
            r11 = r3[r9]
            int r12 = com.google.android.gms.internal.ads.zzfk.zza
            int r11 = r11 + r5
            r12 = -1
            int r11 = r11 + r12
            int r11 = r11 / r5
            int r10 = r10 + r11
            int r9 = r9 + 1
            goto L_0x09c6
        L_0x09d4:
            long[] r9 = new long[r10]
            int[] r11 = new int[r10]
            long[] r12 = new long[r10]
            int[] r10 = new int[r10]
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
        L_0x09e1:
            if (r13 >= r1) goto L_0x0a22
            r17 = r3[r13]
            r18 = r2[r13]
            r57 = r17
            r17 = r1
            r1 = r57
        L_0x09ed:
            if (r1 <= 0) goto L_0x0a19
            int r20 = java.lang.Math.min(r5, r1)
            r9[r16] = r18
            r21 = r2
            int r2 = r0 * r20
            r11[r16] = r2
            int r15 = java.lang.Math.max(r15, r2)
            r22 = r3
            long r2 = (long) r14
            long r2 = r2 * r7
            r12[r16] = r2
            r2 = 1
            r10[r16] = r2
            r2 = r11[r16]
            long r2 = (long) r2
            long r18 = r18 + r2
            int r14 = r14 + r20
            int r1 = r1 - r20
            int r16 = r16 + 1
            r2 = r21
            r3 = r22
            goto L_0x09ed
        L_0x0a19:
            r21 = r2
            r22 = r3
            int r13 = r13 + 1
            r1 = r17
            goto L_0x09e1
        L_0x0a22:
            long r0 = (long) r14
            long r7 = r7 * r0
            r0 = r7
            r2 = r9
            r14 = r10
            r3 = r11
            r13 = r15
            r15 = r6
            goto L_0x0bfa
        L_0x0a2d:
            r8 = 0
        L_0x0a2e:
            long[] r0 = new long[r4]
            int[] r1 = new int[r4]
            long[] r9 = new long[r4]
            r17 = r7
            int[] r7 = new int[r4]
            r20 = r6
            r6 = r13
            r21 = r14
            r14 = r15
            r13 = 0
            r18 = 0
            r19 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r15 = r8
            r8 = 0
        L_0x0a4b:
            if (r8 >= r4) goto L_0x0b24
            r27 = r23
            r23 = 1
        L_0x0a51:
            if (r18 != 0) goto L_0x0a76
            boolean r23 = r12.zza()
            if (r23 == 0) goto L_0x0a6e
            r29 = r14
            r24 = r15
            long r14 = r12.zzd
            r30 = r4
            int r4 = r12.zzc
            r18 = r4
            r27 = r14
            r15 = r24
            r14 = r29
            r4 = r30
            goto L_0x0a51
        L_0x0a6e:
            r30 = r4
            r29 = r14
            r24 = r15
            r4 = 0
            goto L_0x0a7e
        L_0x0a76:
            r30 = r4
            r29 = r14
            r24 = r15
            r4 = r18
        L_0x0a7e:
            if (r23 != 0) goto L_0x0a98
            java.lang.String r4 = "Unexpected end of chunk data"
            com.google.android.gms.internal.ads.zzes.zzf(r2, r4)
            long[] r0 = java.util.Arrays.copyOf(r0, r8)
            int[] r1 = java.util.Arrays.copyOf(r1, r8)
            long[] r9 = java.util.Arrays.copyOf(r9, r8)
            int[] r7 = java.util.Arrays.copyOf(r7, r8)
            r4 = r8
            goto L_0x0b28
        L_0x0a98:
            r14 = r22
            if (r3 != 0) goto L_0x0a9d
            goto L_0x0ab3
        L_0x0a9d:
            if (r19 != 0) goto L_0x0ab0
            if (r21 <= 0) goto L_0x0aac
            int r21 = r21 + -1
            int r19 = r3.zzo()
            int r14 = r3.zzf()
            goto L_0x0a9d
        L_0x0aac:
            r15 = -1
            r19 = 0
            goto L_0x0ab1
        L_0x0ab0:
            r15 = -1
        L_0x0ab1:
            int r19 = r19 + -1
        L_0x0ab3:
            r0[r8] = r27
            int r15 = r5.zzc()
            r1[r8] = r15
            if (r15 <= r13) goto L_0x0ac1
            r18 = r15
            r15 = r12
            goto L_0x0ac4
        L_0x0ac1:
            r15 = r12
            r18 = r13
        L_0x0ac4:
            long r12 = (long) r14
            long r12 = r25 + r12
            r9[r8] = r12
            if (r11 != 0) goto L_0x0acd
            r12 = 1
            goto L_0x0ace
        L_0x0acd:
            r12 = 0
        L_0x0ace:
            r7[r8] = r12
            r12 = r29
            if (r8 != r12) goto L_0x0ae4
            r13 = 1
            r7[r8] = r13
            int r17 = r17 + -1
            if (r17 <= 0) goto L_0x0ae4
            r11.getClass()
            int r12 = r11.zzo()
            r13 = -1
            int r12 = r12 + r13
        L_0x0ae4:
            r23 = r11
            r13 = r12
            long r11 = (long) r6
            long r25 = r25 + r11
            int r11 = r16 + -1
            if (r11 != 0) goto L_0x0b03
            if (r24 <= 0) goto L_0x0b00
            int r6 = r10.zzo()
            int r11 = r10.zzf()
            int r12 = r24 + -1
            r16 = r6
            r6 = r11
            r24 = r12
            goto L_0x0b05
        L_0x0b00:
            r16 = 0
            goto L_0x0b05
        L_0x0b03:
            r16 = r11
        L_0x0b05:
            r11 = r1[r8]
            long r11 = (long) r11
            long r11 = r27 + r11
            r27 = -1
            int r4 = r4 + -1
            int r8 = r8 + 1
            r22 = r14
            r14 = r13
            r13 = r18
            r18 = r4
            r4 = r30
            r57 = r11
            r12 = r15
            r11 = r23
            r15 = r24
            r23 = r57
            goto L_0x0a4b
        L_0x0b24:
            r30 = r4
            r24 = r15
        L_0x0b28:
            r14 = r22
            long r5 = (long) r14
            long r5 = r25 + r5
            if (r3 == 0) goto L_0x0b3f
        L_0x0b2f:
            if (r21 <= 0) goto L_0x0b3f
            int r8 = r3.zzo()
            if (r8 == 0) goto L_0x0b39
            r3 = 0
            goto L_0x0b40
        L_0x0b39:
            r3.zzf()
            int r21 = r21 + -1
            goto L_0x0b2f
        L_0x0b3f:
            r3 = 1
        L_0x0b40:
            if (r17 != 0) goto L_0x0b95
            if (r16 != 0) goto L_0x0b88
            if (r18 != 0) goto L_0x0b7a
            if (r24 != 0) goto L_0x0b6d
            if (r19 != 0) goto L_0x0b61
            if (r3 != 0) goto L_0x0b57
            r16 = r0
            r15 = r20
            r3 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            goto L_0x0ba4
        L_0x0b57:
            r16 = r0
            r17 = r1
            r18 = r4
            r15 = r20
            goto L_0x0bf1
        L_0x0b61:
            r16 = r0
            r14 = r3
            r12 = r19
            r15 = r20
            r3 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            goto L_0x0ba4
        L_0x0b6d:
            r16 = r0
            r14 = r3
            r12 = r19
            r15 = r20
            r11 = r24
            r3 = 0
            r8 = 0
            r10 = 0
            goto L_0x0ba4
        L_0x0b7a:
            r16 = r0
            r14 = r3
            r10 = r18
            r12 = r19
            r15 = r20
            r11 = r24
            r3 = 0
            r8 = 0
            goto L_0x0ba4
        L_0x0b88:
            r14 = r3
            r8 = r16
            r10 = r18
            r12 = r19
            r15 = r20
            r11 = r24
            r3 = 0
            goto L_0x0ba2
        L_0x0b95:
            r14 = r3
            r8 = r16
            r3 = r17
            r10 = r18
            r12 = r19
            r15 = r20
            r11 = r24
        L_0x0ba2:
            r16 = r0
        L_0x0ba4:
            int r0 = r15.zza
            r17 = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r18 = r4
            java.lang.String r4 = "Inconsistent stbl box for track "
            r1.append(r4)
            r1.append(r0)
            java.lang.String r0 = ": remainingSynchronizationSamples "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", remainingSamplesAtTimestampDelta "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", remainingSamplesInChunk "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = ", remainingTimestampDeltaChanges "
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = ", remainingSamplesAtTimestampOffset "
            r1.append(r0)
            r1.append(r12)
            r0 = 1
            if (r0 == r14) goto L_0x0be5
            java.lang.String r0 = ", ctts invalid"
            goto L_0x0be7
        L_0x0be5:
            java.lang.String r0 = ""
        L_0x0be7:
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.google.android.gms.internal.ads.zzes.zzf(r2, r0)
        L_0x0bf1:
            r0 = r5
            r14 = r7
            r12 = r9
            r2 = r16
            r3 = r17
            r4 = r18
        L_0x0bfa:
            r7 = 1000000(0xf4240, double:4.940656E-318)
            long r9 = r15.zzc
            r5 = r0
            long r16 = com.google.android.gms.internal.ads.zzfk.zzq(r5, r7, r9)
            long[] r5 = r15.zzh
            if (r5 != 0) goto L_0x0c20
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r4 = r15.zzc
            com.google.android.gms.internal.ads.zzfk.zzC(r12, r0, r4)
            com.google.android.gms.internal.ads.zzahj r0 = new com.google.android.gms.internal.ads.zzahj
            r5 = r0
            r6 = r15
            r7 = r2
            r8 = r3
            r9 = r13
            r10 = r12
            r11 = r14
            r12 = r16
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            goto L_0x08f7
        L_0x0c20:
            int r6 = r5.length
            r7 = 1
            if (r6 != r7) goto L_0x0cbc
            int r6 = r15.zzb
            if (r6 != r7) goto L_0x0cbc
            int r6 = r12.length
            r7 = 2
            if (r6 < r7) goto L_0x0cbc
            long[] r6 = r15.zzi
            r6.getClass()
            r7 = 0
            r16 = r6[r7]
            r18 = r5[r7]
            long r5 = r15.zzc
            long r7 = r15.zzd
            r20 = r5
            r22 = r7
            long r5 = com.google.android.gms.internal.ads.zzfk.zzq(r18, r20, r22)
            long r18 = r16 + r5
            r5 = r12
            r6 = r0
            r8 = r16
            r10 = r18
            boolean r5 = zzq(r5, r6, r8, r10)
            if (r5 == 0) goto L_0x0cbc
            long r6 = r0 - r18
            r5 = 0
            r8 = r12[r5]
            long r18 = r16 - r8
            com.google.android.gms.internal.ads.zzam r5 = r15.zzf
            int r5 = r5.zzA
            long r8 = (long) r5
            long r10 = r15.zzc
            r20 = r8
            r22 = r10
            long r16 = com.google.android.gms.internal.ads.zzfk.zzq(r18, r20, r22)
            com.google.android.gms.internal.ads.zzam r5 = r15.zzf
            int r5 = r5.zzA
            long r8 = (long) r5
            long r10 = r15.zzc
            long r5 = com.google.android.gms.internal.ads.zzfk.zzq(r6, r8, r10)
            r7 = 0
            int r9 = (r16 > r7 ? 1 : (r16 == r7 ? 0 : -1))
            if (r9 != 0) goto L_0x0c7e
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 == 0) goto L_0x0cbc
            r7 = 0
            goto L_0x0c80
        L_0x0c7e:
            r7 = r16
        L_0x0c80:
            r9 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 > 0) goto L_0x0cbc
            r9 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r11 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r11 > 0) goto L_0x0cbc
            int r0 = (int) r7
            r1 = r61
            r1.zza = r0
            int r0 = (int) r5
            r1.zzb = r0
            r4 = 1000000(0xf4240, double:4.940656E-318)
            long r6 = r15.zzc
            com.google.android.gms.internal.ads.zzfk.zzC(r12, r4, r6)
            long[] r0 = r15.zzh
            r4 = 0
            r5 = r0[r4]
            r7 = 1000000(0xf4240, double:4.940656E-318)
            long r9 = r15.zzd
            long r16 = com.google.android.gms.internal.ads.zzfk.zzq(r5, r7, r9)
            com.google.android.gms.internal.ads.zzahj r0 = new com.google.android.gms.internal.ads.zzahj
            r5 = r0
            r6 = r15
            r7 = r2
            r8 = r3
            r9 = r13
            r10 = r12
            r11 = r14
            r12 = r16
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            goto L_0x08f7
        L_0x0cbc:
            long[] r5 = r15.zzh
            int r7 = r5.length
            r6 = 1
            if (r7 != r6) goto L_0x0d08
            r6 = 0
            r7 = r5[r6]
            r9 = 0
            int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r5 != 0) goto L_0x0d07
            long[] r4 = r15.zzi
            r4.getClass()
            r7 = r4[r6]
            r4 = 0
        L_0x0cd3:
            int r5 = r12.length
            if (r4 >= r5) goto L_0x0cea
            r5 = r12[r4]
            long r16 = r5 - r7
            r18 = 1000000(0xf4240, double:4.940656E-318)
            long r5 = r15.zzc
            r20 = r5
            long r5 = com.google.android.gms.internal.ads.zzfk.zzq(r16, r18, r20)
            r12[r4] = r5
            int r4 = r4 + 1
            goto L_0x0cd3
        L_0x0cea:
            long r16 = r0 - r7
            r18 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r15.zzc
            r20 = r0
            long r0 = com.google.android.gms.internal.ads.zzfk.zzq(r16, r18, r20)
            com.google.android.gms.internal.ads.zzahj r4 = new com.google.android.gms.internal.ads.zzahj
            r5 = r4
            r6 = r15
            r7 = r2
            r8 = r3
            r9 = r13
            r10 = r12
            r11 = r14
            r12 = r0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r0 = r4
            goto L_0x08f7
        L_0x0d07:
            r7 = 1
        L_0x0d08:
            int r0 = r15.zzb
            r1 = 1
            if (r0 != r1) goto L_0x0d0f
            r0 = 1
            goto L_0x0d10
        L_0x0d0f:
            r0 = 0
        L_0x0d10:
            int[] r1 = new int[r7]
            int[] r5 = new int[r7]
            long[] r6 = r15.zzi
            r6.getClass()
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
        L_0x0d1d:
            long[] r11 = r15.zzh
            r16 = r13
            int r13 = r11.length
            if (r7 >= r13) goto L_0x0d85
            r13 = r2
            r17 = r3
            r2 = r6[r7]
            r18 = -1
            int r20 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r20 == 0) goto L_0x0d72
            r21 = r11[r7]
            r11 = r9
            r18 = r10
            long r9 = r15.zzc
            r20 = r13
            r19 = r14
            long r13 = r15.zzd
            r23 = r9
            r25 = r13
            long r9 = com.google.android.gms.internal.ads.zzfk.zzq(r21, r23, r25)
            r13 = 1
            int r14 = com.google.android.gms.internal.ads.zzfk.zzc(r12, r2, r13, r13)
            r1[r7] = r14
            long r2 = r2 + r9
            r14 = 0
            int r2 = com.google.android.gms.internal.ads.zzfk.zza(r12, r2, r0, r14)
            r5[r7] = r2
        L_0x0d53:
            r2 = r1[r7]
            r3 = r5[r7]
            if (r2 >= r3) goto L_0x0d64
            r9 = r19[r2]
            r9 = r9 & r13
            if (r9 != 0) goto L_0x0d64
            int r2 = r2 + 1
            r1[r7] = r2
            r13 = 1
            goto L_0x0d53
        L_0x0d64:
            int r9 = r3 - r2
            int r8 = r8 + r9
            r9 = r18
            if (r9 == r2) goto L_0x0d6d
            r2 = 1
            goto L_0x0d6e
        L_0x0d6d:
            r2 = 0
        L_0x0d6e:
            r2 = r2 | r11
            r9 = r2
            r10 = r3
            goto L_0x0d7a
        L_0x0d72:
            r11 = r9
            r9 = r10
            r20 = r13
            r19 = r14
            r14 = 0
            r9 = r11
        L_0x0d7a:
            int r7 = r7 + 1
            r13 = r16
            r3 = r17
            r14 = r19
            r2 = r20
            goto L_0x0d1d
        L_0x0d85:
            r20 = r2
            r17 = r3
            r11 = r9
            r19 = r14
            r14 = 0
            if (r8 == r4) goto L_0x0d91
            r7 = 1
            goto L_0x0d92
        L_0x0d91:
            r7 = 0
        L_0x0d92:
            r0 = r11 | r7
            if (r0 == 0) goto L_0x0d9a
            long[] r2 = new long[r8]
            r7 = r2
            goto L_0x0d9c
        L_0x0d9a:
            r7 = r20
        L_0x0d9c:
            if (r0 == 0) goto L_0x0da1
            int[] r2 = new int[r8]
            goto L_0x0da3
        L_0x0da1:
            r2 = r17
        L_0x0da3:
            r3 = 1
            if (r3 != r0) goto L_0x0da8
            r16 = 0
        L_0x0da8:
            if (r0 == 0) goto L_0x0dae
            int[] r3 = new int[r8]
            r11 = r3
            goto L_0x0db0
        L_0x0dae:
            r11 = r19
        L_0x0db0:
            long[] r10 = new long[r8]
            r3 = 0
            r4 = 0
            r8 = 0
        L_0x0db6:
            long[] r6 = r15.zzh
            int r6 = r6.length
            if (r3 >= r6) goto L_0x0e6b
            long[] r6 = r15.zzi
            r27 = r6[r3]
            r6 = r1[r3]
            r13 = r5[r3]
            if (r0 == 0) goto L_0x0ddb
            int r14 = r13 - r6
            r18 = r1
            r1 = r20
            java.lang.System.arraycopy(r1, r6, r7, r4, r14)
            r1 = r17
            java.lang.System.arraycopy(r1, r6, r2, r4, r14)
            r17 = r5
            r5 = r19
            java.lang.System.arraycopy(r5, r6, r11, r4, r14)
            goto L_0x0de3
        L_0x0ddb:
            r18 = r1
            r1 = r17
            r17 = r5
            r5 = r19
        L_0x0de3:
            r14 = r16
        L_0x0de5:
            if (r6 >= r13) goto L_0x0e42
            r23 = 1000000(0xf4240, double:4.940656E-318)
            r19 = r13
            r16 = r14
            long r13 = r15.zzd
            r21 = r8
            r25 = r13
            long r13 = com.google.android.gms.internal.ads.zzfk.zzq(r21, r23, r25)
            r21 = r12[r6]
            long r35 = r21 - r27
            r37 = 1000000(0xf4240, double:4.940656E-318)
            r29 = r11
            r21 = r12
            long r11 = r15.zzc
            r39 = r11
            long r11 = com.google.android.gms.internal.ads.zzfk.zzq(r35, r37, r39)
            r22 = r5
            int r5 = r15.zzb
            boolean r5 = zzr(r5)
            r30 = r7
            r23 = r8
            r7 = 0
            if (r5 == 0) goto L_0x0e1f
            long r11 = java.lang.Math.max(r7, r11)
        L_0x0e1f:
            long r13 = r13 + r11
            r10[r4] = r13
            if (r0 == 0) goto L_0x0e2e
            r5 = r2[r4]
            r9 = r16
            if (r5 <= r9) goto L_0x0e30
            r5 = r1[r6]
            r14 = r5
            goto L_0x0e31
        L_0x0e2e:
            r9 = r16
        L_0x0e30:
            r14 = r9
        L_0x0e31:
            int r4 = r4 + 1
            int r6 = r6 + 1
            r13 = r19
            r12 = r21
            r5 = r22
            r8 = r23
            r11 = r29
            r7 = r30
            goto L_0x0de5
        L_0x0e42:
            r22 = r5
            r30 = r7
            r23 = r8
            r29 = r11
            r21 = r12
            r9 = r14
            r7 = 0
            long[] r5 = r15.zzh
            r11 = r5[r3]
            long r5 = r23 + r11
            int r3 = r3 + 1
            r16 = r9
            r12 = r21
            r19 = r22
            r11 = r29
            r7 = r30
            r14 = 0
            r8 = r5
            r5 = r17
            r17 = r1
            r1 = r18
            goto L_0x0db6
        L_0x0e6b:
            r30 = r7
            r23 = r8
            r29 = r11
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r15.zzd
            r21 = r23
            r23 = r0
            r25 = r3
            long r12 = com.google.android.gms.internal.ads.zzfk.zzq(r21, r23, r25)
            com.google.android.gms.internal.ads.zzahj r0 = new com.google.android.gms.internal.ads.zzahj
            r5 = r0
            r6 = r15
            r8 = r2
            r9 = r16
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            goto L_0x08f7
        L_0x0e8c:
            r1.add(r0)
            goto L_0x0e9a
        L_0x0e90:
            java.lang.String r0 = "Track has no sample table size information"
            r2 = 0
            com.google.android.gms.internal.ads.zzcd r0 = com.google.android.gms.internal.ads.zzcd.zza(r0, r2)
            throw r0
        L_0x0e98:
            r1 = r34
        L_0x0e9a:
            int r15 = r31 + 1
            r0 = r60
            r12 = r64
            r13 = r1
            r1 = r61
            goto L_0x000c
        L_0x0ea5:
            r2 = 0
            java.lang.String r0 = "Malformed sample table (stbl) missing sample description (stsd)"
            com.google.android.gms.internal.ads.zzcd r0 = com.google.android.gms.internal.ads.zzcd.zza(r0, r2)
            throw r0
        L_0x0ead:
            r1 = r13
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzagr.zzd(com.google.android.gms.internal.ads.zzagh, com.google.android.gms.internal.ads.zzabq, long, com.google.android.gms.internal.ads.zzad, boolean, boolean, com.google.android.gms.internal.ads.zzfqw):java.util.List");
    }

    public static void zze(zzfb zzfb) {
        int zzc = zzfb.zzc();
        zzfb.zzH(4);
        if (zzfb.zzf() != 1751411826) {
            zzc += 4;
        }
        zzfb.zzG(zzc);
    }

    private static int zzf(int i10) {
        if (i10 == 1936684398) {
            return 1;
        }
        if (i10 == 1986618469) {
            return 2;
        }
        if (i10 == 1952807028 || i10 == 1935832172 || i10 == 1937072756 || i10 == 1668047728) {
            return 3;
        }
        return i10 == 1835365473 ? 5 : -1;
    }

    private static int zzg(zzfb zzfb) {
        int zzl = zzfb.zzl();
        int i10 = zzl & 127;
        while ((zzl & 128) == 128) {
            zzl = zzfb.zzl();
            i10 = (i10 << 7) | (zzl & 127);
        }
        return i10;
    }

    private static int zzh(zzfb zzfb) {
        zzfb.zzG(16);
        return zzfb.zzf();
    }

    @Nullable
    private static Pair zzi(zzagh zzagh) {
        long j10;
        long j11;
        zzagi zzb = zzagh.zzb(Atom.TYPE_elst);
        if (zzb == null) {
            return null;
        }
        zzfb zzfb = zzb.zza;
        zzfb.zzG(8);
        int zze = zzagj.zze(zzfb.zzf());
        int zzo = zzfb.zzo();
        long[] jArr = new long[zzo];
        long[] jArr2 = new long[zzo];
        int i10 = 0;
        while (i10 < zzo) {
            if (zze == 1) {
                j10 = zzfb.zzu();
            } else {
                j10 = zzfb.zzt();
            }
            jArr[i10] = j10;
            if (zze == 1) {
                j11 = zzfb.zzs();
            } else {
                j11 = (long) zzfb.zzf();
            }
            jArr2[i10] = j11;
            if (zzfb.zzz() == 1) {
                zzfb.zzH(2);
                i10++;
            } else {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
        }
        return Pair.create(jArr, jArr2);
    }

    private static Pair zzj(zzfb zzfb) {
        int i10;
        int i11 = 8;
        zzfb.zzG(8);
        int zze = zzagj.zze(zzfb.zzf());
        if (zze == 0) {
            i10 = 8;
        } else {
            i10 = 16;
        }
        zzfb.zzH(i10);
        long zzt = zzfb.zzt();
        if (zze == 0) {
            i11 = 4;
        }
        zzfb.zzH(i11);
        int zzp = zzfb.zzp();
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) (((zzp >> 10) & 31) + 96));
        sb2.append((char) (((zzp >> 5) & 31) + 96));
        sb2.append((char) ((zzp & 31) + 96));
        return Pair.create(Long.valueOf(zzt), sb2.toString());
    }

    @Nullable
    private static Pair zzk(zzfb zzfb, int i10, int i11) throws zzcd {
        boolean z10;
        Pair pair;
        boolean z11;
        boolean z12;
        Integer num;
        zzahh zzahh;
        int i12;
        int i13;
        boolean z13;
        byte[] bArr;
        zzfb zzfb2 = zzfb;
        int zzc = zzfb.zzc();
        while (zzc - i10 < i11) {
            zzfb2.zzG(zzc);
            int zzf = zzfb.zzf();
            boolean z14 = true;
            if (zzf > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            zzabf.zzb(z10, "childAtomSize must be positive");
            if (zzfb.zzf() == 1936289382) {
                int i14 = zzc + 8;
                int i15 = -1;
                int i16 = 0;
                String str = null;
                Integer num2 = null;
                while (i14 - zzc < zzf) {
                    zzfb2.zzG(i14);
                    int zzf2 = zzfb.zzf();
                    int zzf3 = zzfb.zzf();
                    if (zzf3 == 1718775137) {
                        num2 = Integer.valueOf(zzfb.zzf());
                    } else if (zzf3 == 1935894637) {
                        zzfb2.zzH(4);
                        str = zzfb2.zzy(4, zzfqu.zzc);
                    } else if (zzf3 == 1935894633) {
                        i15 = i14;
                        i16 = zzf2;
                    }
                    i14 += zzf2;
                }
                if (C.CENC_TYPE_cenc.equals(str) || C.CENC_TYPE_cbc1.equals(str) || C.CENC_TYPE_cens.equals(str) || C.CENC_TYPE_cbcs.equals(str)) {
                    if (num2 != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zzabf.zzb(z11, "frma atom is mandatory");
                    if (i15 != -1) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zzabf.zzb(z12, "schi atom is mandatory");
                    int i17 = i15 + 8;
                    while (true) {
                        if (i17 - i15 >= i16) {
                            num = num2;
                            zzahh = null;
                            break;
                        }
                        zzfb2.zzG(i17);
                        int zzf4 = zzfb.zzf();
                        if (zzfb.zzf() == 1952804451) {
                            int zze = zzagj.zze(zzfb.zzf());
                            zzfb2.zzH(1);
                            if (zze == 0) {
                                zzfb2.zzH(1);
                                i13 = 0;
                                i12 = 0;
                            } else {
                                int zzl = zzfb.zzl();
                                int i18 = zzl & 240;
                                i13 = zzl & 15;
                                i12 = i18 >> 4;
                            }
                            if (zzfb.zzl() == 1) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            int zzl2 = zzfb.zzl();
                            byte[] bArr2 = new byte[16];
                            zzfb2.zzC(bArr2, 0, 16);
                            if (!z13 || zzl2 != 0) {
                                bArr = null;
                            } else {
                                int zzl3 = zzfb.zzl();
                                byte[] bArr3 = new byte[zzl3];
                                zzfb2.zzC(bArr3, 0, zzl3);
                                bArr = bArr3;
                            }
                            num = num2;
                            zzahh = new zzahh(z13, str, zzl2, bArr2, i12, i13, bArr);
                        } else {
                            Integer num3 = num2;
                            i17 += zzf4;
                        }
                    }
                    if (zzahh == null) {
                        z14 = false;
                    }
                    zzabf.zzb(z14, "tenc atom is mandatory");
                    int i19 = zzfk.zza;
                    pair = Pair.create(num, zzahh);
                } else {
                    pair = null;
                }
                if (pair != null) {
                    return pair;
                }
            }
            zzc += zzf;
        }
        return null;
    }

    @Nullable
    private static zzbz zzl(zzfb zzfb) {
        short zzz = zzfb.zzz();
        zzfb.zzH(2);
        String zzy = zzfb.zzy(zzz, zzfqu.zzc);
        int max = Math.max(zzy.lastIndexOf(43), zzy.lastIndexOf(45));
        try {
            return new zzbz(C.TIME_UNSET, new zzfr(Float.parseFloat(zzy.substring(0, max)), Float.parseFloat(zzy.substring(max, zzy.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static zzagl zzm(zzfb zzfb, int i10) {
        long j10;
        long j11;
        zzfb.zzG(i10 + 12);
        zzfb.zzH(1);
        zzg(zzfb);
        zzfb.zzH(2);
        int zzl = zzfb.zzl();
        if ((zzl & 128) != 0) {
            zzfb.zzH(2);
        }
        if ((zzl & 64) != 0) {
            zzfb.zzH(zzfb.zzl());
        }
        if ((zzl & 32) != 0) {
            zzfb.zzH(2);
        }
        zzfb.zzH(1);
        zzg(zzfb);
        String zzd = zzcc.zzd(zzfb.zzl());
        if (MimeTypes.AUDIO_MPEG.equals(zzd) || MimeTypes.AUDIO_DTS.equals(zzd) || MimeTypes.AUDIO_DTS_HD.equals(zzd)) {
            return new zzagl(zzd, (byte[]) null, -1, -1);
        }
        zzfb.zzH(4);
        long zzt = zzfb.zzt();
        long zzt2 = zzfb.zzt();
        zzfb.zzH(1);
        int zzg = zzg(zzfb);
        byte[] bArr = new byte[zzg];
        zzfb.zzC(bArr, 0, zzg);
        if (zzt2 <= 0) {
            j10 = -1;
        } else {
            j10 = zzt2;
        }
        if (zzt > 0) {
            j11 = zzt;
        } else {
            j11 = -1;
        }
        return new zzagl(zzd, bArr, j10, j11);
    }

    private static ByteBuffer zzn() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static void zzo(zzfb zzfb, int i10, int i11, int i12, int i13, String str, boolean z10, @Nullable zzad zzad, zzagn zzagn, int i14) throws zzcd {
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        zzad zzad2;
        String str2;
        int i20;
        String str3;
        int i21;
        int i22;
        int i23;
        List zzm;
        int i24;
        boolean z11;
        String str4;
        boolean z12;
        zzfb zzfb2 = zzfb;
        int i25 = i11;
        int i26 = i12;
        int i27 = i13;
        String str5 = str;
        zzad zzad3 = zzad;
        zzagn zzagn2 = zzagn;
        zzfb2.zzG(i25 + 16);
        if (z10) {
            i15 = zzfb.zzp();
            zzfb2.zzH(6);
        } else {
            zzfb2.zzH(8);
            i15 = 0;
        }
        if (i15 == 0 || i15 == 1) {
            i17 = zzfb.zzp();
            zzfb2.zzH(6);
            i19 = zzfb.zzm();
            zzfb2.zzG(zzfb.zzc() - 4);
            i18 = zzfb.zzf();
            if (i15 == 1) {
                zzfb2.zzH(16);
            }
            i16 = -1;
        } else if (i15 == 2) {
            zzfb2.zzH(16);
            i19 = (int) Math.round(Double.longBitsToDouble(zzfb.zzs()));
            i17 = zzfb.zzo();
            zzfb2.zzH(4);
            int zzo = zzfb.zzo();
            int zzo2 = zzfb.zzo();
            int i28 = zzo2 & 1;
            int i29 = zzo2 & 2;
            if (i28 == 0) {
                if (zzo == 8) {
                    i16 = 3;
                } else if (zzo == 16) {
                    i16 = i29 != 0 ? 268435456 : 2;
                } else if (zzo == 24) {
                    i16 = i29 != 0 ? 1342177280 : 536870912;
                } else if (zzo == 32) {
                    i16 = i29 != 0 ? 1610612736 : C.ENCODING_PCM_32BIT;
                }
                zzfb2.zzH(8);
                i18 = 0;
            } else if (zzo == 32) {
                i16 = 4;
                zzfb2.zzH(8);
                i18 = 0;
            }
            i16 = -1;
            zzfb2.zzH(8);
            i18 = 0;
        } else {
            return;
        }
        int zzc = zzfb.zzc();
        int i30 = Atom.TYPE_enca;
        int i31 = i10;
        if (i31 == 1701733217) {
            Pair zzk = zzk(zzfb2, i25, i26);
            if (zzk != null) {
                i30 = ((Integer) zzk.first).intValue();
                if (zzad3 == null) {
                    zzad2 = null;
                } else {
                    zzad2 = zzad3.zzb(((zzahh) zzk.second).zzb);
                }
                zzagn2.zza[i14] = (zzahh) zzk.second;
            } else {
                zzad2 = zzad3;
            }
            zzfb2.zzG(zzc);
            i31 = i30;
        } else {
            zzad2 = zzad3;
        }
        if (i31 == 1633889587) {
            str2 = MimeTypes.AUDIO_AC3;
        } else if (i31 == 1700998451) {
            str2 = MimeTypes.AUDIO_E_AC3;
        } else if (i31 == 1633889588) {
            str2 = MimeTypes.AUDIO_AC4;
        } else if (i31 == 1685353315) {
            str2 = MimeTypes.AUDIO_DTS;
        } else if (i31 == 1685353320 || i31 == 1685353324) {
            str2 = MimeTypes.AUDIO_DTS_HD;
        } else if (i31 == 1685353317) {
            str2 = MimeTypes.AUDIO_DTS_EXPRESS;
        } else if (i31 == 1685353336) {
            str2 = MimeTypes.AUDIO_DTS_X;
        } else if (i31 == 1935764850) {
            str2 = MimeTypes.AUDIO_AMR_NB;
        } else if (i31 == 1935767394) {
            str2 = MimeTypes.AUDIO_AMR_WB;
        } else {
            if (i31 != 1936684916) {
                if (i31 == 1953984371) {
                    str2 = MimeTypes.AUDIO_RAW;
                    i16 = 268435456;
                } else if (i31 != 1819304813) {
                    str2 = (i31 == 778924082 || i31 == 778924083) ? MimeTypes.AUDIO_MPEG : i31 == 1835557169 ? MimeTypes.AUDIO_MPEGH_MHA1 : i31 == 1835560241 ? MimeTypes.AUDIO_MPEGH_MHM1 : i31 == 1634492771 ? MimeTypes.AUDIO_ALAC : i31 == 1634492791 ? MimeTypes.AUDIO_ALAW : i31 == 1970037111 ? MimeTypes.AUDIO_MLAW : i31 == 1332770163 ? MimeTypes.AUDIO_OPUS : i31 == 1716281667 ? MimeTypes.AUDIO_FLAC : i31 == 1835823201 ? MimeTypes.AUDIO_TRUEHD : null;
                } else if (i16 != -1) {
                    str2 = MimeTypes.AUDIO_RAW;
                }
            }
            str2 = MimeTypes.AUDIO_RAW;
            i16 = 2;
        }
        String str6 = null;
        zzagl zzagl = null;
        List list = null;
        while (zzc - i25 < i26) {
            zzfb2.zzG(zzc);
            int zzf = zzfb.zzf();
            String str7 = "childAtomSize must be positive";
            zzabf.zzb(zzf > 0, str7);
            int zzf2 = zzfb.zzf();
            int i32 = i16;
            if (zzf2 == 1835557187) {
                int i33 = zzf - 13;
                byte[] bArr = new byte[i33];
                zzfb2.zzG(zzc + 13);
                zzfb2.zzC(bArr, 0, i33);
                list = zzfud.zzm(bArr);
                i20 = i18;
            } else {
                if (zzf2 == 1702061171) {
                    str3 = str6;
                    i23 = zzc;
                    i22 = -1;
                } else if (!z10 || zzf2 != 2002876005) {
                    str3 = str6;
                    if (zzf2 == 1684103987) {
                        zzfb2.zzG(zzc + 8);
                        zzagn2.zzb = zzaac.zzc(zzfb2, Integer.toString(i13), str5, zzad2);
                    } else if (zzf2 == 1684366131) {
                        zzfb2.zzG(zzc + 8);
                        zzagn2.zzb = zzaac.zzd(zzfb2, Integer.toString(i13), str5, zzad2);
                    } else if (zzf2 == 1684103988) {
                        zzfb2.zzG(zzc + 8);
                        String num = Integer.toString(i13);
                        int i34 = zzaaf.zza;
                        zzfb2.zzH(1);
                        zzak zzak = new zzak();
                        zzak.zzH(num);
                        zzak.zzS(MimeTypes.AUDIO_AC4);
                        zzak.zzw(2);
                        zzak.zzT(1 != ((zzfb.zzl() & 32) >> 5) ? 44100 : OpusUtil.SAMPLE_RATE);
                        zzak.zzB(zzad2);
                        zzak.zzK(str5);
                        zzagn2.zzb = zzak.zzY();
                    } else if (zzf2 == 1684892784) {
                        if (i18 > 0) {
                            i19 = i18;
                            i20 = i19;
                            str6 = str3;
                            i17 = 2;
                            zzc += zzf;
                            zzfb2 = zzfb;
                            i25 = i11;
                            i26 = i12;
                            i16 = i32;
                            i18 = i20;
                        } else {
                            throw zzcd.zza("Invalid sample rate for Dolby TrueHD MLP stream: " + i18, (Throwable) null);
                        }
                    } else if (zzf2 == 1684305011 || zzf2 == 1969517683) {
                        zzak zzak2 = new zzak();
                        zzak2.zzG(i27);
                        zzak2.zzS(str2);
                        zzak2.zzw(i17);
                        zzak2.zzT(i19);
                        zzak2.zzB(zzad2);
                        zzak2.zzK(str5);
                        zzagn2.zzb = zzak2.zzY();
                        i21 = i18;
                        str6 = str3;
                        zzc += zzf;
                        zzfb2 = zzfb;
                        i25 = i11;
                        i26 = i12;
                        i16 = i32;
                        i18 = i20;
                    } else if (zzf2 == 1682927731) {
                        int i35 = zzf - 8;
                        byte[] bArr2 = zza;
                        byte[] copyOf = Arrays.copyOf(bArr2, bArr2.length + i35);
                        zzfb2.zzG(zzc + 8);
                        zzfb2.zzC(copyOf, bArr2.length, i35);
                        list = zzabw.zzd(copyOf);
                        i20 = i18;
                        str6 = str3;
                    } else {
                        if (zzf2 == 1684425825) {
                            int i36 = zzf - 12;
                            byte[] bArr3 = new byte[(i36 + 4)];
                            bArr3[0] = 102;
                            bArr3[1] = 76;
                            bArr3[2] = 97;
                            bArr3[3] = 67;
                            zzfb2.zzG(zzc + 12);
                            zzfb2.zzC(bArr3, 4, i36);
                            zzm = zzfud.zzm(bArr3);
                        } else {
                            if (zzf2 == 1634492771) {
                                int i37 = zzf - 12;
                                byte[] bArr4 = new byte[i37];
                                zzfb2.zzG(zzc + 12);
                                zzfb2.zzC(bArr4, 0, i37);
                                int i38 = zzea.zza;
                                zzfb zzfb3 = new zzfb(bArr4);
                                zzfb3.zzG(9);
                                int zzl = zzfb3.zzl();
                                zzfb3.zzG(20);
                                Pair create = Pair.create(Integer.valueOf(zzfb3.zzo()), Integer.valueOf(zzl));
                                int intValue = ((Integer) create.first).intValue();
                                int intValue2 = ((Integer) create.second).intValue();
                                zzm = zzfud.zzm(bArr4);
                                i17 = intValue2;
                                i19 = intValue;
                            }
                            i21 = i18;
                            str6 = str3;
                            zzc += zzf;
                            zzfb2 = zzfb;
                            i25 = i11;
                            i26 = i12;
                            i16 = i32;
                            i18 = i20;
                        }
                        i20 = i18;
                        str6 = str3;
                        zzc += zzf;
                        zzfb2 = zzfb;
                        i25 = i11;
                        i26 = i12;
                        i16 = i32;
                        i18 = i20;
                    }
                    i21 = i18;
                    str6 = str3;
                    zzc += zzf;
                    zzfb2 = zzfb;
                    i25 = i11;
                    i26 = i12;
                    i16 = i32;
                    i18 = i20;
                } else {
                    int zzc2 = zzfb.zzc();
                    if (zzc2 >= zzc) {
                        i24 = zzc2;
                        str4 = null;
                        z11 = true;
                    } else {
                        i24 = zzc2;
                        str4 = null;
                        z11 = false;
                    }
                    zzabf.zzb(z11, str4);
                    i23 = i24;
                    while (true) {
                        if (i23 - zzc >= zzf) {
                            str3 = str6;
                            i23 = -1;
                            break;
                        }
                        zzfb2.zzG(i23);
                        int zzf3 = zzfb.zzf();
                        if (zzf3 > 0) {
                            str3 = str6;
                            z12 = true;
                        } else {
                            str3 = str6;
                            z12 = false;
                        }
                        zzabf.zzb(z12, str7);
                        String str8 = str7;
                        if (zzfb.zzf() == 1702061171) {
                            break;
                        }
                        i23 += zzf3;
                        str6 = str3;
                        str7 = str8;
                    }
                    i22 = -1;
                }
                if (i23 != i22) {
                    zzagl = zzm(zzfb2, i23);
                    String zzc3 = zzagl.zza;
                    byte[] zzd = zzagl.zzb;
                    if (zzd == null) {
                        i21 = i18;
                    } else if (MimeTypes.AUDIO_VORBIS.equals(zzc3)) {
                        zzfb zzfb4 = new zzfb(zzd);
                        zzfb4.zzH(1);
                        int i39 = 0;
                        while (zzfb4.zza() > 0 && zzfb4.zze() == 255) {
                            zzfb4.zzH(1);
                            i39 += 255;
                            zzfb zzfb5 = zzfb;
                        }
                        int zzl2 = i39 + zzfb4.zzl();
                        int i40 = 0;
                        while (true) {
                            i21 = i18;
                            if (zzfb4.zza() <= 0 || zzfb4.zze() != 255) {
                                int zzl3 = i40 + zzfb4.zzl();
                                byte[] bArr5 = new byte[zzl2];
                                int zzc4 = zzfb4.zzc();
                                System.arraycopy(zzd, zzc4, bArr5, 0, zzl2);
                                int i41 = zzc4 + zzl2 + zzl3;
                                int length = zzd.length - i41;
                                byte[] bArr6 = new byte[length];
                                System.arraycopy(zzd, i41, bArr6, 0, length);
                                list = zzfud.zzn(bArr5, bArr6);
                            } else {
                                zzfb4.zzH(1);
                                i40 += 255;
                                i18 = i21;
                            }
                        }
                        int zzl32 = i40 + zzfb4.zzl();
                        byte[] bArr52 = new byte[zzl2];
                        int zzc42 = zzfb4.zzc();
                        System.arraycopy(zzd, zzc42, bArr52, 0, zzl2);
                        int i412 = zzc42 + zzl2 + zzl32;
                        int length2 = zzd.length - i412;
                        byte[] bArr62 = new byte[length2];
                        System.arraycopy(zzd, i412, bArr62, 0, length2);
                        list = zzfud.zzn(bArr52, bArr62);
                    } else {
                        i20 = i18;
                        if (MimeTypes.AUDIO_AAC.equals(zzc3)) {
                            zzzy zza2 = zzzz.zza(zzd);
                            i19 = zza2.zza;
                            i17 = zza2.zzb;
                            str6 = zza2.zzc;
                        } else {
                            str6 = str3;
                        }
                        list = zzfud.zzm(zzd);
                        str2 = zzc3;
                        zzc += zzf;
                        zzfb2 = zzfb;
                        i25 = i11;
                        i26 = i12;
                        i16 = i32;
                        i18 = i20;
                    }
                    str2 = zzc3;
                    str6 = str3;
                    zzc += zzf;
                    zzfb2 = zzfb;
                    i25 = i11;
                    i26 = i12;
                    i16 = i32;
                    i18 = i20;
                }
                i21 = i18;
                str6 = str3;
                zzc += zzf;
                zzfb2 = zzfb;
                i25 = i11;
                i26 = i12;
                i16 = i32;
                i18 = i20;
            }
            zzc += zzf;
            zzfb2 = zzfb;
            i25 = i11;
            i26 = i12;
            i16 = i32;
            i18 = i20;
        }
        int i42 = i16;
        String str9 = str6;
        if (zzagn2.zzb == null && str2 != null) {
            zzak zzak3 = new zzak();
            zzak3.zzG(i27);
            zzak3.zzS(str2);
            zzak3.zzx(str9);
            zzak3.zzw(i17);
            zzak3.zzT(i19);
            zzak3.zzN(i42);
            zzak3.zzI(list);
            zzak3.zzB(zzad2);
            zzak3.zzK(str5);
            if (zzagl != null) {
                zzak3.zzv(zzfwl.zzc(zzagl.zzc));
                zzak3.zzO(zzfwl.zzc(zzagl.zzd));
            }
            zzagn2.zzb = zzak3.zzY();
        }
    }

    private static void zzp(zzfb zzfb, int i10, int i11, int i12, zzagn zzagn) {
        zzfb.zzG(i11 + 16);
        zzfb.zzw(0);
        String zzw = zzfb.zzw(0);
        if (zzw != null) {
            zzak zzak = new zzak();
            zzak.zzG(i12);
            zzak.zzS(zzw);
            zzagn.zzb = zzak.zzY();
        }
    }

    private static boolean zzq(long[] jArr, long j10, long j11, long j12) {
        int length = jArr.length;
        int i10 = length - 1;
        int max = Math.max(0, Math.min(4, i10));
        int max2 = Math.max(0, Math.min(length - 4, i10));
        if (jArr[0] > j11 || j11 >= jArr[max] || jArr[max2] >= j12 || j12 > j10) {
            return false;
        }
        return true;
    }

    private static boolean zzr(int i10) {
        return i10 != 1;
    }

    @Nullable
    private static byte[] zzs(zzfb zzfb, int i10, int i11) {
        int i12 = i10 + 8;
        while (i12 - i10 < i11) {
            zzfb.zzG(i12);
            int zzf = zzfb.zzf();
            if (zzfb.zzf() == 1886547818) {
                return Arrays.copyOfRange(zzfb.zzI(), i12, zzf + i12);
            }
            i12 += zzf;
        }
        return null;
    }
}
