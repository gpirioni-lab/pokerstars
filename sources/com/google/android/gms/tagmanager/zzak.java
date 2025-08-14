package com.google.android.gms.tagmanager;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.gtm.zzac;
import com.google.android.gms.internal.gtm.zzrn;
import com.google.android.gms.internal.gtm.zzro;
import com.google.android.gms.internal.gtm.zzrp;
import com.google.android.gms.internal.gtm.zzrv;

@ShowFirstParty
public final class zzak extends BasePendingResult {
    /* access modifiers changed from: private */
    public final Clock zza;
    private final zzah zzb;
    private final Looper zzc;
    /* access modifiers changed from: private */
    public final zzeb zzd;
    private final int zze;
    private final Context zzf;
    private final TagManager zzg;
    private final String zzh;
    /* access modifiers changed from: private */
    public final zzal zzi;
    private zzaj zzj;
    private final zzrp zzk;
    /* access modifiers changed from: private */
    public volatile zzz zzl;
    /* access modifiers changed from: private */
    public volatile boolean zzm;
    /* access modifiers changed from: private */
    public com.google.android.gms.internal.gtm.zzak zzn;
    /* access modifiers changed from: private */
    public long zzo;
    private String zzp;
    private zzai zzq;
    private zzab zzr;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public zzak(android.content.Context r21, com.google.android.gms.tagmanager.TagManager r22, android.os.Looper r23, java.lang.String r24, int r25, com.google.android.gms.tagmanager.zzao r26) {
        /*
            r20 = this;
            r0 = r20
            r7 = r21
            r8 = r24
            com.google.android.gms.tagmanager.zzel r9 = new com.google.android.gms.tagmanager.zzel
            r9.<init>(r7, r8)
            com.google.android.gms.tagmanager.zzei r10 = new com.google.android.gms.tagmanager.zzei
            r5 = 0
            r6 = 0
            r1 = r10
            r2 = r21
            r3 = r24
            r4 = r26
            r1.<init>(r2, r3, r4, r5, r6)
            com.google.android.gms.internal.gtm.zzrp r1 = new com.google.android.gms.internal.gtm.zzrp
            r1.<init>(r7)
            com.google.android.gms.common.util.Clock r2 = com.google.android.gms.common.util.DefaultClock.getInstance()
            com.google.android.gms.tagmanager.zzde r3 = new com.google.android.gms.tagmanager.zzde
            com.google.android.gms.common.util.Clock r19 = com.google.android.gms.common.util.DefaultClock.getInstance()
            r12 = 1
            r13 = 5
            r14 = 900000(0xdbba0, double:4.44659E-318)
            r16 = 5000(0x1388, double:2.4703E-320)
            java.lang.String r18 = "refreshing"
            r11 = r3
            r11.<init>(r12, r13, r14, r16, r18, r19)
            com.google.android.gms.tagmanager.zzal r4 = new com.google.android.gms.tagmanager.zzal
            r4.<init>(r7, r8)
            if (r23 != 0) goto L_0x0041
            android.os.Looper r5 = android.os.Looper.getMainLooper()
            goto L_0x0043
        L_0x0041:
            r5 = r23
        L_0x0043:
            r0.<init>((android.os.Looper) r5)
            r0.zzf = r7
            r5 = r22
            r0.zzg = r5
            if (r23 != 0) goto L_0x0053
            android.os.Looper r5 = android.os.Looper.getMainLooper()
            goto L_0x0055
        L_0x0053:
            r5 = r23
        L_0x0055:
            r0.zzc = r5
            r0.zzh = r8
            r5 = r25
            r0.zze = r5
            r0.zzj = r9
            r0.zzq = r10
            r0.zzk = r1
            com.google.android.gms.tagmanager.zzah r1 = new com.google.android.gms.tagmanager.zzah
            r5 = 0
            r1.<init>(r0, r5)
            r0.zzb = r1
            com.google.android.gms.internal.gtm.zzak r1 = com.google.android.gms.internal.gtm.zzak.zzf()
            r0.zzn = r1
            r0.zza = r2
            r0.zzd = r3
            r0.zzi = r4
            boolean r1 = r20.zzv()
            if (r1 == 0) goto L_0x0088
            com.google.android.gms.tagmanager.zzdz r1 = com.google.android.gms.tagmanager.zzdz.zza()
            java.lang.String r1 = r1.zzb()
            r0.zzo(r1)
        L_0x0088:
            r26.zza()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzak.<init>(android.content.Context, com.google.android.gms.tagmanager.TagManager, android.os.Looper, java.lang.String, int, com.google.android.gms.tagmanager.zzao):void");
    }

    /* access modifiers changed from: private */
    public final synchronized void zzr(long j10) {
        zzai zzai = this.zzq;
        if (zzai == null) {
            Log.w("GoogleTagManager", "Refresh requested, but no network load scheduler.");
        } else {
            zzai.zza(j10, this.zzn.zzh());
        }
    }

    private final void zzs(boolean z10) {
        this.zzj.zzd(new zzad(this, (zzac) null));
        this.zzq.zzc(new zzaf(this, (zzae) null));
        zzrv zza2 = this.zzj.zza(this.zze);
        if (zza2 != null) {
            TagManager tagManager = this.zzg;
            this.zzl = new zzz(tagManager, this.zzc, new Container(this.zzf, tagManager.getDataLayer(), this.zzh, 0, zza2), this.zzb);
        }
        this.zzr = new zzab(this, z10);
        if (zzv()) {
            this.zzq.zza(0, "");
        } else {
            this.zzj.zzb();
        }
    }

    /* access modifiers changed from: private */
    public final synchronized void zzt(com.google.android.gms.internal.gtm.zzak zzak) {
        if (this.zzj != null) {
            zzrn zze2 = zzro.zze();
            zze2.zzc(0);
            zze2.zza(zzac.zzk());
            zze2.zzc(this.zzo);
            zze2.zza(zzac.zzk());
            zze2.zzb(zzak);
            this.zzj.zzc((zzro) zze2.zzD());
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x006e, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzu(com.google.android.gms.internal.gtm.zzak r10, long r11, boolean r13) {
        /*
            r9 = this;
            monitor-enter(r9)
            boolean r13 = r9.isReady()     // Catch:{ all -> 0x006f }
            if (r13 == 0) goto L_0x000e
            com.google.android.gms.tagmanager.zzz r13 = r9.zzl     // Catch:{ all -> 0x006f }
            if (r13 == 0) goto L_0x000c
            goto L_0x000e
        L_0x000c:
            monitor-exit(r9)
            return
        L_0x000e:
            r9.zzn = r10     // Catch:{ all -> 0x006f }
            r9.zzo = r11     // Catch:{ all -> 0x006f }
            com.google.android.gms.tagmanager.zzal r13 = r9.zzi     // Catch:{ all -> 0x006f }
            long r0 = r13.zza()     // Catch:{ all -> 0x006f }
            r2 = 0
            long r4 = r9.zzo     // Catch:{ all -> 0x006f }
            long r4 = r4 + r0
            com.google.android.gms.common.util.Clock r13 = r9.zza     // Catch:{ all -> 0x006f }
            long r6 = r13.currentTimeMillis()     // Catch:{ all -> 0x006f }
            long r4 = r4 - r6
            long r0 = java.lang.Math.min(r0, r4)     // Catch:{ all -> 0x006f }
            long r0 = java.lang.Math.max(r2, r0)     // Catch:{ all -> 0x006f }
            r9.zzr(r0)     // Catch:{ all -> 0x006f }
            com.google.android.gms.tagmanager.Container r13 = new com.google.android.gms.tagmanager.Container     // Catch:{ all -> 0x006f }
            android.content.Context r3 = r9.zzf     // Catch:{ all -> 0x006f }
            com.google.android.gms.tagmanager.TagManager r0 = r9.zzg     // Catch:{ all -> 0x006f }
            com.google.android.gms.tagmanager.DataLayer r4 = r0.getDataLayer()     // Catch:{ all -> 0x006f }
            java.lang.String r5 = r9.zzh     // Catch:{ all -> 0x006f }
            r2 = r13
            r6 = r11
            r8 = r10
            r2.<init>((android.content.Context) r3, (com.google.android.gms.tagmanager.DataLayer) r4, (java.lang.String) r5, (long) r6, (com.google.android.gms.internal.gtm.zzak) r8)     // Catch:{ all -> 0x006f }
            com.google.android.gms.tagmanager.zzz r10 = r9.zzl     // Catch:{ all -> 0x006f }
            if (r10 != 0) goto L_0x0053
            com.google.android.gms.tagmanager.zzz r10 = new com.google.android.gms.tagmanager.zzz     // Catch:{ all -> 0x006f }
            com.google.android.gms.tagmanager.TagManager r11 = r9.zzg     // Catch:{ all -> 0x006f }
            android.os.Looper r12 = r9.zzc     // Catch:{ all -> 0x006f }
            com.google.android.gms.tagmanager.zzah r0 = r9.zzb     // Catch:{ all -> 0x006f }
            r10.<init>(r11, r12, r13, r0)     // Catch:{ all -> 0x006f }
            r9.zzl = r10     // Catch:{ all -> 0x006f }
            goto L_0x0058
        L_0x0053:
            com.google.android.gms.tagmanager.zzz r10 = r9.zzl     // Catch:{ all -> 0x006f }
            r10.zzc(r13)     // Catch:{ all -> 0x006f }
        L_0x0058:
            boolean r10 = r9.isReady()     // Catch:{ all -> 0x006f }
            if (r10 != 0) goto L_0x006d
            com.google.android.gms.tagmanager.zzab r10 = r9.zzr     // Catch:{ all -> 0x006f }
            boolean r10 = r10.zza(r13)     // Catch:{ all -> 0x006f }
            if (r10 == 0) goto L_0x006d
            com.google.android.gms.tagmanager.zzz r10 = r9.zzl     // Catch:{ all -> 0x006f }
            r9.setResult(r10)     // Catch:{ all -> 0x006f }
            monitor-exit(r9)
            return
        L_0x006d:
            monitor-exit(r9)
            return
        L_0x006f:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzak.zzu(com.google.android.gms.internal.gtm.zzak, long, boolean):void");
    }

    /* access modifiers changed from: private */
    public final boolean zzv() {
        zzdz zza2 = zzdz.zza();
        if ((zza2.zze() == 2 || zza2.zze() == 3) && this.zzh.equals(zza2.zzc())) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: protected */
    /* renamed from: zzd */
    public final ContainerHolder createFailedResult(Status status) {
        if (this.zzl != null) {
            return this.zzl;
        }
        if (status == Status.RESULT_TIMEOUT) {
            Log.e("GoogleTagManager", "timer expired: setting result to failure");
        }
        return new zzz(status);
    }

    /* access modifiers changed from: package-private */
    public final synchronized String zzh() {
        return this.zzp;
    }

    public final void zzl() {
        zzrv zza2 = this.zzj.zza(this.zze);
        if (zza2 != null) {
            setResult(new zzz(this.zzg, this.zzc, new Container(this.zzf, this.zzg.getDataLayer(), this.zzh, 0, zza2), new zzaa(this)));
        } else {
            Log.e("GoogleTagManager", "Default was requested, but no default container was found");
            setResult(createFailedResult(new Status(10, "Default was requested, but no default container was found", (PendingIntent) null)));
        }
        this.zzq = null;
        this.zzj = null;
    }

    public final void zzm() {
        zzs(true);
    }

    public final void zzn() {
        zzs(false);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final synchronized void zzo(String str) {
        this.zzp = str;
        zzai zzai = this.zzq;
        if (zzai != null) {
            zzai.zzb(str);
        }
    }
}
