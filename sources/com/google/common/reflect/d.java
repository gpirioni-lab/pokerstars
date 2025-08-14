package com.google.common.reflect;

import com.google.common.base.Function;
import com.google.common.reflect.Types;
import java.lang.reflect.Type;

public final /* synthetic */ class d implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Types.JavaVersion f17697a;

    public /* synthetic */ d(Types.JavaVersion javaVersion) {
        this.f17697a = javaVersion;
    }

    public final Object apply(Object obj) {
        return this.f17697a.typeName((Type) obj);
    }
}
