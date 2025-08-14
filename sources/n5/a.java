package n5;

import c5.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ln.x;
import nn.u;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.h;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eB\t\b\u0016¢\u0006\u0004\b\r\u0010\u000fJ)\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000b\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Ln5/a;", "Ln5/e;", "", "url", "", "Lc5/e;", "headers", "Ln5/d;", "a", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lokhttp3/WebSocket$Factory;", "Lokhttp3/WebSocket$Factory;", "webSocketFactory", "<init>", "(Lokhttp3/WebSocket$Factory;)V", "()V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class a implements e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final WebSocket.Factory f12788a;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @f(c = "com.apollographql.apollo3.network.ws.DefaultWebSocketEngine", f = "OkHttpWebSocketEngine.kt", l = {74}, m = "open")
    /* renamed from: n5.a$a  reason: collision with other inner class name */
    static final class C0172a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f12789q;

        /* renamed from: r  reason: collision with root package name */
        Object f12790r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f12791s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ a f12792t;

        /* renamed from: u  reason: collision with root package name */
        int f12793u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0172a(a aVar, kotlin.coroutines.d<? super C0172a> dVar) {
            super(dVar);
            this.f12792t = aVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12791s = obj;
            this.f12793u |= Integer.MIN_VALUE;
            return this.f12792t.a((String) null, (List<e>) null, this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "b", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 5, 1})
    static final class b extends t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ WebSocket f12794l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(WebSocket webSocket) {
            super(1);
            this.f12794l = webSocket;
        }

        public final void b(Throwable th2) {
            this.f12794l.close(1001, (String) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Throwable) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016J\"\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J \u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\bH\u0016J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\bH\u0016¨\u0006\u0015"}, d2 = {"n5/a$d", "Lokhttp3/WebSocketListener;", "Lokhttp3/WebSocket;", "webSocket", "Lokhttp3/Response;", "response", "", "onOpen", "", "text", "onMessage", "Lokio/h;", "bytes", "", "t", "onFailure", "", "code", "reason", "onClosing", "onClosed", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
    public static final class d extends WebSocketListener {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ x<Unit> f12797c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ j5.b<String> f12798d;

        d(x<Unit> xVar, j5.b<String> bVar) {
            this.f12797c = xVar;
            this.f12798d = bVar;
        }

        public void onClosed(@NotNull WebSocket webSocket, int i10, @NotNull String str) {
            u.a.a(this.f12798d, (Throwable) null, 1, (Object) null);
        }

        public void onClosing(@NotNull WebSocket webSocket, int i10, @NotNull String str) {
            this.f12797c.c0(Unit.f39065a);
            this.f12798d.s(new h5.e(i10, str, (Throwable) null, 4, (DefaultConstructorMarker) null));
        }

        public void onFailure(@NotNull WebSocket webSocket, @NotNull Throwable th2, Response response) {
            this.f12797c.c0(Unit.f39065a);
            this.f12798d.s(th2);
        }

        public void onMessage(@NotNull WebSocket webSocket, @NotNull String str) {
            this.f12798d.k(str);
        }

        public void onOpen(@NotNull WebSocket webSocket, @NotNull Response response) {
            this.f12797c.c0(Unit.f39065a);
        }

        public void onMessage(@NotNull WebSocket webSocket, @NotNull h hVar) {
            this.f12798d.k(hVar.C());
        }
    }

    public a(@NotNull WebSocket.Factory factory) {
        this.f12788a = factory;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull java.lang.String r7, @org.jetbrains.annotations.NotNull java.util.List<c5.e> r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super n5.d> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof n5.a.C0172a
            if (r0 == 0) goto L_0x0013
            r0 = r9
            n5.a$a r0 = (n5.a.C0172a) r0
            int r1 = r0.f12793u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f12793u = r1
            goto L_0x0018
        L_0x0013:
            n5.a$a r0 = new n5.a$a
            r0.<init>(r6, r9)
        L_0x0018:
            java.lang.Object r9 = r0.f12791s
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f12793u
            r3 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            java.lang.Object r7 = r0.f12790r
            okhttp3.WebSocket r7 = (okhttp3.WebSocket) r7
            java.lang.Object r8 = r0.f12789q
            j5.b r8 = (j5.b) r8
            sk.u.b(r9)
            goto L_0x007c
        L_0x0031:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0039:
            sk.u.b(r9)
            j5.b r9 = new j5.b
            r2 = 2147483647(0x7fffffff, float:NaN)
            r4 = 6
            r5 = 0
            nn.d r2 = nn.g.b(r2, r5, r5, r4, r5)
            r9.<init>(r2)
            ln.x r2 = ln.z.b(r5, r3, r5)
            okhttp3.Request$Builder r4 = new okhttp3.Request$Builder
            r4.<init>()
            okhttp3.Request$Builder r7 = r4.url((java.lang.String) r7)
            okhttp3.Headers r8 = l5.b.b(r8)
            okhttp3.Request$Builder r7 = r7.headers(r8)
            okhttp3.Request r7 = r7.build()
            okhttp3.WebSocket$Factory r8 = r6.f12788a
            n5.a$d r4 = new n5.a$d
            r4.<init>(r2, r9)
            okhttp3.WebSocket r7 = r8.newWebSocket(r7, r4)
            r0.f12789q = r9
            r0.f12790r = r7
            r0.f12793u = r3
            java.lang.Object r8 = r2.L(r0)
            if (r8 != r1) goto L_0x007b
            return r1
        L_0x007b:
            r8 = r9
        L_0x007c:
            n5.a$b r9 = new n5.a$b
            r9.<init>(r7)
            r8.b(r9)
            n5.a$c r9 = new n5.a$c
            r9.<init>(r8, r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.a.a(java.lang.String, java.util.List, kotlin.coroutines.d):java.lang.Object");
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0013\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"n5/a$c", "Ln5/d;", "", "c", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lokio/h;", "data", "", "send", "string", "close", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
    public static final class c implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j5.b<String> f12795a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ WebSocket f12796b;

        c(j5.b<String> bVar, WebSocket webSocket) {
            this.f12795a = bVar;
            this.f12796b = webSocket;
        }

        public Object c(@NotNull kotlin.coroutines.d<? super String> dVar) {
            return this.f12795a.c(dVar);
        }

        public void close() {
            this.f12796b.close(1000, (String) null);
        }

        public void send(@NotNull h hVar) {
            if (!this.f12796b.send(hVar)) {
                u.a.a(this.f12795a, (Throwable) null, 1, (Object) null);
            }
        }

        public void send(@NotNull String str) {
            if (!this.f12796b.send(str)) {
                u.a.a(this.f12795a, (Throwable) null, 1, (Object) null);
            }
        }
    }

    public a() {
        this(new OkHttpClient());
    }
}
