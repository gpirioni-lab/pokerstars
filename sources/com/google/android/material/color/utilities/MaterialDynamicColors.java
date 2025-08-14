package com.google.android.material.color.utilities;

import java.util.function.Function;

public final class MaterialDynamicColors {
    private static final double CONTAINER_ACCENT_TONE_DELTA = 15.0d;
    public static final DynamicColor background = DynamicColor.fromPalette(new q2(), new c4());
    public static final DynamicColor controlActivated = DynamicColor.fromPalette(new y2(), new z2(), (Function<DynamicScheme, DynamicColor>) null);
    public static final DynamicColor controlHighlight = new DynamicColor(new d3(), new e3(), new f3(), new g3(), (Function<DynamicScheme, DynamicColor>) null, new h3(), new j3(), (Function<DynamicScheme, ToneDeltaConstraint>) null);
    public static final DynamicColor controlNormal = DynamicColor.fromPalette(new a3(), new c3());
    public static final DynamicColor error = DynamicColor.fromPalette(new k1(), new m1(), new o1(), new p1());
    public static final DynamicColor errorContainer = DynamicColor.fromPalette(new e1(), new f1(), new g1());
    public static final DynamicColor onBackground = DynamicColor.fromPalette(new o4(), new a5(), new m5());
    public static final DynamicColor onError = DynamicColor.fromPalette(new q1(), new r1(), new s1());
    public static final DynamicColor onErrorContainer = DynamicColor.fromPalette(new h1(), new i1(), new j1());
    public static final DynamicColor onPrimary = DynamicColor.fromPalette(new v(), new w(), new x());
    public static final DynamicColor onPrimaryContainer = DynamicColor.fromPalette(new f5(), new g5(), new h5(), (Function<DynamicScheme, ToneDeltaConstraint>) null);
    public static final DynamicColor onPrimaryFixed = DynamicColor.fromPalette(new m3(), new x3(), new i4());
    public static final DynamicColor onPrimaryFixedVariant = DynamicColor.fromPalette(new t4(), new e5(), new p5());
    public static final DynamicColor onSecondary = DynamicColor.fromPalette(new k0(), new l0(), new m0());
    public static final DynamicColor onSecondaryContainer = DynamicColor.fromPalette(new b0(), new d0(), new f0());
    public static final DynamicColor onSecondaryFixed = DynamicColor.fromPalette(new c2(), new d2(), new e2());
    public static final DynamicColor onSecondaryFixedVariant = DynamicColor.fromPalette(new g2(), new h2(), new i2());
    public static final DynamicColor onSurface = DynamicColor.fromPalette(new g4(), new h4(), new j4());
    public static final DynamicColor onSurfaceInverse = DynamicColor.fromPalette(new k4(), new l4(), new m4());
    public static final DynamicColor onSurfaceVariant = DynamicColor.fromPalette(new q4(), new r4(), new s4());
    public static final DynamicColor onTertiary = DynamicColor.fromPalette(new z0(), new c1(), new d1());
    public static final DynamicColor onTertiaryContainer = DynamicColor.fromPalette(new s0(), new t0(), new u0());
    public static final DynamicColor onTertiaryFixed = DynamicColor.fromPalette(new r2(), new s2(), new t2());
    public static final DynamicColor onTertiaryFixedVariant = DynamicColor.fromPalette(new u2(), new v2(), new x2());
    public static final DynamicColor outline = DynamicColor.fromPalette(new u4(), new v4(), new w4());
    public static final DynamicColor outlineVariant = DynamicColor.fromPalette(new x4(), new y4(), new z4());
    public static final DynamicColor primary = DynamicColor.fromPalette(new i5(), new j5(), new k5(), new l5());
    public static final DynamicColor primaryContainer = DynamicColor.fromPalette(new b5(), new c5(), new d5());
    public static final DynamicColor primaryFixed = DynamicColor.fromPalette(new t1(), new u1(), new v1());
    public static final DynamicColor primaryFixedDarker = DynamicColor.fromPalette(new x1(), new y1(), new b3());
    public static final DynamicColor primaryInverse = DynamicColor.fromPalette(new n5(), new o5(), new u());
    public static final DynamicColor secondary = DynamicColor.fromPalette(new g0(), new h0(), new i0(), new j0());
    public static final DynamicColor secondaryContainer = DynamicColor.fromPalette(new y(), new z(), new a0());
    public static final DynamicColor secondaryFixed = DynamicColor.fromPalette(new e0(), new p0(), new a1());
    public static final DynamicColor secondaryFixedDarker = DynamicColor.fromPalette(new w1(), new a2(), new b2());
    public static final DynamicColor surface = DynamicColor.fromPalette(new c0(), new o0());
    public static final DynamicColor surfaceAdd1 = DynamicColor.fromPalette(new b4(), new d4());
    public static final DynamicColor surfaceAdd2 = DynamicColor.fromPalette(new e4(), new f4());
    public static final DynamicColor surfaceBright = DynamicColor.fromPalette(new z1(), new l1());
    public static final DynamicColor surfaceContainer = DynamicColor.fromPalette(new z3(), new a4());
    public static final DynamicColor surfaceDim = DynamicColor.fromPalette(new k2(), new w2());
    public static final DynamicColor surfaceInverse = DynamicColor.fromPalette(new b1(), new n1());
    public static final DynamicColor surfaceSub1 = DynamicColor.fromPalette(new w3(), new y3());
    public static final DynamicColor surfaceSub2 = DynamicColor.fromPalette(new i3(), new u3());
    public static final DynamicColor surfaceVariant = DynamicColor.fromPalette(new n4(), new p4());
    public static final DynamicColor tertiary = DynamicColor.fromPalette(new v0(), new w0(), new x0(), new y0());
    public static final DynamicColor tertiaryContainer = DynamicColor.fromPalette(new n0(), new q0(), new r0());
    public static final DynamicColor tertiaryFixed = DynamicColor.fromPalette(new j2(), new l2(), new m2());
    public static final DynamicColor tertiaryFixedDarker = DynamicColor.fromPalette(new n2(), new o2(), new p2());
    public static final DynamicColor textHintInverse = DynamicColor.fromPalette(new t3(), new v3());
    public static final DynamicColor textPrimaryInverse = DynamicColor.fromPalette(new k3(), new l3());
    public static final DynamicColor textPrimaryInverseDisableOnly = DynamicColor.fromPalette(new p3(), new q3());
    public static final DynamicColor textSecondaryAndTertiaryInverse = DynamicColor.fromPalette(new n3(), new o3());
    public static final DynamicColor textSecondaryAndTertiaryInverseDisabled = DynamicColor.fromPalette(new r3(), new s3());

