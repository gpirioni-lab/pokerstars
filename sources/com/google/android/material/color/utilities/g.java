package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class g implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TonalPalette f17455a;

    public /* synthetic */ g(TonalPalette tonalPalette) {
        this.f17455a = tonalPalette;
    }

    public final Object apply(Object obj) {
        return DynamicColor.lambda$fromArgb$0(this.f17455a, (DynamicScheme) obj);
    }
}
