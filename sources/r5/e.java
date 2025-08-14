package r5;

import androidx.annotation.Nullable;
import java.io.IOException;

public final class e extends IOException {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    private final int f14269a;

    public e(int i10) {
        this("Http request failed with status code: " + i10, i10);
    }

    public e(String str) {
        this(str, -1);
    }

    public e(String str, int i10) {
        this(str, i10, (Throwable) null);
    }

    public e(String str, int i10, @Nullable Throwable th2) {
        super(str, th2);
        this.f14269a = i10;
    }
}
