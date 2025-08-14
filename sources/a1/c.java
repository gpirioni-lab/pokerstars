package a1;

import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.List;

final class c extends x {

    /* renamed from: a  reason: collision with root package name */
    private final List<u> f36a;

    c(List<u> list) {
        if (list != null) {
            this.f36a = list;
            return;
        }
        throw new NullPointerException("Null surfaces");
    }

    @NonNull
    public List<u> b() {
        return this.f36a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x) {
            return this.f36a.equals(((x) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f36a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "SurfaceEdge{surfaces=" + this.f36a + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
