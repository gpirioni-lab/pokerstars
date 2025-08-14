package sk;

import org.jetbrains.annotations.NotNull;
import wk.a;
import wk.b;

public enum q {
    SYNCHRONIZED,
    PUBLICATION,
    NONE;

    static {
        q[] $values;
        $ENTRIES = b.a($values);
    }

    @NotNull
    public static a<q> getEntries() {
        return $ENTRIES;
    }
}
