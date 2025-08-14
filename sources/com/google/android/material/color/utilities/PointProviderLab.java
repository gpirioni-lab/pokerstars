package com.google.android.material.color.utilities;

public final class PointProviderLab implements PointProvider {
    public double distance(double[] dArr, double[] dArr2) {
        double d10 = dArr[0] - dArr2[0];
        double d11 = dArr[1] - dArr2[1];
        double d12 = dArr[2] - dArr2[2];
        return (d10 * d10) + (d11 * d11) + (d12 * d12);
    }

    public double[] fromInt(int i10) {
        double[] labFromArgb = ColorUtils.labFromArgb(i10);
        return new double[]{labFromArgb[0], labFromArgb[1], labFromArgb[2]};
    }

    public int toInt(double[] dArr) {
        return ColorUtils.argbFromLab(dArr[0], dArr[1], dArr[2]);
    }
}
