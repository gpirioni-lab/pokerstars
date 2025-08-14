package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class s implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DynamicScheme f17474a;

    public /* synthetic */ s(DynamicScheme dynamicScheme) {
        this.f17474a = dynamicScheme;
    }

    public final Object apply(Object obj) {
        return Double.valueOf(((DynamicColor) obj).getTone(this.f17474a));
    }
}
