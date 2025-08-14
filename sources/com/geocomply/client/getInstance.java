package com.geocomply.client;

import android.graphics.Color;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.geocomply.client.setUserPhoneNumber;
import java.util.Map;
import java.util.concurrent.ExecutorService;

public final class getInstance {
    private ExecutorService valueOf;
    private setUserPhoneNumber values;

    public getInstance(Handler handler) {
        this.values = new setUserPhoneNumber(handler);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void put() {
        /*
            r11 = this;
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.String r1 = ""
            java.lang.String r2 = "Execute PVS checking"
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x00bc }
            r5 = 0
            r4[r5] = r2     // Catch:{ all -> 0x00bc }
            int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x00bc }
            int r2 = r2 >> 16
            int r2 = 41 - r2
            int r6 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x00bc }
            int r6 = r6 >> 16
            int r6 = r6 + 10024
            r7 = 0
            float r8 = android.util.TypedValue.complexToFraction(r5, r7, r7)     // Catch:{ all -> 0x00bc }
            int r7 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            int r7 = 12278 - r7
            char r7 = (char) r7     // Catch:{ all -> 0x00bc }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r6, r7)     // Catch:{ all -> 0x00bc }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x00bc }
            java.lang.String r6 = "values"
            java.lang.Class[] r7 = new java.lang.Class[r3]     // Catch:{ all -> 0x00bc }
            r7[r5] = r0     // Catch:{ all -> 0x00bc }
            java.lang.reflect.Method r2 = r2.getMethod(r6, r7)     // Catch:{ all -> 0x00bc }
            r6 = 0
            r2.invoke(r6, r4)     // Catch:{ all -> 0x00bc }
            com.geocomply.client.setUserPhoneNumber r2 = r11.values     // Catch:{ Exception -> 0x0050 }
            r2.BuildConfig()     // Catch:{ Exception -> 0x0050 }
            java.util.concurrent.ExecutorService r2 = java.util.concurrent.Executors.newSingleThreadExecutor()     // Catch:{ Exception -> 0x0050 }
            r11.valueOf = r2     // Catch:{ Exception -> 0x0050 }
            com.geocomply.client.setUserPhoneNumber r4 = r11.values     // Catch:{ Exception -> 0x0050 }
            r2.execute(r4)     // Catch:{ Exception -> 0x0050 }
            java.util.concurrent.ExecutorService r2 = r11.valueOf     // Catch:{ Exception -> 0x0050 }
            r2.shutdown()     // Catch:{ Exception -> 0x0050 }
            return
        L_0x0050:
            r2 = move-exception
            java.lang.String r4 = "Error when start PVS checking: {0}"
            java.lang.Object[] r7 = new java.lang.Object[r3]
            java.lang.String r2 = r2.getMessage()
            r7[r5] = r2
            r2 = 2
            java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x00b3 }
            r8[r3] = r7     // Catch:{ all -> 0x00b3 }
            r8[r5] = r4     // Catch:{ all -> 0x00b3 }
            int r4 = android.text.TextUtils.indexOf(r1, r1, r5)     // Catch:{ all -> 0x00b3 }
            int r4 = r4 + 55
            int r7 = android.graphics.Color.red(r5)     // Catch:{ all -> 0x00b3 }
            int r7 = 10569 - r7
            r9 = 55034(0xd6fa, float:7.7119E-41)
            r10 = 48
            int r1 = android.text.TextUtils.lastIndexOf(r1, r10, r5, r5)     // Catch:{ all -> 0x00b3 }
            int r9 = r9 - r1
            char r1 = (char) r9     // Catch:{ all -> 0x00b3 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r4, r7, r1)     // Catch:{ all -> 0x00b3 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x00b3 }
            java.lang.String r4 = "valueOf"
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch:{ all -> 0x00b3 }
            r2[r5] = r0     // Catch:{ all -> 0x00b3 }
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            r2[r3] = r0     // Catch:{ all -> 0x00b3 }
            java.lang.reflect.Method r0 = r1.getMethod(r4, r2)     // Catch:{ all -> 0x00b3 }
            r0.invoke(r6, r8)     // Catch:{ all -> 0x00b3 }
            com.geocomply.internal.DisabledBluetoothException r0 = com.geocomply.internal.DisabledBluetoothException.UNKNOWN_ERROR
            com.geocomply.client.setUserPhoneNumber r1 = r11.values
            com.geocomply.client.setUserPhoneNumber$values r1 = r1.CancelReason()
            int r2 = r0.getCode()
            r1.values(r2)
            com.geocomply.client.setUserPhoneNumber r1 = r11.values
            int r2 = r0.getCode()
            java.lang.String r0 = r0.CancelReason()
            com.geocomply.internal.EncryptRequestException r3 = com.geocomply.internal.EncryptRequestException.NO_SUB_ERROR
            java.lang.String r3 = r3.BuildConfig()
            r1.values(r2, r0, r3)
            return
        L_0x00b3:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x00bb
            throw r1
        L_0x00bb:
            throw r0
        L_0x00bc:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x00c4
            throw r1
        L_0x00c4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.getInstance.put():void");
    }

    public final void BuildConfig() {
        try {
            ((Class) getCode.CancelReason(-16777175 - Color.rgb(0, 0, 0), TextUtils.lastIndexOf("", '0', 0, 0) + 10025, (char) (Process.getGidForName("") + 12279))).getMethod("values", new Class[]{String.class}).invoke((Object) null, new Object[]{"PVS start checking"});
            this.values.CancelReason$33398682((Object) null);
            put();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public final boolean CancelReason() {
        return this.values.ClientDeviceConfigListenerNotFoundException();
    }

    public final void CancelReason$33398682(Object obj) {
        try {
            ((Class) getCode.CancelReason((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 40, TextUtils.getOffsetBefore("", 0) + 10024, (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 12278))).getMethod("values", new Class[]{String.class}).invoke((Object) null, new Object[]{"PVS start checking with license"});
            this.values.CancelReason$33398682(obj);
            put();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public final void ClientDeviceConfigListenerNotFoundException() {
        this.values.getCode();
    }

    public final Map<String, Map<String, Object>> CustomFields() {
        return this.values.fromCode();
    }

    public final void getCode(setUserPhoneNumber.values values2) {
        this.values.values(values2);
    }

    public final boolean valueOf() {
        return this.values.put();
    }

    public final int values() {
        return this.values.valueOf();
    }

    public final boolean getCode() {
        return this.values.values();
    }

    public final void valueOf(String str) {
        this.values.CancelReason(str);
    }
}
