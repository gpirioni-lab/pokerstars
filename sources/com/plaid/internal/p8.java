package com.plaid.internal;

import com.google.protobuf.Timestamp;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventResponse;
import com.plaid.internal.m9;
import com.plaid.internal.xd;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ln.c1;
import ln.i;
import ln.j0;
import ln.m0;
import ln.o0;
import ln.r1;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

public final class p8 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final ch f23073a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final r8 f23074b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final j0 f23075c = c1.b().a1(1);

    /* renamed from: d  reason: collision with root package name */
    public Long f23076d;

    @f(c = "com.plaid.internal.workflow.LinkWorkflowAnalytics$trackEvent$1", f = "LinkWorkflowAnalytics.kt", l = {137}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23077a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ p8 f23078b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f23079c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ Workflow$LinkWorkflowEventRequest.Event f23080d;

        @f(c = "com.plaid.internal.workflow.LinkWorkflowAnalytics$trackEvent$1$1", f = "LinkWorkflowAnalytics.kt", l = {142}, m = "invokeSuspend")
        /* renamed from: com.plaid.internal.p8$a$a  reason: collision with other inner class name */
        public static final class C0335a extends l implements Function2<m0, d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            public Object f23081a;

            /* renamed from: b  reason: collision with root package name */
            public int f23082b;

            /* renamed from: c  reason: collision with root package name */
            public final /* synthetic */ p8 f23083c;

            /* renamed from: d  reason: collision with root package name */
            public final /* synthetic */ String f23084d;

            /* renamed from: e  reason: collision with root package name */
            public final /* synthetic */ Workflow$LinkWorkflowEventRequest.Event f23085e;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0335a(p8 p8Var, String str, Workflow$LinkWorkflowEventRequest.Event event, d<? super C0335a> dVar) {
                super(2, dVar);
                this.f23083c = p8Var;
                this.f23084d = str;
                this.f23085e = event;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                return new C0335a(this.f23083c, this.f23084d, this.f23085e, dVar);
            }

            public Object invoke(Object obj, Object obj2) {
                m0 m0Var = (m0) obj;
                return new C0335a(this.f23083c, this.f23084d, this.f23085e, (d) obj2).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Workflow$LinkWorkflowEventRequest workflow$LinkWorkflowEventRequest;
                Object f10 = d.f();
                int i10 = this.f23082b;
                if (i10 == 0) {
                    u.b(obj);
                    Workflow$LinkWorkflowEventRequest.a newBuilder = Workflow$LinkWorkflowEventRequest.newBuilder();
                    String str = this.f23084d;
                    Workflow$LinkWorkflowEventRequest.Event event = this.f23085e;
                    newBuilder.a(str);
                    newBuilder.a(event).build();
                    Workflow$LinkWorkflowEventRequest workflow$LinkWorkflowEventRequest2 = (Workflow$LinkWorkflowEventRequest) newBuilder.build();
                    ch chVar = this.f23083c.f23073a;
                    this.f23081a = workflow$LinkWorkflowEventRequest2;
                    this.f23082b = 1;
                    Object a10 = chVar.a(workflow$LinkWorkflowEventRequest2, (d<? super m9<Workflow$LinkWorkflowEventResponse, ? extends Object>>) this);
                    if (a10 == f10) {
                        return f10;
                    }
                    workflow$LinkWorkflowEventRequest = workflow$LinkWorkflowEventRequest2;
                    obj = a10;
                } else if (i10 == 1) {
                    workflow$LinkWorkflowEventRequest = (Workflow$LinkWorkflowEventRequest) this.f23081a;
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (((m9) obj) instanceof m9.c) {
                    xd.a.a(xd.f23627a, Intrinsics.i("Event sent: ", workflow$LinkWorkflowEventRequest), false, 2);
                } else {
                    xd.a.b(xd.f23627a, Intrinsics.i("Error sending event ", workflow$LinkWorkflowEventRequest), false, 2);
                }
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(p8 p8Var, String str, Workflow$LinkWorkflowEventRequest.Event event, d<? super a> dVar) {
            super(2, dVar);
            this.f23078b = p8Var;
            this.f23079c = str;
            this.f23080d = event;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f23078b, this.f23079c, this.f23080d, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f23078b, this.f23079c, this.f23080d, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f23077a;
            if (i10 == 0) {
                u.b(obj);
                p8 p8Var = this.f23078b;
                j0 j0Var = p8Var.f23075c;
                C0335a aVar = new C0335a(p8Var, this.f23079c, this.f23080d, (d<? super C0335a>) null);
                this.f23077a = 1;
                if (i.g(j0Var, aVar, this) == f10) {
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

    @f(c = "com.plaid.internal.workflow.LinkWorkflowAnalytics$trackEvents$1", f = "LinkWorkflowAnalytics.kt", l = {160}, m = "invokeSuspend")
    public static final class b extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23086a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ p8 f23087b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Workflow$LinkWorkflowEventRequest.Event.a f23088c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f23089d;

        @f(c = "com.plaid.internal.workflow.LinkWorkflowAnalytics$trackEvents$1$1", f = "LinkWorkflowAnalytics.kt", l = {161, 162}, m = "invokeSuspend")
        public static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            public int f23090a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ p8 f23091b;

            /* renamed from: c  reason: collision with root package name */
            public final /* synthetic */ Workflow$LinkWorkflowEventRequest.Event.a f23092c;

            /* renamed from: d  reason: collision with root package name */
            public final /* synthetic */ String f23093d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(p8 p8Var, Workflow$LinkWorkflowEventRequest.Event.a aVar, String str, d<? super a> dVar) {
                super(2, dVar);
                this.f23091b = p8Var;
                this.f23092c = aVar;
                this.f23093d = str;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                return new a(this.f23091b, this.f23092c, this.f23093d, dVar);
            }

            public Object invoke(Object obj, Object obj2) {
                m0 m0Var = (m0) obj;
                return new a(this.f23091b, this.f23092c, this.f23093d, (d) obj2).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f23090a;
                if (i10 == 0) {
                    u.b(obj);
                    this.f23090a = 1;
                    if (this.f23091b.f23074b.a((Workflow$LinkWorkflowEventRequest.Event) this.f23092c.a(this.f23093d).build(), (d<? super Unit>) this) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else if (i10 == 2) {
                    u.b(obj);
                    xd.a.a(xd.f23627a, "events send", false, 2);
                    return Unit.f39065a;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p8 p8Var = this.f23091b;
                this.f23090a = 2;
                if (p8.a(p8Var, (d) this) == f10) {
                    return f10;
                }
                xd.a.a(xd.f23627a, "events send", false, 2);
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(p8 p8Var, Workflow$LinkWorkflowEventRequest.Event.a aVar, String str, d<? super b> dVar) {
            super(2, dVar);
            this.f23087b = p8Var;
            this.f23088c = aVar;
            this.f23089d = str;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new b(this.f23087b, this.f23088c, this.f23089d, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new b(this.f23087b, this.f23088c, this.f23089d, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f23086a;
            if (i10 == 0) {
                u.b(obj);
                p8 p8Var = this.f23087b;
                j0 j0Var = p8Var.f23075c;
                a aVar = new a(p8Var, this.f23088c, this.f23089d, (d<? super a>) null);
                this.f23086a = 1;
                if (i.g(j0Var, aVar, this) == f10) {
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

    public p8(@NotNull ch chVar, @NotNull r8 r8Var) {
        this.f23073a = chVar;
        this.f23074b = r8Var;
    }

    public final void a(@NotNull lh lhVar, lh lhVar2) {
        String str;
        String str2 = lhVar.f22774a;
        Workflow$LinkWorkflowEventRequest.Event.a a10 = a();
        Workflow$LinkWorkflowEventRequest.Back.a newBuilder = Workflow$LinkWorkflowEventRequest.Back.newBuilder();
        newBuilder.a(lhVar.f22776c);
        if (lhVar2 == null || (str = lhVar2.f22776c) == null) {
            str = "";
        }
        newBuilder.b(str);
        Unit unit = Unit.f39065a;
        a(str2, a10.a(newBuilder));
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00b9 A[LOOP:1: B:26:0x00b3->B:28:0x00b9, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(com.plaid.internal.p8 r9, kotlin.coroutines.d r10) {
        /*
            r9.getClass()
            boolean r0 = r10 instanceof com.plaid.internal.o8
            if (r0 == 0) goto L_0x0016
            r0 = r10
            com.plaid.internal.o8 r0 = (com.plaid.internal.o8) r0
            int r1 = r0.f22995f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.f22995f = r1
            goto L_0x001b
        L_0x0016:
            com.plaid.internal.o8 r0 = new com.plaid.internal.o8
            r0.<init>(r9, r10)
        L_0x001b:
            java.lang.Object r10 = r0.f22993d
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f22995f
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0061
            if (r2 == r5) goto L_0x0059
            if (r2 == r4) goto L_0x0043
            if (r2 != r3) goto L_0x003b
            java.lang.Object r9 = r0.f22991b
            java.util.Iterator r9 = (java.util.Iterator) r9
            java.lang.Object r2 = r0.f22990a
            com.plaid.internal.p8 r2 = (com.plaid.internal.p8) r2
            sk.u.b(r10)
            goto L_0x00e5
        L_0x003b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0043:
            java.lang.Object r9 = r0.f22992c
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest r9 = (com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest) r9
            java.lang.Object r2 = r0.f22991b
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r5 = r0.f22990a
            com.plaid.internal.p8 r5 = (com.plaid.internal.p8) r5
            sk.u.b(r10)
            r8 = r10
            r10 = r9
            r9 = r2
            r2 = r5
            r5 = r8
            goto L_0x0102
        L_0x0059:
            java.lang.Object r9 = r0.f22990a
            com.plaid.internal.p8 r9 = (com.plaid.internal.p8) r9
            sk.u.b(r10)
            goto L_0x0072
        L_0x0061:
            sk.u.b(r10)
            com.plaid.internal.r8 r10 = r9.f23074b
            r0.f22990a = r9
            r0.f22995f = r5
            java.lang.Object r10 = r10.a(r0)
            if (r10 != r1) goto L_0x0072
            goto L_0x0120
        L_0x0072:
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.Iterator r10 = r10.iterator()
        L_0x007d:
            boolean r5 = r10.hasNext()
            if (r5 == 0) goto L_0x00a2
            java.lang.Object r5 = r10.next()
            r6 = r5
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$Event r6 = (com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.Event) r6
            java.lang.String r6 = r6.getWorkflowSessionId()
            java.lang.Object r7 = r2.get(r6)
            if (r7 != 0) goto L_0x009c
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r2.put(r6, r7)
        L_0x009c:
            java.util.List r7 = (java.util.List) r7
            r7.add(r5)
            goto L_0x007d
        L_0x00a2:
            java.util.ArrayList r10 = new java.util.ArrayList
            int r5 = r2.size()
            r10.<init>(r5)
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x00b3:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x00df
            java.lang.Object r5 = r2.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$a r6 = com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.newBuilder()
            java.lang.Object r7 = r5.getKey()
            java.lang.String r7 = (java.lang.String) r7
            r6.b(r7)
            java.lang.Object r5 = r5.getValue()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            r6.a((java.lang.Iterable<? extends com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.Event>) r5)
            com.google.protobuf.GeneratedMessageLite r5 = r6.build()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest r5 = (com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest) r5
            r10.add(r5)
            goto L_0x00b3
        L_0x00df:
            java.util.Iterator r10 = r10.iterator()
            r2 = r9
            r9 = r10
        L_0x00e5:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L_0x011e
            java.lang.Object r10 = r9.next()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest r10 = (com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest) r10
            com.plaid.internal.ch r5 = r2.f23073a
            r0.f22990a = r2
            r0.f22991b = r9
            r0.f22992c = r10
            r0.f22995f = r4
            java.lang.Object r5 = r5.a((com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest) r10, (kotlin.coroutines.d<? super com.plaid.internal.m9<com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventResponse, ? extends java.lang.Object>>) r0)
            if (r5 != r1) goto L_0x0102
            goto L_0x0120
        L_0x0102:
            com.plaid.internal.m9 r5 = (com.plaid.internal.m9) r5
            boolean r5 = r5 instanceof com.plaid.internal.m9.c
            if (r5 == 0) goto L_0x00e5
            com.plaid.internal.r8 r5 = r2.f23074b
            java.util.List r10 = r10.getEventsList()
            r0.f22990a = r2
            r0.f22991b = r9
            r6 = 0
            r0.f22992c = r6
            r0.f22995f = r3
            java.lang.Object r10 = r5.a((java.util.Collection<com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.Event>) r10, (kotlin.coroutines.d<? super kotlin.Unit>) r0)
            if (r10 != r1) goto L_0x00e5
            goto L_0x0120
        L_0x011e:
            kotlin.Unit r1 = kotlin.Unit.f39065a
        L_0x0120:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.p8.a(com.plaid.internal.p8, kotlin.coroutines.d):java.lang.Object");
    }

    public final Workflow$LinkWorkflowEventRequest.Event.a a() {
        return Workflow$LinkWorkflowEventRequest.Event.newBuilder().a(Timestamp.newBuilder().setSeconds(System.currentTimeMillis() / ((long) 1000)));
    }

    public final void a(Workflow$LinkWorkflowEventRequest.Event event, String str) {
        y1 unused = k.d(r1.f43825a, (CoroutineContext) null, (o0) null, new a(this, str, event, (d<? super a>) null), 3, (Object) null);
    }

    public final void a(String str, Workflow$LinkWorkflowEventRequest.Event.a aVar) {
        y1 unused = k.d(r1.f43825a, (CoroutineContext) null, (o0) null, new b(this, aVar, str, (d<? super b>) null), 3, (Object) null);
    }
}
