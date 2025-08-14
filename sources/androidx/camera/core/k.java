package androidx.camera.core;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.camera.core.o3;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class k extends o3.g {

    /* renamed from: a  reason: collision with root package name */
    private final Rect f2524a;

    /* renamed from: b  reason: collision with root package name */
    private final int f2525b;

    /* renamed from: c  reason: collision with root package name */
    private final int f2526c;

    k(Rect rect, int i10, int i11) {
        if (rect != null) {
            this.f2524a = rect;
            this.f2525b = i10;
            this.f2526c = i11;
            return;
        }
        throw new NullPointerException("Null cropRect");
    }

    @NonNull
    public Rect a() {
        return this.f2524a;
    }

    public int b() {
        return this.f2525b;
    }

    public int c() {
        return this.f2526c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o3.g)) {
            return false;
        }
        o3.g gVar = (o3.g) obj;
        if (this.f2524a.equals(gVar.a()) && this.f2525b == gVar.b() && this.f2526c == gVar.c()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f2524a.hashCode() ^ 1000003) * 1000003) ^ this.f2525b) * 1000003) ^ this.f2526c;
    }

    public String toString() {
        return "TransformationInfo{cropRect=" + this.f2524a + ", rotationDegrees=" + this.f2525b + ", targetRotation=" + this.f2526c + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
