package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.io.e;
import com.fasterxml.jackson.core.j;
import com.fasterxml.jackson.core.k;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.IOException;
import java.io.Serializable;

public class DefaultPrettyPrinter implements j, d<DefaultPrettyPrinter>, Serializable {

    /* renamed from: h  reason: collision with root package name */
    public static final e f9334h = new e(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected b f9335a;

    /* renamed from: b  reason: collision with root package name */
    protected b f9336b;

    /* renamed from: c  reason: collision with root package name */
    protected final k f9337c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f9338d;

    /* renamed from: e  reason: collision with root package name */
    protected transient int f9339e;

    /* renamed from: f  reason: collision with root package name */
    protected k f9340f;

    /* renamed from: g  reason: collision with root package name */
    protected String f9341g;

    public static class a extends c {

        /* renamed from: b  reason: collision with root package name */
        public static final a f9342b = new a();

        public void a(JsonGenerator jsonGenerator, int i10) throws IOException {
            jsonGenerator.q1(' ');
        }

        public boolean isInline() {
            return true;
        }
    }

    public interface b {
        void a(JsonGenerator jsonGenerator, int i10) throws IOException;

        boolean isInline();
    }

    public static class c implements b, Serializable {

        /* renamed from: a  reason: collision with root package name */
        public static final c f9343a = new c();

        public void a(JsonGenerator jsonGenerator, int i10) throws IOException {
        }

        public boolean isInline() {
            return true;
        }
    }

    public DefaultPrettyPrinter() {
        this((k) f9334h);
    }

    /* access modifiers changed from: protected */
    public DefaultPrettyPrinter _withSpaces(boolean z10) {
        if (this.f9338d == z10) {
            return this;
        }
        DefaultPrettyPrinter defaultPrettyPrinter = new DefaultPrettyPrinter(this);
        defaultPrettyPrinter.f9338d = z10;
        return defaultPrettyPrinter;
    }

    public void a(JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.q1('{');
        if (!this.f9336b.isInline()) {
            this.f9339e++;
        }
    }

    public void b(JsonGenerator jsonGenerator) throws IOException {
        k kVar = this.f9337c;
        if (kVar != null) {
            jsonGenerator.r1(kVar);
        }
    }

    public void c(JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.q1(this.f9340f.b());
        this.f9335a.a(jsonGenerator, this.f9339e);
    }

    public void d(JsonGenerator jsonGenerator) throws IOException {
        this.f9336b.a(jsonGenerator, this.f9339e);
    }

    public void e(JsonGenerator jsonGenerator) throws IOException {
        this.f9335a.a(jsonGenerator, this.f9339e);
    }

    public void f(JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.q1(this.f9340f.c());
        this.f9336b.a(jsonGenerator, this.f9339e);
    }

    public void g(JsonGenerator jsonGenerator, int i10) throws IOException {
        if (!this.f9335a.isInline()) {
            this.f9339e--;
        }
        if (i10 > 0) {
            this.f9335a.a(jsonGenerator, this.f9339e);
        } else {
            jsonGenerator.q1(' ');
        }
        jsonGenerator.q1(']');
    }

    public void h(JsonGenerator jsonGenerator) throws IOException {
        if (this.f9338d) {
            jsonGenerator.s1(this.f9341g);
        } else {
            jsonGenerator.q1(this.f9340f.d());
        }
    }

    public void j(JsonGenerator jsonGenerator, int i10) throws IOException {
        if (!this.f9336b.isInline()) {
            this.f9339e--;
        }
        if (i10 > 0) {
            this.f9336b.a(jsonGenerator, this.f9339e);
        } else {
            jsonGenerator.q1(' ');
        }
        jsonGenerator.q1('}');
    }

    public void k(JsonGenerator jsonGenerator) throws IOException {
        if (!this.f9335a.isInline()) {
            this.f9339e++;
        }
        jsonGenerator.q1('[');
    }

    /* renamed from: l */
    public DefaultPrettyPrinter i() {
        return new DefaultPrettyPrinter(this);
    }

    public DefaultPrettyPrinter m(k kVar) {
        this.f9340f = kVar;
        this.f9341g = StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + kVar.d() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
        return this;
    }

    public DefaultPrettyPrinter(k kVar) {
        this.f9335a = a.f9342b;
        this.f9336b = c.f9353f;
        this.f9338d = true;
        this.f9337c = kVar;
        m(j.J);
    }

    public DefaultPrettyPrinter(DefaultPrettyPrinter defaultPrettyPrinter) {
        this(defaultPrettyPrinter, defaultPrettyPrinter.f9337c);
    }

    public DefaultPrettyPrinter(DefaultPrettyPrinter defaultPrettyPrinter, k kVar) {
        this.f9335a = a.f9342b;
        this.f9336b = c.f9353f;
        this.f9338d = true;
        this.f9335a = defaultPrettyPrinter.f9335a;
        this.f9336b = defaultPrettyPrinter.f9336b;
        this.f9338d = defaultPrettyPrinter.f9338d;
        this.f9339e = defaultPrettyPrinter.f9339e;
        this.f9340f = defaultPrettyPrinter.f9340f;
        this.f9341g = defaultPrettyPrinter.f9341g;
        this.f9337c = kVar;
    }
}
