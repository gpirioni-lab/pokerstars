package cf;

import ae.o;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.pokerstars.mf.m3;
import com.pokerstars.mf.o3;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import le.e;
import org.jetbrains.annotations.NotNull;

public final class g1 extends e {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final o f29603m;

    static final class a extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g1 f29604l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ m3 f29605m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(g1 g1Var, m3 m3Var) {
            super(1);
            this.f29604l = g1Var;
            this.f29605m = m3Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            o J = this.f29604l.J();
            m3 m3Var = this.f29605m;
            TextView textView = J.f19940d;
            String str = "";
            if (z10) {
                textView.setVisibility(8);
                textView.setText(str);
            } else {
                textView.setVisibility(0);
                String k10 = m3Var.k();
                if (k10 != null) {
                    str = k10;
                }
                textView.setText(str);
            }
            J.b().requestLayout();
        }
    }

    public g1(@NotNull o oVar, @NotNull JsonObject jsonObject, int i10, String str) {
        super(oVar.b(), jsonObject, i10, (e) null, 8, (DefaultConstructorMarker) null);
        this.f29603m = oVar;
        this.f29526g = new TextView[]{oVar.f19948l, oVar.f19949m, oVar.f19950n};
        I(str);
    }

    @NotNull
    public final o J() {
        return this.f29603m;
    }

    public void v(int i10, o3 o3Var, int i11) {
        super.v(i10, o3Var, i11);
        if (o3Var != null) {
            m3 o10 = o3Var.o();
            f.p(this, (Long) null, d.y(this, o10, 0, 2, (Object) null), new a(this, o10), 0, 8, (Object) null);
        }
    }
}
