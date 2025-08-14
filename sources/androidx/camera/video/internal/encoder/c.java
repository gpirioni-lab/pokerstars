package androidx.camera.video.internal.encoder;

import androidx.annotation.NonNull;
import androidx.camera.core.impl.w2;
import androidx.camera.video.internal.encoder.a;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class c extends a {

    /* renamed from: b  reason: collision with root package name */
    private final String f2898b;

    /* renamed from: c  reason: collision with root package name */
    private final int f2899c;

    /* renamed from: d  reason: collision with root package name */
    private final w2 f2900d;

    /* renamed from: e  reason: collision with root package name */
    private final int f2901e;

    /* renamed from: f  reason: collision with root package name */
    private final int f2902f;

    /* renamed from: g  reason: collision with root package name */
    private final int f2903g;

    static final class b extends a.C0026a {

        /* renamed from: a  reason: collision with root package name */
        private String f2904a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f2905b;

        /* renamed from: c  reason: collision with root package name */
        private w2 f2906c;

        /* renamed from: d  reason: collision with root package name */
        private Integer f2907d;

        /* renamed from: e  reason: collision with root package name */
        private Integer f2908e;

        /* renamed from: f  reason: collision with root package name */
        private Integer f2909f;

        b() {
        }

        /* access modifiers changed from: package-private */
        public a a() {
            String str = "";
            if (this.f2904a == null) {
                str = str + " mimeType";
            }
            if (this.f2905b == null) {
                str = str + " profile";
            }
            if (this.f2906c == null) {
                str = str + " inputTimebase";
            }
            if (this.f2907d == null) {
                str = str + " bitrate";
            }
            if (this.f2908e == null) {
                str = str + " sampleRate";
            }
            if (this.f2909f == null) {
                str = str + " channelCount";
            }
            if (str.isEmpty()) {
                return new c(this.f2904a, this.f2905b.intValue(), this.f2906c, this.f2907d.intValue(), this.f2908e.intValue(), this.f2909f.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        public a.C0026a c(int i10) {
            this.f2907d = Integer.valueOf(i10);
            return this;
        }

        public a.C0026a d(int i10) {
            this.f2909f = Integer.valueOf(i10);
            return this;
        }

        public a.C0026a e(w2 w2Var) {
            if (w2Var != null) {
                this.f2906c = w2Var;
                return this;
            }
            throw new NullPointerException("Null inputTimebase");
        }

        public a.C0026a f(String str) {
            if (str != null) {
                this.f2904a = str;
                return this;
            }
            throw new NullPointerException("Null mimeType");
        }

        public a.C0026a g(int i10) {
            this.f2905b = Integer.valueOf(i10);
            return this;
        }

        public a.C0026a h(int i10) {
            this.f2908e = Integer.valueOf(i10);
            return this;
        }
    }

    @NonNull
    public w2 b() {
        return this.f2900d;
    }

    public int d() {
        return this.f2901e;
    }

    public int e() {
        return this.f2903g;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f2898b.equals(aVar.getMimeType()) && this.f2899c == aVar.f() && this.f2900d.equals(aVar.b()) && this.f2901e == aVar.d() && this.f2902f == aVar.g() && this.f2903g == aVar.e()) {
            return true;
        }
        return false;
    }

    public int f() {
        return this.f2899c;
    }

    public int g() {
        return this.f2902f;
    }

    @NonNull
    public String getMimeType() {
        return this.f2898b;
    }

    public int hashCode() {
        return ((((((((((this.f2898b.hashCode() ^ 1000003) * 1000003) ^ this.f2899c) * 1000003) ^ this.f2900d.hashCode()) * 1000003) ^ this.f2901e) * 1000003) ^ this.f2902f) * 1000003) ^ this.f2903g;
    }

    public String toString() {
        return "AudioEncoderConfig{mimeType=" + this.f2898b + ", profile=" + this.f2899c + ", inputTimebase=" + this.f2900d + ", bitrate=" + this.f2901e + ", sampleRate=" + this.f2902f + ", channelCount=" + this.f2903g + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    private c(String str, int i10, w2 w2Var, int i11, int i12, int i13) {
        this.f2898b = str;
        this.f2899c = i10;
        this.f2900d = w2Var;
        this.f2901e = i11;
        this.f2902f = i12;
        this.f2903g = i13;
    }
}
