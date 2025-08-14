package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.jsontype.d;
import java.io.IOException;
import q6.b;

public abstract class TypeSerializerBase extends TypeSerializer {

    /* renamed from: a  reason: collision with root package name */
    protected final d f10155a;

    /* renamed from: b  reason: collision with root package name */
    protected final c f10156b;

    protected TypeSerializerBase(d dVar, c cVar) {
        this.f10155a = dVar;
        this.f10156b = cVar;
    }

    /* access modifiers changed from: protected */
    public void _generateTypeId(b bVar) {
        String str;
        if (bVar.f13970c == null) {
            Object obj = bVar.f13968a;
            Class<?> cls = bVar.f13969b;
            if (cls == null) {
                str = j(obj);
            } else {
                str = k(obj, cls);
            }
            bVar.f13970c = str;
        }
    }

    public String b() {
        return null;
    }

    public b g(JsonGenerator jsonGenerator, b bVar) throws IOException {
        _generateTypeId(bVar);
        return jsonGenerator.F1(bVar);
    }

    public b h(JsonGenerator jsonGenerator, b bVar) throws IOException {
        return jsonGenerator.G1(bVar);
    }

    /* access modifiers changed from: protected */
    public void i(Object obj) {
    }

    /* access modifiers changed from: protected */
    public String j(Object obj) {
        String a10 = this.f10155a.a(obj);
        if (a10 == null) {
            i(obj);
        }
        return a10;
    }

    /* access modifiers changed from: protected */
    public String k(Object obj, Class<?> cls) {
        String e10 = this.f10155a.e(obj, cls);
        if (e10 == null) {
            i(obj);
        }
        return e10;
    }
}
