package m6;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import n6.j;
import r5.f;

public final class b implements f {

    /* renamed from: b  reason: collision with root package name */
    private final Object f12419b;

    public b(@NonNull Object obj) {
        this.f12419b = j.d(obj);
    }

    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.f12419b.toString().getBytes(f.f14270a));
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f12419b.equals(((b) obj).f12419b);
        }
        return false;
    }

    public int hashCode() {
        return this.f12419b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f12419b + '}';
    }
}
