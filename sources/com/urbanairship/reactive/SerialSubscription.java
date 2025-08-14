package com.urbanairship.reactive;

import androidx.annotation.NonNull;

public class SerialSubscription extends Subscription {

    /* renamed from: c  reason: collision with root package name */
    private Subscription f37801c;

    public synchronized void cancel() {
        Subscription subscription = this.f37801c;
        if (!isCancelled()) {
            super.cancel();
            this.f37801c = null;
        }
        if (subscription != null) {
            subscription.cancel();
        }
    }

    public synchronized void setSubscription(@NonNull Subscription subscription) {
        if (!isCancelled()) {
            this.f37801c = subscription;
        } else {
            subscription.cancel();
        }
    }
}
