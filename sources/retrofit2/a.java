package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Unit;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.f;
import xo.w;

final class a extends f.a {

    /* renamed from: a  reason: collision with root package name */
    private boolean f45931a = true;

    /* renamed from: retrofit2.a$a  reason: collision with other inner class name */
    static final class C0851a implements f<ResponseBody, ResponseBody> {

        /* renamed from: a  reason: collision with root package name */
        static final C0851a f45932a = new C0851a();

        C0851a() {
        }

        /* renamed from: a */
        public ResponseBody convert(ResponseBody responseBody) throws IOException {
            try {
                return z.a(responseBody);
            } finally {
                responseBody.close();
            }
        }
    }

    static final class b implements f<RequestBody, RequestBody> {

        /* renamed from: a  reason: collision with root package name */
        static final b f45933a = new b();

        b() {
        }

        /* renamed from: a */
        public RequestBody convert(RequestBody requestBody) {
            return requestBody;
        }
    }

    static final class c implements f<ResponseBody, ResponseBody> {

        /* renamed from: a  reason: collision with root package name */
        static final c f45934a = new c();

        c() {
        }

        /* renamed from: a */
        public ResponseBody convert(ResponseBody responseBody) {
            return responseBody;
        }
    }

    static final class d implements f<Object, String> {

        /* renamed from: a  reason: collision with root package name */
        static final d f45935a = new d();

        d() {
        }

        /* renamed from: a */
        public String convert(Object obj) {
            return obj.toString();
        }
    }

    static final class e implements f<ResponseBody, Unit> {

        /* renamed from: a  reason: collision with root package name */
        static final e f45936a = new e();

        e() {
        }

        /* renamed from: a */
        public Unit convert(ResponseBody responseBody) {
            responseBody.close();
            return Unit.f39065a;
        }
    }

    static final class f implements f<ResponseBody, Void> {

        /* renamed from: a  reason: collision with root package name */
        static final f f45937a = new f();

        f() {
        }

        /* renamed from: a */
        public Void convert(ResponseBody responseBody) {
            responseBody.close();
            return null;
        }
    }

    a() {
    }

    public f<?, RequestBody> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, v vVar) {
        if (RequestBody.class.isAssignableFrom(z.h(type))) {
            return b.f45933a;
        }
        return null;
    }

    public f<ResponseBody, ?> d(Type type, Annotation[] annotationArr, v vVar) {
        if (type == ResponseBody.class) {
            if (z.l(annotationArr, w.class)) {
                return c.f45934a;
            }
            return C0851a.f45932a;
        } else if (type == Void.class) {
            return f.f45937a;
        } else {
            if (!this.f45931a || type != Unit.class) {
                return null;
            }
            try {
                return e.f45936a;
            } catch (NoClassDefFoundError unused) {
                this.f45931a = false;
                return null;
            }
        }
    }
}
