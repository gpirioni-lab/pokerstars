package okhttp3.logging;

import java.io.EOFException;
import okio.e;
import org.jetbrains.annotations.NotNull;

public final class Utf8Kt {
    public static final boolean isProbablyUtf8(@NotNull e eVar) {
        try {
            e eVar2 = new e();
            eVar.u(eVar2, 0, m.h(eVar.size(), 64));
            for (int i10 = 0; i10 < 16; i10++) {
                if (eVar2.u0()) {
                    return true;
                }
                int z02 = eVar2.z0();
                if (Character.isISOControl(z02) && !Character.isWhitespace(z02)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
