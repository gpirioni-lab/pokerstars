package com.google.android.material.color.utilities;

public final class ViewingConditions {
    public static final ViewingConditions DEFAULT = defaultWithBackgroundLstar(50.0d);
    private final double aw;

    /* renamed from: c  reason: collision with root package name */
    private final double f17444c;

    /* renamed from: fl  reason: collision with root package name */
    private final double f17445fl;
    private final double flRoot;

    /* renamed from: n  reason: collision with root package name */
    private final double f17446n;
    private final double nbb;

    /* renamed from: nc  reason: collision with root package name */
    private final double f17447nc;
    private final double ncb;
    private final double[] rgbD;

    /* renamed from: z  reason: collision with root package name */
    private final double f17448z;

    private ViewingConditions(double d10, double d11, double d12, double d13, double d14, double d15, double[] dArr, double d16, double d17, double d18) {
        this.f17446n = d10;
        this.aw = d11;
        this.nbb = d12;
        this.ncb = d13;
        this.f17444c = d14;
        this.f17447nc = d15;
        this.rgbD = dArr;
        this.f17445fl = d16;
        this.flRoot = d17;
        this.f17448z = d18;
    }

    public static ViewingConditions defaultWithBackgroundLstar(double d10) {
        return make(ColorUtils.whitePointD65(), (ColorUtils.yFromLstar(50.0d) * 63.66197723675813d) / 100.0d, d10, 2.0d, false);
    }

    public static ViewingConditions make(double[] dArr, double d10, double d11, double d12, boolean z10) {
        double d13;
        double d14;
        double d15 = d10;
        double max = Math.max(0.1d, d11);
        double[][] dArr2 = Cam16.XYZ_TO_CAM16RGB;
        double d16 = dArr[0];
        double[] dArr3 = dArr2[0];
        double d17 = dArr[1];
        double d18 = dArr[2];
        double d19 = (dArr3[0] * d16) + (dArr3[1] * d17) + (dArr3[2] * d18);
        double[] dArr4 = dArr2[1];
        double d20 = (dArr4[0] * d16) + (dArr4[1] * d17) + (dArr4[2] * d18);
        double[] dArr5 = dArr2[2];
        double d21 = (d16 * dArr5[0]) + (d17 * dArr5[1]) + (d18 * dArr5[2]);
        double d22 = (d12 / 10.0d) + 0.8d;
        if (d22 >= 0.9d) {
            d13 = MathUtils.lerp(0.59d, 0.69d, (d22 - 0.9d) * 10.0d);
        } else {
            d13 = MathUtils.lerp(0.525d, 0.59d, (d22 - 0.8d) * 10.0d);
        }
        double d23 = d13;
        if (z10) {
            d14 = 1.0d;
        } else {
            d14 = (1.0d - (Math.exp(((-d15) - 42.0d) / 92.0d) * 0.2777777777777778d)) * d22;
        }
        double clampDouble = MathUtils.clampDouble(0.0d, 1.0d, d14);
        double[] dArr6 = {(((100.0d / d19) * clampDouble) + 1.0d) - clampDouble, (((100.0d / d20) * clampDouble) + 1.0d) - clampDouble, (((100.0d / d21) * clampDouble) + 1.0d) - clampDouble};
        double d24 = 5.0d * d15;
        double d25 = 1.0d / (d24 + 1.0d);
        double d26 = d25 * d25 * d25 * d25;
        double d27 = 1.0d - d26;
        double cbrt = (d26 * d15) + (0.1d * d27 * d27 * Math.cbrt(d24));
        double yFromLstar = ColorUtils.yFromLstar(max) / dArr[1];
        double d28 = yFromLstar;
        double sqrt = Math.sqrt(yFromLstar) + 1.48d;
        double pow = 0.725d / Math.pow(yFromLstar, 0.2d);
        double d29 = pow;
        double d30 = pow;
        double pow2 = Math.pow(((dArr6[2] * cbrt) * d21) / 100.0d, 0.42d);
        double[] dArr7 = {Math.pow(((dArr6[0] * cbrt) * d19) / 100.0d, 0.42d), Math.pow(((dArr6[1] * cbrt) * d20) / 100.0d, 0.42d), pow2};
        double d31 = dArr7[0];
        double d32 = (d31 * 400.0d) / (d31 + 27.13d);
        double d33 = dArr7[1];
        return new ViewingConditions(d28, ((d32 * 2.0d) + ((d33 * 400.0d) / (d33 + 27.13d)) + (((400.0d * pow2) / (pow2 + 27.13d)) * 0.05d)) * pow, d29, d30, d23, d22, dArr6, cbrt, Math.pow(cbrt, 0.25d), sqrt);
    }

    public double getAw() {
        return this.aw;
    }

    /* access modifiers changed from: package-private */
    public double getC() {
        return this.f17444c;
    }

    /* access modifiers changed from: package-private */
    public double getFl() {
        return this.f17445fl;
    }

    public double getFlRoot() {
        return this.flRoot;
    }

    public double getN() {
        return this.f17446n;
    }

    public double getNbb() {
        return this.nbb;
    }

    /* access modifiers changed from: package-private */
    public double getNc() {
        return this.f17447nc;
    }

    /* access modifiers changed from: package-private */
    public double getNcb() {
        return this.ncb;
    }

    public double[] getRgbD() {
        return this.rgbD;
    }

    /* access modifiers changed from: package-private */
    public double getZ() {
        return this.f17448z;
    }
}
