package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.TrafficStats;
import android.net.Uri;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.n0;
import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.overlay.zzl;
import com.google.android.gms.ads.internal.overlay.zzm;
import com.google.android.gms.ads.internal.overlay.zzo;
import com.google.android.gms.ads.internal.overlay.zzx;
import com.google.android.gms.ads.internal.overlay.zzz;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzb;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.common.util.Predicate;
import com.pokerstars.mpsrv.impl.SrvAppDelegateImpl;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

@VisibleForTesting
public class zzcfp extends WebViewClient implements zzcgv {
    public static final /* synthetic */ int zzb = 0;
    private boolean zzA;
    private int zzB;
    private boolean zzC;
    private final HashSet zzD;
    @Nullable
    private final zzecs zzE;
    private View.OnAttachStateChangeListener zzF;
    @Nullable
    protected zzbxb zza;
    private final zzcfi zzc;
    @Nullable
    private final zzaxe zzd;
    private final HashMap zze = new HashMap();
    private final Object zzf = new Object();
    private zza zzg;
    private zzo zzh;
    private zzcgt zzi;
    private zzcgu zzj;
    private zzbhh zzk;
    private zzbhj zzl;
    private zzddw zzm;
    private boolean zzn;
    private boolean zzo;
    private int zzp = 0;
    private String zzq = "";
    private String zzr = "";
    private boolean zzs;
    private boolean zzt;
    private boolean zzu;
    private zzz zzv;
    @Nullable
    private zzbre zzw;
    private zzb zzx;
    private zzbqz zzy;
    private boolean zzz;

    @VisibleForTesting
    public zzcfp(zzcfi zzcfi, @Nullable zzaxe zzaxe, boolean z10, zzbre zzbre, @Nullable zzbqz zzbqz, @Nullable zzecs zzecs) {
        this.zzd = zzaxe;
        this.zzc = zzcfi;
        this.zzs = z10;
        this.zzw = zzbre;
        this.zzy = null;
        this.zzD = new HashSet(Arrays.asList(((String) zzba.zzc().zzb(zzbbr.zzfw)).split(",")));
        this.zzE = zzecs;
    }

