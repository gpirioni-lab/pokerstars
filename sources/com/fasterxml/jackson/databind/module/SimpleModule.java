package com.fasterxml.jackson.databind.module;

import com.fasterxml.jackson.core.n;
import com.fasterxml.jackson.databind.deser.a;
import com.fasterxml.jackson.databind.l;
import com.fasterxml.jackson.databind.o;
import com.fasterxml.jackson.databind.ser.e;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashSet;

public class SimpleModule extends l implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final String f10185a;

    /* renamed from: b  reason: collision with root package name */
    protected final n f10186b;

    /* renamed from: c  reason: collision with root package name */
    protected SimpleSerializers f10187c = null;

    /* renamed from: d  reason: collision with root package name */
    protected SimpleDeserializers f10188d = null;

    /* renamed from: e  reason: collision with root package name */
    protected SimpleSerializers f10189e = null;

    /* renamed from: f  reason: collision with root package name */
    protected a f10190f = null;

    /* renamed from: g  reason: collision with root package name */
    protected e f10191g = null;

    /* renamed from: h  reason: collision with root package name */
    protected HashMap<Class<?>, Class<?>> f10192h = null;

    /* renamed from: i  reason: collision with root package name */
    protected LinkedHashSet<com.fasterxml.jackson.databind.jsontype.a> f10193i = null;

    /* renamed from: j  reason: collision with root package name */
    protected o f10194j = null;

    public SimpleModule() {
        String str;
        if (getClass() == SimpleModule.class) {
            str = "SimpleModule-" + System.identityHashCode(this);
        } else {
            str = getClass().getName();
        }
        this.f10185a = str;
        this.f10186b = n.d();
    }

    /* access modifiers changed from: protected */
    public void _checkNotNull(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(String.format("Cannot pass `null` as %s", new Object[]{str}));
        }
    }
}
