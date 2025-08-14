package com.google.android.material.color.utilities;

public class SchemeMonochrome extends DynamicScheme {
    public SchemeMonochrome(Hct hct, boolean z10, double d10) {
        super(hct, Variant.MONOCHROME, z10, d10, TonalPalette.fromHueAndChroma(hct.getHue(), 0.0d), TonalPalette.fromHueAndChroma(hct.getHue(), 0.0d), TonalPalette.fromHueAndChroma(hct.getHue(), 0.0d), TonalPalette.fromHueAndChroma(hct.getHue(), 0.0d), TonalPalette.fromHueAndChroma(hct.getHue(), 0.0d));
    }
}
