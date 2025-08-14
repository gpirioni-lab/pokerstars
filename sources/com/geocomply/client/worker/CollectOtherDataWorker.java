package com.geocomply.client.worker;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.geocomply.workmanager.OneTimeWorkRequest;
import com.geocomply.workmanager.Worker;
import com.geocomply.workmanager.datatypes.WorkerParameters;

public class CollectOtherDataWorker extends Worker {
    @VisibleForTesting
    private static Object CancelReason$6b43543f;

    public CollectOtherDataWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static OneTimeWorkRequest getCode$69330f23(@NonNull Object obj) {
        Class<CollectOtherDataWorker> cls = CollectOtherDataWorker.class;
        CancelReason$6b43543f = obj;
        return (OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(cls).addTag(cls.getSimpleName())).build();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.geocomply.workmanager.Worker.Result doWork() {
        /*
            r22 = this;
            java.lang.String r1 = "values"
            java.lang.String r2 = ""
            r4 = 0
            r6 = 1
            r7 = 0
            r8 = 0
            java.lang.Object r9 = CancelReason$6b43543f     // Catch:{ Exception -> 0x12f4 }
            int r10 = android.view.View.resolveSize(r8, r8)     // Catch:{ all -> 0x12ea }
            int r10 = 30 - r10
            int r11 = android.text.TextUtils.getCapsMode(r2, r8, r8)     // Catch:{ all -> 0x12ea }
            int r11 = r11 + 726
            long r12 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x12ea }
            r14 = -1
            int r16 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            int r12 = r16 + -1
            char r12 = (char) r12     // Catch:{ all -> 0x12ea }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r10, r11, r12)     // Catch:{ all -> 0x12ea }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x12ea }
            java.lang.String r11 = "valueOf"
            java.lang.reflect.Method r10 = r10.getMethod(r11, r7)     // Catch:{ all -> 0x12ea }
            java.lang.Object r10 = r10.invoke(r9, r7)     // Catch:{ all -> 0x12ea }
            java.lang.ref.Reference r10 = (java.lang.ref.Reference) r10     // Catch:{ all -> 0x12ea }
            java.lang.Object r10 = r10.get()     // Catch:{ Exception -> 0x12f4 }
            com.geocomply.workmanager.datatypes.Data$Builder r11 = new com.geocomply.workmanager.datatypes.Data$Builder     // Catch:{ Exception -> 0x12f4 }
            r11.<init>()     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r12 = "Collect device data others started"
            java.lang.Object[] r13 = new java.lang.Object[r6]     // Catch:{ all -> 0x12e0 }
            r13[r8] = r12     // Catch:{ all -> 0x12e0 }
            long r14 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x12e0 }
            int r12 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            int r12 = r12 + 40
            int r14 = android.graphics.Color.blue(r8)     // Catch:{ all -> 0x12e0 }
            int r14 = r14 + 10024
            int r15 = android.text.TextUtils.getTrimmedLength(r2)     // Catch:{ all -> 0x12e0 }
            int r15 = 12278 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x12e0 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r14, r15)     // Catch:{ all -> 0x12e0 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x12e0 }
            java.lang.Class[] r14 = new java.lang.Class[r6]     // Catch:{ all -> 0x12e0 }
            java.lang.Class<java.lang.String> r15 = java.lang.String.class
            r14[r8] = r15     // Catch:{ all -> 0x12e0 }
            java.lang.reflect.Method r12 = r12.getMethod(r1, r14)     // Catch:{ all -> 0x12e0 }
            r12.invoke(r7, r13)     // Catch:{ all -> 0x12e0 }
            java.lang.String r12 = "devicedata.others"
            int r13 = android.os.Process.myTid()     // Catch:{ all -> 0x12d6 }
            int r13 = r13 >> 22
            int r13 = r13 + 62
            float r14 = android.util.TypedValue.complexToFloat(r8)     // Catch:{ all -> 0x12d6 }
            r15 = 0
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            int r14 = r14 + 11027
            int r16 = android.os.Process.myPid()     // Catch:{ all -> 0x12d6 }
            int r3 = r16 >> 22
            int r3 = r3 + 30574
            char r3 = (char) r3     // Catch:{ all -> 0x12d6 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r13, r14, r3)     // Catch:{ all -> 0x12d6 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x12d6 }
            java.lang.String r13 = "init"
            java.lang.reflect.Method r3 = r3.getMethod(r13, r7)     // Catch:{ all -> 0x12d6 }
            java.lang.Object r3 = r3.invoke(r7, r7)     // Catch:{ all -> 0x12d6 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x12d6 }
            long r13 = r3.longValue()     // Catch:{ all -> 0x12d6 }
            r11.putLong(r12, r13)     // Catch:{ Exception -> 0x12f4 }
            int r3 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x12cc }
            int r3 = r3 >> 16
            int r3 = 30 - r3
            int r12 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x12cc }
            int r12 = r12 >> 16
            int r12 = 726 - r12
            int r13 = android.view.KeyEvent.getDeadChar(r8, r8)     // Catch:{ all -> 0x12cc }
            char r13 = (char) r13     // Catch:{ all -> 0x12cc }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r12, r13)     // Catch:{ all -> 0x12cc }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x12cc }
            java.lang.String r12 = "clear"
            java.lang.reflect.Method r3 = r3.getMethod(r12, r7)     // Catch:{ all -> 0x12cc }
            java.lang.Object r3 = r3.invoke(r9, r7)     // Catch:{ all -> 0x12cc }
            int r12 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x12c2 }
            int r12 = r12 >> 16
            int r12 = 42 - r12
            int r13 = android.graphics.drawable.Drawable.resolveOpacity(r8, r8)     // Catch:{ all -> 0x12c2 }
            int r13 = r13 + 684
            int r14 = android.os.Process.getThreadPriority(r8)     // Catch:{ all -> 0x12c2 }
            int r14 = r14 + 20
            int r14 = r14 >> 6
            char r14 = (char) r14     // Catch:{ all -> 0x12c2 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r13, r14)     // Catch:{ all -> 0x12c2 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x12c2 }
            java.lang.String r13 = "setReasonCode"
            java.lang.reflect.Method r12 = r12.getMethod(r13, r7)     // Catch:{ all -> 0x12c2 }
            java.lang.Object r12 = r12.invoke(r10, r7)     // Catch:{ all -> 0x12c2 }
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch:{ all -> 0x12c2 }
            boolean r12 = r12.booleanValue()     // Catch:{ all -> 0x12c2 }
            java.lang.String r13 = "CancelReason"
            r14 = 48
            if (r12 == 0) goto L_0x0181
            int r12 = android.graphics.Color.argb(r8, r8, r8, r8)     // Catch:{ all -> 0x0177 }
            int r12 = 49 - r12
            int r15 = android.text.TextUtils.indexOf(r2, r14, r8)     // Catch:{ all -> 0x0177 }
            int r15 = r15 + 11090
            long r17 = android.widget.ExpandableListView.getPackedPositionForGroup(r8)     // Catch:{ all -> 0x0177 }
            int r14 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            char r14 = (char) r14     // Catch:{ all -> 0x0177 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r15, r14)     // Catch:{ all -> 0x0177 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x0177 }
            java.lang.reflect.Method r12 = r12.getMethod(r13, r7)     // Catch:{ all -> 0x0177 }
            java.lang.Object r12 = r12.invoke(r7, r7)     // Catch:{ all -> 0x0177 }
            java.lang.Object[] r14 = new java.lang.Object[r6]     // Catch:{ all -> 0x016d }
            r14[r8] = r12     // Catch:{ all -> 0x016d }
            int r12 = android.view.KeyEvent.getDeadChar(r8, r8)     // Catch:{ all -> 0x016d }
            int r12 = 62 - r12
            int r15 = android.os.Process.myPid()     // Catch:{ all -> 0x016d }
            int r15 = r15 >> 22
            int r15 = 11027 - r15
            int r4 = android.view.KeyEvent.normalizeMetaState(r8)     // Catch:{ all -> 0x016d }
            int r4 = 30574 - r4
            char r4 = (char) r4     // Catch:{ all -> 0x016d }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r12, r15, r4)     // Catch:{ all -> 0x016d }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x016d }
            java.lang.String r5 = "CustomFields"
            java.lang.Class[] r12 = new java.lang.Class[r6]     // Catch:{ all -> 0x016d }
            java.lang.Class<android.content.Context> r15 = android.content.Context.class
            r12[r8] = r15     // Catch:{ all -> 0x016d }
            java.lang.reflect.Method r4 = r4.getMethod(r5, r12)     // Catch:{ all -> 0x016d }
            java.lang.Object r4 = r4.invoke(r7, r14)     // Catch:{ all -> 0x016d }
            int r5 = android.text.TextUtils.indexOf(r2, r2)     // Catch:{ Exception -> 0x12f4 }
            int r5 = 43 - r5
            long r14 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ Exception -> 0x12f4 }
            r17 = 0
            int r12 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r12 = 847 - r12
            int r14 = android.text.TextUtils.getTrimmedLength(r2)     // Catch:{ Exception -> 0x12f4 }
            int r14 = r14 + 18748
            char r14 = (char) r14     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r12, r14)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.reflect.Field r5 = r5.getField(r13)     // Catch:{ Exception -> 0x12f4 }
            r5.set(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            goto L_0x0181
        L_0x016d:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0176
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0176:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0177:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0180
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0180:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0181:
            int r4 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x12b8 }
            int r4 = r4 >> 16
            int r4 = 42 - r4
            long r14 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x12b8 }
            r19 = -1
            int r5 = (r14 > r19 ? 1 : (r14 == r19 ? 0 : -1))
            int r5 = 685 - r5
            int r12 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x12b8 }
            int r12 = r12 >> 8
            char r12 = (char) r12     // Catch:{ all -> 0x12b8 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r12)     // Catch:{ all -> 0x12b8 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x12b8 }
            java.lang.String r5 = "getReasonCode"
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x12b8 }
            java.lang.Object r4 = r4.invoke(r10, r7)     // Catch:{ all -> 0x12b8 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x12b8 }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x12b8 }
            if (r4 == 0) goto L_0x0242
            int r4 = android.text.TextUtils.getCapsMode(r2, r8, r8)     // Catch:{ all -> 0x0238 }
            int r4 = 49 - r4
            int r5 = android.graphics.Color.argb(r8, r8, r8, r8)     // Catch:{ all -> 0x0238 }
            int r5 = r5 + 11089
            int r12 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0238 }
            int r12 = r12 >> 16
            char r12 = (char) r12     // Catch:{ all -> 0x0238 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r12)     // Catch:{ all -> 0x0238 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0238 }
            java.lang.reflect.Method r4 = r4.getMethod(r13, r7)     // Catch:{ all -> 0x0238 }
            java.lang.Object r4 = r4.invoke(r7, r7)     // Catch:{ all -> 0x0238 }
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x022e }
            r5[r8] = r4     // Catch:{ all -> 0x022e }
            int r4 = android.view.KeyEvent.keyCodeFromString(r2)     // Catch:{ all -> 0x022e }
            int r4 = r4 + 62
            int r12 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x022e }
            int r12 = r12 >> 16
            int r12 = r12 + 11027
            r14 = 48
            int r15 = android.text.TextUtils.indexOf(r2, r14, r8)     // Catch:{ all -> 0x022e }
            int r15 = r15 + 30575
            char r14 = (char) r15     // Catch:{ all -> 0x022e }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r12, r14)     // Catch:{ all -> 0x022e }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x022e }
            java.lang.String r12 = "getMessage"
            java.lang.Class[] r14 = new java.lang.Class[r6]     // Catch:{ all -> 0x022e }
            java.lang.Class<android.content.Context> r15 = android.content.Context.class
            r14[r8] = r15     // Catch:{ all -> 0x022e }
            java.lang.reflect.Method r4 = r4.getMethod(r12, r14)     // Catch:{ all -> 0x022e }
            java.lang.Object r4 = r4.invoke(r7, r5)     // Catch:{ all -> 0x022e }
            int r5 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ Exception -> 0x12f4 }
            int r5 = r5 >> 16
            int r5 = r5 + 43
            float r12 = android.media.AudioTrack.getMinVolume()     // Catch:{ Exception -> 0x12f4 }
            r14 = 0
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            int r12 = r12 + 846
            r14 = -16758468(0xffffffffff00493c, float:-1.7052144E38)
            int r15 = android.graphics.Color.rgb(r8, r8, r8)     // Catch:{ Exception -> 0x12f4 }
            int r14 = r14 - r15
            char r14 = (char) r14     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r12, r14)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r12 = "valueOf"
            java.lang.reflect.Field r5 = r5.getField(r12)     // Catch:{ Exception -> 0x12f4 }
            r5.set(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            goto L_0x0242
        L_0x022e:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0237
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0237:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0238:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0241
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0241:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0242:
            r4 = 0
            float r5 = android.util.TypedValue.complexToFraction(r8, r4, r4)     // Catch:{ all -> 0x12ae }
            int r5 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            int r5 = r5 + 42
            int r4 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x12ae }
            int r4 = r4 >> 16
            int r4 = 684 - r4
            int r12 = android.os.Process.myPid()     // Catch:{ all -> 0x12ae }
            int r12 = r12 >> 22
            char r12 = (char) r12     // Catch:{ all -> 0x12ae }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r5, r4, r12)     // Catch:{ all -> 0x12ae }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x12ae }
            java.lang.String r5 = "GeoComplyClientException"
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x12ae }
            java.lang.Object r4 = r4.invoke(r10, r7)     // Catch:{ all -> 0x12ae }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x12ae }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x12ae }
            if (r4 == 0) goto L_0x048e
            int r4 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0484 }
            int r4 = r4 >> 16
            int r4 = 64 - r4
            int r5 = android.graphics.Color.argb(r8, r8, r8, r8)     // Catch:{ all -> 0x0484 }
            int r5 = 10065 - r5
            long r14 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0484 }
            r17 = 0
            int r12 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r12 = 14515 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x0484 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r12)     // Catch:{ all -> 0x0484 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0484 }
            java.lang.String r5 = "getCode"
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x0484 }
            java.lang.Object r4 = r4.invoke(r7, r7)     // Catch:{ all -> 0x0484 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x0484 }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x0484 }
            if (r4 == 0) goto L_0x02d5
            int r4 = android.os.Process.myTid()     // Catch:{ all -> 0x02cb }
            int r4 = r4 >> 22
            int r4 = r4 + 62
            int r5 = android.view.View.getDefaultSize(r8, r8)     // Catch:{ all -> 0x02cb }
            int r5 = r5 + 11027
            int r12 = android.graphics.Color.blue(r8)     // Catch:{ all -> 0x02cb }
            int r12 = 30574 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x02cb }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r12)     // Catch:{ all -> 0x02cb }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x02cb }
            java.lang.String r5 = "setStopUpdatingListener"
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x02cb }
            java.lang.Object r4 = r4.invoke(r7, r7)     // Catch:{ all -> 0x02cb }
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch:{ all -> 0x02cb }
            goto L_0x02d6
        L_0x02cb:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x02d4
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x02d4:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x02d5:
            r4 = r2
        L_0x02d6:
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x12f4 }
            if (r5 == 0) goto L_0x03e4
            int r4 = android.view.View.combineMeasuredStates(r8, r8)     // Catch:{ all -> 0x03da }
            int r4 = 49 - r4
            float r5 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x03da }
            r12 = 0
            int r5 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            int r5 = r5 + 11088
            int r12 = android.view.KeyEvent.keyCodeFromString(r2)     // Catch:{ all -> 0x03da }
            char r12 = (char) r12     // Catch:{ all -> 0x03da }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r12)     // Catch:{ all -> 0x03da }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x03da }
            java.lang.reflect.Method r4 = r4.getMethod(r13, r7)     // Catch:{ all -> 0x03da }
            java.lang.Object r4 = r4.invoke(r7, r7)     // Catch:{ all -> 0x03da }
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x03d0 }
            r5[r8] = r4     // Catch:{ all -> 0x03d0 }
            long r14 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x03d0 }
            r17 = 0
            int r4 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r4 = r4 + 61
            int r12 = android.graphics.Color.red(r8)     // Catch:{ all -> 0x03d0 }
            int r12 = r12 + 11027
            int r14 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x03d0 }
            int r14 = r14 >> 8
            int r14 = 30574 - r14
            char r14 = (char) r14     // Catch:{ all -> 0x03d0 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r12, r14)     // Catch:{ all -> 0x03d0 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x03d0 }
            java.lang.String r12 = "DependenciesNotFoundException"
            java.lang.Class[] r14 = new java.lang.Class[r6]     // Catch:{ all -> 0x03d0 }
            java.lang.Class<android.content.Context> r15 = android.content.Context.class
            r14[r8] = r15     // Catch:{ all -> 0x03d0 }
            java.lang.reflect.Method r4 = r4.getMethod(r12, r14)     // Catch:{ all -> 0x03d0 }
            java.lang.Object r4 = r4.invoke(r7, r5)     // Catch:{ all -> 0x03d0 }
            int r5 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ Exception -> 0x12f4 }
            int r5 = r5 >> 16
            int r5 = 43 - r5
            r12 = 48
            int r14 = android.text.TextUtils.indexOf(r2, r12, r8)     // Catch:{ Exception -> 0x12f4 }
            int r12 = 845 - r14
            float r14 = android.util.TypedValue.complexToFloat(r8)     // Catch:{ Exception -> 0x12f4 }
            r15 = 0
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            int r14 = 18748 - r14
            char r14 = (char) r14     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r12, r14)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r12 = "getCode"
            java.lang.reflect.Field r5 = r5.getField(r12)     // Catch:{ Exception -> 0x12f4 }
            r5.set(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r5 = "Got DNS servers info by DhcpInfo: "
            r4.<init>(r5)     // Catch:{ Exception -> 0x12f4 }
            long r14 = android.widget.ExpandableListView.getPackedPositionForChild(r8, r8)     // Catch:{ Exception -> 0x12f4 }
            r17 = 0
            int r5 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r5 = 42 - r5
            float r12 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ Exception -> 0x12f4 }
            r14 = 0
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            int r12 = r12 + 845
            int r14 = android.view.View.combineMeasuredStates(r8, r8)     // Catch:{ Exception -> 0x12f4 }
            int r14 = 18748 - r14
            char r14 = (char) r14     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r12, r14)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r12 = "getCode"
            java.lang.reflect.Field r5 = r5.getField(r12)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = r5.get(r3)     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x12f4 }
            r4.append(r5)     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x03c6 }
            r5[r8] = r4     // Catch:{ all -> 0x03c6 }
            int r4 = android.os.Process.myPid()     // Catch:{ all -> 0x03c6 }
            int r4 = r4 >> 22
            int r4 = r4 + 41
            r14 = 0
            int r12 = android.widget.ExpandableListView.getPackedPositionType(r14)     // Catch:{ all -> 0x03c6 }
            int r12 = 10024 - r12
            int r14 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x03c6 }
            int r14 = r14 >> 8
            int r14 = 12278 - r14
            char r14 = (char) r14     // Catch:{ all -> 0x03c6 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r12, r14)     // Catch:{ all -> 0x03c6 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x03c6 }
            java.lang.Class[] r12 = new java.lang.Class[r6]     // Catch:{ all -> 0x03c6 }
            java.lang.Class<java.lang.String> r14 = java.lang.String.class
            r12[r8] = r14     // Catch:{ all -> 0x03c6 }
            java.lang.reflect.Method r4 = r4.getMethod(r1, r12)     // Catch:{ all -> 0x03c6 }
            r4.invoke(r7, r5)     // Catch:{ all -> 0x03c6 }
            goto L_0x048e
        L_0x03c6:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x03cf
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x03cf:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x03d0:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x03d9
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x03d9:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x03da:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x03e3
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x03e3:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x03e4:
            long r14 = android.os.Process.getElapsedCpuTime()     // Catch:{ Exception -> 0x12f4 }
            r17 = 0
            int r5 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r5 = r5 + 42
            int r12 = android.text.TextUtils.getOffsetAfter(r2, r8)     // Catch:{ Exception -> 0x12f4 }
            int r12 = 846 - r12
            int r14 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ Exception -> 0x12f4 }
            int r14 = r14 >> 16
            int r14 = 18748 - r14
            char r14 = (char) r14     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r12, r14)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r12 = "getCode"
            java.lang.reflect.Field r5 = r5.getField(r12)     // Catch:{ Exception -> 0x12f4 }
            r5.set(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r5 = "Got DNS servers info by ConnectivityManager: "
            r4.<init>(r5)     // Catch:{ Exception -> 0x12f4 }
            r5 = 48
            int r12 = android.text.TextUtils.lastIndexOf(r2, r5)     // Catch:{ Exception -> 0x12f4 }
            int r5 = 42 - r12
            int r12 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ Exception -> 0x12f4 }
            int r12 = r12 >> 16
            int r12 = r12 + 846
            long r14 = android.widget.ExpandableListView.getPackedPositionForChild(r8, r8)     // Catch:{ Exception -> 0x12f4 }
            r17 = 0
            int r7 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r7 = r7 + 18749
            char r7 = (char) r7     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r12, r7)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r7 = "getCode"
            java.lang.reflect.Field r5 = r5.getField(r7)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = r5.get(r3)     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x12f4 }
            r4.append(r5)     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x047a }
            r5[r8] = r4     // Catch:{ all -> 0x047a }
            int r4 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x047a }
            int r4 = r4 >> 16
            int r4 = 41 - r4
            float r7 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x047a }
            r12 = 0
            int r7 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            int r7 = r7 + 10024
            float r14 = android.util.TypedValue.complexToFraction(r8, r12, r12)     // Catch:{ all -> 0x047a }
            int r14 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            int r12 = 12278 - r14
            char r12 = (char) r12     // Catch:{ all -> 0x047a }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r7, r12)     // Catch:{ all -> 0x047a }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x047a }
            java.lang.Class[] r7 = new java.lang.Class[r6]     // Catch:{ all -> 0x047a }
            java.lang.Class<java.lang.String> r12 = java.lang.String.class
            r7[r8] = r12     // Catch:{ all -> 0x047a }
            java.lang.reflect.Method r4 = r4.getMethod(r1, r7)     // Catch:{ all -> 0x047a }
            r7 = 0
            r4.invoke(r7, r5)     // Catch:{ all -> 0x047a }
            goto L_0x048e
        L_0x047a:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0483
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0483:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0484:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x048d
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x048d:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x048e:
            float r4 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x12a4 }
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            int r4 = r4 + 61
            float r7 = android.graphics.PointF.length(r5, r5)     // Catch:{ all -> 0x12a4 }
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            int r7 = r7 + 11027
            r5 = 48
            int r12 = android.text.TextUtils.indexOf(r2, r5)     // Catch:{ all -> 0x12a4 }
            int r12 = r12 + 30575
            char r5 = (char) r12     // Catch:{ all -> 0x12a4 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r7, r5)     // Catch:{ all -> 0x12a4 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x12a4 }
            java.lang.String r5 = "CustomFields"
            r7 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x12a4 }
            java.lang.Object r4 = r4.invoke(r7, r7)     // Catch:{ all -> 0x12a4 }
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x129a }
            r5[r8] = r4     // Catch:{ all -> 0x129a }
            long r14 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x129a }
            r20 = -1
            int r4 = (r14 > r20 ? 1 : (r14 == r20 ? 0 : -1))
            int r4 = 43 - r4
            int r7 = android.view.KeyEvent.getDeadChar(r8, r8)     // Catch:{ all -> 0x129a }
            int r7 = 11138 - r7
            r12 = 61398(0xefd6, float:8.6037E-41)
            r14 = 48
            int r15 = android.text.TextUtils.lastIndexOf(r2, r14)     // Catch:{ all -> 0x129a }
            int r15 = r15 + r12
            char r12 = (char) r15     // Catch:{ all -> 0x129a }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r7, r12)     // Catch:{ all -> 0x129a }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x129a }
            java.lang.Class[] r7 = new java.lang.Class[r6]     // Catch:{ all -> 0x129a }
            java.lang.Class<java.util.List> r12 = java.util.List.class
            r7[r8] = r12     // Catch:{ all -> 0x129a }
            java.lang.reflect.Method r4 = r4.getMethod(r1, r7)     // Catch:{ all -> 0x129a }
            r7 = 0
            java.lang.Object r4 = r4.invoke(r7, r5)     // Catch:{ all -> 0x129a }
            int r5 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ Exception -> 0x12f4 }
            int r5 = r5 >> 8
            int r5 = r5 + 43
            float r7 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ Exception -> 0x12f4 }
            r12 = 0
            int r7 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            int r7 = 847 - r7
            int r12 = android.graphics.Color.alpha(r8)     // Catch:{ Exception -> 0x12f4 }
            int r12 = 18748 - r12
            char r12 = (char) r12     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.reflect.Field r5 = r5.getField(r1)     // Catch:{ Exception -> 0x12f4 }
            r5.set(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            int r4 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x1290 }
            byte r4 = (byte) r4     // Catch:{ all -> 0x1290 }
            int r4 = 61 - r4
            int r5 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x1290 }
            int r5 = r5 >> 16
            int r5 = r5 + 11027
            int r7 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x1290 }
            int r7 = r7 >> 16
            int r7 = 30574 - r7
            char r7 = (char) r7     // Catch:{ all -> 0x1290 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x1290 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x1290 }
            java.lang.String r5 = "DisabledBluetoothException"
            r7 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x1290 }
            java.lang.Object r4 = r4.invoke(r7, r7)     // Catch:{ all -> 0x1290 }
            int r5 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ Exception -> 0x12f4 }
            int r5 = r5 >> 16
            int r5 = 43 - r5
            int r7 = android.graphics.Color.alpha(r8)     // Catch:{ Exception -> 0x12f4 }
            int r7 = 846 - r7
            int r12 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ Exception -> 0x12f4 }
            int r12 = r12 >> 16
            int r12 = r12 + 18748
            char r12 = (char) r12     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r7 = "CustomFields"
            java.lang.reflect.Field r5 = r5.getField(r7)     // Catch:{ Exception -> 0x12f4 }
            r5.set(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            float r4 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x1286 }
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            int r4 = 43 - r4
            int r5 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x1286 }
            int r5 = r5 >> 16
            int r5 = r5 + 684
            int r7 = android.view.View.MeasureSpec.getSize(r8)     // Catch:{ all -> 0x1286 }
            char r7 = (char) r7     // Catch:{ all -> 0x1286 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x1286 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x1286 }
            java.lang.String r5 = "invalidateUserSession"
            r7 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x1286 }
            java.lang.Object r4 = r4.invoke(r10, r7)     // Catch:{ all -> 0x1286 }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ all -> 0x1286 }
            int r4 = r4.intValue()     // Catch:{ all -> 0x1286 }
            if (r4 <= 0) goto L_0x0630
            int r5 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0626 }
            int r5 = r5 >> 24
            int r5 = r5 + 49
            r7 = 16788305(0x1002b51, float:2.3540965E-38)
            int r12 = android.graphics.Color.rgb(r8, r8, r8)     // Catch:{ all -> 0x0626 }
            int r12 = r12 + r7
            int r7 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0626 }
            int r7 = r7 >> 16
            char r7 = (char) r7     // Catch:{ all -> 0x0626 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r12, r7)     // Catch:{ all -> 0x0626 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0626 }
            r7 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r13, r7)     // Catch:{ all -> 0x0626 }
            java.lang.Object r5 = r5.invoke(r7, r7)     // Catch:{ all -> 0x0626 }
            r7 = 2
            java.lang.Object[] r12 = new java.lang.Object[r7]     // Catch:{ all -> 0x061c }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x061c }
            r12[r6] = r4     // Catch:{ all -> 0x061c }
            r12[r8] = r5     // Catch:{ all -> 0x061c }
            int r4 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x061c }
            int r4 = r4 >> 16
            int r4 = r4 + 62
            int r5 = android.os.Process.myPid()     // Catch:{ all -> 0x061c }
            int r5 = r5 >> 22
            int r5 = 11027 - r5
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r8)     // Catch:{ all -> 0x061c }
            int r7 = 30574 - r7
            char r7 = (char) r7     // Catch:{ all -> 0x061c }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x061c }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x061c }
            java.lang.String r5 = "valueOf"
            r7 = 2
            java.lang.Class[] r14 = new java.lang.Class[r7]     // Catch:{ all -> 0x061c }
            java.lang.Class<android.content.Context> r7 = android.content.Context.class
            r14[r8] = r7     // Catch:{ all -> 0x061c }
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ all -> 0x061c }
            r14[r6] = r7     // Catch:{ all -> 0x061c }
            java.lang.reflect.Method r4 = r4.getMethod(r5, r14)     // Catch:{ all -> 0x061c }
            r5 = 0
            java.lang.Object r4 = r4.invoke(r5, r12)     // Catch:{ all -> 0x061c }
            int r5 = android.os.Process.myPid()     // Catch:{ Exception -> 0x12f4 }
            int r5 = r5 >> 22
            int r5 = 43 - r5
            r7 = 0
            float r12 = android.graphics.PointF.length(r7, r7)     // Catch:{ Exception -> 0x12f4 }
            int r12 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            int r12 = r12 + 846
            int r7 = android.graphics.Color.green(r8)     // Catch:{ Exception -> 0x12f4 }
            int r7 = 18748 - r7
            char r7 = (char) r7     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r12, r7)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r7 = "getMessage"
            java.lang.reflect.Field r5 = r5.getField(r7)     // Catch:{ Exception -> 0x12f4 }
            r5.set(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            goto L_0x0630
        L_0x061c:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0625
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0625:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0626:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x062f
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x062f:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0630:
            int r4 = android.graphics.Color.alpha(r8)     // Catch:{ all -> 0x127c }
            int r4 = 42 - r4
            int r5 = android.text.TextUtils.getOffsetAfter(r2, r8)     // Catch:{ all -> 0x127c }
            int r5 = r5 + 684
            int r7 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x127c }
            int r7 = r7 >> 16
            char r7 = (char) r7     // Catch:{ all -> 0x127c }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x127c }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x127c }
            java.lang.String r5 = "setUserSessionID"
            r7 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x127c }
            java.lang.Object r4 = r4.invoke(r10, r7)     // Catch:{ all -> 0x127c }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x127c }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x127c }
            if (r4 == 0) goto L_0x0715
            java.util.Enumeration r4 = java.net.NetworkInterface.getNetworkInterfaces()     // Catch:{ Exception -> 0x12f4 }
            java.util.ArrayList r4 = java.util.Collections.list(r4)     // Catch:{ Exception -> 0x12f4 }
            int r5 = android.view.View.MeasureSpec.getMode(r8)     // Catch:{ Exception -> 0x12f4 }
            int r5 = r5 + 43
            r7 = 48
            int r12 = android.text.TextUtils.lastIndexOf(r2, r7)     // Catch:{ Exception -> 0x12f4 }
            int r12 = r12 + 847
            int r7 = android.graphics.Color.blue(r8)     // Catch:{ Exception -> 0x12f4 }
            int r7 = r7 + 18748
            char r7 = (char) r7     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r12, r7)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r7 = "ClientDeviceConfigListenerNotFoundException"
            java.lang.reflect.Field r5 = r5.getField(r7)     // Catch:{ Exception -> 0x12f4 }
            r5.set(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            int r4 = android.graphics.Color.blue(r8)     // Catch:{ all -> 0x070b }
            int r4 = r4 + 49
            int r5 = android.graphics.ImageFormat.getBitsPerPixel(r8)     // Catch:{ all -> 0x070b }
            int r5 = 11088 - r5
            int r7 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x070b }
            int r7 = r7 >> 16
            char r7 = (char) r7     // Catch:{ all -> 0x070b }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x070b }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x070b }
            r5 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r13, r5)     // Catch:{ all -> 0x070b }
            java.lang.Object r4 = r4.invoke(r5, r5)     // Catch:{ all -> 0x070b }
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x0701 }
            r5[r8] = r4     // Catch:{ all -> 0x0701 }
            r4 = 48
            int r7 = android.text.TextUtils.indexOf(r2, r4)     // Catch:{ all -> 0x0701 }
            int r7 = r7 + 63
            int r4 = android.os.Process.myTid()     // Catch:{ all -> 0x0701 }
            int r4 = r4 >> 22
            int r4 = 11027 - r4
            int r12 = android.view.View.combineMeasuredStates(r8, r8)     // Catch:{ all -> 0x0701 }
            int r12 = 30574 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x0701 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r7, r4, r12)     // Catch:{ all -> 0x0701 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0701 }
            java.lang.Class[] r7 = new java.lang.Class[r6]     // Catch:{ all -> 0x0701 }
            java.lang.Class<android.content.Context> r12 = android.content.Context.class
            r7[r8] = r12     // Catch:{ all -> 0x0701 }
            java.lang.reflect.Method r4 = r4.getMethod(r1, r7)     // Catch:{ all -> 0x0701 }
            r7 = 0
            java.lang.Object r4 = r4.invoke(r7, r5)     // Catch:{ all -> 0x0701 }
            long r14 = android.os.Process.getElapsedCpuTime()     // Catch:{ Exception -> 0x12f4 }
            r17 = 0
            int r5 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r5 = 44 - r5
            int r7 = android.text.TextUtils.getOffsetAfter(r2, r8)     // Catch:{ Exception -> 0x12f4 }
            int r7 = r7 + 846
            int r12 = android.widget.ExpandableListView.getPackedPositionChild(r17)     // Catch:{ Exception -> 0x12f4 }
            int r12 = 18747 - r12
            char r12 = (char) r12     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r7 = "fromCode"
            java.lang.reflect.Field r5 = r5.getField(r7)     // Catch:{ Exception -> 0x12f4 }
            r5.set(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            goto L_0x0715
        L_0x0701:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x070a
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x070a:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x070b:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0714
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0714:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0715:
            int r4 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x1272 }
            int r4 = r4 >> 16
            int r4 = r4 + 58
            r14 = 0
            int r5 = android.widget.ExpandableListView.getPackedPositionType(r14)     // Catch:{ all -> 0x1272 }
            int r5 = 10682 - r5
            int r7 = android.graphics.Color.blue(r8)     // Catch:{ all -> 0x1272 }
            char r7 = (char) r7     // Catch:{ all -> 0x1272 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x1272 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x1272 }
            java.lang.String r5 = "BuildConfig"
            r7 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x1272 }
            java.lang.Object r4 = r4.invoke(r7, r7)     // Catch:{ all -> 0x1272 }
            r5 = 48
            char r7 = android.text.AndroidCharacter.getMirror(r5)     // Catch:{ Exception -> 0x12f4 }
            int r5 = 91 - r7
            int r7 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ Exception -> 0x12f4 }
            int r7 = r7 >> 16
            int r7 = r7 + 846
            int r12 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ Exception -> 0x12f4 }
            int r12 = r12 >> 16
            int r12 = r12 + 18748
            char r12 = (char) r12     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r7 = "clear"
            java.lang.reflect.Field r5 = r5.getField(r7)     // Catch:{ Exception -> 0x12f4 }
            r5.set(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            float r4 = android.util.TypedValue.complexToFloat(r8)     // Catch:{ all -> 0x1268 }
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            int r4 = r4 + 42
            int r5 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x1268 }
            int r5 = r5 >> 16
            int r5 = 684 - r5
            int r7 = android.view.View.combineMeasuredStates(r8, r8)     // Catch:{ all -> 0x1268 }
            char r7 = (char) r7     // Catch:{ all -> 0x1268 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x1268 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x1268 }
            java.lang.String r5 = "ErrorMessages"
            r7 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x1268 }
            java.lang.Object r4 = r4.invoke(r10, r7)     // Catch:{ all -> 0x1268 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x1268 }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x1268 }
            if (r4 == 0) goto L_0x0822
            int r4 = android.text.TextUtils.getOffsetAfter(r2, r8)     // Catch:{ all -> 0x0818 }
            int r4 = r4 + 49
            int r5 = android.text.TextUtils.getOffsetBefore(r2, r8)     // Catch:{ all -> 0x0818 }
            int r5 = r5 + 11089
            int r7 = android.text.TextUtils.indexOf(r2, r2, r8)     // Catch:{ all -> 0x0818 }
            char r7 = (char) r7     // Catch:{ all -> 0x0818 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x0818 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0818 }
            r5 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r13, r5)     // Catch:{ all -> 0x0818 }
            java.lang.Object r4 = r4.invoke(r5, r5)     // Catch:{ all -> 0x0818 }
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x080e }
            r5[r8] = r4     // Catch:{ all -> 0x080e }
            int r4 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x080e }
            int r4 = r4 >> 16
            int r4 = 62 - r4
            int r7 = android.text.TextUtils.getOffsetAfter(r2, r8)     // Catch:{ all -> 0x080e }
            int r7 = r7 + 11027
            int r12 = android.graphics.ImageFormat.getBitsPerPixel(r8)     // Catch:{ all -> 0x080e }
            int r12 = 30573 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x080e }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r7, r12)     // Catch:{ all -> 0x080e }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x080e }
            java.lang.String r7 = "setData"
            java.lang.Class[] r12 = new java.lang.Class[r6]     // Catch:{ all -> 0x080e }
            java.lang.Class<android.content.Context> r14 = android.content.Context.class
            r12[r8] = r14     // Catch:{ all -> 0x080e }
            java.lang.reflect.Method r4 = r4.getMethod(r7, r12)     // Catch:{ all -> 0x080e }
            r7 = 0
            java.lang.Object r4 = r4.invoke(r7, r5)     // Catch:{ all -> 0x080e }
            long r14 = android.widget.ExpandableListView.getPackedPositionForChild(r8, r8)     // Catch:{ Exception -> 0x12f4 }
            r17 = 0
            int r5 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r5 = r5 + 44
            int r7 = android.os.Process.myPid()     // Catch:{ Exception -> 0x12f4 }
            int r7 = r7 >> 22
            int r7 = r7 + 846
            r12 = 0
            float r14 = android.util.TypedValue.complexToFraction(r8, r12, r12)     // Catch:{ Exception -> 0x12f4 }
            int r14 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            int r14 = r14 + 18748
            char r12 = (char) r14     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r7 = "keySet"
            java.lang.reflect.Field r5 = r5.getField(r7)     // Catch:{ Exception -> 0x12f4 }
            r5.set(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            goto L_0x0822
        L_0x080e:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0817
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0817:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0818:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0821
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0821:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0822:
            float r4 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x125e }
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            int r4 = r4 + 41
            long r14 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x125e }
            r17 = 0
            int r5 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r5 = 685 - r5
            r7 = 48
            char r12 = android.text.AndroidCharacter.getMirror(r7)     // Catch:{ all -> 0x125e }
            int r14 = 48 - r12
            char r7 = (char) r14     // Catch:{ all -> 0x125e }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x125e }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x125e }
            java.lang.String r5 = "Worker$Result$Success"
            r7 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x125e }
            java.lang.Object r4 = r4.invoke(r10, r7)     // Catch:{ all -> 0x125e }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x125e }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x125e }
            if (r4 == 0) goto L_0x08b0
            int r4 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x08a6 }
            int r4 = r4 >> 16
            int r4 = r4 + 62
            int r5 = android.text.TextUtils.indexOf(r2, r2, r8)     // Catch:{ all -> 0x08a6 }
            int r5 = 11027 - r5
            int r7 = android.graphics.Color.blue(r8)     // Catch:{ all -> 0x08a6 }
            int r7 = r7 + 30574
            char r7 = (char) r7     // Catch:{ all -> 0x08a6 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x08a6 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x08a6 }
            java.lang.String r5 = "isLocationServicesEnabled"
            r7 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x08a6 }
            java.lang.Object r4 = r4.invoke(r7, r7)     // Catch:{ all -> 0x08a6 }
            int r5 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ Exception -> 0x12f4 }
            int r5 = r5 >> 16
            int r5 = r5 + 43
            long r14 = android.os.Process.getElapsedCpuTime()     // Catch:{ Exception -> 0x12f4 }
            r17 = 0
            int r7 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r7 = r7 + 845
            int r12 = android.os.Process.getGidForName(r2)     // Catch:{ Exception -> 0x12f4 }
            int r12 = 18747 - r12
            char r12 = (char) r12     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r7 = "DisabledBluetoothException"
            java.lang.reflect.Field r5 = r5.getField(r7)     // Catch:{ Exception -> 0x12f4 }
            r5.set(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            goto L_0x08b0
        L_0x08a6:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x08af
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x08af:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x08b0:
            r3 = 48
            int r4 = android.text.TextUtils.lastIndexOf(r2, r3, r8, r8)     // Catch:{ all -> 0x1254 }
            int r3 = 29 - r4
            int r4 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x1254 }
            int r4 = r4 >> 16
            int r4 = r4 + 726
            long r14 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x1254 }
            r17 = 0
            int r5 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r5 = r5 + -1
            char r5 = (char) r5     // Catch:{ all -> 0x1254 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r4, r5)     // Catch:{ all -> 0x1254 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x1254 }
            java.lang.String r4 = "getCustomFields"
            r5 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r4, r5)     // Catch:{ all -> 0x1254 }
            java.lang.Object r3 = r3.invoke(r9, r5)     // Catch:{ all -> 0x1254 }
            java.lang.String r4 = "Start collecting fingerprint data"
            r5 = 2
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x124a }
            r7[r6] = r4     // Catch:{ all -> 0x124a }
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x124a }
            r7[r8] = r4     // Catch:{ all -> 0x124a }
            int r5 = android.view.Gravity.getAbsoluteGravity(r8, r8)     // Catch:{ all -> 0x124a }
            int r5 = r5 + 41
            int r9 = android.view.View.resolveSize(r8, r8)     // Catch:{ all -> 0x124a }
            int r9 = r9 + 10024
            int r12 = android.view.View.resolveSizeAndState(r8, r8, r8)     // Catch:{ all -> 0x124a }
            int r12 = r12 + 12278
            char r12 = (char) r12     // Catch:{ all -> 0x124a }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r9, r12)     // Catch:{ all -> 0x124a }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x124a }
            r9 = 2
            java.lang.Class[] r12 = new java.lang.Class[r9]     // Catch:{ all -> 0x124a }
            java.lang.Class r9 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x124a }
            r12[r8] = r9     // Catch:{ all -> 0x124a }
            java.lang.Class<java.lang.String> r14 = java.lang.String.class
            r12[r6] = r14     // Catch:{ all -> 0x124a }
            java.lang.reflect.Method r5 = r5.getMethod(r13, r12)     // Catch:{ all -> 0x124a }
            r12 = 0
            r5.invoke(r12, r7)     // Catch:{ all -> 0x124a }
            r5 = 48
            int r7 = android.text.TextUtils.lastIndexOf(r2, r5, r8, r8)     // Catch:{ all -> 0x1240 }
            int r5 = 41 - r7
            int r7 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x1240 }
            int r7 = r7 >> 16
            int r7 = r7 + 684
            int r12 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x1240 }
            int r12 = r12 >> 24
            char r12 = (char) r12     // Catch:{ all -> 0x1240 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ all -> 0x1240 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x1240 }
            java.lang.String r7 = "getId"
            r12 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r7, r12)     // Catch:{ all -> 0x1240 }
            java.lang.Object r5 = r5.invoke(r10, r12)     // Catch:{ all -> 0x1240 }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x1240 }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x1240 }
            if (r5 == 0) goto L_0x09c0
            r5 = 48
            int r7 = android.text.TextUtils.indexOf(r2, r5)     // Catch:{ Exception -> 0x12f4 }
            int r5 = 47 - r7
            long r14 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x12f4 }
            r17 = 0
            int r7 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r7 = r7 + 797
            int r12 = android.view.KeyEvent.getDeadChar(r8, r8)     // Catch:{ Exception -> 0x12f4 }
            char r12 = (char) r12     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r7 = "getMessage"
            java.lang.reflect.Field r5 = r5.getField(r7)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = r5.get(r3)     // Catch:{ Exception -> 0x12f4 }
            if (r5 != 0) goto L_0x09c0
            int r5 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x09b6 }
            int r5 = r5 >> 16
            int r5 = 29 - r5
            int r7 = android.view.View.getDefaultSize(r8, r8)     // Catch:{ all -> 0x09b6 }
            int r7 = r7 + 2906
            r12 = 0
            float r14 = android.graphics.PointF.length(r12, r12)     // Catch:{ all -> 0x09b6 }
            int r14 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            char r12 = (char) r14     // Catch:{ all -> 0x09b6 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ all -> 0x09b6 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x09b6 }
            java.lang.String r7 = "BuildConfig"
            r12 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r7, r12)     // Catch:{ all -> 0x09b6 }
            java.lang.Object r5 = r5.invoke(r12, r12)     // Catch:{ all -> 0x09b6 }
            int r7 = android.text.TextUtils.indexOf(r2, r2)     // Catch:{ Exception -> 0x12f4 }
            r12 = 48
            int r14 = 48 - r7
            int r7 = android.text.TextUtils.indexOf(r2, r12)     // Catch:{ Exception -> 0x12f4 }
            int r7 = r7 + 799
            int r12 = android.view.Gravity.getAbsoluteGravity(r8, r8)     // Catch:{ Exception -> 0x12f4 }
            char r12 = (char) r12     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r14, r7, r12)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r12 = "getMessage"
            java.lang.reflect.Field r7 = r7.getField(r12)     // Catch:{ Exception -> 0x12f4 }
            r7.set(r3, r5)     // Catch:{ Exception -> 0x12f4 }
            goto L_0x09c0
        L_0x09b6:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x09bf
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x09bf:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x09c0:
            int r5 = android.view.KeyEvent.getDeadChar(r8, r8)     // Catch:{ all -> 0x1236 }
            int r5 = r5 + 42
            int r7 = android.text.TextUtils.getCapsMode(r2, r8, r8)     // Catch:{ all -> 0x1236 }
            int r7 = r7 + 684
            int r12 = android.text.TextUtils.indexOf(r2, r2, r8)     // Catch:{ all -> 0x1236 }
            char r12 = (char) r12     // Catch:{ all -> 0x1236 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ all -> 0x1236 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x1236 }
            java.lang.String r7 = "getRunAttemptCount"
            r12 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r7, r12)     // Catch:{ all -> 0x1236 }
            java.lang.Object r5 = r5.invoke(r10, r12)     // Catch:{ all -> 0x1236 }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x1236 }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x1236 }
            if (r5 == 0) goto L_0x0a79
            int r5 = android.view.View.resolveSize(r8, r8)     // Catch:{ all -> 0x0a6f }
            int r5 = 49 - r5
            long r14 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0a6f }
            r17 = 0
            int r7 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r7 = 11090 - r7
            int r12 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r8)     // Catch:{ all -> 0x0a6f }
            char r12 = (char) r12     // Catch:{ all -> 0x0a6f }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ all -> 0x0a6f }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0a6f }
            r7 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r13, r7)     // Catch:{ all -> 0x0a6f }
            java.lang.Object r5 = r5.invoke(r7, r7)     // Catch:{ all -> 0x0a6f }
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x0a65 }
            r7[r8] = r5     // Catch:{ all -> 0x0a65 }
            int r5 = android.view.View.resolveSize(r8, r8)     // Catch:{ all -> 0x0a65 }
            int r5 = 32 - r5
            int r12 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0a65 }
            byte r12 = (byte) r12     // Catch:{ all -> 0x0a65 }
            int r12 = r12 + 1841
            float r14 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0a65 }
            r15 = 0
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            int r14 = 1 - r14
            char r14 = (char) r14     // Catch:{ all -> 0x0a65 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r12, r14)     // Catch:{ all -> 0x0a65 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0a65 }
            java.lang.String r12 = "getCode"
            java.lang.Class[] r14 = new java.lang.Class[r6]     // Catch:{ all -> 0x0a65 }
            java.lang.Class<android.content.Context> r15 = android.content.Context.class
            r14[r8] = r15     // Catch:{ all -> 0x0a65 }
            java.lang.reflect.Method r5 = r5.getMethod(r12, r14)     // Catch:{ all -> 0x0a65 }
            r12 = 0
            java.lang.Object r5 = r5.invoke(r12, r7)     // Catch:{ all -> 0x0a65 }
            int r7 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ Exception -> 0x12f4 }
            int r7 = r7 >> 16
            r12 = 48
            int r14 = 48 - r7
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r8)     // Catch:{ Exception -> 0x12f4 }
            int r7 = 798 - r7
            int r12 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ Exception -> 0x12f4 }
            int r12 = r12 >> 16
            char r12 = (char) r12     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r14, r7, r12)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ Exception -> 0x12f4 }
            java.lang.reflect.Field r7 = r7.getField(r1)     // Catch:{ Exception -> 0x12f4 }
            r7.set(r3, r5)     // Catch:{ Exception -> 0x12f4 }
            goto L_0x0a79
        L_0x0a65:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0a6e
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0a6e:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0a6f:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0a78
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0a78:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0a79:
            long r14 = android.widget.ExpandableListView.getPackedPositionForChild(r8, r8)     // Catch:{ all -> 0x122c }
            r17 = 0
            int r5 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r5 = r5 + 43
            int r7 = android.os.Process.getThreadPriority(r8)     // Catch:{ all -> 0x122c }
            int r7 = r7 + 20
            int r7 = r7 >> 6
            int r7 = r7 + 684
            int r12 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x122c }
            int r12 = r12 >> 16
            char r12 = (char) r12     // Catch:{ all -> 0x122c }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ all -> 0x122c }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x122c }
            java.lang.String r7 = "Worker$Result"
            r12 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r7, r12)     // Catch:{ all -> 0x122c }
            java.lang.Object r5 = r5.invoke(r10, r12)     // Catch:{ all -> 0x122c }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x122c }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x122c }
            if (r5 == 0) goto L_0x0b35
            int r5 = android.view.View.MeasureSpec.getMode(r8)     // Catch:{ all -> 0x0b2b }
            int r5 = 49 - r5
            float r7 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0b2b }
            r12 = 0
            int r7 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            int r7 = 11089 - r7
            int r12 = android.graphics.Color.argb(r8, r8, r8, r8)     // Catch:{ all -> 0x0b2b }
            char r12 = (char) r12     // Catch:{ all -> 0x0b2b }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ all -> 0x0b2b }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0b2b }
            r7 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r13, r7)     // Catch:{ all -> 0x0b2b }
            java.lang.Object r5 = r5.invoke(r7, r7)     // Catch:{ all -> 0x0b2b }
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x0b21 }
            r7[r8] = r5     // Catch:{ all -> 0x0b21 }
            int r5 = android.view.KeyEvent.keyCodeFromString(r2)     // Catch:{ all -> 0x0b21 }
            int r5 = r5 + 37
            int r12 = android.graphics.Color.blue(r8)     // Catch:{ all -> 0x0b21 }
            int r12 = r12 + 1620
            int r14 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0b21 }
            int r14 = r14 >> 24
            char r14 = (char) r14     // Catch:{ all -> 0x0b21 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r12, r14)     // Catch:{ all -> 0x0b21 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0b21 }
            java.lang.String r12 = "valueOf"
            java.lang.Class[] r14 = new java.lang.Class[r6]     // Catch:{ all -> 0x0b21 }
            java.lang.Class<android.content.Context> r15 = android.content.Context.class
            r14[r8] = r15     // Catch:{ all -> 0x0b21 }
            java.lang.reflect.Method r5 = r5.getMethod(r12, r14)     // Catch:{ all -> 0x0b21 }
            r12 = 0
            java.lang.Object r5 = r5.invoke(r12, r7)     // Catch:{ all -> 0x0b21 }
            r7 = 48
            int r12 = android.text.TextUtils.lastIndexOf(r2, r7, r8, r8)     // Catch:{ Exception -> 0x12f4 }
            int r7 = 47 - r12
            int r12 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ Exception -> 0x12f4 }
            int r12 = r12 >> 8
            int r12 = r12 + 798
            int r14 = android.view.Gravity.getAbsoluteGravity(r8, r8)     // Catch:{ Exception -> 0x12f4 }
            char r14 = (char) r14     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r7, r12, r14)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ Exception -> 0x12f4 }
            java.lang.reflect.Field r7 = r7.getField(r13)     // Catch:{ Exception -> 0x12f4 }
            r7.set(r3, r5)     // Catch:{ Exception -> 0x12f4 }
            goto L_0x0b35
        L_0x0b21:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0b2a
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0b2a:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0b2b:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0b34
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0b34:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0b35:
            int r5 = android.os.Process.myPid()     // Catch:{ all -> 0x1222 }
            int r5 = r5 >> 22
            int r5 = 42 - r5
            int r7 = android.graphics.Color.green(r8)     // Catch:{ all -> 0x1222 }
            int r7 = r7 + 684
            int r12 = android.view.View.MeasureSpec.getMode(r8)     // Catch:{ all -> 0x1222 }
            char r12 = (char) r12     // Catch:{ all -> 0x1222 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ all -> 0x1222 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x1222 }
            java.lang.String r7 = "getOutputData"
            r12 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r7, r12)     // Catch:{ all -> 0x1222 }
            java.lang.Object r5 = r5.invoke(r10, r12)     // Catch:{ all -> 0x1222 }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x1222 }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x1222 }
            if (r5 == 0) goto L_0x0c31
            long r14 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0c27 }
            r17 = 0
            int r5 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r5 = r5 + 63
            int r7 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0c27 }
            int r7 = r7 >> 16
            int r7 = 10065 - r7
            int r12 = android.view.View.combineMeasuredStates(r8, r8)     // Catch:{ all -> 0x0c27 }
            int r12 = 14514 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x0c27 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ all -> 0x0c27 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0c27 }
            r7 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r13, r7)     // Catch:{ all -> 0x0c27 }
            java.lang.Object r5 = r5.invoke(r7, r7)     // Catch:{ all -> 0x0c27 }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x0c27 }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x0c27 }
            if (r5 == 0) goto L_0x0c31
            int r5 = android.graphics.Color.alpha(r8)     // Catch:{ all -> 0x0c1d }
            int r5 = 49 - r5
            r7 = -16766127(0xffffffffff002b51, float:-1.703661E38)
            int r12 = android.graphics.Color.rgb(r8, r8, r8)     // Catch:{ all -> 0x0c1d }
            int r7 = r7 - r12
            int r12 = android.view.MotionEvent.axisFromString(r2)     // Catch:{ all -> 0x0c1d }
            int r12 = -1 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x0c1d }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ all -> 0x0c1d }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0c1d }
            r7 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r13, r7)     // Catch:{ all -> 0x0c1d }
            java.lang.Object r5 = r5.invoke(r7, r7)     // Catch:{ all -> 0x0c1d }
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x0c13 }
            r7[r8] = r5     // Catch:{ all -> 0x0c13 }
            r5 = 48
            int r12 = android.text.TextUtils.indexOf(r2, r5, r8, r8)     // Catch:{ all -> 0x0c13 }
            int r12 = r12 + 32
            int r5 = android.os.Process.getThreadPriority(r8)     // Catch:{ all -> 0x0c13 }
            int r5 = r5 + 20
            int r5 = r5 >> 6
            int r5 = 2360 - r5
            r14 = 62288(0xf350, float:8.7284E-41)
            long r20 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0c13 }
            r17 = 0
            int r15 = (r20 > r17 ? 1 : (r20 == r17 ? 0 : -1))
            int r15 = r15 + r14
            char r14 = (char) r15     // Catch:{ all -> 0x0c13 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r12, r5, r14)     // Catch:{ all -> 0x0c13 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0c13 }
            java.lang.Class[] r12 = new java.lang.Class[r6]     // Catch:{ all -> 0x0c13 }
            java.lang.Class<android.content.Context> r14 = android.content.Context.class
            r12[r8] = r14     // Catch:{ all -> 0x0c13 }
            java.lang.reflect.Method r5 = r5.getMethod(r1, r12)     // Catch:{ all -> 0x0c13 }
            r12 = 0
            java.lang.Object r5 = r5.invoke(r12, r7)     // Catch:{ all -> 0x0c13 }
            int r7 = android.graphics.Color.green(r8)     // Catch:{ Exception -> 0x12f4 }
            r12 = 48
            int r14 = 48 - r7
            int r7 = android.text.TextUtils.lastIndexOf(r2, r12, r8, r8)     // Catch:{ Exception -> 0x12f4 }
            int r7 = r7 + 799
            r17 = 0
            int r12 = android.widget.ExpandableListView.getPackedPositionChild(r17)     // Catch:{ Exception -> 0x12f4 }
            int r12 = r12 + r6
            char r12 = (char) r12     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r14, r7, r12)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r12 = "valueOf"
            java.lang.reflect.Field r7 = r7.getField(r12)     // Catch:{ Exception -> 0x12f4 }
            r7.set(r3, r5)     // Catch:{ Exception -> 0x12f4 }
            goto L_0x0c31
        L_0x0c13:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0c1c
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0c1c:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0c1d:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0c26
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0c26:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0c27:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0c30
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0c30:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0c31:
            r5 = 48
            char r7 = android.text.AndroidCharacter.getMirror(r5)     // Catch:{ all -> 0x1218 }
            int r5 = 90 - r7
            long r14 = android.widget.ExpandableListView.getPackedPositionForChild(r8, r8)     // Catch:{ all -> 0x1218 }
            r17 = 0
            int r7 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r7 = 683 - r7
            long r14 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x1218 }
            int r12 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r12 = 1 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x1218 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ all -> 0x1218 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x1218 }
            java.lang.String r7 = "Worker$Result$Retry"
            r12 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r7, r12)     // Catch:{ all -> 0x1218 }
            java.lang.Object r5 = r5.invoke(r10, r12)     // Catch:{ all -> 0x1218 }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x1218 }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x1218 }
            if (r5 == 0) goto L_0x0cf7
            int r5 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0ced }
            int r5 = r5 >> 16
            int r5 = r5 + 49
            long r14 = android.widget.ExpandableListView.getPackedPositionForChild(r8, r8)     // Catch:{ all -> 0x0ced }
            r17 = 0
            int r7 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r7 = 11088 - r7
            int r12 = android.graphics.drawable.Drawable.resolveOpacity(r8, r8)     // Catch:{ all -> 0x0ced }
            char r12 = (char) r12     // Catch:{ all -> 0x0ced }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ all -> 0x0ced }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0ced }
            r7 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r13, r7)     // Catch:{ all -> 0x0ced }
            java.lang.Object r5 = r5.invoke(r7, r7)     // Catch:{ all -> 0x0ced }
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x0ce3 }
            r7[r8] = r5     // Catch:{ all -> 0x0ce3 }
            int r5 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0ce3 }
            int r5 = r5 >> 16
            int r5 = r5 + 37
            int r12 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0ce3 }
            int r12 = r12 >> 16
            int r12 = r12 + 2197
            r14 = 0
            float r15 = android.util.TypedValue.complexToFraction(r8, r14, r14)     // Catch:{ all -> 0x0ce3 }
            int r15 = (r15 > r14 ? 1 : (r15 == r14 ? 0 : -1))
            char r14 = (char) r15     // Catch:{ all -> 0x0ce3 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r12, r14)     // Catch:{ all -> 0x0ce3 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0ce3 }
            java.lang.Class[] r12 = new java.lang.Class[r6]     // Catch:{ all -> 0x0ce3 }
            java.lang.Class<android.content.Context> r14 = android.content.Context.class
            r12[r8] = r14     // Catch:{ all -> 0x0ce3 }
            java.lang.reflect.Method r5 = r5.getMethod(r13, r12)     // Catch:{ all -> 0x0ce3 }
            r12 = 0
            java.lang.Object r5 = r5.invoke(r12, r7)     // Catch:{ all -> 0x0ce3 }
            r7 = 48
            int r12 = android.text.TextUtils.lastIndexOf(r2, r7)     // Catch:{ Exception -> 0x12f4 }
            int r12 = r12 + 49
            int r7 = android.os.Process.myTid()     // Catch:{ Exception -> 0x12f4 }
            int r7 = r7 >> 22
            int r7 = 798 - r7
            int r14 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ Exception -> 0x12f4 }
            int r14 = r14 >> 16
            char r14 = (char) r14     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r12, r7, r14)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r12 = "getCode"
            java.lang.reflect.Field r7 = r7.getField(r12)     // Catch:{ Exception -> 0x12f4 }
            r7.set(r3, r5)     // Catch:{ Exception -> 0x12f4 }
            goto L_0x0cf7
        L_0x0ce3:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0cec
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0cec:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0ced:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0cf6
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0cf6:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0cf7:
            r5 = 0
            float r7 = android.util.TypedValue.complexToFraction(r8, r5, r5)     // Catch:{ all -> 0x120e }
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            int r7 = r7 + 42
            float r12 = android.util.TypedValue.complexToFraction(r8, r5, r5)     // Catch:{ all -> 0x120e }
            int r12 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            int r5 = 684 - r12
            int r12 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x120e }
            int r12 = r12 >> 16
            char r12 = (char) r12     // Catch:{ all -> 0x120e }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r7, r5, r12)     // Catch:{ all -> 0x120e }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x120e }
            java.lang.String r7 = "GeoComplyClientGeolocationCancellationListener"
            r12 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r7, r12)     // Catch:{ all -> 0x120e }
            java.lang.Object r5 = r5.invoke(r10, r12)     // Catch:{ all -> 0x120e }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x120e }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x120e }
            if (r5 == 0) goto L_0x0e91
            int r5 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0e87 }
            byte r5 = (byte) r5     // Catch:{ all -> 0x0e87 }
            int r5 = r5 + 43
            int r7 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0e87 }
            int r7 = r7 >> 24
            int r7 = r7 + 684
            int r12 = android.os.Process.getGidForName(r2)     // Catch:{ all -> 0x0e87 }
            int r12 = -1 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x0e87 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ all -> 0x0e87 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0e87 }
            java.lang.String r7 = "onGeolocationCancellationFinished"
            r12 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r7, r12)     // Catch:{ all -> 0x0e87 }
            java.lang.Object r5 = r5.invoke(r10, r12)     // Catch:{ all -> 0x0e87 }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x0e87 }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x0e87 }
            if (r5 == 0) goto L_0x0dee
            int r4 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0de4 }
            int r4 = r4 >> 16
            int r4 = 49 - r4
            int r5 = android.graphics.Color.alpha(r8)     // Catch:{ all -> 0x0de4 }
            int r5 = r5 + 11089
            int r7 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0de4 }
            int r7 = r7 >> 16
            char r7 = (char) r7     // Catch:{ all -> 0x0de4 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x0de4 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0de4 }
            r5 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r13, r5)     // Catch:{ all -> 0x0de4 }
            java.lang.Object r4 = r4.invoke(r5, r5)     // Catch:{ all -> 0x0de4 }
            r5 = 2
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x0dda }
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0dda }
            r7[r6] = r5     // Catch:{ all -> 0x0dda }
            r7[r8] = r4     // Catch:{ all -> 0x0dda }
            int r4 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0dda }
            int r4 = r4 >> 8
            int r4 = r4 + 28
            int r5 = android.text.TextUtils.indexOf(r2, r2, r8)     // Catch:{ all -> 0x0dda }
            int r5 = r5 + 1954
            r12 = 43762(0xaaf2, float:6.1324E-41)
            int r14 = android.text.TextUtils.indexOf(r2, r2)     // Catch:{ all -> 0x0dda }
            int r12 = r12 - r14
            char r12 = (char) r12     // Catch:{ all -> 0x0dda }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r12)     // Catch:{ all -> 0x0dda }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0dda }
            r5 = 2
            java.lang.Class[] r12 = new java.lang.Class[r5]     // Catch:{ all -> 0x0dda }
            java.lang.Class<android.content.Context> r5 = android.content.Context.class
            r12[r8] = r5     // Catch:{ all -> 0x0dda }
            r12[r6] = r9     // Catch:{ all -> 0x0dda }
            java.lang.reflect.Method r4 = r4.getMethod(r13, r12)     // Catch:{ all -> 0x0dda }
            r5 = 0
            java.lang.Object r4 = r4.invoke(r5, r7)     // Catch:{ all -> 0x0dda }
            r14 = 0
            int r5 = android.widget.ExpandableListView.getPackedPositionGroup(r14)     // Catch:{ Exception -> 0x12f4 }
            r7 = 48
            int r5 = r5 + r7
            int r12 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r8)     // Catch:{ Exception -> 0x12f4 }
            int r12 = r12 + 798
            int r14 = android.text.TextUtils.lastIndexOf(r2, r7, r8, r8)     // Catch:{ Exception -> 0x12f4 }
            int r7 = -1 - r14
            char r7 = (char) r7     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r12, r7)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r7 = "BuildConfig"
            java.lang.reflect.Field r5 = r5.getField(r7)     // Catch:{ Exception -> 0x12f4 }
            r5.set(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            goto L_0x0e91
        L_0x0dda:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0de3
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0de3:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0de4:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0ded
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0ded:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0dee:
            r5 = 48
            int r7 = android.text.TextUtils.indexOf(r2, r5, r8)     // Catch:{ all -> 0x0e7d }
            int r7 = r7 + 50
            int r5 = android.os.Process.getGidForName(r2)     // Catch:{ all -> 0x0e7d }
            int r5 = r5 + 11090
            int r12 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0e7d }
            int r12 = r12 >> 16
            char r12 = (char) r12     // Catch:{ all -> 0x0e7d }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r7, r5, r12)     // Catch:{ all -> 0x0e7d }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0e7d }
            r7 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r13, r7)     // Catch:{ all -> 0x0e7d }
            java.lang.Object r5 = r5.invoke(r7, r7)     // Catch:{ all -> 0x0e7d }
            r7 = 2
            java.lang.Object[] r12 = new java.lang.Object[r7]     // Catch:{ all -> 0x0e73 }
            r12[r6] = r4     // Catch:{ all -> 0x0e73 }
            r12[r8] = r5     // Catch:{ all -> 0x0e73 }
            int r4 = android.view.KeyEvent.normalizeMetaState(r8)     // Catch:{ all -> 0x0e73 }
            int r4 = 28 - r4
            int r5 = android.graphics.Color.argb(r8, r8, r8, r8)     // Catch:{ all -> 0x0e73 }
            int r5 = r5 + 1954
            r7 = 43762(0xaaf2, float:6.1324E-41)
            int r14 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0e73 }
            int r14 = r14 >> 16
            int r14 = r14 + r7
            char r7 = (char) r14     // Catch:{ all -> 0x0e73 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x0e73 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0e73 }
            r5 = 2
            java.lang.Class[] r7 = new java.lang.Class[r5]     // Catch:{ all -> 0x0e73 }
            java.lang.Class<android.content.Context> r5 = android.content.Context.class
            r7[r8] = r5     // Catch:{ all -> 0x0e73 }
            r7[r6] = r9     // Catch:{ all -> 0x0e73 }
            java.lang.reflect.Method r4 = r4.getMethod(r13, r7)     // Catch:{ all -> 0x0e73 }
            r5 = 0
            java.lang.Object r4 = r4.invoke(r5, r12)     // Catch:{ all -> 0x0e73 }
            int r5 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ Exception -> 0x12f4 }
            int r5 = r5 >> 16
            r7 = 48
            int r5 = r5 + r7
            int r7 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ Exception -> 0x12f4 }
            byte r7 = (byte) r7     // Catch:{ Exception -> 0x12f4 }
            int r7 = r7 + 799
            long r14 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ Exception -> 0x12f4 }
            r20 = -1
            int r12 = (r14 > r20 ? 1 : (r14 == r20 ? 0 : -1))
            int r12 = 1 - r12
            char r12 = (char) r12     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r7 = "BuildConfig"
            java.lang.reflect.Field r5 = r5.getField(r7)     // Catch:{ Exception -> 0x12f4 }
            r5.set(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            goto L_0x0e91
        L_0x0e73:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0e7c
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0e7c:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0e7d:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0e86
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0e86:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0e87:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0e90
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0e90:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0e91:
            r4 = -16777174(0xffffffffff00002a, float:-1.7014204E38)
            int r5 = android.graphics.Color.rgb(r8, r8, r8)     // Catch:{ all -> 0x1204 }
            int r4 = r4 - r5
            long r14 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x1204 }
            r17 = 0
            int r5 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r5 = 685 - r5
            r7 = 48
            int r12 = android.text.TextUtils.lastIndexOf(r2, r7)     // Catch:{ all -> 0x1204 }
            int r7 = -1 - r12
            char r7 = (char) r7     // Catch:{ all -> 0x1204 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x1204 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x1204 }
            java.lang.String r5 = "getBooleanArray"
            r7 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x1204 }
            java.lang.Object r4 = r4.invoke(r10, r7)     // Catch:{ all -> 0x1204 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x1204 }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x1204 }
            if (r4 == 0) goto L_0x0f1d
            r4 = 0
            int r7 = android.widget.ExpandableListView.getPackedPositionType(r4)     // Catch:{ all -> 0x0f13 }
            r12 = 48
            int r7 = r7 + r12
            long r14 = android.widget.ExpandableListView.getPackedPositionForGroup(r8)     // Catch:{ all -> 0x0f13 }
            int r12 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            int r12 = r12 + 2521
            int r4 = android.view.KeyEvent.normalizeMetaState(r8)     // Catch:{ all -> 0x0f13 }
            char r4 = (char) r4     // Catch:{ all -> 0x0f13 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r7, r12, r4)     // Catch:{ all -> 0x0f13 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0f13 }
            java.lang.String r5 = "valueOf"
            r7 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x0f13 }
            java.lang.Object r4 = r4.invoke(r7, r7)     // Catch:{ all -> 0x0f13 }
            long r14 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ Exception -> 0x12f4 }
            r17 = 0
            int r5 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r5 = r5 + 47
            int r7 = android.graphics.Color.red(r8)     // Catch:{ Exception -> 0x12f4 }
            int r7 = 798 - r7
            long r14 = android.widget.ExpandableListView.getPackedPositionForGroup(r8)     // Catch:{ Exception -> 0x12f4 }
            int r12 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            char r12 = (char) r12     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r12)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r7 = "put"
            java.lang.reflect.Field r5 = r5.getField(r7)     // Catch:{ Exception -> 0x12f4 }
            r5.set(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            goto L_0x0f1d
        L_0x0f13:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0f1c
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0f1c:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0f1d:
            r4 = 0
            float r5 = android.util.TypedValue.complexToFraction(r8, r4, r4)     // Catch:{ all -> 0x11fa }
            int r5 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            int r4 = 42 - r5
            int r5 = android.graphics.ImageFormat.getBitsPerPixel(r8)     // Catch:{ all -> 0x11fa }
            int r5 = 683 - r5
            int r7 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x11fa }
            int r7 = r7 >> 8
            char r7 = (char) r7     // Catch:{ all -> 0x11fa }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x11fa }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x11fa }
            java.lang.String r5 = "putFloatArray"
            r7 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x11fa }
            java.lang.Object r4 = r4.invoke(r10, r7)     // Catch:{ all -> 0x11fa }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x11fa }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x11fa }
            if (r4 == 0) goto L_0x0fd9
            int r4 = android.view.KeyEvent.getDeadChar(r8, r8)     // Catch:{ all -> 0x0fcf }
            int r4 = r4 + 49
            int r5 = android.view.View.getDefaultSize(r8, r8)     // Catch:{ all -> 0x0fcf }
            int r5 = r5 + 11089
            float r7 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0fcf }
            r12 = 0
            int r7 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            int r7 = 1 - r7
            char r7 = (char) r7     // Catch:{ all -> 0x0fcf }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x0fcf }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0fcf }
            r5 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r13, r5)     // Catch:{ all -> 0x0fcf }
            java.lang.Object r4 = r4.invoke(r5, r5)     // Catch:{ all -> 0x0fcf }
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x0fc5 }
            r5[r8] = r4     // Catch:{ all -> 0x0fc5 }
            float r4 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0fc5 }
            r7 = 0
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            int r4 = 29 - r4
            int r7 = android.view.View.MeasureSpec.getSize(r8)     // Catch:{ all -> 0x0fc5 }
            int r7 = 2302 - r7
            int r12 = android.text.TextUtils.getOffsetAfter(r2, r8)     // Catch:{ all -> 0x0fc5 }
            char r12 = (char) r12     // Catch:{ all -> 0x0fc5 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r7, r12)     // Catch:{ all -> 0x0fc5 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0fc5 }
            java.lang.String r7 = "BuildConfig"
            java.lang.Class[] r12 = new java.lang.Class[r6]     // Catch:{ all -> 0x0fc5 }
            java.lang.Class<android.content.Context> r14 = android.content.Context.class
            r12[r8] = r14     // Catch:{ all -> 0x0fc5 }
            java.lang.reflect.Method r4 = r4.getMethod(r7, r12)     // Catch:{ all -> 0x0fc5 }
            r7 = 0
            java.lang.Object r4 = r4.invoke(r7, r5)     // Catch:{ all -> 0x0fc5 }
            r5 = 48
            int r7 = android.text.TextUtils.lastIndexOf(r2, r5, r8)     // Catch:{ Exception -> 0x12f4 }
            int r7 = r7 + 49
            int r5 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ Exception -> 0x12f4 }
            int r5 = r5 >> 16
            int r5 = 798 - r5
            int r12 = android.view.Gravity.getAbsoluteGravity(r8, r8)     // Catch:{ Exception -> 0x12f4 }
            char r12 = (char) r12     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r7, r5, r12)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r7 = "ClientDeviceConfigListenerNotFoundException"
            java.lang.reflect.Field r5 = r5.getField(r7)     // Catch:{ Exception -> 0x12f4 }
            r5.set(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            goto L_0x0fd9
        L_0x0fc5:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0fce
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0fce:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0fcf:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x0fd8
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x0fd8:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x0fd9:
            int r4 = android.os.Process.getGidForName(r2)     // Catch:{ all -> 0x11f0 }
            int r4 = 41 - r4
            r5 = 48
            int r7 = android.text.TextUtils.lastIndexOf(r2, r5, r8)     // Catch:{ all -> 0x11f0 }
            int r7 = r7 + 685
            int r12 = android.text.TextUtils.indexOf(r2, r5, r8, r8)     // Catch:{ all -> 0x11f0 }
            int r5 = -1 - r12
            char r5 = (char) r5     // Catch:{ all -> 0x11f0 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r7, r5)     // Catch:{ all -> 0x11f0 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x11f0 }
            java.lang.String r5 = "DataCloneable"
            r7 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x11f0 }
            java.lang.Object r4 = r4.invoke(r10, r7)     // Catch:{ all -> 0x11f0 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x11f0 }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x11f0 }
            if (r4 == 0) goto L_0x10a6
            float r4 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x109c }
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            int r4 = 43 - r4
            int r5 = android.text.TextUtils.indexOf(r2, r2, r8, r8)     // Catch:{ all -> 0x109c }
            int r5 = 684 - r5
            int r7 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x109c }
            int r7 = r7 >> 16
            char r7 = (char) r7     // Catch:{ all -> 0x109c }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x109c }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x109c }
            java.lang.String r5 = "putAll"
            r7 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x109c }
            java.lang.Object r4 = r4.invoke(r10, r7)     // Catch:{ all -> 0x109c }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x109c }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x109c }
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x1092 }
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch:{ all -> 0x1092 }
            r5[r8] = r4     // Catch:{ all -> 0x1092 }
            r14 = 0
            int r4 = android.widget.ExpandableListView.getPackedPositionGroup(r14)     // Catch:{ all -> 0x1092 }
            int r4 = 43 - r4
            int r7 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x1092 }
            int r7 = r7 >> 16
            int r7 = r7 + 3071
            r12 = 57282(0xdfc2, float:8.0269E-41)
            long r17 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x1092 }
            int r20 = (r17 > r14 ? 1 : (r17 == r14 ? 0 : -1))
            int r12 = r20 + r12
            char r12 = (char) r12     // Catch:{ all -> 0x1092 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r7, r12)     // Catch:{ all -> 0x1092 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x1092 }
            java.lang.String r7 = "getCode"
            java.lang.Class[] r12 = new java.lang.Class[r6]     // Catch:{ all -> 0x1092 }
            r12[r8] = r9     // Catch:{ all -> 0x1092 }
            java.lang.reflect.Method r4 = r4.getMethod(r7, r12)     // Catch:{ all -> 0x1092 }
            r7 = 0
            java.lang.Object r4 = r4.invoke(r7, r5)     // Catch:{ all -> 0x1092 }
            int r5 = android.graphics.Color.green(r8)     // Catch:{ Exception -> 0x12f4 }
            r7 = 48
            int r14 = 48 - r5
            int r5 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ Exception -> 0x12f4 }
            int r5 = r5 >> 16
            int r5 = r5 + 798
            int r7 = android.text.TextUtils.getCapsMode(r2, r8, r8)     // Catch:{ Exception -> 0x12f4 }
            char r7 = (char) r7     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r14, r5, r7)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r7 = "CustomFields"
            java.lang.reflect.Field r5 = r5.getField(r7)     // Catch:{ Exception -> 0x12f4 }
            r5.set(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            goto L_0x10a6
        L_0x1092:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x109b
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x109b:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x109c:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x10a5
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x10a5:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x10a6:
            int r4 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x11e6 }
            int r4 = r4 >> 16
            int r4 = 42 - r4
            int r5 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x11e6 }
            int r5 = r5 >> 16
            int r5 = r5 + 684
            int r7 = android.text.TextUtils.indexOf(r2, r2)     // Catch:{ all -> 0x11e6 }
            char r7 = (char) r7     // Catch:{ all -> 0x11e6 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x11e6 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x11e6 }
            java.lang.String r5 = "WorkSpec"
            r7 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r7)     // Catch:{ all -> 0x11e6 }
            java.lang.Object r4 = r4.invoke(r10, r7)     // Catch:{ all -> 0x11e6 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x11e6 }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x11e6 }
            if (r4 == 0) goto L_0x1166
            int r4 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x115c }
            int r4 = r4 >> 8
            int r4 = 49 - r4
            int r5 = android.os.Process.getGidForName(r2)     // Catch:{ all -> 0x115c }
            int r5 = 11088 - r5
            long r9 = android.widget.ExpandableListView.getPackedPositionForGroup(r8)     // Catch:{ all -> 0x115c }
            r14 = 0
            int r7 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            char r7 = (char) r7     // Catch:{ all -> 0x115c }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r7)     // Catch:{ all -> 0x115c }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x115c }
            r5 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r13, r5)     // Catch:{ all -> 0x115c }
            java.lang.Object r4 = r4.invoke(r5, r5)     // Catch:{ all -> 0x115c }
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x1152 }
            r5[r8] = r4     // Catch:{ all -> 0x1152 }
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r8)     // Catch:{ all -> 0x1152 }
            int r4 = r4 + 30
            long r9 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x1152 }
            r12 = -1
            int r7 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            int r7 = r7 + 2329
            int r9 = android.text.TextUtils.getTrimmedLength(r2)     // Catch:{ all -> 0x1152 }
            char r9 = (char) r9     // Catch:{ all -> 0x1152 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r7, r9)     // Catch:{ all -> 0x1152 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x1152 }
            java.lang.String r7 = "BuildConfig"
            java.lang.Class[] r9 = new java.lang.Class[r6]     // Catch:{ all -> 0x1152 }
            java.lang.Class<android.content.Context> r10 = android.content.Context.class
            r9[r8] = r10     // Catch:{ all -> 0x1152 }
            java.lang.reflect.Method r4 = r4.getMethod(r7, r9)     // Catch:{ all -> 0x1152 }
            r7 = 0
            java.lang.Object r4 = r4.invoke(r7, r5)     // Catch:{ all -> 0x1152 }
            float r5 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ Exception -> 0x12f4 }
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            int r5 = r5 + 47
            int r7 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ Exception -> 0x12f4 }
            int r7 = r7 >> 8
            int r7 = 798 - r7
            int r9 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ Exception -> 0x12f4 }
            int r9 = r9 >> 8
            char r9 = (char) r9     // Catch:{ Exception -> 0x12f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r7, r9)     // Catch:{ Exception -> 0x12f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x12f4 }
            java.lang.String r7 = "fromCode"
            java.lang.reflect.Field r5 = r5.getField(r7)     // Catch:{ Exception -> 0x12f4 }
            r5.set(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            goto L_0x1166
        L_0x1152:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x115b
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x115b:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x115c:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x1165
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x1165:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x1166:
            java.lang.String r3 = "Collect device data others finished"
            java.lang.Object[] r4 = new java.lang.Object[r6]     // Catch:{ all -> 0x11dc }
            r4[r8] = r3     // Catch:{ all -> 0x11dc }
            int r3 = android.view.KeyEvent.keyCodeFromString(r2)     // Catch:{ all -> 0x11dc }
            int r3 = 41 - r3
            int r5 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x11dc }
            int r5 = r5 >> 16
            int r5 = r5 + 10024
            int r7 = android.os.Process.getGidForName(r2)     // Catch:{ all -> 0x11dc }
            int r7 = r7 + 12279
            char r7 = (char) r7     // Catch:{ all -> 0x11dc }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r3, r5, r7)     // Catch:{ all -> 0x11dc }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x11dc }
            java.lang.Class[] r5 = new java.lang.Class[r6]     // Catch:{ all -> 0x11dc }
            java.lang.Class<java.lang.String> r7 = java.lang.String.class
            r5[r8] = r7     // Catch:{ all -> 0x11dc }
            java.lang.reflect.Method r3 = r3.getMethod(r1, r5)     // Catch:{ all -> 0x11dc }
            r5 = 0
            r3.invoke(r5, r4)     // Catch:{ all -> 0x11dc }
            java.lang.String r3 = "devicedata.others.end"
            r4 = 0
            float r5 = android.graphics.PointF.length(r4, r4)     // Catch:{ all -> 0x11d2 }
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            int r4 = 62 - r4
            int r2 = android.text.TextUtils.getTrimmedLength(r2)     // Catch:{ all -> 0x11d2 }
            int r2 = 11027 - r2
            r9 = 0
            int r5 = android.widget.ExpandableListView.getPackedPositionGroup(r9)     // Catch:{ all -> 0x11d2 }
            int r5 = 30574 - r5
            char r5 = (char) r5     // Catch:{ all -> 0x11d2 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r4, r2, r5)     // Catch:{ all -> 0x11d2 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x11d2 }
            java.lang.String r4 = "init"
            r5 = 0
            java.lang.reflect.Method r2 = r2.getMethod(r4, r5)     // Catch:{ all -> 0x11d2 }
            java.lang.Object r2 = r2.invoke(r5, r5)     // Catch:{ all -> 0x11d2 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x11d2 }
            long r4 = r2.longValue()     // Catch:{ all -> 0x11d2 }
            r11.putLong(r3, r4)     // Catch:{ Exception -> 0x12f4 }
            com.geocomply.workmanager.datatypes.Data r1 = r11.build()     // Catch:{ Exception -> 0x12f4 }
            com.geocomply.workmanager.Worker$Result r1 = com.geocomply.workmanager.Worker.Result.success(r1)
            return r1
        L_0x11d2:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x11db
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x11db:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x11dc:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x11e5
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x11e5:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x11e6:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x11ef
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x11ef:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x11f0:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x11f9
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x11f9:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x11fa:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x1203
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x1203:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x1204:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x120d
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x120d:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x120e:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x1217
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x1217:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x1218:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x1221
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x1221:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x1222:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x122b
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x122b:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x122c:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x1235
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x1235:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x1236:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x123f
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x123f:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x1240:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x1249
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x1249:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x124a:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x1253
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x1253:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x1254:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x125d
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x125d:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x125e:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x1267
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x1267:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x1268:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x1271
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x1271:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x1272:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x127b
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x127b:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x127c:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x1285
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x1285:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x1286:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x128f
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x128f:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x1290:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x1299
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x1299:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x129a:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x12a3
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x12a3:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x12a4:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x12ad
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x12ad:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x12ae:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x12b7
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x12b7:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x12b8:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x12c1
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x12c1:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x12c2:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x12cb
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x12cb:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x12cc:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x12d5
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x12d5:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x12d6:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x12df
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x12df:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x12e0:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x12e9
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x12e9:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x12ea:
            r0 = move-exception
            r2 = r0
            java.lang.Throwable r3 = r2.getCause()     // Catch:{ Exception -> 0x12f4 }
            if (r3 == 0) goto L_0x12f3
            throw r3     // Catch:{ Exception -> 0x12f4 }
        L_0x12f3:
            throw r2     // Catch:{ Exception -> 0x12f4 }
        L_0x12f4:
            r0 = move-exception
            r2 = r0
            java.lang.String r3 = "Collect device others data info failure. An exception while checking device asynchronously. Details: {0}"
            java.lang.Object[] r4 = new java.lang.Object[r6]
            java.lang.String r5 = r2.getMessage()
            r4[r8] = r5
            r5 = 4
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch:{ all -> 0x1350 }
            r7 = 3
            r5[r7] = r4     // Catch:{ all -> 0x1350 }
            r4 = 2
            r5[r4] = r3     // Catch:{ all -> 0x1350 }
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x1350 }
            r5[r6] = r3     // Catch:{ all -> 0x1350 }
            r5[r8] = r2     // Catch:{ all -> 0x1350 }
            long r2 = android.widget.ExpandableListView.getPackedPositionForGroup(r8)     // Catch:{ all -> 0x1350 }
            r9 = 0
            int r4 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            int r4 = r4 + 41
            int r2 = android.graphics.Color.alpha(r8)     // Catch:{ all -> 0x1350 }
            int r2 = r2 + 10024
            int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x1350 }
            int r3 = r3 >> 16
            int r3 = 12278 - r3
            char r3 = (char) r3     // Catch:{ all -> 0x1350 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r4, r2, r3)     // Catch:{ all -> 0x1350 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x1350 }
            r3 = 4
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x1350 }
            java.lang.Class<java.lang.Throwable> r4 = java.lang.Throwable.class
            r3[r8] = r4     // Catch:{ all -> 0x1350 }
            java.lang.Class r4 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x1350 }
            r3[r6] = r4     // Catch:{ all -> 0x1350 }
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            r6 = 2
            r3[r6] = r4     // Catch:{ all -> 0x1350 }
            r4 = 3
            java.lang.Class<java.lang.Object[]> r6 = java.lang.Object[].class
            r3[r4] = r6     // Catch:{ all -> 0x1350 }
            java.lang.reflect.Method r1 = r2.getMethod(r1, r3)     // Catch:{ all -> 0x1350 }
            r2 = 0
            r1.invoke(r2, r5)     // Catch:{ all -> 0x1350 }
            com.geocomply.workmanager.Worker$Result r1 = com.geocomply.workmanager.Worker.Result.success()
            return r1
        L_0x1350:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1359
            throw r2
        L_0x1359:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.worker.CollectOtherDataWorker.doWork():com.geocomply.workmanager.Worker$Result");
    }
}
