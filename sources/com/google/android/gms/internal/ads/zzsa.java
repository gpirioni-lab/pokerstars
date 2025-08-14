package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;
import org.jmrtd.lds.CVCAFile;

public abstract class zzsa extends zzic {
    private static final byte[] zzb = {0, 0, 1, 103, CVCAFile.CAR_TAG, ISO7816.INS_GET_RESPONSE, 11, ISO7816.INS_PUT_DATA, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, Ascii.CAN, ISOFileInfo.A0, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    @Nullable
    private zzrw zzA;
    private int zzB;
    private boolean zzC;
    private boolean zzD;
    private boolean zzE;
    private boolean zzF;
    private boolean zzG;
    private boolean zzH;
    private boolean zzI;
    private boolean zzJ;
    private boolean zzK;
    private long zzL;
    private int zzM;
    private int zzN;
    @Nullable
    private ByteBuffer zzO;
    private boolean zzP;
    private boolean zzQ;
    private boolean zzR;
    private boolean zzS;
    private boolean zzT;
    private boolean zzU;
    private int zzV;
    private int zzW;
    private int zzX;
    private boolean zzY;
    private boolean zzZ;
    protected zzid zza;
    private boolean zzaa;
    private long zzab;
    private long zzac;
    private boolean zzad;
    private boolean zzae;
    private boolean zzaf;
    private zzrz zzag;
    private long zzah;
    private boolean zzai;
    @Nullable
    private zzra zzaj;
    @Nullable
    private zzra zzak;
    private final zzrs zzc;
    private final zzsc zzd;
    private final float zze;
    private final zzht zzf = new zzht(0, 0);
    private final zzht zzg = new zzht(0, 0);
    private final zzht zzh = new zzht(2, 0);
    private final zzro zzi;
    private final MediaCodec.BufferInfo zzj;
    private final ArrayDeque zzk;
    private final zzql zzl;
    @Nullable
    private zzam zzm;
    @Nullable
    private zzam zzn;
    @Nullable
    private MediaCrypto zzo;
    private boolean zzp;
    private long zzq;
    private float zzr;
    private float zzs;
    @Nullable
    private zzrt zzt;
    @Nullable
    private zzam zzu;
    @Nullable
    private MediaFormat zzv;
    private boolean zzw;
    private float zzx;
    @Nullable
    private ArrayDeque zzy;
    @Nullable
    private zzry zzz;

    public zzsa(int i10, zzrs zzrs, zzsc zzsc, boolean z10, float f10) {
        super(i10);
        this.zzc = zzrs;
        zzsc.getClass();
        this.zzd = zzsc;
        this.zze = f10;
        zzro zzro = new zzro();
        this.zzi = zzro;
        this.zzj = new MediaCodec.BufferInfo();
        this.zzr = 1.0f;
        this.zzs = 1.0f;
        this.zzq = C.TIME_UNSET;
        this.zzk = new ArrayDeque();
        zzaJ(zzrz.zza);
        zzro.zzj(0);
        zzro.zzb.order(ByteOrder.nativeOrder());
        this.zzl = new zzql();
        this.zzx = -1.0f;
        this.zzB = 0;
        this.zzV = 0;
        this.zzM = -1;
        this.zzN = -1;
        this.zzL = C.TIME_UNSET;
        this.zzab = C.TIME_UNSET;
        this.zzac = C.TIME_UNSET;
        this.zzah = C.TIME_UNSET;
        this.zzW = 0;
        this.zzX = 0;
    }

    private final void zzZ() {
        this.zzT = false;
        this.zzi.zzb();
        this.zzh.zzb();
        this.zzS = false;
        this.zzR = false;
        this.zzl.zzb();
    }

    protected static boolean zzaE(zzam zzam) {
        return zzam.zzF == 0;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x0355, code lost:
        if ("stvm8".equals(r5) == false) goto L_0x0368;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x0365, code lost:
        if ("OMX.amlogic.avc.decoder.awesome.secure".equals(r2) == false) goto L_0x0368;
     */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x02fd  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x02ff  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x031e  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x0320  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x032f  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x0331  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x0345  */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x0375  */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x0377  */
    /* JADX WARNING: Removed duplicated region for block: B:221:0x042e  */
    /* JADX WARNING: Removed duplicated region for block: B:228:0x0457 A[SYNTHETIC, Splitter:B:228:0x0457] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void zzaF(com.google.android.gms.internal.ads.zzrw r21, @androidx.annotation.Nullable android.media.MediaCrypto r22) throws java.lang.Exception {
        /*
            r20 = this;
            r8 = r20
            r0 = r21
            java.lang.String r1 = "createCodec:"
            java.lang.String r2 = r0.zza
            int r3 = com.google.android.gms.internal.ads.zzfk.zza
            r5 = 23
            if (r3 >= r5) goto L_0x0011
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L_0x001d
        L_0x0011:
            float r6 = r8.zzs
            com.google.android.gms.internal.ads.zzam r7 = r8.zzm
            com.google.android.gms.internal.ads.zzam[] r9 = r20.zzP()
            float r6 = r8.zzV(r6, r7, r9)
        L_0x001d:
            float r7 = r8.zze
            int r7 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r7 > 0) goto L_0x0025
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
        L_0x0025:
            com.google.android.gms.internal.ads.zzam r7 = r8.zzm
            r8.zzav(r7)
            r20.zzh()
            long r9 = android.os.SystemClock.elapsedRealtime()
            com.google.android.gms.internal.ads.zzam r7 = r8.zzm
            r11 = 0
            com.google.android.gms.internal.ads.zzrr r7 = r8.zzab(r0, r7, r11, r6)
            r12 = 31
            if (r3 < r12) goto L_0x0043
            com.google.android.gms.internal.ads.zzoh r13 = r20.zzn()
            com.google.android.gms.internal.ads.zzrx.zza(r7, r13)
        L_0x0043:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ all -> 0x045b }
            r13.<init>()     // Catch:{ all -> 0x045b }
            r13.append(r1)     // Catch:{ all -> 0x045b }
            r13.append(r2)     // Catch:{ all -> 0x045b }
            java.lang.String r13 = r13.toString()     // Catch:{ all -> 0x045b }
            android.os.Trace.beginSection(r13)     // Catch:{ all -> 0x045b }
            r13 = 0
            if (r3 < r5) goto L_0x007b
            if (r3 < r12) goto L_0x007b
            com.google.android.gms.internal.ads.zzam r1 = r7.zzc     // Catch:{ all -> 0x045b }
            java.lang.String r1 = r1.zzm     // Catch:{ all -> 0x045b }
            int r1 = com.google.android.gms.internal.ads.zzcc.zzb(r1)     // Catch:{ all -> 0x045b }
            java.lang.String r3 = "DMCodecAdapterFactory"
            java.lang.String r11 = com.google.android.gms.internal.ads.zzfk.zzz(r1)     // Catch:{ all -> 0x045b }
            java.lang.String r12 = "Creating an asynchronous MediaCodec adapter for track type "
            java.lang.String r11 = r12.concat(r11)     // Catch:{ all -> 0x045b }
            com.google.android.gms.internal.ads.zzes.zze(r3, r11)     // Catch:{ all -> 0x045b }
            com.google.android.gms.internal.ads.zzrf r3 = new com.google.android.gms.internal.ads.zzrf     // Catch:{ all -> 0x045b }
            r3.<init>(r1, r13)     // Catch:{ all -> 0x045b }
            com.google.android.gms.internal.ads.zzrh r1 = r3.zzc(r7)     // Catch:{ all -> 0x045b }
            goto L_0x00b0
        L_0x007b:
            com.google.android.gms.internal.ads.zzrw r3 = r7.zza     // Catch:{ IOException -> 0x0454, RuntimeException -> 0x0452 }
            r3.getClass()
            java.lang.String r3 = r3.zza     // Catch:{ IOException -> 0x0454, RuntimeException -> 0x0452 }
            java.lang.String r1 = r1.concat(r3)     // Catch:{ IOException -> 0x0454, RuntimeException -> 0x0452 }
            android.os.Trace.beginSection(r1)     // Catch:{ IOException -> 0x0454, RuntimeException -> 0x0452 }
            android.media.MediaCodec r1 = android.media.MediaCodec.createByCodecName(r3)     // Catch:{ IOException -> 0x0454, RuntimeException -> 0x0452 }
            android.os.Trace.endSection()     // Catch:{ IOException -> 0x0454, RuntimeException -> 0x0452 }
            java.lang.String r3 = "configureCodec"
            android.os.Trace.beginSection(r3)     // Catch:{ IOException -> 0x044f, RuntimeException -> 0x044d }
            android.media.MediaFormat r3 = r7.zzb     // Catch:{ IOException -> 0x044f, RuntimeException -> 0x044d }
            android.view.Surface r12 = r7.zzd     // Catch:{ IOException -> 0x044f, RuntimeException -> 0x044d }
            r1.configure(r3, r12, r11, r13)     // Catch:{ IOException -> 0x044f, RuntimeException -> 0x044d }
            android.os.Trace.endSection()     // Catch:{ IOException -> 0x044f, RuntimeException -> 0x044d }
            java.lang.String r3 = "startCodec"
            android.os.Trace.beginSection(r3)     // Catch:{ IOException -> 0x044f, RuntimeException -> 0x044d }
            r1.start()     // Catch:{ IOException -> 0x044f, RuntimeException -> 0x044d }
            android.os.Trace.endSection()     // Catch:{ IOException -> 0x044f, RuntimeException -> 0x044d }
            com.google.android.gms.internal.ads.zzsr r3 = new com.google.android.gms.internal.ads.zzsr     // Catch:{ IOException -> 0x044f, RuntimeException -> 0x044d }
            r3.<init>(r1, r11)     // Catch:{ IOException -> 0x044f, RuntimeException -> 0x044d }
            r1 = r3
        L_0x00b0:
            r8.zzt = r1     // Catch:{ all -> 0x045b }
            android.os.Trace.endSection()
            r20.zzh()
            long r11 = android.os.SystemClock.elapsedRealtime()
            com.google.android.gms.internal.ads.zzam r1 = r8.zzm
            boolean r1 = r0.zze(r1)
            r3 = 2
            if (r1 != 0) goto L_0x026d
            java.lang.Object[] r1 = new java.lang.Object[r3]
            com.google.android.gms.internal.ads.zzam r15 = r8.zzm
            com.google.android.gms.internal.ads.zzn r16 = com.google.android.gms.internal.ads.zzam.zza
            if (r15 != 0) goto L_0x00d6
            java.lang.String r4 = "null"
            r17 = r7
            r18 = r9
        L_0x00d3:
            r7 = 0
            goto L_0x025a
        L_0x00d6:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r13 = "id="
            r5.append(r13)
            java.lang.String r13 = r15.zzb
            r5.append(r13)
            java.lang.String r13 = ", mimeType="
            r5.append(r13)
            java.lang.String r13 = r15.zzm
            r5.append(r13)
            int r13 = r15.zzi
            r3 = -1
            if (r13 == r3) goto L_0x00fe
            java.lang.String r13 = ", bitrate="
            r5.append(r13)
            int r13 = r15.zzi
            r5.append(r13)
        L_0x00fe:
            java.lang.String r13 = r15.zzj
            if (r13 == 0) goto L_0x010c
            java.lang.String r13 = ", codecs="
            r5.append(r13)
            java.lang.String r13 = r15.zzj
            r5.append(r13)
        L_0x010c:
            com.google.android.gms.internal.ads.zzad r13 = r15.zzp
            java.lang.String r14 = ","
            if (r13 == 0) goto L_0x01a4
            java.util.LinkedHashSet r13 = new java.util.LinkedHashSet
            r13.<init>()
            r4 = 0
        L_0x0118:
            com.google.android.gms.internal.ads.zzad r3 = r15.zzp
            r17 = r7
            int r7 = r3.zzb
            if (r4 >= r7) goto L_0x0194
            com.google.android.gms.internal.ads.zzac r3 = r3.zza(r4)
            java.util.UUID r3 = r3.zza
            java.util.UUID r7 = com.google.android.gms.internal.ads.zzo.zzb
            boolean r7 = r3.equals(r7)
            if (r7 == 0) goto L_0x0136
            java.lang.String r3 = "cenc"
            r13.add(r3)
        L_0x0133:
            r18 = r9
            goto L_0x018d
        L_0x0136:
            java.util.UUID r7 = com.google.android.gms.internal.ads.zzo.zzc
            boolean r7 = r3.equals(r7)
            if (r7 == 0) goto L_0x0144
            java.lang.String r3 = "clearkey"
            r13.add(r3)
            goto L_0x0133
        L_0x0144:
            java.util.UUID r7 = com.google.android.gms.internal.ads.zzo.zze
            boolean r7 = r3.equals(r7)
            if (r7 == 0) goto L_0x0152
            java.lang.String r3 = "playready"
            r13.add(r3)
            goto L_0x0133
        L_0x0152:
            java.util.UUID r7 = com.google.android.gms.internal.ads.zzo.zzd
            boolean r7 = r3.equals(r7)
            if (r7 == 0) goto L_0x0160
            java.lang.String r3 = "widevine"
            r13.add(r3)
            goto L_0x0133
        L_0x0160:
            java.util.UUID r7 = com.google.android.gms.internal.ads.zzo.zza
            boolean r7 = r3.equals(r7)
            if (r7 == 0) goto L_0x016e
            java.lang.String r3 = "universal"
            r13.add(r3)
            goto L_0x0133
        L_0x016e:
            java.lang.String r3 = r3.toString()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r18 = r9
            java.lang.String r9 = "unknown ("
            r7.append(r9)
            r7.append(r3)
            java.lang.String r3 = ")"
            r7.append(r3)
            java.lang.String r3 = r7.toString()
            r13.add(r3)
        L_0x018d:
            int r4 = r4 + 1
            r7 = r17
            r9 = r18
            goto L_0x0118
        L_0x0194:
            r18 = r9
            java.lang.String r3 = ", drm=["
            r5.append(r3)
            com.google.android.gms.internal.ads.zzfqx.zzb(r5, r13, r14)
            r3 = 93
            r5.append(r3)
            goto L_0x01a8
        L_0x01a4:
            r17 = r7
            r18 = r9
        L_0x01a8:
            int r3 = r15.zzr
            r4 = -1
            if (r3 == r4) goto L_0x01c5
            int r3 = r15.zzs
            if (r3 == r4) goto L_0x01c5
            java.lang.String r3 = ", res="
            r5.append(r3)
            int r3 = r15.zzr
            r5.append(r3)
            java.lang.String r3 = "x"
            r5.append(r3)
            int r3 = r15.zzs
            r5.append(r3)
        L_0x01c5:
            com.google.android.gms.internal.ads.zzs r3 = r15.zzy
            if (r3 == 0) goto L_0x01dd
            boolean r3 = r3.zze()
            if (r3 == 0) goto L_0x01dd
            java.lang.String r3 = ", color="
            r5.append(r3)
            com.google.android.gms.internal.ads.zzs r3 = r15.zzy
            java.lang.String r3 = r3.zzd()
            r5.append(r3)
        L_0x01dd:
            float r3 = r15.zzt
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 == 0) goto L_0x01ef
            java.lang.String r3 = ", fps="
            r5.append(r3)
            float r3 = r15.zzt
            r5.append(r3)
        L_0x01ef:
            int r3 = r15.zzz
            r4 = -1
            if (r3 == r4) goto L_0x01fe
            java.lang.String r3 = ", channels="
            r5.append(r3)
            int r3 = r15.zzz
            r5.append(r3)
        L_0x01fe:
            int r3 = r15.zzA
            if (r3 == r4) goto L_0x020c
            java.lang.String r3 = ", sample_rate="
            r5.append(r3)
            int r3 = r15.zzA
            r5.append(r3)
        L_0x020c:
            java.lang.String r3 = r15.zzd
            if (r3 == 0) goto L_0x021a
            java.lang.String r3 = ", language="
            r5.append(r3)
            java.lang.String r3 = r15.zzd
            r5.append(r3)
        L_0x021a:
            java.lang.String r3 = r15.zzc
            if (r3 == 0) goto L_0x0228
            java.lang.String r3 = ", label="
            r5.append(r3)
            java.lang.String r3 = r15.zzc
            r5.append(r3)
        L_0x0228:
            int r3 = r15.zze
            if (r3 == 0) goto L_0x0254
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r15.zze
            r7 = 1
            r4 = r4 & r7
            if (r4 == 0) goto L_0x023c
            java.lang.String r4 = "default"
            r3.add(r4)
        L_0x023c:
            int r4 = r15.zze
            r7 = 2
            r4 = r4 & r7
            if (r4 == 0) goto L_0x0247
            java.lang.String r4 = "forced"
            r3.add(r4)
        L_0x0247:
            java.lang.String r4 = ", selectionFlags=["
            r5.append(r4)
            com.google.android.gms.internal.ads.zzfqx.zzb(r5, r3, r14)
            java.lang.String r3 = "]"
            r5.append(r3)
        L_0x0254:
            java.lang.String r4 = r5.toString()
            goto L_0x00d3
        L_0x025a:
            r1[r7] = r4
            r3 = 1
            r1[r3] = r2
            java.util.Locale r3 = java.util.Locale.US
            java.lang.String r4 = "Format exceeds selected codec's capabilities [%s, %s]"
            java.lang.String r1 = java.lang.String.format(r3, r4, r1)
            java.lang.String r3 = "MediaCodecRenderer"
            com.google.android.gms.internal.ads.zzes.zzf(r3, r1)
            goto L_0x0272
        L_0x026d:
            r17 = r7
            r18 = r9
            r7 = 0
        L_0x0272:
            r8.zzA = r0
            r8.zzx = r6
            com.google.android.gms.internal.ads.zzam r1 = r8.zzm
            r8.zzu = r1
            int r1 = com.google.android.gms.internal.ads.zzfk.zza
            java.lang.String r3 = "OMX.Exynos.avc.dec.secure"
            r4 = 25
            if (r1 > r4) goto L_0x02ac
            boolean r5 = r3.equals(r2)
            if (r5 == 0) goto L_0x02ac
            java.lang.String r5 = com.google.android.gms.internal.ads.zzfk.zzd
            java.lang.String r6 = "SM-T585"
            boolean r6 = r5.startsWith(r6)
            if (r6 != 0) goto L_0x02aa
            java.lang.String r6 = "SM-A510"
            boolean r6 = r5.startsWith(r6)
            if (r6 != 0) goto L_0x02aa
            java.lang.String r6 = "SM-A520"
            boolean r6 = r5.startsWith(r6)
            if (r6 != 0) goto L_0x02aa
            java.lang.String r6 = "SM-J700"
            boolean r5 = r5.startsWith(r6)
            if (r5 == 0) goto L_0x02ac
        L_0x02aa:
            r5 = 2
            goto L_0x02e5
        L_0x02ac:
            r5 = 24
            if (r1 >= r5) goto L_0x02e4
            java.lang.String r5 = "OMX.Nvidia.h264.decode"
            boolean r5 = r5.equals(r2)
            if (r5 != 0) goto L_0x02c0
            java.lang.String r5 = "OMX.Nvidia.h264.decode.secure"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L_0x02e4
        L_0x02c0:
            java.lang.String r5 = com.google.android.gms.internal.ads.zzfk.zzb
            java.lang.String r6 = "flounder"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L_0x02e2
            java.lang.String r6 = "flounder_lte"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L_0x02e2
            java.lang.String r6 = "grouper"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L_0x02e2
            java.lang.String r6 = "tilapia"
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L_0x02e4
        L_0x02e2:
            r5 = 1
            goto L_0x02e5
        L_0x02e4:
            r5 = 0
        L_0x02e5:
            r8.zzB = r5
            com.google.android.gms.internal.ads.zzam r5 = r8.zzu
            r6 = 21
            if (r1 >= r6) goto L_0x02ff
            java.util.List r5 = r5.zzo
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L_0x02ff
            java.lang.String r5 = "OMX.MTK.VIDEO.DECODER.AVC"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L_0x02ff
            r5 = 1
            goto L_0x0300
        L_0x02ff:
            r5 = 0
        L_0x0300:
            r8.zzC = r5
            r5 = 19
            if (r1 != r5) goto L_0x0320
            java.lang.String r9 = com.google.android.gms.internal.ads.zzfk.zzd
            java.lang.String r10 = "SM-G800"
            boolean r9 = r9.startsWith(r10)
            if (r9 == 0) goto L_0x0320
            java.lang.String r9 = "OMX.Exynos.avc.dec"
            boolean r9 = r9.equals(r2)
            if (r9 != 0) goto L_0x031e
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L_0x0320
        L_0x031e:
            r3 = 1
            goto L_0x0321
        L_0x0320:
            r3 = 0
        L_0x0321:
            r8.zzD = r3
            r3 = 29
            if (r1 != r3) goto L_0x0331
            java.lang.String r9 = "c2.android.aac.decoder"
            boolean r9 = r9.equals(r2)
            if (r9 == 0) goto L_0x0331
            r9 = 1
            goto L_0x0332
        L_0x0331:
            r9 = 0
        L_0x0332:
            r8.zzE = r9
            r9 = 23
            if (r1 > r9) goto L_0x0343
            java.lang.String r9 = "OMX.google.vorbis.decoder"
            boolean r9 = r9.equals(r2)
            if (r9 != 0) goto L_0x0341
            goto L_0x0343
        L_0x0341:
            r5 = 1
            goto L_0x0369
        L_0x0343:
            if (r1 > r5) goto L_0x0368
            java.lang.String r5 = com.google.android.gms.internal.ads.zzfk.zzb
            java.lang.String r9 = "hb2000"
            boolean r9 = r9.equals(r5)
            if (r9 != 0) goto L_0x0357
            java.lang.String r9 = "stvm8"
            boolean r5 = r9.equals(r5)
            if (r5 == 0) goto L_0x0368
        L_0x0357:
            java.lang.String r5 = "OMX.amlogic.avc.decoder.awesome"
            boolean r5 = r5.equals(r2)
            if (r5 != 0) goto L_0x0341
            java.lang.String r5 = "OMX.amlogic.avc.decoder.awesome.secure"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L_0x0368
            goto L_0x0341
        L_0x0368:
            r5 = 0
        L_0x0369:
            r8.zzF = r5
            if (r1 != r6) goto L_0x0377
            java.lang.String r5 = "OMX.google.aac.decoder"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L_0x0377
            r5 = 1
            goto L_0x0378
        L_0x0377:
            r5 = 0
        L_0x0378:
            r8.zzG = r5
            if (r1 >= r6) goto L_0x03c2
            java.lang.String r5 = "OMX.SEC.mp3.dec"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L_0x03c2
            java.lang.String r5 = com.google.android.gms.internal.ads.zzfk.zzc
            java.lang.String r6 = "samsung"
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L_0x03c2
            java.lang.String r5 = com.google.android.gms.internal.ads.zzfk.zzb
            java.lang.String r6 = "baffin"
            boolean r6 = r5.startsWith(r6)
            if (r6 != 0) goto L_0x03c0
            java.lang.String r6 = "grand"
            boolean r6 = r5.startsWith(r6)
            if (r6 != 0) goto L_0x03c0
            java.lang.String r6 = "fortuna"
            boolean r6 = r5.startsWith(r6)
            if (r6 != 0) goto L_0x03c0
            java.lang.String r6 = "gprimelte"
            boolean r6 = r5.startsWith(r6)
            if (r6 != 0) goto L_0x03c0
            java.lang.String r6 = "j2y18lte"
            boolean r6 = r5.startsWith(r6)
            if (r6 != 0) goto L_0x03c0
            java.lang.String r6 = "ms01"
            boolean r5 = r5.startsWith(r6)
            if (r5 == 0) goto L_0x03c2
        L_0x03c0:
            r5 = 1
            goto L_0x03c3
        L_0x03c2:
            r5 = 0
        L_0x03c3:
            r8.zzH = r5
            java.lang.String r5 = r0.zza
            if (r1 > r4) goto L_0x03d4
            java.lang.String r4 = "OMX.rk.video_decoder.avc"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x03d2
            goto L_0x03d4
        L_0x03d2:
            r13 = 1
            goto L_0x0420
        L_0x03d4:
            if (r1 > r3) goto L_0x0406
            java.lang.String r1 = "OMX.broadcom.video_decoder.tunnel"
            boolean r1 = r1.equals(r5)
            if (r1 != 0) goto L_0x03d2
            java.lang.String r1 = "OMX.broadcom.video_decoder.tunnel.secure"
            boolean r1 = r1.equals(r5)
            if (r1 != 0) goto L_0x03d2
            java.lang.String r1 = "OMX.bcm.vdec.avc.tunnel"
            boolean r1 = r1.equals(r5)
            if (r1 != 0) goto L_0x03d2
            java.lang.String r1 = "OMX.bcm.vdec.avc.tunnel.secure"
            boolean r1 = r1.equals(r5)
            if (r1 != 0) goto L_0x03d2
            java.lang.String r1 = "OMX.bcm.vdec.hevc.tunnel"
            boolean r1 = r1.equals(r5)
            if (r1 != 0) goto L_0x03d2
            java.lang.String r1 = "OMX.bcm.vdec.hevc.tunnel.secure"
            boolean r1 = r1.equals(r5)
            if (r1 != 0) goto L_0x03d2
        L_0x0406:
            java.lang.String r1 = com.google.android.gms.internal.ads.zzfk.zzc
            java.lang.String r3 = "Amazon"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x041f
            java.lang.String r1 = com.google.android.gms.internal.ads.zzfk.zzd
            java.lang.String r3 = "AFTS"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x041f
            boolean r0 = r0.zzf
            if (r0 == 0) goto L_0x041f
            goto L_0x03d2
        L_0x041f:
            r13 = 0
        L_0x0420:
            r8.zzK = r13
            com.google.android.gms.internal.ads.zzrt r0 = r8.zzt
            r0.zzr()
            int r0 = r20.zzbc()
            r1 = 2
            if (r0 != r1) goto L_0x043a
            r20.zzh()
            long r0 = android.os.SystemClock.elapsedRealtime()
            r3 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 + r3
            r8.zzL = r0
        L_0x043a:
            com.google.android.gms.internal.ads.zzid r0 = r8.zza
            int r1 = r0.zza
            r3 = 1
            int r1 = r1 + r3
            r0.zza = r1
            long r6 = r11 - r18
            r1 = r20
            r3 = r17
            r4 = r11
            r1.zzae(r2, r3, r4, r6)
            return
        L_0x044d:
            r0 = move-exception
            goto L_0x0450
        L_0x044f:
            r0 = move-exception
        L_0x0450:
            r11 = r1
            goto L_0x0455
        L_0x0452:
            r0 = move-exception
            goto L_0x0455
        L_0x0454:
            r0 = move-exception
        L_0x0455:
            if (r11 == 0) goto L_0x045a
            r11.release()     // Catch:{ all -> 0x045b }
        L_0x045a:
            throw r0     // Catch:{ all -> 0x045b }
        L_0x045b:
            r0 = move-exception
            android.os.Trace.endSection()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzsa.zzaF(com.google.android.gms.internal.ads.zzrw, android.media.MediaCrypto):void");
    }

    @TargetApi(23)
    private final void zzaG() throws zzil {
        int i10 = this.zzX;
        if (i10 == 1) {
            zzah();
        } else if (i10 == 2) {
            zzah();
            zzaK();
        } else if (i10 != 3) {
            this.zzae = true;
            zzal();
        } else {
            zzaw();
            zzau();
        }
    }

    private final void zzaH() {
        this.zzM = -1;
        this.zzg.zzb = null;
    }

    private final void zzaI() {
        this.zzN = -1;
        this.zzO = null;
    }

    private final void zzaJ(zzrz zzrz) {
        this.zzag = zzrz;
        if (zzrz.zzc != C.TIME_UNSET) {
            this.zzai = true;
        }
    }

    @RequiresApi
    private final void zzaK() throws zzil {
        this.zzaj = this.zzak;
        this.zzW = 0;
        this.zzX = 0;
    }

    @TargetApi(23)
    private final boolean zzaL() throws zzil {
        if (this.zzY) {
            this.zzW = 1;
            if (this.zzD || this.zzF) {
                this.zzX = 3;
                return false;
            }
            this.zzX = 2;
        } else {
            zzaK();
        }
        return true;
    }

    private final boolean zzaM() throws zzil {
        zzrt zzrt = this.zzt;
        if (zzrt == null || this.zzW == 2 || this.zzad) {
            return false;
        }
        if (this.zzM < 0) {
            int zza2 = zzrt.zza();
            this.zzM = zza2;
            if (zza2 < 0) {
                return false;
            }
            this.zzg.zzb = this.zzt.zzf(zza2);
            this.zzg.zzb();
        }
        if (this.zzW == 1) {
            if (!this.zzK) {
                this.zzZ = true;
                this.zzt.zzj(this.zzM, 0, 0, 0, 4);
                zzaH();
            }
            this.zzW = 2;
            return false;
        } else if (this.zzI) {
            this.zzI = false;
            this.zzg.zzb.put(zzb);
            this.zzt.zzj(this.zzM, 0, 38, 0, 0);
            zzaH();
            this.zzY = true;
            return true;
        } else {
            if (this.zzV == 1) {
                for (int i10 = 0; i10 < this.zzu.zzo.size(); i10++) {
                    this.zzg.zzb.put((byte[]) this.zzu.zzo.get(i10));
                }
                this.zzV = 2;
            }
            int position = this.zzg.zzb.position();
            zzkn zzj2 = zzj();
            try {
                int zzbd = zzbd(zzj2, this.zzg, 0);
                if (zzM() || this.zzg.zzi()) {
                    this.zzac = this.zzab;
                }
                if (zzbd == -3) {
                    return false;
                }
                if (zzbd == -5) {
                    if (this.zzV == 2) {
                        this.zzg.zzb();
                        this.zzV = 1;
                    }
                    zzY(zzj2);
                    return true;
                }
                zzht zzht = this.zzg;
                if (zzht.zzg()) {
                    if (this.zzV == 2) {
                        zzht.zzb();
                        this.zzV = 1;
                    }
                    this.zzad = true;
                    if (!this.zzY) {
                        zzaG();
                        return false;
                    }
                    try {
                        if (!this.zzK) {
                            this.zzZ = true;
                            this.zzt.zzj(this.zzM, 0, 0, 0, 4);
                            zzaH();
                        }
                        return false;
                    } catch (MediaCodec.CryptoException e10) {
                        throw zzi(e10, this.zzm, false, zzfk.zzi(e10.getErrorCode()));
                    }
                } else if (this.zzY || zzht.zzh()) {
                    boolean zzl2 = zzht.zzl();
                    if (zzl2) {
                        zzht.zza.zzb(position);
                    }
                    if (this.zzC && !zzl2) {
                        ByteBuffer byteBuffer = this.zzg.zzb;
                        byte[] bArr = zzfy.zza;
                        int position2 = byteBuffer.position();
                        int i11 = 0;
                        int i12 = 0;
                        while (true) {
                            int i13 = i11 + 1;
                            if (i13 >= position2) {
                                byteBuffer.clear();
                                break;
                            }
                            byte b10 = byteBuffer.get(i11) & UnsignedBytes.MAX_VALUE;
                            if (i12 == 3) {
                                if (b10 == 1) {
                                    if ((byteBuffer.get(i13) & Ascii.US) == 7) {
                                        ByteBuffer duplicate = byteBuffer.duplicate();
                                        duplicate.position(i11 - 3);
                                        duplicate.limit(position2);
                                        byteBuffer.position(0);
                                        byteBuffer.put(duplicate);
                                        break;
                                    }
                                    b10 = 1;
                                }
                            } else if (b10 == 0) {
                                i12++;
                            }
                            if (b10 != 0) {
                                i12 = 0;
                            }
                            i11 = i13;
                        }
                        if (this.zzg.zzb.position() == 0) {
                            return true;
                        }
                        this.zzC = false;
                    }
                    long j10 = this.zzg.zzd;
                    if (this.zzaf) {
                        if (!this.zzk.isEmpty()) {
                            ((zzrz) this.zzk.peekLast()).zzd.zzd(j10, this.zzm);
                        } else {
                            this.zzag.zzd.zzd(j10, this.zzm);
                        }
                        this.zzaf = false;
                    }
                    this.zzab = Math.max(this.zzab, j10);
                    this.zzg.zzk();
                    zzht zzht2 = this.zzg;
                    if (zzht2.zze()) {
                        zzat(zzht2);
                    }
                    zzak(this.zzg);
                    if (zzl2) {
                        try {
                            this.zzt.zzk(this.zzM, 0, this.zzg.zza, j10, 0);
                        } catch (MediaCodec.CryptoException e11) {
                            throw zzi(e11, this.zzm, false, zzfk.zzi(e11.getErrorCode()));
                        }
                    } else {
                        this.zzt.zzj(this.zzM, 0, this.zzg.zzb.limit(), j10, 0);
                    }
                    zzaH();
                    this.zzY = true;
                    this.zzV = 0;
                    this.zza.zzc++;
                    return true;
                } else {
                    zzht.zzb();
                    if (this.zzV == 2) {
                        this.zzV = 1;
                    }
                    return true;
                }
            } catch (zzhs e12) {
                zzad(e12);
                zzaO(0);
                zzah();
                return true;
            }
        }
    }

    private final boolean zzaN() {
        return this.zzN >= 0;
    }

    private final boolean zzaO(int i10) throws zzil {
        zzkn zzj2 = zzj();
        this.zzf.zzb();
        int zzbd = zzbd(zzj2, this.zzf, i10 | 4);
        if (zzbd == -5) {
            zzY(zzj2);
            return true;
        } else if (zzbd != -4 || !this.zzf.zzg()) {
            return false;
        } else {
            this.zzad = true;
            zzaG();
            return false;
        }
    }

    private final boolean zzaP(long j10) {
        if (this.zzq == C.TIME_UNSET) {
            return true;
        }
        zzh();
        if (SystemClock.elapsedRealtime() - j10 < this.zzq) {
            return true;
        }
        return false;
    }

    private final boolean zzaQ(zzam zzam) throws zzil {
        if (!(zzfk.zza < 23 || this.zzt == null || this.zzX == 3 || zzbc() == 0)) {
            float zzV2 = zzV(this.zzs, zzam, zzP());
            float f10 = this.zzx;
            if (f10 == zzV2) {
                return true;
            }
            if (zzV2 == -1.0f) {
                zzaa();
                return false;
            } else if (f10 == -1.0f && zzV2 <= this.zze) {
                return true;
            } else {
                Bundle bundle = new Bundle();
                bundle.putFloat("operating-rate", zzV2);
                this.zzt.zzp(bundle);
                this.zzx = zzV2;
            }
        }
        return true;
    }

    private final void zzaa() throws zzil {
        if (this.zzY) {
            this.zzW = 1;
            this.zzX = 3;
            return;
        }
        zzaw();
        zzau();
    }

    private final void zzah() {
        try {
            this.zzt.zzi();
        } finally {
            zzax();
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0037, code lost:
        if (r5 >= r1) goto L_0x0039;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzC(com.google.android.gms.internal.ads.zzam[] r16, long r17, long r19) throws com.google.android.gms.internal.ads.zzil {
        /*
            r15 = this;
            r0 = r15
            com.google.android.gms.internal.ads.zzrz r1 = r0.zzag
            long r1 = r1.zzc
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 != 0) goto L_0x0021
            com.google.android.gms.internal.ads.zzrz r1 = new com.google.android.gms.internal.ads.zzrz
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = r1
            r9 = r17
            r11 = r19
            r6.<init>(r7, r9, r11)
            r15.zzaJ(r1)
            return
        L_0x0021:
            java.util.ArrayDeque r1 = r0.zzk
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x0057
            long r1 = r0.zzab
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x0039
            long r5 = r0.zzah
            int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r7 == 0) goto L_0x0057
            int r7 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r7 < 0) goto L_0x0057
        L_0x0039:
            com.google.android.gms.internal.ads.zzrz r1 = new com.google.android.gms.internal.ads.zzrz
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = r1
            r11 = r17
            r13 = r19
            r8.<init>(r9, r11, r13)
            r15.zzaJ(r1)
            com.google.android.gms.internal.ads.zzrz r1 = r0.zzag
            long r1 = r1.zzc
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x0056
            r15.zzaj()
        L_0x0056:
            return
        L_0x0057:
            java.util.ArrayDeque r1 = r0.zzk
            com.google.android.gms.internal.ads.zzrz r9 = new com.google.android.gms.internal.ads.zzrz
            long r3 = r0.zzab
            r2 = r9
            r5 = r17
            r7 = r19
            r2.<init>(r3, r5, r7)
            r1.add(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzsa.zzC(com.google.android.gms.internal.ads.zzam[], long, long):void");
    }

    public void zzJ(float f10, float f11) throws zzil {
        this.zzr = f10;
        this.zzs = f11;
        zzaQ(this.zzu);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v1, resolved type: com.google.android.gms.internal.ads.zzsa} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: com.google.android.gms.internal.ads.zzsa} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v12, resolved type: com.google.android.gms.internal.ads.zzsa} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v8, resolved type: com.google.android.gms.internal.ads.zzsa} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v25, resolved type: com.google.android.gms.internal.ads.zzrt} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v26, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v27, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v28, resolved type: com.google.android.gms.internal.ads.zzsa} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v29, resolved type: android.media.MediaFormat} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v32, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v35, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v17, resolved type: com.google.android.gms.internal.ads.zzsa} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v75, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v26, resolved type: com.google.android.gms.internal.ads.zzsa} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v27, resolved type: com.google.android.gms.internal.ads.zzsa} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v76, resolved type: com.google.android.gms.internal.ads.zzsa} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v79, resolved type: com.google.android.gms.internal.ads.zzsa} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v80, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v87, resolved type: com.google.android.gms.internal.ads.zzsa} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v31, resolved type: com.google.android.gms.internal.ads.zzam} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v88, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v89, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v91, resolved type: com.google.android.gms.internal.ads.zzsa} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v92, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v93, resolved type: com.google.android.gms.internal.ads.zzsa} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v95, resolved type: com.google.android.gms.internal.ads.zzsa} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v96, resolved type: com.google.android.gms.internal.ads.zzsa} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v97, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v98, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v99, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v100, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v101, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v38, resolved type: com.google.android.gms.internal.ads.zzam} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v39, resolved type: com.google.android.gms.internal.ads.zzsa} */
    /* JADX WARNING: type inference failed for: r1v31, types: [android.media.MediaFormat] */
    /* JADX WARNING: Can't wrap try/catch for region: R(9:91|92|(1:94)(0)|95|264|(1:201)|205|216|217) */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x026d, code lost:
        if (r15.zzn != null) goto L_0x026f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x02bb, code lost:
        r15 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:?, code lost:
        zzaG();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x02be, code lost:
        r15 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x02c0, code lost:
        r1 = r1;
        r15 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x02c2, code lost:
        if (r15.zzae != false) goto L_0x02c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x02c4, code lost:
        zzaw();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x02c7, code lost:
        r1 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x02cb, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x033c, code lost:
        r0 = e;
        r15 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x016e, code lost:
        r15 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:?, code lost:
        zzaG();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0173, code lost:
        if (r15.zzae != false) goto L_0x0175;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0175, code lost:
        zzaw();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0178, code lost:
        r2 = r9;
        r1 = r15;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:171:0x02bb */
    /* JADX WARNING: Missing exception handler attribute for start block: B:91:0x016e */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x01c1 A[Catch:{ IllegalStateException -> 0x0361 }] */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x02fc  */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x031d A[Catch:{ IllegalStateException -> 0x035e }, LOOP:2: B:82:0x0157->B:199:0x031d, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:201:0x0327 A[Catch:{ IllegalStateException -> 0x035e }, LOOP:3: B:201:0x0327->B:204:0x0331, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:259:0x031c A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:261:0x0324 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0188 A[Catch:{ IllegalStateException -> 0x0361 }] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzR(long r24, long r26) throws com.google.android.gms.internal.ads.zzil {
        /*
            r23 = this;
            r15 = r23
            r14 = 1
            r13 = 0
            boolean r0 = r15.zzae     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 == 0) goto L_0x000c
            r23.zzal()     // Catch:{ IllegalStateException -> 0x0361 }
            return
        L_0x000c:
            com.google.android.gms.internal.ads.zzam r0 = r15.zzm     // Catch:{ IllegalStateException -> 0x0361 }
            r11 = 2
            if (r0 != 0) goto L_0x0019
            boolean r0 = r15.zzaO(r11)     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 == 0) goto L_0x0018
            goto L_0x0019
        L_0x0018:
            return
        L_0x0019:
            r23.zzau()     // Catch:{ IllegalStateException -> 0x0361 }
            boolean r0 = r15.zzR     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 == 0) goto L_0x0145
            java.lang.String r0 = "bypassRender"
            int r1 = com.google.android.gms.internal.ads.zzfk.zza     // Catch:{ IllegalStateException -> 0x0361 }
            android.os.Trace.beginSection(r0)     // Catch:{ IllegalStateException -> 0x0361 }
        L_0x0027:
            boolean r0 = r15.zzae     // Catch:{ IllegalStateException -> 0x0361 }
            r0 = r0 ^ r14
            com.google.android.gms.internal.ads.zzdy.zzf(r0)     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzro r0 = r15.zzi     // Catch:{ IllegalStateException -> 0x0361 }
            boolean r1 = r0.zzq()     // Catch:{ IllegalStateException -> 0x0361 }
            if (r1 == 0) goto L_0x007b
            java.nio.ByteBuffer r7 = r0.zzb     // Catch:{ IllegalStateException -> 0x0361 }
            int r8 = r15.zzN     // Catch:{ IllegalStateException -> 0x0361 }
            int r10 = r0.zzm()     // Catch:{ IllegalStateException -> 0x0361 }
            long r11 = r0.zzd     // Catch:{ IllegalStateException -> 0x0361 }
            boolean r16 = r0.zzf()     // Catch:{ IllegalStateException -> 0x0361 }
            r6 = 0
            r9 = 0
            boolean r0 = r0.zzg()     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzam r4 = r15.zzn     // Catch:{ IllegalStateException -> 0x0361 }
            r1 = r23
            r2 = r24
            r17 = r4
            r4 = r26
            r13 = r16
            r14 = r0
            r15 = r17
            boolean r0 = r1.zzam(r2, r4, r6, r7, r8, r9, r10, r11, r13, r14, r15)     // Catch:{ IllegalStateException -> 0x0075 }
            if (r0 == 0) goto L_0x006f
            r15 = r23
            com.google.android.gms.internal.ads.zzro r0 = r15.zzi     // Catch:{ IllegalStateException -> 0x0361 }
            long r0 = r0.zzn()     // Catch:{ IllegalStateException -> 0x0361 }
            r15.zzai(r0)     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzro r0 = r15.zzi     // Catch:{ IllegalStateException -> 0x0361 }
            r0.zzb()     // Catch:{ IllegalStateException -> 0x0361 }
            goto L_0x007b
        L_0x006f:
            r15 = r23
            r13 = 0
            r14 = 1
            goto L_0x013c
        L_0x0075:
            r0 = move-exception
            r2 = 1
            r19 = 0
            goto L_0x02cd
        L_0x007b:
            boolean r0 = r15.zzad     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 == 0) goto L_0x0085
            r14 = 1
            r15.zzae = r14     // Catch:{ IllegalStateException -> 0x0361 }
            r13 = 0
            goto L_0x013c
        L_0x0085:
            r14 = 1
            boolean r0 = r15.zzS     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 == 0) goto L_0x0099
            com.google.android.gms.internal.ads.zzro r0 = r15.zzi     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzht r1 = r15.zzh     // Catch:{ IllegalStateException -> 0x0361 }
            boolean r0 = r0.zzp(r1)     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzdy.zzf(r0)     // Catch:{ IllegalStateException -> 0x0361 }
            r13 = 0
            r15.zzS = r13     // Catch:{ IllegalStateException -> 0x0361 }
            goto L_0x009a
        L_0x0099:
            r13 = 0
        L_0x009a:
            boolean r0 = r15.zzT     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 == 0) goto L_0x00b2
            com.google.android.gms.internal.ads.zzro r0 = r15.zzi     // Catch:{ IllegalStateException -> 0x0361 }
            boolean r0 = r0.zzq()     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 != 0) goto L_0x0027
            r23.zzZ()     // Catch:{ IllegalStateException -> 0x0361 }
            r15.zzT = r13     // Catch:{ IllegalStateException -> 0x0361 }
            r23.zzau()     // Catch:{ IllegalStateException -> 0x0361 }
            boolean r0 = r15.zzR     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 == 0) goto L_0x013c
        L_0x00b2:
            boolean r0 = r15.zzad     // Catch:{ IllegalStateException -> 0x0361 }
            r0 = r0 ^ r14
            com.google.android.gms.internal.ads.zzdy.zzf(r0)     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzkn r0 = r23.zzj()     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzht r1 = r15.zzh     // Catch:{ IllegalStateException -> 0x0361 }
            r1.zzb()     // Catch:{ IllegalStateException -> 0x0361 }
        L_0x00c1:
            com.google.android.gms.internal.ads.zzht r1 = r15.zzh     // Catch:{ IllegalStateException -> 0x0361 }
            r1.zzb()     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzht r1 = r15.zzh     // Catch:{ IllegalStateException -> 0x0361 }
            int r1 = r15.zzbd(r0, r1, r13)     // Catch:{ IllegalStateException -> 0x0361 }
            r2 = -5
            if (r1 == r2) goto L_0x011c
            r2 = -4
            if (r1 == r2) goto L_0x00d3
            goto L_0x011f
        L_0x00d3:
            com.google.android.gms.internal.ads.zzht r1 = r15.zzh     // Catch:{ IllegalStateException -> 0x0361 }
            boolean r1 = r1.zzg()     // Catch:{ IllegalStateException -> 0x0361 }
            if (r1 == 0) goto L_0x00de
            r15.zzad = r14     // Catch:{ IllegalStateException -> 0x0361 }
            goto L_0x011f
        L_0x00de:
            boolean r1 = r15.zzaf     // Catch:{ IllegalStateException -> 0x0361 }
            if (r1 == 0) goto L_0x00ef
            com.google.android.gms.internal.ads.zzam r1 = r15.zzm     // Catch:{ IllegalStateException -> 0x0361 }
            r1.getClass()
            r15.zzn = r1     // Catch:{ IllegalStateException -> 0x0361 }
            r2 = 0
            r15.zzag(r1, r2)     // Catch:{ IllegalStateException -> 0x0361 }
            r15.zzaf = r13     // Catch:{ IllegalStateException -> 0x0361 }
        L_0x00ef:
            com.google.android.gms.internal.ads.zzht r1 = r15.zzh     // Catch:{ IllegalStateException -> 0x0361 }
            r1.zzk()     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzam r1 = r15.zzm     // Catch:{ IllegalStateException -> 0x0361 }
            if (r1 == 0) goto L_0x010f
            java.lang.String r1 = r1.zzm     // Catch:{ IllegalStateException -> 0x0361 }
            if (r1 == 0) goto L_0x010f
            java.lang.String r2 = "audio/opus"
            boolean r1 = r1.equals(r2)     // Catch:{ IllegalStateException -> 0x0361 }
            if (r1 == 0) goto L_0x010f
            com.google.android.gms.internal.ads.zzql r1 = r15.zzl     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzht r2 = r15.zzh     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzam r3 = r15.zzm     // Catch:{ IllegalStateException -> 0x0361 }
            java.util.List r3 = r3.zzo     // Catch:{ IllegalStateException -> 0x0361 }
            r1.zza(r2, r3)     // Catch:{ IllegalStateException -> 0x0361 }
        L_0x010f:
            com.google.android.gms.internal.ads.zzro r1 = r15.zzi     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzht r2 = r15.zzh     // Catch:{ IllegalStateException -> 0x0361 }
            boolean r1 = r1.zzp(r2)     // Catch:{ IllegalStateException -> 0x0361 }
            if (r1 != 0) goto L_0x00c1
            r15.zzS = r14     // Catch:{ IllegalStateException -> 0x0361 }
            goto L_0x011f
        L_0x011c:
            r15.zzY(r0)     // Catch:{ IllegalStateException -> 0x0361 }
        L_0x011f:
            com.google.android.gms.internal.ads.zzro r0 = r15.zzi     // Catch:{ IllegalStateException -> 0x0361 }
            boolean r1 = r0.zzq()     // Catch:{ IllegalStateException -> 0x0361 }
            if (r1 == 0) goto L_0x012a
            r0.zzk()     // Catch:{ IllegalStateException -> 0x0361 }
        L_0x012a:
            com.google.android.gms.internal.ads.zzro r0 = r15.zzi     // Catch:{ IllegalStateException -> 0x0361 }
            boolean r0 = r0.zzq()     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 != 0) goto L_0x0027
            boolean r0 = r15.zzad     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 != 0) goto L_0x0027
            boolean r0 = r15.zzT     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 == 0) goto L_0x013c
            goto L_0x0027
        L_0x013c:
            android.os.Trace.endSection()     // Catch:{ IllegalStateException -> 0x0361 }
            r1 = r15
            r2 = 1
            r19 = 0
            goto L_0x0356
        L_0x0145:
            com.google.android.gms.internal.ads.zzrt r0 = r15.zzt     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 == 0) goto L_0x0344
            r23.zzh()     // Catch:{ IllegalStateException -> 0x033f }
            long r9 = android.os.SystemClock.elapsedRealtime()     // Catch:{ IllegalStateException -> 0x033f }
            java.lang.String r0 = "drainAndFeed"
            int r1 = com.google.android.gms.internal.ads.zzfk.zza     // Catch:{ IllegalStateException -> 0x033f }
            android.os.Trace.beginSection(r0)     // Catch:{ IllegalStateException -> 0x033f }
        L_0x0157:
            boolean r0 = r23.zzaN()     // Catch:{ IllegalStateException -> 0x033f }
            if (r0 != 0) goto L_0x027a
            boolean r0 = r15.zzG     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 == 0) goto L_0x017e
            boolean r0 = r15.zzZ     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 == 0) goto L_0x017e
            com.google.android.gms.internal.ads.zzrt r0 = r15.zzt     // Catch:{ IllegalStateException -> 0x016e }
            android.media.MediaCodec$BufferInfo r1 = r15.zzj     // Catch:{ IllegalStateException -> 0x016e }
            int r0 = r0.zzb(r1)     // Catch:{ IllegalStateException -> 0x016e }
            goto L_0x0186
        L_0x016e:
            r23.zzaG()     // Catch:{ IllegalStateException -> 0x0361 }
            boolean r0 = r15.zzae     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 == 0) goto L_0x0178
            r23.zzaw()     // Catch:{ IllegalStateException -> 0x0361 }
        L_0x0178:
            r2 = r9
            r1 = r15
            r19 = 0
            goto L_0x0327
        L_0x017e:
            com.google.android.gms.internal.ads.zzrt r0 = r15.zzt     // Catch:{ IllegalStateException -> 0x0361 }
            android.media.MediaCodec$BufferInfo r1 = r15.zzj     // Catch:{ IllegalStateException -> 0x0361 }
            int r0 = r0.zzb(r1)     // Catch:{ IllegalStateException -> 0x0361 }
        L_0x0186:
            if (r0 >= 0) goto L_0x01c1
            r1 = -2
            if (r0 != r1) goto L_0x01b1
            r15.zzaa = r14     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzrt r0 = r15.zzt     // Catch:{ IllegalStateException -> 0x0361 }
            android.media.MediaFormat r0 = r0.zzc()     // Catch:{ IllegalStateException -> 0x0361 }
            int r1 = r15.zzB     // Catch:{ IllegalStateException -> 0x0361 }
            if (r1 == 0) goto L_0x01ac
            java.lang.String r1 = "width"
            int r1 = r0.getInteger(r1)     // Catch:{ IllegalStateException -> 0x0361 }
            r2 = 32
            if (r1 != r2) goto L_0x01ac
            java.lang.String r1 = "height"
            int r1 = r0.getInteger(r1)     // Catch:{ IllegalStateException -> 0x0361 }
            if (r1 != r2) goto L_0x01ac
            r15.zzJ = r14     // Catch:{ IllegalStateException -> 0x0361 }
            goto L_0x01cc
        L_0x01ac:
            r15.zzv = r0     // Catch:{ IllegalStateException -> 0x0361 }
            r15.zzw = r14     // Catch:{ IllegalStateException -> 0x0361 }
            goto L_0x01cc
        L_0x01b1:
            boolean r0 = r15.zzK     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 == 0) goto L_0x0178
            boolean r0 = r15.zzad     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 != 0) goto L_0x01bd
            int r0 = r15.zzW     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 != r11) goto L_0x0178
        L_0x01bd:
            r23.zzaG()     // Catch:{ IllegalStateException -> 0x0361 }
            goto L_0x0178
        L_0x01c1:
            boolean r1 = r15.zzJ     // Catch:{ IllegalStateException -> 0x0361 }
            if (r1 == 0) goto L_0x01d4
            r15.zzJ = r13     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzrt r1 = r15.zzt     // Catch:{ IllegalStateException -> 0x0361 }
            r1.zzn(r0, r13)     // Catch:{ IllegalStateException -> 0x0361 }
        L_0x01cc:
            r2 = r9
            r1 = r15
            r16 = 2
            r19 = 0
            goto L_0x0316
        L_0x01d4:
            android.media.MediaCodec$BufferInfo r1 = r15.zzj     // Catch:{ IllegalStateException -> 0x0361 }
            int r2 = r1.size     // Catch:{ IllegalStateException -> 0x0361 }
            if (r2 != 0) goto L_0x01e4
            int r1 = r1.flags     // Catch:{ IllegalStateException -> 0x0361 }
            r1 = r1 & 4
            if (r1 == 0) goto L_0x01e4
            r23.zzaG()     // Catch:{ IllegalStateException -> 0x0361 }
            goto L_0x0178
        L_0x01e4:
            r15.zzN = r0     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzrt r1 = r15.zzt     // Catch:{ IllegalStateException -> 0x0361 }
            java.nio.ByteBuffer r0 = r1.zzg(r0)     // Catch:{ IllegalStateException -> 0x0361 }
            r15.zzO = r0     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 == 0) goto L_0x0203
            android.media.MediaCodec$BufferInfo r1 = r15.zzj     // Catch:{ IllegalStateException -> 0x0361 }
            int r1 = r1.offset     // Catch:{ IllegalStateException -> 0x0361 }
            r0.position(r1)     // Catch:{ IllegalStateException -> 0x0361 }
            java.nio.ByteBuffer r0 = r15.zzO     // Catch:{ IllegalStateException -> 0x0361 }
            android.media.MediaCodec$BufferInfo r1 = r15.zzj     // Catch:{ IllegalStateException -> 0x0361 }
            int r2 = r1.offset     // Catch:{ IllegalStateException -> 0x0361 }
            int r1 = r1.size     // Catch:{ IllegalStateException -> 0x0361 }
            int r2 = r2 + r1
            r0.limit(r2)     // Catch:{ IllegalStateException -> 0x0361 }
        L_0x0203:
            boolean r0 = r15.zzH     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 == 0) goto L_0x0224
            android.media.MediaCodec$BufferInfo r0 = r15.zzj     // Catch:{ IllegalStateException -> 0x0361 }
            long r1 = r0.presentationTimeUs     // Catch:{ IllegalStateException -> 0x0361 }
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 != 0) goto L_0x0224
            int r1 = r0.flags     // Catch:{ IllegalStateException -> 0x0361 }
            r1 = r1 & 4
            if (r1 == 0) goto L_0x0224
            long r1 = r15.zzab     // Catch:{ IllegalStateException -> 0x0361 }
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x0224
            r0.presentationTimeUs = r1     // Catch:{ IllegalStateException -> 0x0361 }
        L_0x0224:
            android.media.MediaCodec$BufferInfo r0 = r15.zzj     // Catch:{ IllegalStateException -> 0x0361 }
            long r0 = r0.presentationTimeUs     // Catch:{ IllegalStateException -> 0x0361 }
            long r2 = r23.zzf()     // Catch:{ IllegalStateException -> 0x0361 }
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x0232
            r0 = 1
            goto L_0x0233
        L_0x0232:
            r0 = 0
        L_0x0233:
            r15.zzP = r0     // Catch:{ IllegalStateException -> 0x0361 }
            long r0 = r15.zzac     // Catch:{ IllegalStateException -> 0x0361 }
            android.media.MediaCodec$BufferInfo r2 = r15.zzj     // Catch:{ IllegalStateException -> 0x0361 }
            long r2 = r2.presentationTimeUs     // Catch:{ IllegalStateException -> 0x0361 }
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L_0x0241
            r0 = 1
            goto L_0x0242
        L_0x0241:
            r0 = 0
        L_0x0242:
            r15.zzQ = r0     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzrz r0 = r15.zzag     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzfh r0 = r0.zzd     // Catch:{ IllegalStateException -> 0x0361 }
            java.lang.Object r0 = r0.zzc(r2)     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzam r0 = (com.google.android.gms.internal.ads.zzam) r0     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 != 0) goto L_0x0262
            boolean r1 = r15.zzai     // Catch:{ IllegalStateException -> 0x0361 }
            if (r1 == 0) goto L_0x0262
            android.media.MediaFormat r1 = r15.zzv     // Catch:{ IllegalStateException -> 0x0361 }
            if (r1 == 0) goto L_0x0262
            com.google.android.gms.internal.ads.zzrz r0 = r15.zzag     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzfh r0 = r0.zzd     // Catch:{ IllegalStateException -> 0x0361 }
            java.lang.Object r0 = r0.zzb()     // Catch:{ IllegalStateException -> 0x0361 }
            com.google.android.gms.internal.ads.zzam r0 = (com.google.android.gms.internal.ads.zzam) r0     // Catch:{ IllegalStateException -> 0x0361 }
        L_0x0262:
            if (r0 == 0) goto L_0x0267
            r15.zzn = r0     // Catch:{ IllegalStateException -> 0x0361 }
            goto L_0x026f
        L_0x0267:
            boolean r0 = r15.zzw     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 == 0) goto L_0x027a
            com.google.android.gms.internal.ads.zzam r0 = r15.zzn     // Catch:{ IllegalStateException -> 0x0361 }
            if (r0 == 0) goto L_0x027a
        L_0x026f:
            com.google.android.gms.internal.ads.zzam r0 = r15.zzn     // Catch:{ IllegalStateException -> 0x0361 }
            android.media.MediaFormat r1 = r15.zzv     // Catch:{ IllegalStateException -> 0x0361 }
            r15.zzag(r0, r1)     // Catch:{ IllegalStateException -> 0x0361 }
            r15.zzw = r13     // Catch:{ IllegalStateException -> 0x0361 }
            r15.zzai = r13     // Catch:{ IllegalStateException -> 0x0361 }
        L_0x027a:
            boolean r0 = r15.zzG     // Catch:{ IllegalStateException -> 0x033f }
            if (r0 == 0) goto L_0x02d6
            boolean r0 = r15.zzZ     // Catch:{ IllegalStateException -> 0x02d1 }
            if (r0 == 0) goto L_0x02d6
            com.google.android.gms.internal.ads.zzrt r6 = r15.zzt     // Catch:{ IllegalStateException -> 0x02b7 }
            java.nio.ByteBuffer r7 = r15.zzO     // Catch:{ IllegalStateException -> 0x02b7 }
            int r8 = r15.zzN     // Catch:{ IllegalStateException -> 0x02b7 }
            android.media.MediaCodec$BufferInfo r0 = r15.zzj     // Catch:{ IllegalStateException -> 0x02b7 }
            int r12 = r0.flags     // Catch:{ IllegalStateException -> 0x02b7 }
            r16 = 1
            long r4 = r0.presentationTimeUs     // Catch:{ IllegalStateException -> 0x02b7 }
            boolean r0 = r15.zzP     // Catch:{ IllegalStateException -> 0x02b7 }
            boolean r2 = r15.zzQ     // Catch:{ IllegalStateException -> 0x02b7 }
            com.google.android.gms.internal.ads.zzam r3 = r15.zzn     // Catch:{ IllegalStateException -> 0x02b7 }
            r1 = r23
            r17 = r2
            r18 = r3
            r2 = r24
            r19 = r4
            r4 = r26
            r21 = r9
            r9 = r12
            r10 = r16
            r16 = 2
            r11 = r19
            r19 = 0
            r13 = r0
            r14 = r17
            r15 = r18
            boolean r0 = r1.zzam(r2, r4, r6, r7, r8, r9, r10, r11, r13, r14, r15)     // Catch:{ IllegalStateException -> 0x02bb }
            goto L_0x02fa
        L_0x02b7:
            r21 = r9
            r19 = 0
        L_0x02bb:
            r23.zzaG()     // Catch:{ IllegalStateException -> 0x02cb }
            r15 = r23
            boolean r0 = r15.zzae     // Catch:{ IllegalStateException -> 0x033c }
            if (r0 == 0) goto L_0x02c7
            r23.zzaw()     // Catch:{ IllegalStateException -> 0x033c }
        L_0x02c7:
            r1 = r15
        L_0x02c8:
            r2 = r21
            goto L_0x0327
        L_0x02cb:
            r0 = move-exception
            r2 = 1
        L_0x02cd:
            r1 = r23
            goto L_0x0366
        L_0x02d1:
            r0 = move-exception
            r19 = 0
            goto L_0x033d
        L_0x02d6:
            r21 = r9
            r16 = 2
            r19 = 0
            com.google.android.gms.internal.ads.zzrt r6 = r15.zzt     // Catch:{ IllegalStateException -> 0x033c }
            java.nio.ByteBuffer r7 = r15.zzO     // Catch:{ IllegalStateException -> 0x033c }
            int r8 = r15.zzN     // Catch:{ IllegalStateException -> 0x033c }
            android.media.MediaCodec$BufferInfo r0 = r15.zzj     // Catch:{ IllegalStateException -> 0x033c }
            int r9 = r0.flags     // Catch:{ IllegalStateException -> 0x033c }
            r10 = 1
            long r11 = r0.presentationTimeUs     // Catch:{ IllegalStateException -> 0x033c }
            boolean r13 = r15.zzP     // Catch:{ IllegalStateException -> 0x033c }
            boolean r14 = r15.zzQ     // Catch:{ IllegalStateException -> 0x033c }
            com.google.android.gms.internal.ads.zzam r0 = r15.zzn     // Catch:{ IllegalStateException -> 0x033c }
            r1 = r23
            r2 = r24
            r4 = r26
            r15 = r0
            boolean r0 = r1.zzam(r2, r4, r6, r7, r8, r9, r10, r11, r13, r14, r15)     // Catch:{ IllegalStateException -> 0x0338 }
        L_0x02fa:
            if (r0 == 0) goto L_0x0324
            r1 = r23
            android.media.MediaCodec$BufferInfo r0 = r1.zzj     // Catch:{ IllegalStateException -> 0x035e }
            long r2 = r0.presentationTimeUs     // Catch:{ IllegalStateException -> 0x035e }
            r1.zzai(r2)     // Catch:{ IllegalStateException -> 0x035e }
            android.media.MediaCodec$BufferInfo r0 = r1.zzj     // Catch:{ IllegalStateException -> 0x035e }
            int r0 = r0.flags     // Catch:{ IllegalStateException -> 0x035e }
            r0 = r0 & 4
            r23.zzaI()     // Catch:{ IllegalStateException -> 0x035e }
            if (r0 == 0) goto L_0x0314
            r23.zzaG()     // Catch:{ IllegalStateException -> 0x035e }
            goto L_0x02c8
        L_0x0314:
            r2 = r21
        L_0x0316:
            boolean r0 = r1.zzaP(r2)     // Catch:{ IllegalStateException -> 0x035e }
            if (r0 != 0) goto L_0x031d
            goto L_0x0327
        L_0x031d:
            r15 = r1
            r9 = r2
            r11 = 2
            r13 = 0
            r14 = 1
            goto L_0x0157
        L_0x0324:
            r1 = r23
            goto L_0x02c8
        L_0x0327:
            boolean r0 = r23.zzaM()     // Catch:{ IllegalStateException -> 0x035e }
            if (r0 == 0) goto L_0x0333
            boolean r0 = r1.zzaP(r2)     // Catch:{ IllegalStateException -> 0x035e }
            if (r0 != 0) goto L_0x0327
        L_0x0333:
            android.os.Trace.endSection()     // Catch:{ IllegalStateException -> 0x035e }
            r2 = 1
            goto L_0x0356
        L_0x0338:
            r0 = move-exception
            r1 = r23
            goto L_0x035f
        L_0x033c:
            r0 = move-exception
        L_0x033d:
            r1 = r15
            goto L_0x035f
        L_0x033f:
            r0 = move-exception
            r1 = r15
            r19 = 0
            goto L_0x035f
        L_0x0344:
            r1 = r15
            r19 = 0
            com.google.android.gms.internal.ads.zzid r0 = r1.zza     // Catch:{ IllegalStateException -> 0x035e }
            int r2 = r0.zzd     // Catch:{ IllegalStateException -> 0x035e }
            int r3 = r23.zzd(r24)     // Catch:{ IllegalStateException -> 0x035e }
            int r2 = r2 + r3
            r0.zzd = r2     // Catch:{ IllegalStateException -> 0x035e }
            r2 = 1
            r1.zzaO(r2)     // Catch:{ IllegalStateException -> 0x035c }
        L_0x0356:
            com.google.android.gms.internal.ads.zzid r0 = r1.zza     // Catch:{ IllegalStateException -> 0x035c }
            r0.zza()     // Catch:{ IllegalStateException -> 0x035c }
            return
        L_0x035c:
            r0 = move-exception
            goto L_0x0366
        L_0x035e:
            r0 = move-exception
        L_0x035f:
            r2 = 1
            goto L_0x0366
        L_0x0361:
            r0 = move-exception
            r1 = r15
            r2 = 1
            r19 = 0
        L_0x0366:
            int r3 = com.google.android.gms.internal.ads.zzfk.zza
            r4 = 21
            if (r3 < r4) goto L_0x0371
            boolean r5 = r0 instanceof android.media.MediaCodec.CodecException
            if (r5 == 0) goto L_0x0371
            goto L_0x0386
        L_0x0371:
            java.lang.StackTraceElement[] r5 = r0.getStackTrace()
            int r6 = r5.length
            if (r6 <= 0) goto L_0x03af
            r5 = r5[r19]
            java.lang.String r5 = r5.getClassName()
            java.lang.String r6 = "android.media.MediaCodec"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x03af
        L_0x0386:
            r1.zzad(r0)
            if (r3 < r4) goto L_0x039a
            boolean r3 = r0 instanceof android.media.MediaCodec.CodecException
            if (r3 == 0) goto L_0x039a
            r3 = r0
            android.media.MediaCodec$CodecException r3 = (android.media.MediaCodec.CodecException) r3
            boolean r3 = r3.isRecoverable()
            if (r3 == 0) goto L_0x039a
            r14 = 1
            goto L_0x039b
        L_0x039a:
            r14 = 0
        L_0x039b:
            if (r14 == 0) goto L_0x03a0
            r23.zzaw()
        L_0x03a0:
            com.google.android.gms.internal.ads.zzrw r2 = r1.zzA
            com.google.android.gms.internal.ads.zzru r0 = r1.zzar(r0, r2)
            com.google.android.gms.internal.ads.zzam r2 = r1.zzm
            r3 = 4003(0xfa3, float:5.61E-42)
            com.google.android.gms.internal.ads.zzil r0 = r1.zzi(r0, r2, r14, r3)
            throw r0
        L_0x03af:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzsa.zzR(long, long):void");
    }

    public boolean zzS() {
        return this.zzae;
    }

    public boolean zzT() {
        if (this.zzm != null) {
            if (zzO() || zzaN()) {
                return true;
            }
            if (this.zzL != C.TIME_UNSET) {
                zzh();
                if (SystemClock.elapsedRealtime() >= this.zzL) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final int zzU(zzam zzam) throws zzil {
        try {
            return zzW(this.zzd, zzam);
        } catch (zzsj e10) {
            throw zzi(e10, zzam, false, PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED);
        }
    }

    /* access modifiers changed from: protected */
    public float zzV(float f10, zzam zzam, zzam[] zzamArr) {
        throw null;
    }

    /* access modifiers changed from: protected */
    public abstract int zzW(zzsc zzsc, zzam zzam) throws zzsj;

    /* access modifiers changed from: protected */
    public zzie zzX(zzrw zzrw, zzam zzam, zzam zzam2) {
        throw null;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0060, code lost:
        if (zzaL() == false) goto L_0x00bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x008c, code lost:
        if (zzaL() == false) goto L_0x00bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00a0, code lost:
        if (zzaL() == false) goto L_0x00bc;
     */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00d5 A[RETURN] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.android.gms.internal.ads.zzie zzY(com.google.android.gms.internal.ads.zzkn r12) throws com.google.android.gms.internal.ads.zzil {
        /*
            r11 = this;
            r0 = 1
            r11.zzaf = r0
            com.google.android.gms.internal.ads.zzam r4 = r12.zza
            r4.getClass()
            java.lang.String r1 = r4.zzm
            r2 = 0
            if (r1 == 0) goto L_0x00e7
            com.google.android.gms.internal.ads.zzra r12 = r12.zzb
            r11.zzak = r12
            r11.zzm = r4
            boolean r1 = r11.zzR
            r3 = 0
            if (r1 == 0) goto L_0x001b
            r11.zzT = r0
            return r3
        L_0x001b:
            com.google.android.gms.internal.ads.zzrt r1 = r11.zzt
            if (r1 != 0) goto L_0x0025
            r11.zzy = r3
            r11.zzau()
            return r3
        L_0x0025:
            com.google.android.gms.internal.ads.zzrw r3 = r11.zzA
            com.google.android.gms.internal.ads.zzam r5 = r11.zzu
            com.google.android.gms.internal.ads.zzra r6 = r11.zzaj
            if (r6 != r12) goto L_0x00d6
            if (r12 == r6) goto L_0x0031
            r12 = 1
            goto L_0x0032
        L_0x0031:
            r12 = 0
        L_0x0032:
            if (r12 == 0) goto L_0x003d
            int r6 = com.google.android.gms.internal.ads.zzfk.zza
            r7 = 23
            if (r6 < r7) goto L_0x003b
            goto L_0x003d
        L_0x003b:
            r6 = 0
            goto L_0x003e
        L_0x003d:
            r6 = 1
        L_0x003e:
            com.google.android.gms.internal.ads.zzdy.zzf(r6)
            com.google.android.gms.internal.ads.zzie r6 = r11.zzX(r3, r5, r4)
            int r7 = r6.zzd
            r8 = 3
            r9 = 16
            r10 = 2
            if (r7 == 0) goto L_0x00b8
            if (r7 == r0) goto L_0x008f
            if (r7 == r10) goto L_0x0063
            boolean r0 = r11.zzaQ(r4)
            if (r0 != 0) goto L_0x0058
            goto L_0x0095
        L_0x0058:
            r11.zzu = r4
            if (r12 == 0) goto L_0x00bb
            boolean r12 = r11.zzaL()
            if (r12 != 0) goto L_0x00bb
            goto L_0x00bc
        L_0x0063:
            boolean r7 = r11.zzaQ(r4)
            if (r7 != 0) goto L_0x006a
            goto L_0x0095
        L_0x006a:
            r11.zzU = r0
            r11.zzV = r0
            int r7 = r11.zzB
            if (r7 == r10) goto L_0x0082
            if (r7 != r0) goto L_0x0081
            int r7 = r4.zzr
            int r9 = r5.zzr
            if (r7 != r9) goto L_0x0081
            int r7 = r4.zzs
            int r9 = r5.zzs
            if (r7 != r9) goto L_0x0081
            goto L_0x0082
        L_0x0081:
            r0 = 0
        L_0x0082:
            r11.zzI = r0
            r11.zzu = r4
            if (r12 == 0) goto L_0x00bb
            boolean r12 = r11.zzaL()
            if (r12 != 0) goto L_0x00bb
            goto L_0x00bc
        L_0x008f:
            boolean r7 = r11.zzaQ(r4)
            if (r7 != 0) goto L_0x0098
        L_0x0095:
            r10 = 16
            goto L_0x00bc
        L_0x0098:
            r11.zzu = r4
            if (r12 == 0) goto L_0x00a3
            boolean r12 = r11.zzaL()
            if (r12 != 0) goto L_0x00bb
            goto L_0x00bc
        L_0x00a3:
            boolean r12 = r11.zzY
            if (r12 == 0) goto L_0x00bb
            r11.zzW = r0
            boolean r12 = r11.zzD
            if (r12 != 0) goto L_0x00b5
            boolean r12 = r11.zzF
            if (r12 == 0) goto L_0x00b2
            goto L_0x00b5
        L_0x00b2:
            r11.zzX = r0
            goto L_0x00bb
        L_0x00b5:
            r11.zzX = r8
            goto L_0x00bc
        L_0x00b8:
            r11.zzaa()
        L_0x00bb:
            r10 = 0
        L_0x00bc:
            int r12 = r6.zzd
            if (r12 == 0) goto L_0x00d5
            com.google.android.gms.internal.ads.zzrt r12 = r11.zzt
            if (r12 != r1) goto L_0x00c8
            int r12 = r11.zzX
            if (r12 != r8) goto L_0x00d5
        L_0x00c8:
            com.google.android.gms.internal.ads.zzie r12 = new com.google.android.gms.internal.ads.zzie
            java.lang.String r2 = r3.zza
            r0 = 0
            r1 = r12
            r3 = r5
            r5 = r0
            r6 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            return r12
        L_0x00d5:
            return r6
        L_0x00d6:
            r11.zzaa()
            com.google.android.gms.internal.ads.zzie r12 = new com.google.android.gms.internal.ads.zzie
            java.lang.String r2 = r3.zza
            r0 = 0
            r6 = 128(0x80, float:1.794E-43)
            r1 = r12
            r3 = r5
            r5 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            return r12
        L_0x00e7:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            r12.<init>()
            r0 = 4005(0xfa5, float:5.612E-42)
            com.google.android.gms.internal.ads.zzil r12 = r11.zzi(r12, r4, r2, r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzsa.zzY(com.google.android.gms.internal.ads.zzkn):com.google.android.gms.internal.ads.zzie");
    }

    /* access modifiers changed from: protected */
    public final boolean zzaA() {
        boolean z10;
        if (this.zzt == null) {
            return false;
        }
        int i10 = this.zzX;
        if (i10 == 3 || this.zzD || ((this.zzE && !this.zzaa) || (this.zzF && this.zzZ))) {
            zzaw();
            return true;
        }
        if (i10 == 2) {
            int i11 = zzfk.zza;
            if (i11 >= 23) {
                z10 = true;
            } else {
                z10 = false;
            }
            zzdy.zzf(z10);
            if (i11 >= 23) {
                try {
                    zzaK();
                } catch (zzil e10) {
                    zzes.zzg("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e10);
                    zzaw();
                    return true;
                }
            }
        }
        zzah();
        return false;
    }

    /* access modifiers changed from: protected */
    public final boolean zzaB() {
        return this.zzR;
    }

    /* access modifiers changed from: protected */
    public final boolean zzaC(zzam zzam) {
        return this.zzak == null && zzan(zzam);
    }

    /* access modifiers changed from: protected */
    public boolean zzaD(zzrw zzrw) {
        return true;
    }

    /* access modifiers changed from: protected */
    public abstract zzrr zzab(zzrw zzrw, zzam zzam, @Nullable MediaCrypto mediaCrypto, float f10);

    /* access modifiers changed from: protected */
    public abstract List zzac(zzsc zzsc, zzam zzam, boolean z10) throws zzsj;

    /* access modifiers changed from: protected */
    public void zzad(Exception exc) {
        throw null;
    }

    /* access modifiers changed from: protected */
    public void zzae(String str, zzrr zzrr, long j10, long j11) {
        throw null;
    }

    /* access modifiers changed from: protected */
    public void zzaf(String str) {
        throw null;
    }

    /* access modifiers changed from: protected */
    public void zzag(zzam zzam, @Nullable MediaFormat mediaFormat) throws zzil {
        throw null;
    }

    /* access modifiers changed from: protected */
    public void zzai(long j10) {
        this.zzah = j10;
        while (!this.zzk.isEmpty() && j10 >= ((zzrz) this.zzk.peek()).zzb) {
            zzaJ((zzrz) this.zzk.poll());
            zzaj();
        }
    }

    /* access modifiers changed from: protected */
    public void zzaj() {
    }

    /* access modifiers changed from: protected */
    public void zzak(zzht zzht) throws zzil {
        throw null;
    }

    /* access modifiers changed from: protected */
    public void zzal() throws zzil {
    }

    /* access modifiers changed from: protected */
    public abstract boolean zzam(long j10, long j11, @Nullable zzrt zzrt, @Nullable ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, zzam zzam) throws zzil;

    /* access modifiers changed from: protected */
    public boolean zzan(zzam zzam) {
        return false;
    }

    /* access modifiers changed from: protected */
    public final float zzao() {
        return this.zzr;
    }

    /* access modifiers changed from: protected */
    public final long zzap() {
        return this.zzag.zzc;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final zzrt zzaq() {
        return this.zzt;
    }

    /* access modifiers changed from: protected */
    public zzru zzar(Throwable th2, @Nullable zzrw zzrw) {
        return new zzru(th2, zzrw);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final zzrw zzas() {
        return this.zzA;
    }

    /* access modifiers changed from: protected */
    public void zzat(zzht zzht) throws zzil {
    }

    /* access modifiers changed from: protected */
    public final void zzau() throws zzil {
        zzam zzam;
        if (this.zzt == null && !this.zzR && (zzam = this.zzm) != null) {
            if (zzaC(zzam)) {
                zzam zzam2 = this.zzm;
                zzZ();
                String str = zzam2.zzm;
                if (MimeTypes.AUDIO_AAC.equals(str) || MimeTypes.AUDIO_MPEG.equals(str) || MimeTypes.AUDIO_OPUS.equals(str)) {
                    this.zzi.zzo(32);
                } else {
                    this.zzi.zzo(1);
                }
                this.zzR = true;
                return;
            }
            zzra zzra = this.zzak;
            this.zzaj = zzra;
            zzam zzam3 = this.zzm;
            String str2 = zzam3.zzm;
            if (zzra != null) {
                boolean z10 = zzrb.zza;
            }
            try {
                if (this.zzy == null) {
                    List zzac2 = zzac(this.zzd, zzam3, false);
                    zzac2.isEmpty();
                    this.zzy = new ArrayDeque();
                    if (!zzac2.isEmpty()) {
                        this.zzy.add((zzrw) zzac2.get(0));
                    }
                    this.zzz = null;
                }
                if (!this.zzy.isEmpty()) {
                    zzrw zzrw = (zzrw) this.zzy.peekFirst();
                    while (this.zzt == null) {
                        zzrw zzrw2 = (zzrw) this.zzy.peekFirst();
                        if (zzaD(zzrw2)) {
                            try {
                                zzaF(zzrw2, (MediaCrypto) null);
                            } catch (Exception e10) {
                                if (zzrw2 == zzrw) {
                                    zzes.zzf("MediaCodecRenderer", "Preferred decoder instantiation failed. Sleeping for 50ms then retrying.");
                                    Thread.sleep(50);
                                    zzaF(zzrw2, (MediaCrypto) null);
                                } else {
                                    throw e10;
                                }
                            } catch (Exception e11) {
                                zzes.zzg("MediaCodecRenderer", "Failed to initialize decoder: ".concat(String.valueOf(zzrw2)), e11);
                                this.zzy.removeFirst();
                                zzry zzry = new zzry(this.zzm, (Throwable) e11, false, zzrw2);
                                zzad(zzry);
                                zzry zzry2 = this.zzz;
                                if (zzry2 == null) {
                                    this.zzz = zzry;
                                } else {
                                    this.zzz = zzry.zza(zzry2, zzry);
                                }
                                if (this.zzy.isEmpty()) {
                                    throw this.zzz;
                                }
                            }
                        } else {
                            return;
                        }
                    }
                    this.zzy = null;
                    return;
                }
                throw new zzry(this.zzm, (Throwable) null, false, -49999);
            } catch (zzsj e12) {
                throw new zzry(this.zzm, (Throwable) e12, false, -49998);
            } catch (zzry e13) {
                throw zzi(e13, this.zzm, false, PlaybackException.ERROR_CODE_DECODER_INIT_FAILED);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void zzav(zzam zzam) throws zzil {
    }

    /* access modifiers changed from: protected */
    public final void zzaw() {
        try {
            zzrt zzrt = this.zzt;
            if (zzrt != null) {
                zzrt.zzl();
                this.zza.zzb++;
                zzaf(this.zzA.zza);
            }
        } finally {
            this.zzt = null;
            this.zzo = null;
            this.zzaj = null;
            zzay();
        }
    }

    /* access modifiers changed from: protected */
    public void zzax() {
        zzaH();
        zzaI();
        this.zzL = C.TIME_UNSET;
        this.zzZ = false;
        this.zzY = false;
        this.zzI = false;
        this.zzJ = false;
        this.zzP = false;
        this.zzQ = false;
        this.zzab = C.TIME_UNSET;
        this.zzac = C.TIME_UNSET;
        this.zzah = C.TIME_UNSET;
        this.zzW = 0;
        this.zzX = 0;
        this.zzV = this.zzU ? 1 : 0;
    }

    /* access modifiers changed from: protected */
    public final void zzay() {
        zzax();
        this.zzy = null;
        this.zzA = null;
        this.zzu = null;
        this.zzv = null;
        this.zzw = false;
        this.zzaa = false;
        this.zzx = -1.0f;
        this.zzB = 0;
        this.zzC = false;
        this.zzD = false;
        this.zzE = false;
        this.zzF = false;
        this.zzG = false;
        this.zzH = false;
        this.zzK = false;
        this.zzU = false;
        this.zzV = 0;
        this.zzp = false;
    }

    /* access modifiers changed from: protected */
    public final boolean zzaz() throws zzil {
        boolean zzaA = zzaA();
        if (zzaA) {
            zzau();
        }
        return zzaA;
    }

    public final int zze() {
        return 8;
    }

    /* access modifiers changed from: protected */
    public void zzw() {
        this.zzm = null;
        zzaJ(zzrz.zza);
        this.zzk.clear();
        zzaA();
    }

    /* access modifiers changed from: protected */
    public void zzx(boolean z10, boolean z11) throws zzil {
        this.zza = new zzid();
    }

    /* access modifiers changed from: protected */
    public void zzy(long j10, boolean z10) throws zzil {
        this.zzad = false;
        this.zzae = false;
        if (this.zzR) {
            this.zzi.zzb();
            this.zzh.zzb();
            this.zzS = false;
            this.zzl.zzb();
        } else {
            zzaz();
        }
        zzfh zzfh = this.zzag.zzd;
        if (zzfh.zza() > 0) {
            this.zzaf = true;
        }
        zzfh.zze();
        this.zzk.clear();
    }

    /* access modifiers changed from: protected */
    public void zzz() {
        try {
            zzZ();
            zzaw();
        } finally {
            this.zzak = null;
        }
    }
}
