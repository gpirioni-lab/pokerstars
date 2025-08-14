package cf;

import ae.s3;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.c8;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.Translation;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import sf.e;
import vf.e0;
import vf.q;
import vf.r0;
import we.p1;

public final class b1 extends n {

    /* renamed from: e  reason: collision with root package name */
    private final ViewGroup f29406e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final ArrayList<String> f29407f = new ArrayList<>();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final s3 f29408g;

    static final class a extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ b1 f29409l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ r0 f29410m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(b1 b1Var, r0 r0Var) {
            super(0);
            this.f29409l = b1Var;
            this.f29410m = r0Var;
        }

        public final void invoke() {
            Fragment u10 = this.f29409l.u();
            if (u10 != null) {
                r0 r0Var = this.f29410m;
                c8.f31045a.c(u10);
                q.f40310c.U(r0Var.Q1());
            }
        }
    }

    public b1(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f29406e = (ViewGroup) view.findViewById(m1.badgeContainer);
        this.f29408g = s3.a(view);
    }

    private final void A(JsonObject jsonObject) {
        r0 r0Var = r0.f40477a;
        if (r0Var.J2()) {
            long l02 = r0Var.l0();
            if (l02 > 1) {
                JsonObject u10 = w1.u(jsonObject, "flags");
                String translate = Translation.translate("TXTCLI_day");
                w(l02 + "-" + translate, u10);
            }
        }
    }

    private final void B(JsonObject jsonObject) {
        if (r0.f40477a.v1() > 0) {
            w("Re-entry", w1.u(jsonObject, "flags"));
        }
    }

    private final void C(JsonObject jsonObject) {
        String str;
        short R0 = r0.f40477a.R0();
        if (R0 == 2) {
            str = "Heads up";
        } else {
            str = R0 + "-max";
        }
        w(str, w1.u(jsonObject, "seats"));
    }

    private final void D(JsonObject jsonObject) {
        boolean z10 = false;
        String V1 = r0.f40477a.V1(false);
        if (V1.length() > 0) {
            z10 = true;
        }
        if (z10) {
            w(V1, w1.u(jsonObject, "speed"));
        }
    }

    private final void E(JsonObject jsonObject) {
        if (r0.f40477a.g3()) {
            w(Translation.translate("TXTCLI_Win_the_Button"), w1.u(jsonObject, "flags"));
        }
    }

    private final boolean G(long j10, long j11) {
        return (j10 & j11) != 0;
    }

    private final void w(String str, JsonObject jsonObject) {
        View inflate = LayoutInflater.from(this.itemView.getContext()).inflate(o1.poker_badge, this.f29406e, false);
        ViewGroup viewGroup = this.f29406e;
        if (viewGroup != null) {
            viewGroup.addView(inflate);
        }
        TextView textView = (TextView) inflate.findViewById(m1.f26673of);
        if (textView != null) {
            textView.setText(str);
        }
        d.h(inflate, jsonObject);
    }

    private final void x(JsonObject jsonObject) {
        JsonObject u10 = w1.u(y7.e().h(r.L(jsonObject.get(TtmlNode.TAG_STYLE).toString(), "\"", "", false, 4, (Object) null)), "tile");
        String[] F = p1.F(w1.O(jsonObject.get("badges-filter"), ""), "|");
        E(u10);
        A(u10);
        y(u10, F);
        D(u10);
        C(u10);
        B(u10);
        z(u10, F);
    }

    private final void y(JsonObject jsonObject, String[] strArr) {
        JsonObject u10 = w1.u(jsonObject, "flags");
        for (Map.Entry next : e0.f40137a.c().entrySet()) {
            long longValue = ((Number) next.getKey()).longValue();
            String str = (String) next.getValue();
            r0 r0Var = r0.f40477a;
            if (G(r0Var.j2(), longValue) && !m.z(strArr, str.toLowerCase(Locale.ROOT))) {
                JsonObject F = w1.F(u10, w1.u(u10, str));
                if (longValue != 4 || !r0Var.r1()) {
                    w(str, F);
                }
            }
        }
        if (r0.f40477a.r1() && !m.z(strArr, "pko")) {
            w("pko", u10);
        }
    }

    private final void z(JsonObject jsonObject, String[] strArr) {
        String e02 = r0.f40477a.e0();
        if (!m.z(strArr, e02.toLowerCase(Locale.ROOT))) {
            w(e02, w1.u(jsonObject, WebComponentsConstants.GAME));
        }
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        boolean z10;
        super.m(jsonObject, i10);
        r0 r0Var = r0.f40477a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(r0Var.W0());
        arrayList.add(r0Var.R1());
        arrayList.add(r0Var.Q1().toString());
        arrayList.add(String.valueOf(r0Var.j2()));
        arrayList.add(r0Var.V1(false));
        arrayList.add(String.valueOf(r0Var.v()));
        arrayList.add(String.valueOf(r0Var.R0()));
        arrayList.add(r0Var.e0());
        arrayList.add(r0Var.e0());
        if (!Intrinsics.a(arrayList, this.f29407f)) {
            s3 s3Var = this.f29408g;
            s3Var.f20180b.removeAllViews();
            String r10 = z2.r("TXTCLI_Buy_InX_N0", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            boolean z11 = true;
            s3Var.f20181c.setText(TextUtils.concat(new CharSequence[]{r10, r0.N(r0Var, false, false, false, 7, (Object) null)}));
            x(jsonObject);
            if (r0Var.W0().length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                s3Var.f20182d.setVisibility(0);
                s3Var.f20184f.setVisibility(0);
                s3Var.f20184f.setText(r0Var.W0());
            }
            if (r0Var.R1().length() <= 0) {
                z11 = false;
            }
            if (!z11 || Intrinsics.a(r0Var.Q1(), BigInteger.ZERO)) {
                s3Var.f20185g.setVisibility(8);
                return;
            }
            s3Var.f20182d.setVisibility(0);
            s3Var.f20185g.setVisibility(0);
            String R1 = r0Var.R1();
            s3Var.f20185g.setText("→" + R1);
            e.q(s3Var.f20185g, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, new a(this, r0Var));
        }
    }
}
