package he;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.s;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.i4;
import com.pokerstars.mf.s9;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.StarsWebFragment;
import com.pokerstars.mpbba.api.e;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.t;
import ld.j1;
import org.jetbrains.annotations.NotNull;
import sk.m;
import we.g0;

public final class c extends StarsWebFragment implements i4, z7, NavigationBarDelegate {
    @NotNull
    public static final a P = new a((DefaultConstructorMarker) null);
    private boolean I;
    private boolean K;
    private s9 L;
    @NotNull
    private final m O = o.a(b.f26069l);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static final class b extends t implements Function0<JsonObject> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f26069l = new b();

        b() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final JsonObject invoke() {
            return w1.L(y7.e().h("@home-games-web-fragment-style"));
        }
    }

    /* renamed from: he.c$c  reason: collision with other inner class name */
    public static final class C0373c implements s9 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f26070a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f26071b;

        C0373c(c cVar, View view) {
            this.f26070a = cVar;
            this.f26071b = view;
        }

        public void c0() {
            this.f26070a.A0(this.f26071b);
        }
    }

    /* access modifiers changed from: private */
    public final void A0(View view) {
        s activity = getActivity();
        if (activity != null) {
            g0.M(activity, view, j1.lobby_tab_background, g0.d());
        }
    }

    private final View B0(String str, String str2) {
        ImageView imageView = new ImageView(getActivity());
        imageView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -1));
        imageView.setOnClickListener(new b(str2, this));
        d.h(imageView, D0().get(str));
        return imageView;
    }

    /* access modifiers changed from: private */
    public static final void C0(String str, c cVar, View view) {
        sd.c cVar2 = sd.c.f28159a;
        cVar2.q("home-games-" + str);
        s0 s0Var = s0.f39155a;
        String format = String.format("var e = document.createEvent('CustomEvent'); e.initCustomEvent('starsmenutap',true,true,'%s');document.dispatchEvent(e);", Arrays.copyOf(new Object[]{str}, 1));
        BaseWebViewContainer baseWebViewContainer = cVar.webViewContainer;
        if (baseWebViewContainer != null) {
            baseWebViewContainer.executeCommand(format);
        }
    }

    private final JsonObject D0() {
        return (JsonObject) this.O.getValue();
    }

    @NotNull
    public final c E0() {
        initWebTag("home-games-web-lobby", "sn.homegames-web", true);
        return this;
    }

    public final void F0(boolean z10, boolean z11) {
        if (this.I != z10 || this.K != z11) {
            this.I = z10;
            this.K = z11;
            g3.X(this, (Navigator.OnCompletedListener) null);
        }
    }

    public /* synthetic */ List getLeftButtons() {
        return e.a(this);
    }

    @NotNull
    public NavigationBarDelegate getNavigationBarDelegate() {
        return this;
    }

    public List<View> getRightButtons() {
        ArrayList arrayList = null;
        if (b2.k("withHomeGamesHeaderButtons", false, false, 4, (Object) null)) {
            arrayList = new ArrayList();
            if (this.I) {
                arrayList.add(B0("ivShareBtn", FirebaseAnalytics.Event.SHARE));
            }
            if (this.K) {
                arrayList.add(B0("ivSettingsBtn", "settings"));
            }
        }
        return arrayList;
    }

    public String getTitleText() {
        return getTitle();
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    @NotNull
    public BaseWebViewContainer getWebViewContainer() {
        return initStarsWebContainer(new zd.c());
    }

    @NotNull
    public String i0() {
        return "sn.homegames-web";
    }

    public void onDestroyView() {
        y7.e().n(this.L);
        this.L = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.L == null) {
            this.L = new C0373c(this, view);
        }
        y7.e().d(this.L);
        A0(view);
    }

    public boolean showLeftBackButton() {
        return true;
    }
}
