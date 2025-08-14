package kotlin.text;

import org.jetbrains.annotations.NotNull;
import wk.a;
import wk.b;

public enum g {
    IGNORE_CASE(2, 0, 2, (int) null),
    MULTILINE(8, 0, 2, (int) null),
    LITERAL(16, 0, 2, (int) null),
    UNIX_LINES(1, 0, 2, (int) null),
    COMMENTS(4, 0, 2, (int) null),
    DOT_MATCHES_ALL(32, 0, 2, (int) null),
    CANON_EQ(128, 0, 2, (int) null);
    
    private final int mask;
    private final int value;

    static {
        g[] $values;
        $ENTRIES = b.a($values);
    }

    private g(int i10, int i11) {
        this.value = i10;
        this.mask = i11;
    }

    @NotNull
    public static a<g> getEntries() {
        return $ENTRIES;
    }

    public int getMask() {
        return this.mask;
    }

    public int getValue() {
        return this.value;
    }
}
