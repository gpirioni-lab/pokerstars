package com.plaid.internal;

import android.net.Uri;
import android.webkit.ValueCallback;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import com.plaid.core.webview.PlaidWebview;
import com.plaid.internal.n8;
import com.plaid.link.Plaid;
import com.plaid.link.event.LinkEvent;
import com.plaid.link.event.LinkEventMetadata;
import com.plaid.link.event.LinkEventName;
import com.plaid.link.exception.LinkException;
import com.plaid.link.result.LinkError;
import com.plaid.link.result.LinkExit;
import com.plaid.link.result.LinkExitMetadata;
import com.plaid.link.result.LinkResult;
import com.plaid.link.result.LinkSuccess;
import java.util.Collection;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.m0;
import ln.o0;
import ln.r1;
import ln.y1;
import on.d0;
import on.w;
import org.jetbrains.annotations.NotNull;
import sk.u;

public final class vg extends u0 implements PlaidWebview.a, n8.a {

    /* renamed from: a  reason: collision with root package name */
    public zn.a f23475a;

    /* renamed from: b  reason: collision with root package name */
    public q7 f23476b;

    /* renamed from: c  reason: collision with root package name */
    public je f23477c;

    /* renamed from: d  reason: collision with root package name */
    public ec f23478d;

    /* renamed from: e  reason: collision with root package name */
    public ie f23479e;

    /* renamed from: f  reason: collision with root package name */
    public he f23480f;

    /* renamed from: g  reason: collision with root package name */
    public pg f23481g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final n8 f23482h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final w<String> f23483i = d0.b(1, 0, (nn.a) null, 6, (Object) null);

    /* renamed from: j  reason: collision with root package name */
    public ValueCallback<Uri[]> f23484j;

