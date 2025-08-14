package rm;

import java.util.Arrays;
import kotlin.reflect.jvm.internal.impl.types.o0;
import org.jetbrains.annotations.NotNull;
import pl.h0;

public final class e extends o<Character> {
    public e(char c10) {
        super(Character.valueOf(c10));
    }

    private final String c(char c10) {
        return c10 == 8 ? "\\b" : c10 == 9 ? "\\t" : c10 == 10 ? "\\n" : c10 == 12 ? "\\f" : c10 == 13 ? "\\r" : e(c10) ? String.valueOf(c10) : "?";
    }

    private final boolean e(char c10) {
        byte type = (byte) Character.getType(c10);
        return (type == 0 || type == 13 || type == 14 || type == 15 || type == 16 || type == 18 || type == 19) ? false : true;
    }

    @NotNull
    /* renamed from: d */
    public o0 a(@NotNull h0 h0Var) {
        return h0Var.l().u();
    }

    @NotNull
    public String toString() {
        return String.format("\\u%04X ('%s')", Arrays.copyOf(new Object[]{Integer.valueOf(((Character) b()).charValue()), c(((Character) b()).charValue())}, 2));
    }
}
