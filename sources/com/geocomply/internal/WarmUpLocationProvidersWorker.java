package com.geocomply.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.geocomply.workmanager.Worker;
import com.geocomply.workmanager.datatypes.WorkInfo;
import com.geocomply.workmanager.datatypes.WorkSpec;
import com.geocomply.workmanager.datatypes.WorkerParameters;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public final class WarmUpLocationProvidersWorker implements Runnable {
    private final Context BuildConfig;
    private WorkSpec CancelReason;
    private Worker ClientDeviceConfigListenerNotFoundException;
    private volatile boolean getCode;
    private final List<String> getMessage;
    private int put = 0;
    private final onCreate valueOf;
    private final String values;

    public static class BuildConfig {
        onCreate CancelReason;
        String getCode;
        Context valueOf;

        public BuildConfig(@NonNull Context context, @NonNull onCreate oncreate, @NonNull String str) {
            this.valueOf = context.getApplicationContext();
            this.CancelReason = oncreate;
            this.getCode = str;
        }

        public final WarmUpLocationProvidersWorker BuildConfig() {
            return new WarmUpLocationProvidersWorker(this);
        }
    }

    WarmUpLocationProvidersWorker(@NonNull BuildConfig buildConfig) {
        this.BuildConfig = buildConfig.valueOf;
        String str = buildConfig.getCode;
        this.values = str;
        onCreate oncreate = buildConfig.CancelReason;
        this.valueOf = oncreate;
        this.getMessage = oncreate.put(str);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void BuildConfig() {
        /*
            r11 = this;
            boolean r0 = r11.getCode
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            com.geocomply.internal.onCreate r0 = r11.valueOf
            java.lang.String r1 = r11.values
            com.geocomply.workmanager.datatypes.WorkSpec r0 = r0.values(r1)
            r11.CancelReason = r0
            if (r0 == 0) goto L_0x00fe
            com.geocomply.workmanager.datatypes.WorkInfo$State r0 = r0.state
            com.geocomply.workmanager.datatypes.WorkInfo$State r1 = com.geocomply.workmanager.datatypes.WorkInfo.State.ENQUEUED
            if (r0 == r1) goto L_0x0019
            goto L_0x00fe
        L_0x0019:
            com.geocomply.workmanager.Worker r0 = r11.ClientDeviceConfigListenerNotFoundException
            if (r0 != 0) goto L_0x0056
            com.geocomply.internal.OneTimeWorkRequest$Builder r0 = new com.geocomply.internal.OneTimeWorkRequest$Builder
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.geocomply.workmanager.datatypes.WorkSpec r2 = r11.CancelReason
            com.geocomply.workmanager.datatypes.Data r2 = r2.input
            r1.add(r2)
            com.geocomply.internal.onCreate r2 = r11.valueOf
            java.lang.String r3 = r11.values
            java.util.List r2 = r2.getCode(r3)
            r1.addAll(r2)
            com.geocomply.workmanager.datatypes.Data r0 = r0.BuildConfig(r1)
            com.geocomply.workmanager.datatypes.WorkerParameters r1 = new com.geocomply.workmanager.datatypes.WorkerParameters
            java.lang.String r2 = r11.values
            java.util.UUID r2 = java.util.UUID.fromString(r2)
            java.util.List<java.lang.String> r3 = r11.getMessage
            int r4 = r11.put
            r1.<init>(r2, r0, r3, r4)
            com.geocomply.workmanager.datatypes.WorkSpec r0 = r11.CancelReason
            java.lang.String r0 = r0.workerClassName
            com.geocomply.workmanager.Worker r0 = r11.CancelReason(r0, r1)
            r11.ClientDeviceConfigListenerNotFoundException = r0
        L_0x0056:
            com.geocomply.workmanager.Worker r0 = r11.ClientDeviceConfigListenerNotFoundException
            if (r0 == 0) goto L_0x00f6
            boolean r0 = r0.isUsed()
            if (r0 == 0) goto L_0x0062
            goto L_0x00f6
        L_0x0062:
            com.geocomply.workmanager.Worker r0 = r11.ClientDeviceConfigListenerNotFoundException
            r0.setUsed()
            boolean r0 = r11.values()
            if (r0 == 0) goto L_0x00f5
            com.geocomply.workmanager.datatypes.WorkSpec r0 = r11.CancelReason
            long r0 = r0.initialDelay
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x00e7
            int r0 = r11.put
            r1 = 1
            if (r0 > r1) goto L_0x00e7
            monitor-enter(r11)     // Catch:{ Exception -> 0x0089 }
            com.geocomply.workmanager.datatypes.WorkSpec r0 = r11.CancelReason     // Catch:{ all -> 0x0086 }
            long r2 = r0.initialDelay     // Catch:{ all -> 0x0086 }
            r11.wait(r2)     // Catch:{ all -> 0x0086 }
            monitor-exit(r11)     // Catch:{ all -> 0x0086 }
            goto L_0x00e7
        L_0x0086:
            r0 = move-exception
            monitor-exit(r11)     // Catch:{ Exception -> 0x0089 }
            throw r0     // Catch:{ Exception -> 0x0089 }
        L_0x0089:
            r0 = move-exception
            java.lang.String r2 = "An error occurred while delay a worker. Details: {0}."
            java.lang.Object[] r3 = new java.lang.Object[r1]
            java.lang.String r4 = r0.getMessage()
            r5 = 0
            r3[r5] = r4
            r4 = 3
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x00de }
            r7 = 2
            r6[r7] = r3     // Catch:{ all -> 0x00de }
            r6[r1] = r2     // Catch:{ all -> 0x00de }
            r6[r5] = r0     // Catch:{ all -> 0x00de }
            long r2 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x00de }
            r8 = -1
            int r10 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            int r2 = 42 - r10
            int r3 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x00de }
            int r3 = r3 >> 16
            int r3 = r3 + 10024
            java.lang.String r8 = ""
            r9 = 48
            int r8 = android.text.TextUtils.lastIndexOf(r8, r9, r5)     // Catch:{ all -> 0x00de }
            int r8 = r8 + 12279
            char r8 = (char) r8     // Catch:{ all -> 0x00de }
            java.lang.Object r2 = com.geocomply.client.getCode.CancelReason(r2, r3, r8)     // Catch:{ all -> 0x00de }
            java.lang.Class r2 = (java.lang.Class) r2     // Catch:{ all -> 0x00de }
            java.lang.String r3 = "values"
            java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch:{ all -> 0x00de }
            java.lang.Class<java.lang.Throwable> r8 = java.lang.Throwable.class
            r4[r5] = r8     // Catch:{ all -> 0x00de }
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r4[r1] = r5     // Catch:{ all -> 0x00de }
            java.lang.Class<java.lang.Object[]> r1 = java.lang.Object[].class
            r4[r7] = r1     // Catch:{ all -> 0x00de }
            java.lang.reflect.Method r1 = r2.getMethod(r3, r4)     // Catch:{ all -> 0x00de }
            r2 = 0
            r1.invoke(r2, r6)     // Catch:{ all -> 0x00de }
            r0.printStackTrace()
            goto L_0x00e7
        L_0x00de:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x00e6
            throw r1
        L_0x00e6:
            throw r0
        L_0x00e7:
            boolean r0 = r11.getCode
            if (r0 == 0) goto L_0x00ec
            return
        L_0x00ec:
            com.geocomply.workmanager.Worker r0 = r11.ClientDeviceConfigListenerNotFoundException
            com.geocomply.workmanager.Worker$Result r0 = r0.doWork()
            r11.BuildConfig(r0)
        L_0x00f5:
            return
        L_0x00f6:
            com.geocomply.workmanager.Worker$Result$Failure r0 = new com.geocomply.workmanager.Worker$Result$Failure
            r0.<init>()
            r11.values(r0)
        L_0x00fe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.WarmUpLocationProvidersWorker.BuildConfig():void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.geocomply.workmanager.Worker CancelReason(@androidx.annotation.NonNull java.lang.String r13, @androidx.annotation.NonNull com.geocomply.workmanager.datatypes.WorkerParameters r14) {
        /*
            r12 = this;
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.lang.String r2 = "values"
            java.lang.String r3 = "An error occurred while createWorker. Details: {0}."
            java.lang.String r4 = ""
            r5 = 0
            r6 = 3
            r7 = 2
            r8 = 1
            r9 = 0
            java.lang.Class r13 = java.lang.Class.forName(r13)     // Catch:{ ClassNotFoundException -> 0x0080 }
            java.lang.Class<com.geocomply.workmanager.Worker> r10 = com.geocomply.workmanager.Worker.class
            java.lang.Class r13 = r13.asSubclass(r10)     // Catch:{ ClassNotFoundException -> 0x0080 }
            java.lang.Class[] r10 = new java.lang.Class[r7]     // Catch:{ Exception -> 0x0036 }
            java.lang.Class<android.content.Context> r11 = android.content.Context.class
            r10[r9] = r11     // Catch:{ Exception -> 0x0036 }
            java.lang.Class<com.geocomply.workmanager.datatypes.WorkerParameters> r11 = com.geocomply.workmanager.datatypes.WorkerParameters.class
            r10[r8] = r11     // Catch:{ Exception -> 0x0036 }
            java.lang.reflect.Constructor r13 = r13.getDeclaredConstructor(r10)     // Catch:{ Exception -> 0x0036 }
            java.lang.Object[] r10 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x0036 }
            android.content.Context r11 = r12.BuildConfig     // Catch:{ Exception -> 0x0036 }
            r10[r9] = r11     // Catch:{ Exception -> 0x0036 }
            r10[r8] = r14     // Catch:{ Exception -> 0x0036 }
            java.lang.Object r13 = r13.newInstance(r10)     // Catch:{ Exception -> 0x0036 }
            com.geocomply.workmanager.Worker r13 = (com.geocomply.workmanager.Worker) r13     // Catch:{ Exception -> 0x0036 }
            return r13
        L_0x0036:
            r13 = move-exception
            java.lang.Object[] r14 = new java.lang.Object[r8]
            java.lang.String r10 = r13.getMessage()
            r14[r9] = r10
            java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch:{ all -> 0x0077 }
            r10[r7] = r14     // Catch:{ all -> 0x0077 }
            r10[r8] = r3     // Catch:{ all -> 0x0077 }
            r10[r9] = r13     // Catch:{ all -> 0x0077 }
            int r14 = android.graphics.ImageFormat.getBitsPerPixel(r9)     // Catch:{ all -> 0x0077 }
            int r14 = 40 - r14
            r3 = 48
            int r3 = android.text.TextUtils.lastIndexOf(r4, r3)     // Catch:{ all -> 0x0077 }
            int r3 = r3 + 10025
            int r4 = android.view.Gravity.getAbsoluteGravity(r9, r9)     // Catch:{ all -> 0x0077 }
            int r4 = 12278 - r4
            char r4 = (char) r4     // Catch:{ all -> 0x0077 }
            java.lang.Object r14 = com.geocomply.client.getCode.CancelReason(r14, r3, r4)     // Catch:{ all -> 0x0077 }
            java.lang.Class r14 = (java.lang.Class) r14     // Catch:{ all -> 0x0077 }
            java.lang.Class[] r3 = new java.lang.Class[r6]     // Catch:{ all -> 0x0077 }
            java.lang.Class<java.lang.Throwable> r4 = java.lang.Throwable.class
            r3[r9] = r4     // Catch:{ all -> 0x0077 }
            r3[r8] = r1     // Catch:{ all -> 0x0077 }
            r3[r7] = r0     // Catch:{ all -> 0x0077 }
            java.lang.reflect.Method r14 = r14.getMethod(r2, r3)     // Catch:{ all -> 0x0077 }
            r14.invoke(r5, r10)     // Catch:{ all -> 0x0077 }
            r13.printStackTrace()
            return r5
        L_0x0077:
            r13 = move-exception
            java.lang.Throwable r14 = r13.getCause()
            if (r14 == 0) goto L_0x007f
            throw r14
        L_0x007f:
            throw r13
        L_0x0080:
            r13 = move-exception
            java.lang.Object[] r14 = new java.lang.Object[r8]
            java.lang.String r10 = r13.getMessage()
            r14[r9] = r10
            java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch:{ all -> 0x00c4 }
            r10[r7] = r14     // Catch:{ all -> 0x00c4 }
            r10[r8] = r3     // Catch:{ all -> 0x00c4 }
            r10[r9] = r13     // Catch:{ all -> 0x00c4 }
            int r14 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x00c4 }
            int r14 = r14 >> 16
            int r14 = 41 - r14
            int r3 = android.text.TextUtils.indexOf(r4, r4)     // Catch:{ all -> 0x00c4 }
            int r3 = 10024 - r3
            r4 = 0
            float r11 = android.graphics.PointF.length(r4, r4)     // Catch:{ all -> 0x00c4 }
            int r4 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            int r4 = 12278 - r4
            char r4 = (char) r4     // Catch:{ all -> 0x00c4 }
            java.lang.Object r14 = com.geocomply.client.getCode.CancelReason(r14, r3, r4)     // Catch:{ all -> 0x00c4 }
            java.lang.Class r14 = (java.lang.Class) r14     // Catch:{ all -> 0x00c4 }
            java.lang.Class[] r3 = new java.lang.Class[r6]     // Catch:{ all -> 0x00c4 }
            java.lang.Class<java.lang.Throwable> r4 = java.lang.Throwable.class
            r3[r9] = r4     // Catch:{ all -> 0x00c4 }
            r3[r8] = r1     // Catch:{ all -> 0x00c4 }
            r3[r7] = r0     // Catch:{ all -> 0x00c4 }
            java.lang.reflect.Method r14 = r14.getMethod(r2, r3)     // Catch:{ all -> 0x00c4 }
            r14.invoke(r5, r10)     // Catch:{ all -> 0x00c4 }
            r13.printStackTrace()
            return r5
        L_0x00c4:
            r13 = move-exception
            java.lang.Throwable r14 = r13.getCause()
            if (r14 == 0) goto L_0x00cc
            throw r14
        L_0x00cc:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.internal.WarmUpLocationProvidersWorker.CancelReason(java.lang.String, com.geocomply.workmanager.datatypes.WorkerParameters):com.geocomply.workmanager.Worker");
    }

    private void getCode() {
        this.valueOf.BuildConfig(WorkInfo.State.ENQUEUED, this.values);
        this.ClientDeviceConfigListenerNotFoundException = CancelReason(this.CancelReason.workerClassName, new WorkerParameters(UUID.fromString(this.values), this.ClientDeviceConfigListenerNotFoundException.getInputData(), this.getMessage, this.put));
        BuildConfig();
    }

    private boolean values() {
        if (this.valueOf.BuildConfig(this.values) != WorkInfo.State.ENQUEUED) {
            return false;
        }
        this.valueOf.BuildConfig(WorkInfo.State.RUNNING, this.values);
        this.put++;
        return true;
    }

    public final void run() {
        BuildConfig();
    }

    private void values(Worker.Result.Failure failure) {
        this.valueOf.values(this.values, WorkInfo.State.FAILED, failure.getOutputData());
        ArrayList arrayList = new ArrayList(this.valueOf.valueOf(this.values));
        while (!arrayList.isEmpty()) {
            String str = (String) arrayList.remove(0);
            if (this.valueOf.BuildConfig(str) != WorkInfo.State.CANCELLED) {
                this.valueOf.BuildConfig(WorkInfo.State.FAILED, str);
            }
            arrayList.addAll(this.valueOf.valueOf(str));
        }
    }

    public final void CancelReason(boolean z10) {
        this.getCode = true;
        if (z10) {
            this.ClientDeviceConfigListenerNotFoundException.stop();
        }
    }

    private void CancelReason(Worker.Result.Success success) {
        this.valueOf.values(this.values, WorkInfo.State.SUCCEEDED, success.getOutputData());
        for (String next : this.valueOf.valueOf(this.values)) {
            if (this.valueOf.BuildConfig(next) == WorkInfo.State.BLOCKED && this.valueOf.CancelReason(next)) {
                this.valueOf.BuildConfig(WorkInfo.State.ENQUEUED, next);
                onBind.values().CancelReason(next);
            }
        }
    }

    private void BuildConfig(Worker.Result result) {
        if (result instanceof Worker.Result.Success) {
            CancelReason((Worker.Result.Success) result);
        } else if (result instanceof Worker.Result.Failure) {
            values((Worker.Result.Failure) result);
        } else if (result instanceof Worker.Result.Retry) {
            getCode();
        }
    }
}
