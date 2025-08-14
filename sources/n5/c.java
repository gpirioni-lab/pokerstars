package n5;

import b5.s;
import com.google.firebase.messaging.Constants;
import com.urbanairship.remotedata.RemoteData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.m0;
import n5.h;
import org.jetbrains.annotations.NotNull;
import sk.u;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\"B`\b\u0007\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010\u0012.\b\u0002\u0010\u0017\u001a(\b\u0001\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00050\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0014\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0018ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u0013\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u001e\u0010\t\u001a\u00020\u00022\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H\u0016J \u0010\u000e\u001a\u00020\u0002\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016J \u0010\u000f\u001a\u00020\u0002\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R=\u0010\u0017\u001a(\b\u0001\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00050\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00148\u0002X\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\u0002\u0004\n\u0002\b\u0019¨\u0006#"}, d2 = {"Ln5/c;", "Ln5/h;", "", "b", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "", "", "messageMap", "d", "Lb5/s$a;", "D", "Lb5/f;", "request", "k", "l", "", "c", "J", "connectionAcknowledgeTimeoutMs", "Lkotlin/Function1;", "Lkotlin/coroutines/d;", "Lkotlin/jvm/functions/Function1;", "connectionPayload", "Ln5/g;", "e", "Ln5/g;", "frameType", "Ln5/d;", "webSocketConnection", "Ln5/h$b;", "listener", "<init>", "(Ln5/d;Ln5/h$b;JLkotlin/jvm/functions/Function1;Ln5/g;)V", "a", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class c extends h {

    /* renamed from: c  reason: collision with root package name */
    private final long f12826c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Function1<d<? super Map<String, ? extends Object>>, Object> f12827d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final g f12828e;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @f(c = "com.apollographql.apollo3.network.ws.SubscriptionWsProtocol", f = "SubscriptionWsProtocol.kt", l = {31, 38}, m = "connectionInit")
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f12833q;

        /* renamed from: r  reason: collision with root package name */
        Object f12834r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f12835s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ c f12836t;

        /* renamed from: u  reason: collision with root package name */
        int f12837u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(c cVar, d<? super b> dVar) {
            super(dVar);
            this.f12836t = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12835s = obj;
            this.f12837u |= Integer.MIN_VALUE;
            return this.f12836t.b(this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @f(c = "com.apollographql.apollo3.network.ws.SubscriptionWsProtocol$connectionInit$2", f = "SubscriptionWsProtocol.kt", l = {39}, m = "invokeSuspend")
    /* renamed from: n5.c$c  reason: collision with other inner class name */
    static final class C0177c extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f12838q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ c f12839r;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0177c(c cVar, d<? super C0177c> dVar) {
            super(2, dVar);
            this.f12839r = cVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new C0177c(this.f12839r, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((C0177c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f12838q;
            if (i10 == 0) {
                u.b(obj);
                c cVar = this.f12839r;
                this.f12838q = 1;
                obj = cVar.e(this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Map map = (Map) obj;
            Object obj2 = map.get(SessionDescription.ATTR_TYPE);
            if (Intrinsics.a(obj2, "connection_ack")) {
                return Unit.f39065a;
            }
            if (!Intrinsics.a(obj2, "connection_error")) {
                System.out.println("unknown message while waiting for connection_ack: '" + obj2);
                return Unit.f39065a;
            }
            throw new h5.c("Connection error:\n" + map, (Object) null, 2, (DefaultConstructorMarker) null);
        }
    }

    public c(@NotNull d dVar, @NotNull h.b bVar, long j10, @NotNull Function1<? super d<? super Map<String, ? extends Object>>, ? extends Object> function1, @NotNull g gVar) {
        super(dVar, bVar);
        this.f12826c = j10;
        this.f12827d = function1;
        this.f12828e = gVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0086 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof n5.c.b
            if (r0 == 0) goto L_0x0013
            r0 = r8
            n5.c$b r0 = (n5.c.b) r0
            int r1 = r0.f12837u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f12837u = r1
            goto L_0x0018
        L_0x0013:
            n5.c$b r0 = new n5.c$b
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f12835s
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f12837u
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0040
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            sk.u.b(r8)
            goto L_0x0087
        L_0x002c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0034:
            java.lang.Object r2 = r0.f12834r
            java.util.Map r2 = (java.util.Map) r2
            java.lang.Object r4 = r0.f12833q
            n5.c r4 = (n5.c) r4
            sk.u.b(r8)
            goto L_0x0064
        L_0x0040:
            sk.u.b(r8)
            kotlin.Pair[] r8 = new kotlin.Pair[r4]
            r2 = 0
            java.lang.String r5 = "type"
            java.lang.String r6 = "connection_init"
            kotlin.Pair r5 = sk.y.a(r5, r6)
            r8[r2] = r5
            java.util.Map r2 = kotlin.collections.n0.m(r8)
            kotlin.jvm.functions.Function1<kotlin.coroutines.d<? super java.util.Map<java.lang.String, ? extends java.lang.Object>>, java.lang.Object> r8 = r7.f12827d
            r0.f12833q = r7
            r0.f12834r = r2
            r0.f12837u = r4
            java.lang.Object r8 = r8.invoke(r0)
            if (r8 != r1) goto L_0x0063
            return r1
        L_0x0063:
            r4 = r7
        L_0x0064:
            java.util.Map r8 = (java.util.Map) r8
            if (r8 == 0) goto L_0x006d
            java.lang.String r5 = "payload"
            r2.put(r5, r8)
        L_0x006d:
            n5.g r8 = r4.f12828e
            r4.h(r2, r8)
            long r5 = r4.f12826c
            n5.c$c r8 = new n5.c$c
            r2 = 0
            r8.<init>(r4, r2)
            r0.f12833q = r2
            r0.f12834r = r2
            r0.f12837u = r3
            java.lang.Object r8 = ln.c3.c(r5, r8, r0)
            if (r8 != r1) goto L_0x0087
            return r1
        L_0x0087:
            kotlin.Unit r8 = kotlin.Unit.f39065a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.c.b(kotlin.coroutines.d):java.lang.Object");
    }

    public void d(@NotNull Map<String, ? extends Object> map) {
        Object obj = map.get(SessionDescription.ATTR_TYPE);
        if (Intrinsics.a(obj, "data")) {
            c().c((String) map.get(TtmlNode.ATTR_ID), (Map) map.get("payload"));
        } else if (Intrinsics.a(obj, Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
            Object obj2 = map.get(TtmlNode.ATTR_ID);
            if (obj2 instanceof String) {
                c().b((String) obj2, (Map) map.get("payload"));
            } else {
                c().d((Map) map.get("payload"));
            }
        } else if (Intrinsics.a(obj, "complete")) {
            c().a((String) map.get(TtmlNode.ATTR_ID));
        }
    }

    public <D extends s.a> void k(@NotNull b5.f<D> fVar) {
        h(n0.l(y.a(SessionDescription.ATTR_TYPE, TtmlNode.START), y.a(TtmlNode.ATTR_ID, fVar.g().toString()), y.a("payload", c5.b.f8519b.g(fVar))), this.f12828e);
    }

    public <D extends s.a> void l(@NotNull b5.f<D> fVar) {
        h(n0.l(y.a(SessionDescription.ATTR_TYPE, "stop"), y.a(TtmlNode.ATTR_ID, fVar.g().toString())), this.f12828e);
    }

    @Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001BP\b\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012.\b\u0002\u0010\u0014\u001a(\b\u0001\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00110\r\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0015ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR=\u0010\u0014\u001a(\b\u0001\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00110\r8\u0002X\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00108VX\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Ln5/c$a;", "Ln5/h$a;", "Ln5/d;", "webSocketConnection", "Ln5/h$b;", "listener", "Lln/m0;", "scope", "Ln5/h;", "a", "", "J", "connectionAcknowledgeTimeoutMs", "Lkotlin/Function1;", "Lkotlin/coroutines/d;", "", "", "", "b", "Lkotlin/jvm/functions/Function1;", "connectionPayload", "Ln5/g;", "c", "Ln5/g;", "frameType", "getName", "()Ljava/lang/String;", "name", "<init>", "(JLkotlin/jvm/functions/Function1;Ln5/g;)V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
    public static final class a implements h.a {

        /* renamed from: a  reason: collision with root package name */
        private final long f12829a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Function1<d<? super Map<String, ? extends Object>>, Object> f12830b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final g f12831c;

        @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u0001\n\u0000\u0010\u0001\u001a\u0004\u0018\u00010\u0000H@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 5, 1})
        @f(c = "com.apollographql.apollo3.network.ws.SubscriptionWsProtocol$Factory$1", f = "SubscriptionWsProtocol.kt", l = {}, m = "invokeSuspend")
        /* renamed from: n5.c$a$a  reason: collision with other inner class name */
        static final class C0176a extends l implements Function1<d, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f12832q;

            C0176a(d<? super C0176a> dVar) {
                super(1, dVar);
            }

            @NotNull
            public final d<Unit> create(@NotNull d<?> dVar) {
                return new C0176a(dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f12832q == 0) {
                    u.b(obj);
                    return null;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /* renamed from: l */
            public final Object invoke(d dVar) {
                return ((C0176a) create(dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        public a(long j10, @NotNull Function1<? super d<? super Map<String, ? extends Object>>, ? extends Object> function1, @NotNull g gVar) {
            this.f12829a = j10;
            this.f12830b = function1;
            this.f12831c = gVar;
        }

        @NotNull
        public h a(@NotNull d dVar, @NotNull h.b bVar, @NotNull m0 m0Var) {
            return new c(dVar, bVar, this.f12829a, this.f12830b, this.f12831c);
        }

        @NotNull
        public String getName() {
            return "graphql-ws";
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(long j10, Function1 function1, g gVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS : j10, (i10 & 2) != 0 ? new C0176a((d<? super C0176a>) null) : function1, (i10 & 4) != 0 ? g.Text : gVar);
        }
    }
}
