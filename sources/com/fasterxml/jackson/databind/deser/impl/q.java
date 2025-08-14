package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.databind.deser.SettableAnyProperty;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import java.io.IOException;
import java.util.Map;

public abstract class q {

    /* renamed from: a  reason: collision with root package name */
    public final q f9769a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f9770b;

    static final class a extends q {

        /* renamed from: c  reason: collision with root package name */
        final SettableAnyProperty f9771c;

        /* renamed from: d  reason: collision with root package name */
        final String f9772d;

        public a(q qVar, Object obj, SettableAnyProperty settableAnyProperty, String str) {
            super(qVar, obj);
            this.f9771c = settableAnyProperty;
            this.f9772d = str;
        }

        public void a(Object obj) throws IOException, f {
            this.f9771c.h(obj, this.f9772d, this.f9770b);
        }
    }

    static final class b extends q {

        /* renamed from: c  reason: collision with root package name */
        final Object f9773c;

        public b(q qVar, Object obj, Object obj2) {
            super(qVar, obj);
            this.f9773c = obj2;
        }

        public void a(Object obj) throws IOException, f {
            ((Map) obj).put(this.f9773c, this.f9770b);
        }
    }

    static final class c extends q {

        /* renamed from: c  reason: collision with root package name */
        final SettableBeanProperty f9774c;

        public c(q qVar, Object obj, SettableBeanProperty settableBeanProperty) {
            super(qVar, obj);
            this.f9774c = settableBeanProperty;
        }

        public void a(Object obj) throws IOException, f {
            this.f9774c.y(obj, this.f9770b);
        }
    }

    protected q(q qVar, Object obj) {
        this.f9769a = qVar;
        this.f9770b = obj;
    }

    public abstract void a(Object obj) throws IOException, f;
}
