package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.zzt;
import java.util.Iterator;

public final class zzfhi implements zzfhg {
    private final Context zza;
    /* access modifiers changed from: private */
    public long zzb = 0;
    /* access modifiers changed from: private */
    public long zzc = -1;
    /* access modifiers changed from: private */
    public boolean zzd = false;
    /* access modifiers changed from: private */
    public int zze = 0;
    /* access modifiers changed from: private */
    public String zzf = "";
    /* access modifiers changed from: private */
    public String zzg = "";
    /* access modifiers changed from: private */
    public String zzh = "";
    /* access modifiers changed from: private */
    public String zzi = "";
    /* access modifiers changed from: private */
    public String zzj = "";
    /* access modifiers changed from: private */
    public String zzk = "";
    /* access modifiers changed from: private */
    public String zzl = "";
    private boolean zzm = false;
    private boolean zzn = false;
    /* access modifiers changed from: private */
    public final int zzo;
    /* access modifiers changed from: private */
    public int zzp = 2;
    /* access modifiers changed from: private */
    public int zzq = 2;

    zzfhi(Context context, int i10) {
        this.zza = context;
        this.zzo = i10;
    }

    public final synchronized zzfhi zzH(int i10) {
        this.zzp = i10;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzfhg zza(zze zze2) {
        zzq(zze2);
        return this;
    }

    public final /* bridge */ /* synthetic */ zzfhg zzb(zzfbq zzfbq) {
        zzr(zzfbq);
        return this;
    }

    public final /* bridge */ /* synthetic */ zzfhg zzc(String str) {
        zzs(str);
        return this;
    }

    public final /* bridge */ /* synthetic */ zzfhg zzd(String str) {
        zzt(str);
        return this;
    }

    public final /* bridge */ /* synthetic */ zzfhg zze(String str) {
        zzu(str);
        return this;
    }

    public final /* bridge */ /* synthetic */ zzfhg zzf(boolean z10) {
        zzv(z10);
        return this;
    }

    public final /* bridge */ /* synthetic */ zzfhg zzg(Throwable th2) {
        zzw(th2);
        return this;
    }

    public final /* bridge */ /* synthetic */ zzfhg zzh() {
        zzx();
        return this;
    }

    public final /* bridge */ /* synthetic */ zzfhg zzi() {
        zzy();
        return this;
    }

    public final synchronized boolean zzj() {
        return this.zzn;
    }

    public final boolean zzk() {
        return !TextUtils.isEmpty(this.zzh);
    }

    @Nullable
    public final synchronized zzfhk zzl() {
        if (this.zzm) {
            return null;
        }
        this.zzm = true;
        if (!this.zzn) {
            zzx();
        }
        if (this.zzc < 0) {
            zzy();
        }
        return new zzfhk(this, (zzfhj) null);
    }

    public final /* bridge */ /* synthetic */ zzfhg zzm(int i10) {
        zzH(i10);
        return this;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0022, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized com.google.android.gms.internal.ads.zzfhi zzq(com.google.android.gms.ads.internal.client.zze r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            android.os.IBinder r3 = r3.zze     // Catch:{ all -> 0x0023 }
            if (r3 != 0) goto L_0x0007
            monitor-exit(r2)
            return r2
        L_0x0007:
            com.google.android.gms.internal.ads.zzcwb r3 = (com.google.android.gms.internal.ads.zzcwb) r3     // Catch:{ all -> 0x0023 }
            java.lang.String r0 = r3.zzk()     // Catch:{ all -> 0x0023 }
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x0023 }
            if (r1 != 0) goto L_0x0015
            r2.zzf = r0     // Catch:{ all -> 0x0023 }
        L_0x0015:
            java.lang.String r3 = r3.zzi()     // Catch:{ all -> 0x0023 }
            boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x0023 }
            if (r0 != 0) goto L_0x0021
            r2.zzg = r3     // Catch:{ all -> 0x0023 }
        L_0x0021:
            monitor-exit(r2)
            return r2
        L_0x0023:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfhi.zzq(com.google.android.gms.ads.internal.client.zze):com.google.android.gms.internal.ads.zzfhi");
    }

    public final synchronized zzfhi zzr(zzfbq zzfbq) {
        if (!TextUtils.isEmpty(zzfbq.zzb.zzb)) {
            this.zzf = zzfbq.zzb.zzb;
        }
        Iterator it = zzfbq.zza.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zzfbe zzfbe = (zzfbe) it.next();
            if (!TextUtils.isEmpty(zzfbe.zzac)) {
                this.zzg = zzfbe.zzac;
                break;
            }
        }
        return this;
    }

    public final synchronized zzfhi zzs(String str) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zziu)).booleanValue()) {
            this.zzl = str;
        }
        return this;
    }

    public final synchronized zzfhi zzt(String str) {
        this.zzh = str;
        return this;
    }

    public final synchronized zzfhi zzu(String str) {
        this.zzi = str;
        return this;
    }

    public final synchronized zzfhi zzv(boolean z10) {
        this.zzd = z10;
        return this;
    }

    public final synchronized zzfhi zzw(Throwable th2) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zziu)).booleanValue()) {
            this.zzk = zzbtf.zzd(th2);
            this.zzj = (String) zzfrv.zzc(zzfqt.zzc(10)).zzd(zzbtf.zzc(th2)).iterator().next();
        }
        return this;
    }

    public final synchronized zzfhi zzx() {
        this.zze = zzt.zzq().zzn(this.zza);
        Resources resources = this.zza.getResources();
        int i10 = 2;
        if (resources != null) {
            Configuration configuration = resources.getConfiguration();
            if (configuration != null) {
                i10 = configuration.orientation == 2 ? 4 : 3;
            }
        }
        this.zzq = i10;
        this.zzb = zzt.zzB().elapsedRealtime();
        this.zzn = true;
        return this;
    }

    public final synchronized zzfhi zzy() {
        this.zzc = zzt.zzB().elapsedRealtime();
        return this;
    }
}
