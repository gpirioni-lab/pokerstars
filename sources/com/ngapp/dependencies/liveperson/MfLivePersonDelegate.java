package com.ngapp.dependencies.liveperson;

import com.ngapp.dependencies.liveperson.d;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import sc.s;

public abstract class MfLivePersonDelegate {
    public MfLivePersonDelegate() {
        f0.M.post(new s(this));
    }

    /* access modifiers changed from: private */
    public static final void _init_$lambda$0(MfLivePersonDelegate mfLivePersonDelegate) {
        d c10 = b.f21182a.c();
        if (c10 != null) {
            c10.a(mfLivePersonDelegate);
        }
    }

    public void b(@NotNull d.m mVar) {
    }
}
