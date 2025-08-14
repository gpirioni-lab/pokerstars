package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.type.c;
import java.lang.reflect.Type;

public interface q {

    public static class a implements q {

        /* renamed from: a  reason: collision with root package name */
        private final TypeFactory f10129a;

        /* renamed from: b  reason: collision with root package name */
        private final c f10130b;

        public a(TypeFactory typeFactory, c cVar) {
            this.f10129a = typeFactory;
            this.f10130b = cVar;
        }

        public JavaType a(Type type) {
            return this.f10129a.k(type, this.f10130b);
        }
    }

    JavaType a(Type type);
}
