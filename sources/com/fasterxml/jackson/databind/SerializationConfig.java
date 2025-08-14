package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.j;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.fasterxml.jackson.core.util.d;
import com.fasterxml.jackson.databind.cfg.BaseSettings;
import com.fasterxml.jackson.databind.cfg.ConfigOverrides;
import com.fasterxml.jackson.databind.cfg.MapperConfigBase;
import com.fasterxml.jackson.databind.cfg.e;
import com.fasterxml.jackson.databind.introspect.p;
import com.fasterxml.jackson.databind.jsontype.b;
import com.fasterxml.jackson.databind.ser.g;
import com.fasterxml.jackson.databind.util.o;

public final class SerializationConfig extends MapperConfigBase<q, SerializationConfig> {
    private static final long serialVersionUID = 1;

    /* renamed from: v  reason: collision with root package name */
    protected static final j f9479v = new DefaultPrettyPrinter();

    /* renamed from: o  reason: collision with root package name */
    protected final g f9480o;

    /* renamed from: p  reason: collision with root package name */
    protected final j f9481p;

    /* renamed from: q  reason: collision with root package name */
    protected final int f9482q;

    /* renamed from: r  reason: collision with root package name */
    protected final int f9483r;

    /* renamed from: s  reason: collision with root package name */
    protected final int f9484s;

    /* renamed from: t  reason: collision with root package name */
    protected final int f9485t;

    /* renamed from: u  reason: collision with root package name */
    protected final int f9486u;

    public SerializationConfig(BaseSettings baseSettings, b bVar, p pVar, o oVar, ConfigOverrides configOverrides) {
        super(baseSettings, bVar, pVar, oVar, configOverrides);
        this.f9482q = e.c(q.class);
        this.f9480o = null;
        this.f9481p = f9479v;
        this.f9483r = 0;
        this.f9484s = 0;
        this.f9485t = 0;
        this.f9486u = 0;
    }

    public j U() {
        j jVar = this.f9481p;
        if (jVar instanceof d) {
            return (j) ((d) jVar).i();
        }
        return jVar;
    }

    public g V() {
        return this.f9480o;
    }

    public void W(JsonGenerator jsonGenerator) {
        j U;
        if (q.INDENT_OUTPUT.enabledIn(this.f9482q) && jsonGenerator.D() == null && (U = U()) != null) {
            jsonGenerator.Y(U);
        }
        boolean enabledIn = q.WRITE_BIGDECIMAL_AS_PLAIN.enabledIn(this.f9482q);
        int i10 = this.f9484s;
        if (i10 != 0 || enabledIn) {
            int i11 = this.f9483r;
            if (enabledIn) {
                int mask = JsonGenerator.b.WRITE_BIGDECIMAL_AS_PLAIN.getMask();
                i11 |= mask;
                i10 |= mask;
            }
            jsonGenerator.L(i11, i10);
        }
        int i12 = this.f9486u;
        if (i12 != 0) {
            jsonGenerator.E(this.f9485t, i12);
        }
    }

    public <T extends b> T X(JavaType javaType) {
        return i().e(this, javaType, this);
    }

    public final boolean Y(q qVar) {
        return (qVar.getMask() & this.f9482q) != 0;
    }

    public SerializationConfig Z(q qVar) {
        int i10 = this.f9482q & (~qVar.getMask());
        if (i10 == this.f9482q) {
            return this;
        }
        return new SerializationConfig(this, this.f9557a, i10, this.f9483r, this.f9484s, this.f9485t, this.f9486u);
    }

    /* access modifiers changed from: protected */
    public final SerializationConfig _withBase(BaseSettings baseSettings) {
        return this.f9558b == baseSettings ? this : new SerializationConfig(this, baseSettings);
    }

    /* access modifiers changed from: protected */
    public final SerializationConfig _withMapperFeatures(int i10) {
        return new SerializationConfig(this, i10, this.f9482q, this.f9483r, this.f9484s, this.f9485t, this.f9486u);
    }

    private SerializationConfig(SerializationConfig serializationConfig, int i10, int i11, int i12, int i13, int i14, int i15) {
        super(serializationConfig, i10);
        this.f9482q = i11;
        this.f9480o = serializationConfig.f9480o;
        this.f9481p = serializationConfig.f9481p;
        this.f9483r = i12;
        this.f9484s = i13;
        this.f9485t = i14;
        this.f9486u = i15;
    }

    private SerializationConfig(SerializationConfig serializationConfig, BaseSettings baseSettings) {
        super(serializationConfig, baseSettings);
        this.f9482q = serializationConfig.f9482q;
        this.f9480o = serializationConfig.f9480o;
        this.f9481p = serializationConfig.f9481p;
        this.f9483r = serializationConfig.f9483r;
        this.f9484s = serializationConfig.f9484s;
        this.f9485t = serializationConfig.f9485t;
        this.f9486u = serializationConfig.f9486u;
    }
}
