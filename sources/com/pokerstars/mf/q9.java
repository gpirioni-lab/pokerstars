package com.pokerstars.mf;

import com.pokerstars.mpsrv.BalanceInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class q9 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f31591a;

    /* renamed from: b  reason: collision with root package name */
    private final long f31592b = MfLobbyServiceExt.f30774a.l();

    /* renamed from: c  reason: collision with root package name */
    private MfCashierServiceDelegate f31593c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public long f31594d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final long f31595e = 5000;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final m f31596f = o.a(new b(this));

    public static final class a extends MfCashierServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q9 f31597a;

        /* renamed from: com.pokerstars.mf.q9$a$a  reason: collision with other inner class name */
        static final class C0488a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ BalanceInfo f31598l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0488a(BalanceInfo balanceInfo) {
                super(0);
                this.f31598l = balanceInfo;
            }

            @NotNull
            public final String invoke() {
                long realMoneyBalance = this.f31598l.getRealMoneyBalance();
                return "MfWinningsNotificationsService - onEventBalanceUpdated - " + realMoneyBalance;
            }
        }

        a(q9 q9Var) {
            this.f31597a = q9Var;
        }

        public void d(@NotNull BalanceInfo balanceInfo) {
            a3.f(a3.f30956a, this, f.IDP_CLIENT, e.SUCCESS, (f[]) null, new C0488a(balanceInfo), 4, (Object) null);
            this.f31597a.k(balanceInfo);
        }
    }

    static final class b extends t implements Function0<Long> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ q9 f31599l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(q9 q9Var) {
            super(0);
            this.f31599l = q9Var;
        }

        @NotNull
        /* renamed from: b */
        public final Long invoke() {
            return Long.valueOf(w1.w(MfLobbyService.n1().t0(), "withWinningsNotification.requestDelay", this.f31599l.f31595e));
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f31600l = new c();

        c() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "getUnreadNotifications() invoked";
        }
    }

    static final class d extends t implements Function1<List<? extends Object>, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ gf.g f31601l;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ List<Object> f31602l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(List<? extends Object> list) {
                super(0);
                this.f31602l = list;
            }

            @NotNull
            public final String invoke() {
                List<Object> list = this.f31602l;
                return "getUnreadNotifications() - received data: " + list;
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final b f31603l = new b();

            b() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "getUnreadNotifications() - Winning notification received";
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(gf.g gVar) {
            super(1);
            this.f31601l = gVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List<? extends Object>) (List) obj);
            return Unit.f39065a;
        }

        public final void invoke(List<? extends Object> list) {
            a3 a3Var = a3.f30956a;
            gf.g gVar = this.f31601l;
            f fVar = f.IDP_CLIENT;
            e eVar = e.SUCCESS;
            a3.f(a3Var, gVar, fVar, eVar, (f[]) null, new a(list), 4, (Object) null);
            if (!(list == null || list.isEmpty())) {
                a3.f(a3Var, this.f31601l, fVar, eVar, (f[]) null, b.f31603l, 4, (Object) null);
                this.f31601l.j();
            }
        }
    }

    static final class e extends t implements Function1<List<? extends Object>, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ gf.g f31604l;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ List<Object> f31605l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(List<? extends Object> list) {
                super(0);
                this.f31605l = list;
            }

            @NotNull
            public final String invoke() {
                List<Object> list = this.f31605l;
                return "getUnreadNotifications() - error = " + list;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(gf.g gVar) {
            super(1);
            this.f31604l = gVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List<? extends Object>) (List) obj);
            return Unit.f39065a;
        }

        public final void invoke(List<? extends Object> list) {
            a3.f(a3.f30956a, this.f31604l, f.IDP_CLIENT, e.ERROR, (f[]) null, new a(list), 4, (Object) null);
        }
    }

    static final class f extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ q9 f31606l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(q9 q9Var) {
            super(0);
            this.f31606l = q9Var;
        }

        @NotNull
        public final String invoke() {
            long b10 = this.f31606l.f31594d;
            return "MfWinningsNotification - init pivot point - pivot=" + b10;
        }
    }

    static final class g extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ q9 f31607l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(q9 q9Var) {
            super(0);
            this.f31607l = q9Var;
        }

        @NotNull
        public final String invoke() {
            long b10 = this.f31607l.f31594d;
            return "MfWinningsNotification - init balance > target - check for notifications - pivot=" + b10;
        }
    }

    static final class h extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ q9 f31608l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(q9 q9Var) {
            super(0);
            this.f31608l = q9Var;
        }

        @NotNull
        public final String invoke() {
            long b10 = this.f31608l.f31594d;
            return "MfWinningsNotification - balance > pivot - check for notifications - pivot=" + b10;
        }
    }

    static final class i extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ q9 f31609l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(q9 q9Var) {
            super(0);
            this.f31609l = q9Var;
        }

        @NotNull
        public final String invoke() {
            long b10 = this.f31609l.f31594d;
            return "MfWinningsNotification - balance below pivot - pivot=" + b10;
        }
    }

    public q9() {
        boolean on2 = k1.WINNINGS_NOTIFICATION.on();
        this.f31591a = on2;
        if (on2 && k1.WS_SUBSCRIPTION_ENABLED.off()) {
            this.f31593c = new a(this);
        }
    }

    private final long f() {
        return ((Number) this.f31596f.getValue()).longValue();
    }

    public static /* synthetic */ void i(q9 q9Var, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        q9Var.h(j10);
    }

    /* access modifiers changed from: private */
    public static final void j(gf.g gVar) {
        gVar.i(new d(gVar), new e(gVar));
    }

    /* access modifiers changed from: private */
    public final void k(BalanceInfo balanceInfo) {
        if (!this.f31591a) {
            return;
        }
        if (this.f31594d == 0) {
            this.f31594d = balanceInfo.getRealMoneyBalance();
            a3 a3Var = a3.f30956a;
            f fVar = f.IDP_CLIENT;
            e eVar = e.SUCCESS;
            a3.f(a3Var, this, fVar, eVar, (f[]) null, new f(this), 4, (Object) null);
            if (this.f31594d > this.f31592b) {
                a3.f(a3Var, this, fVar, eVar, (f[]) null, new g(this), 4, (Object) null);
                h(f());
            }
        } else if (balanceInfo.getRealMoneyBalance() > this.f31594d) {
            this.f31594d = balanceInfo.getRealMoneyBalance();
            a3.f(a3.f30956a, this, f.IDP_CLIENT, e.SUCCESS, (f[]) null, new h(this), 4, (Object) null);
            h(f());
        } else {
            a3.f(a3.f30956a, this, f.IDP_CLIENT, e.SUCCESS, (f[]) null, new i(this), 4, (Object) null);
        }
    }

    public final void e() {
        MfCashierServiceDelegate mfCashierServiceDelegate = this.f31593c;
        if (mfCashierServiceDelegate != null) {
            mfCashierServiceDelegate.b();
        }
        this.f31593c = null;
    }

    public final void g() {
        i(this, 0, 1, (Object) null);
    }

    public final void h(long j10) {
        a3.f(a3.f30956a, this, f.IDP_CLIENT, e.SUCCESS, (f[]) null, c.f31600l, 4, (Object) null);
        gf.g h10 = ff.a.f38392a.a().h();
        if (h10 != null) {
            f0.M.postDelayed(new p9(h10), j10);
        }
    }
}
