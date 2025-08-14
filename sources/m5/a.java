package m5;

import c5.d;
import c5.e;
import c5.g;
import c5.h;
import c5.j;
import c5.k;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import h5.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.h0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import kotlin.ranges.IntRange;
import ln.p;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.f;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

@Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\f\u0010\u0010B\u0013\b\u0016\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\f\u0010\u0013B\u0019\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\f\u0010\u0016J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\n\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Lm5/a;", "Lm5/c;", "Lc5/h;", "request", "Lc5/j;", "a", "(Lc5/h;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "dispose", "Lokhttp3/Call$Factory;", "Lokhttp3/Call$Factory;", "httpCallFactory", "<init>", "(Lokhttp3/Call$Factory;)V", "Lokhttp3/OkHttpClient;", "okHttpClient", "(Lokhttp3/OkHttpClient;)V", "", "timeoutMillis", "(J)V", "connectTimeout", "readTimeout", "(JJ)V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class a implements c {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Call.Factory f12362a;

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "b", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 5, 1})
    /* renamed from: m5.a$a  reason: collision with other inner class name */
    static final class C0164a extends t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Call f12363l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0164a(Call call) {
            super(1);
            this.f12363l = call;
        }

        public final void b(Throwable th2) {
            this.f12363l.cancel();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Throwable) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\f"}, d2 = {"m5/a$b", "Lokhttp3/RequestBody;", "Lokhttp3/MediaType;", "contentType", "", "contentLength", "", "isOneShot", "Lokio/f;", "sink", "", "writeTo", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
    public static final class b extends RequestBody {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f12364a;

        b(d dVar) {
            this.f12364a = dVar;
        }

        public long contentLength() {
            return this.f12364a.getContentLength();
        }

        @NotNull
        public MediaType contentType() {
            return MediaType.Companion.get(this.f12364a.getContentType());
        }

        public boolean isOneShot() {
            return this.f12364a instanceof k;
        }

        public void writeTo(@NotNull f fVar) {
            this.f12364a.a(fVar);
        }
    }

    public a(@NotNull Call.Factory factory) {
        this.f12362a = factory;
    }

    public Object a(@NotNull h hVar, @NotNull kotlin.coroutines.d<? super j> dVar) {
        boolean z10 = true;
        p pVar = new p(c.d(dVar), 1);
        pVar.C();
        Request.Builder headers = new Request.Builder().url(hVar.d()).headers(l5.b.b(hVar.b()));
        if (hVar.c() == g.Get) {
            headers.get();
        } else {
            d a10 = hVar.a();
            if (a10 == null) {
                z10 = false;
            }
            if (z10) {
                headers.post(new b(a10));
            } else {
                throw new IllegalStateException("HTTP POST requires a request body".toString());
            }
        }
        Call newCall = this.f12362a.newCall(headers.build());
        pVar.e(new C0164a(newCall));
        Response response = null;
        try {
            response = FirebasePerfOkHttpClient.execute(newCall);
            e = null;
        } catch (IOException e10) {
            e = e10;
        }
        if (e != null) {
            t.a aVar = sk.t.f39789b;
            pVar.resumeWith(sk.t.b(u.a(new c("Failed to execute GraphQL http network request", e))));
        } else {
            t.a aVar2 = sk.t.f39789b;
            j.a b10 = new j.a(response.code()).b(response.body().source());
            Headers headers2 = response.headers();
            IntRange r10 = m.r(0, headers2.size());
            ArrayList arrayList = new ArrayList(s.u(r10, 10));
            Iterator it = r10.iterator();
            while (it.hasNext()) {
                int nextInt = ((h0) it).nextInt();
                arrayList.add(new e(headers2.name(nextInt), headers2.value(nextInt)));
            }
            Object b11 = sk.t.b(b10.a(arrayList).c());
            u.b(b11);
            pVar.resumeWith(sk.t.b(b11));
        }
        Object z11 = pVar.z();
        if (z11 == d.f()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return z11;
    }

    public void dispose() {
    }

    public a(@NotNull OkHttpClient okHttpClient) {
        this((Call.Factory) okHttpClient);
    }

    public a(long j10) {
        this(j10, j10);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 60000 : j10);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a(long r3, long r5) {
        /*
            r2 = this;
            okhttp3.OkHttpClient$Builder r0 = new okhttp3.OkHttpClient$Builder
            r0.<init>()
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS
            okhttp3.OkHttpClient$Builder r3 = r0.connectTimeout(r3, r1)
            okhttp3.OkHttpClient$Builder r3 = r3.readTimeout(r5, r1)
            okhttp3.OkHttpClient r3 = r3.build()
            r2.<init>((okhttp3.OkHttpClient) r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m5.a.<init>(long, long):void");
    }
}
