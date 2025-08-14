package com.google.android.gms.tagmanager;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzsh;

final class zzef implements Runnable {
    private final Context zza;
    private final zzsh zzb;
    private final String zzc;
    private final String zzd;
    private zzdf zze;
    private volatile zzao zzf;
    private volatile String zzg;
    private volatile String zzh = null;

    public zzef(Context context, String str, zzao zzao) {
        zzsh zzsh = new zzsh();
        this.zza = context;
        this.zzb = zzsh;
        this.zzc = str;
        this.zzf = zzao;
        String concat = "/r?id=".concat(String.valueOf(str));
        this.zzd = concat;
        this.zzg = concat;
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x00b2 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:60:0x01f9 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r11 = this;
            com.google.android.gms.tagmanager.zzdf r0 = r11.zze
            if (r0 == 0) goto L_0x023a
            android.content.Context r0 = r11.zza
            java.lang.String r1 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()
            if (r0 == 0) goto L_0x022c
            boolean r0 = r0.isConnected()
            if (r0 != 0) goto L_0x001c
            goto L_0x022c
        L_0x001c:
            com.google.android.gms.tagmanager.zzbf r0 = com.google.android.gms.tagmanager.zzdg.zzb
            java.lang.String r1 = "Start loading resource from network ..."
            r0.zzd(r1)
            com.google.android.gms.tagmanager.zzao r0 = r11.zzf
            java.lang.String r0 = r0.zza()
            java.lang.String r1 = r11.zzg
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = "&v=a65833898"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r1 = r11.zzh
            if (r1 == 0) goto L_0x0065
            java.lang.String r1 = r11.zzh
            java.lang.String r1 = r1.trim()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x0065
            java.lang.String r1 = r11.zzh
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = "&pv="
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
        L_0x0065:
            com.google.android.gms.tagmanager.zzdz r1 = com.google.android.gms.tagmanager.zzdz.zza()
            int r1 = r1.zze()
            r2 = 0
            if (r1 == 0) goto L_0x022b
            r3 = 3
            if (r1 != r3) goto L_0x0079
            java.lang.String r1 = "&gtm_debug=x"
            java.lang.String r0 = r0.concat(r1)
        L_0x0079:
            com.google.android.gms.internal.gtm.zzsg r1 = com.google.android.gms.internal.gtm.zzsh.zza()
            java.io.InputStream r2 = r1.zza(r0)     // Catch:{ FileNotFoundException -> 0x01f9, zzsi -> 0x00b2, IOException -> 0x0085 }
            goto L_0x00ce
        L_0x0082:
            r0 = move-exception
            goto L_0x0227
        L_0x0085:
            r2 = move-exception
            java.lang.String r3 = r2.getMessage()     // Catch:{ all -> 0x0082 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0082 }
            r4.<init>()     // Catch:{ all -> 0x0082 }
            java.lang.String r5 = "Error when loading resources from url: "
            r4.append(r5)     // Catch:{ all -> 0x0082 }
            r4.append(r0)     // Catch:{ all -> 0x0082 }
            java.lang.String r0 = " "
            r4.append(r0)     // Catch:{ all -> 0x0082 }
            r4.append(r3)     // Catch:{ all -> 0x0082 }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x0082 }
            java.lang.String r3 = "GoogleTagManager"
            android.util.Log.w(r3, r0, r2)     // Catch:{ all -> 0x0082 }
            com.google.android.gms.tagmanager.zzdf r0 = r11.zze     // Catch:{ all -> 0x0082 }
            r2 = 2
            r0.zza(r2)     // Catch:{ all -> 0x0082 }
            r1.zzb()
            return
        L_0x00b2:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0082 }
            r4.<init>()     // Catch:{ all -> 0x0082 }
            java.lang.String r5 = "Error when loading resource for url: "
            r4.append(r5)     // Catch:{ all -> 0x0082 }
            r4.append(r0)     // Catch:{ all -> 0x0082 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x0082 }
            java.lang.String r5 = "GoogleTagManager"
            android.util.Log.w(r5, r4)     // Catch:{ all -> 0x0082 }
            com.google.android.gms.tagmanager.zzdf r4 = r11.zze     // Catch:{ all -> 0x0082 }
            r5 = 4
            r4.zza(r5)     // Catch:{ all -> 0x0082 }
        L_0x00ce:
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x01cd }
            r4.<init>()     // Catch:{ IOException -> 0x01cd }
            com.google.android.gms.internal.gtm.zzsd.zzc(r2, r4)     // Catch:{ IOException -> 0x01cd }
            byte[] r2 = r4.toByteArray()     // Catch:{ IOException -> 0x01cd }
            com.google.android.gms.internal.gtm.zzwt r4 = com.google.android.gms.internal.gtm.zzwt.zza()     // Catch:{ IOException -> 0x01cd }
            com.google.android.gms.internal.gtm.zzak r2 = com.google.android.gms.internal.gtm.zzak.zzg(r2, r4)     // Catch:{ IOException -> 0x01cd }
            java.lang.String r4 = java.lang.String.valueOf(r2)     // Catch:{ IOException -> 0x01cd }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x01cd }
            r5.<init>()     // Catch:{ IOException -> 0x01cd }
            java.lang.String r6 = "Successfully loaded supplemented resource: "
            r5.append(r6)     // Catch:{ IOException -> 0x01cd }
            r5.append(r4)     // Catch:{ IOException -> 0x01cd }
            java.lang.String r4 = r5.toString()     // Catch:{ IOException -> 0x01cd }
            com.google.android.gms.tagmanager.zzbf r5 = com.google.android.gms.tagmanager.zzdg.zzb     // Catch:{ IOException -> 0x01cd }
            r5.zzd(r4)     // Catch:{ IOException -> 0x01cd }
            boolean r4 = r2.zzm()     // Catch:{ IOException -> 0x01cd }
            if (r4 != 0) goto L_0x011e
            int r4 = r2.zza()     // Catch:{ IOException -> 0x01cd }
            if (r4 != 0) goto L_0x011e
            java.lang.String r4 = r11.zzc     // Catch:{ IOException -> 0x01cd }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x01cd }
            r6.<init>()     // Catch:{ IOException -> 0x01cd }
            java.lang.String r7 = "No change for container: "
            r6.append(r7)     // Catch:{ IOException -> 0x01cd }
            r6.append(r4)     // Catch:{ IOException -> 0x01cd }
            java.lang.String r4 = r6.toString()     // Catch:{ IOException -> 0x01cd }
            r5.zzd(r4)     // Catch:{ IOException -> 0x01cd }
        L_0x011e:
            com.google.android.gms.tagmanager.zzdf r4 = r11.zze     // Catch:{ IOException -> 0x01cd }
            r6 = r4
            com.google.android.gms.tagmanager.zzaf r6 = (com.google.android.gms.tagmanager.zzaf) r6     // Catch:{ IOException -> 0x01cd }
            com.google.android.gms.tagmanager.zzak r6 = r6.zza     // Catch:{ IOException -> 0x01cd }
            com.google.android.gms.tagmanager.zzal r6 = r6.zzi     // Catch:{ IOException -> 0x01cd }
            r6.zzd()     // Catch:{ IOException -> 0x01cd }
            r6 = r4
            com.google.android.gms.tagmanager.zzaf r6 = (com.google.android.gms.tagmanager.zzaf) r6     // Catch:{ IOException -> 0x01cd }
            com.google.android.gms.tagmanager.zzak r6 = r6.zza     // Catch:{ IOException -> 0x01cd }
            monitor-enter(r6)     // Catch:{ IOException -> 0x01cd }
            boolean r7 = r2.zzm()     // Catch:{ all -> 0x01ca }
            if (r7 != 0) goto L_0x0180
            r7 = r4
            com.google.android.gms.tagmanager.zzaf r7 = (com.google.android.gms.tagmanager.zzaf) r7     // Catch:{ all -> 0x01ca }
            com.google.android.gms.tagmanager.zzak r7 = r7.zza     // Catch:{ all -> 0x01ca }
            com.google.android.gms.internal.gtm.zzak r7 = r7.zzn     // Catch:{ all -> 0x01ca }
            boolean r7 = r7.zzm()     // Catch:{ all -> 0x01ca }
            if (r7 != 0) goto L_0x0164
            java.lang.String r2 = "Current resource is null; network resource is also null"
            java.lang.String r7 = "GoogleTagManager"
            android.util.Log.e(r7, r2)     // Catch:{ all -> 0x01ca }
            r2 = r4
            com.google.android.gms.tagmanager.zzaf r2 = (com.google.android.gms.tagmanager.zzaf) r2     // Catch:{ all -> 0x01ca }
            com.google.android.gms.tagmanager.zzak r2 = r2.zza     // Catch:{ all -> 0x01ca }
            com.google.android.gms.tagmanager.zzal r2 = r2.zzi     // Catch:{ all -> 0x01ca }
            long r7 = r2.zzb()     // Catch:{ all -> 0x01ca }
            com.google.android.gms.tagmanager.zzaf r4 = (com.google.android.gms.tagmanager.zzaf) r4     // Catch:{ all -> 0x01ca }
            com.google.android.gms.tagmanager.zzak r2 = r4.zza     // Catch:{ all -> 0x01ca }
            r2.zzr(r7)     // Catch:{ all -> 0x01ca }
            monitor-exit(r6)     // Catch:{ all -> 0x01ca }
            goto L_0x01c1
        L_0x0164:
            com.google.android.gms.internal.gtm.zzxd r2 = r2.zzZ()     // Catch:{ all -> 0x01ca }
            com.google.android.gms.internal.gtm.zzaj r2 = (com.google.android.gms.internal.gtm.zzaj) r2     // Catch:{ all -> 0x01ca }
            r7 = r4
            com.google.android.gms.tagmanager.zzaf r7 = (com.google.android.gms.tagmanager.zzaf) r7     // Catch:{ all -> 0x01ca }
            com.google.android.gms.tagmanager.zzak r7 = r7.zza     // Catch:{ all -> 0x01ca }
            com.google.android.gms.internal.gtm.zzak r7 = r7.zzn     // Catch:{ all -> 0x01ca }
            com.google.android.gms.internal.gtm.zzac r7 = r7.zzc()     // Catch:{ all -> 0x01ca }
            r2.zzc(r7)     // Catch:{ all -> 0x01ca }
            com.google.android.gms.internal.gtm.zzxj r2 = r2.zzD()     // Catch:{ all -> 0x01ca }
            com.google.android.gms.internal.gtm.zzak r2 = (com.google.android.gms.internal.gtm.zzak) r2     // Catch:{ all -> 0x01ca }
        L_0x0180:
            r7 = r4
            com.google.android.gms.tagmanager.zzaf r7 = (com.google.android.gms.tagmanager.zzaf) r7     // Catch:{ all -> 0x01ca }
            com.google.android.gms.tagmanager.zzak r7 = r7.zza     // Catch:{ all -> 0x01ca }
            com.google.android.gms.common.util.Clock r8 = r7.zza     // Catch:{ all -> 0x01ca }
            long r8 = r8.currentTimeMillis()     // Catch:{ all -> 0x01ca }
            r10 = 0
            r7.zzu(r2, r8, r10)     // Catch:{ all -> 0x01ca }
            r7 = r4
            com.google.android.gms.tagmanager.zzaf r7 = (com.google.android.gms.tagmanager.zzaf) r7     // Catch:{ all -> 0x01ca }
            com.google.android.gms.tagmanager.zzak r7 = r7.zza     // Catch:{ all -> 0x01ca }
            long r7 = r7.zzo     // Catch:{ all -> 0x01ca }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x01ca }
            r9.<init>()     // Catch:{ all -> 0x01ca }
            java.lang.String r10 = "setting refresh time to current time: "
            r9.append(r10)     // Catch:{ all -> 0x01ca }
            r9.append(r7)     // Catch:{ all -> 0x01ca }
            java.lang.String r7 = r9.toString()     // Catch:{ all -> 0x01ca }
            r5.zzd(r7)     // Catch:{ all -> 0x01ca }
            r7 = r4
            com.google.android.gms.tagmanager.zzaf r7 = (com.google.android.gms.tagmanager.zzaf) r7     // Catch:{ all -> 0x01ca }
            com.google.android.gms.tagmanager.zzak r7 = r7.zza     // Catch:{ all -> 0x01ca }
            boolean r7 = r7.zzv()     // Catch:{ all -> 0x01ca }
            if (r7 != 0) goto L_0x01c0
            com.google.android.gms.tagmanager.zzaf r4 = (com.google.android.gms.tagmanager.zzaf) r4     // Catch:{ all -> 0x01ca }
            com.google.android.gms.tagmanager.zzak r4 = r4.zza     // Catch:{ all -> 0x01ca }
            r4.zzt(r2)     // Catch:{ all -> 0x01ca }
        L_0x01c0:
            monitor-exit(r6)     // Catch:{ all -> 0x01ca }
        L_0x01c1:
            r1.zzb()
            java.lang.String r0 = "Load resource from network finished."
            r5.zzd(r0)
            return
        L_0x01ca:
            r2 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x01ca }
            throw r2     // Catch:{ IOException -> 0x01cd }
        L_0x01cd:
            r2 = move-exception
            java.lang.String r4 = r2.getMessage()     // Catch:{ all -> 0x0082 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0082 }
            r5.<init>()     // Catch:{ all -> 0x0082 }
            java.lang.String r6 = "Error when parsing downloaded resources from url: "
            r5.append(r6)     // Catch:{ all -> 0x0082 }
            r5.append(r0)     // Catch:{ all -> 0x0082 }
            java.lang.String r0 = " "
            r5.append(r0)     // Catch:{ all -> 0x0082 }
            r5.append(r4)     // Catch:{ all -> 0x0082 }
            java.lang.String r0 = r5.toString()     // Catch:{ all -> 0x0082 }
            java.lang.String r4 = "GoogleTagManager"
            android.util.Log.w(r4, r0, r2)     // Catch:{ all -> 0x0082 }
            com.google.android.gms.tagmanager.zzdf r0 = r11.zze     // Catch:{ all -> 0x0082 }
            r0.zza(r3)     // Catch:{ all -> 0x0082 }
            r1.zzb()
            return
        L_0x01f9:
            java.lang.String r2 = r11.zzc     // Catch:{ all -> 0x0082 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0082 }
            r4.<init>()     // Catch:{ all -> 0x0082 }
            java.lang.String r5 = "No data is retrieved from the given url: "
            r4.append(r5)     // Catch:{ all -> 0x0082 }
            r4.append(r0)     // Catch:{ all -> 0x0082 }
            java.lang.String r0 = ". Make sure container_id: "
            r4.append(r0)     // Catch:{ all -> 0x0082 }
            r4.append(r2)     // Catch:{ all -> 0x0082 }
            java.lang.String r0 = " is correct."
            r4.append(r0)     // Catch:{ all -> 0x0082 }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x0082 }
            java.lang.String r2 = "GoogleTagManager"
            android.util.Log.w(r2, r0)     // Catch:{ all -> 0x0082 }
            com.google.android.gms.tagmanager.zzdf r0 = r11.zze     // Catch:{ all -> 0x0082 }
            r0.zza(r3)     // Catch:{ all -> 0x0082 }
            r1.zzb()
            return
        L_0x0227:
            r1.zzb()
            throw r0
        L_0x022b:
            throw r2
        L_0x022c:
            com.google.android.gms.tagmanager.zzbf r0 = com.google.android.gms.tagmanager.zzdg.zzb
            java.lang.String r1 = "...no network connectivity"
            r0.zzd(r1)
            com.google.android.gms.tagmanager.zzdf r0 = r11.zze
            r1 = 1
            r0.zza(r1)
            return
        L_0x023a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "callback must be set before execute"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzef.run():void");
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zza(String str) {
        if (str == null) {
            str = this.zzd;
        } else {
            zzdg.zzb.zza("Setting CTFE URL path: ".concat(str));
        }
        this.zzg = str;
    }

    /* access modifiers changed from: package-private */
    public final void zzb(zzdf zzdf) {
        this.zze = zzdf;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zzc(String str) {
        zzdg.zzb.zza("Setting previous container version: ".concat(String.valueOf(str)));
        this.zzh = str;
    }
}
