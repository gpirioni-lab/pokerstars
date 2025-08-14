package d1;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import d1.h;

final class k extends h.g {

    /* renamed from: a  reason: collision with root package name */
    private final int f10832a;

    /* renamed from: b  reason: collision with root package name */
    private final int f10833b;

    /* renamed from: c  reason: collision with root package name */
    private final int f10834c;

    /* renamed from: d  reason: collision with root package name */
    private final int f10835d;

    static final class b extends h.g.a {

        /* renamed from: a  reason: collision with root package name */
        private Integer f10836a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f10837b;

        /* renamed from: c  reason: collision with root package name */
        private Integer f10838c;

        /* renamed from: d  reason: collision with root package name */
        private Integer f10839d;

        b() {
        }

        /* access modifiers changed from: package-private */
        public h.g a() {
            String str = "";
            if (this.f10836a == null) {
                str = str + " audioSource";
            }
            if (this.f10837b == null) {
                str = str + " sampleRate";
            }
            if (this.f10838c == null) {
                str = str + " channelCount";
            }
            if (this.f10839d == null) {
                str = str + " audioFormat";
            }
            if (str.isEmpty()) {
                return new k(this.f10836a.intValue(), this.f10837b.intValue(), this.f10838c.intValue(), this.f10839d.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        public h.g.a c(int i10) {
            this.f10839d = Integer.valueOf(i10);
            return this;
        }

        public h.g.a d(int i10) {
            this.f10836a = Integer.valueOf(i10);
            return this;
        }

        public h.g.a e(int i10) {
            this.f10838c = Integer.valueOf(i10);
            return this;
        }

        public h.g.a f(int i10) {
            this.f10837b = Integer.valueOf(i10);
            return this;
        }
    }

    public int b() {
        return this.f10835d;
    }

    public int c() {
        return this.f10832a;
    }

    public int d() {
        return this.f10834c;
    }

    public int e() {
        return this.f10833b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h.g)) {
            return false;
        }
        h.g gVar = (h.g) obj;
        if (this.f10832a == gVar.c() && this.f10833b == gVar.e() && this.f10834c == gVar.d() && this.f10835d == gVar.b()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f10832a ^ 1000003) * 1000003) ^ this.f10833b) * 1000003) ^ this.f10834c) * 1000003) ^ this.f10835d;
    }

    public String toString() {
        return "Settings{audioSource=" + this.f10832a + ", sampleRate=" + this.f10833b + ", channelCount=" + this.f10834c + ", audioFormat=" + this.f10835d + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    private k(int i10, int i11, int i12, int i13) {
        this.f10832a = i10;
        this.f10833b = i11;
        this.f10834c = i12;
        this.f10835d = i13;
    }
}
