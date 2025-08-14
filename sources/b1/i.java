package b1;

import androidx.annotation.NonNull;
import b1.v;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class i extends v.b {

    /* renamed from: j  reason: collision with root package name */
    private final int f7842j;

    /* renamed from: k  reason: collision with root package name */
    private final String f7843k;

    i(int i10, String str) {
        this.f7842j = i10;
        if (str != null) {
            this.f7843k = str;
            return;
        }
        throw new NullPointerException("Null name");
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public String c() {
        return this.f7843k;
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return this.f7842j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.b)) {
            return false;
        }
        v.b bVar = (v.b) obj;
        if (this.f7842j != bVar.d() || !this.f7843k.equals(bVar.c())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.f7842j ^ 1000003) * 1000003) ^ this.f7843k.hashCode();
    }

    public String toString() {
        return "ConstantQuality{value=" + this.f7842j + ", name=" + this.f7843k + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
