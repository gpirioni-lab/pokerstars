package com.plaid.internal;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import retrofit2.b;
import retrofit2.c;
import retrofit2.f;
import retrofit2.v;

public final class m3 extends c.a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f22802a = new a();

    public static final class a {
    }

    public c<?, ?> get(@NotNull Type type, @NotNull Annotation[] annotationArr, @NotNull v vVar) {
        if (!Intrinsics.a(b.class, c.a.getRawType(type))) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type parameterUpperBound = c.a.getParameterUpperBound(0, (ParameterizedType) type);
            if (!Intrinsics.a(c.a.getRawType(parameterUpperBound), m9.class)) {
                return null;
            }
            if (parameterUpperBound instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) parameterUpperBound;
                return new l3(c.a.getParameterUpperBound(0, parameterizedType), vVar.f((f.a) null, c.a.getParameterUpperBound(1, parameterizedType), annotationArr));
            }
            throw new IllegalStateException("Response must be parameterized as NetworkResponse<Foo> or NetworkResponse<out Foo>".toString());
        }
        throw new IllegalStateException("return type must be parameterized as Call<NetworkResponse<<Foo>> or Call<NetworkResponse<out Foo>>".toString());
    }
}
