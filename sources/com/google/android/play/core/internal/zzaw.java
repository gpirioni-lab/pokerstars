package com.google.android.play.core.internal;

import android.content.Context;
import android.util.Log;
import com.google.android.play.core.splitcompat.SplitCompat;
import com.google.android.play.core.splitcompat.zze;
import com.google.android.play.core.splitcompat.zzr;
import com.google.android.play.core.splitinstall.zzf;
import com.google.android.play.core.splitinstall.zzh;
import java.util.List;
import java.util.concurrent.Executor;

public final class zzaw implements zzh {
    private final Context zza;
    private final zze zzb;
    /* access modifiers changed from: private */
    public final zzay zzc;
    private final Executor zzd;
    private final zzr zze;

    public zzaw(Context context, Executor executor, zzay zzay, zze zze2, zzr zzr, byte[] bArr) {
        this.zza = context;
        this.zzb = zze2;
        this.zzc = zzay;
        this.zzd = executor;
        this.zze = zzr;
    }

    static /* bridge */ /* synthetic */ void zzb(zzaw zzaw, List list, zzf zzf) {
        Integer zze2 = zzaw.zze(list);
        if (zze2 != null) {
            if (zze2.intValue() == 0) {
                zzf.zzc();
            } else {
                zzf.zzb(zze2.intValue());
            }
        }
    }

