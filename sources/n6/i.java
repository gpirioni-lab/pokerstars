package n6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class i {

    /* renamed from: a  reason: collision with root package name */
    private Class<?> f12949a;

    /* renamed from: b  reason: collision with root package name */
    private Class<?> f12950b;

    /* renamed from: c  reason: collision with root package name */
    private Class<?> f12951c;

    public i() {
    }

    public void a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        this.f12949a = cls;
        this.f12950b = cls2;
        this.f12951c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f12949a.equals(iVar.f12949a) && this.f12950b.equals(iVar.f12950b) && k.c(this.f12951c, iVar.f12951c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int hashCode = ((this.f12949a.hashCode() * 31) + this.f12950b.hashCode()) * 31;
        Class<?> cls = this.f12951c;
        if (cls != null) {
            i10 = cls.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f12949a + ", second=" + this.f12950b + '}';
    }

    public i(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        a(cls, cls2, cls3);
    }
}
