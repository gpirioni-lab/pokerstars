package androidx.camera.camera2.internal;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.camera2.internal.g0;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.n2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class b extends g0.h {

    /* renamed from: a  reason: collision with root package name */
    private final String f1663a;

    /* renamed from: b  reason: collision with root package name */
    private final Class<?> f1664b;

    /* renamed from: c  reason: collision with root package name */
    private final n2 f1665c;

    /* renamed from: d  reason: collision with root package name */
    private final c3<?> f1666d;

    /* renamed from: e  reason: collision with root package name */
    private final Size f1667e;

    b(String str, Class<?> cls, n2 n2Var, c3<?> c3Var, @Nullable Size size) {
        if (str != null) {
            this.f1663a = str;
            if (cls != null) {
                this.f1664b = cls;
                if (n2Var != null) {
                    this.f1665c = n2Var;
                    if (c3Var != null) {
                        this.f1666d = c3Var;
                        this.f1667e = size;
                        return;
                    }
                    throw new NullPointerException("Null useCaseConfig");
                }
                throw new NullPointerException("Null sessionConfig");
            }
            throw new NullPointerException("Null useCaseType");
        }
        throw new NullPointerException("Null useCaseId");
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public n2 c() {
        return this.f1665c;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Size d() {
        return this.f1667e;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public c3<?> e() {
        return this.f1666d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.h)) {
            return false;
        }
        g0.h hVar = (g0.h) obj;
        if (this.f1663a.equals(hVar.f()) && this.f1664b.equals(hVar.g()) && this.f1665c.equals(hVar.c()) && this.f1666d.equals(hVar.e())) {
            Size size = this.f1667e;
            if (size == null) {
                if (hVar.d() == null) {
                    return true;
                }
            } else if (size.equals(hVar.d())) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public String f() {
        return this.f1663a;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Class<?> g() {
        return this.f1664b;
    }

    public int hashCode() {
        int i10;
        int hashCode = (((((((this.f1663a.hashCode() ^ 1000003) * 1000003) ^ this.f1664b.hashCode()) * 1000003) ^ this.f1665c.hashCode()) * 1000003) ^ this.f1666d.hashCode()) * 1000003;
        Size size = this.f1667e;
        if (size == null) {
            i10 = 0;
        } else {
            i10 = size.hashCode();
        }
        return hashCode ^ i10;
    }

    public String toString() {
        return "UseCaseInfo{useCaseId=" + this.f1663a + ", useCaseType=" + this.f1664b + ", sessionConfig=" + this.f1665c + ", useCaseConfig=" + this.f1666d + ", surfaceResolution=" + this.f1667e + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
