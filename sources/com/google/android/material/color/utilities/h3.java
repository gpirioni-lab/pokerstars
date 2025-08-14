package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class h3 implements Function {
    public final Object apply(Object obj) {
        return Double.valueOf(DynamicColor.toneMinContrastDefault(new f2(), (Function<DynamicScheme, DynamicColor>) null, (DynamicScheme) obj, (Function<DynamicScheme, ToneDeltaConstraint>) null));
    }
}
