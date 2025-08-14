package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class zzehh implements zzfxl {
    private final zzfge zza;
    private final zzcwk zzb;
    private final zzfig zzc;
    private final zzfik zzd;
    private final Executor zze;
    private final ScheduledExecutorService zzf;
    private final zzcsh zzg;
    private final zzehc zzh;
    private final zzeds zzi;
    private final Context zzj;
    private final zzfhr zzk;

    zzehh(Context context, zzfge zzfge, zzehc zzehc, zzcwk zzcwk, zzfig zzfig, zzfik zzfik, zzcsh zzcsh, Executor executor, ScheduledExecutorService scheduledExecutorService, zzeds zzeds, zzfhr zzfhr) {
        this.zzj = context;
        this.zza = zzfge;
        this.zzh = zzehc;
        this.zzb = zzcwk;
        this.zzc = zzfig;
        this.zzd = zzfik;
        this.zzg = zzcsh;
        this.zze = executor;
        this.zzf = scheduledExecutorService;
        this.zzi = zzeds;
        this.zzk = zzfhr;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x003b, code lost:
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzb(com.google.android.gms.internal.ads.zzbbr.zzfo)).booleanValue() == false) goto L_0x005a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x013a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final /* synthetic */ com.google.common.util.concurrent.ListenableFuture zza(java.lang.Object r9) throws java.lang.Exception {
        /*
            r8 = this;
            com.google.android.gms.internal.ads.zzfbr r9 = (com.google.android.gms.internal.ads.zzfbr) r9
            com.google.android.gms.internal.ads.zzbbj r0 = com.google.android.gms.internal.ads.zzbbr.zzfp
            com.google.android.gms.internal.ads.zzbbp r1 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r0 = r1.zzb(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r1 = "No fill."
            r2 = 1
            if (r2 == r0) goto L_0x001a
            java.lang.String r0 = "No ad config."
            goto L_0x001b
        L_0x001a:
            r0 = r1
        L_0x001b:
            com.google.android.gms.internal.ads.zzfbq r3 = r9.zzb
            com.google.android.gms.internal.ads.zzfbi r3 = r3.zzb
            int r3 = r3.zze
            r4 = 200(0xc8, float:2.8E-43)
            r5 = 300(0x12c, float:4.2E-43)
            if (r3 == 0) goto L_0x0059
            if (r3 < r4) goto L_0x003e
            if (r3 >= r5) goto L_0x003e
            com.google.android.gms.internal.ads.zzbbj r3 = com.google.android.gms.internal.ads.zzbbr.zzfo
            com.google.android.gms.internal.ads.zzbbp r6 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r3 = r6.zzb(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L_0x0059
            goto L_0x005a
        L_0x003e:
            if (r3 < r5) goto L_0x0047
            r0 = 400(0x190, float:5.6E-43)
            if (r3 >= r0) goto L_0x0047
            java.lang.String r1 = "No location header to follow redirect or too many redirects."
            goto L_0x005a
        L_0x0047:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Received error HTTP response code: "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r1 = r0.toString()
            goto L_0x005a
        L_0x0059:
            r1 = r0
        L_0x005a:
            com.google.android.gms.internal.ads.zzfbq r0 = r9.zzb
            com.google.android.gms.internal.ads.zzfbi r0 = r0.zzb
            com.google.android.gms.internal.ads.zzfbg r3 = r0.zzi
            if (r3 == 0) goto L_0x0066
            java.lang.String r1 = r3.zza()
        L_0x0066:
            com.google.android.gms.internal.ads.zzeds r3 = r8.zzi
            r3.zzh(r0)
            com.google.android.gms.internal.ads.zzbbj r0 = com.google.android.gms.internal.ads.zzbbr.zzhW
            com.google.android.gms.internal.ads.zzbbp r3 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r0 = r3.zzb(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3 = 3
            if (r0 == 0) goto L_0x0095
            com.google.android.gms.internal.ads.zzfbq r0 = r9.zzb
            com.google.android.gms.internal.ads.zzfbi r0 = r0.zzb
            int r0 = r0.zze
            if (r0 == 0) goto L_0x0095
            if (r0 < r4) goto L_0x008a
            if (r0 < r5) goto L_0x0095
        L_0x008a:
            com.google.android.gms.internal.ads.zzehf r9 = new com.google.android.gms.internal.ads.zzehf
            r9.<init>(r3, r1)
            com.google.common.util.concurrent.ListenableFuture r9 = com.google.android.gms.internal.ads.zzfye.zzg(r9)
            goto L_0x019a
        L_0x0095:
            com.google.android.gms.internal.ads.zzfge r0 = r8.zza
            com.google.android.gms.internal.ads.zzffy r4 = com.google.android.gms.internal.ads.zzffy.RENDER_CONFIG_INIT
            com.google.android.gms.internal.ads.zzehf r5 = new com.google.android.gms.internal.ads.zzehf
            r5.<init>(r3, r1)
            com.google.common.util.concurrent.ListenableFuture r1 = com.google.android.gms.internal.ads.zzfye.zzg(r5)
            com.google.android.gms.internal.ads.zzffv r0 = com.google.android.gms.internal.ads.zzffo.zzc(r1, r4, r0)
            com.google.android.gms.internal.ads.zzffj r0 = r0.zza()
            com.google.android.gms.internal.ads.zzfbq r1 = r9.zzb
            com.google.android.gms.internal.ads.zzfbi r1 = r1.zzb
            java.lang.String r1 = r1.zzo
            com.google.android.gms.internal.ads.zzbbj r3 = com.google.android.gms.internal.ads.zzbbr.zzdo
            com.google.android.gms.internal.ads.zzbbp r4 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r3 = r4.zzb(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L_0x00d2
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 != 0) goto L_0x00d2
            com.google.android.gms.internal.ads.zzeds r2 = r8.zzi
            com.google.android.gms.internal.ads.zzfbq r3 = r9.zzb
            java.util.List r3 = r3.zza
            r2.zzg(r1, r3)
            goto L_0x011b
        L_0x00d2:
            com.google.android.gms.internal.ads.zzfbq r1 = r9.zzb
            java.util.List r1 = r1.zza
            java.util.Iterator r1 = r1.iterator()
        L_0x00da:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x011b
            java.lang.Object r3 = r1.next()
            com.google.android.gms.internal.ads.zzfbe r3 = (com.google.android.gms.internal.ads.zzfbe) r3
            com.google.android.gms.internal.ads.zzeds r4 = r8.zzi
            r4.zzd(r3)
            java.util.List r4 = r3.zza
            java.util.Iterator r4 = r4.iterator()
        L_0x00f1:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x010e
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            com.google.android.gms.internal.ads.zzcsh r6 = r8.zzg
            int r7 = r3.zzb
            com.google.android.gms.internal.ads.zzedn r5 = r6.zza(r7, r5)
            if (r5 == 0) goto L_0x00f1
            boolean r5 = r5.zzb(r9, r3)
            if (r5 == 0) goto L_0x00f1
            goto L_0x00da
        L_0x010e:
            com.google.android.gms.internal.ads.zzeds r4 = r8.zzi
            r5 = 0
            r7 = 0
            com.google.android.gms.ads.internal.client.zze r7 = com.google.android.gms.internal.ads.zzfdb.zzd(r2, r7, r7)
            r4.zze(r3, r5, r7)
            goto L_0x00da
        L_0x011b:
            com.google.android.gms.internal.ads.zzcwk r1 = r8.zzb
            com.google.android.gms.internal.ads.zzcof r2 = new com.google.android.gms.internal.ads.zzcof
            com.google.android.gms.internal.ads.zzfik r3 = r8.zzd
            com.google.android.gms.internal.ads.zzfig r4 = r8.zzc
            r2.<init>(r9, r3, r4)
            java.util.concurrent.Executor r3 = r8.zze
            r1.zzo(r2, r3)
            com.google.android.gms.internal.ads.zzfbq r1 = r9.zzb
            java.util.List r1 = r1.zza
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
        L_0x0134:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0199
            java.lang.Object r3 = r1.next()
            com.google.android.gms.internal.ads.zzfbe r3 = (com.google.android.gms.internal.ads.zzfbe) r3
            java.util.List r4 = r3.zza
            java.util.Iterator r4 = r4.iterator()
        L_0x0146:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0196
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            com.google.android.gms.internal.ads.zzcsh r6 = r8.zzg
            int r7 = r3.zzb
            com.google.android.gms.internal.ads.zzedn r6 = r6.zza(r7, r5)
            if (r6 == 0) goto L_0x0146
            boolean r7 = r6.zzb(r9, r3)
            if (r7 == 0) goto L_0x0146
            com.google.android.gms.internal.ads.zzfge r4 = r8.zza
            com.google.android.gms.internal.ads.zzffy r7 = com.google.android.gms.internal.ads.zzffy.RENDER_CONFIG_WATERFALL
            com.google.android.gms.internal.ads.zzffv r0 = r4.zzb(r7, r0)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r7 = "render-config-"
            r4.append(r7)
            r4.append(r2)
            java.lang.String r7 = "-"
            r4.append(r7)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.google.android.gms.internal.ads.zzffv r0 = r0.zzh(r4)
            com.google.android.gms.internal.ads.zzehg r4 = new com.google.android.gms.internal.ads.zzehg
            r4.<init>(r8, r3, r9, r6)
            java.lang.Class<java.lang.Throwable> r3 = java.lang.Throwable.class
            com.google.android.gms.internal.ads.zzffv r0 = r0.zzc(r3, r4)
            com.google.android.gms.internal.ads.zzffj r0 = r0.zza()
        L_0x0196:
            int r2 = r2 + 1
            goto L_0x0134
        L_0x0199:
            r9 = r0
        L_0x019a:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzehh.zza(java.lang.Object):com.google.common.util.concurrent.ListenableFuture");
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzb(zzfbe zzfbe, zzfbr zzfbr, zzedn zzedn, Throwable th2) throws Exception {
        zzfhg zza2 = zzfhf.zza(this.zzj, 12);
        zza2.zzd(zzfbe.zzF);
        zza2.zzh();
        zzehc zzehc = this.zzh;
        ListenableFuture zzo = zzfye.zzo(zzedn.zza(zzfbr, zzfbe), (long) zzfbe.zzS, TimeUnit.MILLISECONDS, this.zzf);
        zzehc.zze(zzfbr, zzfbe, zzo, this.zzc);
        zzfhq.zza(zzo, this.zzk, zza2);
        return zzo;
    }
}
