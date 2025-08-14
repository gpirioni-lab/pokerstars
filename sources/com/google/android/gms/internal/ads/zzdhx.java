package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.collection.a;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzcs;
import com.google.android.gms.ads.internal.client.zzcw;
import com.google.android.gms.ads.internal.client.zzdg;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

public final class zzdhx extends zzcse {
    public static final zzfud zzc = zzfud.zzq("3010", "3008", "1005", "1009", "2011", "2007");
    private final zzauh zzA;
    private final Executor zzd;
    /* access modifiers changed from: private */
    public final zzdic zze;
    private final zzdik zzf;
    private final zzdjc zzg;
    private final zzdih zzh;
    private final zzdin zzi;
    private final zzgyn zzj;
    private final zzgyn zzk;
    private final zzgyn zzl;
    private final zzgyn zzm;
    private final zzgyn zzn;
    /* access modifiers changed from: private */
    public zzdjy zzo;
    private boolean zzp;
    private boolean zzq;
    private boolean zzr;
    private final zzbxn zzs;
    private final zzaqx zzt;
    private final zzcag zzu;
    private final Context zzv;
    private final zzdhz zzw;
    private final zzela zzx;
    /* access modifiers changed from: private */
    public final Map zzy = new HashMap();
    private final List zzz = new ArrayList();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzdhx(zzcsd zzcsd, Executor executor, zzdic zzdic, zzdik zzdik, zzdjc zzdjc, zzdih zzdih, zzdin zzdin, zzgyn zzgyn, zzgyn zzgyn2, zzgyn zzgyn3, zzgyn zzgyn4, zzgyn zzgyn5, zzbxn zzbxn, zzaqx zzaqx, zzcag zzcag, Context context, zzdhz zzdhz, zzela zzela, zzauh zzauh) {
        super(zzcsd);
        this.zzd = executor;
        this.zze = zzdic;
        this.zzf = zzdik;
        this.zzg = zzdjc;
        this.zzh = zzdih;
        this.zzi = zzdin;
        this.zzj = zzgyn;
        this.zzk = zzgyn2;
        this.zzl = zzgyn3;
        this.zzm = zzgyn4;
        this.zzn = zzgyn5;
        this.zzs = zzbxn;
        this.zzt = zzaqx;
        this.zzu = zzcag;
        this.zzv = context;
        this.zzw = zzdhz;
        this.zzx = zzela;
        this.zzA = zzauh;
    }

