package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.w;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class f extends w {

    /* renamed from: a  reason: collision with root package name */
    private final w.b f2189a;

    /* renamed from: b  reason: collision with root package name */
    private final w.a f2190b;

    f(w.b bVar, @Nullable w.a aVar) {
        if (bVar != null) {
            this.f2189a = bVar;
            this.f2190b = aVar;
            return;
        }
        throw new NullPointerException("Null type");
    }

    @Nullable
    public w.a c() {
        return this.f2190b;
    }

    @NonNull
    public w.b d() {
        return this.f2189a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        if (this.f2189a.equals(wVar.d())) {
            w.a aVar = this.f2190b;
            if (aVar == null) {
                if (wVar.c() == null) {
                    return true;
                }
            } else if (aVar.equals(wVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int hashCode = (this.f2189a.hashCode() ^ 1000003) * 1000003;
        w.a aVar = this.f2190b;
        if (aVar == null) {
            i10 = 0;
        } else {
            i10 = aVar.hashCode();
        }
        return hashCode ^ i10;
    }

    public String toString() {
        return "CameraState{type=" + this.f2189a + ", error=" + this.f2190b + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
