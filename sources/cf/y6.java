package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.pokerstars.mf.z2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import we.f0;
import we.v1;

public abstract class y6 extends i0 {

    static final class a extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ y6 f30272l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(y6 y6Var) {
            super(0);
            this.f30272l = y6Var;
        }

        public final void invoke() {
            f0.o(f0.f28664a, z2.r("TXTMOB_Full_Name_Details_locked", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), (String) null, (List) null, (Function0) null, false, this.f30272l.A(), 30, (Object) null);
        }
    }

    public y6(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
    }

    /* access modifiers changed from: protected */
    public final void U(String str, @NotNull TextInputLayout textInputLayout, @NotNull TextInputEditText textInputEditText) {
        v1.f28794a.m(str, textInputLayout, textInputEditText, new a(this));
    }
}
