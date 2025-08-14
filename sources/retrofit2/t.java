package retrofit2;

import com.google.common.net.HttpHeaders;
import com.google.firebase.perf.FirebasePerformance;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.coroutines.d;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import retrofit2.p;
import xo.b;
import xo.c;
import xo.e;
import xo.f;
import xo.g;
import xo.h;
import xo.i;
import xo.j;
import xo.k;
import xo.l;
import xo.m;
import xo.n;
import xo.o;
import xo.p;
import xo.q;
import xo.r;
import xo.s;
import xo.u;
import xo.v;
import xo.x;
import xo.y;

final class t {

    /* renamed from: a  reason: collision with root package name */
    private final Method f46065a;

    /* renamed from: b  reason: collision with root package name */
    private final HttpUrl f46066b;

    /* renamed from: c  reason: collision with root package name */
    final String f46067c;

    /* renamed from: d  reason: collision with root package name */
    private final String f46068d;

    /* renamed from: e  reason: collision with root package name */
    private final Headers f46069e;

    /* renamed from: f  reason: collision with root package name */
    private final MediaType f46070f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f46071g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f46072h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f46073i;

    /* renamed from: j  reason: collision with root package name */
    private final p<?>[] f46074j;

    /* renamed from: k  reason: collision with root package name */
    final boolean f46075k;

    static final class a {

        /* renamed from: x  reason: collision with root package name */
        private static final Pattern f46076x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* renamed from: y  reason: collision with root package name */
        private static final Pattern f46077y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* renamed from: a  reason: collision with root package name */
        final v f46078a;

        /* renamed from: b  reason: collision with root package name */
        final Method f46079b;

        /* renamed from: c  reason: collision with root package name */
        final Annotation[] f46080c;

        /* renamed from: d  reason: collision with root package name */
        final Annotation[][] f46081d;

        /* renamed from: e  reason: collision with root package name */
        final Type[] f46082e;

        /* renamed from: f  reason: collision with root package name */
        boolean f46083f;

        /* renamed from: g  reason: collision with root package name */
        boolean f46084g;

        /* renamed from: h  reason: collision with root package name */
        boolean f46085h;

        /* renamed from: i  reason: collision with root package name */
        boolean f46086i;

        /* renamed from: j  reason: collision with root package name */
        boolean f46087j;

        /* renamed from: k  reason: collision with root package name */
        boolean f46088k;

        /* renamed from: l  reason: collision with root package name */
        boolean f46089l;

        /* renamed from: m  reason: collision with root package name */
        boolean f46090m;

        /* renamed from: n  reason: collision with root package name */
        String f46091n;

        /* renamed from: o  reason: collision with root package name */
        boolean f46092o;

        /* renamed from: p  reason: collision with root package name */
        boolean f46093p;

        /* renamed from: q  reason: collision with root package name */
        boolean f46094q;

        /* renamed from: r  reason: collision with root package name */
        String f46095r;

        /* renamed from: s  reason: collision with root package name */
        Headers f46096s;

        /* renamed from: t  reason: collision with root package name */
        MediaType f46097t;

        /* renamed from: u  reason: collision with root package name */
        Set<String> f46098u;

        /* renamed from: v  reason: collision with root package name */
        p<?>[] f46099v;

        /* renamed from: w  reason: collision with root package name */
        boolean f46100w;

        a(v vVar, Method method) {
            this.f46078a = vVar;
            this.f46079b = method;
            this.f46080c = method.getAnnotations();
            this.f46082e = method.getGenericParameterTypes();
            this.f46081d = method.getParameterAnnotations();
        }

        private static Class<?> a(Class<?> cls) {
            if (Boolean.TYPE == cls) {
                return Boolean.class;
            }
            if (Byte.TYPE == cls) {
                return Byte.class;
            }
            if (Character.TYPE == cls) {
                return Character.class;
            }
            if (Double.TYPE == cls) {
                return Double.class;
            }
            if (Float.TYPE == cls) {
                return Float.class;
            }
            if (Integer.TYPE == cls) {
                return Integer.class;
            }
            if (Long.TYPE == cls) {
                return Long.class;
            }
            if (Short.TYPE == cls) {
                return Short.class;
            }
            return cls;
        }

