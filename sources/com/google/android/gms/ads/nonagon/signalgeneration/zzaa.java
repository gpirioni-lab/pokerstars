package com.google.android.gms.ads.nonagon.signalgeneration;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.ads.internal.util.zzbx;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzaqx;
import com.google.android.gms.internal.ads.zzaqy;
import com.google.android.gms.internal.ads.zzbbr;
import com.google.android.gms.internal.ads.zzbdd;
import com.google.android.gms.internal.ads.zzbsr;
import com.google.android.gms.internal.ads.zzbta;
import com.google.android.gms.internal.ads.zzbyo;
import com.google.android.gms.internal.ads.zzbyq;
import com.google.android.gms.internal.ads.zzbyv;
import com.google.android.gms.internal.ads.zzcaa;
import com.google.android.gms.internal.ads.zzcag;
import com.google.android.gms.internal.ads.zzcan;
import com.google.android.gms.internal.ads.zzchd;
import com.google.android.gms.internal.ads.zzdnb;
import com.google.android.gms.internal.ads.zzdrc;
import com.google.android.gms.internal.ads.zzdrm;
import com.google.android.gms.internal.ads.zzfcx;
import com.google.android.gms.internal.ads.zzfhf;
import com.google.android.gms.internal.ads.zzfhg;
import com.google.android.gms.internal.ads.zzfhr;
import com.google.android.gms.internal.ads.zzfhu;
import com.google.android.gms.internal.ads.zzfik;
import com.google.android.gms.internal.ads.zzfrx;
import com.google.android.gms.internal.ads.zzfxv;
import com.google.android.gms.internal.ads.zzfye;
import com.google.android.gms.internal.ads.zzfyo;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

public final class zzaa extends zzbyq {
    protected static final List zza = new ArrayList(Arrays.asList(new String[]{"/aclk", "/pcs/click", "/dbm/clk"}));
    protected static final List zzb = new ArrayList(Arrays.asList(new String[]{".doubleclick.net", ".googleadservices.com"}));
    protected static final List zzc = new ArrayList(Arrays.asList(new String[]{"/pagead/adview", "/pcs/view", "/pagead/conversion", "/dbm/ad"}));
    protected static final List zzd = new ArrayList(Arrays.asList(new String[]{".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"}));
    public static final /* synthetic */ int zze = 0;
    /* access modifiers changed from: private */
    public final zzcag zzA;
    /* access modifiers changed from: private */
    public String zzB;
    /* access modifiers changed from: private */
    public final String zzC;
    private final List zzD;
    private final List zzE;
    private final List zzF;
    private final List zzG;
    private final zzchd zzf;
    /* access modifiers changed from: private */
    public Context zzg;
    private final zzaqx zzh;
    private final zzfcx zzi;
    /* access modifiers changed from: private */
    public zzdrc zzj = null;
    private final zzfyo zzk;
    private final ScheduledExecutorService zzl;
    @Nullable
    private zzbta zzm;
    private Point zzn = new Point();
    private Point zzo = new Point();
    private final Set zzp = Collections.newSetFromMap(new WeakHashMap());
    private final zzc zzq;
    /* access modifiers changed from: private */
    public final zzdrm zzr;
    /* access modifiers changed from: private */
    public final zzfik zzs;
    /* access modifiers changed from: private */
    public final boolean zzt;
    /* access modifiers changed from: private */
    public final boolean zzu;
    /* access modifiers changed from: private */
    public final boolean zzv;
    /* access modifiers changed from: private */
    public final boolean zzw;
    /* access modifiers changed from: private */
    public final String zzx;
    /* access modifiers changed from: private */
    public final String zzy;
    /* access modifiers changed from: private */
    public final AtomicInteger zzz = new AtomicInteger(0);

