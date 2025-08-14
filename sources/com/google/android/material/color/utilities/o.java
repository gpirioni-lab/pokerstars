package com.google.android.material.color.utilities;

import java.util.function.BiFunction;
import java.util.function.Function;

public final /* synthetic */ class o implements BiFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function f17468a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DynamicScheme f17469b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Function f17470c;

    public /* synthetic */ o(Function function, DynamicScheme dynamicScheme, Function function2) {
        this.f17468a = function;
        this.f17469b = dynamicScheme;
        this.f17470c = function2;
    }

    public final Object apply(Object obj, Object obj2) {
        return DynamicColor.lambda$toneMinContrastDefault$15(this.f17468a, this.f17469b, this.f17470c, (Double) obj, (Double) obj2);
    }
}
