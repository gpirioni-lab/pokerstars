package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class c implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DynamicColor f17451a;

    public /* synthetic */ c(DynamicColor dynamicColor) {
        this.f17451a = dynamicColor;
    }

    public final Object apply(Object obj) {
        return DynamicColor.lambda$getTone$11(this.f17451a, (DynamicScheme) obj);
    }
}
