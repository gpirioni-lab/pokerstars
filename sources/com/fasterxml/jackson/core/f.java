package com.fasterxml.jackson.core;

import java.io.IOException;

public class f extends IOException {
    static final long serialVersionUID = 123;

    /* renamed from: a  reason: collision with root package name */
    protected JsonLocation f9080a;

    protected f(String str, JsonLocation jsonLocation, Throwable th2) {
        super(str);
        if (th2 != null) {
            initCause(th2);
        }
        this.f9080a = jsonLocation;
    }

    public JsonLocation a() {
        return this.f9080a;
    }

    /* access modifiers changed from: protected */
    public String b() {
        return null;
    }

    public String c() {
        return super.getMessage();
    }

    public Object d() {
        return null;
    }

    public String getMessage() {
        String message = super.getMessage();
        if (message == null) {
            message = "N/A";
        }
        JsonLocation a10 = a();
        String b10 = b();
        if (a10 == null && b10 == null) {
            return message;
        }
        StringBuilder sb2 = new StringBuilder(100);
        sb2.append(message);
        if (b10 != null) {
            sb2.append(b10);
        }
        if (a10 != null) {
            sb2.append(10);
            sb2.append(" at ");
            sb2.append(a10.toString());
        }
        return sb2.toString();
    }

    public String toString() {
        return getClass().getName() + ": " + getMessage();
    }

    protected f(String str) {
        super(str);
    }

    protected f(String str, JsonLocation jsonLocation) {
        this(str, jsonLocation, (Throwable) null);
    }

    protected f(String str, Throwable th2) {
        this(str, (JsonLocation) null, th2);
    }
}
