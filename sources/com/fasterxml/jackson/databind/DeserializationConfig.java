package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.cfg.BaseSettings;
import com.fasterxml.jackson.databind.cfg.ConfigOverrides;
import com.fasterxml.jackson.databind.cfg.MapperConfigBase;
import com.fasterxml.jackson.databind.deser.e;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.p;
import com.fasterxml.jackson.databind.jsontype.a;
import com.fasterxml.jackson.databind.jsontype.b;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.util.l;
import com.fasterxml.jackson.databind.util.o;
import java.util.Collection;

public final class DeserializationConfig extends MapperConfigBase<d, DeserializationConfig> {
    private static final long serialVersionUID = 2;

    /* renamed from: o  reason: collision with root package name */
    protected final l<e> f9389o;

    /* renamed from: p  reason: collision with root package name */
    protected final JsonNodeFactory f9390p;

    /* renamed from: q  reason: collision with root package name */
    protected final int f9391q;

    /* renamed from: r  reason: collision with root package name */
    protected final int f9392r;

    /* renamed from: s  reason: collision with root package name */
    protected final int f9393s;

    /* renamed from: t  reason: collision with root package name */
    protected final int f9394t;

    /* renamed from: u  reason: collision with root package name */
    protected final int f9395u;

    public DeserializationConfig(BaseSettings baseSettings, b bVar, p pVar, o oVar, ConfigOverrides configOverrides) {
        super(baseSettings, bVar, pVar, oVar, configOverrides);
        this.f9391q = com.fasterxml.jackson.databind.cfg.e.c(d.class);
        this.f9390p = JsonNodeFactory.f10206d;
        this.f9389o = null;
        this.f9392r = 0;
        this.f9393s = 0;
        this.f9394t = 0;
        this.f9395u = 0;
    }

    public c U(JavaType javaType) throws JsonMappingException {
        AnnotatedClass u10 = A(javaType.p()).u();
        com.fasterxml.jackson.databind.jsontype.e<?> V = g().V(this, u10, javaType);
        Collection<a> collection = null;
        if (V == null) {
            V = s(javaType);
            if (V == null) {
                return null;
            }
        } else {
            collection = Q().c(this, u10);
        }
        return V.b(this, javaType, collection);
    }

    public final int V() {
        return this.f9391q;
    }

    public final JsonNodeFactory W() {
        return this.f9390p;
    }

    public l<e> X() {
        return this.f9389o;
    }

    public void Y(JsonParser jsonParser) {
        int i10 = this.f9393s;
        if (i10 != 0) {
            jsonParser.w1(this.f9392r, i10);
        }
        int i11 = this.f9395u;
        if (i11 != 0) {
            jsonParser.v1(this.f9394t, i11);
        }
    }

    public <T extends b> T Z(JavaType javaType) {
        return i().c(this, javaType, this);
    }

    public <T extends b> T a0(JavaType javaType) {
        return i().d(this, javaType, this);
    }

    public <T extends b> T b0(JavaType javaType) {
        return i().b(this, javaType, this);
    }

    public final boolean c0(d dVar) {
        return (dVar.getMask() & this.f9391q) != 0;
    }

    public boolean d0() {
        n nVar = this.f9531g;
        if (nVar != null) {
            return !nVar.h();
        }
        return c0(d.UNWRAP_ROOT_VALUE);
    }

    /* access modifiers changed from: protected */
    public final DeserializationConfig _withBase(BaseSettings baseSettings) {
        return this.f9558b == baseSettings ? this : new DeserializationConfig(this, baseSettings);
    }

    /* access modifiers changed from: protected */
    public final DeserializationConfig _withMapperFeatures(int i10) {
        return new DeserializationConfig(this, i10, this.f9391q, this.f9392r, this.f9393s, this.f9394t, this.f9395u);
    }

    private DeserializationConfig(DeserializationConfig deserializationConfig, int i10, int i11, int i12, int i13, int i14, int i15) {
        super(deserializationConfig, i10);
        this.f9391q = i11;
        this.f9390p = deserializationConfig.f9390p;
        this.f9389o = deserializationConfig.f9389o;
        this.f9392r = i12;
        this.f9393s = i13;
        this.f9394t = i14;
        this.f9395u = i15;
    }

    private DeserializationConfig(DeserializationConfig deserializationConfig, BaseSettings baseSettings) {
        super(deserializationConfig, baseSettings);
        this.f9391q = deserializationConfig.f9391q;
        this.f9390p = deserializationConfig.f9390p;
        this.f9389o = deserializationConfig.f9389o;
        this.f9392r = deserializationConfig.f9392r;
        this.f9393s = deserializationConfig.f9393s;
        this.f9394t = deserializationConfig.f9394t;
        this.f9395u = deserializationConfig.f9395u;
    }
}
