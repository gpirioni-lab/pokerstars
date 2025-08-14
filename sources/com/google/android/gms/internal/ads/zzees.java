package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.ads.internal.util.zzbu;
import com.google.android.gms.ads.zzb;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public final class zzees implements zzedt {
    private final Context zza;
    private final zzcqz zzb;
    private final Executor zzc;

    public zzees(Context context, zzcqz zzcqz, Executor executor) {
        this.zza = context;
        this.zzb = zzcqz;
        this.zzc = executor;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v15, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: android.view.View} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final /* bridge */ /* synthetic */ java.lang.Object zza(com.google.android.gms.internal.ads.zzfbr r7, com.google.android.gms.internal.ads.zzfbe r8, com.google.android.gms.internal.ads.zzedq r9) throws com.google.android.gms.internal.ads.zzfcf, com.google.android.gms.internal.ads.zzehf {
        /*
            r6 = this;
            com.google.android.gms.internal.ads.zzbbj r0 = com.google.android.gms.internal.ads.zzbbr.zzhx
            com.google.android.gms.internal.ads.zzbbp r1 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r0 = r1.zzb(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 == 0) goto L_0x0077
            boolean r0 = r8.zzah
            if (r0 == 0) goto L_0x0077
            java.lang.Object r0 = r9.zzb
            com.google.android.gms.internal.ads.zzfcw r0 = (com.google.android.gms.internal.ads.zzfcw) r0
            com.google.android.gms.internal.ads.zzboo r0 = r0.zzc()
            if (r0 == 0) goto L_0x0067
            com.google.android.gms.dynamic.IObjectWrapper r2 = r0.zze()     // Catch:{ RemoteException -> 0x0060 }
            java.lang.Object r2 = com.google.android.gms.dynamic.ObjectWrapper.unwrap(r2)     // Catch:{ RemoteException -> 0x0060 }
            android.view.View r2 = (android.view.View) r2     // Catch:{ RemoteException -> 0x0060 }
            boolean r0 = r0.zzf()     // Catch:{ RemoteException -> 0x0060 }
            if (r2 == 0) goto L_0x0053
            if (r0 == 0) goto L_0x007f
            com.google.common.util.concurrent.ListenableFuture r0 = com.google.android.gms.internal.ads.zzfye.zzh(r1)
            com.google.android.gms.internal.ads.zzeer r3 = new com.google.android.gms.internal.ads.zzeer
            r3.<init>(r6, r2, r8)
            com.google.android.gms.internal.ads.zzfyo r2 = com.google.android.gms.internal.ads.zzcan.zze
            com.google.common.util.concurrent.ListenableFuture r0 = com.google.android.gms.internal.ads.zzfye.zzn(r0, r3, r2)
            java.lang.Object r0 = r0.get()     // Catch:{ InterruptedException -> 0x004c, ExecutionException -> 0x004a }
            r2 = r0
            android.view.View r2 = (android.view.View) r2     // Catch:{ InterruptedException -> 0x004c, ExecutionException -> 0x004a }
            goto L_0x007f
        L_0x004a:
            r7 = move-exception
            goto L_0x004d
        L_0x004c:
            r7 = move-exception
        L_0x004d:
            com.google.android.gms.internal.ads.zzfcf r8 = new com.google.android.gms.internal.ads.zzfcf
            r8.<init>(r7)
            throw r8
        L_0x0053:
            com.google.android.gms.internal.ads.zzfcf r7 = new com.google.android.gms.internal.ads.zzfcf
            java.lang.Exception r8 = new java.lang.Exception
            java.lang.String r9 = "BannerAdapterWrapper interscrollerView should not be null"
            r8.<init>(r9)
            r7.<init>(r8)
            throw r7
        L_0x0060:
            r7 = move-exception
            com.google.android.gms.internal.ads.zzfcf r8 = new com.google.android.gms.internal.ads.zzfcf
            r8.<init>(r7)
            throw r8
        L_0x0067:
            java.lang.String r7 = "getInterscrollerAd should not be null after loadInterscrollerAd loaded ad."
            com.google.android.gms.internal.ads.zzcaa.zzg(r7)
            com.google.android.gms.internal.ads.zzfcf r8 = new com.google.android.gms.internal.ads.zzfcf
            java.lang.Exception r9 = new java.lang.Exception
            r9.<init>(r7)
            r8.<init>(r9)
            throw r8
        L_0x0077:
            java.lang.Object r0 = r9.zzb
            com.google.android.gms.internal.ads.zzfcw r0 = (com.google.android.gms.internal.ads.zzfcw) r0
            android.view.View r2 = r0.zza()
        L_0x007f:
            com.google.android.gms.internal.ads.zzcqz r0 = r6.zzb
            com.google.android.gms.internal.ads.zzcst r3 = new com.google.android.gms.internal.ads.zzcst
            java.lang.String r4 = r9.zza
            r3.<init>(r7, r8, r4)
            com.google.android.gms.internal.ads.zzcqj r7 = new com.google.android.gms.internal.ads.zzcqj
            java.lang.Object r4 = r9.zzb
            com.google.android.gms.internal.ads.zzfcw r4 = (com.google.android.gms.internal.ads.zzfcw) r4
            com.google.android.gms.internal.ads.zzeeq r5 = new com.google.android.gms.internal.ads.zzeeq
            r5.<init>(r4)
            java.util.List r8 = r8.zzv
            r4 = 0
            java.lang.Object r8 = r8.get(r4)
            com.google.android.gms.internal.ads.zzfbf r8 = (com.google.android.gms.internal.ads.zzfbf) r8
            r7.<init>(r2, r1, r5, r8)
            com.google.android.gms.internal.ads.zzcqd r7 = r0.zza(r3, r7)
            com.google.android.gms.internal.ads.zzddq r8 = r7.zzg()
            r8.zza(r2)
            com.google.android.gms.internal.ads.zzcxh r8 = r7.zzd()
            com.google.android.gms.internal.ads.zzcns r0 = new com.google.android.gms.internal.ads.zzcns
            java.lang.Object r1 = r9.zzb
            com.google.android.gms.internal.ads.zzfcw r1 = (com.google.android.gms.internal.ads.zzfcw) r1
            r0.<init>(r1)
            java.util.concurrent.Executor r1 = r6.zzc
            r8.zzo(r0, r1)
            com.google.android.gms.internal.ads.zzcxs r8 = r9.zzc
            com.google.android.gms.internal.ads.zzefj r8 = (com.google.android.gms.internal.ads.zzefj) r8
            com.google.android.gms.internal.ads.zzeiu r9 = r7.zzj()
            r8.zzc(r9)
            com.google.android.gms.internal.ads.zzcqc r7 = r7.zza()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzees.zza(com.google.android.gms.internal.ads.zzfbr, com.google.android.gms.internal.ads.zzfbe, com.google.android.gms.internal.ads.zzedq):java.lang.Object");
    }

    public final void zzb(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf {
        zzq zza2;
        zzq zzq = zzfbr.zza.zza.zze;
        if (zzq.zzn) {
            zza2 = new zzq(this.zza, zzb.zzd(zzq.zze, zzq.zzb));
        } else {
            if (!((Boolean) zzba.zzc().zzb(zzbbr.zzhx)).booleanValue() || !zzfbe.zzah) {
                zza2 = zzfce.zza(this.zza, zzfbe.zzv);
            } else {
                zza2 = new zzq(this.zza, zzb.zze(zzq.zze, zzq.zzb));
            }
        }
        zzq zzq2 = zza2;
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzhx)).booleanValue() || !zzfbe.zzah) {
            ((zzfcw) zzedq.zzb).zzm(this.zza, zzq2, zzfbr.zza.zza.zzd, zzfbe.zzw.toString(), zzbu.zzl(zzfbe.zzt), (zzbol) zzedq.zzc);
        } else {
            ((zzfcw) zzedq.zzb).zzn(this.zza, zzq2, zzfbr.zza.zza.zzd, zzfbe.zzw.toString(), zzbu.zzl(zzfbe.zzt), (zzbol) zzedq.zzc);
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzc(View view, zzfbe zzfbe, Object obj) throws Exception {
        return zzfye.zzh(zzcrq.zza(this.zza, view, zzfbe));
    }
}
