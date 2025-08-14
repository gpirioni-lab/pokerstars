package he;

import android.webkit.WebView;
import com.pokerstars.casinog.fragments.a8;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.f;
import com.pokerstars.mf.h4;
import com.pokerstars.mf.i4;
import com.pokerstars.mf.v1;
import com.pokerstars.mpbba.api.components.StarsWebFragment;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import nf.e;
import org.jetbrains.annotations.NotNull;
import we.i;
import zd.l;

public final class d extends StarsWebFragment implements i4, a8, e {

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f26072l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "ISPLobbyFragment initialized";
        }
    }

    public void O() {
        e.a.a(this);
    }

    @NotNull
    public BaseWebViewContainer getWebViewContainer() {
        return initStarsWebContainer((StarsWebViewContainer) l.f29153a.b(zd.d.class));
    }

    @NotNull
    public String i0() {
        return "sn.sports";
    }

    public void onResume() {
        super.onResume();
        if (v1.h()) {
            y0();
        }
        y();
    }

    public void v0() {
        zd.d dVar;
        WebView l10;
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer instanceof zd.d) {
            dVar = (zd.d) baseWebViewContainer;
        } else {
            dVar = null;
        }
        if (dVar != null && (l10 = dVar.l()) != null) {
            i.f28681a.g(l10);
        }
    }

    public void y() {
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer instanceof zd.d) {
            ((zd.d) baseWebViewContainer).n();
        }
    }

    public /* synthetic */ void y0() {
        h4.a(this);
    }

    @NotNull
    public final d z0(String str) {
        a3 a3Var = a3.f30956a;
        a3.v(a3Var, a3Var, f.LOBBIES, (com.pokerstars.mf.e) null, (f[]) null, a.f26072l, 6, (Object) null);
        initWebTag("sportsbook-isp-home", "sn.sports", true);
        setNavigatorTag(str);
        return this;
    }
}
