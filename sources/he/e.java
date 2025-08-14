package he;

import com.pokerstars.mf.i4;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.api.components.StarsWebFragment;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import zd.f;

public final class e extends StarsWebFragment implements i4, z7 {
    @NotNull
    public static final a I = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e a() {
            return new e();
        }
    }

    @NotNull
    public static final e y0() {
        return I.a();
    }

    @NotNull
    public BaseWebViewContainer getWebViewContainer() {
        return initStarsWebContainer(new f(f.a.C0459a.DETAILS));
    }

    @NotNull
    public String i0() {
        return "sn.starsrewards.details";
    }
}
