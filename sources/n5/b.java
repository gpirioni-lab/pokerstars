package n5;

import b5.s;
import c5.l;
import com.google.firebase.messaging.Constants;
import com.urbanairship.remotedata.RemoteData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ln.m0;
import ln.o0;
import ln.y1;
import n5.h;
import org.jetbrains.annotations.NotNull;
import sk.u;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00012B¨\u0001\b\u0000\u0012.\b\u0002\u0010\u0016\u001a(\b\u0001\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\r0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0012\u0012\u0018\b\u0002\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\r\u0012\u0018\b\u0002\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\r\u0012\u0006\u0010\u001d\u001a\u00020\u001b\u0012\u0006\u0010\u001f\u001a\u00020\u001b\u0012\u0006\u0010#\u001a\u00020 \u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u0010'\u001a\u00020$\u0012\u0006\u0010+\u001a\u00020(ø\u0001\u0000¢\u0006\u0004\b0\u00101J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0013\u0010\u0004\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\n\u001a\u00020\u0002\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016J \u0010\u000b\u001a\u00020\u0002\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016J\u0013\u0010\f\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0005J\u001e\u0010\u0011\u001a\u00020\u00022\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\rH\u0016R=\u0010\u0016\u001a(\b\u0001\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\r0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00128\u0002X\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R$\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R$\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010#\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*\u0002\u0004\n\u0002\b\u0019¨\u00063"}, d2 = {"Ln5/b;", "Ln5/h;", "", "t", "b", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lb5/s$a;", "D", "Lb5/f;", "request", "k", "l", "f", "", "", "", "messageMap", "d", "Lkotlin/Function1;", "Lkotlin/coroutines/d;", "c", "Lkotlin/jvm/functions/Function1;", "connectionPayload", "Ljava/util/Map;", "pingPayload", "e", "pongPayload", "", "J", "connectionAcknowledgeTimeoutMs", "g", "pingIntervalMillis", "Ln5/g;", "h", "Ln5/g;", "frameType", "Lln/m0;", "i", "Lln/m0;", "scope", "Lc5/l;", "j", "Lc5/l;", "webSocketPayloadComposer", "Ln5/d;", "webSocketConnection", "Ln5/h$b;", "listener", "<init>", "(Lkotlin/jvm/functions/Function1;Ljava/util/Map;Ljava/util/Map;JJLn5/g;Ln5/d;Ln5/h$b;Lln/m0;Lc5/l;)V", "a", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class b extends h {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Function1<kotlin.coroutines.d<? super Map<String, ? extends Object>>, Object> f12799c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final Map<String, Object> f12800d;

    /* renamed from: e  reason: collision with root package name */
    private final Map<String, Object> f12801e;

    /* renamed from: f  reason: collision with root package name */
    private final long f12802f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final long f12803g;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final g f12804h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final m0 f12805i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final l f12806j;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @f(c = "com.apollographql.apollo3.network.ws.GraphQLWsProtocol", f = "GraphQLWsProtocol.kt", l = {79, 86}, m = "connectionInit")
    /* renamed from: n5.b$b  reason: collision with other inner class name */
    static final class C0175b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f12816q;

        /* renamed from: r  reason: collision with root package name */
        Object f12817r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f12818s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ b f12819t;

        /* renamed from: u  reason: collision with root package name */
        int f12820u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0175b(b bVar, kotlin.coroutines.d<? super C0175b> dVar) {
            super(dVar);
            this.f12819t = bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12818s = obj;
            this.f12820u |= Integer.MIN_VALUE;
            return this.f12819t.b(this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @f(c = "com.apollographql.apollo3.network.ws.GraphQLWsProtocol$connectionInit$2", f = "GraphQLWsProtocol.kt", l = {87}, m = "invokeSuspend")
    static final class c extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f12821q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ b f12822r;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(b bVar, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f12822r = bVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f12822r, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f12821q;
            if (i10 == 0) {
                u.b(obj);
                b bVar = this.f12822r;
                this.f12821q = 1;
                obj = bVar.e(this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = ((Map) obj).get(SessionDescription.ATTR_TYPE);
            if (Intrinsics.a(obj2, "connection_ack")) {
                return Unit.f39065a;
            }
            if (Intrinsics.a(obj2, "ping")) {
                this.f12822r.t();
            } else {
                System.out.println("unknown graphql-ws message while waiting for connection_ack: '" + obj2);
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @f(c = "com.apollographql.apollo3.network.ws.GraphQLWsProtocol$run$2", f = "GraphQLWsProtocol.kt", l = {128}, m = "invokeSuspend")
    static final class d extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f12823q;

        /* renamed from: r  reason: collision with root package name */
        int f12824r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ b f12825s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(b bVar, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f12825s = bVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new d(this.f12825s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((d) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        /* JADX WARNING: Removed duplicated region for block: B:12:0x0055 A[RETURN] */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r5.f12824r
                r2 = 1
                if (r1 == 0) goto L_0x001c
                if (r1 != r2) goto L_0x0014
                java.lang.Object r1 = r5.f12823q
                java.util.Map r1 = (java.util.Map) r1
                sk.u.b(r6)
                r6 = r5
                goto L_0x0056
            L_0x0014:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L_0x001c:
                sk.u.b(r6)
                kotlin.Pair[] r6 = new kotlin.Pair[r2]
                r1 = 0
                java.lang.String r3 = "type"
                java.lang.String r4 = "ping"
                kotlin.Pair r3 = sk.y.a(r3, r4)
                r6[r1] = r3
                java.util.Map r6 = kotlin.collections.n0.m(r6)
                n5.b r1 = r5.f12825s
                java.util.Map r1 = r1.f12800d
                if (r1 == 0) goto L_0x0043
                n5.b r1 = r5.f12825s
                java.util.Map r1 = r1.f12800d
                java.lang.String r3 = "payload"
                r6.put(r3, r1)
            L_0x0043:
                r1 = r6
                r6 = r5
            L_0x0045:
                n5.b r3 = r6.f12825s
                long r3 = r3.f12803g
                r6.f12823q = r1
                r6.f12824r = r2
                java.lang.Object r3 = ln.w0.a(r3, r6)
                if (r3 != r0) goto L_0x0056
                return r0
            L_0x0056:
                n5.b r3 = r6.f12825s
                n5.g r4 = r3.f12804h
                r3.h(r1, r4)
                goto L_0x0045
            */
            throw new UnsupportedOperationException("Method not decompiled: n5.b.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public b(@NotNull Function1<? super kotlin.coroutines.d<? super Map<String, ? extends Object>>, ? extends Object> function1, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, long j10, long j11, @NotNull g gVar, @NotNull d dVar, @NotNull h.b bVar, @NotNull m0 m0Var, @NotNull l lVar) {
        super(dVar, bVar);
        this.f12799c = function1;
        this.f12800d = map;
        this.f12801e = map2;
        this.f12802f = j10;
        this.f12803g = j11;
        this.f12804h = gVar;
        this.f12805i = m0Var;
        this.f12806j = lVar;
    }

    /* access modifiers changed from: private */
    public final void t() {
        Map m10 = n0.m(y.a(SessionDescription.ATTR_TYPE, "pong"));
        Map<String, Object> map = this.f12801e;
        if (map != null) {
            m10.put("payload", map);
        }
        h(m10, this.f12804h);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0086 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof n5.b.C0175b
            if (r0 == 0) goto L_0x0013
            r0 = r8
            n5.b$b r0 = (n5.b.C0175b) r0
            int r1 = r0.f12820u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f12820u = r1
            goto L_0x0018
        L_0x0013:
            n5.b$b r0 = new n5.b$b
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f12818s
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f12820u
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
            java.lang.Object r2 = r0.f12817r
            java.util.Map r2 = (java.util.Map) r2
            java.lang.Object r4 = r0.f12816q
            n5.b r4 = (n5.b) r4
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
            kotlin.jvm.functions.Function1<kotlin.coroutines.d<? super java.util.Map<java.lang.String, ? extends java.lang.Object>>, java.lang.Object> r8 = r7.f12799c
            r0.f12816q = r7
            r0.f12817r = r2
            r0.f12820u = r4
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
            n5.g r8 = r4.f12804h
            r4.h(r2, r8)
            long r5 = r4.f12802f
            n5.b$c r8 = new n5.b$c
            r2 = 0
            r8.<init>(r4, r2)
            r0.f12816q = r2
            r0.f12817r = r2
            r0.f12820u = r3
            java.lang.Object r8 = ln.c3.c(r5, r8, r0)
            if (r8 != r1) goto L_0x0087
            return r1
        L_0x0087:
            kotlin.Unit r8 = kotlin.Unit.f39065a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.b.b(kotlin.coroutines.d):java.lang.Object");
    }

    public void d(@NotNull Map<String, ? extends Object> map) {
        Object obj = map.get(SessionDescription.ATTR_TYPE);
        if (Intrinsics.a(obj, "next")) {
            c().c((String) map.get(TtmlNode.ATTR_ID), (Map) map.get("payload"));
        } else if (Intrinsics.a(obj, Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
            c().c((String) map.get(TtmlNode.ATTR_ID), m0.f(y.a("errors", map.get("payload"))));
            c().a((String) map.get(TtmlNode.ATTR_ID));
        } else if (Intrinsics.a(obj, "complete")) {
            c().a((String) map.get(TtmlNode.ATTR_ID));
        } else if (Intrinsics.a(obj, "ping")) {
            t();
        } else {
            Intrinsics.a(obj, "pong");
        }
    }

    public Object f(@NotNull kotlin.coroutines.d<? super Unit> dVar) {
        if (this.f12803g > 0) {
            y1 unused = k.d(this.f12805i, (CoroutineContext) null, (o0) null, new d(this, (kotlin.coroutines.d<? super d>) null), 3, (Object) null);
        }
        Object f10 = super.f(dVar);
        if (f10 == d.f()) {
            return f10;
        }
        return Unit.f39065a;
    }

    public <D extends s.a> void k(@NotNull b5.f<D> fVar) {
        h(n0.l(y.a(SessionDescription.ATTR_TYPE, "subscribe"), y.a(TtmlNode.ATTR_ID, fVar.g().toString()), y.a("payload", this.f12806j.a(fVar))), this.f12804h);
    }

    public <D extends s.a> void l(@NotNull b5.f<D> fVar) {
        h(n0.l(y.a(SessionDescription.ATTR_TYPE, "complete"), y.a(TtmlNode.ATTR_ID, fVar.g().toString())), this.f12804h);
    }

    @Metadata(bv = {}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b'\u0010(B\u0001\b\u0016\u0012.\b\u0002\u0010\u0010\u001a(\b\u0001\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011\u0012\u0018\b\u0002\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\u0018\b\u0002\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001cø\u0001\u0000¢\u0006\u0004\b'\u0010)J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016RA\u0010\u0010\u001a*\b\u0001\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\n8\u0002@\u0002X\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R&\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R&\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020\r8VX\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, d2 = {"Ln5/b$a;", "Ln5/h$a;", "Ln5/d;", "webSocketConnection", "Ln5/h$b;", "listener", "Lln/m0;", "scope", "Ln5/h;", "a", "Lkotlin/Function1;", "Lkotlin/coroutines/d;", "", "", "", "Lkotlin/jvm/functions/Function1;", "connectionPayload", "", "b", "Ljava/lang/Long;", "pingIntervalMillis", "c", "Ljava/util/Map;", "pingPayload", "d", "pongPayload", "e", "connectionAcknowledgeTimeoutMs", "Ln5/g;", "f", "Ln5/g;", "frameType", "Lc5/l;", "g", "Lc5/l;", "webSocketPayloadComposer", "getName", "()Ljava/lang/String;", "name", "<init>", "()V", "(Lkotlin/jvm/functions/Function1;JLjava/util/Map;Ljava/util/Map;JLn5/g;)V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
    public static final class a implements h.a {

        /* renamed from: a  reason: collision with root package name */
        private Function1<? super kotlin.coroutines.d<? super Map<String, ? extends Object>>, ? extends Object> f12807a;

        /* renamed from: b  reason: collision with root package name */
        private Long f12808b;

        /* renamed from: c  reason: collision with root package name */
        private Map<String, ? extends Object> f12809c;

        /* renamed from: d  reason: collision with root package name */
        private Map<String, ? extends Object> f12810d;

        /* renamed from: e  reason: collision with root package name */
        private Long f12811e;

        /* renamed from: f  reason: collision with root package name */
        private g f12812f;

        /* renamed from: g  reason: collision with root package name */
        private l f12813g;

        @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u0001\n\u0000\u0010\u0001\u001a\u0004\u0018\u00010\u0000H@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 5, 1})
        @f(c = "com.apollographql.apollo3.network.ws.GraphQLWsProtocol$Factory$1", f = "GraphQLWsProtocol.kt", l = {}, m = "invokeSuspend")
        /* renamed from: n5.b$a$a  reason: collision with other inner class name */
        static final class C0173a extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f12814q;

            C0173a(kotlin.coroutines.d<? super C0173a> dVar) {
                super(1, dVar);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
                return new C0173a(dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f12814q == 0) {
                    u.b(obj);
                    return null;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /* renamed from: l */
            public final Object invoke(kotlin.coroutines.d dVar) {
                return ((C0173a) create(dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u0001\n\u0000\u0010\u0001\u001a\u0004\u0018\u00010\u0000H@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 5, 1})
        @f(c = "com.apollographql.apollo3.network.ws.GraphQLWsProtocol$Factory$create$connectionPayload$1", f = "GraphQLWsProtocol.kt", l = {}, m = "invokeSuspend")
        /* renamed from: n5.b$a$b  reason: collision with other inner class name */
        static final class C0174b extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f12815q;

            C0174b(kotlin.coroutines.d<? super C0174b> dVar) {
                super(1, dVar);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
                return new C0174b(dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f12815q == 0) {
                    u.b(obj);
                    return null;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /* renamed from: l */
            public final Object invoke(kotlin.coroutines.d dVar) {
                return ((C0174b) create(dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        public a() {
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ a(kotlin.jvm.functions.Function1 r9, long r10, java.util.Map r12, java.util.Map r13, long r14, n5.g r16, int r17, kotlin.jvm.internal.DefaultConstructorMarker r18) {
            /*
                r8 = this;
                r0 = r17 & 1
                r1 = 0
                if (r0 == 0) goto L_0x000b
                n5.b$a$a r0 = new n5.b$a$a
                r0.<init>(r1)
                goto L_0x000c
            L_0x000b:
                r0 = r9
            L_0x000c:
                r2 = r17 & 2
                if (r2 == 0) goto L_0x0013
                r2 = -1
                goto L_0x0014
            L_0x0013:
                r2 = r10
            L_0x0014:
                r4 = r17 & 4
                if (r4 == 0) goto L_0x001a
                r4 = r1
                goto L_0x001b
            L_0x001a:
                r4 = r12
            L_0x001b:
                r5 = r17 & 8
                if (r5 == 0) goto L_0x0020
                goto L_0x0021
            L_0x0020:
                r1 = r13
            L_0x0021:
                r5 = r17 & 16
                if (r5 == 0) goto L_0x0028
                r5 = 10000(0x2710, double:4.9407E-320)
                goto L_0x0029
            L_0x0028:
                r5 = r14
            L_0x0029:
                r7 = r17 & 32
                if (r7 == 0) goto L_0x0030
                n5.g r7 = n5.g.Text
                goto L_0x0032
            L_0x0030:
                r7 = r16
            L_0x0032:
                r9 = r8
                r10 = r0
                r11 = r2
                r13 = r4
                r14 = r1
                r15 = r5
                r17 = r7
                r9.<init>(r10, r11, r13, r14, r15, r17)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: n5.b.a.<init>(kotlin.jvm.functions.Function1, long, java.util.Map, java.util.Map, long, n5.g, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        @NotNull
        public h a(@NotNull d dVar, @NotNull h.b bVar, @NotNull m0 m0Var) {
            long j10;
            long j11;
            Function1 function1 = this.f12807a;
            if (function1 == null) {
                function1 = new C0174b((kotlin.coroutines.d<? super C0174b>) null);
            }
            Function1 function12 = function1;
            Long l10 = this.f12811e;
            if (l10 != null) {
                j10 = l10.longValue();
            } else {
                j10 = RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS;
            }
            long j12 = j10;
            Long l11 = this.f12808b;
            if (l11 != null) {
                j11 = l11.longValue();
            } else {
                j11 = -1;
            }
            long j13 = j11;
            g gVar = this.f12812f;
            if (gVar == null) {
                gVar = g.Text;
            }
            g gVar2 = gVar;
            Map<String, ? extends Object> map = this.f12809c;
            Map<String, ? extends Object> map2 = this.f12810d;
            l lVar = this.f12813g;
            if (lVar == null) {
                lVar = new c5.c();
            }
            return new b(function12, map, map2, j12, j13, gVar2, dVar, bVar, m0Var, lVar);
        }

        @NotNull
        public String getName() {
            return "graphql-transport-ws";
        }

        public a(@NotNull Function1<? super kotlin.coroutines.d<? super Map<String, ? extends Object>>, ? extends Object> function1, long j10, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, long j11, @NotNull g gVar) {
            this();
            this.f12807a = function1;
            this.f12808b = Long.valueOf(j10);
            this.f12809c = map;
            this.f12810d = map2;
            this.f12811e = Long.valueOf(j11);
            this.f12812f = gVar;
        }
    }
}
