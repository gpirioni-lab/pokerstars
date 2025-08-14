package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzcn;
import com.google.android.gms.ads.internal.client.zzda;
import com.google.android.gms.ads.internal.client.zzff;
import com.google.android.gms.ads.internal.util.zzas;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public final class zzcls extends zzcn {
    private final Context zza;
    private final zzcag zzb;
    private final zzdpc zzc;
    private final zzedp zzd;
    private final zzejt zze;
    private final zzdtj zzf;
    private final zzbyf zzg;
    private final zzdph zzh;
    private final zzdue zzi;
    private final zzbed zzj;
    private final zzfhu zzk;
    private final zzfcu zzl;
    private final zzbbs zzm;
    private boolean zzn = false;

    zzcls(Context context, zzcag zzcag, zzdpc zzdpc, zzedp zzedp, zzejt zzejt, zzdtj zzdtj, zzbyf zzbyf, zzdph zzdph, zzdue zzdue, zzbed zzbed, zzfhu zzfhu, zzfcu zzfcu, zzbbs zzbbs) {
        this.zza = context;
        this.zzb = zzcag;
        this.zzc = zzdpc;
        this.zzd = zzedp;
        this.zze = zzejt;
        this.zzf = zzdtj;
        this.zzg = zzbyf;
        this.zzh = zzdph;
        this.zzi = zzdue;
        this.zzj = zzbed;
        this.zzk = zzfhu;
        this.zzl = zzfcu;
        this.zzm = zzbbs;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zzb() {
        if (zzt.zzo().zzh().zzP()) {
            if (!zzt.zzs().zzj(this.zza, zzt.zzo().zzh().zzl(), this.zzb.zza)) {
                zzt.zzo().zzh().zzB(false);
                zzt.zzo().zzh().zzA("");
            }
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zzc(Runnable runnable) {
        Preconditions.checkMainThread("Adapters must be initialized on the main thread.");
        Map zze2 = zzt.zzo().zzh().zzh().zze();
        if (!zze2.isEmpty()) {
            if (runnable != null) {
                try {
                    runnable.run();
                } catch (Throwable th2) {
                    zzcaa.zzk("Could not initialize rewarded ads.", th2);
                    return;
                }
            }
            if (this.zzc.zzd()) {
                HashMap hashMap = new HashMap();
                for (zzboa zzboa : zze2.values()) {
                    for (zzbnz zzbnz : zzboa.zza) {
                        String str = zzbnz.zzk;
                        for (String str2 : zzbnz.zzc) {
                            if (!hashMap.containsKey(str2)) {
                                hashMap.put(str2, new ArrayList());
                            }
                            if (str != null) {
                                ((List) hashMap.get(str2)).add(str);
                            }
                        }
                    }
                }
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : hashMap.entrySet()) {
                    String str3 = (String) entry.getKey();
                    try {
                        zzedq zza2 = this.zzd.zza(str3, jSONObject);
                        if (zza2 != null) {
                            zzfcw zzfcw = (zzfcw) zza2.zzb;
                            if (!zzfcw.zzC() && zzfcw.zzB()) {
                                zzfcw.zzj(this.zza, (zzefk) zza2.zzc, (List) entry.getValue());
                                zzcaa.zze("Initialized rewarded video mediation adapter " + str3);
                            }
                        }
                    } catch (zzfcf e10) {
                        zzcaa.zzk("Failed to initialize rewarded video mediation adapter \"" + str3 + "\"", e10);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzd() {
        zzfde.zzb(this.zza, true);
    }

    public final synchronized float zze() {
        return zzt.zzr().zza();
    }

    public final String zzf() {
        return this.zzb.zza;
    }

    public final List zzg() throws RemoteException {
        return this.zzf.zzg();
    }

    public final void zzh(String str) {
        this.zze.zzg(str);
    }

    public final void zzi() {
        this.zzf.zzl();
    }

    public final void zzj(boolean z10) throws RemoteException {
        try {
            zzfoj.zzi(this.zza).zzn(z10);
        } catch (IOException e10) {
            throw new RemoteException(e10.getMessage());
        }
    }

    public final synchronized void zzk() {
        if (this.zzn) {
            zzcaa.zzj("Mobile ads is initialized already.");
            return;
        }
        zzbbr.zza(this.zza);
        this.zzm.zza();
        zzt.zzo().zzs(this.zza, this.zzb);
        zzt.zzc().zzi(this.zza);
        this.zzn = true;
        this.zzf.zzr();
        this.zze.zze();
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzdO)).booleanValue()) {
            this.zzh.zzc();
        }
        this.zzi.zzg();
        if (((Boolean) zzba.zzc().zzb(zzbbr.zziO)).booleanValue()) {
            zzcan.zza.execute(new zzclo(this));
        }
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzjQ)).booleanValue()) {
            zzcan.zza.execute(new zzcln(this));
        }
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzcC)).booleanValue()) {
            zzcan.zza.execute(new zzclp(this));
        }
    }

    public final void zzl(@Nullable String str, IObjectWrapper iObjectWrapper) {
        String str2;
        String str3;
        zzclq zzclq;
        zzbbr.zza(this.zza);
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzdS)).booleanValue()) {
            zzt.zzp();
            str2 = zzs.zzn(this.zza);
        } else {
            str2 = "";
        }
        boolean z10 = true;
        if (true == TextUtils.isEmpty(str2)) {
            str3 = str;
        } else {
            str3 = str2;
        }
        if (!TextUtils.isEmpty(str3)) {
            boolean booleanValue = ((Boolean) zzba.zzc().zzb(zzbbr.zzdM)).booleanValue();
            zzbbj zzbbj = zzbbr.zzaO;
            boolean booleanValue2 = booleanValue | ((Boolean) zzba.zzc().zzb(zzbbj)).booleanValue();
            if (((Boolean) zzba.zzc().zzb(zzbbj)).booleanValue()) {
                zzclq = new zzclq(this, (Runnable) ObjectWrapper.unwrap(iObjectWrapper));
            } else {
                zzclq = null;
                z10 = booleanValue2;
            }
            zzclq zzclq2 = zzclq;
            if (z10) {
                zzt.zza().zza(this.zza, this.zzb, str3, zzclq2, this.zzk);
            }
        }
    }

    public final void zzm(zzda zzda) throws RemoteException {
        this.zzi.zzh(zzda, zzdud.API);
    }

    public final void zzn(IObjectWrapper iObjectWrapper, String str) {
        if (iObjectWrapper == null) {
            zzcaa.zzg("Wrapped context is null. Failed to open debug menu.");
            return;
        }
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        if (context == null) {
            zzcaa.zzg("Context is null. Failed to open debug menu.");
            return;
        }
        zzas zzas = new zzas(context);
        zzas.zzn(str);
        zzas.zzo(this.zzb.zza);
        zzas.zzr();
    }

    public final void zzo(zzbof zzbof) throws RemoteException {
        this.zzl.zzf(zzbof);
    }

    public final synchronized void zzp(boolean z10) {
        zzt.zzr().zzc(z10);
    }

    public final synchronized void zzq(float f10) {
        zzt.zzr().zzd(f10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0030, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzr(java.lang.String r8) {
        /*
            r7 = this;
            monitor-enter(r7)
            android.content.Context r0 = r7.zza     // Catch:{ all -> 0x0031 }
            com.google.android.gms.internal.ads.zzbbr.zza(r0)     // Catch:{ all -> 0x0031 }
            boolean r0 = android.text.TextUtils.isEmpty(r8)     // Catch:{ all -> 0x0031 }
            if (r0 != 0) goto L_0x002f
            com.google.android.gms.internal.ads.zzbbj r0 = com.google.android.gms.internal.ads.zzbbr.zzdM     // Catch:{ all -> 0x0031 }
            com.google.android.gms.internal.ads.zzbbp r1 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch:{ all -> 0x0031 }
            java.lang.Object r0 = r1.zzb(r0)     // Catch:{ all -> 0x0031 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0031 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0031 }
            if (r0 == 0) goto L_0x002f
            com.google.android.gms.ads.internal.zze r1 = com.google.android.gms.ads.internal.zzt.zza()     // Catch:{ all -> 0x0031 }
            android.content.Context r2 = r7.zza     // Catch:{ all -> 0x0031 }
            com.google.android.gms.internal.ads.zzcag r3 = r7.zzb     // Catch:{ all -> 0x0031 }
            r5 = 0
            com.google.android.gms.internal.ads.zzfhu r6 = r7.zzk     // Catch:{ all -> 0x0031 }
            r4 = r8
            r1.zza(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0031 }
            monitor-exit(r7)
            return
        L_0x002f:
            monitor-exit(r7)
            return
        L_0x0031:
            r8 = move-exception
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcls.zzr(java.lang.String):void");
    }

    public final void zzs(zzbkv zzbkv) throws RemoteException {
        this.zzf.zzs(zzbkv);
    }

    public final void zzt(String str) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zziZ)).booleanValue()) {
            zzt.zzo().zzw(str);
        }
    }

    public final void zzu(zzff zzff) throws RemoteException {
        this.zzg.zzq(this.zza, zzff);
    }

    public final synchronized boolean zzv() {
        return zzt.zzr().zze();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzw() {
        this.zzj.zza(new zzbtk());
    }
}
