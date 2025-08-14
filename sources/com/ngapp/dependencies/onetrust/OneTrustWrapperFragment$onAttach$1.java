package com.ngapp.dependencies.onetrust;

import androidx.lifecycle.m;
import androidx.lifecycle.s;
import androidx.lifecycle.v;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.api.Navigator;
import gf.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public final class OneTrustWrapperFragment$onAttach$1 implements s {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ j f21289a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ OneTrustWrapperFragment f21290b;

    static final class a extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ OneTrustWrapperFragment f21291l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(OneTrustWrapperFragment oneTrustWrapperFragment) {
            super(0);
            this.f21291l = oneTrustWrapperFragment;
        }

        public final void invoke() {
            g3.h(this.f21291l, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
        }
    }

    OneTrustWrapperFragment$onAttach$1(j jVar, OneTrustWrapperFragment oneTrustWrapperFragment) {
        this.f21289a = jVar;
        this.f21290b = oneTrustWrapperFragment;
    }

    public void k(@NotNull v vVar, @NotNull m.a aVar) {
        if (aVar.getTargetState() == m.b.CREATED) {
            j jVar = this.f21289a;
            if (jVar != null) {
                jVar.d(this.f21290b.requireActivity(), new a(this.f21290b));
            }
            this.f21290b.requireActivity().getLifecycle().d(this);
        }
    }
}
