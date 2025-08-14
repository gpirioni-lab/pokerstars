package b1;

import android.util.Range;
import androidx.annotation.NonNull;
import b1.a;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class c extends a {

    /* renamed from: d  reason: collision with root package name */
    private final Range<Integer> f7771d;

    /* renamed from: e  reason: collision with root package name */
    private final int f7772e;

    /* renamed from: f  reason: collision with root package name */
    private final int f7773f;

    /* renamed from: g  reason: collision with root package name */
    private final Range<Integer> f7774g;

    /* renamed from: h  reason: collision with root package name */
    private final int f7775h;

    static final class b extends a.C0119a {

        /* renamed from: a  reason: collision with root package name */
        private Range<Integer> f7776a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f7777b;

        /* renamed from: c  reason: collision with root package name */
        private Integer f7778c;

        /* renamed from: d  reason: collision with root package name */
        private Range<Integer> f7779d;

        /* renamed from: e  reason: collision with root package name */
        private Integer f7780e;

        b() {
        }

        public a a() {
            String str = "";
            if (this.f7776a == null) {
                str = str + " bitrate";
            }
            if (this.f7777b == null) {
                str = str + " sourceFormat";
            }
            if (this.f7778c == null) {
                str = str + " source";
            }
            if (this.f7779d == null) {
                str = str + " sampleRate";
            }
            if (this.f7780e == null) {
                str = str + " channelCount";
            }
            if (str.isEmpty()) {
                return new c(this.f7776a, this.f7777b.intValue(), this.f7778c.intValue(), this.f7779d, this.f7780e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        public a.C0119a b(Range<Integer> range) {
            if (range != null) {
                this.f7776a = range;
                return this;
            }
            throw new NullPointerException("Null bitrate");
        }

        public a.C0119a c(int i10) {
            this.f7780e = Integer.valueOf(i10);
            return this;
        }

        public a.C0119a d(Range<Integer> range) {
            if (range != null) {
                this.f7779d = range;
                return this;
            }
            throw new NullPointerException("Null sampleRate");
        }

        public a.C0119a e(int i10) {
            this.f7778c = Integer.valueOf(i10);
            return this;
        }

        public a.C0119a f(int i10) {
            this.f7777b = Integer.valueOf(i10);
            return this;
        }
    }

    @NonNull
    public Range<Integer> b() {
        return this.f7771d;
    }

    public int c() {
        return this.f7775h;
    }

    @NonNull
    public Range<Integer> d() {
        return this.f7774g;
    }

    public int e() {
        return this.f7773f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f7771d.equals(aVar.b()) && this.f7772e == aVar.f() && this.f7773f == aVar.e() && this.f7774g.equals(aVar.d()) && this.f7775h == aVar.c()) {
            return true;
        }
        return false;
    }

    public int f() {
        return this.f7772e;
    }

    public int hashCode() {
        return ((((((((this.f7771d.hashCode() ^ 1000003) * 1000003) ^ this.f7772e) * 1000003) ^ this.f7773f) * 1000003) ^ this.f7774g.hashCode()) * 1000003) ^ this.f7775h;
    }

    public String toString() {
        return "AudioSpec{bitrate=" + this.f7771d + ", sourceFormat=" + this.f7772e + ", source=" + this.f7773f + ", sampleRate=" + this.f7774g + ", channelCount=" + this.f7775h + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    private c(Range<Integer> range, int i10, int i11, Range<Integer> range2, int i12) {
        this.f7771d = range;
        this.f7772e = i10;
        this.f7773f = i11;
        this.f7774g = range2;
        this.f7775h = i12;
    }
}
