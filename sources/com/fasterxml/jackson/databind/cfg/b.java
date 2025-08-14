package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.n;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    protected JsonFormat.Value f9536a;

    /* renamed from: b  reason: collision with root package name */
    protected n.b f9537b;

    /* renamed from: c  reason: collision with root package name */
    protected n.b f9538c;

    /* renamed from: d  reason: collision with root package name */
    protected JsonIgnoreProperties.Value f9539d;

    /* renamed from: e  reason: collision with root package name */
    protected JsonSetter.Value f9540e;

    /* renamed from: f  reason: collision with root package name */
    protected JsonAutoDetect.Value f9541f;

    /* renamed from: g  reason: collision with root package name */
    protected Boolean f9542g;

    /* renamed from: h  reason: collision with root package name */
    protected Boolean f9543h;

    static final class a extends b {

        /* renamed from: i  reason: collision with root package name */
        static final a f9544i = new a();

        private a() {
        }
    }

    protected b() {
    }

    public static b a() {
        return a.f9544i;
    }

    public JsonFormat.Value b() {
        return this.f9536a;
    }

    public JsonIgnoreProperties.Value c() {
        return this.f9539d;
    }

    public n.b d() {
        return this.f9537b;
    }

    public n.b e() {
        return this.f9538c;
    }

    public Boolean f() {
        return this.f9542g;
    }

    public Boolean g() {
        return this.f9543h;
    }

    public JsonSetter.Value h() {
        return this.f9540e;
    }

    public JsonAutoDetect.Value i() {
        return this.f9541f;
    }
}
