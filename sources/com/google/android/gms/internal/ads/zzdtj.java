package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzdtj {
    private boolean zza = false;
    private boolean zzb = false;
    /* access modifiers changed from: private */
    public boolean zzc = false;
    /* access modifiers changed from: private */
    public final long zzd;
    /* access modifiers changed from: private */
    public final zzcas zze = new zzcas();
    private final Context zzf;
    private final WeakReference zzg;
    private final zzdpc zzh;
    /* access modifiers changed from: private */
    public final Executor zzi;
    private final Executor zzj;
    private final ScheduledExecutorService zzk;
    /* access modifiers changed from: private */
    public final zzdrq zzl;
    private final zzcag zzm;
    private final Map zzn = new ConcurrentHashMap();
    /* access modifiers changed from: private */
    public final zzdcz zzo;
    /* access modifiers changed from: private */
    public final zzfhu zzp;
    private boolean zzq = true;

    public zzdtj(Executor executor, Context context, WeakReference weakReference, Executor executor2, zzdpc zzdpc, ScheduledExecutorService scheduledExecutorService, zzdrq zzdrq, zzcag zzcag, zzdcz zzdcz, zzfhu zzfhu) {
        this.zzh = zzdpc;
        this.zzf = context;
        this.zzg = weakReference;
        this.zzi = executor2;
        this.zzk = scheduledExecutorService;
        this.zzj = executor;
        this.zzl = zzdrq;
        this.zzm = zzcag;
        this.zzo = zzdcz;
        this.zzp = zzfhu;
        this.zzd = zzt.zzB().elapsedRealtime();
        zzv("com.google.android.gms.ads.MobileAds", false, "", 0);
    }

    static /* bridge */ /* synthetic */ void zzj(zzdtj zzdtj, String str) {
        zzdtj zzdtj2 = zzdtj;
        int i10 = 5;
        zzfhg zza2 = zzfhf.zza(zzdtj2.zzf, 5);
        zza2.zzh();
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject = new JSONObject(str).getJSONObject("initializer_settings").getJSONObject("config");
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                zzfhg zza3 = zzfhf.zza(zzdtj2.zzf, i10);
                zza3.zzh();
                zza3.zzd(next);
                Object obj = new Object();
                zzcas zzcas = new zzcas();
                ListenableFuture zzo2 = zzfye.zzo(zzcas, ((Long) zzba.zzc().zzb(zzbbr.zzbL)).longValue(), TimeUnit.SECONDS, zzdtj2.zzk);
                zzdtj2.zzl.zzc(next);
                zzdtj2.zzo.zzc(next);
                long elapsedRealtime = zzt.zzB().elapsedRealtime();
                zzdta zzdta = r1;
                ListenableFuture listenableFuture = zzo2;
                zzdta zzdta2 = new zzdta(zzdtj, obj, zzcas, next, elapsedRealtime, zza3);
                listenableFuture.addListener(zzdta, zzdtj2.zzi);
                arrayList.add(listenableFuture);
                zzdti zzdti = new zzdti(zzdtj, obj, next, elapsedRealtime, zza3, zzcas);
                JSONObject optJSONObject = jSONObject.optJSONObject(next);
                ArrayList arrayList2 = new ArrayList();
                if (optJSONObject != null) {
                    try {
                        JSONArray jSONArray = optJSONObject.getJSONArray("data");
                        int i11 = 0;
                        while (i11 < jSONArray.length()) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                            String optString = jSONObject2.optString("format", "");
                            JSONObject optJSONObject2 = jSONObject2.optJSONObject("data");
                            Bundle bundle = new Bundle();
                            if (optJSONObject2 != null) {
                                Iterator<String> keys2 = optJSONObject2.keys();
                                while (keys2.hasNext()) {
                                    String next2 = keys2.next();
                                    bundle.putString(next2, optJSONObject2.optString(next2, ""));
                                    jSONArray = jSONArray;
                                }
                            }
                            JSONArray jSONArray2 = jSONArray;
                            arrayList2.add(new zzbky(optString, bundle));
                            i11++;
                            jSONArray = jSONArray2;
                        }
                    } catch (JSONException unused) {
                    }
                }
                zzdtj2.zzv(next, false, "", 0);
                try {
                    zzdtj2.zzj.execute(new zzdte(zzdtj, zzdtj2.zzh.zzc(next, new JSONObject()), zzdti, arrayList2, next));
                } catch (zzfcf unused2) {
                    try {
                        zzdti.zze("Failed to create Adapter.");
                    } catch (RemoteException e10) {
                        zzcaa.zzh("", e10);
                    }
                }
                i10 = 5;
            }
            zzfye.zza(arrayList).zza(new zzdtb(zzdtj2, zza2), zzdtj2.zzi);
        } catch (JSONException e11) {
            zze.zzb("Malformed CLD response", e11);
            zzdtj2.zzo.zza("MalformedJson");
            zzdtj2.zzl.zza("MalformedJson");
            zzdtj2.zze.zzd(e11);
            zzt.zzo().zzu(e11, "AdapterInitializer.updateAdapterStatus");
            zzfhu zzfhu = zzdtj2.zzp;
            zza2.zzg(e11);
            zza2.zzf(false);
            zzfhu.zzb(zza2.zzl());
        }
    }

    private final synchronized ListenableFuture zzu() {
        String zzc2 = zzt.zzo().zzh().zzh().zzc();
        if (!TextUtils.isEmpty(zzc2)) {
            return zzfye.zzh(zzc2);
        }
        zzcas zzcas = new zzcas();
        zzt.zzo().zzh().zzq(new zzdtf(this, zzcas));
        return zzcas;
    }

    /* access modifiers changed from: private */
    public final void zzv(String str, boolean z10, String str2, int i10) {
        this.zzn.put(str, new zzbko(str, z10, i10, str2));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Object zzf(zzfhg zzfhg) throws Exception {
        this.zze.zzc(Boolean.TRUE);
        zzfhu zzfhu = this.zzp;
        zzfhg.zzf(true);
        zzfhu.zzb(zzfhg.zzl());
        return null;
    }

    public final List zzg() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.zzn.keySet()) {
            zzbko zzbko = (zzbko) this.zzn.get(str);
            arrayList.add(new zzbko(str, zzbko.zzb, zzbko.zzc, zzbko.zzd));
        }
        return arrayList;
    }

    public final void zzl() {
        this.zzq = false;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzm() {
        synchronized (this) {
            if (!this.zzc) {
                zzv("com.google.android.gms.ads.MobileAds", false, "Timeout.", (int) (zzt.zzB().elapsedRealtime() - this.zzd));
                this.zzl.zzb("com.google.android.gms.ads.MobileAds", "timeout");
                this.zzo.zzb("com.google.android.gms.ads.MobileAds", "timeout");
                this.zze.zzd(new Exception());
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Can't wrap try/catch for region: R(3:7|8|9) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002b, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002c, code lost:
        com.google.android.gms.internal.ads.zzcaa.zzh("", r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0031, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:?, code lost:
        r3.zze("Failed to initialize adapter. " + r5 + " does not implement the initialize() method.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002a, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0011 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final /* synthetic */ void zzn(com.google.android.gms.internal.ads.zzfcw r2, com.google.android.gms.internal.ads.zzbks r3, java.util.List r4, java.lang.String r5) {
        /*
            r1 = this;
            java.lang.ref.WeakReference r0 = r1.zzg     // Catch:{ zzfcf -> 0x0011 }
            java.lang.Object r0 = r0.get()     // Catch:{ zzfcf -> 0x0011 }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ zzfcf -> 0x0011 }
            if (r0 == 0) goto L_0x000b
            goto L_0x000d
        L_0x000b:
            android.content.Context r0 = r1.zzf     // Catch:{ zzfcf -> 0x0011 }
        L_0x000d:
            r2.zzi(r0, r3, r4)     // Catch:{ zzfcf -> 0x0011 }
            return
        L_0x0011:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ RemoteException -> 0x002b }
            r2.<init>()     // Catch:{ RemoteException -> 0x002b }
            java.lang.String r4 = "Failed to initialize adapter. "
            r2.append(r4)     // Catch:{ RemoteException -> 0x002b }
            r2.append(r5)     // Catch:{ RemoteException -> 0x002b }
            java.lang.String r4 = " does not implement the initialize() method."
            r2.append(r4)     // Catch:{ RemoteException -> 0x002b }
            java.lang.String r2 = r2.toString()     // Catch:{ RemoteException -> 0x002b }
            r3.zze(r2)     // Catch:{ RemoteException -> 0x002b }
            return
        L_0x002b:
            r2 = move-exception
            java.lang.String r3 = ""
            com.google.android.gms.internal.ads.zzcaa.zzh(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdtj.zzn(com.google.android.gms.internal.ads.zzfcw, com.google.android.gms.internal.ads.zzbks, java.util.List, java.lang.String):void");
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzo(zzcas zzcas) {
        this.zzi.execute(new zzdsy(this, zzcas));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzp() {
        this.zzl.zze();
        this.zzo.zze();
        this.zzb = true;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzq(Object obj, zzcas zzcas, String str, long j10, zzfhg zzfhg) {
        synchronized (obj) {
            if (!zzcas.isDone()) {
                zzv(str, false, "Timeout.", (int) (zzt.zzB().elapsedRealtime() - j10));
                this.zzl.zzb(str, "timeout");
                this.zzo.zzb(str, "timeout");
                zzfhu zzfhu = this.zzp;
                zzfhg.zzc("Timeout");
                zzfhg.zzf(false);
                zzfhu.zzb(zzfhg.zzl());
                zzcas.zzc(Boolean.FALSE);
            }
        }
    }

    public final void zzr() {
        if (!((Boolean) zzbdp.zza.zze()).booleanValue()) {
            if (this.zzm.zzc >= ((Integer) zzba.zzc().zzb(zzbbr.zzbK)).intValue() && this.zzq) {
                if (!this.zza) {
                    synchronized (this) {
                        if (!this.zza) {
                            this.zzl.zzf();
                            this.zzo.zzf();
                            this.zze.addListener(new zzdsz(this), this.zzi);
                            this.zza = true;
                            ListenableFuture zzu = zzu();
                            this.zzk.schedule(new zzdtc(this), ((Long) zzba.zzc().zzb(zzbbr.zzbM)).longValue(), TimeUnit.SECONDS);
                            zzfye.zzr(zzu, new zzdth(this), this.zzi);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
        }
        if (!this.zza) {
            zzv("com.google.android.gms.ads.MobileAds", true, "", 0);
            this.zze.zzc(Boolean.FALSE);
            this.zza = true;
            this.zzb = true;
        }
    }

    public final void zzs(zzbkv zzbkv) {
        this.zze.addListener(new zzdtd(this, zzbkv), this.zzj);
    }

    public final boolean zzt() {
        return this.zzb;
    }
}
