package com.geocomply.client;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.geocomply.internal.GeoComplyClient;
import com.geocomply.internal.toString;
import com.urbanairship.remotedata.RemoteData;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

public final class setData extends valueOf {
    private static int CustomFields = 0;
    private static char[] getMessage = {'<', 'r', 'n', 'n', 'n', 'i', 'i', 'j', 'f', 'J', 'P', 'k', 'f', 'g', 'k', 'm', 'M', '/', '4', 'V', 'q', 'r', 't', 'n', 'm', 'm', 'k', 'm', 'M', 'Q', 'l', 'i', 'N', 24, '/'};
    private static int keySet = 1;
    private final int BuildConfig = 14;
    private String ClientDeviceConfigListenerNotFoundException;
    private GeoComplyClientIpChangeListener fromCode;
    private String getCode;
    private String put;
    private String valueOf;
    private List<String> values = new ArrayList();

    static /* synthetic */ String BuildConfig(setData setdata) {
        int i10 = CustomFields + 83;
        keySet = i10 % 128;
        boolean z10 = i10 % 2 != 0;
        String str = setdata.getCode;
        if (!z10) {
            int i11 = 60 / 0;
        }
        return str;
    }

    static /* synthetic */ String CancelReason(setData setdata) {
        int i10 = keySet + 51;
        int i11 = i10 % 128;
        CustomFields = i11;
        int i12 = i10 % 2;
        String str = setdata.valueOf;
        int i13 = i11 + 87;
        keySet = i13 % 128;
        if ((i13 % 2 == 0 ? 28 : ' ') != 28) {
            return str;
        }
        int i14 = 3 / 0;
        return str;
    }

    static /* synthetic */ List getCode(setData setdata) {
        int i10 = keySet + 87;
        int i11 = i10 % 128;
        CustomFields = i11;
        char c10 = i10 % 2 != 0 ? 'H' : Matrix.MATRIX_TYPE_RANDOM_REGULAR;
        List<String> list = setdata.values;
        if (c10 != 'R') {
            int i12 = 69 / 0;
        }
        int i13 = i11 + 53;
        keySet = i13 % 128;
        int i14 = i13 % 2;
        return list;
    }

    static /* synthetic */ String valueOf(setData setdata) {
        int i10 = CustomFields + 51;
        int i11 = i10 % 128;
        keySet = i11;
        boolean z10 = i10 % 2 == 0;
        String str = setdata.ClientDeviceConfigListenerNotFoundException;
        if (z10) {
            int i12 = 91 / 0;
        }
        int i13 = i11 + 73;
        CustomFields = i13 % 128;
        int i14 = i13 % 2;
        return str;
    }

    static /* synthetic */ String values(setData setdata) {
        int i10 = CustomFields + 39;
        int i11 = i10 % 128;
        keySet = i11;
        boolean z10 = i10 % 2 == 0;
        String str = setdata.put;
        if (!z10) {
            int i12 = i11 + 113;
            CustomFields = i12 % 128;
            int i13 = i12 % 2;
            return str;
        }
        throw null;
    }

    private void getCode(String str) {
        int i10 = keySet + 9;
        CustomFields = i10 % 128;
        if ((i10 % 2 != 0 ? '%' : '^') != '%') {
            this.values.remove(str);
        } else {
            this.values.remove(str);
            throw null;
        }
    }

