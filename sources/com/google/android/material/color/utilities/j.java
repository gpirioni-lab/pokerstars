package com.google.android.material.color.utilities;

import java.util.function.BiFunction;
import java.util.function.Function;

public final /* synthetic */ class j implements BiFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function f17458a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DynamicScheme f17459b;

    public /* synthetic */ j(Function function, DynamicScheme dynamicScheme) {
        this.f17458a = function;
        this.f17459b = dynamicScheme;
    }

    public final Object apply(Object obj, Object obj2) {
        return DynamicColor.lambda$toneMaxContrastDefault$18(this.f17458a, this.f17459b, (Double) obj, (Double) obj2);
    }
}
