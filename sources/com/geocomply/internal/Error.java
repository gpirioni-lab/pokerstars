package com.geocomply.internal;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.geocomply.client.getCode;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public final class Error {
    private static int ClientDeviceConfigListenerNotFoundException = 1;
    private static char[] getCode = {'9', 'm', 'k', 'm', 'M', 'Q', 'l', 'i', 'N', 'S', 'r', 'n', 'n', 'n', 'i', 'i', 'j', 'f', 'J', 'P', 'k', 'f', 'g', 'k', 'm', 'M', '/', '4', 'V', 'q', 'r', 't', 'n', 22, '/'};
    private static int values;
    private final int BuildConfig = 14;
    private List<String> CancelReason = new ArrayList();
    private String valueOf;

    static /* synthetic */ List BuildConfig(Error error) {
        int i10 = values + 49;
        ClientDeviceConfigListenerNotFoundException = i10 % 128;
        char c10 = i10 % 2 == 0 ? '<' : 'T';
        List<String> list = error.CancelReason;
        if (c10 == 'T') {
            return list;
        }
        throw null;
    }

    static /* synthetic */ String CancelReason(Error error) {
        int i10 = values;
        int i11 = i10 + 19;
        ClientDeviceConfigListenerNotFoundException = i11 % 128;
        int i12 = i11 % 2;
        String str = error.valueOf;
        int i13 = i10 + 5;
        ClientDeviceConfigListenerNotFoundException = i13 % 128;
        int i14 = i13 % 2;
        return str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0046, code lost:
        if ((r3 == null) != true) goto L_0x0085;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0081, code lost:
        if ((r3 != null ? 'X' : '0') != 'X') goto L_0x04e9;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void valueOf(int r23, java.lang.String r24, long r25, java.lang.String r27, long r28, float r30, java.lang.String r31, java.lang.String r32, boolean r33, java.lang.String r34, boolean r35) {
        /*
            java.lang.String r0 = "BuildConfig"
            java.lang.String r1 = "geocomplypvsmetadata_"
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            int r3 = values
            int r3 = r3 + 53
            int r4 = r3 % 128
            ClientDeviceConfigListenerNotFoundException = r4
            r4 = 2
            int r3 = r3 % r4
            java.lang.String r5 = "CancelReason"
            r6 = 48
            java.lang.String r7 = ""
            r8 = 0
            r10 = 0
            r11 = 1
            r12 = 0
            if (r3 != 0) goto L_0x0055
            long r13 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x004c }
            int r3 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            int r3 = r3 + r6
            int r13 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x004c }
            int r13 = r13 >> 16
            int r13 = 11089 - r13
            int r14 = android.view.View.combineMeasuredStates(r12, r12)     // Catch:{ all -> 0x004c }
            char r14 = (char) r14     // Catch:{ all -> 0x004c }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r13, r14)     // Catch:{ all -> 0x004c }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x004c }
            java.lang.reflect.Method r3 = r3.getMethod(r5, r10)     // Catch:{ all -> 0x004c }
            java.lang.Object r3 = r3.invoke(r10, r10)     // Catch:{ all -> 0x004c }
            r13 = 7
            int r13 = r13 / r12
            if (r3 == 0) goto L_0x0045
            r13 = 0
            goto L_0x0046
        L_0x0045:
            r13 = 1
        L_0x0046:
            if (r13 == r11) goto L_0x04e9
            goto L_0x0085
        L_0x0049:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x004c:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0054
            throw r1
        L_0x0054:
            throw r0
        L_0x0055:
            int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x050e }
            int r3 = r3 >> 16
            int r3 = 49 - r3
            int r13 = android.view.KeyEvent.keyCodeFromString(r7)     // Catch:{ all -> 0x050e }
            int r13 = 11089 - r13
            int r14 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x050e }
            int r14 = r14 >> 16
            char r14 = (char) r14     // Catch:{ all -> 0x050e }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r13, r14)     // Catch:{ all -> 0x050e }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x050e }
            java.lang.reflect.Method r3 = r3.getMethod(r5, r10)     // Catch:{ all -> 0x050e }
            java.lang.Object r3 = r3.invoke(r10, r10)     // Catch:{ all -> 0x050e }
            r13 = 88
            if (r3 == 0) goto L_0x007f
            r14 = 88
            goto L_0x0081
        L_0x007f:
            r14 = 48
        L_0x0081:
            if (r14 == r13) goto L_0x0085
            goto L_0x04e9
        L_0x0085:
            int r13 = ClientDeviceConfigListenerNotFoundException
            int r13 = r13 + 17
            int r14 = r13 % 128
            values = r14
            int r13 = r13 % r4
            java.lang.String r13 = java.lang.String.valueOf(r27)
            java.lang.String r14 = "Store error code for PVS transaction:"
            java.lang.String r13 = r14.concat(r13)
            java.lang.Object[] r14 = new java.lang.Object[r11]     // Catch:{ all -> 0x0505 }
            r14[r12] = r13     // Catch:{ all -> 0x0505 }
            int r13 = android.text.TextUtils.indexOf(r7, r6)     // Catch:{ all -> 0x0505 }
            int r13 = r13 + 56
            float r15 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0505 }
            r16 = 0
            int r15 = (r15 > r16 ? 1 : (r15 == r16 ? 0 : -1))
            int r15 = r15 + 10568
            r17 = 55036(0xd6fc, float:7.7122E-41)
            long r18 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0505 }
            int r20 = (r18 > r8 ? 1 : (r18 == r8 ? 0 : -1))
            int r8 = r17 - r20
            char r8 = (char) r8     // Catch:{ all -> 0x0505 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r13, r15, r8)     // Catch:{ all -> 0x0505 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0505 }
            java.lang.String r9 = "getCode"
            java.lang.Class[] r13 = new java.lang.Class[r11]     // Catch:{ all -> 0x0505 }
            r13[r12] = r2     // Catch:{ all -> 0x0505 }
            java.lang.reflect.Method r8 = r8.getMethod(r9, r13)     // Catch:{ all -> 0x0505 }
            r8.invoke(r10, r14)     // Catch:{ all -> 0x0505 }
            r8 = 3
            java.lang.String r9 = java.lang.String.valueOf(r27)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r9 = r1.concat(r9)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r13 = "\u0001\u0000"
            r14 = 4
            int[] r15 = new int[r14]     // Catch:{ Exception -> 0x0466 }
            r17 = 33
            r15[r12] = r17     // Catch:{ Exception -> 0x0466 }
            r15[r11] = r4     // Catch:{ Exception -> 0x0466 }
            r15[r4] = r12     // Catch:{ Exception -> 0x0466 }
            r15[r8] = r12     // Catch:{ Exception -> 0x0466 }
            java.lang.Object[] r6 = new java.lang.Object[r11]     // Catch:{ Exception -> 0x0466 }
            BuildConfig(r13, r15, r12, r6)     // Catch:{ Exception -> 0x0466 }
            r6 = r6[r12]     // Catch:{ Exception -> 0x0466 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x0466 }
            java.lang.String r6 = r6.intern()     // Catch:{ Exception -> 0x0466 }
            java.lang.String r13 = java.lang.String.valueOf(r23)     // Catch:{ Exception -> 0x0466 }
            java.lang.Object[] r15 = new java.lang.Object[r14]     // Catch:{ all -> 0x045d }
            r15[r8] = r13     // Catch:{ all -> 0x045d }
            r15[r4] = r6     // Catch:{ all -> 0x045d }
            r15[r11] = r9     // Catch:{ all -> 0x045d }
            r15[r12] = r3     // Catch:{ all -> 0x045d }
            r6 = -16777162(0xffffffffff000036, float:-1.7014228E38)
            int r9 = android.graphics.Color.rgb(r12, r12, r12)     // Catch:{ all -> 0x045d }
            int r6 = r6 - r9
            int r9 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x045d }
            int r9 = r9 >> 16
            int r9 = 9819 - r9
            float r13 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x045d }
            int r13 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            int r13 = r13 + 5589
            char r13 = (char) r13     // Catch:{ all -> 0x045d }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r9, r13)     // Catch:{ all -> 0x045d }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x045d }
            java.lang.Class[] r9 = new java.lang.Class[r14]     // Catch:{ all -> 0x045d }
            java.lang.Class<android.content.Context> r13 = android.content.Context.class
            r9[r12] = r13     // Catch:{ all -> 0x045d }
            r9[r11] = r2     // Catch:{ all -> 0x045d }
            r9[r4] = r2     // Catch:{ all -> 0x045d }
            r9[r8] = r2     // Catch:{ all -> 0x045d }
            java.lang.reflect.Method r6 = r6.getMethod(r0, r9)     // Catch:{ all -> 0x045d }
            r6.invoke(r10, r15)     // Catch:{ all -> 0x045d }
            java.lang.String r6 = java.lang.String.valueOf(r27)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r6 = r1.concat(r6)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r9 = "MSG_NA"
            java.lang.Object[] r13 = new java.lang.Object[r14]     // Catch:{ all -> 0x0454 }
            r13[r8] = r24     // Catch:{ all -> 0x0454 }
            r13[r4] = r9     // Catch:{ all -> 0x0454 }
            r13[r11] = r6     // Catch:{ all -> 0x0454 }
            r13[r12] = r3     // Catch:{ all -> 0x0454 }
            r6 = 48
            char r9 = android.text.AndroidCharacter.getMirror(r6)     // Catch:{ all -> 0x0454 }
            int r6 = 102 - r9
            int r9 = android.view.KeyEvent.normalizeMetaState(r12)     // Catch:{ all -> 0x0454 }
            int r9 = r9 + 9819
            int r15 = android.os.Process.myPid()     // Catch:{ all -> 0x0454 }
            int r15 = r15 >> 22
            int r15 = r15 + 5590
            char r15 = (char) r15     // Catch:{ all -> 0x0454 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r9, r15)     // Catch:{ all -> 0x0454 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0454 }
            java.lang.Class[] r9 = new java.lang.Class[r14]     // Catch:{ all -> 0x0454 }
            java.lang.Class<android.content.Context> r15 = android.content.Context.class
            r9[r12] = r15     // Catch:{ all -> 0x0454 }
            r9[r11] = r2     // Catch:{ all -> 0x0454 }
            r9[r4] = r2     // Catch:{ all -> 0x0454 }
            r9[r8] = r2     // Catch:{ all -> 0x0454 }
            java.lang.reflect.Method r6 = r6.getMethod(r0, r9)     // Catch:{ all -> 0x0454 }
            r6.invoke(r10, r13)     // Catch:{ all -> 0x0454 }
            java.lang.String r6 = java.lang.String.valueOf(r27)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r6 = r1.concat(r6)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r9 = "TS_NA"
            java.lang.String r13 = java.lang.String.valueOf(r25)     // Catch:{ Exception -> 0x0466 }
            java.lang.Object[] r15 = new java.lang.Object[r14]     // Catch:{ all -> 0x044b }
            r15[r8] = r13     // Catch:{ all -> 0x044b }
            r15[r4] = r9     // Catch:{ all -> 0x044b }
            r15[r11] = r6     // Catch:{ all -> 0x044b }
            r15[r12] = r3     // Catch:{ all -> 0x044b }
            int r6 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x044b }
            int r6 = r6 >> 16
            int r6 = 54 - r6
            int r9 = android.graphics.drawable.Drawable.resolveOpacity(r12, r12)     // Catch:{ all -> 0x044b }
            int r9 = r9 + 9819
            int r13 = android.view.View.MeasureSpec.getMode(r12)     // Catch:{ all -> 0x044b }
            int r13 = 5590 - r13
            char r13 = (char) r13     // Catch:{ all -> 0x044b }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r9, r13)     // Catch:{ all -> 0x044b }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x044b }
            java.lang.Class[] r9 = new java.lang.Class[r14]     // Catch:{ all -> 0x044b }
            java.lang.Class<android.content.Context> r13 = android.content.Context.class
            r9[r12] = r13     // Catch:{ all -> 0x044b }
            r9[r11] = r2     // Catch:{ all -> 0x044b }
            r9[r4] = r2     // Catch:{ all -> 0x044b }
            r9[r8] = r2     // Catch:{ all -> 0x044b }
            java.lang.reflect.Method r6 = r6.getMethod(r0, r9)     // Catch:{ all -> 0x044b }
            r6.invoke(r10, r15)     // Catch:{ all -> 0x044b }
            java.lang.String r6 = java.lang.String.valueOf(r27)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r6 = r1.concat(r6)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r9 = "PVS_URL_NA"
            java.lang.Object[] r13 = new java.lang.Object[r14]     // Catch:{ all -> 0x0442 }
            r13[r8] = r31     // Catch:{ all -> 0x0442 }
            r13[r4] = r9     // Catch:{ all -> 0x0442 }
            r13[r11] = r6     // Catch:{ all -> 0x0442 }
            r13[r12] = r3     // Catch:{ all -> 0x0442 }
            int r6 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0442 }
            byte r6 = (byte) r6     // Catch:{ all -> 0x0442 }
            int r6 = 53 - r6
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r12, r12)     // Catch:{ all -> 0x0442 }
            int r9 = r9 + 9819
            r15 = 48
            int r10 = android.text.TextUtils.lastIndexOf(r7, r15, r12)     // Catch:{ all -> 0x0442 }
            int r10 = 5589 - r10
            char r10 = (char) r10     // Catch:{ all -> 0x0442 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r9, r10)     // Catch:{ all -> 0x0442 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0442 }
            java.lang.Class[] r9 = new java.lang.Class[r14]     // Catch:{ all -> 0x0442 }
            java.lang.Class<android.content.Context> r10 = android.content.Context.class
            r9[r12] = r10     // Catch:{ all -> 0x0442 }
            r9[r11] = r2     // Catch:{ all -> 0x0442 }
            r9[r4] = r2     // Catch:{ all -> 0x0442 }
            r9[r8] = r2     // Catch:{ all -> 0x0442 }
            java.lang.reflect.Method r6 = r6.getMethod(r0, r9)     // Catch:{ all -> 0x0442 }
            r9 = 0
            r6.invoke(r9, r13)     // Catch:{ all -> 0x0442 }
            java.lang.String r6 = java.lang.String.valueOf(r27)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r6 = r1.concat(r6)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r9 = "CLOUD_PROJECT_NA"
            java.lang.String r10 = java.lang.String.valueOf(r28)     // Catch:{ Exception -> 0x0466 }
            java.lang.Object[] r13 = new java.lang.Object[r14]     // Catch:{ all -> 0x0439 }
            r13[r8] = r10     // Catch:{ all -> 0x0439 }
            r13[r4] = r9     // Catch:{ all -> 0x0439 }
            r13[r11] = r6     // Catch:{ all -> 0x0439 }
            r13[r12] = r3     // Catch:{ all -> 0x0439 }
            float r6 = android.util.TypedValue.complexToFloat(r12)     // Catch:{ all -> 0x0439 }
            int r6 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            int r6 = 54 - r6
            int r9 = android.graphics.ImageFormat.getBitsPerPixel(r12)     // Catch:{ all -> 0x0439 }
            int r9 = r9 + 9820
            int r10 = android.graphics.Color.alpha(r12)     // Catch:{ all -> 0x0439 }
            int r10 = 5590 - r10
            char r10 = (char) r10     // Catch:{ all -> 0x0439 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r9, r10)     // Catch:{ all -> 0x0439 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0439 }
            java.lang.Class[] r9 = new java.lang.Class[r14]     // Catch:{ all -> 0x0439 }
            java.lang.Class<android.content.Context> r10 = android.content.Context.class
            r9[r12] = r10     // Catch:{ all -> 0x0439 }
            r9[r11] = r2     // Catch:{ all -> 0x0439 }
            r9[r4] = r2     // Catch:{ all -> 0x0439 }
            r9[r8] = r2     // Catch:{ all -> 0x0439 }
            java.lang.reflect.Method r6 = r6.getMethod(r0, r9)     // Catch:{ all -> 0x0439 }
            r9 = 0
            r6.invoke(r9, r13)     // Catch:{ all -> 0x0439 }
            java.lang.String r6 = java.lang.String.valueOf(r27)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r6 = r1.concat(r6)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r9 = "TIMEOUT_NA"
            java.lang.String r10 = java.lang.String.valueOf(r30)     // Catch:{ Exception -> 0x0466 }
            java.lang.Object[] r13 = new java.lang.Object[r14]     // Catch:{ all -> 0x0430 }
            r13[r8] = r10     // Catch:{ all -> 0x0430 }
            r13[r4] = r9     // Catch:{ all -> 0x0430 }
            r13[r11] = r6     // Catch:{ all -> 0x0430 }
            r13[r12] = r3     // Catch:{ all -> 0x0430 }
            int r6 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0430 }
            int r6 = r6 >> 16
            int r6 = r6 + 54
            int r9 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0430 }
            int r9 = r9 >> 16
            int r9 = 9819 - r9
            int r10 = android.view.View.getDefaultSize(r12, r12)     // Catch:{ all -> 0x0430 }
            int r10 = r10 + 5590
            char r10 = (char) r10     // Catch:{ all -> 0x0430 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r9, r10)     // Catch:{ all -> 0x0430 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0430 }
            java.lang.Class[] r9 = new java.lang.Class[r14]     // Catch:{ all -> 0x0430 }
            java.lang.Class<android.content.Context> r10 = android.content.Context.class
            r9[r12] = r10     // Catch:{ all -> 0x0430 }
            r9[r11] = r2     // Catch:{ all -> 0x0430 }
            r9[r4] = r2     // Catch:{ all -> 0x0430 }
            r9[r8] = r2     // Catch:{ all -> 0x0430 }
            java.lang.reflect.Method r6 = r6.getMethod(r0, r9)     // Catch:{ all -> 0x0430 }
            r9 = 0
            r6.invoke(r9, r13)     // Catch:{ all -> 0x0430 }
            java.lang.String r6 = java.lang.String.valueOf(r27)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r6 = r1.concat(r6)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r9 = "USER_NA"
            java.lang.Object[] r10 = new java.lang.Object[r14]     // Catch:{ all -> 0x0427 }
            r10[r8] = r7     // Catch:{ all -> 0x0427 }
            r10[r4] = r9     // Catch:{ all -> 0x0427 }
            r10[r11] = r6     // Catch:{ all -> 0x0427 }
            r10[r12] = r3     // Catch:{ all -> 0x0427 }
            long r21 = android.widget.ExpandableListView.getPackedPositionForGroup(r12)     // Catch:{ all -> 0x0427 }
            r18 = 0
            int r6 = (r21 > r18 ? 1 : (r21 == r18 ? 0 : -1))
            int r6 = 54 - r6
            long r21 = android.widget.ExpandableListView.getPackedPositionForGroup(r12)     // Catch:{ all -> 0x0427 }
            int r9 = (r21 > r18 ? 1 : (r21 == r18 ? 0 : -1))
            int r9 = r9 + 9819
            r13 = 48
            int r15 = android.text.TextUtils.lastIndexOf(r7, r13, r12, r12)     // Catch:{ all -> 0x0427 }
            int r15 = r15 + 5591
            char r13 = (char) r15     // Catch:{ all -> 0x0427 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r9, r13)     // Catch:{ all -> 0x0427 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0427 }
            java.lang.Class[] r9 = new java.lang.Class[r14]     // Catch:{ all -> 0x0427 }
            java.lang.Class<android.content.Context> r13 = android.content.Context.class
            r9[r12] = r13     // Catch:{ all -> 0x0427 }
            r9[r11] = r2     // Catch:{ all -> 0x0427 }
            r9[r4] = r2     // Catch:{ all -> 0x0427 }
            r9[r8] = r2     // Catch:{ all -> 0x0427 }
            java.lang.reflect.Method r6 = r6.getMethod(r0, r9)     // Catch:{ all -> 0x0427 }
            r9 = 0
            r6.invoke(r9, r10)     // Catch:{ all -> 0x0427 }
            java.lang.String r6 = java.lang.String.valueOf(r27)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r6 = r1.concat(r6)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r9 = "ERROR_SUB_CATEGORY_NA"
            java.lang.Object[] r10 = new java.lang.Object[r14]     // Catch:{ all -> 0x041e }
            r10[r8] = r32     // Catch:{ all -> 0x041e }
            r10[r4] = r9     // Catch:{ all -> 0x041e }
            r10[r11] = r6     // Catch:{ all -> 0x041e }
            r10[r12] = r3     // Catch:{ all -> 0x041e }
            int r6 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x041e }
            int r6 = r6 >> 16
            int r6 = 54 - r6
            int r9 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x041e }
            int r9 = r9 >> 24
            int r9 = r9 + 9819
            int r13 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x041e }
            int r13 = r13 >> 16
            int r13 = 5590 - r13
            char r13 = (char) r13     // Catch:{ all -> 0x041e }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r9, r13)     // Catch:{ all -> 0x041e }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x041e }
            java.lang.Class[] r9 = new java.lang.Class[r14]     // Catch:{ all -> 0x041e }
            java.lang.Class<android.content.Context> r13 = android.content.Context.class
            r9[r12] = r13     // Catch:{ all -> 0x041e }
            r9[r11] = r2     // Catch:{ all -> 0x041e }
            r9[r4] = r2     // Catch:{ all -> 0x041e }
            r9[r8] = r2     // Catch:{ all -> 0x041e }
            java.lang.reflect.Method r6 = r6.getMethod(r0, r9)     // Catch:{ all -> 0x041e }
            r9 = 0
            r6.invoke(r9, r10)     // Catch:{ all -> 0x041e }
            java.lang.String r6 = java.lang.String.valueOf(r27)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r6 = r1.concat(r6)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r9 = "APP_STATUS_NA"
            if (r33 != 0) goto L_0x032c
            r10 = 1
            goto L_0x0336
        L_0x032c:
            int r10 = values
            int r10 = r10 + 55
            int r13 = r10 % 128
            ClientDeviceConfigListenerNotFoundException = r13
            int r10 = r10 % r4
            r10 = 0
        L_0x0336:
            java.lang.String r10 = java.lang.String.valueOf(r10)     // Catch:{ Exception -> 0x0466 }
            java.lang.Object[] r13 = new java.lang.Object[r14]     // Catch:{ all -> 0x0415 }
            r13[r8] = r10     // Catch:{ all -> 0x0415 }
            r13[r4] = r9     // Catch:{ all -> 0x0415 }
            r13[r11] = r6     // Catch:{ all -> 0x0415 }
            r13[r12] = r3     // Catch:{ all -> 0x0415 }
            int r6 = android.os.Process.getGidForName(r7)     // Catch:{ all -> 0x0415 }
            int r6 = 53 - r6
            int r9 = android.graphics.Color.alpha(r12)     // Catch:{ all -> 0x0415 }
            int r9 = 9819 - r9
            r10 = 48
            int r10 = android.text.TextUtils.lastIndexOf(r7, r10, r12)     // Catch:{ all -> 0x0415 }
            int r10 = r10 + 5591
            char r10 = (char) r10     // Catch:{ all -> 0x0415 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r9, r10)     // Catch:{ all -> 0x0415 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0415 }
            java.lang.Class[] r9 = new java.lang.Class[r14]     // Catch:{ all -> 0x0415 }
            java.lang.Class<android.content.Context> r10 = android.content.Context.class
            r9[r12] = r10     // Catch:{ all -> 0x0415 }
            r9[r11] = r2     // Catch:{ all -> 0x0415 }
            r9[r4] = r2     // Catch:{ all -> 0x0415 }
            r9[r8] = r2     // Catch:{ all -> 0x0415 }
            java.lang.reflect.Method r6 = r6.getMethod(r0, r9)     // Catch:{ all -> 0x0415 }
            r9 = 0
            r6.invoke(r9, r13)     // Catch:{ all -> 0x0415 }
            java.lang.String r6 = java.lang.String.valueOf(r27)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r6 = r1.concat(r6)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r9 = "CONNECTION_TYPE_NA"
            java.lang.Object[] r10 = new java.lang.Object[r14]     // Catch:{ all -> 0x040c }
            r10[r8] = r34     // Catch:{ all -> 0x040c }
            r10[r4] = r9     // Catch:{ all -> 0x040c }
            r10[r11] = r6     // Catch:{ all -> 0x040c }
            r10[r12] = r3     // Catch:{ all -> 0x040c }
            r17 = 0
            int r6 = android.widget.ExpandableListView.getPackedPositionGroup(r17)     // Catch:{ all -> 0x040c }
            int r6 = 54 - r6
            int r9 = android.view.KeyEvent.getDeadChar(r12, r12)     // Catch:{ all -> 0x040c }
            int r9 = 9819 - r9
            int r13 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x040c }
            int r13 = r13 >> 16
            int r13 = 5590 - r13
            char r13 = (char) r13     // Catch:{ all -> 0x040c }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r9, r13)     // Catch:{ all -> 0x040c }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x040c }
            java.lang.Class[] r9 = new java.lang.Class[r14]     // Catch:{ all -> 0x040c }
            java.lang.Class<android.content.Context> r13 = android.content.Context.class
            r9[r12] = r13     // Catch:{ all -> 0x040c }
            r9[r11] = r2     // Catch:{ all -> 0x040c }
            r9[r4] = r2     // Catch:{ all -> 0x040c }
            r9[r8] = r2     // Catch:{ all -> 0x040c }
            java.lang.reflect.Method r6 = r6.getMethod(r0, r9)     // Catch:{ all -> 0x040c }
            r9 = 0
            r6.invoke(r9, r10)     // Catch:{ all -> 0x040c }
            java.lang.String r6 = java.lang.String.valueOf(r27)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r1 = r1.concat(r6)     // Catch:{ Exception -> 0x0466 }
            java.lang.String r6 = "CONNECTION_STATUS_NA"
            java.lang.String r9 = java.lang.String.valueOf(r35)     // Catch:{ Exception -> 0x0466 }
            java.lang.Object[] r10 = new java.lang.Object[r14]     // Catch:{ all -> 0x0403 }
            r10[r8] = r9     // Catch:{ all -> 0x0403 }
            r10[r4] = r6     // Catch:{ all -> 0x0403 }
            r10[r11] = r1     // Catch:{ all -> 0x0403 }
            r10[r12] = r3     // Catch:{ all -> 0x0403 }
            int r1 = android.view.View.combineMeasuredStates(r12, r12)     // Catch:{ all -> 0x0403 }
            int r1 = 54 - r1
            long r21 = android.widget.ExpandableListView.getPackedPositionForChild(r12, r12)     // Catch:{ all -> 0x0403 }
            r17 = 0
            int r3 = (r21 > r17 ? 1 : (r21 == r17 ? 0 : -1))
            int r3 = 9818 - r3
            int r6 = android.widget.ExpandableListView.getPackedPositionGroup(r17)     // Catch:{ all -> 0x0403 }
            int r6 = r6 + 5590
            char r6 = (char) r6     // Catch:{ all -> 0x0403 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r3, r6)     // Catch:{ all -> 0x0403 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0403 }
            java.lang.Class[] r3 = new java.lang.Class[r14]     // Catch:{ all -> 0x0403 }
            java.lang.Class<android.content.Context> r6 = android.content.Context.class
            r3[r12] = r6     // Catch:{ all -> 0x0403 }
            r3[r11] = r2     // Catch:{ all -> 0x0403 }
            r3[r4] = r2     // Catch:{ all -> 0x0403 }
            r3[r8] = r2     // Catch:{ all -> 0x0403 }
            java.lang.reflect.Method r0 = r1.getMethod(r0, r3)     // Catch:{ all -> 0x0403 }
            r1 = 0
            r0.invoke(r1, r10)     // Catch:{ all -> 0x0403 }
            goto L_0x04ae
        L_0x0403:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x0466 }
            if (r1 == 0) goto L_0x040b
            throw r1     // Catch:{ Exception -> 0x0466 }
        L_0x040b:
            throw r0     // Catch:{ Exception -> 0x0466 }
        L_0x040c:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x0466 }
            if (r1 == 0) goto L_0x0414
            throw r1     // Catch:{ Exception -> 0x0466 }
        L_0x0414:
            throw r0     // Catch:{ Exception -> 0x0466 }
        L_0x0415:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x0466 }
            if (r1 == 0) goto L_0x041d
            throw r1     // Catch:{ Exception -> 0x0466 }
        L_0x041d:
            throw r0     // Catch:{ Exception -> 0x0466 }
        L_0x041e:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x0466 }
            if (r1 == 0) goto L_0x0426
            throw r1     // Catch:{ Exception -> 0x0466 }
        L_0x0426:
            throw r0     // Catch:{ Exception -> 0x0466 }
        L_0x0427:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x0466 }
            if (r1 == 0) goto L_0x042f
            throw r1     // Catch:{ Exception -> 0x0466 }
        L_0x042f:
            throw r0     // Catch:{ Exception -> 0x0466 }
        L_0x0430:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x0466 }
            if (r1 == 0) goto L_0x0438
            throw r1     // Catch:{ Exception -> 0x0466 }
        L_0x0438:
            throw r0     // Catch:{ Exception -> 0x0466 }
        L_0x0439:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x0466 }
            if (r1 == 0) goto L_0x0441
            throw r1     // Catch:{ Exception -> 0x0466 }
        L_0x0441:
            throw r0     // Catch:{ Exception -> 0x0466 }
        L_0x0442:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x0466 }
            if (r1 == 0) goto L_0x044a
            throw r1     // Catch:{ Exception -> 0x0466 }
        L_0x044a:
            throw r0     // Catch:{ Exception -> 0x0466 }
        L_0x044b:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x0466 }
            if (r1 == 0) goto L_0x0453
            throw r1     // Catch:{ Exception -> 0x0466 }
        L_0x0453:
            throw r0     // Catch:{ Exception -> 0x0466 }
        L_0x0454:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x0466 }
            if (r1 == 0) goto L_0x045c
            throw r1     // Catch:{ Exception -> 0x0466 }
        L_0x045c:
            throw r0     // Catch:{ Exception -> 0x0466 }
        L_0x045d:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x0466 }
            if (r1 == 0) goto L_0x0465
            throw r1     // Catch:{ Exception -> 0x0466 }
        L_0x0465:
            throw r0     // Catch:{ Exception -> 0x0466 }
        L_0x0466:
            r0 = move-exception
            java.lang.String r1 = "An exception occurred while parsing error code to string. Details: {0}"
            java.lang.Object[] r3 = new java.lang.Object[r11]
            java.lang.String r6 = r0.getMessage()
            r3[r12] = r6
            java.lang.Object[] r6 = new java.lang.Object[r8]     // Catch:{ all -> 0x04fc }
            r6[r4] = r3     // Catch:{ all -> 0x04fc }
            r6[r11] = r1     // Catch:{ all -> 0x04fc }
            r6[r12] = r0     // Catch:{ all -> 0x04fc }
            float r0 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x04fc }
            int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            int r0 = r0 + 54
            long r9 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x04fc }
            r13 = 0
            int r1 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            int r1 = 10570 - r1
            r3 = 55035(0xd6fb, float:7.712E-41)
            int r9 = android.widget.ExpandableListView.getPackedPositionGroup(r13)     // Catch:{ all -> 0x04fc }
            int r3 = r3 - r9
            char r3 = (char) r3     // Catch:{ all -> 0x04fc }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r1, r3)     // Catch:{ all -> 0x04fc }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x04fc }
            java.lang.Class[] r1 = new java.lang.Class[r8]     // Catch:{ all -> 0x04fc }
            java.lang.Class<java.lang.Throwable> r3 = java.lang.Throwable.class
            r1[r12] = r3     // Catch:{ all -> 0x04fc }
            r1[r11] = r2     // Catch:{ all -> 0x04fc }
            java.lang.Class<java.lang.Object[]> r3 = java.lang.Object[].class
            r1[r4] = r3     // Catch:{ all -> 0x04fc }
            java.lang.reflect.Method r0 = r0.getMethod(r5, r1)     // Catch:{ all -> 0x04fc }
            r1 = 0
            r0.invoke(r1, r6)     // Catch:{ all -> 0x04fc }
        L_0x04ae:
            java.lang.String r0 = java.lang.String.valueOf(r27)
            java.lang.String r1 = "End PVS transaction "
            java.lang.String r0 = r1.concat(r0)
            java.lang.Object[] r1 = new java.lang.Object[r11]     // Catch:{ all -> 0x04f3 }
            r1[r12] = r0     // Catch:{ all -> 0x04f3 }
            int r0 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x04f3 }
            int r0 = r0 >> 16
            int r0 = r0 + 55
            int r3 = android.os.Process.getGidForName(r7)     // Catch:{ all -> 0x04f3 }
            int r3 = 10568 - r3
            r5 = 55035(0xd6fb, float:7.712E-41)
            int r6 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x04f3 }
            int r6 = r6 >> 16
            int r6 = r6 + r5
            char r5 = (char) r6     // Catch:{ all -> 0x04f3 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r3, r5)     // Catch:{ all -> 0x04f3 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x04f3 }
            java.lang.String r3 = "getCode"
            java.lang.Class[] r5 = new java.lang.Class[r11]     // Catch:{ all -> 0x04f3 }
            r5[r12] = r2     // Catch:{ all -> 0x04f3 }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r5)     // Catch:{ all -> 0x04f3 }
            r2 = 0
            r0.invoke(r2, r1)     // Catch:{ all -> 0x04f3 }
        L_0x04e9:
            int r0 = values
            int r0 = r0 + 57
            int r1 = r0 % 128
            ClientDeviceConfigListenerNotFoundException = r1
            int r0 = r0 % r4
            return
        L_0x04f3:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x04fb
            throw r1
        L_0x04fb:
            throw r0
        L_0x04fc:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0504
            throw r1
        L_0x0504:
            throw r0
        L_0x0505:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x050d
            throw r1
        L_0x050d:
            throw r0
        L_0x050e:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0516
            throw r1
        L_0x0516:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.Error.valueOf(int, java.lang.String, long, java.lang.String, long, float, java.lang.String, java.lang.String, boolean, java.lang.String, boolean):void");
    }

    static /* synthetic */ String values(String str) {
        int i10 = values + 41;
        ClientDeviceConfigListenerNotFoundException = i10 % 128;
        int i11 = i10 % 2;
        String BuildConfig2 = BuildConfig(str);
        int i12 = ClientDeviceConfigListenerNotFoundException + 49;
        values = i12 % 128;
        if ((i12 % 2 != 0 ? 'Q' : 'Y') == 'Y') {
            return BuildConfig2;
        }
        int i13 = 61 / 0;
        return BuildConfig2;
    }

    public static void CancelReason(String str) {
        Throwable cause;
        Class<String> cls = String.class;
        int i10 = values + 115;
        ClientDeviceConfigListenerNotFoundException = i10 % 128;
        if (i10 % 2 != 0) {
            try {
                Object invoke = ((Class) getCode.CancelReason(49 - (ViewConfiguration.getEdgeSlop() >> 16), (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 11088, (char) (ViewConfiguration.getWindowTouchSlop() >> 8))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null);
                if (!(invoke == null)) {
                    try {
                        Object[] objArr = new Object[2];
                        objArr[1] = "geocomplypvslog_".concat(String.valueOf(str));
                        objArr[0] = invoke;
                        ((Class) getCode.CancelReason((Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 53, (ViewConfiguration.getPressedStateDuration() >> 16) + 9819, (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 5590))).getMethod("valueOf", new Class[]{Context.class, cls}).invoke((Object) null, objArr);
                        try {
                            Object[] objArr2 = new Object[2];
                            objArr2[1] = "geocomplypvsmetadata_".concat(String.valueOf(str));
                            objArr2[0] = invoke;
                            ((Class) getCode.CancelReason(54 - Color.alpha(0), View.resolveSize(0, 0) + 9819, (char) (5591 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1))))).getMethod("valueOf", new Class[]{Context.class, cls}).invoke((Object) null, objArr2);
                            int i11 = values + 85;
                            ClientDeviceConfigListenerNotFoundException = i11 % 128;
                            int i12 = i11 % 2;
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
            } finally {
                Throwable cause2 = th.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
            }
        } else {
            try {
                ((Class) getCode.CancelReason((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 49, TextUtils.indexOf("", "", 0, 0) + 11089, (char) (Process.myPid() >> 22))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null);
                throw null;
            } catch (Throwable th3) {
                Throwable cause3 = th3.getCause();
                if (cause3 != null) {
                    throw cause3;
                }
                throw th3;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v21, resolved type: java.lang.String[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:101:?, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x017f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:?, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0270, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:?, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0275, code lost:
        if (r2 != null) goto L_0x0277;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0277, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0278, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0279, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x027a, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x027e, code lost:
        if (r2 != null) goto L_0x0280;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0280, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0281, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0282, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0283, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0287, code lost:
        if (r2 != null) goto L_0x0289;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0289, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x028a, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x028b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x028c, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0290, code lost:
        if (r2 != null) goto L_0x0292;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0292, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0293, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0294, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0295, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0299, code lost:
        if (r2 != null) goto L_0x029b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x029b, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x029c, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x029d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x029e, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x02a2, code lost:
        if (r2 != null) goto L_0x02a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x02a4, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x02a5, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x02a6, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x02a7, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x02ab, code lost:
        if (r2 != null) goto L_0x02ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x02ad, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x02ae, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x02c2, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:12:0x0058, B:17:0x009c, B:21:0x00dc, B:23:0x0101, B:25:0x0135, B:38:0x017d, B:47:0x01ac, B:53:0x01d9, B:96:0x02c1] */
    /* JADX WARNING: Multi-variable type inference failed */
    @android.annotation.SuppressLint({"LongLogTag"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.String BuildConfig(java.lang.String r21, java.lang.String r22, java.lang.String r23) {
        /*
            r20 = this;
            r1 = r20
            r0 = r23
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            monitor-enter(r20)
            int r3 = ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x02c5 }
            int r3 = r3 + 121
            int r4 = r3 % 128
            values = r4     // Catch:{ all -> 0x02c5 }
            r4 = 2
            int r3 = r3 % r4
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L_0x0017
            r3 = 0
            goto L_0x0018
        L_0x0017:
            r3 = 1
        L_0x0018:
            r7 = 0
            if (r3 == 0) goto L_0x02af
            java.util.UUID r3 = java.util.UUID.randomUUID()     // Catch:{ all -> 0x02c5 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x02c5 }
            java.util.List<java.lang.String> r8 = r1.CancelReason     // Catch:{ all -> 0x02c5 }
            r8.add(r3)     // Catch:{ all -> 0x02c5 }
            r1.valueOf = r0     // Catch:{ all -> 0x02c5 }
            boolean r0 = android.text.TextUtils.isEmpty(r23)     // Catch:{ all -> 0x02c5 }
            r8 = 33
            r9 = 3
            r10 = 4
            if (r0 == 0) goto L_0x0058
            int r0 = ClientDeviceConfigListenerNotFoundException     // Catch:{ all -> 0x02c5 }
            int r0 = r0 + 101
            int r11 = r0 % 128
            values = r11     // Catch:{ all -> 0x02c5 }
            int r0 = r0 % r4
            java.lang.String r0 = "\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000"
            int[] r11 = new int[r10]     // Catch:{ all -> 0x02c5 }
            r11[r6] = r6     // Catch:{ all -> 0x02c5 }
            r11[r5] = r8     // Catch:{ all -> 0x02c5 }
            r11[r4] = r6     // Catch:{ all -> 0x02c5 }
            r11[r9] = r6     // Catch:{ all -> 0x02c5 }
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x02c5 }
            BuildConfig(r0, r11, r5, r12)     // Catch:{ all -> 0x02c5 }
            r0 = r12[r6]     // Catch:{ all -> 0x02c5 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x02c5 }
            java.lang.String r0 = r0.intern()     // Catch:{ all -> 0x02c5 }
            r1.valueOf = r0     // Catch:{ all -> 0x02c5 }
        L_0x0058:
            java.lang.Object[] r0 = new java.lang.Object[r4]     // Catch:{ all -> 0x02a6 }
            r0[r5] = r3     // Catch:{ all -> 0x02a6 }
            java.lang.Boolean r11 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x02a6 }
            r0[r6] = r11     // Catch:{ all -> 0x02a6 }
            int r11 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x02a6 }
            r12 = 16
            int r11 = r11 >> r12
            int r11 = 55 - r11
            int r13 = android.view.View.resolveSize(r6, r6)     // Catch:{ all -> 0x02a6 }
            int r13 = 10569 - r13
            r14 = 0
            int r16 = android.widget.ExpandableListView.getPackedPositionChild(r14)     // Catch:{ all -> 0x02a6 }
            r17 = 55036(0xd6fc, float:7.7122E-41)
            int r8 = r16 + r17
            char r8 = (char) r8     // Catch:{ all -> 0x02a6 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r11, r13, r8)     // Catch:{ all -> 0x02a6 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x02a6 }
            java.lang.String r11 = "BuildConfig"
            java.lang.Class[] r13 = new java.lang.Class[r4]     // Catch:{ all -> 0x02a6 }
            java.lang.Class r16 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x02a6 }
            r13[r6] = r16     // Catch:{ all -> 0x02a6 }
            r13[r5] = r2     // Catch:{ all -> 0x02a6 }
            java.lang.reflect.Method r8 = r8.getMethod(r11, r13)     // Catch:{ all -> 0x02a6 }
            r8.invoke(r7, r0)     // Catch:{ all -> 0x02a6 }
            java.lang.String r0 = "Start PVS transaction:"
            java.lang.String r8 = java.lang.String.valueOf(r3)     // Catch:{ all -> 0x02c5 }
            java.lang.String r0 = r0.concat(r8)     // Catch:{ all -> 0x02c5 }
            java.lang.Object[] r8 = new java.lang.Object[r5]     // Catch:{ all -> 0x029d }
            r8[r6] = r0     // Catch:{ all -> 0x029d }
            long r18 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x029d }
            int r0 = (r18 > r14 ? 1 : (r18 == r14 ? 0 : -1))
            int r0 = 56 - r0
            int r11 = android.view.View.MeasureSpec.getSize(r6)     // Catch:{ all -> 0x029d }
            int r11 = 10569 - r11
            long r18 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x029d }
            int r13 = (r18 > r14 ? 1 : (r18 == r14 ? 0 : -1))
            int r13 = r17 - r13
            char r13 = (char) r13     // Catch:{ all -> 0x029d }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r11, r13)     // Catch:{ all -> 0x029d }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x029d }
            java.lang.String r11 = "getCode"
            java.lang.Class[] r13 = new java.lang.Class[r5]     // Catch:{ all -> 0x029d }
            r13[r6] = r2     // Catch:{ all -> 0x029d }
            java.lang.reflect.Method r0 = r0.getMethod(r11, r13)     // Catch:{ all -> 0x029d }
            r0.invoke(r7, r8)     // Catch:{ all -> 0x029d }
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat     // Catch:{ all -> 0x02c5 }
            java.lang.String r2 = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"
            java.util.Locale r8 = com.geocomply.core.values.getCode     // Catch:{ all -> 0x02c5 }
            r0.<init>(r2, r8)     // Catch:{ all -> 0x02c5 }
            java.lang.String r2 = "UTC"
            java.util.TimeZone r2 = java.util.TimeZone.getTimeZone(r2)     // Catch:{ all -> 0x02c5 }
            r0.setTimeZone(r2)     // Catch:{ all -> 0x02c5 }
            int r2 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0294 }
            int r2 = r2 >> r12
            int r2 = 49 - r2
            int r8 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0294 }
            r11 = 8
            int r8 = r8 >> r11
            int r8 = r8 + 11089
            int r13 = android.view.View.combineMeasuredStates(r6, r6)     // Catch:{ all -> 0x0294 }
            char r13 = (char) r13     // Catch:{ all -> 0x0294 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r8, r13)     // Catch:{ all -> 0x0294 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0294 }
            java.lang.String r8 = "CancelReason"
            java.lang.reflect.Method r2 = r2.getMethod(r8, r7)     // Catch:{ all -> 0x0294 }
            java.lang.Object r2 = r2.invoke(r7, r7)     // Catch:{ all -> 0x0294 }
            java.lang.Object[] r8 = new java.lang.Object[r5]     // Catch:{ all -> 0x028b }
            r8[r6] = r2     // Catch:{ all -> 0x028b }
            int r2 = android.graphics.drawable.Drawable.resolveOpacity(r6, r6)     // Catch:{ all -> 0x028b }
            int r2 = r2 + 62
            java.lang.String r13 = ""
            java.lang.String r12 = ""
            int r12 = android.text.TextUtils.indexOf(r13, r12, r6, r6)     // Catch:{ all -> 0x028b }
            int r12 = r12 + 11027
            r13 = 16807790(0x100776e, float:2.3595574E-38)
            int r17 = android.graphics.Color.rgb(r6, r6, r6)     // Catch:{ all -> 0x028b }
            int r13 = r17 + r13
            char r13 = (char) r13     // Catch:{ all -> 0x028b }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r12, r13)     // Catch:{ all -> 0x028b }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x028b }
            java.lang.String r12 = "init"
            java.lang.Class[] r13 = new java.lang.Class[r5]     // Catch:{ all -> 0x028b }
            java.lang.Class<android.content.Context> r17 = android.content.Context.class
            r13[r6] = r17     // Catch:{ all -> 0x028b }
            java.lang.reflect.Method r2 = r2.getMethod(r12, r13)     // Catch:{ all -> 0x028b }
            java.lang.Object r2 = r2.invoke(r7, r8)     // Catch:{ all -> 0x028b }
            int r8 = android.graphics.Color.blue(r6)     // Catch:{ all -> 0x0282 }
            int r8 = r8 + 32
            long r12 = android.widget.ExpandableListView.getPackedPositionForChild(r6, r6)     // Catch:{ all -> 0x0282 }
            int r11 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            int r11 = r11 + 2936
            float r12 = android.util.TypedValue.complexToFloat(r6)     // Catch:{ all -> 0x0282 }
            r13 = 0
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            int r12 = r12 + 30273
            char r12 = (char) r12     // Catch:{ all -> 0x0282 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r11, r12)     // Catch:{ all -> 0x0282 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0282 }
            java.lang.String r11 = "values"
            java.lang.reflect.Method r8 = r8.getMethod(r11, r7)     // Catch:{ all -> 0x0282 }
            java.lang.Object r2 = r8.invoke(r2, r7)     // Catch:{ all -> 0x0282 }
            r8 = 18
            java.lang.String[] r8 = new java.lang.String[r8]     // Catch:{ all -> 0x02c5 }
            r8[r6] = r3     // Catch:{ all -> 0x02c5 }
            if (r21 != 0) goto L_0x0185
            int r11 = values     // Catch:{ all -> 0x02c5 }
            int r11 = r11 + 65
            int r12 = r11 % 128
            ClientDeviceConfigListenerNotFoundException = r12     // Catch:{ all -> 0x02c5 }
            int r11 = r11 % r4
            r12 = 77
            if (r11 != 0) goto L_0x0175
            r11 = 53
            goto L_0x0177
        L_0x0175:
            r11 = 77
        L_0x0177:
            if (r11 == r12) goto L_0x0182
            java.lang.String r11 = "USER_NA"
            r12 = 73
            int r12 = r12 / r6
            goto L_0x0187
        L_0x017f:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x02c5 }
        L_0x0182:
            java.lang.String r11 = "USER_NA"
            goto L_0x0187
        L_0x0185:
            r11 = r21
        L_0x0187:
            r8[r5] = r11     // Catch:{ all -> 0x02c5 }
            r8[r4] = r22     // Catch:{ all -> 0x02c5 }
            java.lang.String r11 = "Android 2.13.0"
            r8[r9] = r11     // Catch:{ all -> 0x02c5 }
            long r11 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x02c5 }
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch:{ all -> 0x02c5 }
            java.lang.String r0 = r0.format(r11)     // Catch:{ all -> 0x02c5 }
            r8[r10] = r0     // Catch:{ all -> 0x02c5 }
            r0 = 5
            java.lang.String r11 = "PVS_URL_NA"
            r8[r0] = r11     // Catch:{ all -> 0x02c5 }
            r0 = 6
            java.lang.String r11 = "CLOUD_PROJECT_NA"
            r8[r0] = r11     // Catch:{ all -> 0x02c5 }
            r0 = 7
            java.lang.String r11 = "TIMEOUT_NA"
            r8[r0] = r11     // Catch:{ all -> 0x02c5 }
            int r0 = android.os.Process.myPid()     // Catch:{ all -> 0x0279 }
            int r0 = r0 >> 22
            int r0 = r0 + 62
            float r11 = android.graphics.PointF.length(r13, r13)     // Catch:{ all -> 0x0279 }
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            int r11 = 11027 - r11
            int r12 = android.graphics.drawable.Drawable.resolveOpacity(r6, r6)     // Catch:{ all -> 0x0279 }
            int r12 = r12 + 30574
            char r12 = (char) r12     // Catch:{ all -> 0x0279 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r11, r12)     // Catch:{ all -> 0x0279 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0279 }
            java.lang.String r11 = "BuildConfig"
            java.lang.reflect.Method r0 = r0.getMethod(r11, r7)     // Catch:{ all -> 0x0279 }
            java.lang.Object r0 = r0.invoke(r7, r7)     // Catch:{ all -> 0x0279 }
            r11 = 8
            r8[r11] = r0     // Catch:{ all -> 0x02c5 }
            r0 = 9
            int r11 = android.graphics.Color.blue(r6)     // Catch:{ all -> 0x0270 }
            int r11 = 62 - r11
            java.lang.String r12 = ""
            r13 = 48
            int r12 = android.text.TextUtils.indexOf(r12, r13, r6, r6)     // Catch:{ all -> 0x0270 }
            int r12 = r12 + 11028
            int r13 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0270 }
            r14 = 16
            int r13 = r13 >> r14
            int r13 = r13 + 30574
            char r13 = (char) r13     // Catch:{ all -> 0x0270 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r11, r12, r13)     // Catch:{ all -> 0x0270 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x0270 }
            java.lang.String r12 = "values"
            java.lang.reflect.Method r11 = r11.getMethod(r12, r7)     // Catch:{ all -> 0x0270 }
            java.lang.Object r7 = r11.invoke(r7, r7)     // Catch:{ all -> 0x0270 }
            r8[r0] = r7     // Catch:{ all -> 0x02c5 }
            r0 = 10
            java.lang.String r7 = "\u0001\u0000"
            int[] r10 = new int[r10]     // Catch:{ all -> 0x02c5 }
            r11 = 33
            r10[r6] = r11     // Catch:{ all -> 0x02c5 }
            r10[r5] = r4     // Catch:{ all -> 0x02c5 }
            r10[r4] = r6     // Catch:{ all -> 0x02c5 }
            r10[r9] = r6     // Catch:{ all -> 0x02c5 }
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x02c5 }
            BuildConfig(r7, r10, r6, r4)     // Catch:{ all -> 0x02c5 }
            r4 = r4[r6]     // Catch:{ all -> 0x02c5 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x02c5 }
            java.lang.String r4 = r4.intern()     // Catch:{ all -> 0x02c5 }
            r8[r0] = r4     // Catch:{ all -> 0x02c5 }
            r0 = 11
            java.lang.String r4 = "MSG_NA"
            r8[r0] = r4     // Catch:{ all -> 0x02c5 }
            r0 = 12
            java.lang.String r4 = "TS_NA"
            r8[r0] = r4     // Catch:{ all -> 0x02c5 }
            r0 = 13
            r8[r0] = r2     // Catch:{ all -> 0x02c5 }
            r0 = 14
            java.lang.String r2 = "ERROR_SUB_CATEGORY_NA"
            r8[r0] = r2     // Catch:{ all -> 0x02c5 }
            r0 = 15
            java.lang.String r2 = "APP_STATUS_NA"
            r8[r0] = r2     // Catch:{ all -> 0x02c5 }
            java.lang.String r0 = "CONNECTION_TYPE_NA"
            r2 = 16
            r8[r2] = r0     // Catch:{ all -> 0x02c5 }
            r0 = 17
            java.lang.String r2 = "CONNECTION_STATUS_NA"
            r8[r0] = r2     // Catch:{ all -> 0x02c5 }
            com.geocomply.internal.toString r0 = com.geocomply.internal.toString.getCode()     // Catch:{ all -> 0x02c5 }
            com.geocomply.internal.Error$1 r2 = new com.geocomply.internal.Error$1     // Catch:{ all -> 0x02c5 }
            r2.<init>(r8, r3)     // Catch:{ all -> 0x02c5 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x02c5 }
            java.lang.String r5 = "storePvsMetadata@"
            r4.<init>(r5)     // Catch:{ all -> 0x02c5 }
            java.lang.String r5 = r20.toString()     // Catch:{ all -> 0x02c5 }
            r4.append(r5)     // Catch:{ all -> 0x02c5 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x02c5 }
            com.geocomply.internal.GeoComplyClient r2 = r2.BuildConfig(r4)     // Catch:{ all -> 0x02c5 }
            r0.CancelReason(r2)     // Catch:{ all -> 0x02c5 }
            monitor-exit(r20)
            return r3
        L_0x0270:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x02c5 }
            if (r2 == 0) goto L_0x0278
            throw r2     // Catch:{ all -> 0x02c5 }
        L_0x0278:
            throw r0     // Catch:{ all -> 0x02c5 }
        L_0x0279:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x02c5 }
            if (r2 == 0) goto L_0x0281
            throw r2     // Catch:{ all -> 0x02c5 }
        L_0x0281:
            throw r0     // Catch:{ all -> 0x02c5 }
        L_0x0282:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x02c5 }
            if (r2 == 0) goto L_0x028a
            throw r2     // Catch:{ all -> 0x02c5 }
        L_0x028a:
            throw r0     // Catch:{ all -> 0x02c5 }
        L_0x028b:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x02c5 }
            if (r2 == 0) goto L_0x0293
            throw r2     // Catch:{ all -> 0x02c5 }
        L_0x0293:
            throw r0     // Catch:{ all -> 0x02c5 }
        L_0x0294:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x02c5 }
            if (r2 == 0) goto L_0x029c
            throw r2     // Catch:{ all -> 0x02c5 }
        L_0x029c:
            throw r0     // Catch:{ all -> 0x02c5 }
        L_0x029d:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x02c5 }
            if (r2 == 0) goto L_0x02a5
            throw r2     // Catch:{ all -> 0x02c5 }
        L_0x02a5:
            throw r0     // Catch:{ all -> 0x02c5 }
        L_0x02a6:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x02c5 }
            if (r2 == 0) goto L_0x02ae
            throw r2     // Catch:{ all -> 0x02c5 }
        L_0x02ae:
            throw r0     // Catch:{ all -> 0x02c5 }
        L_0x02af:
            java.util.UUID r2 = java.util.UUID.randomUUID()     // Catch:{ all -> 0x02c5 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x02c5 }
            java.util.List<java.lang.String> r3 = r1.CancelReason     // Catch:{ all -> 0x02c5 }
            r3.add(r2)     // Catch:{ all -> 0x02c5 }
            r1.valueOf = r0     // Catch:{ all -> 0x02c5 }
            android.text.TextUtils.isEmpty(r23)     // Catch:{ all -> 0x02c5 }
            throw r7     // Catch:{ all -> 0x02c2 }
        L_0x02c2:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x02c5 }
        L_0x02c5:
            r0 = move-exception
            monitor-exit(r20)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.Error.BuildConfig(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    public final void values(int i10, String str, long j10, String str2, long j11, float f10, String str3, String str4) {
        Throwable cause;
        String str5 = str2;
        StringBuilder sb2 = new StringBuilder("onPvsFailure:");
        sb2.append(i10);
        sb2.append(", ");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(j10);
        try {
            ((Class) getCode.CancelReason(TextUtils.lastIndexOf("", '0', 0) + 56, 10569 - View.MeasureSpec.makeMeasureSpec(0, 0), (char) (Process.getGidForName("") + 55036))).getMethod("getCode", new Class[]{String.class}).invoke((Object) null, new Object[]{sb2.toString()});
            try {
                try {
                    try {
                        try {
                            String str6 = "CancelReason";
                            String str7 = "";
                            valueOf(i10, str, j10, str2, j11, f10, str3, str4, ((Boolean) ((Class) getCode.CancelReason((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 62, 11027 - Drawable.resolveOpacity(0, 0), (char) (30574 - TextUtils.indexOf("", "")))).getMethod("getCode", new Class[]{Context.class}).invoke((Object) null, new Object[]{((Class) getCode.CancelReason(49 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), ImageFormat.getBitsPerPixel(0) + 11090, (char) ExpandableListView.getPackedPositionType(0))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null)})).booleanValue(), (String) ((Class) getCode.CancelReason((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 63, 11027 - Color.green(0), (char) ((KeyEvent.getMaxKeyCode() >> 16) + 30574))).getMethod("isNeedRetry", (Class[]) null).invoke((Object) null, (Object[]) null), ((Boolean) ((Class) getCode.CancelReason(62 - (ViewConfiguration.getScrollBarSize() >> 8), TextUtils.indexOf("", '0', 0) + 11028, (char) ((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 30573))).getMethod("DisabledIndoorGeolocationException", (Class[]) null).invoke((Object) null, (Object[]) null)).booleanValue());
                            valueOf(str5);
                            try {
                                Context context = (Context) ((Class) getCode.CancelReason(49 - KeyEvent.keyCodeFromString(str7), 11088 - TextUtils.lastIndexOf(str7, '0'), (char) View.resolveSizeAndState(0, 0, 0))).getMethod(str6, (Class[]) null).invoke((Object) null, (Object[]) null);
                                if ((context != null ? 13 : 'Q') == 13) {
                                    int i11 = values + 19;
                                    ClientDeviceConfigListenerNotFoundException = i11 % 128;
                                    int i12 = i11 % 2;
                                    valueOf(context.getFilesDir().listFiles(), str5);
                                }
                                int i13 = values + 115;
                                ClientDeviceConfigListenerNotFoundException = i13 % 128;
                                int i14 = i13 % 2;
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
                    } finally {
                        Throwable cause2 = th.getCause();
                        if (cause2 != null) {
                            throw cause2;
                        }
                    }
                } finally {
                    Throwable cause3 = th.getCause();
                    if (cause3 != null) {
                        throw cause3;
                    }
                }
            } finally {
                Throwable cause4 = th.getCause();
                if (cause4 != null) {
                    throw cause4;
                }
            }
        } finally {
            Throwable cause5 = th.getCause();
            if (cause5 != null) {
                throw cause5;
            }
        }
    }

    private static String BuildConfig(String str) {
        int i10 = values + 29;
        ClientDeviceConfigListenerNotFoundException = i10 % 128;
        if (i10 % 2 != 0) {
            if ((!str.contains("?type=pvs") ? 'B' : 18) != 18) {
                if (str.contains("?")) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append("&type=pvs");
                    str = sb2.toString();
                    int i11 = ClientDeviceConfigListenerNotFoundException + 3;
                    values = i11 % 128;
                    int i12 = i11 % 2;
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str);
                    sb3.append("?type=pvs");
                    str = sb3.toString();
                }
            }
            int i13 = ClientDeviceConfigListenerNotFoundException + 23;
            values = i13 % 128;
            int i14 = i13 % 2;
            return str;
        }
        str.contains("?type=pvs");
        throw null;
    }

    private void valueOf(String str) {
        int i10 = values + 43;
        ClientDeviceConfigListenerNotFoundException = i10 % 128;
        int i11 = i10 % 2;
        this.CancelReason.remove(str);
        int i12 = ClientDeviceConfigListenerNotFoundException + 107;
        values = i12 % 128;
        if (!(i12 % 2 == 0)) {
            throw null;
        }
    }

    private void valueOf(File[] fileArr, String str) {
        int i10 = values + 83;
        ClientDeviceConfigListenerNotFoundException = i10 % 128;
        int i11 = i10 % 2;
        try {
            boolean z10 = false;
            if (((Class) getCode.CancelReason(49 - (ViewConfiguration.getTouchSlop() >> 8), 11089 - ((Process.getThreadPriority(0) + 20) >> 6), (char) View.combineMeasuredStates(0, 0))).getMethod("CancelReason", (Class[]) null).invoke((Object) null, (Object[]) null) != null) {
                GeoComplyClient CancelReason2 = new GeoComplyClient<String>(str) {
                    private File[] CancelReason;

                    /* access modifiers changed from: package-private */
                    public final GeoComplyClient CancelReason(File[] fileArr) {
                        this.CancelReason = fileArr;
                        return this;
                    }

                    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0227, code lost:
                        if (new org.json.JSONObject((java.lang.String) r0).optInt("code", -1) == com.geocomply.client.Error.NETWORK_CONNECTION.getCode()) goto L_0x05ee;
                     */
                    @android.annotation.SuppressLint({"LongLogTag"})
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public final com.geocomply.internal.GeoComplyClient.valueOf valueOf() {
                        /*
                            r50 = this;
                            r1 = r50
                            java.lang.String r2 = "geocomplypvslog_"
                            java.lang.String r3 = "CancelReason"
                            java.lang.Class<java.lang.String> r4 = java.lang.String.class
                            r5 = 0
                            r6 = 0
                            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r6)     // Catch:{ all -> 0x060a }
                            int r0 = r0 + 49
                            int r7 = android.os.Process.myPid()     // Catch:{ all -> 0x060a }
                            int r7 = r7 >> 22
                            int r7 = r7 + 11089
                            float r8 = android.util.TypedValue.complexToFloat(r6)     // Catch:{ all -> 0x060a }
                            r9 = 0
                            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
                            char r8 = (char) r8     // Catch:{ all -> 0x060a }
                            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r7, r8)     // Catch:{ all -> 0x060a }
                            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x060a }
                            java.lang.reflect.Method r0 = r0.getMethod(r3, r5)     // Catch:{ all -> 0x060a }
                            java.lang.Object r0 = r0.invoke(r5, r5)     // Catch:{ all -> 0x060a }
                            r7 = r0
                            android.content.Context r7 = (android.content.Context) r7     // Catch:{ all -> 0x060a }
                            long r10 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0613 }
                            java.io.File[] r0 = r1.CancelReason     // Catch:{ Exception -> 0x0613 }
                            if (r0 == 0) goto L_0x005d
                            int r8 = r0.length     // Catch:{ Exception -> 0x0613 }
                            r12 = 0
                            r13 = 0
                        L_0x003c:
                            if (r12 >= r8) goto L_0x005e
                            r14 = r0[r12]     // Catch:{ Exception -> 0x0613 }
                            java.lang.String r14 = r14.getName()     // Catch:{ Exception -> 0x0613 }
                            Params[] r15 = r1.CustomFields     // Catch:{ Exception -> 0x0613 }
                            java.lang.String[] r15 = (java.lang.String[]) r15     // Catch:{ Exception -> 0x0613 }
                            r15 = r15[r6]     // Catch:{ Exception -> 0x0613 }
                            boolean r15 = r14.contains(r15)     // Catch:{ Exception -> 0x0613 }
                            if (r15 == 0) goto L_0x005a
                            java.lang.String r15 = "geocomplypvs"
                            boolean r14 = r14.contains(r15)     // Catch:{ Exception -> 0x0613 }
                            if (r14 == 0) goto L_0x005a
                            int r13 = r13 + 1
                        L_0x005a:
                            int r12 = r12 + 1
                            goto L_0x003c
                        L_0x005d:
                            r13 = 0
                        L_0x005e:
                            r8 = 2
                            if (r13 == 0) goto L_0x0062
                            int r13 = r13 / r8
                        L_0x0062:
                            java.io.File[] r12 = r1.CancelReason     // Catch:{ Exception -> 0x0613 }
                            int r13 = r12.length     // Catch:{ Exception -> 0x0613 }
                            r14 = 0
                        L_0x0066:
                            if (r14 >= r13) goto L_0x05fe
                            r0 = r12[r14]     // Catch:{ Exception -> 0x0613 }
                            java.lang.String r15 = r0.getName()     // Catch:{ Exception -> 0x0613 }
                            Params[] r9 = r1.CustomFields     // Catch:{ Exception -> 0x0613 }
                            java.lang.String[] r9 = (java.lang.String[]) r9     // Catch:{ Exception -> 0x0613 }
                            r9 = r9[r6]     // Catch:{ Exception -> 0x0613 }
                            boolean r9 = r15.contains(r9)     // Catch:{ Exception -> 0x0613 }
                            if (r9 == 0) goto L_0x05e8
                            java.lang.String r9 = r0.getName()     // Catch:{ Exception -> 0x0613 }
                            boolean r0 = r9.contains(r2)     // Catch:{ Exception -> 0x0613 }
                            if (r0 == 0) goto L_0x05e8
                            java.lang.String r0 = "_"
                            java.lang.String[] r0 = r9.split(r0)     // Catch:{ Exception -> 0x0613 }
                            r15 = 1
                            r0 = r0[r15]     // Catch:{ Exception -> 0x0613 }
                            java.lang.String r5 = "geocomplypvsmetadata_"
                            java.lang.String r6 = java.lang.String.valueOf(r0)     // Catch:{ Exception -> 0x0613 }
                            java.lang.String r5 = r5.concat(r6)     // Catch:{ Exception -> 0x0613 }
                            java.lang.Object[] r6 = new java.lang.Object[r8]     // Catch:{ all -> 0x05df }
                            r6[r15] = r5     // Catch:{ all -> 0x05df }
                            r15 = 0
                            r6[r15] = r7     // Catch:{ all -> 0x05df }
                            int r17 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x05df }
                            int r17 = r17 >> 8
                            int r8 = r17 + 54
                            long r18 = android.widget.ExpandableListView.getPackedPositionForChild(r15, r15)     // Catch:{ all -> 0x05df }
                            r20 = 0
                            r22 = r12
                            int r12 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
                            int r12 = 9818 - r12
                            r18 = r13
                            int r13 = android.graphics.ImageFormat.getBitsPerPixel(r15)     // Catch:{ all -> 0x05df }
                            int r13 = r13 + 5591
                            char r13 = (char) r13     // Catch:{ all -> 0x05df }
                            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r12, r13)     // Catch:{ all -> 0x05df }
                            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x05df }
                            r12 = 2
                            java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x05df }
                            java.lang.Class<android.content.Context> r12 = android.content.Context.class
                            r15 = 0
                            r13[r15] = r12     // Catch:{ all -> 0x05df }
                            r12 = 1
                            r13[r12] = r4     // Catch:{ all -> 0x05df }
                            java.lang.reflect.Method r8 = r8.getMethod(r3, r13)     // Catch:{ all -> 0x05df }
                            r12 = 0
                            java.lang.Object r6 = r8.invoke(r12, r6)     // Catch:{ all -> 0x05df }
                            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ all -> 0x05df }
                            boolean r6 = r6.booleanValue()     // Catch:{ all -> 0x05df }
                            java.lang.String r12 = "valueOf"
                            java.lang.String r15 = ""
                            if (r6 == 0) goto L_0x03bc
                            r6 = 2
                            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x03b3 }
                            r6 = 1
                            r8[r6] = r9     // Catch:{ all -> 0x03b3 }
                            r6 = 0
                            r8[r6] = r7     // Catch:{ all -> 0x03b3 }
                            int r17 = android.text.TextUtils.getOffsetBefore(r15, r6)     // Catch:{ all -> 0x03b3 }
                            int r13 = 54 - r17
                            long r23 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x03b3 }
                            r25 = -1
                            r27 = r10
                            int r10 = (r23 > r25 ? 1 : (r23 == r25 ? 0 : -1))
                            int r10 = r10 + 9818
                            int r11 = android.view.View.MeasureSpec.getSize(r6)     // Catch:{ all -> 0x03b3 }
                            int r6 = 5590 - r11
                            char r6 = (char) r6     // Catch:{ all -> 0x03b3 }
                            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r13, r10, r6)     // Catch:{ all -> 0x03b3 }
                            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x03b3 }
                            r10 = 2
                            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x03b3 }
                            java.lang.Class<android.content.Context> r10 = android.content.Context.class
                            r13 = 0
                            r11[r13] = r10     // Catch:{ all -> 0x03b3 }
                            r10 = 1
                            r11[r10] = r4     // Catch:{ all -> 0x03b3 }
                            java.lang.reflect.Method r6 = r6.getMethod(r3, r11)     // Catch:{ all -> 0x03b3 }
                            r10 = 0
                            java.lang.Object r6 = r6.invoke(r10, r8)     // Catch:{ all -> 0x03b3 }
                            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ all -> 0x03b3 }
                            boolean r6 = r6.booleanValue()     // Catch:{ all -> 0x03b3 }
                            if (r6 == 0) goto L_0x03be
                            com.geocomply.internal.Error r6 = com.geocomply.internal.Error.this     // Catch:{ Exception -> 0x0613 }
                            java.util.List r6 = com.geocomply.internal.Error.BuildConfig((com.geocomply.internal.Error) r6)     // Catch:{ Exception -> 0x0613 }
                            boolean r6 = r6.contains(r0)     // Catch:{ Exception -> 0x0613 }
                            if (r6 != 0) goto L_0x03be
                            r6 = 2
                            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch:{ all -> 0x03aa }
                            r6 = 1
                            r0[r6] = r9     // Catch:{ all -> 0x03aa }
                            r6 = 0
                            r0[r6] = r7     // Catch:{ all -> 0x03aa }
                            int r8 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x03aa }
                            r10 = 16
                            int r8 = r8 >> r10
                            int r8 = r8 + 55
                            int r10 = android.text.TextUtils.getCapsMode(r15, r6, r6)     // Catch:{ all -> 0x03aa }
                            int r10 = 10569 - r10
                            r11 = 55035(0xd6fb, float:7.712E-41)
                            int r13 = android.text.TextUtils.getOffsetAfter(r15, r6)     // Catch:{ all -> 0x03aa }
                            int r11 = r11 - r13
                            char r6 = (char) r11     // Catch:{ all -> 0x03aa }
                            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r8, r10, r6)     // Catch:{ all -> 0x03aa }
                            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x03aa }
                            r8 = 2
                            java.lang.Class[] r10 = new java.lang.Class[r8]     // Catch:{ all -> 0x03aa }
                            java.lang.Class<android.content.Context> r8 = android.content.Context.class
                            r11 = 0
                            r10[r11] = r8     // Catch:{ all -> 0x03aa }
                            r8 = 1
                            r10[r8] = r4     // Catch:{ all -> 0x03aa }
                            java.lang.reflect.Method r6 = r6.getMethod(r12, r10)     // Catch:{ all -> 0x03aa }
                            r10 = 0
                            java.lang.Object r0 = r6.invoke(r10, r0)     // Catch:{ all -> 0x03aa }
                            r49 = r0
                            java.lang.String[] r49 = (java.lang.String[]) r49     // Catch:{ all -> 0x03aa }
                            r6 = 2
                            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch:{ all -> 0x03a1 }
                            r0[r8] = r5     // Catch:{ all -> 0x03a1 }
                            r6 = 0
                            r0[r6] = r7     // Catch:{ all -> 0x03a1 }
                            int r6 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x03a1 }
                            r8 = 16
                            int r6 = r6 >> r8
                            int r6 = r6 + 54
                            r10 = 48
                            int r11 = android.text.TextUtils.indexOf(r15, r10)     // Catch:{ all -> 0x03a1 }
                            int r10 = 9818 - r11
                            int r11 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x03a1 }
                            int r11 = r11 >> r8
                            int r8 = 5590 - r11
                            char r8 = (char) r8     // Catch:{ all -> 0x03a1 }
                            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r10, r8)     // Catch:{ all -> 0x03a1 }
                            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x03a1 }
                            java.lang.String r8 = "BuildConfig"
                            r10 = 2
                            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x03a1 }
                            java.lang.Class<android.content.Context> r10 = android.content.Context.class
                            r13 = 0
                            r11[r13] = r10     // Catch:{ all -> 0x03a1 }
                            r10 = 1
                            r11[r10] = r4     // Catch:{ all -> 0x03a1 }
                            java.lang.reflect.Method r6 = r6.getMethod(r8, r11)     // Catch:{ all -> 0x03a1 }
                            r8 = 0
                            java.lang.Object r0 = r6.invoke(r8, r0)     // Catch:{ all -> 0x03a1 }
                            java.lang.String[] r0 = (java.lang.String[]) r0     // Catch:{ all -> 0x03a1 }
                            com.geocomply.internal.Error r6 = com.geocomply.internal.Error.this     // Catch:{ Exception -> 0x0613 }
                            java.lang.String r6 = com.geocomply.internal.Error.CancelReason((com.geocomply.internal.Error) r6)     // Catch:{ Exception -> 0x0613 }
                            boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch:{ Exception -> 0x0613 }
                            if (r6 != 0) goto L_0x02fb
                            com.geocomply.internal.onBluetoothDisable r6 = new com.geocomply.internal.onBluetoothDisable     // Catch:{ Exception -> 0x0613 }
                            r8 = 0
                            r6.<init>(r7, r8)     // Catch:{ Exception -> 0x0613 }
                            com.geocomply.internal.Error r8 = com.geocomply.internal.Error.this     // Catch:{ Exception -> 0x0613 }
                            java.lang.String r8 = com.geocomply.internal.Error.CancelReason((com.geocomply.internal.Error) r8)     // Catch:{ Exception -> 0x0613 }
                            java.lang.String r30 = com.geocomply.internal.Error.values(r8)     // Catch:{ Exception -> 0x0613 }
                            r8 = 0
                            r31 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            r8 = 1
                            r32 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            r8 = 2
                            r33 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            r8 = 3
                            r34 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            r8 = 4
                            r35 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            r8 = 5
                            r36 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            r8 = 6
                            r37 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            r8 = 7
                            r38 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            r8 = 8
                            r39 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            r8 = 9
                            r40 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            r8 = 10
                            r41 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            r8 = 11
                            r42 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            r8 = 12
                            r43 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            r8 = 13
                            r44 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            r8 = 14
                            r45 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            r8 = 15
                            r46 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            r8 = 16
                            r47 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            r8 = 17
                            r48 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            r29 = r6
                            java.lang.Object r0 = r29.CancelReason(r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49)     // Catch:{ Exception -> 0x0613 }
                            if (r0 == 0) goto L_0x05ee
                            org.json.JSONObject r6 = new org.json.JSONObject     // Catch:{ JSONException -> 0x022e }
                            java.lang.String r0 = (java.lang.String) r0     // Catch:{ JSONException -> 0x022e }
                            r6.<init>(r0)     // Catch:{ JSONException -> 0x022e }
                            java.lang.String r0 = "code"
                            r8 = -1
                            int r0 = r6.optInt(r0, r8)     // Catch:{ JSONException -> 0x022e }
                            com.geocomply.client.Error r6 = com.geocomply.client.Error.NETWORK_CONNECTION     // Catch:{ JSONException -> 0x022e }
                            int r6 = r6.getCode()     // Catch:{ JSONException -> 0x022e }
                            if (r0 != r6) goto L_0x0232
                            goto L_0x05ee
                        L_0x022b:
                            r0 = move-exception
                            goto L_0x02b9
                        L_0x022e:
                            r0 = move-exception
                            r0.printStackTrace()     // Catch:{ Exception -> 0x022b }
                        L_0x0232:
                            r6 = 2
                            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch:{ all -> 0x02b0 }
                            r6 = 1
                            r0[r6] = r9     // Catch:{ all -> 0x02b0 }
                            r6 = 0
                            r0[r6] = r7     // Catch:{ all -> 0x02b0 }
                            long r8 = android.widget.ExpandableListView.getPackedPositionForChild(r6, r6)     // Catch:{ all -> 0x02b0 }
                            int r6 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
                            int r6 = 53 - r6
                            int r8 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x02b0 }
                            r9 = 16
                            int r8 = r8 >> r9
                            int r8 = r8 + 9819
                            int r9 = android.os.Process.getGidForName(r15)     // Catch:{ all -> 0x02b0 }
                            int r9 = 5589 - r9
                            char r9 = (char) r9     // Catch:{ all -> 0x02b0 }
                            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r8, r9)     // Catch:{ all -> 0x02b0 }
                            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x02b0 }
                            r8 = 2
                            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x02b0 }
                            java.lang.Class<android.content.Context> r8 = android.content.Context.class
                            r10 = 0
                            r9[r10] = r8     // Catch:{ all -> 0x02b0 }
                            r8 = 1
                            r9[r8] = r4     // Catch:{ all -> 0x02b0 }
                            java.lang.reflect.Method r6 = r6.getMethod(r12, r9)     // Catch:{ all -> 0x02b0 }
                            r9 = 0
                            r6.invoke(r9, r0)     // Catch:{ all -> 0x02b0 }
                            r6 = 2
                            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch:{ all -> 0x02a7 }
                            r0[r8] = r5     // Catch:{ all -> 0x02a7 }
                            r5 = 0
                            r0[r5] = r7     // Catch:{ all -> 0x02a7 }
                            int r5 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x02a7 }
                            r6 = 16
                            int r5 = r5 >> r6
                            int r5 = 54 - r5
                            int r8 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x02a7 }
                            int r6 = r8 >> 16
                            int r6 = r6 + 9819
                            int r8 = android.widget.ExpandableListView.getPackedPositionChild(r20)     // Catch:{ all -> 0x02a7 }
                            int r8 = r8 + 5591
                            char r8 = (char) r8     // Catch:{ all -> 0x02a7 }
                            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r6, r8)     // Catch:{ all -> 0x02a7 }
                            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x02a7 }
                            r6 = 2
                            java.lang.Class[] r8 = new java.lang.Class[r6]     // Catch:{ all -> 0x02a7 }
                            java.lang.Class<android.content.Context> r6 = android.content.Context.class
                            r9 = 0
                            r8[r9] = r6     // Catch:{ all -> 0x02a7 }
                            r6 = 1
                            r8[r6] = r4     // Catch:{ all -> 0x02a7 }
                            java.lang.reflect.Method r5 = r5.getMethod(r12, r8)     // Catch:{ all -> 0x02a7 }
                            r6 = 0
                            r5.invoke(r6, r0)     // Catch:{ all -> 0x02a7 }
                            goto L_0x05ee
                        L_0x02a7:
                            r0 = move-exception
                            java.lang.Throwable r5 = r0.getCause()     // Catch:{ Exception -> 0x022b }
                            if (r5 == 0) goto L_0x02af
                            throw r5     // Catch:{ Exception -> 0x022b }
                        L_0x02af:
                            throw r0     // Catch:{ Exception -> 0x022b }
                        L_0x02b0:
                            r0 = move-exception
                            java.lang.Throwable r5 = r0.getCause()     // Catch:{ Exception -> 0x022b }
                            if (r5 == 0) goto L_0x02b8
                            throw r5     // Catch:{ Exception -> 0x022b }
                        L_0x02b8:
                            throw r0     // Catch:{ Exception -> 0x022b }
                        L_0x02b9:
                            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0613 }
                            r5 = 1
                            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x02f2 }
                            r5 = 0
                            r6[r5] = r0     // Catch:{ all -> 0x02f2 }
                            int r0 = android.view.View.resolveSizeAndState(r5, r5, r5)     // Catch:{ all -> 0x02f2 }
                            int r0 = 55 - r0
                            int r8 = android.graphics.drawable.Drawable.resolveOpacity(r5, r5)     // Catch:{ all -> 0x02f2 }
                            int r8 = r8 + 10569
                            r9 = 55034(0xd6fa, float:7.7119E-41)
                            long r10 = android.widget.ExpandableListView.getPackedPositionForChild(r5, r5)     // Catch:{ all -> 0x02f2 }
                            int r5 = (r10 > r20 ? 1 : (r10 == r20 ? 0 : -1))
                            int r9 = r9 - r5
                            char r5 = (char) r9     // Catch:{ all -> 0x02f2 }
                            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r8, r5)     // Catch:{ all -> 0x02f2 }
                            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x02f2 }
                            java.lang.String r5 = "BuildConfig"
                            r8 = 1
                            java.lang.Class[] r8 = new java.lang.Class[r8]     // Catch:{ all -> 0x02f2 }
                            r9 = 0
                            r8[r9] = r4     // Catch:{ all -> 0x02f2 }
                            java.lang.reflect.Method r0 = r0.getMethod(r5, r8)     // Catch:{ all -> 0x02f2 }
                            r5 = 0
                            r0.invoke(r5, r6)     // Catch:{ all -> 0x02f2 }
                            goto L_0x05ee
                        L_0x02f2:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0613 }
                            if (r2 == 0) goto L_0x02fa
                            throw r2     // Catch:{ Exception -> 0x0613 }
                        L_0x02fa:
                            throw r0     // Catch:{ Exception -> 0x0613 }
                        L_0x02fb:
                            com.geocomply.internal.Error r6 = com.geocomply.internal.Error.this     // Catch:{ Exception -> 0x0613 }
                            java.lang.String r6 = com.geocomply.internal.Error.CancelReason((com.geocomply.internal.Error) r6)     // Catch:{ Exception -> 0x0613 }
                            android.text.TextUtils.isEmpty(r6)     // Catch:{ Exception -> 0x0613 }
                            if (r0 == 0) goto L_0x031a
                            int r6 = r0.length     // Catch:{ Exception -> 0x0613 }
                            r8 = 14
                            if (r6 >= r8) goto L_0x05ee
                            com.geocomply.internal.Error r6 = com.geocomply.internal.Error.this     // Catch:{ Exception -> 0x0613 }
                            java.util.List r6 = com.geocomply.internal.Error.BuildConfig((com.geocomply.internal.Error) r6)     // Catch:{ Exception -> 0x0613 }
                            r8 = 0
                            r0 = r0[r8]     // Catch:{ Exception -> 0x0613 }
                            boolean r0 = r6.contains(r0)     // Catch:{ Exception -> 0x0613 }
                            if (r0 != 0) goto L_0x05ee
                        L_0x031a:
                            r6 = 2
                            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch:{ all -> 0x0398 }
                            r6 = 1
                            r0[r6] = r9     // Catch:{ all -> 0x0398 }
                            r6 = 0
                            r0[r6] = r7     // Catch:{ all -> 0x0398 }
                            r8 = 48
                            int r8 = android.text.TextUtils.indexOf(r15, r8, r6)     // Catch:{ all -> 0x0398 }
                            int r8 = r8 + 55
                            int r6 = android.os.Process.myTid()     // Catch:{ all -> 0x0398 }
                            int r6 = r6 >> 22
                            int r6 = 9819 - r6
                            int r9 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0398 }
                            r10 = 16
                            int r9 = r9 >> r10
                            int r9 = r9 + 5590
                            char r9 = (char) r9     // Catch:{ all -> 0x0398 }
                            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r8, r6, r9)     // Catch:{ all -> 0x0398 }
                            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0398 }
                            r8 = 2
                            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x0398 }
                            java.lang.Class<android.content.Context> r8 = android.content.Context.class
                            r10 = 0
                            r9[r10] = r8     // Catch:{ all -> 0x0398 }
                            r8 = 1
                            r9[r8] = r4     // Catch:{ all -> 0x0398 }
                            java.lang.reflect.Method r6 = r6.getMethod(r12, r9)     // Catch:{ all -> 0x0398 }
                            r9 = 0
                            r6.invoke(r9, r0)     // Catch:{ all -> 0x0398 }
                            r6 = 2
                            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch:{ all -> 0x038f }
                            r0[r8] = r5     // Catch:{ all -> 0x038f }
                            r5 = 0
                            r0[r5] = r7     // Catch:{ all -> 0x038f }
                            int r6 = android.text.TextUtils.indexOf(r15, r15, r5)     // Catch:{ all -> 0x038f }
                            int r6 = 54 - r6
                            r8 = 0
                            float r9 = android.graphics.PointF.length(r8, r8)     // Catch:{ all -> 0x038f }
                            int r9 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
                            int r9 = r9 + 9819
                            int r8 = android.view.View.getDefaultSize(r5, r5)     // Catch:{ all -> 0x038f }
                            int r5 = 5590 - r8
                            char r5 = (char) r5     // Catch:{ all -> 0x038f }
                            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r6, r9, r5)     // Catch:{ all -> 0x038f }
                            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x038f }
                            r6 = 2
                            java.lang.Class[] r8 = new java.lang.Class[r6]     // Catch:{ all -> 0x038f }
                            java.lang.Class<android.content.Context> r6 = android.content.Context.class
                            r9 = 0
                            r8[r9] = r6     // Catch:{ all -> 0x038f }
                            r6 = 1
                            r8[r6] = r4     // Catch:{ all -> 0x038f }
                            java.lang.reflect.Method r5 = r5.getMethod(r12, r8)     // Catch:{ all -> 0x038f }
                            r6 = 0
                            r5.invoke(r6, r0)     // Catch:{ all -> 0x038f }
                            goto L_0x05ee
                        L_0x038f:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0613 }
                            if (r2 == 0) goto L_0x0397
                            throw r2     // Catch:{ Exception -> 0x0613 }
                        L_0x0397:
                            throw r0     // Catch:{ Exception -> 0x0613 }
                        L_0x0398:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0613 }
                            if (r2 == 0) goto L_0x03a0
                            throw r2     // Catch:{ Exception -> 0x0613 }
                        L_0x03a0:
                            throw r0     // Catch:{ Exception -> 0x0613 }
                        L_0x03a1:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0613 }
                            if (r2 == 0) goto L_0x03a9
                            throw r2     // Catch:{ Exception -> 0x0613 }
                        L_0x03a9:
                            throw r0     // Catch:{ Exception -> 0x0613 }
                        L_0x03aa:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0613 }
                            if (r2 == 0) goto L_0x03b2
                            throw r2     // Catch:{ Exception -> 0x0613 }
                        L_0x03b2:
                            throw r0     // Catch:{ Exception -> 0x0613 }
                        L_0x03b3:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0613 }
                            if (r2 == 0) goto L_0x03bb
                            throw r2     // Catch:{ Exception -> 0x0613 }
                        L_0x03bb:
                            throw r0     // Catch:{ Exception -> 0x0613 }
                        L_0x03bc:
                            r27 = r10
                        L_0x03be:
                            r6 = 2
                            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x05d6 }
                            r6 = 1
                            r8[r6] = r5     // Catch:{ all -> 0x05d6 }
                            r6 = 0
                            r8[r6] = r7     // Catch:{ all -> 0x05d6 }
                            long r10 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x05d6 }
                            int r13 = (r10 > r20 ? 1 : (r10 == r20 ? 0 : -1))
                            int r10 = 55 - r13
                            int r11 = android.text.TextUtils.getOffsetAfter(r15, r6)     // Catch:{ all -> 0x05d6 }
                            int r11 = r11 + 9819
                            float r6 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x05d6 }
                            r13 = 0
                            int r6 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
                            int r6 = 5591 - r6
                            char r6 = (char) r6     // Catch:{ all -> 0x05d6 }
                            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r10, r11, r6)     // Catch:{ all -> 0x05d6 }
                            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x05d6 }
                            r10 = 2
                            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x05d6 }
                            java.lang.Class<android.content.Context> r10 = android.content.Context.class
                            r16 = 0
                            r11[r16] = r10     // Catch:{ all -> 0x05d6 }
                            r10 = 1
                            r11[r10] = r4     // Catch:{ all -> 0x05d6 }
                            java.lang.reflect.Method r6 = r6.getMethod(r3, r11)     // Catch:{ all -> 0x05d6 }
                            r10 = 0
                            java.lang.Object r6 = r6.invoke(r10, r8)     // Catch:{ all -> 0x05d6 }
                            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ all -> 0x05d6 }
                            boolean r6 = r6.booleanValue()     // Catch:{ all -> 0x05d6 }
                            if (r6 != 0) goto L_0x0499
                            r6 = 2
                            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x0490 }
                            r6 = 1
                            r8[r6] = r9     // Catch:{ all -> 0x0490 }
                            r6 = 0
                            r8[r6] = r7     // Catch:{ all -> 0x0490 }
                            int r10 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0490 }
                            r11 = 16
                            int r10 = r10 >> r11
                            int r10 = 54 - r10
                            long r23 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0490 }
                            r25 = -1
                            int r11 = (r23 > r25 ? 1 : (r23 == r25 ? 0 : -1))
                            int r11 = r11 + 9818
                            long r23 = android.widget.ExpandableListView.getPackedPositionForGroup(r6)     // Catch:{ all -> 0x0490 }
                            int r6 = (r23 > r20 ? 1 : (r23 == r20 ? 0 : -1))
                            int r6 = 5590 - r6
                            char r6 = (char) r6     // Catch:{ all -> 0x0490 }
                            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r10, r11, r6)     // Catch:{ all -> 0x0490 }
                            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0490 }
                            r10 = 2
                            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x0490 }
                            java.lang.Class<android.content.Context> r10 = android.content.Context.class
                            r16 = 0
                            r11[r16] = r10     // Catch:{ all -> 0x0490 }
                            r10 = 1
                            r11[r10] = r4     // Catch:{ all -> 0x0490 }
                            java.lang.reflect.Method r6 = r6.getMethod(r3, r11)     // Catch:{ all -> 0x0490 }
                            r10 = 0
                            java.lang.Object r6 = r6.invoke(r10, r8)     // Catch:{ all -> 0x0490 }
                            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ all -> 0x0490 }
                            boolean r6 = r6.booleanValue()     // Catch:{ all -> 0x0490 }
                            if (r6 == 0) goto L_0x0499
                            r5 = 2
                            java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch:{ all -> 0x0487 }
                            r5 = 1
                            r0[r5] = r9     // Catch:{ all -> 0x0487 }
                            r5 = 0
                            r0[r5] = r7     // Catch:{ all -> 0x0487 }
                            long r8 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0487 }
                            int r6 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
                            int r6 = r6 + 53
                            long r8 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0487 }
                            int r10 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
                            int r8 = 9820 - r10
                            long r9 = android.widget.ExpandableListView.getPackedPositionForGroup(r5)     // Catch:{ all -> 0x0487 }
                            int r5 = (r9 > r20 ? 1 : (r9 == r20 ? 0 : -1))
                            int r5 = r5 + 5590
                            char r5 = (char) r5     // Catch:{ all -> 0x0487 }
                            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r6, r8, r5)     // Catch:{ all -> 0x0487 }
                            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0487 }
                            r6 = 2
                            java.lang.Class[] r8 = new java.lang.Class[r6]     // Catch:{ all -> 0x0487 }
                            java.lang.Class<android.content.Context> r6 = android.content.Context.class
                            r9 = 0
                            r8[r9] = r6     // Catch:{ all -> 0x0487 }
                            r6 = 1
                            r8[r6] = r4     // Catch:{ all -> 0x0487 }
                            java.lang.reflect.Method r5 = r5.getMethod(r12, r8)     // Catch:{ all -> 0x0487 }
                            r6 = 0
                            r5.invoke(r6, r0)     // Catch:{ all -> 0x0487 }
                            goto L_0x05ee
                        L_0x0487:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0613 }
                            if (r2 == 0) goto L_0x048f
                            throw r2     // Catch:{ Exception -> 0x0613 }
                        L_0x048f:
                            throw r0     // Catch:{ Exception -> 0x0613 }
                        L_0x0490:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0613 }
                            if (r2 == 0) goto L_0x0498
                            throw r2     // Catch:{ Exception -> 0x0613 }
                        L_0x0498:
                            throw r0     // Catch:{ Exception -> 0x0613 }
                        L_0x0499:
                            r6 = 2
                            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x05cd }
                            r6 = 1
                            r8[r6] = r5     // Catch:{ all -> 0x05cd }
                            r6 = 0
                            r8[r6] = r7     // Catch:{ all -> 0x05cd }
                            r10 = 48
                            int r11 = android.text.TextUtils.lastIndexOf(r15, r10, r6)     // Catch:{ all -> 0x05cd }
                            int r10 = 53 - r11
                            long r23 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x05cd }
                            int r11 = (r23 > r20 ? 1 : (r23 == r20 ? 0 : -1))
                            int r11 = 9820 - r11
                            long r23 = android.widget.ExpandableListView.getPackedPositionForGroup(r6)     // Catch:{ all -> 0x05cd }
                            int r6 = (r23 > r20 ? 1 : (r23 == r20 ? 0 : -1))
                            int r6 = 5590 - r6
                            char r6 = (char) r6     // Catch:{ all -> 0x05cd }
                            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r10, r11, r6)     // Catch:{ all -> 0x05cd }
                            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x05cd }
                            r10 = 2
                            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x05cd }
                            java.lang.Class<android.content.Context> r10 = android.content.Context.class
                            r16 = 0
                            r11[r16] = r10     // Catch:{ all -> 0x05cd }
                            r10 = 1
                            r11[r10] = r4     // Catch:{ all -> 0x05cd }
                            java.lang.reflect.Method r6 = r6.getMethod(r3, r11)     // Catch:{ all -> 0x05cd }
                            r10 = 0
                            java.lang.Object r6 = r6.invoke(r10, r8)     // Catch:{ all -> 0x05cd }
                            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ all -> 0x05cd }
                            boolean r6 = r6.booleanValue()     // Catch:{ all -> 0x05cd }
                            if (r6 == 0) goto L_0x056b
                            r6 = 2
                            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x0562 }
                            r6 = 1
                            r8[r6] = r9     // Catch:{ all -> 0x0562 }
                            r6 = 0
                            r8[r6] = r7     // Catch:{ all -> 0x0562 }
                            int r10 = android.os.Process.getThreadPriority(r6)     // Catch:{ all -> 0x0562 }
                            int r10 = r10 + 20
                            int r10 = r10 >> 6
                            int r10 = r10 + 54
                            long r23 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0562 }
                            int r11 = (r23 > r20 ? 1 : (r23 == r20 ? 0 : -1))
                            int r11 = 9820 - r11
                            int r13 = android.graphics.Color.argb(r6, r6, r6, r6)     // Catch:{ all -> 0x0562 }
                            int r13 = r13 + 5590
                            char r6 = (char) r13     // Catch:{ all -> 0x0562 }
                            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r10, r11, r6)     // Catch:{ all -> 0x0562 }
                            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0562 }
                            r10 = 2
                            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x0562 }
                            java.lang.Class<android.content.Context> r10 = android.content.Context.class
                            r13 = 0
                            r11[r13] = r10     // Catch:{ all -> 0x0562 }
                            r10 = 1
                            r11[r10] = r4     // Catch:{ all -> 0x0562 }
                            java.lang.reflect.Method r6 = r6.getMethod(r3, r11)     // Catch:{ all -> 0x0562 }
                            r10 = 0
                            java.lang.Object r6 = r6.invoke(r10, r8)     // Catch:{ all -> 0x0562 }
                            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ all -> 0x0562 }
                            boolean r6 = r6.booleanValue()     // Catch:{ all -> 0x0562 }
                            if (r6 != 0) goto L_0x056b
                            r6 = 2
                            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch:{ all -> 0x0559 }
                            r6 = 1
                            r0[r6] = r5     // Catch:{ all -> 0x0559 }
                            r5 = 0
                            r0[r5] = r7     // Catch:{ all -> 0x0559 }
                            int r6 = android.view.KeyEvent.getDeadChar(r5, r5)     // Catch:{ all -> 0x0559 }
                            int r6 = r6 + 54
                            int r8 = android.os.Process.getGidForName(r15)     // Catch:{ all -> 0x0559 }
                            int r8 = 9818 - r8
                            int r9 = android.view.Gravity.getAbsoluteGravity(r5, r5)     // Catch:{ all -> 0x0559 }
                            int r5 = 5590 - r9
                            char r5 = (char) r5     // Catch:{ all -> 0x0559 }
                            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r6, r8, r5)     // Catch:{ all -> 0x0559 }
                            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0559 }
                            r6 = 2
                            java.lang.Class[] r8 = new java.lang.Class[r6]     // Catch:{ all -> 0x0559 }
                            java.lang.Class<android.content.Context> r6 = android.content.Context.class
                            r9 = 0
                            r8[r9] = r6     // Catch:{ all -> 0x0559 }
                            r6 = 1
                            r8[r6] = r4     // Catch:{ all -> 0x0559 }
                            java.lang.reflect.Method r5 = r5.getMethod(r12, r8)     // Catch:{ all -> 0x0559 }
                            r6 = 0
                            r5.invoke(r6, r0)     // Catch:{ all -> 0x0559 }
                            goto L_0x05ee
                        L_0x0559:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0613 }
                            if (r2 == 0) goto L_0x0561
                            throw r2     // Catch:{ Exception -> 0x0613 }
                        L_0x0561:
                            throw r0     // Catch:{ Exception -> 0x0613 }
                        L_0x0562:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0613 }
                            if (r2 == 0) goto L_0x056a
                            throw r2     // Catch:{ Exception -> 0x0613 }
                        L_0x056a:
                            throw r0     // Catch:{ Exception -> 0x0613 }
                        L_0x056b:
                            com.geocomply.internal.Error r5 = com.geocomply.internal.Error.this     // Catch:{ Exception -> 0x0613 }
                            java.util.List r5 = com.geocomply.internal.Error.BuildConfig((com.geocomply.internal.Error) r5)     // Catch:{ Exception -> 0x0613 }
                            boolean r0 = r5.contains(r0)     // Catch:{ Exception -> 0x0613 }
                            if (r0 == 0) goto L_0x057d
                            boolean r0 = r9.contains(r2)     // Catch:{ Exception -> 0x0613 }
                            if (r0 != 0) goto L_0x05ee
                        L_0x057d:
                            r5 = 2
                            java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch:{ all -> 0x05c4 }
                            r5 = 1
                            r0[r5] = r9     // Catch:{ all -> 0x05c4 }
                            r5 = 0
                            r0[r5] = r7     // Catch:{ all -> 0x05c4 }
                            int r6 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x05c4 }
                            r8 = 16
                            int r6 = r6 >> r8
                            int r6 = r6 + 54
                            r8 = 48
                            int r8 = android.text.TextUtils.lastIndexOf(r15, r8, r5)     // Catch:{ all -> 0x05c4 }
                            int r8 = r8 + 9820
                            int r10 = android.graphics.Color.argb(r5, r5, r5, r5)     // Catch:{ all -> 0x05c4 }
                            int r5 = 5590 - r10
                            char r5 = (char) r5     // Catch:{ all -> 0x05c4 }
                            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r6, r8, r5)     // Catch:{ all -> 0x05c4 }
                            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x05c4 }
                            r6 = 2
                            java.lang.Class[] r8 = new java.lang.Class[r6]     // Catch:{ all -> 0x05c4 }
                            java.lang.Class<android.content.Context> r10 = android.content.Context.class
                            r11 = 0
                            r8[r11] = r10     // Catch:{ all -> 0x05c4 }
                            r10 = 1
                            r8[r10] = r4     // Catch:{ all -> 0x05c4 }
                            java.lang.reflect.Method r5 = r5.getMethod(r3, r8)     // Catch:{ all -> 0x05c4 }
                            r8 = 0
                            java.lang.Object r0 = r5.invoke(r8, r0)     // Catch:{ all -> 0x05c4 }
                            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x05c4 }
                            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x05c4 }
                            if (r0 != 0) goto L_0x05f0
                            r9.contains(r2)     // Catch:{ Exception -> 0x0613 }
                            goto L_0x05f0
                        L_0x05c4:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0613 }
                            if (r2 == 0) goto L_0x05cc
                            throw r2     // Catch:{ Exception -> 0x0613 }
                        L_0x05cc:
                            throw r0     // Catch:{ Exception -> 0x0613 }
                        L_0x05cd:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0613 }
                            if (r2 == 0) goto L_0x05d5
                            throw r2     // Catch:{ Exception -> 0x0613 }
                        L_0x05d5:
                            throw r0     // Catch:{ Exception -> 0x0613 }
                        L_0x05d6:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0613 }
                            if (r2 == 0) goto L_0x05de
                            throw r2     // Catch:{ Exception -> 0x0613 }
                        L_0x05de:
                            throw r0     // Catch:{ Exception -> 0x0613 }
                        L_0x05df:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0613 }
                            if (r2 == 0) goto L_0x05e7
                            throw r2     // Catch:{ Exception -> 0x0613 }
                        L_0x05e7:
                            throw r0     // Catch:{ Exception -> 0x0613 }
                        L_0x05e8:
                            r27 = r10
                            r22 = r12
                            r18 = r13
                        L_0x05ee:
                            r6 = 2
                            r11 = 0
                        L_0x05f0:
                            int r14 = r14 + 1
                            r13 = r18
                            r12 = r22
                            r10 = r27
                            r5 = 0
                            r6 = 0
                            r8 = 2
                            r9 = 0
                            goto L_0x0066
                        L_0x05fe:
                            r27 = r10
                            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0613 }
                            long r2 = r2 - r27
                            r4 = 1000(0x3e8, double:4.94E-321)
                            long r2 = r2 / r4
                            goto L_0x0613
                        L_0x060a:
                            r0 = move-exception
                            java.lang.Throwable r2 = r0.getCause()     // Catch:{ Exception -> 0x0613 }
                            if (r2 == 0) goto L_0x0612
                            throw r2     // Catch:{ Exception -> 0x0613 }
                        L_0x0612:
                            throw r0     // Catch:{ Exception -> 0x0613 }
                        L_0x0613:
                            r2 = 0
                            return r2
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.Error.AnonymousClass3.valueOf():com.geocomply.internal.GeoComplyClient$valueOf");
                    }
                }.CancelReason(fileArr);
                StringBuilder sb2 = new StringBuilder("PushPvsLog@");
                sb2.append(toString());
                toString.getCode().CancelReason(CancelReason2.BuildConfig(sb2.toString()).CancelReason(30000));
            }
            int i12 = ClientDeviceConfigListenerNotFoundException + 41;
            values = i12 % 128;
            if (i12 % 2 == 0) {
                z10 = true;
            }
            if (!z10) {
                throw null;
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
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
            char[] r8 = getCode     // Catch:{ all -> 0x008b }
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
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.Error.BuildConfig(java.lang.String, int[], boolean, java.lang.Object[]):void");
    }
}
