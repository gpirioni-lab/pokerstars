package com.google.android.material.color.utilities;

import java.util.HashMap;
import java.util.function.BiFunction;
import java.util.function.Function;

public final class DynamicColor {
    public final Function<DynamicScheme, DynamicColor> background;
    public final Function<DynamicScheme, Double> chroma;
    private final HashMap<DynamicScheme, Hct> hctCache = new HashMap<>();
    public final Function<DynamicScheme, Double> hue;
    public final Function<DynamicScheme, Double> opacity;
    public final Function<DynamicScheme, Double> tone;
    public final Function<DynamicScheme, ToneDeltaConstraint> toneDeltaConstraint;
    public final Function<DynamicScheme, Double> toneMaxContrast;
    public final Function<DynamicScheme, Double> toneMinContrast;

    /* renamed from: com.google.android.material.color.utilities.DynamicColor$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$material$color$utilities$TonePolarity;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.google.android.material.color.utilities.TonePolarity[] r0 = com.google.android.material.color.utilities.TonePolarity.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$google$android$material$color$utilities$TonePolarity = r0
                com.google.android.material.color.utilities.TonePolarity r1 = com.google.android.material.color.utilities.TonePolarity.DARKER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$google$android$material$color$utilities$TonePolarity     // Catch:{ NoSuchFieldError -> 0x001d }
                com.google.android.material.color.utilities.TonePolarity r1 = com.google.android.material.color.utilities.TonePolarity.LIGHTER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$google$android$material$color$utilities$TonePolarity     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.google.android.material.color.utilities.TonePolarity r1 = com.google.android.material.color.utilities.TonePolarity.NO_PREFERENCE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.color.utilities.DynamicColor.AnonymousClass1.<clinit>():void");
        }
    }

    public DynamicColor(Function<DynamicScheme, Double> function, Function<DynamicScheme, Double> function2, Function<DynamicScheme, Double> function3, Function<DynamicScheme, Double> function4, Function<DynamicScheme, DynamicColor> function5, Function<DynamicScheme, Double> function6, Function<DynamicScheme, Double> function7, Function<DynamicScheme, ToneDeltaConstraint> function8) {
        this.hue = function;
        this.chroma = function2;
        this.tone = function3;
        this.opacity = function4;
        this.background = function5;
        this.toneMinContrast = function6;
        this.toneMaxContrast = function7;
        this.toneDeltaConstraint = function8;
    }

    public static double calculateDynamicTone(DynamicScheme dynamicScheme, Function<DynamicScheme, Double> function, Function<DynamicColor, Double> function2, BiFunction<Double, Double, Double> biFunction, Function<DynamicScheme, DynamicColor> function3, Function<DynamicScheme, ToneDeltaConstraint> function4, Function<Double, Double> function5, Function<Double, Double> function6) {
        DynamicColor dynamicColor;
        double d10;
        double d11;
        DynamicScheme dynamicScheme2 = dynamicScheme;
        Function<DynamicScheme, DynamicColor> function7 = function3;
        Function<Double, Double> function8 = function5;
        Function<Double, Double> function9 = function6;
        double doubleValue = function.apply(dynamicScheme2).doubleValue();
        if (function7 == null) {
            dynamicColor = null;
        } else {
            dynamicColor = function7.apply(dynamicScheme2);
        }
        if (dynamicColor == null) {
            return doubleValue;
        }
        double ratioOfTones = Contrast.ratioOfTones(doubleValue, dynamicColor.tone.apply(dynamicScheme2).doubleValue());
        double doubleValue2 = function2.apply(dynamicColor).doubleValue();
        double doubleValue3 = biFunction.apply(Double.valueOf(ratioOfTones), Double.valueOf(doubleValue2)).doubleValue();
        double ratioOfTones2 = Contrast.ratioOfTones(doubleValue2, doubleValue3);
        double d12 = 1.0d;
        if (!(function8 == null || function8.apply(Double.valueOf(ratioOfTones)) == null)) {
            d12 = function8.apply(Double.valueOf(ratioOfTones)).doubleValue();
        }
        if (function9 == null || function9.apply(Double.valueOf(ratioOfTones)) == null) {
            d10 = 21.0d;
        } else {
            d10 = function9.apply(Double.valueOf(ratioOfTones)).doubleValue();
        }
        double clampDouble = MathUtils.clampDouble(d12, d10, ratioOfTones2);
        if (clampDouble != ratioOfTones2) {
            doubleValue3 = contrastingTone(doubleValue2, clampDouble);
        }
        Function<DynamicScheme, DynamicColor> function10 = dynamicColor.background;
        if (function10 == null || function10.apply(dynamicScheme2) == null) {
            d11 = enableLightForeground(doubleValue3);
        } else {
            d11 = doubleValue3;
        }
        return ensureToneDelta(d11, doubleValue, dynamicScheme, function4, function2);
    }

    public static double contrastingTone(double d10, double d11) {
        boolean z10;
        double lighterUnsafe = Contrast.lighterUnsafe(d10, d11);
        double darkerUnsafe = Contrast.darkerUnsafe(d10, d11);
        double ratioOfTones = Contrast.ratioOfTones(lighterUnsafe, d10);
        double ratioOfTones2 = Contrast.ratioOfTones(darkerUnsafe, d10);
        if (tonePrefersLightForeground(d10)) {
            if (Math.abs(ratioOfTones - ratioOfTones2) >= 0.1d || ratioOfTones >= d11 || ratioOfTones2 >= d11) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (ratioOfTones >= d11 || ratioOfTones >= ratioOfTones2 || z10) {
                return lighterUnsafe;
            }
            return darkerUnsafe;
        } else if (ratioOfTones2 >= d11 || ratioOfTones2 >= ratioOfTones) {
            return darkerUnsafe;
        } else {
            return lighterUnsafe;
        }
    }

    public static double enableLightForeground(double d10) {
        if (!tonePrefersLightForeground(d10) || toneAllowsLightForeground(d10)) {
            return d10;
        }
        return 49.0d;
    }

    static double ensureToneDelta(double d10, double d11, DynamicScheme dynamicScheme, Function<DynamicScheme, ToneDeltaConstraint> function, Function<DynamicColor, Double> function2) {
        ToneDeltaConstraint toneDeltaConstraint2;
        boolean z10;
        if (function == null) {
            toneDeltaConstraint2 = null;
        } else {
            toneDeltaConstraint2 = function.apply(dynamicScheme);
        }
        if (toneDeltaConstraint2 == null) {
            return d10;
        }
        double d12 = toneDeltaConstraint2.delta;
        double doubleValue = function2.apply(toneDeltaConstraint2.keepAway).doubleValue();
        double abs = Math.abs(d10 - doubleValue);
        if (abs >= d12) {
            return d10;
        }
        int i10 = AnonymousClass1.$SwitchMap$com$google$android$material$color$utilities$TonePolarity[toneDeltaConstraint2.keepAwayPolarity.ordinal()];
        boolean z11 = true;
        if (i10 == 1) {
            return MathUtils.clampDouble(0.0d, 100.0d, doubleValue + d12);
        }
        if (i10 == 2) {
            return MathUtils.clampDouble(0.0d, 100.0d, doubleValue - d12);
        }
        if (i10 != 3) {
            return d10;
        }
        if (d11 > toneDeltaConstraint2.keepAway.tone.apply(dynamicScheme).doubleValue()) {
            z10 = true;
        } else {
            z10 = false;
        }
        double abs2 = Math.abs(abs - d12);
        if (!z10 ? d10 >= abs2 : d10 + abs2 > 100.0d) {
            z11 = false;
        }
        if (z11) {
            return d10 + abs2;
        }
        return d10 - abs2;
    }

    public static DynamicColor fromArgb(int i10) {
        return fromPalette(new g(TonalPalette.fromInt(i10)), new h(Hct.fromInt(i10)));
    }

    public static DynamicColor fromPalette(Function<DynamicScheme, TonalPalette> function, Function<DynamicScheme, Double> function2) {
        return fromPalette(function, function2, (Function<DynamicScheme, DynamicColor>) null, (Function<DynamicScheme, ToneDeltaConstraint>) null);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ TonalPalette lambda$fromArgb$0(TonalPalette tonalPalette, DynamicScheme dynamicScheme) {
        return tonalPalette;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$getTone$11(DynamicColor dynamicColor, DynamicScheme dynamicScheme) {
        return dynamicColor;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$toneMaxContrastDefault$18(Function function, DynamicScheme dynamicScheme, Double d10, Double d11) {
        boolean z10;
        if (function == null || function.apply(dynamicScheme) == null || ((DynamicColor) function.apply(dynamicScheme)).background == null || ((DynamicColor) function.apply(dynamicScheme)).background.apply(dynamicScheme) == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return Double.valueOf(contrastingTone(d11.doubleValue(), 7.0d));
        }
        return Double.valueOf(contrastingTone(d11.doubleValue(), Math.max(7.0d, d10.doubleValue())));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$toneMinContrastDefault$15(Function function, DynamicScheme dynamicScheme, Function function2, Double d10, Double d11) {
        boolean z10;
        double doubleValue = ((Double) function.apply(dynamicScheme)).doubleValue();
        if (d10.doubleValue() >= 7.0d) {
            doubleValue = contrastingTone(d11.doubleValue(), 4.5d);
        } else if (d10.doubleValue() >= 3.0d) {
            doubleValue = contrastingTone(d11.doubleValue(), 3.0d);
        } else {
            if (function2 == null || function2.apply(dynamicScheme) == null || ((DynamicColor) function2.apply(dynamicScheme)).background == null || ((DynamicColor) function2.apply(dynamicScheme)).background.apply(dynamicScheme) == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                doubleValue = contrastingTone(d11.doubleValue(), d10.doubleValue());
            }
        }
        return Double.valueOf(doubleValue);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$toneMinContrastDefault$16(Double d10) {
        return d10;
    }

    public static boolean toneAllowsLightForeground(double d10) {
        return Math.round(d10) <= 49;
    }

    public static double toneMaxContrastDefault(Function<DynamicScheme, Double> function, Function<DynamicScheme, DynamicColor> function2, DynamicScheme dynamicScheme, Function<DynamicScheme, ToneDeltaConstraint> function3) {
        return calculateDynamicTone(dynamicScheme, function, new i(dynamicScheme), new j(function2, dynamicScheme), function2, function3, (Function<Double, Double>) null, (Function<Double, Double>) null);
    }

    public static double toneMinContrastDefault(Function<DynamicScheme, Double> function, Function<DynamicScheme, DynamicColor> function2, DynamicScheme dynamicScheme, Function<DynamicScheme, ToneDeltaConstraint> function3) {
        return calculateDynamicTone(dynamicScheme, function, new n(dynamicScheme), new o(function, dynamicScheme, function2), function2, function3, (Function<Double, Double>) null, new p());
    }

    public static boolean tonePrefersLightForeground(double d10) {
        return Math.round(d10) <= 60;
    }

    public int getArgb(DynamicScheme dynamicScheme) {
        int i10 = getHct(dynamicScheme).toInt();
        Function<DynamicScheme, Double> function = this.opacity;
        if (function == null) {
            return i10;
        }
        return (MathUtils.clampInt(0, 255, (int) Math.round(function.apply(dynamicScheme).doubleValue() * 255.0d)) << 24) | (i10 & FlexItem.MAX_SIZE);
    }

    public Hct getHct(DynamicScheme dynamicScheme) {
        Hct hct = this.hctCache.get(dynamicScheme);
        if (hct != null) {
            return hct;
        }
        Hct from = Hct.from(this.hue.apply(dynamicScheme).doubleValue(), this.chroma.apply(dynamicScheme).doubleValue(), getTone(dynamicScheme));
        if (this.hctCache.size() > 4) {
            this.hctCache.clear();
        }
        this.hctCache.put(dynamicScheme, from);
        return from;
    }

    public double getTone(DynamicScheme dynamicScheme) {
        boolean z10;
        DynamicColor dynamicColor;
        double d10;
        Function<DynamicScheme, Double> function;
        DynamicScheme dynamicScheme2 = dynamicScheme;
        double doubleValue = this.tone.apply(dynamicScheme2).doubleValue();
        double d11 = dynamicScheme2.contrastLevel;
        boolean z11 = true;
        if (d11 < 0.0d) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (d11 != 0.0d) {
            double doubleValue2 = this.tone.apply(dynamicScheme2).doubleValue();
            if (z10) {
                function = this.toneMinContrast;
            } else {
                function = this.toneMaxContrast;
            }
            doubleValue = doubleValue2 + ((function.apply(dynamicScheme2).doubleValue() - doubleValue2) * Math.abs(dynamicScheme2.contrastLevel));
        }
        Function<DynamicScheme, DynamicColor> function2 = this.background;
        if (function2 == null) {
            dynamicColor = null;
        } else {
            dynamicColor = function2.apply(dynamicScheme2);
        }
        double d12 = 1.0d;
        if (dynamicColor != null) {
            Function<DynamicScheme, DynamicColor> function3 = dynamicColor.background;
            if (function3 == null || function3.apply(dynamicScheme2) == null) {
                z11 = false;
            }
            double ratioOfTones = Contrast.ratioOfTones(this.tone.apply(dynamicScheme2).doubleValue(), dynamicColor.tone.apply(dynamicScheme2).doubleValue());
            if (z10) {
                double ratioOfTones2 = Contrast.ratioOfTones(this.toneMinContrast.apply(dynamicScheme2).doubleValue(), dynamicColor.toneMinContrast.apply(dynamicScheme2).doubleValue());
                if (z11) {
                    d12 = ratioOfTones2;
                }
                d10 = ratioOfTones;
            } else {
                double ratioOfTones3 = Contrast.ratioOfTones(this.toneMaxContrast.apply(dynamicScheme2).doubleValue(), dynamicColor.toneMaxContrast.apply(dynamicScheme2).doubleValue());
                if (z11) {
                    d12 = Math.min(ratioOfTones3, ratioOfTones);
                }
                if (z11) {
                    d10 = Math.max(ratioOfTones3, ratioOfTones);
                }
            }
            return calculateDynamicTone(dynamicScheme, this.tone, new s(dynamicScheme2), new b(doubleValue), new c(dynamicColor), this.toneDeltaConstraint, new d(d12), new e(d10));
        }
        d10 = 21.0d;
        return calculateDynamicTone(dynamicScheme, this.tone, new s(dynamicScheme2), new b(doubleValue), new c(dynamicColor), this.toneDeltaConstraint, new d(d12), new e(d10));
    }

    public static DynamicColor fromPalette(Function<DynamicScheme, TonalPalette> function, Function<DynamicScheme, Double> function2, Function<DynamicScheme, DynamicColor> function3) {
        return fromPalette(function, function2, function3, (Function<DynamicScheme, ToneDeltaConstraint>) null);
    }

    public static DynamicColor fromPalette(Function<DynamicScheme, TonalPalette> function, Function<DynamicScheme, Double> function2, Function<DynamicScheme, DynamicColor> function3, Function<DynamicScheme, ToneDeltaConstraint> function4) {
        return new DynamicColor(new a(function), new k(function), function2, (Function<DynamicScheme, Double>) null, function3, new l(function2, function3, function4), new m(function2, function3, function4), function4);
    }

    public static DynamicColor fromArgb(int i10, Function<DynamicScheme, Double> function) {
        return fromPalette(new r(i10), function);
    }

    public static DynamicColor fromArgb(int i10, Function<DynamicScheme, Double> function, Function<DynamicScheme, DynamicColor> function2) {
        return fromPalette(new q(i10), function, function2);
    }

    public static DynamicColor fromArgb(int i10, Function<DynamicScheme, Double> function, Function<DynamicScheme, DynamicColor> function2, Function<DynamicScheme, ToneDeltaConstraint> function3) {
        return fromPalette(new f(i10), function, function2, function3);
    }
}
