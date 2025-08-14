package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.PYRUserDataUpdateType;
import com.pokerstars.mpsrv.UserInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.m1;
import le.l0;
import org.jetbrains.annotations.NotNull;
import wf.d1;
import wf.m0;
import wf.s0;
import wf.x0;

public final class c7 extends y6 {

    /* renamed from: l  reason: collision with root package name */
    private final TextInputLayout f29516l;

    /* renamed from: m  reason: collision with root package name */
    private final TextInputEditText f29517m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final String f29518n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final m0 f29519o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final d1 f29520p;

    static final class a extends t implements Function1<String, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ c7 f29521l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(c7 c7Var) {
            super(1);
            this.f29521l = c7Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull String str) {
            l0 w10 = this.f29521l.w();
            if (w10 != null) {
                w10.X0(str);
            }
        }
    }

    public c7(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(m1.tilPlaceOfBirth);
        this.f29516l = textInputLayout;
        TextInputEditText textInputEditText = (TextInputEditText) view.findViewById(m1.etPlaceOfBirth);
        this.f29517m = textInputEditText;
        String r10 = z2.r("TXTCLI_Place_of_Birth", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.f29518n = r10;
        m0 m0Var = new m0(s0.PlaceOfBirth);
        this.f29519o = m0Var;
        this.f29520p = new d1(textInputEditText, textInputLayout, r10, m0Var, (x0) null, 16, (DefaultConstructorMarker) null);
    }

    @NotNull
    public List<d1> O() {
        return q.e(this.f29520p);
    }

    @NotNull
    public List<PYRUserDataUpdateType> S() {
        return q.e(PYRUserDataUpdateType.PYRUPD_PlaceOfBirth);
    }

    public boolean T() {
        return i0.D(this, false, 1, (Object) null);
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        String str;
        super.m(jsonObject, i10);
        d1.j(this.f29520p, d1.b.a.Address, (String) null, new a(this), (Function1) null, 10, (Object) null);
        UserInfo F2 = MfRAMService.R1().F2();
        if (this.f29516l != null && this.f29517m != null) {
            if (F2 != null) {
                str = F2.getCityOfBirth();
            } else {
                str = null;
            }
            U(str, this.f29516l, this.f29517m);
        }
    }

    public void s(boolean z10) {
        l0 w10;
        String Q;
        TextInputEditText textInputEditText;
        super.s(z10);
        if (z10 && (w10 = w()) != null && (Q = w10.Q()) != null && (textInputEditText = this.f29517m) != null) {
            textInputEditText.setText(Q);
        }
    }
}