    static /* synthetic */ String valueOf(String str) {
        int i10 = keySet + 53;
        CustomFields = i10 % 128;
        boolean z10 = i10 % 2 == 0;
        String values2 = values(str);
        if (!z10) {
            int i11 = 75 / 0;
        }
        int i12 = keySet + 47;
        CustomFields = i12 % 128;
        int i13 = i12 % 2;
        return values2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: java.lang.Object[]} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00f4, code lost:
        if ((!android.text.TextUtils.isEmpty(r1.getCode)) != true) goto L_0x00f6;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0147 A[SYNTHETIC, Splitter:B:52:0x0147] */
    @android.annotation.SuppressLint({"LongLogTag"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void BuildConfig(java.lang.String r17, int r18, float r19, java.lang.String r20) {
        /*
            r16 = this;
            r1 = r16
            r0 = r17
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            monitor-enter(r16)
            java.lang.String r3 = "updateMyIpDetails, host:{0}, interval:{1}, timeout:{2}"
            r4 = 3
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x0197 }
            r6 = 0
            r5[r6] = r0     // Catch:{ all -> 0x0197 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r18)     // Catch:{ all -> 0x0197 }
            r8 = 1
            r5[r8] = r7     // Catch:{ all -> 0x0197 }
            java.lang.Float r7 = java.lang.Float.valueOf(r19)     // Catch:{ all -> 0x0197 }
            r9 = 2
            r5[r9] = r7     // Catch:{ all -> 0x0197 }
            java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch:{ all -> 0x018e }
            r7[r9] = r5     // Catch:{ all -> 0x018e }
            r7[r8] = r3     // Catch:{ all -> 0x018e }
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x018e }
            r7[r6] = r3     // Catch:{ all -> 0x018e }
            r10 = 0
            int r3 = android.widget.ExpandableListView.getPackedPositionGroup(r10)     // Catch:{ all -> 0x018e }
            int r3 = 43 - r3
            java.lang.String r5 = ""
            r12 = 48
            int r5 = android.text.TextUtils.lastIndexOf(r5, r12, r6, r6)     // Catch:{ all -> 0x018e }
            int r5 = 10251 - r5
            int r13 = android.view.View.MeasureSpec.getMode(r6)     // Catch:{ all -> 0x018e }
            char r13 = (char) r13     // Catch:{ all -> 0x018e }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r5, r13)     // Catch:{ all -> 0x018e }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x018e }
            java.lang.String r5 = "CancelReason"
            java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch:{ all -> 0x018e }
            java.lang.Class r13 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x018e }
            r4[r6] = r13     // Catch:{ all -> 0x018e }
            r4[r8] = r2     // Catch:{ all -> 0x018e }
            java.lang.Class<java.lang.Object[]> r13 = java.lang.Object[].class
            r4[r9] = r13     // Catch:{ all -> 0x018e }
            java.lang.reflect.Method r3 = r3.getMethod(r5, r4)     // Catch:{ all -> 0x018e }
            r4 = 0
            r3.invoke(r4, r7)     // Catch:{ all -> 0x018e }
            int r3 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0185 }
            int r3 = r3 >> 16
            int r3 = 49 - r3
            long r13 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0185 }
            int r5 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            int r5 = r5 + 11088
            long r13 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0185 }
            int r7 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            int r7 = r7 + -1
            char r7 = (char) r7     // Catch:{ all -> 0x0185 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r5, r7)     // Catch:{ all -> 0x0185 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0185 }
            java.lang.String r5 = "CancelReason"
            java.lang.reflect.Method r3 = r3.getMethod(r5, r4)     // Catch:{ all -> 0x0185 }
            java.lang.Object r3 = r3.invoke(r4, r4)     // Catch:{ all -> 0x0185 }
            java.lang.String r5 = "geocomplymyipmetadata_"
            java.lang.String r7 = java.lang.String.valueOf(r20)     // Catch:{ all -> 0x0197 }
            java.lang.String r5 = r5.concat(r7)     // Catch:{ all -> 0x0197 }
            java.lang.Object[] r7 = new java.lang.Object[r9]     // Catch:{ all -> 0x017c }
            r7[r8] = r5     // Catch:{ all -> 0x017c }
            r7[r6] = r3     // Catch:{ all -> 0x017c }
            float r3 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x017c }
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r3 = 55 - r3
            long r13 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x017c }
            int r15 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            int r10 = 9820 - r15
            java.lang.String r11 = ""
            int r11 = android.text.TextUtils.lastIndexOf(r11, r12, r6)     // Catch:{ all -> 0x017c }
            int r11 = 5589 - r11
            char r11 = (char) r11     // Catch:{ all -> 0x017c }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r10, r11)     // Catch:{ all -> 0x017c }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x017c }
            java.lang.String r10 = "CancelReason"
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x017c }
            java.lang.Class<android.content.Context> r12 = android.content.Context.class
            r11[r6] = r12     // Catch:{ all -> 0x017c }
            r11[r8] = r2     // Catch:{ all -> 0x017c }
            java.lang.reflect.Method r2 = r3.getMethod(r10, r11)     // Catch:{ all -> 0x017c }
            java.lang.Object r2 = r2.invoke(r4, r7)     // Catch:{ all -> 0x017c }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ all -> 0x017c }
            boolean r2 = r2.booleanValue()     // Catch:{ all -> 0x017c }
            if (r2 == 0) goto L_0x017a
            int r2 = CustomFields     // Catch:{ all -> 0x0197 }
            int r2 = r2 + 123
            int r3 = r2 % 128
            keySet = r3     // Catch:{ all -> 0x0197 }
            int r2 = r2 % r9
            if (r2 != 0) goto L_0x00da
            r2 = 1
            goto L_0x00db
        L_0x00da:
            r2 = 0
        L_0x00db:
            if (r2 == r8) goto L_0x00e6
            java.lang.String r2 = r1.getCode     // Catch:{ all -> 0x0197 }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x0197 }
            if (r2 == 0) goto L_0x0112
            goto L_0x00f6
        L_0x00e6:
            java.lang.String r2 = r1.getCode     // Catch:{ all -> 0x0197 }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x0197 }
            r3 = 58
            int r3 = r3 / r6
            if (r2 == 0) goto L_0x00f3
            r2 = 0
            goto L_0x00f4
        L_0x00f3:
            r2 = 1
        L_0x00f4:
            if (r2 == r8) goto L_0x0112
        L_0x00f6:
            int r2 = keySet     // Catch:{ all -> 0x0197 }
            int r2 = r2 + 117
            int r3 = r2 % 128
            CustomFields = r3     // Catch:{ all -> 0x0197 }
            int r2 = r2 % r9
            if (r2 == 0) goto L_0x0103
            r2 = 1
            goto L_0x0104
        L_0x0103:
            r2 = 0
        L_0x0104:
            if (r2 == r8) goto L_0x0109
            java.lang.String r2 = "MYIP_URL_NA"
            goto L_0x0114
        L_0x0109:
            java.lang.String r2 = "MYIP_URL_NA"
            r3 = 12
            int r3 = r3 / r6
            goto L_0x0114
        L_0x010f:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x0197 }
        L_0x0112:
            java.lang.String r2 = r1.getCode     // Catch:{ all -> 0x0197 }
        L_0x0114:
            r1.getCode = r0     // Catch:{ all -> 0x0197 }
            java.lang.String r0 = java.lang.String.valueOf(r18)     // Catch:{ all -> 0x0197 }
            r1.ClientDeviceConfigListenerNotFoundException = r0     // Catch:{ all -> 0x0197 }
            java.lang.String r0 = java.lang.String.valueOf(r19)     // Catch:{ all -> 0x0197 }
            r1.put = r0     // Catch:{ all -> 0x0197 }
            int r0 = android.graphics.Color.alpha(r6)     // Catch:{ all -> 0x016e }
            int r0 = r0 + 49
            int r3 = android.view.View.getDefaultSize(r6, r6)     // Catch:{ all -> 0x016e }
            int r3 = r3 + 11089
            float r7 = android.util.TypedValue.complexToFraction(r6, r5, r5)     // Catch:{ all -> 0x016e }
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            char r5 = (char) r5     // Catch:{ all -> 0x016e }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r3, r5)     // Catch:{ all -> 0x016e }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x016e }
            java.lang.String r3 = "CancelReason"
            java.lang.reflect.Method r0 = r0.getMethod(r3, r4)     // Catch:{ all -> 0x016e }
            java.lang.Object r0 = r0.invoke(r4, r4)     // Catch:{ all -> 0x016e }
            if (r0 == 0) goto L_0x017a
            com.geocomply.internal.toString r0 = com.geocomply.internal.toString.getCode()     // Catch:{ all -> 0x0197 }
            com.geocomply.client.setData$3 r3 = new com.geocomply.client.setData$3     // Catch:{ all -> 0x0197 }
            java.lang.Void[] r4 = new java.lang.Void[r6]     // Catch:{ all -> 0x0197 }
            r5 = r20
            r3.<init>(r4, r5, r2)     // Catch:{ all -> 0x0197 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0197 }
            java.lang.String r4 = "updateMyIpDetails@"
            r2.<init>(r4)     // Catch:{ all -> 0x0197 }
            java.lang.String r4 = r16.toString()     // Catch:{ all -> 0x0197 }
            r2.append(r4)     // Catch:{ all -> 0x0197 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0197 }
            com.geocomply.internal.GeoComplyClient r2 = r3.BuildConfig(r2)     // Catch:{ all -> 0x0197 }
            r0.CancelReason(r2)     // Catch:{ all -> 0x0197 }
            goto L_0x017a
        L_0x016e:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0197 }
            if (r2 == 0) goto L_0x0176
            throw r2     // Catch:{ all -> 0x0197 }
        L_0x0176:
            throw r0     // Catch:{ all -> 0x0197 }
        L_0x0177:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x0197 }
        L_0x017a:
            monitor-exit(r16)
            return
        L_0x017c:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0197 }
            if (r2 == 0) goto L_0x0184
            throw r2     // Catch:{ all -> 0x0197 }
        L_0x0184:
            throw r0     // Catch:{ all -> 0x0197 }
        L_0x0185:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0197 }
            if (r2 == 0) goto L_0x018d
            throw r2     // Catch:{ all -> 0x0197 }
        L_0x018d:
            throw r0     // Catch:{ all -> 0x0197 }
        L_0x018e:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0197 }
            if (r2 == 0) goto L_0x0196
            throw r2     // Catch:{ all -> 0x0197 }
        L_0x0196:
            throw r0     // Catch:{ all -> 0x0197 }
        L_0x0197:
            r0 = move-exception
            monitor-exit(r16)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setData.BuildConfig(java.lang.String, int, float, java.lang.String):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v18, resolved type: java.lang.String[]} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0034, code lost:
        if (android.text.TextUtils.isEmpty(r22) != false) goto L_0x004f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004d, code lost:
        if (android.text.TextUtils.isEmpty(r22) != false) goto L_0x004f;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    @android.annotation.SuppressLint({"LongLogTag"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.String CancelReason(java.lang.String r20, java.lang.String r21, java.lang.String r22) {
        /*
            r19 = this;
            r1 = r19
            r0 = r22
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            monitor-enter(r19)
            int r3 = keySet     // Catch:{ all -> 0x02a4 }
            int r3 = r3 + 85
            int r4 = r3 % 128
            CustomFields = r4     // Catch:{ all -> 0x02a4 }
            r4 = 2
            int r3 = r3 % r4
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L_0x0017
            r3 = 1
            goto L_0x0018
        L_0x0017:
            r3 = 0
        L_0x0018:
            r7 = 33
            r8 = 3
            r9 = 4
            if (r3 == 0) goto L_0x003a
            java.util.UUID r3 = java.util.UUID.randomUUID()     // Catch:{ all -> 0x02a4 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x02a4 }
            java.util.List<java.lang.String> r10 = r1.values     // Catch:{ all -> 0x02a4 }
            r10.add(r3)     // Catch:{ all -> 0x02a4 }
            r1.valueOf = r0     // Catch:{ all -> 0x02a4 }
            boolean r0 = android.text.TextUtils.isEmpty(r22)     // Catch:{ all -> 0x02a4 }
            r10 = 56
            int r10 = r10 / r6
            if (r0 == 0) goto L_0x006c
            goto L_0x004f
        L_0x0037:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x02a4 }
        L_0x003a:
            java.util.UUID r3 = java.util.UUID.randomUUID()     // Catch:{ all -> 0x02a4 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x02a4 }
            java.util.List<java.lang.String> r10 = r1.values     // Catch:{ all -> 0x02a4 }
            r10.add(r3)     // Catch:{ all -> 0x02a4 }
            r1.valueOf = r0     // Catch:{ all -> 0x02a4 }
            boolean r0 = android.text.TextUtils.isEmpty(r22)     // Catch:{ all -> 0x02a4 }
            if (r0 == 0) goto L_0x006c
        L_0x004f:
            java.lang.String r0 = "\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000"
            int[] r10 = new int[r9]     // Catch:{ all -> 0x02a4 }
            r10[r6] = r6     // Catch:{ all -> 0x02a4 }
            r10[r5] = r7     // Catch:{ all -> 0x02a4 }
            r10[r4] = r6     // Catch:{ all -> 0x02a4 }
            r11 = 24
            r10[r8] = r11     // Catch:{ all -> 0x02a4 }
            java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x02a4 }
            BuildConfig((java.lang.String) r0, (int[]) r10, (boolean) r5, (java.lang.Object[]) r11)     // Catch:{ all -> 0x02a4 }
            r0 = r11[r6]     // Catch:{ all -> 0x02a4 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x02a4 }
            java.lang.String r0 = r0.intern()     // Catch:{ all -> 0x02a4 }
            r1.valueOf = r0     // Catch:{ all -> 0x02a4 }
        L_0x006c:
            java.lang.Object[] r0 = new java.lang.Object[r4]     // Catch:{ all -> 0x029b }
            r0[r5] = r3     // Catch:{ all -> 0x029b }
            java.lang.Boolean r10 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x029b }
            r0[r6] = r10     // Catch:{ all -> 0x029b }
            float r10 = android.util.TypedValue.complexToFloat(r6)     // Catch:{ all -> 0x029b }
            r11 = 0
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            int r10 = r10 + 43
            int r12 = android.graphics.drawable.Drawable.resolveOpacity(r6, r6)     // Catch:{ all -> 0x029b }
            int r12 = 10252 - r12
            int r13 = android.view.View.resolveSize(r6, r6)     // Catch:{ all -> 0x029b }
            char r13 = (char) r13     // Catch:{ all -> 0x029b }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r10, r12, r13)     // Catch:{ all -> 0x029b }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x029b }
            java.lang.String r12 = "CancelReason"
            java.lang.Class[] r13 = new java.lang.Class[r4]     // Catch:{ all -> 0x029b }
            java.lang.Class r14 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x029b }
            r13[r6] = r14     // Catch:{ all -> 0x029b }
            r13[r5] = r2     // Catch:{ all -> 0x029b }
            java.lang.reflect.Method r10 = r10.getMethod(r12, r13)     // Catch:{ all -> 0x029b }
            r12 = 0
            r10.invoke(r12, r0)     // Catch:{ all -> 0x029b }
            java.lang.String r0 = "Start MyIP transaction:"
            java.lang.String r10 = java.lang.String.valueOf(r3)     // Catch:{ all -> 0x02a4 }
            java.lang.String r0 = r0.concat(r10)     // Catch:{ all -> 0x02a4 }
            java.lang.Object[] r10 = new java.lang.Object[r5]     // Catch:{ all -> 0x0292 }
            r10[r6] = r0     // Catch:{ all -> 0x0292 }
            int r0 = android.view.View.resolveSize(r6, r6)     // Catch:{ all -> 0x0292 }
            int r0 = 43 - r0
            int r13 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0292 }
            r14 = 16
            int r13 = r13 >> r14
            int r13 = 10252 - r13
            int r15 = android.graphics.drawable.Drawable.resolveOpacity(r6, r6)     // Catch:{ all -> 0x0292 }
            char r15 = (char) r15     // Catch:{ all -> 0x0292 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r13, r15)     // Catch:{ all -> 0x0292 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0292 }
            java.lang.String r13 = "getCode"
            java.lang.Class[] r15 = new java.lang.Class[r5]     // Catch:{ all -> 0x0292 }
            r15[r6] = r2     // Catch:{ all -> 0x0292 }
            java.lang.reflect.Method r0 = r0.getMethod(r13, r15)     // Catch:{ all -> 0x0292 }
            r0.invoke(r12, r10)     // Catch:{ all -> 0x0292 }
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat     // Catch:{ all -> 0x02a4 }
            java.lang.String r2 = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"
            java.util.Locale r10 = com.geocomply.core.values.getCode     // Catch:{ all -> 0x02a4 }
            r0.<init>(r2, r10)     // Catch:{ all -> 0x02a4 }
            java.lang.String r2 = "UTC"
            java.util.TimeZone r2 = java.util.TimeZone.getTimeZone(r2)     // Catch:{ all -> 0x02a4 }
            r0.setTimeZone(r2)     // Catch:{ all -> 0x02a4 }
            java.lang.String r2 = ""
            r10 = 48
            int r2 = android.text.TextUtils.indexOf(r2, r10)     // Catch:{ all -> 0x0289 }
            int r2 = 48 - r2
            int r13 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0289 }
            int r13 = r13 >> r14
            int r13 = r13 + 11089
            float r15 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0289 }
            int r11 = (r15 > r11 ? 1 : (r15 == r11 ? 0 : -1))
            int r11 = 1 - r11
            char r11 = (char) r11     // Catch:{ all -> 0x0289 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r13, r11)     // Catch:{ all -> 0x0289 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0289 }
            java.lang.String r11 = "CancelReason"
            java.lang.reflect.Method r2 = r2.getMethod(r11, r12)     // Catch:{ all -> 0x0289 }
            java.lang.Object r2 = r2.invoke(r12, r12)     // Catch:{ all -> 0x0289 }
            java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x0280 }
            r11[r6] = r2     // Catch:{ all -> 0x0280 }
            java.lang.String r2 = ""
            int r2 = android.text.TextUtils.lastIndexOf(r2, r10, r6, r6)     // Catch:{ all -> 0x0280 }
            int r2 = 61 - r2
            int r13 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0280 }
            int r13 = r13 >> r14
            int r13 = r13 + 11027
            int r15 = android.graphics.Color.alpha(r6)     // Catch:{ all -> 0x0280 }
            int r15 = 30574 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x0280 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r13, r15)     // Catch:{ all -> 0x0280 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0280 }
            java.lang.String r13 = "init"
            java.lang.Class[] r15 = new java.lang.Class[r5]     // Catch:{ all -> 0x0280 }
            java.lang.Class<android.content.Context> r16 = android.content.Context.class
            r15[r6] = r16     // Catch:{ all -> 0x0280 }
            java.lang.reflect.Method r2 = r2.getMethod(r13, r15)     // Catch:{ all -> 0x0280 }
            java.lang.Object r2 = r2.invoke(r12, r11)     // Catch:{ all -> 0x0280 }
            int r11 = android.graphics.Color.blue(r6)     // Catch:{ all -> 0x0277 }
            int r11 = 32 - r11
            java.lang.String r13 = ""
            java.lang.String r15 = ""
            int r13 = android.text.TextUtils.indexOf(r13, r15, r6)     // Catch:{ all -> 0x0277 }
            int r13 = 2935 - r13
            java.lang.String r15 = ""
            int r10 = android.text.TextUtils.lastIndexOf(r15, r10)     // Catch:{ all -> 0x0277 }
            int r10 = r10 + 30274
            char r10 = (char) r10     // Catch:{ all -> 0x0277 }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r11, r13, r10)     // Catch:{ all -> 0x0277 }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x0277 }
            java.lang.String r11 = "values"
            java.lang.reflect.Method r10 = r10.getMethod(r11, r12)     // Catch:{ all -> 0x0277 }
            java.lang.Object r2 = r10.invoke(r2, r12)     // Catch:{ all -> 0x0277 }
            r10 = 17
            java.lang.String[] r10 = new java.lang.String[r10]     // Catch:{ all -> 0x02a4 }
            r10[r6] = r3     // Catch:{ all -> 0x02a4 }
            if (r20 != 0) goto L_0x0174
            r11 = 1
            goto L_0x0175
        L_0x0174:
            r11 = 0
        L_0x0175:
            if (r11 == r5) goto L_0x0183
            int r11 = keySet     // Catch:{ all -> 0x02a4 }
            int r11 = r11 + 27
            int r13 = r11 % 128
            CustomFields = r13     // Catch:{ all -> 0x02a4 }
            int r11 = r11 % r4
            r11 = r20
            goto L_0x0185
        L_0x0183:
            java.lang.String r11 = "USER_NA"
        L_0x0185:
            r10[r5] = r11     // Catch:{ all -> 0x02a4 }
            r10[r4] = r21     // Catch:{ all -> 0x02a4 }
            java.lang.String r11 = "Android 2.13.0"
            r10[r8] = r11     // Catch:{ all -> 0x02a4 }
            long r15 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x02a4 }
            java.lang.Long r11 = java.lang.Long.valueOf(r15)     // Catch:{ all -> 0x02a4 }
            java.lang.String r0 = r0.format(r11)     // Catch:{ all -> 0x02a4 }
            r10[r9] = r0     // Catch:{ all -> 0x02a4 }
            r0 = 5
            java.lang.String r11 = "MYIP_URL_NA"
            r10[r0] = r11     // Catch:{ all -> 0x02a4 }
            java.lang.String r0 = "PING_INTERVAL_NA"
            r11 = 6
            r10[r11] = r0     // Catch:{ all -> 0x02a4 }
            r0 = 7
            java.lang.String r13 = "TIMEOUT_NA"
            r10[r0] = r13     // Catch:{ all -> 0x02a4 }
            r0 = 8
            int r13 = android.view.View.resolveSizeAndState(r6, r6, r6)     // Catch:{ all -> 0x026e }
            int r13 = r13 + 62
            long r15 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x026e }
            r17 = 0
            int r14 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            int r14 = 11028 - r14
            java.lang.String r15 = ""
            int r15 = android.os.Process.getGidForName(r15)     // Catch:{ all -> 0x026e }
            int r15 = r15 + 30575
            char r15 = (char) r15     // Catch:{ all -> 0x026e }
            java.lang.Object r13 = com.geocomply.client.getCode.CancelReason(r13, r14, r15)     // Catch:{ all -> 0x026e }
            java.lang.Class r13 = (java.lang.Class) r13     // Catch:{ all -> 0x026e }
            java.lang.String r14 = "BuildConfig"
            java.lang.reflect.Method r13 = r13.getMethod(r14, r12)     // Catch:{ all -> 0x026e }
            java.lang.Object r13 = r13.invoke(r12, r12)     // Catch:{ all -> 0x026e }
            r10[r0] = r13     // Catch:{ all -> 0x02a4 }
            r0 = 9
            int r13 = android.widget.ExpandableListView.getPackedPositionGroup(r17)     // Catch:{ all -> 0x0265 }
            int r13 = r13 + 62
            int r14 = android.widget.ExpandableListView.getPackedPositionType(r17)     // Catch:{ all -> 0x0265 }
            int r14 = r14 + 11027
            int r15 = android.os.Process.getThreadPriority(r6)     // Catch:{ all -> 0x0265 }
            int r15 = r15 + 20
            int r11 = r15 >> 6
            int r11 = 30574 - r11
            char r11 = (char) r11     // Catch:{ all -> 0x0265 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r13, r14, r11)     // Catch:{ all -> 0x0265 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x0265 }
            java.lang.String r13 = "values"
            java.lang.reflect.Method r11 = r11.getMethod(r13, r12)     // Catch:{ all -> 0x0265 }
            java.lang.Object r11 = r11.invoke(r12, r12)     // Catch:{ all -> 0x0265 }
            r10[r0] = r11     // Catch:{ all -> 0x02a4 }
            r0 = 10
            java.lang.String r11 = "\u0001\u0000"
            int[] r9 = new int[r9]     // Catch:{ all -> 0x02a4 }
            r9[r6] = r7     // Catch:{ all -> 0x02a4 }
            r9[r5] = r4     // Catch:{ all -> 0x02a4 }
            r9[r4] = r6     // Catch:{ all -> 0x02a4 }
            r9[r8] = r6     // Catch:{ all -> 0x02a4 }
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x02a4 }
            BuildConfig((java.lang.String) r11, (int[]) r9, (boolean) r5, (java.lang.Object[]) r4)     // Catch:{ all -> 0x02a4 }
            r4 = r4[r6]     // Catch:{ all -> 0x02a4 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x02a4 }
            java.lang.String r4 = r4.intern()     // Catch:{ all -> 0x02a4 }
            r10[r0] = r4     // Catch:{ all -> 0x02a4 }
            r0 = 11
            java.lang.String r4 = "MSG_NA"
            r10[r0] = r4     // Catch:{ all -> 0x02a4 }
            r0 = 12
            java.lang.String r4 = "TS_NA"
            r10[r0] = r4     // Catch:{ all -> 0x02a4 }
            r0 = 13
            r10[r0] = r2     // Catch:{ all -> 0x02a4 }
            r0 = 14
            java.lang.String r2 = "APP_STATUS_NA"
            r10[r0] = r2     // Catch:{ all -> 0x02a4 }
            r0 = 15
            java.lang.String r2 = "CONNECTION_TYPE_NA"
            r10[r0] = r2     // Catch:{ all -> 0x02a4 }
            java.lang.String r0 = "CONNECTION_STATUS_NA"
            r2 = 16
            r10[r2] = r0     // Catch:{ all -> 0x02a4 }
            com.geocomply.internal.toString r0 = com.geocomply.internal.toString.getCode()     // Catch:{ all -> 0x02a4 }
            com.geocomply.client.setData$2 r2 = new com.geocomply.client.setData$2     // Catch:{ all -> 0x02a4 }
            r2.<init>(r10, r3)     // Catch:{ all -> 0x02a4 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x02a4 }
            java.lang.String r5 = "storeIpMetadata@"
            r4.<init>(r5)     // Catch:{ all -> 0x02a4 }
            java.lang.String r5 = r19.toString()     // Catch:{ all -> 0x02a4 }
            r4.append(r5)     // Catch:{ all -> 0x02a4 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x02a4 }
            com.geocomply.internal.GeoComplyClient r2 = r2.BuildConfig(r4)     // Catch:{ all -> 0x02a4 }
            r0.CancelReason(r2)     // Catch:{ all -> 0x02a4 }
            monitor-exit(r19)
            return r3
        L_0x0265:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x02a4 }
            if (r2 == 0) goto L_0x026d
            throw r2     // Catch:{ all -> 0x02a4 }
        L_0x026d:
            throw r0     // Catch:{ all -> 0x02a4 }
        L_0x026e:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x02a4 }
            if (r2 == 0) goto L_0x0276
            throw r2     // Catch:{ all -> 0x02a4 }
        L_0x0276:
            throw r0     // Catch:{ all -> 0x02a4 }
        L_0x0277:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x02a4 }
            if (r2 == 0) goto L_0x027f
            throw r2     // Catch:{ all -> 0x02a4 }
        L_0x027f:
            throw r0     // Catch:{ all -> 0x02a4 }
        L_0x0280:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x02a4 }
            if (r2 == 0) goto L_0x0288
            throw r2     // Catch:{ all -> 0x02a4 }
        L_0x0288:
            throw r0     // Catch:{ all -> 0x02a4 }
        L_0x0289:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x02a4 }
            if (r2 == 0) goto L_0x0291
            throw r2     // Catch:{ all -> 0x02a4 }
        L_0x0291:
            throw r0     // Catch:{ all -> 0x02a4 }
        L_0x0292:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x02a4 }
            if (r2 == 0) goto L_0x029a
            throw r2     // Catch:{ all -> 0x02a4 }
        L_0x029a:
            throw r0     // Catch:{ all -> 0x02a4 }
        L_0x029b:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x02a4 }
            if (r2 == 0) goto L_0x02a3
            throw r2     // Catch:{ all -> 0x02a4 }
        L_0x02a3:
            throw r0     // Catch:{ all -> 0x02a4 }
        L_0x02a4:
            r0 = move-exception
            monitor-exit(r19)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setData.CancelReason(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    public final void values(GeoComplyClientIpChangeListener geoComplyClientIpChangeListener) {
        int i10 = CustomFields;
        int i11 = i10 + 115;
        keySet = i11 % 128;
        char c10 = i11 % 2 == 0 ? 'V' : 'F';
        this.fromCode = geoComplyClientIpChangeListener;
        if (c10 == 'F') {
            int i12 = i10 + 109;
            keySet = i12 % 128;
            int i13 = i12 % 2;
            return;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void values(int r20, java.lang.String r21, long r22, java.lang.String r24, int r25, float r26, java.lang.String r27, boolean r28, java.lang.String r29, boolean r30) {
        /*
            java.lang.String r1 = "getCode"
            java.lang.String r0 = "BuildConfig"
            java.lang.String r2 = "geocomplymyipmetadata_"
            java.lang.String r3 = ""
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            int r5 = CustomFields
            int r5 = r5 + 99
            int r6 = r5 % 128
            keySet = r6
            r6 = 2
            int r5 = r5 % r6
            r5 = 0
            int r7 = android.text.TextUtils.indexOf(r3, r3, r5)     // Catch:{ all -> 0x0475 }
            int r7 = 49 - r7
            int r8 = android.view.KeyEvent.keyCodeFromString(r3)     // Catch:{ all -> 0x0475 }
            int r8 = r8 + 11089
            long r9 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0475 }
            r11 = 0
            int r13 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            int r13 = r13 + -1
            char r9 = (char) r13     // Catch:{ all -> 0x0475 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r9)     // Catch:{ all -> 0x0475 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0475 }
            java.lang.String r8 = "CancelReason"
            r9 = 0
            java.lang.reflect.Method r7 = r7.getMethod(r8, r9)     // Catch:{ all -> 0x0475 }
            java.lang.Object r7 = r7.invoke(r9, r9)     // Catch:{ all -> 0x0475 }
            r8 = 1
            if (r7 == 0) goto L_0x0461
            java.lang.String r10 = java.lang.String.valueOf(r24)
            java.lang.String r13 = "Store error code for MyIp transaction:"
            java.lang.String r10 = r13.concat(r10)
            java.lang.Object[] r13 = new java.lang.Object[r8]     // Catch:{ all -> 0x0458 }
            r13[r5] = r10     // Catch:{ all -> 0x0458 }
            r10 = 0
            float r14 = android.util.TypedValue.complexToFraction(r5, r10, r10)     // Catch:{ all -> 0x0458 }
            int r14 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            int r14 = r14 + 43
            int r15 = android.view.KeyEvent.getDeadChar(r5, r5)     // Catch:{ all -> 0x0458 }
            int r15 = 10252 - r15
            int r16 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0458 }
            int r10 = r16 >> 16
            char r10 = (char) r10     // Catch:{ all -> 0x0458 }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r14, r15, r10)     // Catch:{ all -> 0x0458 }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x0458 }
            java.lang.Class[] r14 = new java.lang.Class[r8]     // Catch:{ all -> 0x0458 }
            r14[r5] = r4     // Catch:{ all -> 0x0458 }
            java.lang.reflect.Method r10 = r10.getMethod(r1, r14)     // Catch:{ all -> 0x0458 }
            r10.invoke(r9, r13)     // Catch:{ all -> 0x0458 }
            r10 = 3
            java.lang.String r13 = java.lang.String.valueOf(r24)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r13 = r2.concat(r13)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r14 = "\u0001\u0000"
            r15 = 4
            int[] r11 = new int[r15]     // Catch:{ Exception -> 0x03c8 }
            r12 = 33
            r11[r5] = r12     // Catch:{ Exception -> 0x03c8 }
            r11[r8] = r6     // Catch:{ Exception -> 0x03c8 }
            r11[r6] = r5     // Catch:{ Exception -> 0x03c8 }
            r11[r10] = r5     // Catch:{ Exception -> 0x03c8 }
            java.lang.Object[] r12 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x03c8 }
            BuildConfig((java.lang.String) r14, (int[]) r11, (boolean) r8, (java.lang.Object[]) r12)     // Catch:{ Exception -> 0x03c8 }
            r11 = r12[r5]     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r11 = r11.intern()     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r12 = java.lang.String.valueOf(r20)     // Catch:{ Exception -> 0x03c8 }
            java.lang.Object[] r14 = new java.lang.Object[r15]     // Catch:{ all -> 0x03bf }
            r14[r10] = r12     // Catch:{ all -> 0x03bf }
            r14[r6] = r11     // Catch:{ all -> 0x03bf }
            r14[r8] = r13     // Catch:{ all -> 0x03bf }
            r14[r5] = r7     // Catch:{ all -> 0x03bf }
            int r11 = android.graphics.Color.green(r5)     // Catch:{ all -> 0x03bf }
            int r11 = r11 + 54
            int r12 = android.graphics.drawable.Drawable.resolveOpacity(r5, r5)     // Catch:{ all -> 0x03bf }
            int r12 = 9819 - r12
            int r13 = android.text.TextUtils.getCapsMode(r3, r5, r5)     // Catch:{ all -> 0x03bf }
            int r13 = r13 + 5590
            char r13 = (char) r13     // Catch:{ all -> 0x03bf }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r11, r12, r13)     // Catch:{ all -> 0x03bf }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x03bf }
            java.lang.Class[] r12 = new java.lang.Class[r15]     // Catch:{ all -> 0x03bf }
            java.lang.Class<android.content.Context> r13 = android.content.Context.class
            r12[r5] = r13     // Catch:{ all -> 0x03bf }
            r12[r8] = r4     // Catch:{ all -> 0x03bf }
            r12[r6] = r4     // Catch:{ all -> 0x03bf }
            r12[r10] = r4     // Catch:{ all -> 0x03bf }
            java.lang.reflect.Method r11 = r11.getMethod(r0, r12)     // Catch:{ all -> 0x03bf }
            r11.invoke(r9, r14)     // Catch:{ all -> 0x03bf }
            java.lang.String r11 = java.lang.String.valueOf(r24)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r11 = r2.concat(r11)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r12 = "MSG_NA"
            java.lang.Object[] r13 = new java.lang.Object[r15]     // Catch:{ all -> 0x03b6 }
            r13[r10] = r21     // Catch:{ all -> 0x03b6 }
            r13[r6] = r12     // Catch:{ all -> 0x03b6 }
            r13[r8] = r11     // Catch:{ all -> 0x03b6 }
            r13[r5] = r7     // Catch:{ all -> 0x03b6 }
            int r11 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x03b6 }
            int r11 = r11 >> 16
            int r11 = 54 - r11
            r12 = 16787035(0x100265b, float:2.3537406E-38)
            int r14 = android.graphics.Color.rgb(r5, r5, r5)     // Catch:{ all -> 0x03b6 }
            int r14 = r14 + r12
            r18 = 0
            int r12 = android.widget.ExpandableListView.getPackedPositionGroup(r18)     // Catch:{ all -> 0x03b6 }
            int r12 = r12 + 5590
            char r12 = (char) r12     // Catch:{ all -> 0x03b6 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r11, r14, r12)     // Catch:{ all -> 0x03b6 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x03b6 }
            java.lang.Class[] r12 = new java.lang.Class[r15]     // Catch:{ all -> 0x03b6 }
            java.lang.Class<android.content.Context> r14 = android.content.Context.class
            r12[r5] = r14     // Catch:{ all -> 0x03b6 }
            r12[r8] = r4     // Catch:{ all -> 0x03b6 }
            r12[r6] = r4     // Catch:{ all -> 0x03b6 }
            r12[r10] = r4     // Catch:{ all -> 0x03b6 }
            java.lang.reflect.Method r11 = r11.getMethod(r0, r12)     // Catch:{ all -> 0x03b6 }
            r11.invoke(r9, r13)     // Catch:{ all -> 0x03b6 }
            java.lang.String r11 = java.lang.String.valueOf(r24)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r11 = r2.concat(r11)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r12 = "TS_NA"
            java.lang.String r13 = java.lang.String.valueOf(r22)     // Catch:{ Exception -> 0x03c8 }
            java.lang.Object[] r14 = new java.lang.Object[r15]     // Catch:{ all -> 0x03ad }
            r14[r10] = r13     // Catch:{ all -> 0x03ad }
            r14[r6] = r12     // Catch:{ all -> 0x03ad }
            r14[r8] = r11     // Catch:{ all -> 0x03ad }
            r14[r5] = r7     // Catch:{ all -> 0x03ad }
            int r11 = android.view.Gravity.getAbsoluteGravity(r5, r5)     // Catch:{ all -> 0x03ad }
            int r11 = 54 - r11
            float r12 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x03ad }
            r13 = 0
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            int r12 = r12 + 9818
            r13 = 48
            int r9 = android.text.TextUtils.indexOf(r3, r13, r5)     // Catch:{ all -> 0x03ad }
            int r9 = r9 + 5591
            char r9 = (char) r9     // Catch:{ all -> 0x03ad }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r11, r12, r9)     // Catch:{ all -> 0x03ad }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x03ad }
            java.lang.Class[] r11 = new java.lang.Class[r15]     // Catch:{ all -> 0x03ad }
            java.lang.Class<android.content.Context> r12 = android.content.Context.class
            r11[r5] = r12     // Catch:{ all -> 0x03ad }
            r11[r8] = r4     // Catch:{ all -> 0x03ad }
            r11[r6] = r4     // Catch:{ all -> 0x03ad }
            r11[r10] = r4     // Catch:{ all -> 0x03ad }
            java.lang.reflect.Method r9 = r9.getMethod(r0, r11)     // Catch:{ all -> 0x03ad }
            r11 = 0
            r9.invoke(r11, r14)     // Catch:{ all -> 0x03ad }
            java.lang.String r9 = java.lang.String.valueOf(r24)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r9 = r2.concat(r9)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r11 = "MYIP_URL_NA"
            java.lang.Object[] r12 = new java.lang.Object[r15]     // Catch:{ all -> 0x03a4 }
            r12[r10] = r27     // Catch:{ all -> 0x03a4 }
            r12[r6] = r11     // Catch:{ all -> 0x03a4 }
            r12[r8] = r9     // Catch:{ all -> 0x03a4 }
            r12[r5] = r7     // Catch:{ all -> 0x03a4 }
            int r9 = android.graphics.ImageFormat.getBitsPerPixel(r5)     // Catch:{ all -> 0x03a4 }
            int r9 = r9 + 55
            r11 = 0
            float r14 = android.graphics.PointF.length(r11, r11)     // Catch:{ all -> 0x03a4 }
            int r14 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            int r14 = r14 + 9819
            int r11 = android.text.TextUtils.indexOf(r3, r3, r5)     // Catch:{ all -> 0x03a4 }
            int r11 = 5590 - r11
            char r11 = (char) r11     // Catch:{ all -> 0x03a4 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r14, r11)     // Catch:{ all -> 0x03a4 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x03a4 }
            java.lang.Class[] r11 = new java.lang.Class[r15]     // Catch:{ all -> 0x03a4 }
            java.lang.Class<android.content.Context> r14 = android.content.Context.class
            r11[r5] = r14     // Catch:{ all -> 0x03a4 }
            r11[r8] = r4     // Catch:{ all -> 0x03a4 }
            r11[r6] = r4     // Catch:{ all -> 0x03a4 }
            r11[r10] = r4     // Catch:{ all -> 0x03a4 }
            java.lang.reflect.Method r9 = r9.getMethod(r0, r11)     // Catch:{ all -> 0x03a4 }
            r11 = 0
            r9.invoke(r11, r12)     // Catch:{ all -> 0x03a4 }
            java.lang.String r9 = java.lang.String.valueOf(r24)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r9 = r2.concat(r9)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r11 = "PING_INTERVAL_NA"
            java.lang.String r12 = java.lang.String.valueOf(r25)     // Catch:{ Exception -> 0x03c8 }
            java.lang.Object[] r14 = new java.lang.Object[r15]     // Catch:{ all -> 0x039b }
            r14[r10] = r12     // Catch:{ all -> 0x039b }
            r14[r6] = r11     // Catch:{ all -> 0x039b }
            r14[r8] = r9     // Catch:{ all -> 0x039b }
            r14[r5] = r7     // Catch:{ all -> 0x039b }
            int r9 = android.view.View.MeasureSpec.getSize(r5)     // Catch:{ all -> 0x039b }
            int r9 = r9 + 54
            int r11 = android.graphics.Color.red(r5)     // Catch:{ all -> 0x039b }
            int r11 = 9819 - r11
            int r12 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x039b }
            int r12 = r12 >> 16
            int r12 = r12 + 5590
            char r12 = (char) r12     // Catch:{ all -> 0x039b }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r11, r12)     // Catch:{ all -> 0x039b }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x039b }
            java.lang.Class[] r11 = new java.lang.Class[r15]     // Catch:{ all -> 0x039b }
            java.lang.Class<android.content.Context> r12 = android.content.Context.class
            r11[r5] = r12     // Catch:{ all -> 0x039b }
            r11[r8] = r4     // Catch:{ all -> 0x039b }
            r11[r6] = r4     // Catch:{ all -> 0x039b }
            r11[r10] = r4     // Catch:{ all -> 0x039b }
            java.lang.reflect.Method r9 = r9.getMethod(r0, r11)     // Catch:{ all -> 0x039b }
            r11 = 0
            r9.invoke(r11, r14)     // Catch:{ all -> 0x039b }
            java.lang.String r9 = java.lang.String.valueOf(r24)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r9 = r2.concat(r9)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r11 = "TIMEOUT_NA"
            java.lang.String r12 = java.lang.String.valueOf(r26)     // Catch:{ Exception -> 0x03c8 }
            java.lang.Object[] r14 = new java.lang.Object[r15]     // Catch:{ all -> 0x0392 }
            r14[r10] = r12     // Catch:{ all -> 0x0392 }
            r14[r6] = r11     // Catch:{ all -> 0x0392 }
            r14[r8] = r9     // Catch:{ all -> 0x0392 }
            r14[r5] = r7     // Catch:{ all -> 0x0392 }
            r11 = 0
            int r9 = android.widget.ExpandableListView.getPackedPositionType(r11)     // Catch:{ all -> 0x0392 }
            int r9 = r9 + 54
            long r18 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0392 }
            int r13 = (r18 > r11 ? 1 : (r18 == r11 ? 0 : -1))
            int r13 = r13 + 9818
            int r11 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0392 }
            int r11 = r11 >> 16
            int r11 = r11 + 5590
            char r11 = (char) r11     // Catch:{ all -> 0x0392 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r13, r11)     // Catch:{ all -> 0x0392 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x0392 }
            java.lang.Class[] r11 = new java.lang.Class[r15]     // Catch:{ all -> 0x0392 }
            java.lang.Class<android.content.Context> r12 = android.content.Context.class
            r11[r5] = r12     // Catch:{ all -> 0x0392 }
            r11[r8] = r4     // Catch:{ all -> 0x0392 }
            r11[r6] = r4     // Catch:{ all -> 0x0392 }
            r11[r10] = r4     // Catch:{ all -> 0x0392 }
            java.lang.reflect.Method r9 = r9.getMethod(r0, r11)     // Catch:{ all -> 0x0392 }
            r11 = 0
            r9.invoke(r11, r14)     // Catch:{ all -> 0x0392 }
            java.lang.String r9 = java.lang.String.valueOf(r24)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r9 = r2.concat(r9)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r11 = "USER_NA"
            java.lang.Object[] r12 = new java.lang.Object[r15]     // Catch:{ all -> 0x0389 }
            r12[r10] = r3     // Catch:{ all -> 0x0389 }
            r12[r6] = r11     // Catch:{ all -> 0x0389 }
            r12[r8] = r9     // Catch:{ all -> 0x0389 }
            r12[r5] = r7     // Catch:{ all -> 0x0389 }
            int r9 = android.view.MotionEvent.axisFromString(r3)     // Catch:{ all -> 0x0389 }
            int r9 = 53 - r9
            r11 = 48
            int r11 = android.text.TextUtils.lastIndexOf(r3, r11, r5)     // Catch:{ all -> 0x0389 }
            int r11 = r11 + 9820
            r13 = 0
            float r14 = android.util.TypedValue.complexToFraction(r5, r13, r13)     // Catch:{ all -> 0x0389 }
            int r13 = (r14 > r13 ? 1 : (r14 == r13 ? 0 : -1))
            int r13 = r13 + 5590
            char r13 = (char) r13     // Catch:{ all -> 0x0389 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r11, r13)     // Catch:{ all -> 0x0389 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x0389 }
            java.lang.Class[] r11 = new java.lang.Class[r15]     // Catch:{ all -> 0x0389 }
            java.lang.Class<android.content.Context> r13 = android.content.Context.class
            r11[r5] = r13     // Catch:{ all -> 0x0389 }
            r11[r8] = r4     // Catch:{ all -> 0x0389 }
            r11[r6] = r4     // Catch:{ all -> 0x0389 }
            r11[r10] = r4     // Catch:{ all -> 0x0389 }
            java.lang.reflect.Method r9 = r9.getMethod(r0, r11)     // Catch:{ all -> 0x0389 }
            r11 = 0
            r9.invoke(r11, r12)     // Catch:{ all -> 0x0389 }
            java.lang.String r9 = java.lang.String.valueOf(r24)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r9 = r2.concat(r9)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r11 = "APP_STATUS_NA"
            if (r28 != 0) goto L_0x028e
            r12 = 0
            goto L_0x028f
        L_0x028e:
            r12 = 1
        L_0x028f:
            if (r12 == r8) goto L_0x0293
            r12 = 1
            goto L_0x0294
        L_0x0293:
            r12 = 0
        L_0x0294:
            java.lang.String r12 = java.lang.String.valueOf(r12)     // Catch:{ Exception -> 0x03c8 }
            java.lang.Object[] r13 = new java.lang.Object[r15]     // Catch:{ all -> 0x0380 }
            r13[r10] = r12     // Catch:{ all -> 0x0380 }
            r13[r6] = r11     // Catch:{ all -> 0x0380 }
            r13[r8] = r9     // Catch:{ all -> 0x0380 }
            r13[r5] = r7     // Catch:{ all -> 0x0380 }
            int r9 = android.graphics.Color.green(r5)     // Catch:{ all -> 0x0380 }
            int r9 = 54 - r9
            int r11 = android.view.KeyEvent.getDeadChar(r5, r5)     // Catch:{ all -> 0x0380 }
            int r11 = 9819 - r11
            int r12 = android.text.TextUtils.indexOf(r3, r3, r5, r5)     // Catch:{ all -> 0x0380 }
            int r12 = r12 + 5590
            char r12 = (char) r12     // Catch:{ all -> 0x0380 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r11, r12)     // Catch:{ all -> 0x0380 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x0380 }
            java.lang.Class[] r11 = new java.lang.Class[r15]     // Catch:{ all -> 0x0380 }
            java.lang.Class<android.content.Context> r12 = android.content.Context.class
            r11[r5] = r12     // Catch:{ all -> 0x0380 }
            r11[r8] = r4     // Catch:{ all -> 0x0380 }
            r11[r6] = r4     // Catch:{ all -> 0x0380 }
            r11[r10] = r4     // Catch:{ all -> 0x0380 }
            java.lang.reflect.Method r9 = r9.getMethod(r0, r11)     // Catch:{ all -> 0x0380 }
            r11 = 0
            r9.invoke(r11, r13)     // Catch:{ all -> 0x0380 }
            java.lang.String r9 = java.lang.String.valueOf(r24)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r9 = r2.concat(r9)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r11 = "CONNECTION_TYPE_NA"
            java.lang.Object[] r12 = new java.lang.Object[r15]     // Catch:{ all -> 0x0377 }
            r12[r10] = r29     // Catch:{ all -> 0x0377 }
            r12[r6] = r11     // Catch:{ all -> 0x0377 }
            r12[r8] = r9     // Catch:{ all -> 0x0377 }
            r12[r5] = r7     // Catch:{ all -> 0x0377 }
            int r9 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0377 }
            int r9 = r9 >> 16
            int r9 = 54 - r9
            int r11 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0377 }
            int r11 = r11 >> 16
            int r11 = r11 + 9819
            int r13 = android.os.Process.getThreadPriority(r5)     // Catch:{ all -> 0x0377 }
            int r13 = r13 + 20
            int r13 = r13 >> 6
            int r13 = r13 + 5590
            char r13 = (char) r13     // Catch:{ all -> 0x0377 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r11, r13)     // Catch:{ all -> 0x0377 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x0377 }
            java.lang.Class[] r11 = new java.lang.Class[r15]     // Catch:{ all -> 0x0377 }
            java.lang.Class<android.content.Context> r13 = android.content.Context.class
            r11[r5] = r13     // Catch:{ all -> 0x0377 }
            r11[r8] = r4     // Catch:{ all -> 0x0377 }
            r11[r6] = r4     // Catch:{ all -> 0x0377 }
            r11[r10] = r4     // Catch:{ all -> 0x0377 }
            java.lang.reflect.Method r9 = r9.getMethod(r0, r11)     // Catch:{ all -> 0x0377 }
            r11 = 0
            r9.invoke(r11, r12)     // Catch:{ all -> 0x0377 }
            java.lang.String r9 = java.lang.String.valueOf(r24)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r2 = r2.concat(r9)     // Catch:{ Exception -> 0x03c8 }
            java.lang.String r9 = "CONNECTION_STATUS_NA"
            java.lang.String r11 = java.lang.String.valueOf(r30)     // Catch:{ Exception -> 0x03c8 }
            java.lang.Object[] r12 = new java.lang.Object[r15]     // Catch:{ all -> 0x036e }
            r12[r10] = r11     // Catch:{ all -> 0x036e }
            r12[r6] = r9     // Catch:{ all -> 0x036e }
            r12[r8] = r2     // Catch:{ all -> 0x036e }
            r12[r5] = r7     // Catch:{ all -> 0x036e }
            long r13 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x036e }
            r17 = 0
            int r2 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            int r2 = 55 - r2
            int r7 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x036e }
            int r7 = r7 >> 16
            int r7 = 9819 - r7
            int r9 = android.view.View.MeasureSpec.getMode(r5)     // Catch:{ all -> 0x036e }
            int r9 = 5590 - r9
            char r9 = (char) r9     // Catch:{ all -> 0x036e }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r7, r9)     // Catch:{ all -> 0x036e }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x036e }
            java.lang.Class[] r7 = new java.lang.Class[r15]     // Catch:{ all -> 0x036e }
            java.lang.Class<android.content.Context> r9 = android.content.Context.class
            r7[r5] = r9     // Catch:{ all -> 0x036e }
            r7[r8] = r4     // Catch:{ all -> 0x036e }
            r7[r6] = r4     // Catch:{ all -> 0x036e }
            r7[r10] = r4     // Catch:{ all -> 0x036e }
            java.lang.reflect.Method r0 = r2.getMethod(r0, r7)     // Catch:{ all -> 0x036e }
            r2 = 0
            r0.invoke(r2, r12)     // Catch:{ all -> 0x036e }
            int r0 = keySet
            int r0 = r0 + 119
            int r2 = r0 % 128
            CustomFields = r2
            int r0 = r0 % r6
            goto L_0x040a
        L_0x036e:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x03c8 }
            if (r2 == 0) goto L_0x0376
            throw r2     // Catch:{ Exception -> 0x03c8 }
        L_0x0376:
            throw r0     // Catch:{ Exception -> 0x03c8 }
        L_0x0377:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x03c8 }
            if (r2 == 0) goto L_0x037f
            throw r2     // Catch:{ Exception -> 0x03c8 }
        L_0x037f:
            throw r0     // Catch:{ Exception -> 0x03c8 }
        L_0x0380:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x03c8 }
            if (r2 == 0) goto L_0x0388
            throw r2     // Catch:{ Exception -> 0x03c8 }
        L_0x0388:
            throw r0     // Catch:{ Exception -> 0x03c8 }
        L_0x0389:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x03c8 }
            if (r2 == 0) goto L_0x0391
            throw r2     // Catch:{ Exception -> 0x03c8 }
        L_0x0391:
            throw r0     // Catch:{ Exception -> 0x03c8 }
        L_0x0392:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x03c8 }
            if (r2 == 0) goto L_0x039a
            throw r2     // Catch:{ Exception -> 0x03c8 }
        L_0x039a:
            throw r0     // Catch:{ Exception -> 0x03c8 }
        L_0x039b:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x03c8 }
            if (r2 == 0) goto L_0x03a3
            throw r2     // Catch:{ Exception -> 0x03c8 }
        L_0x03a3:
            throw r0     // Catch:{ Exception -> 0x03c8 }
        L_0x03a4:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x03c8 }
            if (r2 == 0) goto L_0x03ac
            throw r2     // Catch:{ Exception -> 0x03c8 }
        L_0x03ac:
            throw r0     // Catch:{ Exception -> 0x03c8 }
        L_0x03ad:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x03c8 }
            if (r2 == 0) goto L_0x03b5
            throw r2     // Catch:{ Exception -> 0x03c8 }
        L_0x03b5:
            throw r0     // Catch:{ Exception -> 0x03c8 }
        L_0x03b6:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x03c8 }
            if (r2 == 0) goto L_0x03be
            throw r2     // Catch:{ Exception -> 0x03c8 }
        L_0x03be:
            throw r0     // Catch:{ Exception -> 0x03c8 }
        L_0x03bf:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x03c8 }
            if (r2 == 0) goto L_0x03c7
            throw r2     // Catch:{ Exception -> 0x03c8 }
        L_0x03c7:
            throw r0     // Catch:{ Exception -> 0x03c8 }
        L_0x03c8:
            r0 = move-exception
            java.lang.String r2 = "An exception occurred while parsing error code to string. Details: {0}"
            java.lang.Object[] r7 = new java.lang.Object[r8]
            java.lang.String r9 = r0.getMessage()
            r7[r5] = r9
            java.lang.Object[] r9 = new java.lang.Object[r10]     // Catch:{ all -> 0x044f }
            r9[r6] = r7     // Catch:{ all -> 0x044f }
            r9[r8] = r2     // Catch:{ all -> 0x044f }
            r9[r5] = r0     // Catch:{ all -> 0x044f }
            int r0 = android.text.TextUtils.indexOf(r3, r3)     // Catch:{ all -> 0x044f }
            int r0 = 43 - r0
            r2 = 16787468(0x100280c, float:2.353862E-38)
            int r3 = android.graphics.Color.rgb(r5, r5, r5)     // Catch:{ all -> 0x044f }
            int r3 = r3 + r2
            int r2 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x044f }
            int r2 = r2 >> 16
            char r2 = (char) r2     // Catch:{ all -> 0x044f }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r3, r2)     // Catch:{ all -> 0x044f }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x044f }
            java.lang.Class[] r2 = new java.lang.Class[r10]     // Catch:{ all -> 0x044f }
            java.lang.Class<java.lang.Throwable> r3 = java.lang.Throwable.class
            r2[r5] = r3     // Catch:{ all -> 0x044f }
            r2[r8] = r4     // Catch:{ all -> 0x044f }
            java.lang.Class<java.lang.Object[]> r3 = java.lang.Object[].class
            r2[r6] = r3     // Catch:{ all -> 0x044f }
            java.lang.reflect.Method r0 = r0.getMethod(r1, r2)     // Catch:{ all -> 0x044f }
            r2 = 0
            r0.invoke(r2, r9)     // Catch:{ all -> 0x044f }
        L_0x040a:
            java.lang.String r0 = java.lang.String.valueOf(r24)
            java.lang.String r2 = "End MyIp transaction "
            java.lang.String r0 = r2.concat(r0)
            java.lang.Object[] r2 = new java.lang.Object[r8]     // Catch:{ all -> 0x0446 }
            r2[r5] = r0     // Catch:{ all -> 0x0446 }
            int r0 = android.os.Process.myTid()     // Catch:{ all -> 0x0446 }
            int r0 = r0 >> 22
            int r0 = 43 - r0
            long r9 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0446 }
            r11 = 0
            int r3 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            int r3 = r3 + 10251
            long r9 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0446 }
            int r7 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            int r7 = r7 + -1
            char r7 = (char) r7     // Catch:{ all -> 0x0446 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r3, r7)     // Catch:{ all -> 0x0446 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0446 }
            java.lang.Class[] r3 = new java.lang.Class[r8]     // Catch:{ all -> 0x0446 }
            r3[r5] = r4     // Catch:{ all -> 0x0446 }
            java.lang.reflect.Method r0 = r0.getMethod(r1, r3)     // Catch:{ all -> 0x0446 }
            r1 = 0
            r0.invoke(r1, r2)     // Catch:{ all -> 0x0446 }
            goto L_0x0461
        L_0x0446:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x044e
            throw r1
        L_0x044e:
            throw r0
        L_0x044f:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0457
            throw r1
        L_0x0457:
            throw r0
        L_0x0458:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0460
            throw r1
        L_0x0460:
            throw r0
        L_0x0461:
            int r0 = CustomFields
            int r0 = r0 + 13
            int r1 = r0 % 128
            keySet = r1
            int r0 = r0 % r6
            if (r0 != 0) goto L_0x046d
            r5 = 1
        L_0x046d:
            if (r5 == r8) goto L_0x0470
            return
        L_0x0470:
            r1 = 0
            throw r1     // Catch:{ all -> 0x0472 }
        L_0x0472:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x0475:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x047d
            throw r1
        L_0x047d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setData.values(int, java.lang.String, long, java.lang.String, int, float, java.lang.String, boolean, java.lang.String, boolean):void");
    }

    public final void getCode(File[] fileArr, String str) {
        int i10 = keySet + 33;
        CustomFields = i10 % 128;
        if ((i10 % 2 != 0 ? 'H' : Matrix.MATRIX_TYPE_RANDOM_REGULAR) != 'H') {
            try {
                if (((Class) getCode.CancelReason(49 - View.resolveSizeAndState(0, 0, 0), 11089 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) ((Process.getThreadPriority(0) + 20) >> 6))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null) == null) {
                    return;
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } else {
            try {
                int i11 = 21 / 0;
                if (((Class) getCode.CancelReason(View.resolveSize(0, 0) + 49, 11089 - Color.red(0), (char) (-1 - ((byte) KeyEvent.getModifierMetaStateMask())))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null) == null) {
                    return;
                }
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th3;
            }
        }
        GeoComplyClient code = new GeoComplyClient<String>(str) {
            private File[] valueOf;

            /* access modifiers changed from: package-private */
            public final GeoComplyClient getCode(File[] fileArr) {
                this.valueOf = fileArr;
                return this;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:49:0x0232, code lost:
                if (new org.json.JSONObject((java.lang.String) r0).optInt("code", -1) == com.geocomply.client.Error.NETWORK_CONNECTION.getCode()) goto L_0x05ef;
             */
            @android.annotation.SuppressLint({"LongLogTag"})
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final com.geocomply.internal.GeoComplyClient.valueOf valueOf() {
                /*
                    r52 = this;
                    r1 = r52
                    java.lang.String r2 = "geocomplymyiplog_"
                    java.lang.String r3 = "CancelReason"
                    java.lang.Class<java.lang.String> r4 = java.lang.String.class
                    r5 = 0
                    int r0 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0611 }
                    r6 = 16
                    int r0 = r0 >> r6
                    int r0 = r0 + 49
                    int r7 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0611 }
                    int r7 = r7 >> r6
                    int r7 = r7 + 11089
                    r8 = 0
                    long r9 = android.widget.ExpandableListView.getPackedPositionForChild(r8, r8)     // Catch:{ all -> 0x0611 }
                    r11 = 0
                    r13 = 1
                    int r14 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                    int r14 = r14 + r13
                    char r9 = (char) r14     // Catch:{ all -> 0x0611 }
                    java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r7, r9)     // Catch:{ all -> 0x0611 }
                    java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0611 }
                    java.lang.reflect.Method r0 = r0.getMethod(r3, r5)     // Catch:{ all -> 0x0611 }
                    java.lang.Object r0 = r0.invoke(r5, r5)     // Catch:{ all -> 0x0611 }
                    r7 = r0
                    android.content.Context r7 = (android.content.Context) r7     // Catch:{ all -> 0x0611 }
                    long r9 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x061a }
                    java.io.File[] r0 = r1.valueOf     // Catch:{ Exception -> 0x061a }
                    if (r0 == 0) goto L_0x0066
                    int r14 = r0.length     // Catch:{ Exception -> 0x061a }
                    r15 = 0
                    r16 = 0
                L_0x0042:
                    if (r15 >= r14) goto L_0x0068
                    r17 = r0[r15]     // Catch:{ Exception -> 0x061a }
                    java.lang.String r6 = r17.getName()     // Catch:{ Exception -> 0x061a }
                    Params[] r5 = r1.CustomFields     // Catch:{ Exception -> 0x061a }
                    java.lang.String[] r5 = (java.lang.String[]) r5     // Catch:{ Exception -> 0x061a }
                    r5 = r5[r8]     // Catch:{ Exception -> 0x061a }
                    boolean r5 = r6.contains(r5)     // Catch:{ Exception -> 0x061a }
                    if (r5 == 0) goto L_0x0060
                    java.lang.String r5 = "geocomplymyip"
                    boolean r5 = r6.contains(r5)     // Catch:{ Exception -> 0x061a }
                    if (r5 == 0) goto L_0x0060
                    int r16 = r16 + 1
                L_0x0060:
                    int r15 = r15 + 1
                    r5 = 0
                    r6 = 16
                    goto L_0x0042
                L_0x0066:
                    r16 = 0
                L_0x0068:
                    r5 = 2
                    if (r16 == 0) goto L_0x006d
                    int r16 = r16 / 2
                L_0x006d:
                    java.io.File[] r6 = r1.valueOf     // Catch:{ Exception -> 0x061a }
                    int r14 = r6.length     // Catch:{ Exception -> 0x061a }
                    r15 = 0
                L_0x0071:
                    if (r15 >= r14) goto L_0x0605
                    r0 = r6[r15]     // Catch:{ Exception -> 0x061a }
                    java.lang.String r11 = r0.getName()     // Catch:{ Exception -> 0x061a }
                    Params[] r12 = r1.CustomFields     // Catch:{ Exception -> 0x061a }
                    java.lang.String[] r12 = (java.lang.String[]) r12     // Catch:{ Exception -> 0x061a }
                    r12 = r12[r8]     // Catch:{ Exception -> 0x061a }
                    boolean r11 = r11.contains(r12)     // Catch:{ Exception -> 0x061a }
                    if (r11 == 0) goto L_0x05e9
                    java.lang.String r11 = r0.getName()     // Catch:{ Exception -> 0x061a }
                    boolean r0 = r11.contains(r2)     // Catch:{ Exception -> 0x061a }
                    if (r0 == 0) goto L_0x05e9
                    java.lang.String r0 = "_"
                    java.lang.String[] r0 = r11.split(r0)     // Catch:{ Exception -> 0x061a }
                    r0 = r0[r13]     // Catch:{ Exception -> 0x061a }
                    java.lang.String r12 = "geocomplymyipmetadata_"
                    java.lang.String r8 = java.lang.String.valueOf(r0)     // Catch:{ Exception -> 0x061a }
                    java.lang.String r8 = r12.concat(r8)     // Catch:{ Exception -> 0x061a }
                    java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x05e0 }
                    r12[r13] = r8     // Catch:{ all -> 0x05e0 }
                    r16 = 0
                    r12[r16] = r7     // Catch:{ all -> 0x05e0 }
                    long r21 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x05e0 }
                    r19 = 0
                    int r23 = (r21 > r19 ? 1 : (r21 == r19 ? 0 : -1))
                    int r13 = r23 + 53
                    float r22 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x05e0 }
                    r5 = 0
                    r24 = r6
                    int r6 = (r22 > r5 ? 1 : (r22 == r5 ? 0 : -1))
                    int r6 = 9819 - r6
                    long r25 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x05e0 }
                    r27 = -1
                    int r5 = (r25 > r27 ? 1 : (r25 == r27 ? 0 : -1))
                    int r5 = 5591 - r5
                    char r5 = (char) r5     // Catch:{ all -> 0x05e0 }
                    java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r13, r6, r5)     // Catch:{ all -> 0x05e0 }
                    java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x05e0 }
                    r6 = 2
                    java.lang.Class[] r13 = new java.lang.Class[r6]     // Catch:{ all -> 0x05e0 }
                    java.lang.Class<android.content.Context> r6 = android.content.Context.class
                    r16 = 0
                    r13[r16] = r6     // Catch:{ all -> 0x05e0 }
                    r6 = 1
                    r13[r6] = r4     // Catch:{ all -> 0x05e0 }
                    java.lang.reflect.Method r5 = r5.getMethod(r3, r13)     // Catch:{ all -> 0x05e0 }
                    r6 = 0
                    java.lang.Object r5 = r5.invoke(r6, r12)     // Catch:{ all -> 0x05e0 }
                    java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x05e0 }
                    boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x05e0 }
                    java.lang.String r12 = "valueOf"
                    java.lang.String r13 = ""
                    if (r5 == 0) goto L_0x03c0
                    r5 = 2
                    java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x03b7 }
                    r5 = 1
                    r6[r5] = r11     // Catch:{ all -> 0x03b7 }
                    r5 = 0
                    r6[r5] = r7     // Catch:{ all -> 0x03b7 }
                    int r26 = android.view.View.getDefaultSize(r5, r5)     // Catch:{ all -> 0x03b7 }
                    int r5 = r26 + 54
                    int r26 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x03b7 }
                    r27 = r14
                    r18 = 16
                    int r14 = r26 >> 16
                    int r14 = r14 + 9819
                    long r28 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x03b7 }
                    r30 = r9
                    r19 = 0
                    int r9 = (r28 > r19 ? 1 : (r28 == r19 ? 0 : -1))
                    int r9 = r9 + 5589
                    char r9 = (char) r9     // Catch:{ all -> 0x03b7 }
                    java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r14, r9)     // Catch:{ all -> 0x03b7 }
                    java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x03b7 }
                    r9 = 2
                    java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x03b7 }
                    java.lang.Class<android.content.Context> r9 = android.content.Context.class
                    r14 = 0
                    r10[r14] = r9     // Catch:{ all -> 0x03b7 }
                    r9 = 1
                    r10[r9] = r4     // Catch:{ all -> 0x03b7 }
                    java.lang.reflect.Method r5 = r5.getMethod(r3, r10)     // Catch:{ all -> 0x03b7 }
                    r9 = 0
                    java.lang.Object r5 = r5.invoke(r9, r6)     // Catch:{ all -> 0x03b7 }
                    java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x03b7 }
                    boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x03b7 }
                    if (r5 == 0) goto L_0x03c4
                    com.geocomply.client.setData r5 = com.geocomply.client.setData.this     // Catch:{ Exception -> 0x061a }
                    java.util.List r5 = com.geocomply.client.setData.getCode((com.geocomply.client.setData) r5)     // Catch:{ Exception -> 0x061a }
                    boolean r5 = r5.contains(r0)     // Catch:{ Exception -> 0x061a }
                    if (r5 != 0) goto L_0x03c4
                    r5 = 2
                    java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch:{ all -> 0x03ae }
                    r5 = 1
                    r0[r5] = r11     // Catch:{ all -> 0x03ae }
                    r5 = 0
                    r0[r5] = r7     // Catch:{ all -> 0x03ae }
                    int r6 = android.text.TextUtils.indexOf(r13, r13, r5, r5)     // Catch:{ all -> 0x03ae }
                    int r6 = r6 + 43
                    int r9 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x03ae }
                    r10 = 16
                    int r9 = r9 >> r10
                    int r9 = r9 + 10252
                    int r10 = android.view.KeyEvent.normalizeMetaState(r5)     // Catch:{ all -> 0x03ae }
                    char r5 = (char) r10     // Catch:{ all -> 0x03ae }
                    java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r6, r9, r5)     // Catch:{ all -> 0x03ae }
                    java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x03ae }
                    r6 = 2
                    java.lang.Class[] r9 = new java.lang.Class[r6]     // Catch:{ all -> 0x03ae }
                    java.lang.Class<android.content.Context> r6 = android.content.Context.class
                    r10 = 0
                    r9[r10] = r6     // Catch:{ all -> 0x03ae }
                    r6 = 1
                    r9[r6] = r4     // Catch:{ all -> 0x03ae }
                    java.lang.reflect.Method r5 = r5.getMethod(r12, r9)     // Catch:{ all -> 0x03ae }
                    r9 = 0
                    java.lang.Object r0 = r5.invoke(r9, r0)     // Catch:{ all -> 0x03ae }
                    r51 = r0
                    java.lang.String[] r51 = (java.lang.String[]) r51     // Catch:{ all -> 0x03ae }
                    r5 = 2
                    java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch:{ all -> 0x03a5 }
                    r0[r6] = r8     // Catch:{ all -> 0x03a5 }
                    r5 = 0
                    r0[r5] = r7     // Catch:{ all -> 0x03a5 }
                    int r6 = android.graphics.ImageFormat.getBitsPerPixel(r5)     // Catch:{ all -> 0x03a5 }
                    int r6 = r6 + 55
                    r9 = 0
                    int r14 = android.widget.ExpandableListView.getPackedPositionType(r9)     // Catch:{ all -> 0x03a5 }
                    int r14 = r14 + 9819
                    r9 = 48
                    int r10 = android.text.TextUtils.indexOf(r13, r9, r5)     // Catch:{ all -> 0x03a5 }
                    int r5 = 5589 - r10
                    char r5 = (char) r5     // Catch:{ all -> 0x03a5 }
                    java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r6, r14, r5)     // Catch:{ all -> 0x03a5 }
                    java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x03a5 }
                    java.lang.String r6 = "BuildConfig"
                    r9 = 2
                    java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x03a5 }
                    java.lang.Class<android.content.Context> r9 = android.content.Context.class
                    r14 = 0
                    r10[r14] = r9     // Catch:{ all -> 0x03a5 }
                    r9 = 1
                    r10[r9] = r4     // Catch:{ all -> 0x03a5 }
                    java.lang.reflect.Method r5 = r5.getMethod(r6, r10)     // Catch:{ all -> 0x03a5 }
                    r6 = 0
                    java.lang.Object r0 = r5.invoke(r6, r0)     // Catch:{ all -> 0x03a5 }
                    java.lang.String[] r0 = (java.lang.String[]) r0     // Catch:{ all -> 0x03a5 }
                    com.geocomply.client.setData r5 = com.geocomply.client.setData.this     // Catch:{ Exception -> 0x061a }
                    java.lang.String r5 = com.geocomply.client.setData.CancelReason((com.geocomply.client.setData) r5)     // Catch:{ Exception -> 0x061a }
                    boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch:{ Exception -> 0x061a }
                    if (r5 != 0) goto L_0x02ff
                    com.geocomply.internal.onBluetoothDisable r5 = new com.geocomply.internal.onBluetoothDisable     // Catch:{ Exception -> 0x061a }
                    r6 = 0
                    r5.<init>(r7, r6)     // Catch:{ Exception -> 0x061a }
                    com.geocomply.client.setData r6 = com.geocomply.client.setData.this     // Catch:{ Exception -> 0x061a }
                    java.lang.String r6 = com.geocomply.client.setData.CancelReason((com.geocomply.client.setData) r6)     // Catch:{ Exception -> 0x061a }
                    java.lang.String r33 = com.geocomply.client.setData.valueOf((java.lang.String) r6)     // Catch:{ Exception -> 0x061a }
                    r6 = 0
                    r34 = r0[r6]     // Catch:{ Exception -> 0x061a }
                    r6 = 1
                    r35 = r0[r6]     // Catch:{ Exception -> 0x061a }
                    r6 = 2
                    r36 = r0[r6]     // Catch:{ Exception -> 0x061a }
                    r6 = 3
                    r37 = r0[r6]     // Catch:{ Exception -> 0x061a }
                    r6 = 4
                    r38 = r0[r6]     // Catch:{ Exception -> 0x061a }
                    r6 = 5
                    r39 = r0[r6]     // Catch:{ Exception -> 0x061a }
                    r6 = 6
                    r40 = r0[r6]     // Catch:{ Exception -> 0x061a }
                    r6 = 7
                    r41 = r0[r6]     // Catch:{ Exception -> 0x061a }
                    r6 = 8
                    r42 = r0[r6]     // Catch:{ Exception -> 0x061a }
                    r6 = 9
                    r43 = r0[r6]     // Catch:{ Exception -> 0x061a }
                    r6 = 10
                    r44 = r0[r6]     // Catch:{ Exception -> 0x061a }
                    r6 = 11
                    r45 = r0[r6]     // Catch:{ Exception -> 0x061a }
                    r6 = 12
                    r46 = r0[r6]     // Catch:{ Exception -> 0x061a }
                    r6 = 13
                    r47 = r0[r6]     // Catch:{ Exception -> 0x061a }
                    r6 = 14
                    r48 = r0[r6]     // Catch:{ Exception -> 0x061a }
                    r6 = 15
                    r49 = r0[r6]     // Catch:{ Exception -> 0x061a }
                    r6 = 16
                    r50 = r0[r6]     // Catch:{ Exception -> 0x061a }
                    r32 = r5
                    java.lang.Object r0 = r32.valueOf(r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51)     // Catch:{ Exception -> 0x061a }
                    if (r0 == 0) goto L_0x05ef
                    org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0239 }
                    java.lang.String r0 = (java.lang.String) r0     // Catch:{ JSONException -> 0x0239 }
                    r5.<init>(r0)     // Catch:{ JSONException -> 0x0239 }
                    java.lang.String r0 = "code"
                    r6 = -1
                    int r0 = r5.optInt(r0, r6)     // Catch:{ JSONException -> 0x0239 }
                    com.geocomply.client.Error r5 = com.geocomply.client.Error.NETWORK_CONNECTION     // Catch:{ JSONException -> 0x0239 }
                    int r5 = r5.getCode()     // Catch:{ JSONException -> 0x0239 }
                    if (r0 != r5) goto L_0x023d
                    goto L_0x05ef
                L_0x0236:
                    r0 = move-exception
                    goto L_0x02bf
                L_0x0239:
                    r0 = move-exception
                    r0.printStackTrace()     // Catch:{ Exception -> 0x0236 }
                L_0x023d:
                    r5 = 2
                    java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch:{ all -> 0x02b6 }
                    r5 = 1
                    r0[r5] = r11     // Catch:{ all -> 0x02b6 }
                    r5 = 0
                    r0[r5] = r7     // Catch:{ all -> 0x02b6 }
                    int r6 = android.text.TextUtils.indexOf(r13, r13, r5)     // Catch:{ all -> 0x02b6 }
                    int r6 = 54 - r6
                    int r9 = android.text.TextUtils.getOffsetBefore(r13, r5)     // Catch:{ all -> 0x02b6 }
                    int r5 = 9819 - r9
                    int r9 = android.view.MotionEvent.axisFromString(r13)     // Catch:{ all -> 0x02b6 }
                    int r9 = r9 + 5591
                    char r9 = (char) r9     // Catch:{ all -> 0x02b6 }
                    java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r6, r5, r9)     // Catch:{ all -> 0x02b6 }
                    java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x02b6 }
                    r6 = 2
                    java.lang.Class[] r9 = new java.lang.Class[r6]     // Catch:{ all -> 0x02b6 }
                    java.lang.Class<android.content.Context> r6 = android.content.Context.class
                    r10 = 0
                    r9[r10] = r6     // Catch:{ all -> 0x02b6 }
                    r6 = 1
                    r9[r6] = r4     // Catch:{ all -> 0x02b6 }
                    java.lang.reflect.Method r5 = r5.getMethod(r12, r9)     // Catch:{ all -> 0x02b6 }
                    r9 = 0
                    r5.invoke(r9, r0)     // Catch:{ all -> 0x02b6 }
                    r5 = 2
                    java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch:{ all -> 0x02ad }
                    r0[r6] = r8     // Catch:{ all -> 0x02ad }
                    r5 = 0
                    r0[r5] = r7     // Catch:{ all -> 0x02ad }
                    int r5 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x02ad }
                    r6 = 16
                    int r5 = r5 >> r6
                    int r5 = r5 + 54
                    int r8 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x02ad }
                    byte r8 = (byte) r8     // Catch:{ all -> 0x02ad }
                    int r8 = r8 + 9820
                    int r9 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x02ad }
                    int r9 = r9 >> r6
                    int r6 = 5590 - r9
                    char r6 = (char) r6     // Catch:{ all -> 0x02ad }
                    java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r8, r6)     // Catch:{ all -> 0x02ad }
                    java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x02ad }
                    r6 = 2
                    java.lang.Class[] r8 = new java.lang.Class[r6]     // Catch:{ all -> 0x02ad }
                    java.lang.Class<android.content.Context> r6 = android.content.Context.class
                    r9 = 0
                    r8[r9] = r6     // Catch:{ all -> 0x02ad }
                    r6 = 1
                    r8[r6] = r4     // Catch:{ all -> 0x02ad }
                    java.lang.reflect.Method r5 = r5.getMethod(r12, r8)     // Catch:{ all -> 0x02ad }
                    r6 = 0
                    r5.invoke(r6, r0)     // Catch:{ all -> 0x02ad }
                    goto L_0x05ef
                L_0x02ad:
                    r0 = move-exception
                    java.lang.Throwable r5 = r0.getCause()     // Catch:{ Exception -> 0x0236 }
                    if (r5 == 0) goto L_0x02b5
                    throw r5     // Catch:{ Exception -> 0x0236 }
                L_0x02b5:
                    throw r0     // Catch:{ Exception -> 0x0236 }
                L_0x02b6:
                    r0 = move-exception
                    java.lang.Throwable r5 = r0.getCause()     // Catch:{ Exception -> 0x0236 }
                    if (r5 == 0) goto L_0x02be
                    throw r5     // Catch:{ Exception -> 0x0236 }
                L_0x02be:
                    throw r0     // Catch:{ Exception -> 0x0236 }
                L_0x02bf:
                    java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x061a }
                    r5 = 1
                    java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x02f6 }
                    r5 = 0
                    r6[r5] = r0     // Catch:{ all -> 0x02f6 }
                    int r0 = android.view.View.MeasureSpec.getMode(r5)     // Catch:{ all -> 0x02f6 }
                    int r0 = r0 + 43
                    r5 = 48
                    char r8 = android.text.AndroidCharacter.getMirror(r5)     // Catch:{ all -> 0x02f6 }
                    int r8 = 10300 - r8
                    int r5 = android.text.TextUtils.indexOf(r13, r5)     // Catch:{ all -> 0x02f6 }
                    int r5 = -1 - r5
                    char r5 = (char) r5     // Catch:{ all -> 0x02f6 }
                    java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r8, r5)     // Catch:{ all -> 0x02f6 }
                    java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x02f6 }
                    java.lang.String r5 = "values"
                    r8 = 1
                    java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x02f6 }
                    r8 = 0
                    r9[r8] = r4     // Catch:{ all -> 0x02f6 }
                    java.lang.reflect.Method r0 = r0.getMethod(r5, r9)     // Catch:{ all -> 0x02f6 }
                    r5 = 0
                    r0.invoke(r5, r6)     // Catch:{ all -> 0x02f6 }
                    goto L_0x05ef
                L_0x02f6:
                    r0 = move-exception
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x061a }
                    if (r2 == 0) goto L_0x02fe
                    throw r2     // Catch:{ Exception -> 0x061a }
                L_0x02fe:
                    throw r0     // Catch:{ Exception -> 0x061a }
                L_0x02ff:
                    com.geocomply.client.setData r5 = com.geocomply.client.setData.this     // Catch:{ Exception -> 0x061a }
                    java.lang.String r5 = com.geocomply.client.setData.CancelReason((com.geocomply.client.setData) r5)     // Catch:{ Exception -> 0x061a }
                    android.text.TextUtils.isEmpty(r5)     // Catch:{ Exception -> 0x061a }
                    if (r0 == 0) goto L_0x031e
                    int r5 = r0.length     // Catch:{ Exception -> 0x061a }
                    r6 = 14
                    if (r5 >= r6) goto L_0x05ef
                    com.geocomply.client.setData r5 = com.geocomply.client.setData.this     // Catch:{ Exception -> 0x061a }
                    java.util.List r5 = com.geocomply.client.setData.getCode((com.geocomply.client.setData) r5)     // Catch:{ Exception -> 0x061a }
                    r6 = 0
                    r0 = r0[r6]     // Catch:{ Exception -> 0x061a }
                    boolean r0 = r5.contains(r0)     // Catch:{ Exception -> 0x061a }
                    if (r0 != 0) goto L_0x05ef
                L_0x031e:
                    r5 = 2
                    java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch:{ all -> 0x039c }
                    r5 = 1
                    r0[r5] = r11     // Catch:{ all -> 0x039c }
                    r5 = 0
                    r0[r5] = r7     // Catch:{ all -> 0x039c }
                    long r9 = android.widget.ExpandableListView.getPackedPositionForGroup(r5)     // Catch:{ all -> 0x039c }
                    r19 = 0
                    int r6 = (r9 > r19 ? 1 : (r9 == r19 ? 0 : -1))
                    int r6 = r6 + 54
                    int r9 = android.view.View.MeasureSpec.getMode(r5)     // Catch:{ all -> 0x039c }
                    int r9 = 9819 - r9
                    int r10 = android.view.Gravity.getAbsoluteGravity(r5, r5)     // Catch:{ all -> 0x039c }
                    int r10 = r10 + 5590
                    char r5 = (char) r10     // Catch:{ all -> 0x039c }
                    java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r6, r9, r5)     // Catch:{ all -> 0x039c }
                    java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x039c }
                    r6 = 2
                    java.lang.Class[] r9 = new java.lang.Class[r6]     // Catch:{ all -> 0x039c }
                    java.lang.Class<android.content.Context> r6 = android.content.Context.class
                    r10 = 0
                    r9[r10] = r6     // Catch:{ all -> 0x039c }
                    r6 = 1
                    r9[r6] = r4     // Catch:{ all -> 0x039c }
                    java.lang.reflect.Method r5 = r5.getMethod(r12, r9)     // Catch:{ all -> 0x039c }
                    r9 = 0
                    r5.invoke(r9, r0)     // Catch:{ all -> 0x039c }
                    r5 = 2
                    java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch:{ all -> 0x0393 }
                    r0[r6] = r8     // Catch:{ all -> 0x0393 }
                    r5 = 0
                    r0[r5] = r7     // Catch:{ all -> 0x0393 }
                    int r5 = android.view.MotionEvent.axisFromString(r13)     // Catch:{ all -> 0x0393 }
                    int r5 = 53 - r5
                    long r8 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0393 }
                    r10 = 0
                    int r6 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                    int r6 = 9820 - r6
                    long r8 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0393 }
                    int r13 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                    int r8 = 5591 - r13
                    char r8 = (char) r8     // Catch:{ all -> 0x0393 }
                    java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r6, r8)     // Catch:{ all -> 0x0393 }
                    java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0393 }
                    r6 = 2
                    java.lang.Class[] r8 = new java.lang.Class[r6]     // Catch:{ all -> 0x0393 }
                    java.lang.Class<android.content.Context> r6 = android.content.Context.class
                    r9 = 0
                    r8[r9] = r6     // Catch:{ all -> 0x0393 }
                    r6 = 1
                    r8[r6] = r4     // Catch:{ all -> 0x0393 }
                    java.lang.reflect.Method r5 = r5.getMethod(r12, r8)     // Catch:{ all -> 0x0393 }
                    r6 = 0
                    r5.invoke(r6, r0)     // Catch:{ all -> 0x0393 }
                    goto L_0x05ef
                L_0x0393:
                    r0 = move-exception
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x061a }
                    if (r2 == 0) goto L_0x039b
                    throw r2     // Catch:{ Exception -> 0x061a }
                L_0x039b:
                    throw r0     // Catch:{ Exception -> 0x061a }
                L_0x039c:
                    r0 = move-exception
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x061a }
                    if (r2 == 0) goto L_0x03a4
                    throw r2     // Catch:{ Exception -> 0x061a }
                L_0x03a4:
                    throw r0     // Catch:{ Exception -> 0x061a }
                L_0x03a5:
                    r0 = move-exception
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x061a }
                    if (r2 == 0) goto L_0x03ad
                    throw r2     // Catch:{ Exception -> 0x061a }
                L_0x03ad:
                    throw r0     // Catch:{ Exception -> 0x061a }
                L_0x03ae:
                    r0 = move-exception
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x061a }
                    if (r2 == 0) goto L_0x03b6
                    throw r2     // Catch:{ Exception -> 0x061a }
                L_0x03b6:
                    throw r0     // Catch:{ Exception -> 0x061a }
                L_0x03b7:
                    r0 = move-exception
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x061a }
                    if (r2 == 0) goto L_0x03bf
                    throw r2     // Catch:{ Exception -> 0x061a }
                L_0x03bf:
                    throw r0     // Catch:{ Exception -> 0x061a }
                L_0x03c0:
                    r30 = r9
                    r27 = r14
                L_0x03c4:
                    r5 = 2
                    java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x05d7 }
                    r5 = 1
                    r6[r5] = r8     // Catch:{ all -> 0x05d7 }
                    r5 = 0
                    r6[r5] = r7     // Catch:{ all -> 0x05d7 }
                    int r5 = android.text.TextUtils.indexOf(r13, r13)     // Catch:{ all -> 0x05d7 }
                    int r5 = 54 - r5
                    int r9 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x05d7 }
                    r10 = 16
                    int r9 = r9 >> r10
                    int r9 = 9819 - r9
                    int r10 = android.text.TextUtils.getTrimmedLength(r13)     // Catch:{ all -> 0x05d7 }
                    int r10 = r10 + 5590
                    char r10 = (char) r10     // Catch:{ all -> 0x05d7 }
                    java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r9, r10)     // Catch:{ all -> 0x05d7 }
                    java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x05d7 }
                    r9 = 2
                    java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x05d7 }
                    java.lang.Class<android.content.Context> r9 = android.content.Context.class
                    r14 = 0
                    r10[r14] = r9     // Catch:{ all -> 0x05d7 }
                    r9 = 1
                    r10[r9] = r4     // Catch:{ all -> 0x05d7 }
                    java.lang.reflect.Method r5 = r5.getMethod(r3, r10)     // Catch:{ all -> 0x05d7 }
                    r9 = 0
                    java.lang.Object r5 = r5.invoke(r9, r6)     // Catch:{ all -> 0x05d7 }
                    java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x05d7 }
                    boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x05d7 }
                    if (r5 != 0) goto L_0x0493
                    r5 = 2
                    java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x048a }
                    r5 = 1
                    r6[r5] = r11     // Catch:{ all -> 0x048a }
                    r5 = 0
                    r6[r5] = r7     // Catch:{ all -> 0x048a }
                    r9 = 48
                    int r10 = android.text.TextUtils.indexOf(r13, r9, r5)     // Catch:{ all -> 0x048a }
                    int r10 = r10 + 55
                    int r9 = android.graphics.Color.red(r5)     // Catch:{ all -> 0x048a }
                    int r9 = r9 + 9819
                    int r5 = android.os.Process.getGidForName(r13)     // Catch:{ all -> 0x048a }
                    int r5 = r5 + 5591
                    char r5 = (char) r5     // Catch:{ all -> 0x048a }
                    java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r10, r9, r5)     // Catch:{ all -> 0x048a }
                    java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x048a }
                    r9 = 2
                    java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x048a }
                    java.lang.Class<android.content.Context> r9 = android.content.Context.class
                    r14 = 0
                    r10[r14] = r9     // Catch:{ all -> 0x048a }
                    r9 = 1
                    r10[r9] = r4     // Catch:{ all -> 0x048a }
                    java.lang.reflect.Method r5 = r5.getMethod(r3, r10)     // Catch:{ all -> 0x048a }
                    r9 = 0
                    java.lang.Object r5 = r5.invoke(r9, r6)     // Catch:{ all -> 0x048a }
                    java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x048a }
                    boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x048a }
                    if (r5 == 0) goto L_0x0493
                    r5 = 2
                    java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch:{ all -> 0x0481 }
                    r5 = 1
                    r0[r5] = r11     // Catch:{ all -> 0x0481 }
                    r5 = 0
                    r0[r5] = r7     // Catch:{ all -> 0x0481 }
                    int r6 = android.view.KeyEvent.keyCodeFromString(r13)     // Catch:{ all -> 0x0481 }
                    int r6 = r6 + 54
                    r8 = 48
                    int r8 = android.text.TextUtils.lastIndexOf(r13, r8, r5)     // Catch:{ all -> 0x0481 }
                    int r8 = r8 + 9820
                    r9 = 0
                    float r10 = android.util.TypedValue.complexToFraction(r5, r9, r9)     // Catch:{ all -> 0x0481 }
                    int r5 = (r10 > r9 ? 1 : (r10 == r9 ? 0 : -1))
                    int r5 = 5590 - r5
                    char r5 = (char) r5     // Catch:{ all -> 0x0481 }
                    java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r6, r8, r5)     // Catch:{ all -> 0x0481 }
                    java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0481 }
                    r6 = 2
                    java.lang.Class[] r8 = new java.lang.Class[r6]     // Catch:{ all -> 0x0481 }
                    java.lang.Class<android.content.Context> r6 = android.content.Context.class
                    r9 = 0
                    r8[r9] = r6     // Catch:{ all -> 0x0481 }
                    r6 = 1
                    r8[r6] = r4     // Catch:{ all -> 0x0481 }
                    java.lang.reflect.Method r5 = r5.getMethod(r12, r8)     // Catch:{ all -> 0x0481 }
                    r6 = 0
                    r5.invoke(r6, r0)     // Catch:{ all -> 0x0481 }
                    goto L_0x05ef
                L_0x0481:
                    r0 = move-exception
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x061a }
                    if (r2 == 0) goto L_0x0489
                    throw r2     // Catch:{ Exception -> 0x061a }
                L_0x0489:
                    throw r0     // Catch:{ Exception -> 0x061a }
                L_0x048a:
                    r0 = move-exception
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x061a }
                    if (r2 == 0) goto L_0x0492
                    throw r2     // Catch:{ Exception -> 0x061a }
                L_0x0492:
                    throw r0     // Catch:{ Exception -> 0x061a }
                L_0x0493:
                    r5 = 2
                    java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x05ce }
                    r5 = 1
                    r6[r5] = r8     // Catch:{ all -> 0x05ce }
                    r5 = 0
                    r6[r5] = r7     // Catch:{ all -> 0x05ce }
                    long r9 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x05ce }
                    r19 = 0
                    int r14 = (r9 > r19 ? 1 : (r9 == r19 ? 0 : -1))
                    int r14 = r14 + 53
                    int r9 = android.text.TextUtils.indexOf(r13, r13, r5, r5)     // Catch:{ all -> 0x05ce }
                    int r5 = 9819 - r9
                    int r9 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x05ce }
                    r10 = 16
                    int r9 = r9 >> r10
                    int r9 = 5590 - r9
                    char r9 = (char) r9     // Catch:{ all -> 0x05ce }
                    java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r14, r5, r9)     // Catch:{ all -> 0x05ce }
                    java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x05ce }
                    r9 = 2
                    java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x05ce }
                    java.lang.Class<android.content.Context> r9 = android.content.Context.class
                    r14 = 0
                    r10[r14] = r9     // Catch:{ all -> 0x05ce }
                    r9 = 1
                    r10[r9] = r4     // Catch:{ all -> 0x05ce }
                    java.lang.reflect.Method r5 = r5.getMethod(r3, r10)     // Catch:{ all -> 0x05ce }
                    r9 = 0
                    java.lang.Object r5 = r5.invoke(r9, r6)     // Catch:{ all -> 0x05ce }
                    java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x05ce }
                    boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x05ce }
                    if (r5 == 0) goto L_0x0564
                    r5 = 2
                    java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x055b }
                    r5 = 1
                    r6[r5] = r11     // Catch:{ all -> 0x055b }
                    r5 = 0
                    r6[r5] = r7     // Catch:{ all -> 0x055b }
                    int r9 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x055b }
                    r10 = 16
                    int r9 = r9 >> r10
                    int r9 = r9 + 54
                    int r14 = android.view.KeyEvent.getDeadChar(r5, r5)     // Catch:{ all -> 0x055b }
                    int r14 = r14 + 9819
                    int r5 = android.os.Process.myPid()     // Catch:{ all -> 0x055b }
                    int r5 = r5 >> 22
                    int r5 = r5 + 5590
                    char r5 = (char) r5     // Catch:{ all -> 0x055b }
                    java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r9, r14, r5)     // Catch:{ all -> 0x055b }
                    java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x055b }
                    r9 = 2
                    java.lang.Class[] r14 = new java.lang.Class[r9]     // Catch:{ all -> 0x055b }
                    java.lang.Class<android.content.Context> r9 = android.content.Context.class
                    r16 = 0
                    r14[r16] = r9     // Catch:{ all -> 0x055b }
                    r9 = 1
                    r14[r9] = r4     // Catch:{ all -> 0x055b }
                    java.lang.reflect.Method r5 = r5.getMethod(r3, r14)     // Catch:{ all -> 0x055b }
                    r9 = 0
                    java.lang.Object r5 = r5.invoke(r9, r6)     // Catch:{ all -> 0x055b }
                    java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x055b }
                    boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x055b }
                    if (r5 != 0) goto L_0x0566
                    r5 = 2
                    java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch:{ all -> 0x0552 }
                    r5 = 1
                    r0[r5] = r8     // Catch:{ all -> 0x0552 }
                    r5 = 0
                    r0[r5] = r7     // Catch:{ all -> 0x0552 }
                    int r6 = android.view.View.getDefaultSize(r5, r5)     // Catch:{ all -> 0x0552 }
                    int r6 = r6 + 54
                    int r8 = android.view.KeyEvent.keyCodeFromString(r13)     // Catch:{ all -> 0x0552 }
                    int r8 = 9819 - r8
                    int r9 = android.view.View.getDefaultSize(r5, r5)     // Catch:{ all -> 0x0552 }
                    int r5 = 5590 - r9
                    char r5 = (char) r5     // Catch:{ all -> 0x0552 }
                    java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r6, r8, r5)     // Catch:{ all -> 0x0552 }
                    java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0552 }
                    r6 = 2
                    java.lang.Class[] r8 = new java.lang.Class[r6]     // Catch:{ all -> 0x0552 }
                    java.lang.Class<android.content.Context> r6 = android.content.Context.class
                    r9 = 0
                    r8[r9] = r6     // Catch:{ all -> 0x0552 }
                    r6 = 1
                    r8[r6] = r4     // Catch:{ all -> 0x0552 }
                    java.lang.reflect.Method r5 = r5.getMethod(r12, r8)     // Catch:{ all -> 0x0552 }
                    r6 = 0
                    r5.invoke(r6, r0)     // Catch:{ all -> 0x0552 }
                    goto L_0x0579
                L_0x0552:
                    r0 = move-exception
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x061a }
                    if (r2 == 0) goto L_0x055a
                    throw r2     // Catch:{ Exception -> 0x061a }
                L_0x055a:
                    throw r0     // Catch:{ Exception -> 0x061a }
                L_0x055b:
                    r0 = move-exception
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x061a }
                    if (r2 == 0) goto L_0x0563
                    throw r2     // Catch:{ Exception -> 0x061a }
                L_0x0563:
                    throw r0     // Catch:{ Exception -> 0x061a }
                L_0x0564:
                    r10 = 16
                L_0x0566:
                    com.geocomply.client.setData r5 = com.geocomply.client.setData.this     // Catch:{ Exception -> 0x061a }
                    java.util.List r5 = com.geocomply.client.setData.getCode((com.geocomply.client.setData) r5)     // Catch:{ Exception -> 0x061a }
                    boolean r0 = r5.contains(r0)     // Catch:{ Exception -> 0x061a }
                    if (r0 == 0) goto L_0x057d
                    boolean r0 = r11.contains(r2)     // Catch:{ Exception -> 0x061a }
                    if (r0 != 0) goto L_0x0579
                    goto L_0x057d
                L_0x0579:
                    r6 = 2
                    r9 = 1
                    goto L_0x05f3
                L_0x057d:
                    r5 = 2
                    java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch:{ all -> 0x05c5 }
                    r5 = 1
                    r0[r5] = r11     // Catch:{ all -> 0x05c5 }
                    r5 = 0
                    r0[r5] = r7     // Catch:{ all -> 0x05c5 }
                    int r6 = android.view.KeyEvent.getDeadChar(r5, r5)     // Catch:{ all -> 0x05c5 }
                    int r6 = 54 - r6
                    long r8 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x05c5 }
                    r18 = 0
                    int r12 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
                    int r12 = r12 + 9818
                    r8 = 48
                    int r8 = android.text.TextUtils.lastIndexOf(r13, r8, r5)     // Catch:{ all -> 0x05c5 }
                    int r8 = r8 + 5591
                    char r5 = (char) r8     // Catch:{ all -> 0x05c5 }
                    java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r6, r12, r5)     // Catch:{ all -> 0x05c5 }
                    java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x05c5 }
                    r6 = 2
                    java.lang.Class[] r8 = new java.lang.Class[r6]     // Catch:{ all -> 0x05c5 }
                    java.lang.Class<android.content.Context> r9 = android.content.Context.class
                    r12 = 0
                    r8[r12] = r9     // Catch:{ all -> 0x05c5 }
                    r9 = 1
                    r8[r9] = r4     // Catch:{ all -> 0x05c5 }
                    java.lang.reflect.Method r5 = r5.getMethod(r3, r8)     // Catch:{ all -> 0x05c5 }
                    r8 = 0
                    java.lang.Object r0 = r5.invoke(r8, r0)     // Catch:{ all -> 0x05c5 }
                    java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x05c5 }
                    boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x05c5 }
                    if (r0 != 0) goto L_0x05f6
                    r11.contains(r2)     // Catch:{ Exception -> 0x061a }
                    goto L_0x05f6
                L_0x05c5:
                    r0 = move-exception
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x061a }
                    if (r2 == 0) goto L_0x05cd
                    throw r2     // Catch:{ Exception -> 0x061a }
                L_0x05cd:
                    throw r0     // Catch:{ Exception -> 0x061a }
                L_0x05ce:
                    r0 = move-exception
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x061a }
                    if (r2 == 0) goto L_0x05d6
                    throw r2     // Catch:{ Exception -> 0x061a }
                L_0x05d6:
                    throw r0     // Catch:{ Exception -> 0x061a }
                L_0x05d7:
                    r0 = move-exception
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x061a }
                    if (r2 == 0) goto L_0x05df
                    throw r2     // Catch:{ Exception -> 0x061a }
                L_0x05df:
                    throw r0     // Catch:{ Exception -> 0x061a }
                L_0x05e0:
                    r0 = move-exception
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x061a }
                    if (r2 == 0) goto L_0x05e8
                    throw r2     // Catch:{ Exception -> 0x061a }
                L_0x05e8:
                    throw r0     // Catch:{ Exception -> 0x061a }
                L_0x05e9:
                    r24 = r6
                    r30 = r9
                    r27 = r14
                L_0x05ef:
                    r6 = 2
                    r9 = 1
                    r10 = 16
                L_0x05f3:
                    r12 = 0
                    r18 = 0
                L_0x05f6:
                    int r15 = r15 + 1
                    r11 = r18
                    r6 = r24
                    r14 = r27
                    r9 = r30
                    r5 = 2
                    r8 = 0
                    r13 = 1
                    goto L_0x0071
                L_0x0605:
                    r30 = r9
                    long r2 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x061a }
                    long r2 = r2 - r30
                    r4 = 1000(0x3e8, double:4.94E-321)
                    long r2 = r2 / r4
                    goto L_0x061a
                L_0x0611:
                    r0 = move-exception
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x061a }
                    if (r2 == 0) goto L_0x0619
                    throw r2     // Catch:{ Exception -> 0x061a }
                L_0x0619:
                    throw r0     // Catch:{ Exception -> 0x061a }
                L_0x061a:
                    r2 = 0
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setData.AnonymousClass4.valueOf():com.geocomply.internal.GeoComplyClient$valueOf");
            }
        }.getCode(fileArr);
        StringBuilder sb2 = new StringBuilder("PushIpLog@");
        sb2.append(toString());
        toString.getCode().CancelReason(code.BuildConfig(sb2.toString()).CancelReason(30000));
        int i12 = CustomFields + 61;
        keySet = i12 % 128;
        int i13 = i12 % 2;
    }

    public static void BuildConfig(String str) {
        Throwable cause;
        Class<String> cls = String.class;
        int i10 = keySet + 13;
        CustomFields = i10 % 128;
        if ((i10 % 2 != 0 ? '>' : Matrix.MATRIX_TYPE_ZERO) != '>') {
            try {
                Object invoke = ((Class) getCode.CancelReason((ViewConfiguration.getLongPressTimeout() >> 16) + 49, 11089 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null);
                if (invoke != null) {
                    try {
                        Object[] objArr = new Object[2];
                        objArr[1] = "geocomplymyiplog_".concat(String.valueOf(str));
                        objArr[0] = invoke;
                        ((Class) getCode.CancelReason('f' - AndroidCharacter.getMirror('0'), (Process.myPid() >> 22) + 9819, (char) (5590 - View.MeasureSpec.makeMeasureSpec(0, 0)))).getMethod("valueOf", new Class[]{Context.class, cls}).invoke((Object) null, objArr);
                        try {
                            Object[] objArr2 = new Object[2];
                            objArr2[1] = "geocomplymyipmetadata_".concat(String.valueOf(str));
                            objArr2[0] = invoke;
                            ((Class) getCode.CancelReason((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 54, TextUtils.getOffsetBefore("", 0) + 9819, (char) ((Process.myPid() >> 22) + 5590))).getMethod("valueOf", new Class[]{Context.class, cls}).invoke((Object) null, objArr2);
                        } catch (Throwable th2) {
                            if (cause != null) {
                                throw cause;
                            }
                            throw th2;
                        }
                    } finally {
                        cause = th2.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                    }
                }
                int i11 = keySet + 21;
                CustomFields = i11 % 128;
                int i12 = i11 % 2;
            } finally {
                Throwable cause2 = th.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
            }
        } else {
            try {
                ((Class) getCode.CancelReason((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 48, (ViewConfiguration.getTapTimeout() >> 16) + 11089, (char) TextUtils.indexOf("", "", 0, 0))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null);
                try {
                    throw null;
                } catch (Throwable th3) {
                    throw th3;
                }
            } catch (Throwable th4) {
                Throwable cause3 = th4.getCause();
                if (cause3 != null) {
                    throw cause3;
                }
                throw th4;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void BuildConfig(java.lang.String r12, int[] r13, boolean r14, java.lang.Object[] r15) {
        /*
            if (r12 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r12 = r12.getBytes(r0)
        L_0x0008:
            byte[] r12 = (byte[]) r12
            java.lang.Object r0 = com.geocomply.internal.WorkContinuation.valueOf
            monitor-enter(r0)
            r1 = 0
            r2 = r13[r1]     // Catch:{ all -> 0x008b }
            r3 = 1
            r4 = r13[r3]     // Catch:{ all -> 0x008b }
            r5 = 2
            r6 = r13[r5]     // Catch:{ all -> 0x008b }
            r7 = 3
            r7 = r13[r7]     // Catch:{ all -> 0x008b }
            char[] r8 = getMessage     // Catch:{ all -> 0x008b }
            char[] r9 = new char[r4]     // Catch:{ all -> 0x008b }
            java.lang.System.arraycopy(r8, r2, r9, r1, r4)     // Catch:{ all -> 0x008b }
            if (r12 == 0) goto L_0x0047
            char[] r2 = new char[r4]     // Catch:{ all -> 0x008b }
            com.geocomply.internal.WorkContinuation.values = r1     // Catch:{ all -> 0x008b }
            r8 = 0
        L_0x0027:
            int r10 = com.geocomply.internal.WorkContinuation.values     // Catch:{ all -> 0x008b }
            if (r10 >= r4) goto L_0x0046
            byte r11 = r12[r10]     // Catch:{ all -> 0x008b }
            if (r11 != r3) goto L_0x0038
            char r11 = r9[r10]     // Catch:{ all -> 0x008b }
            int r11 = r11 << r3
            int r11 = r11 + r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch:{ all -> 0x008b }
            r2[r10] = r8     // Catch:{ all -> 0x008b }
            goto L_0x003f
        L_0x0038:
            char r11 = r9[r10]     // Catch:{ all -> 0x008b }
            int r11 = r11 << r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch:{ all -> 0x008b }
            r2[r10] = r8     // Catch:{ all -> 0x008b }
        L_0x003f:
            char r8 = r2[r10]     // Catch:{ all -> 0x008b }
            int r10 = r10 + 1
            com.geocomply.internal.WorkContinuation.values = r10     // Catch:{ all -> 0x008b }
            goto L_0x0027
        L_0x0046:
            r9 = r2
        L_0x0047:
            if (r7 <= 0) goto L_0x0056
            char[] r12 = new char[r4]     // Catch:{ all -> 0x008b }
            java.lang.System.arraycopy(r9, r1, r12, r1, r4)     // Catch:{ all -> 0x008b }
            int r2 = r4 - r7
            java.lang.System.arraycopy(r12, r1, r9, r2, r7)     // Catch:{ all -> 0x008b }
            java.lang.System.arraycopy(r12, r7, r9, r1, r2)     // Catch:{ all -> 0x008b }
        L_0x0056:
            if (r14 == 0) goto L_0x006d
            char[] r12 = new char[r4]     // Catch:{ all -> 0x008b }
            com.geocomply.internal.WorkContinuation.values = r1     // Catch:{ all -> 0x008b }
        L_0x005c:
            int r14 = com.geocomply.internal.WorkContinuation.values     // Catch:{ all -> 0x008b }
            if (r14 >= r4) goto L_0x006c
            int r2 = r4 - r14
            int r2 = r2 - r3
            char r2 = r9[r2]     // Catch:{ all -> 0x008b }
            r12[r14] = r2     // Catch:{ all -> 0x008b }
            int r14 = r14 + 1
            com.geocomply.internal.WorkContinuation.values = r14     // Catch:{ all -> 0x008b }
            goto L_0x005c
        L_0x006c:
            r9 = r12
        L_0x006d:
            if (r6 <= 0) goto L_0x0082
            com.geocomply.internal.WorkContinuation.values = r1     // Catch:{ all -> 0x008b }
        L_0x0071:
            int r12 = com.geocomply.internal.WorkContinuation.values     // Catch:{ all -> 0x008b }
            if (r12 >= r4) goto L_0x0082
            char r14 = r9[r12]     // Catch:{ all -> 0x008b }
            r2 = r13[r5]     // Catch:{ all -> 0x008b }
            int r14 = r14 - r2
            char r14 = (char) r14     // Catch:{ all -> 0x008b }
            r9[r12] = r14     // Catch:{ all -> 0x008b }
            int r12 = r12 + 1
            com.geocomply.internal.WorkContinuation.values = r12     // Catch:{ all -> 0x008b }
            goto L_0x0071
        L_0x0082:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x008b }
            r12.<init>(r9)     // Catch:{ all -> 0x008b }
            monitor-exit(r0)     // Catch:{ all -> 0x008b }
            r15[r1] = r12
            return
        L_0x008b:
            r12 = move-exception
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.setData.BuildConfig(java.lang.String, int[], boolean, java.lang.Object[]):void");
    }

    public final void CancelReason(String str) {
        boolean z10 = true;
        try {
            ((Class) getCode.CancelReason(-16777173 - Color.rgb(0, 0, 0), 10252 - KeyEvent.keyCodeFromString(""), (char) Color.argb(0, 0, 0, 0))).getMethod("getCode", new Class[]{String.class}).invoke((Object) null, new Object[]{"onMyIpSuccess:".concat(String.valueOf(str))});
            GeoComplyClientIpChangeListener geoComplyClientIpChangeListener = this.fromCode;
            if (geoComplyClientIpChangeListener == null) {
                z10 = false;
            }
            if (z10) {
                int i10 = CustomFields + 87;
                keySet = i10 % 128;
                int i11 = i10 % 2;
                geoComplyClientIpChangeListener.onMyIpSuccess(str);
                int i12 = CustomFields + 123;
                keySet = i12 % 128;
                int i13 = i12 % 2;
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    private static String values(String str) {
        int i10 = keySet + 29;
        CustomFields = i10 % 128;
        boolean z10 = false;
        if (i10 % 2 == 0) {
            if (!str.contains("?type=myiplog")) {
                z10 = true;
            }
            if (z10) {
                if (str.contains("?")) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append("&type=myiplog");
                    str = sb2.toString();
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str);
                    sb3.append("?type=myiplog");
                    str = sb3.toString();
                }
            }
            int i11 = CustomFields + 51;
            keySet = i11 % 128;
            int i12 = i11 % 2;
            return str;
        }
        str.contains("?type=myiplog");
        throw null;
    }

    public final void CancelReason(int i10, String str, long j10, String str2, int i11, float f10, String str3, boolean z10, String str4, boolean z11) {
        Throwable cause;
        int i12 = i10;
        String str5 = str;
        long j11 = j10;
        final String str6 = str2;
        Class<String> cls = String.class;
        StringBuilder sb2 = new StringBuilder("onMyIpFailure:");
        sb2.append(i12);
        sb2.append(", ");
        sb2.append(str5);
        sb2.append(", ");
        sb2.append(j11);
        sb2.append(", foreground = ");
        sb2.append(z10);
        boolean z12 = true;
        try {
            ((Class) getCode.CancelReason(Color.rgb(0, 0, 0) + 16777259, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 10252, (char) ((SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) - 1))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{sb2.toString()});
            values(i10, str, j10, str2, i11, f10, str3, z10, str4, z11);
            GeoComplyClientIpChangeListener geoComplyClientIpChangeListener = this.fromCode;
            if ((geoComplyClientIpChangeListener != null ? (char) 17 : 20) != 20) {
                int i13 = keySet + 119;
                CustomFields = i13 % 128;
                if (i13 % 2 != 0) {
                    z12 = false;
                }
                geoComplyClientIpChangeListener.onMyIpFailure(i12, str5, j11);
                if (!z12) {
                    try {
                        int i14 = 32 / 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                try {
                    ((Class) getCode.CancelReason(Drawable.resolveOpacity(0, 0) + 43, TextUtils.lastIndexOf("", '0') + 10253, (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16))).getMethod("getCode", new Class[]{cls}).invoke((Object) null, new Object[]{"Operator did not set the GeoComplyClientIpChangeListener"});
                } catch (Throwable th3) {
                    if (cause != null) {
                        throw cause;
                    }
                    throw th3;
                }
            }
            getCode(str6);
            new Handler().postDelayed(new Runnable() {
                public final void run() {
                    try {
                        Context context = (Context) ((Class) getCode.CancelReason(49 - TextUtils.getTrimmedLength(""), (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 11090, (char) Drawable.resolveOpacity(0, 0))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null);
                        if (context != null) {
                            setData.this.getCode(context.getFilesDir().listFiles(), str6);
                        }
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th2;
                    }
                }
            }, RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS);
            int i15 = keySet + 85;
            CustomFields = i15 % 128;
            int i16 = i15 % 2;
        } finally {
            cause = th3.getCause();
            if (cause != null) {
                throw cause;
            }
        }
    }
}
