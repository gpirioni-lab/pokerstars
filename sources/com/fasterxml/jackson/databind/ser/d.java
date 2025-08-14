package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.j;
import java.util.Collections;
import java.util.List;

public class d {

    /* renamed from: i  reason: collision with root package name */
    private static final BeanPropertyWriter[] f10289i = new BeanPropertyWriter[0];

    /* renamed from: a  reason: collision with root package name */
    protected final b f10290a;

    /* renamed from: b  reason: collision with root package name */
    protected SerializationConfig f10291b;

    /* renamed from: c  reason: collision with root package name */
    protected List<BeanPropertyWriter> f10292c = Collections.emptyList();

    /* renamed from: d  reason: collision with root package name */
    protected BeanPropertyWriter[] f10293d;

    /* renamed from: e  reason: collision with root package name */
    protected a f10294e;

    /* renamed from: f  reason: collision with root package name */
    protected Object f10295f;

    /* renamed from: g  reason: collision with root package name */
    protected com.fasterxml.jackson.databind.introspect.d f10296g;

    /* renamed from: h  reason: collision with root package name */
    protected com.fasterxml.jackson.databind.ser.impl.d f10297h;

    public d(b bVar) {
        this.f10290a = bVar;
    }

    public h<?> a() {
        BeanPropertyWriter[] beanPropertyWriterArr;
        List<BeanPropertyWriter> list = this.f10292c;
        if (list != null && !list.isEmpty()) {
            List<BeanPropertyWriter> list2 = this.f10292c;
            beanPropertyWriterArr = (BeanPropertyWriter[]) list2.toArray(new BeanPropertyWriter[list2.size()]);
            if (this.f10291b.C(j.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                for (BeanPropertyWriter j10 : beanPropertyWriterArr) {
                    j10.j(this.f10291b);
                }
            }
        } else if (this.f10294e == null && this.f10297h == null) {
            return null;
        } else {
            beanPropertyWriterArr = f10289i;
        }
        BeanPropertyWriter[] beanPropertyWriterArr2 = this.f10293d;
        if (beanPropertyWriterArr2 == null || beanPropertyWriterArr2.length == this.f10292c.size()) {
            a aVar = this.f10294e;
            if (aVar != null) {
                aVar.a(this.f10291b);
            }
            if (this.f10296g != null && this.f10291b.C(j.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                this.f10296g.i(this.f10291b.C(j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            }
            return new c(this.f10290a.z(), this, beanPropertyWriterArr, this.f10293d);
        }
        throw new IllegalStateException(String.format("Mismatch between `properties` size (%d), `filteredProperties` (%s): should have as many (or `null` for latter)", new Object[]{Integer.valueOf(this.f10292c.size()), Integer.valueOf(this.f10293d.length)}));
    }

    public c b() {
        return c.C(this.f10290a.z());
    }

    public a c() {
        return this.f10294e;
    }

    public b d() {
        return this.f10290a;
    }

    public Object e() {
        return this.f10295f;
    }

    public com.fasterxml.jackson.databind.ser.impl.d f() {
        return this.f10297h;
    }

    public List<BeanPropertyWriter> g() {
        return this.f10292c;
    }

    public com.fasterxml.jackson.databind.introspect.d h() {
        return this.f10296g;
    }

    public void i(a aVar) {
        this.f10294e = aVar;
    }

    /* access modifiers changed from: protected */
    public void j(SerializationConfig serializationConfig) {
        this.f10291b = serializationConfig;
    }

    public void k(Object obj) {
        this.f10295f = obj;
    }

    public void l(BeanPropertyWriter[] beanPropertyWriterArr) {
        if (beanPropertyWriterArr == null || beanPropertyWriterArr.length == this.f10292c.size()) {
            this.f10293d = beanPropertyWriterArr;
        } else {
            throw new IllegalArgumentException(String.format("Trying to set %d filtered properties; must match length of non-filtered `properties` (%d)", new Object[]{Integer.valueOf(beanPropertyWriterArr.length), Integer.valueOf(this.f10292c.size())}));
        }
    }

    public void m(com.fasterxml.jackson.databind.ser.impl.d dVar) {
        this.f10297h = dVar;
    }

    public void n(List<BeanPropertyWriter> list) {
        this.f10292c = list;
    }

    public void o(com.fasterxml.jackson.databind.introspect.d dVar) {
        if (this.f10296g == null) {
            this.f10296g = dVar;
            return;
        }
        throw new IllegalArgumentException("Multiple type ids specified with " + this.f10296g + " and " + dVar);
    }
}
