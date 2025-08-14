package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.annotation.d0;
import com.fasterxml.jackson.annotation.h0;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.k;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

public class r {

    /* renamed from: a  reason: collision with root package name */
    protected Object f9775a;

    /* renamed from: b  reason: collision with root package name */
    protected final d0.a f9776b;

    /* renamed from: c  reason: collision with root package name */
    protected LinkedList<a> f9777c;

    /* renamed from: d  reason: collision with root package name */
    protected h0 f9778d;

    public r(d0.a aVar) {
        this.f9776b = aVar;
    }

    public void a(a aVar) {
        if (this.f9777c == null) {
            this.f9777c = new LinkedList<>();
        }
        this.f9777c.add(aVar);
    }

    public void b(Object obj) throws IOException {
        this.f9778d.a(this.f9776b, obj);
        this.f9775a = obj;
        Object obj2 = this.f9776b.f9002c;
        LinkedList<a> linkedList = this.f9777c;
        if (linkedList != null) {
            Iterator<a> it = linkedList.iterator();
            this.f9777c = null;
            while (it.hasNext()) {
                it.next().c(obj2, obj);
            }
        }
    }

    public d0.a c() {
        return this.f9776b;
    }

    public boolean d() {
        LinkedList<a> linkedList = this.f9777c;
        return linkedList != null && !linkedList.isEmpty();
    }

    public Iterator<a> e() {
        LinkedList<a> linkedList = this.f9777c;
        if (linkedList == null) {
            return Collections.emptyList().iterator();
        }
        return linkedList.iterator();
    }

    public Object f() {
        Object c10 = this.f9778d.c(this.f9776b);
        this.f9775a = c10;
        return c10;
    }

    public void g(h0 h0Var) {
        this.f9778d = h0Var;
    }

    public boolean h(DeserializationContext deserializationContext) {
        return false;
    }

    public String toString() {
        return String.valueOf(this.f9776b);
    }

    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        private final k f9779a;

        /* renamed from: b  reason: collision with root package name */
        private final Class<?> f9780b;

        public a(k kVar, Class<?> cls) {
            this.f9779a = kVar;
            this.f9780b = cls;
        }

        public Class<?> a() {
            return this.f9780b;
        }

        public JsonLocation b() {
            return this.f9779a.a();
        }

        public abstract void c(Object obj, Object obj2) throws IOException;

        public boolean d(Object obj) {
            return obj.equals(this.f9779a.s());
        }

        public a(k kVar, JavaType javaType) {
            this.f9779a = kVar;
            this.f9780b = javaType.p();
        }
    }
}
