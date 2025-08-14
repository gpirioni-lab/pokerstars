package cf;

import ag.g;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.pokerstars.casinog.views.RefillChipsButtonView;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfCashierServiceDelegate;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.poker.MfPokerSettingsDelegate;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.BalanceInfo;
import hf.i;
import hf.u0;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import ld.k1;
import org.jetbrains.annotations.NotNull;
import we.o0;
import we.p;
import we.p1;

public final class q1 extends s {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final ae.a f29959e;

    /* renamed from: f  reason: collision with root package name */
    private t6 f29960f;

    /* renamed from: g  reason: collision with root package name */
    private MfCashierServiceDelegate f29961g;

    /* renamed from: h  reason: collision with root package name */
    private MfPokerSettingsDelegate f29962h;

    public static final class a extends MfCashierServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q1 f29963a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Fragment f29964b;

        a(q1 q1Var, Fragment fragment) {
            this.f29963a = q1Var;
            this.f29964b = fragment;
        }

        public void d(@NotNull BalanceInfo balanceInfo) {
            this.f29963a.G(this.f29964b);
        }
    }

    public static final class b extends MfPokerSettingsDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q1 f29965a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Fragment f29966b;

        b(q1 q1Var, Fragment fragment) {
            this.f29965a = q1Var;
            this.f29966b = fragment;
        }

        public void d(boolean z10) {
            this.f29965a.G(this.f29966b);
        }
    }

    public static final class c extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q1 f29967a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Fragment f29968b;

        c(q1 q1Var, Fragment fragment) {
            this.f29967a = q1Var;
            this.f29968b = fragment;
        }

        public void N(long j10, long j11) {
            this.f29967a.H(j11);
        }

        public void Z() {
            this.f29967a.G(this.f29968b);
        }
    }

    public q1(@NotNull View view) {
        super(view);
        this.f29959e = ae.a.a(view);
    }

    private final void B(Context context, JsonObject jsonObject, Fragment fragment) {
        TextView textView;
        boolean z10;
        if (Intrinsics.a(w1.O(jsonObject.get(SessionDescription.ATTR_TYPE), "button"), "reloadChipsButton")) {
            textView = new RefillChipsButtonView(context);
        } else {
            textView = new Button(context);
        }
        textView.setText(w1.O(jsonObject.get("title"), ""));
        String N = w1.N(jsonObject.get(TtmlNode.TAG_STYLE));
        if (N == null || N.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            JsonObject L = w1.L(y7.e().h(N));
            int[] g02 = d.g0(w1.N(L.get(StyleConstants.PropertyNames.MARGIN)));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(g02[0], g02[1], g02[2], g02[3]);
            textView.setLayoutParams(layoutParams);
            d.h(textView, L);
        }
        if (jsonObject.has("action")) {
            textView.setOnClickListener(new p1(fragment, w1.L(jsonObject.get("action"))));
        }
        this.f29959e.f19167f.addView(textView);
    }

    /* access modifiers changed from: private */
    public static final void C(Fragment fragment, JsonObject jsonObject, View view) {
        i.j().g(fragment, jsonObject);
    }

    private final void D(JsonObject jsonObject, Fragment fragment) {
        JsonObject jsonObject2 = jsonObject;
        TextView textView = new TextView(this.f29959e.f19171j.getContext());
        String z10 = w1.z(jsonObject2, "title");
        String z11 = w1.z(jsonObject2, TtmlNode.TAG_STYLE);
        JsonArray n10 = w1.n(jsonObject2, "args");
        JsonObject u10 = w1.u(jsonObject2, "action");
        ArrayList<y0> arrayList = new ArrayList<>();
        int i10 = 0;
        for (Object next : n10) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.t();
            }
            JsonElement jsonElement = (JsonElement) next;
            String str = StyleConstants.SpecialSymbols.PLACEHOLDER_START + i10 + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
            String z12 = w1.z(jsonElement, "value");
            String z13 = w1.z(jsonElement, TtmlNode.TAG_STYLE);
            if (z12 != null) {
                String a10 = zf.b.f40949a.a(z12);
                if (z10 != null) {
                    String str2 = a10;
                    int l02 = s.l0(z10, str, 0, false, 6, (Object) null);
                    if (l02 >= 0) {
                        arrayList.add(new y0(l02, str2.length() + l02, d.f30691a.b0(y7.f(z13))));
                        z10 = s.H0(z10, l02, str.length() + l02, str2).toString();
                    }
                }
            }
            i10 = i11;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z10);
        for (y0 y0Var : arrayList) {
            p1.e(y0Var.c(), spannableStringBuilder, y0Var.b(), y0Var.a());
        }
        textView.setText(spannableStringBuilder);
        if (u10.size() > 0) {
            textView.setOnClickListener(new o1(fragment, u10));
        }
        this.f29959e.f19171j.addView(textView);
        d.h(textView, y7.f(z11));
    }

    /* access modifiers changed from: private */
    public static final void E(Fragment fragment, JsonObject jsonObject, View view) {
        i.j().g(fragment, jsonObject);
    }

    /* access modifiers changed from: private */
    public final void G(Fragment fragment) {
        JsonObject L = w1.L(w1.L(p().p()).get("info"));
        if (g.c(L.get("visibility"), false, 2, (Object) null)) {
            this.f29959e.f19171j.removeAllViews();
            this.f29959e.f19171j.setVisibility(0);
            for (JsonElement L2 : w1.H(L.get("data"))) {
                JsonObject L3 = w1.L(L2);
                if (g.c(L3.get("visibility"), false, 2, (Object) null)) {
                    D(L3, fragment);
                }
            }
            return;
        }
        this.f29959e.f19171j.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public final void H(long j10) {
        String Q1 = MfRAMService.R1().Q1(j10);
        o0.h(Q1).x(new p()).l(this.f29959e.f19168g, o0.e(Q1));
    }

    /* access modifiers changed from: private */
    public static final void I(Fragment fragment, View view) {
        i.j().g(fragment, u0.J("sn.avatar-main-screen", y6.b.PUSHED));
    }

    /* access modifiers changed from: private */
    public static final void J(Fragment fragment, View view) {
        if (fragment != null) {
            f0.A0().r0();
        }
    }

    public void r() {
        t6 t6Var = this.f29960f;
        if (t6Var != null) {
            t6Var.b();
        }
        this.f29960f = null;
    }

    public void u(Fragment fragment) {
        boolean z10;
        ae.a aVar = this.f29959e;
        aVar.f19165d.setVisibility(0);
        aVar.f19168g.setVisibility(0);
        aVar.f19170i.setVisibility(0);
        String P1 = MfRAMService.R1().P1("");
        if (P1.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            o0.h(P1).x(new p()).r(k1.profile_default_icon).l(aVar.f19168g, o0.e(P1));
        }
        if (com.pokerstars.mf.k1.AVATAR_PICKER.on() && MfRAMService.R1().B3()) {
            aVar.f19168g.setOnClickListener(new m1(fragment));
            aVar.f19166e.setVisibility(0);
        }
        aVar.f19164c.setVisibility(0);
        if (p().q()) {
            aVar.f19163b.setVisibility(0);
            aVar.f19163b.setOnClickListener(new n1(fragment));
        }
        this.f29961g = new a(this, fragment);
        this.f29962h = new b(this, fragment);
        this.f29960f = new c(this, fragment);
        G(fragment);
        JsonObject L = w1.L(w1.L(p().p()).get(OTUXParamsKeys.OT_UX_BUTTONS));
        if (g.c(L.get("visibility"), false, 2, (Object) null)) {
            aVar.f19167f.removeAllViews();
            aVar.f19167f.setVisibility(0);
            for (JsonElement L2 : w1.H(L.get("data"))) {
                JsonObject L3 = w1.L(L2);
                if (g.c(L3.get("visibility"), false, 2, (Object) null)) {
                    B(aVar.f19167f.getContext(), L3, fragment);
                }
            }
            return;
        }
        aVar.f19167f.setVisibility(8);
    }
}
