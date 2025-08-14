package com.geocomply.internal;

import androidx.annotation.NonNull;
import com.geocomply.workmanager.datatypes.WorkInfo;
import java.util.LinkedList;
import java.util.UUID;

public abstract class RequestGeolocationByCarbonAPIWorker implements Runnable {
    public static RequestGeolocationByCarbonAPIWorker BuildConfig(@NonNull final String str, @NonNull final onBind onbind) {
        return new RequestGeolocationByCarbonAPIWorker() {
            /* access modifiers changed from: package-private */
            public final void getCode() {
                for (String values : onBind.this.getCode().getMessage(str)) {
                    RequestGeolocationByCarbonAPIWorker.values(onBind.this, values);
                }
            }
        };
    }

    public static RequestGeolocationByCarbonAPIWorker CancelReason(@NonNull final UUID uuid, @NonNull final onBind onbind) {
        return new RequestGeolocationByCarbonAPIWorker() {
            /* access modifiers changed from: package-private */
            public final void getCode() {
                RequestGeolocationByCarbonAPIWorker.values(onBind.this, uuid.toString());
            }
        };
    }

    static void values(@NonNull onBind onbind, @NonNull String str) {
        onCreate code = onbind.getCode();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            WorkInfo.State BuildConfig = code.BuildConfig(str2);
            if (BuildConfig != null && !BuildConfig.isFinished()) {
                code.BuildConfig(WorkInfo.State.CANCELLED, str2);
            }
            linkedList.addAll(code.valueOf(str2));
        }
        onbind.BuildConfig().BuildConfig(str);
    }

    /* access modifiers changed from: package-private */
    public abstract void getCode();

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r12 = this;
            r12.getCode()     // Catch:{ all -> 0x0004 }
            return
        L_0x0004:
            r0 = move-exception
            java.lang.String r1 = "An error occurred while CancelWorkRunnable. Details: {0}."
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.String r4 = r0.getMessage()
            r5 = 0
            r3[r5] = r4
            r4 = 3
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x0058 }
            r7 = 2
            r6[r7] = r3     // Catch:{ all -> 0x0058 }
            r6[r2] = r1     // Catch:{ all -> 0x0058 }
            r6[r5] = r0     // Catch:{ all -> 0x0058 }
            int r1 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0058 }
            int r1 = r1 >> 16
            int r1 = 41 - r1
            long r8 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0058 }
            r10 = 0
            int r3 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            int r3 = 10025 - r3
            int r8 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0058 }
            int r8 = r8 >> 24
            int r8 = r8 + 12278
            char r8 = (char) r8     // Catch:{ all -> 0x0058 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r3, r8)     // Catch:{ all -> 0x0058 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0058 }
            java.lang.String r3 = "values"
            java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch:{ all -> 0x0058 }
            java.lang.Class<java.lang.Throwable> r8 = java.lang.Throwable.class
            r4[r5] = r8     // Catch:{ all -> 0x0058 }
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r4[r2] = r5     // Catch:{ all -> 0x0058 }
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            r4[r7] = r2     // Catch:{ all -> 0x0058 }
            java.lang.reflect.Method r1 = r1.getMethod(r3, r4)     // Catch:{ all -> 0x0058 }
            r2 = 0
            r1.invoke(r2, r6)     // Catch:{ all -> 0x0058 }
            r0.printStackTrace()
            return
        L_0x0058:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0060
            throw r1
        L_0x0060:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.RequestGeolocationByCarbonAPIWorker.run():void");
    }

    public static RequestGeolocationByCarbonAPIWorker CancelReason(@NonNull final onBind onbind) {
        return new RequestGeolocationByCarbonAPIWorker() {
            /* access modifiers changed from: package-private */
            public final void getCode() {
                for (String values : onBind.this.getCode().getCode()) {
                    RequestGeolocationByCarbonAPIWorker.values(onBind.this, values);
                }
            }
        };
    }

    public static RequestGeolocationByCarbonAPIWorker values(@NonNull final String str, @NonNull final onBind onbind) {
        return new RequestGeolocationByCarbonAPIWorker() {
            /* access modifiers changed from: package-private */
            public final void getCode() {
                for (String values : onBind.this.getCode().CustomFields(str)) {
                    RequestGeolocationByCarbonAPIWorker.values(onBind.this, values);
                }
            }
        };
    }
}
