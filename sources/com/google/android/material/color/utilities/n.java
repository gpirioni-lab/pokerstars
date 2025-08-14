package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class n implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DynamicScheme f17467a;

    public /* synthetic */ n(DynamicScheme dynamicScheme) {
        this.f17467a = dynamicScheme;
    }

    public final Object apply(Object obj) {
        return ((DynamicColor) obj).toneMinContrast.apply(this.f17467a);
    }
}
