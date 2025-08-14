package v0;

import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class a extends g {

    /* renamed from: a  reason: collision with root package name */
    private final float f15688a;

    /* renamed from: b  reason: collision with root package name */
    private final float f15689b;

    /* renamed from: c  reason: collision with root package name */
    private final float f15690c;

    /* renamed from: d  reason: collision with root package name */
    private final float f15691d;

    a(float f10, float f11, float f12, float f13) {
        this.f15688a = f10;
        this.f15689b = f11;
        this.f15690c = f12;
        this.f15691d = f13;
    }

    public float a() {
        return this.f15689b;
    }

    public float b() {
        return this.f15691d;
    }

    public float c() {
        return this.f15690c;
    }

    public float d() {
        return this.f15688a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (Float.floatToIntBits(this.f15688a) == Float.floatToIntBits(gVar.d()) && Float.floatToIntBits(this.f15689b) == Float.floatToIntBits(gVar.a()) && Float.floatToIntBits(this.f15690c) == Float.floatToIntBits(gVar.c()) && Float.floatToIntBits(this.f15691d) == Float.floatToIntBits(gVar.b())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((((Float.floatToIntBits(this.f15688a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f15689b)) * 1000003) ^ Float.floatToIntBits(this.f15690c)) * 1000003) ^ Float.floatToIntBits(this.f15691d);
    }

    public String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.f15688a + ", maxZoomRatio=" + this.f15689b + ", minZoomRatio=" + this.f15690c + ", linearZoom=" + this.f15691d + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
