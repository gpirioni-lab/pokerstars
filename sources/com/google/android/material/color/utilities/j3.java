package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class j3 implements Function {
    public final Object apply(Object obj) {
        return Double.valueOf(DynamicColor.toneMaxContrastDefault(new t(), (Function<DynamicScheme, DynamicColor>) null, (DynamicScheme) obj, (Function<DynamicScheme, ToneDeltaConstraint>) null));
    }
}
