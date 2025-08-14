package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.b;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.introspect.e;
import com.fasterxml.jackson.databind.j;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.CompactStringObjectMap;
import com.fasterxml.jackson.databind.util.i;
import java.io.IOException;
import r6.a;

@a
public class EnumDeserializer extends n<Object> implements b {
    private static final long serialVersionUID = 1;

    /* renamed from: d  reason: collision with root package name */
    protected Object[] f9807d;

    /* renamed from: e  reason: collision with root package name */
    private final Enum<?> f9808e;

    /* renamed from: f  reason: collision with root package name */
    protected final CompactStringObjectMap f9809f;

    /* renamed from: g  reason: collision with root package name */
    protected CompactStringObjectMap f9810g;

    /* renamed from: h  reason: collision with root package name */
    protected final Boolean f9811h;

    public EnumDeserializer(i iVar, Boolean bool) {
        super((Class<?>) iVar.j());
        this.f9809f = iVar.b();
        this.f9807d = iVar.l();
        this.f9808e = iVar.i();
        this.f9811h = bool;
    }

    public static f<?> D(DeserializationConfig deserializationConfig, Class<?> cls, e eVar, ValueInstantiator valueInstantiator, SettableBeanProperty[] settableBeanPropertyArr) {
        if (deserializationConfig.b()) {
            ClassUtil.c(eVar.m(), deserializationConfig.C(j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new FactoryBasedEnumDeserializer(cls, eVar, eVar.w(0), valueInstantiator, settableBeanPropertyArr);
    }

    public static f<?> E(DeserializationConfig deserializationConfig, Class<?> cls, e eVar) {
        if (deserializationConfig.b()) {
            ClassUtil.c(eVar.m(), deserializationConfig.C(j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new FactoryBasedEnumDeserializer(cls, eVar);
    }

    private final Object _deserializeAltString(JsonParser jsonParser, DeserializationContext deserializationContext, CompactStringObjectMap compactStringObjectMap, String str) throws IOException {
        char charAt;
        String trim = str.trim();
        if (trim.length() == 0) {
            if (deserializationContext.Z(d.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT)) {
                return i(deserializationContext);
            }
        } else if (Boolean.TRUE.equals(this.f9811h)) {
            Object c10 = compactStringObjectMap.c(trim);
            if (c10 != null) {
                return c10;
            }
        } else if (!deserializationContext.Z(d.FAIL_ON_NUMBERS_FOR_ENUMS) && (charAt = trim.charAt(0)) >= '0' && charAt <= '9') {
            try {
                int parseInt = Integer.parseInt(trim);
                if (!deserializationContext.a0(j.ALLOW_COERCION_OF_SCALARS)) {
                    return deserializationContext.W(_enumClass(), trim, "value looks like quoted Enum index, but `MapperFeature.ALLOW_COERCION_OF_SCALARS` prevents use", new Object[0]);
                }
                if (parseInt >= 0) {
                    Object[] objArr = this.f9807d;
                    if (parseInt < objArr.length) {
                        return objArr[parseInt];
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (this.f9808e != null && deserializationContext.Z(d.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)) {
            return this.f9808e;
        }
        if (deserializationContext.Z(d.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
            return null;
        }
        return deserializationContext.W(_enumClass(), trim, "value not one of declared Enum instance names: %s", compactStringObjectMap.e());
    }

    public EnumDeserializer F(Boolean bool) {
        if (this.f9811h == bool) {
            return this;
        }
        return new EnumDeserializer(this, bool);
    }

    /* access modifiers changed from: protected */
    public Object _deserializeOther(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (jsonParser.l1(h.START_ARRAY)) {
            return _deserializeFromArray(jsonParser, deserializationContext);
        }
        return deserializationContext.P(_enumClass(), jsonParser);
    }

    /* access modifiers changed from: protected */
    public Class<?> _enumClass() {
        return m();
    }

    /* access modifiers changed from: protected */
    public CompactStringObjectMap _getToStringLookup(DeserializationContext deserializationContext) {
        CompactStringObjectMap compactStringObjectMap = this.f9810g;
        if (compactStringObjectMap == null) {
            synchronized (this) {
                compactStringObjectMap = i.e(_enumClass(), deserializationContext.z()).b();
            }
            this.f9810g = compactStringObjectMap;
        }
        return compactStringObjectMap;
    }

    public f<?> a(DeserializationContext deserializationContext, c cVar) throws JsonMappingException {
        Boolean u10 = u(deserializationContext, cVar, m(), JsonFormat.a.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        if (u10 == null) {
            u10 = this.f9811h;
        }
        return F(u10);
    }

    public Object d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        CompactStringObjectMap compactStringObjectMap;
        h W = jsonParser.W();
        if (W == h.VALUE_STRING || W == h.FIELD_NAME) {
            if (deserializationContext.Z(d.READ_ENUMS_USING_TO_STRING)) {
                compactStringObjectMap = _getToStringLookup(deserializationContext);
            } else {
                compactStringObjectMap = this.f9809f;
            }
            String X0 = jsonParser.X0();
            Object b10 = compactStringObjectMap.b(X0);
            if (b10 == null) {
                return _deserializeAltString(jsonParser, deserializationContext, compactStringObjectMap, X0);
            }
            return b10;
        } else if (W != h.VALUE_NUMBER_INT) {
            return _deserializeOther(jsonParser, deserializationContext);
        } else {
            int f02 = jsonParser.f0();
            if (deserializationContext.Z(d.FAIL_ON_NUMBERS_FOR_ENUMS)) {
                return deserializationContext.V(_enumClass(), Integer.valueOf(f02), "not allowed to deserialize Enum value out of number: disable DeserializationConfig.DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS to allow", new Object[0]);
            }
            if (f02 >= 0) {
                Object[] objArr = this.f9807d;
                if (f02 < objArr.length) {
                    return objArr[f02];
                }
            }
            if (this.f9808e != null && deserializationContext.Z(d.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)) {
                return this.f9808e;
            }
            if (deserializationContext.Z(d.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                return null;
            }
            return deserializationContext.V(_enumClass(), Integer.valueOf(f02), "index value outside legal index range [0..%s]", Integer.valueOf(this.f9807d.length - 1));
        }
    }

    public boolean n() {
        return true;
    }

    protected EnumDeserializer(EnumDeserializer enumDeserializer, Boolean bool) {
        super((n<?>) enumDeserializer);
        this.f9809f = enumDeserializer.f9809f;
        this.f9807d = enumDeserializer.f9807d;
        this.f9808e = enumDeserializer.f9808e;
        this.f9811h = bool;
    }
}
