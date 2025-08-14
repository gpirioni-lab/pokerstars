package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import java.io.IOException;

public final class zzacr implements zzabb {
    private final zzfb zza = new zzfb(12);
    private final zzacq zzb = new zzacq((zzacp) null);
    private int zzc;
    private zzabe zzd = new zzaaz();
    private zzacs zze;
    private long zzf = C.TIME_UNSET;
    /* access modifiers changed from: private */
    public zzacu[] zzg = new zzacu[0];
    private long zzh;
    @Nullable
    private zzacu zzi;
    private int zzj = -1;
    private long zzk = -1;
    private long zzl = -1;
    private int zzm;
    private boolean zzn;

    @Nullable
    private final zzacu zzf(int i10) {
        for (zzacu zzacu : this.zzg) {
            if (zzacu.zzg(i10)) {
                return zzacu;
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0033 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x030e  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0034  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zza(com.google.android.gms.internal.ads.zzabc r23, com.google.android.gms.internal.ads.zzabx r24) throws java.io.IOException {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            long r2 = r0.zzh
            r4 = -1
            r6 = 1
            r7 = 0
            int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r8 == 0) goto L_0x002e
            long r8 = r23.zzf()
            int r10 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r10 < 0) goto L_0x0028
            r10 = 262144(0x40000, double:1.295163E-318)
            long r10 = r10 + r8
            int r12 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r12 <= 0) goto L_0x001f
            goto L_0x0028
        L_0x001f:
            long r2 = r2 - r8
            r8 = r1
            com.google.android.gms.internal.ads.zzaar r8 = (com.google.android.gms.internal.ads.zzaar) r8
            int r3 = (int) r2
            r8.zzo(r3, r7)
            goto L_0x002e
        L_0x0028:
            r8 = r24
            r8.zza = r2
            r2 = 1
            goto L_0x002f
        L_0x002e:
            r2 = 0
        L_0x002f:
            r0.zzh = r4
            if (r2 == 0) goto L_0x0034
            return r6
        L_0x0034:
            int r2 = r0.zzc
            r3 = 12
            r8 = 0
            if (r2 == 0) goto L_0x03b2
            r9 = 1819436136(0x6c726468, float:1.1721368E27)
            r10 = 1414744396(0x5453494c, float:3.62987127E12)
            r11 = 2
            if (r2 == r6) goto L_0x0353
            r12 = 3
            if (r2 == r11) goto L_0x022e
            r9 = 6
            r11 = 1769369453(0x69766f6d, float:1.8620122E25)
            r13 = 4
            r16 = 8
            r14 = 16
            if (r2 == r12) goto L_0x0199
            r4 = 5
            r5 = 8
            if (r2 == r13) goto L_0x0169
            if (r2 == r4) goto L_0x00e7
            long r12 = r23.zzf()
            long r14 = r0.zzl
            int r2 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r2 < 0) goto L_0x0066
            r7 = -1
            goto L_0x00e6
        L_0x0066:
            com.google.android.gms.internal.ads.zzacu r2 = r0.zzi
            if (r2 == 0) goto L_0x0075
            boolean r1 = r2.zzh(r1)
            if (r1 != 0) goto L_0x0072
            goto L_0x00e6
        L_0x0072:
            r0.zzi = r8
            return r7
        L_0x0075:
            long r8 = r23.zzf()
            r12 = 1
            long r8 = r8 & r12
            int r2 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r2 != 0) goto L_0x0086
            r2 = r1
            com.google.android.gms.internal.ads.zzaar r2 = (com.google.android.gms.internal.ads.zzaar) r2
            r2.zzo(r6, r7)
        L_0x0086:
            com.google.android.gms.internal.ads.zzfb r2 = r0.zza
            byte[] r2 = r2.zzI()
            r4 = r1
            com.google.android.gms.internal.ads.zzaar r4 = (com.google.android.gms.internal.ads.zzaar) r4
            r4.zzm(r2, r7, r3, r7)
            com.google.android.gms.internal.ads.zzfb r2 = r0.zza
            r2.zzG(r7)
            com.google.android.gms.internal.ads.zzfb r2 = r0.zza
            int r2 = r2.zzh()
            if (r2 != r10) goto L_0x00b6
            com.google.android.gms.internal.ads.zzfb r2 = r0.zza
            r2.zzG(r5)
            com.google.android.gms.internal.ads.zzfb r2 = r0.zza
            int r2 = r2.zzh()
            if (r2 != r11) goto L_0x00ad
            goto L_0x00af
        L_0x00ad:
            r3 = 8
        L_0x00af:
            r4.zzo(r3, r7)
            r23.zzj()
            goto L_0x00e6
        L_0x00b6:
            com.google.android.gms.internal.ads.zzfb r3 = r0.zza
            int r3 = r3.zzh()
            r6 = 1263424842(0x4b4e554a, float:1.352225E7)
            if (r2 != r6) goto L_0x00cc
            long r1 = r23.zzf()
            long r3 = (long) r3
            long r1 = r1 + r3
            long r1 = r1 + r16
            r0.zzh = r1
            goto L_0x00e6
        L_0x00cc:
            r4.zzo(r5, r7)
            r23.zzj()
            com.google.android.gms.internal.ads.zzacu r2 = r0.zzf(r2)
            if (r2 != 0) goto L_0x00e1
            long r1 = r23.zzf()
            long r3 = (long) r3
            long r1 = r1 + r3
            r0.zzh = r1
            goto L_0x00e6
        L_0x00e1:
            r2.zze(r3)
            r0.zzi = r2
        L_0x00e6:
            return r7
        L_0x00e7:
            com.google.android.gms.internal.ads.zzfb r2 = new com.google.android.gms.internal.ads.zzfb
            int r3 = r0.zzm
            r2.<init>((int) r3)
            byte[] r3 = r2.zzI()
            int r4 = r0.zzm
            com.google.android.gms.internal.ads.zzaar r1 = (com.google.android.gms.internal.ads.zzaar) r1
            r1.zzn(r3, r7, r4, r7)
            int r1 = r2.zza()
            if (r1 >= r14) goto L_0x0102
            r18 = 0
            goto L_0x011e
        L_0x0102:
            int r1 = r2.zzc()
            r2.zzH(r5)
            int r3 = r2.zzh()
            long r3 = (long) r3
            long r10 = r0.zzk
            int r5 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r5 <= 0) goto L_0x0117
            r18 = 0
            goto L_0x011b
        L_0x0117:
            long r10 = r10 + r16
            r18 = r10
        L_0x011b:
            r2.zzG(r1)
        L_0x011e:
            int r1 = r2.zza()
            if (r1 < r14) goto L_0x0146
            int r1 = r2.zzh()
            int r3 = r2.zzh()
            int r4 = r2.zzh()
            long r4 = (long) r4
            long r4 = r4 + r18
            r2.zzh()
            com.google.android.gms.internal.ads.zzacu r1 = r0.zzf(r1)
            if (r1 == 0) goto L_0x011e
            r3 = r3 & r14
            if (r3 != r14) goto L_0x0142
            r1.zzb(r4)
        L_0x0142:
            r1.zzd()
            goto L_0x011e
        L_0x0146:
            com.google.android.gms.internal.ads.zzacu[] r1 = r0.zzg
            int r2 = r1.length
            r3 = 0
        L_0x014a:
            if (r3 >= r2) goto L_0x0154
            r4 = r1[r3]
            r4.zzc()
            int r3 = r3 + 1
            goto L_0x014a
        L_0x0154:
            r0.zzn = r6
            com.google.android.gms.internal.ads.zzabe r1 = r0.zzd
            com.google.android.gms.internal.ads.zzaco r2 = new com.google.android.gms.internal.ads.zzaco
            long r3 = r0.zzf
            r2.<init>(r0, r3)
            r1.zzN(r2)
            r0.zzc = r9
            long r1 = r0.zzk
            r0.zzh = r1
            return r7
        L_0x0169:
            com.google.android.gms.internal.ads.zzfb r2 = r0.zza
            byte[] r2 = r2.zzI()
            r3 = r1
            com.google.android.gms.internal.ads.zzaar r3 = (com.google.android.gms.internal.ads.zzaar) r3
            r3.zzn(r2, r7, r5, r7)
            com.google.android.gms.internal.ads.zzfb r2 = r0.zza
            r2.zzG(r7)
            com.google.android.gms.internal.ads.zzfb r2 = r0.zza
            int r2 = r2.zzh()
            com.google.android.gms.internal.ads.zzfb r3 = r0.zza
            int r3 = r3.zzh()
            r5 = 829973609(0x31786469, float:3.6145826E-9)
            if (r2 != r5) goto L_0x0190
            r0.zzc = r4
            r0.zzm = r3
            goto L_0x0198
        L_0x0190:
            long r1 = r23.zzf()
            long r3 = (long) r3
            long r1 = r1 + r3
            r0.zzh = r1
        L_0x0198:
            return r7
        L_0x0199:
            long r13 = r0.zzk
            int r8 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r8 == 0) goto L_0x01ab
            long r4 = r23.zzf()
            int r8 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r8 != 0) goto L_0x01a8
            goto L_0x01ab
        L_0x01a8:
            r0.zzh = r13
            return r7
        L_0x01ab:
            com.google.android.gms.internal.ads.zzfb r4 = r0.zza
            byte[] r4 = r4.zzI()
            r5 = r1
            com.google.android.gms.internal.ads.zzaar r5 = (com.google.android.gms.internal.ads.zzaar) r5
            r5.zzm(r4, r7, r3, r7)
            r23.zzj()
            com.google.android.gms.internal.ads.zzfb r4 = r0.zza
            r4.zzG(r7)
            com.google.android.gms.internal.ads.zzacq r4 = r0.zzb
            com.google.android.gms.internal.ads.zzfb r5 = r0.zza
            r4.zza(r5)
            com.google.android.gms.internal.ads.zzfb r4 = r0.zza
            int r4 = r4.zzh()
            com.google.android.gms.internal.ads.zzacq r5 = r0.zzb
            int r8 = r5.zza
            r12 = 1179011410(0x46464952, float:12690.33)
            if (r8 != r12) goto L_0x01db
            com.google.android.gms.internal.ads.zzaar r1 = (com.google.android.gms.internal.ads.zzaar) r1
            r1.zzo(r3, r7)
            return r7
        L_0x01db:
            if (r8 != r10) goto L_0x0221
            if (r4 == r11) goto L_0x01e0
            goto L_0x0221
        L_0x01e0:
            long r3 = r23.zzf()
            r0.zzk = r3
            int r5 = r5.zzb
            long r10 = (long) r5
            long r3 = r3 + r10
            long r3 = r3 + r16
            r0.zzl = r3
            boolean r5 = r0.zzn
            if (r5 != 0) goto L_0x0215
            com.google.android.gms.internal.ads.zzacs r5 = r0.zze
            r5.getClass()
            int r5 = r5.zzb
            r2 = 16
            r5 = r5 & r2
            if (r5 == r2) goto L_0x020f
            com.google.android.gms.internal.ads.zzabe r2 = r0.zzd
            com.google.android.gms.internal.ads.zzabz r3 = new com.google.android.gms.internal.ads.zzabz
            long r4 = r0.zzf
            r10 = 0
            r3.<init>(r4, r10)
            r2.zzN(r3)
            r0.zzn = r6
            goto L_0x0215
        L_0x020f:
            r2 = 4
            r0.zzc = r2
            r0.zzh = r3
            return r7
        L_0x0215:
            long r1 = r23.zzf()
            r3 = 12
            long r1 = r1 + r3
            r0.zzh = r1
            r0.zzc = r9
            return r7
        L_0x0221:
            long r1 = r23.zzf()
            int r3 = r5.zzb
            long r3 = (long) r3
            long r1 = r1 + r3
            long r1 = r1 + r16
            r0.zzh = r1
            return r7
        L_0x022e:
            int r2 = r0.zzj
            int r2 = r2 + -4
            com.google.android.gms.internal.ads.zzfb r3 = new com.google.android.gms.internal.ads.zzfb
            r3.<init>((int) r2)
            byte[] r4 = r3.zzI()
            com.google.android.gms.internal.ads.zzaar r1 = (com.google.android.gms.internal.ads.zzaar) r1
            r1.zzn(r4, r7, r2, r7)
            com.google.android.gms.internal.ads.zzacv r1 = com.google.android.gms.internal.ads.zzacv.zzc(r9, r3)
            int r2 = r1.zza()
            if (r2 != r9) goto L_0x0338
            java.lang.Class<com.google.android.gms.internal.ads.zzacs> r2 = com.google.android.gms.internal.ads.zzacs.class
            com.google.android.gms.internal.ads.zzacn r2 = r1.zzb(r2)
            com.google.android.gms.internal.ads.zzacs r2 = (com.google.android.gms.internal.ads.zzacs) r2
            if (r2 == 0) goto L_0x0330
            r0.zze = r2
            int r3 = r2.zzc
            long r3 = (long) r3
            int r2 = r2.zza
            long r9 = (long) r2
            long r3 = r3 * r9
            r0.zzf = r3
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.google.android.gms.internal.ads.zzfud r1 = r1.zza
            int r3 = r1.size()
            r4 = 0
            r14 = 0
        L_0x026d:
            if (r4 >= r3) goto L_0x031c
            java.lang.Object r5 = r1.get(r4)
            com.google.android.gms.internal.ads.zzacn r5 = (com.google.android.gms.internal.ads.zzacn) r5
            int r9 = r5.zza()
            r10 = 1819440243(0x6c727473, float:1.17243986E27)
            if (r9 != r10) goto L_0x0313
            com.google.android.gms.internal.ads.zzacv r5 = (com.google.android.gms.internal.ads.zzacv) r5
            int r9 = r14 + 1
            java.lang.Class<com.google.android.gms.internal.ads.zzact> r10 = com.google.android.gms.internal.ads.zzact.class
            com.google.android.gms.internal.ads.zzacn r10 = r5.zzb(r10)
            com.google.android.gms.internal.ads.zzact r10 = (com.google.android.gms.internal.ads.zzact) r10
            java.lang.Class<com.google.android.gms.internal.ads.zzacw> r13 = com.google.android.gms.internal.ads.zzacw.class
            com.google.android.gms.internal.ads.zzacn r13 = r5.zzb(r13)
            com.google.android.gms.internal.ads.zzacw r13 = (com.google.android.gms.internal.ads.zzacw) r13
            java.lang.String r15 = "AviExtractor"
            if (r10 != 0) goto L_0x029f
            java.lang.String r5 = "Missing Stream Header"
            com.google.android.gms.internal.ads.zzes.zzf(r15, r5)
        L_0x029b:
            r23 = r9
            goto L_0x030c
        L_0x029f:
            if (r13 != 0) goto L_0x02a7
            java.lang.String r5 = "Missing Stream Format"
            com.google.android.gms.internal.ads.zzes.zzf(r15, r5)
            goto L_0x029b
        L_0x02a7:
            int r15 = r10.zzd
            r23 = r9
            long r8 = (long) r15
            int r15 = r10.zzb
            long r11 = (long) r15
            int r15 = r10.zzc
            long r6 = (long) r15
            r15 = 1000000(0xf4240, double:4.940656E-318)
            long r18 = r11 * r15
            r16 = r8
            r20 = r6
            long r6 = com.google.android.gms.internal.ads.zzfk.zzq(r16, r18, r20)
            com.google.android.gms.internal.ads.zzam r8 = r13.zza
            com.google.android.gms.internal.ads.zzak r9 = r8.zzb()
            r9.zzG(r14)
            int r11 = r10.zze
            if (r11 == 0) goto L_0x02cf
            r9.zzL(r11)
        L_0x02cf:
            java.lang.Class<com.google.android.gms.internal.ads.zzacx> r11 = com.google.android.gms.internal.ads.zzacx.class
            com.google.android.gms.internal.ads.zzacn r5 = r5.zzb(r11)
            com.google.android.gms.internal.ads.zzacx r5 = (com.google.android.gms.internal.ads.zzacx) r5
            if (r5 == 0) goto L_0x02de
            java.lang.String r5 = r5.zza
            r9.zzJ(r5)
        L_0x02de:
            java.lang.String r5 = r8.zzm
            int r5 = com.google.android.gms.internal.ads.zzcc.zzb(r5)
            r8 = 1
            if (r5 == r8) goto L_0x02ee
            r8 = 2
            if (r5 != r8) goto L_0x02ec
            r15 = 2
            goto L_0x02ef
        L_0x02ec:
            r8 = 0
            goto L_0x030c
        L_0x02ee:
            r15 = r5
        L_0x02ef:
            com.google.android.gms.internal.ads.zzabe r5 = r0.zzd
            com.google.android.gms.internal.ads.zzace r5 = r5.zzv(r14, r15)
            com.google.android.gms.internal.ads.zzam r8 = r9.zzY()
            r5.zzk(r8)
            com.google.android.gms.internal.ads.zzacu r8 = new com.google.android.gms.internal.ads.zzacu
            int r9 = r10.zzd
            r13 = r8
            r16 = r6
            r18 = r9
            r19 = r5
            r13.<init>(r14, r15, r16, r18, r19)
            r0.zzf = r6
        L_0x030c:
            if (r8 == 0) goto L_0x0311
            r2.add(r8)
        L_0x0311:
            r14 = r23
        L_0x0313:
            int r4 = r4 + 1
            r6 = 1
            r7 = 0
            r8 = 0
            r11 = 2
            r12 = 3
            goto L_0x026d
        L_0x031c:
            r4 = 0
            com.google.android.gms.internal.ads.zzacu[] r1 = new com.google.android.gms.internal.ads.zzacu[r4]
            java.lang.Object[] r1 = r2.toArray(r1)
            com.google.android.gms.internal.ads.zzacu[] r1 = (com.google.android.gms.internal.ads.zzacu[]) r1
            r0.zzg = r1
            com.google.android.gms.internal.ads.zzabe r1 = r0.zzd
            r1.zzC()
            r1 = 3
            r0.zzc = r1
            return r4
        L_0x0330:
            java.lang.String r1 = "AviHeader not found"
            r2 = 0
            com.google.android.gms.internal.ads.zzcd r1 = com.google.android.gms.internal.ads.zzcd.zza(r1, r2)
            throw r1
        L_0x0338:
            r2 = r8
            int r1 = r1.zza()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Unexpected header list type "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            com.google.android.gms.internal.ads.zzcd r1 = com.google.android.gms.internal.ads.zzcd.zza(r1, r2)
            throw r1
        L_0x0353:
            com.google.android.gms.internal.ads.zzfb r2 = r0.zza
            byte[] r2 = r2.zzI()
            com.google.android.gms.internal.ads.zzaar r1 = (com.google.android.gms.internal.ads.zzaar) r1
            r4 = 0
            r1.zzn(r2, r4, r3, r4)
            com.google.android.gms.internal.ads.zzfb r1 = r0.zza
            r1.zzG(r4)
            com.google.android.gms.internal.ads.zzacq r1 = r0.zzb
            com.google.android.gms.internal.ads.zzfb r2 = r0.zza
            r1.zza(r2)
            int r3 = r1.zza
            if (r3 != r10) goto L_0x039b
            int r2 = r2.zzh()
            r1.zzc = r2
            com.google.android.gms.internal.ads.zzacq r1 = r0.zzb
            int r2 = r1.zzc
            if (r2 != r9) goto L_0x0384
            int r1 = r1.zzb
            r0.zzj = r1
            r1 = 2
            r0.zzc = r1
            r1 = 0
            return r1
        L_0x0384:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "hdrl expected, found: "
            r1.append(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.google.android.gms.internal.ads.zzcd r1 = com.google.android.gms.internal.ads.zzcd.zza(r1, r2)
            throw r1
        L_0x039b:
            r2 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = "LIST expected, found: "
            r1.append(r4)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            com.google.android.gms.internal.ads.zzcd r1 = com.google.android.gms.internal.ads.zzcd.zza(r1, r2)
            throw r1
        L_0x03b2:
            r2 = r8
            boolean r4 = r22.zzd(r23)
            if (r4 == 0) goto L_0x03c3
            com.google.android.gms.internal.ads.zzaar r1 = (com.google.android.gms.internal.ads.zzaar) r1
            r2 = 0
            r1.zzo(r3, r2)
            r1 = 1
            r0.zzc = r1
            return r2
        L_0x03c3:
            java.lang.String r1 = "AVI Header List not found"
            com.google.android.gms.internal.ads.zzcd r1 = com.google.android.gms.internal.ads.zzcd.zza(r1, r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzacr.zza(com.google.android.gms.internal.ads.zzabc, com.google.android.gms.internal.ads.zzabx):int");
    }

    public final void zzb(zzabe zzabe) {
        this.zzc = 0;
        this.zzd = zzabe;
        this.zzh = -1;
    }

    public final void zzc(long j10, long j11) {
        int i10;
        this.zzh = -1;
        this.zzi = null;
        for (zzacu zzf2 : this.zzg) {
            zzf2.zzf(j10);
        }
        if (j10 != 0) {
            i10 = 6;
        } else if (this.zzg.length == 0) {
            this.zzc = 0;
            return;
        } else {
            i10 = 3;
        }
        this.zzc = i10;
    }

    public final boolean zzd(zzabc zzabc) throws IOException {
        ((zzaar) zzabc).zzm(this.zza.zzI(), 0, 12, false);
        this.zza.zzG(0);
        if (this.zza.zzh() != 1179011410) {
            return false;
        }
        this.zza.zzH(4);
        if (this.zza.zzh() == 541677121) {
            return true;
        }
        return false;
    }
}
