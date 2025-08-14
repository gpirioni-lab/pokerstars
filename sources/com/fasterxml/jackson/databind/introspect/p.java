package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.introspect.k;
import com.fasterxml.jackson.databind.type.a;
import java.io.Serializable;
import java.util.Map;

public class p implements k.a, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final k.a f10127a;

    /* renamed from: b  reason: collision with root package name */
    protected Map<a, Class<?>> f10128b;

    public p(k.a aVar) {
        this.f10127a = aVar;
    }

    public Class<?> a(Class<?> cls) {
        Class<?> cls2;
        Map<a, Class<?>> map;
        k.a aVar = this.f10127a;
        if (aVar == null) {
            cls2 = null;
        } else {
            cls2 = aVar.a(cls);
        }
        if (cls2 != null || (map = this.f10128b) == null) {
            return cls2;
        }
        return map.get(new a(cls));
    }
}
