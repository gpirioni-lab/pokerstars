package m3;

import android.os.Build;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public abstract class a implements p {

    /* renamed from: c  reason: collision with root package name */
    private static final Set<a> f12320c = new HashSet();

    /* renamed from: a  reason: collision with root package name */
    private final String f12321a;

    /* renamed from: b  reason: collision with root package name */
    private final String f12322b;

    /* renamed from: m3.a$a  reason: collision with other inner class name */
    private static class C0163a {

        /* renamed from: a  reason: collision with root package name */
        static final Set<String> f12323a = new HashSet(Arrays.asList(u.d().a()));
    }

    public static class b extends a {
        b(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }

        public final boolean b() {
            return Build.VERSION.SDK_INT >= 23;
        }
    }

    public static class c extends a {
        c(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }

        public final boolean b() {
            return Build.VERSION.SDK_INT >= 24;
        }
    }

    public static class d extends a {
        d(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }

        public final boolean b() {
            return false;
        }
    }

    public static class e extends a {
        e(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }

        public final boolean b() {
            return Build.VERSION.SDK_INT >= 26;
        }
    }

    public static class f extends a {
        f(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }

        public final boolean b() {
            return Build.VERSION.SDK_INT >= 27;
        }
    }

    public static class g extends a {
        g(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }

        public final boolean b() {
            return Build.VERSION.SDK_INT >= 28;
        }
    }

    public static class h extends a {
        h(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }

        public final boolean b() {
            return Build.VERSION.SDK_INT >= 29;
        }
    }

    public static class i extends a {
        i(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }

        public final boolean b() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    a(@NonNull String str, @NonNull String str2) {
        this.f12321a = str;
        this.f12322b = str2;
        f12320c.add(this);
    }

    @NonNull
    public static Set<a> d() {
        return Collections.unmodifiableSet(f12320c);
    }

    @NonNull
    public String a() {
        return this.f12321a;
    }

    public abstract boolean b();

    public boolean c() {
        return go.a.b(C0163a.f12323a, this.f12322b);
    }

    public boolean isSupported() {
        return b() || c();
    }
}
