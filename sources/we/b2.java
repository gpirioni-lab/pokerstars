package we;

import java.util.Locale;
import java.util.UUID;
import kotlin.text.b;
import org.jetbrains.annotations.NotNull;

public final class b2 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b2 f28627a = new b2();

    private b2() {
    }

    @NotNull
    public static final String a() {
        String str;
        UUID randomUUID = UUID.randomUUID();
        if (j.e(randomUUID)) {
            str = randomUUID.toString();
        } else {
            str = String.valueOf(Math.random());
        }
        return str.toUpperCase(Locale.ROOT);
    }

    @NotNull
    public static final UUID b(@NotNull String str) {
        return UUID.nameUUIDFromBytes(("com.mobilefoundation-ng.pokerstars:" + str).getBytes(b.f43366b));
    }
}
