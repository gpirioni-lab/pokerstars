package org.joda.time;

import java.io.Serializable;
import oo.c;
import po.u;

public final class l extends c implements Serializable {

    /* renamed from: b  reason: collision with root package name */
    public static final l f45453b = new l(0);
    private static final long serialVersionUID = 3299096530934209741L;

    /* renamed from: a  reason: collision with root package name */
    private final long f45454a;

    public l() {
        this.f45454a = e.b();
    }

    public a getChronology() {
        return u.X();
    }

    public long getMillis() {
        return this.f45454a;
    }

    public l toInstant() {
        return this;
    }

    public l(long j10) {
        this.f45454a = j10;
    }
}
