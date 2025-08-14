package com.pokerstars.casinog.fragments;

import ae.f1;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import cf.o;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.b4;
import com.pokerstars.mf.t1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.x3;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ze.i;

public final class c3 extends r implements t1.a {
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    public static final a f23892g0 = new a((DefaultConstructorMarker) null);
    private JsonObject Z;

    /* renamed from: a0  reason: collision with root package name */
    private boolean f23893a0;

    /* renamed from: f0  reason: collision with root package name */
    private f1 f23894f0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c3 a() {
            return new c3();
        }
    }

    private final JsonObject Y0(JsonElement jsonElement) {
        JsonObject L = w1.L(jsonElement);
        L.addProperty("show_legal_footer", Boolean.TRUE);
        return L;
    }

    private final void Z0() {
        f1 f1Var;
        LinearLayout linearLayout;
        JsonObject jsonObject = this.Z;
        if (jsonObject != null && (f1Var = this.f23894f0) != null && (linearLayout = f1Var.f19455b) != null) {
            linearLayout.removeAllViews();
            String N = w1.N(jsonObject.get(TtmlNode.TAG_STYLE));
            if (N != null) {
                i.a aVar = i.f40865a;
                o d10 = aVar.d(w1.O(jsonObject.get("uuid"), StyleConstants.SystemFontNames.DEFAULT), N, linearLayout, this);
                aVar.a(d10, jsonObject, 0);
                linearLayout.addView(d10.itemView, 0);
            }
            boolean I = w1.I(jsonObject.get("visibility"), true);
            x3 x3Var = this.I;
            if (x3Var != null) {
                x3Var.E(!I);
            }
        }
    }

    private final JsonElement a1() {
        Object obj;
        Iterator it = MfLobbyService.n1().r0().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.a(w1.N(w1.L((JsonElement) obj).get("catId")), "live_dealer")) {
                break;
            }
        }
        return (JsonElement) obj;
    }

    public void P() {
        MfLobbyService.n1().P();
        JsonElement a12 = a1();
        if (a12 != null) {
            JsonObject Y0 = Y0(a12);
            if (!Intrinsics.a(this.Z, Y0)) {
                this.Z = Y0;
                if (isResumed()) {
                    Z0();
                } else {
                    this.f23893a0 = true;
                }
            }
        }
    }

    @NotNull
    public String i0() {
        return "sn.livedealer";
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        t1.f31678a.h(this);
        JsonElement a12 = a1();
        if (a12 != null) {
            this.Z = Y0(a12);
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        f1 c10 = f1.c(layoutInflater, viewGroup, false);
        this.f23894f0 = c10;
        FrameLayout b10 = c10.b();
        x3 x3Var = new x3(i0(), (b4) null, 2, (DefaultConstructorMarker) null);
        this.I = x3Var;
        x3Var.E(true);
        return x3Var.x(b10, getLayoutInflater(), bundle);
    }

    public void onDestroy() {
        super.onDestroy();
        t1.f31678a.q(this);
    }

    public void onDestroyView() {
        this.f23894f0 = null;
        super.onDestroyView();
    }

    public void onResume() {
        super.onResume();
        if (this.f23893a0) {
            this.f23893a0 = false;
            Z0();
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Z0();
    }
}
