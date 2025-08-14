package com.google.android.material.color.utilities;

public final class DislikeAnalyzer {
    private DislikeAnalyzer() {
        throw new UnsupportedOperationException();
    }

    public static Hct fixIfDisliked(Hct hct) {
        if (isDisliked(hct)) {
            return Hct.from(hct.getHue(), hct.getChroma(), 70.0d);
        }
        return hct;
    }

    public static boolean isDisliked(Hct hct) {
        boolean z10;
        boolean z11;
        boolean z12;
        if (((double) Math.round(hct.getHue())) < 90.0d || ((double) Math.round(hct.getHue())) > 111.0d) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (((double) Math.round(hct.getChroma())) > 16.0d) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (((double) Math.round(hct.getTone())) < 70.0d) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (!z10 || !z11 || !z12) {
            return false;
        }
        return true;
    }
}
