package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class a implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function f17449a;

    public /* synthetic */ a(Function function) {
        this.f17449a = function;
    }

    public final Object apply(Object obj) {
        return Double.valueOf(((TonalPalette) this.f17449a.apply((DynamicScheme) obj)).getHue());
    }
}
