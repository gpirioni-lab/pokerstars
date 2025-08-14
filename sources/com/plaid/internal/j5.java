package com.plaid.internal;

import androidx.lifecycle.v0;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$PollingOptions;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.HeadlessOAuthPaneOuterClass$HeadlessOAuthPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.j4;
import com.plaid.internal.xd;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.m0;
import ln.o0;
import ln.y1;
import on.d0;
import on.g;
import on.w;
import org.jetbrains.annotations.NotNull;
import sk.u;

public final class j5 extends nh {

    /* renamed from: m  reason: collision with root package name */
    public static final /* synthetic */ int f22493m = 0;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final w<Pane$PaneRendering> f22494h = d0.b(1, 0, (nn.a) null, 6, (Object) null);

    /* renamed from: i  reason: collision with root package name */
    public de f22495i;

    /* renamed from: j  reason: collision with root package name */
    public d9 f22496j;

    /* renamed from: k  reason: collision with root package name */
    public ch f22497k;

    /* renamed from: l  reason: collision with root package name */
    public q9 f22498l;

    @f(c = "com.plaid.internal.workflow.panes.headlessoauth.HeadlessOAuthViewModel$1", f = "HeadlessOAuthViewModel.kt", l = {50, 62}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22499a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ j5 f22500b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ lh f22501c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(j5 j5Var, lh lhVar, kotlin.coroutines.d<? super a> dVar) {
            super(2, dVar);
            this.f22500b = j5Var;
            this.f22501c = lhVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new a(this.f22500b, this.f22501c, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f22500b, this.f22501c, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            ch chVar;
            p8 p8Var;
            r9 r9Var;
            boolean z10;
            long j10;
            long j11;
            Object f10 = d.f();
            int i10 = this.f22499a;
            if (i10 == 0) {
                u.b(obj);
                j5 j5Var = this.f22500b;
                lh lhVar = this.f22501c;
                this.f22499a = 1;
                obj2 = j5Var.a(lhVar, (kotlin.coroutines.d<? super Pane$PaneRendering>) this);
                if (obj2 == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
                obj2 = obj;
            } else if (i10 == 2) {
                u.b(obj);
                return Unit.f39065a;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Pane$PaneRendering pane$PaneRendering = (Pane$PaneRendering) obj2;
            if (pane$PaneRendering.hasHeadlessOAuth()) {
                HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Rendering headlessOAuth = pane$PaneRendering.getHeadlessOAuth();
                j5 j5Var2 = this.f22500b;
                headlessOAuth.getEvents();
                j5Var2.getClass();
                j5 j5Var3 = this.f22500b;
                ch chVar2 = j5Var3.f22497k;
                if (chVar2 != null) {
                    chVar = chVar2;
                } else {
                    chVar = null;
                }
                p8 p8Var2 = this.f22500b.f22955e;
                if (p8Var2 != null) {
                    p8Var = p8Var2;
                } else {
                    p8Var = null;
                }
                this.f22500b.getClass();
                Common$PollingOptions polling = headlessOAuth.getPolling();
                long j12 = 500;
                if (Intrinsics.a(polling, Common$PollingOptions.getDefaultInstance())) {
                    xd.a.b(xd.f23627a, "No polling options received", false, 2);
                    if (polling.getIntervalMs() > 0) {
                        j12 = (long) polling.getIntervalMs();
                    }
                    long j13 = j12;
                    if (polling.getMaxDurationMs() <= 0) {
                        j11 = 5000;
                    } else {
                        j11 = (long) polling.getMaxDurationMs();
                    }
                    r9Var = new r9(false, j13, j11);
                } else {
                    if (polling.getIntervalMs() <= 0 || polling.getMaxDurationMs() <= 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        xd.a aVar = xd.f23627a;
                        StringBuilder a10 = da.a("Invalid polling options received - duration: ");
                        a10.append(polling.getMaxDurationMs());
                        a10.append(" interval: ");
                        a10.append(polling.getIntervalMs());
                        xd.a.b(aVar, a10.toString(), false, 2);
                    }
                    if (polling.getIntervalMs() > 0) {
                        j12 = (long) polling.getIntervalMs();
                    }
                    long j14 = j12;
                    if (polling.getMaxDurationMs() <= 0) {
                        j10 = 5000;
                    } else {
                        j10 = (long) polling.getMaxDurationMs();
                    }
                    r9Var = new r9(true, j14, j10);
                }
                j5Var3.f22498l = new q9(chVar, p8Var, r9Var, headlessOAuth.getOauthStateId(), this.f22501c);
                w<Pane$PaneRendering> wVar = this.f22500b.f22494h;
                this.f22499a = 2;
                if (wVar.emit(pane$PaneRendering, this) == f10) {
                    return f10;
                }
                return Unit.f39065a;
            }
            throw new w7(Intrinsics.i("Pane rendering must be headless oauth. was ", pane$PaneRendering.getRenderingCase()), pane$PaneRendering.getId(), pane$PaneRendering.getPaneNodeId());
        }
    }

    public static abstract class b {

        public static final class a extends b {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public final String f22502a;

            public a(@NotNull String str) {
                super((DefaultConstructorMarker) null);
                this.f22502a = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.a(this.f22502a, ((a) obj).f22502a);
            }

            public int hashCode() {
                return this.f22502a.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("PollOAuthResult(oautStateId=");
                a10.append(this.f22502a);
                a10.append(')');
                return a10.toString();
            }
        }

        /* renamed from: com.plaid.internal.j5$b$b  reason: collision with other inner class name */
        public static final class C0330b extends b {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public final String f22503a;

            public C0330b(@NotNull String str) {
                super((DefaultConstructorMarker) null);
                this.f22503a = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0330b) && Intrinsics.a(this.f22503a, ((C0330b) obj).f22503a);
            }

            public int hashCode() {
                return this.f22503a.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("ShowLogin(loginUrl=");
                a10.append(this.f22503a);
                a10.append(')');
                return a10.toString();
            }
        }

        public static final class c extends b {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public final String f22504a;

            public c(@NotNull String str) {
                super((DefaultConstructorMarker) null);
                this.f22504a = str;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.a(this.f22504a, ((c) obj).f22504a);
            }

            public int hashCode() {
                return this.f22504a.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("SubmitRedirectUri(redirectUri=");
                a10.append(this.f22504a);
                a10.append(')');
                return a10.toString();
            }
        }

        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @f(c = "com.plaid.internal.workflow.panes.headlessoauth.HeadlessOAuthViewModel", f = "HeadlessOAuthViewModel.kt", l = {67}, m = "doOnStart")
    public static final class c extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public /* synthetic */ Object f22505a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ j5 f22506b;

        /* renamed from: c  reason: collision with root package name */
        public int f22507c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(j5 j5Var, kotlin.coroutines.d<? super c> dVar) {
            super(dVar);
            this.f22506b = j5Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22505a = obj;
            this.f22507c |= Integer.MIN_VALUE;
            return this.f22506b.e(this);
        }
    }

    public static final class d<T> implements g {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ j5 f22508a;

        @f(c = "com.plaid.internal.workflow.panes.headlessoauth.HeadlessOAuthViewModel$doOnStart$2", f = "HeadlessOAuthViewModel.kt", l = {68, 69, 70}, m = "emit")
        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: a  reason: collision with root package name */
            public Object f22509a;

            /* renamed from: b  reason: collision with root package name */
            public /* synthetic */ Object f22510b;

            /* renamed from: c  reason: collision with root package name */
            public final /* synthetic */ d<T> f22511c;

            /* renamed from: d  reason: collision with root package name */
            public int f22512d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(d<? super T> dVar, kotlin.coroutines.d<? super a> dVar2) {
                super(dVar2);
                this.f22511c = dVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                this.f22510b = obj;
                this.f22512d |= Integer.MIN_VALUE;
                return this.f22511c.emit((Pane$PaneRendering) null, this);
            }
        }

        public d(j5 j5Var) {
            this.f22508a = j5Var;
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x0043  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x005b  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x006f  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object emit(@org.jetbrains.annotations.NotNull com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.plaid.internal.j5.d.a
                if (r0 == 0) goto L_0x0013
                r0 = r8
                com.plaid.internal.j5$d$a r0 = (com.plaid.internal.j5.d.a) r0
                int r1 = r0.f22512d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.f22512d = r1
                goto L_0x0018
            L_0x0013:
                com.plaid.internal.j5$d$a r0 = new com.plaid.internal.j5$d$a
                r0.<init>(r6, r8)
            L_0x0018:
                java.lang.Object r8 = r0.f22510b
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f22512d
                r3 = 3
                r4 = 1
                r5 = 2
                if (r2 == 0) goto L_0x0043
                if (r2 == r4) goto L_0x003b
                if (r2 == r5) goto L_0x0037
                if (r2 != r3) goto L_0x002f
                sk.u.b(r8)
                goto L_0x0084
            L_0x002f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L_0x0037:
                sk.u.b(r8)
                goto L_0x006c
            L_0x003b:
                java.lang.Object r7 = r0.f22509a
                com.plaid.internal.j5$d r7 = (com.plaid.internal.j5.d) r7
                sk.u.b(r8)
                goto L_0x0054
            L_0x0043:
                sk.u.b(r8)
                com.plaid.internal.j5 r8 = r6.f22508a
                r0.f22509a = r6
                r0.f22512d = r4
                java.lang.Object r8 = com.plaid.internal.j5.a((com.plaid.internal.j5) r8, (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r7, (kotlin.coroutines.d) r0)
                if (r8 != r1) goto L_0x0053
                return r1
            L_0x0053:
                r7 = r6
            L_0x0054:
                com.plaid.internal.j5$b r8 = (com.plaid.internal.j5.b) r8
                boolean r2 = r8 instanceof com.plaid.internal.j5.b.C0330b
                r4 = 0
                if (r2 == 0) goto L_0x006f
                com.plaid.internal.j5 r7 = r7.f22508a
                com.plaid.internal.j5$b$b r8 = (com.plaid.internal.j5.b.C0330b) r8
                java.lang.String r8 = r8.f22503a
                r0.f22509a = r4
                r0.f22512d = r5
                java.lang.Object r7 = com.plaid.internal.j5.a((com.plaid.internal.j5) r7, (java.lang.String) r8, (kotlin.coroutines.d) r0)
                if (r7 != r1) goto L_0x006c
                return r1
            L_0x006c:
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            L_0x006f:
                boolean r2 = r8 instanceof com.plaid.internal.j5.b.a
                if (r2 == 0) goto L_0x0087
                com.plaid.internal.j5 r7 = r7.f22508a
                com.plaid.internal.j5$b$a r8 = (com.plaid.internal.j5.b.a) r8
                java.lang.String r8 = r8.f22502a
                r0.f22509a = r4
                r0.f22512d = r3
                java.lang.Object r7 = com.plaid.internal.j5.b(r7, r8, r0)
                if (r7 != r1) goto L_0x0084
                return r1
            L_0x0084:
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            L_0x0087:
                boolean r0 = r8 instanceof com.plaid.internal.j5.b.c
                if (r0 == 0) goto L_0x00af
                com.plaid.internal.j5 r7 = r7.f22508a
                com.plaid.internal.j5$b$c r8 = (com.plaid.internal.j5.b.c) r8
                java.lang.String r8 = r8.f22504a
                r7.getClass()
                com.plaid.internal.xd$a r0 = com.plaid.internal.xd.f23627a
                r1 = 0
                java.lang.String r2 = "Submit redirect URI"
                com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r0, (java.lang.String) r2, (boolean) r1, (int) r5)
                com.plaid.internal.core.protos.link.workflow.nodes.panes.HeadlessOAuthPaneOuterClass$HeadlessOAuthPane$Actions$b r0 = com.plaid.internal.core.protos.link.workflow.nodes.panes.HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Actions.newBuilder()
                com.plaid.internal.core.protos.link.workflow.nodes.panes.HeadlessOAuthPaneOuterClass$HeadlessOAuthPane$Actions$SubmitAction$a r1 = com.plaid.internal.core.protos.link.workflow.nodes.panes.HeadlessOAuthPaneOuterClass.HeadlessOAuthPane.Actions.SubmitAction.newBuilder()
                com.plaid.internal.core.protos.link.workflow.nodes.panes.HeadlessOAuthPaneOuterClass$HeadlessOAuthPane$Actions$SubmitAction$a r8 = r1.b(r8)
                com.plaid.internal.core.protos.link.workflow.nodes.panes.HeadlessOAuthPaneOuterClass$HeadlessOAuthPane$Actions$b r8 = r0.a(r8)
                com.plaid.internal.j5.a(r7, r8, r4, r5)
            L_0x00af:
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.j5.d.emit(com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering, kotlin.coroutines.d):java.lang.Object");
        }
    }

    public j5(@NotNull lh lhVar, @NotNull xa xaVar) {
        super(lhVar, xaVar);
        ((g5) ((j4.v) xaVar.n()).a()).a(this);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new a(this, lhVar, (kotlin.coroutines.d<? super a>) null), 3, (Object) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(com.plaid.internal.j5 r8, com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r9, kotlin.coroutines.d r10) {
        /*
            r8.getClass()
            boolean r0 = r10 instanceof com.plaid.internal.k5
            if (r0 == 0) goto L_0x0016
            r0 = r10
            com.plaid.internal.k5 r0 = (com.plaid.internal.k5) r0
            int r1 = r0.f22628e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.f22628e = r1
            goto L_0x001b
        L_0x0016:
            com.plaid.internal.k5 r0 = new com.plaid.internal.k5
            r0.<init>(r8, r10)
        L_0x001b:
            java.lang.Object r10 = r0.f22626c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f22628e
            r3 = 0
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L_0x004b
            if (r2 == r6) goto L_0x003e
            if (r2 != r4) goto L_0x0036
            java.lang.Object r8 = r0.f22624a
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r8 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r8
            sk.u.b(r10)
            goto L_0x0099
        L_0x0036:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003e:
            java.lang.Object r8 = r0.f22625b
            r9 = r8
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r9 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r9
            java.lang.Object r8 = r0.f22624a
            com.plaid.internal.j5 r8 = (com.plaid.internal.j5) r8
            sk.u.b(r10)
            goto L_0x0067
        L_0x004b:
            sk.u.b(r10)
            com.plaid.internal.d9 r10 = r8.f22496j
            if (r10 == 0) goto L_0x0053
            goto L_0x0054
        L_0x0053:
            r10 = r5
        L_0x0054:
            com.plaid.internal.lh r2 = r8.f22951a
            java.lang.String r2 = r2.f22775b
            r0.f22624a = r8
            r0.f22625b = r9
            r0.f22628e = r6
            java.lang.String r7 = "login_url"
            java.lang.Object r10 = r10.a(r2, r7, r0)
            if (r10 != r1) goto L_0x0067
            goto L_0x00b9
        L_0x0067:
            java.lang.String r10 = (java.lang.String) r10
            if (r10 == 0) goto L_0x0074
            int r10 = r10.length()
            if (r10 != 0) goto L_0x0072
            goto L_0x0074
        L_0x0072:
            r10 = 0
            goto L_0x0075
        L_0x0074:
            r10 = 1
        L_0x0075:
            if (r10 == 0) goto L_0x0085
            com.plaid.internal.j5$b$b r1 = new com.plaid.internal.j5$b$b
            com.plaid.internal.core.protos.link.workflow.nodes.panes.HeadlessOAuthPaneOuterClass$HeadlessOAuthPane$Rendering r8 = r9.getHeadlessOAuth()
            java.lang.String r8 = r8.getLoginUri()
            r1.<init>(r8)
            goto L_0x00b9
        L_0x0085:
            com.plaid.internal.de r8 = r8.f22495i
            if (r8 == 0) goto L_0x008a
            goto L_0x008b
        L_0x008a:
            r8 = r5
        L_0x008b:
            r0.f22624a = r9
            r0.f22625b = r5
            r0.f22628e = r4
            java.lang.Object r10 = r8.a(r0)
            if (r10 != r1) goto L_0x0098
            goto L_0x00b9
        L_0x0098:
            r8 = r9
        L_0x0099:
            java.lang.String r10 = (java.lang.String) r10
            if (r10 == 0) goto L_0x00a3
            int r9 = r10.length()
            if (r9 != 0) goto L_0x00a4
        L_0x00a3:
            r3 = 1
        L_0x00a4:
            if (r3 != 0) goto L_0x00ac
            com.plaid.internal.j5$b$c r1 = new com.plaid.internal.j5$b$c
            r1.<init>(r10)
            goto L_0x00b9
        L_0x00ac:
            com.plaid.internal.j5$b$a r1 = new com.plaid.internal.j5$b$a
            com.plaid.internal.core.protos.link.workflow.nodes.panes.HeadlessOAuthPaneOuterClass$HeadlessOAuthPane$Rendering r8 = r8.getHeadlessOAuth()
            java.lang.String r8 = r8.getOauthStateId()
            r1.<init>(r8)
        L_0x00b9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.j5.a(com.plaid.internal.j5, com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object b(com.plaid.internal.j5 r7, java.lang.String r8, kotlin.coroutines.d r9) {
        /*
            r7.getClass()
            boolean r0 = r9 instanceof com.plaid.internal.m5
            if (r0 == 0) goto L_0x0016
            r0 = r9
            com.plaid.internal.m5 r0 = (com.plaid.internal.m5) r0
            int r1 = r0.f22814e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.f22814e = r1
            goto L_0x001b
        L_0x0016:
            com.plaid.internal.m5 r0 = new com.plaid.internal.m5
            r0.<init>(r7, r9)
        L_0x001b:
            java.lang.Object r9 = r0.f22812c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f22814e
            r3 = 0
            r4 = 1
            r5 = 2
            if (r2 == 0) goto L_0x003f
            if (r2 != r4) goto L_0x0037
            java.lang.Object r7 = r0.f22811b
            r8 = r7
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r0.f22810a
            com.plaid.internal.j5 r7 = (com.plaid.internal.j5) r7
            sk.u.b(r9)
            goto L_0x005d
        L_0x0037:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003f:
            sk.u.b(r9)
            com.plaid.internal.xd$a r9 = com.plaid.internal.xd.f23627a
            r2 = 0
            java.lang.String r6 = "Poll for oAuth result"
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r9, (java.lang.String) r6, (boolean) r2, (int) r5)
            com.plaid.internal.q9 r9 = r7.f22498l
            if (r9 == 0) goto L_0x004f
            goto L_0x0050
        L_0x004f:
            r9 = r3
        L_0x0050:
            r0.f22810a = r7
            r0.f22811b = r8
            r0.f22814e = r4
            java.lang.Object r9 = r9.a(r0)
            if (r9 != r1) goto L_0x005d
            goto L_0x0072
        L_0x005d:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.HeadlessOAuthPaneOuterClass$HeadlessOAuthPane$Actions$b r9 = com.plaid.internal.core.protos.link.workflow.nodes.panes.HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.HeadlessOAuthPaneOuterClass$HeadlessOAuthPane$Actions$SubmitAction$a r0 = com.plaid.internal.core.protos.link.workflow.nodes.panes.HeadlessOAuthPaneOuterClass.HeadlessOAuthPane.Actions.SubmitAction.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.HeadlessOAuthPaneOuterClass$HeadlessOAuthPane$Actions$SubmitAction$a r8 = r0.a(r8)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.HeadlessOAuthPaneOuterClass$HeadlessOAuthPane$Actions$b r8 = r9.a(r8)
            a(r7, r8, r3, r5)
            kotlin.Unit r1 = kotlin.Unit.f39065a
        L_0x0072:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.j5.b(com.plaid.internal.j5, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    public void a() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.plaid.internal.j5.c
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.plaid.internal.j5$c r0 = (com.plaid.internal.j5.c) r0
            int r1 = r0.f22507c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f22507c = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.j5$c r0 = new com.plaid.internal.j5$c
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f22505a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f22507c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 == r3) goto L_0x002d
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x002d:
            sk.u.b(r5)
            goto L_0x0044
        L_0x0031:
            sk.u.b(r5)
            on.w<com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering> r5 = r4.f22494h
            com.plaid.internal.j5$d r2 = new com.plaid.internal.j5$d
            r2.<init>(r4)
            r0.f22507c = r3
            java.lang.Object r5 = r5.collect(r2, r0)
            if (r5 != r1) goto L_0x0044
            return r1
        L_0x0044:
            sk.i r5 = new sk.i
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.j5.e(kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(com.plaid.internal.j5 r6, java.lang.String r7, kotlin.coroutines.d r8) {
        /*
            r6.getClass()
            boolean r0 = r8 instanceof com.plaid.internal.l5
            if (r0 == 0) goto L_0x0016
            r0 = r8
            com.plaid.internal.l5 r0 = (com.plaid.internal.l5) r0
            int r1 = r0.f22679e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.f22679e = r1
            goto L_0x001b
        L_0x0016:
            com.plaid.internal.l5 r0 = new com.plaid.internal.l5
            r0.<init>(r6, r8)
        L_0x001b:
            java.lang.Object r8 = r0.f22677c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f22679e
            r3 = 1
            if (r2 == 0) goto L_0x003d
            if (r2 != r3) goto L_0x0035
            java.lang.Object r6 = r0.f22676b
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r0.f22675a
            com.plaid.internal.j5 r6 = (com.plaid.internal.j5) r6
            sk.u.b(r8)
            goto L_0x0062
        L_0x0035:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x003d:
            sk.u.b(r8)
            com.plaid.internal.xd$a r8 = com.plaid.internal.xd.f23627a
            r2 = 0
            r4 = 2
            java.lang.String r5 = "Opening login URL"
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r8, (java.lang.String) r5, (boolean) r2, (int) r4)
            com.plaid.internal.d9 r8 = r6.f22496j
            if (r8 == 0) goto L_0x004e
            goto L_0x004f
        L_0x004e:
            r8 = 0
        L_0x004f:
            com.plaid.internal.lh r2 = r6.f22951a
            java.lang.String r2 = r2.f22775b
            r0.f22675a = r6
            r0.f22676b = r7
            r0.f22679e = r3
            java.lang.String r3 = "login_url"
            java.lang.Object r8 = r8.a(r2, r3, r7, r0)
            if (r8 != r1) goto L_0x0062
            goto L_0x006b
        L_0x0062:
            com.plaid.internal.q7 r6 = r6.b()
            r6.a((java.lang.String) r7)
            kotlin.Unit r1 = kotlin.Unit.f39065a
        L_0x006b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.j5.a(com.plaid.internal.j5, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    public static void a(j5 j5Var, HeadlessOAuthPaneOuterClass$HeadlessOAuthPane.Actions.b bVar, List list, int i10) {
        j5Var.a(j5Var.f22951a.f22776c, Pane$PaneOutput.newBuilder().a(bVar), (Collection<Common$SDKEvent>) null);
    }
}