    @Nullable
    private static WebResourceResponse zzN() {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzaH)).booleanValue()) {
            return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
        }
        return null;
    }

    @Nullable
    private final WebResourceResponse zzO(String str, Map map) throws IOException {
        HttpURLConnection httpURLConnection;
        String str2;
        URL url = new URL(str);
        try {
            TrafficStats.setThreadStatsTag(264);
            int i10 = 0;
            while (true) {
                i10++;
                if (i10 <= 20) {
                    URLConnection openConnection = url.openConnection();
                    openConnection.setConnectTimeout(10000);
                    openConnection.setReadTimeout(10000);
                    for (Map.Entry entry : map.entrySet()) {
                        openConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                    if (openConnection instanceof HttpURLConnection) {
                        httpURLConnection = (HttpURLConnection) openConnection;
                        zzt.zzp().zzf(this.zzc.getContext(), this.zzc.zzn().zza, false, httpURLConnection, false, SrvAppDelegateImpl.MILLIS_IN_MINUTE);
                        zzbzz zzbzz = new zzbzz((String) null);
                        zzbzz.zzc(httpURLConnection, (byte[]) null);
                        int responseCode = httpURLConnection.getResponseCode();
                        zzbzz.zze(httpURLConnection, responseCode);
                        if (responseCode < 300 || responseCode >= 400) {
                            zzt.zzp();
                            zzt.zzp();
                            String contentType = httpURLConnection.getContentType();
                        } else {
                            String headerField = httpURLConnection.getHeaderField("Location");
                            if (headerField == null) {
                                throw new IOException("Missing Location header in redirect");
                            } else if (headerField.startsWith("tel:")) {
                                TrafficStats.clearThreadStatsTag();
                                return null;
                            } else {
                                URL url2 = new URL(url, headerField);
                                String protocol = url2.getProtocol();
                                if (protocol == null) {
                                    zzcaa.zzj("Protocol is null");
                                    WebResourceResponse zzN = zzN();
                                    TrafficStats.clearThreadStatsTag();
                                    return zzN;
                                } else if (protocol.equals("http") || protocol.equals("https")) {
                                    zzcaa.zze("Redirecting to " + headerField);
                                    httpURLConnection.disconnect();
                                    url = url2;
                                } else {
                                    zzcaa.zzj("Unsupported scheme: " + protocol);
                                    return zzN();
                                }
                            }
                        }
                    } else {
                        throw new IOException("Invalid protocol.");
                    }
                } else {
                    TrafficStats.clearThreadStatsTag();
                    throw new IOException("Too many redirects (20)");
                }
            }
            zzt.zzp();
            zzt.zzp();
            String contentType2 = httpURLConnection.getContentType();
            String str3 = "";
            if (TextUtils.isEmpty(contentType2)) {
                str2 = str3;
            } else {
                str2 = contentType2.split(";")[0].trim();
            }
            zzt.zzp();
            String contentType3 = httpURLConnection.getContentType();
            if (!TextUtils.isEmpty(contentType3)) {
                String[] split = contentType3.split(";");
                if (split.length != 1) {
                    int i11 = 1;
                    while (true) {
                        if (i11 >= split.length) {
                            break;
                        }
                        if (split[i11].trim().startsWith("charset")) {
                            String[] split2 = split[i11].trim().split("=");
                            if (split2.length > 1) {
                                str3 = split2[1].trim();
                                break;
                            }
                        }
                        i11++;
                    }
                }
            }
            String str4 = str3;
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            HashMap hashMap = new HashMap(headerFields.size());
            for (Map.Entry next : headerFields.entrySet()) {
                if (!(next.getKey() == null || next.getValue() == null || ((List) next.getValue()).isEmpty())) {
                    hashMap.put((String) next.getKey(), (String) ((List) next.getValue()).get(0));
                }
            }
            WebResourceResponse zzc2 = zzt.zzq().zzc(str2, str4, httpURLConnection.getResponseCode(), httpURLConnection.getResponseMessage(), hashMap, httpURLConnection.getInputStream());
            TrafficStats.clearThreadStatsTag();
            return zzc2;
        } finally {
            TrafficStats.clearThreadStatsTag();
        }
    }

    /* access modifiers changed from: private */
    public final void zzP(Map map, List list, String str) {
        if (zze.zzc()) {
            zze.zza("Received GMSG: ".concat(str));
            for (String str2 : map.keySet()) {
                zze.zza("  " + str2 + ": " + ((String) map.get(str2)));
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((zzbir) it.next()).zza(this.zzc, map);
        }
    }

    private final void zzQ() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.zzF;
        if (onAttachStateChangeListener != null) {
            ((View) this.zzc).removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
    }

    /* access modifiers changed from: private */
    public final void zzR(View view, zzbxb zzbxb, int i10) {
        if (zzbxb.zzi() && i10 > 0) {
            zzbxb.zzg(view);
            if (zzbxb.zzi()) {
                zzs.zza.postDelayed(new zzcfl(this, view, zzbxb, i10), 100);
            }
        }
    }

    private static final boolean zzS(zzcfi zzcfi) {
        if (zzcfi.zzD() != null) {
            return zzcfi.zzD().zzaj;
        }
        return false;
    }

    private static final boolean zzT(boolean z10, zzcfi zzcfi) {
        if (!z10 || zzcfi.zzO().zzi() || zzcfi.zzS().equals("interstitial_mb")) {
            return false;
        }
        return true;
    }

    public final void onAdClicked() {
        zza zza2 = this.zzg;
        if (zza2 != null) {
            zza2.onAdClicked();
        }
    }

    public final void onLoadResource(WebView webView, String str) {
        zze.zza("Loading resource: ".concat(String.valueOf(str)));
        Uri parse = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(parse.getScheme()) && "mobileads.google.com".equalsIgnoreCase(parse.getHost())) {
            zzj(parse);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001d, code lost:
        if (r1 == null) goto L_0x0025;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001f, code lost:
        r1.zza();
        r0.zzj = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0025, code lost:
        zzg();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0028, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0018, code lost:
        r0.zzz = true;
        r1 = r0.zzj;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onPageFinished(android.webkit.WebView r1, java.lang.String r2) {
        /*
            r0 = this;
            java.lang.Object r1 = r0.zzf
            monitor-enter(r1)
            com.google.android.gms.internal.ads.zzcfi r2 = r0.zzc     // Catch:{ all -> 0x0029 }
            boolean r2 = r2.zzaz()     // Catch:{ all -> 0x0029 }
            if (r2 == 0) goto L_0x0017
            java.lang.String r2 = "Blank page loaded, 1..."
            com.google.android.gms.ads.internal.util.zze.zza(r2)     // Catch:{ all -> 0x0029 }
            com.google.android.gms.internal.ads.zzcfi r2 = r0.zzc     // Catch:{ all -> 0x0029 }
            r2.zzU()     // Catch:{ all -> 0x0029 }
            monitor-exit(r1)     // Catch:{ all -> 0x0029 }
            return
        L_0x0017:
            monitor-exit(r1)     // Catch:{ all -> 0x0029 }
            r1 = 1
            r0.zzz = r1
            com.google.android.gms.internal.ads.zzcgu r1 = r0.zzj
            if (r1 == 0) goto L_0x0025
            r1.zza()
            r1 = 0
            r0.zzj = r1
        L_0x0025:
            r0.zzg()
            return
        L_0x0029:
            r2 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0029 }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcfp.onPageFinished(android.webkit.WebView, java.lang.String):void");
    }

    public final void onReceivedError(WebView webView, int i10, String str, String str2) {
        this.zzo = true;
        this.zzp = i10;
        this.zzq = str;
        this.zzr = str2;
    }

    @TargetApi(26)
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return this.zzc.zzay(renderProcessGoneDetail.didCrash(), renderProcessGoneDetail.rendererPriorityAtExit());
    }

    @Nullable
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return zzc(str, Collections.emptyMap());
    }

    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
                return true;
            default:
                switch (keyCode) {
                    case 126:
                    case 127:
                    case 128:
                    case 129:
                    case 130:
                        return true;
                    default:
                        return false;
                }
        }
    }

    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        zze.zza("AdWebView shouldOverrideUrlLoading: ".concat(String.valueOf(str)));
        Uri parse = Uri.parse(str);
        if (!"gmsg".equalsIgnoreCase(parse.getScheme()) || !"mobileads.google.com".equalsIgnoreCase(parse.getHost())) {
            if (this.zzn && webView == this.zzc.zzG()) {
                String scheme = parse.getScheme();
                if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                    zza zza2 = this.zzg;
                    if (zza2 != null) {
                        zza2.onAdClicked();
                        zzbxb zzbxb = this.zza;
                        if (zzbxb != null) {
                            zzbxb.zzh(str);
                        }
                        this.zzg = null;
                    }
                    zzddw zzddw = this.zzm;
                    if (zzddw != null) {
                        zzddw.zzbK();
                        this.zzm = null;
                    }
                    return super.shouldOverrideUrlLoading(webView, str);
                }
            }
            if (!this.zzc.zzG().willNotDraw()) {
                try {
                    zzaqx zzI = this.zzc.zzI();
                    if (zzI != null && zzI.zzf(parse)) {
                        Context context = this.zzc.getContext();
                        zzcfi zzcfi = this.zzc;
                        parse = zzI.zza(parse, context, (View) zzcfi, zzcfi.zzi());
                    }
                } catch (zzaqy unused) {
                    zzcaa.zzj("Unable to append parameter to URL: ".concat(String.valueOf(str)));
                }
                zzb zzb2 = this.zzx;
                if (zzb2 == null || zzb2.zzc()) {
                    zzt(new zzc("android.intent.action.VIEW", parse.toString(), (String) null, (String) null, (String) null, (String) null, (String) null, (zzx) null), true);
                } else {
                    this.zzx.zzb(str);
                }
            } else {
                zzcaa.zzj("AdWebView unable to handle URL: ".concat(String.valueOf(str)));
            }
        } else {
            zzj(parse);
        }
        return true;
    }

    public final void zzA(zzcgt zzcgt) {
        this.zzi = zzcgt;
    }

    public final void zzB(int i10, int i11) {
        zzbqz zzbqz = this.zzy;
        if (zzbqz != null) {
            zzbqz.zzd(i10, i11);
        }
    }

    public final void zzC(boolean z10) {
        this.zzn = false;
    }

    public final void zzD(boolean z10) {
        synchronized (this.zzf) {
            this.zzu = z10;
        }
    }

    public final void zzE() {
        synchronized (this.zzf) {
            this.zzn = false;
            this.zzs = true;
            zzcan.zze.execute(new zzcfk(this));
        }
    }

    public final void zzF(boolean z10) {
        synchronized (this.zzf) {
            this.zzt = true;
        }
    }

    public final void zzG(zzcgu zzcgu) {
        this.zzj = zzcgu;
    }

    public final void zzH(String str, zzbir zzbir) {
        synchronized (this.zzf) {
            List list = (List) this.zze.get(str);
            if (list != null) {
                list.remove(zzbir);
            }
        }
    }

    public final void zzI(String str, Predicate predicate) {
        synchronized (this.zzf) {
            List<zzbir> list = (List) this.zze.get(str);
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (zzbir zzbir : list) {
                    if (predicate.apply(zzbir)) {
                        arrayList.add(zzbir);
                    }
                }
                list.removeAll(arrayList);
            }
        }
    }

    public final boolean zzJ() {
        boolean z10;
        synchronized (this.zzf) {
            z10 = this.zzu;
        }
        return z10;
    }

    public final boolean zzK() {
        boolean z10;
        synchronized (this.zzf) {
            z10 = this.zzs;
        }
        return z10;
    }

    public final boolean zzL() {
        boolean z10;
        synchronized (this.zzf) {
            z10 = this.zzt;
        }
        return z10;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x0197: MOVE  (r1v42 com.google.android.gms.internal.ads.zzbjd) = (r35v0 com.google.android.gms.internal.ads.zzbjd)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:122)
        	at jadx.core.dex.visitors.regions.TernaryMod.visitRegion(TernaryMod.java:34)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:73)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:78)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:31)
        */
    public final void zzM(@androidx.annotation.Nullable com.google.android.gms.ads.internal.client.zza r18, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzbhh r19, @androidx.annotation.Nullable com.google.android.gms.ads.internal.overlay.zzo r20, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzbhj r21, @androidx.annotation.Nullable com.google.android.gms.ads.internal.overlay.zzz r22, boolean r23, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzbit r24, @androidx.annotation.Nullable com.google.android.gms.ads.internal.zzb r25, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzbrg r26, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzbxb r27, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzech r28, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzfik r29, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzdrh r30, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzfgo r31, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzbjk r32, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzddw r33, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzbjj r34, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzbjd r35, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzcob r36) {
        /*
            r17 = this;
            r0 = r17
            r1 = r19
            r2 = r21
            r3 = r24
            r4 = r26
            r5 = r27
            r11 = r28
            r12 = r29
            r13 = r32
            r14 = r33
            r15 = r34
            r10 = r35
            r9 = r36
            if (r25 != 0) goto L_0x002a
            com.google.android.gms.ads.internal.zzb r6 = new com.google.android.gms.ads.internal.zzb
            com.google.android.gms.internal.ads.zzcfi r7 = r0.zzc
            android.content.Context r7 = r7.getContext()
            r8 = 0
            r6.<init>(r7, r5, r8)
            r8 = r6
            goto L_0x002c
        L_0x002a:
            r8 = r25
        L_0x002c:
            com.google.android.gms.internal.ads.zzbqz r6 = new com.google.android.gms.internal.ads.zzbqz
            com.google.android.gms.internal.ads.zzcfi r7 = r0.zzc
            r6.<init>(r7, r4)
            r0.zzy = r6
            r0.zza = r5
            com.google.android.gms.internal.ads.zzbbj r5 = com.google.android.gms.internal.ads.zzbbr.zzaP
            com.google.android.gms.internal.ads.zzbbp r6 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r5 = r6.zzb(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x0053
            com.google.android.gms.internal.ads.zzbhg r5 = new com.google.android.gms.internal.ads.zzbhg
            r5.<init>(r1)
            java.lang.String r6 = "/adMetadata"
            r0.zzz(r6, r5)
        L_0x0053:
            if (r2 == 0) goto L_0x005f
            com.google.android.gms.internal.ads.zzbhi r5 = new com.google.android.gms.internal.ads.zzbhi
            r5.<init>(r2)
            java.lang.String r6 = "/appEvent"
            r0.zzz(r6, r5)
        L_0x005f:
            com.google.android.gms.internal.ads.zzbir r5 = com.google.android.gms.internal.ads.zzbiq.zzj
            java.lang.String r6 = "/backButton"
            r0.zzz(r6, r5)
            com.google.android.gms.internal.ads.zzbir r5 = com.google.android.gms.internal.ads.zzbiq.zzk
            java.lang.String r6 = "/refresh"
            r0.zzz(r6, r5)
            com.google.android.gms.internal.ads.zzbir r5 = com.google.android.gms.internal.ads.zzbiq.zzb
            java.lang.String r6 = "/canOpenApp"
            r0.zzz(r6, r5)
            com.google.android.gms.internal.ads.zzbir r5 = com.google.android.gms.internal.ads.zzbiq.zza
            java.lang.String r6 = "/canOpenURLs"
            r0.zzz(r6, r5)
            com.google.android.gms.internal.ads.zzbir r5 = com.google.android.gms.internal.ads.zzbiq.zzc
            java.lang.String r6 = "/canOpenIntents"
            r0.zzz(r6, r5)
            com.google.android.gms.internal.ads.zzbir r5 = com.google.android.gms.internal.ads.zzbiq.zzd
            java.lang.String r6 = "/close"
            r0.zzz(r6, r5)
            com.google.android.gms.internal.ads.zzbir r5 = com.google.android.gms.internal.ads.zzbiq.zze
            java.lang.String r6 = "/customClose"
            r0.zzz(r6, r5)
            com.google.android.gms.internal.ads.zzbir r5 = com.google.android.gms.internal.ads.zzbiq.zzn
            java.lang.String r6 = "/instrument"
            r0.zzz(r6, r5)
            com.google.android.gms.internal.ads.zzbir r5 = com.google.android.gms.internal.ads.zzbiq.zzp
            java.lang.String r6 = "/delayPageLoaded"
            r0.zzz(r6, r5)
            com.google.android.gms.internal.ads.zzbir r5 = com.google.android.gms.internal.ads.zzbiq.zzq
            java.lang.String r6 = "/delayPageClosed"
            r0.zzz(r6, r5)
            com.google.android.gms.internal.ads.zzbir r5 = com.google.android.gms.internal.ads.zzbiq.zzr
            java.lang.String r6 = "/getLocationInfo"
            r0.zzz(r6, r5)
            com.google.android.gms.internal.ads.zzbir r5 = com.google.android.gms.internal.ads.zzbiq.zzg
            java.lang.String r6 = "/log"
            r0.zzz(r6, r5)
            com.google.android.gms.internal.ads.zzbix r5 = new com.google.android.gms.internal.ads.zzbix
            com.google.android.gms.internal.ads.zzbqz r6 = r0.zzy
            r5.<init>(r8, r6, r4)
            java.lang.String r4 = "/mraid"
            r0.zzz(r4, r5)
            com.google.android.gms.internal.ads.zzbre r4 = r0.zzw
            if (r4 == 0) goto L_0x00c8
            java.lang.String r5 = "/mraidLoaded"
            r0.zzz(r5, r4)
        L_0x00c8:
            com.google.android.gms.internal.ads.zzbjc r7 = new com.google.android.gms.internal.ads.zzbjc
            com.google.android.gms.internal.ads.zzbqz r6 = r0.zzy
            r4 = r7
            r5 = r8
            r2 = r7
            r7 = r28
            r16 = r8
            r8 = r30
            r1 = r9
            r9 = r31
            r10 = r36
            r4.<init>(r5, r6, r7, r8, r9, r10)
            java.lang.String r4 = "/open"
            r0.zzz(r4, r2)
            com.google.android.gms.internal.ads.zzcdv r2 = new com.google.android.gms.internal.ads.zzcdv
            r2.<init>()
            java.lang.String r4 = "/precache"
            r0.zzz(r4, r2)
            com.google.android.gms.internal.ads.zzbir r2 = com.google.android.gms.internal.ads.zzbiq.zzi
            java.lang.String r4 = "/touch"
            r0.zzz(r4, r2)
            com.google.android.gms.internal.ads.zzbir r2 = com.google.android.gms.internal.ads.zzbiq.zzl
            java.lang.String r4 = "/video"
            r0.zzz(r4, r2)
            com.google.android.gms.internal.ads.zzbir r2 = com.google.android.gms.internal.ads.zzbiq.zzm
            java.lang.String r4 = "/videoMeta"
            r0.zzz(r4, r2)
            java.lang.String r2 = "/httpTrack"
            java.lang.String r4 = "/click"
            if (r11 == 0) goto L_0x011a
            if (r12 == 0) goto L_0x011a
            com.google.android.gms.internal.ads.zzfcg r5 = new com.google.android.gms.internal.ads.zzfcg
            r5.<init>(r14, r1, r12, r11)
            r0.zzz(r4, r5)
            com.google.android.gms.internal.ads.zzfch r1 = new com.google.android.gms.internal.ads.zzfch
            r1.<init>(r12, r11)
            r0.zzz(r2, r1)
            goto L_0x0127
        L_0x011a:
            com.google.android.gms.internal.ads.zzbhr r5 = new com.google.android.gms.internal.ads.zzbhr
            r5.<init>(r14, r1)
            r0.zzz(r4, r5)
            com.google.android.gms.internal.ads.zzbir r1 = com.google.android.gms.internal.ads.zzbiq.zzf
            r0.zzz(r2, r1)
        L_0x0127:
            com.google.android.gms.internal.ads.zzbyf r1 = com.google.android.gms.ads.internal.zzt.zzn()
            com.google.android.gms.internal.ads.zzcfi r2 = r0.zzc
            android.content.Context r2 = r2.getContext()
            boolean r1 = r1.zzu(r2)
            if (r1 == 0) goto L_0x0147
            com.google.android.gms.internal.ads.zzbiw r1 = new com.google.android.gms.internal.ads.zzbiw
            com.google.android.gms.internal.ads.zzcfi r2 = r0.zzc
            android.content.Context r2 = r2.getContext()
            r1.<init>(r2)
            java.lang.String r2 = "/logScionEvent"
            r0.zzz(r2, r1)
        L_0x0147:
            if (r3 == 0) goto L_0x0153
            com.google.android.gms.internal.ads.zzbis r1 = new com.google.android.gms.internal.ads.zzbis
            r1.<init>(r3)
            java.lang.String r2 = "/setInterstitialProperties"
            r0.zzz(r2, r1)
        L_0x0153:
            if (r13 == 0) goto L_0x016c
            com.google.android.gms.internal.ads.zzbbj r1 = com.google.android.gms.internal.ads.zzbbr.zziz
            com.google.android.gms.internal.ads.zzbbp r2 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r1 = r2.zzb(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x016c
            java.lang.String r1 = "/inspectorNetworkExtras"
            r0.zzz(r1, r13)
        L_0x016c:
            com.google.android.gms.internal.ads.zzbbj r1 = com.google.android.gms.internal.ads.zzbbr.zziS
            com.google.android.gms.internal.ads.zzbbp r2 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r1 = r2.zzb(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x0185
            if (r15 == 0) goto L_0x0185
            java.lang.String r1 = "/shareSheet"
            r0.zzz(r1, r15)
        L_0x0185:
            com.google.android.gms.internal.ads.zzbbj r1 = com.google.android.gms.internal.ads.zzbbr.zziX
            com.google.android.gms.internal.ads.zzbbp r2 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r1 = r2.zzb(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x01a0
            r1 = r35
            if (r1 == 0) goto L_0x01a0
            java.lang.String r2 = "/inspectorOutOfContextTest"
            r0.zzz(r2, r1)
        L_0x01a0:
            com.google.android.gms.internal.ads.zzbbj r1 = com.google.android.gms.internal.ads.zzbbr.zzkl
            com.google.android.gms.internal.ads.zzbbp r2 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r1 = r2.zzb(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x01d5
            com.google.android.gms.internal.ads.zzbir r1 = com.google.android.gms.internal.ads.zzbiq.zzu
            java.lang.String r2 = "/bindPlayStoreOverlay"
            r0.zzz(r2, r1)
            com.google.android.gms.internal.ads.zzbir r1 = com.google.android.gms.internal.ads.zzbiq.zzv
            java.lang.String r2 = "/presentPlayStoreOverlay"
            r0.zzz(r2, r1)
            com.google.android.gms.internal.ads.zzbir r1 = com.google.android.gms.internal.ads.zzbiq.zzw
            java.lang.String r2 = "/expandPlayStoreOverlay"
            r0.zzz(r2, r1)
            com.google.android.gms.internal.ads.zzbir r1 = com.google.android.gms.internal.ads.zzbiq.zzx
            java.lang.String r2 = "/collapsePlayStoreOverlay"
            r0.zzz(r2, r1)
            com.google.android.gms.internal.ads.zzbir r1 = com.google.android.gms.internal.ads.zzbiq.zzy
            java.lang.String r2 = "/closePlayStoreOverlay"
            r0.zzz(r2, r1)
        L_0x01d5:
            com.google.android.gms.internal.ads.zzbbj r1 = com.google.android.gms.internal.ads.zzbbr.zzcW
            com.google.android.gms.internal.ads.zzbbp r2 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r1 = r2.zzb(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x01f5
            com.google.android.gms.internal.ads.zzbir r1 = com.google.android.gms.internal.ads.zzbiq.zzA
            java.lang.String r2 = "/setPAIDPersonalizationEnabled"
            r0.zzz(r2, r1)
            com.google.android.gms.internal.ads.zzbir r1 = com.google.android.gms.internal.ads.zzbiq.zzz
            java.lang.String r2 = "/resetPAID"
            r0.zzz(r2, r1)
        L_0x01f5:
            com.google.android.gms.internal.ads.zzbbj r1 = com.google.android.gms.internal.ads.zzbbr.zzkC
            com.google.android.gms.internal.ads.zzbbp r2 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r1 = r2.zzb(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x0225
            com.google.android.gms.internal.ads.zzcfi r1 = r0.zzc
            com.google.android.gms.internal.ads.zzfbe r2 = r1.zzD()
            if (r2 == 0) goto L_0x0225
            com.google.android.gms.internal.ads.zzfbe r1 = r1.zzD()
            boolean r1 = r1.zzar
            if (r1 == 0) goto L_0x0225
            com.google.android.gms.internal.ads.zzbir r1 = com.google.android.gms.internal.ads.zzbiq.zzB
            java.lang.String r2 = "/writeToLocalStorage"
            r0.zzz(r2, r1)
            com.google.android.gms.internal.ads.zzbir r1 = com.google.android.gms.internal.ads.zzbiq.zzC
            java.lang.String r2 = "/clearLocalStorageKeys"
            r0.zzz(r2, r1)
        L_0x0225:
            r1 = r18
            r0.zzg = r1
            r1 = r20
            r0.zzh = r1
            r1 = r19
            r0.zzk = r1
            r1 = r21
            r0.zzl = r1
            r1 = r22
            r0.zzv = r1
            r6 = r16
            r0.zzx = r6
            r0.zzm = r14
            r1 = r23
            r0.zzn = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcfp.zzM(com.google.android.gms.ads.internal.client.zza, com.google.android.gms.internal.ads.zzbhh, com.google.android.gms.ads.internal.overlay.zzo, com.google.android.gms.internal.ads.zzbhj, com.google.android.gms.ads.internal.overlay.zzz, boolean, com.google.android.gms.internal.ads.zzbit, com.google.android.gms.ads.internal.zzb, com.google.android.gms.internal.ads.zzbrg, com.google.android.gms.internal.ads.zzbxb, com.google.android.gms.internal.ads.zzech, com.google.android.gms.internal.ads.zzfik, com.google.android.gms.internal.ads.zzdrh, com.google.android.gms.internal.ads.zzfgo, com.google.android.gms.internal.ads.zzbjk, com.google.android.gms.internal.ads.zzddw, com.google.android.gms.internal.ads.zzbjj, com.google.android.gms.internal.ads.zzbjd, com.google.android.gms.internal.ads.zzcob):void");
    }

    public final ViewTreeObserver.OnGlobalLayoutListener zza() {
        synchronized (this.zzf) {
        }
        return null;
    }

    public final ViewTreeObserver.OnScrollChangedListener zzb() {
        synchronized (this.zzf) {
        }
        return null;
    }

    public final void zzbK() {
        zzddw zzddw = this.zzm;
        if (zzddw != null) {
            zzddw.zzbK();
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final WebResourceResponse zzc(String str, Map map) {
        zzawn zzb2;
        try {
            String zzc2 = zzbyh.zzc(str, this.zzc.getContext(), this.zzC);
            if (!zzc2.equals(str)) {
                return zzO(zzc2, map);
            }
            zzawq zza2 = zzawq.zza(Uri.parse(str));
            if (zza2 != null && (zzb2 = zzt.zzc().zzb(zza2)) != null && zzb2.zze()) {
                return new WebResourceResponse("", "", zzb2.zzc());
            }
            if (!zzbzz.zzk() || !((Boolean) zzbdg.zzb.zze()).booleanValue()) {
                return null;
            }
            return zzO(str, map);
        } catch (Exception | NoClassDefFoundError e10) {
            zzt.zzo().zzu(e10, "AdWebViewClient.interceptRequest");
            return zzN();
        }
    }

    public final zzb zzd() {
        return this.zzx;
    }

    public final void zzg() {
        if (this.zzi != null && ((this.zzz && this.zzB <= 0) || this.zzA || this.zzo)) {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzbN)).booleanValue() && this.zzc.zzm() != null) {
                zzbcb.zza(this.zzc.zzm().zza(), this.zzc.zzk(), "awfllc");
            }
            zzcgt zzcgt = this.zzi;
            boolean z10 = false;
            if (!this.zzA && !this.zzo) {
                z10 = true;
            }
            zzcgt.zza(z10, this.zzp, this.zzq, this.zzr);
            this.zzi = null;
        }
        this.zzc.zzac();
    }

    public final void zzh() {
        zzbxb zzbxb = this.zza;
        if (zzbxb != null) {
            zzbxb.zze();
            this.zza = null;
        }
        zzQ();
        synchronized (this.zzf) {
            this.zze.clear();
            this.zzg = null;
            this.zzh = null;
            this.zzi = null;
            this.zzj = null;
            this.zzk = null;
            this.zzl = null;
            this.zzn = false;
            this.zzs = false;
            this.zzt = false;
            this.zzv = null;
            this.zzx = null;
            this.zzw = null;
            zzbqz zzbqz = this.zzy;
            if (zzbqz != null) {
                zzbqz.zza(true);
                this.zzy = null;
            }
        }
    }

    public final void zzi(boolean z10) {
        this.zzC = z10;
    }

    public final void zzj(Uri uri) {
        String str;
        String path = uri.getPath();
        List list = (List) this.zze.get(path);
        if (path == null || list == null) {
            zze.zza("No GMSG handler found for GMSG: ".concat(String.valueOf(uri)));
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzgE)).booleanValue() && zzt.zzo().zzf() != null) {
                if (path == null || path.length() < 2) {
                    str = "null";
                } else {
                    str = path.substring(1);
                }
                zzcan.zza.execute(new zzcfj(str));
                return;
            }
            return;
        }
        String encodedQuery = uri.getEncodedQuery();
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzfv)).booleanValue() && this.zzD.contains(path) && encodedQuery != null) {
            if (encodedQuery.length() >= ((Integer) zzba.zzc().zzb(zzbbr.zzfx)).intValue()) {
                zze.zza("Parsing gmsg query params on BG thread: ".concat(path));
                zzfye.zzr(zzt.zzp().zzb(uri), new zzcfn(this, list, path, uri), zzcan.zze);
                return;
            }
        }
        zzt.zzp();
        zzP(zzs.zzM(uri), list, path);
    }

    public final void zzk() {
        zzaxe zzaxe = this.zzd;
        if (zzaxe != null) {
            zzaxe.zzc(10005);
        }
        this.zzA = true;
        this.zzp = 10004;
        this.zzq = "Page loaded delay cancel.";
        zzg();
        this.zzc.destroy();
    }

    public final void zzl() {
        synchronized (this.zzf) {
        }
        this.zzB++;
        zzg();
    }

    public final void zzm() {
        this.zzB--;
        zzg();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzn() {
        this.zzc.zzaa();
        zzl zzL = this.zzc.zzL();
        if (zzL != null) {
            zzL.zzz();
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzo(View view, zzbxb zzbxb, int i10) {
        zzR(view, zzbxb, i10 - 1);
    }

    public final void zzp(int i10, int i11, boolean z10) {
        zzbre zzbre = this.zzw;
        if (zzbre != null) {
            zzbre.zzb(i10, i11);
        }
        zzbqz zzbqz = this.zzy;
        if (zzbqz != null) {
            zzbqz.zzc(i10, i11, false);
        }
    }

    public final void zzq() {
        zzbxb zzbxb = this.zza;
        if (zzbxb != null) {
            WebView zzG = this.zzc.zzG();
            if (n0.Y(zzG)) {
                zzR(zzG, zzbxb, 10);
                return;
            }
            zzQ();
            zzcfm zzcfm = new zzcfm(this, zzbxb);
            this.zzF = zzcfm;
            ((View) this.zzc).addOnAttachStateChangeListener(zzcfm);
        }
    }

    public final void zzs() {
        zzddw zzddw = this.zzm;
        if (zzddw != null) {
            zzddw.zzs();
        }
    }

    public final void zzt(zzc zzc2, boolean z10) {
        zza zza2;
        zzo zzo2;
        zzddw zzddw;
        boolean zzaA = this.zzc.zzaA();
        boolean zzT = zzT(zzaA, this.zzc);
        boolean z11 = true;
        if (!zzT && z10) {
            z11 = false;
        }
        if (zzT) {
            zza2 = null;
        } else {
            zza2 = this.zzg;
        }
        if (zzaA) {
            zzo2 = null;
        } else {
            zzo2 = this.zzh;
        }
        zzz zzz2 = this.zzv;
        zzcag zzn2 = this.zzc.zzn();
        zzcfi zzcfi = this.zzc;
        if (z11) {
            zzddw = null;
        } else {
            zzddw = this.zzm;
        }
        zzw(new AdOverlayInfoParcel(zzc2, zza2, zzo2, zzz2, zzn2, zzcfi, zzddw));
    }

    public final void zzu(String str, String str2, int i10) {
        zzcfi zzcfi = this.zzc;
        zzw(new AdOverlayInfoParcel(zzcfi, zzcfi.zzn(), str, str2, 14, this.zzE));
    }

    public final void zzv(boolean z10, int i10, boolean z11) {
        zza zza2;
        zzddw zzddw;
        zzecs zzecs;
        boolean zzT = zzT(this.zzc.zzaA(), this.zzc);
        boolean z12 = true;
        if (!zzT && z11) {
            z12 = false;
        }
        if (zzT) {
            zza2 = null;
        } else {
            zza2 = this.zzg;
        }
        zzo zzo2 = this.zzh;
        zzz zzz2 = this.zzv;
        zzcfi zzcfi = this.zzc;
        zzcag zzn2 = zzcfi.zzn();
        if (z12) {
            zzddw = null;
        } else {
            zzddw = this.zzm;
        }
        if (zzS(this.zzc)) {
            zzecs = this.zzE;
        } else {
            zzecs = null;
        }
        zzw(new AdOverlayInfoParcel(zza2, zzo2, zzz2, zzcfi, z10, i10, zzn2, zzddw, zzecs));
    }

    public final void zzw(AdOverlayInfoParcel adOverlayInfoParcel) {
        boolean z10;
        zzc zzc2;
        zzbqz zzbqz = this.zzy;
        if (zzbqz != null) {
            z10 = zzbqz.zze();
        } else {
            z10 = false;
        }
        zzt.zzi();
        zzm.zza(this.zzc.getContext(), adOverlayInfoParcel, !z10);
        zzbxb zzbxb = this.zza;
        if (zzbxb != null) {
            String str = adOverlayInfoParcel.zzl;
            if (str == null && (zzc2 = adOverlayInfoParcel.zza) != null) {
                str = zzc2.zzb;
            }
            zzbxb.zzh(str);
        }
    }

    public final void zzx(boolean z10, int i10, String str, boolean z11) {
        zza zza2;
        zzcfo zzcfo;
        zzddw zzddw;
        zzecs zzecs;
        boolean zzaA = this.zzc.zzaA();
        boolean zzT = zzT(zzaA, this.zzc);
        boolean z12 = true;
        if (!zzT && z11) {
            z12 = false;
        }
        if (zzT) {
            zza2 = null;
        } else {
            zza2 = this.zzg;
        }
        if (zzaA) {
            zzcfo = null;
        } else {
            zzcfo = new zzcfo(this.zzc, this.zzh);
        }
        zzbhh zzbhh = this.zzk;
        zzbhj zzbhj = this.zzl;
        zzz zzz2 = this.zzv;
        zzcfi zzcfi = this.zzc;
        zzcag zzn2 = zzcfi.zzn();
        if (z12) {
            zzddw = null;
        } else {
            zzddw = this.zzm;
        }
        if (zzS(this.zzc)) {
            zzecs = this.zzE;
        } else {
            zzecs = null;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = r4;
        AdOverlayInfoParcel adOverlayInfoParcel2 = new AdOverlayInfoParcel(zza2, zzcfo, zzbhh, zzbhj, zzz2, zzcfi, z10, i10, str, zzn2, zzddw, zzecs);
        zzw(adOverlayInfoParcel);
    }

    public final void zzy(boolean z10, int i10, String str, String str2, boolean z11) {
        zza zza2;
        zzcfo zzcfo;
        zzddw zzddw;
        zzecs zzecs;
        boolean zzaA = this.zzc.zzaA();
        boolean zzT = zzT(zzaA, this.zzc);
        boolean z12 = true;
        if (!zzT && z11) {
            z12 = false;
        }
        if (zzT) {
            zza2 = null;
        } else {
            zza2 = this.zzg;
        }
        if (zzaA) {
            zzcfo = null;
        } else {
            zzcfo = new zzcfo(this.zzc, this.zzh);
        }
        zzbhh zzbhh = this.zzk;
        zzbhj zzbhj = this.zzl;
        zzz zzz2 = this.zzv;
        zzcfi zzcfi = this.zzc;
        zzcag zzn2 = zzcfi.zzn();
        if (z12) {
            zzddw = null;
        } else {
            zzddw = this.zzm;
        }
        if (zzS(this.zzc)) {
            zzecs = this.zzE;
        } else {
            zzecs = null;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = r4;
        AdOverlayInfoParcel adOverlayInfoParcel2 = new AdOverlayInfoParcel(zza2, (zzo) zzcfo, zzbhh, zzbhj, zzz2, zzcfi, z10, i10, str, str2, zzn2, zzddw, (zzbrv) zzecs);
        zzw(adOverlayInfoParcel);
    }

    public final void zzz(String str, zzbir zzbir) {
        synchronized (this.zzf) {
            List list = (List) this.zze.get(str);
            if (list == null) {
                list = new CopyOnWriteArrayList();
                this.zze.put(str, list);
            }
            list.add(zzbir);
        }
    }
}
