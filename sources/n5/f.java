package n5;

import b5.s;
import cl.n;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.w0;
import ln.y1;
import n5.h;
import o5.m;
import on.b0;
import on.d0;
import on.l0;
import on.w;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000±\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0007*\u0001G\u0018\u00002\u00020\u0001:\u0001\u0017B\u0001\b\u0002\u0012\u001c\u0010\u0014\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000f\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001a\u0012\b\b\u0002\u0010!\u001a\u00020\u001e\u0012\b\b\u0002\u0010%\u001a\u00020\"\u0012*\u0010+\u001a&\b\u0001\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010&ø\u0001\u0000¢\u0006\u0004\bK\u0010LJ\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J,\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u000b\"\b\b\u0000\u0010\b*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016R-\u0010\u0014\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000f8\u0002X\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R;\u0010+\u001a&\b\u0001\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010&8\u0002X\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00108\u001a\b\u0012\u0004\u0012\u000201058\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020:098\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010F\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0004¢\u0006\u0006\n\u0004\bH\u0010I\u0002\u0004\n\u0002\b\u0019¨\u0006M"}, d2 = {"Ln5/f;", "Ll5/a;", "Lln/m0;", "scope", "", "g", "(Lln/m0;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lb5/s$a;", "D", "Lb5/f;", "request", "Lon/f;", "Lb5/g;", "a", "dispose", "Lkotlin/Function1;", "Lkotlin/coroutines/d;", "", "", "Lkotlin/jvm/functions/Function1;", "serverUrl", "", "Lc5/e;", "b", "Ljava/util/List;", "headers", "Ln5/e;", "c", "Ln5/e;", "webSocketEngine", "", "d", "J", "idleTimeoutMillis", "Ln5/h$a;", "e", "Ln5/h$a;", "protocolFactory", "Lkotlin/Function3;", "", "", "f", "Lcl/n;", "reopenWhen", "Lnn/d;", "Lo5/f;", "Lnn/d;", "messages", "Lon/w;", "Lo5/d;", "h", "Lon/w;", "mutableEvents", "Lon/b0;", "i", "Lon/b0;", "events", "Lon/l0;", "", "j", "Lon/l0;", "getSubscriptionCount", "()Lon/l0;", "subscriptionCount", "Lj5/c;", "k", "Lj5/c;", "backgroundDispatcher", "l", "Lln/m0;", "coroutineScope", "n5/f$i", "m", "Ln5/f$i;", "listener", "<init>", "(Lkotlin/jvm/functions/Function1;Ljava/util/List;Ln5/e;JLn5/h$a;Lcl/n;)V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class f implements l5.a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Function1<kotlin.coroutines.d<? super String>, Object> f12840a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<c5.e> f12841b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final e f12842c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final long f12843d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final h.a f12844e;

    /* renamed from: f  reason: collision with root package name */
    private final n<Throwable, Long, kotlin.coroutines.d<? super Boolean>, Object> f12845f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final nn.d<o5.f> f12846g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final w<o5.d> f12847h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final b0<o5.d> f12848i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final l0<Integer> f12849j;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final j5.c f12850k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final m0 f12851l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final i f12852m;

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.apollographql.apollo3.network.ws.WebSocketNetworkTransport$1", f = "WebSocketNetworkTransport.kt", l = {98}, m = "invokeSuspend")
    static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f12853q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f12854r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ f f12855s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(f fVar, kotlin.coroutines.d<? super a> dVar) {
            super(2, dVar);
            this.f12855s = fVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            a aVar = new a(this.f12855s, dVar);
            aVar.f12854r = obj;
            return aVar;
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Throwable th2;
            Closeable closeable;
            Object f10 = d.f();
            int i10 = this.f12853q;
            if (i10 == 0) {
                u.b(obj);
                m0 m0Var = (m0) this.f12854r;
                j5.c b10 = this.f12855s.f12850k;
                f fVar = this.f12855s;
                try {
                    this.f12854r = b10;
                    this.f12853q = 1;
                    if (fVar.g(m0Var, this) == f10) {
                        return f10;
                    }
                    closeable = b10;
                } catch (Throwable th3) {
                    th2 = th3;
                    closeable = b10;
                }
            } else if (i10 == 1) {
                closeable = (Closeable) this.f12854r;
                try {
                    u.b(obj);
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            th2 = null;
            Unit unit = Unit.f39065a;
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th5) {
                    if (th2 == null) {
                        th2 = th5;
                    } else {
                        f.a(th2, th5);
                    }
                }
            }
            if (th2 == null) {
                return Unit.f39065a;
            }
            throw th2;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b#\u0010$J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J0\u0010\u0007\u001a\u00020\u00002\u001e\u0010\u0003\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fJ<\u0010\u0016\u001a\u00020\u00002*\u0010\u0015\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0012ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010\u0019\u001a\u00020\u0018R1\u0010\u0003\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00058\u0002@\u0002X\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010!R=\u0010\u0015\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00128\u0002@\u0002X\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0007\u0010\"\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, d2 = {"Ln5/f$b;", "", "", "serverUrl", "e", "Lkotlin/Function1;", "Lkotlin/coroutines/d;", "f", "(Lkotlin/jvm/functions/Function1;)Ln5/f$b;", "Ln5/e;", "webSocketEngine", "g", "", "idleTimeoutMillis", "b", "Ln5/h$a;", "protocolFactory", "c", "Lkotlin/Function3;", "", "", "reopenWhen", "d", "(Lcl/n;)Ln5/f$b;", "Ln5/f;", "a", "Lkotlin/jvm/functions/Function1;", "", "Lc5/e;", "Ljava/util/List;", "headers", "Ln5/e;", "Ljava/lang/Long;", "Ln5/h$a;", "Lcl/n;", "<init>", "()V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private Function1<? super kotlin.coroutines.d<? super String>, ? extends Object> f12856a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private List<c5.e> f12857b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private e f12858c;

        /* renamed from: d  reason: collision with root package name */
        private Long f12859d;

        /* renamed from: e  reason: collision with root package name */
        private h.a f12860e;

        /* renamed from: f  reason: collision with root package name */
        private n<? super Throwable, ? super Long, ? super kotlin.coroutines.d<? super Boolean>, ? extends Object> f12861f;

        @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u000e\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 5, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.apollographql.apollo3.network.ws.WebSocketNetworkTransport$Builder$serverUrl$1$1", f = "WebSocketNetworkTransport.kt", l = {}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d<? super String>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f12862q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ String f12863r;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(String str, kotlin.coroutines.d<? super a> dVar) {
                super(1, dVar);
                this.f12863r = str;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
                return new a(this.f12863r, dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f12862q == 0) {
                    u.b(obj);
                    return this.f12863r;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /* renamed from: l */
            public final Object invoke(kotlin.coroutines.d<? super String> dVar) {
                return ((a) create(dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: n5.h$a} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: n5.c$a} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: n5.c$a} */
        /* JADX WARNING: type inference failed for: r1v5 */
        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final n5.f a() {
            /*
                r18 = this;
                r0 = r18
                n5.f r10 = new n5.f
                kotlin.jvm.functions.Function1<? super kotlin.coroutines.d<? super java.lang.String>, ? extends java.lang.Object> r2 = r0.f12856a
                if (r2 == 0) goto L_0x003b
                java.util.List<c5.e> r3 = r0.f12857b
                n5.e r1 = r0.f12858c
                if (r1 != 0) goto L_0x0013
                n5.a r1 = new n5.a
                r1.<init>()
            L_0x0013:
                r4 = r1
                java.lang.Long r1 = r0.f12859d
                if (r1 == 0) goto L_0x001d
                long r5 = r1.longValue()
                goto L_0x0020
            L_0x001d:
                r5 = 60000(0xea60, double:2.9644E-319)
            L_0x0020:
                n5.h$a r1 = r0.f12860e
                if (r1 != 0) goto L_0x0032
                n5.c$a r1 = new n5.c$a
                r12 = 0
                r14 = 0
                r15 = 0
                r16 = 7
                r17 = 0
                r11 = r1
                r11.<init>(r12, r14, r15, r16, r17)
            L_0x0032:
                r7 = r1
                cl.n<? super java.lang.Throwable, ? super java.lang.Long, ? super kotlin.coroutines.d<? super java.lang.Boolean>, ? extends java.lang.Object> r8 = r0.f12861f
                r9 = 0
                r1 = r10
                r1.<init>(r2, r3, r4, r5, r7, r8, r9)
                return r10
            L_0x003b:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "No serverUrl specified"
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: n5.f.b.a():n5.f");
        }

        @NotNull
        public final b b(long j10) {
            this.f12859d = Long.valueOf(j10);
            return this;
        }

        @NotNull
        public final b c(@NotNull h.a aVar) {
            this.f12860e = aVar;
            return this;
        }

        @NotNull
        public final b d(n<? super Throwable, ? super Long, ? super kotlin.coroutines.d<? super Boolean>, ? extends Object> nVar) {
            this.f12861f = nVar;
            return this;
        }

        @NotNull
        public final b e(@NotNull String str) {
            this.f12856a = new a(str, (kotlin.coroutines.d<? super a>) null);
            return this;
        }

        @NotNull
        public final b f(Function1<? super kotlin.coroutines.d<? super String>, ? extends Object> function1) {
            this.f12856a = function1;
            return this;
        }

        @NotNull
        public final b g(@NotNull e eVar) {
            this.f12858c = eVar;
            return this;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lon/f;", "Lon/g;", "collector", "", "collect", "(Lon/g;Lkotlin/coroutines/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
    public static final class c implements on.f<o5.d> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ on.f f12864a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b5.f f12865b;

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
        public static final class a<T> implements on.g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ on.g f12866a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ b5.f f12867b;

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            @kotlin.coroutines.jvm.internal.f(c = "com.apollographql.apollo3.network.ws.WebSocketNetworkTransport$execute$$inlined$filter$1$2", f = "WebSocketNetworkTransport.kt", l = {223}, m = "emit")
            /* renamed from: n5.f$c$a$a  reason: collision with other inner class name */
            public static final class C0178a extends kotlin.coroutines.jvm.internal.d {

                /* renamed from: q  reason: collision with root package name */
                /* synthetic */ Object f12868q;

                /* renamed from: r  reason: collision with root package name */
                int f12869r;

                /* renamed from: s  reason: collision with root package name */
                final /* synthetic */ a f12870s;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                public C0178a(a aVar, kotlin.coroutines.d dVar) {
                    super(dVar);
                    this.f12870s = aVar;
                }

                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f12868q = obj;
                    this.f12869r |= Integer.MIN_VALUE;
                    return this.f12870s.emit((Object) null, this);
                }
            }

            public a(on.g gVar, b5.f fVar) {
                this.f12866a = gVar;
                this.f12867b = fVar;
            }

            /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(java.lang.Object r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.d r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof n5.f.c.a.C0178a
                    if (r0 == 0) goto L_0x0013
                    r0 = r8
                    n5.f$c$a$a r0 = (n5.f.c.a.C0178a) r0
                    int r1 = r0.f12869r
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.f12869r = r1
                    goto L_0x0018
                L_0x0013:
                    n5.f$c$a$a r0 = new n5.f$c$a$a
                    r0.<init>(r6, r8)
                L_0x0018:
                    java.lang.Object r8 = r0.f12868q
                    java.lang.Object r1 = vk.d.f()
                    int r2 = r0.f12869r
                    r3 = 1
                    if (r2 == 0) goto L_0x0031
                    if (r2 != r3) goto L_0x0029
                    sk.u.b(r8)
                    goto L_0x0062
                L_0x0029:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L_0x0031:
                    sk.u.b(r8)
                    on.g r8 = r6.f12866a
                    r2 = r7
                    o5.d r2 = (o5.d) r2
                    java.lang.String r4 = r2.getId()
                    b5.f r5 = r6.f12867b
                    java.util.UUID r5 = r5.g()
                    java.lang.String r5 = r5.toString()
                    boolean r4 = kotlin.jvm.internal.Intrinsics.a(r4, r5)
                    if (r4 != 0) goto L_0x0056
                    java.lang.String r2 = r2.getId()
                    if (r2 != 0) goto L_0x0054
                    goto L_0x0056
                L_0x0054:
                    r2 = 0
                    goto L_0x0057
                L_0x0056:
                    r2 = 1
                L_0x0057:
                    if (r2 == 0) goto L_0x0062
                    r0.f12869r = r3
                    java.lang.Object r7 = r8.emit(r7, r0)
                    if (r7 != r1) goto L_0x0062
                    return r1
                L_0x0062:
                    kotlin.Unit r7 = kotlin.Unit.f39065a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: n5.f.c.a.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
            }
        }

        public c(on.f fVar, b5.f fVar2) {
            this.f12864a = fVar;
            this.f12865b = fVar2;
        }

        public Object collect(@NotNull on.g gVar, @NotNull kotlin.coroutines.d dVar) {
            Object collect = this.f12864a.collect(new a(gVar, this.f12865b), dVar);
            if (collect == d.f()) {
                return collect;
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lon/f;", "Lon/g;", "collector", "", "collect", "(Lon/g;Lkotlin/coroutines/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
    public static final class d implements on.f<b5.g<D>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ on.f f12871a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ j5.d f12872b;

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
        public static final class a<T> implements on.g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ on.g f12873a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ j5.d f12874b;

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            @kotlin.coroutines.jvm.internal.f(c = "com.apollographql.apollo3.network.ws.WebSocketNetworkTransport$execute$$inlined$filterNot$1$2", f = "WebSocketNetworkTransport.kt", l = {223}, m = "emit")
            /* renamed from: n5.f$d$a$a  reason: collision with other inner class name */
            public static final class C0179a extends kotlin.coroutines.jvm.internal.d {

                /* renamed from: q  reason: collision with root package name */
                /* synthetic */ Object f12875q;

                /* renamed from: r  reason: collision with root package name */
                int f12876r;

                /* renamed from: s  reason: collision with root package name */
                final /* synthetic */ a f12877s;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                public C0179a(a aVar, kotlin.coroutines.d dVar) {
                    super(dVar);
                    this.f12877s = aVar;
                }

                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f12875q = obj;
                    this.f12876r |= Integer.MIN_VALUE;
                    return this.f12877s.emit((Object) null, this);
                }
            }

            public a(on.g gVar, j5.d dVar) {
                this.f12873a = gVar;
                this.f12874b = dVar;
            }

            /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof n5.f.d.a.C0179a
                    if (r0 == 0) goto L_0x0013
                    r0 = r6
                    n5.f$d$a$a r0 = (n5.f.d.a.C0179a) r0
                    int r1 = r0.f12876r
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.f12876r = r1
                    goto L_0x0018
                L_0x0013:
                    n5.f$d$a$a r0 = new n5.f$d$a$a
                    r0.<init>(r4, r6)
                L_0x0018:
                    java.lang.Object r6 = r0.f12875q
                    java.lang.Object r1 = vk.d.f()
                    int r2 = r0.f12876r
                    r3 = 1
                    if (r2 == 0) goto L_0x0031
                    if (r2 != r3) goto L_0x0029
                    sk.u.b(r6)
                    goto L_0x004a
                L_0x0029:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L_0x0031:
                    sk.u.b(r6)
                    on.g r6 = r4.f12873a
                    r2 = r5
                    b5.g r2 = (b5.g) r2
                    j5.d r2 = r4.f12874b
                    boolean r2 = r2.d()
                    if (r2 != 0) goto L_0x004a
                    r0.f12876r = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L_0x004a
                    return r1
                L_0x004a:
                    kotlin.Unit r5 = kotlin.Unit.f39065a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: n5.f.d.a.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
            }
        }

        public d(on.f fVar, j5.d dVar) {
            this.f12871a = fVar;
            this.f12872b = dVar;
        }

        public Object collect(@NotNull on.g gVar, @NotNull kotlin.coroutines.d dVar) {
            Object collect = this.f12871a.collect(new a(gVar, this.f12872b), dVar);
            if (collect == d.f()) {
                return collect;
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lon/f;", "Lon/g;", "collector", "", "collect", "(Lon/g;Lkotlin/coroutines/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
    public static final class e implements on.f<b5.g<D>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ on.f f12878a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b5.f f12879b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ j5.d f12880c;

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
        public static final class a<T> implements on.g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ on.g f12881a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ b5.f f12882b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ j5.d f12883c;

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            @kotlin.coroutines.jvm.internal.f(c = "com.apollographql.apollo3.network.ws.WebSocketNetworkTransport$execute$$inlined$map$1$2", f = "WebSocketNetworkTransport.kt", l = {223}, m = "emit")
            /* renamed from: n5.f$e$a$a  reason: collision with other inner class name */
            public static final class C0180a extends kotlin.coroutines.jvm.internal.d {

                /* renamed from: q  reason: collision with root package name */
                /* synthetic */ Object f12884q;

                /* renamed from: r  reason: collision with root package name */
                int f12885r;

                /* renamed from: s  reason: collision with root package name */
                final /* synthetic */ a f12886s;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                public C0180a(a aVar, kotlin.coroutines.d dVar) {
                    super(dVar);
                    this.f12886s = aVar;
                }

                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f12884q = obj;
                    this.f12885r |= Integer.MIN_VALUE;
                    return this.f12886s.emit((Object) null, this);
                }
            }

            public a(on.g gVar, b5.f fVar, j5.d dVar) {
                this.f12881a = gVar;
                this.f12882b = fVar;
                this.f12883c = dVar;
            }

            /* JADX WARNING: Removed duplicated region for block: B:12:0x0032  */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(java.lang.Object r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof n5.f.e.a.C0180a
                    if (r0 == 0) goto L_0x0013
                    r0 = r7
                    n5.f$e$a$a r0 = (n5.f.e.a.C0180a) r0
                    int r1 = r0.f12885r
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.f12885r = r1
                    goto L_0x0018
                L_0x0013:
                    n5.f$e$a$a r0 = new n5.f$e$a$a
                    r0.<init>(r5, r7)
                L_0x0018:
                    java.lang.Object r7 = r0.f12884q
                    java.lang.Object r1 = vk.d.f()
                    int r2 = r0.f12885r
                    r3 = 1
                    if (r2 == 0) goto L_0x0032
                    if (r2 != r3) goto L_0x002a
                    sk.u.b(r7)
                    goto L_0x00b2
                L_0x002a:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L_0x0032:
                    sk.u.b(r7)
                    on.g r7 = r5.f12881a
                    o5.d r6 = (o5.d) r6
                    boolean r2 = r6 instanceof o5.j
                    if (r2 == 0) goto L_0x00b5
                    o5.j r6 = (o5.j) r6
                    java.util.Map r6 = r6.a()
                    b5.f r2 = r5.f12882b
                    b5.o r2 = r2.c()
                    b5.i$b r4 = b5.i.f8095f
                    b5.o$c r2 = r2.a(r4)
                    b5.i r2 = (b5.i) r2
                    boolean r4 = j5.e.a(r6)
                    if (r4 == 0) goto L_0x006c
                    j5.d r4 = r5.f12883c
                    java.util.Map r6 = r4.f(r6)
                    j5.d r4 = r5.f12883c
                    java.util.Set r4 = r4.c()
                    b5.i r2 = b5.a.a(r2, r4)
                    kotlin.Pair r6 = sk.y.a(r6, r2)
                    goto L_0x0070
                L_0x006c:
                    kotlin.Pair r6 = sk.y.a(r6, r2)
                L_0x0070:
                    java.lang.Object r2 = r6.a()
                    java.util.Map r2 = (java.util.Map) r2
                    java.lang.Object r6 = r6.b()
                    b5.i r6 = (b5.i) r6
                    b5.f r4 = r5.f12882b
                    b5.s r4 = r4.f()
                    f5.f r2 = f5.a.b(r2)
                    b5.g r6 = b5.t.a(r4, r2, r6)
                    b5.g$a r6 = r6.b()
                    b5.f r2 = r5.f12882b
                    java.util.UUID r2 = r2.g()
                    b5.g$a r6 = r6.f(r2)
                    b5.g r6 = r6.b()
                    j5.d r2 = r5.f12883c
                    boolean r2 = r2.b()
                    if (r2 != 0) goto L_0x00a9
                    j5.d r2 = r5.f12883c
                    r2.j()
                L_0x00a9:
                    r0.f12885r = r3
                    java.lang.Object r6 = r7.emit(r6, r0)
                    if (r6 != r1) goto L_0x00b2
                    return r1
                L_0x00b2:
                    kotlin.Unit r6 = kotlin.Unit.f39065a
                    return r6
                L_0x00b5:
                    boolean r7 = r6 instanceof o5.i
                    if (r7 != 0) goto L_0x0114
                    boolean r7 = r6 instanceof o5.g
                    if (r7 != 0) goto L_0x00ed
                    boolean r7 = r6 instanceof o5.b
                    if (r7 == 0) goto L_0x00c3
                    r7 = 1
                    goto L_0x00c5
                L_0x00c3:
                    boolean r7 = r6 instanceof o5.h
                L_0x00c5:
                    if (r7 == 0) goto L_0x00c8
                    goto L_0x00ca
                L_0x00c8:
                    boolean r3 = r6 instanceof o5.e
                L_0x00ca:
                    if (r3 == 0) goto L_0x00e7
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    r0.<init>()
                    java.lang.String r1 = "Unexpected event "
                    r0.append(r1)
                    r0.append(r6)
                    java.lang.String r6 = r0.toString()
                    java.lang.String r6 = r6.toString()
                    r7.<init>(r6)
                    throw r7
                L_0x00e7:
                    sk.r r6 = new sk.r
                    r6.<init>()
                    throw r6
                L_0x00ed:
                    h5.c r7 = new h5.c
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    r0.<init>()
                    java.lang.String r1 = "Network error while executing "
                    r0.append(r1)
                    b5.f r1 = r5.f12882b
                    b5.s r1 = r1.f()
                    java.lang.String r1 = r1.name()
                    r0.append(r1)
                    java.lang.String r0 = r0.toString()
                    o5.g r6 = (o5.g) r6
                    java.lang.Throwable r6 = r6.a()
                    r7.<init>(r0, r6)
                    throw r7
                L_0x0114:
                    h5.h r7 = new h5.h
                    b5.f r0 = r5.f12882b
                    b5.s r0 = r0.f()
                    java.lang.String r0 = r0.name()
                    o5.i r6 = (o5.i) r6
                    java.util.Map r6 = r6.a()
                    r7.<init>(r0, r6)
                    throw r7
                */
                throw new UnsupportedOperationException("Method not decompiled: n5.f.e.a.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
            }
        }

        public e(on.f fVar, b5.f fVar2, j5.d dVar) {
            this.f12878a = fVar;
            this.f12879b = fVar2;
            this.f12880c = dVar;
        }

        public Object collect(@NotNull on.g gVar, @NotNull kotlin.coroutines.d dVar) {
            Object collect = this.f12878a.collect(new a(gVar, this.f12879b, this.f12880c), dVar);
            if (collect == d.f()) {
                return collect;
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00030\u0002H@"}, d2 = {"Lb5/s$a;", "D", "Lon/g;", "Lo5/d;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.apollographql.apollo3.network.ws.WebSocketNetworkTransport$execute$1", f = "WebSocketNetworkTransport.kt", l = {272}, m = "invokeSuspend")
    /* renamed from: n5.f$f  reason: collision with other inner class name */
    static final class C0181f extends kotlin.coroutines.jvm.internal.l implements Function2<on.g<? super o5.d>, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f12887q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ f f12888r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ b5.f<D> f12889s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0181f(f fVar, b5.f<D> fVar2, kotlin.coroutines.d<? super C0181f> dVar) {
            super(2, dVar);
            this.f12888r = fVar;
            this.f12889s = fVar2;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new C0181f(this.f12888r, this.f12889s, dVar);
        }

        public final Object invoke(@NotNull on.g<? super o5.d> gVar, kotlin.coroutines.d<? super Unit> dVar) {
            return ((C0181f) create(gVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f12887q;
            if (i10 == 0) {
                u.b(obj);
                nn.d d10 = this.f12888r.f12846g;
                o5.l lVar = new o5.l(this.f12889s);
                this.f12887q = 1;
                if (d10.t(lVar, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0003H@"}, d2 = {"Lb5/s$a;", "D", "Lon/g;", "Lo5/d;", "it", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.apollographql.apollo3.network.ws.WebSocketNetworkTransport$execute$3", f = "WebSocketNetworkTransport.kt", l = {287, 298}, m = "invokeSuspend")
    static final class g extends kotlin.coroutines.jvm.internal.l implements n<on.g<? super o5.d>, o5.d, kotlin.coroutines.d<? super Boolean>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f12890q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f12891r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f12892s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ b5.f<D> f12893t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(b5.f<D> fVar, kotlin.coroutines.d<? super g> dVar) {
            super(3, dVar);
            this.f12893t = fVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f12890q;
            boolean z10 = false;
            if (i10 == 0) {
                u.b(obj);
                on.g gVar = (on.g) this.f12891r;
                o5.d dVar = (o5.d) this.f12892s;
                if (!(dVar instanceof o5.h) && !(dVar instanceof o5.b)) {
                    if (dVar instanceof o5.g) {
                        this.f12891r = null;
                        this.f12890q = 1;
                        if (gVar.emit(dVar, this) == f10) {
                            return f10;
                        }
                    } else if (dVar instanceof o5.e) {
                        System.out.println("Received general error while executing operation " + this.f12893t.f().name() + ": " + ((o5.e) dVar).a());
                    } else {
                        this.f12891r = null;
                        this.f12890q = 2;
                        if (gVar.emit(dVar, this) == f10) {
                            return f10;
                        }
                    }
                }
                return kotlin.coroutines.jvm.internal.b.a(z10);
            } else if (i10 == 1) {
                u.b(obj);
                return kotlin.coroutines.jvm.internal.b.a(z10);
            } else if (i10 == 2) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = true;
            return kotlin.coroutines.jvm.internal.b.a(z10);
        }

        /* renamed from: l */
        public final Object invoke(@NotNull on.g<? super o5.d> gVar, @NotNull o5.d dVar, kotlin.coroutines.d<? super Boolean> dVar2) {
            g gVar2 = new g(this.f12893t, dVar2);
            gVar2.f12891r = gVar;
            gVar2.f12892s = dVar;
            return gVar2.invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H@"}, d2 = {"Lb5/s$a;", "D", "Lon/g;", "Lb5/g;", "", "it", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.apollographql.apollo3.network.ws.WebSocketNetworkTransport$execute$6", f = "WebSocketNetworkTransport.kt", l = {333}, m = "invokeSuspend")
    static final class h extends kotlin.coroutines.jvm.internal.l implements n<on.g<? super b5.g<D>>, Throwable, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f12894q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ f f12895r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ b5.f<D> f12896s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(f fVar, b5.f<D> fVar2, kotlin.coroutines.d<? super h> dVar) {
            super(3, dVar);
            this.f12895r = fVar;
            this.f12896s = fVar2;
        }

        public final Object invoke(@NotNull on.g<? super b5.g<D>> gVar, Throwable th2, kotlin.coroutines.d<? super Unit> dVar) {
            return new h(this.f12895r, this.f12896s, dVar).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f12894q;
            if (i10 == 0) {
                u.b(obj);
                nn.d d10 = this.f12895r.f12846g;
                m mVar = new m(this.f12896s);
                this.f12894q = 1;
                if (d10.t(mVar, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J&\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0016J(\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J \u0010\u000b\u001a\u00020\u00072\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004H\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¨\u0006\u000f"}, d2 = {"n5/f$i", "Ln5/h$b;", "", "id", "", "", "payload", "", "c", "b", "a", "d", "", "cause", "e", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
    public static final class i implements h.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f12897a;

        i(f fVar) {
            this.f12897a = fVar;
        }

        public void a(@NotNull String str) {
            this.f12897a.f12846g.k(new o5.h(str));
        }

        public void b(@NotNull String str, Map<String, ? extends Object> map) {
            this.f12897a.f12846g.k(new o5.i(str, map));
        }

        public void c(@NotNull String str, @NotNull Map<String, ? extends Object> map) {
            this.f12897a.f12846g.k(new o5.j(str, map));
        }

        public void d(Map<String, ? extends Object> map) {
            this.f12897a.f12846g.k(new o5.e(map));
        }

        public void e(@NotNull Throwable th2) {
            this.f12897a.f12846g.k(new o5.g(th2));
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.apollographql.apollo3.network.ws.WebSocketNetworkTransport", f = "WebSocketNetworkTransport.kt", l = {154, 159, 161, 195, 194, 204, 214, 218, 244}, m = "supervise")
    static final class j extends kotlin.coroutines.jvm.internal.d {
        final /* synthetic */ f A;
        int B;

        /* renamed from: q  reason: collision with root package name */
        Object f12898q;

        /* renamed from: r  reason: collision with root package name */
        Object f12899r;

        /* renamed from: s  reason: collision with root package name */
        Object f12900s;

        /* renamed from: t  reason: collision with root package name */
        Object f12901t;

        /* renamed from: u  reason: collision with root package name */
        Object f12902u;

        /* renamed from: v  reason: collision with root package name */
        Object f12903v;

        /* renamed from: w  reason: collision with root package name */
        Object f12904w;

        /* renamed from: x  reason: collision with root package name */
        Object f12905x;

        /* renamed from: y  reason: collision with root package name */
        long f12906y;

        /* renamed from: z  reason: collision with root package name */
        /* synthetic */ Object f12907z;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(f fVar, kotlin.coroutines.d<? super j> dVar) {
            super(dVar);
            this.A = fVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12907z = obj;
            this.B |= Integer.MIN_VALUE;
            return this.A.g((m0) null, this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.apollographql.apollo3.network.ws.WebSocketNetworkTransport$supervise$3", f = "WebSocketNetworkTransport.kt", l = {229}, m = "invokeSuspend")
    static final class k extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f12908q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.m0<h> f12909r;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(kotlin.jvm.internal.m0<h> m0Var, kotlin.coroutines.d<? super k> dVar) {
            super(2, dVar);
            this.f12909r = m0Var;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new k(this.f12909r, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((k) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f12908q;
            if (i10 == 0) {
                u.b(obj);
                this.f12908q = 1;
                if (((h) this.f12909r.f39149a).f(this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.apollographql.apollo3.network.ws.WebSocketNetworkTransport$supervise$4", f = "WebSocketNetworkTransport.kt", l = {254}, m = "invokeSuspend")
    static final class l extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f12910q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ f f12911r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.m0<h> f12912s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.m0<y1> f12913t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.m0<y1> f12914u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(f fVar, kotlin.jvm.internal.m0<h> m0Var, kotlin.jvm.internal.m0<y1> m0Var2, kotlin.jvm.internal.m0<y1> m0Var3, kotlin.coroutines.d<? super l> dVar) {
            super(2, dVar);
            this.f12911r = fVar;
            this.f12912s = m0Var;
            this.f12913t = m0Var2;
            this.f12914u = m0Var3;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new l(this.f12911r, this.f12912s, this.f12913t, this.f12914u, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((l) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f12910q;
            if (i10 == 0) {
                u.b(obj);
                long c10 = this.f12911r.f12843d;
                this.f12910q = 1;
                if (w0.a(c10, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.h(this.f12912s, this.f12913t, this.f12914u);
            return Unit.f39065a;
        }
    }

    private f(Function1<? super kotlin.coroutines.d<? super String>, ? extends Object> function1, List<c5.e> list, e eVar, long j10, h.a aVar, n<? super Throwable, ? super Long, ? super kotlin.coroutines.d<? super Boolean>, ? extends Object> nVar) {
        this.f12840a = function1;
        this.f12841b = list;
        this.f12842c = eVar;
        this.f12843d = j10;
        this.f12844e = aVar;
        this.f12845f = nVar;
        this.f12846g = nn.g.b(Integer.MAX_VALUE, (nn.a) null, (Function1) null, 6, (Object) null);
        w<o5.d> a10 = d0.a(0, Integer.MAX_VALUE, nn.a.SUSPEND);
        this.f12847h = a10;
        this.f12848i = on.h.a(a10);
        this.f12849j = a10.c();
        j5.c cVar = new j5.c();
        this.f12850k = cVar;
        m0 a11 = n0.a(cVar.a());
        this.f12851l = a11;
        y1 unused = k.d(a11, (CoroutineContext) null, (o0) null, new a(this, (kotlin.coroutines.d<? super a>) null), 3, (Object) null);
        this.f12852m = new i(this);
    }

    public /* synthetic */ f(Function1 function1, List list, e eVar, long j10, h.a aVar, n nVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, list, eVar, j10, aVar, nVar);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Can't wrap try/catch for region: R(16:112|113|114|115|116|117|(1:119)|120|140|(0)(0)|151|(0)(0)|158|160|36|(0)(0)) */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:104|105|106|107) */
    /* JADX WARNING: Can't wrap try/catch for region: R(8:78|(9:139|140|(2:143|(2:146|(2:148|(1:150)))(1:145))(1:142)|151|(1:153)(3:154|(1:156)|157)|158|160|36|(0))|80|(1:82)|83|84|(1:86)(13:87|88|89|90|(2:92|93)|96|(4:97|(1:163)|99|(2:162|101))|95|(1:103)(4:104|105|106|107)|108|109|(1:111)(16:112|113|114|115|116|117|(1:119)|120|140|(0)(0)|151|(0)(0)|158|160|36|(0)(0))|111)|86) */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x034a, code lost:
        if (kotlin.jvm.internal.Intrinsics.a(((c5.e) r9.next()).a(), com.google.common.net.HttpHeaders.SEC_WEBSOCKET_PROTOCOL) != false) goto L_0x034c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x034c, code lost:
        r9 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x034d, code lost:
        if (r9 != false) goto L_0x034f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x034f, code lost:
        r2 = r15.f12841b;
        r29 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0358, code lost:
        r29 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:?, code lost:
        r2 = kotlin.collections.z.D0(r15.f12841b, new c5.e(com.google.common.net.HttpHeaders.SEC_WEBSOCKET_PROTOCOL, r15.f12844e.getName()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0367, code lost:
        r1.f12898q = r15;
        r1.f12899r = r13;
        r1.f12900s = r8;
        r1.f12901t = r12;
        r1.f12902u = r11;
        r1.f12903v = r10;
        r1.f12904w = r7;
        r1.f12905x = null;
        r1.f12906y = r4;
        r1.B = 5;
        r0 = r6.a(r0, r2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x0381, code lost:
        r3 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0383, code lost:
        if (r0 == r3) goto L_0x0385;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0385, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0386, code lost:
        r14 = r8;
        r6 = r15;
        r15 = r13;
        r13 = r12;
        r12 = r11;
        r11 = r10;
        r10 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x038f, code lost:
        r0 = r6.f12844e.a((n5.d) r0, r6.f12852m, r15);
        r12.f39149a = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:?, code lost:
        r1.f12898q = r6;
        r1.f12899r = r15;
        r1.f12900s = r14;
        r1.f12901t = r13;
        r1.f12902u = r12;
        r1.f12903v = r11;
        r1.f12904w = r10;
        r1.f12906y = r4;
        r1.B = 7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x03b0, code lost:
        if (r0.b(r1) == r3) goto L_0x03b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x03b2, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x03b3, code lost:
        r13.f39149a = ln.k.d(r15, (kotlin.coroutines.CoroutineContext) null, ln.o0.UNDISPATCHED, new n5.f.k(r12, (kotlin.coroutines.d<? super n5.f.k>) null), 1, (java.lang.Object) null);
        r0 = r10;
        r24 = r4;
        r5 = r6;
        r4 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x03d2, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x03d3, code lost:
        r2 = r0;
        r10 = r11;
        r11 = r12;
        r12 = r13;
        r13 = r14;
        r0 = r15;
        r15 = r6;
        r6 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x03db, code lost:
        r11.f39149a = r6;
        r7 = r15.f12846g;
        r8 = new o5.g(r2);
        r1.f12898q = r15;
        r1.f12899r = r0;
        r1.f12900s = r13;
        r1.f12901t = r12;
        r1.f12902u = r11;
        r1.f12903v = r10;
        r1.f12904w = r6;
        r1.f12906y = r4;
        r1.B = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x03fc, code lost:
        if (r7.t(r8, r1) == r3) goto L_0x03fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x03fe, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x03ff, code lost:
        r7 = r10;
        r6 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0403, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x0404, code lost:
        r7 = r12;
        r10 = r13;
        r12 = r15;
        r13 = r6;
        r6 = r11;
        r11 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x040b, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0072, code lost:
        r10 = r15;
        r24 = r3;
        r3 = r1;
        r1 = r13;
        r25 = r4;
        r4 = r24;
        r5 = r12;
        r11 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x040c, code lost:
        r3 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x040f, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x0410, code lost:
        r6 = r10;
        r7 = r11;
        r10 = r12;
        r12 = r13;
        r13 = r15;
        r11 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x0417, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x0418, code lost:
        r11 = r1;
        r1 = r3;
        r3 = r4;
        r24 = r10;
        r10 = r5;
        r4 = r13;
        r13 = r24;
        r25 = r7;
        r7 = r6;
        r6 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x044e, code lost:
        r15 = r12;
        r12 = r6;
        r24 = r13;
        r14 = r1;
        r1 = r3;
        r3 = r4;
        r13 = r5;
        r4 = r7;
        r5 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x0458, code lost:
        r10 = r24;
        r2 = (o5.a) r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x045f, code lost:
        if ((r2 instanceof o5.l) == false) goto L_0x047b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x0461, code lost:
        r2 = (o5.l) r0;
        r4.put(r2.a().g(), r0);
        ((n5.h) r12.f39149a).k(r2.a());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x047d, code lost:
        if ((r2 instanceof o5.m) == false) goto L_0x0498;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x047f, code lost:
        r0 = (o5.m) r0;
        r4.remove(r0.a().g());
        ((n5.h) r12.f39149a).l(r0.a());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x049a, code lost:
        if ((r2 instanceof o5.k) != false) goto L_0x049c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x049c, code lost:
        r0 = r5.f12846g;
        r2 = new o5.b();
        r1.f12898q = r5;
        r1.f12899r = r15;
        r1.f12900s = r14;
        r1.f12901t = r13;
        r1.f12902u = r12;
        r1.f12903v = r4;
        r1.f12904w = null;
        r1.f12906y = r10;
        r1.B = 9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x04bc, code lost:
        if (r0.t(r2, r1) == r3) goto L_0x04be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x04be, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x04bf, code lost:
        r7 = r1;
        r8 = r3;
        r9 = r4;
        r22 = r10;
        r0 = r15;
        r10 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x04ca, code lost:
        if (r9.isEmpty() == false) goto L_0x04eb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x04cc, code lost:
        r14.f39149a = ln.k.d(r0, (kotlin.coroutines.CoroutineContext) null, (ln.o0) null, new n5.f.l(r10, r12, r13, r14, (kotlin.coroutines.d<? super n5.f.l>) null), 3, (java.lang.Object) null);
        r11 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x04eb, code lost:
        r1 = (ln.y1) r14.f39149a;
        r11 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x04f1, code lost:
        if (r1 != null) goto L_0x04f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x04f3, code lost:
        ln.y1.a.a(r1, (java.util.concurrent.CancellationException) null, 1, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x04f6, code lost:
        r14.f39149a = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x04f8, code lost:
        r2 = r28;
        r3 = r7;
        r4 = r8;
        r7 = r9;
        r9 = r11;
        r6 = r12;
        r5 = r13;
        r1 = r14;
        r11 = r22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x0504, code lost:
        r2 = r28;
        r9 = null;
        r0 = r12;
        r11 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x050b, code lost:
        r8 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0201, code lost:
        r12 = r0;
        r0 = r13;
        r13 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0207, code lost:
        r0 = (o5.f) r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x020b, code lost:
        if ((r0 instanceof o5.d) == false) goto L_0x02cc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x020f, code lost:
        if ((r0 instanceof o5.g) == false) goto L_0x02a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0211, code lost:
        h(r6, r5, r1);
        r11 = r10.f12845f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0216, code lost:
        if (r11 != null) goto L_0x0218;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0218, code lost:
        r15 = ((o5.g) r0).a();
        r9 = kotlin.coroutines.jvm.internal.b.d(r13);
        r3.f12898q = r10;
        r3.f12899r = r12;
        r3.f12900s = r1;
        r3.f12901t = r5;
        r3.f12902u = r6;
        r3.f12903v = r7;
        r3.f12904w = r0;
        r3.f12906y = r13;
        r3.B = 2;
        r8 = r11.invoke(r15, r9, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x023a, code lost:
        if (r8 == r4) goto L_0x023c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x023c, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x023d, code lost:
        r11 = r5;
        r24 = r6;
        r6 = r0;
        r0 = r8;
        r25 = r12;
        r12 = r1;
        r1 = r3;
        r3 = r4;
        r4 = r13;
        r14 = r10;
        r13 = r25;
        r10 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0254, code lost:
        if (((java.lang.Boolean) r0).booleanValue() == true) goto L_0x0256;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0256, code lost:
        r0 = r6;
        r6 = r10;
        r10 = r14;
        r8 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x025b, code lost:
        r0 = r6;
        r6 = r10;
        r10 = r14;
        r8 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x025f, code lost:
        r24 = r3;
        r3 = r1;
        r1 = r12;
        r25 = r4;
        r4 = r24;
        r5 = r11;
        r11 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x026b, code lost:
        r8 = false;
        r24 = r13;
        r13 = r12;
        r11 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0271, code lost:
        if (r8 == false) goto L_0x029b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0273, code lost:
        r8 = 1 + r11;
        r0 = r10.f12846g;
        r11 = o5.k.f13248a;
        r3.f12898q = r10;
        r3.f12899r = r13;
        r3.f12900s = r1;
        r3.f12901t = r5;
        r3.f12902u = r6;
        r3.f12903v = r7;
        r3.f12904w = null;
        r3.f12906y = r8;
        r3.B = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0292, code lost:
        if (r0.t(r11, r3) != r4) goto L_0x0295;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0294, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0295, code lost:
        r11 = r8;
        r0 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x029b, code lost:
        r10.f12847h.a(r0);
        r0 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x02a4, code lost:
        if ((r0 instanceof o5.b) != false) goto L_0x02a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x02a6, code lost:
        r0 = r7.values().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x02b2, code lost:
        if (r0.hasNext() != false) goto L_0x02b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x02b4, code lost:
        r10.f12846g.k((o5.l) r0.next());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x02c0, code lost:
        r10.f12847h.a(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x02c5, code lost:
        r0 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x02c6, code lost:
        r8 = 1;
        r9 = null;
        r11 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x02ce, code lost:
        if ((r0 instanceof o5.a) != false) goto L_0x02d0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x02d2, code lost:
        if ((r0 instanceof o5.c) == false) goto L_0x02da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x02d4, code lost:
        h(r6, r5, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x02d9, code lost:
        return kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x02dc, code lost:
        if (r6.f39149a != null) goto L_0x044e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x02e0, code lost:
        if ((r0 instanceof o5.m) != false) goto L_0x02e2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x02e2, code lost:
        r7.remove(((o5.m) r0).a().g());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:?, code lost:
        r8 = r10.f12842c;
        r9 = r10.f12840a;
        r3.f12898q = r10;
        r3.f12899r = r12;
        r3.f12900s = r1;
        r3.f12901t = r5;
        r3.f12902u = r6;
        r3.f12903v = r7;
        r3.f12904w = r0;
        r3.f12905x = r8;
        r3.f12906y = r13;
        r3.B = 4;
        r9 = r9.invoke(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x030e, code lost:
        if (r9 == r4) goto L_0x0310;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0310, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0311, code lost:
        r11 = r6;
        r6 = r8;
        r15 = r10;
        r8 = r1;
        r1 = r3;
        r3 = r4;
        r10 = r7;
        r7 = r0;
        r0 = r9;
        r24 = r12;
        r12 = r5;
        r4 = r13;
        r13 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:?, code lost:
        r0 = (java.lang.String) r0;
        r9 = r15.f12841b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0328, code lost:
        if ((r9 instanceof java.util.Collection) != false) goto L_0x032a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x032e, code lost:
        if (r9.isEmpty() != false) goto L_0x0330;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0330, code lost:
        r9 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0332, code lost:
        r9 = r9.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x033a, code lost:
        if (r9.hasNext() == false) goto L_0x0330;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x0449 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x0461  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x047b  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x04cc  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x04eb  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0112  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0172  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0195  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x01c4  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0200 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0201  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0295  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(ln.m0 r29, kotlin.coroutines.d<? super kotlin.Unit> r30) {
        /*
            r28 = this;
            r0 = r30
            boolean r1 = r0 instanceof n5.f.j
            if (r1 == 0) goto L_0x0017
            r1 = r0
            n5.f$j r1 = (n5.f.j) r1
            int r2 = r1.B
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.B = r2
            r2 = r28
            goto L_0x001e
        L_0x0017:
            n5.f$j r1 = new n5.f$j
            r2 = r28
            r1.<init>(r2, r0)
        L_0x001e:
            java.lang.Object r0 = r1.f12907z
            java.lang.Object r3 = vk.d.f()
            int r4 = r1.B
            r8 = 1
            r9 = 0
            switch(r4) {
                case 0: goto L_0x01c4;
                case 1: goto L_0x0195;
                case 2: goto L_0x0172;
                case 3: goto L_0x0144;
                case 4: goto L_0x0112;
                case 5: goto L_0x00dc;
                case 6: goto L_0x00ae;
                case 7: goto L_0x0080;
                case 8: goto L_0x0052;
                case 9: goto L_0x0033;
                default: goto L_0x002b;
            }
        L_0x002b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0033:
            long r10 = r1.f12906y
            java.lang.Object r4 = r1.f12903v
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Object r12 = r1.f12902u
            kotlin.jvm.internal.m0 r12 = (kotlin.jvm.internal.m0) r12
            java.lang.Object r13 = r1.f12901t
            kotlin.jvm.internal.m0 r13 = (kotlin.jvm.internal.m0) r13
            java.lang.Object r14 = r1.f12900s
            kotlin.jvm.internal.m0 r14 = (kotlin.jvm.internal.m0) r14
            java.lang.Object r15 = r1.f12899r
            ln.m0 r15 = (ln.m0) r15
            java.lang.Object r5 = r1.f12898q
            n5.f r5 = (n5.f) r5
            sk.u.b(r0)
            goto L_0x04bf
        L_0x0052:
            long r4 = r1.f12906y
            java.lang.Object r10 = r1.f12903v
            java.util.Map r10 = (java.util.Map) r10
            java.lang.Object r11 = r1.f12902u
            kotlin.jvm.internal.m0 r11 = (kotlin.jvm.internal.m0) r11
            java.lang.Object r12 = r1.f12901t
            kotlin.jvm.internal.m0 r12 = (kotlin.jvm.internal.m0) r12
            java.lang.Object r13 = r1.f12900s
            kotlin.jvm.internal.m0 r13 = (kotlin.jvm.internal.m0) r13
            java.lang.Object r14 = r1.f12899r
            ln.m0 r14 = (ln.m0) r14
            java.lang.Object r15 = r1.f12898q
            n5.f r15 = (n5.f) r15
            sk.u.b(r0)
            r7 = r10
            r6 = r11
            r0 = r14
        L_0x0072:
            r10 = r15
            r24 = r3
            r3 = r1
            r1 = r13
            r25 = r4
            r4 = r24
            r5 = r12
            r11 = r25
            goto L_0x044a
        L_0x0080:
            long r4 = r1.f12906y
            java.lang.Object r10 = r1.f12904w
            o5.f r10 = (o5.f) r10
            java.lang.Object r11 = r1.f12903v
            java.util.Map r11 = (java.util.Map) r11
            java.lang.Object r12 = r1.f12902u
            kotlin.jvm.internal.m0 r12 = (kotlin.jvm.internal.m0) r12
            java.lang.Object r13 = r1.f12901t
            kotlin.jvm.internal.m0 r13 = (kotlin.jvm.internal.m0) r13
            java.lang.Object r14 = r1.f12900s
            kotlin.jvm.internal.m0 r14 = (kotlin.jvm.internal.m0) r14
            java.lang.Object r15 = r1.f12899r
            ln.m0 r15 = (ln.m0) r15
            java.lang.Object r6 = r1.f12898q
            n5.f r6 = (n5.f) r6
            sk.u.b(r0)     // Catch:{ Exception -> 0x00a3 }
            goto L_0x03b3
        L_0x00a3:
            r0 = move-exception
            r2 = r0
            r10 = r11
            r11 = r12
            r12 = r13
            r13 = r14
            r0 = r15
            r15 = r6
            r6 = r9
            goto L_0x03db
        L_0x00ae:
            long r4 = r1.f12906y
            java.lang.Object r6 = r1.f12903v
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r7 = r1.f12902u
            kotlin.jvm.internal.m0 r7 = (kotlin.jvm.internal.m0) r7
            java.lang.Object r10 = r1.f12901t
            kotlin.jvm.internal.m0 r10 = (kotlin.jvm.internal.m0) r10
            java.lang.Object r11 = r1.f12900s
            kotlin.jvm.internal.m0 r11 = (kotlin.jvm.internal.m0) r11
            java.lang.Object r12 = r1.f12899r
            ln.m0 r12 = (ln.m0) r12
            java.lang.Object r13 = r1.f12898q
            n5.f r13 = (n5.f) r13
            sk.u.b(r0)
        L_0x00cb:
            r0 = r12
            r24 = r3
            r3 = r1
            r1 = r11
            r11 = r4
            r5 = r10
            r10 = r13
            r4 = r24
            r25 = r7
            r7 = r6
            r6 = r25
            goto L_0x044a
        L_0x00dc:
            long r4 = r1.f12906y
            java.lang.Object r6 = r1.f12904w
            o5.f r6 = (o5.f) r6
            java.lang.Object r7 = r1.f12903v
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r10 = r1.f12902u
            kotlin.jvm.internal.m0 r10 = (kotlin.jvm.internal.m0) r10
            java.lang.Object r11 = r1.f12901t
            kotlin.jvm.internal.m0 r11 = (kotlin.jvm.internal.m0) r11
            java.lang.Object r12 = r1.f12900s
            kotlin.jvm.internal.m0 r12 = (kotlin.jvm.internal.m0) r12
            java.lang.Object r13 = r1.f12899r
            ln.m0 r13 = (ln.m0) r13
            java.lang.Object r14 = r1.f12898q
            n5.f r14 = (n5.f) r14
            sk.u.b(r0)     // Catch:{ Exception -> 0x0109 }
            r15 = r13
            r13 = r11
            r11 = r7
            r24 = r10
            r10 = r6
            r6 = r14
            r14 = r12
            r12 = r24
            goto L_0x038d
        L_0x0109:
            r0 = move-exception
            r6 = r7
            r7 = r10
            r10 = r11
            r11 = r12
            r12 = r13
            r13 = r14
            goto L_0x0426
        L_0x0112:
            long r4 = r1.f12906y
            java.lang.Object r6 = r1.f12905x
            n5.e r6 = (n5.e) r6
            java.lang.Object r7 = r1.f12904w
            o5.f r7 = (o5.f) r7
            java.lang.Object r10 = r1.f12903v
            java.util.Map r10 = (java.util.Map) r10
            java.lang.Object r11 = r1.f12902u
            kotlin.jvm.internal.m0 r11 = (kotlin.jvm.internal.m0) r11
            java.lang.Object r12 = r1.f12901t
            kotlin.jvm.internal.m0 r12 = (kotlin.jvm.internal.m0) r12
            java.lang.Object r13 = r1.f12900s
            kotlin.jvm.internal.m0 r13 = (kotlin.jvm.internal.m0) r13
            java.lang.Object r14 = r1.f12899r
            ln.m0 r14 = (ln.m0) r14
            java.lang.Object r15 = r1.f12898q
            n5.f r15 = (n5.f) r15
            sk.u.b(r0)     // Catch:{ Exception -> 0x013b }
            r8 = r13
            r13 = r14
            goto L_0x0320
        L_0x013b:
            r0 = move-exception
            r6 = r10
            r7 = r11
            r10 = r12
            r11 = r13
            r12 = r14
            r13 = r15
            goto L_0x0426
        L_0x0144:
            long r4 = r1.f12906y
            java.lang.Object r6 = r1.f12903v
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r7 = r1.f12902u
            kotlin.jvm.internal.m0 r7 = (kotlin.jvm.internal.m0) r7
            java.lang.Object r10 = r1.f12901t
            kotlin.jvm.internal.m0 r10 = (kotlin.jvm.internal.m0) r10
            java.lang.Object r11 = r1.f12900s
            kotlin.jvm.internal.m0 r11 = (kotlin.jvm.internal.m0) r11
            java.lang.Object r12 = r1.f12899r
            ln.m0 r12 = (ln.m0) r12
            java.lang.Object r13 = r1.f12898q
            n5.f r13 = (n5.f) r13
            sk.u.b(r0)
            r0 = r12
            r24 = r3
            r3 = r1
            r1 = r11
            r11 = r4
            r5 = r10
            r10 = r13
            r4 = r24
            r25 = r7
            r7 = r6
            r6 = r25
            goto L_0x0297
        L_0x0172:
            long r4 = r1.f12906y
            java.lang.Object r6 = r1.f12904w
            o5.f r6 = (o5.f) r6
            java.lang.Object r7 = r1.f12903v
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r10 = r1.f12902u
            kotlin.jvm.internal.m0 r10 = (kotlin.jvm.internal.m0) r10
            java.lang.Object r11 = r1.f12901t
            kotlin.jvm.internal.m0 r11 = (kotlin.jvm.internal.m0) r11
            java.lang.Object r12 = r1.f12900s
            kotlin.jvm.internal.m0 r12 = (kotlin.jvm.internal.m0) r12
            java.lang.Object r13 = r1.f12899r
            ln.m0 r13 = (ln.m0) r13
            java.lang.Object r14 = r1.f12898q
            n5.f r14 = (n5.f) r14
            sk.u.b(r0)
            goto L_0x024d
        L_0x0195:
            long r4 = r1.f12906y
            java.lang.Object r6 = r1.f12903v
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r7 = r1.f12902u
            kotlin.jvm.internal.m0 r7 = (kotlin.jvm.internal.m0) r7
            java.lang.Object r10 = r1.f12901t
            kotlin.jvm.internal.m0 r10 = (kotlin.jvm.internal.m0) r10
            java.lang.Object r11 = r1.f12900s
            kotlin.jvm.internal.m0 r11 = (kotlin.jvm.internal.m0) r11
            java.lang.Object r12 = r1.f12899r
            ln.m0 r12 = (ln.m0) r12
            java.lang.Object r13 = r1.f12898q
            n5.f r13 = (n5.f) r13
            sk.u.b(r0)
            r24 = r3
            r3 = r1
            r1 = r11
            r25 = r4
            r4 = r24
            r5 = r10
            r10 = r13
            r13 = r25
            r27 = r7
            r7 = r6
            r6 = r27
            goto L_0x0207
        L_0x01c4:
            sk.u.b(r0)
            kotlin.jvm.internal.m0 r0 = new kotlin.jvm.internal.m0
            r0.<init>()
            kotlin.jvm.internal.m0 r4 = new kotlin.jvm.internal.m0
            r4.<init>()
            kotlin.jvm.internal.m0 r5 = new kotlin.jvm.internal.m0
            r5.<init>()
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            r10 = r2
            r7 = r6
            r11 = 0
            r6 = r5
            r5 = r4
            r4 = r3
            r3 = r1
            r1 = r0
            r0 = r29
        L_0x01e6:
            nn.d<o5.f> r13 = r10.f12846g
            r3.f12898q = r10
            r3.f12899r = r0
            r3.f12900s = r1
            r3.f12901t = r5
            r3.f12902u = r6
            r3.f12903v = r7
            r3.f12904w = r9
            r3.f12906y = r11
            r3.B = r8
            java.lang.Object r13 = r13.c(r3)
            if (r13 != r4) goto L_0x0201
            return r4
        L_0x0201:
            r24 = r11
            r12 = r0
            r0 = r13
            r13 = r24
        L_0x0207:
            o5.f r0 = (o5.f) r0
            boolean r11 = r0 instanceof o5.d
            if (r11 == 0) goto L_0x02cc
            boolean r11 = r0 instanceof o5.g
            if (r11 == 0) goto L_0x02a2
            h(r6, r5, r1)
            cl.n<java.lang.Throwable, java.lang.Long, kotlin.coroutines.d<? super java.lang.Boolean>, java.lang.Object> r11 = r10.f12845f
            if (r11 == 0) goto L_0x026b
            r15 = r0
            o5.g r15 = (o5.g) r15
            java.lang.Throwable r15 = r15.a()
            java.lang.Long r9 = kotlin.coroutines.jvm.internal.b.d(r13)
            r3.f12898q = r10
            r3.f12899r = r12
            r3.f12900s = r1
            r3.f12901t = r5
            r3.f12902u = r6
            r3.f12903v = r7
            r3.f12904w = r0
            r3.f12906y = r13
            r8 = 2
            r3.B = r8
            java.lang.Object r8 = r11.invoke(r15, r9, r3)
            if (r8 != r4) goto L_0x023d
            return r4
        L_0x023d:
            r11 = r5
            r24 = r6
            r6 = r0
            r0 = r8
            r25 = r12
            r12 = r1
            r1 = r3
            r3 = r4
            r4 = r13
            r14 = r10
            r13 = r25
            r10 = r24
        L_0x024d:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r8 = 1
            if (r0 != r8) goto L_0x025b
            r0 = r6
            r6 = r10
            r10 = r14
            r8 = 1
            goto L_0x025f
        L_0x025b:
            r0 = r6
            r6 = r10
            r10 = r14
            r8 = 0
        L_0x025f:
            r24 = r3
            r3 = r1
            r1 = r12
            r25 = r4
            r4 = r24
            r5 = r11
            r11 = r25
            goto L_0x0271
        L_0x026b:
            r8 = 0
            r24 = r13
            r13 = r12
            r11 = r24
        L_0x0271:
            if (r8 == 0) goto L_0x029b
            r8 = 1
            long r8 = r8 + r11
            nn.d<o5.f> r0 = r10.f12846g
            o5.k r11 = o5.k.f13248a
            r3.f12898q = r10
            r3.f12899r = r13
            r3.f12900s = r1
            r3.f12901t = r5
            r3.f12902u = r6
            r3.f12903v = r7
            r12 = 0
            r3.f12904w = r12
            r3.f12906y = r8
            r12 = 3
            r3.B = r12
            java.lang.Object r0 = r0.t(r11, r3)
            if (r0 != r4) goto L_0x0295
            return r4
        L_0x0295:
            r11 = r8
            r0 = r13
        L_0x0297:
            r8 = 1
            r9 = 0
            goto L_0x01e6
        L_0x029b:
            on.w<o5.d> r8 = r10.f12847h
            r8.a(r0)
            r0 = r13
            goto L_0x02c6
        L_0x02a2:
            boolean r8 = r0 instanceof o5.b
            if (r8 == 0) goto L_0x02c0
            java.util.Collection r0 = r7.values()
            java.util.Iterator r0 = r0.iterator()
        L_0x02ae:
            boolean r8 = r0.hasNext()
            if (r8 == 0) goto L_0x02c5
            java.lang.Object r8 = r0.next()
            o5.l r8 = (o5.l) r8
            nn.d<o5.f> r9 = r10.f12846g
            r9.k(r8)
            goto L_0x02ae
        L_0x02c0:
            on.w<o5.d> r8 = r10.f12847h
            r8.a(r0)
        L_0x02c5:
            r0 = r12
        L_0x02c6:
            r8 = 1
            r9 = 0
            r11 = 0
            goto L_0x01e6
        L_0x02cc:
            boolean r8 = r0 instanceof o5.a
            if (r8 == 0) goto L_0x0504
            boolean r8 = r0 instanceof o5.c
            if (r8 == 0) goto L_0x02da
            h(r6, r5, r1)
            kotlin.Unit r0 = kotlin.Unit.f39065a
            return r0
        L_0x02da:
            T r8 = r6.f39149a
            if (r8 != 0) goto L_0x044e
            boolean r8 = r0 instanceof o5.m
            if (r8 == 0) goto L_0x02f1
            o5.m r0 = (o5.m) r0
            b5.f r0 = r0.a()
            java.util.UUID r0 = r0.g()
            r7.remove(r0)
            goto L_0x0504
        L_0x02f1:
            n5.e r8 = r10.f12842c     // Catch:{ Exception -> 0x0417 }
            kotlin.jvm.functions.Function1<kotlin.coroutines.d<? super java.lang.String>, java.lang.Object> r9 = r10.f12840a     // Catch:{ Exception -> 0x0417 }
            r3.f12898q = r10     // Catch:{ Exception -> 0x0417 }
            r3.f12899r = r12     // Catch:{ Exception -> 0x0417 }
            r3.f12900s = r1     // Catch:{ Exception -> 0x0417 }
            r3.f12901t = r5     // Catch:{ Exception -> 0x0417 }
            r3.f12902u = r6     // Catch:{ Exception -> 0x0417 }
            r3.f12903v = r7     // Catch:{ Exception -> 0x0417 }
            r3.f12904w = r0     // Catch:{ Exception -> 0x0417 }
            r3.f12905x = r8     // Catch:{ Exception -> 0x0417 }
            r3.f12906y = r13     // Catch:{ Exception -> 0x0417 }
            r11 = 4
            r3.B = r11     // Catch:{ Exception -> 0x0417 }
            java.lang.Object r9 = r9.invoke(r3)     // Catch:{ Exception -> 0x0417 }
            if (r9 != r4) goto L_0x0311
            return r4
        L_0x0311:
            r11 = r6
            r6 = r8
            r15 = r10
            r8 = r1
            r1 = r3
            r3 = r4
            r10 = r7
            r7 = r0
            r0 = r9
            r24 = r12
            r12 = r5
            r4 = r13
            r13 = r24
        L_0x0320:
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x040f }
            java.util.List<c5.e> r9 = r15.f12841b     // Catch:{ Exception -> 0x040f }
            boolean r14 = r9 instanceof java.util.Collection     // Catch:{ Exception -> 0x040f }
            java.lang.String r2 = "Sec-WebSocket-Protocol"
            if (r14 == 0) goto L_0x0332
            boolean r14 = r9.isEmpty()     // Catch:{ Exception -> 0x040f }
            if (r14 == 0) goto L_0x0332
        L_0x0330:
            r9 = 0
            goto L_0x034d
        L_0x0332:
            java.util.Iterator r9 = r9.iterator()     // Catch:{ Exception -> 0x040f }
        L_0x0336:
            boolean r14 = r9.hasNext()     // Catch:{ Exception -> 0x040f }
            if (r14 == 0) goto L_0x0330
            java.lang.Object r14 = r9.next()     // Catch:{ Exception -> 0x040f }
            c5.e r14 = (c5.e) r14     // Catch:{ Exception -> 0x040f }
            java.lang.String r14 = r14.a()     // Catch:{ Exception -> 0x040f }
            boolean r14 = kotlin.jvm.internal.Intrinsics.a(r14, r2)     // Catch:{ Exception -> 0x040f }
            if (r14 == 0) goto L_0x0336
            r9 = 1
        L_0x034d:
            if (r9 == 0) goto L_0x0354
            java.util.List<c5.e> r2 = r15.f12841b     // Catch:{ Exception -> 0x040f }
            r29 = r3
            goto L_0x0367
        L_0x0354:
            java.util.List<c5.e> r9 = r15.f12841b     // Catch:{ Exception -> 0x040f }
            c5.e r14 = new c5.e     // Catch:{ Exception -> 0x040f }
            r29 = r3
            n5.h$a r3 = r15.f12844e     // Catch:{ Exception -> 0x040b }
            java.lang.String r3 = r3.getName()     // Catch:{ Exception -> 0x040b }
            r14.<init>(r2, r3)     // Catch:{ Exception -> 0x040b }
            java.util.List r2 = kotlin.collections.z.D0(r9, r14)     // Catch:{ Exception -> 0x040b }
        L_0x0367:
            r1.f12898q = r15     // Catch:{ Exception -> 0x040b }
            r1.f12899r = r13     // Catch:{ Exception -> 0x040b }
            r1.f12900s = r8     // Catch:{ Exception -> 0x040b }
            r1.f12901t = r12     // Catch:{ Exception -> 0x040b }
            r1.f12902u = r11     // Catch:{ Exception -> 0x040b }
            r1.f12903v = r10     // Catch:{ Exception -> 0x040b }
            r1.f12904w = r7     // Catch:{ Exception -> 0x040b }
            r3 = 0
            r1.f12905x = r3     // Catch:{ Exception -> 0x040b }
            r1.f12906y = r4     // Catch:{ Exception -> 0x040b }
            r3 = 5
            r1.B = r3     // Catch:{ Exception -> 0x040b }
            java.lang.Object r0 = r6.a(r0, r2, r1)     // Catch:{ Exception -> 0x040b }
            r3 = r29
            if (r0 != r3) goto L_0x0386
            return r3
        L_0x0386:
            r14 = r8
            r6 = r15
            r15 = r13
            r13 = r12
            r12 = r11
            r11 = r10
            r10 = r7
        L_0x038d:
            n5.d r0 = (n5.d) r0     // Catch:{ Exception -> 0x0403 }
            n5.h$a r2 = r6.f12844e
            n5.f$i r7 = r6.f12852m
            n5.h r0 = r2.a(r0, r7, r15)
            r12.f39149a = r0
            r1.f12898q = r6     // Catch:{ Exception -> 0x03d2 }
            r1.f12899r = r15     // Catch:{ Exception -> 0x03d2 }
            r1.f12900s = r14     // Catch:{ Exception -> 0x03d2 }
            r1.f12901t = r13     // Catch:{ Exception -> 0x03d2 }
            r1.f12902u = r12     // Catch:{ Exception -> 0x03d2 }
            r1.f12903v = r11     // Catch:{ Exception -> 0x03d2 }
            r1.f12904w = r10     // Catch:{ Exception -> 0x03d2 }
            r1.f12906y = r4     // Catch:{ Exception -> 0x03d2 }
            r2 = 7
            r1.B = r2     // Catch:{ Exception -> 0x03d2 }
            java.lang.Object r0 = r0.b(r1)     // Catch:{ Exception -> 0x03d2 }
            if (r0 != r3) goto L_0x03b3
            return r3
        L_0x03b3:
            r17 = 0
            ln.o0 r18 = ln.o0.UNDISPATCHED
            n5.f$k r0 = new n5.f$k
            r2 = 0
            r0.<init>(r12, r2)
            r20 = 1
            r21 = 0
            r16 = r15
            r19 = r0
            ln.y1 r0 = ln.k.d(r16, r17, r18, r19, r20, r21)
            r13.f39149a = r0
            r0 = r10
            r24 = r4
            r5 = r6
            r4 = r11
            goto L_0x0458
        L_0x03d2:
            r0 = move-exception
            r2 = r0
            r10 = r11
            r11 = r12
            r12 = r13
            r13 = r14
            r0 = r15
            r15 = r6
            r6 = 0
        L_0x03db:
            r11.f39149a = r6
            nn.d<o5.f> r7 = r15.f12846g
            o5.g r8 = new o5.g
            r8.<init>(r2)
            r1.f12898q = r15
            r1.f12899r = r0
            r1.f12900s = r13
            r1.f12901t = r12
            r1.f12902u = r11
            r1.f12903v = r10
            r1.f12904w = r6
            r1.f12906y = r4
            r2 = 8
            r1.B = r2
            java.lang.Object r2 = r7.t(r8, r1)
            if (r2 != r3) goto L_0x03ff
            return r3
        L_0x03ff:
            r7 = r10
            r6 = r11
            goto L_0x0072
        L_0x0403:
            r0 = move-exception
            r7 = r12
            r10 = r13
            r12 = r15
            r13 = r6
            r6 = r11
            r11 = r14
            goto L_0x0426
        L_0x040b:
            r0 = move-exception
            r3 = r29
            goto L_0x0410
        L_0x040f:
            r0 = move-exception
        L_0x0410:
            r6 = r10
            r7 = r11
            r10 = r12
            r12 = r13
            r13 = r15
            r11 = r8
            goto L_0x0426
        L_0x0417:
            r0 = move-exception
            r11 = r1
            r1 = r3
            r3 = r4
            r24 = r10
            r10 = r5
            r4 = r13
            r13 = r24
            r25 = r7
            r7 = r6
            r6 = r25
        L_0x0426:
            nn.d<o5.f> r2 = r13.f12846g
            o5.g r8 = new o5.g
            r8.<init>(r0)
            r1.f12898q = r13
            r1.f12899r = r12
            r1.f12900s = r11
            r1.f12901t = r10
            r1.f12902u = r7
            r1.f12903v = r6
            r9 = 0
            r1.f12904w = r9
            r1.f12905x = r9
            r1.f12906y = r4
            r0 = 6
            r1.B = r0
            java.lang.Object r0 = r2.t(r8, r1)
            if (r0 != r3) goto L_0x00cb
            return r3
        L_0x044a:
            r2 = r28
            goto L_0x0297
        L_0x044e:
            r15 = r12
            r12 = r6
            r24 = r13
            r14 = r1
            r1 = r3
            r3 = r4
            r13 = r5
            r4 = r7
            r5 = r10
        L_0x0458:
            r10 = r24
            r2 = r0
            o5.a r2 = (o5.a) r2
            boolean r6 = r2 instanceof o5.l
            if (r6 == 0) goto L_0x047b
            r2 = r0
            o5.l r2 = (o5.l) r2
            b5.f r6 = r2.a()
            java.util.UUID r6 = r6.g()
            r4.put(r6, r0)
            T r0 = r12.f39149a
            n5.h r0 = (n5.h) r0
            b5.f r2 = r2.a()
            r0.k(r2)
            goto L_0x04bf
        L_0x047b:
            boolean r6 = r2 instanceof o5.m
            if (r6 == 0) goto L_0x0498
            o5.m r0 = (o5.m) r0
            b5.f r2 = r0.a()
            java.util.UUID r2 = r2.g()
            r4.remove(r2)
            T r2 = r12.f39149a
            n5.h r2 = (n5.h) r2
            b5.f r0 = r0.a()
            r2.l(r0)
            goto L_0x04bf
        L_0x0498:
            boolean r0 = r2 instanceof o5.k
            if (r0 == 0) goto L_0x04bf
            nn.d<o5.f> r0 = r5.f12846g
            o5.b r2 = new o5.b
            r2.<init>()
            r1.f12898q = r5
            r1.f12899r = r15
            r1.f12900s = r14
            r1.f12901t = r13
            r1.f12902u = r12
            r1.f12903v = r4
            r6 = 0
            r1.f12904w = r6
            r1.f12906y = r10
            r6 = 9
            r1.B = r6
            java.lang.Object r0 = r0.t(r2, r1)
            if (r0 != r3) goto L_0x04bf
            return r3
        L_0x04bf:
            r7 = r1
            r8 = r3
            r9 = r4
            r22 = r10
            r0 = r15
            r10 = r5
            boolean r1 = r9.isEmpty()
            if (r1 == 0) goto L_0x04eb
            r17 = 0
            r18 = 0
            n5.f$l r19 = new n5.f$l
            r6 = 0
            r1 = r19
            r2 = r10
            r3 = r12
            r4 = r13
            r5 = r14
            r1.<init>(r2, r3, r4, r5, r6)
            r20 = 3
            r21 = 0
            r16 = r0
            ln.y1 r1 = ln.k.d(r16, r17, r18, r19, r20, r21)
            r14.f39149a = r1
            r2 = 1
            r11 = 0
            goto L_0x04f8
        L_0x04eb:
            T r1 = r14.f39149a
            ln.y1 r1 = (ln.y1) r1
            r2 = 1
            r11 = 0
            if (r1 == 0) goto L_0x04f6
            ln.y1.a.a(r1, r11, r2, r11)
        L_0x04f6:
            r14.f39149a = r11
        L_0x04f8:
            r2 = r28
            r3 = r7
            r4 = r8
            r7 = r9
            r9 = r11
            r6 = r12
            r5 = r13
            r1 = r14
            r11 = r22
            goto L_0x050b
        L_0x0504:
            r2 = 1
            r11 = 0
            r2 = r28
            r9 = r11
            r0 = r12
            r11 = r13
        L_0x050b:
            r8 = 1
            goto L_0x01e6
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.f.g(ln.m0, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public static final void h(kotlin.jvm.internal.m0<h> m0Var, kotlin.jvm.internal.m0<y1> m0Var2, kotlin.jvm.internal.m0<y1> m0Var3) {
        h hVar = (h) m0Var.f39149a;
        if (hVar != null) {
            hVar.a();
        }
        m0Var.f39149a = null;
        y1 y1Var = (y1) m0Var2.f39149a;
        if (y1Var != null) {
            y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
        }
        m0Var2.f39149a = null;
        y1 y1Var2 = (y1) m0Var3.f39149a;
        if (y1Var2 != null) {
            y1.a.a(y1Var2, (CancellationException) null, 1, (Object) null);
        }
        m0Var3.f39149a = null;
    }

    @NotNull
    public <D extends s.a> on.f<b5.g<D>> a(@NotNull b5.f<D> fVar) {
        j5.d dVar = new j5.d();
        return on.h.F(new d(new e(j5.g.a(new c(on.h.I(this.f12848i, new C0181f(this, fVar, (kotlin.coroutines.d<? super C0181f>) null)), fVar), new g(fVar, (kotlin.coroutines.d<? super g>) null)), fVar, dVar), dVar), new h(this, fVar, (kotlin.coroutines.d<? super h>) null));
    }

    public void dispose() {
        this.f12846g.k(o5.c.f13238a);
    }
}
