package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.util.MimeTypes;
import com.urbanairship.remotedata.RemoteData;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

final class zzuv implements zztq, zzabe, zzxz, zzye, zzvh {
    /* access modifiers changed from: private */
    public static final Map zzb;
    /* access modifiers changed from: private */
    public static final zzam zzc;
    private boolean zzA;
    private int zzB;
    private boolean zzC;
    private boolean zzD;
    private int zzE;
    private boolean zzF;
    private long zzG;
    private long zzH;
    private boolean zzI;
    private int zzJ;
    private boolean zzK;
    private boolean zzL;
    private final zzxy zzM;
    private final zzxu zzN;
    private final Uri zzd;
    private final zzgi zze;
    private final zzqz zzf;
    private final zzub zzg;
    private final zzqt zzh;
    private final zzur zzi;
    /* access modifiers changed from: private */
    public final long zzj;
    private final zzyh zzk = new zzyh("ProgressiveMediaPeriod");
    private final zzul zzl;
    private final zzeb zzm;
    private final Runnable zzn;
    /* access modifiers changed from: private */
    public final Runnable zzo;
    /* access modifiers changed from: private */
    public final Handler zzp;
    @Nullable
    private zztp zzq;
    /* access modifiers changed from: private */
    @Nullable
    public zzaeb zzr;
    private zzvi[] zzs;
    private zzut[] zzt;
    private boolean zzu;
    private boolean zzv;
    private boolean zzw;
    private zzuu zzx;
    private zzaca zzy;
    private long zzz;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_NAME, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        zzb = Collections.unmodifiableMap(hashMap);
        zzak zzak = new zzak();
        zzak.zzH("icy");
        zzak.zzS(MimeTypes.APPLICATION_ICY);
        zzc = zzak.zzY();
    }

    public zzuv(Uri uri, zzgi zzgi, zzul zzul, zzqz zzqz, zzqt zzqt, zzxy zzxy, zzub zzub, zzur zzur, zzxu zzxu, @Nullable String str, int i10) {
        this.zzd = uri;
        this.zze = zzgi;
        this.zzf = zzqz;
        this.zzh = zzqt;
        this.zzM = zzxy;
        this.zzg = zzub;
        this.zzi = zzur;
        this.zzN = zzxu;
        this.zzj = (long) i10;
        this.zzl = zzul;
        this.zzm = new zzeb(zzdz.zza);
        this.zzn = new zzum(this);
        this.zzo = new zzun(this);
        this.zzp = zzfk.zzu((Handler.Callback) null);
        this.zzt = new zzut[0];
        this.zzs = new zzvi[0];
        this.zzH = C.TIME_UNSET;
        this.zzz = C.TIME_UNSET;
        this.zzB = 1;
    }

    private final int zzP() {
        int i10 = 0;
        for (zzvi zzc2 : this.zzs) {
            i10 += zzc2.zzc();
        }
        return i10;
    }

    /* access modifiers changed from: private */
    public final long zzQ(boolean z10) {
        int i10 = 0;
        long j10 = Long.MIN_VALUE;
        while (true) {
            zzvi[] zzviArr = this.zzs;
            if (i10 >= zzviArr.length) {
                return j10;
            }
            if (!z10) {
                zzuu zzuu = this.zzx;
                zzuu.getClass();
                if (!zzuu.zzc[i10]) {
                    i10++;
                }
            }
            j10 = Math.max(j10, zzviArr[i10].zzg());
            i10++;
        }
    }

    private final zzace zzR(zzut zzut) {
        int length = this.zzs.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (zzut.equals(this.zzt[i10])) {
                return this.zzs[i10];
            }
        }
        zzvi zzvi = new zzvi(this.zzN, this.zzf, this.zzh);
        zzvi.zzu(this);
        int i11 = length + 1;
        zzut[] zzutArr = (zzut[]) Arrays.copyOf(this.zzt, i11);
        zzutArr[length] = zzut;
        int i12 = zzfk.zza;
        this.zzt = zzutArr;
        zzvi[] zzviArr = (zzvi[]) Arrays.copyOf(this.zzs, i11);
        zzviArr[length] = zzvi;
        this.zzs = zzviArr;
        return zzvi;
    }

    private final void zzS() {
        zzdy.zzf(this.zzv);
        this.zzx.getClass();
        this.zzy.getClass();
    }

    /* access modifiers changed from: private */
    public final void zzT() {
        boolean z10;
        int i10;
        zzbz zzbz;
        if (!this.zzL && !this.zzv && this.zzu && this.zzy != null) {
            zzvi[] zzviArr = this.zzs;
            int length = zzviArr.length;
            int i11 = 0;
            while (i11 < length) {
                if (zzviArr[i11].zzh() != null) {
                    i11++;
                } else {
                    return;
                }
            }
            this.zzm.zzc();
            int length2 = this.zzs.length;
            zzcy[] zzcyArr = new zzcy[length2];
            boolean[] zArr = new boolean[length2];
            for (int i12 = 0; i12 < length2; i12++) {
                zzam zzh2 = this.zzs[i12].zzh();
                zzh2.getClass();
                String str = zzh2.zzm;
                boolean zzf2 = zzcc.zzf(str);
                if (zzf2 || zzcc.zzg(str)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zArr[i12] = z10;
                this.zzw = z10 | this.zzw;
                zzaeb zzaeb = this.zzr;
                if (zzaeb != null) {
                    if (zzf2 || this.zzt[i12].zzb) {
                        zzbz zzbz2 = zzh2.zzk;
                        if (zzbz2 == null) {
                            zzbz = new zzbz(C.TIME_UNSET, zzaeb);
                        } else {
                            zzbz = zzbz2.zzc(zzaeb);
                        }
                        zzak zzb2 = zzh2.zzb();
                        zzb2.zzM(zzbz);
                        zzh2 = zzb2.zzY();
                    }
                    if (zzf2 && zzh2.zzg == -1 && zzh2.zzh == -1 && (i10 = zzaeb.zza) != -1) {
                        zzak zzb3 = zzh2.zzb();
                        zzb3.zzv(i10);
                        zzh2 = zzb3.zzY();
                    }
                }
                zzam zzc2 = zzh2.zzc(this.zzf.zza(zzh2));
                zzcyArr[i12] = new zzcy(Integer.toString(i12), zzc2);
            }
            this.zzx = new zzuu(new zzvs(zzcyArr), zArr);
            this.zzv = true;
            zztp zztp = this.zzq;
            zztp.getClass();
            zztp.zzi(this);
        }
    }

    private final void zzU(int i10) {
        zzS();
        zzuu zzuu = this.zzx;
        boolean[] zArr = zzuu.zzd;
        if (!zArr[i10]) {
            zzam zzb2 = zzuu.zza.zzb(i10).zzb(0);
            this.zzg.zzc(new zzto(1, zzcc.zzb(zzb2.zzm), zzb2, 0, (Object) null, zzfk.zzr(this.zzG), C.TIME_UNSET));
            zArr[i10] = true;
        }
    }

    private final void zzV(int i10) {
        zzS();
        boolean[] zArr = this.zzx.zzb;
        if (this.zzI && zArr[i10] && !this.zzs[i10].zzx(false)) {
            this.zzH = 0;
            this.zzI = false;
            this.zzD = true;
            this.zzG = 0;
            this.zzJ = 0;
            for (zzvi zzp2 : this.zzs) {
                zzp2.zzp(false);
            }
            zztp zztp = this.zzq;
            zztp.getClass();
            zztp.zzg(this);
        }
    }

    private final void zzW() {
        zzuq zzuq = new zzuq(this, this.zzd, this.zze, this.zzl, this, this.zzm);
        if (this.zzv) {
            zzdy.zzf(zzX());
            long j10 = this.zzz;
            if (j10 == C.TIME_UNSET || this.zzH <= j10) {
                zzaca zzaca = this.zzy;
                zzaca.getClass();
                zzuq.zzf(zzuq, zzaca.zzg(this.zzH).zza.zzc, this.zzH);
                for (zzvi zzt2 : this.zzs) {
                    zzt2.zzt(this.zzH);
                }
                this.zzH = C.TIME_UNSET;
            } else {
                this.zzK = true;
                this.zzH = C.TIME_UNSET;
                return;
            }
        }
        this.zzJ = zzP();
        long zza = this.zzk.zza(zzuq, this, zzxy.zza(this.zzB));
        zzgn zzd2 = zzuq.zzl;
        this.zzg.zzg(new zztj(zzuq.zzb, zzd2, zzd2.zza, Collections.emptyMap(), zza, 0, 0), new zzto(1, -1, (zzam) null, 0, (Object) null, zzfk.zzr(zzuq.zzk), zzfk.zzr(this.zzz)));
    }

    private final boolean zzX() {
        return this.zzH != C.TIME_UNSET;
    }

    private final boolean zzY() {
        return this.zzD || zzX();
    }

    public final void zzC() {
        this.zzu = true;
        this.zzp.post(this.zzn);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzD() {
        if (!this.zzL) {
            zztp zztp = this.zzq;
            zztp.getClass();
            zztp.zzg(this);
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzE() {
        this.zzF = true;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzF(zzaca zzaca) {
        zzaca zzaca2;
        if (this.zzr == null) {
            zzaca2 = zzaca;
        } else {
            zzaca2 = new zzabz(C.TIME_UNSET, 0);
        }
        this.zzy = zzaca2;
        this.zzz = zzaca.zze();
        boolean z10 = false;
        int i10 = 1;
        if (!this.zzF && zzaca.zze() == C.TIME_UNSET) {
            z10 = true;
        }
        this.zzA = z10;
        if (true == z10) {
            i10 = 7;
        }
        this.zzB = i10;
        this.zzi.zza(this.zzz, zzaca.zzh(), this.zzA);
        if (!this.zzv) {
            zzT();
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzG() throws IOException {
        this.zzk.zzi(zzxy.zza(this.zzB));
    }

    /* access modifiers changed from: package-private */
    public final void zzH(int i10) throws IOException {
        this.zzs[i10].zzm();
        zzG();
    }

    public final /* bridge */ /* synthetic */ void zzI(zzyd zzyd, long j10, long j11, boolean z10) {
        zzuq zzuq = (zzuq) zzyd;
        zzhj zze2 = zzuq.zzd;
        zztj zztj = new zztj(zzuq.zzb, zzuq.zzl, zze2.zzh(), zze2.zzi(), j10, j11, zze2.zzg());
        long unused = zzuq.zzb;
        this.zzg.zzd(zztj, new zzto(1, -1, (zzam) null, 0, (Object) null, zzfk.zzr(zzuq.zzk), zzfk.zzr(this.zzz)));
        if (!z10) {
            for (zzvi zzp2 : this.zzs) {
                zzp2.zzp(false);
            }
            if (this.zzE > 0) {
                zztp zztp = this.zzq;
                zztp.getClass();
                zztp.zzg(this);
            }
        }
    }

    public final /* bridge */ /* synthetic */ void zzJ(zzyd zzyd, long j10, long j11) {
        zzaca zzaca;
        long j12;
        if (this.zzz == C.TIME_UNSET && (zzaca = this.zzy) != null) {
            boolean zzh2 = zzaca.zzh();
            long zzQ = zzQ(true);
            if (zzQ == Long.MIN_VALUE) {
                j12 = 0;
            } else {
                j12 = zzQ + RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS;
            }
            this.zzz = j12;
            this.zzi.zza(j12, zzh2, this.zzA);
        }
        zzuq zzuq = (zzuq) zzyd;
        zzhj zze2 = zzuq.zzd;
        long zzb2 = zzuq.zzb;
        zzgn zzd2 = zzuq.zzl;
        Uri zzh3 = zze2.zzh();
        Map zzi2 = zze2.zzi();
        long zzg2 = zze2.zzg();
        zztj zztj = r4;
        zztj zztj2 = new zztj(zzb2, zzd2, zzh3, zzi2, j10, j11, zzg2);
        long unused = zzuq.zzb;
        this.zzg.zze(zztj, new zzto(1, -1, (zzam) null, 0, (Object) null, zzfk.zzr(zzuq.zzk), zzfk.zzr(this.zzz)));
        this.zzK = true;
        zztp zztp = this.zzq;
        zztp.getClass();
        zztp.zzg(this);
    }

    public final void zzK() {
        for (zzvi zzo2 : this.zzs) {
            zzo2.zzo();
        }
        this.zzl.zze();
    }

    public final void zzL(zzam zzam) {
        this.zzp.post(this.zzn);
    }

    public final void zzM() {
        if (this.zzv) {
            for (zzvi zzn2 : this.zzs) {
                zzn2.zzn();
            }
        }
        this.zzk.zzj(this);
        this.zzp.removeCallbacksAndMessages((Object) null);
        this.zzq = null;
        this.zzL = true;
    }

    public final void zzN(zzaca zzaca) {
        this.zzp.post(new zzup(this, zzaca));
    }

    /* access modifiers changed from: package-private */
    public final boolean zzO(int i10) {
        return !zzY() && this.zzs[i10].zzx(this.zzK);
    }

    public final long zza(long j10, zzlr zzlr) {
        boolean z10;
        long j11 = j10;
        zzlr zzlr2 = zzlr;
        zzS();
        if (!this.zzy.zzh()) {
            return 0;
        }
        zzaby zzg2 = this.zzy.zzg(j11);
        long j12 = zzg2.zza.zzb;
        long j13 = zzg2.zzb.zzb;
        long j14 = zzlr2.zzf;
        if (j14 == 0) {
            if (zzlr2.zzg == 0) {
                return j11;
            }
            j14 = 0;
        }
        int i10 = zzfk.zza;
        long j15 = j11 - j14;
        long j16 = zzlr2.zzg;
        long j17 = j11 + j16;
        long j18 = j11 ^ j17;
        long j19 = j16 ^ j17;
        if (((j14 ^ j11) & (j11 ^ j15)) < 0) {
            j15 = Long.MIN_VALUE;
        }
        if ((j18 & j19) < 0) {
            j17 = Long.MAX_VALUE;
        }
        boolean z11 = true;
        if (j15 > j12 || j12 > j17) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (j15 > j13 || j13 > j17) {
            z11 = false;
        }
        if (z10 && z11) {
            if (Math.abs(j12 - j11) > Math.abs(j13 - j11)) {
                return j13;
            }
        } else if (!z10) {
            if (z11) {
                return j13;
            }
            return j15;
        }
        return j12;
    }

    public final long zzb() {
        long j10;
        zzS();
        if (this.zzK || this.zzE == 0) {
            return Long.MIN_VALUE;
        }
        if (zzX()) {
            return this.zzH;
        }
        if (this.zzw) {
            int length = this.zzs.length;
            j10 = Long.MAX_VALUE;
            for (int i10 = 0; i10 < length; i10++) {
                zzuu zzuu = this.zzx;
                if (zzuu.zzb[i10] && zzuu.zzc[i10] && !this.zzs[i10].zzw()) {
                    j10 = Math.min(j10, this.zzs[i10].zzg());
                }
            }
        } else {
            j10 = Long.MAX_VALUE;
        }
        if (j10 == Long.MAX_VALUE) {
            j10 = zzQ(false);
        }
        if (j10 == Long.MIN_VALUE) {
            return this.zzG;
        }
        return j10;
    }

    public final long zzc() {
        return zzb();
    }

    public final long zzd() {
        if (!this.zzD) {
            return C.TIME_UNSET;
        }
        if (!this.zzK && zzP() <= this.zzJ) {
            return C.TIME_UNSET;
        }
        this.zzD = false;
        return this.zzG;
    }

    public final long zze(long j10) {
        zzS();
        boolean[] zArr = this.zzx.zzb;
        if (true != this.zzy.zzh()) {
            j10 = 0;
        }
        this.zzD = false;
        this.zzG = j10;
        if (zzX()) {
            this.zzH = j10;
            return j10;
        }
        if (this.zzB != 7) {
            int length = this.zzs.length;
            int i10 = 0;
            while (i10 < length) {
                if (this.zzs[i10].zzy(j10, false) || (!zArr[i10] && this.zzw)) {
                    i10++;
                }
            }
            return j10;
        }
        this.zzI = false;
        this.zzH = j10;
        this.zzK = false;
        zzyh zzyh = this.zzk;
        if (zzyh.zzl()) {
            for (zzvi zzj2 : this.zzs) {
                zzj2.zzj();
            }
            this.zzk.zzg();
        } else {
            zzyh.zzh();
            for (zzvi zzp2 : this.zzs) {
                zzp2.zzp(false);
            }
        }
        return j10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003c, code lost:
        if (r2 == 0) goto L_0x0043;
     */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00d2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long zzf(com.google.android.gms.internal.ads.zzxf[] r8, boolean[] r9, com.google.android.gms.internal.ads.zzvj[] r10, boolean[] r11, long r12) {
        /*
            r7 = this;
            r7.zzS()
            com.google.android.gms.internal.ads.zzuu r0 = r7.zzx
            com.google.android.gms.internal.ads.zzvs r1 = r0.zza
            boolean[] r0 = r0.zzc
            int r2 = r7.zzE
            r3 = 0
            r4 = 0
        L_0x000d:
            int r5 = r8.length
            if (r4 >= r5) goto L_0x0035
            r5 = r10[r4]
            if (r5 == 0) goto L_0x0032
            r6 = r8[r4]
            if (r6 == 0) goto L_0x001c
            boolean r6 = r9[r4]
            if (r6 != 0) goto L_0x0032
        L_0x001c:
            com.google.android.gms.internal.ads.zzus r5 = (com.google.android.gms.internal.ads.zzus) r5
            int r5 = r5.zzb
            boolean r6 = r0[r5]
            com.google.android.gms.internal.ads.zzdy.zzf(r6)
            int r6 = r7.zzE
            int r6 = r6 + -1
            r7.zzE = r6
            r0[r5] = r3
            r5 = 0
            r10[r4] = r5
        L_0x0032:
            int r4 = r4 + 1
            goto L_0x000d
        L_0x0035:
            boolean r9 = r7.zzC
            r4 = 0
            r6 = 1
            if (r9 == 0) goto L_0x003f
            if (r2 != 0) goto L_0x0046
            goto L_0x0043
        L_0x003f:
            int r9 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r9 == 0) goto L_0x0045
        L_0x0043:
            r9 = 1
            goto L_0x0047
        L_0x0045:
            r12 = r4
        L_0x0046:
            r9 = 0
        L_0x0047:
            r2 = 0
        L_0x0048:
            int r4 = r8.length
            if (r2 >= r4) goto L_0x00a1
            r4 = r10[r2]
            if (r4 != 0) goto L_0x009e
            r4 = r8[r2]
            if (r4 == 0) goto L_0x009e
            int r5 = r4.zzc()
            if (r5 != r6) goto L_0x005b
            r5 = 1
            goto L_0x005c
        L_0x005b:
            r5 = 0
        L_0x005c:
            com.google.android.gms.internal.ads.zzdy.zzf(r5)
            int r5 = r4.zza(r3)
            if (r5 != 0) goto L_0x0067
            r5 = 1
            goto L_0x0068
        L_0x0067:
            r5 = 0
        L_0x0068:
            com.google.android.gms.internal.ads.zzdy.zzf(r5)
            com.google.android.gms.internal.ads.zzcy r4 = r4.zze()
            int r4 = r1.zza(r4)
            boolean r5 = r0[r4]
            r5 = r5 ^ r6
            com.google.android.gms.internal.ads.zzdy.zzf(r5)
            int r5 = r7.zzE
            int r5 = r5 + r6
            r7.zzE = r5
            r0[r4] = r6
            com.google.android.gms.internal.ads.zzus r5 = new com.google.android.gms.internal.ads.zzus
            r5.<init>(r7, r4)
            r10[r2] = r5
            r11[r2] = r6
            if (r9 != 0) goto L_0x009e
            com.google.android.gms.internal.ads.zzvi[] r9 = r7.zzs
            r9 = r9[r4]
            int r4 = r9.zza()
            if (r4 == 0) goto L_0x009d
            boolean r9 = r9.zzy(r12, r6)
            if (r9 != 0) goto L_0x009d
            r9 = 1
            goto L_0x009e
        L_0x009d:
            r9 = 0
        L_0x009e:
            int r2 = r2 + 1
            goto L_0x0048
        L_0x00a1:
            int r8 = r7.zzE
            if (r8 != 0) goto L_0x00d2
            r7.zzI = r3
            r7.zzD = r3
            com.google.android.gms.internal.ads.zzyh r8 = r7.zzk
            boolean r8 = r8.zzl()
            if (r8 == 0) goto L_0x00c4
            com.google.android.gms.internal.ads.zzvi[] r8 = r7.zzs
            int r9 = r8.length
        L_0x00b4:
            if (r3 >= r9) goto L_0x00be
            r10 = r8[r3]
            r10.zzj()
            int r3 = r3 + 1
            goto L_0x00b4
        L_0x00be:
            com.google.android.gms.internal.ads.zzyh r8 = r7.zzk
            r8.zzg()
            goto L_0x00e4
        L_0x00c4:
            com.google.android.gms.internal.ads.zzvi[] r8 = r7.zzs
            int r9 = r8.length
            r10 = 0
        L_0x00c8:
            if (r10 >= r9) goto L_0x00e4
            r11 = r8[r10]
            r11.zzp(r3)
            int r10 = r10 + 1
            goto L_0x00c8
        L_0x00d2:
            if (r9 == 0) goto L_0x00e4
            long r12 = r7.zze(r12)
        L_0x00d8:
            int r8 = r10.length
            if (r3 >= r8) goto L_0x00e4
            r8 = r10[r3]
            if (r8 == 0) goto L_0x00e1
            r11[r3] = r6
        L_0x00e1:
            int r3 = r3 + 1
            goto L_0x00d8
        L_0x00e4:
            r7.zzC = r6
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzuv.zzf(com.google.android.gms.internal.ads.zzxf[], boolean[], com.google.android.gms.internal.ads.zzvj[], boolean[], long):long");
    }

    /* access modifiers changed from: package-private */
    public final int zzg(int i10, zzkn zzkn, zzht zzht, int i11) {
        if (zzY()) {
            return -3;
        }
        zzU(i10);
        int zzd2 = this.zzs[i10].zzd(zzkn, zzht, i11, this.zzK);
        if (zzd2 == -3) {
            zzV(i10);
        }
        return zzd2;
    }

    public final zzvs zzh() {
        zzS();
        return this.zzx.zza;
    }

    /* access modifiers changed from: package-private */
    public final int zzi(int i10, long j10) {
        if (zzY()) {
            return 0;
        }
        zzU(i10);
        zzvi zzvi = this.zzs[i10];
        int zzb2 = zzvi.zzb(j10, this.zzK);
        zzvi.zzv(zzb2);
        if (zzb2 != 0) {
            return zzb2;
        }
        zzV(i10);
        return 0;
    }

    public final void zzj(long j10, boolean z10) {
        zzS();
        if (!zzX()) {
            boolean[] zArr = this.zzx.zzc;
            int length = this.zzs.length;
            for (int i10 = 0; i10 < length; i10++) {
                this.zzs[i10].zzi(j10, false, zArr[i10]);
            }
        }
    }

    public final void zzk() throws IOException {
        zzG();
        if (this.zzK && !this.zzv) {
            throw zzcd.zza("Loading finished before preparation is complete.", (Throwable) null);
        }
    }

    public final void zzl(zztp zztp, long j10) {
        this.zzq = zztp;
        this.zzm.zze();
        zzW();
    }

    public final void zzm(long j10) {
    }

    public final boolean zzo(long j10) {
        if (this.zzK || this.zzk.zzk() || this.zzI) {
            return false;
        }
        if (this.zzv && this.zzE == 0) {
            return false;
        }
        boolean zze2 = this.zzm.zze();
        if (this.zzk.zzl()) {
            return zze2;
        }
        zzW();
        return true;
    }

    public final boolean zzp() {
        return this.zzk.zzl() && this.zzm.zzd();
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00e3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final /* bridge */ /* synthetic */ com.google.android.gms.internal.ads.zzyb zzt(com.google.android.gms.internal.ads.zzyd r22, long r23, long r25, java.io.IOException r27, int r28) {
        /*
            r21 = this;
            r0 = r21
            r1 = r27
            r2 = r22
            com.google.android.gms.internal.ads.zzuq r2 = (com.google.android.gms.internal.ads.zzuq) r2
            com.google.android.gms.internal.ads.zzhj r3 = r2.zzd
            com.google.android.gms.internal.ads.zztj r14 = new com.google.android.gms.internal.ads.zztj
            long r5 = r2.zzb
            com.google.android.gms.internal.ads.zzgn r7 = r2.zzl
            android.net.Uri r8 = r3.zzh()
            java.util.Map r9 = r3.zzi()
            long r15 = r3.zzg()
            r4 = r14
            r10 = r23
            r12 = r25
            r3 = r14
            r14 = r15
            r4.<init>(r5, r7, r8, r9, r10, r12, r14)
            long unused = r2.zzk
            int r4 = com.google.android.gms.internal.ads.zzfk.zza
            boolean r4 = r1 instanceof com.google.android.gms.internal.ads.zzcd
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 != 0) goto L_0x0068
            boolean r4 = r1 instanceof java.io.FileNotFoundException
            if (r4 != 0) goto L_0x0068
            boolean r4 = r1 instanceof com.google.android.gms.internal.ads.zzha
            if (r4 != 0) goto L_0x0068
            boolean r4 = r1 instanceof com.google.android.gms.internal.ads.zzyg
            if (r4 != 0) goto L_0x0068
            r4 = r1
        L_0x0047:
            if (r4 == 0) goto L_0x005c
            boolean r7 = r4 instanceof com.google.android.gms.internal.ads.zzgj
            if (r7 == 0) goto L_0x0057
            r7 = r4
            com.google.android.gms.internal.ads.zzgj r7 = (com.google.android.gms.internal.ads.zzgj) r7
            int r7 = r7.zza
            r8 = 2008(0x7d8, float:2.814E-42)
            if (r7 != r8) goto L_0x0057
            goto L_0x0068
        L_0x0057:
            java.lang.Throwable r4 = r4.getCause()
            goto L_0x0047
        L_0x005c:
            int r4 = r28 + -1
            int r4 = r4 * 1000
            r7 = 5000(0x1388, float:7.006E-42)
            int r4 = java.lang.Math.min(r4, r7)
            long r7 = (long) r4
            goto L_0x0069
        L_0x0068:
            r7 = r5
        L_0x0069:
            r4 = 1
            int r9 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r9 != 0) goto L_0x0071
            com.google.android.gms.internal.ads.zzyb r5 = com.google.android.gms.internal.ads.zzyh.zzd
            goto L_0x00bd
        L_0x0071:
            int r9 = r21.zzP()
            int r10 = r0.zzJ
            r11 = 0
            if (r9 <= r10) goto L_0x007c
            r10 = 1
            goto L_0x007d
        L_0x007c:
            r10 = 0
        L_0x007d:
            boolean r12 = r0.zzF
            if (r12 != 0) goto L_0x00b7
            com.google.android.gms.internal.ads.zzaca r12 = r0.zzy
            if (r12 == 0) goto L_0x008e
            long r12 = r12.zze()
            int r14 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r14 == 0) goto L_0x008e
            goto L_0x00b7
        L_0x008e:
            boolean r5 = r0.zzv
            if (r5 == 0) goto L_0x009d
            boolean r6 = r21.zzY()
            if (r6 != 0) goto L_0x009d
            r0.zzI = r4
            com.google.android.gms.internal.ads.zzyb r5 = com.google.android.gms.internal.ads.zzyh.zzc
            goto L_0x00bd
        L_0x009d:
            r0.zzD = r5
            r5 = 0
            r0.zzG = r5
            r0.zzJ = r11
            com.google.android.gms.internal.ads.zzvi[] r9 = r0.zzs
            int r12 = r9.length
            r13 = 0
        L_0x00a9:
            if (r13 >= r12) goto L_0x00b3
            r14 = r9[r13]
            r14.zzp(r11)
            int r13 = r13 + 1
            goto L_0x00a9
        L_0x00b3:
            com.google.android.gms.internal.ads.zzuq.zzf(r2, r5, r5)
            goto L_0x00b9
        L_0x00b7:
            r0.zzJ = r9
        L_0x00b9:
            com.google.android.gms.internal.ads.zzyb r5 = com.google.android.gms.internal.ads.zzyh.zzb(r10, r7)
        L_0x00bd:
            boolean r6 = r5.zzc()
            r4 = r4 ^ r6
            com.google.android.gms.internal.ads.zzub r6 = r0.zzg
            long r7 = r2.zzk
            long r9 = r0.zzz
            long r17 = com.google.android.gms.internal.ads.zzfk.zzr(r7)
            long r19 = com.google.android.gms.internal.ads.zzfk.zzr(r9)
            com.google.android.gms.internal.ads.zzto r7 = new com.google.android.gms.internal.ads.zzto
            r12 = 1
            r13 = -1
            r14 = 0
            r15 = 0
            r16 = 0
            r11 = r7
            r11.<init>(r12, r13, r14, r15, r16, r17, r19)
            r6.zzf(r3, r7, r1, r4)
            if (r4 == 0) goto L_0x00e6
            long unused = r2.zzb
        L_0x00e6:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzuv.zzt(com.google.android.gms.internal.ads.zzyd, long, long, java.io.IOException, int):com.google.android.gms.internal.ads.zzyb");
    }

    /* access modifiers changed from: package-private */
    public final zzace zzu() {
        return zzR(new zzut(0, true));
    }

    public final zzace zzv(int i10, int i11) {
        return zzR(new zzut(i10, false));
    }
}
