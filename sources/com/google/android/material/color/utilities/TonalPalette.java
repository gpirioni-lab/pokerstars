package com.google.android.material.color.utilities;

import java.util.HashMap;
import java.util.Map;

public final class TonalPalette {
    Map<Integer, Integer> cache = new HashMap();
    double chroma;
    double hue;

    private TonalPalette(double d10, double d11) {
        this.hue = d10;
        this.chroma = d11;
    }

    public static final TonalPalette fromHct(Hct hct) {
        return fromHueAndChroma(hct.getHue(), hct.getChroma());
    }

    public static final TonalPalette fromHueAndChroma(double d10, double d11) {
        return new TonalPalette(d10, d11);
    }

    public static final TonalPalette fromInt(int i10) {
        return fromHct(Hct.fromInt(i10));
    }

    public double getChroma() {
        return this.chroma;
    }

    public Hct getHct(double d10) {
        return Hct.from(this.hue, this.chroma, d10);
    }

    public double getHue() {
        return this.hue;
    }

    public int tone(int i10) {
        Integer num = this.cache.get(Integer.valueOf(i10));
        if (num == null) {
            num = Integer.valueOf(Hct.from(this.hue, this.chroma, (double) i10).toInt());
            this.cache.put(Integer.valueOf(i10), num);
        }
        return num.intValue();
    }
}
