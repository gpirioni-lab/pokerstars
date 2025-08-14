package com.fasterxml.jackson.databind.cfg;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public abstract class ContextAttributes {
    public static ContextAttributes b() {
        return Impl.b();
    }

    public abstract Object a(Object obj);

    public abstract ContextAttributes c(Object obj, Object obj2);

    public static class Impl extends ContextAttributes implements Serializable {

        /* renamed from: c  reason: collision with root package name */
        protected static final Impl f9522c = new Impl(Collections.emptyMap());

        /* renamed from: d  reason: collision with root package name */
        protected static final Object f9523d = new Object();
        private static final long serialVersionUID = 1;

        /* renamed from: a  reason: collision with root package name */
        protected final Map<?, ?> f9524a;

        /* renamed from: b  reason: collision with root package name */
        protected transient Map<Object, Object> f9525b;

        protected Impl(Map<?, ?> map) {
            this.f9524a = map;
            this.f9525b = null;
        }

        private Map<Object, Object> _copy(Map<?, ?> map) {
            return new HashMap(map);
        }

        public static ContextAttributes b() {
            return f9522c;
        }

        public Object a(Object obj) {
            Object obj2;
            Map<Object, Object> map = this.f9525b;
            if (map == null || (obj2 = map.get(obj)) == null) {
                return this.f9524a.get(obj);
            }
            if (obj2 == f9523d) {
                return null;
            }
            return obj2;
        }

        public ContextAttributes c(Object obj, Object obj2) {
            if (obj2 == null) {
                if (this.f9524a.containsKey(obj)) {
                    obj2 = f9523d;
                } else {
                    Map<Object, Object> map = this.f9525b;
                    if (map != null && map.containsKey(obj)) {
                        this.f9525b.remove(obj);
                    }
                    return this;
                }
            }
            Map<Object, Object> map2 = this.f9525b;
            if (map2 == null) {
                return d(obj, obj2);
            }
            map2.put(obj, obj2);
            return this;
        }

        /* access modifiers changed from: protected */
        public ContextAttributes d(Object obj, Object obj2) {
            HashMap hashMap = new HashMap();
            if (obj2 == null) {
                obj2 = f9523d;
            }
            hashMap.put(obj, obj2);
            return new Impl(this.f9524a, hashMap);
        }

        protected Impl(Map<?, ?> map, Map<Object, Object> map2) {
            this.f9524a = map;
            this.f9525b = map2;
        }
    }
}
