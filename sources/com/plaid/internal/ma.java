package com.plaid.internal;

import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import com.plaid.internal.core.protos.link.channel.Channel$Message;
import com.plaid.internal.xd;
import com.plaid.link.Plaid;
import com.plaid.link.event.LinkEvent;
import com.plaid.link.result.LinkError;
import com.plaid.link.result.LinkExit;
import com.plaid.link.result.LinkExitMetadata;
import com.plaid.link.result.LinkExitMetadataStatus;
import com.plaid.link.result.LinkInstitution;
import com.plaid.link.result.LinkResult;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.m0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

public final class ma extends u0 {

    /* renamed from: l  reason: collision with root package name */
    public static final /* synthetic */ int f22823l = 0;

    /* renamed from: a  reason: collision with root package name */
    public q7 f22824a;

    /* renamed from: b  reason: collision with root package name */
    public je f22825b;

    /* renamed from: c  reason: collision with root package name */
    public ee f22826c;

    /* renamed from: d  reason: collision with root package name */
    public ie f22827d;

    /* renamed from: e  reason: collision with root package name */
    public ge f22828e;

    /* renamed from: f  reason: collision with root package name */
    public th f22829f;

    /* renamed from: g  reason: collision with root package name */
    public ch f22830g;

    /* renamed from: h  reason: collision with root package name */
    public pg f22831h;

    /* renamed from: i  reason: collision with root package name */
    public ka f22832i;

    /* renamed from: j  reason: collision with root package name */
    public y1 f22833j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final b f22834k = new b(this);

    @f(c = "com.plaid.internal.workflow.webview.OutOfProcessWebviewViewModel", f = "OutOfProcessWebviewViewModel.kt", l = {106}, m = "getUrlUri")
    public static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        public /* synthetic */ Object f22835a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ma f22836b;