    private MaterialDynamicColors() {
    }

    static double findDesiredChromaByTone(double d10, double d11, double d12, boolean z10) {
        double d13;
        Hct from = Hct.from(d10, d11, d12);
        if (from.getChroma() >= d11) {
            return d12;
        }
        Hct hct = from;
        double chroma = from.getChroma();
        double d14 = d12;
        while (hct.getChroma() < d11) {
            if (z10) {
                d13 = -1.0d;
            } else {
                d13 = 1.0d;
            }
            double d15 = d14 + d13;
            Hct from2 = Hct.from(d10, d11, d15);
            if (chroma > from2.getChroma() || Math.abs(from2.getChroma() - d11) < 0.4d) {
                return d15;
            }
            if (Math.abs(from2.getChroma() - d11) < Math.abs(hct.getChroma() - d11)) {
                hct = from2;
            }
            chroma = Math.max(chroma, from2.getChroma());
            d14 = d15;
        }
        return d14;
    }

    public static DynamicColor highestSurface(DynamicScheme dynamicScheme) {
        return dynamicScheme.isDark ? surfaceBright : surfaceDim;
    }

    private static boolean isFidelity(DynamicScheme dynamicScheme) {
        Variant variant = dynamicScheme.variant;
        return variant == Variant.FIDELITY || variant == Variant.CONTENT;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$1(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 6.0d : 98.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$10(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 24.0d : 98.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$12(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 6.0d : 87.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$132(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 30.0d : 90.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$134(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 80.0d : 30.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$137(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 100.0d : 0.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$138(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 0.2d : 0.12d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$139(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 100.0d : 0.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$14(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 4.0d : 100.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$141(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 100.0d : 0.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$144(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 10.0d : 90.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$146(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 30.0d : 80.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$148(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 10.0d : 90.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$150(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 10.0d : 90.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$152(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 10.0d : 90.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$16(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 10.0d : 96.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$18(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 12.0d : 94.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$20(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 17.0d : 92.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$22(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 22.0d : 90.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$24(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 90.0d : 10.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$27(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 20.0d : 95.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$3(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 90.0d : 10.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$30(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 30.0d : 90.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$32(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 80.0d : 30.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$41(DynamicScheme dynamicScheme) {
        double d10;
        if (isFidelity(dynamicScheme)) {
            return Double.valueOf(performAlbers(dynamicScheme.sourceColorHct, dynamicScheme));
        }
        if (dynamicScheme.isDark) {
            d10 = 30.0d;
        } else {
            d10 = 90.0d;
        }
        return Double.valueOf(d10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$44(DynamicScheme dynamicScheme) {
        double d10;
        if (isFidelity(dynamicScheme)) {
            return Double.valueOf(DynamicColor.contrastingTone(primaryContainer.getTone(dynamicScheme), 4.5d));
        }
        if (dynamicScheme.isDark) {
            d10 = 90.0d;
        } else {
            d10 = 10.0d;
        }
        return Double.valueOf(d10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$47(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 80.0d : 40.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ToneDeltaConstraint lambda$static$49(DynamicScheme dynamicScheme) {
        TonePolarity tonePolarity;
        DynamicColor dynamicColor = primaryContainer;
        if (dynamicScheme.isDark) {
            tonePolarity = TonePolarity.DARKER;
        } else {
            tonePolarity = TonePolarity.LIGHTER;
        }
        return new ToneDeltaConstraint(CONTAINER_ACCENT_TONE_DELTA, dynamicColor, tonePolarity);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$51(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 40.0d : 80.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$54(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 20.0d : 100.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$57(DynamicScheme dynamicScheme) {
        double d10;
        if (dynamicScheme.isDark) {
            d10 = 30.0d;
        } else {
            d10 = 90.0d;
        }
        double d11 = d10;
        if (!isFidelity(dynamicScheme)) {
            return Double.valueOf(d11);
        }
        return Double.valueOf(performAlbers(dynamicScheme.secondaryPalette.getHct(findDesiredChromaByTone(dynamicScheme.secondaryPalette.getHue(), dynamicScheme.secondaryPalette.getChroma(), d11, !dynamicScheme.isDark)), dynamicScheme));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$6(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 6.0d : 98.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$60(DynamicScheme dynamicScheme) {
        double d10;
        if (isFidelity(dynamicScheme)) {
            return Double.valueOf(DynamicColor.contrastingTone(secondaryContainer.getTone(dynamicScheme), 4.5d));
        }
        if (dynamicScheme.isDark) {
            d10 = 90.0d;
        } else {
            d10 = 10.0d;
        }
        return Double.valueOf(d10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$63(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 80.0d : 40.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ToneDeltaConstraint lambda$static$65(DynamicScheme dynamicScheme) {
        TonePolarity tonePolarity;
        DynamicColor dynamicColor = secondaryContainer;
        if (dynamicScheme.isDark) {
            tonePolarity = TonePolarity.DARKER;
        } else {
            tonePolarity = TonePolarity.LIGHTER;
        }
        return new ToneDeltaConstraint(CONTAINER_ACCENT_TONE_DELTA, dynamicColor, tonePolarity);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$67(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 20.0d : 100.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$70(DynamicScheme dynamicScheme) {
        double d10;
        if (!isFidelity(dynamicScheme)) {
            if (dynamicScheme.isDark) {
                d10 = 30.0d;
            } else {
                d10 = 90.0d;
            }
            return Double.valueOf(d10);
        }
        return Double.valueOf(DislikeAnalyzer.fixIfDisliked(dynamicScheme.tertiaryPalette.getHct(performAlbers(dynamicScheme.tertiaryPalette.getHct(dynamicScheme.sourceColorHct.getTone()), dynamicScheme))).getTone());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$73(DynamicScheme dynamicScheme) {
        double d10;
        if (isFidelity(dynamicScheme)) {
            return Double.valueOf(DynamicColor.contrastingTone(tertiaryContainer.getTone(dynamicScheme), 4.5d));
        }
        if (dynamicScheme.isDark) {
            d10 = 90.0d;
        } else {
            d10 = 10.0d;
        }
        return Double.valueOf(d10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$76(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 80.0d : 40.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ToneDeltaConstraint lambda$static$78(DynamicScheme dynamicScheme) {
        TonePolarity tonePolarity;
        DynamicColor dynamicColor = tertiaryContainer;
        if (dynamicScheme.isDark) {
            tonePolarity = TonePolarity.DARKER;
        } else {
            tonePolarity = TonePolarity.LIGHTER;
        }
        return new ToneDeltaConstraint(CONTAINER_ACCENT_TONE_DELTA, dynamicColor, tonePolarity);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$8(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 90.0d : 20.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$80(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 20.0d : 100.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$83(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 30.0d : 90.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$86(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 90.0d : 10.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$89(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 80.0d : 40.0d);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ToneDeltaConstraint lambda$static$91(DynamicScheme dynamicScheme) {
        TonePolarity tonePolarity;
        DynamicColor dynamicColor = errorContainer;
        if (dynamicScheme.isDark) {
            tonePolarity = TonePolarity.DARKER;
        } else {
            tonePolarity = TonePolarity.LIGHTER;
        }
        return new ToneDeltaConstraint(CONTAINER_ACCENT_TONE_DELTA, dynamicColor, tonePolarity);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$93(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 20.0d : 100.0d);
    }

    static double performAlbers(Hct hct, DynamicScheme dynamicScheme) {
        Hct inViewingConditions = hct.inViewingConditions(viewingConditionsForAlbers(dynamicScheme));
        if (!DynamicColor.tonePrefersLightForeground(hct.getTone()) || DynamicColor.toneAllowsLightForeground(inViewingConditions.getTone())) {
            return DynamicColor.enableLightForeground(inViewingConditions.getTone());
        }
        return DynamicColor.enableLightForeground(hct.getTone());
    }

    private static ViewingConditions viewingConditionsForAlbers(DynamicScheme dynamicScheme) {
        return ViewingConditions.defaultWithBackgroundLstar(dynamicScheme.isDark ? 30.0d : 80.0d);
    }
}
