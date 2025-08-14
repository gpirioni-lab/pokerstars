package mb;

import android.util.Log;
import f7.g;
import gb.o3;
import gb.x3;
import gb.z3;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import n8.b;
import nb.d;
import o7.e;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u0000 @2\u00020\u0001:\u0001\u0015B/\u0012\u0006\u0010(\u001a\u00020\u0001\u0012\u0006\u0010+\u001a\u00020)\u0012\u0006\u0010/\u001a\u00020,\u0012\u0006\u00102\u001a\u000200\u0012\u0006\u00106\u001a\u000203¢\u0006\u0004\bL\u0010MJ\u001e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003J\f\u0010\u000b\u001a\u00020\b*\u00020\nH\u0003J\u001a\u0010\r\u001a\u00020\b*\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0003J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0002H\u0003J+\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00022\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\b\u0012\u00060\u0012j\u0002`\u0013\u0018\u00010\u0010H\u0001J\u0011\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0001J\u0011\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0006H\u0001J!\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0001J\u0018\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u001e2\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007J\u000e\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\nJ\u0006\u0010\"\u001a\u00020\bJ\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001eJ\u0016\u0010&\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0002R\u0014\u0010(\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010'R\u0014\u0010+\u001a\u00020)8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00102\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00109\u001a\u00020\u00028\u0016X\u0005¢\u0006\u0006\u001a\u0004\b7\u00108R\u001c\u0010>\u001a\u00020:8\u0016@\u0016X\u000f¢\u0006\f\u001a\u0004\b-\u0010;\"\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020:8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b4\u0010;R\u0014\u0010A\u001a\u00020:8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b@\u0010;R\u001c\u0010D\u001a\u00020:8\u0016@\u0016X\u000f¢\u0006\f\u001a\u0004\bB\u0010;\"\u0004\bC\u0010=R\u0014\u0010G\u001a\u00020\u00118\u0016X\u0005¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0011\u0010I\u001a\u00020:8G¢\u0006\u0006\u001a\u0004\bH\u0010;R\u0011\u0010K\u001a\u00020:8G¢\u0006\u0006\u001a\u0004\bJ\u0010;¨\u0006N"}, d2 = {"Lmb/i;", "Lnb/c;", "", "brandId", "dialogId", "", "Lgb/x3;", "z", "", "H", "Lgb/o3;", "A", "messages", "E", "targetId", "q", "Lcom/liveperson/infra/g;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "callback", "a", "", "requestId", "j", "message", "d", "Ln8/b;", "welcomeMessage", "b", "Lo7/e;", "w", "activeDialog", "B", "t", "Ljava/lang/Void;", "r", "eventId", "D", "Lnb/c;", "offlineMessagesController", "Lnb/a;", "Lnb/a;", "offlineConversationRepository", "Lnb/b;", "c", "Lnb/b;", "offlineDialogRepository", "Lnb/d;", "Lnb/d;", "offlineMessagesRepository", "Lsb/c;", "e", "Lsb/c;", "welcomeMessageManager", "k", "()Ljava/lang/String;", "currentBrandId", "", "()Z", "h", "(Z)V", "isFullySynced", "isOfflineModeEnabled", "f", "isOfflineWelcomeMessageEnabled", "i", "g", "isSubscribedToActiveDialog", "l", "()I", "offlineModePCSBehavior", "F", "shouldCreateConversationAfterPCS", "G", "shouldShowPCSOptions", "<init>", "(Lnb/c;Lnb/a;Lnb/b;Lnb/d;Lsb/c;)V", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class i implements nb.c {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f27066f = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final nb.c f27067a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final nb.a f27068b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final nb.b f27069c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final d f27070d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final sb.c f27071e;

    @Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00078\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lmb/i$a;", "", "", "BEHAVIOR_CLEAR_OFFLINE_MESSAGES", "I", "BEHAVIOR_DO_NOTHING", "BEHAVIOR_RESOLVE_PCS_DIALOG", "", "OFFLINE_CONVERSATION_REQUEST_ID", "J", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f27072a;

        static {
            int[] iArr = new int[g.values().length];
            iArr[g.POST_SURVEY.ordinal()] = 1;
            f27072a = iArr;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgb/x3;", "it", "", "a", "(Lgb/x3;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0})
    static final class c extends t implements Function1<x3, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Set<String> f27073l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(Set<String> set) {
            super(1);
            this.f27073l = set;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull x3 x3Var) {
            return Boolean.valueOf(this.f27073l.contains(x3Var.j().c()));
        }
    }

    public i(@NotNull nb.c cVar, @NotNull nb.a aVar, @NotNull nb.b bVar, @NotNull d dVar, @NotNull sb.c cVar2) {
        this.f27067a = cVar;
        this.f27068b = aVar;
        this.f27069c = bVar;
        this.f27070d = dVar;
        this.f27071e = cVar2;
    }

    private final void A(o3 o3Var) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("OfflineManager", "Handling active PCS dialog.");
        this.f27070d.J();
        int l10 = this.f27067a.l();
        if (l10 == 0) {
            E(o3Var, z(o3Var.b(), o3Var.g()));
        } else if (l10 == 1) {
            for (x3 j10 : z(o3Var.b(), o3Var.g())) {
                this.f27070d.y(j10.j().c());
            }
            this.f27070d.w(o3Var.g());
            q(o3Var.q());
        } else if (l10 != 2) {
            cVar.a("OfflineManager", "Unsupported PCS dialog behavior value: " + l10 + ". Sending messages as is");
            E(o3Var, z(o3Var.b(), o3Var.g()));
        } else {
            this.f27067a.a(o3Var.g(), (com.liveperson.infra.g<Integer, Exception>) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void C(i iVar, o3 o3Var) {
        int i10;
        if (!iVar.f27070d.B(o3Var.b())) {
            u7.c.f17176a.a("OfflineManager", "No offline messages found. Skipping offline messages processing.");
            iVar.q(o3Var.q());
            return;
        }
        g h10 = o3Var.h();
        if (h10 == null) {
            i10 = -1;
        } else {
            i10 = b.f27072a[h10.ordinal()];
        }
        if (i10 == 1) {
            iVar.A(o3Var);
            return;
        }
        if (o3Var.j() <= 0) {
            iVar.H(o3Var.b(), o3Var.g());
        }
        iVar.E(o3Var, iVar.z(o3Var.b(), o3Var.g()));
    }

    private final void E(o3 o3Var, List<? extends x3> list) {
        Set W0 = z.W0(this.f27070d.G(k()));
        for (x3 x3Var : q.s(z.V(list), new c(W0))) {
            z3 j10 = x3Var.j();
            u7.c cVar = u7.c.f17176a;
            cVar.a("OfflineManager", "Sending offline message: " + cVar.m(j10));
            W0.add(j10.c());
            this.f27067a.d(x3Var);
        }
        this.f27070d.D(o3Var.b(), W0);
        q(o3Var.q());
    }

    private final void H(String str, String str2) {
        if (!this.f27067a.f()) {
            u7.c.f17176a.a("OfflineManager", "Offline welcome message is disabled.");
        } else if (this.f27070d.a(str2)) {
            u7.c.f17176a.a("OfflineManager", "Offline welcome message was already added to database.");
        } else {
            n8.b d10 = this.f27071e.d(str);
            if (d10.a() == b.C0264b.EVERY_CONVERSATION) {
                u7.c.f17176a.a("OfflineManager", "Welcome message is set for every conversation. Processing...");
                this.f27067a.b(str, str2, d10);
            } else if (this.f27068b.g() < 2) {
                u7.c.f17176a.a("OfflineManager", "Welcome message frequency is set to first conversation. Processing...");
                this.f27067a.b(str, str2, d10);
            } else {
                u7.c.f17176a.a("OfflineManager", "Welcome message should not be shown for this flow.");
            }
        }
    }

    private final void q(String str) {
        u7.c.f17176a.a("OfflineManager", "Clear offline dialog and conversation");
        this.f27069c.z(str);
        this.f27068b.t(str);
    }

    /* access modifiers changed from: private */
    public static final Void s(i iVar) {
        Log.d("OfflineManager", "Started removing pending offline messages");
        try {
            iVar.f27070d.c(iVar.k());
            Log.d("OfflineManager", "Pending offline messages successfully deleted");
            return null;
        } catch (Throwable unused) {
            Log.d("OfflineManager", "Error occurred while clearing pending offline messages.");
            return null;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x006d, code lost:
        if (r2 != null) goto L_0x0076;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void u(mb.i r7) {
        /*
            nb.c r0 = r7.f27067a
            boolean r0 = r0.e()
            java.lang.String r1 = "OfflineManager"
            if (r0 != 0) goto L_0x0012
            u7.c r7 = u7.c.f17176a
            java.lang.String r0 = "Offline mode is disabled. Skipping sending offline messages."
            r7.a(r1, r0)
            return
        L_0x0012:
            nb.c r0 = r7.f27067a
            java.lang.String r0 = r0.k()
            int r2 = r0.length()
            r3 = 1
            if (r2 != 0) goto L_0x0021
            r2 = 1
            goto L_0x0022
        L_0x0021:
            r2 = 0
        L_0x0022:
            if (r2 == 0) goto L_0x002c
            u7.c r7 = u7.c.f17176a
            java.lang.String r0 = "Brand id is empty. Skipping sending offline messages."
            r7.a(r1, r0)
            return
        L_0x002c:
            nb.d r2 = r7.f27070d
            boolean r2 = r2.B(r0)
            if (r2 != 0) goto L_0x003c
            u7.c r7 = u7.c.f17176a
            java.lang.String r0 = "No offline messages found. Skipping creation of new conversation."
            r7.a(r1, r0)
            return
        L_0x003c:
            nb.b r2 = r7.f27069c
            gb.o3 r2 = r2.C()
            r4 = 0
            if (r2 == 0) goto L_0x0070
            java.lang.String r5 = r2.g()
            java.lang.String r6 = "OFFLINE_DIALOG"
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r5, r6)
            if (r5 != 0) goto L_0x0052
            goto L_0x0053
        L_0x0052:
            r2 = r4
        L_0x0053:
            if (r2 == 0) goto L_0x0070
            java.lang.String r5 = r2.g()
            java.lang.String r6 = "TEMP_DIALOG"
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r5, r6)
            if (r5 != 0) goto L_0x0062
            goto L_0x0063
        L_0x0062:
            r2 = r4
        L_0x0063:
            if (r2 == 0) goto L_0x0070
            boolean r5 = r2.u()
            if (r5 != 0) goto L_0x006c
            goto L_0x006d
        L_0x006c:
            r2 = r4
        L_0x006d:
            if (r2 == 0) goto L_0x0070
            goto L_0x0076
        L_0x0070:
            nb.b r2 = r7.f27069c
            gb.o3 r2 = r2.v(r0)
        L_0x0076:
            if (r2 != 0) goto L_0x009f
            r5 = 0
            o7.e r0 = x(r7, r5, r3, r4)
            java.lang.Object r0 = r0.d()
            gb.o3 r0 = (gb.o3) r0
            u7.c r2 = u7.c.f17176a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Sending new conversation request for offline dialog: "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.a(r1, r0)
            nb.c r7 = r7.f27067a
            r7.j(r5)
        L_0x009f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: mb.i.u(mb.i):void");
    }

    public static /* synthetic */ e x(i iVar, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        return iVar.w(j10);
    }

    /* access modifiers changed from: private */
    public static final o3 y(i iVar, long j10) {
        String k10 = iVar.f27067a.k();
        String k11 = iVar.f27067a.k();
        return iVar.f27069c.F(k11, k10, iVar.f27068b.H(k11, k10, j10).c(), j10);
    }

    private final List<x3> z(String str, String str2) {
        this.f27070d.n(str2);
        d dVar = this.f27070d;
        return dVar.d(str, dVar.G(str));
    }

    public final void B(@NotNull o3 o3Var) {
        o7.g.b(new f(this, o3Var));
    }

    public final void D(@NotNull String str, @NotNull String str2) {
        this.f27070d.s(str, str2);
    }

    public final boolean F() {
        return l() == 2;
    }

    public final boolean G() {
        return l() == 1;
    }

    public void a(@NotNull String str, com.liveperson.infra.g<Integer, Exception> gVar) {
        this.f27067a.a(str, gVar);
    }

    public void b(@NotNull String str, @NotNull String str2, @NotNull n8.b bVar) {
        this.f27067a.b(str, str2, bVar);
    }

    public boolean c() {
        return this.f27067a.c();
    }

    public void d(@NotNull x3 x3Var) {
        this.f27067a.d(x3Var);
    }

    public boolean e() {
        return this.f27067a.e();
    }

    public boolean f() {
        return this.f27067a.f();
    }

    public void g(boolean z10) {
        this.f27067a.g(z10);
    }

    public void h(boolean z10) {
        this.f27067a.h(z10);
    }

    public boolean i() {
        return this.f27067a.i();
    }

    public void j(long j10) {
        this.f27067a.j(j10);
    }

    @NotNull
    public String k() {
        return this.f27067a.k();
    }

    public int l() {
        return this.f27067a.l();
    }

    @NotNull
    public final e<Void> r() {
        return new e<>(new e(this));
    }

    public final void t() {
        o7.g.b(new g(this));
    }

    @NotNull
    public final e<o3> v() {
        return x(this, 0, 1, (Object) null);
    }

    @NotNull
    public final e<o3> w(long j10) {
        return new e<>(new h(this, j10));
    }
}
