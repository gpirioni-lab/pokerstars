package com.pokerstars.casinog.fragments;

import ae.m0;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import cf.o;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import we.p1;
import ze.i;

public final class b0 extends r {
    @NotNull

    /* renamed from: i0  reason: collision with root package name */
    public static final a f23865i0 = new a((DefaultConstructorMarker) null);
    private String Z;

    /* renamed from: a0  reason: collision with root package name */
    private String f23866a0;

    /* renamed from: f0  reason: collision with root package name */
    private JsonObject f23867f0;

    /* renamed from: g0  reason: collision with root package name */
    private m0 f23868g0;

    /* renamed from: h0  reason: collision with root package name */
    private o f23869h0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b0 a(@NotNull String str, String str2) {
            b0 b0Var = new b0();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_CATEGORY_ID", str);
            bundle.putBoolean("secondary", true);
            bundle.putString("ARG_TITLE", str2);
            b0Var.setArguments(bundle);
            return b0Var;
        }
    }

    @NotNull
    public static final b0 Y0(@NotNull String str, String str2) {
        return f23865i0.a(str, str2);
    }

    public String getTitleText() {
        return this.f23866a0;
    }

    @NotNull
    public String i0() {
        String str;
        o oVar = this.f23869h0;
        if ((oVar == null || (str = oVar.r()) == null) && (str = this.Z) == null) {
            str = "";
        }
        return "sn.all-games-filter-" + str;
    }

    public boolean isTabBarVisible() {
        return false;
    }

    public void onCreate(Bundle bundle) {
        String str;
        Object obj;
        boolean z10;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str2 = null;
        if (arguments != null) {
            str = arguments.getString("ARG_CATEGORY_ID");
        } else {
            str = null;
        }
        this.Z = str;
        Iterator it = MfLobbyService.n1().r0().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.a(w1.N(w1.L((JsonElement) obj).get("catId")), this.Z)) {
                break;
            }
        }
        JsonElement jsonElement = (JsonElement) obj;
        if (jsonElement != null) {
            String C = p1.C(w1.z(jsonElement, "lbl"));
            if (C.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                str2 = C;
            } else {
                Bundle arguments2 = getArguments();
                if (arguments2 != null) {
                    str2 = arguments2.getString("ARG_TITLE");
                }
            }
            this.f23866a0 = str2;
            this.f23867f0 = w1.L(jsonElement);
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        m0 c10 = m0.c(layoutInflater, viewGroup, false);
        this.f23868g0 = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.f23868g0 = null;
        this.f23869h0 = null;
        super.onDestroyView();
    }

    /* access modifiers changed from: protected */
    public void onLogout() {
        super.onLogout();
        g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        FrameLayout frameLayout;
        JsonObject jsonObject;
        super.onViewCreated(view, bundle);
        m0 m0Var = this.f23868g0;
        if (m0Var != null && (frameLayout = m0Var.f19844b) != null && (jsonObject = this.f23867f0) != null) {
            frameLayout.removeAllViews();
            String N = w1.N(jsonObject.get(TtmlNode.TAG_STYLE));
            if (N != null) {
                i.a aVar = i.f40865a;
                o d10 = aVar.d(w1.O(jsonObject.get("uuid"), StyleConstants.SystemFontNames.DEFAULT), N, frameLayout, this);
                this.f23869h0 = d10;
                if (d10 != null) {
                    aVar.a(d10, jsonObject, 0);
                    frameLayout.addView(d10.itemView, 0);
                }
            }
        }
    }
}
