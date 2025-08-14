package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.introspect.k;
import com.fasterxml.jackson.databind.jsontype.e;
import com.fasterxml.jackson.databind.o;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.StdDateFormat;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Locale;
import java.util.TimeZone;

public final class BaseSettings implements Serializable {

    /* renamed from: j  reason: collision with root package name */
    private static final TimeZone f9507j = TimeZone.getTimeZone("UTC");
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final k f9508a;

    /* renamed from: b  reason: collision with root package name */
    protected final AnnotationIntrospector f9509b;

    /* renamed from: c  reason: collision with root package name */
    protected final o f9510c;

    /* renamed from: d  reason: collision with root package name */
    protected final TypeFactory f9511d;

    /* renamed from: e  reason: collision with root package name */
    protected final e<?> f9512e;

    /* renamed from: f  reason: collision with root package name */
    protected final DateFormat f9513f;

    /* renamed from: g  reason: collision with root package name */
    protected final Locale f9514g;

    /* renamed from: h  reason: collision with root package name */
    protected final TimeZone f9515h;

    /* renamed from: i  reason: collision with root package name */
    protected final Base64Variant f9516i;

    public BaseSettings(k kVar, AnnotationIntrospector annotationIntrospector, o oVar, TypeFactory typeFactory, e<?> eVar, DateFormat dateFormat, d dVar, Locale locale, TimeZone timeZone, Base64Variant base64Variant) {
        this.f9508a = kVar;
        this.f9509b = annotationIntrospector;
        this.f9510c = oVar;
        this.f9511d = typeFactory;
        this.f9512e = eVar;
        this.f9513f = dateFormat;
        this.f9514g = locale;
        this.f9515h = timeZone;
        this.f9516i = base64Variant;
    }

    private DateFormat _force(DateFormat dateFormat, TimeZone timeZone) {
        if (dateFormat instanceof StdDateFormat) {
            return ((StdDateFormat) dateFormat).m(timeZone);
        }
        DateFormat dateFormat2 = (DateFormat) dateFormat.clone();
        dateFormat2.setTimeZone(timeZone);
        return dateFormat2;
    }

    public AnnotationIntrospector a() {
        return this.f9509b;
    }

    public Base64Variant b() {
        return this.f9516i;
    }

    public k c() {
        return this.f9508a;
    }

    public DateFormat d() {
        return this.f9513f;
    }

    public d e() {
        return null;
    }

    public Locale f() {
        return this.f9514g;
    }

    public o g() {
        return this.f9510c;
    }

    public TimeZone h() {
        TimeZone timeZone = this.f9515h;
        if (timeZone == null) {
            return f9507j;
        }
        return timeZone;
    }

    public TypeFactory i() {
        return this.f9511d;
    }

    public e<?> j() {
        return this.f9512e;
    }

    public BaseSettings k(k kVar) {
        if (this.f9508a == kVar) {
            return this;
        }
        return new BaseSettings(kVar, this.f9509b, this.f9510c, this.f9511d, this.f9512e, this.f9513f, (d) null, this.f9514g, this.f9515h, this.f9516i);
    }
}
