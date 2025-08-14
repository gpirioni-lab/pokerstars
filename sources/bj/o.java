package bj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class o<T> {

    /* renamed from: a  reason: collision with root package name */
    private final String f29307a;

    o(@NonNull String str) {
        this.f29307a = str;
    }

    @NonNull
    public static <T> o<T> b(@NonNull String str) {
        return new o<>(str);
    }

    @Nullable
    public T a(@NonNull q qVar) {
        return qVar.a(this);
    }

    @NonNull
    public T c(@NonNull q qVar) {
        T a10 = a(qVar);
        if (a10 != null) {
            return a10;
        }
        throw new NullPointerException(this.f29307a);
    }

    public void d(@NonNull q qVar, @Nullable T t10) {
        qVar.b(this, t10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f29307a.equals(((o) obj).f29307a);
    }

    public int hashCode() {
        return this.f29307a.hashCode();
    }

    public String toString() {
        return "Prop{name='" + this.f29307a + '\'' + '}';
    }
}
