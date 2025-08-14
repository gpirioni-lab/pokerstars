package cf;

import ae.b3;
import android.view.View;
import com.google.gson.JsonObject;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.w1;
import hf.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.o0;

public final class d3 extends o {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final b3 f29539d;

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f29540l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(0);
            this.f29540l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f29540l;
            return "Mf - imageUri: " + str;
        }
    }

    public d3(@NotNull View view, @NotNull String str) {
        super(view, str, false, 4, (DefaultConstructorMarker) null);
        this.f29539d = b3.a(view);
    }

    /* access modifiers changed from: private */
    public static final void v(JsonObject jsonObject, View view) {
        i.j().g(g3.m(), jsonObject);
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        boolean z10;
        b3 b3Var = this.f29539d;
        b3Var.f19277b.setVisibility(8);
        b3Var.f19279d.setVisibility(8);
        String N = w1.N(jsonObject.get("lbl"));
        if (N == null || r.E(N)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            b3Var.f19279d.setVisibility(0);
            b3Var.f19279d.setText(N);
        }
        int i11 = g0.t(this.itemView.getContext()).x;
        String O = w1.O(w1.L(jsonObject.get("data")).get("uri"), "");
        if ((!r.E(O)) && i11 > 0) {
            b3Var.f19277b.setVisibility(0);
            a3.v(a3.f30956a, b3Var, (f) null, (e) null, (f[]) null, new a(O), 7, (Object) null);
            o0.h(O).t(i11, 0).l(b3Var.f19277b, o0.e(O));
        }
        JsonObject u10 = w1.u(jsonObject, "action");
        if (u10.size() > 0) {
            b3Var.f19278c.setOnClickListener(new c3(u10));
        }
    }
}
