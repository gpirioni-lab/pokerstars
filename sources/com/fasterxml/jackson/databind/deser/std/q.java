package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.BeanDeserializer;
import com.fasterxml.jackson.databind.deser.BeanDeserializerBase;
import com.fasterxml.jackson.databind.deser.SettableAnyProperty;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.util.m;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.io.IOException;
import java.util.Set;

public class q extends BeanDeserializer {
    private static final long serialVersionUID = 1;

    public q(BeanDeserializer beanDeserializer) {
        super(beanDeserializer);
        this.f9597k = false;
    }

    public Object J(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object obj;
        if (this.f9595i != null) {
            return _deserializeUsingPropertyBased(jsonParser, deserializationContext);
        }
        f<Object> fVar = this.f9593g;
        if (fVar != null) {
            return this.f9592f.t(deserializationContext, fVar.d(jsonParser, deserializationContext));
        }
        if (this.f9590d.y()) {
            return deserializationContext.L(m(), R(), jsonParser, "abstract type (need to add/enable type information?)", new Object[0]);
        }
        boolean f10 = this.f9592f.f();
        boolean h10 = this.f9592f.h();
        if (f10 || h10) {
            Object obj2 = null;
            Object[] objArr = null;
            int i10 = 0;
            while (jsonParser.W() != h.END_OBJECT) {
                String V = jsonParser.V();
                SettableBeanProperty d10 = this.f9598l.d(V);
                jsonParser.t1();
                if (d10 != null) {
                    if (obj2 != null) {
                        d10.i(jsonParser, deserializationContext, obj2);
                    } else {
                        if (objArr == null) {
                            int size = this.f9598l.size();
                            objArr = new Object[(size + size)];
                        }
                        int i11 = i10 + 1;
                        objArr[i10] = d10;
                        i10 = i11 + 1;
                        objArr[i11] = d10.h(jsonParser, deserializationContext);
                    }
                } else if (!WebComponentsConstants.StarsWebConstants.MESSAGE.equals(V) || !f10) {
                    Set<String> set = this.f9601o;
                    if (set == null || !set.contains(V)) {
                        SettableAnyProperty settableAnyProperty = this.f9600n;
                        if (settableAnyProperty != null) {
                            settableAnyProperty.b(jsonParser, deserializationContext, obj2, V);
                        } else {
                            z(jsonParser, deserializationContext, obj2, V);
                        }
                    } else {
                        jsonParser.C1();
                    }
                } else {
                    obj2 = this.f9592f.q(deserializationContext, jsonParser.h1());
                    if (objArr != null) {
                        for (int i12 = 0; i12 < i10; i12 += 2) {
                            ((SettableBeanProperty) objArr[i12]).y(obj2, objArr[i12 + 1]);
                        }
                        objArr = null;
                    }
                }
                jsonParser.t1();
            }
            if (obj2 == null) {
                if (f10) {
                    obj = this.f9592f.q(deserializationContext, (String) null);
                } else {
                    obj = this.f9592f.s(deserializationContext);
                }
                obj2 = obj;
                if (objArr != null) {
                    for (int i13 = 0; i13 < i10; i13 += 2) {
                        ((SettableBeanProperty) objArr[i13]).y(obj2, objArr[i13 + 1]);
                    }
                }
            }
            return obj2;
        }
        return deserializationContext.L(m(), R(), jsonParser, "Throwable needs a default contructor, a single-String-arg constructor; or explicit @JsonCreator", new Object[0]);
    }

    public f<Object> p(m mVar) {
        if (getClass() != q.class) {
            return this;
        }
        return new q(this, mVar);
    }

    protected q(BeanDeserializer beanDeserializer, m mVar) {
        super((BeanDeserializerBase) beanDeserializer, mVar);
    }
}