        /* renamed from: c  reason: collision with root package name */
        public int f22837c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(ma maVar, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f22836b = maVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22835a = obj;
            this.f22837c |= Integer.MIN_VALUE;
            return this.f22836b.a((kotlin.coroutines.d<? super String>) this);
        }
    }

    public ma(@NotNull ea eaVar) {
        eaVar.a(this);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(com.plaid.internal.ma r11, kotlin.coroutines.d r12) {
        /*
            r11.getClass()
            boolean r0 = r12 instanceof com.plaid.internal.qa
            if (r0 == 0) goto L_0x0016
            r0 = r12
            com.plaid.internal.qa r0 = (com.plaid.internal.qa) r0
            int r1 = r0.f23183d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.f23183d = r1
            goto L_0x001b
        L_0x0016:
            com.plaid.internal.qa r0 = new com.plaid.internal.qa
            r0.<init>(r11, r12)
        L_0x001b:
            java.lang.Object r12 = r0.f23181b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23183d
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            java.lang.Object r11 = r0.f23180a
            com.plaid.internal.ma r11 = (com.plaid.internal.ma) r11
            sk.u.b(r12)
            goto L_0x004d
        L_0x0031:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0039:
            sk.u.b(r12)
            com.plaid.internal.ee r12 = r11.f22826c
            if (r12 == 0) goto L_0x0041
            goto L_0x0042
        L_0x0041:
            r12 = r4
        L_0x0042:
            r0.f23180a = r11
            r0.f23183d = r3
            java.lang.Object r12 = r12.a(r0)
            if (r12 != r1) goto L_0x004d
            goto L_0x008a
        L_0x004d:
            com.plaid.internal.aa r12 = (com.plaid.internal.aa) r12
            if (r12 != 0) goto L_0x006c
            com.plaid.internal.xd$a r12 = com.plaid.internal.xd.f23627a
            r0 = 0
            r1 = 2
            java.lang.String r2 = "No Out Of Process Polling Info Available"
            com.plaid.internal.xd.a.c(r12, r2, r0, r1)
            com.plaid.internal.q7 r11 = r11.f22824a
            if (r11 == 0) goto L_0x005f
            goto L_0x0060
        L_0x005f:
            r11 = r4
        L_0x0060:
            com.plaid.link.result.LinkExit r12 = new com.plaid.link.result.LinkExit
            r0 = 3
            r12.<init>(r4, r4, r0, r4)
            r11.a((com.plaid.link.result.LinkResult) r12)
            kotlin.Unit r1 = kotlin.Unit.f39065a
            goto L_0x008a
        L_0x006c:
            com.plaid.internal.ka r0 = r11.a()
            ln.m0 r5 = androidx.lifecycle.v0.a(r11)
            com.plaid.internal.ma$b r1 = r11.f22834k
            r0.getClass()
            com.plaid.internal.ia r8 = new com.plaid.internal.ia
            r8.<init>(r0, r12, r1, r4)
            r6 = 0
            r7 = 0
            r9 = 3
            r10 = 0
            ln.y1 r12 = ln.k.d(r5, r6, r7, r8, r9, r10)
            r11.f22833j = r12
            kotlin.Unit r1 = kotlin.Unit.f39065a
        L_0x008a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.ma.a(com.plaid.internal.ma, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object b(com.plaid.internal.ma r5, kotlin.coroutines.d r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof com.plaid.internal.ra
            if (r0 == 0) goto L_0x0016
            r0 = r6
            com.plaid.internal.ra r0 = (com.plaid.internal.ra) r0
            int r1 = r0.f23224d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.f23224d = r1
            goto L_0x001b
        L_0x0016:
            com.plaid.internal.ra r0 = new com.plaid.internal.ra
            r0.<init>(r5, r6)
        L_0x001b:
            java.lang.Object r6 = r0.f23222b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23224d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0044
            if (r2 == r4) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            java.lang.Object r5 = r0.f23221a
            r1 = r5
            com.plaid.link.result.LinkResult r1 = (com.plaid.link.result.LinkResult) r1
            sk.u.b(r6)
            goto L_0x0070
        L_0x0034:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x003c:
            java.lang.Object r5 = r0.f23221a
            com.plaid.internal.ma r5 = (com.plaid.internal.ma) r5
            sk.u.b(r6)
            goto L_0x0056
        L_0x0044:
            sk.u.b(r6)
            com.plaid.internal.ge r6 = r5.b()
            r0.f23221a = r5
            r0.f23224d = r4
            java.lang.Object r6 = r6.a(r0)
            if (r6 != r1) goto L_0x0056
            goto L_0x0070
        L_0x0056:
            com.plaid.internal.core.protos.link.channel.Channel$Message$SDKResult r6 = (com.plaid.internal.core.protos.link.channel.Channel$Message.SDKResult) r6
            if (r6 != 0) goto L_0x005c
            r6 = 0
            goto L_0x0060
        L_0x005c:
            com.plaid.link.result.LinkResult r6 = com.plaid.internal.re.a(r6)
        L_0x0060:
            com.plaid.internal.ge r5 = r5.b()
            r0.f23221a = r6
            r0.f23224d = r3
            java.lang.Object r5 = r5.b(r0)
            if (r5 != r1) goto L_0x006f
            goto L_0x0070
        L_0x006f:
            r1 = r6
        L_0x0070:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.ma.b(com.plaid.internal.ma, kotlin.coroutines.d):java.lang.Object");
    }

    @NotNull
    public final pg c() {
        pg pgVar = this.f22831h;
        if (pgVar != null) {
            return pgVar;
        }
        return null;
    }

    public static final class b implements fa {

        /* renamed from: a  reason: collision with root package name */
        public String f22838a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ma f22839b;

        @f(c = "com.plaid.internal.workflow.webview.OutOfProcessWebviewViewModel$linkResultCallback$1$onNoResultFromChannel$1", f = "OutOfProcessWebviewViewModel.kt", l = {92, 94}, m = "invokeSuspend")
        public static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            public Object f22840a;

            /* renamed from: b  reason: collision with root package name */
            public Object f22841b;

            /* renamed from: c  reason: collision with root package name */
            public int f22842c;

            /* renamed from: d  reason: collision with root package name */
            public final /* synthetic */ ma f22843d;

            /* renamed from: e  reason: collision with root package name */
            public final /* synthetic */ b f22844e;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(ma maVar, b bVar, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f22843d = maVar;
                this.f22844e = bVar;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new a(this.f22843d, this.f22844e, dVar);
            }

            public Object invoke(Object obj, Object obj2) {
                m0 m0Var = (m0) obj;
                return new a(this.f22843d, this.f22844e, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                ma maVar;
                LinkResult linkResult;
                Object f10 = d.f();
                int i10 = this.f22842c;
                if (i10 == 0) {
                    u.b(obj);
                    ma maVar2 = this.f22843d;
                    this.f22842c = 1;
                    obj = ma.b(maVar2, this);
                    if (obj == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else if (i10 == 2) {
                    linkResult = (LinkResult) this.f22841b;
                    maVar = (ma) this.f22840a;
                    u.b(obj);
                    maVar.a(linkResult);
                    return Unit.f39065a;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LinkResult linkResult2 = (LinkResult) obj;
                if (linkResult2 == null) {
                    xd.a.a(xd.f23627a, "Link Exit -- no LinkResult from polling and no preCompletionResult.", false, 2);
                    this.f22843d.a((LinkResult) new LinkExit((LinkError) null, new LinkExitMetadata((LinkExitMetadataStatus) null, (LinkInstitution) null, this.f22844e.f22838a, (String) null, (String) null, 27, (DefaultConstructorMarker) null)));
                    return Unit.f39065a;
                }
                ma maVar3 = this.f22843d;
                xd.a.a(xd.f23627a, Intrinsics.i("The preCompletionResult is: ", linkResult2), false, 2);
                pg c10 = maVar3.c();
                this.f22840a = maVar3;
                this.f22841b = linkResult2;
                this.f22842c = 2;
                if (c10.b(this) == f10) {
                    return f10;
                }
                linkResult = linkResult2;
                maVar = maVar3;
                maVar.a(linkResult);
                return Unit.f39065a;
            }
        }

        @f(c = "com.plaid.internal.workflow.webview.OutOfProcessWebviewViewModel$linkResultCallback$1$onPreCompletionResult$1", f = "OutOfProcessWebviewViewModel.kt", l = {73}, m = "invokeSuspend")
        /* renamed from: com.plaid.internal.ma$b$b  reason: collision with other inner class name */
        public static final class C0332b extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            public int f22845a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ ma f22846b;

            /* renamed from: c  reason: collision with root package name */
            public final /* synthetic */ Channel$Message.SDKResult f22847c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0332b(ma maVar, Channel$Message.SDKResult sDKResult, kotlin.coroutines.d<? super C0332b> dVar) {
                super(2, dVar);
                this.f22846b = maVar;
                this.f22847c = sDKResult;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new C0332b(this.f22846b, this.f22847c, dVar);
            }

            public Object invoke(Object obj, Object obj2) {
                m0 m0Var = (m0) obj;
                return new C0332b(this.f22846b, this.f22847c, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f22845a;
                if (i10 == 0) {
                    u.b(obj);
                    ma maVar = this.f22846b;
                    Channel$Message.SDKResult sDKResult = this.f22847c;
                    this.f22845a = 1;
                    th thVar = maVar.f22829f;
                    if (thVar == null) {
                        thVar = null;
                    }
                    Object a10 = thVar.a(sDKResult, this);
                    if (a10 != d.f()) {
                        a10 = Unit.f39065a;
                    }
                    if (a10 == f10) {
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

        public b(ma maVar) {
            this.f22839b = maVar;
        }

        public void a(@NotNull Channel$Message.SDKResult sDKResult) {
            xd.a.a(xd.f23627a, Intrinsics.i("Pre Completion Result: ", sDKResult), false, 2);
            y1 unused = k.d(v0.a(this.f22839b), (CoroutineContext) null, (o0) null, new C0332b(this.f22839b, sDKResult, (kotlin.coroutines.d<? super C0332b>) null), 3, (Object) null);
        }

        public void a(@NotNull LinkResult linkResult) {
            xd.a.a(xd.f23627a, Intrinsics.i("Link Result from polling: ", linkResult), false, 2);
            this.f22839b.a(linkResult);
        }

        public void a(@NotNull LinkEvent linkEvent) {
            xd.a.a(xd.f23627a, Intrinsics.i("Link Event from polling: ", linkEvent), false, 2);
            if (this.f22838a == null) {
                this.f22838a = linkEvent.getMetadata().getLinkSessionId();
            }
            Function1<LinkEvent, Unit> linkEventListenerInternal$link_sdk_release = Plaid.INSTANCE.getLinkEventListenerInternal$link_sdk_release();
            if (linkEventListenerInternal$link_sdk_release != null) {
                linkEventListenerInternal$link_sdk_release.invoke(linkEvent);
            }
        }

        public void a() {
            y1 unused = k.d(v0.a(this.f22839b), (CoroutineContext) null, (o0) null, new a(this.f22839b, this, (kotlin.coroutines.d<? super a>) null), 3, (Object) null);
        }
    }

    @NotNull
    public final ge b() {
        ge geVar = this.f22828e;
        if (geVar != null) {
            return geVar;
        }
        return null;
    }

    @NotNull
    public final ka a() {
        ka kaVar = this.f22832i;
        if (kaVar != null) {
            return kaVar;
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0052 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0053 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.String> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.plaid.internal.ma.a
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.plaid.internal.ma$a r0 = (com.plaid.internal.ma.a) r0
            int r1 = r0.f22837c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f22837c = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.ma$a r0 = new com.plaid.internal.ma$a
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f22835a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f22837c
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0032
            if (r2 != r4) goto L_0x002a
            sk.u.b(r6)
            goto L_0x0044
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0032:
            sk.u.b(r6)
            com.plaid.internal.je r6 = r5.f22825b
            if (r6 == 0) goto L_0x003a
            goto L_0x003b
        L_0x003a:
            r6 = r3
        L_0x003b:
            r0.f22837c = r4
            java.lang.Object r6 = r6.a(r0)
            if (r6 != r1) goto L_0x0044
            return r1
        L_0x0044:
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L_0x0050
            int r0 = r6.length()
            if (r0 != 0) goto L_0x004f
            goto L_0x0050
        L_0x004f:
            r4 = 0
        L_0x0050:
            if (r4 == 0) goto L_0x0053
            return r3
        L_0x0053:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.ma.a(kotlin.coroutines.d):java.lang.Object");
    }

    public final void a(LinkResult linkResult) {
        q7 q7Var = null;
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new la(this, (kotlin.coroutines.d<? super la>) null), 3, (Object) null);
        q7 q7Var2 = this.f22824a;
        if (q7Var2 != null) {
            q7Var = q7Var2;
        }
        q7Var.a(linkResult);
    }
}
