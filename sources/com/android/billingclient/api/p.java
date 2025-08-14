package com.android.billingclient.api;

import z4.a0;
import z4.b0;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    private boolean f8748a;

    /* synthetic */ p(a0 a0Var) {
    }

    public final p a() {
        this.f8748a = true;
        return this;
    }

    public final q b() {
        if (this.f8748a) {
            return new q(true, false, (b0) null);
        }
        throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
    }
}
