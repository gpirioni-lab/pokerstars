package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class k implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function f17460a;

    public /* synthetic */ k(Function function) {
        this.f17460a = function;
    }

    public final Object apply(Object obj) {
        return Double.valueOf(((TonalPalette) this.f17460a.apply((DynamicScheme) obj)).getChroma());
    }
}
