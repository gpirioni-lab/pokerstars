package he;

import com.pokerstars.mf.i4;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.api.components.StarsWebFragment;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import zd.f;

public final class f extends StarsWebFragment implements i4, z7 {
    @NotNull
    public static final a I = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final f a() {
            return new f();
        }
    }

    @NotNull
    public static final f y0() {
        return I.a();
    }

    @NotNull
    public String getStyleName() {
        return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_NO_NAVIGATION_BAR_STYLE;
    }

    @NotNull
    public BaseWebViewContainer getWebViewContainer() {
        return zd.f.f29143b.a(f.a.C0459a.GAME);
    }

    @NotNull
    public String i0() {
        return "sn.starsrewards.game";
    }
}