    public static boolean zzV(View view) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzjD)).booleanValue()) {
            zzt.zzp();
            long zzt2 = zzs.zzt(view);
            if (view.isShown() && view.getGlobalVisibleRect(new Rect(), (Point) null)) {
                if (zzt2 >= ((long) ((Integer) zzba.zzc().zzb(zzbbr.zzjE)).intValue())) {
                    return true;
                }
            }
            return false;
        } else if (!view.isShown() || !view.getGlobalVisibleRect(new Rect(), (Point) null)) {
            return false;
        } else {
            return true;
        }
    }

    @Nullable
    private final synchronized View zzX(Map map) {
        if (map == null) {
            return null;
        }
        zzfud zzfud = zzc;
        int size = zzfud.size();
        int i10 = 0;
        while (i10 < size) {
            WeakReference weakReference = (WeakReference) map.get((String) zzfud.get(i10));
            i10++;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
        }
        return null;
    }

    @Nullable
    private final synchronized ImageView.ScaleType zzY() {
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzhF)).booleanValue()) {
            return null;
        }
        zzdjy zzdjy = this.zzo;
        if (zzdjy == null) {
            zzcaa.zze("Ad should be associated with an ad view before calling getMediaviewScaleType()");
            return null;
        }
        IObjectWrapper zzj2 = zzdjy.zzj();
        if (zzj2 != null) {
            return (ImageView.ScaleType) ObjectWrapper.unwrap(zzj2);
        }
        return zzdjc.zza;
    }

    private final void zzZ(String str, boolean z10) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzeX)).booleanValue()) {
            ListenableFuture zzw2 = this.zze.zzw();
            if (zzw2 != null) {
                zzfye.zzr(zzw2, new zzdhv(this, "Google", true), this.zzd);
                return;
            }
            return;
        }
        zzf("Google", true);
    }

    private final synchronized void zzaa(View view, Map map, Map map2) {
        this.zzg.zzd(this.zzo);
        this.zzf.zzq(view, map, map2, zzY());
        this.zzq = true;
    }

    /* access modifiers changed from: private */
    public final void zzab(View view, @Nullable zzfip zzfip) {
        zzcfi zzr2 = this.zze.zzr();
        if (this.zzh.zzd() && zzfip != null && zzr2 != null && view != null) {
            zzt.zzA().zzh(zzfip, view);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: zzac */
    public final synchronized void zzx(zzdjy zzdjy) {
        View view;
        if (!this.zzp) {
            this.zzo = zzdjy;
            this.zzg.zze(zzdjy);
            this.zzf.zzy(zzdjy.zzf(), zzdjy.zzm(), zzdjy.zzn(), zzdjy, zzdjy);
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzcr)).booleanValue()) {
                this.zzt.zzc().zzo(zzdjy.zzf());
            }
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzbH)).booleanValue()) {
                zzfbe zzfbe = this.zzb;
                if (zzfbe.zzal) {
                    Iterator<String> keys = zzfbe.zzak.keys();
                    if (keys != null) {
                        while (keys.hasNext()) {
                            String next = keys.next();
                            WeakReference weakReference = (WeakReference) this.zzo.zzl().get(next);
                            this.zzy.put(next, Boolean.FALSE);
                            if (!(weakReference == null || (view = (View) weakReference.get()) == null)) {
                                zzaug zzaug = new zzaug(this.zzv, view);
                                this.zzz.add(zzaug);
                                zzaug.zzc(new zzdhu(this, next));
                            }
                        }
                    }
                }
            }
            if (zzdjy.zzi() != null) {
                zzdjy.zzi().zzc(this.zzs);
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: zzad */
    public final void zzy(zzdjy zzdjy) {
        this.zzf.zzz(zzdjy.zzf(), zzdjy.zzl());
        if (zzdjy.zzh() != null) {
            zzdjy.zzh().setClickable(false);
            zzdjy.zzh().removeAllViews();
        }
        if (zzdjy.zzi() != null) {
            zzdjy.zzi().zze(this.zzs);
        }
        this.zzo = null;
    }

    public static /* synthetic */ void zzq(zzdhx zzdhx) {
        try {
            zzdic zzdic = zzdhx.zze;
            int zzc2 = zzdic.zzc();
            if (zzc2 != 1) {
                if (zzc2 != 2) {
                    if (zzc2 != 3) {
                        if (zzc2 != 6) {
                            if (zzc2 != 7) {
                                zzcaa.zzg("Wrong native template id!");
                                return;
                            }
                            zzdin zzdin = zzdhx.zzi;
                            if (zzdin.zzg() != null) {
                                zzdin.zzg().zzg((zzbld) zzdhx.zzm.zzb());
                            }
                        } else if (zzdhx.zzi.zzf() != null) {
                            zzdhx.zzZ("Google", true);
                            zzdhx.zzi.zzf().zze((zzbgt) zzdhx.zzl.zzb());
                        }
                    } else if (zzdhx.zzi.zzd(zzdic.zzA()) != null) {
                        if (zzdhx.zze.zzs() != null) {
                            zzdhx.zzf("Google", true);
                        }
                        zzdhx.zzi.zzd(zzdhx.zze.zzA()).zze((zzbfq) zzdhx.zzn.zzb());
                    }
                } else if (zzdhx.zzi.zza() != null) {
                    zzdhx.zzZ("Google", true);
                    zzdhx.zzi.zza().zze((zzbfl) zzdhx.zzk.zzb());
                }
            } else if (zzdhx.zzi.zzb() != null) {
                zzdhx.zzZ("Google", true);
                zzdhx.zzi.zzb().zze((zzbfn) zzdhx.zzj.zzb());
            }
        } catch (RemoteException e10) {
            zzcaa.zzh("RemoteException when notifyAdLoad is called", e10);
        }
    }

    public final synchronized void zzA(@Nullable zzcw zzcw) {
        this.zzf.zzj(zzcw);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0034, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzB(android.view.View r10, android.view.View r11, java.util.Map r12, java.util.Map r13, boolean r14) {
        /*
            r9 = this;
            monitor-enter(r9)
            com.google.android.gms.internal.ads.zzdjc r0 = r9.zzg     // Catch:{ all -> 0x0035 }
            com.google.android.gms.internal.ads.zzdjy r1 = r9.zzo     // Catch:{ all -> 0x0035 }
            r0.zzc(r1)     // Catch:{ all -> 0x0035 }
            com.google.android.gms.internal.ads.zzdik r2 = r9.zzf     // Catch:{ all -> 0x0035 }
            android.widget.ImageView$ScaleType r8 = r9.zzY()     // Catch:{ all -> 0x0035 }
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r2.zzk(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0035 }
            boolean r10 = r9.zzr     // Catch:{ all -> 0x0035 }
            if (r10 == 0) goto L_0x0033
            com.google.android.gms.internal.ads.zzdic r10 = r9.zze     // Catch:{ all -> 0x0035 }
            com.google.android.gms.internal.ads.zzcfi r11 = r10.zzs()     // Catch:{ all -> 0x0035 }
            if (r11 != 0) goto L_0x0023
            goto L_0x0033
        L_0x0023:
            com.google.android.gms.internal.ads.zzcfi r10 = r10.zzs()     // Catch:{ all -> 0x0035 }
            androidx.collection.a r11 = new androidx.collection.a     // Catch:{ all -> 0x0035 }
            r11.<init>()     // Catch:{ all -> 0x0035 }
            java.lang.String r12 = "onSdkAdUserInteractionClick"
            r10.zzd(r12, r11)     // Catch:{ all -> 0x0035 }
            monitor-exit(r9)
            return
        L_0x0033:
            monitor-exit(r9)
            return
        L_0x0035:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdhx.zzB(android.view.View, android.view.View, java.util.Map, java.util.Map, boolean):void");
    }

    public final synchronized void zzC(@Nullable View view, int i10) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzkm)).booleanValue()) {
            zzdjy zzdjy = this.zzo;
            if (zzdjy == null) {
                zzcaa.zze("Ad should be associated with an ad view before calling performClickForCustomGesture()");
            } else {
                this.zzd.execute(new zzdhn(this, view, zzdjy instanceof zzdiw, i10));
            }
        }
    }

    public final synchronized void zzD(String str) {
        this.zzf.zzl(str);
    }

    public final synchronized void zzE(Bundle bundle) {
        this.zzf.zzm(bundle);
    }

    public final synchronized void zzF() {
        zzdjy zzdjy = this.zzo;
        if (zzdjy == null) {
            zzcaa.zze("Ad should be associated with an ad view before calling recordCustomClickGesture()");
        } else {
            this.zzd.execute(new zzdhr(this, zzdjy instanceof zzdiw));
        }
    }

    public final synchronized void zzG() {
        if (!this.zzq) {
            this.zzf.zzr();
        }
    }

    public final void zzH(View view) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzeX)).booleanValue()) {
            zzcas zzp2 = this.zze.zzp();
            if (zzp2 != null) {
                zzfye.zzr(zzp2, new zzdhw(this, view), this.zzd);
                return;
            }
            return;
        }
        zzab(view, this.zze.zzu());
    }

    public final synchronized void zzI(View view, MotionEvent motionEvent, View view2) {
        this.zzf.zzs(view, motionEvent, view2);
    }

    public final synchronized void zzJ(Bundle bundle) {
        this.zzf.zzt(bundle);
    }

    public final synchronized void zzK(View view) {
        this.zzf.zzu(view);
    }

    public final synchronized void zzL() {
        this.zzf.zzv();
    }

    public final synchronized void zzM(zzcs zzcs) {
        this.zzf.zzw(zzcs);
    }

    public final synchronized void zzN(zzdg zzdg) {
        this.zzx.zza(zzdg);
    }

    public final synchronized void zzO(zzbgq zzbgq) {
        this.zzf.zzx(zzbgq);
    }

    public final synchronized void zzP(zzdjy zzdjy) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzbF)).booleanValue()) {
            zzs.zza.post(new zzdhs(this, zzdjy));
        } else {
            zzx(zzdjy);
        }
    }

    public final synchronized void zzQ(zzdjy zzdjy) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzbF)).booleanValue()) {
            zzs.zza.post(new zzdho(this, zzdjy));
        } else {
            zzy(zzdjy);
        }
    }

    public final boolean zzR() {
        return this.zzh.zze();
    }

    public final synchronized boolean zzS() {
        return this.zzf.zzA();
    }

    public final synchronized boolean zzT() {
        return this.zzf.zzB();
    }

    public final boolean zzU() {
        return this.zzh.zzd();
    }

    public final synchronized boolean zzW(Bundle bundle) {
        if (this.zzq) {
            return true;
        }
        boolean zzC = this.zzf.zzC(bundle);
        this.zzq = zzC;
        return zzC;
    }

    public final synchronized int zza() {
        return this.zzf.zza();
    }

    public final synchronized void zzb() {
        this.zzp = true;
        this.zzd.execute(new zzdht(this));
        super.zzb();
    }

    public final zzdhz zzc() {
        return this.zzw;
    }

    @Nullable
    public final zzfip zzf(String str, boolean z10) {
        boolean z11;
        boolean z12;
        String str2;
        zzedh zzedh;
        zzedi zzedi;
        String str3;
        if (!this.zzh.zzd() || TextUtils.isEmpty(str)) {
            return null;
        }
        zzdic zzdic = this.zze;
        zzcfi zzr2 = zzdic.zzr();
        zzcfi zzs2 = zzdic.zzs();
        if (zzr2 == null && zzs2 == null) {
            zzcaa.zzj("Omid display and video webview are null. Skipping initialization.");
            return null;
        }
        boolean z13 = false;
        if (zzr2 != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (zzs2 != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzeV)).booleanValue()) {
            this.zzh.zza();
            int zzb = this.zzh.zza().zzb();
            int i10 = zzb - 1;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (zzb == 1) {
                        str3 = "VIDEO";
                    } else if (zzb != 2) {
                        str3 = "UNKNOWN";
                    } else {
                        str3 = "DISPLAY";
                    }
                    zzcaa.zzj("Unknown omid media type: " + str3 + ". Not initializing Omid.");
                    return null;
                } else if (zzr2 != null) {
                    z13 = true;
                    z12 = false;
                } else {
                    zzcaa.zzj("Omid media type was display but there was no display webview.");
                    return null;
                }
            } else if (zzs2 != null) {
                z12 = true;
            } else {
                zzcaa.zzj("Omid media type was video but there was no video webview.");
                return null;
            }
        } else {
            z13 = z11;
        }
        if (z13) {
            str2 = null;
        } else {
            str2 = "javascript";
            zzr2 = zzs2;
        }
        zzr2.zzG();
        if (!zzt.zzA().zzj(this.zzv)) {
            zzcaa.zzj("Failed to initialize omid in InternalNativeAd");
            return null;
        }
        zzcag zzcag = this.zzu;
        String str4 = zzcag.zzb + "." + zzcag.zzc;
        if (z12) {
            zzedh = zzedh.VIDEO;
            zzedi = zzedi.DEFINED_BY_JAVASCRIPT;
        } else {
            zzedh = zzedh.NATIVE_DISPLAY;
            if (this.zze.zzc() == 3) {
                zzedi = zzedi.UNSPECIFIED;
            } else {
                zzedi = zzedi.ONE_PIXEL;
            }
        }
        zzfip zzb2 = zzt.zzA().zzb(str4, zzr2.zzG(), "", "javascript", str2, str, zzedi, zzedh, this.zzb.zzam);
        if (zzb2 == null) {
            zzcaa.zzj("Failed to create omid session in InternalNativeAd");
            return null;
        }
        this.zze.zzW(zzb2);
        zzr2.zzap(zzb2);
        if (z12) {
            zzt.zzA().zzh(zzb2, zzs2.zzF());
            this.zzr = true;
        }
        if (z10) {
            zzt.zzA().zzi(zzb2);
            zzr2.zzd("onSdkLoaded", new a());
        }
        return zzb2;
    }

    public final String zzg() {
        return this.zzh.zzb();
    }

    public final synchronized JSONObject zzi(View view, Map map, Map map2) {
        return this.zzf.zze(view, map, map2, zzY());
    }

    public final void zzj() {
        this.zzd.execute(new zzdhp(this));
        if (this.zze.zzc() != 7) {
            Executor executor = this.zzd;
            zzdik zzdik = this.zzf;
            zzdik.getClass();
            executor.execute(new zzdhq(zzdik));
        }
        super.zzj();
    }

    public final synchronized JSONObject zzk(View view, Map map, Map map2) {
        return this.zzf.zzf(view, map, map2, zzY());
    }

    public final void zzs(View view) {
        zzfip zzu2 = this.zze.zzu();
        if (this.zzh.zzd() && zzu2 != null && view != null) {
            zzt.zzA().zzf(zzu2, view);
        }
    }

    public final synchronized void zzt() {
        this.zzf.zzh();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzu() {
        this.zzf.zzi();
        this.zze.zzI();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzv(View view, boolean z10, int i10) {
        this.zzf.zzo(view, this.zzo.zzf(), this.zzo.zzl(), this.zzo.zzm(), z10, zzY(), i10);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzw(boolean z10) {
        this.zzf.zzo((View) null, this.zzo.zzf(), this.zzo.zzl(), this.zzo.zzm(), z10, zzY(), 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0089, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00ec, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzz(android.view.View r4, java.util.Map r5, java.util.Map r6, boolean r7) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.zzq     // Catch:{ all -> 0x00f2 }
            if (r0 == 0) goto L_0x0007
            monitor-exit(r3)
            return
        L_0x0007:
            com.google.android.gms.internal.ads.zzbbj r0 = com.google.android.gms.internal.ads.zzbbr.zzbH     // Catch:{ all -> 0x00f2 }
            com.google.android.gms.internal.ads.zzbbp r1 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch:{ all -> 0x00f2 }
            java.lang.Object r0 = r1.zzb(r0)     // Catch:{ all -> 0x00f2 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x00f2 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x00f2 }
            if (r0 == 0) goto L_0x0045
            com.google.android.gms.internal.ads.zzfbe r0 = r3.zzb     // Catch:{ all -> 0x00f2 }
            boolean r0 = r0.zzal     // Catch:{ all -> 0x00f2 }
            if (r0 == 0) goto L_0x0045
            java.util.Map r0 = r3.zzy     // Catch:{ all -> 0x00f2 }
            java.util.Set r0 = r0.keySet()     // Catch:{ all -> 0x00f2 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x00f2 }
        L_0x0029:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x00f2 }
            if (r1 == 0) goto L_0x0045
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x00f2 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x00f2 }
            java.util.Map r2 = r3.zzy     // Catch:{ all -> 0x00f2 }
            java.lang.Object r1 = r2.get(r1)     // Catch:{ all -> 0x00f2 }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x00f2 }
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x00f2 }
            if (r1 != 0) goto L_0x0029
            monitor-exit(r3)
            return
        L_0x0045:
            if (r7 != 0) goto L_0x008a
            com.google.android.gms.internal.ads.zzbbj r7 = com.google.android.gms.internal.ads.zzbbr.zzdH     // Catch:{ all -> 0x00f2 }
            com.google.android.gms.internal.ads.zzbbp r0 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch:{ all -> 0x00f2 }
            java.lang.Object r7 = r0.zzb(r7)     // Catch:{ all -> 0x00f2 }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ all -> 0x00f2 }
            boolean r7 = r7.booleanValue()     // Catch:{ all -> 0x00f2 }
            if (r7 == 0) goto L_0x0088
            if (r5 == 0) goto L_0x0088
            java.util.Set r7 = r5.entrySet()     // Catch:{ all -> 0x00f2 }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ all -> 0x00f2 }
        L_0x0063:
            boolean r0 = r7.hasNext()     // Catch:{ all -> 0x00f2 }
            if (r0 == 0) goto L_0x0088
            java.lang.Object r0 = r7.next()     // Catch:{ all -> 0x00f2 }
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch:{ all -> 0x00f2 }
            java.lang.Object r0 = r0.getValue()     // Catch:{ all -> 0x00f2 }
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0     // Catch:{ all -> 0x00f2 }
            java.lang.Object r0 = r0.get()     // Catch:{ all -> 0x00f2 }
            android.view.View r0 = (android.view.View) r0     // Catch:{ all -> 0x00f2 }
            if (r0 == 0) goto L_0x0063
            boolean r0 = zzV(r0)     // Catch:{ all -> 0x00f2 }
            if (r0 == 0) goto L_0x0063
            r3.zzaa(r4, r5, r6)     // Catch:{ all -> 0x00f2 }
            monitor-exit(r3)
            return
        L_0x0088:
            monitor-exit(r3)
            return
        L_0x008a:
            android.view.View r7 = r3.zzX(r5)     // Catch:{ all -> 0x00f2 }
            if (r7 != 0) goto L_0x0095
            r3.zzaa(r4, r5, r6)     // Catch:{ all -> 0x00f2 }
            monitor-exit(r3)
            return
        L_0x0095:
            com.google.android.gms.internal.ads.zzbbj r0 = com.google.android.gms.internal.ads.zzbbr.zzdI     // Catch:{ all -> 0x00f2 }
            com.google.android.gms.internal.ads.zzbbp r1 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch:{ all -> 0x00f2 }
            java.lang.Object r0 = r1.zzb(r0)     // Catch:{ all -> 0x00f2 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x00f2 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x00f2 }
            if (r0 == 0) goto L_0x00b4
            boolean r7 = zzV(r7)     // Catch:{ all -> 0x00f2 }
            if (r7 == 0) goto L_0x00b2
            r3.zzaa(r4, r5, r6)     // Catch:{ all -> 0x00f2 }
            monitor-exit(r3)
            return
        L_0x00b2:
            monitor-exit(r3)
            return
        L_0x00b4:
            com.google.android.gms.internal.ads.zzbbj r0 = com.google.android.gms.internal.ads.zzbbr.zzdJ     // Catch:{ all -> 0x00f2 }
            com.google.android.gms.internal.ads.zzbbp r1 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch:{ all -> 0x00f2 }
            java.lang.Object r0 = r1.zzb(r0)     // Catch:{ all -> 0x00f2 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x00f2 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x00f2 }
            if (r0 == 0) goto L_0x00ed
            android.graphics.Rect r0 = new android.graphics.Rect     // Catch:{ all -> 0x00f2 }
            r0.<init>()     // Catch:{ all -> 0x00f2 }
            r1 = 0
            boolean r1 = r7.getGlobalVisibleRect(r0, r1)     // Catch:{ all -> 0x00f2 }
            if (r1 == 0) goto L_0x00eb
            int r1 = r7.getHeight()     // Catch:{ all -> 0x00f2 }
            int r2 = r0.height()     // Catch:{ all -> 0x00f2 }
            if (r1 != r2) goto L_0x00eb
            int r7 = r7.getWidth()     // Catch:{ all -> 0x00f2 }
            int r0 = r0.width()     // Catch:{ all -> 0x00f2 }
            if (r7 != r0) goto L_0x00eb
            r3.zzaa(r4, r5, r6)     // Catch:{ all -> 0x00f2 }
            monitor-exit(r3)
            return
        L_0x00eb:
            monitor-exit(r3)
            return
        L_0x00ed:
            r3.zzaa(r4, r5, r6)     // Catch:{ all -> 0x00f2 }
            monitor-exit(r3)
            return
        L_0x00f2:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdhx.zzz(android.view.View, java.util.Map, java.util.Map, boolean):void");
    }
}
