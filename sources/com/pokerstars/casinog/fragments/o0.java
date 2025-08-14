package com.pokerstars.casinog.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import ce.c1;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfWebView;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.q;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import hf.u0;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import se.r0;

public final class o0 extends c1 {
    @NotNull
    public static final a F0 = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public JsonObject C0;
    /* access modifiers changed from: private */
    public String D0;
    @NotNull
    private final q E0 = new b(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String b(JsonObject jsonObject) {
            boolean z10;
            String c12 = MfLobbyService.n1().c1();
            if (c12 == null) {
                c12 = "";
            }
            if (c12.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return "";
            }
            List O0 = s.O0(c12, new String[]{StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX}, false, 0, 6, (Object) null);
            if (O0.isEmpty() || O0.size() < 2) {
                return c12;
            }
            JsonObject v10 = w1.v(jsonObject.get("freeSpinsPayload"), new String[0]);
            int K = w1.K(v10.get("remainingSpins"), 0);
            String O = w1.O(v10.get("currency"), "USD");
            String l10 = f1.l((long) w1.K(v10.get("betPerSpin"), 0), e1.Companion.a(O), 2, 0, (tf.q) null, false, 56, (Object) null);
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("remainingSpins", (Number) Integer.valueOf(K));
            jsonObject2.addProperty("valuePerSpin", l10);
            return ((String) O0.get(0)) + "?" + "ng_data" + "=" + jsonObject2.toString() + StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX + ((String) O0.get(1));
        }

        @NotNull
        public final JsonObject a(@NotNull JsonObject jsonObject, @NotNull String str) {
            JsonObject J = u0.J("sn.prompt-fsb-play-or-not", y6.b.DIALOG);
            J.add("freeSpinsPayload", jsonObject);
            J.addProperty("gameUUID", str);
            return J;
        }

        @NotNull
        public final o0 c(@NotNull JsonObject jsonObject) {
            o0 o0Var = new o0();
            o0Var.C0 = w1.L(jsonObject.get("freeSpinsPayload"));
            o0Var.D0 = w1.O(jsonObject.get("gameUUID"), "");
            fe.k1(o0Var, o0.F0.b(jsonObject), "", "sn.prompt-fsb-play-or-not");
            return o0Var;
        }
    }

    public static final class b extends q {

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ o0 f24304g;

        b(o0 o0Var) {
            this.f24304g = o0Var;
        }

        public boolean n(@NotNull String str, String[] strArr) {
            this.f24304g.c2(str, strArr);
            return true;
        }
    }

    @NotNull
    public static final JsonObject b2(@NotNull JsonObject jsonObject, @NotNull String str) {
        return F0.a(jsonObject, str);
    }

    /* access modifiers changed from: private */
    public final void c2(String str, String[] strArr) {
        if (Intrinsics.a(str, WebComponentsConstants.LEAVE)) {
            String str2 = this.D0;
            JsonObject jsonObject = null;
            if (str2 == null) {
                str2 = null;
            }
            o3 p10 = s1.p(str2);
            if (p10 != null) {
                if (strArr == null || !Intrinsics.a(strArr[0], WebComponentsConstants.BBA_RESULT_ACCEPTED)) {
                    r0.v1(p10);
                } else {
                    JsonObject jsonObject2 = this.C0;
                    if (jsonObject2 != null) {
                        jsonObject = jsonObject2;
                    }
                    r0.x1(p10, jsonObject);
                }
            }
            dismiss();
        }
    }

    @NotNull
    public static final o0 d2(@NotNull JsonObject jsonObject) {
        return F0.c(jsonObject);
    }

    /* access modifiers changed from: private */
    public static final void e2(o0 o0Var, View view) {
        o0Var.c2(WebComponentsConstants.LEAVE, (String[]) null);
    }

    public void onAttach(@NotNull Context context) {
        String string;
        super.onAttach(context);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("action-payload")) != null) {
            JsonObject G = w1.G(string);
            this.C0 = w1.v(G.get("freeSpinsPayload"), new String[0]);
            this.D0 = w1.O(G.get("gameUUID"), "");
        }
    }

    public boolean onBackPressed() {
        return true;
    }

    public void onDestroy() {
        this.E0.e((MfWebView) null);
        super.onDestroy();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.E0.e(this.Z);
        View findViewById = view.findViewById(m1.btn_close);
        if (findViewById != null) {
            findViewById.setOnClickListener(new n0(this));
        }
    }
}
