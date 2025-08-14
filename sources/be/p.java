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
import wf.d;
import wf.v;

public final class p extends d {
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public static final a f20666h0 = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    private final Function1<d, Unit> f20667g0 = new b(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Function0<Unit> function0) {
            d.a aVar = d.f20619f0;
            d.X0(new p(), function0);
        }
    }

    static final class b extends t implements Function1<wf.d, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ p f20668l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(p pVar) {
            super(1);
            this.f20668l = pVar;
        }

        public final void a(@NotNull wf.d dVar) {
            v.f40767a.k(dVar);
            g3.f(this.f20668l, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((wf.d) obj);
            return Unit.f39065a;
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: a1 */
    public i<wf.d> I0() {
        v vVar = v.f40767a;
        return new i<>(vVar.e(), vVar.f(), vVar.g(), this.f20667g0);
    }

    /* access modifiers changed from: protected */
    /* renamed from: b1 */
    public i<wf.d> J0() {
        return null;
    }

    @NotNull
    public String i0() {
        return "sn.r2d.challenge_question1";
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        TextInputLayout S0 = S0();
        if (S0 != null) {
            S0.setVisibility(8);
        }
        return onCreateView;
    }

    public void onResume() {
        i iVar;
        super.onResume();
        od.b<?> O0 = O0();
        if (O0 instanceof i) {
            iVar = (i) O0;
        } else {
            iVar = null;
        }
        if (iVar != null) {
            iVar.T(v.f40767a.g());
            iVar.notifyDataSetChanged();
        }
    }
}
