package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.DatabindContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.e;
import com.fasterxml.jackson.databind.jsontype.a;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

public class TypeNameIdResolver extends f {

    /* renamed from: c  reason: collision with root package name */
    protected final e<?> f10152c;

    /* renamed from: d  reason: collision with root package name */
    protected final Map<String, String> f10153d;

    /* renamed from: e  reason: collision with root package name */
    protected final Map<String, JavaType> f10154e;

    protected TypeNameIdResolver(e<?> eVar, JavaType javaType, Map<String, String> map, Map<String, JavaType> map2) {
        super(javaType, eVar.y());
        this.f10152c = eVar;
        this.f10153d = map;
        this.f10154e = map2;
    }

    protected static String _defaultTypeId(Class<?> cls) {
        String name = cls.getName();
        int lastIndexOf = name.lastIndexOf(46);
        if (lastIndexOf < 0) {
            return name;
        }
        return name.substring(lastIndexOf + 1);
    }

    public static TypeNameIdResolver g(e<?> eVar, JavaType javaType, Collection<a> collection, boolean z10, boolean z11) {
        Map map;
        String str;
        JavaType javaType2;
        if (z10 != z11) {
            HashMap hashMap = null;
            if (z10) {
                map = new HashMap();
            } else {
                map = null;
            }
            if (z11) {
                hashMap = new HashMap();
                map = new TreeMap();
            }
            if (collection != null) {
                for (a next : collection) {
                    Class<?> b10 = next.b();
                    if (next.c()) {
                        str = next.a();
                    } else {
                        str = _defaultTypeId(b10);
                    }
                    if (z10) {
                        map.put(b10.getName(), str);
                    }
                    if (z11 && ((javaType2 = (JavaType) hashMap.get(str)) == null || !b10.isAssignableFrom(javaType2.p()))) {
                        hashMap.put(str, eVar.f(b10));
                    }
                }
            }
            return new TypeNameIdResolver(eVar, javaType, map, hashMap);
        }
        throw new IllegalArgumentException();
    }

    /* access modifiers changed from: protected */
    public JavaType _typeFromId(String str) {
        return this.f10154e.get(str);
    }

    public String a(Object obj) {
        return h(obj.getClass());
    }

    public String b() {
        return new TreeSet(this.f10154e.keySet()).toString();
    }

    public JavaType d(DatabindContext databindContext, String str) {
        return _typeFromId(str);
    }

    public String e(Object obj, Class<?> cls) {
        if (obj == null) {
            return h(cls);
        }
        return a(obj);
    }

    /* access modifiers changed from: protected */
    public String h(Class<?> cls) {
        String str;
        if (cls == null) {
            return null;
        }
        Class<?> p10 = this.f10169a.j(cls).p();
        String name = p10.getName();
        synchronized (this.f10153d) {
            str = this.f10153d.get(name);
            if (str == null) {
                if (this.f10152c.B()) {
                    str = this.f10152c.g().U(this.f10152c.A(p10).u());
                }
                if (str == null) {
                    str = _defaultTypeId(p10);
                }
                this.f10153d.put(name, str);
            }
        }
        return str;
    }

    public String toString() {
        return String.format("[%s; id-to-type=%s]", new Object[]{getClass().getName(), this.f10154e});
    }
}
