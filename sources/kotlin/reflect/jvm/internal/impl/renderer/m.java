package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public enum m {
    ;

    static final class a extends m {
        a(String str, int i10) {
            super(str, i10, (DefaultConstructorMarker) null);
        }

        @NotNull
        public String escape(@NotNull String str) {
            return r.L(r.L(str, "<", "&lt;", false, 4, (Object) null), ">", "&gt;", false, 4, (Object) null);
        }
    }

    static final class b extends m {
        b(String str, int i10) {
            super(str, i10, (DefaultConstructorMarker) null);
        }

        @NotNull
        public String escape(@NotNull String str) {
            return str;
        }
    }

    @NotNull
    public abstract String escape(@NotNull String str);
}
