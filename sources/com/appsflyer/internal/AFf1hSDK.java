package com.appsflyer.internal;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.appsflyer.AFLogger;

@RequiresApi
public final class AFf1hSDK extends AFf1jSDK {
    private final AFc1ySDK AFInAppEventType;
    final ProviderInfo AFKeystoreWrapper;

    public AFf1hSDK(ProviderInfo providerInfo, Runnable runnable, AFc1ySDK aFc1ySDK) {
        super("af_referrer", providerInfo.authority, runnable);
        this.AFInAppEventType = aFc1ySDK;
        this.AFKeystoreWrapper = providerInfo;
    }

    @VisibleForTesting
    @Nullable
    public static ContentProviderClient AFKeystoreWrapper(Context context, Uri uri) {
        try {
            return context.getContentResolver().acquireUnstableContentProviderClient(uri);
        } catch (SecurityException e10) {
            AFLogger.afErrorLog("[Preinstall]: Failed to acquire unstable content providerClient due to SecurityException", e10, false);
            return null;
        } catch (Throwable th2) {
            AFLogger.afErrorLog("[Preinstall]: Failed to acquire unstable content providerClient due to unexpected throwable", th2, false);
            return null;
        }
    }

    public final void valueOf(final Context context) {
        this.AFInAppEventType.AFInAppEventType().execute(new Runnable() {
            /* JADX WARNING: Removed duplicated region for block: B:40:0x00a4  */
            /* JADX WARNING: Removed duplicated region for block: B:51:0x00e7  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void run() {
                /*
                    r9 = this;
                    com.appsflyer.internal.AFf1hSDK r0 = com.appsflyer.internal.AFf1hSDK.this
                    long r1 = java.lang.System.currentTimeMillis()
                    r0.AFLogger = r1
                    com.appsflyer.internal.AFf1jSDK$AFa1vSDK r1 = com.appsflyer.internal.AFf1jSDK.AFa1vSDK.STARTED
                    r0.afDebugLog = r1
                    com.appsflyer.internal.AFf1jSDK$3 r1 = new com.appsflyer.internal.AFf1jSDK$3
                    r1.<init>()
                    r0.addObserver(r1)
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "content://"
                    r0.<init>(r1)
                    com.appsflyer.internal.AFf1hSDK r1 = com.appsflyer.internal.AFf1hSDK.this
                    android.content.pm.ProviderInfo r1 = r1.AFKeystoreWrapper
                    java.lang.String r1 = r1.authority
                    r0.append(r1)
                    java.lang.String r1 = "/transaction_id"
                    r0.append(r1)
                    java.lang.String r0 = r0.toString()
                    android.net.Uri r2 = android.net.Uri.parse(r0)
                    android.content.Context r0 = r2
                    android.content.ContentProviderClient r0 = com.appsflyer.internal.AFf1hSDK.AFKeystoreWrapper(r0, r2)
                    if (r0 == 0) goto L_0x009f
                    r3 = 0
                    r7 = 0
                    r8 = 24
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ DeadObjectException -> 0x0080, RemoteException -> 0x0072, all -> 0x0064 }
                    java.lang.String r4 = "app_id="
                    r1.<init>(r4)     // Catch:{ DeadObjectException -> 0x0080, RemoteException -> 0x0072, all -> 0x0064 }
                    android.content.Context r4 = r2     // Catch:{ DeadObjectException -> 0x0080, RemoteException -> 0x0072, all -> 0x0064 }
                    java.lang.String r4 = r4.getPackageName()     // Catch:{ DeadObjectException -> 0x0080, RemoteException -> 0x0072, all -> 0x0064 }
                    r1.append(r4)     // Catch:{ DeadObjectException -> 0x0080, RemoteException -> 0x0072, all -> 0x0064 }
                    java.lang.String r4 = r1.toString()     // Catch:{ DeadObjectException -> 0x0080, RemoteException -> 0x0072, all -> 0x0064 }
                    r5 = 0
                    r6 = 0
                    r1 = r0
                    android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6)     // Catch:{ DeadObjectException -> 0x0080, RemoteException -> 0x0072, all -> 0x0064 }
                    int r2 = android.os.Build.VERSION.SDK_INT
                    if (r2 < r8) goto L_0x0060
                    r0.close()
                    goto L_0x00a0
                L_0x0060:
                    r0.release()
                    goto L_0x00a0
                L_0x0064:
                    r1 = move-exception
                    java.lang.String r2 = "[Preinstall]: Error to get data from providerClient "
                    com.appsflyer.AFLogger.afErrorLog(r2, r1, r7)     // Catch:{ all -> 0x0092 }
                    int r1 = android.os.Build.VERSION.SDK_INT
                    if (r1 < r8) goto L_0x008e
                    r0.close()
                    goto L_0x009f
                L_0x0072:
                    r1 = move-exception
                    java.lang.String r2 = "[Preinstall]: Failed to query unstable content providerClient"
                    com.appsflyer.AFLogger.afErrorLog(r2, r1, r7)     // Catch:{ all -> 0x0092 }
                    int r1 = android.os.Build.VERSION.SDK_INT
                    if (r1 < r8) goto L_0x008e
                    r0.close()
                    goto L_0x009f
                L_0x0080:
                    r1 = move-exception
                    java.lang.String r2 = "[Preinstall]: Failed to acquire unstable content providerClient"
                    com.appsflyer.AFLogger.afErrorLog(r2, r1, r7)     // Catch:{ all -> 0x0092 }
                    int r1 = android.os.Build.VERSION.SDK_INT
                    if (r1 < r8) goto L_0x008e
                    r0.close()
                    goto L_0x009f
                L_0x008e:
                    r0.release()
                    goto L_0x009f
                L_0x0092:
                    r1 = move-exception
                    int r2 = android.os.Build.VERSION.SDK_INT
                    if (r2 < r8) goto L_0x009b
                    r0.close()
                    goto L_0x009e
                L_0x009b:
                    r0.release()
                L_0x009e:
                    throw r1
                L_0x009f:
                    r1 = 0
                L_0x00a0:
                    java.lang.String r0 = "response"
                    if (r1 == 0) goto L_0x00e7
                    java.lang.String r2 = "transaction_id"
                    int r2 = r1.getColumnIndex(r2)
                    r3 = -1
                    if (r2 != r3) goto L_0x00bc
                    java.lang.String r2 = "[Preinstall]: Wrong column name"
                    com.appsflyer.AFLogger.afWarnLog(r2)
                    com.appsflyer.internal.AFf1hSDK r2 = com.appsflyer.internal.AFf1hSDK.this
                    java.util.Map<java.lang.String, java.lang.Object> r2 = r2.valueOf
                    java.lang.String r3 = "FEATURE_NOT_SUPPORTED"
                    r2.put(r0, r3)
                    goto L_0x00e3
                L_0x00bc:
                    com.appsflyer.internal.AFf1hSDK r3 = com.appsflyer.internal.AFf1hSDK.this
                    java.util.Map<java.lang.String, java.lang.Object> r3 = r3.valueOf
                    java.lang.String r4 = "OK"
                    r3.put(r0, r4)
                    boolean r0 = r1.moveToFirst()
                    if (r0 == 0) goto L_0x00e3
                    java.lang.String r0 = r1.getString(r2)
                    r1.close()
                    if (r0 == 0) goto L_0x00e3
                    boolean r2 = r0.isEmpty()
                    if (r2 != 0) goto L_0x00e3
                    com.appsflyer.internal.AFf1hSDK r2 = com.appsflyer.internal.AFf1hSDK.this
                    java.util.Map<java.lang.String, java.lang.Object> r2 = r2.valueOf
                    java.lang.String r3 = "referrer"
                    r2.put(r3, r0)
                L_0x00e3:
                    r1.close()
                    goto L_0x00f5
                L_0x00e7:
                    java.lang.String r1 = "[Preinstall]: ContentProvider query failed, got null Cursor"
                    com.appsflyer.AFLogger.afWarnLog(r1)
                    com.appsflyer.internal.AFf1hSDK r1 = com.appsflyer.internal.AFf1hSDK.this
                    java.util.Map<java.lang.String, java.lang.Object> r1 = r1.valueOf
                    java.lang.String r2 = "SERVICE_UNAVAILABLE"
                    r1.put(r0, r2)
                L_0x00f5:
                    com.appsflyer.internal.AFf1hSDK r0 = com.appsflyer.internal.AFf1hSDK.this
                    java.util.Map<java.lang.String, java.lang.Object> r1 = r0.valueOf
                    android.content.Context r2 = r2
                    android.content.pm.ProviderInfo r0 = r0.AFKeystoreWrapper
                    java.lang.String r0 = r0.packageName
                    long r2 = com.appsflyer.internal.AFa1fSDK.AFInAppEventParameterName((android.content.Context) r2, (java.lang.String) r0)
                    java.lang.Long r0 = java.lang.Long.valueOf(r2)
                    java.lang.String r2 = "api_ver"
                    r1.put(r2, r0)
                    com.appsflyer.internal.AFf1hSDK r0 = com.appsflyer.internal.AFf1hSDK.this
                    java.util.Map<java.lang.String, java.lang.Object> r1 = r0.valueOf
                    android.content.Context r2 = r2
                    android.content.pm.ProviderInfo r0 = r0.AFKeystoreWrapper
                    java.lang.String r0 = r0.packageName
                    java.lang.String r0 = com.appsflyer.internal.AFa1fSDK.AFKeystoreWrapper((android.content.Context) r2, (java.lang.String) r0)
                    java.lang.String r2 = "api_ver_name"
                    r1.put(r2, r0)
                    com.appsflyer.internal.AFf1hSDK r0 = com.appsflyer.internal.AFf1hSDK.this
                    r0.AFKeystoreWrapper()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFf1hSDK.AnonymousClass4.run():void");
            }
        });
    }
}
