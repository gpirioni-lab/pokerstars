package okhttp3.internal.ws;

import okio.h;
import org.jetbrains.annotations.NotNull;

public final class MessageDeflaterKt {
    /* access modifiers changed from: private */
    @NotNull
    public static final h EMPTY_DEFLATE_BLOCK = h.f44232d.b("000000ffff");
    private static final int LAST_OCTETS_COUNT_TO_REMOVE_AFTER_DEFLATION = 4;
}
