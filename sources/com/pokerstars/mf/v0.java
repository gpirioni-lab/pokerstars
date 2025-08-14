package com.pokerstars.mf;

import androidx.annotation.NonNull;
import ld.f0;

public abstract class v0 {
    protected v0() {
        f0.M.post(new t0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d() {
        s0.i().c(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e() {
        s0.i().a(this);
    }

    public void c() {
        f0.M.post(new u0(this));
    }

    public abstract void f(@NonNull o3 o3Var);
}
