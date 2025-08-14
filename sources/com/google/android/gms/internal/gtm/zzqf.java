package com.google.android.gms.internal.gtm;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;

public final class zzqf implements Runnable {
    private final Context zza;
    private final zzpk zzb;
    private final zzqe zzc;
    private final zzpt zzd;
    private final zzqb zze;

    public zzqf(Context context, zzpt zzpt, zzpk zzpk) {
        zzqe zzqe = new zzqe();
        zzqb zzqb = new zzqb();
        this.zza = (Context) Preconditions.checkNotNull(context);
        this.zzb = (zzpk) Preconditions.checkNotNull(zzpk);
        this.zzd = zzpt;
        this.zzc = zzqe;
        this.zze = zzqb;
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0092 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00ea */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r9 = this;
            java.lang.String r0 = " "
            java.lang.String r1 = "android.permission.INTERNET"
            boolean r1 = r9.zza(r1)
            r2 = 0
            if (r1 != 0) goto L_0x0012
            java.lang.String r0 = "Missing android.permission.INTERNET. Please add the following declaration to your AndroidManifest.xml: <uses-permission android:name=\"android.permission.INTERNET\" />"
            com.google.android.gms.internal.gtm.zzho.zza(r0)
            goto L_0x0111
        L_0x0012:
            java.lang.String r1 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r1 = r9.zza(r1)
            if (r1 != 0) goto L_0x0021
            java.lang.String r0 = "Missing android.permission.ACCESS_NETWORK_STATE. Please add the following declaration to your AndroidManifest.xml: <uses-permission android:name=\"android.permission.ACCESS_NETWORK_STATE\" />"
            com.google.android.gms.internal.gtm.zzho.zza(r0)
            goto L_0x0111
        L_0x0021:
            android.content.Context r1 = r9.zza
            java.lang.String r3 = "connectivity"
            java.lang.Object r1 = r1.getSystemService(r3)
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1
            android.net.NetworkInfo r1 = r1.getActiveNetworkInfo()
            if (r1 == 0) goto L_0x010c
            boolean r1 = r1.isConnected()
            if (r1 != 0) goto L_0x0039
            goto L_0x010c
        L_0x0039:
            java.lang.String r1 = "Starting to load resource from Network."
            com.google.android.gms.internal.gtm.zzho.zzd(r1)
            com.google.android.gms.internal.gtm.zzqc r1 = new com.google.android.gms.internal.gtm.zzqc
            r1.<init>()
            com.google.android.gms.internal.gtm.zzqb r3 = r9.zze     // Catch:{ all -> 0x0107 }
            com.google.android.gms.internal.gtm.zzpt r4 = r9.zzd     // Catch:{ all -> 0x0107 }
            com.google.android.gms.internal.gtm.zzph r4 = r4.zza()     // Catch:{ all -> 0x0107 }
            java.lang.String r3 = r3.zza(r4)     // Catch:{ all -> 0x0107 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0107 }
            r4.<init>()     // Catch:{ all -> 0x0107 }
            java.lang.String r5 = "Loading resource from "
            r4.append(r5)     // Catch:{ all -> 0x0107 }
            r4.append(r3)     // Catch:{ all -> 0x0107 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x0107 }
            com.google.android.gms.internal.gtm.zzho.zzd(r4)     // Catch:{ all -> 0x0107 }
            r4 = 2
            java.io.InputStream r5 = r1.zza(r3)     // Catch:{ FileNotFoundException -> 0x00ea, zzqh -> 0x0092, IOException -> 0x0069 }
            goto L_0x00ad
        L_0x0069:
            r4 = move-exception
            java.lang.String r5 = r4.getMessage()     // Catch:{ all -> 0x0107 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0107 }
            r6.<init>()     // Catch:{ all -> 0x0107 }
            java.lang.String r7 = "NetworkLoader: Error when loading resource from url: "
            r6.append(r7)     // Catch:{ all -> 0x0107 }
            r6.append(r3)     // Catch:{ all -> 0x0107 }
            r6.append(r0)     // Catch:{ all -> 0x0107 }
            r6.append(r5)     // Catch:{ all -> 0x0107 }
            java.lang.String r0 = r6.toString()     // Catch:{ all -> 0x0107 }
            com.google.android.gms.internal.gtm.zzho.zzb(r0, r4)     // Catch:{ all -> 0x0107 }
            com.google.android.gms.internal.gtm.zzpk r0 = r9.zzb     // Catch:{ all -> 0x0107 }
            r3 = 1
            r0.zzb(r3, r2)     // Catch:{ all -> 0x0107 }
            r1.zzb()
            return
        L_0x0092:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0107 }
            r5.<init>()     // Catch:{ all -> 0x0107 }
            java.lang.String r6 = "NetworkLoader: Error when loading resource for url: "
            r5.append(r6)     // Catch:{ all -> 0x0107 }
            r5.append(r3)     // Catch:{ all -> 0x0107 }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x0107 }
            com.google.android.gms.internal.gtm.zzho.zza(r5)     // Catch:{ all -> 0x0107 }
            com.google.android.gms.internal.gtm.zzpk r5 = r9.zzb     // Catch:{ all -> 0x0107 }
            r6 = 3
            r5.zzb(r6, r2)     // Catch:{ all -> 0x0107 }
            r5 = 0
        L_0x00ad:
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x00c2 }
            r6.<init>()     // Catch:{ IOException -> 0x00c2 }
            com.google.android.gms.common.util.IOUtils.copyStream(r5, r6)     // Catch:{ IOException -> 0x00c2 }
            com.google.android.gms.internal.gtm.zzpk r5 = r9.zzb     // Catch:{ IOException -> 0x00c2 }
            byte[] r6 = r6.toByteArray()     // Catch:{ IOException -> 0x00c2 }
            r5.zzc(r6)     // Catch:{ IOException -> 0x00c2 }
            r1.zzb()
            return
        L_0x00c2:
            r5 = move-exception
            java.lang.String r6 = r5.getMessage()     // Catch:{ all -> 0x0107 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x0107 }
            r7.<init>()     // Catch:{ all -> 0x0107 }
            java.lang.String r8 = "NetworkLoader: Error when parsing downloaded resources from url: "
            r7.append(r8)     // Catch:{ all -> 0x0107 }
            r7.append(r3)     // Catch:{ all -> 0x0107 }
            r7.append(r0)     // Catch:{ all -> 0x0107 }
            r7.append(r6)     // Catch:{ all -> 0x0107 }
            java.lang.String r0 = r7.toString()     // Catch:{ all -> 0x0107 }
            com.google.android.gms.internal.gtm.zzho.zzb(r0, r5)     // Catch:{ all -> 0x0107 }
            com.google.android.gms.internal.gtm.zzpk r0 = r9.zzb     // Catch:{ all -> 0x0107 }
            r0.zzb(r4, r2)     // Catch:{ all -> 0x0107 }
            r1.zzb()
            return
        L_0x00ea:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0107 }
            r0.<init>()     // Catch:{ all -> 0x0107 }
            java.lang.String r5 = "NetworkLoader: No data was retrieved from the given url: "
            r0.append(r5)     // Catch:{ all -> 0x0107 }
            r0.append(r3)     // Catch:{ all -> 0x0107 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0107 }
            com.google.android.gms.internal.gtm.zzho.zza(r0)     // Catch:{ all -> 0x0107 }
            com.google.android.gms.internal.gtm.zzpk r0 = r9.zzb     // Catch:{ all -> 0x0107 }
            r0.zzb(r4, r2)     // Catch:{ all -> 0x0107 }
            r1.zzb()
            return
        L_0x0107:
            r0 = move-exception
            r1.zzb()
            throw r0
        L_0x010c:
            java.lang.String r0 = "No network connectivity - Offline"
            com.google.android.gms.internal.gtm.zzho.zze(r0)
        L_0x0111:
            com.google.android.gms.internal.gtm.zzpk r0 = r9.zzb
            r0.zzb(r2, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzqf.run():void");
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final boolean zza(String str) {
        return this.zza.getPackageManager().checkPermission(str, this.zza.getPackageName()) == 0;
    }
}
