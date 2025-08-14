package com.geocomply.internal;

import android.content.Context;
import java.lang.ref.WeakReference;

public final class GeoComplyClientIpChangeListener {
    public static boolean values = false;

    public static class getCode extends Thread {
        private static long CancelReason = 0;
        private static int fromCode = 0;
        private static final Object getCode = new Object();
        private static int getMessage = 1;
        private static char[] valueOf;
        private final WeakReference<Context> BuildConfig;
        private final String values;

        static {
            getCode();
            int i10 = fromCode + 21;
            getMessage = i10 % 128;
            int i11 = i10 % 2;
        }

        public getCode(Context context, String str) {
            this.BuildConfig = new WeakReference<>(context);
            this.values = str;
        }

        private static void CancelReason(char c10, int i10, int i11, Object[] objArr) {
            String str;
            synchronized (cancelWorkContinuation.BuildConfig) {
                char[] cArr = new char[i11];
                cancelWorkContinuation.values = 0;
                while (true) {
                    int i12 = cancelWorkContinuation.values;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((int) ((((long) valueOf[i10 + i12]) ^ (((long) i12) * CancelReason)) ^ ((long) c10)));
                        cancelWorkContinuation.values = i12 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            }
            objArr[0] = str;
        }

        static void getCode() {
            valueOf = new char[]{27233, 56223, 2537, 32710, 44350, 4961, 16670, 46773, 58501, 10987, 38973, 52756, 15472, 25101, 54146, 502, 30677, 42276, 60234, 22878, 36537, 64657, 8934, 36920, 50708, 13369, 31263, 44011, 25952, 54512, 1665, 28807, 41541, 7176, 20024, 47564, 60384, 9604, 38750, 49473, 13065, 27943, 56561, 3736, 30884, 43645, 58475, 22070, 33233, 62381, 11739, 40735, 31907, 52589, 7937, 26933, 48090, 1432, 22424, 41034, 62064, 15389, 36558, 55537, 'A', 45495, 25490, 5614, 50966, 31055, 11129, 56477, 36584, 16590, 61977, 42032, 22105, 2167, 47532, 27602, 7668, 53065, 33077, 13171, 58525, 38561, 18627, 64095, 44081, 24159, 4217, 49542, 29646, 9697, 55047, 35113, 15175, 60633, 40608, 20686, 742, 46130, 26201, 6267, 51656, 31669, 11763, 57118, 37161, 17163, 62686, 42643, 22741, 2813, 48131, 28242, 8312, 53662, 33788, 13759, 59139, 39265, 19287, 64813};
            CancelReason = 167795544364069337L;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: java.lang.Object[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v24, resolved type: java.lang.Object[]} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void run() {
            /*
                r18 = this;
                r1 = r18
                java.lang.Class<java.lang.String> r2 = java.lang.String.class
                java.lang.Object r3 = getCode
                monitor-enter(r3)
                r4 = 0
                r7 = 48
                r8 = 0
                r9 = 2
                r10 = 1
                r11 = 0
                java.lang.ref.WeakReference<android.content.Context> r0 = r1.BuildConfig     // Catch:{ Exception -> 0x01fe }
                java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x01fe }
                android.content.Context r0 = (android.content.Context) r0     // Catch:{ Exception -> 0x01fe }
                if (r0 == 0) goto L_0x0267
                java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x01f3 }
                r12[r11] = r0     // Catch:{ all -> 0x01f3 }
                java.lang.String r13 = ""
                java.lang.String r14 = ""
                int r13 = android.text.TextUtils.indexOf(r13, r14)     // Catch:{ all -> 0x01f3 }
                int r13 = 42 - r13
                int r14 = android.graphics.ImageFormat.getBitsPerPixel(r11)     // Catch:{ all -> 0x01f3 }
                int r14 = 9597 - r14
                r15 = 0
                float r16 = android.util.TypedValue.complexToFraction(r11, r15, r15)     // Catch:{ all -> 0x01f3 }
                r17 = 44260(0xace4, float:6.2021E-41)
                int r16 = (r16 > r15 ? 1 : (r16 == r15 ? 0 : -1))
                int r6 = r16 + r17
                char r6 = (char) r6     // Catch:{ all -> 0x01f3 }
                java.lang.Object r6 = com.geocomply.client.getCode.CancelReason(r13, r14, r6)     // Catch:{ all -> 0x01f3 }
                java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x01f3 }
                java.lang.String r13 = "CancelReason"
                java.lang.Class[] r14 = new java.lang.Class[r10]     // Catch:{ all -> 0x01f3 }
                java.lang.Class<android.content.Context> r16 = android.content.Context.class
                r14[r11] = r16     // Catch:{ all -> 0x01f3 }
                java.lang.reflect.Method r6 = r6.getMethod(r13, r14)     // Catch:{ all -> 0x01f3 }
                r6.invoke(r8, r12)     // Catch:{ all -> 0x01f3 }
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01fe }
                r6.<init>()     // Catch:{ Exception -> 0x01fe }
                int r12 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ Exception -> 0x01fe }
                int r12 = r12 >> 16
                int r12 = 27176 - r12
                char r12 = (char) r12     // Catch:{ Exception -> 0x01fe }
                long r13 = android.widget.ExpandableListView.getPackedPositionForChild(r11, r11)     // Catch:{ Exception -> 0x01fe }
                int r16 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
                int r13 = -1 - r16
                int r14 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ Exception -> 0x01fe }
                int r14 = r14 >> 16
                int r14 = 28 - r14
                java.lang.Object[] r4 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x01fe }
                CancelReason(r12, r13, r14, r4)     // Catch:{ Exception -> 0x01fe }
                r4 = r4[r11]     // Catch:{ Exception -> 0x01fe }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x01fe }
                java.lang.String r4 = r4.intern()     // Catch:{ Exception -> 0x01fe }
                r6.append(r4)     // Catch:{ Exception -> 0x01fe }
                java.lang.String r4 = r1.values     // Catch:{ Exception -> 0x01fe }
                r6.append(r4)     // Catch:{ Exception -> 0x01fe }
                int r4 = android.view.View.MeasureSpec.getSize(r11)     // Catch:{ Exception -> 0x01fe }
                int r4 = 25920 - r4
                char r4 = (char) r4     // Catch:{ Exception -> 0x01fe }
                java.lang.String r5 = ""
                int r5 = android.os.Process.getGidForName(r5)     // Catch:{ Exception -> 0x01fe }
                int r5 = r5 + 29
                float r12 = android.util.TypedValue.complexToFloat(r11)     // Catch:{ Exception -> 0x01fe }
                int r12 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
                int r12 = 24 - r12
                java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x01fe }
                CancelReason(r4, r5, r12, r13)     // Catch:{ Exception -> 0x01fe }
                r4 = r13[r11]     // Catch:{ Exception -> 0x01fe }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x01fe }
                java.lang.String r4 = r4.intern()     // Catch:{ Exception -> 0x01fe }
                r6.append(r4)     // Catch:{ Exception -> 0x01fe }
                boolean r4 = com.geocomply.internal.GeoComplyClientIpChangeListener.values     // Catch:{ Exception -> 0x01fe }
                r6.append(r4)     // Catch:{ Exception -> 0x01fe }
                java.lang.String r4 = r6.toString()     // Catch:{ Exception -> 0x01fe }
                java.lang.Object[] r5 = new java.lang.Object[r10]     // Catch:{ all -> 0x01ea }
                r5[r11] = r4     // Catch:{ all -> 0x01ea }
                int r4 = android.graphics.Color.red(r11)     // Catch:{ all -> 0x01ea }
                int r4 = r4 + 41
                java.lang.String r6 = ""
                int r6 = android.text.TextUtils.getOffsetAfter(r6, r11)     // Catch:{ all -> 0x01ea }
                int r6 = r6 + 10024
                java.lang.String r12 = ""
                java.lang.String r13 = ""
                int r12 = android.text.TextUtils.indexOf(r12, r13)     // Catch:{ all -> 0x01ea }
                int r12 = r12 + 12278
                char r12 = (char) r12     // Catch:{ all -> 0x01ea }
                java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r6, r12)     // Catch:{ all -> 0x01ea }
                java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x01ea }
                java.lang.String r6 = "values"
                java.lang.Class[] r12 = new java.lang.Class[r10]     // Catch:{ all -> 0x01ea }
                r12[r11] = r2     // Catch:{ all -> 0x01ea }
                java.lang.reflect.Method r4 = r4.getMethod(r6, r12)     // Catch:{ all -> 0x01ea }
                r4.invoke(r8, r5)     // Catch:{ all -> 0x01ea }
                boolean r4 = com.geocomply.internal.GeoComplyClientIpChangeListener.values     // Catch:{ Exception -> 0x01fe }
                if (r4 != 0) goto L_0x01e6
                java.lang.Object[] r4 = new java.lang.Object[r10]     // Catch:{ all -> 0x01dd }
                r4[r11] = r0     // Catch:{ all -> 0x01dd }
                int r5 = android.graphics.Color.red(r11)     // Catch:{ all -> 0x01dd }
                int r5 = 42 - r5
                java.lang.String r6 = ""
                int r6 = android.text.TextUtils.lastIndexOf(r6, r7)     // Catch:{ all -> 0x01dd }
                int r6 = 9597 - r6
                int r12 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x01dd }
                int r12 = r12 >> 16
                int r12 = r17 - r12
                char r12 = (char) r12     // Catch:{ all -> 0x01dd }
                java.lang.Object r5 = com.geocomply.client.getCode.CancelReason(r5, r6, r12)     // Catch:{ all -> 0x01dd }
                java.lang.Class r5 = (java.lang.Class) r5     // Catch:{ all -> 0x01dd }
                java.lang.String r6 = "remove"
                java.lang.Class[] r12 = new java.lang.Class[r10]     // Catch:{ all -> 0x01dd }
                java.lang.Class<android.content.Context> r13 = android.content.Context.class
                r12[r11] = r13     // Catch:{ all -> 0x01dd }
                java.lang.reflect.Method r5 = r5.getMethod(r6, r12)     // Catch:{ all -> 0x01dd }
                java.lang.Object r4 = r5.invoke(r8, r4)     // Catch:{ all -> 0x01dd }
                java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x01dd }
                boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x01dd }
                if (r4 == 0) goto L_0x01e6
                java.lang.String r4 = r1.values     // Catch:{ Exception -> 0x01fe }
                java.lang.Object[] r5 = new java.lang.Object[r9]     // Catch:{ all -> 0x01d4 }
                r5[r10] = r4     // Catch:{ all -> 0x01d4 }
                r5[r11] = r0     // Catch:{ all -> 0x01d4 }
                int r0 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x01d4 }
                int r0 = r0 >> 16
                int r0 = r0 + 62
                java.lang.String r4 = ""
                java.lang.String r6 = ""
                int r4 = android.text.TextUtils.indexOf(r4, r6)     // Catch:{ all -> 0x01d4 }
                int r4 = 11027 - r4
                long r12 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x01d4 }
                r14 = 0
                int r6 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                int r6 = 30575 - r6
                char r6 = (char) r6     // Catch:{ all -> 0x01d4 }
                java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r6)     // Catch:{ all -> 0x01d4 }
                java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x01d4 }
                java.lang.String r4 = "BuildConfig"
                java.lang.Class[] r6 = new java.lang.Class[r9]     // Catch:{ all -> 0x01d4 }
                java.lang.Class<android.content.Context> r12 = android.content.Context.class
                r6[r11] = r12     // Catch:{ all -> 0x01d4 }
                r6[r10] = r2     // Catch:{ all -> 0x01d4 }
                java.lang.reflect.Method r0 = r0.getMethod(r4, r6)     // Catch:{ all -> 0x01d4 }
                java.lang.Object r0 = r0.invoke(r8, r5)     // Catch:{ all -> 0x01d4 }
                java.lang.ref.WeakReference<android.content.Context> r4 = r1.BuildConfig     // Catch:{ Exception -> 0x01fe }
                java.lang.Object r4 = r4.get()     // Catch:{ Exception -> 0x01fe }
                android.content.Context r4 = (android.content.Context) r4     // Catch:{ Exception -> 0x01fe }
                java.lang.String r5 = ""
                int r5 = android.text.TextUtils.getOffsetAfter(r5, r11)     // Catch:{ Exception -> 0x01fe }
                int r5 = r5 + 31953
                char r5 = (char) r5     // Catch:{ Exception -> 0x01fe }
                int r6 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ Exception -> 0x01fe }
                int r6 = r6 >> 16
                int r6 = 52 - r6
                int r12 = android.graphics.Color.blue(r11)     // Catch:{ Exception -> 0x01fe }
                int r12 = 12 - r12
                java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x01fe }
                CancelReason(r5, r6, r12, r13)     // Catch:{ Exception -> 0x01fe }
                r5 = r13[r11]     // Catch:{ Exception -> 0x01fe }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x01fe }
                java.lang.String r5 = r5.intern()     // Catch:{ Exception -> 0x01fe }
                java.lang.String[] r6 = new java.lang.String[r10]     // Catch:{ Exception -> 0x01fe }
                r6[r11] = r0     // Catch:{ Exception -> 0x01fe }
                r12 = 3
                java.lang.Object[] r0 = new java.lang.Object[r12]     // Catch:{ all -> 0x01cb }
                r0[r9] = r6     // Catch:{ all -> 0x01cb }
                r0[r10] = r5     // Catch:{ all -> 0x01cb }
                r0[r11] = r4     // Catch:{ all -> 0x01cb }
                java.lang.String r4 = ""
                int r4 = android.text.TextUtils.getOffsetAfter(r4, r11)     // Catch:{ all -> 0x01cb }
                int r4 = r4 + 54
                java.lang.String r5 = ""
                int r5 = android.text.TextUtils.indexOf(r5, r7, r11, r11)     // Catch:{ all -> 0x01cb }
                int r5 = r5 + 9820
                java.lang.String r6 = ""
                int r6 = android.text.TextUtils.lastIndexOf(r6, r7, r11, r11)     // Catch:{ all -> 0x01cb }
                int r6 = r6 + 5591
                char r6 = (char) r6     // Catch:{ all -> 0x01cb }
                java.lang.Object r4 = com.geocomply.client.getCode.CancelReason(r4, r5, r6)     // Catch:{ all -> 0x01cb }
                java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x01cb }
                java.lang.String r5 = "valueOf"
                r6 = 3
                java.lang.Class[] r12 = new java.lang.Class[r6]     // Catch:{ all -> 0x01cb }
                java.lang.Class<android.content.Context> r6 = android.content.Context.class
                r12[r11] = r6     // Catch:{ all -> 0x01cb }
                r12[r10] = r2     // Catch:{ all -> 0x01cb }
                java.lang.Class<java.lang.String[]> r6 = java.lang.String[].class
                r12[r9] = r6     // Catch:{ all -> 0x01cb }
                java.lang.reflect.Method r4 = r4.getMethod(r5, r12)     // Catch:{ all -> 0x01cb }
                r4.invoke(r8, r0)     // Catch:{ all -> 0x01cb }
                goto L_0x01e6
            L_0x01cb:
                r0 = move-exception
                java.lang.Throwable r4 = r0.getCause()     // Catch:{ Exception -> 0x01fe }
                if (r4 == 0) goto L_0x01d3
                throw r4     // Catch:{ Exception -> 0x01fe }
            L_0x01d3:
                throw r0     // Catch:{ Exception -> 0x01fe }
            L_0x01d4:
                r0 = move-exception
                java.lang.Throwable r4 = r0.getCause()     // Catch:{ Exception -> 0x01fe }
                if (r4 == 0) goto L_0x01dc
                throw r4     // Catch:{ Exception -> 0x01fe }
            L_0x01dc:
                throw r0     // Catch:{ Exception -> 0x01fe }
            L_0x01dd:
                r0 = move-exception
                java.lang.Throwable r4 = r0.getCause()     // Catch:{ Exception -> 0x01fe }
                if (r4 == 0) goto L_0x01e5
                throw r4     // Catch:{ Exception -> 0x01fe }
            L_0x01e5:
                throw r0     // Catch:{ Exception -> 0x01fe }
            L_0x01e6:
                com.geocomply.internal.GeoComplyClientIpChangeListener.values = r10     // Catch:{ Exception -> 0x01fe }
                goto L_0x0267
            L_0x01ea:
                r0 = move-exception
                java.lang.Throwable r4 = r0.getCause()     // Catch:{ Exception -> 0x01fe }
                if (r4 == 0) goto L_0x01f2
                throw r4     // Catch:{ Exception -> 0x01fe }
            L_0x01f2:
                throw r0     // Catch:{ Exception -> 0x01fe }
            L_0x01f3:
                r0 = move-exception
                java.lang.Throwable r4 = r0.getCause()     // Catch:{ Exception -> 0x01fe }
                if (r4 == 0) goto L_0x01fb
                throw r4     // Catch:{ Exception -> 0x01fe }
            L_0x01fb:
                throw r0     // Catch:{ Exception -> 0x01fe }
            L_0x01fc:
                r0 = move-exception
                goto L_0x0272
            L_0x01fe:
                r0 = move-exception
                char r4 = android.text.AndroidCharacter.getMirror(r7)     // Catch:{ all -> 0x01fc }
                int r4 = r4 + -48
                char r4 = (char) r4     // Catch:{ all -> 0x01fc }
                long r5 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x01fc }
                r12 = 0
                int r7 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
                int r5 = 65 - r7
                int r6 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x01fc }
                int r6 = r6 >> 16
                int r6 = r6 + 60
                java.lang.Object[] r7 = new java.lang.Object[r10]     // Catch:{ all -> 0x01fc }
                CancelReason(r4, r5, r6, r7)     // Catch:{ all -> 0x01fc }
                r4 = r7[r11]     // Catch:{ all -> 0x01fc }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x01fc }
                java.lang.String r4 = r4.intern()     // Catch:{ all -> 0x01fc }
                java.lang.Object[] r5 = new java.lang.Object[r10]     // Catch:{ all -> 0x01fc }
                java.lang.String r6 = r0.getMessage()     // Catch:{ all -> 0x01fc }
                r5[r11] = r6     // Catch:{ all -> 0x01fc }
                r6 = 3
                java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x0269 }
                r7[r9] = r5     // Catch:{ all -> 0x0269 }
                r7[r10] = r4     // Catch:{ all -> 0x0269 }
                r7[r11] = r0     // Catch:{ all -> 0x0269 }
                int r0 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0269 }
                int r0 = r0 >> 16
                int r0 = 41 - r0
                int r4 = android.graphics.Color.red(r11)     // Catch:{ all -> 0x0269 }
                int r4 = 10024 - r4
                int r5 = android.graphics.drawable.Drawable.resolveOpacity(r11, r11)     // Catch:{ all -> 0x0269 }
                int r5 = 12278 - r5
                char r5 = (char) r5     // Catch:{ all -> 0x0269 }
                java.lang.Object r0 = com.geocomply.client.getCode.CancelReason(r0, r4, r5)     // Catch:{ all -> 0x0269 }
                java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0269 }
                java.lang.String r4 = "values"
                r5 = 3
                java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x0269 }
                java.lang.Class<java.lang.Throwable> r6 = java.lang.Throwable.class
                r5[r11] = r6     // Catch:{ all -> 0x0269 }
                r5[r10] = r2     // Catch:{ all -> 0x0269 }
                java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
                r5[r9] = r2     // Catch:{ all -> 0x0269 }
                java.lang.reflect.Method r0 = r0.getMethod(r4, r5)     // Catch:{ all -> 0x0269 }
                r0.invoke(r8, r7)     // Catch:{ all -> 0x0269 }
            L_0x0267:
                monitor-exit(r3)     // Catch:{ all -> 0x01fc }
                return
            L_0x0269:
                r0 = move-exception
                java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x01fc }
                if (r2 == 0) goto L_0x0271
                throw r2     // Catch:{ all -> 0x01fc }
            L_0x0271:
                throw r0     // Catch:{ all -> 0x01fc }
            L_0x0272:
                monitor-exit(r3)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.GeoComplyClientIpChangeListener.getCode.run():void");
        }
    }
}