    static /* bridge */ /* synthetic */ void zzc(zzaw zzaw, zzf zzf) {
        try {
            if (!SplitCompat.zzd(zzce.zza(zzaw.zza))) {
                Log.e("SplitCompat", "Emulating splits failed.");
                zzf.zzb(-12);
                return;
            }
            Log.i("SplitCompat", "Splits installed.");
            zzf.zza();
        } catch (Exception e10) {
            Log.e("SplitCompat", "Error emulating splits.", e10);
            zzf.zzb(-12);
        }
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:40:0x00a2 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x00a7 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:78:0x0122 */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0125 A[Catch:{ all -> 0x001b, all -> 0x0122, Exception -> 0x0129 }] */
    @com.google.android.play.core.splitinstall.model.SplitInstallErrorCode
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Integer zze(java.util.List r15) {
        /*
            r14 = this;
            java.lang.String r0 = "SplitCompat"
            r1 = -13
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch:{ Exception -> 0x0129 }
            com.google.android.play.core.splitcompat.zze r3 = r14.zzb     // Catch:{ Exception -> 0x0129 }
            java.io.File r3 = r3.zzd()     // Catch:{ Exception -> 0x0129 }
            java.lang.String r4 = "rw"
            r2.<init>(r3, r4)     // Catch:{ Exception -> 0x0129 }
            java.nio.channels.FileChannel r2 = r2.getChannel()     // Catch:{ Exception -> 0x0129 }
            r3 = 0
            java.nio.channels.FileLock r4 = r2.tryLock()     // Catch:{ OverlappingFileLockException -> 0x001e }
            goto L_0x0020
        L_0x001b:
            r15 = move-exception
            goto L_0x011d
        L_0x001e:
            r4 = r3
        L_0x0020:
            if (r4 == 0) goto L_0x0123
            r3 = 0
            r5 = -11
            java.lang.String r6 = "Copying splits."
            android.util.Log.i(r0, r6)     // Catch:{ Exception -> 0x010d }
            java.util.Iterator r15 = r15.iterator()     // Catch:{ Exception -> 0x010d }
        L_0x002e:
            boolean r6 = r15.hasNext()     // Catch:{ Exception -> 0x010d }
            if (r6 == 0) goto L_0x00a8
            java.lang.Object r6 = r15.next()     // Catch:{ Exception -> 0x010d }
            android.content.Intent r6 = (android.content.Intent) r6     // Catch:{ Exception -> 0x010d }
            java.lang.String r7 = "split_id"
            java.lang.String r7 = r6.getStringExtra(r7)     // Catch:{ Exception -> 0x010d }
            android.content.Context r8 = r14.zza     // Catch:{ Exception -> 0x010d }
            android.content.ContentResolver r8 = r8.getContentResolver()     // Catch:{ Exception -> 0x010d }
            android.net.Uri r6 = r6.getData()     // Catch:{ Exception -> 0x010d }
            java.lang.String r9 = "r"
            android.content.res.AssetFileDescriptor r6 = r8.openAssetFileDescriptor(r6, r9)     // Catch:{ Exception -> 0x010d }
            com.google.android.play.core.splitcompat.zze r8 = r14.zzb     // Catch:{ Exception -> 0x010d }
            java.io.File r8 = r8.zze(r7)     // Catch:{ Exception -> 0x010d }
            boolean r9 = r8.exists()     // Catch:{ Exception -> 0x010d }
            if (r9 == 0) goto L_0x0069
            long r9 = r8.length()     // Catch:{ Exception -> 0x010d }
            long r11 = r6.getLength()     // Catch:{ Exception -> 0x010d }
            int r13 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r13 == 0) goto L_0x0069
            goto L_0x006f
        L_0x0069:
            boolean r9 = r8.exists()     // Catch:{ Exception -> 0x010d }
            if (r9 != 0) goto L_0x002e
        L_0x006f:
            com.google.android.play.core.splitcompat.zze r9 = r14.zzb     // Catch:{ Exception -> 0x010d }
            java.io.File r7 = r9.zzg(r7)     // Catch:{ Exception -> 0x010d }
            boolean r7 = r7.exists()     // Catch:{ Exception -> 0x010d }
            if (r7 != 0) goto L_0x002e
            java.io.BufferedInputStream r7 = new java.io.BufferedInputStream     // Catch:{ Exception -> 0x010d }
            java.io.FileInputStream r6 = r6.createInputStream()     // Catch:{ Exception -> 0x010d }
            r7.<init>(r6)     // Catch:{ Exception -> 0x010d }
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch:{ all -> 0x00a3 }
            r6.<init>(r8)     // Catch:{ all -> 0x00a3 }
            r8 = 4096(0x1000, float:5.74E-42)
            byte[] r8 = new byte[r8]     // Catch:{ all -> 0x009e }
        L_0x008d:
            int r9 = r7.read(r8)     // Catch:{ all -> 0x009e }
            if (r9 <= 0) goto L_0x0097
            r6.write(r8, r3, r9)     // Catch:{ all -> 0x009e }
            goto L_0x008d
        L_0x0097:
            r6.close()     // Catch:{ all -> 0x00a3 }
            r7.close()     // Catch:{ Exception -> 0x010d }
            goto L_0x002e
        L_0x009e:
            r15 = move-exception
            r6.close()     // Catch:{ all -> 0x00a2 }
        L_0x00a2:
            throw r15     // Catch:{ all -> 0x00a3 }
        L_0x00a3:
            r15 = move-exception
            r7.close()     // Catch:{ all -> 0x00a7 }
        L_0x00a7:
            throw r15     // Catch:{ Exception -> 0x010d }
        L_0x00a8:
            java.lang.String r15 = "Splits copied."
            android.util.Log.i(r0, r15)     // Catch:{ Exception -> 0x010d }
            com.google.android.play.core.splitcompat.zze r15 = r14.zzb     // Catch:{ IOException -> 0x0106 }
            java.io.File r15 = r15.zzb()     // Catch:{ IOException -> 0x0106 }
            java.io.File[] r15 = r15.listFiles()     // Catch:{ IOException -> 0x0106 }
            com.google.android.play.core.internal.zzay r6 = r14.zzc     // Catch:{ Exception -> 0x00fd }
            boolean r6 = r6.zzc(r15)     // Catch:{ Exception -> 0x00fd }
            if (r6 == 0) goto L_0x00f7
            com.google.android.play.core.internal.zzay r6 = r14.zzc     // Catch:{ Exception -> 0x00fd }
            boolean r15 = r6.zza(r15)     // Catch:{ Exception -> 0x00fd }
            if (r15 == 0) goto L_0x00f7
            com.google.android.play.core.splitcompat.zze r15 = r14.zzb     // Catch:{ IOException -> 0x00f0 }
            java.io.File r15 = r15.zzb()     // Catch:{ IOException -> 0x00f0 }
            java.io.File[] r15 = r15.listFiles()     // Catch:{ IOException -> 0x00f0 }
            java.util.Arrays.sort(r15)     // Catch:{ IOException -> 0x00f0 }
            int r5 = r15.length     // Catch:{ IOException -> 0x00f0 }
        L_0x00d5:
            int r5 = r5 + -1
            if (r5 < 0) goto L_0x00ea
            r6 = r15[r5]     // Catch:{ IOException -> 0x00f0 }
            com.google.android.play.core.splitcompat.zze.zzm(r6)     // Catch:{ IOException -> 0x00f0 }
            r6 = r15[r5]     // Catch:{ IOException -> 0x00f0 }
            com.google.android.play.core.splitcompat.zze r7 = r14.zzb     // Catch:{ IOException -> 0x00f0 }
            java.io.File r7 = r7.zzf(r6)     // Catch:{ IOException -> 0x00f0 }
            r6.renameTo(r7)     // Catch:{ IOException -> 0x00f0 }
            goto L_0x00d5
        L_0x00ea:
            java.lang.String r15 = "Splits verified."
            android.util.Log.i(r0, r15)     // Catch:{ all -> 0x001b }
            goto L_0x0115
        L_0x00f0:
            r15 = move-exception
            java.lang.String r3 = "Cannot write verified split."
            android.util.Log.e(r0, r3, r15)     // Catch:{ all -> 0x001b }
            goto L_0x0113
        L_0x00f7:
            java.lang.String r15 = "Split verification failed."
            android.util.Log.e(r0, r15)     // Catch:{ all -> 0x001b }
            goto L_0x0103
        L_0x00fd:
            r15 = move-exception
            java.lang.String r3 = "Error verifying splits."
            android.util.Log.e(r0, r3, r15)     // Catch:{ all -> 0x001b }
        L_0x0103:
            r3 = -11
            goto L_0x0115
        L_0x0106:
            r15 = move-exception
            java.lang.String r3 = "Cannot access directory for unverified splits."
            android.util.Log.e(r0, r3, r15)     // Catch:{ all -> 0x001b }
            goto L_0x0113
        L_0x010d:
            r15 = move-exception
            java.lang.String r3 = "Error copying splits."
            android.util.Log.e(r0, r3, r15)     // Catch:{ all -> 0x001b }
        L_0x0113:
            r3 = -13
        L_0x0115:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x001b }
            r4.release()     // Catch:{ all -> 0x001b }
            goto L_0x0123
        L_0x011d:
            if (r2 == 0) goto L_0x0122
            r2.close()     // Catch:{ all -> 0x0122 }
        L_0x0122:
            throw r15     // Catch:{ Exception -> 0x0129 }
        L_0x0123:
            if (r2 == 0) goto L_0x0128
            r2.close()     // Catch:{ Exception -> 0x0129 }
        L_0x0128:
            return r3
        L_0x0129:
            r15 = move-exception
            java.lang.String r2 = "Error locking files."
            android.util.Log.e(r0, r2, r15)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r1)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.core.internal.zzaw.zze(java.util.List):java.lang.Integer");
    }

    public final void zzd(List list, zzf zzf) {
        if (SplitCompat.zze()) {
            this.zzd.execute(new zzav(this, list, zzf));
            return;
        }
        throw new IllegalStateException("Ingestion should only be called in SplitCompat mode.");
    }
}
