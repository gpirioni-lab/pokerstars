package kotlin.reflect;

import org.jetbrains.annotations.NotNull;
import wk.a;
import wk.b;

public enum s {
    PUBLIC,
    PROTECTED,
    INTERNAL,
    PRIVATE;

    static {
        s[] $values;
        $ENTRIES = b.a($values);
    }

    @NotNull
    public static a<s> getEntries() {
        return $ENTRIES;
    }
}
