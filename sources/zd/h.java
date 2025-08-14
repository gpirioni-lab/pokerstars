package zd;

import android.net.Uri;
import com.pokerstars.mpbba.impl.components.WebViewScreenUtils;
import java.net.URL;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nf.a;
import org.jetbrains.annotations.NotNull;
import yf.c;

public final class h extends a {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f29145d = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f29146c = "function onMessageFromPse(ev) { if (ev != null && ev.data != null && ev.data.type == \"loginToPlaceBet\") {ev.stopPropagation(); starsweb.auth.login();} }window.addEventListener(\"message\", onMessageFromPse);";

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* access modifiers changed from: protected */
    public boolean allowRecycling() {
        return false;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public StringBuilder getInitStarsWebCommands() {
        StringBuilder initStarsWebCommands = super.getInitStarsWebCommands();
        initStarsWebCommands.append(this.f29146c);
        return initStarsWebCommands;
    }

    /* access modifiers changed from: protected */
    public void initStarsWebModules() {
        super.initStarsWebModules();
        addStarsWebModule(new c());
    }

    @NotNull
    public String k(@NotNull String str, String str2, @NotNull URL url) {
        String i12 = s.i1(url.toString(), "/exchange/", (String) null, 2, (Object) null);
        return i12 + "/" + str;
    }

    public a.C0688a m() {
        return rf.a.f39663d.g();
    }

    /* access modifiers changed from: protected */
    public boolean processURL(WebViewScreenUtils.UriDetails uriDetails) {
        boolean z10;
        Uri uri;
        String uri2;
        if (uriDetails == null || (uri = uriDetails.uri) == null || (uri2 = uri.toString()) == null || !s.W(uri2, "/#/mybets", false, 2, (Object) null)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            return super.processURL(uriDetails);
        }
        if (!pf.a.f39427d.k("sportsisp/my-bets/")) {
            of.a.n("BetHistory", false, 2, (Object) null);
        }
        return true;
    }
}
