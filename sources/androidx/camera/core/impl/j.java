package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.camera.core.impl.t2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class j extends t2 {

    /* renamed from: a  reason: collision with root package name */
    private final t2.b f2308a;

    /* renamed from: b  reason: collision with root package name */
    private final t2.a f2309b;

    j(t2.b bVar, t2.a aVar) {
        if (bVar != null) {
            this.f2308a = bVar;
            if (aVar != null) {
                this.f2309b = aVar;
                return;
            }
            throw new NullPointerException("Null configSize");
        }
        throw new NullPointerException("Null configType");
    }

    @NonNull
    public t2.a b() {
        return this.f2309b;
    }

    @NonNull
    public t2.b c() {
        return this.f2308a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t2)) {
            return false;
        }
        t2 t2Var = (t2) obj;
        if (!this.f2308a.equals(t2Var.c()) || !this.f2309b.equals(t2Var.b())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.f2308a.hashCode() ^ 1000003) * 1000003) ^ this.f2309b.hashCode();
    }

    public String toString() {
        return "SurfaceConfig{configType=" + this.f2308a + ", configSize=" + this.f2309b + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
