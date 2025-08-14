package kotlin.reflect;

import org.jetbrains.annotations.NotNull;
import wk.b;

public interface k extends b {

    public enum a {
        INSTANCE,
        EXTENSION_RECEIVER,
        VALUE;

        static {
            a[] $values;
            $ENTRIES = b.a($values);
        }

        @NotNull
        public static wk.a<a> getEntries() {
            return $ENTRIES;
        }
    }

    boolean b();

    int getIndex();

    @NotNull
    a getKind();

    String getName();

    @NotNull
    p getType();

    boolean o();
}
