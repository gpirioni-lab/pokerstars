package androidx.core.graphics;

import android.graphics.Insets;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

public final class e {
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public static final e f4499e = new e(0, 0, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f4500a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4501b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4502c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4503d;

    @RequiresApi
    static class a {
        static Insets a(int i10, int i11, int i12, int i13) {
            return Insets.of(i10, i11, i12, i13);
        }
    }

    private e(int i10, int i11, int i12, int i13) {
        this.f4500a = i10;
        this.f4501b = i11;
        this.f4502c = i12;
        this.f4503d = i13;
    }

    @NonNull
    public static e a(@NonNull e eVar, @NonNull e eVar2) {
        return b(Math.max(eVar.f4500a, eVar2.f4500a), Math.max(eVar.f4501b, eVar2.f4501b), Math.max(eVar.f4502c, eVar2.f4502c), Math.max(eVar.f4503d, eVar2.f4503d));
    }

    @NonNull
    public static e b(int i10, int i11, int i12, int i13) {
        if (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            return f4499e;
        }
        return new e(i10, i11, i12, i13);
    }

    @NonNull
    public static e c(@NonNull Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    @RequiresApi
    @NonNull
    public static e d(@NonNull Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    @RequiresApi
    @NonNull
    public Insets e() {
        return a.a(this.f4500a, this.f4501b, this.f4502c, this.f4503d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f4503d == eVar.f4503d && this.f4500a == eVar.f4500a && this.f4502c == eVar.f4502c && this.f4501b == eVar.f4501b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((((this.f4500a * 31) + this.f4501b) * 31) + this.f4502c) * 31) + this.f4503d;
    }

    @NonNull
    public String toString() {
        return "Insets{left=" + this.f4500a + ", top=" + this.f4501b + ", right=" + this.f4502c + ", bottom=" + this.f4503d + '}';
    }
}
