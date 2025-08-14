package cf;

import ae.s;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import de.h;
import hf.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import we.o0;
import we.z;

public final class s2 extends n {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final s f30046e;

    static final class a extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ s2 f30047l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ JsonObject f30048m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(s2 s2Var, JsonObject jsonObject) {
            super(0);
            this.f30047l = s2Var;
            this.f30048m = jsonObject;
        }

        public final void invoke() {
            this.f30047l.itemView.setTag(m1.tag_key_category, this.f30048m.get("d").getAsString());
        }
    }

    public s2(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f30046e = s.a(view);
    }

    /* access modifiers changed from: private */
    public static final void x(s2 s2Var, JsonObject jsonObject, View view) {
        h hVar;
        Fragment u10 = s2Var.u();
        if (u10 instanceof h) {
            hVar = (h) u10;
        } else {
            hVar = null;
        }
        if (hVar != null) {
            jsonObject.addProperty("lobby", hVar.n1());
        }
        i.j().g(s2Var.u(), jsonObject);
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        String N = w1.N(jsonObject.get("uri"));
        JsonObject L = w1.L(jsonObject.get("action"));
        int d10 = o0.d(w1.N(L.get("d")));
        if (N != null) {
            o0.i(this.f30046e.f20147b, N, d10);
        } else {
            this.f30046e.f20147b.setImageResource(d10);
        }
        z.b(new a(this, L));
        this.itemView.setOnClickListener(new r2(this, L));
    }
}
