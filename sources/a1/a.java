package a1;

import a1.m;
import android.opengl.EGLSurface;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class a extends m.a {

    /* renamed from: a  reason: collision with root package name */
    private final EGLSurface f7a;

    /* renamed from: b  reason: collision with root package name */
    private final int f8b;

    /* renamed from: c  reason: collision with root package name */
    private final int f9c;

    a(EGLSurface eGLSurface, int i10, int i11) {
        if (eGLSurface != null) {
            this.f7a = eGLSurface;
            this.f8b = i10;
            this.f9c = i11;
            return;
        }
        throw new NullPointerException("Null eglSurface");
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public EGLSurface a() {
        return this.f7a;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f9c;
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return this.f8b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m.a)) {
            return false;
        }
        m.a aVar = (m.a) obj;
        if (this.f7a.equals(aVar.a()) && this.f8b == aVar.c() && this.f9c == aVar.b()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f7a.hashCode() ^ 1000003) * 1000003) ^ this.f8b) * 1000003) ^ this.f9c;
    }

    public String toString() {
        return "OutputSurface{eglSurface=" + this.f7a + ", width=" + this.f8b + ", height=" + this.f9c + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
