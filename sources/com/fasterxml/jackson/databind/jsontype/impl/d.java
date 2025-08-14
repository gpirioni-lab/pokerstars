package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.x;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.j;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.jsontype.e;
import java.util.Collection;

public class d implements e<d> {

    /* renamed from: a  reason: collision with root package name */
    protected x.b f10158a;

    /* renamed from: b  reason: collision with root package name */
    protected x.a f10159b;

    /* renamed from: c  reason: collision with root package name */
    protected String f10160c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f10161d = false;

    /* renamed from: e  reason: collision with root package name */
    protected Class<?> f10162e;

    /* renamed from: f  reason: collision with root package name */
    protected com.fasterxml.jackson.databind.jsontype.d f10163f;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10164a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f10165b;

        /* JADX WARNING: Can't wrap try/catch for region: R(20:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|21|22|23|24|25|26|27|28|(3:29|30|32)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(25:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|(2:17|18)|19|21|22|23|24|25|26|27|28|29|30|32) */
        /* JADX WARNING: Can't wrap try/catch for region: R(26:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|21|22|23|24|25|26|27|28|29|30|32) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x004f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0059 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0063 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x006d */
        static {
            /*
                com.fasterxml.jackson.annotation.x$b[] r0 = com.fasterxml.jackson.annotation.x.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10165b = r0
                r1 = 1
                com.fasterxml.jackson.annotation.x$b r2 = com.fasterxml.jackson.annotation.x.b.CLASS     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f10165b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.fasterxml.jackson.annotation.x$b r3 = com.fasterxml.jackson.annotation.x.b.MINIMAL_CLASS     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f10165b     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.fasterxml.jackson.annotation.x$b r4 = com.fasterxml.jackson.annotation.x.b.NAME     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f10165b     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.fasterxml.jackson.annotation.x$b r5 = com.fasterxml.jackson.annotation.x.b.NONE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                r4 = 5
                int[] r5 = f10165b     // Catch:{ NoSuchFieldError -> 0x003e }
                com.fasterxml.jackson.annotation.x$b r6 = com.fasterxml.jackson.annotation.x.b.CUSTOM     // Catch:{ NoSuchFieldError -> 0x003e }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5[r6] = r4     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                com.fasterxml.jackson.annotation.x$a[] r5 = com.fasterxml.jackson.annotation.x.a.values()
                int r5 = r5.length
                int[] r5 = new int[r5]
                f10164a = r5
                com.fasterxml.jackson.annotation.x$a r6 = com.fasterxml.jackson.annotation.x.a.WRAPPER_ARRAY     // Catch:{ NoSuchFieldError -> 0x004f }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x004f }
                r5[r6] = r1     // Catch:{ NoSuchFieldError -> 0x004f }
            L_0x004f:
                int[] r1 = f10164a     // Catch:{ NoSuchFieldError -> 0x0059 }
                com.fasterxml.jackson.annotation.x$a r5 = com.fasterxml.jackson.annotation.x.a.PROPERTY     // Catch:{ NoSuchFieldError -> 0x0059 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0059 }
                r1[r5] = r0     // Catch:{ NoSuchFieldError -> 0x0059 }
            L_0x0059:
                int[] r0 = f10164a     // Catch:{ NoSuchFieldError -> 0x0063 }
                com.fasterxml.jackson.annotation.x$a r1 = com.fasterxml.jackson.annotation.x.a.WRAPPER_OBJECT     // Catch:{ NoSuchFieldError -> 0x0063 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0063 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0063 }
            L_0x0063:
                int[] r0 = f10164a     // Catch:{ NoSuchFieldError -> 0x006d }
                com.fasterxml.jackson.annotation.x$a r1 = com.fasterxml.jackson.annotation.x.a.EXTERNAL_PROPERTY     // Catch:{ NoSuchFieldError -> 0x006d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006d }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x006d }
            L_0x006d:
                int[] r0 = f10164a     // Catch:{ NoSuchFieldError -> 0x0077 }
                com.fasterxml.jackson.annotation.x$a r1 = com.fasterxml.jackson.annotation.x.a.EXISTING_PROPERTY     // Catch:{ NoSuchFieldError -> 0x0077 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0077 }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x0077 }
            L_0x0077:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.jsontype.impl.d.a.<clinit>():void");
        }
    }

    public static d n() {
        return new d().c(x.b.NONE, (com.fasterxml.jackson.databind.jsontype.d) null);
    }

    public c b(DeserializationConfig deserializationConfig, JavaType javaType, Collection<com.fasterxml.jackson.databind.jsontype.a> collection) {
        if (this.f10158a == x.b.NONE || javaType.I()) {
            return null;
        }
        com.fasterxml.jackson.databind.jsontype.d k10 = k(deserializationConfig, javaType, collection, false, true);
        JavaType j10 = j(deserializationConfig, javaType);
        int i10 = a.f10164a[this.f10159b.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return new AsWrapperTypeDeserializer(javaType, k10, this.f10160c, this.f10161d, j10);
                } else if (i10 == 4) {
                    return new AsExternalTypeDeserializer(javaType, k10, this.f10160c, this.f10161d, j10);
                } else if (i10 != 5) {
                    throw new IllegalStateException("Do not know how to construct standard type serializer for inclusion type: " + this.f10159b);
                }
            }
            return new AsPropertyTypeDeserializer(javaType, k10, this.f10160c, this.f10161d, j10, this.f10159b);
        }
        return new AsArrayTypeDeserializer(javaType, k10, this.f10160c, this.f10161d, j10);
    }

    public TypeSerializer f(SerializationConfig serializationConfig, JavaType javaType, Collection<com.fasterxml.jackson.databind.jsontype.a> collection) {
        if (this.f10158a == x.b.NONE || javaType.I()) {
            return null;
        }
        com.fasterxml.jackson.databind.jsontype.d k10 = k(serializationConfig, javaType, collection, true, false);
        int i10 = a.f10164a[this.f10159b.ordinal()];
        if (i10 == 1) {
            return new a(k10, (com.fasterxml.jackson.databind.c) null);
        }
        if (i10 == 2) {
            return new c(k10, (com.fasterxml.jackson.databind.c) null, this.f10160c);
        }
        if (i10 == 3) {
            return new AsWrapperTypeSerializer(k10, (com.fasterxml.jackson.databind.c) null);
        }
        if (i10 == 4) {
            return new AsExternalTypeSerializer(k10, (com.fasterxml.jackson.databind.c) null, this.f10160c);
        }
        if (i10 == 5) {
            return new b(k10, (com.fasterxml.jackson.databind.c) null, this.f10160c);
        }
        throw new IllegalStateException("Do not know how to construct standard type serializer for inclusion type: " + this.f10159b);
    }

    public Class<?> h() {
        return this.f10162e;
    }

    /* renamed from: i */
    public d e(Class<?> cls) {
        this.f10162e = cls;
        return this;
    }

    /* access modifiers changed from: protected */
    public JavaType j(DeserializationConfig deserializationConfig, JavaType javaType) {
        Class<?> cls = this.f10162e;
        if (cls == null) {
            if (deserializationConfig.C(j.USE_BASE_TYPE_AS_DEFAULT_IMPL) && !javaType.y()) {
                return javaType;
            }
        } else if (cls == Void.class || cls == r6.j.class) {
            return deserializationConfig.y().j(this.f10162e);
        } else {
            if (javaType.x(cls)) {
                return javaType;
            }
            if (javaType.L(this.f10162e)) {
                return deserializationConfig.y().i(javaType, this.f10162e);
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public com.fasterxml.jackson.databind.jsontype.d k(com.fasterxml.jackson.databind.cfg.e<?> eVar, JavaType javaType, Collection<com.fasterxml.jackson.databind.jsontype.a> collection, boolean z10, boolean z11) {
        com.fasterxml.jackson.databind.jsontype.d dVar = this.f10163f;
        if (dVar != null) {
            return dVar;
        }
        x.b bVar = this.f10158a;
        if (bVar != null) {
            int i10 = a.f10165b[bVar.ordinal()];
            if (i10 == 1) {
                return new ClassNameIdResolver(javaType, eVar.y());
            }
            if (i10 == 2) {
                return new MinimalClassNameIdResolver(javaType, eVar.y());
            }
            if (i10 == 3) {
                return TypeNameIdResolver.g(eVar, javaType, collection, z10, z11);
            }
            if (i10 == 4) {
                return null;
            }
            throw new IllegalStateException("Do not know how to construct standard type id resolver for idType: " + this.f10158a);
        }
        throw new IllegalStateException("Cannot build, 'init()' not yet called");
    }

    /* renamed from: l */
    public d g(x.a aVar) {
        if (aVar != null) {
            this.f10159b = aVar;
            return this;
        }
        throw new IllegalArgumentException("includeAs cannot be null");
    }

    /* renamed from: m */
    public d c(x.b bVar, com.fasterxml.jackson.databind.jsontype.d dVar) {
        if (bVar != null) {
            this.f10158a = bVar;
            this.f10163f = dVar;
            this.f10160c = bVar.getDefaultPropertyName();
            return this;
        }
        throw new IllegalArgumentException("idType cannot be null");
    }

    /* renamed from: o */
    public d a(boolean z10) {
        this.f10161d = z10;
        return this;
    }

    /* renamed from: p */
    public d d(String str) {
        if (str == null || str.length() == 0) {
            str = this.f10158a.getDefaultPropertyName();
        }
        this.f10160c = str;
        return this;
    }
}
