package vk;

import org.jetbrains.annotations.NotNull;
import wk.b;

public enum a {
    COROUTINE_SUSPENDED,
    UNDECIDED,
    RESUMED;

    static {
        a[] $values;
        $ENTRIES = b.a($values);
    }

    @NotNull
    public static wk.a<a> getEntries() {
        return $ENTRIES;
    }
}
