package b1;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class h extends t {

    /* renamed from: a  reason: collision with root package name */
    private final Uri f7839a;

    h(Uri uri) {
        if (uri != null) {
            this.f7839a = uri;
            return;
        }
        throw new NullPointerException("Null outputUri");
    }

    @NonNull
    public Uri a() {
        return this.f7839a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            return this.f7839a.equals(((t) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f7839a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "OutputResults{outputUri=" + this.f7839a + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
