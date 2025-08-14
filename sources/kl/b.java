package kl;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import sk.m;

class b implements InvocationHandler {

    /* renamed from: a  reason: collision with root package name */
    private final Class f42446a;

    /* renamed from: b  reason: collision with root package name */
    private final Map f42447b;

    /* renamed from: c  reason: collision with root package name */
    private final m f42448c;

    /* renamed from: d  reason: collision with root package name */
    private final m f42449d;

    /* renamed from: e  reason: collision with root package name */
    private final List f42450e;

    public b(Class cls, Map map, m mVar, m mVar2, List list) {
        this.f42446a = cls;
        this.f42447b = map;
        this.f42448c = mVar;
        this.f42449d = mVar2;
        this.f42450e = list;
    }

    public Object invoke(Object obj, Method method, Object[] objArr) {
        return c.i(this.f42446a, this.f42447b, this.f42448c, this.f42449d, this.f42450e, obj, method, objArr);
    }
}
