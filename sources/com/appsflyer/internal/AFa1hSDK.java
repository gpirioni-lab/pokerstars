package com.appsflyer.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Deprecated
public final class AFa1hSDK implements AFa1cSDK {
    private final AFc1zSDK values;

    static final class AFa1wSDK implements IInterface {
        private final IBinder AFInAppEventType;

        AFa1wSDK(IBinder iBinder) {
            this.AFInAppEventType = iBinder;
        }

        public final String AFInAppEventType() throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.AFInAppEventType.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        public final IBinder asBinder() {
            return this.AFInAppEventType;
        }

        /* access modifiers changed from: package-private */
        public final boolean valueOf() throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                boolean z10 = true;
                obtain.writeInt(1);
                this.AFInAppEventType.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                if (obtain2.readInt() == 0) {
                    z10 = false;
                }
                return z10;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    static final class AFa1xSDK {
        private final boolean AFInAppEventParameterName;
        final String values;

        AFa1xSDK(String str, boolean z10) {
            this.values = str;
            this.AFInAppEventParameterName = z10;
        }

        /* access modifiers changed from: package-private */
        public final boolean AFKeystoreWrapper() {
            return this.AFInAppEventParameterName;
        }
    }

    AFa1hSDK() {
    }

    public AFa1hSDK(AFc1zSDK aFc1zSDK) {
        this.values = aFc1zSDK;
    }

    static AFa1xSDK AFInAppEventType(Context context) throws Exception {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            AFa1ySDK aFa1ySDK = new AFa1ySDK((byte) 0);
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            try {
                if (!context.bindService(intent, aFa1ySDK, 1)) {
                    context.unbindService(aFa1ySDK);
                    throw new IOException("Google Play connection failed");
                } else if (!aFa1ySDK.AFInAppEventType) {
                    aFa1ySDK.AFInAppEventType = true;
                    IBinder poll = aFa1ySDK.valueOf.poll(10, TimeUnit.SECONDS);
                    if (poll != null) {
                        AFa1wSDK aFa1wSDK = new AFa1wSDK(poll);
                        return new AFa1xSDK(aFa1wSDK.AFInAppEventType(), aFa1wSDK.valueOf());
                    }
                    throw new TimeoutException("Timed out waiting for the service connection");
                } else {
                    throw new IllegalStateException("Cannot call get on this connection more than once");
                }
            } finally {
                context.unbindService(aFa1ySDK);
            }
        } else {
            throw new IllegalStateException("Cannot be called from the main thread");
        }
    }

    public final void AFInAppEventParameterName() {
        try {
            if (!new File(this.values.values.getFilesDir(), "AFRequestCache").exists()) {
                new File(this.values.values.getFilesDir(), "AFRequestCache").mkdir();
            }
        } catch (Exception e10) {
            AFLogger.afErrorLog("CACHE: Could not create cache directory", e10);
        }
    }

