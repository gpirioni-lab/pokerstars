package l4;

import androidx.annotation.Nullable;
import java.util.Arrays;

public final class p0<V> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final V f12056a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Throwable f12057b;

    public p0(V v10) {
        this.f12056a = v10;
        this.f12057b = null;
    }

    @Nullable
    public Throwable a() {
        return this.f12057b;
    }

    @Nullable
    public V b() {
        return this.f12056a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        if (b() != null && b().equals(p0Var.b())) {
            return true;
        }
        if (a() == null || p0Var.a() == null) {
            return false;
        }
        return a().toString().equals(a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{b(), a()});
    }

    public p0(Throwable th2) {
        this.f12057b = th2;
        this.f12056a = null;
    }
}
