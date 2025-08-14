package androidx.camera.core.impl;

import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class c extends m {

    /* renamed from: b  reason: collision with root package name */
    private final int f2255b;

    /* renamed from: c  reason: collision with root package name */
    private final int f2256c;

    /* renamed from: d  reason: collision with root package name */
    private final int f2257d;

    /* renamed from: e  reason: collision with root package name */
    private final int f2258e;

    /* renamed from: f  reason: collision with root package name */
    private final int f2259f;

    /* renamed from: g  reason: collision with root package name */
    private final int f2260g;

    /* renamed from: h  reason: collision with root package name */
    private final int f2261h;

    /* renamed from: i  reason: collision with root package name */
    private final int f2262i;

    /* renamed from: j  reason: collision with root package name */
    private final int f2263j;

    /* renamed from: k  reason: collision with root package name */
    private final int f2264k;

    /* renamed from: l  reason: collision with root package name */
    private final int f2265l;

    /* renamed from: m  reason: collision with root package name */
    private final int f2266m;

    c(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21) {
        this.f2255b = i10;
        this.f2256c = i11;
        this.f2257d = i12;
        this.f2258e = i13;
        this.f2259f = i14;
        this.f2260g = i15;
        this.f2261h = i16;
        this.f2262i = i17;
        this.f2263j = i18;
        this.f2264k = i19;
        this.f2265l = i20;
        this.f2266m = i21;
    }

    public int b() {
        return this.f2264k;
    }

    public int c() {
        return this.f2266m;
    }

    public int d() {
        return this.f2263j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f2255b == mVar.g() && this.f2256c == mVar.i() && this.f2257d == mVar.h() && this.f2258e == mVar.l() && this.f2259f == mVar.k() && this.f2260g == mVar.o() && this.f2261h == mVar.p() && this.f2262i == mVar.n() && this.f2263j == mVar.d() && this.f2264k == mVar.b() && this.f2265l == mVar.f() && this.f2266m == mVar.c()) {
            return true;
        }
        return false;
    }

    public int f() {
        return this.f2265l;
    }

    public int g() {
        return this.f2255b;
    }

    public int h() {
        return this.f2257d;
    }

    public int hashCode() {
        return ((((((((((((((((((((((this.f2255b ^ 1000003) * 1000003) ^ this.f2256c) * 1000003) ^ this.f2257d) * 1000003) ^ this.f2258e) * 1000003) ^ this.f2259f) * 1000003) ^ this.f2260g) * 1000003) ^ this.f2261h) * 1000003) ^ this.f2262i) * 1000003) ^ this.f2263j) * 1000003) ^ this.f2264k) * 1000003) ^ this.f2265l) * 1000003) ^ this.f2266m;
    }

    public int i() {
        return this.f2256c;
    }

    public int k() {
        return this.f2259f;
    }

    public int l() {
        return this.f2258e;
    }

    public int n() {
        return this.f2262i;
    }

    public int o() {
        return this.f2260g;
    }

    public int p() {
        return this.f2261h;
    }

    public String toString() {
        return "CamcorderProfileProxy{duration=" + this.f2255b + ", quality=" + this.f2256c + ", fileFormat=" + this.f2257d + ", videoCodec=" + this.f2258e + ", videoBitRate=" + this.f2259f + ", videoFrameRate=" + this.f2260g + ", videoFrameWidth=" + this.f2261h + ", videoFrameHeight=" + this.f2262i + ", audioCodec=" + this.f2263j + ", audioBitRate=" + this.f2264k + ", audioSampleRate=" + this.f2265l + ", audioChannels=" + this.f2266m + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
