package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class zzdoz {
    private final Map zza = new HashMap();

    zzdoz() {
    }

    public final synchronized zzdoy zza(String str) {
        return (zzdoy) this.zza.get(str);
    }

    public final zzdoy zzb(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzdoy zza2 = zza((String) it.next());
            if (zza2 != null) {
                return zza2;
            }
        }
        return null;
    }

    public final String zzc(String str) {
        zzbqq zzbqq;
        zzdoy zza2 = zza(str);
        if (zza2 == null || (zzbqq = zza2.zzb) == null) {
            return "";
        }
        return zzbqq.toString();
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0020 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x003d */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x001c A[SYNTHETIC, Splitter:B:15:0x001c] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0036  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzd(java.lang.String r7, com.google.android.gms.internal.ads.zzfcw r8) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.util.Map r0 = r6.zza     // Catch:{ all -> 0x0047 }
            boolean r0 = r0.containsKey(r7)     // Catch:{ all -> 0x0047 }
            if (r0 == 0) goto L_0x000b
            monitor-exit(r6)
            return
        L_0x000b:
            com.google.android.gms.internal.ads.zzdoy r0 = new com.google.android.gms.internal.ads.zzdoy     // Catch:{ all -> 0x0047 }
            r1 = 0
            if (r8 != 0) goto L_0x0012
        L_0x0010:
            r2 = r1
            goto L_0x0019
        L_0x0012:
            com.google.android.gms.internal.ads.zzbqq r2 = r8.zze()     // Catch:{ zzfcf -> 0x0017 }
            goto L_0x0019
        L_0x0017:
            goto L_0x0010
        L_0x0019:
            if (r8 != 0) goto L_0x001c
            goto L_0x0020
        L_0x001c:
            com.google.android.gms.internal.ads.zzbqq r1 = r8.zzf()     // Catch:{ zzfcf -> 0x0020 }
        L_0x0020:
            com.google.android.gms.internal.ads.zzbbj r3 = com.google.android.gms.internal.ads.zzbbr.zziW     // Catch:{ all -> 0x0047 }
            com.google.android.gms.internal.ads.zzbbp r4 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch:{ all -> 0x0047 }
            java.lang.Object r3 = r4.zzb(r3)     // Catch:{ all -> 0x0047 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x0047 }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x0047 }
            r4 = 0
            r5 = 1
            if (r3 != 0) goto L_0x0036
        L_0x0034:
            r4 = 1
            goto L_0x003d
        L_0x0036:
            if (r8 != 0) goto L_0x0039
            goto L_0x003d
        L_0x0039:
            r8.zzC()     // Catch:{ zzfcf -> 0x003d }
            goto L_0x0034
        L_0x003d:
            r0.<init>(r7, r2, r1, r4)     // Catch:{ all -> 0x0047 }
            java.util.Map r8 = r6.zza     // Catch:{ all -> 0x0047 }
            r8.put(r7, r0)     // Catch:{ all -> 0x0047 }
            monitor-exit(r6)
            return
        L_0x0047:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdoz.zzd(java.lang.String, com.google.android.gms.internal.ads.zzfcw):void");
    }

    /* access modifiers changed from: package-private */
    public final synchronized void zze(String str, zzbqc zzbqc) {
        if (!this.zza.containsKey(str)) {
            try {
                this.zza.put(str, new zzdoy(str, zzbqc.zzf(), zzbqc.zzg(), true));
            } catch (Throwable unused) {
            }
        }
    }
}
