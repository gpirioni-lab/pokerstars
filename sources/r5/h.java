package r5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.a;
import java.security.MessageDigest;
import n6.b;

public final class h implements f {

    /* renamed from: b  reason: collision with root package name */
    private final a<g<?>, Object> f14276b = new b();

    private static <T> void f(@NonNull g<T> gVar, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        gVar.g(obj, messageDigest);
    }

    public void b(@NonNull MessageDigest messageDigest) {
        for (int i10 = 0; i10 < this.f14276b.size(); i10++) {
            f(this.f14276b.i(i10), this.f14276b.m(i10), messageDigest);
        }
    }

    @Nullable
    public <T> T c(@NonNull g<T> gVar) {
        return this.f14276b.containsKey(gVar) ? this.f14276b.get(gVar) : gVar.c();
    }

    public void d(@NonNull h hVar) {
        this.f14276b.j(hVar.f14276b);
    }

    @NonNull
    public <T> h e(@NonNull g<T> gVar, @NonNull T t10) {
        this.f14276b.put(gVar, t10);
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f14276b.equals(((h) obj).f14276b);
        }
        return false;
    }

    public int hashCode() {
        return this.f14276b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f14276b + '}';
    }
}
