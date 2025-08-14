package b1;

import androidx.annotation.NonNull;
import b1.n;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class e extends n.b {

    /* renamed from: b  reason: collision with root package name */
    private final v f7792b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7793c;

    e(v vVar, int i10) {
        if (vVar != null) {
            this.f7792b = vVar;
            this.f7793c = i10;
            return;
        }
        throw new NullPointerException("Null fallbackQuality");
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public v b() {
        return this.f7792b;
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return this.f7793c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n.b)) {
            return false;
        }
        n.b bVar = (n.b) obj;
        if (!this.f7792b.equals(bVar.b()) || this.f7793c != bVar.c()) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.f7792b.hashCode() ^ 1000003) * 1000003) ^ this.f7793c;
    }

    public String toString() {
        return "RuleStrategy{fallbackQuality=" + this.f7792b + ", fallbackRule=" + this.f7793c + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
