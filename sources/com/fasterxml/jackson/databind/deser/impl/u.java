package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import com.fasterxml.jackson.databind.util.m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class u {

    /* renamed from: a  reason: collision with root package name */
    protected final List<SettableBeanProperty> f9785a;

    public u() {
        this.f9785a = new ArrayList();
    }

    public void a(SettableBeanProperty settableBeanProperty) {
        this.f9785a.add(settableBeanProperty);
    }

    public Object b(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, TokenBuffer tokenBuffer) throws IOException {
        int size = this.f9785a.size();
        for (int i10 = 0; i10 < size; i10++) {
            JsonParser J1 = tokenBuffer.J1();
            J1.t1();
            this.f9785a.get(i10).i(J1, deserializationContext, obj);
        }
        return obj;
    }

    public u c(m mVar) {
        f<Object> p10;
        ArrayList arrayList = new ArrayList(this.f9785a.size());
        for (SettableBeanProperty next : this.f9785a) {
            SettableBeanProperty G = next.G(mVar.c(next.getName()));
            f<Object> r10 = G.r();
            if (!(r10 == null || (p10 = r10.p(mVar)) == r10)) {
                G = G.H(p10);
            }
            arrayList.add(G);
        }
        return new u(arrayList);
    }

    protected u(List<SettableBeanProperty> list) {
        this.f9785a = list;
    }
}
