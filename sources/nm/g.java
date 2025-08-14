package nm;

import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final g f44061a = new g();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Regex f44062b = new Regex("[^\\p{L}\\p{Digit}]");

    private g() {
    }

    @NotNull
    public static final f a(int i10) {
        return f.m("_context_receiver_" + i10);
    }

    @NotNull
    public static final String b(@NotNull String str) {
        return f44062b.replace(str, "_");
    }
}
