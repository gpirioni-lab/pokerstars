package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.i;
import com.fasterxml.jackson.databind.util.a;
import java.io.Serializable;

public class j implements i, Serializable {

    /* renamed from: c  reason: collision with root package name */
    private static final j f9749c = new j((Object) null);

    /* renamed from: d  reason: collision with root package name */
    private static final j f9750d = new j((Object) null);
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final Object f9751a;

    /* renamed from: b  reason: collision with root package name */
    protected final a f9752b;

    protected j(Object obj) {
        a aVar;
        this.f9751a = obj;
        if (obj == null) {
            aVar = a.ALWAYS_NULL;
        } else {
            aVar = a.CONSTANT;
        }
        this.f9752b = aVar;
    }

    public static j a(Object obj) {
        if (obj == null) {
            return f9750d;
        }
        return new j(obj);
    }

    public static boolean c(i iVar) {
        return iVar == f9749c;
    }

    public static j d() {
        return f9750d;
    }

    public static j e() {
        return f9749c;
    }

    public Object b(DeserializationContext deserializationContext) {
        return this.f9751a;
    }
}
