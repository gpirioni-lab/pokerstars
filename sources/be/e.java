package be;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.urbanairship.util.Attributes;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import le.i;
import org.jetbrains.annotations.NotNull;
import sd.c;
import sd.d;
import wf.s;
import wf.w;

public final class e extends d {
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public static final a f20626h0 = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    private final Function1<i, Unit> f20627g0 = new b(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e a() {
            return new e();
        }
    }

    static final class b extends t implements Function1<i, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ e f20628l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(e eVar) {
            super(1);
            this.f20628l = eVar;
        }

        public final void a(@NotNull i iVar) {
            MfRAMService.R1().v6(iVar);
            c.f28159a.z(Attributes.COUNTRY, d.a.kBEInputType_dropdown, iVar.c(), (List<String>) null, (List<String>) null);
            g3.f(this.f20628l, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((i) obj);
            return Unit.f39065a;
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: a1 */
    public od.d I0() {
        return new od.d(w.f40773a.c(s.f40719a.i()), MfRAMService.R1().q2(), this.f20627g0);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: b1 */
    public od.d J0() {
        i q22 = MfRAMService.R1().q2();
        return new od.d(w.f40773a.o(q22, s.f40719a.i()), q22, this.f20627g0);
    }

    @NotNull
    public String i0() {
        return "sn.r2d.citizenship_choice";
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        EditText M0 = M0();
        if (M0 != null) {
            M0.setHint(z2.r("TXTMOB_Search_Country", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
        return onCreateView;
    }
}
