package s0;

import a1.o;
import android.graphics.Bitmap;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import s0.i;

final class a extends i.a {

    /* renamed from: a  reason: collision with root package name */
    private final o<Bitmap> f14586a;

    /* renamed from: b  reason: collision with root package name */
    private final int f14587b;

    a(o<Bitmap> oVar, int i10) {
        if (oVar != null) {
            this.f14586a = oVar;
            this.f14587b = i10;
            return;
        }
        throw new NullPointerException("Null packet");
    }

    /* access modifiers changed from: package-private */
    public int a() {
        return this.f14587b;
    }

    /* access modifiers changed from: package-private */
    public o<Bitmap> b() {
        return this.f14586a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i.a)) {
            return false;
        }
        i.a aVar = (i.a) obj;
        if (!this.f14586a.equals(aVar.b()) || this.f14587b != aVar.a()) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.f14586a.hashCode() ^ 1000003) * 1000003) ^ this.f14587b;
    }

    public String toString() {
        return "In{packet=" + this.f14586a + ", jpegQuality=" + this.f14587b + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
