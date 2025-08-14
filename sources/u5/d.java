package u5;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import r5.f;

final class d implements f {

    /* renamed from: b  reason: collision with root package name */
    private final f f15416b;

    /* renamed from: c  reason: collision with root package name */
    private final f f15417c;

    d(f fVar, f fVar2) {
        this.f15416b = fVar;
        this.f15417c = fVar2;
    }

    public void b(@NonNull MessageDigest messageDigest) {
        this.f15416b.b(messageDigest);
        this.f15417c.b(messageDigest);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!this.f15416b.equals(dVar.f15416b) || !this.f15417c.equals(dVar.f15417c)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.f15416b.hashCode() * 31) + this.f15417c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f15416b + ", signature=" + this.f15417c + '}';
    }
}
