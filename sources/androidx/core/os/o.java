package androidx.core.os;

import androidx.annotation.Nullable;
import androidx.core.util.c;

public class o extends RuntimeException {
    public o(@Nullable String str) {
        super(c.e(str, "The operation has been canceled."));
    }
}
