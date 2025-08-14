package com.geocomply.client;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GeoComplyClientBroadcastReceiver extends BroadcastReceiver {
    private static long BuildConfig = 9117545760794736841L;
    private static int valueOf = 0;
    private static int values = 1;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void CancelReason(java.lang.String r7, int r8, java.lang.Object[] r9) {
        /*
            if (r7 == 0) goto L_0x0006
            char[] r7 = r7.toCharArray()
        L_0x0006:
            char[] r7 = (char[]) r7
            java.lang.Object r0 = com.geocomply.internal.setInitialDelay.BuildConfig
            monitor-enter(r0)
            com.geocomply.internal.setInitialDelay.getCode = r8     // Catch:{ all -> 0x0037 }
            int r8 = r7.length     // Catch:{ all -> 0x0037 }
            char[] r8 = new char[r8]     // Catch:{ all -> 0x0037 }
            r1 = 0
            com.geocomply.internal.setInitialDelay.values = r1     // Catch:{ all -> 0x0037 }
        L_0x0013:
            int r2 = com.geocomply.internal.setInitialDelay.values     // Catch:{ all -> 0x0037 }
            int r3 = r7.length     // Catch:{ all -> 0x0037 }
            if (r2 >= r3) goto L_0x002e
            char r3 = r7[r2]     // Catch:{ all -> 0x0037 }
            int r4 = com.geocomply.internal.setInitialDelay.getCode     // Catch:{ all -> 0x0037 }
            int r4 = r4 * r2
            r3 = r3 ^ r4
            long r3 = (long) r3     // Catch:{ all -> 0x0037 }
            long r5 = BuildConfig     // Catch:{ all -> 0x0037 }
            long r3 = r3 ^ r5
            int r4 = (int) r3     // Catch:{ all -> 0x0037 }
            char r3 = (char) r4     // Catch:{ all -> 0x0037 }
            r8[r2] = r3     // Catch:{ all -> 0x0037 }
            int r2 = com.geocomply.internal.setInitialDelay.values     // Catch:{ all -> 0x0037 }
            int r2 = r2 + 1
            com.geocomply.internal.setInitialDelay.values = r2     // Catch:{ all -> 0x0037 }
            goto L_0x0013
        L_0x002e:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x0037 }
            r7.<init>(r8)     // Catch:{ all -> 0x0037 }
            monitor-exit(r0)     // Catch:{ all -> 0x0037 }
            r9[r1] = r7
            return
        L_0x0037:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.GeoComplyClientBroadcastReceiver.CancelReason(java.lang.String, int, java.lang.Object[]):void");
    }

    public void onReceive(Context context, Intent intent) {
        boolean z10;
        boolean z11;
        char c10;
        Throwable cause;
        Throwable cause2;
        boolean z12;
        Throwable cause3;
        char c11;
        String str;
        Class<String> cls = String.class;
        GeofencingEvent fromIntent = GeofencingEvent.fromIntent(intent);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getPackageName());
        sb2.append("_");
        boolean z13 = true;
        Object[] objArr = new Object[1];
        CancelReason("죷顥槓㥙ળ?ꮗ笏䭷᳼뷗贱度⸉ﾐ켌", 12401 - (Process.myPid() >> 22), objArr);
        sb2.append(((String) objArr[0]).intern());
        String obj = sb2.toString();
        if (fromIntent.hasError()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            int i10 = values + 1;
            valueOf = i10 % 128;
            int i11 = i10 % 2;
            switch (fromIntent.getErrorCode()) {
                case 1000:
                    str = "GEOFENCE_NOT_AVAILABLE";
                    break;
                case 1001:
                    str = "GEOFENCE_TOO_MANY_GEOFENCES";
                    break;
                case 1002:
                    str = "GEOFENCE_TOO_MANY_PENDING_INTENTS";
                    break;
                default:
                    str = "UNKNOWN_GEOFENCE_ERROR";
                    break;
            }
            try {
                ((Class) getCode.CancelReason(TextUtils.indexOf("", '0') + 42, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 10024, (char) (TextUtils.indexOf("", "") + 12278))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{"Geofence error - ".concat(str)});
            } catch (Throwable th2) {
                Throwable cause4 = th2.getCause();
                if (cause4 != null) {
                    throw cause4;
                }
                throw th2;
            }
        } else {
            int geofenceTransition = fromIntent.getGeofenceTransition();
            if (geofenceTransition != 1) {
                int i12 = valueOf + 91;
                values = i12 % 128;
                int i13 = i12 % 2;
                if (geofenceTransition != 2) {
                    try {
                        ((Class) getCode.CancelReason((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 40, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 10024, (char) (View.combineMeasuredStates(0, 0) + 12278))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{"Geofence transition invalid type: ".concat(String.valueOf(geofenceTransition))});
                        return;
                    } catch (Throwable th3) {
                        Throwable cause5 = th3.getCause();
                        if (cause5 != null) {
                            throw cause5;
                        }
                        throw th3;
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator<Geofence> it = fromIntent.getTriggeringGeofences().iterator();
            boolean z14 = false;
            while (true) {
                if (it.hasNext()) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    break;
                }
                Geofence next = it.next();
                if (obj.equals(next.getRequestId())) {
                    c11 = '/';
                } else {
                    c11 = 26;
                }
                if (c11 != '/') {
                    arrayList.add(next);
                } else {
                    z14 = true;
                }
            }
            if (geofenceTransition == 1) {
                if (!arrayList.isEmpty()) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    try {
                        try {
                            ((Class) getCode.CancelReason(43 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 6794 - ExpandableListView.getPackedPositionChild(0), (char) View.combineMeasuredStates(0, 0))).getMethod("BuildConfig", new Class[]{List.class}).invoke(((Class) getCode.CancelReason(Color.argb(0, 0, 0, 0) + 43, 6795 - (KeyEvent.getMaxKeyCode() >> 16), (char) (Process.getGidForName("") + 1))).getMethod("values", (Class[]) null).invoke((Object) null, (Object[]) null), new Object[]{arrayList});
                        } catch (Throwable th4) {
                            if (cause3 != null) {
                                throw cause3;
                            }
                            throw th4;
                        }
                    } finally {
                        cause3 = th4.getCause();
                        if (cause3 != null) {
                            throw cause3;
                        }
                    }
                }
            } else {
                if (!arrayList.isEmpty()) {
                    c10 = ';';
                } else {
                    c10 = '0';
                }
                if (c10 == ';') {
                    try {
                        try {
                            ((Class) getCode.CancelReason(43 - (ViewConfiguration.getPressedStateDuration() >> 16), Color.green(0) + 6795, (char) (ViewConfiguration.getKeyRepeatDelay() >> 16))).getMethod("values", new Class[]{List.class}).invoke(((Class) getCode.CancelReason(TextUtils.indexOf("", '0', 0) + 44, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 6795, (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)))).getMethod("values", (Class[]) null).invoke((Object) null, (Object[]) null), new Object[]{arrayList});
                        } catch (Throwable th5) {
                            if (cause2 != null) {
                                throw cause2;
                            }
                            throw th5;
                        }
                    } finally {
                        cause2 = th5.getCause();
                        if (cause2 != null) {
                            throw cause2;
                        }
                    }
                }
                if (!z14) {
                    z13 = false;
                }
                if (z13) {
                    int i14 = valueOf + 101;
                    values = i14 % 128;
                    int i15 = i14 % 2;
                    try {
                        try {
                            ((Class) getCode.CancelReason(43 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 6795 - (ViewConfiguration.getTouchSlop() >> 8), (char) (Process.myPid() >> 22))).getMethod("CancelReason", (Class[]) null).invoke(((Class) getCode.CancelReason(KeyEvent.normalizeMetaState(0) + 43, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 6795, (char) Color.argb(0, 0, 0, 0))).getMethod("values", (Class[]) null).invoke((Object) null, (Object[]) null), (Object[]) null);
                        } catch (Throwable th6) {
                            if (cause != null) {
                                throw cause;
                            }
                            throw th6;
                        }
                    } finally {
                        cause = th6.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                    }
                }
            }
        }
    }
}
