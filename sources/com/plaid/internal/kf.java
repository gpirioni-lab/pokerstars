package com.plaid.internal;

import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.v;
import id.r;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;

public final class kf<T> extends d0<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f22651a = new AtomicBoolean(false);

    public static final void a(kf kfVar, e0 e0Var, Object obj) {
        if (kfVar.f22651a.get()) {
            e0Var.onChanged(obj);
        }
    }

    public void observe(@NotNull v vVar, @NotNull e0<? super T> e0Var) {
        if (!hasActiveObservers()) {
            super.observe(vVar, new r(this, e0Var));
            return;
        }
        throw new u7("Only one observer supported");
    }

    public void setValue(T t10) {
        this.f22651a.set(true);
        super.setValue(t10);
    }
}
