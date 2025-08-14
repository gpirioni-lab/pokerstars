package be;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import be.d;
import com.google.android.material.textfield.TextInputLayout;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.api.Navigator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import od.i;
import org.jetbrains.annotations.NotNull;
import wf.a0;

public final class k extends d {
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public static final a f20644h0 = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    private final Function1<wf.k, Unit> f20645g0 = new b(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Function0<Unit> function0) {
            d.a aVar = d.f20619f0;
            d.X0(new k(), function0);
        }
    }

    static final class b extends t implements Function1<wf.k, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ k f20646l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(k kVar) {
            super(1);
            this.f20646l = kVar;
        }

        public final void a(@NotNull wf.k kVar) {
            a0.f40584a.i(kVar);
            g3.f(this.f20646l, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((wf.k) obj);
            return Unit.f39065a;
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: a1 */
    public i<wf.k> I0() {
        a0 a0Var = a0.f40584a;
        return new i(a0Var.e(), a0Var.d(), (Object) null, this.f20645g0, 4, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: b1 */
    public i<wf.k> J0() {
        return null;
    }

    @NotNull
    public String i0() {
        return "sn.r2d.issuing_authority";
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        TextInputLayout S0 = S0();
        if (S0 != null) {
            S0.setVisibility(8);
        }
        return onCreateView;
    }
}
