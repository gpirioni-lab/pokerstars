package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class l implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function f17461a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function f17462b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Function f17463c;

    public /* synthetic */ l(Function function, Function function2, Function function3) {
        this.f17461a = function;
        this.f17462b = function2;
        this.f17463c = function3;
    }

    public final Object apply(Object obj) {
        return Double.valueOf(DynamicColor.toneMinContrastDefault(this.f17461a, this.f17462b, (DynamicScheme) obj, this.f17463c));
    }
}
