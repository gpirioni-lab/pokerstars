package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.u0;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class e<T> extends u0.a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final String f2285a;

    /* renamed from: b  reason: collision with root package name */
    private final Class<T> f2286b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f2287c;

    e(String str, Class<T> cls, @Nullable Object obj) {
        if (str != null) {
            this.f2285a = str;
            if (cls != null) {
                this.f2286b = cls;
                this.f2287c = obj;
                return;
            }
            throw new NullPointerException("Null valueClass");
        }
        throw new NullPointerException("Null id");
    }

    @NonNull
    public String c() {
        return this.f2285a;
    }

    @Nullable
    public Object d() {
        return this.f2287c;
    }

    @NonNull
    public Class<T> e() {
        return this.f2286b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u0.a)) {
            return false;
        }
        u0.a aVar = (u0.a) obj;
        if (this.f2285a.equals(aVar.c()) && this.f2286b.equals(aVar.e())) {
            Object obj2 = this.f2287c;
            if (obj2 == null) {
                if (aVar.d() == null) {
                    return true;
                }
            } else if (obj2.equals(aVar.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int hashCode = (((this.f2285a.hashCode() ^ 1000003) * 1000003) ^ this.f2286b.hashCode()) * 1000003;
        Object obj = this.f2287c;
        if (obj == null) {
            i10 = 0;
        } else {
            i10 = obj.hashCode();
        }
        return hashCode ^ i10;
    }

    public String toString() {
        return "Option{id=" + this.f2285a + ", valueClass=" + this.f2286b + ", token=" + this.f2287c + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
