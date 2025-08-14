package com.google.android.gms.tagmanager;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzgb;
import com.google.android.gms.internal.gtm.zzro;
import java.io.File;
import java.util.concurrent.ExecutorService;

final class zzel implements zzaj {
    private final Context zza;
    private final String zzb;
    private final ExecutorService zzc = zzgb.zza().zza(2);
    private zzdf zzd;

    zzel(Context context, String str) {
        this.zza = context;
        this.zzb = str;
    }

    public final synchronized void release() {
        this.zzc.shutdown();
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x00c3 A[Catch:{ IOException -> 0x00f0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00cb A[Catch:{ IOException -> 0x00f0 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.gtm.zzrv zza(int r15) {
        /*
            r14 = this;
            java.lang.String r0 = "GoogleTagManager"
            r1 = 0
            android.content.Context r2 = r14.zza     // Catch:{ NotFoundException -> 0x0118 }
            android.content.res.Resources r2 = r2.getResources()     // Catch:{ NotFoundException -> 0x0118 }
            java.io.InputStream r2 = r2.openRawResource(r15)     // Catch:{ NotFoundException -> 0x0118 }
            android.content.Context r3 = r14.zza
            android.content.res.Resources r3 = r3.getResources()
            java.lang.String r3 = r3.getResourceName(r15)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Attempting to load a container from the resource ID "
            r4.append(r5)
            r4.append(r15)
            java.lang.String r5 = " ("
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = ")"
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            com.google.android.gms.tagmanager.zzbf r6 = com.google.android.gms.tagmanager.zzdg.zzb
            r6.zzd(r4)
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x00f0 }
            r4.<init>()     // Catch:{ IOException -> 0x00f0 }
            com.google.android.gms.internal.gtm.zzsd.zzc(r2, r4)     // Catch:{ IOException -> 0x00f0 }
            java.lang.String r2 = "UTF-8"
            java.lang.String r2 = r4.toString(r2)     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            r6.<init>(r2)     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            java.lang.Object r2 = com.google.android.gms.tagmanager.zzcy.zza(r6)     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            com.google.android.gms.internal.gtm.zzam r2 = com.google.android.gms.tagmanager.zzfu.zzb(r2)     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            com.google.android.gms.internal.gtm.zzrx r6 = com.google.android.gms.internal.gtm.zzrv.zza()     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            r7 = 0
            r8 = 0
        L_0x005b:
            int r9 = r2.zzc()     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            if (r8 >= r9) goto L_0x00ae
            com.google.android.gms.internal.gtm.zzrt r9 = com.google.android.gms.internal.gtm.zzrr.zzb()     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            com.google.android.gms.internal.gtm.zzb r10 = com.google.android.gms.internal.gtm.zzb.INSTANCE_NAME     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            java.lang.String r10 = r10.toString()     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            com.google.android.gms.internal.gtm.zzam r11 = r2.zzl(r8)     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            r9.zzb(r10, r11)     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            com.google.android.gms.internal.gtm.zzb r10 = com.google.android.gms.internal.gtm.zzb.FUNCTION     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            java.lang.String r10 = r10.toString()     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            java.lang.String r11 = com.google.android.gms.tagmanager.zzs.zzc()     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            com.google.android.gms.internal.gtm.zzan r12 = com.google.android.gms.internal.gtm.zzam.zzg()     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            com.google.android.gms.internal.gtm.zzat r13 = com.google.android.gms.internal.gtm.zzat.STRING     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            r12.zzt(r13)     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            com.google.android.gms.internal.gtm.zzat r13 = com.google.android.gms.internal.gtm.zzat.FUNCTION_ID     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            r12.zzt(r13)     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            r12.zzp(r11)     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            r12.zzo(r7)     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            com.google.android.gms.internal.gtm.zzxj r11 = r12.zzD()     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            com.google.android.gms.internal.gtm.zzam r11 = (com.google.android.gms.internal.gtm.zzam) r11     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            r9.zzb(r10, r11)     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            java.lang.String r10 = com.google.android.gms.tagmanager.zzs.zzd()     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            com.google.android.gms.internal.gtm.zzam r11 = r2.zzm(r8)     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            r9.zzb(r10, r11)     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            com.google.android.gms.internal.gtm.zzrr r9 = r9.zza()     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            r6.zzb(r9)     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            int r8 = r8 + 1
            goto L_0x005b
        L_0x00ae:
            com.google.android.gms.internal.gtm.zzrv r2 = r6.zza()     // Catch:{ UnsupportedEncodingException -> 0x00b9, JSONException -> 0x00b3 }
            goto L_0x00c1
        L_0x00b3:
            java.lang.String r2 = "Failed to extract the container from the resource file. Resource is a UTF-8 encoded string but doesn't contain a JSON container"
            android.util.Log.w(r0, r2)     // Catch:{ IOException -> 0x00f0 }
            goto L_0x00c0
        L_0x00b9:
            java.lang.String r2 = "Failed to convert binary resource to string for JSON parsing; the file format is not UTF-8 format."
            com.google.android.gms.tagmanager.zzbf r6 = com.google.android.gms.tagmanager.zzdg.zzb     // Catch:{ IOException -> 0x00f0 }
            r6.zza(r2)     // Catch:{ IOException -> 0x00f0 }
        L_0x00c0:
            r2 = r1
        L_0x00c1:
            if (r2 == 0) goto L_0x00cb
            java.lang.String r4 = "The container was successfully loaded from the resource (using JSON file format)"
            com.google.android.gms.tagmanager.zzbf r6 = com.google.android.gms.tagmanager.zzdg.zzb     // Catch:{ IOException -> 0x00f0 }
            r6.zzd(r4)     // Catch:{ IOException -> 0x00f0 }
            return r2
        L_0x00cb:
            byte[] r2 = r4.toByteArray()     // Catch:{ IOException -> 0x00f0 }
            com.google.android.gms.internal.gtm.zzwt r4 = com.google.android.gms.internal.gtm.zzwt.zza()     // Catch:{ zzxu -> 0x00ea, zzsc -> 0x00e4 }
            com.google.android.gms.internal.gtm.zzac r2 = com.google.android.gms.internal.gtm.zzac.zzl(r2, r4)     // Catch:{ zzxu -> 0x00ea, zzsc -> 0x00e4 }
            com.google.android.gms.internal.gtm.zzrv r2 = com.google.android.gms.internal.gtm.zzsd.zzb(r2)     // Catch:{ zzxu -> 0x00ea, zzsc -> 0x00e4 }
            java.lang.String r4 = "The container was successfully loaded from the resource (using binary file)"
            com.google.android.gms.tagmanager.zzbf r6 = com.google.android.gms.tagmanager.zzdg.zzb     // Catch:{ zzxu -> 0x00ea, zzsc -> 0x00e4 }
            r6.zzd(r4)     // Catch:{ zzxu -> 0x00ea, zzsc -> 0x00e4 }
            r1 = r2
            goto L_0x00ef
        L_0x00e4:
            java.lang.String r2 = "The resource file is invalid. The container from the binary file is invalid"
            android.util.Log.w(r0, r2)     // Catch:{ IOException -> 0x00f0 }
            goto L_0x00ef
        L_0x00ea:
            java.lang.String r2 = "The resource file is corrupted. The container cannot be extracted from the binary file"
            android.util.Log.e(r0, r2)     // Catch:{ IOException -> 0x00f0 }
        L_0x00ef:
            return r1
        L_0x00f0:
            android.content.Context r2 = r14.zza
            android.content.res.Resources r2 = r2.getResources()
            java.lang.String r2 = r2.getResourceName(r15)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = "Error reading the default container with resource ID "
            r4.append(r6)
            r4.append(r15)
            r4.append(r5)
            r4.append(r2)
            r4.append(r3)
            java.lang.String r15 = r4.toString()
            android.util.Log.w(r0, r15)
            return r1
        L_0x0118:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Failed to load the container. No default container resource found with the resource ID "
            r2.append(r3)
            r2.append(r15)
            java.lang.String r15 = r2.toString()
            android.util.Log.w(r0, r15)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzel.zza(int):com.google.android.gms.internal.gtm.zzrv");
    }

    public final void zzb() {
        this.zzc.execute(new zzej(this));
    }

    public final void zzc(zzro zzro) {
        this.zzc.execute(new zzek(this, zzro));
    }

    public final void zzd(zzdf zzdf) {
        this.zzd = zzdf;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final File zze() {
        return new File(this.zza.getDir("google_tagmanager", 0), "resource_".concat(String.valueOf(this.zzb)));
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0097, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        r10.zzd.zza(2);
        android.util.Log.w("GoogleTagManager", "Failed to read the resource from disk. The resource is inconsistent");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        r10.zzd.zza(2);
        android.util.Log.w("GoogleTagManager", "Failed to read the resource from disk");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00c1, code lost:
        android.util.Log.w("GoogleTagManager", "Error closing stream for reading resource from disk");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00c4, code lost:
        throw r3;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:24:0x0099, B:28:0x00a7] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:24:0x0099 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:28:0x00a7 */
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzf() {
        /*
            r10 = this;
            java.lang.String r0 = "Error closing stream for reading resource from disk"
            java.lang.String r1 = "GoogleTagManager"
            com.google.android.gms.tagmanager.zzdf r2 = r10.zzd
            if (r2 == 0) goto L_0x00d8
            com.google.android.gms.tagmanager.zzbf r2 = com.google.android.gms.tagmanager.zzdg.zzb
            java.lang.String r3 = "Attempting to load resource from disk"
            r2.zzd(r3)
            com.google.android.gms.tagmanager.zzdz r2 = com.google.android.gms.tagmanager.zzdz.zza()
            int r2 = r2.zze()
            r3 = 1
            r4 = 2
            if (r2 == r4) goto L_0x0026
            com.google.android.gms.tagmanager.zzdz r2 = com.google.android.gms.tagmanager.zzdz.zza()
            int r2 = r2.zze()
            r5 = 3
            if (r2 != r5) goto L_0x0036
        L_0x0026:
            java.lang.String r2 = r10.zzb
            com.google.android.gms.tagmanager.zzdz r5 = com.google.android.gms.tagmanager.zzdz.zza()
            java.lang.String r5 = r5.zzc()
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x00d2
        L_0x0036:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x00c5 }
            java.io.File r5 = r10.zze()     // Catch:{ FileNotFoundException -> 0x00c5 }
            r2.<init>(r5)     // Catch:{ FileNotFoundException -> 0x00c5 }
            com.google.android.gms.internal.gtm.zzwt r5 = com.google.android.gms.internal.gtm.zzwt.zza()     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            com.google.android.gms.internal.gtm.zzro r5 = com.google.android.gms.internal.gtm.zzro.zzg(r2, r5)     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            boolean r6 = r5.zzk()     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            if (r6 != 0) goto L_0x005c
            boolean r6 = r5.zzl()     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            if (r6 == 0) goto L_0x0054
            goto L_0x005c
        L_0x0054:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            java.lang.String r5 = "Resource and SupplementedResource are NULL."
            r3.<init>(r5)     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            throw r3     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
        L_0x005c:
            com.google.android.gms.tagmanager.zzdf r6 = r10.zzd     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            boolean r7 = r5.zzl()     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            if (r7 == 0) goto L_0x006f
            com.google.android.gms.internal.gtm.zzak r7 = r5.zzd()     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            com.google.android.gms.internal.gtm.zzxd r7 = r7.zzZ()     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            com.google.android.gms.internal.gtm.zzaj r7 = (com.google.android.gms.internal.gtm.zzaj) r7     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            goto L_0x0085
        L_0x006f:
            com.google.android.gms.internal.gtm.zzac r7 = r5.zzc()     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            com.google.android.gms.internal.gtm.zzaj r8 = com.google.android.gms.internal.gtm.zzak.zzd()     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            r8.zzc(r7)     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            r8.zza()     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            java.lang.String r7 = r7.zzn()     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            r8.zzb(r7)     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            r7 = r8
        L_0x0085:
            com.google.android.gms.tagmanager.zzad r6 = (com.google.android.gms.tagmanager.zzad) r6     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            com.google.android.gms.tagmanager.zzak r6 = r6.zza     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            com.google.android.gms.internal.gtm.zzxj r7 = r7.zzD()     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            com.google.android.gms.internal.gtm.zzak r7 = (com.google.android.gms.internal.gtm.zzak) r7     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            long r8 = r5.zza()     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            r6.zzu(r7, r8, r3)     // Catch:{ IOException -> 0x00a7, IllegalArgumentException -> 0x0099 }
            goto L_0x00a3
        L_0x0097:
            r3 = move-exception
            goto L_0x00bd
        L_0x0099:
            com.google.android.gms.tagmanager.zzdf r3 = r10.zzd     // Catch:{ all -> 0x0097 }
            r3.zza(r4)     // Catch:{ all -> 0x0097 }
            java.lang.String r3 = "Failed to read the resource from disk. The resource is inconsistent"
            android.util.Log.w(r1, r3)     // Catch:{ all -> 0x0097 }
        L_0x00a3:
            r2.close()     // Catch:{ IOException -> 0x00b2 }
            goto L_0x00b5
        L_0x00a7:
            com.google.android.gms.tagmanager.zzdf r3 = r10.zzd     // Catch:{ all -> 0x0097 }
            r3.zza(r4)     // Catch:{ all -> 0x0097 }
            java.lang.String r3 = "Failed to read the resource from disk"
            android.util.Log.w(r1, r3)     // Catch:{ all -> 0x0097 }
            goto L_0x00a3
        L_0x00b2:
            android.util.Log.w(r1, r0)
        L_0x00b5:
            com.google.android.gms.tagmanager.zzbf r0 = com.google.android.gms.tagmanager.zzdg.zzb
            java.lang.String r1 = "The Disk resource was successfully read."
            r0.zzd(r1)
            return
        L_0x00bd:
            r2.close()     // Catch:{ IOException -> 0x00c1 }
            goto L_0x00c4
        L_0x00c1:
            android.util.Log.w(r1, r0)
        L_0x00c4:
            throw r3
        L_0x00c5:
            com.google.android.gms.tagmanager.zzbf r0 = com.google.android.gms.tagmanager.zzdg.zzb
            java.lang.String r1 = "Failed to find the resource in the disk"
            r0.zza(r1)
            com.google.android.gms.tagmanager.zzdf r0 = r10.zzd
            r0.zza(r3)
            return
        L_0x00d2:
            com.google.android.gms.tagmanager.zzdf r0 = r10.zzd
            r0.zza(r3)
            return
        L_0x00d8:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Callback must be set before execute"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzel.zzf():void");
    }
}
