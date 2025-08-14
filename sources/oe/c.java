package oe;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public enum c {
    VERTICAL;

    static final class a extends c {
        a(String str, int i10) {
            super(str, i10, (DefaultConstructorMarker) null);
        }

        @NotNull
        public String convertFormat(@NotNull String str) {
            switch (str.hashCode()) {
                case 48658:
                    return !str.equals("112") ? str : "121";
                case 48691:
                    return !str.equals("124") ? str : "142";
                case 49621:
                    return !str.equals("214") ? str : "241";
                case 1508419:
                    return !str.equals("1114") ? str : "1411";
                default:
                    return str;
            }
        }
    }

    @NotNull
    public String convertFormat(@NotNull String str) {
        return str;
    }
}
