package androidx.camera.core;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.camera.core.o3;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class j extends o3.f {

    /* renamed from: a  reason: collision with root package name */
    private final int f2503a;

    /* renamed from: b  reason: collision with root package name */
    private final Surface f2504b;

    j(int i10, Surface surface) {
        this.f2503a = i10;
        if (surface != null) {
            this.f2504b = surface;
            return;
        }
        throw new NullPointerException("Null surface");
    }

    public int a() {
        return this.f2503a;
    }

    @NonNull
    public Surface b() {
        return this.f2504b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o3.f)) {
            return false;
        }
        o3.f fVar = (o3.f) obj;
        if (this.f2503a != fVar.a() || !this.f2504b.equals(fVar.b())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.f2503a ^ 1000003) * 1000003) ^ this.f2504b.hashCode();
    }

    public String toString() {
        return "Result{resultCode=" + this.f2503a + ", surface=" + this.f2504b + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