    @NonNull
    public final List<AFa1uSDK> AFKeystoreWrapper() {
        ArrayList arrayList = new ArrayList();
        try {
            File file = new File(this.values.values.getFilesDir(), "AFRequestCache");
            if (!file.exists()) {
                file.mkdir();
            }
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return arrayList;
            }
            for (File file2 : listFiles) {
                StringBuilder sb2 = new StringBuilder("CACHE: Found cached request");
                sb2.append(file2.getName());
                AFLogger.afInfoLog(sb2.toString());
                arrayList.add(AFInAppEventType(file2));
            }
            return arrayList;
        } catch (Exception e10) {
            AFLogger.afErrorLog("CACHE: Could not get cached requests", e10);
        }
    }

    public final boolean valueOf(String str) {
        File file = new File(new File(this.values.values.getFilesDir(), "AFRequestCache"), str);
        StringBuilder sb2 = new StringBuilder("CACHE: Deleting ");
        sb2.append(str);
        sb2.append(" from cache");
        AFLogger.afInfoLog(sb2.toString());
        if (!file.exists()) {
            return true;
        }
        try {
            return file.delete();
        } catch (Exception e10) {
            StringBuilder sb3 = new StringBuilder("CACHE: Could not delete ");
            sb3.append(str);
            sb3.append(" from cache");
            AFLogger.afErrorLog(sb3.toString(), e10);
            return false;
        }
    }

    public final void values() {
        try {
            File file = new File(this.values.values.getFilesDir(), "AFRequestCache");
            if (!file.exists()) {
                file.mkdir();
                return;
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    StringBuilder sb2 = new StringBuilder("CACHE: Found cached request");
                    sb2.append(file2.getName());
                    AFLogger.afInfoLog(sb2.toString());
                    StringBuilder sb3 = new StringBuilder("CACHE: Deleting ");
                    sb3.append(file2.getName());
                    sb3.append(" from cache");
                    AFLogger.afInfoLog(sb3.toString());
                    file2.delete();
                }
            }
        } catch (Exception e10) {
            AFLogger.afErrorLog("CACHE: Could not cache request", e10);
        }
    }

    static final class AFa1ySDK implements ServiceConnection {
        boolean AFInAppEventType;
        final LinkedBlockingQueue<IBinder> valueOf;

        private AFa1ySDK() {
            this.valueOf = new LinkedBlockingQueue<>(1);
            this.AFInAppEventType = false;
        }

        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.valueOf.put(iBinder);
            } catch (InterruptedException e10) {
                AFLogger.afErrorLogForExcManagerOnly("onServiceConnected Interrupted", e10);
            }
        }

        public final void onServiceDisconnected(ComponentName componentName) {
        }

        /* synthetic */ AFa1ySDK(byte b10) {
            this();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00d9 A[SYNTHETIC, Splitter:B:32:0x00d9] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00e6 A[SYNTHETIC, Splitter:B:40:0x00e6] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String AFInAppEventType(com.appsflyer.internal.AFa1uSDK r8) {
        /*
            r7 = this;
            java.lang.String r0 = "AFRequestCache"
            java.lang.String r1 = "could not close cache writer"
            r2 = 0
            java.io.File r3 = new java.io.File     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            com.appsflyer.internal.AFc1zSDK r4 = r7.values     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            android.content.Context r4 = r4.values     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            java.io.File r4 = r4.getFilesDir()     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            r3.<init>(r4, r0)     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            boolean r4 = r3.exists()     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            if (r4 != 0) goto L_0x001c
            r3.mkdir()     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            return r2
        L_0x001c:
            java.io.File[] r3 = r3.listFiles()     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            if (r3 == 0) goto L_0x002d
            int r3 = r3.length     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            r4 = 40
            if (r3 <= r4) goto L_0x002d
            java.lang.String r8 = "CACHE: reached cache limit, not caching request"
            com.appsflyer.AFLogger.afInfoLog(r8)     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            return r2
        L_0x002d:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            java.lang.String r4 = "CACHE: caching request with URL: "
            r3.<init>(r4)     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            java.lang.String r4 = r8.values     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            r3.append(r4)     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            com.appsflyer.AFLogger.afInfoLog(r3)     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            java.lang.String r3 = java.lang.Long.toString(r3)     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            java.io.File r4 = new java.io.File     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            java.io.File r5 = new java.io.File     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            com.appsflyer.internal.AFc1zSDK r6 = r7.values     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            android.content.Context r6 = r6.values     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            java.io.File r6 = r6.getFilesDir()     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            r5.<init>(r6, r0)     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            r4.<init>(r5, r3)     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            r4.createNewFile()     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            java.io.OutputStreamWriter r0 = new java.io.OutputStreamWriter     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            java.lang.String r4 = r4.getPath()     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            r6 = 1
            r5.<init>(r4, r6)     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            java.nio.charset.Charset r4 = java.nio.charset.Charset.defaultCharset()     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            r0.<init>(r5, r4)     // Catch:{ Exception -> 0x00d0, all -> 0x00ce }
            java.lang.String r4 = "version="
            r0.write(r4)     // Catch:{ Exception -> 0x00cc }
            java.lang.String r4 = r8.AFInAppEventParameterName     // Catch:{ Exception -> 0x00cc }
            r0.write(r4)     // Catch:{ Exception -> 0x00cc }
            r4 = 10
            r0.write(r4)     // Catch:{ Exception -> 0x00cc }
            java.lang.String r5 = "url="
            r0.write(r5)     // Catch:{ Exception -> 0x00cc }
            java.lang.String r5 = r8.values     // Catch:{ Exception -> 0x00cc }
            r0.write(r5)     // Catch:{ Exception -> 0x00cc }
            r0.write(r4)     // Catch:{ Exception -> 0x00cc }
            java.lang.String r5 = "data="
            r0.write(r5)     // Catch:{ Exception -> 0x00cc }
            byte[] r5 = r8.AFKeystoreWrapper()     // Catch:{ Exception -> 0x00cc }
            r6 = 2
            java.lang.String r5 = android.util.Base64.encodeToString(r5, r6)     // Catch:{ Exception -> 0x00cc }
            r0.write(r5)     // Catch:{ Exception -> 0x00cc }
            r0.write(r4)     // Catch:{ Exception -> 0x00cc }
            com.appsflyer.internal.AFd1tSDK r8 = r8.valueOf     // Catch:{ Exception -> 0x00cc }
            if (r8 == 0) goto L_0x00b3
            java.lang.String r5 = "type="
            r0.write(r5)     // Catch:{ Exception -> 0x00cc }
            java.lang.String r8 = r8.name()     // Catch:{ Exception -> 0x00cc }
            r0.write(r8)     // Catch:{ Exception -> 0x00cc }
            r0.write(r4)     // Catch:{ Exception -> 0x00cc }
        L_0x00b3:
            r0.flush()     // Catch:{ Exception -> 0x00cc }
            java.lang.String r8 = "CACHE: done, cacheKey: "
            java.lang.String r4 = java.lang.String.valueOf(r3)     // Catch:{ Exception -> 0x00cc }
            java.lang.String r8 = r8.concat(r4)     // Catch:{ Exception -> 0x00cc }
            com.appsflyer.AFLogger.afInfoLog(r8)     // Catch:{ Exception -> 0x00cc }
            r0.close()     // Catch:{ IOException -> 0x00c7 }
            goto L_0x00cb
        L_0x00c7:
            r8 = move-exception
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r1, r8)
        L_0x00cb:
            return r3
        L_0x00cc:
            r8 = move-exception
            goto L_0x00d2
        L_0x00ce:
            r8 = move-exception
            goto L_0x00e4
        L_0x00d0:
            r8 = move-exception
            r0 = r2
        L_0x00d2:
            java.lang.String r3 = "CACHE: Could not cache request"
            com.appsflyer.AFLogger.afErrorLog(r3, r8)     // Catch:{ all -> 0x00e2 }
            if (r0 == 0) goto L_0x00e1
            r0.close()     // Catch:{ IOException -> 0x00dd }
            goto L_0x00e1
        L_0x00dd:
            r8 = move-exception
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r1, r8)
        L_0x00e1:
            return r2
        L_0x00e2:
            r8 = move-exception
            r2 = r0
        L_0x00e4:
            if (r2 == 0) goto L_0x00ee
            r2.close()     // Catch:{ IOException -> 0x00ea }
            goto L_0x00ee
        L_0x00ea:
            r0 = move-exception
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r1, r0)
        L_0x00ee:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1hSDK.AFInAppEventType(com.appsflyer.internal.AFa1uSDK):java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x003c A[SYNTHETIC, Splitter:B:18:0x003c] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0049 A[SYNTHETIC, Splitter:B:26:0x0049] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.appsflyer.internal.AFa1uSDK AFInAppEventType(java.io.File r5) {
        /*
            java.lang.String r0 = "could not close load reader"
            r1 = 0
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch:{ Exception -> 0x0033, all -> 0x0031 }
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0033, all -> 0x0031 }
            r3.<init>(r5)     // Catch:{ Exception -> 0x0033, all -> 0x0031 }
            java.nio.charset.Charset r4 = java.nio.charset.Charset.defaultCharset()     // Catch:{ Exception -> 0x0033, all -> 0x0031 }
            r2.<init>(r3, r4)     // Catch:{ Exception -> 0x0033, all -> 0x0031 }
            long r3 = r5.length()     // Catch:{ Exception -> 0x002f }
            int r4 = (int) r3     // Catch:{ Exception -> 0x002f }
            char[] r3 = new char[r4]     // Catch:{ Exception -> 0x002f }
            r2.read(r3)     // Catch:{ Exception -> 0x002f }
            com.appsflyer.internal.AFa1uSDK r4 = new com.appsflyer.internal.AFa1uSDK     // Catch:{ Exception -> 0x002f }
            r4.<init>(r3)     // Catch:{ Exception -> 0x002f }
            java.lang.String r5 = r5.getName()     // Catch:{ Exception -> 0x002f }
            r4.AFKeystoreWrapper = r5     // Catch:{ Exception -> 0x002f }
            r2.close()     // Catch:{ IOException -> 0x002a }
            goto L_0x002e
        L_0x002a:
            r5 = move-exception
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r0, r5)
        L_0x002e:
            return r4
        L_0x002f:
            r5 = move-exception
            goto L_0x0035
        L_0x0031:
            r5 = move-exception
            goto L_0x0047
        L_0x0033:
            r5 = move-exception
            r2 = r1
        L_0x0035:
            java.lang.String r3 = "error while loading request from cache"
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r3, r5)     // Catch:{ all -> 0x0045 }
            if (r2 == 0) goto L_0x0044
            r2.close()     // Catch:{ IOException -> 0x0040 }
            goto L_0x0044
        L_0x0040:
            r5 = move-exception
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r0, r5)
        L_0x0044:
            return r1
        L_0x0045:
            r5 = move-exception
            r1 = r2
        L_0x0047:
            if (r1 == 0) goto L_0x0051
            r1.close()     // Catch:{ IOException -> 0x004d }
            goto L_0x0051
        L_0x004d:
            r1 = move-exception
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r0, r1)
        L_0x0051:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1hSDK.AFInAppEventType(java.io.File):com.appsflyer.internal.AFa1uSDK");
    }
}
