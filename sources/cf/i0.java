package cf;

import android.view.View;
import android.widget.EditText;
import androidx.activity.result.a;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputLayout;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.PYRLimitType;
import com.pokerstars.mpsrv.PYRUserDataUpdateType;
import ge.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import le.l0;
import org.jetbrains.annotations.NotNull;
import sk.y;
import we.a1;
import wf.b1;
import wf.d1;
import wf.e0;
import wf.r0;

public abstract class i0 extends n {

    /* renamed from: e  reason: collision with root package name */
    private m f29705e;

    /* renamed from: f  reason: collision with root package name */
    private l0 f29706f;

    /* renamed from: g  reason: collision with root package name */
    private e0 f29707g;

    /* renamed from: h  reason: collision with root package name */
    private String f29708h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f29709i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final String f29710j = z2.r("TXTMOB_Min_characters", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final String f29711k = z2.r("TXTMOB_Field_cannot_be_empty", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);

    public i0(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
    }

    public static /* synthetic */ boolean D(i0 i0Var, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                z10 = true;
            }
            return i0Var.C(z10);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isValid");
    }

    public final String A() {
        return this.f29708h;
    }

    public boolean B() {
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean C(boolean z10) {
        List<r0> O = O();
        ArrayList<Pair> arrayList = new ArrayList<>(s.u(O, 10));
        for (r0 r0Var : O) {
            arrayList.add(y.a(r0Var, r0Var.f()));
        }
        for (Pair pair : arrayList) {
            r0 r0Var2 = (r0) pair.a();
            b1 b1Var = (b1) pair.b();
            if (z10 && (r0Var2 instanceof d1)) {
                ((d1) r0Var2).h(b1Var);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        for (Pair b10 : arrayList) {
            if (!((b1) b10.b()).isValid()) {
                return false;
            }
        }
        return true;
    }

    public final boolean E() {
        return this.f29709i;
    }

    @NotNull
    public List<PYRLimitType> G() {
        return r.j();
    }

    public void H(@NotNull a aVar) {
    }

    public boolean I() {
        for (r0 next : O()) {
            if (next.c() && next.d()) {
                return true;
            }
        }
        return false;
    }

    public final void J(boolean z10) {
        l0 l0Var = this.f29706f;
        if (l0Var != null) {
            for (PYRUserDataUpdateType put : S()) {
                Boolean valueOf = Boolean.valueOf(z10);
                l0Var.Z().put(put, valueOf);
            }
            for (PYRLimitType put2 : G()) {
                Boolean valueOf2 = Boolean.valueOf(z10);
                l0Var.Y().put(put2, valueOf2);
            }
        }
    }

    public final void K(l0 l0Var) {
        this.f29706f = l0Var;
    }

    public final void L(e0 e0Var) {
        this.f29707g = e0Var;
    }

    public final void M(m mVar) {
        this.f29705e = mVar;
    }

    public final void N(String str) {
        this.f29708h = str;
    }

    @NotNull
    public List<r0> O() {
        return r.j();
    }

    public void P(@NotNull Function0<Unit> function0) {
        function0.invoke();
    }

    public void Q(boolean z10) {
        Fragment u10 = u();
        if (u10 != null && this.f29709i) {
            a1.f28614a.a(z10, u10);
        }
    }

    /* access modifiers changed from: protected */
    public final void R(@NotNull TextInputLayout textInputLayout, @NotNull String str, boolean z10) {
        String str2;
        CharSequence error = textInputLayout.getError();
        textInputLayout.setHint((CharSequence) str);
        if (z10) {
            str2 = null;
        } else {
            str2 = StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
        }
        textInputLayout.setError(str2);
        if (!Intrinsics.a(textInputLayout.getError(), error)) {
            Q(z10);
        }
        textInputLayout.setExpandedHintEnabled(z10);
        EditText editText = textInputLayout.getEditText();
        if (editText != null) {
            editText.setHint((CharSequence) null);
        }
    }

    @NotNull
    public List<PYRUserDataUpdateType> S() {
        return r.j();
    }

    public abstract boolean T();

    public void s(boolean z10) {
        super.s(z10);
        this.f29709i = z10;
    }

    public void t() {
        super.t();
        this.f29705e = null;
        this.f29706f = null;
        this.f29707g = null;
    }

    public final l0 w() {
        return this.f29706f;
    }

    public final e0 x() {
        return this.f29707g;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final String y() {
        return this.f29711k;
    }

    public final m z() {
        return this.f29705e;
    }
}
