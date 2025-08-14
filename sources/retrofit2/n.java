package retrofit2;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.util.Objects;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.c0;
import okio.d0;
import okio.e;
import okio.g;
import okio.k;
import okio.p;

final class n<T> implements b<T> {

    /* renamed from: a  reason: collision with root package name */
    private final t f45983a;

    /* renamed from: b  reason: collision with root package name */
    private final Object[] f45984b;

    /* renamed from: c  reason: collision with root package name */
    private final Call.Factory f45985c;

    /* renamed from: d  reason: collision with root package name */
    private final f<ResponseBody, T> f45986d;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f45987e;

    /* renamed from: f  reason: collision with root package name */
    private Call f45988f;

    /* renamed from: g  reason: collision with root package name */
    private Throwable f45989g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f45990h;

    class a implements Callback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f45991a;

        a(d dVar) {
            this.f45991a = dVar;
        }

        private void a(Throwable th2) {
            try {
                this.f45991a.onFailure(n.this, th2);
            } catch (Throwable th3) {
                z.s(th3);
                th3.printStackTrace();
            }
        }

        public void onFailure(Call call, IOException iOException) {
            a(iOException);
        }

        public void onResponse(Call call, Response response) {
            try {
                try {
                    this.f45991a.onResponse(n.this, n.this.e(response));
                } catch (Throwable th2) {
                    z.s(th2);
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                z.s(th3);
                a(th3);
            }
        }
    }

    static final class b extends ResponseBody {

        /* renamed from: a  reason: collision with root package name */
        private final ResponseBody f45993a;

        /* renamed from: b  reason: collision with root package name */
        private final g f45994b;

        /* renamed from: c  reason: collision with root package name */
        IOException f45995c;

        class a extends k {
            a(c0 c0Var) {
                super(c0Var);
            }

            public long read(e eVar, long j10) throws IOException {
                try {
                    return super.read(eVar, j10);
                } catch (IOException e10) {
                    b.this.f45995c = e10;
                    throw e10;
                }
            }
        }

        b(ResponseBody responseBody) {
            this.f45993a = responseBody;
            this.f45994b = p.d(new a(responseBody.source()));
        }

        /* access modifiers changed from: package-private */
        public void a() throws IOException {
            IOException iOException = this.f45995c;
            if (iOException != null) {
                throw iOException;
            }
        }

        public void close() {
            this.f45993a.close();
        }

        public long contentLength() {
            return this.f45993a.contentLength();
        }

        public MediaType contentType() {
            return this.f45993a.contentType();
        }

        public g source() {
            return this.f45994b;
        }
    }

    static final class c extends ResponseBody {

        /* renamed from: a  reason: collision with root package name */
        private final MediaType f45997a;

        /* renamed from: b  reason: collision with root package name */
        private final long f45998b;

        c(MediaType mediaType, long j10) {
            this.f45997a = mediaType;
            this.f45998b = j10;
        }

        public long contentLength() {
            return this.f45998b;
        }

        public MediaType contentType() {
            return this.f45997a;
        }

        public g source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    n(t tVar, Object[] objArr, Call.Factory factory, f<ResponseBody, T> fVar) {
        this.f45983a = tVar;
        this.f45984b = objArr;
        this.f45985c = factory;
        this.f45986d = fVar;
    }

    private Call b() throws IOException {
        Call newCall = this.f45985c.newCall(this.f45983a.a(this.f45984b));
        if (newCall != null) {
            return newCall;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    private Call c() throws IOException {
        Call call = this.f45988f;
        if (call != null) {
            return call;
        }
        Throwable th2 = this.f45989g;
        if (th2 == null) {
            try {
                Call b10 = b();
                this.f45988f = b10;
                return b10;
            } catch (IOException | Error | RuntimeException e10) {
                z.s(e10);
                this.f45989g = e10;
                throw e10;
            }
        } else if (th2 instanceof IOException) {
            throw ((IOException) th2);
        } else if (th2 instanceof RuntimeException) {
            throw ((RuntimeException) th2);
        } else {
            throw ((Error) th2);
        }
    }

    /* renamed from: a */
    public n<T> clone() {
        return new n<>(this.f45983a, this.f45984b, this.f45985c, this.f45986d);
    }

    public void cancel() {
        Call call;
        this.f45987e = true;
        synchronized (this) {
            call = this.f45988f;
        }
        if (call != null) {
            call.cancel();
        }
    }

    /* access modifiers changed from: package-private */
    public u<T> e(Response response) throws IOException {
        ResponseBody body = response.body();
        Response build = response.newBuilder().body(new c(body.contentType(), body.contentLength())).build();
        int code = build.code();
        if (code < 200 || code >= 300) {
            try {
                return u.c(z.a(body), build);
            } finally {
                body.close();
            }
        } else if (code == 204 || code == 205) {
            body.close();
            return u.k(null, build);
        } else {
            b bVar = new b(body);
            try {
                return u.k(this.f45986d.convert(bVar), build);
            } catch (RuntimeException e10) {
                bVar.a();
                throw e10;
            }
        }
    }

    public void enqueue(d<T> dVar) {
        Call call;
        Throwable th2;
        Objects.requireNonNull(dVar, "callback == null");
        synchronized (this) {
            if (!this.f45990h) {
                this.f45990h = true;
                call = this.f45988f;
                th2 = this.f45989g;
                if (call == null && th2 == null) {
                    try {
                        Call b10 = b();
                        this.f45988f = b10;
                        call = b10;
                    } catch (Throwable th3) {
                        th2 = th3;
                        z.s(th2);
                        this.f45989g = th2;
                    }
                }
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (th2 != null) {
            dVar.onFailure(this, th2);
            return;
        }
        if (this.f45987e) {
            call.cancel();
        }
        FirebasePerfOkHttpClient.enqueue(call, new a(dVar));
    }

    public u<T> execute() throws IOException {
        Call c10;
        synchronized (this) {
            if (!this.f45990h) {
                this.f45990h = true;
                c10 = c();
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (this.f45987e) {
            c10.cancel();
        }
        return e(FirebasePerfOkHttpClient.execute(c10));
    }

    public boolean isCanceled() {
        boolean z10 = true;
        if (this.f45987e) {
            return true;
        }
        synchronized (this) {
            Call call = this.f45988f;
            if (call == null || !call.isCanceled()) {
                z10 = false;
            }
        }
        return z10;
    }

    public synchronized boolean isExecuted() {
        return this.f45990h;
    }

    public synchronized Request request() {
        try {
        } catch (IOException e10) {
            throw new RuntimeException("Unable to create request.", e10);
        }
        return c().request();
    }

    public synchronized d0 timeout() {
        try {
        } catch (IOException e10) {
            throw new RuntimeException("Unable to create call.", e10);
        }
        return c().timeout();
    }
}
