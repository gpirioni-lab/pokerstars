package com.google.android.gms.internal.gtm;

public class zzya {
    private static final zzwt zzb = zzwt.zza;
    protected volatile zzyu zza;
    private volatile zzud zzc;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzya)) {
            return false;
        }
        zzya zzya = (zzya) obj;
        zzyu zzyu = this.zza;
        zzyu zzyu2 = zzya.zza;
        if (zzyu == null && zzyu2 == null) {
            return zzb().equals(zzya.zzb());
        }
        if (zzyu != null && zzyu2 != null) {
            return zzyu.equals(zzyu2);
        }
        if (zzyu != null) {
            zzya.zzd(zzyu.zzax());
            return zzyu.equals(zzya.zza);
        }
        zzd(zzyu2.zzax());
        return this.zza.equals(zzyu2);
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.zzc != null) {
            return ((zzua) this.zzc).zza.length;
        }
        if (this.zza != null) {
            return this.zza.zzX();
        }
        return 0;
    }

    public final zzud zzb() {
        if (this.zzc != null) {
            return this.zzc;
        }
        synchronized (this) {
            if (this.zzc != null) {
                zzud zzud = this.zzc;
                return zzud;
            }
            if (this.zza == null) {
                this.zzc = zzud.zzb;
            } else {
                this.zzc = this.zza.zzR();
            }
            zzud zzud2 = this.zzc;
            return zzud2;
        }
    }

    public final zzyu zzc(zzyu zzyu) {
        zzyu zzyu2 = this.zza;
        this.zzc = null;
        this.zza = zzyu;
        return zzyu2;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:7|8|9|10) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0011 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzd(com.google.android.gms.internal.gtm.zzyu r2) {
        /*
            r1 = this;
            com.google.android.gms.internal.gtm.zzyu r0 = r1.zza
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            monitor-enter(r1)
            com.google.android.gms.internal.gtm.zzyu r0 = r1.zza     // Catch:{ all -> 0x001b }
            if (r0 != 0) goto L_0x0019
            r1.zza = r2     // Catch:{ zzxu -> 0x0011 }
            com.google.android.gms.internal.gtm.zzud r0 = com.google.android.gms.internal.gtm.zzud.zzb     // Catch:{ zzxu -> 0x0011 }
            r1.zzc = r0     // Catch:{ zzxu -> 0x0011 }
            goto L_0x0017
        L_0x0011:
            r1.zza = r2     // Catch:{ all -> 0x001b }
            com.google.android.gms.internal.gtm.zzud r2 = com.google.android.gms.internal.gtm.zzud.zzb     // Catch:{ all -> 0x001b }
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzya.zzd(com.google.android.gms.internal.gtm.zzyu):void");
    }
}
