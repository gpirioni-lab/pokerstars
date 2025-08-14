package kotlin.io;

import org.jetbrains.annotations.NotNull;
import wk.a;
import wk.b;

public enum FileWalkDirection {
    TOP_DOWN,
    BOTTOM_UP;

    static {
        FileWalkDirection[] $values;
        $ENTRIES = b.a($values);
    }

    @NotNull
    public static a<FileWalkDirection> getEntries() {
        return $ENTRIES;
    }
}
