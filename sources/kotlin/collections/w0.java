package kotlin.collections;

import org.jetbrains.annotations.NotNull;
import wk.a;
import wk.b;

enum w0 {
    Ready,
    NotReady,
    Done,
    Failed;

    static {
        w0[] $values;
        $ENTRIES = b.a($values);
    }

    @NotNull
    public static a<w0> getEntries() {
        return $ENTRIES;
    }
}
