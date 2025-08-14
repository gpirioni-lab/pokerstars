package com.google.android.material.color.utilities;

import java.util.function.Function;

public final /* synthetic */ class m implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function f17464a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function f17465b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Function f17466c;

    public /* synthetic */ m(Function function, Function function2, Function function3) {
        this.f17464a = function;
        this.f17465b = function2;
        this.f17466c = function3;
    }

    public final Object apply(Object obj) {
        return Double.valueOf(DynamicColor.toneMaxContrastDefault(this.f17464a, this.f17465b, (DynamicScheme) obj, this.f17466c));
    }
}
