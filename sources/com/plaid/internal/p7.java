package com.plaid.internal;

import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput;
import com.plaid.internal.n4;
import com.plaid.link.result.LinkExit;
import com.plaid.link.result.LinkResult;
import com.plaid.link.result.LinkSuccess;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public final class p7 implements q7 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final z7 f23034a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final m8 f23035b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final l8 f23036c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final rh f23037d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final wh f23038e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final sh f23039f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final vh f23040g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final uh f23041h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final p4 f23042i;

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.LinkController", f = "LinkController.kt", l = {91}, m = "handleSessionHandoff")
    public static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public /* synthetic */ Object f23043a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ p7 f23044b;

        /* renamed from: c  reason: collision with root package name */
        public int f23045c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(p7 p7Var, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f23044b = p7Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23043a = obj;
            this.f23045c |= Integer.MIN_VALUE;
            return this.f23044b.a((Map<String, String>) null, (kotlin.coroutines.d<? super Unit>) this);
        }
    }

    public static final class b extends t implements Function1<zn.d, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f23046a = new b();

        public b() {
            super(1);
        }

        public Object invoke(Object obj) {
            ((zn.d) obj).e(true);
            return Unit.f39065a;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.LinkController", f = "LinkController.kt", l = {49, 49, 51}, m = "next")
    public static final class c extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public Object f23047a;

        /* renamed from: b  reason: collision with root package name */
        public Object f23048b;

        /* renamed from: c  reason: collision with root package name */
        public Object f23049c;

        /* renamed from: d  reason: collision with root package name */
        public /* synthetic */ Object f23050d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ p7 f23051e;

        /* renamed from: f  reason: collision with root package name */
        public int f23052f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(p7 p7Var, kotlin.coroutines.d<? super c> dVar) {
            super(dVar);
            this.f23051e = p7Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23050d = obj;
            this.f23052f |= Integer.MIN_VALUE;
            return this.f23051e.a((Pane$PaneOutput[]) null, (kotlin.coroutines.d<? super Unit>) this);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.LinkController", f = "LinkController.kt", l = {55, 55, 57}, m = "previous")
    public static final class d extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public Object f23053a;

        /* renamed from: b  reason: collision with root package name */
        public Object f23054b;

        /* renamed from: c  reason: collision with root package name */
        public /* synthetic */ Object f23055c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ p7 f23056d;

        /* renamed from: e  reason: collision with root package name */
        public int f23057e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(p7 p7Var, kotlin.coroutines.d<? super d> dVar) {
            super(dVar);
            this.f23056d = p7Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23055c = obj;
            this.f23057e |= Integer.MIN_VALUE;
            return this.f23056d.a((kotlin.coroutines.d<? super Unit>) this);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.LinkController", f = "LinkController.kt", l = {64, 67, 69, 71}, m = "resume")
    public static final class e extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public Object f23058a;

        /* renamed from: b  reason: collision with root package name */
        public Object f23059b;

        /* renamed from: c  reason: collision with root package name */
        public Object f23060c;

        /* renamed from: d  reason: collision with root package name */
        public /* synthetic */ Object f23061d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ p7 f23062e;

        /* renamed from: f  reason: collision with root package name */
        public int f23063f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(p7 p7Var, kotlin.coroutines.d<? super e> dVar) {
            super(dVar);
            this.f23062e = p7Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23061d = obj;
            this.f23063f |= Integer.MIN_VALUE;
            return this.f23062e.a((le) null, (kotlin.coroutines.d<? super Unit>) this);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.LinkController", f = "LinkController.kt", l = {41, 43, 45}, m = "start")
    public static final class f extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public Object f23064a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f23065b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ p7 f23066c;

        /* renamed from: d  reason: collision with root package name */
        public int f23067d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(p7 p7Var, kotlin.coroutines.d<? super f> dVar) {
            super(dVar);
            this.f23066c = p7Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23065b = obj;
            this.f23067d |= Integer.MIN_VALUE;
            return this.f23066c.b((kotlin.coroutines.d<? super Unit>) this);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.LinkController", f = "LinkController.kt", l = {101, 105, 108, 112, 117, 118}, m = "storeStateAndNavigate")
    public static final class g extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public Object f23068a;

        /* renamed from: b  reason: collision with root package name */
        public Object f23069b;

        /* renamed from: c  reason: collision with root package name */
        public /* synthetic */ Object f23070c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ p7 f23071d;

        /* renamed from: e  reason: collision with root package name */
        public int f23072e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(p7 p7Var, kotlin.coroutines.d<? super g> dVar) {
            super(dVar);
            this.f23071d = p7Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23070c = obj;
            this.f23072e |= Integer.MIN_VALUE;
            return this.f23071d.a((j8) null, (kotlin.coroutines.d<? super Unit>) this);
        }
    }

    public p7(@NotNull z7 z7Var, @NotNull m8 m8Var, @NotNull l8 l8Var, @NotNull rh rhVar, @NotNull wh whVar, @NotNull sh shVar, @NotNull vh vhVar, @NotNull uh uhVar, @NotNull p4 p4Var) {
        this.f23034a = z7Var;
        this.f23035b = m8Var;
        this.f23036c = l8Var;
        this.f23037d = rhVar;
        this.f23038e = whVar;
        this.f23039f = shVar;
        this.f23040g = vhVar;
        this.f23041h = uhVar;
        this.f23042i = p4Var;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0080 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x009a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput[] r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.plaid.internal.p7.c
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.plaid.internal.p7$c r0 = (com.plaid.internal.p7.c) r0
            int r1 = r0.f23052f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f23052f = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.p7$c r0 = new com.plaid.internal.p7$c
            r0.<init>(r9, r11)
        L_0x0018:
            java.lang.Object r11 = r0.f23050d
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23052f
            r3 = 3
            r4 = 1
            r5 = 0
            r6 = 2
            if (r2 == 0) goto L_0x0051
            if (r2 == r4) goto L_0x0041
            if (r2 == r6) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            sk.u.b(r11)
            goto L_0x009b
        L_0x0031:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0039:
            java.lang.Object r10 = r0.f23047a
            com.plaid.internal.p7 r10 = (com.plaid.internal.p7) r10
            sk.u.b(r11)
            goto L_0x0082
        L_0x0041:
            java.lang.Object r10 = r0.f23049c
            com.plaid.internal.l8 r10 = (com.plaid.internal.l8) r10
            java.lang.Object r2 = r0.f23048b
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput[] r2 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput[]) r2
            java.lang.Object r4 = r0.f23047a
            com.plaid.internal.p7 r4 = (com.plaid.internal.p7) r4
            sk.u.b(r11)
            goto L_0x006c
        L_0x0051:
            sk.u.b(r11)
            com.plaid.internal.l8 r11 = r9.f23036c
            com.plaid.internal.m8 r2 = r9.f23035b
            r0.f23047a = r9
            r0.f23048b = r10
            r0.f23049c = r11
            r0.f23052f = r4
            java.lang.Object r2 = r2.a(r0)
            if (r2 != r1) goto L_0x0067
            return r1
        L_0x0067:
            r4 = r9
            r8 = r2
            r2 = r10
            r10 = r11
            r11 = r8
        L_0x006c:
            com.plaid.internal.j8 r11 = (com.plaid.internal.j8) r11
            java.util.List r2 = kotlin.collections.m.r0(r2)
            r0.f23047a = r4
            r0.f23048b = r5
            r0.f23049c = r5
            r0.f23052f = r6
            java.lang.Object r11 = r10.a((com.plaid.internal.j8) r11, (java.util.List<com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput>) r2, (kotlin.coroutines.d<? super com.plaid.internal.j8>) r0)
            if (r11 != r1) goto L_0x0081
            return r1
        L_0x0081:
            r10 = r4
        L_0x0082:
            com.plaid.internal.j8 r11 = (com.plaid.internal.j8) r11
            com.plaid.internal.xd$a r2 = com.plaid.internal.xd.f23627a
            java.lang.String r4 = "Next "
            java.lang.String r4 = kotlin.jvm.internal.Intrinsics.i(r4, r11)
            r7 = 0
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r2, (java.lang.String) r4, (boolean) r7, (int) r6)
            r0.f23047a = r5
            r0.f23052f = r3
            java.lang.Object r10 = r10.a((com.plaid.internal.j8) r11, (kotlin.coroutines.d<? super kotlin.Unit>) r0)
            if (r10 != r1) goto L_0x009b
            return r1
        L_0x009b:
            kotlin.Unit r10 = kotlin.Unit.f39065a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.p7.a(com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput[], kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0072 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x008b A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.plaid.internal.p7.f
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.plaid.internal.p7$f r0 = (com.plaid.internal.p7.f) r0
            int r1 = r0.f23067d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f23067d = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.p7$f r0 = new com.plaid.internal.p7$f
            r0.<init>(r8, r9)
        L_0x0018:
            java.lang.Object r9 = r0.f23065b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23067d
            r3 = 0
            r4 = 3
            r5 = 1
            r6 = 2
            if (r2 == 0) goto L_0x0048
            if (r2 == r5) goto L_0x0040
            if (r2 == r6) goto L_0x0038
            if (r2 != r4) goto L_0x0030
            sk.u.b(r9)
            goto L_0x008c
        L_0x0030:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0038:
            java.lang.Object r2 = r0.f23064a
            com.plaid.internal.p7 r2 = (com.plaid.internal.p7) r2
            sk.u.b(r9)
            goto L_0x0073
        L_0x0040:
            java.lang.Object r2 = r0.f23064a
            com.plaid.internal.p7 r2 = (com.plaid.internal.p7) r2
            sk.u.b(r9)
            goto L_0x0059
        L_0x0048:
            sk.u.b(r9)
            com.plaid.internal.m8 r9 = r8.f23035b
            r0.f23064a = r8
            r0.f23067d = r5
            java.lang.Object r9 = r9.a(r0)
            if (r9 != r1) goto L_0x0058
            return r1
        L_0x0058:
            r2 = r8
        L_0x0059:
            com.plaid.internal.j8 r9 = (com.plaid.internal.j8) r9
            com.plaid.internal.xd$a r5 = com.plaid.internal.xd.f23627a
            java.lang.String r7 = "Start from "
            java.lang.String r7 = kotlin.jvm.internal.Intrinsics.i(r7, r9)
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r5, (java.lang.String) r7, (boolean) r3, (int) r6)
            com.plaid.internal.l8 r5 = r2.f23036c
            r0.f23064a = r2
            r0.f23067d = r6
            java.lang.Object r9 = r5.c(r9, r0)
            if (r9 != r1) goto L_0x0073
            return r1
        L_0x0073:
            com.plaid.internal.j8 r9 = (com.plaid.internal.j8) r9
            com.plaid.internal.xd$a r5 = com.plaid.internal.xd.f23627a
            java.lang.String r7 = "Start next "
            java.lang.String r7 = kotlin.jvm.internal.Intrinsics.i(r7, r9)
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r5, (java.lang.String) r7, (boolean) r3, (int) r6)
            r3 = 0
            r0.f23064a = r3
            r0.f23067d = r4
            java.lang.Object r9 = r2.a((com.plaid.internal.j8) r9, (kotlin.coroutines.d<? super kotlin.Unit>) r0)
            if (r9 != r1) goto L_0x008c
            return r1
        L_0x008c:
            kotlin.Unit r9 = kotlin.Unit.f39065a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.p7.b(kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x006f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0089 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.plaid.internal.p7.d
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.plaid.internal.p7$d r0 = (com.plaid.internal.p7.d) r0
            int r1 = r0.f23057e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f23057e = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.p7$d r0 = new com.plaid.internal.p7$d
            r0.<init>(r9, r10)
        L_0x0018:
            java.lang.Object r10 = r0.f23055c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23057e
            r3 = 0
            r4 = 3
            r5 = 1
            r6 = 2
            if (r2 == 0) goto L_0x004c
            if (r2 == r5) goto L_0x0040
            if (r2 == r6) goto L_0x0038
            if (r2 != r4) goto L_0x0030
            sk.u.b(r10)
            goto L_0x008a
        L_0x0030:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0038:
            java.lang.Object r2 = r0.f23053a
            com.plaid.internal.p7 r2 = (com.plaid.internal.p7) r2
            sk.u.b(r10)
            goto L_0x0071
        L_0x0040:
            java.lang.Object r2 = r0.f23054b
            com.plaid.internal.l8 r2 = (com.plaid.internal.l8) r2
            java.lang.Object r5 = r0.f23053a
            com.plaid.internal.p7 r5 = (com.plaid.internal.p7) r5
            sk.u.b(r10)
            goto L_0x0061
        L_0x004c:
            sk.u.b(r10)
            com.plaid.internal.l8 r2 = r9.f23036c
            com.plaid.internal.m8 r10 = r9.f23035b
            r0.f23053a = r9
            r0.f23054b = r2
            r0.f23057e = r5
            java.lang.Object r10 = r10.a(r0)
            if (r10 != r1) goto L_0x0060
            return r1
        L_0x0060:
            r5 = r9
        L_0x0061:
            com.plaid.internal.j8 r10 = (com.plaid.internal.j8) r10
            r0.f23053a = r5
            r0.f23054b = r3
            r0.f23057e = r6
            java.lang.Object r10 = r2.b(r10, r0)
            if (r10 != r1) goto L_0x0070
            return r1
        L_0x0070:
            r2 = r5
        L_0x0071:
            com.plaid.internal.j8 r10 = (com.plaid.internal.j8) r10
            com.plaid.internal.xd$a r5 = com.plaid.internal.xd.f23627a
            java.lang.String r7 = "Previous "
            java.lang.String r7 = kotlin.jvm.internal.Intrinsics.i(r7, r10)
            r8 = 0
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r5, (java.lang.String) r7, (boolean) r8, (int) r6)
            r0.f23053a = r3
            r0.f23057e = r4
            java.lang.Object r10 = r2.a((com.plaid.internal.j8) r10, (kotlin.coroutines.d<? super kotlin.Unit>) r0)
            if (r10 != r1) goto L_0x008a
            return r1
        L_0x008a:
            kotlin.Unit r10 = kotlin.Unit.f39065a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.p7.a(kotlin.coroutines.d):java.lang.Object");
    }

    public void b(@NotNull String str) {
        this.f23034a.a(new n4.a(str));
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b3 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00cb A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull com.plaid.internal.le r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.plaid.internal.p7.e
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.plaid.internal.p7$e r0 = (com.plaid.internal.p7.e) r0
            int r1 = r0.f23063f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f23063f = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.p7$e r0 = new com.plaid.internal.p7$e
            r0.<init>(r10, r12)
        L_0x0018:
            java.lang.Object r12 = r0.f23061d
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23063f
            r3 = 0
            r4 = 4
            r5 = 3
            r6 = 1
            r7 = 0
            r8 = 2
            if (r2 == 0) goto L_0x0063
            if (r2 == r6) goto L_0x0056
            if (r2 == r8) goto L_0x0046
            if (r2 == r5) goto L_0x003d
            if (r2 != r4) goto L_0x0035
            sk.u.b(r12)
            goto L_0x00cc
        L_0x0035:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x003d:
            java.lang.Object r11 = r0.f23058a
            com.plaid.internal.p7 r11 = (com.plaid.internal.p7) r11
            sk.u.b(r12)
            goto L_0x00b4
        L_0x0046:
            java.lang.Object r11 = r0.f23060c
            com.plaid.internal.j8 r11 = (com.plaid.internal.j8) r11
            java.lang.Object r2 = r0.f23059b
            com.plaid.internal.le r2 = (com.plaid.internal.le) r2
            java.lang.Object r6 = r0.f23058a
            com.plaid.internal.p7 r6 = (com.plaid.internal.p7) r6
            sk.u.b(r12)
            goto L_0x009f
        L_0x0056:
            java.lang.Object r11 = r0.f23059b
            com.plaid.internal.le r11 = (com.plaid.internal.le) r11
            java.lang.Object r2 = r0.f23058a
            com.plaid.internal.p7 r2 = (com.plaid.internal.p7) r2
            sk.u.b(r12)
            r6 = r2
            goto L_0x0076
        L_0x0063:
            sk.u.b(r12)
            com.plaid.internal.m8 r12 = r10.f23035b
            r0.f23058a = r10
            r0.f23059b = r11
            r0.f23063f = r6
            java.lang.Object r12 = r12.a(r0)
            if (r12 != r1) goto L_0x0075
            return r1
        L_0x0075:
            r6 = r10
        L_0x0076:
            com.plaid.internal.j8 r12 = (com.plaid.internal.j8) r12
            com.plaid.internal.xd$a r2 = com.plaid.internal.xd.f23627a
            java.lang.String r9 = "Resume from "
            java.lang.String r9 = kotlin.jvm.internal.Intrinsics.i(r9, r12)
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r2, (java.lang.String) r9, (boolean) r3, (int) r8)
            boolean r2 = r11 instanceof com.plaid.internal.le.a
            if (r2 == 0) goto L_0x00a1
            com.plaid.internal.rh r2 = r6.f23037d
            r9 = r11
            com.plaid.internal.le$a r9 = (com.plaid.internal.le.a) r9
            java.lang.String r9 = r9.f22769a
            r0.f23058a = r6
            r0.f23059b = r11
            r0.f23060c = r12
            r0.f23063f = r8
            java.lang.Object r2 = r2.a(r9, r0)
            if (r2 != r1) goto L_0x009d
            return r1
        L_0x009d:
            r2 = r11
            r11 = r12
        L_0x009f:
            r12 = r11
            goto L_0x00a2
        L_0x00a1:
            r2 = r11
        L_0x00a2:
            r11 = r6
            com.plaid.internal.l8 r6 = r11.f23036c
            r0.f23058a = r11
            r0.f23059b = r7
            r0.f23060c = r7
            r0.f23063f = r5
            java.lang.Object r12 = r6.a((com.plaid.internal.j8) r12, (com.plaid.internal.le) r2, (kotlin.coroutines.d<? super com.plaid.internal.j8>) r0)
            if (r12 != r1) goto L_0x00b4
            return r1
        L_0x00b4:
            com.plaid.internal.j8 r12 = (com.plaid.internal.j8) r12
            com.plaid.internal.xd$a r2 = com.plaid.internal.xd.f23627a
            java.lang.String r5 = "Resume next "
            java.lang.String r5 = kotlin.jvm.internal.Intrinsics.i(r5, r12)
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r2, (java.lang.String) r5, (boolean) r3, (int) r8)
            r0.f23058a = r7
            r0.f23063f = r4
            java.lang.Object r11 = r11.a((com.plaid.internal.j8) r12, (kotlin.coroutines.d<? super kotlin.Unit>) r0)
            if (r11 != r1) goto L_0x00cc
            return r1
        L_0x00cc:
            kotlin.Unit r11 = kotlin.Unit.f39065a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.p7.a(com.plaid.internal.le, kotlin.coroutines.d):java.lang.Object");
    }

    public void a(@NotNull LinkResult linkResult) {
        n4 n4Var;
        z7 z7Var = this.f23034a;
        if (linkResult instanceof LinkSuccess) {
            n4Var = new n4.h((LinkSuccess) linkResult);
        } else if (linkResult instanceof LinkExit) {
            n4Var = new n4.c((LinkExit) linkResult);
        } else {
            throw new IllegalArgumentException("Link result is not a valid result of LinkSuccess or LinkExit");
        }
        z7Var.a(n4Var);
    }

    public void a(@NotNull String str) {
        this.f23034a.a(new n4.e(str));
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.String> r18, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r19
            boolean r2 = r1 instanceof com.plaid.internal.p7.a
            if (r2 == 0) goto L_0x0017
            r2 = r1
            com.plaid.internal.p7$a r2 = (com.plaid.internal.p7.a) r2
            int r3 = r2.f23045c
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f23045c = r3
            goto L_0x001c
        L_0x0017:
            com.plaid.internal.p7$a r2 = new com.plaid.internal.p7$a
            r2.<init>(r0, r1)
        L_0x001c:
            java.lang.Object r1 = r2.f23043a
            java.lang.Object r3 = vk.d.f()
            int r4 = r2.f23045c
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L_0x0036
            if (r4 != r5) goto L_0x002e
            sk.u.b(r1)     // Catch:{ k -> 0x0075 }
            goto L_0x0094
        L_0x002e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0036:
            sk.u.b(r1)
            com.plaid.internal.p7$b r1 = com.plaid.internal.p7.b.f23046a     // Catch:{ k -> 0x0075 }
            zn.a r1 = zn.n.b(r6, r1, r5, r6)     // Catch:{ k -> 0x0075 }
            java.lang.String r4 = "webview"
            r7 = r18
            java.lang.Object r4 = r7.get(r4)     // Catch:{ k -> 0x0075 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ k -> 0x0075 }
            if (r4 != 0) goto L_0x004d
            java.lang.String r4 = ""
        L_0x004d:
            com.plaid.internal.ha$a r7 = com.plaid.internal.ha.a.f22252a     // Catch:{ k -> 0x0075 }
            java.lang.Object r1 = r1.b(r7, r4)     // Catch:{ k -> 0x0075 }
            com.plaid.internal.ha r1 = (com.plaid.internal.ha) r1     // Catch:{ k -> 0x0075 }
            java.lang.String r13 = r1.f22250c     // Catch:{ k -> 0x0075 }
            java.lang.String r12 = r1.f22249b     // Catch:{ k -> 0x0075 }
            com.plaid.internal.aa r14 = r1.f22251d     // Catch:{ k -> 0x0075 }
            com.plaid.internal.j8$k r1 = new com.plaid.internal.j8$k     // Catch:{ k -> 0x0075 }
            java.lang.String r8 = ""
            java.lang.String r9 = ""
            java.lang.String r10 = ""
            java.lang.String r11 = ""
            r15 = 0
            r16 = 128(0x80, float:1.794E-43)
            r7 = r1
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)     // Catch:{ k -> 0x0075 }
            r2.f23045c = r5     // Catch:{ k -> 0x0075 }
            java.lang.Object r1 = r0.a((com.plaid.internal.j8) r1, (kotlin.coroutines.d<? super kotlin.Unit>) r2)     // Catch:{ k -> 0x0075 }
            if (r1 != r3) goto L_0x0094
            return r3
        L_0x0075:
            com.plaid.internal.x4 r1 = new com.plaid.internal.x4
            java.lang.String r2 = "Failed to parse webview json"
            r1.<init>(r2)
            com.plaid.link.result.LinkExit r2 = new com.plaid.link.result.LinkExit
            com.plaid.internal.i9 r3 = com.plaid.internal.xd.f23628b
            r3.a(r1, r5)
            com.plaid.link.result.LinkError$Companion r1 = com.plaid.link.result.LinkError.Companion
            com.plaid.link.exception.LinkException r3 = new com.plaid.link.exception.LinkException
            java.lang.String r4 = "Link has exited unexpectedly please report this to support via https://dashboard.plaid.com/support with the session id if it persists"
            r3.<init>(r4)
            com.plaid.link.result.LinkError r1 = r1.fromException$link_sdk_release(r3)
            r3 = 2
            r2.<init>(r1, r6, r3, r6)
        L_0x0094:
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.p7.a(java.util.Map, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0090, code lost:
        r8 = (com.plaid.internal.j8.k) r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0099, code lost:
        if (r8.f22562h.length() <= 0) goto L_0x009c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x009c, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x009d, code lost:
        if (r3 == false) goto L_0x00b1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x009f, code lost:
        r3 = r2.f23040g;
        r8 = r8.f22562h;
        r0.f23068a = r2;
        r0.f23069b = r7;
        r0.f23072e = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00ae, code lost:
        if (r3.a(r8, r0) != r1) goto L_0x00b1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00b0, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00b1, code lost:
        r8 = ((com.plaid.internal.j8.k) r7).f22563i;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00b6, code lost:
        if (r8 != null) goto L_0x00b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00b9, code lost:
        r3 = r2.f23039f;
        r0.f23068a = r2;
        r0.f23069b = r7;
        r0.f23072e = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00c6, code lost:
        if (r3.a(r8, r0) != r1) goto L_0x00c9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00c8, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00c9, code lost:
        r8 = (com.plaid.internal.j8.k) r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00ce, code lost:
        if (r8.f22563i != null) goto L_0x00e3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00d0, code lost:
        r3 = r2.f23041h;
        r8 = r8.f22564j;
        r0.f23068a = r2;
        r0.f23069b = r7;
        r0.f23072e = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00df, code lost:
        if (r3.a(r8, r0) != r1) goto L_0x00e3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00e1, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00e3, code lost:
        r8 = r2.f23035b;
        r0.f23068a = r2;
        r0.f23069b = r7;
        r0.f23072e = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00f0, code lost:
        if (r8.a(r7, r0) != r1) goto L_0x00f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00f2, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00f3, code lost:
        r8 = r2.f23034a;
        r2 = r2.f23042i;
        r0.f23068a = r8;
        r0.f23069b = null;
        r0.f23072e = 6;
        r7 = r2.a(r7, (kotlin.coroutines.d<? super com.plaid.internal.n4>) r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0103, code lost:
        if (r7 != r1) goto L_0x0106;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0105, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0106, code lost:
        r5 = r8;
        r8 = r7;
        r7 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0109, code lost:
        r7.a((com.plaid.internal.n4) r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0110, code lost:
        return kotlin.Unit.f39065a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(com.plaid.internal.j8 r7, kotlin.coroutines.d<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.plaid.internal.p7.g
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.plaid.internal.p7$g r0 = (com.plaid.internal.p7.g) r0
            int r1 = r0.f23072e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f23072e = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.p7$g r0 = new com.plaid.internal.p7$g
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f23070c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23072e
            r3 = 1
            switch(r2) {
                case 0: goto L_0x0074;
                case 1: goto L_0x0068;
                case 2: goto L_0x005c;
                case 3: goto L_0x004f;
                case 4: goto L_0x0042;
                case 5: goto L_0x0035;
                case 6: goto L_0x002c;
                default: goto L_0x0024;
            }
        L_0x0024:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x002c:
            java.lang.Object r7 = r0.f23068a
            com.plaid.internal.z7 r7 = (com.plaid.internal.z7) r7
            sk.u.b(r8)
            goto L_0x0109
        L_0x0035:
            java.lang.Object r7 = r0.f23069b
            com.plaid.internal.j8 r7 = (com.plaid.internal.j8) r7
            java.lang.Object r2 = r0.f23068a
            com.plaid.internal.p7 r2 = (com.plaid.internal.p7) r2
            sk.u.b(r8)
            goto L_0x00f3
        L_0x0042:
            java.lang.Object r7 = r0.f23069b
            com.plaid.internal.j8 r7 = (com.plaid.internal.j8) r7
            java.lang.Object r2 = r0.f23068a
            com.plaid.internal.p7 r2 = (com.plaid.internal.p7) r2
            sk.u.b(r8)
            goto L_0x00e3
        L_0x004f:
            java.lang.Object r7 = r0.f23069b
            com.plaid.internal.j8 r7 = (com.plaid.internal.j8) r7
            java.lang.Object r2 = r0.f23068a
            com.plaid.internal.p7 r2 = (com.plaid.internal.p7) r2
            sk.u.b(r8)
            goto L_0x00c9
        L_0x005c:
            java.lang.Object r7 = r0.f23069b
            com.plaid.internal.j8 r7 = (com.plaid.internal.j8) r7
            java.lang.Object r2 = r0.f23068a
            com.plaid.internal.p7 r2 = (com.plaid.internal.p7) r2
            sk.u.b(r8)
            goto L_0x00b1
        L_0x0068:
            java.lang.Object r7 = r0.f23069b
            com.plaid.internal.j8 r7 = (com.plaid.internal.j8) r7
            java.lang.Object r2 = r0.f23068a
            com.plaid.internal.p7 r2 = (com.plaid.internal.p7) r2
            sk.u.b(r8)
            goto L_0x0090
        L_0x0074:
            sk.u.b(r8)
            boolean r8 = r7 instanceof com.plaid.internal.j8.k
            if (r8 == 0) goto L_0x00e2
            com.plaid.internal.wh r8 = r6.f23038e
            r2 = r7
            com.plaid.internal.j8$k r2 = (com.plaid.internal.j8.k) r2
            java.lang.String r2 = r2.f22561g
            r0.f23068a = r6
            r0.f23069b = r7
            r0.f23072e = r3
            java.lang.Object r8 = r8.a(r2, r0)
            if (r8 != r1) goto L_0x008f
            return r1
        L_0x008f:
            r2 = r6
        L_0x0090:
            r8 = r7
            com.plaid.internal.j8$k r8 = (com.plaid.internal.j8.k) r8
            java.lang.String r4 = r8.f22562h
            int r4 = r4.length()
            if (r4 <= 0) goto L_0x009c
            goto L_0x009d
        L_0x009c:
            r3 = 0
        L_0x009d:
            if (r3 == 0) goto L_0x00b1
            com.plaid.internal.vh r3 = r2.f23040g
            java.lang.String r8 = r8.f22562h
            r0.f23068a = r2
            r0.f23069b = r7
            r4 = 2
            r0.f23072e = r4
            java.lang.Object r8 = r3.a(r8, r0)
            if (r8 != r1) goto L_0x00b1
            return r1
        L_0x00b1:
            r8 = r7
            com.plaid.internal.j8$k r8 = (com.plaid.internal.j8.k) r8
            com.plaid.internal.aa r8 = r8.f22563i
            if (r8 != 0) goto L_0x00b9
            goto L_0x00c9
        L_0x00b9:
            com.plaid.internal.sh r3 = r2.f23039f
            r0.f23068a = r2
            r0.f23069b = r7
            r4 = 3
            r0.f23072e = r4
            java.lang.Object r8 = r3.a(r8, r0)
            if (r8 != r1) goto L_0x00c9
            return r1
        L_0x00c9:
            r8 = r7
            com.plaid.internal.j8$k r8 = (com.plaid.internal.j8.k) r8
            com.plaid.internal.aa r3 = r8.f22563i
            if (r3 != 0) goto L_0x00e3
            com.plaid.internal.uh r3 = r2.f23041h
            boolean r8 = r8.f22564j
            r0.f23068a = r2
            r0.f23069b = r7
            r4 = 4
            r0.f23072e = r4
            java.lang.Object r8 = r3.a(r8, r0)
            if (r8 != r1) goto L_0x00e3
            return r1
        L_0x00e2:
            r2 = r6
        L_0x00e3:
            com.plaid.internal.m8 r8 = r2.f23035b
            r0.f23068a = r2
            r0.f23069b = r7
            r3 = 5
            r0.f23072e = r3
            java.lang.Object r8 = r8.a(r7, r0)
            if (r8 != r1) goto L_0x00f3
            return r1
        L_0x00f3:
            com.plaid.internal.z7 r8 = r2.f23034a
            com.plaid.internal.p4 r2 = r2.f23042i
            r0.f23068a = r8
            r3 = 0
            r0.f23069b = r3
            r3 = 6
            r0.f23072e = r3
            java.lang.Object r7 = r2.a((com.plaid.internal.j8) r7, (kotlin.coroutines.d<? super com.plaid.internal.n4>) r0)
            if (r7 != r1) goto L_0x0106
            return r1
        L_0x0106:
            r5 = r8
            r8 = r7
            r7 = r5
        L_0x0109:
            com.plaid.internal.n4 r8 = (com.plaid.internal.n4) r8
            r7.a(r8)
            kotlin.Unit r7 = kotlin.Unit.f39065a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.p7.a(com.plaid.internal.j8, kotlin.coroutines.d):java.lang.Object");
    }
}
