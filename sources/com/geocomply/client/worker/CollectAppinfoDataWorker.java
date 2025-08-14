package com.geocomply.client.worker;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.geocomply.workmanager.OneTimeWorkRequest;
import com.geocomply.workmanager.Worker;
import com.geocomply.workmanager.datatypes.WorkerParameters;

public class CollectAppinfoDataWorker extends Worker {
    @VisibleForTesting
    private static Object getCode$6b43543f;
    @VisibleForTesting
    private static String valueOf;

    public CollectAppinfoDataWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static OneTimeWorkRequest values$1d684567(@NonNull Object obj, @NonNull String str) {
        Class<CollectAppinfoDataWorker> cls = CollectAppinfoDataWorker.class;
        getCode$6b43543f = obj;
        valueOf = str;
        return (OneTimeWorkRequest) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(cls).addTag(cls.getSimpleName())).build();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v13, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v129, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v132, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v152, resolved type: java.lang.Class[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v153, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v154, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v155, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v156, resolved type: int} */
    /* JADX WARNING: type inference failed for: r6v0 */
    /* JADX WARNING: type inference failed for: r6v4 */
    /* JADX WARNING: type inference failed for: r6v21 */
    /* JADX WARNING: type inference failed for: r6v26 */
    /* JADX WARNING: type inference failed for: r6v133 */
    /* JADX WARNING: type inference failed for: r6v134 */
    /* JADX WARNING: type inference failed for: r6v135 */
    /* JADX WARNING: type inference failed for: r6v136 */
    /* JADX WARNING: type inference failed for: r6v137 */
    /* JADX WARNING: type inference failed for: r6v138 */
    /* JADX WARNING: type inference failed for: r6v139 */
    /* JADX WARNING: type inference failed for: r6v140 */
    /* JADX WARNING: type inference failed for: r6v141 */
    /* JADX WARNING: type inference failed for: r6v142 */
    /* JADX WARNING: type inference failed for: r6v143 */
    /* JADX WARNING: type inference failed for: r6v144 */
    /* JADX WARNING: type inference failed for: r6v145 */
    /* JADX WARNING: type inference failed for: r6v146 */
    /* JADX WARNING: type inference failed for: r6v147 */
    /* JADX WARNING: type inference failed for: r6v148 */
    /* JADX WARNING: type inference failed for: r6v149 */
    /* JADX WARNING: type inference failed for: r6v150 */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x03a0, code lost:
        if (((java.util.Map) ((java.lang.Class) com.geocomply.client.getCode.CancelReason(43 - (android.media.AudioTrack.getMinVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (android.view.ViewConfiguration.getTouchSlop() >> 8) + 846, (char) (18749 - (android.media.AudioTrack.getMaxVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))))).getField("put").get(r8)).isEmpty() != false) goto L_0x03a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x04c1, code lost:
        if (r6 > ((java.lang.Integer) ((java.lang.Class) com.geocomply.client.getCode.CancelReason((android.view.ViewConfiguration.getTapTimeout() >> 16) + 42, 684 - android.view.View.resolveSizeAndState(0, 0, 0), (char) (android.view.ViewConfiguration.getTouchSlop() >> 8))).getMethod("NetworkConnectionException", (java.lang.Class[]) null).invoke(r10, (java.lang.Object[]) null)).intValue()) goto L_0x04ce;
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0400 A[SYNTHETIC, Splitter:B:111:0x0400] */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x0571 A[Catch:{ all -> 0x0564, all -> 0x055a, all -> 0x051c, all -> 0x0512, all -> 0x0508, all -> 0x04c4, all -> 0x03f4, all -> 0x0363, all -> 0x0359, all -> 0x034c, all -> 0x0273, all -> 0x0269, all -> 0x025f, all -> 0x0253, Exception -> 0x0af9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x05a1 A[SYNTHETIC, Splitter:B:172:0x05a1] */
    /* JADX WARNING: Removed duplicated region for block: B:259:0x09e5 A[Catch:{ all -> 0x0aea, all -> 0x0add, all -> 0x0ad0, all -> 0x0ac3, all -> 0x0ab6, all -> 0x0aa9, all -> 0x0a9c, all -> 0x0a8f, all -> 0x0a82, all -> 0x0a75, all -> 0x0a68, all -> 0x0a5b, all -> 0x0a3a, all -> 0x0a2c, all -> 0x0a10, all -> 0x0a04, all -> 0x09f8, all -> 0x09ec, all -> 0x09cf, Exception -> 0x0af7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:260:0x09e6 A[Catch:{ all -> 0x0aea, all -> 0x0add, all -> 0x0ad0, all -> 0x0ac3, all -> 0x0ab6, all -> 0x0aa9, all -> 0x0a9c, all -> 0x0a8f, all -> 0x0a82, all -> 0x0a75, all -> 0x0a68, all -> 0x0a5b, all -> 0x0a3a, all -> 0x0a2c, all -> 0x0a10, all -> 0x0a04, all -> 0x09f8, all -> 0x09ec, all -> 0x09cf, Exception -> 0x0af7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:289:0x0a2a A[Catch:{ all -> 0x0aea, all -> 0x0add, all -> 0x0ad0, all -> 0x0ac3, all -> 0x0ab6, all -> 0x0aa9, all -> 0x0a9c, all -> 0x0a8f, all -> 0x0a82, all -> 0x0a75, all -> 0x0a68, all -> 0x0a5b, all -> 0x0a3a, all -> 0x0a2c, all -> 0x0a10, all -> 0x0a04, all -> 0x09f8, all -> 0x09ec, all -> 0x09cf, Exception -> 0x0af7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:290:0x0a2b A[Catch:{ all -> 0x0aea, all -> 0x0add, all -> 0x0ad0, all -> 0x0ac3, all -> 0x0ab6, all -> 0x0aa9, all -> 0x0a9c, all -> 0x0a8f, all -> 0x0a82, all -> 0x0a75, all -> 0x0a68, all -> 0x0a5b, all -> 0x0a3a, all -> 0x0a2c, all -> 0x0a10, all -> 0x0a04, all -> 0x09f8, all -> 0x09ec, all -> 0x09cf, Exception -> 0x0af7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:307:0x0a59 A[Catch:{ all -> 0x0aea, all -> 0x0add, all -> 0x0ad0, all -> 0x0ac3, all -> 0x0ab6, all -> 0x0aa9, all -> 0x0a9c, all -> 0x0a8f, all -> 0x0a82, all -> 0x0a75, all -> 0x0a68, all -> 0x0a5b, all -> 0x0a3a, all -> 0x0a2c, all -> 0x0a10, all -> 0x0a04, all -> 0x09f8, all -> 0x09ec, all -> 0x09cf, Exception -> 0x0af7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:308:0x0a5a A[Catch:{ all -> 0x0aea, all -> 0x0add, all -> 0x0ad0, all -> 0x0ac3, all -> 0x0ab6, all -> 0x0aa9, all -> 0x0a9c, all -> 0x0a8f, all -> 0x0a82, all -> 0x0a75, all -> 0x0a68, all -> 0x0a5b, all -> 0x0a3a, all -> 0x0a2c, all -> 0x0a10, all -> 0x0a04, all -> 0x09f8, all -> 0x09ec, all -> 0x09cf, Exception -> 0x0af7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x02ab A[SYNTHETIC, Splitter:B:65:0x02ab] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.geocomply.workmanager.Worker.Result doWork() {
        /*
            r30 = this;
            java.lang.String r1 = "values"
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.lang.String r3 = ""
            r4 = 1
            r5 = 0
            r6 = 0
            r7 = 0
            java.lang.Object r8 = getCode$6b43543f     // Catch:{ Exception -> 0x0af9 }
            java.lang.String r9 = valueOf     // Catch:{ Exception -> 0x0af9 }
            int r10 = android.text.TextUtils.getCapsMode(r3, r7, r7)     // Catch:{ all -> 0x0aea }
            int r10 = 30 - r10
            int r11 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0aea }
            r12 = 8
            int r11 = r11 >> r12
            int r11 = r11 + 726
            int r13 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0aea }
            int r13 = r13 >> r12
            char r13 = (char) r13     // Catch:{ all -> 0x0aea }
            java.lang.Object r10 = com.geocomply.client.getCode.CancelReason(r10, r11, r13)     // Catch:{ all -> 0x0aea }
            java.lang.Class r10 = (java.lang.Class) r10     // Catch:{ all -> 0x0aea }
            java.lang.String r11 = "valueOf"
            java.lang.reflect.Method r10 = r10.getMethod(r11, r6)     // Catch:{ all -> 0x0aea }
            java.lang.Object r10 = r10.invoke(r8, r6)     // Catch:{ all -> 0x0aea }
            java.lang.ref.Reference r10 = (java.lang.ref.Reference) r10     // Catch:{ all -> 0x0aea }
            java.lang.Object r10 = r10.get()     // Catch:{ Exception -> 0x0af9 }
            com.geocomply.workmanager.datatypes.Data$Builder r11 = new com.geocomply.workmanager.datatypes.Data$Builder     // Catch:{ Exception -> 0x0af9 }
            r11.<init>()     // Catch:{ Exception -> 0x0af9 }
            int r13 = android.graphics.Color.red(r7)     // Catch:{ all -> 0x0add }
            int r13 = r13 + 30
            int r14 = android.graphics.drawable.Drawable.resolveOpacity(r7, r7)     // Catch:{ all -> 0x0add }
            int r14 = 726 - r14
            float r15 = android.util.TypedValue.complexToFraction(r7, r5, r5)     // Catch:{ all -> 0x0add }
            int r15 = (r15 > r5 ? 1 : (r15 == r5 ? 0 : -1))
            char r15 = (char) r15     // Catch:{ all -> 0x0add }
            java.lang.Object r13 = com.geocomply.client.getCode.CancelReason(r13, r14, r15)     // Catch:{ all -> 0x0add }
            java.lang.Class r13 = (java.lang.Class) r13     // Catch:{ all -> 0x0add }
            java.lang.String r14 = "clear"
            java.lang.reflect.Method r13 = r13.getMethod(r14, r6)     // Catch:{ all -> 0x0add }
            java.lang.Object r8 = r13.invoke(r8, r6)     // Catch:{ all -> 0x0add }
            int r13 = android.view.View.combineMeasuredStates(r7, r7)     // Catch:{ Exception -> 0x0af9 }
            int r13 = 43 - r13
            int r14 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ Exception -> 0x0af9 }
            int r14 = r14 >> 16
            int r14 = r14 + 846
            int r15 = android.graphics.drawable.Drawable.resolveOpacity(r7, r7)     // Catch:{ Exception -> 0x0af9 }
            int r15 = r15 + 18748
            char r15 = (char) r15     // Catch:{ Exception -> 0x0af9 }
            java.lang.Object r13 = com.geocomply.client.getCode.CancelReason(r13, r14, r15)     // Catch:{ Exception -> 0x0af9 }
            java.lang.Class r13 = (java.lang.Class) r13     // Catch:{ Exception -> 0x0af9 }
            java.lang.String r14 = "remove"
            java.lang.reflect.Field r13 = r13.getField(r14)     // Catch:{ Exception -> 0x0af9 }
            r13.setBoolean(r8, r7)     // Catch:{ Exception -> 0x0af9 }
            java.lang.String r13 = "Collect device app info started"
            java.lang.Object[] r14 = new java.lang.Object[r4]     // Catch:{ all -> 0x0ad0 }
            r14[r7] = r13     // Catch:{ all -> 0x0ad0 }
            int r13 = android.text.TextUtils.getOffsetBefore(r3, r7)     // Catch:{ all -> 0x0ad0 }
            int r13 = 41 - r13
            int r15 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r7)     // Catch:{ all -> 0x0ad0 }
            int r15 = r15 + 10024
            int r16 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0ad0 }
            int r5 = r16 >> 8
            int r5 = r5 + 12278
            char r5 = (char) r5     // Catch:{ all -> 0x0ad0 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r13, r15, r5)     // Catch:{ all -> 0x0ad0 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0ad0 }
            java.lang.Class[] r13 = new java.lang.Class[r4]     // Catch:{ all -> 0x0ad0 }
            r13[r7] = r2     // Catch:{ all -> 0x0ad0 }
            java.lang.reflect.Method r5 = r5.getMethod(r1, r13)     // Catch:{ all -> 0x0ad0 }
            r5.invoke(r6, r14)     // Catch:{ all -> 0x0ad0 }
            java.lang.String r5 = "devicedata.appinfos"
            int r13 = android.view.View.resolveSize(r7, r7)     // Catch:{ all -> 0x0ac3 }
            int r13 = 62 - r13
            int r14 = android.os.Process.getThreadPriority(r7)     // Catch:{ all -> 0x0ac3 }
            int r14 = r14 + 20
            int r14 = r14 >> 6
            int r14 = r14 + 11027
            int r15 = android.graphics.drawable.Drawable.resolveOpacity(r7, r7)     // Catch:{ all -> 0x0ac3 }
            int r15 = 30574 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x0ac3 }
            java.lang.Object r13 = com.geocomply.client.getCode.CancelReason(r13, r14, r15)     // Catch:{ all -> 0x0ac3 }
            java.lang.Class r13 = (java.lang.Class) r13     // Catch:{ all -> 0x0ac3 }
            java.lang.String r14 = "init"
            java.lang.reflect.Method r13 = r13.getMethod(r14, r6)     // Catch:{ all -> 0x0ac3 }
            java.lang.Object r13 = r13.invoke(r6, r6)     // Catch:{ all -> 0x0ac3 }
            java.lang.Long r13 = (java.lang.Long) r13     // Catch:{ all -> 0x0ac3 }
            long r13 = r13.longValue()     // Catch:{ all -> 0x0ac3 }
            r11.putLong(r5, r13)     // Catch:{ Exception -> 0x0af9 }
            int r5 = android.view.View.MeasureSpec.getSize(r7)     // Catch:{ all -> 0x0ab6 }
            int r5 = 42 - r5
            int r13 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0ab6 }
            int r13 = r13 >> 16
            int r13 = 684 - r13
            r14 = 0
            float r15 = android.util.TypedValue.complexToFraction(r7, r14, r14)     // Catch:{ all -> 0x0ab6 }
            int r15 = (r15 > r14 ? 1 : (r15 == r14 ? 0 : -1))
            char r14 = (char) r15     // Catch:{ all -> 0x0ab6 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r13, r14)     // Catch:{ all -> 0x0ab6 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0ab6 }
            java.lang.String r13 = "setBluetoothListener"
            java.lang.reflect.Method r5 = r5.getMethod(r13, r6)     // Catch:{ all -> 0x0ab6 }
            java.lang.Object r5 = r5.invoke(r10, r6)     // Catch:{ all -> 0x0ab6 }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x0ab6 }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x0ab6 }
            java.lang.String r13 = "BuildConfig"
            if (r5 == 0) goto L_0x027d
            java.lang.String r5 = ","
            java.lang.Object[] r14 = new java.lang.Object[r4]     // Catch:{ all -> 0x0273 }
            r14[r7] = r5     // Catch:{ all -> 0x0273 }
            int r5 = android.text.TextUtils.indexOf(r3, r3)     // Catch:{ all -> 0x0273 }
            int r5 = 62 - r5
            int r15 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r7)     // Catch:{ all -> 0x0273 }
            int r15 = 11027 - r15
            int r16 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0273 }
            int r6 = r16 >> 8
            int r6 = r6 + 30574
            char r6 = (char) r6     // Catch:{ all -> 0x0273 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r15, r6)     // Catch:{ all -> 0x0273 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0273 }
            java.lang.String r6 = "getCode"
            java.lang.Class[] r15 = new java.lang.Class[r4]     // Catch:{ all -> 0x0273 }
            r15[r7] = r2     // Catch:{ all -> 0x0273 }
            java.lang.reflect.Method r5 = r5.getMethod(r6, r15)     // Catch:{ all -> 0x0273 }
            r6 = 0
            java.lang.Object r5 = r5.invoke(r6, r14)     // Catch:{ all -> 0x0273 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0273 }
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r7)     // Catch:{ Exception -> 0x0af9 }
            int r6 = r6 + 43
            int r14 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ Exception -> 0x0af9 }
            int r14 = r14 >> 16
            int r14 = 846 - r14
            int r15 = android.text.TextUtils.indexOf(r3, r3, r7)     // Catch:{ Exception -> 0x0af9 }
            int r15 = 18748 - r15
            char r15 = (char) r15     // Catch:{ Exception -> 0x0af9 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r14, r15)     // Catch:{ Exception -> 0x0af9 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ Exception -> 0x0af9 }
            java.lang.reflect.Field r6 = r6.getField(r13)     // Catch:{ Exception -> 0x0af9 }
            r6.set(r8, r5)     // Catch:{ Exception -> 0x0af9 }
            float r6 = android.media.AudioTrack.getMaxVolume()     // Catch:{ Exception -> 0x0af9 }
            r14 = 0
            int r6 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            int r6 = 44 - r6
            int r14 = android.graphics.Color.alpha(r7)     // Catch:{ Exception -> 0x0af9 }
            int r14 = r14 + 846
            r15 = 0
            int r12 = android.widget.ExpandableListView.getPackedPositionChild(r15)     // Catch:{ Exception -> 0x0af9 }
            int r12 = r12 + 18749
            char r12 = (char) r12     // Catch:{ Exception -> 0x0af9 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r14, r12)     // Catch:{ Exception -> 0x0af9 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ Exception -> 0x0af9 }
            java.lang.reflect.Field r6 = r6.getField(r13)     // Catch:{ Exception -> 0x0af9 }
            java.lang.Object r6 = r6.get(r8)     // Catch:{ Exception -> 0x0af9 }
            java.lang.Object[] r12 = new java.lang.Object[r4]     // Catch:{ all -> 0x0269 }
            r12[r7] = r6     // Catch:{ all -> 0x0269 }
            int r6 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0269 }
            r14 = 8
            int r6 = r6 >> r14
            int r6 = r6 + 42
            int r14 = android.graphics.Color.alpha(r7)     // Catch:{ all -> 0x0269 }
            int r14 = r14 + 9598
            r15 = 44259(0xace3, float:6.202E-41)
            int r16 = android.os.Process.getGidForName(r3)     // Catch:{ all -> 0x0269 }
            int r15 = r15 - r16
            char r15 = (char) r15     // Catch:{ all -> 0x0269 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r14, r15)     // Catch:{ all -> 0x0269 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0269 }
            java.lang.Class[] r14 = new java.lang.Class[r4]     // Catch:{ all -> 0x0269 }
            r14[r7] = r2     // Catch:{ all -> 0x0269 }
            java.lang.reflect.Method r6 = r6.getMethod(r1, r14)     // Catch:{ all -> 0x0269 }
            r14 = 0
            r6.invoke(r14, r12)     // Catch:{ all -> 0x0269 }
            long r14 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x025f }
            r18 = 0
            int r6 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            int r6 = r6 + 41
            r12 = 48
            int r14 = android.text.TextUtils.lastIndexOf(r3, r12, r7)     // Catch:{ all -> 0x025f }
            int r14 = r14 + 685
            int r12 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x025f }
            r15 = 8
            int r12 = r12 >> r15
            char r12 = (char) r12     // Catch:{ all -> 0x025f }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r14, r12)     // Catch:{ all -> 0x025f }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x025f }
            java.lang.String r12 = "NetworkConnectionException"
            r14 = 0
            java.lang.reflect.Method r6 = r6.getMethod(r12, r14)     // Catch:{ all -> 0x025f }
            java.lang.Object r6 = r6.invoke(r10, r14)     // Catch:{ all -> 0x025f }
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch:{ all -> 0x025f }
            int r6 = r6.intValue()     // Catch:{ all -> 0x025f }
            if (r6 <= 0) goto L_0x025d
            int r6 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ Exception -> 0x0af9 }
            int r6 = r6 >> 16
            int r6 = r6 + 43
            int r12 = android.os.Process.getGidForName(r3)     // Catch:{ Exception -> 0x0af9 }
            int r12 = r12 + 847
            int r14 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ Exception -> 0x0af9 }
            int r14 = r14 >> 16
            int r14 = r14 + 18748
            char r14 = (char) r14     // Catch:{ Exception -> 0x0af9 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r12, r14)     // Catch:{ Exception -> 0x0af9 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ Exception -> 0x0af9 }
            java.lang.reflect.Field r6 = r6.getField(r13)     // Catch:{ Exception -> 0x0af9 }
            java.lang.Object r6 = r6.get(r8)     // Catch:{ Exception -> 0x0af9 }
            java.lang.Object[] r12 = new java.lang.Object[r4]     // Catch:{ all -> 0x0253 }
            r12[r7] = r6     // Catch:{ all -> 0x0253 }
            int r6 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0253 }
            int r6 = r6 >> 16
            int r6 = 42 - r6
            int r14 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0253 }
            int r14 = r14 >> 16
            int r14 = r14 + 9598
            r15 = 44259(0xace3, float:6.202E-41)
            float r16 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0253 }
            r17 = 0
            int r16 = (r16 > r17 ? 1 : (r16 == r17 ? 0 : -1))
            int r15 = r16 + r15
            char r15 = (char) r15     // Catch:{ all -> 0x0253 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r14, r15)     // Catch:{ all -> 0x0253 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0253 }
            java.lang.Class[] r14 = new java.lang.Class[r4]     // Catch:{ all -> 0x0253 }
            r14[r7] = r2     // Catch:{ all -> 0x0253 }
            java.lang.reflect.Method r6 = r6.getMethod(r13, r14)     // Catch:{ all -> 0x0253 }
            r14 = 0
            java.lang.Object r6 = r6.invoke(r14, r12)     // Catch:{ all -> 0x0253 }
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ all -> 0x0253 }
            boolean r6 = r6.booleanValue()     // Catch:{ all -> 0x0253 }
            if (r6 == 0) goto L_0x025d
            r6 = 1
            goto L_0x027f
        L_0x0253:
            r0 = move-exception
            r3 = r0
            java.lang.Throwable r5 = r3.getCause()     // Catch:{ Exception -> 0x0af9 }
            if (r5 == 0) goto L_0x025c
            throw r5     // Catch:{ Exception -> 0x0af9 }
        L_0x025c:
            throw r3     // Catch:{ Exception -> 0x0af9 }
        L_0x025d:
            r6 = 0
            goto L_0x027f
        L_0x025f:
            r0 = move-exception
            r3 = r0
            java.lang.Throwable r5 = r3.getCause()     // Catch:{ Exception -> 0x0af9 }
            if (r5 == 0) goto L_0x0268
            throw r5     // Catch:{ Exception -> 0x0af9 }
        L_0x0268:
            throw r3     // Catch:{ Exception -> 0x0af9 }
        L_0x0269:
            r0 = move-exception
            r3 = r0
            java.lang.Throwable r5 = r3.getCause()     // Catch:{ Exception -> 0x0af9 }
            if (r5 == 0) goto L_0x0272
            throw r5     // Catch:{ Exception -> 0x0af9 }
        L_0x0272:
            throw r3     // Catch:{ Exception -> 0x0af9 }
        L_0x0273:
            r0 = move-exception
            r3 = r0
            java.lang.Throwable r5 = r3.getCause()     // Catch:{ Exception -> 0x0af9 }
            if (r5 == 0) goto L_0x027c
            throw r5     // Catch:{ Exception -> 0x0af9 }
        L_0x027c:
            throw r3     // Catch:{ Exception -> 0x0af9 }
        L_0x027d:
            r5 = r3
            goto L_0x025d
        L_0x027f:
            int r12 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0aa9 }
            int r12 = r12 >> 16
            int r12 = 42 - r12
            int r14 = android.text.TextUtils.indexOf(r3, r3, r7, r7)     // Catch:{ all -> 0x0aa9 }
            int r14 = r14 + 684
            int r15 = android.graphics.Color.blue(r7)     // Catch:{ all -> 0x0aa9 }
            char r15 = (char) r15     // Catch:{ all -> 0x0aa9 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r14, r15)     // Catch:{ all -> 0x0aa9 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x0aa9 }
            java.lang.String r14 = "hasAppUsagePermission"
            r15 = 0
            java.lang.reflect.Method r12 = r12.getMethod(r14, r15)     // Catch:{ all -> 0x0aa9 }
            java.lang.Object r12 = r12.invoke(r10, r15)     // Catch:{ all -> 0x0aa9 }
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch:{ all -> 0x0aa9 }
            boolean r12 = r12.booleanValue()     // Catch:{ all -> 0x0aa9 }
            if (r12 == 0) goto L_0x03fe
            boolean r5 = r5.isEmpty()     // Catch:{ Exception -> 0x0af9 }
            if (r5 == 0) goto L_0x036d
            java.lang.String r5 = ","
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x0363 }
            r6[r7] = r5     // Catch:{ all -> 0x0363 }
            int r5 = android.text.TextUtils.getOffsetAfter(r3, r7)     // Catch:{ all -> 0x0363 }
            int r5 = r5 + 62
            int r12 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0363 }
            int r12 = r12 >> 16
            int r12 = r12 + 11027
            int r14 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0363 }
            int r14 = r14 >> 16
            int r14 = 30574 - r14
            char r14 = (char) r14     // Catch:{ all -> 0x0363 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r12, r14)     // Catch:{ all -> 0x0363 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0363 }
            java.lang.String r12 = "getCode"
            java.lang.Class[] r14 = new java.lang.Class[r4]     // Catch:{ all -> 0x0363 }
            r14[r7] = r2     // Catch:{ all -> 0x0363 }
            java.lang.reflect.Method r5 = r5.getMethod(r12, r14)     // Catch:{ all -> 0x0363 }
            r12 = 0
            java.lang.Object r5 = r5.invoke(r12, r6)     // Catch:{ all -> 0x0363 }
            r14 = 0
            int r6 = android.widget.ExpandableListView.getPackedPositionType(r14)     // Catch:{ all -> 0x0359 }
            int r6 = 42 - r6
            int r12 = android.widget.ExpandableListView.getPackedPositionChild(r14)     // Catch:{ all -> 0x0359 }
            int r12 = r12 + 685
            int r14 = android.text.TextUtils.indexOf(r3, r3, r7, r7)     // Catch:{ all -> 0x0359 }
            char r14 = (char) r14     // Catch:{ all -> 0x0359 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r12, r14)     // Catch:{ all -> 0x0359 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0359 }
            java.lang.String r12 = "NetworkConnectionException"
            r14 = 0
            java.lang.reflect.Method r6 = r6.getMethod(r12, r14)     // Catch:{ all -> 0x0359 }
            java.lang.Object r6 = r6.invoke(r10, r14)     // Catch:{ all -> 0x0359 }
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch:{ all -> 0x0359 }
            int r6 = r6.intValue()     // Catch:{ all -> 0x0359 }
            if (r6 <= 0) goto L_0x0356
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x034c }
            r6[r7] = r5     // Catch:{ all -> 0x034c }
            long r14 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x034c }
            r18 = 0
            int r5 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            int r5 = 43 - r5
            r12 = 0
            float r14 = android.graphics.PointF.length(r12, r12)     // Catch:{ all -> 0x034c }
            int r14 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            int r14 = r14 + 9598
            r12 = 44260(0xace4, float:6.2021E-41)
            int r15 = android.widget.ExpandableListView.getPackedPositionGroup(r18)     // Catch:{ all -> 0x034c }
            int r15 = r15 + r12
            char r12 = (char) r15     // Catch:{ all -> 0x034c }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r14, r12)     // Catch:{ all -> 0x034c }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x034c }
            java.lang.Class[] r12 = new java.lang.Class[r4]     // Catch:{ all -> 0x034c }
            r12[r7] = r2     // Catch:{ all -> 0x034c }
            java.lang.reflect.Method r5 = r5.getMethod(r13, r12)     // Catch:{ all -> 0x034c }
            r12 = 0
            java.lang.Object r5 = r5.invoke(r12, r6)     // Catch:{ all -> 0x034c }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x034c }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x034c }
            if (r5 == 0) goto L_0x0356
            r5 = 1
            goto L_0x0357
        L_0x034c:
            r0 = move-exception
            r3 = r0
            java.lang.Throwable r5 = r3.getCause()     // Catch:{ Exception -> 0x0af9 }
            if (r5 == 0) goto L_0x0355
            throw r5     // Catch:{ Exception -> 0x0af9 }
        L_0x0355:
            throw r3     // Catch:{ Exception -> 0x0af9 }
        L_0x0356:
            r5 = 0
        L_0x0357:
            r6 = r5
            goto L_0x036d
        L_0x0359:
            r0 = move-exception
            r3 = r0
            java.lang.Throwable r5 = r3.getCause()     // Catch:{ Exception -> 0x0af9 }
            if (r5 == 0) goto L_0x0362
            throw r5     // Catch:{ Exception -> 0x0af9 }
        L_0x0362:
            throw r3     // Catch:{ Exception -> 0x0af9 }
        L_0x0363:
            r0 = move-exception
            r3 = r0
            java.lang.Throwable r5 = r3.getCause()     // Catch:{ Exception -> 0x0af9 }
            if (r5 == 0) goto L_0x036c
            throw r5     // Catch:{ Exception -> 0x0af9 }
        L_0x036c:
            throw r3     // Catch:{ Exception -> 0x0af9 }
        L_0x036d:
            if (r6 == 0) goto L_0x03a2
            float r5 = android.media.AudioTrack.getMinVolume()     // Catch:{ Exception -> 0x0af9 }
            r12 = 0
            int r5 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            int r5 = 43 - r5
            int r14 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ Exception -> 0x0af9 }
            r15 = 8
            int r14 = r14 >> r15
            int r14 = r14 + 846
            float r15 = android.media.AudioTrack.getMaxVolume()     // Catch:{ Exception -> 0x0af9 }
            int r15 = (r15 > r12 ? 1 : (r15 == r12 ? 0 : -1))
            int r12 = 18749 - r15
            char r12 = (char) r12     // Catch:{ Exception -> 0x0af9 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r14, r12)     // Catch:{ Exception -> 0x0af9 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x0af9 }
            java.lang.String r12 = "put"
            java.lang.reflect.Field r5 = r5.getField(r12)     // Catch:{ Exception -> 0x0af9 }
            java.lang.Object r5 = r5.get(r8)     // Catch:{ Exception -> 0x0af9 }
            java.util.Map r5 = (java.util.Map) r5     // Catch:{ Exception -> 0x0af9 }
            boolean r5 = r5.isEmpty()     // Catch:{ Exception -> 0x0af9 }
            if (r5 == 0) goto L_0x03fe
        L_0x03a2:
            long r14 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x03f4 }
            r18 = 0
            int r5 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            int r5 = 63 - r5
            long r14 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x03f4 }
            r21 = -1
            int r12 = (r14 > r21 ? 1 : (r14 == r21 ? 0 : -1))
            int r12 = 11028 - r12
            int r14 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x03f4 }
            r15 = 8
            int r14 = r14 >> r15
            int r14 = r14 + 30574
            char r14 = (char) r14     // Catch:{ all -> 0x03f4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r12, r14)     // Catch:{ all -> 0x03f4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x03f4 }
            java.lang.String r12 = "setUserPhoneNumber"
            r14 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r12, r14)     // Catch:{ all -> 0x03f4 }
            java.lang.Object r5 = r5.invoke(r14, r14)     // Catch:{ all -> 0x03f4 }
            int r12 = android.view.View.MeasureSpec.getSize(r7)     // Catch:{ Exception -> 0x0af9 }
            int r12 = r12 + 43
            int r14 = android.text.TextUtils.indexOf(r3, r3, r7)     // Catch:{ Exception -> 0x0af9 }
            int r14 = 846 - r14
            int r15 = android.graphics.ImageFormat.getBitsPerPixel(r7)     // Catch:{ Exception -> 0x0af9 }
            int r15 = 18747 - r15
            char r15 = (char) r15     // Catch:{ Exception -> 0x0af9 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r14, r15)     // Catch:{ Exception -> 0x0af9 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ Exception -> 0x0af9 }
            java.lang.String r14 = "put"
            java.lang.reflect.Field r12 = r12.getField(r14)     // Catch:{ Exception -> 0x0af9 }
            r12.set(r8, r5)     // Catch:{ Exception -> 0x0af9 }
            goto L_0x03fe
        L_0x03f4:
            r0 = move-exception
            r3 = r0
            java.lang.Throwable r5 = r3.getCause()     // Catch:{ Exception -> 0x0af9 }
            if (r5 == 0) goto L_0x03fd
            throw r5     // Catch:{ Exception -> 0x0af9 }
        L_0x03fd:
            throw r3     // Catch:{ Exception -> 0x0af9 }
        L_0x03fe:
            if (r6 == 0) goto L_0x056e
            long r5 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0564 }
            r14 = 0
            int r12 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            int r12 = r12 + 41
            long r5 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0564 }
            r14 = -1
            int r4 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            int r4 = r4 + 9597
            r5 = 44260(0xace4, float:6.2021E-41)
            int r6 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0564 }
            r14 = 8
            int r6 = r6 >> r14
            int r5 = r5 - r6
            char r5 = (char) r5     // Catch:{ all -> 0x0564 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r12, r4, r5)     // Catch:{ all -> 0x0564 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0564 }
            java.lang.String r5 = "CancelReason"
            r6 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r6)     // Catch:{ all -> 0x0564 }
            java.lang.Object r4 = r4.invoke(r6, r6)     // Catch:{ all -> 0x0564 }
            if (r4 == 0) goto L_0x0526
            int r5 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x051c }
            int r5 = r5 >> 16
            int r5 = 62 - r5
            int r6 = android.view.KeyEvent.normalizeMetaState(r7)     // Catch:{ all -> 0x051c }
            int r6 = 11027 - r6
            int r12 = android.os.Process.myTid()     // Catch:{ all -> 0x051c }
            int r12 = r12 >> 22
            int r12 = r12 + 30574
            char r12 = (char) r12     // Catch:{ all -> 0x051c }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r6, r12)     // Catch:{ all -> 0x051c }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x051c }
            java.lang.String r6 = "init"
            r12 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r6, r12)     // Catch:{ all -> 0x051c }
            java.lang.Object r5 = r5.invoke(r12, r12)     // Catch:{ all -> 0x051c }
            java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x051c }
            long r5 = r5.longValue()     // Catch:{ all -> 0x051c }
            int r12 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r7)     // Catch:{ all -> 0x0512 }
            int r12 = r12 + 32
            int r14 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0512 }
            int r14 = r14 >> 24
            int r14 = r14 + 1982
            int r15 = android.graphics.Color.red(r7)     // Catch:{ all -> 0x0512 }
            int r15 = r15 + 27539
            char r15 = (char) r15     // Catch:{ all -> 0x0512 }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r12, r14, r15)     // Catch:{ all -> 0x0512 }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x0512 }
            java.lang.String r14 = "CancelReason"
            r15 = 0
            java.lang.reflect.Method r12 = r12.getMethod(r14, r15)     // Catch:{ all -> 0x0512 }
            java.lang.Object r12 = r12.invoke(r4, r15)     // Catch:{ all -> 0x0512 }
            java.lang.Long r12 = (java.lang.Long) r12     // Catch:{ all -> 0x0512 }
            long r14 = r12.longValue()     // Catch:{ all -> 0x0512 }
            long r5 = r5 - r14
            r14 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 / r14
            int r6 = (int) r5
            if (r6 < 0) goto L_0x04ce
            int r5 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x04c4 }
            int r5 = r5 >> 16
            int r5 = r5 + 42
            int r12 = android.view.View.resolveSizeAndState(r7, r7, r7)     // Catch:{ all -> 0x04c4 }
            int r12 = 684 - r12
            int r14 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x04c4 }
            r15 = 8
            int r14 = r14 >> r15
            char r14 = (char) r14     // Catch:{ all -> 0x04c4 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r12, r14)     // Catch:{ all -> 0x04c4 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x04c4 }
            java.lang.String r12 = "NetworkConnectionException"
            r14 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r12, r14)     // Catch:{ all -> 0x04c4 }
            java.lang.Object r5 = r5.invoke(r10, r14)     // Catch:{ all -> 0x04c4 }
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch:{ all -> 0x04c4 }
            int r5 = r5.intValue()     // Catch:{ all -> 0x04c4 }
            if (r6 <= r5) goto L_0x056f
            goto L_0x04ce
        L_0x04c4:
            r0 = move-exception
            r3 = r0
            java.lang.Throwable r4 = r3.getCause()     // Catch:{ Exception -> 0x0af9 }
            if (r4 == 0) goto L_0x04cd
            throw r4     // Catch:{ Exception -> 0x0af9 }
        L_0x04cd:
            throw r3     // Catch:{ Exception -> 0x0af9 }
        L_0x04ce:
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x0508 }
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0508 }
            r5[r7] = r4     // Catch:{ all -> 0x0508 }
            int r4 = android.os.Process.myPid()     // Catch:{ all -> 0x0508 }
            int r4 = r4 >> 22
            int r4 = r4 + 42
            long r14 = android.widget.ExpandableListView.getPackedPositionForGroup(r7)     // Catch:{ all -> 0x0508 }
            r18 = 0
            int r6 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            int r6 = r6 + 9598
            r12 = 44260(0xace4, float:6.2021E-41)
            int r14 = android.os.Process.myPid()     // Catch:{ all -> 0x0508 }
            int r14 = r14 >> 22
            int r12 = r12 - r14
            char r12 = (char) r12     // Catch:{ all -> 0x0508 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r6, r12)     // Catch:{ all -> 0x0508 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0508 }
            r6 = 1
            java.lang.Class[] r12 = new java.lang.Class[r6]     // Catch:{ all -> 0x0508 }
            java.lang.Class r6 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0508 }
            r12[r7] = r6     // Catch:{ all -> 0x0508 }
            java.lang.reflect.Method r4 = r4.getMethod(r1, r12)     // Catch:{ all -> 0x0508 }
            r6 = 0
            r4.invoke(r6, r5)     // Catch:{ all -> 0x0508 }
            goto L_0x056e
        L_0x0508:
            r0 = move-exception
            r3 = r0
            java.lang.Throwable r4 = r3.getCause()     // Catch:{ Exception -> 0x0af9 }
            if (r4 == 0) goto L_0x0511
            throw r4     // Catch:{ Exception -> 0x0af9 }
        L_0x0511:
            throw r3     // Catch:{ Exception -> 0x0af9 }
        L_0x0512:
            r0 = move-exception
            r3 = r0
            java.lang.Throwable r4 = r3.getCause()     // Catch:{ Exception -> 0x0af9 }
            if (r4 == 0) goto L_0x051b
            throw r4     // Catch:{ Exception -> 0x0af9 }
        L_0x051b:
            throw r3     // Catch:{ Exception -> 0x0af9 }
        L_0x051c:
            r0 = move-exception
            r3 = r0
            java.lang.Throwable r4 = r3.getCause()     // Catch:{ Exception -> 0x0af9 }
            if (r4 == 0) goto L_0x0525
            throw r4     // Catch:{ Exception -> 0x0af9 }
        L_0x0525:
            throw r3     // Catch:{ Exception -> 0x0af9 }
        L_0x0526:
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x055a }
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x055a }
            r6[r7] = r5     // Catch:{ all -> 0x055a }
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r7)     // Catch:{ all -> 0x055a }
            int r5 = 42 - r5
            int r12 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x055a }
            int r12 = r12 >> 16
            int r12 = r12 + 9598
            r14 = 44260(0xace4, float:6.2021E-41)
            int r15 = android.graphics.Color.alpha(r7)     // Catch:{ all -> 0x055a }
            int r14 = r14 - r15
            char r14 = (char) r14     // Catch:{ all -> 0x055a }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r12, r14)     // Catch:{ all -> 0x055a }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x055a }
            r12 = 1
            java.lang.Class[] r14 = new java.lang.Class[r12]     // Catch:{ all -> 0x055a }
            java.lang.Class r12 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x055a }
            r14[r7] = r12     // Catch:{ all -> 0x055a }
            java.lang.reflect.Method r5 = r5.getMethod(r1, r14)     // Catch:{ all -> 0x055a }
            r12 = 0
            r5.invoke(r12, r6)     // Catch:{ all -> 0x055a }
            goto L_0x056f
        L_0x055a:
            r0 = move-exception
            r3 = r0
            java.lang.Throwable r4 = r3.getCause()     // Catch:{ Exception -> 0x0af9 }
            if (r4 == 0) goto L_0x0563
            throw r4     // Catch:{ Exception -> 0x0af9 }
        L_0x0563:
            throw r3     // Catch:{ Exception -> 0x0af9 }
        L_0x0564:
            r0 = move-exception
            r3 = r0
            java.lang.Throwable r4 = r3.getCause()     // Catch:{ Exception -> 0x0af9 }
            if (r4 == 0) goto L_0x056d
            throw r4     // Catch:{ Exception -> 0x0af9 }
        L_0x056d:
            throw r3     // Catch:{ Exception -> 0x0af9 }
        L_0x056e:
            r4 = 0
        L_0x056f:
            if (r4 == 0) goto L_0x05a1
            int r5 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ Exception -> 0x0af9 }
            int r5 = r5 >> 16
            int r5 = r5 + 43
            int r6 = android.graphics.drawable.Drawable.resolveOpacity(r7, r7)     // Catch:{ Exception -> 0x0af9 }
            int r6 = 846 - r6
            int r9 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ Exception -> 0x0af9 }
            r10 = 8
            int r9 = r9 >> r10
            int r9 = 18748 - r9
            char r9 = (char) r9     // Catch:{ Exception -> 0x0af9 }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r6, r9)     // Catch:{ Exception -> 0x0af9 }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ Exception -> 0x0af9 }
            java.lang.String r6 = "getCustomFields"
            java.lang.reflect.Field r5 = r5.getField(r6)     // Catch:{ Exception -> 0x0af9 }
            r5.set(r8, r4)     // Catch:{ Exception -> 0x0af9 }
            r23 = r1
            r26 = r2
            r1 = r3
            r22 = r11
            goto L_0x095f
        L_0x05a1:
            int r4 = android.view.View.resolveSizeAndState(r7, r7, r7)     // Catch:{ all -> 0x0a9c }
            int r4 = r4 + 42
            int r5 = android.view.KeyEvent.getDeadChar(r7, r7)     // Catch:{ all -> 0x0a9c }
            int r5 = r5 + 684
            r6 = 48
            int r12 = android.text.TextUtils.lastIndexOf(r3, r6, r7)     // Catch:{ all -> 0x0a9c }
            int r6 = -1 - r12
            char r6 = (char) r6     // Catch:{ all -> 0x0a9c }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r6)     // Catch:{ all -> 0x0a9c }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0a9c }
            java.lang.String r5 = "GeorequestXMLOmittedException"
            r6 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r6)     // Catch:{ all -> 0x0a9c }
            java.lang.Object r4 = r4.invoke(r10, r6)     // Catch:{ all -> 0x0a9c }
            int r5 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0a8f }
            int r5 = r5 >> 16
            int r5 = 42 - r5
            int r6 = android.view.Gravity.getAbsoluteGravity(r7, r7)     // Catch:{ all -> 0x0a8f }
            int r6 = 684 - r6
            int r12 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0a8f }
            int r12 = r12 >> 16
            char r12 = (char) r12     // Catch:{ all -> 0x0a8f }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r6, r12)     // Catch:{ all -> 0x0a8f }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x0a8f }
            java.lang.String r6 = "IGeoComplyClient$LocationServiceType"
            r12 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r6, r12)     // Catch:{ all -> 0x0a8f }
            java.lang.Object r5 = r5.invoke(r10, r12)     // Catch:{ all -> 0x0a8f }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x0a8f }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x0a8f }
            r6 = 48
            int r12 = android.text.TextUtils.indexOf(r3, r6)     // Catch:{ all -> 0x0a82 }
            int r6 = 41 - r12
            r12 = 0
            float r14 = android.util.TypedValue.complexToFraction(r7, r12, r12)     // Catch:{ all -> 0x0a82 }
            int r14 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            int r12 = 684 - r14
            int r14 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r7)     // Catch:{ all -> 0x0a82 }
            char r14 = (char) r14     // Catch:{ all -> 0x0a82 }
            java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r6, r12, r14)     // Catch:{ all -> 0x0a82 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0a82 }
            java.lang.String r12 = "IncompatibleTargetSDKVersionException"
            r14 = 0
            java.lang.reflect.Method r6 = r6.getMethod(r12, r14)     // Catch:{ all -> 0x0a82 }
            java.lang.Object r6 = r6.invoke(r10, r14)     // Catch:{ all -> 0x0a82 }
            long r14 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0a75 }
            r18 = 0
            int r12 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            int r12 = 43 - r12
            long r14 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0a75 }
            int r7 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            int r7 = 685 - r7
            int r14 = android.widget.ExpandableListView.getPackedPositionType(r18)     // Catch:{ all -> 0x0a75 }
            char r14 = (char) r14     // Catch:{ all -> 0x0a75 }
            java.lang.Object r7 = com.geocomply.client.getCode.CancelReason(r12, r7, r14)     // Catch:{ all -> 0x0a75 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0a75 }
            java.lang.String r12 = "InvalidLicenseFormatException"
            r14 = 0
            java.lang.reflect.Method r7 = r7.getMethod(r12, r14)     // Catch:{ all -> 0x0a75 }
            java.lang.Object r7 = r7.invoke(r10, r14)     // Catch:{ all -> 0x0a75 }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ all -> 0x0a75 }
            boolean r7 = r7.booleanValue()     // Catch:{ all -> 0x0a75 }
            long r14 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0a68 }
            r18 = 0
            int r12 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            int r12 = 43 - r12
            int r14 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0a68 }
            r15 = 8
            int r14 = r14 >> r15
            int r14 = r14 + 684
            int r20 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0a68 }
            r22 = r11
            int r11 = r20 >> 8
            char r11 = (char) r11     // Catch:{ all -> 0x0a68 }
            java.lang.Object r11 = com.geocomply.client.getCode.CancelReason(r12, r14, r11)     // Catch:{ all -> 0x0a68 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x0a68 }
            java.lang.String r12 = "IpError"
            r14 = 0
            java.lang.reflect.Method r11 = r11.getMethod(r12, r14)     // Catch:{ all -> 0x0a68 }
            java.lang.Object r11 = r11.invoke(r10, r14)     // Catch:{ all -> 0x0a68 }
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch:{ all -> 0x0a68 }
            boolean r11 = r11.booleanValue()     // Catch:{ all -> 0x0a68 }
            r12 = 0
            int r14 = android.text.TextUtils.getCapsMode(r3, r12, r12)     // Catch:{ all -> 0x0a5b }
            int r14 = r14 + 42
            r12 = 48
            char r15 = android.text.AndroidCharacter.getMirror(r12)     // Catch:{ all -> 0x0a5b }
            int r15 = r15 + 636
            int r12 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0a5b }
            int r12 = r12 >> 16
            char r12 = (char) r12     // Catch:{ all -> 0x0a5b }
            java.lang.Object r12 = com.geocomply.client.getCode.CancelReason(r14, r15, r12)     // Catch:{ all -> 0x0a5b }
            java.lang.Class r12 = (java.lang.Class) r12     // Catch:{ all -> 0x0a5b }
            java.lang.String r14 = "setUsed"
            r15 = 0
            java.lang.reflect.Method r12 = r12.getMethod(r14, r15)     // Catch:{ all -> 0x0a5b }
            java.lang.Object r12 = r12.invoke(r10, r15)     // Catch:{ all -> 0x0a5b }
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch:{ all -> 0x0a5b }
            boolean r12 = r12.booleanValue()     // Catch:{ all -> 0x0a5b }
            int r14 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0a4e }
            int r14 = r14 >> 16
            int r14 = 42 - r14
            r15 = 0
            int r24 = android.graphics.Color.rgb(r15, r15, r15)     // Catch:{ all -> 0x0a4e }
            r15 = -16776532(0xffffffffff0002ac, float:-1.7015506E38)
            int r15 = r15 - r24
            r23 = r1
            r1 = 48
            int r24 = android.text.TextUtils.indexOf(r3, r1)     // Catch:{ all -> 0x0a48 }
            int r1 = -1 - r24
            char r1 = (char) r1     // Catch:{ all -> 0x0a48 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r14, r15, r1)     // Catch:{ all -> 0x0a48 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0a48 }
            java.lang.String r14 = "success"
            r15 = 0
            java.lang.reflect.Method r1 = r1.getMethod(r14, r15)     // Catch:{ all -> 0x0a48 }
            java.lang.Object r1 = r1.invoke(r10, r15)     // Catch:{ all -> 0x0a48 }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x0a48 }
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x0a48 }
            int r14 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0a3a }
            int r14 = r14 >> 16
            int r14 = r14 + 42
            r15 = 0
            float r17 = android.graphics.PointF.length(r15, r15)     // Catch:{ all -> 0x0a3a }
            r24 = r8
            int r8 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            int r8 = 684 - r8
            r25 = r13
            r15 = 0
            int r13 = android.graphics.Color.blue(r15)     // Catch:{ all -> 0x0a3a }
            char r13 = (char) r13     // Catch:{ all -> 0x0a3a }
            java.lang.Object r8 = com.geocomply.client.getCode.CancelReason(r14, r8, r13)     // Catch:{ all -> 0x0a3a }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0a3a }
            java.lang.String r13 = "WorkInfo$State"
            r14 = 0
            java.lang.reflect.Method r8 = r8.getMethod(r13, r14)     // Catch:{ all -> 0x0a3a }
            java.lang.Object r8 = r8.invoke(r10, r14)     // Catch:{ all -> 0x0a3a }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x0a3a }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x0a3a }
            r13 = 0
            float r14 = android.graphics.PointF.length(r13, r13)     // Catch:{ all -> 0x0a2c }
            int r14 = (r14 > r13 ? 1 : (r14 == r13 ? 0 : -1))
            int r14 = r14 + 42
            r13 = 0
            int r15 = android.graphics.Color.argb(r13, r13, r13, r13)     // Catch:{ all -> 0x0a2c }
            int r15 = r15 + 684
            int r13 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0a2c }
            int r13 = r13 >> 16
            char r13 = (char) r13     // Catch:{ all -> 0x0a2c }
            java.lang.Object r13 = com.geocomply.client.getCode.CancelReason(r14, r15, r13)     // Catch:{ all -> 0x0a2c }
            java.lang.Class r13 = (java.lang.Class) r13     // Catch:{ all -> 0x0a2c }
            java.lang.String r14 = "isFinished"
            r15 = 0
            java.lang.reflect.Method r13 = r13.getMethod(r14, r15)     // Catch:{ all -> 0x0a2c }
            java.lang.Object r13 = r13.invoke(r10, r15)     // Catch:{ all -> 0x0a2c }
            java.lang.Boolean r13 = (java.lang.Boolean) r13     // Catch:{ all -> 0x0a2c }
            boolean r13 = r13.booleanValue()     // Catch:{ all -> 0x0a2c }
            r14 = 0
            float r15 = android.graphics.PointF.length(r14, r14)     // Catch:{ all -> 0x0a1e }
            int r15 = (r15 > r14 ? 1 : (r15 == r14 ? 0 : -1))
            int r14 = 42 - r15
            r26 = r2
            r27 = r9
            r2 = 0
            r15 = 48
            int r9 = android.text.TextUtils.lastIndexOf(r3, r15, r2)     // Catch:{ all -> 0x0a1c }
            int r2 = 683 - r9
            int r9 = android.text.TextUtils.indexOf(r3, r15)     // Catch:{ all -> 0x0a1c }
            int r9 = -1 - r9
            char r9 = (char) r9     // Catch:{ all -> 0x0a1c }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r14, r2, r9)     // Catch:{ all -> 0x0a1c }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x0a1c }
            java.lang.String r9 = "WorkInfo"
            r14 = 0
            java.lang.reflect.Method r2 = r2.getMethod(r9, r14)     // Catch:{ all -> 0x0a1c }
            java.lang.Object r2 = r2.invoke(r10, r14)     // Catch:{ all -> 0x0a1c }
            r9 = 0
            int r14 = android.view.KeyEvent.getDeadChar(r9, r9)     // Catch:{ all -> 0x0a10 }
            int r14 = 42 - r14
            float r15 = android.util.TypedValue.complexToFloat(r9)     // Catch:{ all -> 0x0a10 }
            r9 = 0
            int r15 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            int r15 = r15 + 684
            float r17 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0a10 }
            r28 = r4
            int r4 = (r17 > r9 ? 1 : (r17 == r9 ? 0 : -1))
            char r4 = (char) r4     // Catch:{ all -> 0x0a10 }
            java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r14, r15, r4)     // Catch:{ all -> 0x0a10 }
            java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x0a10 }
            java.lang.String r9 = "equals"
            r14 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r9, r14)     // Catch:{ all -> 0x0a10 }
            java.lang.Object r4 = r4.invoke(r10, r14)     // Catch:{ all -> 0x0a10 }
            r9 = 0
            int r14 = android.view.KeyEvent.normalizeMetaState(r9)     // Catch:{ all -> 0x0a04 }
            int r14 = 42 - r14
            r15 = 48
            int r9 = android.text.TextUtils.lastIndexOf(r3, r15)     // Catch:{ all -> 0x0a04 }
            int r9 = 683 - r9
            r29 = r3
            r15 = 0
            int r3 = android.view.View.resolveSizeAndState(r15, r15, r15)     // Catch:{ all -> 0x0a04 }
            char r3 = (char) r3     // Catch:{ all -> 0x0a04 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r14, r9, r3)     // Catch:{ all -> 0x0a04 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0a04 }
            java.lang.String r9 = "failure"
            r14 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r9, r14)     // Catch:{ all -> 0x0a04 }
            java.lang.Object r3 = r3.invoke(r10, r14)     // Catch:{ all -> 0x0a04 }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ all -> 0x0a04 }
            int r3 = r3.intValue()     // Catch:{ all -> 0x0a04 }
            r9 = 13
            java.lang.Object[] r9 = new java.lang.Object[r9]     // Catch:{ all -> 0x09f8 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x09f8 }
            r14 = 12
            r9[r14] = r3     // Catch:{ all -> 0x09f8 }
            r3 = 11
            r9[r3] = r4     // Catch:{ all -> 0x09f8 }
            r3 = 10
            r9[r3] = r2     // Catch:{ all -> 0x09f8 }
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r13)     // Catch:{ all -> 0x09f8 }
            r3 = 9
            r9[r3] = r2     // Catch:{ all -> 0x09f8 }
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r8)     // Catch:{ all -> 0x09f8 }
            r3 = 8
            r9[r3] = r2     // Catch:{ all -> 0x09f8 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ all -> 0x09f8 }
            r2 = 7
            r9[r2] = r1     // Catch:{ all -> 0x09f8 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r12)     // Catch:{ all -> 0x09f8 }
            r2 = 6
            r9[r2] = r1     // Catch:{ all -> 0x09f8 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r11)     // Catch:{ all -> 0x09f8 }
            r2 = 5
            r9[r2] = r1     // Catch:{ all -> 0x09f8 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r7)     // Catch:{ all -> 0x09f8 }
            r2 = 4
            r9[r2] = r1     // Catch:{ all -> 0x09f8 }
            r1 = 3
            r9[r1] = r6     // Catch:{ all -> 0x09f8 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r5)     // Catch:{ all -> 0x09f8 }
            r2 = 2
            r9[r2] = r1     // Catch:{ all -> 0x09f8 }
            r1 = 1
            r9[r1] = r28     // Catch:{ all -> 0x09f8 }
            r1 = 0
            r9[r1] = r27     // Catch:{ all -> 0x09f8 }
            int r1 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x09f8 }
            int r1 = r1 >> 16
            int r1 = 32 - r1
            r2 = 0
            int r4 = android.widget.ExpandableListView.getPackedPositionGroup(r2)     // Catch:{ all -> 0x09f8 }
            int r2 = 1982 - r4
            int r3 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x09f8 }
            int r3 = r3 >> 16
            int r3 = 27539 - r3
            char r3 = (char) r3     // Catch:{ all -> 0x09f8 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r2, r3)     // Catch:{ all -> 0x09f8 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x09f8 }
            r2 = 13
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch:{ all -> 0x09f8 }
            r3 = 0
            r2[r3] = r26     // Catch:{ all -> 0x09f8 }
            r3 = 1
            r2[r3] = r26     // Catch:{ all -> 0x09f8 }
            r3 = 2
            java.lang.Class r4 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x09f8 }
            r2[r3] = r4     // Catch:{ all -> 0x09f8 }
            r3 = 3
            r2[r3] = r26     // Catch:{ all -> 0x09f8 }
            r3 = 4
            r2[r3] = r4     // Catch:{ all -> 0x09f8 }
            r3 = 5
            r2[r3] = r4     // Catch:{ all -> 0x09f8 }
            r3 = 6
            r2[r3] = r4     // Catch:{ all -> 0x09f8 }
            r3 = 7
            r2[r3] = r4     // Catch:{ all -> 0x09f8 }
            r3 = 8
            r2[r3] = r4     // Catch:{ all -> 0x09f8 }
            r3 = 9
            r2[r3] = r4     // Catch:{ all -> 0x09f8 }
            r3 = 10
            java.lang.Class<java.util.List> r4 = java.util.List.class
            r2[r3] = r4     // Catch:{ all -> 0x09f8 }
            r3 = 11
            r2[r3] = r26     // Catch:{ all -> 0x09f8 }
            r3 = 12
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch:{ all -> 0x09f8 }
            r2[r3] = r4     // Catch:{ all -> 0x09f8 }
            r3 = r25
            java.lang.reflect.Method r1 = r1.getMethod(r3, r2)     // Catch:{ all -> 0x09f8 }
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r9)     // Catch:{ all -> 0x09f8 }
            int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ Exception -> 0x09e7 }
            int r2 = r2 >> 16
            int r2 = 43 - r2
            int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ Exception -> 0x09e7 }
            int r3 = r3 >> 16
            int r3 = 846 - r3
            r4 = 0
            int r5 = android.view.View.resolveSizeAndState(r4, r4, r4)     // Catch:{ Exception -> 0x09e7 }
            int r5 = r5 + 18748
            char r4 = (char) r5     // Catch:{ Exception -> 0x09e7 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r3, r4)     // Catch:{ Exception -> 0x09e7 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ Exception -> 0x09e7 }
            java.lang.String r3 = "getCustomFields"
            java.lang.reflect.Field r2 = r2.getField(r3)     // Catch:{ Exception -> 0x09e7 }
            r3 = r24
            r2.set(r3, r1)     // Catch:{ Exception -> 0x09e7 }
            r1 = r29
            r2 = 48
            r4 = 0
            int r2 = android.text.TextUtils.indexOf(r1, r2, r4)     // Catch:{ all -> 0x09ec }
            int r2 = 41 - r2
            float r4 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x09ec }
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            int r4 = 685 - r4
            int r5 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x09ec }
            int r5 = r5 >> 16
            char r5 = (char) r5     // Catch:{ all -> 0x09ec }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r4, r5)     // Catch:{ all -> 0x09ec }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x09ec }
            java.lang.String r4 = "NetworkConnectionException"
            r5 = 0
            java.lang.reflect.Method r2 = r2.getMethod(r4, r5)     // Catch:{ all -> 0x09ec }
            java.lang.Object r2 = r2.invoke(r10, r5)     // Catch:{ all -> 0x09ec }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x09ec }
            int r2 = r2.intValue()     // Catch:{ all -> 0x09ec }
            if (r2 <= 0) goto L_0x095f
            r2 = 0
            int r4 = android.view.KeyEvent.normalizeMetaState(r2)     // Catch:{ Exception -> 0x0959 }
            int r4 = r4 + 43
            long r5 = android.os.Process.getElapsedCpuTime()     // Catch:{ Exception -> 0x0959 }
            r7 = 0
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            int r2 = 847 - r2
            int r5 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ Exception -> 0x0959 }
            int r5 = r5 >> 16
            int r5 = r5 + 18748
            char r5 = (char) r5     // Catch:{ Exception -> 0x0959 }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r4, r2, r5)     // Catch:{ Exception -> 0x0959 }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ Exception -> 0x0959 }
            java.lang.String r4 = "getCustomFields"
            java.lang.reflect.Field r2 = r2.getField(r4)     // Catch:{ Exception -> 0x0959 }
            java.lang.Object r2 = r2.get(r3)     // Catch:{ Exception -> 0x0959 }
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x094f }
            r3 = 0
            r4[r3] = r2     // Catch:{ all -> 0x094f }
            long r5 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x094f }
            r7 = 0
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            int r2 = 43 - r2
            int r5 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x094f }
            int r5 = r5 >> 16
            int r5 = r5 + 9598
            r6 = 44260(0xace4, float:6.2021E-41)
            int r7 = android.graphics.drawable.Drawable.resolveOpacity(r3, r3)     // Catch:{ all -> 0x094f }
            int r7 = r7 + r6
            char r3 = (char) r7     // Catch:{ all -> 0x094f }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r5, r3)     // Catch:{ all -> 0x094f }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x094f }
            java.lang.String r3 = "getCode"
            r5 = 1
            java.lang.Class[] r6 = new java.lang.Class[r5]     // Catch:{ all -> 0x094f }
            r5 = 0
            int r7 = android.text.TextUtils.indexOf(r1, r1, r5)     // Catch:{ all -> 0x094f }
            int r5 = 32 - r7
            r7 = 0
            int r9 = android.widget.ExpandableListView.getPackedPositionType(r7)     // Catch:{ all -> 0x094f }
            int r9 = 1982 - r9
            long r10 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x094f }
            int r12 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            int r12 = r12 + 27538
            char r7 = (char) r12     // Catch:{ all -> 0x094f }
            java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r9, r7)     // Catch:{ all -> 0x094f }
            java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x094f }
            r7 = 0
            r6[r7] = r5     // Catch:{ all -> 0x094f }
            java.lang.reflect.Method r2 = r2.getMethod(r3, r6)     // Catch:{ all -> 0x094f }
            r3 = 0
            r2.invoke(r3, r4)     // Catch:{ all -> 0x094f }
            goto L_0x095f
        L_0x094f:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0959 }
            if (r2 == 0) goto L_0x0958
            throw r2     // Catch:{ Exception -> 0x0959 }
        L_0x0958:
            throw r1     // Catch:{ Exception -> 0x0959 }
        L_0x0959:
            r0 = move-exception
            r1 = r0
            r6 = r23
            goto L_0x0afe
        L_0x095f:
            java.lang.String r2 = "Collect device app info finished"
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x09db }
            r3 = 0
            r4[r3] = r2     // Catch:{ all -> 0x09db }
            int r2 = android.view.KeyEvent.keyCodeFromString(r1)     // Catch:{ all -> 0x09db }
            int r2 = 41 - r2
            r3 = 0
            float r5 = android.graphics.PointF.length(r3, r3)     // Catch:{ all -> 0x09db }
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            int r5 = r5 + 10024
            int r3 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x09db }
            int r3 = r3 >> 16
            int r3 = 12278 - r3
            char r3 = (char) r3     // Catch:{ all -> 0x09db }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r5, r3)     // Catch:{ all -> 0x09db }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x09db }
            r3 = 1
            java.lang.Class[] r5 = new java.lang.Class[r3]     // Catch:{ all -> 0x09db }
            r3 = 0
            r5[r3] = r26     // Catch:{ all -> 0x09db }
            r6 = r23
            java.lang.reflect.Method r2 = r2.getMethod(r6, r5)     // Catch:{ all -> 0x09d9 }
            r5 = 0
            r2.invoke(r5, r4)     // Catch:{ all -> 0x09d9 }
            java.lang.String r2 = "devicedata.appinfos.end"
            int r4 = android.view.View.MeasureSpec.getSize(r3)     // Catch:{ all -> 0x09cf }
            int r4 = 62 - r4
            int r5 = android.view.KeyEvent.getDeadChar(r3, r3)     // Catch:{ all -> 0x09cf }
            int r5 = r5 + 11027
            int r1 = android.view.KeyEvent.keyCodeFromString(r1)     // Catch:{ all -> 0x09cf }
            int r1 = 30574 - r1
            char r1 = (char) r1     // Catch:{ all -> 0x09cf }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r4, r5, r1)     // Catch:{ all -> 0x09cf }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x09cf }
            java.lang.String r3 = "init"
            r4 = 0
            java.lang.reflect.Method r1 = r1.getMethod(r3, r4)     // Catch:{ all -> 0x09cf }
            java.lang.Object r1 = r1.invoke(r4, r4)     // Catch:{ all -> 0x09cf }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x09cf }
            long r3 = r1.longValue()     // Catch:{ all -> 0x09cf }
            r1 = r22
            r1.putLong(r2, r3)     // Catch:{ Exception -> 0x0af7 }
            com.geocomply.workmanager.datatypes.Data r1 = r1.build()     // Catch:{ Exception -> 0x0af7 }
            com.geocomply.workmanager.Worker$Result r1 = com.geocomply.workmanager.Worker.Result.success(r1)
            return r1
        L_0x09cf:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x09d8
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x09d8:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x09d9:
            r0 = move-exception
            goto L_0x09de
        L_0x09db:
            r0 = move-exception
            r6 = r23
        L_0x09de:
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x09e6
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x09e6:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x09e7:
            r0 = move-exception
            r6 = r23
            goto L_0x0afd
        L_0x09ec:
            r0 = move-exception
            r6 = r23
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x09f7
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x09f7:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x09f8:
            r0 = move-exception
            r6 = r23
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0a03
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0a03:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0a04:
            r0 = move-exception
            r6 = r23
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0a0f
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0a0f:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0a10:
            r0 = move-exception
            r6 = r23
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0a1b
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0a1b:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0a1c:
            r0 = move-exception
            goto L_0x0a21
        L_0x0a1e:
            r0 = move-exception
            r26 = r2
        L_0x0a21:
            r6 = r23
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0a2b
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0a2b:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0a2c:
            r0 = move-exception
            r26 = r2
            r6 = r23
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0a39
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0a39:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0a3a:
            r0 = move-exception
            r26 = r2
            r6 = r23
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0a47
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0a47:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0a48:
            r0 = move-exception
            r26 = r2
            r6 = r23
            goto L_0x0a52
        L_0x0a4e:
            r0 = move-exception
            r6 = r1
            r26 = r2
        L_0x0a52:
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0a5a
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0a5a:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0a5b:
            r0 = move-exception
            r6 = r1
            r26 = r2
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0a67
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0a67:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0a68:
            r0 = move-exception
            r6 = r1
            r26 = r2
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0a74
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0a74:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0a75:
            r0 = move-exception
            r6 = r1
            r26 = r2
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0a81
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0a81:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0a82:
            r0 = move-exception
            r6 = r1
            r26 = r2
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0a8e
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0a8e:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0a8f:
            r0 = move-exception
            r6 = r1
            r26 = r2
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0a9b
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0a9b:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0a9c:
            r0 = move-exception
            r6 = r1
            r26 = r2
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0aa8
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0aa8:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0aa9:
            r0 = move-exception
            r6 = r1
            r26 = r2
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0ab5
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0ab5:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0ab6:
            r0 = move-exception
            r6 = r1
            r26 = r2
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0ac2
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0ac2:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0ac3:
            r0 = move-exception
            r6 = r1
            r26 = r2
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0acf
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0acf:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0ad0:
            r0 = move-exception
            r6 = r1
            r26 = r2
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0adc
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0adc:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0add:
            r0 = move-exception
            r6 = r1
            r26 = r2
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0ae9
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0ae9:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0aea:
            r0 = move-exception
            r6 = r1
            r26 = r2
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x0af7 }
            if (r2 == 0) goto L_0x0af6
            throw r2     // Catch:{ Exception -> 0x0af7 }
        L_0x0af6:
            throw r1     // Catch:{ Exception -> 0x0af7 }
        L_0x0af7:
            r0 = move-exception
            goto L_0x0afd
        L_0x0af9:
            r0 = move-exception
            r6 = r1
            r26 = r2
        L_0x0afd:
            r1 = r0
        L_0x0afe:
            java.lang.String r2 = "Collect device app info failure. An exception while checking device asynchronously. Details: {0}"
            r3 = 1
            java.lang.Object[] r4 = new java.lang.Object[r3]
            java.lang.String r3 = r1.getMessage()
            r5 = 0
            r4[r5] = r3
            r3 = 4
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ all -> 0x0b59 }
            r5 = 3
            r3[r5] = r4     // Catch:{ all -> 0x0b59 }
            r4 = 2
            r3[r4] = r2     // Catch:{ all -> 0x0b59 }
            java.lang.Boolean r2 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0b59 }
            r4 = 1
            r3[r4] = r2     // Catch:{ all -> 0x0b59 }
            r2 = 0
            r3[r2] = r1     // Catch:{ all -> 0x0b59 }
            int r1 = android.graphics.Color.argb(r2, r2, r2, r2)     // Catch:{ all -> 0x0b59 }
            int r1 = r1 + 41
            float r4 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0b59 }
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            int r4 = 10025 - r4
            int r5 = android.view.View.resolveSize(r2, r2)     // Catch:{ all -> 0x0b59 }
            int r5 = r5 + 12278
            char r2 = (char) r5     // Catch:{ all -> 0x0b59 }
            java.lang.Object r1 = com.geocomply.client.getCode.CancelReason(r1, r4, r2)     // Catch:{ all -> 0x0b59 }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x0b59 }
            r2 = 4
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch:{ all -> 0x0b59 }
            java.lang.Class<java.lang.Throwable> r4 = java.lang.Throwable.class
            r5 = 0
            r2[r5] = r4     // Catch:{ all -> 0x0b59 }
            java.lang.Class r4 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0b59 }
            r5 = 1
            r2[r5] = r4     // Catch:{ all -> 0x0b59 }
            r4 = 2
            r2[r4] = r26     // Catch:{ all -> 0x0b59 }
            r4 = 3
            java.lang.Class<java.lang.Object[]> r5 = java.lang.Object[].class
            r2[r4] = r5     // Catch:{ all -> 0x0b59 }
            java.lang.reflect.Method r1 = r1.getMethod(r6, r2)     // Catch:{ all -> 0x0b59 }
            r2 = 0
            r1.invoke(r2, r3)     // Catch:{ all -> 0x0b59 }
            com.geocomply.workmanager.Worker$Result r1 = com.geocomply.workmanager.Worker.Result.success()
            return r1
        L_0x0b59:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x0b62
            throw r2
        L_0x0b62:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.client.worker.CollectAppinfoDataWorker.doWork():com.geocomply.workmanager.Worker$Result");
    }
}
