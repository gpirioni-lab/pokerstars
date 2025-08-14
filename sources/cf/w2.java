package cf;

import ae.v2;
import android.view.View;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import we.c1;
import xf.d;

public final class w2 extends o {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f30175g = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f30176d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final v2 f30177e;

    /* renamed from: f  reason: collision with root package name */
    private com.pokerstars.mf.w2 f30178f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b extends com.pokerstars.mf.w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w2 f30179a;

        b(w2 w2Var) {
            this.f30179a = w2Var;
        }

        public void f() {
            this.f30179a.v();
            b();
            this.f30179a.w((com.pokerstars.mf.w2) null);
        }
    }

    public w2(@NotNull View view, @NotNull String str) {
        super(view, str, false, 4, (DefaultConstructorMarker) null);
        this.f30176d = str;
        this.f30177e = v2.a(view);
        String z10 = w1.z(y7.f(str), "brand");
        MfRAMService.R1().m6(z10 == null ? "" : z10);
        this.f30178f = new b(this);
    }

    /* access modifiers changed from: private */
    public final void v() {
        v2 v2Var = this.f30177e;
        JsonObject s12 = MfLobbyService.n1().s1();
        if (s12 != null) {
            String X0 = MfLobbyService.n1().X0("legal_footer_base_icon_url");
            if (X0 == null) {
                X0 = "";
            }
            c1 c1Var = c1.f28629a;
            c1Var.h(s12, v2Var.f20269e);
            c1Var.i(v2Var.b(), s12, X0);
        }
        d.g().post(new c1.a(v2Var.f20268d));
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        v();
    }

    public void o(@NotNull me.a aVar, int i10) {
        v();
    }

    public final void w(com.pokerstars.mf.w2 w2Var) {
        this.f30178f = w2Var;
    }
}
