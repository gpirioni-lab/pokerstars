package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzbh;
import com.google.android.gms.ads.internal.client.zzbk;
import com.google.android.gms.ads.internal.client.zzcb;
import com.google.android.gms.ads.internal.client.zzci;
import com.google.android.gms.ads.internal.client.zzdg;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzs;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class zzekx implements AppEventListener, zzczd, zzcxw, zzcwl, zzcxc, zza, zzcwi, zzcyt, zzcwy, zzddw {
    @VisibleForTesting
    final BlockingQueue zza = new ArrayBlockingQueue(((Integer) zzba.zzc().zzb(zzbbr.zziw)).intValue());
    private final AtomicReference zzb = new AtomicReference();
    private final AtomicReference zzc = new AtomicReference();
    private final AtomicReference zzd = new AtomicReference();
    private final AtomicReference zze = new AtomicReference();
    private final AtomicReference zzf = new AtomicReference();
    private final AtomicBoolean zzg = new AtomicBoolean(true);
    private final AtomicBoolean zzh = new AtomicBoolean(false);
    private final AtomicBoolean zzi = new AtomicBoolean(false);
    @Nullable
    private final zzfgo zzj;

    public zzekx(@Nullable zzfgo zzfgo) {
        this.zzj = zzfgo;
    }

    private final void zzo() {
        if (this.zzh.get() && this.zzi.get()) {
            for (Pair zzeko : this.zza) {
                zzeyj.zza(this.zzc, new zzeko(zzeko));
            }
            this.zza.clear();
            this.zzg.set(false);
        }
    }

    public final void onAdClicked() {
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzjL)).booleanValue()) {
            zzeyj.zza(this.zzb, zzekp.zza);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0035, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void onAppEvent(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.zzg     // Catch:{ all -> 0x0042 }
            boolean r0 = r0.get()     // Catch:{ all -> 0x0042 }
            if (r0 == 0) goto L_0x0036
            java.util.concurrent.BlockingQueue r0 = r3.zza     // Catch:{ all -> 0x0042 }
            android.util.Pair r1 = new android.util.Pair     // Catch:{ all -> 0x0042 }
            r1.<init>(r4, r5)     // Catch:{ all -> 0x0042 }
            boolean r0 = r0.offer(r1)     // Catch:{ all -> 0x0042 }
            if (r0 != 0) goto L_0x0034
            java.lang.String r0 = "The queue for app events is full, dropping the new event."
            com.google.android.gms.internal.ads.zzcaa.zze(r0)     // Catch:{ all -> 0x0042 }
            com.google.android.gms.internal.ads.zzfgo r0 = r3.zzj     // Catch:{ all -> 0x0042 }
            if (r0 == 0) goto L_0x0034
            java.lang.String r1 = "dae_action"
            com.google.android.gms.internal.ads.zzfgn r1 = com.google.android.gms.internal.ads.zzfgn.zzb(r1)     // Catch:{ all -> 0x0042 }
            java.lang.String r2 = "dae_name"
            r1.zza(r2, r4)     // Catch:{ all -> 0x0042 }
            java.lang.String r4 = "dae_data"
            r1.zza(r4, r5)     // Catch:{ all -> 0x0042 }
            r0.zzb(r1)     // Catch:{ all -> 0x0042 }
            monitor-exit(r3)
            return
        L_0x0034:
            monitor-exit(r3)
            return
        L_0x0036:
            java.util.concurrent.atomic.AtomicReference r0 = r3.zzc     // Catch:{ all -> 0x0042 }
            com.google.android.gms.internal.ads.zzekk r1 = new com.google.android.gms.internal.ads.zzekk     // Catch:{ all -> 0x0042 }
            r1.<init>(r4, r5)     // Catch:{ all -> 0x0042 }
            com.google.android.gms.internal.ads.zzeyj.zza(r0, r1)     // Catch:{ all -> 0x0042 }
            monitor-exit(r3)
            return
        L_0x0042:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzekx.onAppEvent(java.lang.String, java.lang.String):void");
    }

    public final void zza() {
        zzeyj.zza(this.zzb, zzekw.zza);
        zzeyj.zza(this.zzf, zzekf.zza);
    }

    public final void zzb() {
        zzeyj.zza(this.zzb, zzekn.zza);
    }

    public final void zzbF(zze zze2) {
        zzeyj.zza(this.zzb, new zzekr(zze2));
        zzeyj.zza(this.zzb, new zzeks(zze2));
        zzeyj.zza(this.zze, new zzekt(zze2));
        this.zzg.set(false);
        this.zza.clear();
    }

    public final void zzbK() {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzjL)).booleanValue()) {
            zzeyj.zza(this.zzb, zzekp.zza);
        }
        zzeyj.zza(this.zzf, zzekq.zza);
    }

    public final void zzbr(zzbun zzbun) {
    }

    public final void zzbs(zzfbr zzfbr) {
        this.zzg.set(true);
        this.zzi.set(false);
    }

    public final void zzbw(zzbvd zzbvd, String str, String str2) {
    }

    public final void zzc() {
        zzeyj.zza(this.zzb, zzekh.zza);
        zzeyj.zza(this.zzf, zzeki.zza);
        zzeyj.zza(this.zzf, zzekj.zza);
    }

    public final void zze() {
    }

    public final void zzf() {
    }

    public final synchronized zzbh zzg() {
        return (zzbh) this.zzb.get();
    }

    public final void zzh(@NonNull zzs zzs) {
        zzeyj.zza(this.zzd, new zzekm(zzs));
    }

    public final synchronized zzcb zzi() {
        return (zzcb) this.zzc.get();
    }

    public final void zzj(zzbh zzbh) {
        this.zzb.set(zzbh);
    }

    public final void zzk(zzbk zzbk) {
        this.zze.set(zzbk);
    }

    public final void zzl(zzdg zzdg) {
        this.zzd.set(zzdg);
    }

    public final void zzm(zzcb zzcb) {
        this.zzc.set(zzcb);
        this.zzh.set(true);
        zzo();
    }

    public final void zzn(zzci zzci) {
        this.zzf.set(zzci);
    }

    public final void zzp(zze zze2) {
        zzeyj.zza(this.zzf, new zzekl(zze2));
    }

    public final void zzq() {
        zzeyj.zza(this.zzb, zzeke.zza);
    }

    public final synchronized void zzr() {
        zzeyj.zza(this.zzb, zzeku.zza);
        zzeyj.zza(this.zze, zzekv.zza);
        this.zzi.set(true);
        zzo();
    }

    public final void zzs() {
        zzeyj.zza(this.zzb, zzekg.zza);
    }
}
