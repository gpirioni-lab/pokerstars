package un;

import org.jetbrains.annotations.NotNull;
import qn.h0;

public final class c {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h0 f46655a = new h0("NO_OWNER");
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final h0 f46656b = new h0("ALREADY_LOCKED_BY_OWNER");

    @NotNull
    public static final a a(boolean z10) {
        return new b(z10);
    }

    public static /* synthetic */ a b(boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return a(z10);
    }
}
