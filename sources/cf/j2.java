package cf;

import ae.y3;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.c8;
import com.pokerstars.mf.t9;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import hf.i;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import sd.c;
import we.o0;
import we.p1;
import zf.b;

public final class j2 extends n implements t9 {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f29764h = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final y3 f29765e;

    /* renamed from: f  reason: collision with root package name */
    private JsonObject f29766f;

    /* renamed from: g  reason: collision with root package name */
    private String f29767g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final void d(JsonObject jsonObject, View view, y3 y3Var, Fragment fragment) {
            JsonObject u10 = w1.u(jsonObject, ProductAction.ACTION_DETAIL);
            if (u10.size() > 0) {
                g(u10, y3Var.f20356b);
            }
            JsonObject v10 = w1.v(jsonObject, ProductAction.ACTION_DETAIL, "leftLbl");
            if (v10.size() > 0) {
                g(v10, y3Var.f20359e);
            }
            JsonObject v11 = w1.v(jsonObject, ProductAction.ACTION_DETAIL, "rightLbl");
            if (v11.size() > 0) {
                g(v11, y3Var.f20356b);
            }
            JsonObject u11 = w1.u(jsonObject, "action");
            if (u11.size() == 0) {
                view.setOnClickListener((View.OnClickListener) null);
                view.setClickable(false);
                return;
            }
            view.setClickable(true);
            view.setOnClickListener(new h2(u11, fragment));
        }

        /* access modifiers changed from: private */
        public static final void e(JsonObject jsonObject, Fragment fragment, View view) {
            if (!jsonObject.has("processingAction")) {
                jsonObject.addProperty("processingAction", Boolean.TRUE);
                f0.A0().r0();
                c.f28159a.q(w1.N(jsonObject.get("d")));
                i.j().g(fragment, jsonObject);
                f0.M.postDelayed(new i2(jsonObject), 625);
            }
        }

        /* access modifiers changed from: private */
        public static final void f(JsonObject jsonObject) {
            jsonObject.remove("processingAction");
        }

        private final void g(JsonObject jsonObject, TextView textView) {
            int l02;
            if (textView != null) {
                String z10 = w1.z(jsonObject, "title");
                ArrayList<y0> arrayList = new ArrayList<>();
                int i10 = 0;
                if (z10 == null) {
                    textView.setText("");
                    i10 = 8;
                } else {
                    int i11 = 0;
                    for (Object next : w1.n(jsonObject, "args")) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            r.t();
                        }
                        JsonElement jsonElement = (JsonElement) next;
                        String str = StyleConstants.SpecialSymbols.PLACEHOLDER_START + i11 + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
                        String z11 = w1.z(jsonElement, "value");
                        String z12 = w1.z(jsonElement, TtmlNode.TAG_STYLE);
                        if (z11 != null) {
                            String a10 = b.f40949a.a(z11);
                            if (z10 != null && (l02 = s.l0(z10, str, 0, false, 6, (Object) null)) >= 0) {
                                arrayList.add(new y0(l02, a10.length() + l02, d.f30691a.b0(y7.f(z12))));
                                z10 = s.H0(z10, l02, str.length() + l02, a10).toString();
                            }
                        }
                        i11 = i12;
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z10);
                    for (y0 y0Var : arrayList) {
                        p1.e(y0Var.c(), spannableStringBuilder, y0Var.b(), y0Var.a());
                    }
                    textView.setText(spannableStringBuilder);
                }
                textView.setVisibility(i10);
            }
        }
    }

    public j2(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f29765e = y3.a(view);
    }

    public void F() {
        a aVar = f29764h;
        JsonObject jsonObject = this.f29766f;
        if (jsonObject == null) {
            jsonObject = null;
        }
        aVar.d(jsonObject, this.itemView, this.f29765e, u());
        String str = this.f29767g;
        if (str != null && !Boolean.parseBoolean(b.f40949a.a(str))) {
            c8.f31045a.d(this);
        }
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        boolean z10;
        this.f29766f = jsonObject;
        String A = w1.A(jsonObject, ProductAction.ACTION_DETAIL, "leftImg");
        ImageView imageView = this.f29765e.f20357c;
        int i11 = 0;
        if (A == null || A.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i11 = 8;
        } else {
            imageView.setImageResource(o0.m(A));
        }
        imageView.setVisibility(i11);
        this.f29765e.f20356b.setVisibility(4);
        this.f29765e.f20359e.setText(w1.z(jsonObject, "title"));
        f29764h.d(jsonObject, this.itemView, this.f29765e, u());
        String z11 = w1.z(jsonObject, "detail.countdown");
        this.f29767g = z11;
        if (z11 == null) {
            return;
        }
        if (Boolean.parseBoolean(b.f40949a.a(z11))) {
            c8.f31045a.b(this);
        } else {
            c8.f31045a.d(this);
        }
    }

    public void s(boolean z10) {
        if (z10) {
            JsonObject jsonObject = this.f29766f;
            if (jsonObject == null) {
                jsonObject = null;
            }
            if (Boolean.parseBoolean(b.f40949a.a(p1.C(w1.z(jsonObject, "detail.countdown"))))) {
                c8.f31045a.b(this);
                return;
            }
            return;
        }
        c8.f31045a.d(this);
    }
}
