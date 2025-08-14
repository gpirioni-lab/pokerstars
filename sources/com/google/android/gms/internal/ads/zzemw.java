package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzemw implements zzesj {
    private final zzfyo zza;
    private final zzdpc zzb;
    private final zzdtj zzc;
    private final zzemy zzd;

    public zzemw(zzfyo zzfyo, zzdpc zzdpc, zzdtj zzdtj, zzemy zzemy) {
        this.zza = zzfyo;
        this.zzb = zzdpc;
        this.zzc = zzdtj;
        this.zzd = zzemy;
    }

    public final int zza() {
        return 1;
    }

    public final ListenableFuture zzb() {
        zzbbj zzbbj = zzbbr.zzku;
        if (!((Boolean) zzba.zzc().zzb(zzbbj)).booleanValue() || this.zzd.zza() == null) {
            if (zzfrx.zzd((String) zzba.zzc().zzb(zzbbr.zzbo)) || (!((Boolean) zzba.zzc().zzb(zzbbj)).booleanValue() && (this.zzd.zzd() || !this.zzc.zzt()))) {
                return zzfye.zzh(new zzemx(new Bundle()));
            }
            this.zzd.zzc(true);
            return this.zza.zzb(new zzemv(this));
        }
        zzemx zza2 = this.zzd.zza();
        zza2.getClass();
        return zzfye.zzh(zza2);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Can't wrap try/catch for region: R(12:3|4|5|(3:8|9|(1:11))|12|13|(1:15)|16|17|25|23|1) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:12:0x0067 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x0076 */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x006d A[Catch:{ zzfcf -> 0x0076 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final /* synthetic */ com.google.android.gms.internal.ads.zzemx zzc() throws java.lang.Exception {
        /*
            r8 = this;
            com.google.android.gms.internal.ads.zzbbj r0 = com.google.android.gms.internal.ads.zzbbr.zzbo
            com.google.android.gms.internal.ads.zzbbp r1 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r0 = r1.zzb(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = ";"
            java.lang.String[] r0 = r0.split(r1)
            java.util.List r0 = java.util.Arrays.asList(r0)
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x001f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x007c
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            com.google.android.gms.internal.ads.zzdpc r3 = r8.zzb     // Catch:{ zzfcf -> 0x007a }
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ zzfcf -> 0x007a }
            r4.<init>()     // Catch:{ zzfcf -> 0x007a }
            com.google.android.gms.internal.ads.zzfcw r3 = r3.zzc(r2, r4)     // Catch:{ zzfcf -> 0x007a }
            r3.zzC()     // Catch:{ zzfcf -> 0x007a }
            com.google.android.gms.internal.ads.zzdtj r4 = r8.zzc     // Catch:{ zzfcf -> 0x007a }
            boolean r4 = r4.zzt()     // Catch:{ zzfcf -> 0x007a }
            android.os.Bundle r5 = new android.os.Bundle     // Catch:{ zzfcf -> 0x007a }
            r5.<init>()     // Catch:{ zzfcf -> 0x007a }
            com.google.android.gms.internal.ads.zzbbj r6 = com.google.android.gms.internal.ads.zzbbr.zzku     // Catch:{ zzfcf -> 0x007a }
            com.google.android.gms.internal.ads.zzbbp r7 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch:{ zzfcf -> 0x007a }
            java.lang.Object r6 = r7.zzb(r6)     // Catch:{ zzfcf -> 0x007a }
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ zzfcf -> 0x007a }
            boolean r6 = r6.booleanValue()     // Catch:{ zzfcf -> 0x007a }
            if (r6 == 0) goto L_0x0058
            if (r4 == 0) goto L_0x0067
        L_0x0058:
            com.google.android.gms.internal.ads.zzbqq r4 = r3.zzf()     // Catch:{ zzfcf -> 0x0067 }
            if (r4 == 0) goto L_0x0067
            java.lang.String r6 = "sdk_version"
            java.lang.String r4 = r4.toString()     // Catch:{ zzfcf -> 0x0067 }
            r5.putString(r6, r4)     // Catch:{ zzfcf -> 0x0067 }
        L_0x0067:
            com.google.android.gms.internal.ads.zzbqq r3 = r3.zze()     // Catch:{ zzfcf -> 0x0076 }
            if (r3 == 0) goto L_0x0076
            java.lang.String r4 = "adapter_version"
            java.lang.String r3 = r3.toString()     // Catch:{ zzfcf -> 0x0076 }
            r5.putString(r4, r3)     // Catch:{ zzfcf -> 0x0076 }
        L_0x0076:
            r1.putBundle(r2, r5)     // Catch:{ zzfcf -> 0x007a }
            goto L_0x001f
        L_0x007a:
            goto L_0x001f
        L_0x007c:
            com.google.android.gms.internal.ads.zzemx r0 = new com.google.android.gms.internal.ads.zzemx
            r0.<init>(r1)
            com.google.android.gms.internal.ads.zzbbj r1 = com.google.android.gms.internal.ads.zzbbr.zzku
            com.google.android.gms.internal.ads.zzbbp r2 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r1 = r2.zzb(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x0098
            com.google.android.gms.internal.ads.zzemy r1 = r8.zzd
            r1.zzb(r0)
        L_0x0098:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzemw.zzc():com.google.android.gms.internal.ads.zzemx");
    }
}
