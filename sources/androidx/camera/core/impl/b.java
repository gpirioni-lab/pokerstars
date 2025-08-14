package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class b extends a {

    /* renamed from: a  reason: collision with root package name */
    private final t2 f2246a;

    /* renamed from: b  reason: collision with root package name */
    private final int f2247b;

    /* renamed from: c  reason: collision with root package name */
    private final Size f2248c;

    /* renamed from: d  reason: collision with root package name */
    private final Range<Integer> f2249d;

    b(t2 t2Var, int i10, Size size, @Nullable Range<Integer> range) {
        if (t2Var != null) {
            this.f2246a = t2Var;
            this.f2247b = i10;
            if (size != null) {
                this.f2248c = size;
                this.f2249d = range;
                return;
            }
            throw new NullPointerException("Null size");
        }
        throw new NullPointerException("Null surfaceConfig");
    }

    public int b() {
        return this.f2247b;
    }

    @NonNull
    public Size c() {
        return this.f2248c;
    }

    @NonNull
    public t2 d() {
        return this.f2246a;
    }

    @Nullable
    public Range<Integer> e() {
        return this.f2249d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f2246a.equals(aVar.d()) && this.f2247b == aVar.b() && this.f2248c.equals(aVar.c())) {
            Range<Integer> range = this.f2249d;
            if (range == null) {
                if (aVar.e() == null) {
                    return true;
                }
            } else if (range.equals(aVar.e())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int hashCode = (((((this.f2246a.hashCode() ^ 1000003) * 1000003) ^ this.f2247b) * 1000003) ^ this.f2248c.hashCode()) * 1000003;
        Range<Integer> range = this.f2249d;
        if (range == null) {
            i10 = 0;
        } else {
            i10 = range.hashCode();
        }
        return hashCode ^ i10;
    }

    public String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.f2246a + ", imageFormat=" + this.f2247b + ", size=" + this.f2248c + ", targetFrameRate=" + this.f2249d + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
