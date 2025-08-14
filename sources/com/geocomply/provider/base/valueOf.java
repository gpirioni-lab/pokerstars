package com.geocomply.provider.base;

import android.content.Context;
import com.geocomply.internal.onBind;
import com.geocomply.workmanager.WorkManager;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;

public abstract class valueOf<DataInput> {
    private static final Object CancelReason = new Object();
    protected final WeakReference<Context> getCode;
    private HashSet<String> valueOf = new HashSet<>();
    private onBind values;

    protected valueOf(Context context) {
        this.getCode = new WeakReference<>(context);
        this.values = (onBind) WorkManager.getInstance(context);
    }

    /* access modifiers changed from: protected */
    public final boolean a_() {
        try {
            synchronized (CancelReason) {
                Iterator<String> it = this.valueOf.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    this.values.BuildConfig(next).deleteObservers();
                    this.values.cancelWorkById(UUID.fromString(next));
                }
                this.valueOf.clear();
            }
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002f, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0030, code lost:
        r5.printStackTrace();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0033, code lost:
        return false;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean getCode(@androidx.annotation.NonNull java.lang.String r5, @androidx.annotation.NonNull final com.geocomply.provider.base.values<com.geocomply.workmanager.datatypes.WorkInfo> r6) {
        /*
            r4 = this;
            r0 = 0
            java.lang.Object r1 = CancelReason     // Catch:{ Exception -> 0x002f }
            monitor-enter(r1)     // Catch:{ Exception -> 0x002f }
            java.util.HashSet<java.lang.String> r2 = r4.valueOf     // Catch:{ all -> 0x002c }
            java.lang.String r3 = r5.toString()     // Catch:{ all -> 0x002c }
            boolean r2 = r2.contains(r3)     // Catch:{ all -> 0x002c }
            if (r2 != 0) goto L_0x002a
            com.geocomply.provider.base.valueOf$1 r2 = new com.geocomply.provider.base.valueOf$1     // Catch:{ all -> 0x002c }
            r2.<init>(r6)     // Catch:{ all -> 0x002c }
            com.geocomply.internal.onBind r6 = r4.values     // Catch:{ all -> 0x002c }
            com.geocomply.internal.onCreate$valueOf r6 = r6.BuildConfig(r5)     // Catch:{ all -> 0x002c }
            r6.valueOf((java.util.Observer) r2)     // Catch:{ all -> 0x002c }
            java.util.HashSet<java.lang.String> r6 = r4.valueOf     // Catch:{ all -> 0x002c }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x002c }
            r6.add(r5)     // Catch:{ all -> 0x002c }
            r5 = 1
            monitor-exit(r1)     // Catch:{ all -> 0x002c }
            return r5
        L_0x002a:
            monitor-exit(r1)     // Catch:{ Exception -> 0x002f }
            return r0
        L_0x002c:
            r5 = move-exception
            monitor-exit(r1)     // Catch:{ Exception -> 0x002f }
            throw r5     // Catch:{ Exception -> 0x002f }
        L_0x002f:
            r5 = move-exception
            r5.printStackTrace()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geocomply.provider.base.valueOf.getCode(java.lang.String, com.geocomply.provider.base.values):boolean");
    }
}