    @f(c = "com.plaid.internal.workflow.webview.WebviewViewModel$1", f = "WebviewViewModel.kt", l = {67, 73}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23485a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ vg f23486b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(vg vgVar, kotlin.coroutines.d<? super a> dVar) {
            super(2, dVar);
            this.f23486b = vgVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new a(this.f23486b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f23486b, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f23485a;
            boolean z10 = true;
            if (i10 == 0) {
                u.b(obj);
                je jeVar = this.f23486b.f23477c;
                if (jeVar == null) {
                    jeVar = null;
                }
                this.f23485a = 1;
                obj = jeVar.a(this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else if (i10 == 2) {
                u.b(obj);
                return Unit.f39065a;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str = (String) obj;
            if (!(str == null || str.length() == 0)) {
                z10 = false;
            }
            if (z10) {
                return Unit.f39065a;
            }
            w<String> wVar = this.f23486b.f23483i;
            this.f23485a = 2;
            if (wVar.emit(str, this) == f10) {
                return f10;
            }
            return Unit.f39065a;
        }
    }

    @f(c = "com.plaid.internal.workflow.webview.WebviewViewModel$clearStoredState$1", f = "WebviewViewModel.kt", l = {96, 97}, m = "invokeSuspend")
    public static final class b extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23487a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ vg f23488b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(vg vgVar, kotlin.coroutines.d<? super b> dVar) {
            super(2, dVar);
            this.f23488b = vgVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new b(this.f23488b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new b(this.f23488b, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f23487a;
            he heVar = null;
            if (i10 == 0) {
                u.b(obj);
                ie ieVar = this.f23488b.f23479e;
                if (ieVar == null) {
                    ieVar = null;
                }
                this.f23487a = 1;
                if (ieVar.b(this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else if (i10 == 2) {
                u.b(obj);
                return Unit.f39065a;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            he heVar2 = this.f23488b.f23480f;
            if (heVar2 != null) {
                heVar = heVar2;
            }
            this.f23487a = 2;
            if (heVar.a(this) == f10) {
                return f10;
            }
            return Unit.f39065a;
        }
    }

    @f(c = "com.plaid.internal.workflow.webview.WebviewViewModel$onCleared$1", f = "WebviewViewModel.kt", l = {79, 80}, m = "invokeSuspend")
    public static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public Object f23489a;

        /* renamed from: b  reason: collision with root package name */
        public Object f23490b;

        /* renamed from: c  reason: collision with root package name */
        public int f23491c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ vg f23492d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(vg vgVar, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f23492d = vgVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f23492d, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new c(this.f23492d, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:14:0x0053  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r8.f23491c
                r2 = 2
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L_0x0027
                if (r1 == r4) goto L_0x0023
                if (r1 != r2) goto L_0x001b
                java.lang.Object r1 = r8.f23490b
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r4 = r8.f23489a
                com.plaid.internal.vg r4 = (com.plaid.internal.vg) r4
                sk.u.b(r9)
                goto L_0x004d
            L_0x001b:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L_0x0023:
                sk.u.b(r9)
                goto L_0x0045
            L_0x0027:
                sk.u.b(r9)
                com.plaid.internal.vg r9 = r8.f23492d
                com.plaid.internal.ec r9 = r9.c()
                r8.f23491c = r4
                r9.getClass()
                ln.j0 r1 = ln.c1.b()
                com.plaid.internal.ec$a r4 = new com.plaid.internal.ec$a
                r4.<init>(r9, r3)
                java.lang.Object r9 = ln.i.g(r1, r4, r8)
                if (r9 != r0) goto L_0x0045
                return r0
            L_0x0045:
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                com.plaid.internal.vg r4 = r8.f23492d
                java.util.Iterator r1 = r9.iterator()
            L_0x004d:
                boolean r9 = r1.hasNext()
                if (r9 == 0) goto L_0x007f
                java.lang.Object r9 = r1.next()
                java.lang.String r9 = (java.lang.String) r9
                com.plaid.internal.ec r5 = r4.c()
                r8.f23489a = r4
                r8.f23490b = r1
                r8.f23491c = r2
                r5.getClass()
                ln.j0 r6 = ln.c1.b()
                com.plaid.internal.ec$c r7 = new com.plaid.internal.ec$c
                r7.<init>(r5, r9, r3)
                java.lang.Object r9 = ln.i.g(r6, r7, r8)
                java.lang.Object r5 = vk.d.f()
                if (r9 != r5) goto L_0x007a
                goto L_0x007c
            L_0x007a:
                kotlin.Unit r9 = kotlin.Unit.f39065a
            L_0x007c:
                if (r9 != r0) goto L_0x004d
                return r0
            L_0x007f:
                kotlin.Unit r9 = kotlin.Unit.f39065a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.vg.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @f(c = "com.plaid.internal.workflow.webview.WebviewViewModel$onSessionHandoff$1", f = "WebviewViewModel.kt", l = {107}, m = "invokeSuspend")
    public static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23493a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ vg f23494b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Map<String, String> f23495c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(vg vgVar, Map<String, String> map, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f23494b = vgVar;
            this.f23495c = map;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new d(this.f23494b, this.f23495c, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new d(this.f23494b, this.f23495c, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f23493a;
            if (i10 == 0) {
                u.b(obj);
                q7 e10 = this.f23494b.e();
                Map<String, String> map = this.f23495c;
                this.f23493a = 1;
                if (e10.a(map, (kotlin.coroutines.d<? super Unit>) this) == f10) {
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

    @f(c = "com.plaid.internal.workflow.webview.WebviewViewModel$onWebviewCancelled$1", f = "WebviewViewModel.kt", l = {118}, m = "invokeSuspend")
    public static final class e extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23496a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ vg f23497b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(vg vgVar, kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
            this.f23497b = vgVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new e(this.f23497b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new e(this.f23497b, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f23496a;
            if (i10 == 0) {
                u.b(obj);
                q7 e10 = this.f23497b.e();
                this.f23496a = 1;
                if (e10.a((kotlin.coroutines.d<? super Unit>) this) == f10) {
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

    public vg(@NotNull og ogVar) {
        ogVar.a(this);
        this.f23482h = new n8(this, d());
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new a(this, (kotlin.coroutines.d<? super a>) null), 3, (Object) null);
    }

    public void a(String str) {
    }

    public void a(@NotNull Map<String, String> map) {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new d(this, map, (kotlin.coroutines.d<? super d>) null), 3, (Object) null);
    }

    public final void b() {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new b(this, (kotlin.coroutines.d<? super b>) null), 3, (Object) null);
    }

    @NotNull
    public final ec c() {
        ec ecVar = this.f23478d;
        if (ecVar != null) {
            return ecVar;
        }
        return null;
    }

    @NotNull
    public final zn.a d() {
        zn.a aVar = this.f23475a;
        if (aVar != null) {
            return aVar;
        }
        return null;
    }

    @NotNull
    public final q7 e() {
        q7 q7Var = this.f23476b;
        if (q7Var != null) {
            return q7Var;
        }
        return null;
    }

    public void onCleared() {
        y1 unused = k.d(r1.f43825a, (CoroutineContext) null, (o0) null, new c(this, (kotlin.coroutines.d<? super c>) null), 3, (Object) null);
        super.onCleared();
    }

    public void a() {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new e(this, (kotlin.coroutines.d<? super e>) null), 3, (Object) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v13, resolved type: java.util.ArrayList} */
    /* JADX WARNING: type inference failed for: r4v9, types: [kotlin.Unit] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:46:0x01c0 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean b(@org.jetbrains.annotations.NotNull java.lang.String r13) {
        /*
            r12 = this;
            com.plaid.internal.n8 r0 = r12.f23482h
            r0.getClass()
            java.lang.String r1 = "plaidlink://"
            r2 = 0
            r3 = 2
            r4 = 0
            boolean r1 = kotlin.text.r.R(r13, r1, r2, r3, r4)
            r5 = 1
            if (r1 != 0) goto L_0x0023
            com.plaid.internal.xd$a r1 = com.plaid.internal.xd.f23627a
            java.lang.String r4 = "external link: "
            java.lang.String r4 = kotlin.jvm.internal.Intrinsics.i(r4, r13)
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r1, (java.lang.String) r4, (boolean) r2, (int) r3)
            com.plaid.internal.n8$a r0 = r0.f22918a
            r0.c(r13)
            goto L_0x0216
        L_0x0023:
            okhttp3.HttpUrl$Companion r1 = okhttp3.HttpUrl.Companion
            r9 = 0
            r10 = 4
            r11 = 0
            java.lang.String r7 = "plaidlink://"
            java.lang.String r8 = "https://"
            r6 = r13
            java.lang.String r6 = kotlin.text.r.L(r6, r7, r8, r9, r10, r11)
            okhttp3.HttpUrl r1 = r1.get((java.lang.String) r6)
            com.plaid.internal.xd$a r6 = com.plaid.internal.xd.f23627a
            java.lang.String r7 = "plaidcallback "
            java.lang.String r13 = kotlin.jvm.internal.Intrinsics.i(r7, r13)
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r6, (java.lang.String) r13, (boolean) r2, (int) r3)
            java.lang.String r13 = r1.host()
            java.util.Set r6 = r1.queryParameterNames()
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r8 = 10
            int r9 = kotlin.collections.s.u(r6, r8)
            int r9 = kotlin.collections.m0.e(r9)
            r10 = 16
            int r9 = hl.m.d(r9, r10)
            r7.<init>(r9)
            java.util.Iterator r6 = r6.iterator()
        L_0x0061:
            boolean r9 = r6.hasNext()
            java.lang.String r10 = ""
            if (r9 == 0) goto L_0x007c
            java.lang.Object r9 = r6.next()
            r11 = r9
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r11 = r1.queryParameter(r11)
            if (r11 != 0) goto L_0x0077
            goto L_0x0078
        L_0x0077:
            r10 = r11
        L_0x0078:
            r7.put(r9, r10)
            goto L_0x0061
        L_0x007c:
            java.lang.String r6 = "link_session_id"
            java.lang.Object r9 = r7.get(r6)
            java.lang.String r9 = (java.lang.String) r9
            r0.f22920c = r9
            int r9 = r13.hashCode()
            r11 = -579210487(0xffffffffdd79f309, float:-1.12567183E18)
            if (r9 == r11) goto L_0x015e
            r8 = 3127582(0x2fb91e, float:4.382676E-39)
            if (r9 == r8) goto L_0x010f
            r8 = 96891546(0x5c6729a, float:1.8661928E-35)
            if (r9 == r8) goto L_0x00b8
            r1 = 2091030007(0x7ca295f7, float:6.75355E36)
            if (r9 == r1) goto L_0x00a0
            goto L_0x0166
        L_0x00a0:
            java.lang.String r1 = "session_handoff"
            boolean r1 = r13.equals(r1)
            if (r1 != 0) goto L_0x00aa
            goto L_0x0166
        L_0x00aa:
            com.plaid.internal.xd$a r13 = com.plaid.internal.xd.f23627a
            java.lang.String r1 = "Handoff to out of process"
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r13, (java.lang.String) r1, (boolean) r2, (int) r3)
            com.plaid.internal.n8$a r13 = r0.f22918a
            r13.a((java.util.Map<java.lang.String, java.lang.String>) r7)
            goto L_0x0216
        L_0x00b8:
            java.lang.String r8 = "event"
            boolean r8 = r13.equals(r8)
            if (r8 != 0) goto L_0x00c2
            goto L_0x0166
        L_0x00c2:
            com.plaid.internal.xd$a r13 = com.plaid.internal.xd.f23627a
            java.lang.String r8 = "event_name"
            java.lang.Object r9 = r7.get(r8)
            java.lang.String r10 = "Event name: "
            java.lang.String r9 = kotlin.jvm.internal.Intrinsics.i(r10, r9)
            com.plaid.internal.i9 r10 = com.plaid.internal.xd.f23628b
            java.lang.Object[] r11 = new java.lang.Object[r2]
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r2)
            r10.a(r9, r11, r2)
            java.lang.String r1 = r1.toString()
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r13, (java.lang.String) r1, (boolean) r2, (int) r3)
            java.lang.Object r13 = r7.get(r8)
            java.lang.String r13 = (java.lang.String) r13
            if (r13 != 0) goto L_0x00eb
            goto L_0x0108
        L_0x00eb:
            java.util.Locale r1 = com.plaid.internal.n8.f22917d
            r13.toUpperCase(r1)
            java.lang.String r1 = "OPEN"
            boolean r13 = kotlin.jvm.internal.Intrinsics.a(r13, r1)
            if (r13 == 0) goto L_0x0103
            com.plaid.internal.n8$a r13 = r0.f22918a
            java.lang.Object r1 = r7.get(r6)
            java.lang.String r1 = (java.lang.String) r1
            r13.a((java.lang.String) r1)
        L_0x0103:
            r0.a(r7)
            kotlin.Unit r4 = kotlin.Unit.f39065a
        L_0x0108:
            if (r4 != 0) goto L_0x0216
            r0.a(r7)
            goto L_0x0216
        L_0x010f:
            java.lang.String r1 = "exit"
            boolean r1 = r13.equals(r1)
            if (r1 != 0) goto L_0x0118
            goto L_0x0166
        L_0x0118:
            com.plaid.internal.xd$a r13 = com.plaid.internal.xd.f23627a
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.String r3 = "status"
            java.lang.Object r3 = r7.get(r3)
            java.lang.String r4 = "data: "
            java.lang.String r3 = kotlin.jvm.internal.Intrinsics.i(r4, r3)
            r1[r2] = r3
            java.lang.String r3 = "User status in flow: "
            r6 = 4
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r13, (java.lang.String) r3, (java.lang.Object[]) r1, (boolean) r2, (int) r6)
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.String r3 = "request_id"
            java.lang.Object r3 = r7.get(r3)
            java.lang.String r3 = kotlin.jvm.internal.Intrinsics.i(r4, r3)
            r1[r2] = r3
            java.lang.String r3 = "Link request ID: "
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r13, (java.lang.String) r3, (java.lang.Object[]) r1, (boolean) r2, (int) r6)
            com.plaid.internal.n8$a r13 = r0.f22918a     // Catch:{ NoSuchElementException -> 0x0150 }
            com.plaid.link.result.LinkExit$Companion r1 = com.plaid.link.result.LinkExit.Companion     // Catch:{ NoSuchElementException -> 0x0150 }
            com.plaid.link.result.LinkExit r1 = r1.fromMap$link_sdk_release(r7)     // Catch:{ NoSuchElementException -> 0x0150 }
            r13.a((com.plaid.link.result.LinkExit) r1)     // Catch:{ NoSuchElementException -> 0x0150 }
            goto L_0x0216
        L_0x0150:
            com.plaid.internal.n8$a r13 = r0.f22918a
            com.plaid.internal.x4 r0 = new com.plaid.internal.x4
            java.lang.String r1 = "Failed to parse exit"
            r0.<init>(r1)
            r13.a((java.lang.Throwable) r0)
            goto L_0x0216
        L_0x015e:
            java.lang.String r1 = "connected"
            boolean r1 = r13.equals(r1)
            if (r1 != 0) goto L_0x0180
        L_0x0166:
            com.plaid.internal.xd$a r1 = com.plaid.internal.xd.f23627a
            java.lang.String r4 = "Link action detected: "
            java.lang.String r4 = kotlin.jvm.internal.Intrinsics.i(r4, r13)
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r1, (java.lang.String) r4, (boolean) r2, (int) r3)
            com.plaid.internal.n8$a r1 = r0.f22918a
            com.plaid.link.event.LinkEventMetadata$Companion r2 = com.plaid.link.event.LinkEventMetadata.Companion
            java.lang.String r0 = r0.f22920c
            com.plaid.link.event.LinkEventMetadata r0 = r2.fromMap(r7, r0)
            r1.a(r13, r0)
            goto L_0x0216
        L_0x0180:
            com.plaid.internal.xd$a r13 = com.plaid.internal.xd.f23627a
            java.lang.String r1 = "institution_id"
            java.lang.Object r1 = r7.get(r1)
            java.lang.String r6 = "Institution id: "
            java.lang.String r1 = kotlin.jvm.internal.Intrinsics.i(r6, r1)
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r13, (java.lang.String) r1, (boolean) r2, (int) r3)
            java.lang.String r1 = "institution_name"
            java.lang.Object r1 = r7.get(r1)
            java.lang.String r6 = "Institution name:  "
            java.lang.String r1 = kotlin.jvm.internal.Intrinsics.i(r6, r1)
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r13, (java.lang.String) r1, (boolean) r2, (int) r3)
            java.lang.String r13 = "accounts"
            java.lang.Object r13 = r7.get(r13)
            java.lang.String r13 = (java.lang.String) r13
            if (r13 != 0) goto L_0x01ab
            goto L_0x01ac
        L_0x01ab:
            r10 = r13
        L_0x01ac:
            zn.a r13 = r0.f22919b     // Catch:{ k -> 0x01c0 }
            com.plaid.internal.u5$b r1 = com.plaid.internal.u5.f23366g     // Catch:{ k -> 0x01c0 }
            r1.getClass()     // Catch:{ k -> 0x01c0 }
            com.plaid.internal.u5$a r1 = com.plaid.internal.u5.a.f23373a     // Catch:{ k -> 0x01c0 }
            wn.c r1 = xn.a.h(r1)     // Catch:{ k -> 0x01c0 }
            java.lang.Object r13 = r13.b(r1, r10)     // Catch:{ k -> 0x01c0 }
            java.util.List r13 = (java.util.List) r13     // Catch:{ k -> 0x01c0 }
            goto L_0x01d2
        L_0x01c0:
            com.plaid.internal.xd$a r13 = com.plaid.internal.xd.f23627a     // Catch:{ NoSuchElementException -> 0x020a }
            java.lang.String r1 = "Unable to parse accounts data: "
            com.plaid.internal.db$a r6 = com.plaid.internal.db.f22010a     // Catch:{ NoSuchElementException -> 0x020a }
            java.lang.String r6 = r6.a(r10)     // Catch:{ NoSuchElementException -> 0x020a }
            java.lang.String r1 = kotlin.jvm.internal.Intrinsics.i(r1, r6)     // Catch:{ NoSuchElementException -> 0x020a }
            com.plaid.internal.xd.a.b(r13, r1, r2, r3)     // Catch:{ NoSuchElementException -> 0x020a }
            r13 = r4
        L_0x01d2:
            if (r13 != 0) goto L_0x01d5
            goto L_0x01f8
        L_0x01d5:
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ NoSuchElementException -> 0x020a }
            int r1 = kotlin.collections.s.u(r13, r8)     // Catch:{ NoSuchElementException -> 0x020a }
            r4.<init>(r1)     // Catch:{ NoSuchElementException -> 0x020a }
            java.util.Iterator r13 = r13.iterator()     // Catch:{ NoSuchElementException -> 0x020a }
        L_0x01e2:
            boolean r1 = r13.hasNext()     // Catch:{ NoSuchElementException -> 0x020a }
            if (r1 == 0) goto L_0x01f8
            java.lang.Object r1 = r13.next()     // Catch:{ NoSuchElementException -> 0x020a }
            com.plaid.internal.u5 r1 = (com.plaid.internal.u5) r1     // Catch:{ NoSuchElementException -> 0x020a }
            com.plaid.link.result.LinkAccount$Companion r2 = com.plaid.link.result.LinkAccount.Companion     // Catch:{ NoSuchElementException -> 0x020a }
            com.plaid.link.result.LinkAccount r1 = r2.fromResponse$link_sdk_release(r1)     // Catch:{ NoSuchElementException -> 0x020a }
            r4.add(r1)     // Catch:{ NoSuchElementException -> 0x020a }
            goto L_0x01e2
        L_0x01f8:
            if (r4 != 0) goto L_0x01fe
            java.util.List r4 = kotlin.collections.r.j()     // Catch:{ NoSuchElementException -> 0x020a }
        L_0x01fe:
            com.plaid.internal.n8$a r13 = r0.f22918a     // Catch:{ NoSuchElementException -> 0x020a }
            com.plaid.link.result.LinkSuccess$Companion r1 = com.plaid.link.result.LinkSuccess.Companion     // Catch:{ NoSuchElementException -> 0x020a }
            com.plaid.link.result.LinkSuccess r1 = r1.fromMap$link_sdk_release(r7, r4)     // Catch:{ NoSuchElementException -> 0x020a }
            r13.a((com.plaid.link.result.LinkSuccess) r1)     // Catch:{ NoSuchElementException -> 0x020a }
            goto L_0x0216
        L_0x020a:
            com.plaid.internal.n8$a r13 = r0.f22918a
            com.plaid.internal.x4 r0 = new com.plaid.internal.x4
            java.lang.String r1 = "Failed to parse success"
            r0.<init>(r1)
            r13.a((java.lang.Throwable) r0)
        L_0x0216:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.vg.b(java.lang.String):boolean");
    }

    public void c(@NotNull String str) {
        e().a(str);
    }

    public void a(ValueCallback<Uri[]> valueCallback) {
        this.f23484j = valueCallback;
    }

    public final void a(@NotNull Collection<? extends Uri> collection) {
        ValueCallback<Uri[]> valueCallback = this.f23484j;
        if (valueCallback != null) {
            Object[] array = collection.toArray(new Uri[0]);
            if (array != null) {
                valueCallback.onReceiveValue(array);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
    }

    public void a(@NotNull LinkSuccess linkSuccess) {
        b();
        e().a((LinkResult) linkSuccess);
    }

    public void a(@NotNull LinkEvent linkEvent) {
        Function1<LinkEvent, Unit> linkEventListenerInternal$link_sdk_release = Plaid.INSTANCE.getLinkEventListenerInternal$link_sdk_release();
        if (linkEventListenerInternal$link_sdk_release != null) {
            linkEventListenerInternal$link_sdk_release.invoke(linkEvent);
        }
    }

    public void a(@NotNull Throwable th2) {
        b();
        q7 e10 = e();
        xd.f23628b.a(th2, true);
        e10.a((LinkResult) new LinkExit(LinkError.Companion.fromException$link_sdk_release(new LinkException("Link has exited unexpectedly please report this to support via https://dashboard.plaid.com/support with the session id if it persists")), (LinkExitMetadata) null, 2, (DefaultConstructorMarker) null));
    }

    public void a(@NotNull LinkExit linkExit) {
        b();
        e().a((LinkResult) linkExit);
    }

    public void a(@NotNull String str, @NotNull LinkEventMetadata linkEventMetadata) {
        Function1<LinkEvent, Unit> linkEventListenerInternal$link_sdk_release = Plaid.INSTANCE.getLinkEventListenerInternal$link_sdk_release();
        if (linkEventListenerInternal$link_sdk_release != null) {
            linkEventListenerInternal$link_sdk_release.invoke(new LinkEvent(LinkEventName.Companion.fromString$link_sdk_release(str), linkEventMetadata));
        }
    }
}
