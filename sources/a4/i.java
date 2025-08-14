package a4;

import a4.g;
import android.webkit.MimeTypeMap;
import androidx.annotation.VisibleForTesting;
import g4.g;
import k4.e;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import z3.j;

@Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b \u0018\u0000 \u001c*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0017B\u000f\u0012\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u0005\u001a\u00020\u0004*\u00028\u0000H&¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"La4/i;", "", "T", "La4/g;", "Lokhttp3/HttpUrl;", "f", "(Ljava/lang/Object;)Lokhttp3/HttpUrl;", "Lx3/a;", "pool", "data", "Lg4/g;", "size", "Lz3/j;", "options", "La4/f;", "c", "(Lx3/a;Ljava/lang/Object;Lg4/g;Lz3/j;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lokhttp3/ResponseBody;", "body", "", "e", "(Lokhttp3/HttpUrl;Lokhttp3/ResponseBody;)Ljava/lang/String;", "Lokhttp3/Call$Factory;", "a", "Lokhttp3/Call$Factory;", "callFactory", "<init>", "(Lokhttp3/Call$Factory;)V", "d", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public abstract class i<T> implements g<T> {

    /* renamed from: b  reason: collision with root package name */
    private static final CacheControl f297b = new CacheControl.Builder().noCache().noStore().build();

    /* renamed from: c  reason: collision with root package name */
    private static final CacheControl f298c = new CacheControl.Builder().noCache().onlyIfCached().build();

    /* renamed from: d  reason: collision with root package name */
    public static final a f299d = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Call.Factory f300a;

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0006\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00078\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"La4/i$a;", "", "Lokhttp3/CacheControl;", "kotlin.jvm.PlatformType", "CACHE_CONTROL_FORCE_NETWORK_NO_CACHE", "Lokhttp3/CacheControl;", "CACHE_CONTROL_NO_NETWORK_NO_CACHE", "", "MIME_TYPE_TEXT_PLAIN", "Ljava/lang/String;", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH@"}, d2 = {"", "T", "Lx3/a;", "pool", "data", "Lg4/g;", "size", "Lz3/j;", "options", "Lkotlin/coroutines/d;", "La4/f;", "continuation", "fetch"}, k = 3, mv = {1, 4, 0})
    @f(c = "coil.fetch.HttpFetcher", f = "HttpFetcher.kt", l = {108}, m = "fetch$suspendImpl")
    static final class b extends d {
        Object A;
        boolean B;
        boolean C;

        /* renamed from: q  reason: collision with root package name */
        /* synthetic */ Object f301q;

        /* renamed from: r  reason: collision with root package name */
        int f302r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ i f303s;

        /* renamed from: t  reason: collision with root package name */
        Object f304t;

        /* renamed from: u  reason: collision with root package name */
        Object f305u;

        /* renamed from: v  reason: collision with root package name */
        Object f306v;

        /* renamed from: w  reason: collision with root package name */
        Object f307w;

        /* renamed from: x  reason: collision with root package name */
        Object f308x;

        /* renamed from: y  reason: collision with root package name */
        Object f309y;

        /* renamed from: z  reason: collision with root package name */
        Object f310z;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(i iVar, kotlin.coroutines.d dVar) {
            super(dVar);
            this.f303s = iVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f301q = obj;
            this.f302r |= Integer.MIN_VALUE;
            return i.d(this.f303s, (x3.a) null, (Object) null, (g) null, (j) null, this);
        }
    }

    public i(@NotNull Call.Factory factory) {
        this.f300a = factory;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ java.lang.Object d(a4.i r9, x3.a r10, java.lang.Object r11, g4.g r12, z3.j r13, kotlin.coroutines.d r14) {
        /*
            boolean r0 = r14 instanceof a4.i.b
            if (r0 == 0) goto L_0x0013
            r0 = r14
            a4.i$b r0 = (a4.i.b) r0
            int r1 = r0.f302r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f302r = r1
            goto L_0x0018
        L_0x0013:
            a4.i$b r0 = new a4.i$b
            r0.<init>(r9, r14)
        L_0x0018:
            java.lang.Object r14 = r0.f301q
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f302r
            r3 = 1
            if (r2 == 0) goto L_0x0052
            if (r2 != r3) goto L_0x004a
            java.lang.Object r9 = r0.A
            okhttp3.Call r9 = (okhttp3.Call) r9
            java.lang.Object r9 = r0.f310z
            okhttp3.Request$Builder r9 = (okhttp3.Request.Builder) r9
            java.lang.Object r9 = r0.f309y
            okhttp3.HttpUrl r9 = (okhttp3.HttpUrl) r9
            java.lang.Object r10 = r0.f308x
            z3.j r10 = (z3.j) r10
            java.lang.Object r10 = r0.f307w
            g4.g r10 = (g4.g) r10
            java.lang.Object r10 = r0.f305u
            x3.a r10 = (x3.a) r10
            java.lang.Object r10 = r0.f304t
            a4.i r10 = (a4.i) r10
            sk.u.b(r14)
            r8 = r14
            r14 = r9
            r9 = r10
            r10 = r8
            goto L_0x00ee
        L_0x004a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0052:
            sk.u.b(r14)
            okhttp3.HttpUrl r14 = r9.f(r11)
            okhttp3.Request$Builder r2 = new okhttp3.Request$Builder
            r2.<init>()
            okhttp3.Request$Builder r2 = r2.url((okhttp3.HttpUrl) r14)
            okhttp3.Headers r4 = r13.g()
            okhttp3.Request$Builder r2 = r2.headers(r4)
            f4.b r4 = r13.h()
            boolean r4 = r4.getReadEnabled()
            f4.b r5 = r13.f()
            boolean r5 = r5.getReadEnabled()
            if (r4 != 0) goto L_0x0084
            if (r5 == 0) goto L_0x0084
            okhttp3.CacheControl r6 = okhttp3.CacheControl.FORCE_CACHE
            r2.cacheControl(r6)
            goto L_0x00a7
        L_0x0084:
            if (r4 == 0) goto L_0x009e
            if (r5 != 0) goto L_0x009e
            f4.b r6 = r13.f()
            boolean r6 = r6.getWriteEnabled()
            if (r6 == 0) goto L_0x0098
            okhttp3.CacheControl r6 = okhttp3.CacheControl.FORCE_NETWORK
            r2.cacheControl(r6)
            goto L_0x00a7
        L_0x0098:
            okhttp3.CacheControl r6 = f297b
            r2.cacheControl(r6)
            goto L_0x00a7
        L_0x009e:
            if (r4 != 0) goto L_0x00a7
            if (r5 != 0) goto L_0x00a7
            okhttp3.CacheControl r6 = f298c
            r2.cacheControl(r6)
        L_0x00a7:
            okhttp3.Call$Factory r6 = r9.f300a
            okhttp3.Request r7 = r2.build()
            okhttp3.Call r6 = r6.newCall(r7)
            r0.f304t = r9
            r0.f305u = r10
            r0.f306v = r11
            r0.f307w = r12
            r0.f308x = r13
            r0.f309y = r14
            r0.f310z = r2
            r0.B = r4
            r0.C = r5
            r0.A = r6
            r0.f302r = r3
            ln.p r10 = new ln.p
            kotlin.coroutines.d r11 = vk.c.d(r0)
            r10.<init>(r11, r3)
            r10.C()
            k4.j r11 = new k4.j
            r11.<init>(r6, r10)
            com.google.firebase.perf.network.FirebasePerfOkHttpClient.enqueue(r6, r11)
            r10.e(r11)
            java.lang.Object r10 = r10.z()
            java.lang.Object r11 = vk.d.f()
            if (r10 != r11) goto L_0x00eb
            kotlin.coroutines.jvm.internal.h.c(r0)
        L_0x00eb:
            if (r10 != r1) goto L_0x00ee
            return r1
        L_0x00ee:
            okhttp3.Response r10 = (okhttp3.Response) r10
            boolean r11 = r10.isSuccessful()
            if (r11 != 0) goto L_0x0105
            okhttp3.ResponseBody r9 = r10.body()
            if (r9 == 0) goto L_0x00ff
            r9.close()
        L_0x00ff:
            e4.b r9 = new e4.b
            r9.<init>(r10)
            throw r9
        L_0x0105:
            okhttp3.ResponseBody r11 = r10.body()
            if (r11 == 0) goto L_0x0124
            a4.m r12 = new a4.m
            okio.g r13 = r11.source()
            java.lang.String r9 = r9.e(r14, r11)
            okhttp3.Response r10 = r10.cacheResponse()
            if (r10 == 0) goto L_0x011e
            z3.b r10 = z3.b.DISK
            goto L_0x0120
        L_0x011e:
            z3.b r10 = z3.b.NETWORK
        L_0x0120:
            r12.<init>(r13, r9, r10)
            return r12
        L_0x0124:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Null response body!"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: a4.i.d(a4.i, x3.a, java.lang.Object, g4.g, z3.j, kotlin.coroutines.d):java.lang.Object");
    }

    public boolean a(@NotNull T t10) {
        return g.a.a(this, t10);
    }

    public Object c(@NotNull x3.a aVar, @NotNull T t10, @NotNull g4.g gVar, @NotNull j jVar, @NotNull kotlin.coroutines.d<? super f> dVar) {
        return d(this, aVar, t10, gVar, jVar, dVar);
    }

    @VisibleForTesting
    public final String e(@NotNull HttpUrl httpUrl, @NotNull ResponseBody responseBody) {
        String str;
        String e10;
        MediaType contentType = responseBody.contentType();
        if (contentType != null) {
            str = contentType.toString();
        } else {
            str = null;
        }
        if ((str == null || r.R(str, "text/plain", false, 2, (Object) null)) && (e10 = e.e(MimeTypeMap.getSingleton(), httpUrl.toString())) != null) {
            return e10;
        }
        if (str != null) {
            return s.h1(str, ';', (String) null, 2, (Object) null);
        }
        return null;
    }

    @NotNull
    public abstract HttpUrl f(@NotNull T t10);
}
