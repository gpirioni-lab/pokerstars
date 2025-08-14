package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzbb;
import com.google.android.gms.ads.internal.util.zzca;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zza;
import com.google.android.gms.ads.internal.zzt;
import java.util.ArrayList;

public final class zzbmu {
    /* access modifiers changed from: private */
    public final Object zza = new Object();
    private final Context zzb;
    private final String zzc;
    private final zzcag zzd;
    /* access modifiers changed from: private */
    @Nullable
    public final zzfhu zze;
    private final zzbb zzf;
    private final zzbb zzg;
    /* access modifiers changed from: private */
    @Nullable
    public zzbmt zzh;
    /* access modifiers changed from: private */
    public int zzi = 1;

    public zzbmu(Context context, zzcag zzcag, String str, zzbb zzbb, zzbb zzbb2, @Nullable zzfhu zzfhu) {
        this.zzc = str;
        this.zzb = context.getApplicationContext();
        this.zzd = zzcag;
        this.zze = zzfhu;
        this.zzf = zzbb;
        this.zzg = zzbb2;
    }

    public final zzbmo zzb(@Nullable zzaqx zzaqx) {
        synchronized (this.zza) {
            synchronized (this.zza) {
                zzbmt zzbmt = this.zzh;
                if (zzbmt != null && this.zzi == 0) {
                    zzbmt.zzi(new zzblz(this), zzbma.zza);
                }
            }
            zzbmt zzbmt2 = this.zzh;
            if (zzbmt2 != null) {
                if (zzbmt2.zze() != -1) {
                    int i10 = this.zzi;
                    if (i10 == 0) {
                        zzbmo zza2 = this.zzh.zza();
                        return zza2;
                    } else if (i10 == 1) {
                        this.zzi = 2;
                        zzd((zzaqx) null);
                        zzbmo zza3 = this.zzh.zza();
                        return zza3;
                    } else {
                        zzbmo zza4 = this.zzh.zza();
                        return zza4;
                    }
                }
            }
            this.zzi = 2;
            zzbmt zzd2 = zzd((zzaqx) null);
            this.zzh = zzd2;
            zzbmo zza5 = zzd2.zza();
            return zza5;
        }
    }

