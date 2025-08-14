package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.webkit.WebView;
import com.pokerstars.mf.h4;
import com.pokerstars.mf.i4;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.api.components.StarsWebFragment;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import we.i;
import we.p1;
import zd.k;
import zd.l;

public final class ib extends StarsWebFragment implements a8, i4 {
    @NotNull
    public static final a I = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ib b(a aVar, y6.b bVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bVar = null;
            }
            if ((i10 & 2) != 0) {
                str = "";
            }
            return aVar.a(bVar, str);
        }

        @NotNull
        public final ib a(y6.b bVar, @NotNull String str) {
            String str2;
            ib ibVar = new ib();
            Bundle bundle = new Bundle();
            if (bVar != null) {
                str2 = bVar.f31848id;
            } else {
                str2 = null;
            }
            bundle.putString("mode", str2);
            bundle.putString("navigation_path", str);
            ibVar.setArguments(bundle);
            ibVar.initWebTag("mktg-prhub-embedded", "sn.promo.rewards", true);
            return ibVar;
        }
    }

    @NotNull
    public static final ib z0(y6.b bVar, @NotNull String str) {
        return I.a(bVar, str);
    }

    @NotNull
    public BaseWebViewContainer getWebViewContainer() {
        String string;
        k kVar = (k) l.f29153a.b(k.class);
        Bundle arguments = getArguments();
        if (!(arguments == null || (string = arguments.getString("navigation_path")) == null || !p1.u(string))) {
            kVar.n(string);
        }
        return initStarsWebContainer(kVar);
    }

    @NotNull
    public String i0() {
        return "sn.promo.rewards";
    }

    public void onResume() {
        super.onResume();
        y0();
    }

    public void v0() {
        k kVar;
        WebView k10;
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer instanceof k) {
            kVar = (k) baseWebViewContainer;
        } else {
            kVar = null;
        }
        if (kVar != null && (k10 = kVar.k()) != null) {
            i.f28681a.g(k10);
        }
    }

    public /* synthetic */ void y0() {
        h4.a(this);
    }
}
