package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.view.View;
import ce.c1;
import com.google.android.exoplayer2.C;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import ld.m1;
import org.jetbrains.annotations.NotNull;

public final class z9 extends c1 {
    @NotNull
    public static final a D0 = new a((DefaultConstructorMarker) null);
    @NotNull
    private final Runnable C0 = new y9(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final z9 a(@NotNull String str, String str2) {
            z9 z9Var = new z9();
            fe.k1(z9Var, str, str2, "sn.newgames");
            return z9Var;
        }
    }

    /* access modifiers changed from: private */
    public static final void Y1(z9 z9Var) {
        z9Var.dismiss();
    }

    @NotNull
    public static final z9 Z1(@NotNull String str, String str2) {
        return D0.a(str, str2);
    }

    /* access modifiers changed from: protected */
    public void P1(int i10, int i11) {
        f0.M.removeCallbacks(this.C0);
        super.K1(i10, i11);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        d.L(view.findViewById(m1.webscreen_fragment_layout), w1.L(y7.e().h("new-games-popup-style")), true);
        f0.M.postDelayed(this.C0, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }
}
