package le;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public enum e {
    DEFAULT(StyleConstants.SystemFontNames.DEFAULT),
    LIVE_CASINO("live_casino");
    
    @NotNull
    public static final a Companion = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e a(String str) {
            boolean z10;
            if (str == null || r.E(str)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return e.DEFAULT;
            }
            try {
                return e.valueOf(str.toUpperCase(Locale.ROOT));
            } catch (Exception unused) {
                return e.DEFAULT;
            }
        }
    }

    static {
        Companion = new a((DefaultConstructorMarker) null);
    }

    private e(String str) {
    }
}
