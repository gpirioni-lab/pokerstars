package b1;

import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class d extends b {

    /* renamed from: b  reason: collision with root package name */
    private final int f7787b;

    /* renamed from: c  reason: collision with root package name */
    private final Throwable f7788c;

    d(int i10, @Nullable Throwable th2) {
        this.f7787b = i10;
        this.f7788c = th2;
    }

    public int a() {
        return this.f7787b;
    }

    @Nullable
    public Throwable b() {
        return this.f7788c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f7787b == bVar.a()) {
            Throwable th2 = this.f7788c;
            if (th2 == null) {
                if (bVar.b() == null) {
                    return true;
                }
            } else if (th2.equals(bVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int i11 = (this.f7787b ^ 1000003) * 1000003;
        Throwable th2 = this.f7788c;
        if (th2 == null) {
            i10 = 0;
        } else {
            i10 = th2.hashCode();
        }
        return i11 ^ i10;
    }

    public String toString() {
        return "AudioStats{audioState=" + this.f7787b + ", errorCause=" + this.f7788c + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
