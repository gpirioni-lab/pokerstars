package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.ser.b;
import com.fasterxml.jackson.databind.ser.g;
import com.fasterxml.jackson.databind.ser.h;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class SimpleFilterProvider extends g implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final Map<String, h> f10316a;

    /* renamed from: b  reason: collision with root package name */
    protected h f10317b;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f10318c;

    public SimpleFilterProvider() {
        this(new HashMap());
    }

    private static final Map<String, h> _convert(Map<String, ?> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : map.entrySet()) {
            Object value = next.getValue();
            if (value instanceof h) {
                hashMap.put(next.getKey(), (h) value);
            } else if (value instanceof b) {
                hashMap.put(next.getKey(), _convert((b) value));
            } else {
                throw new IllegalArgumentException("Unrecognized filter type (" + value.getClass().getName() + ")");
            }
        }
        return hashMap;
    }

    public h a(Object obj, Object obj2) {
        h hVar = this.f10316a.get(obj);
        if (hVar != null || (hVar = this.f10317b) != null || !this.f10318c) {
            return hVar;
        }
        throw new IllegalArgumentException("No filter configured with id '" + obj + "' (type " + obj.getClass().getName() + ")");
    }

    public SimpleFilterProvider(Map<String, ?> map) {
        this.f10318c = true;
        for (Object obj : map.values()) {
            if (!(obj instanceof h)) {
                this.f10316a = _convert(map);
                return;
            }
        }
        this.f10316a = map;
    }

    private static final h _convert(b bVar) {
        return h.c(bVar);
    }
}
