package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class ConfigOverrides implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected Map<Class<?>, Object> f9517a;

    /* renamed from: b  reason: collision with root package name */
    protected n.b f9518b;

    /* renamed from: c  reason: collision with root package name */
    protected JsonSetter.Value f9519c;

    /* renamed from: d  reason: collision with root package name */
    protected VisibilityChecker<?> f9520d;

    /* renamed from: e  reason: collision with root package name */
    protected Boolean f9521e;

    public ConfigOverrides() {
        this((Map<Class<?>, Object>) null, n.b.c(), JsonSetter.Value.b(), VisibilityChecker.Std.m(), (Boolean) null);
    }

    /* access modifiers changed from: protected */
    public Map<Class<?>, Object> _newMap() {
        return new HashMap();
    }

    public b a(Class<?> cls) {
        Map<Class<?>, Object> map = this.f9517a;
        if (map == null) {
            return null;
        }
        return (b) map.get(cls);
    }

    public n.b b() {
        return this.f9518b;
    }

    public Boolean c() {
        return this.f9521e;
    }

    public JsonSetter.Value d() {
        return this.f9519c;
    }

    public VisibilityChecker<?> e() {
        return this.f9520d;
    }

    protected ConfigOverrides(Map<Class<?>, Object> map, n.b bVar, JsonSetter.Value value, VisibilityChecker<?> visibilityChecker, Boolean bool) {
        this.f9517a = map;
        this.f9518b = bVar;
        this.f9519c = value;
        this.f9520d = visibilityChecker;
        this.f9521e = bool;
    }
}
