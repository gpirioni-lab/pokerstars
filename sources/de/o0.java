package de;

import android.os.Bundle;
import android.view.View;
import cf.m2;
import cf.o;
import com.google.gson.JsonArray;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class o0 extends h {
    @NotNull

    /* renamed from: s0  reason: collision with root package name */
    public static final a f25061s0 = new a((DefaultConstructorMarker) null);

    /* renamed from: r0  reason: collision with root package name */
    private t6 f25062r0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final o0 a() {
            return new o0();
        }
    }

    public static final class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o0 f25063a;

        b(o0 o0Var) {
            this.f25063a = o0Var;
        }

        public void J() {
            for (o next : this.f25063a.f24990a0) {
                if (next instanceof m2) {
                    ((m2) next).J(0, false);
                }
            }
        }
    }

    public final String F1() {
        T t10;
        Iterator<T> it = this.f24990a0.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (((o) t10) instanceof m2) {
                break;
            }
        }
        o oVar = (o) t10;
        if (oVar != null) {
            return oVar.q();
        }
        return null;
    }

    @NotNull
    public String i0() {
        for (o q10 : this.f24990a0) {
            String q11 = q10.q();
            if (q11 != null) {
                return q11;
            }
        }
        return "sn.poker.menu";
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String o1() {
        return "pkr-home-menu";
    }

    public void onDestroyView() {
        t6 t6Var = this.f25062r0;
        if (t6Var != null) {
            t6Var.b();
        }
        this.f25062r0 = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f25062r0 = new b(this);
        View view2 = this.f24992g0;
        if (view2 != null) {
            view2.setTag("poker_tab_scroll_view");
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public JsonArray p1() {
        return w1.H(MfLobbyService.n1().C0().get(o1()));
    }
}
