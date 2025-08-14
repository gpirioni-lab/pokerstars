package okio;

import kotlin.text.b;
import org.jetbrains.annotations.NotNull;

public final class f0 {
    @NotNull
    public static final byte[] a(@NotNull String str) {
        return str.getBytes(b.f43366b);
    }

    @NotNull
    public static final String b(@NotNull byte[] bArr) {
        return new String(bArr, b.f43366b);
    }
}