    /* access modifiers changed from: protected */
    public final zzbmt zzd(@Nullable zzaqx zzaqx) {
        zzfhg zza2 = zzfhf.zza(this.zzb, 6);
        zza2.zzh();
        zzbmt zzbmt = new zzbmt(this.zzg);
        zzcan.zze.execute(new zzbmd(this, (zzaqx) null, zzbmt));
        zzbmt.zzi(new zzbmj(this, zzbmt, zza2), new zzbmk(this, zzbmt, zza2));
        return zzbmt;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0081, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final /* synthetic */ void zzi(com.google.android.gms.internal.ads.zzbmt r5, com.google.android.gms.internal.ads.zzblp r6, java.util.ArrayList r7, long r8) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.zza
            monitor-enter(r0)
            int r1 = r5.zze()     // Catch:{ all -> 0x0082 }
            r2 = -1
            if (r1 == r2) goto L_0x0080
            int r1 = r5.zze()     // Catch:{ all -> 0x0082 }
            r2 = 1
            if (r1 != r2) goto L_0x0012
            goto L_0x0080
        L_0x0012:
            r5.zzg()     // Catch:{ all -> 0x0082 }
            com.google.android.gms.internal.ads.zzfyo r1 = com.google.android.gms.internal.ads.zzcan.zze     // Catch:{ all -> 0x0082 }
            com.google.android.gms.internal.ads.zzbmb r2 = new com.google.android.gms.internal.ads.zzbmb     // Catch:{ all -> 0x0082 }
            r2.<init>(r6)     // Catch:{ all -> 0x0082 }
            r1.execute(r2)     // Catch:{ all -> 0x0082 }
            com.google.android.gms.internal.ads.zzbbj r6 = com.google.android.gms.internal.ads.zzbbr.zzc     // Catch:{ all -> 0x0082 }
            com.google.android.gms.internal.ads.zzbbp r1 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch:{ all -> 0x0082 }
            java.lang.Object r6 = r1.zzb(r6)     // Catch:{ all -> 0x0082 }
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch:{ all -> 0x0082 }
            int r5 = r5.zze()     // Catch:{ all -> 0x0082 }
            int r1 = r4.zzi     // Catch:{ all -> 0x0082 }
            r2 = 0
            java.lang.Object r7 = r7.get(r2)     // Catch:{ all -> 0x0082 }
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch:{ all -> 0x0082 }
            com.google.android.gms.common.util.Clock r2 = com.google.android.gms.ads.internal.zzt.zzB()     // Catch:{ all -> 0x0082 }
            long r2 = r2.currentTimeMillis()     // Catch:{ all -> 0x0082 }
            long r2 = r2 - r8
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0082 }
            r8.<init>()     // Catch:{ all -> 0x0082 }
            java.lang.String r9 = "Could not receive /jsLoaded in "
            r8.append(r9)     // Catch:{ all -> 0x0082 }
            r8.append(r6)     // Catch:{ all -> 0x0082 }
            java.lang.String r6 = " ms. JS engine session reference status(onEngLoadedTimeout) is "
            r8.append(r6)     // Catch:{ all -> 0x0082 }
            r8.append(r5)     // Catch:{ all -> 0x0082 }
            java.lang.String r5 = ". Update status(onEngLoadedTimeout) is "
            r8.append(r5)     // Catch:{ all -> 0x0082 }
            r8.append(r1)     // Catch:{ all -> 0x0082 }
            java.lang.String r5 = ". LoadNewJavascriptEngine(onEngLoadedTimeout) latency is "
            r8.append(r5)     // Catch:{ all -> 0x0082 }
            r8.append(r7)     // Catch:{ all -> 0x0082 }
            java.lang.String r5 = " ms. Total latency(onEngLoadedTimeout) is "
            r8.append(r5)     // Catch:{ all -> 0x0082 }
            r8.append(r2)     // Catch:{ all -> 0x0082 }
            java.lang.String r5 = " ms. Rejecting."
            r8.append(r5)     // Catch:{ all -> 0x0082 }
            java.lang.String r5 = r8.toString()     // Catch:{ all -> 0x0082 }
            com.google.android.gms.ads.internal.util.zze.zza(r5)     // Catch:{ all -> 0x0082 }
            monitor-exit(r0)     // Catch:{ all -> 0x0082 }
            return
        L_0x0080:
            monitor-exit(r0)     // Catch:{ all -> 0x0082 }
            return
        L_0x0082:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0082 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbmu.zzi(com.google.android.gms.internal.ads.zzbmt, com.google.android.gms.internal.ads.zzblp, java.util.ArrayList, long):void");
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzj(zzaqx zzaqx, zzbmt zzbmt) {
        long currentTimeMillis = zzt.zzB().currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        try {
            zzblx zzblx = new zzblx(this.zzb, this.zzd, (zzaqx) null, (zza) null);
            zzblx.zzk(new zzbme(this, arrayList, currentTimeMillis, zzbmt, zzblx));
            zzblx.zzq("/jsLoaded", new zzbmf(this, currentTimeMillis, zzbmt, zzblx));
            zzca zzca = new zzca();
            zzbmg zzbmg = new zzbmg(this, (zzaqx) null, zzblx, zzca);
            zzca.zzb(zzbmg);
            zzblx.zzq("/requestReload", zzbmg);
            if (this.zzc.endsWith(".js")) {
                zzblx.zzh(this.zzc);
            } else if (this.zzc.startsWith("<html>")) {
                zzblx.zzf(this.zzc);
            } else {
                zzblx.zzg(this.zzc);
            }
            zzs.zza.postDelayed(new zzbmi(this, zzbmt, zzblx, arrayList, currentTimeMillis), (long) ((Integer) zzba.zzc().zzb(zzbbr.zzd)).intValue());
        } catch (Throwable th2) {
            zzcaa.zzh("Error creating webview.", th2);
            zzt.zzo().zzu(th2, "SdkJavascriptFactory.loadJavascriptEngine");
            zzbmt.zzg();
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzk(zzblp zzblp) {
        if (zzblp.zzi()) {
            this.zzi = 1;
        }
    }
}
