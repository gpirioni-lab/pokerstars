package androidx.camera.video.internal.encoder;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.camera.core.impl.w2;
import androidx.camera.video.internal.encoder.n1;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class d extends n1 {

    /* renamed from: b  reason: collision with root package name */
    private final String f2913b;

    /* renamed from: c  reason: collision with root package name */
    private final int f2914c;

    /* renamed from: d  reason: collision with root package name */
    private final w2 f2915d;

    /* renamed from: e  reason: collision with root package name */
    private final Size f2916e;

    /* renamed from: f  reason: collision with root package name */
    private final int f2917f;

    /* renamed from: g  reason: collision with root package name */
    private final int f2918g;

    /* renamed from: h  reason: collision with root package name */
    private final int f2919h;

    /* renamed from: i  reason: collision with root package name */
    private final int f2920i;

    static final class b extends n1.a {

        /* renamed from: a  reason: collision with root package name */
        private String f2921a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f2922b;

        /* renamed from: c  reason: collision with root package name */
        private w2 f2923c;

        /* renamed from: d  reason: collision with root package name */
        private Size f2924d;

        /* renamed from: e  reason: collision with root package name */
        private Integer f2925e;

        /* renamed from: f  reason: collision with root package name */
        private Integer f2926f;

        /* renamed from: g  reason: collision with root package name */
        private Integer f2927g;

        /* renamed from: h  reason: collision with root package name */
        private Integer f2928h;

        b() {
        }

        public n1 a() {
            String str = "";
            if (this.f2921a == null) {
                str = str + " mimeType";
            }
            if (this.f2922b == null) {
                str = str + " profile";
            }
            if (this.f2923c == null) {
                str = str + " inputTimebase";
            }
            if (this.f2924d == null) {
                str = str + " resolution";
            }
            if (this.f2925e == null) {
                str = str + " colorFormat";
            }
            if (this.f2926f == null) {
                str = str + " frameRate";
            }
            if (this.f2927g == null) {
                str = str + " IFrameInterval";
            }
            if (this.f2928h == null) {
                str = str + " bitrate";
            }
            if (str.isEmpty()) {
                return new d(this.f2921a, this.f2922b.intValue(), this.f2923c, this.f2924d, this.f2925e.intValue(), this.f2926f.intValue(), this.f2927g.intValue(), this.f2928h.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        public n1.a b(int i10) {
            this.f2928h = Integer.valueOf(i10);
            return this;
        }

        public n1.a c(int i10) {
            this.f2925e = Integer.valueOf(i10);
            return this;
        }

        public n1.a d(int i10) {
            this.f2926f = Integer.valueOf(i10);
            return this;
        }

        public n1.a e(int i10) {
            this.f2927g = Integer.valueOf(i10);
            return this;
        }

        public n1.a f(w2 w2Var) {
            if (w2Var != null) {
                this.f2923c = w2Var;
                return this;
            }
            throw new NullPointerException("Null inputTimebase");
        }

        public n1.a g(String str) {
            if (str != null) {
                this.f2921a = str;
                return this;
            }
            throw new NullPointerException("Null mimeType");
        }

        public n1.a h(Size size) {
            if (size != null) {
                this.f2924d = size;
                return this;
            }
            throw new NullPointerException("Null resolution");
        }

        public n1.a i(int i10) {
            this.f2922b = Integer.valueOf(i10);
            return this;
        }
    }

    @NonNull
    public w2 b() {
        return this.f2915d;
    }

    public int d() {
        return this.f2920i;
    }

    public int e() {
        return this.f2917f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) obj;
        if (this.f2913b.equals(n1Var.getMimeType()) && this.f2914c == n1Var.h() && this.f2915d.equals(n1Var.b()) && this.f2916e.equals(n1Var.i()) && this.f2917f == n1Var.e() && this.f2918g == n1Var.f() && this.f2919h == n1Var.g() && this.f2920i == n1Var.d()) {
            return true;
        }
        return false;
    }

    public int f() {
        return this.f2918g;
    }

    public int g() {
        return this.f2919h;
    }

    @NonNull
    public String getMimeType() {
        return this.f2913b;
    }

    public int h() {
        return this.f2914c;
    }

    public int hashCode() {
        return ((((((((((((((this.f2913b.hashCode() ^ 1000003) * 1000003) ^ this.f2914c) * 1000003) ^ this.f2915d.hashCode()) * 1000003) ^ this.f2916e.hashCode()) * 1000003) ^ this.f2917f) * 1000003) ^ this.f2918g) * 1000003) ^ this.f2919h) * 1000003) ^ this.f2920i;
    }

    @NonNull
    public Size i() {
        return this.f2916e;
    }

    public String toString() {
        return "VideoEncoderConfig{mimeType=" + this.f2913b + ", profile=" + this.f2914c + ", inputTimebase=" + this.f2915d + ", resolution=" + this.f2916e + ", colorFormat=" + this.f2917f + ", frameRate=" + this.f2918g + ", IFrameInterval=" + this.f2919h + ", bitrate=" + this.f2920i + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    private d(String str, int i10, w2 w2Var, Size size, int i11, int i12, int i13, int i14) {
        this.f2913b = str;
        this.f2914c = i10;
        this.f2915d = w2Var;
        this.f2916e = size;
        this.f2917f = i11;
        this.f2918g = i12;
        this.f2919h = i13;
        this.f2920i = i14;
    }
}
