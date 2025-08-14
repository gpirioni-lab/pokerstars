package com.fasterxml.jackson.databind.introspect;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

public final class f implements Iterable<e> {

    /* renamed from: a  reason: collision with root package name */
    protected Map<m, e> f10096a;

    public f() {
    }

    public f(Map<m, e> map) {
        this.f10096a = map;
    }

    public e b(String str, Class<?>[] clsArr) {
        Map<m, e> map = this.f10096a;
        if (map == null) {
            return null;
        }
        return map.get(new m(str, clsArr));
    }

    public Iterator<e> iterator() {
        Map<m, e> map = this.f10096a;
        if (map == null) {
            return Collections.emptyIterator();
        }
        return map.values().iterator();
    }
}
