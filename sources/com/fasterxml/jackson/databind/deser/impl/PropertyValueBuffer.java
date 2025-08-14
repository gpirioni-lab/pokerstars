package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.deser.SettableAnyProperty;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.impl.q;
import java.io.IOException;
import java.util.BitSet;

public class PropertyValueBuffer {

    /* renamed from: a  reason: collision with root package name */
    protected final JsonParser f9718a;

    /* renamed from: b  reason: collision with root package name */
    protected final DeserializationContext f9719b;

    /* renamed from: c  reason: collision with root package name */
    protected final l f9720c;

    /* renamed from: d  reason: collision with root package name */
    protected final Object[] f9721d;

    /* renamed from: e  reason: collision with root package name */
    protected int f9722e;

    /* renamed from: f  reason: collision with root package name */
    protected int f9723f;

    /* renamed from: g  reason: collision with root package name */
    protected final BitSet f9724g;

    /* renamed from: h  reason: collision with root package name */
    protected q f9725h;

    /* renamed from: i  reason: collision with root package name */
    protected Object f9726i;

    public PropertyValueBuffer(JsonParser jsonParser, DeserializationContext deserializationContext, int i10, l lVar) {
        this.f9718a = jsonParser;
        this.f9719b = deserializationContext;
        this.f9722e = i10;
        this.f9720c = lVar;
        this.f9721d = new Object[i10];
        if (i10 < 32) {
            this.f9724g = null;
        } else {
            this.f9724g = new BitSet();
        }
    }

    /* access modifiers changed from: protected */
    public Object _findMissing(SettableBeanProperty settableBeanProperty) throws JsonMappingException {
        if (settableBeanProperty.o() != null) {
            return this.f9719b.t(settableBeanProperty.o(), settableBeanProperty, (Object) null);
        }
        if (settableBeanProperty.e()) {
            this.f9719b.i0(settableBeanProperty, "Missing required creator property '%s' (index %d)", settableBeanProperty.getName(), Integer.valueOf(settableBeanProperty.m()));
        }
        if (this.f9719b.Z(d.FAIL_ON_MISSING_CREATOR_PROPERTIES)) {
            this.f9719b.i0(settableBeanProperty, "Missing creator property '%s' (index %d); `DeserializationFeature.FAIL_ON_MISSING_CREATOR_PROPERTIES` enabled", settableBeanProperty.getName(), Integer.valueOf(settableBeanProperty.m()));
        }
        return settableBeanProperty.r().b(this.f9719b);
    }

    public boolean a(SettableBeanProperty settableBeanProperty, Object obj) {
        int m10 = settableBeanProperty.m();
        this.f9721d[m10] = obj;
        BitSet bitSet = this.f9724g;
        if (bitSet == null) {
            int i10 = this.f9723f;
            int i11 = (1 << m10) | i10;
            if (i10 != i11) {
                this.f9723f = i11;
                int i12 = this.f9722e - 1;
                this.f9722e = i12;
                if (i12 <= 0) {
                    if (this.f9720c == null || this.f9726i != null) {
                        return true;
                    }
                    return false;
                }
            }
        } else if (!bitSet.get(m10)) {
            this.f9724g.set(m10);
            this.f9722e--;
        }
        return false;
    }

    public void b(SettableAnyProperty settableAnyProperty, String str, Object obj) {
        this.f9725h = new q.a(this.f9725h, obj, settableAnyProperty, str);
    }

    public void c(Object obj, Object obj2) {
        this.f9725h = new q.b(this.f9725h, obj2, obj);
    }

    public void d(SettableBeanProperty settableBeanProperty, Object obj) {
        this.f9725h = new q.c(this.f9725h, obj, settableBeanProperty);
    }

    /* access modifiers changed from: protected */
    public q e() {
        return this.f9725h;
    }

    public Object[] f(SettableBeanProperty[] settableBeanPropertyArr) throws JsonMappingException {
        if (this.f9722e > 0) {
            if (this.f9724g != null) {
                int length = this.f9721d.length;
                int i10 = 0;
                while (true) {
                    int nextClearBit = this.f9724g.nextClearBit(i10);
                    if (nextClearBit >= length) {
                        break;
                    }
                    this.f9721d[nextClearBit] = _findMissing(settableBeanPropertyArr[nextClearBit]);
                    i10 = nextClearBit + 1;
                }
            } else {
                int i11 = this.f9723f;
                int length2 = this.f9721d.length;
                int i12 = 0;
                while (i12 < length2) {
                    if ((i11 & 1) == 0) {
                        this.f9721d[i12] = _findMissing(settableBeanPropertyArr[i12]);
                    }
                    i12++;
                    i11 >>= 1;
                }
            }
        }
        if (this.f9719b.Z(d.FAIL_ON_NULL_CREATOR_PROPERTIES)) {
            for (int i13 = 0; i13 < settableBeanPropertyArr.length; i13++) {
                if (this.f9721d[i13] == null) {
                    SettableBeanProperty settableBeanProperty = settableBeanPropertyArr[i13];
                    this.f9719b.j0(settableBeanProperty.getType(), "Null value for creator property '%s' (index %d); `DeserializationFeature.FAIL_ON_NULL_FOR_CREATOR_PARAMETERS` enabled", settableBeanProperty.getName(), Integer.valueOf(settableBeanPropertyArr[i13].m()));
                }
            }
        }
        return this.f9721d;
    }

    public Object g(DeserializationContext deserializationContext, Object obj) throws IOException {
        l lVar = this.f9720c;
        if (lVar != null) {
            Object obj2 = this.f9726i;
            if (obj2 != null) {
                deserializationContext.w(obj2, lVar.f9757c, lVar.f9758d).b(obj);
                SettableBeanProperty settableBeanProperty = this.f9720c.f9760f;
                if (settableBeanProperty != null) {
                    return settableBeanProperty.z(obj, this.f9726i);
                }
            } else {
                deserializationContext.n0(lVar, obj);
            }
        }
        return obj;
    }

    public boolean h(String str) throws IOException {
        l lVar = this.f9720c;
        if (lVar == null || !str.equals(lVar.f9756b.c())) {
            return false;
        }
        this.f9726i = this.f9720c.f(this.f9718a, this.f9719b);
        return true;
    }
}
