package e3;

import androidx.annotation.NonNull;

public final class c extends RuntimeException {
    public c(@NonNull String str) {
        super(str);
    }

    public c(@NonNull Throwable th2) {
        super(th2);
    }
}
