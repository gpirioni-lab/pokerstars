package com.google.android.gms.internal.ads;

public class zzgsg {
    private static final zzgrc zzb = zzgrc.zza;
    protected volatile zzgta zza;
    private volatile zzgqi zzc;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgsg)) {
            return false;
        }
        zzgsg zzgsg = (zzgsg) obj;
        zzgta zzgta = this.zza;
        zzgta zzgta2 = zzgsg.zza;
        if (zzgta == null && zzgta2 == null) {
            return zzb().equals(zzgsg.zzb());
        }
        if (zzgta != null && zzgta2 != null) {
            return zzgta.equals(zzgta2);
        }
        if (zzgta != null) {
            zzgsg.zzc(zzgta.zzbf());
            return zzgta.equals(zzgsg.zza);
        }
        zzc(zzgta2.zzbf());
        return this.zza.equals(zzgta2);
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.zzc != null) {
            return ((zzgqe) this.zzc).zza.length;
        }
        if (this.zza != null) {
            return this.zza.zzaz();
        }
        return 0;
    }

    public final zzgqi zzb() {
        if (this.zzc != null) {
            return this.zzc;
        }
        synchronized (this) {
            if (this.zzc != null) {
                zzgqi zzgqi = this.zzc;
                return zzgqi;
            }
            if (this.zza == null) {
                this.zzc = zzgqi.zzb;
            } else {
                this.zzc = this.zza.zzau();
            }
            zzgqi zzgqi2 = this.zzc;
            return zzgqi2;
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:7|8|9|10) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0011 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzc(com.google.android.gms.internal.ads.zzgta r2) {
        /*
            r1 = this;
            com.google.android.gms.internal.ads.zzgta r0 = r1.zza
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            monitor-enter(r1)
            com.google.android.gms.internal.ads.zzgta r0 = r1.zza     // Catch:{ all -> 0x001b }
            if (r0 != 0) goto L_0x0019
            r1.zza = r2     // Catch:{ zzgsc -> 0x0011 }
            com.google.android.gms.internal.ads.zzgqi r0 = com.google.android.gms.internal.ads.zzgqi.zzb     // Catch:{ zzgsc -> 0x0011 }
            r1.zzc = r0     // Catch:{ zzgsc -> 0x0011 }
            goto L_0x0017
        L_0x0011:
            r1.zza = r2     // Catch:{ all -> 0x001b }
            com.google.android.gms.internal.ads.zzgqi r2 = com.google.android.gms.internal.ads.zzgqi.zzb     // Catch:{ all -> 0x001b }
            r1.zzc = r2     // Catch:{ all -> 0x001b }
        L_0x0017:
            monitor-exit(r1)     // Catch:{ all -> 0x001b }
            return
        L_0x0019:
            monitor-exit(r1)     // Catch:{ all -> 0x001b }
            return
        L_0x001b:
            r2 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x001b }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgsg.zzc(com.google.android.gms.internal.ads.zzgta):void");
    }
}
