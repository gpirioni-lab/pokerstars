package kotlin.reflect;

import org.jetbrains.annotations.NotNull;
import wk.a;
import wk.b;

public enum r {
    INVARIANT,
    IN,
    OUT;

    static {
        r[] $values;
        $ENTRIES = b.a($values);
    }

    @NotNull
    public static a<r> getEntries() {
        return $ENTRIES;
    }
}
