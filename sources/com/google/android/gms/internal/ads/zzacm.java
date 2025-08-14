package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;

public final class zzacm implements zzabb {
    public static final zzabi zza = zzacl.zza;
    private static final int[] zzb = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final int[] zzc;
    private static final byte[] zzd;
    private static final byte[] zze;
    private static final int zzf;
    private final byte[] zzg;
    private boolean zzh;
    private long zzi;
    private int zzj;
    private int zzk;
    private boolean zzl;
    private int zzm;
    private int zzn;
    private long zzo;
    private zzabe zzp;
    private zzace zzq;
    private zzaca zzr;
    private boolean zzs;

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        zzc = iArr;
        int i10 = zzfk.zza;
        Charset charset = zzfqu.zzc;
        zzd = "#!AMR\n".getBytes(charset);
        zze = "#!AMR-WB\n".getBytes(charset);
        zzf = iArr[8];
    }

    public zzacm() {
        this(0);
    }

    public zzacm(int i10) {
        this.zzg = new byte[1];
        this.zzm = -1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x003a A[Catch:{ EOFException -> 0x00b5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x003f A[Catch:{ EOFException -> 0x00b5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0050  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int zze(com.google.android.gms.internal.ads.zzabc r12) throws java.io.IOException {
        /*
            r11 = this;
            int r0 = r11.zzk
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x0008
            goto L_0x0055
        L_0x0008:
            r12.zzj()     // Catch:{ EOFException -> 0x00b5 }
            byte[] r0 = r11.zzg     // Catch:{ EOFException -> 0x00b5 }
            r4 = r12
            com.google.android.gms.internal.ads.zzaar r4 = (com.google.android.gms.internal.ads.zzaar) r4     // Catch:{ EOFException -> 0x00b5 }
            r4.zzm(r0, r3, r2, r3)     // Catch:{ EOFException -> 0x00b5 }
            byte[] r0 = r11.zzg     // Catch:{ EOFException -> 0x00b5 }
            byte r0 = r0[r3]     // Catch:{ EOFException -> 0x00b5 }
            r4 = r0 & 131(0x83, float:1.84E-43)
            r5 = 0
            if (r4 > 0) goto L_0x009f
            int r0 = r0 >> 3
            boolean r4 = r11.zzh     // Catch:{ EOFException -> 0x00b5 }
            r0 = r0 & 15
            if (r4 == 0) goto L_0x002d
            r6 = 10
            if (r0 < r6) goto L_0x0038
            r6 = 13
            if (r0 <= r6) goto L_0x002d
            goto L_0x0038
        L_0x002d:
            if (r4 != 0) goto L_0x007a
            r6 = 12
            if (r0 < r6) goto L_0x0038
            r6 = 14
            if (r0 > r6) goto L_0x0038
            goto L_0x007a
        L_0x0038:
            if (r4 == 0) goto L_0x003f
            int[] r4 = zzc     // Catch:{ EOFException -> 0x00b5 }
            r0 = r4[r0]     // Catch:{ EOFException -> 0x00b5 }
            goto L_0x0043
        L_0x003f:
            int[] r4 = zzb     // Catch:{ EOFException -> 0x00b5 }
            r0 = r4[r0]     // Catch:{ EOFException -> 0x00b5 }
        L_0x0043:
            r11.zzj = r0     // Catch:{ EOFException -> 0x00b5 }
            r11.zzk = r0
            int r4 = r11.zzm
            if (r4 != r1) goto L_0x004e
            r11.zzm = r0
            r4 = r0
        L_0x004e:
            if (r4 != r0) goto L_0x0055
            int r4 = r11.zzn
            int r4 = r4 + r2
            r11.zzn = r4
        L_0x0055:
            com.google.android.gms.internal.ads.zzace r4 = r11.zzq
            int r12 = com.google.android.gms.internal.ads.zzacc.zza(r4, r12, r0, r2)
            if (r12 != r1) goto L_0x005e
            return r1
        L_0x005e:
            int r0 = r11.zzk
            int r0 = r0 - r12
            r11.zzk = r0
            if (r0 <= 0) goto L_0x0066
            return r3
        L_0x0066:
            com.google.android.gms.internal.ads.zzace r4 = r11.zzq
            long r5 = r11.zzi
            r7 = 1
            int r8 = r11.zzj
            r9 = 0
            r10 = 0
            r4.zzs(r5, r7, r8, r9, r10)
            long r0 = r11.zzi
            r4 = 20000(0x4e20, double:9.8813E-320)
            long r0 = r0 + r4
            r11.zzi = r0
            return r3
        L_0x007a:
            java.lang.String r12 = "WB"
            java.lang.String r3 = "NB"
            if (r2 == r4) goto L_0x0081
            r12 = r3
        L_0x0081:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ EOFException -> 0x00b5 }
            r2.<init>()     // Catch:{ EOFException -> 0x00b5 }
            java.lang.String r3 = "Illegal AMR "
            r2.append(r3)     // Catch:{ EOFException -> 0x00b5 }
            r2.append(r12)     // Catch:{ EOFException -> 0x00b5 }
            java.lang.String r12 = " frame type "
            r2.append(r12)     // Catch:{ EOFException -> 0x00b5 }
            r2.append(r0)     // Catch:{ EOFException -> 0x00b5 }
            java.lang.String r12 = r2.toString()     // Catch:{ EOFException -> 0x00b5 }
            com.google.android.gms.internal.ads.zzcd r12 = com.google.android.gms.internal.ads.zzcd.zza(r12, r5)     // Catch:{ EOFException -> 0x00b5 }
            throw r12     // Catch:{ EOFException -> 0x00b5 }
        L_0x009f:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ EOFException -> 0x00b5 }
            r12.<init>()     // Catch:{ EOFException -> 0x00b5 }
            java.lang.String r2 = "Invalid padding bits for frame header "
            r12.append(r2)     // Catch:{ EOFException -> 0x00b5 }
            r12.append(r0)     // Catch:{ EOFException -> 0x00b5 }
            java.lang.String r12 = r12.toString()     // Catch:{ EOFException -> 0x00b5 }
            com.google.android.gms.internal.ads.zzcd r12 = com.google.android.gms.internal.ads.zzcd.zza(r12, r5)     // Catch:{ EOFException -> 0x00b5 }
            throw r12     // Catch:{ EOFException -> 0x00b5 }
        L_0x00b5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzacm.zze(com.google.android.gms.internal.ads.zzabc):int");
    }

    private static boolean zzf(zzabc zzabc, byte[] bArr) throws IOException {
        zzabc.zzj();
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        ((zzaar) zzabc).zzm(bArr2, 0, length, false);
        return Arrays.equals(bArr2, bArr);
    }

    private final boolean zzg(zzabc zzabc) throws IOException {
        byte[] bArr = zzd;
        if (zzf(zzabc, bArr)) {
            this.zzh = false;
            ((zzaar) zzabc).zzo(bArr.length, false);
            return true;
        }
        byte[] bArr2 = zze;
        if (!zzf(zzabc, bArr2)) {
            return false;
        }
        this.zzh = true;
        ((zzaar) zzabc).zzo(bArr2.length, false);
        return true;
    }

    public final int zza(zzabc zzabc, zzabx zzabx) throws IOException {
        String str;
        int i10;
        zzdy.zzb(this.zzq);
        int i11 = zzfk.zza;
        if (zzabc.zzf() != 0 || zzg(zzabc)) {
            if (!this.zzs) {
                this.zzs = true;
                boolean z10 = this.zzh;
                if (true != z10) {
                    str = MimeTypes.AUDIO_AMR_NB;
                } else {
                    str = MimeTypes.AUDIO_AMR_WB;
                }
                if (true != z10) {
                    i10 = 8000;
                } else {
                    i10 = AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
                }
                zzace zzace = this.zzq;
                zzak zzak = new zzak();
                zzak.zzS(str);
                zzak.zzL(zzf);
                zzak.zzw(1);
                zzak.zzT(i10);
                zzace.zzk(zzak.zzY());
            }
            int zze2 = zze(zzabc);
            if (this.zzl) {
                return zze2;
            }
            zzabz zzabz = new zzabz(C.TIME_UNSET, 0);
            this.zzr = zzabz;
            this.zzp.zzN(zzabz);
            this.zzl = true;
            return zze2;
        }
        throw zzcd.zza("Could not find AMR header.", (Throwable) null);
    }

    public final void zzb(zzabe zzabe) {
        this.zzp = zzabe;
        this.zzq = zzabe.zzv(0, 1);
        zzabe.zzC();
    }

    public final void zzc(long j10, long j11) {
        this.zzi = 0;
        this.zzj = 0;
        this.zzk = 0;
        this.zzo = 0;
    }

    public final boolean zzd(zzabc zzabc) throws IOException {
        return zzg(zzabc);
    }
}
