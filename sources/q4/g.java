package q4;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.collection.e;
import l4.k;

public class g {

    /* renamed from: b  reason: collision with root package name */
    private static final g f13912b = new g();

    /* renamed from: a  reason: collision with root package name */
    private final e<String, k> f13913a = new e<>(20);

    @VisibleForTesting
    g() {
    }

    public static g b() {
        return f13912b;
    }

    @Nullable
    public k a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return this.f13913a.get(str);
    }

    public void c(@Nullable String str, k kVar) {
        if (str != null) {
            this.f13913a.put(str, kVar);
        }
    }
}
