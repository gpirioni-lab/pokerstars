package he;

import android.webkit.WebView;
import com.pokerstars.casinog.fragments.a8;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.f;
import com.pokerstars.mf.h4;
import com.pokerstars.mf.i4;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.api.components.StarsWebFragment;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import nf.e;
import org.jetbrains.annotations.NotNull;
import we.i;
import zd.h;
import zd.l;

public final class g extends StarsWebFragment implements i4, z7, a8, e {

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f26073l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "PSELobbyFragment initialized";
        }
    }

    public void O() {
        e.a.a(this);
    }

    @NotNull
    public BaseWebViewContainer getWebViewContainer() {
        return initStarsWebContainer((StarsWebViewContainer) l.f29153a.b(h.class));
    }

    @NotNull
    public String i0() {
        return "sn.pse";
    }

    public void onResume() {
        super.onResume();
        y0();
        y();
        requireActivity().getWindow().setSoftInputMode(16);
    }

    public void v0() {
        h hVar;
        WebView l10;
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer instanceof h) {
            hVar = (h) baseWebViewContainer;
        } else {
            hVar = null;
        }
        if (hVar != null && (l10 = hVar.l()) != null) {
            i.f28681a.g(l10);
        }
    }

    public void y() {
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer instanceof h) {
            ((h) baseWebViewContainer).n();
        }
    }

    public /* synthetic */ void y0() {
        h4.a(this);
    }

    @NotNull
    public final g z0(String str) {
        a3 a3Var = a3.f30956a;
        a3.v(a3Var, a3Var, f.LOBBIES, (com.pokerstars.mf.e) null, (f[]) null, a.f26073l, 6, (Object) null);
        initWebTag("sportsbook-exchange", "sn.pse", true);
        setNavigatorTag(str);
        return this;
    }
}
