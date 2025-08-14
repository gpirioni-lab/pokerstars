package pl;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public enum e0 {
    FINAL,
    SEALED,
    OPEN,
    ABSTRACT;
    
    @NotNull
    public static final a Companion = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e0 a(boolean z10, boolean z11, boolean z12) {
            if (z10) {
                return e0.SEALED;
            }
            if (z11) {
                return e0.ABSTRACT;
            }
            if (z12) {
                return e0.OPEN;
            }
            return e0.FINAL;
        }
    }

    static {
        Companion = new a((DefaultConstructorMarker) null);
    }
}
