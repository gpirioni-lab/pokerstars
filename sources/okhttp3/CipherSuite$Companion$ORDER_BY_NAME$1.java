package okhttp3;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class CipherSuite$Companion$ORDER_BY_NAME$1 implements Comparator<String> {
    CipherSuite$Companion$ORDER_BY_NAME$1() {
    }

    public int compare(@NotNull String str, @NotNull String str2) {
        int min = Math.min(str.length(), str2.length());
        int i10 = 4;
        while (i10 < min) {
            char charAt = str.charAt(i10);
            char charAt2 = str2.charAt(i10);
            if (charAt == charAt2) {
                i10++;
            } else if (Intrinsics.b(charAt, charAt2) < 0) {
                return -1;
            } else {
                return 1;
            }
        }
        int length = str.length();
        int length2 = str2.length();
        if (length == length2) {
            return 0;
        }
        if (length < length2) {
            return -1;
        }
        return 1;
    }
}
