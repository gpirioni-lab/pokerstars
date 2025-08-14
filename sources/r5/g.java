package r5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.security.MessageDigest;
import n6.j;

public final class g<T> {

    /* renamed from: e  reason: collision with root package name */
    private static final b<Object> f14271e = new a();

    /* renamed from: a  reason: collision with root package name */
    private final T f14272a;

    /* renamed from: b  reason: collision with root package name */
    private final b<T> f14273b;

    /* renamed from: c  reason: collision with root package name */
    private final String f14274c;

    /* renamed from: d  reason: collision with root package name */
    private volatile byte[] f14275d;

    class a implements b<Object> {
        a() {
        }

        public void a(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        }
    }

    public interface b<T> {
        void a(@NonNull byte[] bArr, @NonNull T t10, @NonNull MessageDigest messageDigest);
    }

    private g(@NonNull String str, @Nullable T t10, @NonNull b<T> bVar) {
        this.f14274c = j.b(str);
        this.f14272a = t10;
        this.f14273b = (b) j.d(bVar);
    }

    @NonNull
    public static <T> g<T> a(@NonNull String str, @Nullable T t10, @NonNull b<T> bVar) {
        return new g<>(str, t10, bVar);
    }

    @NonNull
    private static <T> b<T> b() {
        return f14271e;
    }

    @NonNull
    private byte[] d() {
        if (this.f14275d == null) {
            this.f14275d = this.f14274c.getBytes(f.f14270a);
        }
        return this.f14275d;
    }

    @NonNull
    public static <T> g<T> e(@NonNull String str) {
        return new g<>(str, (Object) null, b());
    }

    @NonNull
    public static <T> g<T> f(@NonNull String str, @NonNull T t10) {
        return new g<>(str, t10, b());
    }

    @Nullable
    public T c() {
        return this.f14272a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f14274c.equals(((g) obj).f14274c);
        }
        return false;
    }

    public void g(@NonNull T t10, @NonNull MessageDigest messageDigest) {
        this.f14273b.a(d(), t10, messageDigest);
    }

    public int hashCode() {
        return this.f14274c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f14274c + '\'' + '}';
    }
}
