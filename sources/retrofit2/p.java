package retrofit2;

import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import okhttp3.Headers;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

abstract class p<T> {

    class a extends p<Iterable<T>> {
        a() {
        }

        /* access modifiers changed from: package-private */
        /* renamed from: d */
        public void a(s sVar, Iterable<T> iterable) throws IOException {
            if (iterable != null) {
                for (T a10 : iterable) {
                    p.this.a(sVar, a10);
                }
            }
        }
    }

    class b extends p<Object> {
        b() {
        }

        /* access modifiers changed from: package-private */
        public void a(s sVar, Object obj) throws IOException {
            if (obj != null) {
                int length = Array.getLength(obj);
                for (int i10 = 0; i10 < length; i10++) {
                    p.this.a(sVar, Array.get(obj, i10));
                }
            }
        }
    }

    static final class c<T> extends p<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f46003a;

        /* renamed from: b  reason: collision with root package name */
        private final int f46004b;

        /* renamed from: c  reason: collision with root package name */
        private final f<T, RequestBody> f46005c;

        c(Method method, int i10, f<T, RequestBody> fVar) {
            this.f46003a = method;
            this.f46004b = i10;
            this.f46005c = fVar;
        }

        /* access modifiers changed from: package-private */
        public void a(s sVar, T t10) {
            if (t10 != null) {
                try {
                    sVar.l(this.f46005c.convert(t10));
                } catch (IOException e10) {
                    Method method = this.f46003a;
                    int i10 = this.f46004b;
                    throw z.p(method, e10, i10, "Unable to convert " + t10 + " to RequestBody", new Object[0]);
                }
            } else {
                throw z.o(this.f46003a, this.f46004b, "Body parameter value must not be null.", new Object[0]);
            }
        }
    }

    static final class d<T> extends p<T> {

        /* renamed from: a  reason: collision with root package name */
        private final String f46006a;

        /* renamed from: b  reason: collision with root package name */
        private final f<T, String> f46007b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f46008c;

        d(String str, f<T, String> fVar, boolean z10) {
            Objects.requireNonNull(str, "name == null");
            this.f46006a = str;
            this.f46007b = fVar;
            this.f46008c = z10;
        }

        /* access modifiers changed from: package-private */
        public void a(s sVar, T t10) throws IOException {
            String convert;
            if (t10 != null && (convert = this.f46007b.convert(t10)) != null) {
                sVar.a(this.f46006a, convert, this.f46008c);
            }
        }
    }

    static final class e<T> extends p<Map<String, T>> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f46009a;

        /* renamed from: b  reason: collision with root package name */
        private final int f46010b;

        /* renamed from: c  reason: collision with root package name */
        private final f<T, String> f46011c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f46012d;

        e(Method method, int i10, f<T, String> fVar, boolean z10) {
            this.f46009a = method;
            this.f46010b = i10;
            this.f46011c = fVar;
            this.f46012d = z10;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: d */
        public void a(s sVar, Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry next : map.entrySet()) {
                    String str = (String) next.getKey();
                    if (str != null) {
                        Object value = next.getValue();
                        if (value != null) {
                            String convert = this.f46011c.convert(value);
                            if (convert != null) {
                                sVar.a(str, convert, this.f46012d);
                            } else {
                                Method method = this.f46009a;
                                int i10 = this.f46010b;
                                throw z.o(method, i10, "Field map value '" + value + "' converted to null by " + this.f46011c.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                            }
                        } else {
                            Method method2 = this.f46009a;
                            int i11 = this.f46010b;
                            throw z.o(method2, i11, "Field map contained null value for key '" + str + "'.", new Object[0]);
                        }
                    } else {
                        throw z.o(this.f46009a, this.f46010b, "Field map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw z.o(this.f46009a, this.f46010b, "Field map was null.", new Object[0]);
        }
    }

    static final class f<T> extends p<T> {

        /* renamed from: a  reason: collision with root package name */
        private final String f46013a;

        /* renamed from: b  reason: collision with root package name */
        private final f<T, String> f46014b;

        f(String str, f<T, String> fVar) {
            Objects.requireNonNull(str, "name == null");
            this.f46013a = str;
            this.f46014b = fVar;
        }

        /* access modifiers changed from: package-private */
        public void a(s sVar, T t10) throws IOException {
            String convert;
            if (t10 != null && (convert = this.f46014b.convert(t10)) != null) {
                sVar.b(this.f46013a, convert);
            }
        }
    }

    static final class g<T> extends p<Map<String, T>> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f46015a;

        /* renamed from: b  reason: collision with root package name */
        private final int f46016b;

        /* renamed from: c  reason: collision with root package name */
        private final f<T, String> f46017c;

        g(Method method, int i10, f<T, String> fVar) {
            this.f46015a = method;
            this.f46016b = i10;
            this.f46017c = fVar;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: d */
        public void a(s sVar, Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry next : map.entrySet()) {
                    String str = (String) next.getKey();
                    if (str != null) {
                        Object value = next.getValue();
                        if (value != null) {
                            sVar.b(str, this.f46017c.convert(value));
                        } else {
                            Method method = this.f46015a;
                            int i10 = this.f46016b;
                            throw z.o(method, i10, "Header map contained null value for key '" + str + "'.", new Object[0]);
                        }
                    } else {
                        throw z.o(this.f46015a, this.f46016b, "Header map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw z.o(this.f46015a, this.f46016b, "Header map was null.", new Object[0]);
        }
    }

    static final class h extends p<Headers> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f46018a;

        /* renamed from: b  reason: collision with root package name */
        private final int f46019b;

        h(Method method, int i10) {
            this.f46018a = method;
            this.f46019b = i10;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: d */
        public void a(s sVar, Headers headers) {
            if (headers != null) {
                sVar.c(headers);
                return;
            }
            throw z.o(this.f46018a, this.f46019b, "Headers parameter must not be null.", new Object[0]);
        }
    }

    static final class i<T> extends p<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f46020a;

        /* renamed from: b  reason: collision with root package name */
        private final int f46021b;

        /* renamed from: c  reason: collision with root package name */
        private final Headers f46022c;

        /* renamed from: d  reason: collision with root package name */
        private final f<T, RequestBody> f46023d;

        i(Method method, int i10, Headers headers, f<T, RequestBody> fVar) {
            this.f46020a = method;
            this.f46021b = i10;
            this.f46022c = headers;
            this.f46023d = fVar;
        }

        /* access modifiers changed from: package-private */
        public void a(s sVar, T t10) {
            if (t10 != null) {
                try {
                    sVar.d(this.f46022c, this.f46023d.convert(t10));
                } catch (IOException e10) {
                    Method method = this.f46020a;
                    int i10 = this.f46021b;
                    throw z.o(method, i10, "Unable to convert " + t10 + " to RequestBody", e10);
                }
            }
        }
    }

    static final class j<T> extends p<Map<String, T>> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f46024a;

        /* renamed from: b  reason: collision with root package name */
        private final int f46025b;

        /* renamed from: c  reason: collision with root package name */
        private final f<T, RequestBody> f46026c;

        /* renamed from: d  reason: collision with root package name */
        private final String f46027d;

        j(Method method, int i10, f<T, RequestBody> fVar, String str) {
            this.f46024a = method;
            this.f46025b = i10;
            this.f46026c = fVar;
            this.f46027d = str;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: d */
        public void a(s sVar, Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry next : map.entrySet()) {
                    String str = (String) next.getKey();
                    if (str != null) {
                        Object value = next.getValue();
                        if (value != null) {
                            sVar.d(Headers.of(HttpHeaders.CONTENT_DISPOSITION, "form-data; name=\"" + str + "\"", "Content-Transfer-Encoding", this.f46027d), this.f46026c.convert(value));
                        } else {
                            Method method = this.f46024a;
                            int i10 = this.f46025b;
                            throw z.o(method, i10, "Part map contained null value for key '" + str + "'.", new Object[0]);
                        }
                    } else {
                        throw z.o(this.f46024a, this.f46025b, "Part map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw z.o(this.f46024a, this.f46025b, "Part map was null.", new Object[0]);
        }
    }

    static final class k<T> extends p<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f46028a;

        /* renamed from: b  reason: collision with root package name */
        private final int f46029b;

        /* renamed from: c  reason: collision with root package name */
        private final String f46030c;

        /* renamed from: d  reason: collision with root package name */
        private final f<T, String> f46031d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f46032e;

        k(Method method, int i10, String str, f<T, String> fVar, boolean z10) {
            this.f46028a = method;
            this.f46029b = i10;
            Objects.requireNonNull(str, "name == null");
            this.f46030c = str;
            this.f46031d = fVar;
            this.f46032e = z10;
        }

        /* access modifiers changed from: package-private */
        public void a(s sVar, T t10) throws IOException {
            if (t10 != null) {
                sVar.f(this.f46030c, this.f46031d.convert(t10), this.f46032e);
                return;
            }
            Method method = this.f46028a;
            int i10 = this.f46029b;
            throw z.o(method, i10, "Path parameter \"" + this.f46030c + "\" value must not be null.", new Object[0]);
        }
    }

    static final class l<T> extends p<T> {

        /* renamed from: a  reason: collision with root package name */
        private final String f46033a;

        /* renamed from: b  reason: collision with root package name */
        private final f<T, String> f46034b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f46035c;

        l(String str, f<T, String> fVar, boolean z10) {
            Objects.requireNonNull(str, "name == null");
            this.f46033a = str;
            this.f46034b = fVar;
            this.f46035c = z10;
        }

        /* access modifiers changed from: package-private */
        public void a(s sVar, T t10) throws IOException {
            String convert;
            if (t10 != null && (convert = this.f46034b.convert(t10)) != null) {
                sVar.g(this.f46033a, convert, this.f46035c);
            }
        }
    }

    static final class m<T> extends p<Map<String, T>> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f46036a;

        /* renamed from: b  reason: collision with root package name */
        private final int f46037b;

        /* renamed from: c  reason: collision with root package name */
        private final f<T, String> f46038c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f46039d;

        m(Method method, int i10, f<T, String> fVar, boolean z10) {
            this.f46036a = method;
            this.f46037b = i10;
            this.f46038c = fVar;
            this.f46039d = z10;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: d */
        public void a(s sVar, Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry next : map.entrySet()) {
                    String str = (String) next.getKey();
                    if (str != null) {
                        Object value = next.getValue();
                        if (value != null) {
                            String convert = this.f46038c.convert(value);
                            if (convert != null) {
                                sVar.g(str, convert, this.f46039d);
                            } else {
                                Method method = this.f46036a;
                                int i10 = this.f46037b;
                                throw z.o(method, i10, "Query map value '" + value + "' converted to null by " + this.f46038c.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                            }
                        } else {
                            Method method2 = this.f46036a;
                            int i11 = this.f46037b;
                            throw z.o(method2, i11, "Query map contained null value for key '" + str + "'.", new Object[0]);
                        }
                    } else {
                        throw z.o(this.f46036a, this.f46037b, "Query map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw z.o(this.f46036a, this.f46037b, "Query map was null", new Object[0]);
        }
    }

    static final class n<T> extends p<T> {

        /* renamed from: a  reason: collision with root package name */
        private final f<T, String> f46040a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f46041b;

        n(f<T, String> fVar, boolean z10) {
            this.f46040a = fVar;
            this.f46041b = z10;
        }

        /* access modifiers changed from: package-private */
        public void a(s sVar, T t10) throws IOException {
            if (t10 != null) {
                sVar.g(this.f46040a.convert(t10), (String) null, this.f46041b);
            }
        }
    }

    static final class o extends p<MultipartBody.Part> {

        /* renamed from: a  reason: collision with root package name */
        static final o f46042a = new o();

        private o() {
        }

        /* access modifiers changed from: package-private */
        /* renamed from: d */
        public void a(s sVar, MultipartBody.Part part) {
            if (part != null) {
                sVar.e(part);
            }
        }
    }

    /* renamed from: retrofit2.p$p  reason: collision with other inner class name */
    static final class C0853p extends p<Object> {

        /* renamed from: a  reason: collision with root package name */
        private final Method f46043a;

        /* renamed from: b  reason: collision with root package name */
        private final int f46044b;

        C0853p(Method method, int i10) {
            this.f46043a = method;
            this.f46044b = i10;
        }

        /* access modifiers changed from: package-private */
        public void a(s sVar, Object obj) {
            if (obj != null) {
                sVar.m(obj);
                return;
            }
            throw z.o(this.f46043a, this.f46044b, "@Url parameter is null.", new Object[0]);
        }
    }

    static final class q<T> extends p<T> {

        /* renamed from: a  reason: collision with root package name */
        final Class<T> f46045a;

        q(Class<T> cls) {
            this.f46045a = cls;
        }

        /* access modifiers changed from: package-private */
        public void a(s sVar, T t10) {
            sVar.h(this.f46045a, t10);
        }
    }

    p() {
    }

    /* access modifiers changed from: package-private */
    public abstract void a(s sVar, T t10) throws IOException;

    /* access modifiers changed from: package-private */
    public final p<Object> b() {
        return new b();
    }

    /* access modifiers changed from: package-private */
    public final p<Iterable<T>> c() {
        return new a();
    }
}
