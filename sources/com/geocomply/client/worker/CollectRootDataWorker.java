package com.geocomply.client.worker;

import android.content.Context;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.geocomply.client.getCode;
import com.geocomply.workmanager.OneTimeWorkRequest;
import com.geocomply.workmanager.Worker;
import com.geocomply.workmanager.datatypes.WorkerParameters;

public class CollectRootDataWorker extends Worker {
    private static int BuildConfig = 0;
    @VisibleForTesting
    private static Object CancelReason$6b43543f = null;
    @VisibleForTesting
    private static Integer getCode = null;
    private static int getMessage = 1;
    @VisibleForTesting
    private static String valueOf = null;
    private static int values = 172;

    public CollectRootDataWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static OneTimeWorkRequest BuildConfig$7669b8b2(@NonNull Object obj, @NonNull String str, @NonNull int i10) {
        Class<CollectRootDataWorker> cls = CollectRootDataWorker.class;
        CancelReason$6b43543f = obj;
        valueOf = str;
        getCode = Integer.valueOf(i10);
        OneTimeWorkRequest oneTimeWorkRequest = (OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(cls).addTag(cls.getSimpleName())).build();
        int i11 = BuildConfig + 55;
        getMessage = i11 % 128;
        int i12 = i11 % 2;
        return oneTimeWorkRequest;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0097, code lost:
        if (((java.lang.Boolean) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(android.graphics.Color.argb(0, 0, 0, 0) + 42, android.view.Gravity.getAbsoluteGravity(0, 0) + 684, (char) android.graphics.drawable.Drawable.resolveOpacity(0, 0))).getMethod("onReceive", (java.lang.Class[]) null).invoke(r1, (java.lang.Object[]) null)).booleanValue() == false) goto L_0x0099;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.geocomply.workmanager.datatypes.Data CancelReason$33c5477d(java.lang.Object r28, int r29, java.lang.String r30, java.lang.Object r31) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            r27 = this;
            r0 = r28
            r1 = r31
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.lang.String r3 = "values"
            java.lang.String r4 = "CancelReason"
            java.lang.String r5 = ""
            com.geocomply.workmanager.datatypes.Data$Builder r6 = new com.geocomply.workmanager.datatypes.Data$Builder
            r6.<init>()
            int r7 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0a51 }
            int r7 = r7 >> 16
            int r7 = 30 - r7
            int r8 = android.text.TextUtils.getTrimmedLength(r5)     // Catch:{ all -> 0x0a51 }
            int r8 = r8 + 726
            r9 = 48
            int r10 = android.text.TextUtils.lastIndexOf(r5, r9)     // Catch:{ all -> 0x0a51 }
            r11 = 1
            int r10 = r10 + r11
            char r10 = (char) r10     // Catch:{ all -> 0x0a51 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r10)     // Catch:{ all -> 0x0a51 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0a51 }
            java.lang.String r8 = "keySet"
            r10 = 0
            java.lang.reflect.Method r7 = r7.getMethod(r8, r10)     // Catch:{ all -> 0x0a51 }
            java.lang.Object r7 = r7.invoke(r0, r10)     // Catch:{ all -> 0x0a51 }
            java.lang.String r8 = "Collect device data cached started"
            java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0a48 }
            r13 = 0
            r12[r13] = r8     // Catch:{ all -> 0x0a48 }
            int r8 = android.os.Process.myPid()     // Catch:{ all -> 0x0a48 }
            int r8 = r8 >> 22
            int r8 = 41 - r8
            int r14 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0a48 }
            int r14 = r14 >> 16
            int r14 = r14 + 10024
            int r15 = android.graphics.ImageFormat.getBitsPerPixel(r13)     // Catch:{ all -> 0x0a48 }
            int r15 = r15 + 12279
            char r15 = (char) r15     // Catch:{ all -> 0x0a48 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r14, r15)     // Catch:{ all -> 0x0a48 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0a48 }
            java.lang.Class[] r14 = new java.lang.Class[r11]     // Catch:{ all -> 0x0a48 }
            r14[r13] = r2     // Catch:{ all -> 0x0a48 }
            java.lang.reflect.Method r8 = r8.getMethod(r3, r14)     // Catch:{ all -> 0x0a48 }
            r8.invoke(r10, r12)     // Catch:{ all -> 0x0a48 }
            if (r29 == 0) goto L_0x006c
            r8 = 1
            goto L_0x006d
        L_0x006c:
            r8 = 0
        L_0x006d:
            if (r8 == r11) goto L_0x0070
            goto L_0x0099
        L_0x0070:
            int r8 = android.graphics.Color.argb(r13, r13, r13, r13)     // Catch:{ all -> 0x0a3f }
            int r8 = r8 + 42
            int r12 = android.view.Gravity.getAbsoluteGravity(r13, r13)     // Catch:{ all -> 0x0a3f }
            int r12 = r12 + 684
            int r14 = android.graphics.drawable.Drawable.resolveOpacity(r13, r13)     // Catch:{ all -> 0x0a3f }
            char r14 = (char) r14     // Catch:{ all -> 0x0a3f }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r12, r14)     // Catch:{ all -> 0x0a3f }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0a3f }
            java.lang.String r12 = "onReceive"
            java.lang.reflect.Method r8 = r8.getMethod(r12, r10)     // Catch:{ all -> 0x0a3f }
            java.lang.Object r8 = r8.invoke(r1, r10)     // Catch:{ all -> 0x0a3f }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x0a3f }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x0a3f }
            if (r8 != 0) goto L_0x0a3a
        L_0x0099:
            long r14 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0a31 }
            r16 = 0
            int r8 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            int r8 = r8 + r9
            int r12 = android.graphics.drawable.Drawable.resolveOpacity(r13, r13)     // Catch:{ all -> 0x0a31 }
            int r12 = r12 + 11089
            int r14 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0a31 }
            int r14 = r14 >> 16
            char r14 = (char) r14     // Catch:{ all -> 0x0a31 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r12, r14)     // Catch:{ all -> 0x0a31 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0a31 }
            java.lang.reflect.Method r8 = r8.getMethod(r4, r10)     // Catch:{ all -> 0x0a31 }
            java.lang.Object r8 = r8.invoke(r10, r10)     // Catch:{ all -> 0x0a31 }
            android.content.Context r8 = (android.content.Context) r8     // Catch:{ all -> 0x0a31 }
            java.lang.String r12 = "BuildConfig"
            r15 = 0
            if (r8 == 0) goto L_0x0183
            java.lang.String[] r11 = com.geocomply.internal.getReason.CancelReason((android.content.Context) r8)
            int r18 = android.os.Process.myTid()
            int r18 = r18 >> 22
            int r14 = r18 + 42
            int r18 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r10 = r18 >> 16
            int r10 = 756 - r10
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r13, r13)
            char r9 = (char) r9
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r14, r10, r9)
            java.lang.Class r9 = (java.lang.Class) r9
            java.lang.reflect.Field r9 = r9.getField(r12)
            r9.set(r7, r11)
            int r9 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x017a }
            int r9 = r9 >> 16
            int r9 = r9 + 42
            float r10 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x017a }
            int r10 = (r10 > r15 ? 1 : (r10 == r15 ? 0 : -1))
            int r10 = r10 + 684
            r11 = 48
            int r14 = android.text.TextUtils.indexOf(r5, r11, r13)     // Catch:{ all -> 0x017a }
            int r11 = -1 - r14
            char r11 = (char) r11     // Catch:{ all -> 0x017a }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r10, r11)     // Catch:{ all -> 0x017a }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x017a }
            java.lang.String r10 = "getApplication"
            r11 = 0
            java.lang.reflect.Method r9 = r9.getMethod(r10, r11)     // Catch:{ all -> 0x017a }
            java.lang.Object r9 = r9.invoke(r1, r11)     // Catch:{ all -> 0x017a }
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch:{ all -> 0x017a }
            boolean r9 = r9.booleanValue()     // Catch:{ all -> 0x017a }
            if (r9 == 0) goto L_0x01c0
            java.lang.String r9 = r8.getPackageName()
            java.lang.String[] r9 = com.geocomply.internal.getReason.CancelReason(r8, r9)
            int r10 = android.widget.ExpandableListView.getPackedPositionChild(r16)
            int r10 = 41 - r10
            long r19 = android.os.Process.getElapsedCpuTime()
            java.lang.String r11 = "valueOf"
            java.lang.String r14 = "getCode"
            int r15 = (r19 > r16 ? 1 : (r19 == r16 ? 0 : -1))
            int r15 = r15 + 755
            int r19 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r13 = r19 >> 16
            char r13 = (char) r13
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r10, r15, r13)
            java.lang.Class r10 = (java.lang.Class) r10
            java.lang.reflect.Field r10 = r10.getField(r11)
            r10.set(r7, r9)
            java.lang.String r9 = r8.getPackageName()
            java.lang.String[] r8 = com.geocomply.internal.getReason.getCode(r8, r9)
            r9 = 48
            char r10 = android.text.AndroidCharacter.getMirror(r9)
            int r9 = 90 - r10
            int r10 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r10 = r10 >> 24
            int r10 = r10 + 756
            r11 = 0
            int r13 = android.os.Process.getThreadPriority(r11)
            int r13 = r13 + 20
            int r11 = r13 >> 6
            char r11 = (char) r11
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r10, r11)
            java.lang.Class r9 = (java.lang.Class) r9
            java.lang.reflect.Field r9 = r9.getField(r14)
            r9.set(r7, r8)
            goto L_0x01c0
        L_0x017a:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0182
            throw r1
        L_0x0182:
            throw r0
        L_0x0183:
            java.lang.String r8 = "Error when collect app signatures because context is null"
            r9 = 2
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x0a28 }
            r9 = 1
            r10[r9] = r8     // Catch:{ all -> 0x0a28 }
            java.lang.Boolean r8 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0a28 }
            r9 = 0
            r10[r9] = r8     // Catch:{ all -> 0x0a28 }
            int r8 = android.view.View.resolveSize(r9, r9)     // Catch:{ all -> 0x0a28 }
            int r8 = r8 + 41
            long r13 = android.widget.ExpandableListView.getPackedPositionForGroup(r9)     // Catch:{ all -> 0x0a28 }
            int r9 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            int r9 = r9 + 10024
            int r11 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0a28 }
            int r11 = r11 >> 16
            int r11 = r11 + 12278
            char r11 = (char) r11     // Catch:{ all -> 0x0a28 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r11)     // Catch:{ all -> 0x0a28 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0a28 }
            r9 = 2
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x0a28 }
            java.lang.Class r9 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0a28 }
            r13 = 0
            r11[r13] = r9     // Catch:{ all -> 0x0a28 }
            r9 = 1
            r11[r9] = r2     // Catch:{ all -> 0x0a28 }
            java.lang.reflect.Method r8 = r8.getMethod(r12, r11)     // Catch:{ all -> 0x0a28 }
            r9 = 0
            r8.invoke(r9, r10)     // Catch:{ all -> 0x0a28 }
        L_0x01c0:
            float r8 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0a1f }
            r9 = 0
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            int r8 = 63 - r8
            int r9 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0a1f }
            int r9 = r9 >> 16
            int r9 = 11027 - r9
            int r10 = android.widget.ExpandableListView.getPackedPositionType(r16)     // Catch:{ all -> 0x0a1f }
            int r10 = r10 + 30574
            char r10 = (char) r10     // Catch:{ all -> 0x0a1f }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r10)     // Catch:{ all -> 0x0a1f }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0a1f }
            java.lang.String r9 = "getLogEventListener"
            r10 = 0
            java.lang.reflect.Method r8 = r8.getMethod(r9, r10)     // Catch:{ all -> 0x0a1f }
            java.lang.Object r8 = r8.invoke(r10, r10)     // Catch:{ all -> 0x0a1f }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x0a1f }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x0a1f }
            if (r8 == 0) goto L_0x0220
            int r8 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r8 = r8 >> 16
            r9 = 1
            int r21 = r8 + 1
            float r8 = android.view.ViewConfiguration.getScrollFriction()
            java.lang.String r24 = "\u0000"
            r10 = 0
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            int r8 = r8 + 220
            r23 = 1
            r10 = 0
            int r11 = android.text.TextUtils.indexOf(r5, r5, r10)
            int r25 = r11 + 1
            java.lang.Object[] r11 = new java.lang.Object[r9]
            r22 = r8
            r26 = r11
            values(r21, r22, r23, r24, r25, r26)
            r8 = r11[r10]
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r8 = r8.intern()
            goto L_0x0222
        L_0x0220:
            java.lang.String r8 = "0"
        L_0x0222:
            int r9 = android.text.TextUtils.indexOf(r5, r5)
            int r9 = 42 - r9
            float r10 = android.view.ViewConfiguration.getScrollFriction()
            r11 = 0
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            int r10 = 757 - r10
            int r11 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r11 = (byte) r11
            r13 = 1
            int r11 = r11 + r13
            char r11 = (char) r11
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r10, r11)
            java.lang.Class r9 = (java.lang.Class) r9
            java.lang.reflect.Field r9 = r9.getField(r3)
            r9.set(r7, r8)
            r8 = 0
            long r9 = android.widget.ExpandableListView.getPackedPositionForGroup(r8)     // Catch:{ all -> 0x0a16 }
            int r8 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            int r8 = r8 + 30
            int r9 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0a16 }
            int r9 = r9 >> 16
            int r9 = r9 + 726
            int r10 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0a16 }
            int r10 = r10 >> 24
            char r10 = (char) r10     // Catch:{ all -> 0x0a16 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r10)     // Catch:{ all -> 0x0a16 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0a16 }
            java.lang.String r9 = "DependenciesNotFoundException"
            r10 = 0
            java.lang.reflect.Method r8 = r8.getMethod(r9, r10)     // Catch:{ all -> 0x0a16 }
            java.lang.Object r8 = r8.invoke(r0, r10)     // Catch:{ all -> 0x0a16 }
            int r9 = android.os.Process.myPid()
            int r9 = r9 >> 22
            int r9 = r9 + 42
            r10 = 0
            int r11 = android.graphics.drawable.Drawable.resolveOpacity(r10, r10)
            int r11 = r11 + 756
            int r13 = android.text.TextUtils.indexOf(r5, r5, r10, r10)
            char r13 = (char) r13
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r11, r13)
            java.lang.Class r9 = (java.lang.Class) r9
            java.lang.reflect.Field r9 = r9.getField(r4)
            r9.set(r7, r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            int r9 = android.view.View.combineMeasuredStates(r10, r10)     // Catch:{ all -> 0x0a0d }
            int r9 = 62 - r9
            int r11 = android.text.TextUtils.indexOf(r5, r5, r10)     // Catch:{ all -> 0x0a0d }
            int r10 = 11027 - r11
            int r11 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0a0d }
            int r11 = r11 >> 16
            int r11 = r11 + 30574
            char r11 = (char) r11     // Catch:{ all -> 0x0a0d }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r10, r11)     // Catch:{ all -> 0x0a0d }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x0a0d }
            r10 = 0
            java.lang.reflect.Method r9 = r9.getMethod(r12, r10)     // Catch:{ all -> 0x0a0d }
            java.lang.Object r9 = r9.invoke(r10, r10)     // Catch:{ all -> 0x0a0d }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0a0d }
            r8.append(r9)
            java.lang.String r9 = " - "
            r8.append(r9)
            r9 = 0
            int r10 = android.view.View.getDefaultSize(r9, r9)     // Catch:{ all -> 0x0a04 }
            int r10 = r10 + 62
            int r11 = android.graphics.drawable.Drawable.resolveOpacity(r9, r9)     // Catch:{ all -> 0x0a04 }
            int r11 = 11027 - r11
            int r13 = android.view.View.MeasureSpec.getSize(r9)     // Catch:{ all -> 0x0a04 }
            int r13 = r13 + 30574
            char r9 = (char) r13     // Catch:{ all -> 0x0a04 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r10, r11, r9)     // Catch:{ all -> 0x0a04 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x0a04 }
            r10 = 0
            java.lang.reflect.Method r9 = r9.getMethod(r3, r10)     // Catch:{ all -> 0x0a04 }
            java.lang.Object r9 = r9.invoke(r10, r10)     // Catch:{ all -> 0x0a04 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0a04 }
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            int r9 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r9 = r9 >> 16
            int r9 = 42 - r9
            r10 = 16777972(0x10002f4, float:2.3512006E-38)
            r11 = 0
            int r13 = android.graphics.Color.rgb(r11, r11, r11)
            int r13 = r13 + r10
            int r10 = android.os.Process.myTid()
            int r10 = r10 >> 22
            char r10 = (char) r10
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r13, r10)
            java.lang.Class r9 = (java.lang.Class) r9
            java.lang.String r10 = "put"
            java.lang.reflect.Field r9 = r9.getField(r10)
            r9.set(r7, r8)
            int r8 = android.view.View.MeasureSpec.getMode(r11)     // Catch:{ all -> 0x09fb }
            int r8 = r8 + 62
            int r9 = android.widget.ExpandableListView.getPackedPositionType(r16)     // Catch:{ all -> 0x09fb }
            int r9 = 11027 - r9
            r10 = 48
            int r13 = android.text.TextUtils.lastIndexOf(r5, r10, r11, r11)     // Catch:{ all -> 0x09fb }
            int r13 = r13 + 30575
            char r10 = (char) r13     // Catch:{ all -> 0x09fb }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r10)     // Catch:{ all -> 0x09fb }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x09fb }
            java.lang.String r9 = "getMessage"
            r10 = 0
            java.lang.reflect.Method r8 = r8.getMethod(r9, r10)     // Catch:{ all -> 0x09fb }
            java.lang.Object r8 = r8.invoke(r10, r10)     // Catch:{ all -> 0x09fb }
            android.graphics.Point r8 = (android.graphics.Point) r8     // Catch:{ all -> 0x09fb }
            if (r8 == 0) goto L_0x037c
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            int r10 = r8.x
            r9.append(r10)
            java.lang.String r10 = "x"
            r9.append(r10)
            int r8 = r8.y
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            int r9 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r9 = r9 >> 16
            int r9 = 42 - r9
            r10 = 0
            int r11 = android.graphics.Color.green(r10)
            int r11 = 756 - r11
            int r13 = android.text.TextUtils.getOffsetAfter(r5, r10)
            char r13 = (char) r13
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r11, r13)
            java.lang.Class r9 = (java.lang.Class) r9
            java.lang.String r11 = "ClientDeviceConfigListenerNotFoundException"
            java.lang.reflect.Field r9 = r9.getField(r11)
            r9.set(r7, r8)
            goto L_0x037d
        L_0x037c:
            r10 = 0
        L_0x037d:
            int r8 = android.view.KeyEvent.normalizeMetaState(r10)     // Catch:{ all -> 0x09f2 }
            int r8 = 42 - r8
            int r9 = android.graphics.Color.blue(r10)     // Catch:{ all -> 0x09f2 }
            int r9 = 684 - r9
            int r11 = android.view.View.getDefaultSize(r10, r10)     // Catch:{ all -> 0x09f2 }
            char r10 = (char) r11     // Catch:{ all -> 0x09f2 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r10)     // Catch:{ all -> 0x09f2 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x09f2 }
            java.lang.String r9 = "stopUpdating"
            r10 = 0
            java.lang.reflect.Method r8 = r8.getMethod(r9, r10)     // Catch:{ all -> 0x09f2 }
            java.lang.Object r8 = r8.invoke(r1, r10)     // Catch:{ all -> 0x09f2 }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x09f2 }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x09f2 }
            if (r8 == 0) goto L_0x046b
            int r8 = BuildConfig
            int r8 = r8 + 63
            int r9 = r8 % 128
            getMessage = r9
            r9 = 2
            int r8 = r8 % r9
            if (r8 == 0) goto L_0x040d
            r8 = 0
            int r9 = android.graphics.Color.alpha(r8)     // Catch:{ all -> 0x0404 }
            int r9 = 62 - r9
            int r10 = android.view.View.resolveSize(r8, r8)     // Catch:{ all -> 0x0404 }
            int r10 = r10 + 11027
            long r13 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0404 }
            int r8 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            int r8 = 30575 - r8
            char r8 = (char) r8     // Catch:{ all -> 0x0404 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r9, r10, r8)     // Catch:{ all -> 0x0404 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0404 }
            java.lang.String r9 = "getUserPhoneNumber"
            r10 = 0
            java.lang.reflect.Method r8 = r8.getMethod(r9, r10)     // Catch:{ all -> 0x0404 }
            java.lang.Object r8 = r8.invoke(r10, r10)     // Catch:{ all -> 0x0404 }
            r9 = 0
            long r10 = android.widget.ExpandableListView.getPackedPositionForChild(r9, r9)
            java.lang.String r13 = "getMessage"
            int r14 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            int r14 = r14 + 43
            int r10 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r10 = r10 >> 16
            int r10 = r10 + 756
            int r11 = android.os.Process.getThreadPriority(r9)
            int r11 = r11 + 20
            int r9 = r11 >> 6
            char r9 = (char) r9
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r14, r10, r9)
            java.lang.Class r9 = (java.lang.Class) r9
            java.lang.reflect.Field r9 = r9.getField(r13)
            r9.set(r7, r8)
            goto L_0x046b
        L_0x0404:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x040c
            throw r1
        L_0x040c:
            throw r0
        L_0x040d:
            long r0 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0462 }
            int r2 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            int r2 = r2 + 61
            r0 = 48
            int r0 = android.text.TextUtils.lastIndexOf(r5, r0)     // Catch:{ all -> 0x0462 }
            int r0 = 11026 - r0
            r1 = 0
            int r3 = android.os.Process.getThreadPriority(r1)     // Catch:{ all -> 0x0462 }
            int r3 = r3 + 20
            int r1 = r3 >> 6
            int r1 = 30574 - r1
            char r1 = (char) r1     // Catch:{ all -> 0x0462 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r2, r0, r1)     // Catch:{ all -> 0x0462 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0462 }
            java.lang.String r1 = "getUserPhoneNumber"
            r2 = 0
            java.lang.reflect.Method r0 = r0.getMethod(r1, r2)     // Catch:{ all -> 0x0462 }
            java.lang.Object r0 = r0.invoke(r2, r2)     // Catch:{ all -> 0x0462 }
            r1 = 0
            int r1 = android.view.View.combineMeasuredStates(r1, r1)
            int r1 = r1 + 42
            int r2 = android.view.MotionEvent.axisFromString(r5)
            int r2 = r2 + 757
            int r3 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r3 = r3 >> 16
            char r3 = (char) r3
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r2, r3)
            java.lang.Class r1 = (java.lang.Class) r1
            java.lang.String r2 = "getMessage"
            java.lang.reflect.Field r1 = r1.getField(r2)
            r1.set(r7, r0)
            r0 = 0
            throw r0     // Catch:{ all -> 0x045f }
        L_0x045f:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x0462:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x046a
            throw r1
        L_0x046a:
            throw r0
        L_0x046b:
            r8 = 0
            int r9 = android.view.View.MeasureSpec.getMode(r8)     // Catch:{ all -> 0x09e9 }
            int r9 = r9 + 42
            r8 = 0
            float r10 = android.graphics.PointF.length(r8, r8)     // Catch:{ all -> 0x09e9 }
            int r10 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            int r8 = 684 - r10
            int r10 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x09e9 }
            int r10 = r10 >> 8
            char r10 = (char) r10     // Catch:{ all -> 0x09e9 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r9, r8, r10)     // Catch:{ all -> 0x09e9 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x09e9 }
            java.lang.String r9 = "GeoComplyClientListener"
            r10 = 0
            java.lang.reflect.Method r8 = r8.getMethod(r9, r10)     // Catch:{ all -> 0x09e9 }
            java.lang.Object r8 = r8.invoke(r1, r10)     // Catch:{ all -> 0x09e9 }
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8     // Catch:{ all -> 0x09e9 }
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 != 0) goto L_0x0577
            int r8 = getMessage
            int r8 = r8 + 13
            int r9 = r8 % 128
            BuildConfig = r9
            r9 = 2
            int r8 = r8 % r9
            long r8 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x056e }
            int r10 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            r8 = 48
            int r10 = r10 + r8
            int r8 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x056e }
            int r8 = r8 >> 8
            int r8 = 11089 - r8
            int r9 = android.os.Process.getGidForName(r5)     // Catch:{ all -> 0x056e }
            int r9 = -1 - r9
            char r9 = (char) r9     // Catch:{ all -> 0x056e }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r10, r8, r9)     // Catch:{ all -> 0x056e }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x056e }
            r9 = 0
            java.lang.reflect.Method r8 = r8.getMethod(r4, r9)     // Catch:{ all -> 0x056e }
            java.lang.Object r8 = r8.invoke(r9, r9)     // Catch:{ all -> 0x056e }
            r9 = 0
            int r10 = android.text.TextUtils.indexOf(r5, r5, r9, r9)     // Catch:{ all -> 0x0565 }
            int r10 = r10 + 42
            int r9 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0565 }
            int r9 = r9 >> 16
            int r9 = 684 - r9
            long r13 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0565 }
            int r11 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            int r11 = r11 + -1
            char r11 = (char) r11     // Catch:{ all -> 0x0565 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r10, r9, r11)     // Catch:{ all -> 0x0565 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x0565 }
            java.lang.String r10 = "GeoComplyClientListener"
            r11 = 0
            java.lang.reflect.Method r9 = r9.getMethod(r10, r11)     // Catch:{ all -> 0x0565 }
            java.lang.Object r9 = r9.invoke(r1, r11)     // Catch:{ all -> 0x0565 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0565 }
            java.lang.String r10 = ","
            java.lang.String[] r9 = r9.split(r10)
            r10 = 2
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x055c }
            r10 = 1
            r11[r10] = r9     // Catch:{ all -> 0x055c }
            r9 = 0
            r11[r9] = r8     // Catch:{ all -> 0x055c }
            int r8 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x055c }
            int r8 = r8 >> 16
            int r8 = 62 - r8
            r9 = 48
            int r10 = android.text.TextUtils.indexOf(r5, r9)     // Catch:{ all -> 0x055c }
            int r9 = 11026 - r10
            int r10 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x055c }
            int r10 = r10 >> 16
            int r10 = r10 + 30574
            char r10 = (char) r10     // Catch:{ all -> 0x055c }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r10)     // Catch:{ all -> 0x055c }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x055c }
            r9 = 2
            java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x055c }
            java.lang.Class<android.content.Context> r9 = android.content.Context.class
            r13 = 0
            r10[r13] = r9     // Catch:{ all -> 0x055c }
            java.lang.Class<java.lang.String[]> r9 = java.lang.String[].class
            r14 = 1
            r10[r14] = r9     // Catch:{ all -> 0x055c }
            java.lang.reflect.Method r8 = r8.getMethod(r3, r10)     // Catch:{ all -> 0x055c }
            r9 = 0
            java.lang.Object r8 = r8.invoke(r9, r11)     // Catch:{ all -> 0x055c }
            int r9 = android.graphics.Color.alpha(r13)
            int r9 = r9 + 42
            int r10 = android.view.View.resolveSizeAndState(r13, r13, r13)
            int r10 = r10 + 756
            int r11 = android.view.View.MeasureSpec.getSize(r13)
            char r11 = (char) r11
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r10, r11)
            java.lang.Class r9 = (java.lang.Class) r9
            java.lang.String r10 = "CustomFields"
            java.lang.reflect.Field r9 = r9.getField(r10)
            r9.set(r7, r8)
            goto L_0x0577
        L_0x055c:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0564
            throw r1
        L_0x0564:
            throw r0
        L_0x0565:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x056d
            throw r1
        L_0x056d:
            throw r0
        L_0x056e:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0576
            throw r1
        L_0x0576:
            throw r0
        L_0x0577:
            int r8 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x09e0 }
            int r8 = r8 >> 16
            int r8 = 42 - r8
            int r9 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x09e0 }
            int r9 = r9 >> 16
            int r9 = 684 - r9
            r10 = 0
            float r11 = android.graphics.PointF.length(r10, r10)     // Catch:{ all -> 0x09e0 }
            int r11 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            char r10 = (char) r11     // Catch:{ all -> 0x09e0 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r10)     // Catch:{ all -> 0x09e0 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x09e0 }
            java.lang.String r9 = "getStringId"
            r10 = 0
            java.lang.reflect.Method r8 = r8.getMethod(r9, r10)     // Catch:{ all -> 0x09e0 }
            java.lang.Object r8 = r8.invoke(r1, r10)     // Catch:{ all -> 0x09e0 }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x09e0 }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x09e0 }
            if (r8 == 0) goto L_0x0628
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x061f }
            r8 = 0
            r9[r8] = r1     // Catch:{ all -> 0x061f }
            r8 = 48
            int r10 = android.text.TextUtils.lastIndexOf(r5, r8)     // Catch:{ all -> 0x061f }
            int r10 = r10 + 38
            int r11 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x061f }
            int r11 = r11 >> 24
            int r11 = r11 + 3478
            r13 = 0
            int r14 = android.text.TextUtils.indexOf(r5, r8, r13, r13)     // Catch:{ all -> 0x061f }
            int r8 = 20242 - r14
            char r8 = (char) r8     // Catch:{ all -> 0x061f }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r10, r11, r8)     // Catch:{ all -> 0x061f }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x061f }
            r10 = 1
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x061f }
            r10 = 0
            float r13 = android.graphics.PointF.length(r10, r10)     // Catch:{ all -> 0x061f }
            int r13 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            int r13 = r13 + 42
            int r10 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x061f }
            int r10 = r10 >> 16
            int r10 = 684 - r10
            int r14 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x061f }
            int r14 = r14 >> 16
            char r14 = (char) r14     // Catch:{ all -> 0x061f }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r13, r10, r14)     // Catch:{ all -> 0x061f }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x061f }
            r13 = 0
            r11[r13] = r10     // Catch:{ all -> 0x061f }
            java.lang.reflect.Method r8 = r8.getMethod(r12, r11)     // Catch:{ all -> 0x061f }
            r10 = 0
            java.lang.Object r8 = r8.invoke(r10, r9)     // Catch:{ all -> 0x061f }
            int r9 = android.view.View.MeasureSpec.getMode(r13)
            int r9 = 42 - r9
            r10 = 0
            float r11 = android.graphics.PointF.length(r10, r10)
            java.lang.String r14 = "get"
            int r11 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            int r11 = 756 - r11
            float r15 = android.util.TypedValue.complexToFraction(r13, r10, r10)
            int r13 = (r15 > r10 ? 1 : (r15 == r10 ? 0 : -1))
            char r10 = (char) r13
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r11, r10)
            java.lang.Class r9 = (java.lang.Class) r9
            java.lang.reflect.Field r9 = r9.getField(r14)
            r9.set(r7, r8)
            goto L_0x0628
        L_0x061f:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0627
            throw r1
        L_0x0627:
            throw r0
        L_0x0628:
            long r8 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x09d7 }
            int r10 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            int r8 = 43 - r10
            int r9 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x09d7 }
            int r9 = r9 >> 16
            int r9 = r9 + 684
            r10 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r11 = 0
            int r13 = android.graphics.Color.rgb(r11, r11, r11)     // Catch:{ all -> 0x09d7 }
            int r10 = r10 - r13
            char r10 = (char) r10     // Catch:{ all -> 0x09d7 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r10)     // Catch:{ all -> 0x09d7 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x09d7 }
            java.lang.String r9 = "isUsed"
            r10 = 0
            java.lang.reflect.Method r8 = r8.getMethod(r9, r10)     // Catch:{ all -> 0x09d7 }
            java.lang.Object r8 = r8.invoke(r1, r10)     // Catch:{ all -> 0x09d7 }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x09d7 }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x09d7 }
            if (r8 == 0) goto L_0x065d
            r8 = 69
            goto L_0x065f
        L_0x065d:
            r8 = 9
        L_0x065f:
            r9 = 69
            if (r8 == r9) goto L_0x0665
            goto L_0x06f0
        L_0x0665:
            int r8 = BuildConfig
            int r8 = r8 + 67
            int r9 = r8 % 128
            getMessage = r9
            r9 = 2
            int r8 = r8 % r9
            int r8 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x09ce }
            byte r8 = (byte) r8     // Catch:{ all -> 0x09ce }
            r9 = 48
            int r8 = 48 - r8
            int r9 = android.os.Process.myTid()     // Catch:{ all -> 0x09ce }
            int r9 = r9 >> 22
            int r9 = r9 + 11089
            int r10 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x09ce }
            int r10 = r10 >> 16
            char r10 = (char) r10     // Catch:{ all -> 0x09ce }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r10)     // Catch:{ all -> 0x09ce }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x09ce }
            r9 = 0
            java.lang.reflect.Method r8 = r8.getMethod(r4, r9)     // Catch:{ all -> 0x09ce }
            java.lang.Object r8 = r8.invoke(r9, r9)     // Catch:{ all -> 0x09ce }
            r9 = 1
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x09c5 }
            r9 = 0
            r10[r9] = r8     // Catch:{ all -> 0x09c5 }
            int r8 = android.graphics.Color.argb(r9, r9, r9, r9)     // Catch:{ all -> 0x09c5 }
            int r8 = r8 + 62
            r11 = 48
            int r13 = android.text.TextUtils.lastIndexOf(r5, r11, r9, r9)     // Catch:{ all -> 0x09c5 }
            int r13 = r13 + 11028
            int r9 = android.os.Process.myTid()     // Catch:{ all -> 0x09c5 }
            int r9 = r9 >> 22
            int r9 = 30574 - r9
            char r9 = (char) r9     // Catch:{ all -> 0x09c5 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r13, r9)     // Catch:{ all -> 0x09c5 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x09c5 }
            r9 = 1
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x09c5 }
            java.lang.Class<android.content.Context> r9 = android.content.Context.class
            r13 = 0
            r11[r13] = r9     // Catch:{ all -> 0x09c5 }
            java.lang.reflect.Method r8 = r8.getMethod(r12, r11)     // Catch:{ all -> 0x09c5 }
            r9 = 0
            java.lang.Object r8 = r8.invoke(r9, r10)     // Catch:{ all -> 0x09c5 }
            int r9 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r9 = (byte) r9
            int r9 = r9 + 43
            int r10 = android.widget.ExpandableListView.getPackedPositionType(r16)
            int r10 = r10 + 756
            r11 = 0
            int r12 = android.os.Process.getThreadPriority(r11)
            int r12 = r12 + 20
            int r11 = r12 >> 6
            char r11 = (char) r11
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r10, r11)
            java.lang.Class r9 = (java.lang.Class) r9
            java.lang.String r10 = "clear"
            java.lang.reflect.Field r9 = r9.getField(r10)
            r9.set(r7, r8)
        L_0x06f0:
            int r8 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x09bc }
            int r8 = r8 >> 8
            int r8 = 42 - r8
            r9 = 0
            int r10 = android.view.View.MeasureSpec.getMode(r9)     // Catch:{ all -> 0x09bc }
            int r9 = 684 - r10
            float r10 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x09bc }
            r11 = 0
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            char r10 = (char) r10     // Catch:{ all -> 0x09bc }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r10)     // Catch:{ all -> 0x09bc }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x09bc }
            java.lang.String r9 = "retry"
            r10 = 0
            java.lang.reflect.Method r8 = r8.getMethod(r9, r10)     // Catch:{ all -> 0x09bc }
            java.lang.Object r8 = r8.invoke(r1, r10)     // Catch:{ all -> 0x09bc }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x09bc }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x09bc }
            if (r8 == 0) goto L_0x07b5
            int r8 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x07ac }
            int r8 = r8 >> 16
            int r8 = 49 - r8
            int r9 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x07ac }
            int r9 = r9 >> 16
            int r9 = r9 + 11089
            int r10 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x07ac }
            int r10 = r10 >> 16
            char r10 = (char) r10     // Catch:{ all -> 0x07ac }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r10)     // Catch:{ all -> 0x07ac }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x07ac }
            r9 = 0
            java.lang.reflect.Method r8 = r8.getMethod(r4, r9)     // Catch:{ all -> 0x07ac }
            java.lang.Object r8 = r8.invoke(r9, r9)     // Catch:{ all -> 0x07ac }
            r9 = 1
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x07a3 }
            r9 = 0
            r10[r9] = r8     // Catch:{ all -> 0x07a3 }
            r8 = 48
            int r11 = android.text.TextUtils.lastIndexOf(r5, r8, r9, r9)     // Catch:{ all -> 0x07a3 }
            int r8 = 37 - r11
            int r11 = android.widget.ExpandableListView.getPackedPositionGroup(r16)     // Catch:{ all -> 0x07a3 }
            int r11 = 3440 - r11
            r12 = 36895(0x901f, float:5.1701E-41)
            int r13 = android.text.TextUtils.getCapsMode(r5, r9, r9)     // Catch:{ all -> 0x07a3 }
            int r13 = r13 + r12
            char r9 = (char) r13     // Catch:{ all -> 0x07a3 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r11, r9)     // Catch:{ all -> 0x07a3 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x07a3 }
            r9 = 1
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x07a3 }
            java.lang.Class<android.content.Context> r9 = android.content.Context.class
            r12 = 0
            r11[r12] = r9     // Catch:{ all -> 0x07a3 }
            java.lang.reflect.Method r8 = r8.getMethod(r4, r11)     // Catch:{ all -> 0x07a3 }
            r9 = 0
            java.lang.Object r8 = r8.invoke(r9, r10)     // Catch:{ all -> 0x07a3 }
            int r9 = android.graphics.Color.alpha(r12)
            int r9 = r9 + 42
            long r10 = android.os.SystemClock.currentThreadTimeMillis()
            r13 = -1
            java.lang.String r15 = "getCustomFields"
            int r0 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            int r0 = r0 + 755
            r10 = 48
            int r11 = android.text.TextUtils.indexOf(r5, r10, r12, r12)
            r10 = 1
            int r11 = r11 + r10
            char r10 = (char) r11
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r9, r0, r10)
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.reflect.Field r0 = r0.getField(r15)
            r0.set(r7, r8)
            goto L_0x07b5
        L_0x07a3:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x07ab
            throw r1
        L_0x07ab:
            throw r0
        L_0x07ac:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x07b4
            throw r1
        L_0x07b4:
            throw r0
        L_0x07b5:
            r0 = 0
            int r8 = android.view.View.MeasureSpec.getSize(r0)     // Catch:{ all -> 0x09b3 }
            int r8 = r8 + 42
            int r9 = android.text.TextUtils.indexOf(r5, r5, r0, r0)     // Catch:{ all -> 0x09b3 }
            int r9 = r9 + 684
            int r0 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x09b3 }
            int r0 = r0 >> 16
            char r0 = (char) r0     // Catch:{ all -> 0x09b3 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r8, r9, r0)     // Catch:{ all -> 0x09b3 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x09b3 }
            java.lang.String r8 = "getApplicationContext"
            r9 = 0
            java.lang.reflect.Method r0 = r0.getMethod(r8, r9)     // Catch:{ all -> 0x09b3 }
            java.lang.Object r0 = r0.invoke(r1, r9)     // Catch:{ all -> 0x09b3 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x09b3 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x09b3 }
            if (r0 == 0) goto L_0x07e4
            r0 = 0
            goto L_0x07e5
        L_0x07e4:
            r0 = 1
        L_0x07e5:
            if (r0 == 0) goto L_0x07e9
            goto L_0x089d
        L_0x07e9:
            r0 = 0
            int r8 = android.os.Process.getThreadPriority(r0)     // Catch:{ all -> 0x09aa }
            int r8 = r8 + 20
            int r0 = r8 >> 6
            int r0 = r0 + 49
            int r8 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x09aa }
            int r8 = r8 >> 16
            int r8 = r8 + 11089
            r9 = 48
            r10 = 0
            int r11 = android.text.TextUtils.lastIndexOf(r5, r9, r10)     // Catch:{ all -> 0x09aa }
            int r9 = -1 - r11
            char r9 = (char) r9     // Catch:{ all -> 0x09aa }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r8, r9)     // Catch:{ all -> 0x09aa }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x09aa }
            r8 = 0
            java.lang.reflect.Method r0 = r0.getMethod(r4, r8)     // Catch:{ all -> 0x09aa }
            java.lang.Object r0 = r0.invoke(r8, r8)     // Catch:{ all -> 0x09aa }
            int r4 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x09a1 }
            int r4 = r4 >> 16
            int r4 = r4 + 42
            r8 = 48
            char r9 = android.text.AndroidCharacter.getMirror(r8)     // Catch:{ all -> 0x09a1 }
            int r9 = r9 + 636
            int r8 = android.view.KeyEvent.keyCodeFromString(r5)     // Catch:{ all -> 0x09a1 }
            char r8 = (char) r8     // Catch:{ all -> 0x09a1 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r9, r8)     // Catch:{ all -> 0x09a1 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x09a1 }
            java.lang.String r8 = "onStopped"
            r9 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r8, r9)     // Catch:{ all -> 0x09a1 }
            java.lang.Object r4 = r4.invoke(r1, r9)     // Catch:{ all -> 0x09a1 }
            r8 = 2
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0998 }
            r8 = 1
            r9[r8] = r4     // Catch:{ all -> 0x0998 }
            r4 = 0
            r9[r4] = r0     // Catch:{ all -> 0x0998 }
            int r0 = android.os.Process.myTid()     // Catch:{ all -> 0x0998 }
            int r0 = r0 >> 22
            int r0 = r0 + 42
            r4 = 48
            char r8 = android.text.AndroidCharacter.getMirror(r4)     // Catch:{ all -> 0x0998 }
            int r8 = r8 + 3350
            r4 = 33171(0x8193, float:4.6482E-41)
            long r10 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0998 }
            int r12 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            int r12 = r12 + r4
            char r4 = (char) r12     // Catch:{ all -> 0x0998 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r8, r4)     // Catch:{ all -> 0x0998 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0998 }
            java.lang.String r4 = "getCode"
            r8 = 2
            java.lang.Class[] r8 = new java.lang.Class[r8]     // Catch:{ all -> 0x0998 }
            java.lang.Class<android.content.Context> r10 = android.content.Context.class
            r11 = 0
            r8[r11] = r10     // Catch:{ all -> 0x0998 }
            r10 = 1
            r8[r10] = r2     // Catch:{ all -> 0x0998 }
            java.lang.reflect.Method r0 = r0.getMethod(r4, r8)     // Catch:{ all -> 0x0998 }
            r4 = 0
            java.lang.Object r0 = r0.invoke(r4, r9)     // Catch:{ all -> 0x0998 }
            int r4 = android.text.TextUtils.getOffsetAfter(r5, r11)
            int r4 = r4 + 42
            int r8 = android.graphics.Color.red(r11)
            int r8 = r8 + 756
            int r9 = android.view.ViewConfiguration.getScrollBarSize()
            int r9 = r9 >> 8
            char r9 = (char) r9
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r8, r9)
            java.lang.Class r4 = (java.lang.Class) r4
            java.lang.String r8 = "keySet"
            java.lang.reflect.Field r4 = r4.getField(r8)
            r4.set(r7, r0)
        L_0x089d:
            java.lang.String r0 = "Collect device data rooted started"
            r4 = 1
            java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch:{ all -> 0x098f }
            r4 = 0
            r7[r4] = r0     // Catch:{ all -> 0x098f }
            int r0 = android.text.TextUtils.indexOf(r5, r5, r4)     // Catch:{ all -> 0x098f }
            int r0 = r0 + 41
            int r8 = android.os.Process.myTid()     // Catch:{ all -> 0x098f }
            int r8 = r8 >> 22
            int r8 = 10024 - r8
            r9 = 48
            int r9 = android.text.TextUtils.indexOf(r5, r9, r4)     // Catch:{ all -> 0x098f }
            int r9 = r9 + 12279
            char r4 = (char) r9     // Catch:{ all -> 0x098f }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r8, r4)     // Catch:{ all -> 0x098f }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x098f }
            r4 = 1
            java.lang.Class[] r8 = new java.lang.Class[r4]     // Catch:{ all -> 0x098f }
            r4 = 0
            r8[r4] = r2     // Catch:{ all -> 0x098f }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r8)     // Catch:{ all -> 0x098f }
            r4 = 0
            r0.invoke(r4, r7)     // Catch:{ all -> 0x098f }
            int r0 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0986 }
            int r0 = r0 >> 16
            int r0 = 62 - r0
            int r4 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0986 }
            int r4 = r4 >> 16
            int r4 = r4 + 11027
            r7 = 0
            long r8 = android.widget.ExpandableListView.getPackedPositionForGroup(r7)     // Catch:{ all -> 0x0986 }
            int r7 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            int r7 = 30574 - r7
            char r7 = (char) r7     // Catch:{ all -> 0x0986 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r7)     // Catch:{ all -> 0x0986 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0986 }
            java.lang.String r4 = "init"
            r7 = 0
            java.lang.reflect.Method r0 = r0.getMethod(r4, r7)     // Catch:{ all -> 0x0986 }
            java.lang.Object r0 = r0.invoke(r7, r7)     // Catch:{ all -> 0x0986 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0986 }
            long r7 = r0.longValue()     // Catch:{ all -> 0x0986 }
            java.lang.String r0 = "devicedata.root"
            r6.putLong(r0, r7)
            r0 = r28
            r4 = r30
            CancelReason$5ed053c0(r0, r4, r1)
            java.lang.String r0 = "Collect device data rooted finished"
            r1 = 1
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch:{ all -> 0x097d }
            r1 = 0
            r4[r1] = r0     // Catch:{ all -> 0x097d }
            int r0 = android.text.TextUtils.getOffsetAfter(r5, r1)     // Catch:{ all -> 0x097d }
            int r0 = r0 + 41
            int r7 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x097d }
            int r7 = r7 >> 16
            int r7 = r7 + 10024
            int r8 = android.view.Gravity.getAbsoluteGravity(r1, r1)     // Catch:{ all -> 0x097d }
            int r1 = 12278 - r8
            char r1 = (char) r1     // Catch:{ all -> 0x097d }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r7, r1)     // Catch:{ all -> 0x097d }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x097d }
            r1 = 1
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch:{ all -> 0x097d }
            r7 = 0
            r1[r7] = r2     // Catch:{ all -> 0x097d }
            java.lang.reflect.Method r0 = r0.getMethod(r3, r1)     // Catch:{ all -> 0x097d }
            r1 = 0
            r0.invoke(r1, r4)     // Catch:{ all -> 0x097d }
            int r0 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0974 }
            int r0 = r0 >> 16
            int r0 = 62 - r0
            r1 = 16788243(0x1002b13, float:2.354079E-38)
            r2 = 0
            int r3 = android.graphics.Color.rgb(r2, r2, r2)     // Catch:{ all -> 0x0974 }
            int r3 = r3 + r1
            int r1 = android.text.TextUtils.getCapsMode(r5, r2, r2)     // Catch:{ all -> 0x0974 }
            int r1 = r1 + 30574
            char r1 = (char) r1     // Catch:{ all -> 0x0974 }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r3, r1)     // Catch:{ all -> 0x0974 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0974 }
            java.lang.String r1 = "init"
            r2 = 0
            java.lang.reflect.Method r0 = r0.getMethod(r1, r2)     // Catch:{ all -> 0x0974 }
            java.lang.Object r0 = r0.invoke(r2, r2)     // Catch:{ all -> 0x0974 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0974 }
            long r0 = r0.longValue()     // Catch:{ all -> 0x0974 }
            java.lang.String r2 = "devicedata.root.end"
            r6.putLong(r2, r0)
            goto L_0x0a3a
        L_0x0974:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x097c
            throw r1
        L_0x097c:
            throw r0
        L_0x097d:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0985
            throw r1
        L_0x0985:
            throw r0
        L_0x0986:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x098e
            throw r1
        L_0x098e:
            throw r0
        L_0x098f:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0997
            throw r1
        L_0x0997:
            throw r0
        L_0x0998:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x09a0
            throw r1
        L_0x09a0:
            throw r0
        L_0x09a1:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x09a9
            throw r1
        L_0x09a9:
            throw r0
        L_0x09aa:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x09b2
            throw r1
        L_0x09b2:
            throw r0
        L_0x09b3:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x09bb
            throw r1
        L_0x09bb:
            throw r0
        L_0x09bc:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x09c4
            throw r1
        L_0x09c4:
            throw r0
        L_0x09c5:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x09cd
            throw r1
        L_0x09cd:
            throw r0
        L_0x09ce:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x09d6
            throw r1
        L_0x09d6:
            throw r0
        L_0x09d7:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x09df
            throw r1
        L_0x09df:
            throw r0
        L_0x09e0:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x09e8
            throw r1
        L_0x09e8:
            throw r0
        L_0x09e9:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x09f1
            throw r1
        L_0x09f1:
            throw r0
        L_0x09f2:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x09fa
            throw r1
        L_0x09fa:
            throw r0
        L_0x09fb:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0a03
            throw r1
        L_0x0a03:
            throw r0
        L_0x0a04:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0a0c
            throw r1
        L_0x0a0c:
            throw r0
        L_0x0a0d:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0a15
            throw r1
        L_0x0a15:
            throw r0
        L_0x0a16:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0a1e
            throw r1
        L_0x0a1e:
            throw r0
        L_0x0a1f:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0a27
            throw r1
        L_0x0a27:
            throw r0
        L_0x0a28:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0a30
            throw r1
        L_0x0a30:
            throw r0
        L_0x0a31:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0a39
            throw r1
        L_0x0a39:
            throw r0
        L_0x0a3a:
            com.geocomply.workmanager.datatypes.Data r0 = r6.build()
            return r0
        L_0x0a3f:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0a47
            throw r1
        L_0x0a47:
            throw r0
        L_0x0a48:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0a50
            throw r1
        L_0x0a50:
            throw r0
        L_0x0a51:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0a59
            throw r1
        L_0x0a59:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.worker.CollectRootDataWorker.CancelReason$33c5477d(java.lang.Object, int, java.lang.String, java.lang.Object):com.geocomply.workmanager.datatypes.Data");
    }

    private static void CancelReason$5ed053c0(Object obj, String str, Object obj2) {
        synchronized (((Class) getCode.CancelReason(33 - (ViewConfiguration.getPressedStateDuration() >> 16), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (29439 - ExpandableListView.getPackedPositionChild(0)))).getField("valueOf").get((Object) null)) {
            getCode$5ed053c0(obj, str, obj2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:170:0x05af, code lost:
        if (r5.isEmpty() == false) goto L_0x05bb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x05b9, code lost:
        if (r5.isEmpty() == false) goto L_0x05bb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0113, code lost:
        if (r8 > ((java.lang.Integer) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(41 - android.text.TextUtils.indexOf("", '0', 0, 0), android.graphics.ImageFormat.getBitsPerPixel(0) + 685, (char) (android.view.ViewConfiguration.getScrollBarSize() >> 8))).getMethod("NetworkConnectionException", (java.lang.Class[]) null).invoke(r0, (java.lang.Object[]) null)).intValue()) goto L_0x0115;
     */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0171  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x01c1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void getCode$5ed053c0(java.lang.Object r32, java.lang.String r33, java.lang.Object r34) {
        /*
            r0 = r34
            java.lang.String r1 = "NetworkConnectionException"
            java.lang.String r2 = "CancelReason"
            java.lang.String r3 = ""
            int r4 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0819 }
            int r4 = r4 >> 16
            int r4 = 30 - r4
            int r5 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0819 }
            int r5 = r5 >> 16
            int r5 = r5 + 726
            r6 = 0
            int r7 = android.text.TextUtils.indexOf(r3, r3, r6, r6)     // Catch:{ all -> 0x0819 }
            char r7 = (char) r7     // Catch:{ all -> 0x0819 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x0819 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0819 }
            java.lang.String r5 = "keySet"
            r7 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x0819 }
            r5 = r32
            java.lang.Object r4 = r4.invoke(r5, r7)     // Catch:{ all -> 0x0819 }
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r6)     // Catch:{ all -> 0x0810 }
            int r5 = r5 + 42
            int r8 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0810 }
            int r8 = r8 >> 16
            int r8 = 684 - r8
            r9 = 48
            int r10 = android.text.TextUtils.lastIndexOf(r3, r9, r6, r6)     // Catch:{ all -> 0x0810 }
            int r10 = -1 - r10
            char r10 = (char) r10     // Catch:{ all -> 0x0810 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r8, r10)     // Catch:{ all -> 0x0810 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0810 }
            java.lang.reflect.Method r5 = r5.getMethod(r1, r7)     // Catch:{ all -> 0x0810 }
            java.lang.Object r5 = r5.invoke(r0, r7)     // Catch:{ all -> 0x0810 }
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch:{ all -> 0x0810 }
            int r5 = r5.intValue()     // Catch:{ all -> 0x0810 }
            r10 = 0
            if (r5 <= 0) goto L_0x016b
            int r5 = android.graphics.ImageFormat.getBitsPerPixel(r6)     // Catch:{ all -> 0x0162 }
            int r5 = 41 - r5
            int r12 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r6)     // Catch:{ all -> 0x0162 }
            int r12 = 9598 - r12
            r13 = 44260(0xace4, float:6.2021E-41)
            int r14 = android.view.View.getDefaultSize(r6, r6)     // Catch:{ all -> 0x0162 }
            int r14 = r14 + r13
            char r13 = (char) r14     // Catch:{ all -> 0x0162 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r12, r13)     // Catch:{ all -> 0x0162 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0162 }
            java.lang.String r12 = "get"
            java.lang.reflect.Method r5 = r5.getMethod(r12, r7)     // Catch:{ all -> 0x0162 }
            java.lang.Object r5 = r5.invoke(r7, r7)     // Catch:{ all -> 0x0162 }
            if (r5 == 0) goto L_0x016c
            int r12 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0159 }
            int r12 = r12 >> 16
            int r12 = 62 - r12
            int r13 = android.graphics.Color.red(r6)     // Catch:{ all -> 0x0159 }
            int r13 = 11027 - r13
            int r14 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0159 }
            int r14 = r14 >> 16
            int r14 = r14 + 30574
            char r14 = (char) r14     // Catch:{ all -> 0x0159 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r13, r14)     // Catch:{ all -> 0x0159 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x0159 }
            java.lang.String r13 = "init"
            java.lang.reflect.Method r12 = r12.getMethod(r13, r7)     // Catch:{ all -> 0x0159 }
            java.lang.Object r12 = r12.invoke(r7, r7)     // Catch:{ all -> 0x0159 }
            java.lang.Long r12 = (java.lang.Long) r12     // Catch:{ all -> 0x0159 }
            long r12 = r12.longValue()     // Catch:{ all -> 0x0159 }
            long r14 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0150 }
            int r16 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            int r14 = 69 - r16
            int r15 = android.text.TextUtils.indexOf(r3, r9)     // Catch:{ all -> 0x0150 }
            int r15 = r15 + 2235
            int r16 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0150 }
            int r8 = r16 >> 16
            char r8 = (char) r8     // Catch:{ all -> 0x0150 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r14, r15, r8)     // Catch:{ all -> 0x0150 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0150 }
            java.lang.String r14 = "BuildConfig"
            java.lang.reflect.Method r8 = r8.getMethod(r14, r7)     // Catch:{ all -> 0x0150 }
            java.lang.Object r8 = r8.invoke(r5, r7)     // Catch:{ all -> 0x0150 }
            java.lang.Long r8 = (java.lang.Long) r8     // Catch:{ all -> 0x0150 }
            long r14 = r8.longValue()     // Catch:{ all -> 0x0150 }
            long r12 = r12 - r14
            r14 = 1000(0x3e8, double:4.94E-321)
            long r12 = r12 / r14
            int r8 = (int) r12
            if (r8 < 0) goto L_0x00e8
            r12 = 0
            goto L_0x00e9
        L_0x00e8:
            r12 = 1
        L_0x00e9:
            if (r12 == 0) goto L_0x00ec
            goto L_0x0115
        L_0x00ec:
            int r12 = android.text.TextUtils.indexOf(r3, r9, r6, r6)     // Catch:{ all -> 0x0147 }
            int r12 = 41 - r12
            int r13 = android.graphics.ImageFormat.getBitsPerPixel(r6)     // Catch:{ all -> 0x0147 }
            int r13 = r13 + 685
            int r14 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0147 }
            int r14 = r14 >> 8
            char r14 = (char) r14     // Catch:{ all -> 0x0147 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r13, r14)     // Catch:{ all -> 0x0147 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x0147 }
            java.lang.reflect.Method r12 = r12.getMethod(r1, r7)     // Catch:{ all -> 0x0147 }
            java.lang.Object r12 = r12.invoke(r0, r7)     // Catch:{ all -> 0x0147 }
            java.lang.Integer r12 = (java.lang.Integer) r12     // Catch:{ all -> 0x0147 }
            int r12 = r12.intValue()     // Catch:{ all -> 0x0147 }
            if (r8 <= r12) goto L_0x016c
        L_0x0115:
            long r12 = android.widget.ExpandableListView.getPackedPositionForGroup(r6)     // Catch:{ all -> 0x013e }
            int r5 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            int r5 = r5 + 42
            int r8 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x013e }
            int r8 = r8 >> 16
            int r8 = 9598 - r8
            r12 = 44260(0xace4, float:6.2021E-41)
            int r13 = android.view.KeyEvent.getDeadChar(r6, r6)     // Catch:{ all -> 0x013e }
            int r13 = r13 + r12
            char r12 = (char) r13     // Catch:{ all -> 0x013e }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r8, r12)     // Catch:{ all -> 0x013e }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x013e }
            java.lang.String r8 = "DisabledIndoorGeolocationException"
            java.lang.reflect.Method r5 = r5.getMethod(r8, r7)     // Catch:{ all -> 0x013e }
            r5.invoke(r7, r7)     // Catch:{ all -> 0x013e }
            goto L_0x016b
        L_0x013e:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0146
            throw r1
        L_0x0146:
            throw r0
        L_0x0147:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x014f
            throw r1
        L_0x014f:
            throw r0
        L_0x0150:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0158
            throw r1
        L_0x0158:
            throw r0
        L_0x0159:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0161
            throw r1
        L_0x0161:
            throw r0
        L_0x0162:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x016a
            throw r1
        L_0x016a:
            throw r0
        L_0x016b:
            r5 = r7
        L_0x016c:
            r8 = 2
            java.lang.String r12 = "fromCode"
            if (r5 == 0) goto L_0x01c1
            int r0 = getMessage
            int r0 = r0 + 69
            int r1 = r0 % 128
            BuildConfig = r1
            int r0 = r0 % r8
            if (r0 != 0) goto L_0x019d
            int r0 = android.graphics.Color.green(r6)
            int r0 = r0 + 42
            int r1 = android.view.KeyEvent.normalizeMetaState(r6)
            int r1 = 756 - r1
            int r2 = android.text.TextUtils.lastIndexOf(r3, r9)
            int r2 = -1 - r2
            char r2 = (char) r2
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r1, r2)
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.reflect.Field r0 = r0.getField(r12)
            r0.set(r4, r5)
            return
        L_0x019d:
            int r0 = android.text.TextUtils.indexOf(r3, r3)
            int r0 = r0 + 42
            int r1 = android.view.ViewConfiguration.getLongPressTimeout()
            int r1 = r1 >> 16
            int r1 = 756 - r1
            int r2 = android.text.TextUtils.indexOf(r3, r3, r6)
            char r2 = (char) r2
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r1, r2)
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.reflect.Field r0 = r0.getField(r12)
            r0.set(r4, r5)
            throw r7     // Catch:{ all -> 0x01be }
        L_0x01be:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x01c1:
            r5 = -16777174(0xffffffffff00002a, float:-1.7014204E38)
            int r13 = android.graphics.Color.rgb(r6, r6, r6)
            int r5 = r5 - r13
            int r13 = android.text.TextUtils.indexOf(r3, r3)
            int r13 = r13 + 756
            int r14 = android.view.KeyEvent.getDeadChar(r6, r6)
            char r14 = (char) r14
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r13, r14)
            java.lang.Class r5 = (java.lang.Class) r5
            java.lang.reflect.Field r5 = r5.getField(r12)
            java.lang.Object r5 = r5.get(r4)
            r13 = 1
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0807 }
            r14[r6] = r0     // Catch:{ all -> 0x0807 }
            int r13 = android.text.TextUtils.getTrimmedLength(r3)     // Catch:{ all -> 0x0807 }
            int r13 = r13 + 58
            int r15 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0807 }
            int r15 = r15 >> 16
            int r15 = 10682 - r15
            int r16 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0807 }
            int r8 = r16 >> 16
            char r8 = (char) r8     // Catch:{ all -> 0x0807 }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r13, r15, r8)     // Catch:{ all -> 0x0807 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0807 }
            java.lang.String r13 = "values"
            r15 = 1
            java.lang.Class[] r9 = new java.lang.Class[r15]     // Catch:{ all -> 0x0807 }
            int r15 = android.text.TextUtils.getCapsMode(r3, r6, r6)     // Catch:{ all -> 0x0807 }
            int r15 = 42 - r15
            int r17 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0807 }
            int r10 = r17 >> 16
            int r10 = 684 - r10
            int r11 = android.graphics.drawable.Drawable.resolveOpacity(r6, r6)     // Catch:{ all -> 0x0807 }
            char r11 = (char) r11     // Catch:{ all -> 0x0807 }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r15, r10, r11)     // Catch:{ all -> 0x0807 }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x0807 }
            r9[r6] = r10     // Catch:{ all -> 0x0807 }
            java.lang.reflect.Method r8 = r8.getMethod(r13, r9)     // Catch:{ all -> 0x0807 }
            java.lang.Object r8 = r8.invoke(r7, r14)     // Catch:{ all -> 0x0807 }
            r9 = 1
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x07fe }
            r10[r6] = r8     // Catch:{ all -> 0x07fe }
            int r8 = android.graphics.Color.alpha(r6)     // Catch:{ all -> 0x07fe }
            int r8 = r8 + 68
            long r13 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x07fe }
            r17 = 0
            int r9 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            int r9 = 2235 - r9
            int r11 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x07fe }
            int r11 = r11 >> 16
            char r11 = (char) r11     // Catch:{ all -> 0x07fe }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r8, r9, r11)     // Catch:{ all -> 0x07fe }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x07fe }
            java.lang.String r9 = "getCode"
            r11 = 1
            java.lang.Class[] r13 = new java.lang.Class[r11]     // Catch:{ all -> 0x07fe }
            java.lang.Class<java.util.Map> r11 = java.util.Map.class
            r13[r6] = r11     // Catch:{ all -> 0x07fe }
            java.lang.reflect.Method r8 = r8.getMethod(r9, r13)     // Catch:{ all -> 0x07fe }
            r8.invoke(r5, r10)     // Catch:{ all -> 0x07fe }
            int r5 = android.os.Process.getThreadPriority(r6)
            int r5 = r5 + 20
            int r5 = r5 >> 6
            int r5 = 42 - r5
            r8 = 0
            float r9 = android.util.TypedValue.complexToFraction(r6, r8, r8)
            int r9 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            int r9 = r9 + 756
            r10 = 48
            int r11 = android.text.TextUtils.indexOf(r3, r10)
            r10 = 1
            int r11 = r11 + r10
            char r11 = (char) r11
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r9, r11)
            java.lang.Class r5 = (java.lang.Class) r5
            java.lang.reflect.Field r5 = r5.getField(r12)
            java.lang.Object r5 = r5.get(r4)
            java.lang.Object[] r9 = new java.lang.Object[r10]     // Catch:{ all -> 0x07f5 }
            r9[r6] = r33     // Catch:{ all -> 0x07f5 }
            float r10 = android.util.TypedValue.complexToFloat(r6)     // Catch:{ all -> 0x07f5 }
            int r10 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            int r10 = 68 - r10
            r13 = 0
            int r11 = android.widget.ExpandableListView.getPackedPositionGroup(r13)     // Catch:{ all -> 0x07f5 }
            int r11 = r11 + 2234
            int r13 = android.view.View.resolveSize(r6, r6)     // Catch:{ all -> 0x07f5 }
            char r13 = (char) r13     // Catch:{ all -> 0x07f5 }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r10, r11, r13)     // Catch:{ all -> 0x07f5 }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x07f5 }
            r11 = 1
            java.lang.Class[] r13 = new java.lang.Class[r11]     // Catch:{ all -> 0x07f5 }
            java.lang.Class<java.lang.String> r11 = java.lang.String.class
            r13[r6] = r11     // Catch:{ all -> 0x07f5 }
            java.lang.reflect.Method r10 = r10.getMethod(r2, r13)     // Catch:{ all -> 0x07f5 }
            r10.invoke(r5, r9)     // Catch:{ all -> 0x07f5 }
            int r5 = android.text.TextUtils.indexOf(r3, r3, r6)
            int r5 = 42 - r5
            int r9 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r9 = (byte) r9
            int r9 = 755 - r9
            r10 = 0
            int r13 = android.widget.ExpandableListView.getPackedPositionType(r10)
            char r10 = (char) r13
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r9, r10)
            java.lang.Class r5 = (java.lang.Class) r5
            java.lang.reflect.Field r5 = r5.getField(r12)
            java.lang.Object r5 = r5.get(r4)
            int r9 = android.graphics.Color.green(r6)     // Catch:{ all -> 0x07ec }
            int r9 = r9 + 62
            long r10 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x07ec }
            r13 = 0
            int r15 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            int r15 = r15 + 11026
            int r10 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x07ec }
            int r10 = r10 >> 16
            int r10 = r10 + 30574
            char r10 = (char) r10     // Catch:{ all -> 0x07ec }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r15, r10)     // Catch:{ all -> 0x07ec }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x07ec }
            java.lang.String r10 = "init"
            java.lang.reflect.Method r9 = r9.getMethod(r10, r7)     // Catch:{ all -> 0x07ec }
            java.lang.Object r9 = r9.invoke(r7, r7)     // Catch:{ all -> 0x07ec }
            java.lang.Long r9 = (java.lang.Long) r9     // Catch:{ all -> 0x07ec }
            long r9 = r9.longValue()     // Catch:{ all -> 0x07ec }
            r11 = 1
            java.lang.Object[] r13 = new java.lang.Object[r11]     // Catch:{ all -> 0x07e3 }
            java.lang.Long r9 = java.lang.Long.valueOf(r9)     // Catch:{ all -> 0x07e3 }
            r13[r6] = r9     // Catch:{ all -> 0x07e3 }
            long r9 = android.widget.ExpandableListView.getPackedPositionForChild(r6, r6)     // Catch:{ all -> 0x07e3 }
            r14 = 0
            int r11 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            int r11 = r11 + 69
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r6)     // Catch:{ all -> 0x07e3 }
            int r9 = 2234 - r9
            int r10 = android.graphics.Color.argb(r6, r6, r6, r6)     // Catch:{ all -> 0x07e3 }
            char r10 = (char) r10     // Catch:{ all -> 0x07e3 }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r11, r9, r10)     // Catch:{ all -> 0x07e3 }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x07e3 }
            java.lang.String r10 = "valueOf"
            r11 = 1
            java.lang.Class[] r14 = new java.lang.Class[r11]     // Catch:{ all -> 0x07e3 }
            java.lang.Class r11 = java.lang.Long.TYPE     // Catch:{ all -> 0x07e3 }
            r14[r6] = r11     // Catch:{ all -> 0x07e3 }
            java.lang.reflect.Method r9 = r9.getMethod(r10, r14)     // Catch:{ all -> 0x07e3 }
            r9.invoke(r5, r13)     // Catch:{ all -> 0x07e3 }
            java.util.LinkedHashSet r5 = new java.util.LinkedHashSet
            long r9 = android.widget.ExpandableListView.getPackedPositionForChild(r6, r6)
            java.lang.String r11 = "clear"
            r13 = 0
            int r15 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            int r9 = 57 - r15
            int r10 = android.view.ViewConfiguration.getTapTimeout()
            int r10 = r10 >> 16
            int r10 = 10682 - r10
            r13 = 48
            int r14 = android.text.TextUtils.lastIndexOf(r3, r13, r6, r6)
            int r13 = -1 - r14
            char r13 = (char) r13
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r10, r13)
            java.lang.Class r9 = (java.lang.Class) r9
            java.lang.reflect.Field r9 = r9.getField(r11)
            java.lang.Object r9 = r9.get(r7)
            java.lang.Object[] r9 = (java.lang.Object[]) r9
            java.util.List r9 = java.util.Arrays.asList(r9)
            r5.<init>(r9)
            long r9 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x07da }
            r13 = 0
            int r11 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            int r9 = 43 - r11
            int r10 = android.widget.ExpandableListView.getPackedPositionGroup(r13)     // Catch:{ all -> 0x07da }
            int r10 = r10 + 684
            float r11 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x07da }
            int r11 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            r13 = 1
            int r11 = 1 - r11
            char r11 = (char) r11     // Catch:{ all -> 0x07da }
            java.lang.Object r9 = com.geocomply.client.getCode.CancelReason(r9, r10, r11)     // Catch:{ all -> 0x07da }
            java.lang.Class r9 = (java.lang.Class) r9     // Catch:{ all -> 0x07da }
            java.lang.String r10 = "setCarbonUrl"
            java.lang.reflect.Method r9 = r9.getMethod(r10, r7)     // Catch:{ all -> 0x07da }
            java.lang.Object r9 = r9.invoke(r0, r7)     // Catch:{ all -> 0x07da }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x07da }
            if (r9 == 0) goto L_0x039f
            r10 = 23
            goto L_0x03a1
        L_0x039f:
            r10 = 55
        L_0x03a1:
            r11 = 23
            if (r10 == r11) goto L_0x03a7
            r11 = 0
            goto L_0x0410
        L_0x03a7:
            java.lang.String r9 = r9.trim()
            java.lang.String r10 = ","
            java.lang.String[] r9 = r9.split(r10)
            int r10 = r9.length
            r11 = 0
            r13 = 0
        L_0x03b4:
            if (r13 >= r10) goto L_0x0410
            int r14 = getMessage
            int r14 = r14 + 89
            int r15 = r14 % 128
            BuildConfig = r15
            r15 = 2
            int r14 = r14 % r15
            r14 = r9[r13]
            if (r14 == 0) goto L_0x03c7
            r8 = 1
            r15 = 1
            goto L_0x03c9
        L_0x03c7:
            r8 = 1
            r15 = 0
        L_0x03c9:
            if (r15 == r8) goto L_0x03cc
            goto L_0x040b
        L_0x03cc:
            java.lang.String r8 = r14.trim()
            boolean r14 = android.text.TextUtils.isEmpty(r8)
            if (r14 != 0) goto L_0x040b
            r5.remove(r8)
            int r14 = android.view.KeyEvent.normalizeMetaState(r6)
            r15 = 2
            int r20 = 2 - r14
            int r14 = android.os.Process.myTid()
            int r14 = r14 >> 22
            int r14 = r14 + 220
            r22 = 0
            int r15 = android.view.Gravity.getAbsoluteGravity(r6, r6)
            r7 = 1
            int r24 = 1 - r15
            java.lang.Object[] r15 = new java.lang.Object[r7]
            java.lang.String r23 = "\u0000\u0001"
            r21 = r14
            r25 = r15
            values(r20, r21, r22, r23, r24, r25)
            r7 = r15[r6]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r7 = r7.intern()
            boolean r7 = r8.equalsIgnoreCase(r7)
            if (r7 == 0) goto L_0x040b
            r11 = 1
        L_0x040b:
            int r13 = r13 + 1
            r7 = 0
            r8 = 0
            goto L_0x03b4
        L_0x0410:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.util.Iterator r5 = r5.iterator()
            if (r5 == 0) goto L_0x041d
            r8 = 0
            goto L_0x041e
        L_0x041d:
            r8 = 1
        L_0x041e:
            java.lang.String r9 = ":"
            r10 = 1
            if (r8 == r10) goto L_0x046d
        L_0x0423:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L_0x046d
            java.lang.Object r8 = r5.next()
            java.lang.String r8 = (java.lang.String) r8
            int r13 = android.text.TextUtils.indexOf(r3, r3, r6, r6)
            int r13 = 33 - r13
            r14 = 48
            int r15 = android.text.TextUtils.indexOf(r3, r14)
            int r15 = r15 + r10
            long r20 = android.os.SystemClock.elapsedRealtime()
            java.lang.String r10 = "valueOf"
            r18 = 0
            int r14 = (r20 > r18 ? 1 : (r20 == r18 ? 0 : -1))
            int r14 = r14 + 29439
            char r14 = (char) r14
            java.lang.Object r13 = com.geocomply.client.getCode.CancelReason(r13, r15, r14)
            java.lang.Class r13 = (java.lang.Class) r13
            java.lang.reflect.Field r10 = r13.getField(r10)
            r13 = 0
            java.lang.Object r10 = r10.get(r13)
            java.util.Set r10 = (java.util.Set) r10
            boolean r10 = r10.contains(r8)
            if (r10 != 0) goto L_0x0462
            r10 = 1
            goto L_0x0463
        L_0x0462:
            r10 = 0
        L_0x0463:
            if (r10 == 0) goto L_0x046b
            r7.append(r9)
            r7.append(r8)
        L_0x046b:
            r10 = 1
            goto L_0x0423
        L_0x046d:
            int r5 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r5 = r5 >> 16
            int r5 = r5 + 33
            int r8 = android.view.Gravity.getAbsoluteGravity(r6, r6)
            int r10 = android.view.ViewConfiguration.getLongPressTimeout()
            int r10 = r10 >> 16
            int r10 = 29440 - r10
            char r10 = (char) r10
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r8, r10)
            java.lang.Class r5 = (java.lang.Class) r5
            java.lang.String r8 = "BuildConfig"
            java.lang.reflect.Field r5 = r5.getField(r8)
            r8 = 0
            java.lang.Object r5 = r5.get(r8)
            java.util.Map r5 = (java.util.Map) r5
            java.util.Set r5 = r5.entrySet()
            if (r5 == 0) goto L_0x049e
            r8 = 98
            goto L_0x04a0
        L_0x049e:
            r8 = 24
        L_0x04a0:
            r10 = 24
            if (r8 == r10) goto L_0x0563
            int r8 = BuildConfig
            int r8 = r8 + 57
            int r10 = r8 % 128
            getMessage = r10
            r10 = 2
            int r8 = r8 % r10
            if (r8 != 0) goto L_0x04ba
            java.util.Iterator r5 = r5.iterator()
            r8 = 7
            int r8 = r8 / r6
            goto L_0x04be
        L_0x04b7:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x04ba:
            java.util.Iterator r5 = r5.iterator()
        L_0x04be:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L_0x0563
            java.lang.Object r8 = r5.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r10 = r8.getKey()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r8 = r8.getValue()
            java.lang.String r8 = (java.lang.String) r8
            if (r10 == 0) goto L_0x04db
            r13 = 34
            goto L_0x04dd
        L_0x04db:
            r13 = 44
        L_0x04dd:
            r14 = 34
            if (r13 == r14) goto L_0x04e3
            goto L_0x0560
        L_0x04e3:
            if (r8 == 0) goto L_0x0560
            int r13 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r13 = r13 >> 16
            int r13 = 42 - r13
            int r14 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r14 = r14 >> 16
            int r14 = 756 - r14
            int r15 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r15 = r15 >> 16
            char r15 = (char) r15
            java.lang.Object r13 = com.geocomply.client.getCode.CancelReason(r13, r14, r15)
            java.lang.Class r13 = (java.lang.Class) r13
            java.lang.reflect.Field r13 = r13.getField(r12)
            java.lang.Object r13 = r13.get(r4)
            long r14 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0557 }
            r18 = 0
            int r20 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            int r14 = 69 - r20
            int r15 = android.view.KeyEvent.normalizeMetaState(r6)     // Catch:{ all -> 0x0557 }
            int r15 = r15 + 2234
            int r20 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0557 }
            int r6 = r20 >> 16
            char r6 = (char) r6     // Catch:{ all -> 0x0557 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r14, r15, r6)     // Catch:{ all -> 0x0557 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0557 }
            r14 = 0
            java.lang.reflect.Method r6 = r6.getMethod(r2, r14)     // Catch:{ all -> 0x0557 }
            java.lang.Object r6 = r6.invoke(r13, r14)     // Catch:{ all -> 0x0557 }
            java.util.Map r6 = (java.util.Map) r6     // Catch:{ all -> 0x0557 }
            java.lang.Object r6 = r6.get(r10)
            java.lang.String[] r6 = (java.lang.String[]) r6
            if (r6 == 0) goto L_0x0550
            int r13 = r6.length
            r14 = 2
            if (r13 != r14) goto L_0x0541
            r13 = 22
            goto L_0x0543
        L_0x0541:
            r13 = 52
        L_0x0543:
            r14 = 52
            if (r13 == r14) goto L_0x0550
            r13 = 0
            r6 = r6[r13]
            boolean r6 = r8.equals(r6)
            if (r6 != 0) goto L_0x0560
        L_0x0550:
            r7.append(r9)
            r7.append(r10)
            goto L_0x0560
        L_0x0557:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x055f
            throw r1
        L_0x055f:
            throw r0
        L_0x0560:
            r6 = 0
            goto L_0x04be
        L_0x0563:
            float r5 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x07d1 }
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            int r5 = 34 - r5
            r6 = 0
            int r8 = android.graphics.Color.green(r6)     // Catch:{ all -> 0x07d1 }
            long r13 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x07d1 }
            r18 = 0
            int r6 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            int r6 = r6 + 29439
            char r6 = (char) r6     // Catch:{ all -> 0x07d1 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r8, r6)     // Catch:{ all -> 0x07d1 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x07d1 }
            java.lang.String r6 = "getCode"
            r8 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r6, r8)     // Catch:{ all -> 0x07d1 }
            r5.invoke(r8, r8)     // Catch:{ all -> 0x07d1 }
            java.lang.String r5 = r7.toString()
            java.lang.String r5 = r5.replaceFirst(r9, r3)
            if (r11 != 0) goto L_0x0598
            r6 = 1
            goto L_0x0599
        L_0x0598:
            r6 = 0
        L_0x0599:
            if (r6 == 0) goto L_0x0712
            int r6 = getMessage
            int r6 = r6 + 41
            int r7 = r6 % 128
            BuildConfig = r7
            r7 = 2
            int r6 = r6 % r7
            if (r6 == 0) goto L_0x05b5
            boolean r6 = r5.isEmpty()
            r7 = 48
            r8 = 0
            int r7 = r7 / r8
            if (r6 != 0) goto L_0x0712
            goto L_0x05bb
        L_0x05b2:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x05b5:
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L_0x0712
        L_0x05bb:
            r6 = 0
            int r8 = android.widget.ExpandableListView.getPackedPositionType(r6)
            int r6 = 42 - r8
            int r7 = android.text.TextUtils.indexOf(r3, r3)
            int r7 = 756 - r7
            int r8 = android.text.TextUtils.indexOf(r3, r3)
            char r8 = (char) r8
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r7, r8)
            java.lang.Class r6 = (java.lang.Class) r6
            java.lang.reflect.Field r6 = r6.getField(r12)
            java.lang.Object r6 = r6.get(r4)
            r7 = 0
            int r8 = android.graphics.drawable.Drawable.resolveOpacity(r7, r7)     // Catch:{ all -> 0x0709 }
            int r7 = 68 - r8
            int r8 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0709 }
            int r8 = r8 >> 24
            int r8 = r8 + 2234
            int r10 = android.os.Process.getGidForName(r3)     // Catch:{ all -> 0x0709 }
            r11 = 1
            int r10 = r10 + r11
            char r10 = (char) r10     // Catch:{ all -> 0x0709 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r10)     // Catch:{ all -> 0x0709 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0709 }
            r8 = 0
            java.lang.reflect.Method r7 = r7.getMethod(r2, r8)     // Catch:{ all -> 0x0709 }
            java.lang.Object r6 = r7.invoke(r6, r8)     // Catch:{ all -> 0x0709 }
            java.util.Map r6 = (java.util.Map) r6     // Catch:{ all -> 0x0709 }
            r7 = 0
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r7)
            r10 = 2
            int r26 = r8 + 2
            int r8 = android.text.TextUtils.getCapsMode(r3, r7, r7)
            int r7 = 220 - r8
            r28 = 0
            r8 = 0
            float r10 = android.graphics.PointF.length(r8, r8)
            java.lang.String r29 = "\u0000\u0001"
            int r10 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            r8 = 1
            int r30 = r10 + 1
            java.lang.Object[] r10 = new java.lang.Object[r8]
            r27 = r7
            r31 = r10
            values(r26, r27, r28, r29, r30, r31)
            r7 = 0
            r8 = r10[r7]
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r7 = r8.intern()
            java.lang.Object r6 = r6.get(r7)
            java.lang.String[] r6 = (java.lang.String[]) r6
            if (r6 != 0) goto L_0x063c
            r7 = 35
            goto L_0x063d
        L_0x063c:
            r7 = 5
        L_0x063d:
            r8 = 35
            if (r7 == r8) goto L_0x0643
        L_0x0641:
            r7 = 0
            goto L_0x0648
        L_0x0643:
            java.lang.String[] r6 = new java.lang.String[]{r3, r3}
            goto L_0x0641
        L_0x0648:
            r8 = r6[r7]
            if (r8 == 0) goto L_0x0662
            java.lang.String r7 = "injected$"
            boolean r7 = r8.contains(r7)
            if (r7 == 0) goto L_0x0662
            java.lang.String[] r6 = new java.lang.String[]{r3, r3}
            int r7 = BuildConfig
            int r7 = r7 + 31
            int r8 = r7 % 128
            getMessage = r8
            r8 = 2
            int r7 = r7 % r8
        L_0x0662:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r8 = 0
            r10 = r6[r8]
            r7.append(r10)
            java.lang.String r10 = ":injected$"
            r7.append(r10)
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            r6[r8] = r5
            java.lang.String r5 = r5.replaceFirst(r9, r3)
            r6[r8] = r5
            int r5 = android.view.Gravity.getAbsoluteGravity(r8, r8)
            int r5 = r5 + 42
            long r9 = android.view.ViewConfiguration.getZoomControlsTimeout()
            r13 = 0
            int r7 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            int r7 = r7 + 755
            int r9 = android.text.TextUtils.getOffsetBefore(r3, r8)
            char r8 = (char) r9
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r8)
            java.lang.Class r5 = (java.lang.Class) r5
            java.lang.reflect.Field r5 = r5.getField(r12)
            java.lang.Object r5 = r5.get(r4)
            int r7 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0700 }
            int r7 = r7 >> 16
            int r7 = 68 - r7
            r8 = 48
            int r9 = android.text.TextUtils.lastIndexOf(r3, r8)     // Catch:{ all -> 0x0700 }
            int r9 = r9 + 2235
            int r8 = android.view.MotionEvent.axisFromString(r3)     // Catch:{ all -> 0x0700 }
            r10 = 1
            int r8 = r8 + r10
            char r8 = (char) r8     // Catch:{ all -> 0x0700 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r9, r8)     // Catch:{ all -> 0x0700 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0700 }
            r8 = 0
            java.lang.reflect.Method r2 = r7.getMethod(r2, r8)     // Catch:{ all -> 0x0700 }
            java.lang.Object r2 = r2.invoke(r5, r8)     // Catch:{ all -> 0x0700 }
            java.util.Map r2 = (java.util.Map) r2     // Catch:{ all -> 0x0700 }
            r5 = 0
            int r7 = android.text.TextUtils.getOffsetBefore(r3, r5)
            r8 = 2
            int r26 = 2 - r7
            r7 = 48
            int r8 = android.text.TextUtils.lastIndexOf(r3, r7, r5)
            int r7 = r8 + 221
            r28 = 0
            float r8 = android.util.TypedValue.complexToFloat(r5)
            java.lang.String r29 = "\u0000\u0001"
            r5 = 0
            int r8 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            r5 = 1
            int r30 = r8 + 1
            java.lang.Object[] r8 = new java.lang.Object[r5]
            r27 = r7
            r31 = r8
            values(r26, r27, r28, r29, r30, r31)
            r5 = 0
            r7 = r8[r5]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r5 = r7.intern()
            r2.put(r5, r6)
            goto L_0x0712
        L_0x0700:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0708
            throw r1
        L_0x0708:
            throw r0
        L_0x0709:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0711
            throw r1
        L_0x0711:
            throw r0
        L_0x0712:
            int r2 = android.os.Process.myTid()     // Catch:{ all -> 0x07c8 }
            int r2 = r2 >> 22
            int r2 = r2 + 42
            r5 = 0
            int r6 = android.text.TextUtils.indexOf(r3, r3, r5)     // Catch:{ all -> 0x07c8 }
            int r6 = r6 + 684
            int r5 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x07c8 }
            int r5 = r5 >> 16
            char r5 = (char) r5     // Catch:{ all -> 0x07c8 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r6, r5)     // Catch:{ all -> 0x07c8 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x07c8 }
            r5 = 0
            java.lang.reflect.Method r1 = r2.getMethod(r1, r5)     // Catch:{ all -> 0x07c8 }
            java.lang.Object r0 = r1.invoke(r0, r5)     // Catch:{ all -> 0x07c8 }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ all -> 0x07c8 }
            int r0 = r0.intValue()     // Catch:{ all -> 0x07c8 }
            if (r0 <= 0) goto L_0x07c7
            r0 = 48
            r1 = 0
            int r0 = android.text.TextUtils.lastIndexOf(r3, r0, r1)
            int r0 = r0 + 43
            int r1 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r1 = r1 >> 8
            int r1 = 756 - r1
            int r2 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r2 = r2 >> 16
            char r2 = (char) r2
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r1, r2)
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.reflect.Field r0 = r0.getField(r12)
            java.lang.Object r0 = r0.get(r4)
            r1 = 1
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x07be }
            r1 = 0
            r2[r1] = r0     // Catch:{ all -> 0x07be }
            long r3 = android.widget.ExpandableListView.getPackedPositionForGroup(r1)     // Catch:{ all -> 0x07be }
            r0 = 0
            int r5 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            int r5 = r5 + 42
            int r0 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x07be }
            int r0 = r0 >> 16
            int r0 = 9598 - r0
            r1 = 44259(0xace3, float:6.202E-41)
            float r3 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x07be }
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            int r3 = r3 + r1
            char r1 = (char) r3     // Catch:{ all -> 0x07be }
            java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r5, r0, r1)     // Catch:{ all -> 0x07be }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x07be }
            java.lang.String r1 = "values"
            r3 = 1
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x07be }
            r4 = 0
            int r5 = android.graphics.ImageFormat.getBitsPerPixel(r4)     // Catch:{ all -> 0x07be }
            int r5 = r5 + 69
            int r6 = android.graphics.Color.alpha(r4)     // Catch:{ all -> 0x07be }
            int r6 = r6 + 2234
            long r7 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x07be }
            r9 = 0
            int r4 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            int r4 = r4 + -1
            char r4 = (char) r4     // Catch:{ all -> 0x07be }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r5, r6, r4)     // Catch:{ all -> 0x07be }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x07be }
            r5 = 0
            r3[r5] = r4     // Catch:{ all -> 0x07be }
            java.lang.reflect.Method r0 = r0.getMethod(r1, r3)     // Catch:{ all -> 0x07be }
            r1 = 0
            r0.invoke(r1, r2)     // Catch:{ all -> 0x07be }
            goto L_0x07c7
        L_0x07be:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x07c6
            throw r1
        L_0x07c6:
            throw r0
        L_0x07c7:
            return
        L_0x07c8:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x07d0
            throw r1
        L_0x07d0:
            throw r0
        L_0x07d1:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x07d9
            throw r1
        L_0x07d9:
            throw r0
        L_0x07da:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x07e2
            throw r1
        L_0x07e2:
            throw r0
        L_0x07e3:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x07eb
            throw r1
        L_0x07eb:
            throw r0
        L_0x07ec:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x07f4
            throw r1
        L_0x07f4:
            throw r0
        L_0x07f5:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x07fd
            throw r1
        L_0x07fd:
            throw r0
        L_0x07fe:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0806
            throw r1
        L_0x0806:
            throw r0
        L_0x0807:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x080f
            throw r1
        L_0x080f:
            throw r0
        L_0x0810:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0818
            throw r1
        L_0x0818:
            throw r0
        L_0x0819:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0821
            throw r1
        L_0x0821:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.worker.CollectRootDataWorker.getCode$5ed053c0(java.lang.Object, java.lang.String, java.lang.Object):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void values(int r6, int r7, boolean r8, java.lang.String r9, int r10, java.lang.Object[] r11) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.geocomply.internal.WorkManager.CancelReason
            monitor-enter(r0)
            char[] r1 = new char[r6]     // Catch:{ all -> 0x0067 }
            r2 = 0
            com.geocomply.internal.WorkManager.values = r2     // Catch:{ all -> 0x0067 }
        L_0x0010:
            int r3 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            if (r3 >= r6) goto L_0x002f
            char r3 = r9[r3]     // Catch:{ all -> 0x0067 }
            com.geocomply.internal.WorkManager.valueOf = r3     // Catch:{ all -> 0x0067 }
            int r3 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            int r4 = com.geocomply.internal.WorkManager.valueOf     // Catch:{ all -> 0x0067 }
            int r4 = r4 + r7
            char r4 = (char) r4     // Catch:{ all -> 0x0067 }
            r1[r3] = r4     // Catch:{ all -> 0x0067 }
            int r3 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            char r4 = r1[r3]     // Catch:{ all -> 0x0067 }
            int r5 = values     // Catch:{ all -> 0x0067 }
            int r4 = r4 - r5
            char r4 = (char) r4     // Catch:{ all -> 0x0067 }
            r1[r3] = r4     // Catch:{ all -> 0x0067 }
            int r3 = r3 + 1
            com.geocomply.internal.WorkManager.values = r3     // Catch:{ all -> 0x0067 }
            goto L_0x0010
        L_0x002f:
            if (r10 <= 0) goto L_0x0046
            com.geocomply.internal.WorkManager.BuildConfig = r10     // Catch:{ all -> 0x0067 }
            char[] r7 = new char[r6]     // Catch:{ all -> 0x0067 }
            java.lang.System.arraycopy(r1, r2, r7, r2, r6)     // Catch:{ all -> 0x0067 }
            int r9 = com.geocomply.internal.WorkManager.BuildConfig     // Catch:{ all -> 0x0067 }
            int r10 = r6 - r9
            java.lang.System.arraycopy(r7, r2, r1, r10, r9)     // Catch:{ all -> 0x0067 }
            int r9 = com.geocomply.internal.WorkManager.BuildConfig     // Catch:{ all -> 0x0067 }
            int r10 = r6 - r9
            java.lang.System.arraycopy(r7, r9, r1, r2, r10)     // Catch:{ all -> 0x0067 }
        L_0x0046:
            if (r8 == 0) goto L_0x005e
            char[] r7 = new char[r6]     // Catch:{ all -> 0x0067 }
            com.geocomply.internal.WorkManager.values = r2     // Catch:{ all -> 0x0067 }
        L_0x004c:
            int r8 = com.geocomply.internal.WorkManager.values     // Catch:{ all -> 0x0067 }
            if (r8 >= r6) goto L_0x005d
            int r9 = r6 - r8
            int r9 = r9 + -1
            char r9 = r1[r9]     // Catch:{ all -> 0x0067 }
            r7[r8] = r9     // Catch:{ all -> 0x0067 }
            int r8 = r8 + 1
            com.geocomply.internal.WorkManager.values = r8     // Catch:{ all -> 0x0067 }
            goto L_0x004c
        L_0x005d:
            r1 = r7
        L_0x005e:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0067 }
            r6.<init>(r1)     // Catch:{ all -> 0x0067 }
            monitor-exit(r0)     // Catch:{ all -> 0x0067 }
            r11[r2] = r6
            return
        L_0x0067:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.worker.CollectRootDataWorker.values(int, int, boolean, java.lang.String, int, java.lang.Object[]):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.geocomply.workmanager.Worker.Result doWork() {
        /*
            r13 = this;
            int r0 = getMessage
            int r0 = r0 + 109
            int r1 = r0 % 128
            BuildConfig = r1
            r1 = 2
            int r0 = r0 % r1
            r0 = 0
            r2 = 0
            java.lang.Object r3 = CancelReason$6b43543f     // Catch:{ Exception -> 0x0062 }
            java.lang.Integer r4 = getCode     // Catch:{ Exception -> 0x0062 }
            int r4 = r4.intValue()     // Catch:{ Exception -> 0x0062 }
            java.lang.String r5 = valueOf     // Catch:{ Exception -> 0x0062 }
            java.lang.Object r6 = CancelReason$6b43543f     // Catch:{ Exception -> 0x0062 }
            java.lang.String r7 = ""
            r8 = 48
            int r7 = android.text.TextUtils.indexOf(r7, r8, r2)     // Catch:{ all -> 0x0059 }
            int r7 = r7 + 31
            long r8 = android.widget.ExpandableListView.getPackedPositionForGroup(r2)     // Catch:{ all -> 0x0059 }
            r10 = 0
            int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            int r8 = 726 - r12
            int r9 = android.view.KeyEvent.getDeadChar(r2, r2)     // Catch:{ all -> 0x0059 }
            char r9 = (char) r9     // Catch:{ all -> 0x0059 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r8, r9)     // Catch:{ all -> 0x0059 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0059 }
            java.lang.String r8 = "valueOf"
            java.lang.reflect.Method r7 = r7.getMethod(r8, r0)     // Catch:{ all -> 0x0059 }
            java.lang.Object r6 = r7.invoke(r6, r0)     // Catch:{ all -> 0x0059 }
            java.lang.ref.Reference r6 = (java.lang.ref.Reference) r6     // Catch:{ all -> 0x0059 }
            java.lang.Object r6 = r6.get()     // Catch:{ Exception -> 0x0062 }
            com.geocomply.workmanager.datatypes.Data r0 = r13.CancelReason$33c5477d(r3, r4, r5, r6)     // Catch:{ Exception -> 0x0062 }
            com.geocomply.workmanager.Worker$Result r0 = com.geocomply.workmanager.Worker.Result.success(r0)
            int r2 = getMessage
            int r2 = r2 + 47
            int r3 = r2 % 128
            BuildConfig = r3
            int r2 = r2 % r1
            return r0
        L_0x0059:
            r3 = move-exception
            java.lang.Throwable r4 = r3.getCause()     // Catch:{ Exception -> 0x0062 }
            if (r4 == 0) goto L_0x0061
            throw r4     // Catch:{ Exception -> 0x0062 }
        L_0x0061:
            throw r3     // Catch:{ Exception -> 0x0062 }
        L_0x0062:
            r3 = move-exception
            java.lang.String r4 = "Collect device root info failure. An exception while checking device asynchronously. Details: {0}"
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]
            java.lang.String r7 = r3.getMessage()
            r6[r2] = r7
            r7 = 4
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x00b7 }
            r9 = 3
            r8[r9] = r6     // Catch:{ all -> 0x00b7 }
            r8[r1] = r4     // Catch:{ all -> 0x00b7 }
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x00b7 }
            r8[r5] = r4     // Catch:{ all -> 0x00b7 }
            r8[r2] = r3     // Catch:{ all -> 0x00b7 }
            int r3 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x00b7 }
            int r3 = r3 >> 16
            int r3 = 41 - r3
            int r4 = android.view.View.getDefaultSize(r2, r2)     // Catch:{ all -> 0x00b7 }
            int r4 = r4 + 10024
            int r6 = android.view.KeyEvent.getDeadChar(r2, r2)     // Catch:{ all -> 0x00b7 }
            int r6 = 12278 - r6
            char r6 = (char) r6     // Catch:{ all -> 0x00b7 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r4, r6)     // Catch:{ all -> 0x00b7 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x00b7 }
            java.lang.String r4 = "values"
            java.lang.Class[] r6 = new java.lang.Class[r7]     // Catch:{ all -> 0x00b7 }
            java.lang.Class<java.lang.Throwable> r7 = java.lang.Throwable.class
            r6[r2] = r7     // Catch:{ all -> 0x00b7 }
            java.lang.Class r2 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x00b7 }
            r6[r5] = r2     // Catch:{ all -> 0x00b7 }
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            r6[r1] = r2     // Catch:{ all -> 0x00b7 }
            java.lang.Class<java.lang.Object[]> r1 = java.lang.Object[].class
            r6[r9] = r1     // Catch:{ all -> 0x00b7 }
            java.lang.reflect.Method r1 = r3.getMethod(r4, r6)     // Catch:{ all -> 0x00b7 }
            r1.invoke(r0, r8)     // Catch:{ all -> 0x00b7 }
            com.geocomply.workmanager.Worker$Result r0 = com.geocomply.workmanager.Worker.Result.success()
            return r0
        L_0x00b7:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x00bf
            throw r1
        L_0x00bf:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.worker.CollectRootDataWorker.doWork():com.geocomply.workmanager.Worker$Result");
    }
}
