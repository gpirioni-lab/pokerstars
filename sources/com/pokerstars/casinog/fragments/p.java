package com.pokerstars.casinog.fragments;

import androidx.annotation.Nullable;
import androidx.fragment.app.m;
import com.pokerstars.mf.t6;
import com.pokerstars.mpbba.api.utils.StateMachineHelper;

public abstract class p extends m {
    private t6 I;

    public void onStart() {
        super.onStart();
        StateMachineHelper.registerStateFinishOnDismiss(this);
        if (this.I == null) {
            this.I = y0();
        }
    }

    public void onStop() {
        z0();
        super.onStop();
    }

    /* access modifiers changed from: protected */
    @Nullable
    public abstract t6 y0();

    /* access modifiers changed from: protected */
    public void z0() {
        t6 t6Var = this.I;
        if (t6Var != null) {
            t6Var.b();
            this.I = null;
        }
    }
}
