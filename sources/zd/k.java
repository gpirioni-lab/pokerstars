package zd;

import android.os.Bundle;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.components.starsweb.MiniGamesModule;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.PYRWebTokenType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import we.p1;
import yf.e;
import yf.f;

public final class k extends StarsWebViewContainer {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f29148e = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f29149a = "";

    /* renamed from: b  reason: collision with root package name */
    private boolean f29150b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f29151c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Notifications.Listener f29152d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public k() {
        j jVar = new j(this);
        this.f29152d = jVar;
        Notifications.addListener(Notifications.NotificationType.PNR_NAVIGATION, jVar);
    }

    private final void l() {
        boolean z10;
        if (this.f29150b && this.f29151c) {
            if (this.f29149a.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                navigateToPage(this.f29149a);
                this.f29149a = "";
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void m(k kVar, Bundle bundle, Fragment fragment) {
        String str;
        if (bundle != null) {
            str = bundle.getString("SW_NAVIGATION_SCREEN");
        } else {
            str = null;
        }
        if (str != null) {
            kVar.n(str);
        }
    }

    /* access modifiers changed from: protected */
    public boolean allowRecycling() {
        return false;
    }

    public void destroyContainer() {
        Notifications.removeListener(Notifications.NotificationType.PNR_NAVIGATION, this.f29152d);
        super.destroyContainer();
    }

    @NotNull
    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public void handleLogin(long j10, String str) {
        if (getState() != BaseWebViewContainer.State.LOADED) {
            reloadWebPage();
        }
        super.handleLogin(j10, str);
    }

    /* access modifiers changed from: protected */
    public void handleLogout() {
        this.f29150b = false;
        this.f29149a = "";
        super.handleLogout();
    }

    /* access modifiers changed from: protected */
    public void initStarsWebModules() {
        super.initStarsWebModules();
        addStarsWebModule(new e());
        addStarsWebModule(new f());
        addStarsWebModule(new MiniGamesModule());
    }

    public final WebView k() {
        return getWebView();
    }

    public final void n(@NotNull String str) {
        if (p1.u(str)) {
            this.f29149a = str;
            l();
        }
    }

    public void onPause() {
        this.f29151c = false;
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        this.f29151c = true;
        l();
    }

    public void onStarsReadyCallback() {
        this.f29150b = true;
        l();
    }
}
