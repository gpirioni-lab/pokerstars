package le;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public enum m {
    StarsWebCashier("swc"),
    LegacyCashier("legacy"),
    None("none");
    
    @NotNull
    public static final a Companion = null;
    @NotNull
    private final String value;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final m a(@NotNull String str) {
            for (m mVar : m.values()) {
                if (Intrinsics.a(mVar.getValue(), str)) {
                    return mVar;
                }
            }
            return null;
        }
    }

    static {
        Companion = new a((DefaultConstructorMarker) null);
    }

    private m(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
