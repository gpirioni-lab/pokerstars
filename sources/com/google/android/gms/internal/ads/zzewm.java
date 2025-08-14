package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzw;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public abstract class zzewm implements zzeln {
    protected final zzchd zza;
    private final Context zzb;
    /* access modifiers changed from: private */
    public final Executor zzc;
    /* access modifiers changed from: private */
    public final zzexc zzd;
    /* access modifiers changed from: private */
    public final zzeyv zze;
    private final zzcag zzf;
    private final ViewGroup zzg;
    /* access modifiers changed from: private */
    public final zzfhu zzh;
    private final zzfby zzi;
    /* access modifiers changed from: private */
    public ListenableFuture zzj;

    protected zzewm(Context context, Executor executor, zzchd zzchd, zzeyv zzeyv, zzexc zzexc, zzfby zzfby, zzcag zzcag) {
        this.zzb = context;
        this.zzc = executor;
        this.zza = zzchd;
        this.zze = zzeyv;
        this.zzd = zzexc;
        this.zzi = zzfby;
        this.zzf = zzcag;
        this.zzg = new FrameLayout(context);
        this.zzh = zzchd.zzz();
    }

    /* access modifiers changed from: private */
    public final synchronized zzcvo zzm(zzeyt zzeyt) {
        zzewl zzewl = (zzewl) zzeyt;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzhP)).booleanValue()) {
            zzcpz zzcpz = new zzcpz(this.zzg);
            zzcvq zzcvq = new zzcvq();
            zzcvq.zze(this.zzb);
            zzcvq.zzi(zzewl.zza);
            zzcvs zzj2 = zzcvq.zzj();
            zzdbt zzdbt = new zzdbt();
            zzdbt.zzc(this.zzd, this.zzc);
            zzdbt.zzl(this.zzd, this.zzc);
            return zze(zzcpz, zzj2, zzdbt.zzn());
        }
        zzexc zzi2 = zzexc.zzi(this.zzd);
        zzdbt zzdbt2 = new zzdbt();
        zzdbt2.zzb(zzi2, this.zzc);
        zzdbt2.zzg(zzi2, this.zzc);
        zzdbt2.zzh(zzi2, this.zzc);
        zzdbt2.zzi(zzi2, this.zzc);
        zzdbt2.zzc(zzi2, this.zzc);
        zzdbt2.zzl(zzi2, this.zzc);
        zzdbt2.zzm(zzi2);
        zzcpz zzcpz2 = new zzcpz(this.zzg);
        zzcvq zzcvq2 = new zzcvq();
        zzcvq2.zze(this.zzb);
        zzcvq2.zzi(zzewl.zza);
        return zze(zzcpz2, zzcvq2.zzj(), zzdbt2.zzn());
    }

    public final boolean zza() {
        ListenableFuture listenableFuture = this.zzj;
        return listenableFuture != null && !listenableFuture.isDone();
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0056 A[SYNTHETIC, Splitter:B:16:0x0056] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean zzb(com.google.android.gms.ads.internal.client.zzl r8, java.lang.String r9, com.google.android.gms.internal.ads.zzell r10, com.google.android.gms.internal.ads.zzelm r11) throws android.os.RemoteException {
        /*
            r7 = this;
            monitor-enter(r7)
            com.google.android.gms.internal.ads.zzbcw r10 = com.google.android.gms.internal.ads.zzbdi.zzd     // Catch:{ all -> 0x00f4 }
            java.lang.Object r10 = r10.zze()     // Catch:{ all -> 0x00f4 }
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch:{ all -> 0x00f4 }
            boolean r10 = r10.booleanValue()     // Catch:{ all -> 0x00f4 }
            r0 = 1
            r1 = 0
            if (r10 == 0) goto L_0x0025
            com.google.android.gms.internal.ads.zzbbj r10 = com.google.android.gms.internal.ads.zzbbr.zzkc     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.internal.ads.zzbbp r2 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch:{ all -> 0x00f4 }
            java.lang.Object r10 = r2.zzb(r10)     // Catch:{ all -> 0x00f4 }
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch:{ all -> 0x00f4 }
            boolean r10 = r10.booleanValue()     // Catch:{ all -> 0x00f4 }
            if (r10 == 0) goto L_0x0025
            r10 = 1
            goto L_0x0026
        L_0x0025:
            r10 = 0
        L_0x0026:
            com.google.android.gms.internal.ads.zzcag r2 = r7.zzf     // Catch:{ all -> 0x00f4 }
            int r2 = r2.zzc     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.internal.ads.zzbbj r3 = com.google.android.gms.internal.ads.zzbbr.zzkd     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.internal.ads.zzbbp r4 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch:{ all -> 0x00f4 }
            java.lang.Object r3 = r4.zzb(r3)     // Catch:{ all -> 0x00f4 }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ all -> 0x00f4 }
            int r3 = r3.intValue()     // Catch:{ all -> 0x00f4 }
            if (r2 < r3) goto L_0x003e
            if (r10 != 0) goto L_0x0043
        L_0x003e:
            java.lang.String r10 = "loadAd must be called on the main UI thread."
            com.google.android.gms.common.internal.Preconditions.checkMainThread(r10)     // Catch:{ all -> 0x00f4 }
        L_0x0043:
            if (r9 != 0) goto L_0x0056
            java.lang.String r8 = "Ad unit ID should not be null for app open ad."
            com.google.android.gms.internal.ads.zzcaa.zzg(r8)     // Catch:{ all -> 0x00f4 }
            java.util.concurrent.Executor r8 = r7.zzc     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.internal.ads.zzewg r9 = new com.google.android.gms.internal.ads.zzewg     // Catch:{ all -> 0x00f4 }
            r9.<init>(r7)     // Catch:{ all -> 0x00f4 }
            r8.execute(r9)     // Catch:{ all -> 0x00f4 }
            monitor-exit(r7)
            return r1
        L_0x0056:
            com.google.common.util.concurrent.ListenableFuture r10 = r7.zzj     // Catch:{ all -> 0x00f4 }
            if (r10 == 0) goto L_0x005c
            monitor-exit(r7)
            return r1
        L_0x005c:
            com.google.android.gms.internal.ads.zzbcw r10 = com.google.android.gms.internal.ads.zzbdd.zzc     // Catch:{ all -> 0x00f4 }
            java.lang.Object r10 = r10.zze()     // Catch:{ all -> 0x00f4 }
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch:{ all -> 0x00f4 }
            boolean r10 = r10.booleanValue()     // Catch:{ all -> 0x00f4 }
            r1 = 7
            r2 = 0
            if (r10 == 0) goto L_0x0088
            com.google.android.gms.internal.ads.zzeyv r10 = r7.zze     // Catch:{ all -> 0x00f4 }
            java.lang.Object r3 = r10.zzd()     // Catch:{ all -> 0x00f4 }
            if (r3 == 0) goto L_0x0088
            java.lang.Object r10 = r10.zzd()     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.internal.ads.zzcpm r10 = (com.google.android.gms.internal.ads.zzcpm) r10     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.internal.ads.zzfhr r10 = r10.zzh()     // Catch:{ all -> 0x00f4 }
            r10.zzh(r1)     // Catch:{ all -> 0x00f4 }
            java.lang.String r3 = r8.zzp     // Catch:{ all -> 0x00f4 }
            r10.zzb(r3)     // Catch:{ all -> 0x00f4 }
            r4 = r10
            goto L_0x0089
        L_0x0088:
            r4 = r2
        L_0x0089:
            android.content.Context r10 = r7.zzb     // Catch:{ all -> 0x00f4 }
            boolean r3 = r8.zzf     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.internal.ads.zzfcv.zza(r10, r3)     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.internal.ads.zzbbj r10 = com.google.android.gms.internal.ads.zzbbr.zziz     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.internal.ads.zzbbp r3 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch:{ all -> 0x00f4 }
            java.lang.Object r10 = r3.zzb(r10)     // Catch:{ all -> 0x00f4 }
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch:{ all -> 0x00f4 }
            boolean r10 = r10.booleanValue()     // Catch:{ all -> 0x00f4 }
            if (r10 == 0) goto L_0x00af
            boolean r10 = r8.zzf     // Catch:{ all -> 0x00f4 }
            if (r10 == 0) goto L_0x00af
            com.google.android.gms.internal.ads.zzchd r10 = r7.zza     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.internal.ads.zzdue r10 = r10.zzk()     // Catch:{ all -> 0x00f4 }
            r10.zzn(r0)     // Catch:{ all -> 0x00f4 }
        L_0x00af:
            com.google.android.gms.internal.ads.zzfby r10 = r7.zzi     // Catch:{ all -> 0x00f4 }
            r10.zzs(r9)     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.ads.internal.client.zzq r9 = com.google.android.gms.ads.internal.client.zzq.zzb()     // Catch:{ all -> 0x00f4 }
            r10.zzr(r9)     // Catch:{ all -> 0x00f4 }
            r10.zzE(r8)     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.internal.ads.zzfca r9 = r10.zzG()     // Catch:{ all -> 0x00f4 }
            android.content.Context r10 = r7.zzb     // Catch:{ all -> 0x00f4 }
            int r3 = com.google.android.gms.internal.ads.zzfhq.zzf(r9)     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.internal.ads.zzfhg r5 = com.google.android.gms.internal.ads.zzfhf.zzb(r10, r3, r1, r8)     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.internal.ads.zzewl r6 = new com.google.android.gms.internal.ads.zzewl     // Catch:{ all -> 0x00f4 }
            r6.<init>(r2)     // Catch:{ all -> 0x00f4 }
            r6.zza = r9     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.internal.ads.zzeyv r8 = r7.zze     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.internal.ads.zzeyw r9 = new com.google.android.gms.internal.ads.zzeyw     // Catch:{ all -> 0x00f4 }
            r9.<init>(r6, r2)     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.internal.ads.zzewh r10 = new com.google.android.gms.internal.ads.zzewh     // Catch:{ all -> 0x00f4 }
            r10.<init>(r7)     // Catch:{ all -> 0x00f4 }
            com.google.common.util.concurrent.ListenableFuture r8 = r8.zzc(r9, r10, r2)     // Catch:{ all -> 0x00f4 }
            r7.zzj = r8     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.internal.ads.zzewj r9 = new com.google.android.gms.internal.ads.zzewj     // Catch:{ all -> 0x00f4 }
            r1 = r9
            r2 = r7
            r3 = r11
            r1.<init>(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x00f4 }
            java.util.concurrent.Executor r10 = r7.zzc     // Catch:{ all -> 0x00f4 }
            com.google.android.gms.internal.ads.zzfye.zzr(r8, r9, r10)     // Catch:{ all -> 0x00f4 }
            monitor-exit(r7)
            return r0
        L_0x00f4:
            r8 = move-exception
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzewm.zzb(com.google.android.gms.ads.internal.client.zzl, java.lang.String, com.google.android.gms.internal.ads.zzell, com.google.android.gms.internal.ads.zzelm):boolean");
    }

    /* access modifiers changed from: protected */
    public abstract zzcvo zze(zzcpz zzcpz, zzcvs zzcvs, zzdbv zzdbv);

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzk() {
        this.zzd.zzbF(zzfdb.zzd(6, (String) null, (zze) null));
    }

    public final void zzl(zzw zzw) {
        this.zzi.zzt(zzw);
    }
}
