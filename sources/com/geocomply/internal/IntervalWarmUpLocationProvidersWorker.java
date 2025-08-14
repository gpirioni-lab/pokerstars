package com.geocomply.internal;

import androidx.annotation.NonNull;
import java.util.List;

public final class IntervalWarmUpLocationProvidersWorker implements Runnable {
    private final setEventHandler getCode;

    public IntervalWarmUpLocationProvidersWorker(@NonNull setEventHandler seteventhandler) {
        this.getCode = seteventhandler;
    }

    private static boolean CancelReason(@NonNull setEventHandler seteventhandler) {
        List<setEventHandler> CustomFields = seteventhandler.CustomFields();
        boolean z10 = false;
        if (CustomFields != null) {
            for (setEventHandler next : CustomFields) {
                if (!next.put()) {
                    z10 |= CancelReason(next);
                }
            }
        }
        return valueOf(seteventhandler) | z10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:48:0x0090  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean getCode(@androidx.annotation.NonNull com.geocomply.internal.onBind r11, @androidx.annotation.NonNull java.util.List<? extends com.geocomply.workmanager.WorkRequest> r12, java.lang.String[] r13, java.lang.String r14, @androidx.annotation.NonNull com.geocomply.workmanager.datatypes.ExistingWorkPolicy r15) {
        /*
            r0 = 0
            r1 = 1
            if (r13 == 0) goto L_0x0009
            int r2 = r13.length
            if (r2 <= 0) goto L_0x0009
            r2 = 1
            goto L_0x000a
        L_0x0009:
            r2 = 0
        L_0x000a:
            com.geocomply.internal.onCreate r3 = r11.getCode()
            if (r2 == 0) goto L_0x003c
            int r4 = r13.length
            r5 = 0
            r6 = 1
            r7 = 0
            r8 = 0
        L_0x0015:
            if (r5 >= r4) goto L_0x003f
            r9 = r13[r5]
            com.geocomply.internal.onCreate r10 = r11.getCode()
            com.geocomply.workmanager.datatypes.WorkSpec r9 = r10.values(r9)
            if (r9 != 0) goto L_0x0024
            return r0
        L_0x0024:
            com.geocomply.workmanager.datatypes.WorkInfo$State r9 = r9.state
            com.geocomply.workmanager.datatypes.WorkInfo$State r10 = com.geocomply.workmanager.datatypes.WorkInfo.State.SUCCEEDED
            if (r9 != r10) goto L_0x002c
            r10 = 1
            goto L_0x002d
        L_0x002c:
            r10 = 0
        L_0x002d:
            r6 = r6 & r10
            com.geocomply.workmanager.datatypes.WorkInfo$State r10 = com.geocomply.workmanager.datatypes.WorkInfo.State.FAILED
            if (r9 != r10) goto L_0x0034
            r7 = 1
            goto L_0x0039
        L_0x0034:
            com.geocomply.workmanager.datatypes.WorkInfo$State r10 = com.geocomply.workmanager.datatypes.WorkInfo.State.CANCELLED
            if (r9 != r10) goto L_0x0039
            r8 = 1
        L_0x0039:
            int r5 = r5 + 1
            goto L_0x0015
        L_0x003c:
            r6 = 1
            r7 = 0
            r8 = 0
        L_0x003f:
            boolean r4 = android.text.TextUtils.isEmpty(r14)
            r4 = r4 ^ r1
            if (r4 == 0) goto L_0x004a
            if (r2 != 0) goto L_0x004a
            r4 = 1
            goto L_0x004b
        L_0x004a:
            r4 = 0
        L_0x004b:
            if (r4 == 0) goto L_0x0085
            java.util.List r4 = r3.getMessage(r14)
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L_0x0085
            com.geocomply.workmanager.datatypes.ExistingWorkPolicy r5 = com.geocomply.workmanager.datatypes.ExistingWorkPolicy.KEEP
            if (r15 != r5) goto L_0x0078
            java.util.Iterator r11 = r4.iterator()
        L_0x005f:
            boolean r15 = r11.hasNext()
            if (r15 == 0) goto L_0x0085
            java.lang.Object r15 = r11.next()
            java.lang.String r15 = (java.lang.String) r15
            com.geocomply.workmanager.datatypes.WorkInfo$State r15 = r3.BuildConfig(r15)
            if (r15 == 0) goto L_0x005f
            boolean r15 = r15.isFinished()
            if (r15 != 0) goto L_0x005f
            return r0
        L_0x0078:
            com.geocomply.internal.RequestGeolocationByCarbonAPIWorker$1 r15 = new com.geocomply.internal.RequestGeolocationByCarbonAPIWorker$1
            r15.<init>(r14)
            r15.run()
            r3.ClientDeviceConfigListenerNotFoundException(r14)
            r11 = 1
            goto L_0x0086
        L_0x0085:
            r11 = 0
        L_0x0086:
            java.util.Iterator r12 = r12.iterator()
        L_0x008a:
            boolean r15 = r12.hasNext()
            if (r15 == 0) goto L_0x00fe
            java.lang.Object r15 = r12.next()
            com.geocomply.workmanager.WorkRequest r15 = (com.geocomply.workmanager.WorkRequest) r15
            com.geocomply.workmanager.datatypes.WorkSpec r4 = r15.getWorkSpec()
            if (r2 == 0) goto L_0x00b0
            if (r6 != 0) goto L_0x00b0
            if (r7 == 0) goto L_0x00a5
            com.geocomply.workmanager.datatypes.WorkInfo$State r5 = com.geocomply.workmanager.datatypes.WorkInfo.State.FAILED
            r4.state = r5
            goto L_0x00b0
        L_0x00a5:
            if (r8 == 0) goto L_0x00ac
            com.geocomply.workmanager.datatypes.WorkInfo$State r5 = com.geocomply.workmanager.datatypes.WorkInfo.State.CANCELLED
            r4.state = r5
            goto L_0x00b0
        L_0x00ac:
            com.geocomply.workmanager.datatypes.WorkInfo$State r5 = com.geocomply.workmanager.datatypes.WorkInfo.State.BLOCKED
            r4.state = r5
        L_0x00b0:
            com.geocomply.workmanager.datatypes.WorkInfo$State r5 = r4.state
            com.geocomply.workmanager.datatypes.WorkInfo$State r9 = com.geocomply.workmanager.datatypes.WorkInfo.State.ENQUEUED
            if (r5 != r9) goto L_0x00b7
            r11 = 1
        L_0x00b7:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r2)
            r3.CancelReason((com.geocomply.workmanager.datatypes.WorkSpec) r4)
            boolean r4 = r5.booleanValue()
            if (r4 == 0) goto L_0x00d4
            int r4 = r13.length
            r5 = 0
        L_0x00c6:
            if (r5 >= r4) goto L_0x00d4
            r9 = r13[r5]
            java.lang.String r10 = r15.getStringId()
            r3.valueOf(r9, r10)
            int r5 = r5 + 1
            goto L_0x00c6
        L_0x00d4:
            java.util.Set r4 = r15.getTags()
            java.util.Iterator r4 = r4.iterator()
        L_0x00dc:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x00f0
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r9 = r15.getStringId()
            r3.BuildConfig((java.lang.String) r5, (java.lang.String) r9)
            goto L_0x00dc
        L_0x00f0:
            boolean r4 = android.text.TextUtils.isEmpty(r14)
            if (r4 != 0) goto L_0x008a
            java.lang.String r15 = r15.getStringId()
            r3.values((java.lang.String) r14, (java.lang.String) r15)
            goto L_0x008a
        L_0x00fe:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.IntervalWarmUpLocationProvidersWorker.getCode(com.geocomply.internal.onBind, java.util.List, java.lang.String[], java.lang.String, com.geocomply.workmanager.datatypes.ExistingWorkPolicy):boolean");
    }

    private static boolean valueOf(@NonNull setEventHandler seteventhandler) {
        boolean code = getCode(seteventhandler.BuildConfig(), seteventhandler.CancelReason(), (String[]) setEventHandler.values(seteventhandler).toArray(new String[0]), seteventhandler.getCode(), seteventhandler.values());
        seteventhandler.fromCode();
        return code;
    }

    private boolean values() {
        return CancelReason(this.getCode);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r11 = this;
            r0 = 1
            r1 = 0
            com.geocomply.internal.setEventHandler r2 = r11.getCode     // Catch:{ all -> 0x0057 }
            boolean r2 = r2.ClientDeviceConfigListenerNotFoundException()     // Catch:{ all -> 0x0057 }
            if (r2 != 0) goto L_0x0045
            boolean r2 = r11.values()     // Catch:{ all -> 0x0057 }
            if (r2 == 0) goto L_0x0044
            com.geocomply.internal.setEventHandler r2 = r11.getCode     // Catch:{ all -> 0x0057 }
            com.geocomply.internal.onBind r2 = r2.BuildConfig()     // Catch:{ all -> 0x0057 }
            com.geocomply.internal.onCreate r3 = r2.getCode()     // Catch:{ all -> 0x0057 }
            com.geocomply.internal.setEventHandler r4 = r11.getCode     // Catch:{ all -> 0x0057 }
            java.util.List r4 = r4.valueOf()     // Catch:{ all -> 0x0057 }
            java.util.List r3 = r3.valueOf((java.util.List<java.lang.String>) r4)     // Catch:{ all -> 0x0057 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x0057 }
        L_0x0028:
            boolean r4 = r3.hasNext()     // Catch:{ all -> 0x0057 }
            if (r4 == 0) goto L_0x0044
            java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x0057 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0057 }
            com.geocomply.internal.onCreate r5 = r2.getCode()     // Catch:{ all -> 0x0057 }
            com.geocomply.workmanager.datatypes.WorkInfo$State r5 = r5.BuildConfig(r4)     // Catch:{ all -> 0x0057 }
            com.geocomply.workmanager.datatypes.WorkInfo$State r6 = com.geocomply.workmanager.datatypes.WorkInfo.State.ENQUEUED     // Catch:{ all -> 0x0057 }
            if (r5 != r6) goto L_0x0028
            r2.CancelReason(r4)     // Catch:{ all -> 0x0057 }
            goto L_0x0028
        L_0x0044:
            return
        L_0x0045:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0057 }
            java.lang.String r3 = "WorkContinuation has cycles (%s)"
            java.lang.Object[] r4 = new java.lang.Object[r0]     // Catch:{ all -> 0x0057 }
            com.geocomply.internal.setEventHandler r5 = r11.getCode     // Catch:{ all -> 0x0057 }
            r4[r1] = r5     // Catch:{ all -> 0x0057 }
            java.lang.String r3 = java.lang.String.format(r3, r4)     // Catch:{ all -> 0x0057 }
            r2.<init>(r3)     // Catch:{ all -> 0x0057 }
            throw r2     // Catch:{ all -> 0x0057 }
        L_0x0057:
            r2 = move-exception
            java.lang.String r3 = "An error occurred while EnqueueRunnable. Details: {0}."
            java.lang.Object[] r4 = new java.lang.Object[r0]
            java.lang.String r5 = r2.getMessage()
            r4[r1] = r5
            r5 = 3
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x00a6 }
            r7 = 2
            r6[r7] = r4     // Catch:{ all -> 0x00a6 }
            r6[r0] = r3     // Catch:{ all -> 0x00a6 }
            r6[r1] = r2     // Catch:{ all -> 0x00a6 }
            long r3 = android.widget.ExpandableListView.getPackedPositionForGroup(r1)     // Catch:{ all -> 0x00a6 }
            r8 = 0
            int r10 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            int r10 = r10 + 41
            int r3 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x00a6 }
            byte r3 = (byte) r3     // Catch:{ all -> 0x00a6 }
            int r3 = 10023 - r3
            int r4 = android.widget.ExpandableListView.getPackedPositionGroup(r8)     // Catch:{ all -> 0x00a6 }
            int r4 = r4 + 12278
            char r4 = (char) r4     // Catch:{ all -> 0x00a6 }
            java.lang.Object r3 = com.geocomply.client.getCode.CancelReason(r10, r3, r4)     // Catch:{ all -> 0x00a6 }
            java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x00a6 }
            java.lang.String r4 = "values"
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x00a6 }
            java.lang.Class<java.lang.Throwable> r8 = java.lang.Throwable.class
            r5[r1] = r8     // Catch:{ all -> 0x00a6 }
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            r5[r0] = r1     // Catch:{ all -> 0x00a6 }
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            r5[r7] = r0     // Catch:{ all -> 0x00a6 }
            java.lang.reflect.Method r0 = r3.getMethod(r4, r5)     // Catch:{ all -> 0x00a6 }
            r1 = 0
            r0.invoke(r1, r6)     // Catch:{ all -> 0x00a6 }
            r2.printStackTrace()
            return
        L_0x00a6:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x00ae
            throw r1
        L_0x00ae:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.IntervalWarmUpLocationProvidersWorker.run():void");
    }
}
