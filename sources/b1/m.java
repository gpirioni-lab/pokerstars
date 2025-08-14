package b1;

import android.util.Range;
import androidx.annotation.NonNull;
import b1.n1;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class m extends n1 {

    /* renamed from: d  reason: collision with root package name */
    private final w f7861d;

    /* renamed from: e  reason: collision with root package name */
    private final Range<Integer> f7862e;

    /* renamed from: f  reason: collision with root package name */
    private final Range<Integer> f7863f;

    /* renamed from: g  reason: collision with root package name */
    private final int f7864g;

    static final class b extends n1.a {

        /* renamed from: a  reason: collision with root package name */
        private w f7865a;

        /* renamed from: b  reason: collision with root package name */
        private Range<Integer> f7866b;

        /* renamed from: c  reason: collision with root package name */
        private Range<Integer> f7867c;

        /* renamed from: d  reason: collision with root package name */
        private Integer f7868d;

        public n1 a() {
            String str = "";
            if (this.f7865a == null) {
                str = str + " qualitySelector";
            }
            if (this.f7866b == null) {
                str = str + " frameRate";
            }
            if (this.f7867c == null) {
                str = str + " bitrate";
            }
            if (this.f7868d == null) {
                str = str + " aspectRatio";
            }
            if (str.isEmpty()) {
                return new m(this.f7865a, this.f7866b, this.f7867c, this.f7868d.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        /* access modifiers changed from: package-private */
        public n1.a b(int i10) {
            this.f7868d = Integer.valueOf(i10);
            return this;
        }

        public n1.a c(Range<Integer> range) {
            if (range != null) {
                this.f7867c = range;
                return this;
            }
            throw new NullPointerException("Null bitrate");
        }

        public n1.a d(Range<Integer> range) {
            if (range != null) {
                this.f7866b = range;
                return this;
            }
            throw new NullPointerException("Null frameRate");
        }

        public n1.a e(w wVar) {
            if (wVar != null) {
                this.f7865a = wVar;
                return this;
            }
            throw new NullPointerException("Null qualitySelector");
        }

        b() {
        }

        private b(n1 n1Var) {
            this.f7865a = n1Var.e();
            this.f7866b = n1Var.d();
            this.f7867c = n1Var.c();
            this.f7868d = Integer.valueOf(n1Var.b());
        }
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f7864g;
    }

    @NonNull
    public Range<Integer> c() {
        return this.f7863f;
    }

    @NonNull
    public Range<Integer> d() {
        return this.f7862e;
    }

    @NonNull
    public w e() {
        return this.f7861d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) obj;
        if (!this.f7861d.equals(n1Var.e()) || !this.f7862e.equals(n1Var.d()) || !this.f7863f.equals(n1Var.c()) || this.f7864g != n1Var.b()) {
            return false;
        }
        return true;
    }

    public n1.a f() {
        return new b(this);
    }

    public int hashCode() {
        return ((((((this.f7861d.hashCode() ^ 1000003) * 1000003) ^ this.f7862e.hashCode()) * 1000003) ^ this.f7863f.hashCode()) * 1000003) ^ this.f7864g;
    }

    public String toString() {
        return "VideoSpec{qualitySelector=" + this.f7861d + ", frameRate=" + this.f7862e + ", bitrate=" + this.f7863f + ", aspectRatio=" + this.f7864g + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    private m(w wVar, Range<Integer> range, Range<Integer> range2, int i10) {
        this.f7861d = wVar;
        this.f7862e = range;
        this.f7863f = range2;
        this.f7864g = i10;
    }
}
