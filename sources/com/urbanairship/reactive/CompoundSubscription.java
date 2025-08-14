package com.urbanairship.reactive;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CompoundSubscription extends Subscription {

    /* renamed from: c  reason: collision with root package name */
    private final List<Subscription> f37703c = new ArrayList();

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0019, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void add(@androidx.annotation.NonNull com.urbanairship.reactive.Subscription r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r2.isCancelled()     // Catch:{ all -> 0x001a }
            if (r0 == 0) goto L_0x0009
            monitor-exit(r1)
            return
        L_0x0009:
            boolean r0 = r1.isCancelled()     // Catch:{ all -> 0x001a }
            if (r0 == 0) goto L_0x0013
            r2.cancel()     // Catch:{ all -> 0x001a }
            goto L_0x0018
        L_0x0013:
            java.util.List<com.urbanairship.reactive.Subscription> r0 = r1.f37703c     // Catch:{ all -> 0x001a }
            r0.add(r2)     // Catch:{ all -> 0x001a }
        L_0x0018:
            monitor-exit(r1)
            return
        L_0x001a:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.reactive.CompoundSubscription.add(com.urbanairship.reactive.Subscription):void");
    }

    public synchronized void cancel() {
        Iterator it = new ArrayList(this.f37703c).iterator();
        while (it.hasNext()) {
            Subscription subscription = (Subscription) it.next();
            subscription.cancel();
            this.f37703c.remove(subscription);
        }
        super.cancel();
    }

    public synchronized void remove(@NonNull Subscription subscription) {
        if (!isCancelled()) {
            this.f37703c.remove(subscription);
        }
    }
}
