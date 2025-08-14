package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.e;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.type.a;
import java.io.Serializable;

public class o implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected transient k<a, n> f10643a = new k<>(20, 200);

    public n a(JavaType javaType, e<?> eVar) {
        return b(javaType.p(), eVar);
    }

    public n b(Class<?> cls, e<?> eVar) {
        a aVar = new a(cls);
        n b10 = this.f10643a.b(aVar);
        if (b10 != null) {
            return b10;
        }
        n L = eVar.g().L(eVar.A(cls).u());
        if (L == null || !L.e()) {
            L = n.a(cls.getSimpleName());
        }
        this.f10643a.c(aVar, L);
        return L;
    }

    /* access modifiers changed from: protected */
    public Object readResolve() {
        return new o();
    }
}