        private Headers c(String[] strArr) {
            Headers.Builder builder = new Headers.Builder();
            for (String str : strArr) {
                int indexOf = str.indexOf(58);
                if (indexOf == -1 || indexOf == 0 || indexOf == str.length() - 1) {
                    throw z.m(this.f46079b, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String substring = str.substring(0, indexOf);
                String trim = str.substring(indexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(substring)) {
                    try {
                        this.f46097t = MediaType.get(trim);
                    } catch (IllegalArgumentException e10) {
                        throw z.n(this.f46079b, e10, "Malformed content type: %s", trim);
                    }
                } else {
                    builder.add(substring, trim);
                }
            }
            return builder.build();
        }

        private void d(String str, String str2, boolean z10) {
            String str3 = this.f46091n;
            if (str3 == null) {
                this.f46091n = str;
                this.f46092o = z10;
                if (!str2.isEmpty()) {
                    int indexOf = str2.indexOf(63);
                    if (indexOf != -1 && indexOf < str2.length() - 1) {
                        String substring = str2.substring(indexOf + 1);
                        if (f46076x.matcher(substring).find()) {
                            throw z.m(this.f46079b, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", substring);
                        }
                    }
                    this.f46095r = str2;
                    this.f46098u = h(str2);
                    return;
                }
                return;
            }
            throw z.m(this.f46079b, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
        }

        private void e(Annotation annotation) {
            if (annotation instanceof b) {
                d(FirebasePerformance.HttpMethod.DELETE, ((b) annotation).value(), false);
            } else if (annotation instanceof f) {
                d(FirebasePerformance.HttpMethod.GET, ((f) annotation).value(), false);
            } else if (annotation instanceof g) {
                d(FirebasePerformance.HttpMethod.HEAD, ((g) annotation).value(), false);
            } else if (annotation instanceof n) {
                d(FirebasePerformance.HttpMethod.PATCH, ((n) annotation).value(), true);
            } else if (annotation instanceof o) {
                d(FirebasePerformance.HttpMethod.POST, ((o) annotation).value(), true);
            } else if (annotation instanceof p) {
                d(FirebasePerformance.HttpMethod.PUT, ((p) annotation).value(), true);
            } else if (annotation instanceof m) {
                d(FirebasePerformance.HttpMethod.OPTIONS, ((m) annotation).value(), false);
            } else if (annotation instanceof h) {
                h hVar = (h) annotation;
                d(hVar.method(), hVar.path(), hVar.hasBody());
            } else if (annotation instanceof k) {
                String[] value = ((k) annotation).value();
                if (value.length != 0) {
                    this.f46096s = c(value);
                    return;
                }
                throw z.m(this.f46079b, "@Headers annotation is empty.", new Object[0]);
            } else if (annotation instanceof l) {
                if (!this.f46093p) {
                    this.f46094q = true;
                    return;
                }
                throw z.m(this.f46079b, "Only one encoding annotation is allowed.", new Object[0]);
            } else if (!(annotation instanceof e)) {
            } else {
                if (!this.f46094q) {
                    this.f46093p = true;
                    return;
                }
                throw z.m(this.f46079b, "Only one encoding annotation is allowed.", new Object[0]);
            }
        }

        private p<?> f(int i10, Type type, Annotation[] annotationArr, boolean z10) {
            p<?> pVar;
            if (annotationArr != null) {
                pVar = null;
                for (Annotation g10 : annotationArr) {
                    p<?> g11 = g(i10, type, annotationArr, g10);
                    if (g11 != null) {
                        if (pVar == null) {
                            pVar = g11;
                        } else {
                            throw z.o(this.f46079b, i10, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                    }
                }
            } else {
                pVar = null;
            }
            if (pVar != null) {
                return pVar;
            }
            if (z10) {
                try {
                    if (z.h(type) == d.class) {
                        this.f46100w = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw z.o(this.f46079b, i10, "No Retrofit annotation found.", new Object[0]);
        }

        private p<?> g(int i10, Type type, Annotation[] annotationArr, Annotation annotation) {
            Class<String> cls = String.class;
            Class<MultipartBody.Part> cls2 = MultipartBody.Part.class;
            if (annotation instanceof y) {
                j(i10, type);
                if (this.f46090m) {
                    throw z.o(this.f46079b, i10, "Multiple @Url method annotations found.", new Object[0]);
                } else if (this.f46086i) {
                    throw z.o(this.f46079b, i10, "@Path parameters may not be used with @Url.", new Object[0]);
                } else if (this.f46087j) {
                    throw z.o(this.f46079b, i10, "A @Url parameter must not come after a @Query.", new Object[0]);
                } else if (this.f46088k) {
                    throw z.o(this.f46079b, i10, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                } else if (this.f46089l) {
                    throw z.o(this.f46079b, i10, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                } else if (this.f46095r == null) {
                    this.f46090m = true;
                    if (type == HttpUrl.class || type == cls || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                        return new p.C0853p(this.f46079b, i10);
                    }
                    throw z.o(this.f46079b, i10, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                } else {
                    throw z.o(this.f46079b, i10, "@Url cannot be used with @%s URL", this.f46091n);
                }
            } else if (annotation instanceof s) {
                j(i10, type);
                if (this.f46087j) {
                    throw z.o(this.f46079b, i10, "A @Path parameter must not come after a @Query.", new Object[0]);
                } else if (this.f46088k) {
                    throw z.o(this.f46079b, i10, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                } else if (this.f46089l) {
                    throw z.o(this.f46079b, i10, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                } else if (this.f46090m) {
                    throw z.o(this.f46079b, i10, "@Path parameters may not be used with @Url.", new Object[0]);
                } else if (this.f46095r != null) {
                    this.f46086i = true;
                    s sVar = (s) annotation;
                    String value = sVar.value();
                    i(i10, value);
                    return new p.k(this.f46079b, i10, value, this.f46078a.i(type, annotationArr), sVar.encoded());
                } else {
                    throw z.o(this.f46079b, i10, "@Path can only be used with relative url on @%s", this.f46091n);
                }
            } else if (annotation instanceof xo.t) {
                j(i10, type);
                xo.t tVar = (xo.t) annotation;
                String value2 = tVar.value();
                boolean encoded = tVar.encoded();
                Class<?> h10 = z.h(type);
                this.f46087j = true;
                if (Iterable.class.isAssignableFrom(h10)) {
                    if (type instanceof ParameterizedType) {
                        return new p.l(value2, this.f46078a.i(z.g(0, (ParameterizedType) type), annotationArr), encoded).c();
                    }
                    throw z.o(this.f46079b, i10, h10.getSimpleName() + " must include generic type (e.g., " + h10.getSimpleName() + "<String>)", new Object[0]);
                } else if (!h10.isArray()) {
                    return new p.l(value2, this.f46078a.i(type, annotationArr), encoded);
                } else {
                    return new p.l(value2, this.f46078a.i(a(h10.getComponentType()), annotationArr), encoded).b();
                }
            } else if (annotation instanceof v) {
                j(i10, type);
                boolean encoded2 = ((v) annotation).encoded();
                Class<?> h11 = z.h(type);
                this.f46088k = true;
                if (Iterable.class.isAssignableFrom(h11)) {
                    if (type instanceof ParameterizedType) {
                        return new p.n(this.f46078a.i(z.g(0, (ParameterizedType) type), annotationArr), encoded2).c();
                    }
                    throw z.o(this.f46079b, i10, h11.getSimpleName() + " must include generic type (e.g., " + h11.getSimpleName() + "<String>)", new Object[0]);
                } else if (!h11.isArray()) {
                    return new p.n(this.f46078a.i(type, annotationArr), encoded2);
                } else {
                    return new p.n(this.f46078a.i(a(h11.getComponentType()), annotationArr), encoded2).b();
                }
            } else if (annotation instanceof u) {
                j(i10, type);
                Class<?> h12 = z.h(type);
                this.f46089l = true;
                if (Map.class.isAssignableFrom(h12)) {
                    Type i11 = z.i(type, h12, Map.class);
                    if (i11 instanceof ParameterizedType) {
                        ParameterizedType parameterizedType = (ParameterizedType) i11;
                        Type g10 = z.g(0, parameterizedType);
                        if (cls == g10) {
                            return new p.m(this.f46079b, i10, this.f46078a.i(z.g(1, parameterizedType), annotationArr), ((u) annotation).encoded());
                        }
                        throw z.o(this.f46079b, i10, "@QueryMap keys must be of type String: " + g10, new Object[0]);
                    }
                    throw z.o(this.f46079b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw z.o(this.f46079b, i10, "@QueryMap parameter type must be Map.", new Object[0]);
            } else if (annotation instanceof i) {
                j(i10, type);
                String value3 = ((i) annotation).value();
                Class<?> h13 = z.h(type);
                if (Iterable.class.isAssignableFrom(h13)) {
                    if (type instanceof ParameterizedType) {
                        return new p.f(value3, this.f46078a.i(z.g(0, (ParameterizedType) type), annotationArr)).c();
                    }
                    throw z.o(this.f46079b, i10, h13.getSimpleName() + " must include generic type (e.g., " + h13.getSimpleName() + "<String>)", new Object[0]);
                } else if (!h13.isArray()) {
                    return new p.f(value3, this.f46078a.i(type, annotationArr));
                } else {
                    return new p.f(value3, this.f46078a.i(a(h13.getComponentType()), annotationArr)).b();
                }
            } else if (annotation instanceof j) {
                if (type == Headers.class) {
                    return new p.h(this.f46079b, i10);
                }
                j(i10, type);
                Class<?> h14 = z.h(type);
                if (Map.class.isAssignableFrom(h14)) {
                    Type i12 = z.i(type, h14, Map.class);
                    if (i12 instanceof ParameterizedType) {
                        ParameterizedType parameterizedType2 = (ParameterizedType) i12;
                        Type g11 = z.g(0, parameterizedType2);
                        if (cls == g11) {
                            return new p.g(this.f46079b, i10, this.f46078a.i(z.g(1, parameterizedType2), annotationArr));
                        }
                        throw z.o(this.f46079b, i10, "@HeaderMap keys must be of type String: " + g11, new Object[0]);
                    }
                    throw z.o(this.f46079b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw z.o(this.f46079b, i10, "@HeaderMap parameter type must be Map.", new Object[0]);
            } else if (annotation instanceof c) {
                j(i10, type);
                if (this.f46093p) {
                    c cVar = (c) annotation;
                    String value4 = cVar.value();
                    boolean encoded3 = cVar.encoded();
                    this.f46083f = true;
                    Class<?> h15 = z.h(type);
                    if (Iterable.class.isAssignableFrom(h15)) {
                        if (type instanceof ParameterizedType) {
                            return new p.d(value4, this.f46078a.i(z.g(0, (ParameterizedType) type), annotationArr), encoded3).c();
                        }
                        throw z.o(this.f46079b, i10, h15.getSimpleName() + " must include generic type (e.g., " + h15.getSimpleName() + "<String>)", new Object[0]);
                    } else if (!h15.isArray()) {
                        return new p.d(value4, this.f46078a.i(type, annotationArr), encoded3);
                    } else {
                        return new p.d(value4, this.f46078a.i(a(h15.getComponentType()), annotationArr), encoded3).b();
                    }
                } else {
                    throw z.o(this.f46079b, i10, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
            } else if (annotation instanceof xo.d) {
                j(i10, type);
                if (this.f46093p) {
                    Class<?> h16 = z.h(type);
                    if (Map.class.isAssignableFrom(h16)) {
                        Type i13 = z.i(type, h16, Map.class);
                        if (i13 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType3 = (ParameterizedType) i13;
                            Type g12 = z.g(0, parameterizedType3);
                            if (cls == g12) {
                                f i14 = this.f46078a.i(z.g(1, parameterizedType3), annotationArr);
                                this.f46083f = true;
                                return new p.e(this.f46079b, i10, i14, ((xo.d) annotation).encoded());
                            }
                            throw z.o(this.f46079b, i10, "@FieldMap keys must be of type String: " + g12, new Object[0]);
                        }
                        throw z.o(this.f46079b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw z.o(this.f46079b, i10, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                throw z.o(this.f46079b, i10, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
            } else if (annotation instanceof q) {
                j(i10, type);
                if (this.f46094q) {
                    q qVar = (q) annotation;
                    this.f46084g = true;
                    String value5 = qVar.value();
                    Class<?> h17 = z.h(type);
                    if (!value5.isEmpty()) {
                        Headers of2 = Headers.of(HttpHeaders.CONTENT_DISPOSITION, "form-data; name=\"" + value5 + "\"", "Content-Transfer-Encoding", qVar.encoding());
                        if (Iterable.class.isAssignableFrom(h17)) {
                            if (type instanceof ParameterizedType) {
                                Type g13 = z.g(0, (ParameterizedType) type);
                                if (!cls2.isAssignableFrom(z.h(g13))) {
                                    return new p.i(this.f46079b, i10, of2, this.f46078a.g(g13, annotationArr, this.f46080c)).c();
                                }
                                throw z.o(this.f46079b, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                            }
                            throw z.o(this.f46079b, i10, h17.getSimpleName() + " must include generic type (e.g., " + h17.getSimpleName() + "<String>)", new Object[0]);
                        } else if (h17.isArray()) {
                            Class<?> a10 = a(h17.getComponentType());
                            if (!cls2.isAssignableFrom(a10)) {
                                return new p.i(this.f46079b, i10, of2, this.f46078a.g(a10, annotationArr, this.f46080c)).b();
                            }
                            throw z.o(this.f46079b, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        } else if (!cls2.isAssignableFrom(h17)) {
                            return new p.i(this.f46079b, i10, of2, this.f46078a.g(type, annotationArr, this.f46080c));
                        } else {
                            throw z.o(this.f46079b, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                    } else if (Iterable.class.isAssignableFrom(h17)) {
                        if (!(type instanceof ParameterizedType)) {
                            throw z.o(this.f46079b, i10, h17.getSimpleName() + " must include generic type (e.g., " + h17.getSimpleName() + "<String>)", new Object[0]);
                        } else if (cls2.isAssignableFrom(z.h(z.g(0, (ParameterizedType) type)))) {
                            return p.o.f46042a.c();
                        } else {
                            throw z.o(this.f46079b, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                    } else if (h17.isArray()) {
                        if (cls2.isAssignableFrom(h17.getComponentType())) {
                            return p.o.f46042a.b();
                        }
                        throw z.o(this.f46079b, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    } else if (cls2.isAssignableFrom(h17)) {
                        return p.o.f46042a;
                    } else {
                        throw z.o(this.f46079b, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                } else {
                    throw z.o(this.f46079b, i10, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
            } else if (annotation instanceof r) {
                j(i10, type);
                if (this.f46094q) {
                    this.f46084g = true;
                    Class<?> h18 = z.h(type);
                    if (Map.class.isAssignableFrom(h18)) {
                        Type i15 = z.i(type, h18, Map.class);
                        if (i15 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType4 = (ParameterizedType) i15;
                            Type g14 = z.g(0, parameterizedType4);
                            if (cls == g14) {
                                Type g15 = z.g(1, parameterizedType4);
                                if (!cls2.isAssignableFrom(z.h(g15))) {
                                    return new p.j(this.f46079b, i10, this.f46078a.g(g15, annotationArr, this.f46080c), ((r) annotation).encoding());
                                }
                                throw z.o(this.f46079b, i10, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                            }
                            throw z.o(this.f46079b, i10, "@PartMap keys must be of type String: " + g14, new Object[0]);
                        }
                        throw z.o(this.f46079b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw z.o(this.f46079b, i10, "@PartMap parameter type must be Map.", new Object[0]);
                }
                throw z.o(this.f46079b, i10, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
            } else if (annotation instanceof xo.a) {
                j(i10, type);
                if (this.f46093p || this.f46094q) {
                    throw z.o(this.f46079b, i10, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                } else if (!this.f46085h) {
                    try {
                        f g16 = this.f46078a.g(type, annotationArr, this.f46080c);
                        this.f46085h = true;
                        return new p.c(this.f46079b, i10, g16);
                    } catch (RuntimeException e10) {
                        throw z.p(this.f46079b, e10, i10, "Unable to create @Body converter for %s", type);
                    }
                } else {
                    throw z.o(this.f46079b, i10, "Multiple @Body method annotations found.", new Object[0]);
                }
            } else if (!(annotation instanceof x)) {
                return null;
            } else {
                j(i10, type);
                Class<?> h19 = z.h(type);
                int i16 = i10 - 1;
                while (i16 >= 0) {
                    p<?> pVar = this.f46099v[i16];
                    if (!(pVar instanceof p.q) || !((p.q) pVar).f46045a.equals(h19)) {
                        i16--;
                    } else {
                        throw z.o(this.f46079b, i10, "@Tag type " + h19.getName() + " is duplicate of parameter #" + (i16 + 1) + " and would always overwrite its value.", new Object[0]);
                    }
                }
                return new p.q(h19);
            }
        }

        static Set<String> h(String str) {
            Matcher matcher = f46076x.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        private void i(int i10, String str) {
            if (!f46077y.matcher(str).matches()) {
                throw z.o(this.f46079b, i10, "@Path parameter name must match %s. Found: %s", f46076x.pattern(), str);
            } else if (!this.f46098u.contains(str)) {
                throw z.o(this.f46079b, i10, "URL \"%s\" does not contain \"{%s}\".", this.f46095r, str);
            }
        }

        private void j(int i10, Type type) {
            if (z.j(type)) {
                throw z.o(this.f46079b, i10, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }

        /* access modifiers changed from: package-private */
        public t b() {
            for (Annotation e10 : this.f46080c) {
                e(e10);
            }
            if (this.f46091n != null) {
                if (!this.f46092o) {
                    if (this.f46094q) {
                        throw z.m(this.f46079b, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    } else if (this.f46093p) {
                        throw z.m(this.f46079b, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                int length = this.f46081d.length;
                this.f46099v = new p[length];
                int i10 = length - 1;
                int i11 = 0;
                while (true) {
                    boolean z10 = true;
                    if (i11 >= length) {
                        break;
                    }
                    p<?>[] pVarArr = this.f46099v;
                    Type type = this.f46082e[i11];
                    Annotation[] annotationArr = this.f46081d[i11];
                    if (i11 != i10) {
                        z10 = false;
                    }
                    pVarArr[i11] = f(i11, type, annotationArr, z10);
                    i11++;
                }
                if (this.f46095r != null || this.f46090m) {
                    boolean z11 = this.f46093p;
                    if (!z11 && !this.f46094q && !this.f46092o && this.f46085h) {
                        throw z.m(this.f46079b, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                    } else if (z11 && !this.f46083f) {
                        throw z.m(this.f46079b, "Form-encoded method must contain at least one @Field.", new Object[0]);
                    } else if (!this.f46094q || this.f46084g) {
                        return new t(this);
                    } else {
                        throw z.m(this.f46079b, "Multipart method must contain at least one @Part.", new Object[0]);
                    }
                } else {
                    throw z.m(this.f46079b, "Missing either @%s URL or @Url parameter.", this.f46091n);
                }
            } else {
                throw z.m(this.f46079b, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
        }
    }

    t(a aVar) {
        this.f46065a = aVar.f46079b;
        this.f46066b = aVar.f46078a.f46106c;
        this.f46067c = aVar.f46091n;
        this.f46068d = aVar.f46095r;
        this.f46069e = aVar.f46096s;
        this.f46070f = aVar.f46097t;
        this.f46071g = aVar.f46092o;
        this.f46072h = aVar.f46093p;
        this.f46073i = aVar.f46094q;
        this.f46074j = aVar.f46099v;
        this.f46075k = aVar.f46100w;
    }

    static t b(v vVar, Method method) {
        return new a(vVar, method).b();
    }

    /* access modifiers changed from: package-private */
    public Request a(Object[] objArr) throws IOException {
        p<?>[] pVarArr = this.f46074j;
        int length = objArr.length;
        if (length == pVarArr.length) {
            s sVar = new s(this.f46067c, this.f46066b, this.f46068d, this.f46069e, this.f46070f, this.f46071g, this.f46072h, this.f46073i);
            if (this.f46075k) {
                length--;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i10 = 0; i10 < length; i10++) {
                arrayList.add(objArr[i10]);
                pVarArr[i10].a(sVar, objArr[i10]);
            }
            return sVar.k().tag(l.class, new l(this.f46065a, arrayList)).build();
        }
        throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + pVarArr.length + ")");
    }
}
