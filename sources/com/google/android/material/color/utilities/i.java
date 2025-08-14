package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class i implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DynamicScheme f17457a;

    public /* synthetic */ i(DynamicScheme dynamicScheme) {
        this.f17457a = dynamicScheme;
    }

    public final Object apply(Object obj) {
        return ((DynamicColor) obj).toneMaxContrast.apply(this.f17457a);
    }
}
