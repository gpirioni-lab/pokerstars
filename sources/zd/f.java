package zd;

import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.PYRWebTokenType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import yf.b;

public final class f extends StarsWebViewContainer {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f29143b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final a.C0459a f29144a;

    public static final class a {

        /* renamed from: zd.f$a$a  reason: collision with other inner class name */
        public enum C0459a {
            LOBBY("mobile"),
            DETAILS("mobile-detail"),
            GAME(WebComponentsConstants.GAME);
            
            @NotNull
            private final String link;

            private C0459a(String str) {
                this.link = str;
            }

            @NotNull
            public final String getLink() {
                return this.link;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final f a(@NotNull C0459a aVar) {
            return new f(aVar);
        }
    }

    public f(@NotNull a.C0459a aVar) {
        this.f29144a = aVar;
    }

    @NotNull
    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String getWebTag() {
        return "loyalty_widget_refresh";
    }

    /* access modifiers changed from: protected */
    public void initStarsWebModules() {
        super.initStarsWebModules();
        addStarsWebModule(new b());
    }

    public void setUrl(String str) {
        String str2;
        if (str != null) {
            str2 = UrlUtils.safeParseUri("LoyaltyWidgetContainer", str).buildUpon().fragment(this.f29144a.getLink()).toString();
        } else {
            str2 = null;
        }
        super.setUrl(str2);
    }
}
