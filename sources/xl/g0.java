package xl;

import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public enum g0 {
    IGNORE(WebComponentsConstants.BBA_RESULT_IGNORE),
    WARN("warn"),
    STRICT("strict");
    
    @NotNull
    public static final a Companion = null;
    @NotNull
    private final String description;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Companion = new a((DefaultConstructorMarker) null);
    }

    private g0(String str) {
        this.description = str;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final boolean isIgnore() {
        return this == IGNORE;
    }

    public final boolean isWarning() {
        return this == WARN;
    }
}