    public zzaa(zzchd zzchd, Context context, zzaqx zzaqx, zzfcx zzfcx, zzfyo zzfyo, ScheduledExecutorService scheduledExecutorService, zzdrm zzdrm, zzfik zzfik, zzcag zzcag) {
        List list;
        this.zzf = zzchd;
        this.zzg = context;
        this.zzh = zzaqx;
        this.zzi = zzfcx;
        this.zzk = zzfyo;
        this.zzl = scheduledExecutorService;
        this.zzq = zzchd.zzn();
        this.zzr = zzdrm;
        this.zzs = zzfik;
        this.zzA = zzcag;
        this.zzt = ((Boolean) zzba.zzc().zzb(zzbbr.zzhe)).booleanValue();
        this.zzu = ((Boolean) zzba.zzc().zzb(zzbbr.zzhd)).booleanValue();
        this.zzv = ((Boolean) zzba.zzc().zzb(zzbbr.zzhf)).booleanValue();
        this.zzw = ((Boolean) zzba.zzc().zzb(zzbbr.zzhh)).booleanValue();
        this.zzx = (String) zzba.zzc().zzb(zzbbr.zzhg);
        this.zzy = (String) zzba.zzc().zzb(zzbbr.zzhi);
        this.zzC = (String) zzba.zzc().zzb(zzbbr.zzhj);
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzhk)).booleanValue()) {
            this.zzD = zzX((String) zzba.zzc().zzb(zzbbr.zzhl));
            this.zzE = zzX((String) zzba.zzc().zzb(zzbbr.zzhm));
            this.zzF = zzX((String) zzba.zzc().zzb(zzbbr.zzhn));
            list = zzX((String) zzba.zzc().zzb(zzbbr.zzho));
        } else {
            this.zzD = zza;
            this.zzE = zzb;
            this.zzF = zzc;
            list = zzd;
        }
        this.zzG = list;
    }

    static /* bridge */ /* synthetic */ void zzF(zzaa zzaa, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (zzaa.zzN((Uri) it.next())) {
                zzaa.zzz.getAndIncrement();
                return;
            }
        }
    }

    static /* bridge */ /* synthetic */ void zzG(zzaa zzaa, String str, String str2, zzdrc zzdrc) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgP)).booleanValue()) {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzgV)).booleanValue()) {
                zzcan.zza.execute(new zzi(zzaa, str, str2, zzdrc));
            } else {
                zzaa.zzq.zzd(str, str2, zzdrc);
            }
        }
    }

    static final /* synthetic */ Uri zzP(Uri uri, String str) {
        if (!TextUtils.isEmpty(str)) {
            return zzW(uri, "nas", str);
        }
        return uri;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.google.android.gms.ads.nonagon.signalgeneration.zzh zzQ(android.content.Context r8, java.lang.String r9, java.lang.String r10, com.google.android.gms.ads.internal.client.zzq r11, com.google.android.gms.ads.internal.client.zzl r12) {
        /*
            r7 = this;
            com.google.android.gms.internal.ads.zzfby r0 = new com.google.android.gms.internal.ads.zzfby
            r0.<init>()
            java.lang.String r1 = "REWARDED"
            boolean r2 = r1.equals(r10)
            java.lang.String r3 = "REWARDED_INTERSTITIAL"
            r4 = 3
            r5 = 2
            if (r2 == 0) goto L_0x0019
            com.google.android.gms.internal.ads.zzfbl r2 = r0.zzo()
            r2.zza(r5)
            goto L_0x0026
        L_0x0019:
            boolean r2 = r3.equals(r10)
            if (r2 == 0) goto L_0x0026
            com.google.android.gms.internal.ads.zzfbl r2 = r0.zzo()
            r2.zza(r4)
        L_0x0026:
            com.google.android.gms.internal.ads.zzchd r2 = r7.zzf
            com.google.android.gms.ads.nonagon.signalgeneration.zzg r2 = r2.zzo()
            com.google.android.gms.internal.ads.zzcvq r6 = new com.google.android.gms.internal.ads.zzcvq
            r6.<init>()
            r6.zze(r8)
            if (r9 != 0) goto L_0x0038
            java.lang.String r9 = "adUnitId"
        L_0x0038:
            r0.zzs(r9)
            if (r12 != 0) goto L_0x0046
            com.google.android.gms.ads.internal.client.zzm r9 = new com.google.android.gms.ads.internal.client.zzm
            r9.<init>()
            com.google.android.gms.ads.internal.client.zzl r12 = r9.zza()
        L_0x0046:
            r0.zzE(r12)
            r9 = 1
            if (r11 != 0) goto L_0x00aa
            int r11 = r10.hashCode()
            r12 = 4
            switch(r11) {
                case -1999289321: goto L_0x0079;
                case -428325382: goto L_0x006f;
                case 543046670: goto L_0x0067;
                case 1854800829: goto L_0x005f;
                case 1951953708: goto L_0x0055;
                default: goto L_0x0054;
            }
        L_0x0054:
            goto L_0x0083
        L_0x0055:
            java.lang.String r11 = "BANNER"
            boolean r11 = r10.equals(r11)
            if (r11 == 0) goto L_0x0083
            r11 = 0
            goto L_0x0084
        L_0x005f:
            boolean r11 = r10.equals(r3)
            if (r11 == 0) goto L_0x0083
            r11 = 2
            goto L_0x0084
        L_0x0067:
            boolean r11 = r10.equals(r1)
            if (r11 == 0) goto L_0x0083
            r11 = 1
            goto L_0x0084
        L_0x006f:
            java.lang.String r11 = "APP_OPEN_AD"
            boolean r11 = r10.equals(r11)
            if (r11 == 0) goto L_0x0083
            r11 = 4
            goto L_0x0084
        L_0x0079:
            java.lang.String r11 = "NATIVE"
            boolean r11 = r10.equals(r11)
            if (r11 == 0) goto L_0x0083
            r11 = 3
            goto L_0x0084
        L_0x0083:
            r11 = -1
        L_0x0084:
            if (r11 == 0) goto L_0x00a3
            if (r11 == r9) goto L_0x009e
            if (r11 == r5) goto L_0x009e
            if (r11 == r4) goto L_0x0099
            if (r11 == r12) goto L_0x0094
            com.google.android.gms.ads.internal.client.zzq r11 = new com.google.android.gms.ads.internal.client.zzq
            r11.<init>()
            goto L_0x00aa
        L_0x0094:
            com.google.android.gms.ads.internal.client.zzq r11 = com.google.android.gms.ads.internal.client.zzq.zzb()
            goto L_0x00aa
        L_0x0099:
            com.google.android.gms.ads.internal.client.zzq r11 = com.google.android.gms.ads.internal.client.zzq.zzc()
            goto L_0x00aa
        L_0x009e:
            com.google.android.gms.ads.internal.client.zzq r11 = com.google.android.gms.ads.internal.client.zzq.zzd()
            goto L_0x00aa
        L_0x00a3:
            com.google.android.gms.ads.internal.client.zzq r11 = new com.google.android.gms.ads.internal.client.zzq
            com.google.android.gms.ads.AdSize r12 = com.google.android.gms.ads.AdSize.BANNER
            r11.<init>((android.content.Context) r8, (com.google.android.gms.ads.AdSize) r12)
        L_0x00aa:
            r0.zzr(r11)
            r0.zzx(r9)
            com.google.android.gms.internal.ads.zzfca r8 = r0.zzG()
            r6.zzi(r8)
            com.google.android.gms.internal.ads.zzcvs r8 = r6.zzj()
            r2.zza(r8)
            com.google.android.gms.ads.nonagon.signalgeneration.zzac r8 = new com.google.android.gms.ads.nonagon.signalgeneration.zzac
            r8.<init>()
            r8.zza(r10)
            com.google.android.gms.ads.nonagon.signalgeneration.zzae r9 = new com.google.android.gms.ads.nonagon.signalgeneration.zzae
            r10 = 0
            r9.<init>(r8, r10)
            r2.zzb(r9)
            com.google.android.gms.internal.ads.zzdbt r8 = new com.google.android.gms.internal.ads.zzdbt
            r8.<init>()
            com.google.android.gms.ads.nonagon.signalgeneration.zzh r8 = r2.zzc()
            com.google.android.gms.internal.ads.zzdrc r9 = r8.zza()
            r7.zzj = r9
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzQ(android.content.Context, java.lang.String, java.lang.String, com.google.android.gms.ads.internal.client.zzq, com.google.android.gms.ads.internal.client.zzl):com.google.android.gms.ads.nonagon.signalgeneration.zzh");
    }

    private final ListenableFuture zzR(String str) {
        zzdnb[] zzdnbArr = new zzdnb[1];
        ListenableFuture zzn2 = zzfye.zzn(this.zzi.zza(), new zzk(this, zzdnbArr, str), this.zzk);
        zzn2.addListener(new zzl(this, zzdnbArr), this.zzk);
        return zzfye.zze(zzfye.zzm((zzfxv) zzfye.zzo(zzfxv.zzu(zzn2), (long) ((Integer) zzba.zzc().zzb(zzbbr.zzhu)).intValue(), TimeUnit.MILLISECONDS, this.zzl), zzv.zza, this.zzk), Exception.class, zzj.zza, this.zzk);
    }

    private final void zzS(List list, IObjectWrapper iObjectWrapper, zzbsr zzbsr, boolean z10) {
        ListenableFuture listenableFuture;
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzht)).booleanValue()) {
            zzcaa.zzj("The updating URL feature is not enabled.");
            try {
                zzbsr.zze("The updating URL feature is not enabled.");
            } catch (RemoteException e10) {
                zzcaa.zzh("", e10);
            }
        } else {
            Iterator it = list.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (zzN((Uri) it.next())) {
                    i10++;
                }
            }
            if (i10 > 1) {
                zzcaa.zzj("Multiple google urls found: ".concat(String.valueOf(list)));
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Uri uri = (Uri) it2.next();
                if (!zzN(uri)) {
                    zzcaa.zzj("Not a Google URL: ".concat(String.valueOf(uri)));
                    listenableFuture = zzfye.zzh(uri);
                } else {
                    listenableFuture = this.zzk.zzb(new zzq(this, uri, iObjectWrapper));
                    if (zzV()) {
                        listenableFuture = zzfye.zzn(listenableFuture, new zzr(this), this.zzk);
                    } else {
                        zzcaa.zzi("Asset view map is empty.");
                    }
                }
                arrayList.add(listenableFuture);
            }
            zzfye.zzr(zzfye.zzd(arrayList), new zzy(this, zzbsr, z10), this.zzf.zzB());
        }
    }

    private final void zzT(List list, IObjectWrapper iObjectWrapper, zzbsr zzbsr, boolean z10) {
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzht)).booleanValue()) {
            try {
                zzbsr.zze("The updating URL feature is not enabled.");
            } catch (RemoteException e10) {
                zzcaa.zzh("", e10);
            }
        } else {
            ListenableFuture zzb2 = this.zzk.zzb(new zzs(this, list, iObjectWrapper));
            if (zzV()) {
                zzb2 = zzfye.zzn(zzb2, new zzt(this), this.zzk);
            } else {
                zzcaa.zzi("Asset view map is empty.");
            }
            zzfye.zzr(zzb2, new zzx(this, zzbsr, z10), this.zzf.zzB());
        }
    }

    private static boolean zzU(@NonNull Uri uri, List list, List list2) {
        String host = uri.getHost();
        String path = uri.getPath();
        if (!(host == null || path == null)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (path.contains((String) it.next())) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (host.endsWith((String) it2.next())) {
                            return true;
                        }
                    }
                    continue;
                }
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.zzb;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean zzV() {
        /*
            r1 = this;
            com.google.android.gms.internal.ads.zzbta r0 = r1.zzm
            if (r0 == 0) goto L_0x0010
            java.util.Map r0 = r0.zzb
            if (r0 == 0) goto L_0x0010
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x0010
            r0 = 1
            return r0
        L_0x0010:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzV():boolean");
    }

    /* access modifiers changed from: private */
    public static final Uri zzW(Uri uri, String str, String str2) {
        String uri2 = uri.toString();
        int indexOf = uri2.indexOf("&adurl=");
        if (indexOf == -1) {
            indexOf = uri2.indexOf("?adurl=");
        }
        if (indexOf == -1) {
            return uri.buildUpon().appendQueryParameter(str, str2).build();
        }
        int i10 = indexOf + 1;
        return Uri.parse(uri2.substring(0, i10) + str + "=" + str2 + "&" + uri2.substring(i10));
    }

    private static final List zzX(String str) {
        String[] split = TextUtils.split(str, ",");
        ArrayList arrayList = new ArrayList();
        for (String str2 : split) {
            if (!zzfrx.zzd(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    static /* bridge */ /* synthetic */ zzfhr zzr(ListenableFuture listenableFuture, zzbyv zzbyv) {
        String str;
        if (!zzfhu.zza() || !((Boolean) zzbdd.zze.zze()).booleanValue()) {
            return null;
        }
        try {
            zzfhr zzb2 = ((zzh) zzfye.zzp(listenableFuture)).zzb();
            zzb2.zzd(new ArrayList(Collections.singletonList(zzbyv.zzb)));
            zzl zzl2 = zzbyv.zzd;
            if (zzl2 == null) {
                str = "";
            } else {
                str = zzl2.zzp;
            }
            zzb2.zzb(str);
            return zzb2;
        } catch (ExecutionException e10) {
            zzt.zzo().zzu(e10, "SignalGeneratorImpl.getConfiguredCriticalUserJourney");
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ArrayList zzB(List list, String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            if (!zzO(uri) || TextUtils.isEmpty(str)) {
                arrayList.add(uri);
            } else {
                arrayList.add(zzW(uri, "nas", str));
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ArrayList zzC(List list, IObjectWrapper iObjectWrapper) throws Exception {
        this.zzh.zzc();
        String zzh2 = this.zzh.zzc().zzh(this.zzg, (View) ObjectWrapper.unwrap(iObjectWrapper), (Activity) null);
        if (!TextUtils.isEmpty(zzh2)) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Uri uri = (Uri) it.next();
                if (!zzO(uri)) {
                    zzcaa.zzj("Not a Google URL: ".concat(String.valueOf(uri)));
                    arrayList.add(uri);
                } else {
                    arrayList.add(zzW(uri, "ms", zzh2));
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
            throw new Exception("Empty impression URLs result.");
        }
        throw new Exception("Failed to get view signals.");
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzH(zzdnb[] zzdnbArr) {
        zzdnb zzdnb = zzdnbArr[0];
        if (zzdnb != null) {
            this.zzi.zzb(zzfye.zzh(zzdnb));
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzI(String str, String str2, zzdrc zzdrc) {
        this.zzq.zzd(str, str2, zzdrc);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final boolean zzN(@NonNull Uri uri) {
        return zzU(uri, this.zzD, this.zzE);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final boolean zzO(@NonNull Uri uri) {
        return zzU(uri, this.zzF, this.zzG);
    }

    public final void zze(IObjectWrapper iObjectWrapper, zzbyv zzbyv, zzbyo zzbyo) {
        ListenableFuture listenableFuture;
        ListenableFuture listenableFuture2;
        zzbyv zzbyv2 = zzbyv;
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        this.zzg = context;
        zzfhg zza2 = zzfhf.zza(context, 22);
        zza2.zzh();
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzjX)).booleanValue()) {
            zzfyo zzfyo = zzcan.zza;
            listenableFuture = zzfyo.zzb(new zzo(this, zzbyv));
            listenableFuture2 = zzfye.zzn(listenableFuture, zzp.zza, zzfyo);
        } else {
            zzh zzQ = zzQ(this.zzg, zzbyv2.zza, zzbyv2.zzb, zzbyv2.zzc, zzbyv2.zzd);
            listenableFuture = zzfye.zzh(zzQ);
            listenableFuture2 = zzQ.zzc();
        }
        zzfye.zzr(listenableFuture2, new zzw(this, listenableFuture, zzbyv, zzbyo, zza2, zzt.zzB().currentTimeMillis()), this.zzf.zzB());
    }

    public final void zzf(zzbta zzbta) {
        this.zzm = zzbta;
        this.zzi.zzc(1);
    }

    public final void zzg(List list, IObjectWrapper iObjectWrapper, zzbsr zzbsr) {
        zzS(list, iObjectWrapper, zzbsr, true);
    }

    public final void zzh(List list, IObjectWrapper iObjectWrapper, zzbsr zzbsr) {
        zzT(list, iObjectWrapper, zzbsr, true);
    }

    @SuppressLint({"AddJavascriptInterface"})
    public final void zzi(IObjectWrapper iObjectWrapper) {
        ListenableFuture listenableFuture;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzja)).booleanValue()) {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzjb)).booleanValue()) {
                if (!((Boolean) zzba.zzc().zzb(zzbbr.zzje)).booleanValue()) {
                    if (((Boolean) zzba.zzc().zzb(zzbbr.zzjX)).booleanValue()) {
                        listenableFuture = zzfye.zzk(new zzu(this), zzcan.zza);
                    } else {
                        listenableFuture = zzQ(this.zzg, (String) null, AdFormat.BANNER.name(), (zzq) null, (zzl) null).zzc();
                    }
                    zzfye.zzr(listenableFuture, new zzz(this), this.zzf.zzB());
                }
            }
            WebView webView = (WebView) ObjectWrapper.unwrap(iObjectWrapper);
            if (webView == null) {
                zzcaa.zzg("The webView cannot be null.");
            } else if (this.zzp.contains(webView)) {
                zzcaa.zzi("This webview has already been registered.");
            } else {
                this.zzp.add(webView);
                webView.addJavascriptInterface(new TaggingLibraryJsInterface(webView, this.zzh, this.zzr, this.zzs), "gmaSdk");
            }
        }
    }

    public final void zzj(IObjectWrapper iObjectWrapper) {
        View view;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzht)).booleanValue()) {
            MotionEvent motionEvent = (MotionEvent) ObjectWrapper.unwrap(iObjectWrapper);
            zzbta zzbta = this.zzm;
            if (zzbta == null) {
                view = null;
            } else {
                view = zzbta.zza;
            }
            this.zzn = zzbx.zza(motionEvent, view);
            if (motionEvent.getAction() == 0) {
                this.zzo = this.zzn;
            }
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            Point point = this.zzn;
            obtain.setLocation((float) point.x, (float) point.y);
            this.zzh.zzd(obtain);
            obtain.recycle();
        }
    }

    public final void zzk(List list, IObjectWrapper iObjectWrapper, zzbsr zzbsr) {
        zzS(list, iObjectWrapper, zzbsr, false);
    }

    public final void zzl(List list, IObjectWrapper iObjectWrapper, zzbsr zzbsr) {
        zzT(list, iObjectWrapper, zzbsr, false);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Uri zzm(Uri uri, IObjectWrapper iObjectWrapper) throws Exception {
        try {
            uri = this.zzh.zza(uri, this.zzg, (View) ObjectWrapper.unwrap(iObjectWrapper), (Activity) null);
        } catch (zzaqy e10) {
            zzcaa.zzk("", e10);
        }
        if (uri.getQueryParameter("ms") != null) {
            return uri;
        }
        throw new Exception("Failed to append spam signals to click url.");
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzh zzq(zzbyv zzbyv) throws Exception {
        return zzQ(this.zzg, zzbyv.zza, zzbyv.zzb, zzbyv.zzc, zzbyv.zzd);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzu() throws Exception {
        return zzQ(this.zzg, (String) null, AdFormat.BANNER.name(), (zzq) null, (zzl) null).zzc();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzv(zzdnb[] zzdnbArr, String str, zzdnb zzdnb) throws Exception {
        zzdnbArr[0] = zzdnb;
        Context context = this.zzg;
        zzbta zzbta = this.zzm;
        Map map = zzbta.zzb;
        JSONObject zzd2 = zzbx.zzd(context, map, map, zzbta.zza, (ImageView.ScaleType) null);
        JSONObject zzg2 = zzbx.zzg(this.zzg, this.zzm.zza);
        JSONObject zzf2 = zzbx.zzf(this.zzm.zza);
        JSONObject zze2 = zzbx.zze(this.zzg, this.zzm.zza);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("asset_view_signal", zzd2);
        jSONObject.put("ad_view_signal", zzg2);
        jSONObject.put("scroll_view_signal", zzf2);
        jSONObject.put("lock_screen_signal", zze2);
        if ("google.afma.nativeAds.getPublisherCustomRenderedClickSignals".equals(str)) {
            jSONObject.put("click_signal", zzbx.zzc((String) null, this.zzg, this.zzo, this.zzn));
        }
        return zzdnb.zzd(str, jSONObject);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzw(ArrayList arrayList) throws Exception {
        return zzfye.zzm(zzR("google.afma.nativeAds.getPublisherCustomRenderedImpressionSignals"), new zzn(this, arrayList), this.zzk);
    }
}
