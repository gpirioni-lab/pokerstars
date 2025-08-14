package com.fasterxml.jackson.annotation;

import com.fasterxml.jackson.annotation.d0;
import java.util.HashMap;
import java.util.Map;

public class k0 implements h0 {

    /* renamed from: a  reason: collision with root package name */
    protected Map<d0.a, Object> f9005a;

    public void a(d0.a aVar, Object obj) {
        Map<d0.a, Object> map = this.f9005a;
        if (map == null) {
            this.f9005a = new HashMap();
        } else if (map.containsKey(aVar)) {
            throw new IllegalStateException("Already had POJO for id (" + aVar.f9002c.getClass().getName() + ") [" + aVar + "]");
        }
        this.f9005a.put(aVar, obj);
    }

    public boolean b(h0 h0Var) {
        return h0Var.getClass() == getClass();
    }

    public Object c(d0.a aVar) {
        Map<d0.a, Object> map = this.f9005a;
        if (map == null) {
            return null;
        }
        return map.get(aVar);
    }

    public h0 d(Object obj) {
        return new k0();
    }
}
