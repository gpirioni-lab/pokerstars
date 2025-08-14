package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.io.NumberInput;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.i;
import com.fasterxml.jackson.databind.introspect.e;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

@r6.a
public class StdKeyDeserializer extends i implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final int f9881a;

    /* renamed from: b  reason: collision with root package name */
    protected final Class<?> f9882b;

    /* renamed from: c  reason: collision with root package name */
    protected final FromStringDeserializer<?> f9883c;

    @r6.a
    static final class EnumKD extends StdKeyDeserializer {
        private static final long serialVersionUID = 1;

        /* renamed from: d  reason: collision with root package name */
        protected final com.fasterxml.jackson.databind.util.i f9884d;

        /* renamed from: e  reason: collision with root package name */
        protected final e f9885e;

        /* renamed from: f  reason: collision with root package name */
        protected com.fasterxml.jackson.databind.util.i f9886f;

        /* renamed from: g  reason: collision with root package name */
        protected final Enum<?> f9887g;

        protected EnumKD(com.fasterxml.jackson.databind.util.i iVar, e eVar) {
            super(-1, iVar.j());
            this.f9884d = iVar;
            this.f9885e = eVar;
            this.f9887g = iVar.i();
        }

        private com.fasterxml.jackson.databind.util.i _getToStringResolver(DeserializationContext deserializationContext) {
            com.fasterxml.jackson.databind.util.i iVar = this.f9886f;
            if (iVar == null) {
                synchronized (this) {
                    iVar = com.fasterxml.jackson.databind.util.i.e(this.f9884d.j(), deserializationContext.z());
                    this.f9886f = iVar;
                }
            }
            return iVar;
        }

        public Object _parse(String str, DeserializationContext deserializationContext) throws IOException {
            com.fasterxml.jackson.databind.util.i iVar;
            e eVar = this.f9885e;
            if (eVar != null) {
                try {
                    return eVar.s(str);
                } catch (Exception e10) {
                    ClassUtil.e0(e10);
                }
            }
            if (deserializationContext.Z(d.READ_ENUMS_USING_TO_STRING)) {
                iVar = _getToStringResolver(deserializationContext);
            } else {
                iVar = this.f9884d;
            }
            Enum<?> h10 = iVar.h(str);
            if (h10 != null) {
                return h10;
            }
            if (this.f9887g != null && deserializationContext.Z(d.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)) {
                return this.f9887g;
            }
            if (deserializationContext.Z(d.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                return h10;
            }
            return deserializationContext.T(this.f9882b, str, "not one of values excepted for Enum class: %s", iVar.k());
        }
    }

    static final class StringCtorKeyDeserializer extends StdKeyDeserializer {
        private static final long serialVersionUID = 1;

        /* renamed from: d  reason: collision with root package name */
        protected final Constructor<?> f9888d;

        public StringCtorKeyDeserializer(Constructor<?> constructor) {
            super(-1, constructor.getDeclaringClass());
            this.f9888d = constructor;
        }

        public Object _parse(String str, DeserializationContext deserializationContext) throws Exception {
            return this.f9888d.newInstance(new Object[]{str});
        }
    }

    static final class StringFactoryKeyDeserializer extends StdKeyDeserializer {
        private static final long serialVersionUID = 1;

        /* renamed from: d  reason: collision with root package name */
        final Method f9889d;

        public StringFactoryKeyDeserializer(Method method) {
            super(-1, method.getDeclaringClass());
            this.f9889d = method;
        }

        public Object _parse(String str, DeserializationContext deserializationContext) throws Exception {
            return this.f9889d.invoke((Object) null, new Object[]{str});
        }
    }

    static final class a extends i implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: a  reason: collision with root package name */
        protected final Class<?> f9890a;

        /* renamed from: b  reason: collision with root package name */
        protected final f<?> f9891b;

        protected a(Class<?> cls, f<?> fVar) {
            this.f9890a = cls;
            this.f9891b = fVar;
        }

        public final Object a(String str, DeserializationContext deserializationContext) throws IOException {
            if (str == null) {
                return null;
            }
            TokenBuffer tokenBuffer = new TokenBuffer(deserializationContext.I(), deserializationContext);
            tokenBuffer.B1(str);
            try {
                JsonParser J1 = tokenBuffer.J1();
                J1.t1();
                Object d10 = this.f9891b.d(J1, deserializationContext);
                if (d10 != null) {
                    return d10;
                }
                return deserializationContext.T(this.f9890a, str, "not a valid representation", new Object[0]);
            } catch (Exception e10) {
                return deserializationContext.T(this.f9890a, str, "not a valid representation: %s", e10.getMessage());
            }
        }
    }

    @r6.a
    static final class b extends StdKeyDeserializer {

        /* renamed from: d  reason: collision with root package name */
        private static final b f9892d = new b(String.class);

        /* renamed from: e  reason: collision with root package name */
        private static final b f9893e = new b(Object.class);
        private static final long serialVersionUID = 1;

        private b(Class<?> cls) {
            super(-1, cls);
        }

        public static b c(Class<?> cls) {
            if (cls == String.class) {
                return f9892d;
            }
            if (cls == Object.class) {
                return f9893e;
            }
            return new b(cls);
        }

        public Object a(String str, DeserializationContext deserializationContext) throws IOException, com.fasterxml.jackson.core.f {
            return str;
        }
    }

    protected StdKeyDeserializer(int i10, Class<?> cls) {
        this(i10, cls, (FromStringDeserializer<?>) null);
    }

    public static StdKeyDeserializer b(Class<?> cls) {
        int i10;
        if (cls == String.class || cls == Object.class || cls == CharSequence.class) {
            return b.c(cls);
        }
        if (cls == UUID.class) {
            i10 = 12;
        } else if (cls == Integer.class) {
            i10 = 5;
        } else if (cls == Long.class) {
            i10 = 6;
        } else if (cls == Date.class) {
            i10 = 10;
        } else if (cls == Calendar.class) {
            i10 = 11;
        } else if (cls == Boolean.class) {
            i10 = 1;
        } else if (cls == Byte.class) {
            i10 = 2;
        } else if (cls == Character.class) {
            i10 = 4;
        } else if (cls == Short.class) {
            i10 = 3;
        } else if (cls == Float.class) {
            i10 = 7;
        } else if (cls == Double.class) {
            i10 = 8;
        } else if (cls == URI.class) {
            i10 = 13;
        } else if (cls == URL.class) {
            i10 = 14;
        } else if (cls == Class.class) {
            i10 = 15;
        } else if (cls == Locale.class) {
            return new StdKeyDeserializer(9, cls, FromStringDeserializer.D(Locale.class));
        } else {
            if (cls == Currency.class) {
                return new StdKeyDeserializer(16, cls, FromStringDeserializer.D(Currency.class));
            }
            if (cls != byte[].class) {
                return null;
            }
            i10 = 17;
        }
        return new StdKeyDeserializer(i10, cls);
    }

    /* access modifiers changed from: protected */
    public Object _parse(String str, DeserializationContext deserializationContext) throws Exception {
        switch (this.f9881a) {
            case 1:
                if (mpsrvConstants.PYRC2LTrue.equals(str)) {
                    return Boolean.TRUE;
                }
                if (mpsrvConstants.PYRC2LFalse.equals(str)) {
                    return Boolean.FALSE;
                }
                return deserializationContext.T(this.f9882b, str, "value not 'true' or 'false'", new Object[0]);
            case 2:
                int _parseInt = _parseInt(str);
                if (_parseInt < -128 || _parseInt > 255) {
                    return deserializationContext.T(this.f9882b, str, "overflow, value cannot be represented as 8-bit value", new Object[0]);
                }
                return Byte.valueOf((byte) _parseInt);
            case 3:
                int _parseInt2 = _parseInt(str);
                if (_parseInt2 < -32768 || _parseInt2 > 32767) {
                    return deserializationContext.T(this.f9882b, str, "overflow, value cannot be represented as 16-bit value", new Object[0]);
                }
                return Short.valueOf((short) _parseInt2);
            case 4:
                if (str.length() == 1) {
                    return Character.valueOf(str.charAt(0));
                }
                return deserializationContext.T(this.f9882b, str, "can only convert 1-character Strings", new Object[0]);
            case 5:
                return Integer.valueOf(_parseInt(str));
            case 6:
                return Long.valueOf(_parseLong(str));
            case 7:
                return Float.valueOf((float) _parseDouble(str));
            case 8:
                return Double.valueOf(_parseDouble(str));
            case 9:
                try {
                    return this.f9883c._deserialize(str, deserializationContext);
                } catch (IllegalArgumentException e10) {
                    return _weirdKey(deserializationContext, str, e10);
                }
            case 10:
                return deserializationContext.e0(str);
            case 11:
                return deserializationContext.n(deserializationContext.e0(str));
            case 12:
                try {
                    return UUID.fromString(str);
                } catch (Exception e11) {
                    return _weirdKey(deserializationContext, str, e11);
                }
            case 13:
                try {
                    return URI.create(str);
                } catch (Exception e12) {
                    return _weirdKey(deserializationContext, str, e12);
                }
            case 14:
                try {
                    return new URL(str);
                } catch (MalformedURLException e13) {
                    return _weirdKey(deserializationContext, str, e13);
                }
            case 15:
                try {
                    return deserializationContext.r(str);
                } catch (Exception unused) {
                    return deserializationContext.T(this.f9882b, str, "unable to parse key as Class", new Object[0]);
                }
            case 16:
                try {
                    return this.f9883c._deserialize(str, deserializationContext);
                } catch (IllegalArgumentException e14) {
                    return _weirdKey(deserializationContext, str, e14);
                }
            case 17:
                try {
                    return deserializationContext.d().h().b(str);
                } catch (IllegalArgumentException e15) {
                    return _weirdKey(deserializationContext, str, e15);
                }
            default:
                throw new IllegalStateException("Internal error: unknown key type " + this.f9882b);
        }
    }

    /* access modifiers changed from: protected */
    public double _parseDouble(String str) throws IllegalArgumentException {
        return NumberInput.h(str);
    }

    /* access modifiers changed from: protected */
    public int _parseInt(String str) throws IllegalArgumentException {
        return Integer.parseInt(str);
    }

    /* access modifiers changed from: protected */
    public long _parseLong(String str) throws IllegalArgumentException {
        return Long.parseLong(str);
    }

    /* access modifiers changed from: protected */
    public Object _weirdKey(DeserializationContext deserializationContext, String str, Exception exc) throws IOException {
        return deserializationContext.T(this.f9882b, str, "problem: %s", ClassUtil.k(exc));
    }

    public Object a(String str, DeserializationContext deserializationContext) throws IOException {
        if (str == null) {
            return null;
        }
        try {
            Object _parse = _parse(str, deserializationContext);
            if (_parse != null) {
                return _parse;
            }
            if (!this.f9882b.isEnum() || !deserializationContext.d().c0(d.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                return deserializationContext.T(this.f9882b, str, "not a valid representation", new Object[0]);
            }
            return null;
        } catch (Exception e10) {
            return deserializationContext.T(this.f9882b, str, "not a valid representation, problem: (%s) %s", e10.getClass().getName(), ClassUtil.k(e10));
        }
    }

    protected StdKeyDeserializer(int i10, Class<?> cls, FromStringDeserializer<?> fromStringDeserializer) {
        this.f9881a = i10;
        this.f9882b = cls;
        this.f9883c = fromStringDeserializer;
    }
}
