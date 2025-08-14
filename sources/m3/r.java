package m3;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Set;

public abstract class r {

    /* renamed from: c  reason: collision with root package name */
    private static final Set<r> f12325c = new HashSet();

    /* renamed from: a  reason: collision with root package name */
    private final String f12326a;

    /* renamed from: b  reason: collision with root package name */
    private final String f12327b;

    public static class a extends r {
        a(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }
    }

    public static class b extends r {
        b(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }
    }

    r(@NonNull String str, @NonNull String str2) {
        this.f12326a = str;
        this.f12327b = str2;
        f12325c.add(this);
    }
}
