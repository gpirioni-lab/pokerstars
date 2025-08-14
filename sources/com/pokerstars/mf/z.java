package com.pokerstars.mf;

import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.mpsrv.BalanceInfo;
import com.pokerstars.mpsrv.BalanceInfoEx;
import com.pokerstars.mpsrv.Cashier;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRNetDepositLimitUserChoice;
import com.pokerstars.mpsrv.PYRPlayMoneyRefillStatus;
import com.pokerstars.mpsrv.RefillPlayMoneyInfo;
import com.pokerstars.mpsrv.RefillPlayMoneyResult;
import com.pokerstars.mpsrv.VectorLimitInfo;
import com.pokerstars.mpsrv.VectorLimitInfoUpdateReply;
import java.math.BigInteger;
import java.util.Locale;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.j;
import we.p1;

public final class z extends i3<MfCashierServiceDelegate> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final z f31853c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static BalanceInfoEx f31854d = new BalanceInfoEx();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static RefillPlayMoneyResult f31855e = new RefillPlayMoneyResult();

    /* renamed from: f  reason: collision with root package name */
    private static Cashier.Listener f31856f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static boolean f31857g;

    public static final class a extends Cashier.Listener {

        /* renamed from: com.pokerstars.mf.z$a$a  reason: collision with other inner class name */
        static final class C0490a extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0490a f31858l = new C0490a();

            C0490a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                int instantBonusCounter = z.f31853c.o().getInstantBonusCounter();
                return "MfCashier - balanceExInfo.instantBonusCounter: " + instantBonusCounter;
            }
        }

        static final class a0 extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ boolean f31859l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a0(boolean z10) {
                super(0);
                this.f31859l = z10;
            }

            @NotNull
            public final String invoke() {
                String p10 = a3.p(Boolean.valueOf(this.f31859l));
                return "MfCashier - countdownActive : " + p10;
            }
        }

        static final class b extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final b f31860l = new b();

            b() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                int freeSpinsTotal = z.f31853c.o().getFreeSpinsTotal();
                return "MfCashier - balanceExInfo.freeSpinsTotal:      " + freeSpinsTotal;
            }
        }

        static final class b0 extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ RefillPlayMoneyInfo f31861l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b0(RefillPlayMoneyInfo refillPlayMoneyInfo) {
                super(0);
                this.f31861l = refillPlayMoneyInfo;
            }

            @NotNull
            public final String invoke() {
                long nextRefillTimeStamp = this.f31861l.getNextRefillTimeStamp();
                return "MfCashier - nextRefillTimeStamp : " + nextRefillTimeStamp;
            }
        }

        static final class c extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final c f31862l = new c();

            c() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                int prizeGamesTotal = z.f31853c.o().getPrizeGamesTotal();
                return "MfCashier - balanceExInfo.prizeGamesTotal:     " + prizeGamesTotal;
            }
        }

        public static final class c0 extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ RefillPlayMoneyInfo f31863b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c0(RefillPlayMoneyInfo refillPlayMoneyInfo) {
                super();
                this.f31863b = refillPlayMoneyInfo;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.r(this.f31863b);
            }
        }

        static final class d extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final d f31864l = new d();

            d() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                int freeBetsTotal = z.f31853c.o().getFreeBetsTotal();
                return "MfCashier - balanceExInfo.freeBetsTotal:       " + freeBetsTotal;
            }
        }

        static final class d0 extends kotlin.jvm.internal.t implements Function1<MfAppHealthClient, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ RefillPlayMoneyResult f31865l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            d0(RefillPlayMoneyResult refillPlayMoneyResult) {
                super(1);
                this.f31865l = refillPlayMoneyResult;
            }

            public final void a(@NotNull MfAppHealthClient mfAppHealthClient) {
                mfAppHealthClient.A(com.pokerstars.casinog.analytics.reporting.b.RefillChips, this.f31865l.getStatus() == PYRPlayMoneyRefillStatus.PYRR_Succeeded);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((MfAppHealthClient) obj);
                return Unit.f39065a;
            }
        }

        static final class e extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ BalanceInfoEx f31866l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            e(BalanceInfoEx balanceInfoEx) {
                super(0);
                this.f31866l = balanceInfoEx;
            }

            @NotNull
            public final String invoke() {
                int bonusCashCounter = this.f31866l.getBonusCashCounter();
                return "MfCashier - balanceExInfo.bonusCashCounter:    " + bonusCashCounter;
            }
        }

        public static final class e0 extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ RefillPlayMoneyResult f31867b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            e0(RefillPlayMoneyResult refillPlayMoneyResult) {
                super();
                this.f31867b = refillPlayMoneyResult;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.s(this.f31867b);
            }
        }

        static final class f extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final f f31868l = new f();

            f() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                int ispFreeBetsCounter = z.f31853c.o().getIspFreeBetsCounter();
                return "MfCashier - balanceExInfo.ispFreeBetsCounter:  " + ispFreeBetsCounter;
            }
        }

        public static final class f0 extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f31869b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ VectorLimitInfo f31870c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            f0(long j10, VectorLimitInfo vectorLimitInfo) {
                super();
                this.f31869b = j10;
                this.f31870c = vectorLimitInfo;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.t(this.f31869b, this.f31870c);
            }
        }

        public static final class g extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ BalanceInfoEx f31871b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            g(BalanceInfoEx balanceInfoEx) {
                super();
                this.f31871b = balanceInfoEx;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.c(this.f31871b);
            }
        }

        public static final class g0 extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Error f31872b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            g0(Error error) {
                super();
                this.f31872b = error;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.u(this.f31872b);
            }
        }

        static final class h extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ BalanceInfo f31873l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            h(BalanceInfo balanceInfo) {
                super(0);
                this.f31873l = balanceInfo;
            }

            @NotNull
            public final String invoke() {
                CharSequence h10 = f1.h(this.f31873l, true, (Set) null, (Set) null, 0, 28, (Object) null);
                return "MfCashier - onBalanceUpdate (REAL) : " + h10;
            }
        }

        public static final class h0 extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f31874b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ VectorLimitInfoUpdateReply f31875c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            h0(long j10, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply) {
                super();
                this.f31874b = j10;
                this.f31875c = vectorLimitInfoUpdateReply;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.v(this.f31874b, this.f31875c);
            }
        }

        static final class i extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ BalanceInfo f31876l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            i(BalanceInfo balanceInfo) {
                super(0);
                this.f31876l = balanceInfo;
            }

            @NotNull
            public final String invoke() {
                CharSequence h10 = f1.h(this.f31876l, false, (Set) null, (Set) null, 0, 28, (Object) null);
                return "MfCashier - onBalanceUpdate (PLAY) : " + h10;
            }
        }

        public static final class i0 extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Error f31877b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            i0(Error error) {
                super();
                this.f31877b = error;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.w(this.f31877b);
            }
        }

        static final class j extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ BalanceInfo f31878l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            j(BalanceInfo balanceInfo) {
                super(0);
                this.f31878l = balanceInfo;
            }

            @NotNull
            public final String invoke() {
                CharSequence h10 = f1.h(this.f31878l, false, (Set) null, (Set) null, 0, 28, (Object) null);
                return "MfCashier - onBalanceUpdate (FPP) : " + h10;
            }
        }

        public static final class k extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ BalanceInfoEx f31879b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            k(BalanceInfoEx balanceInfoEx) {
                super();
                this.f31879b = balanceInfoEx;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.d(this.f31879b);
            }
        }

        static final class l extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Error f31880l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            l(Error error) {
                super(0);
                this.f31880l = error;
            }

            @NotNull
            public final String invoke() {
                String message = this.f31880l.getMessage();
                return "MfCashier - onBalanceUpdatedError  : " + message;
            }
        }

        public static final class m extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Error f31881b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            m(Error error) {
                super();
                this.f31881b = error;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.e(this.f31881b);
            }
        }

        public static final class n extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ boolean f31882b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            n(boolean z10) {
                super();
                this.f31882b = z10;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.f(this.f31882b);
            }
        }

        public static final class o extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f31883b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f31884c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ String f31885d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            o(int i10, String str, String str2) {
                super();
                this.f31883b = i10;
                this.f31884c = str;
                this.f31885d = str2;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.g(this.f31883b, this.f31884c, this.f31885d);
            }
        }

        public static final class p extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f31886b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f31887c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ String f31888d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            p(int i10, String str, String str2) {
                super();
                this.f31886b = i10;
                this.f31887c = str;
                this.f31888d = str2;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.h(this.f31886b, this.f31887c, this.f31888d);
            }
        }

        public static final class q extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Error f31889b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            q(Error error) {
                super();
                this.f31889b = error;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.i(this.f31889b);
            }
        }

        public static final class r extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ boolean f31890b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            r(boolean z10) {
                super();
                this.f31890b = z10;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.j(this.f31890b);
            }
        }

        public static final class s extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f31891b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f31892c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ String f31893d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            s(int i10, String str, String str2) {
                super();
                this.f31891b = i10;
                this.f31892c = str;
                this.f31893d = str2;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.k(this.f31891b, this.f31892c, this.f31893d);
            }
        }

        public static final class t extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f31894b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f31895c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            t(String str, String str2) {
                super();
                this.f31894b = str;
                this.f31895c = str2;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.l(this.f31894b, this.f31895c);
            }
        }

        public static final class u extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f31896b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f31897c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ String f31898d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            u(int i10, String str, String str2) {
                super();
                this.f31896b = i10;
                this.f31897c = str;
                this.f31898d = str2;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.m(this.f31896b, this.f31897c, this.f31898d);
            }
        }

        public static final class v extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Error f31899b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            v(Error error) {
                super();
                this.f31899b = error;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.n(this.f31899b);
            }
        }

        public static final class w extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ boolean f31900b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            w(boolean z10) {
                super();
                this.f31900b = z10;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.o(this.f31900b);
            }
        }

        public static final class x extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ BigInteger f31901b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f31902c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ String f31903d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            x(BigInteger bigInteger, String str, String str2) {
                super();
                this.f31901b = bigInteger;
                this.f31902c = str;
                this.f31903d = str2;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.p(this.f31901b, this.f31902c, this.f31903d);
            }
        }

        public static final class y extends i3<MfCashierServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ BigInteger f31904b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ String f31905c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ String f31906d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            y(BigInteger bigInteger, String str, String str2) {
                super();
                this.f31904b = bigInteger;
                this.f31905c = str;
                this.f31906d = str2;
            }

            /* renamed from: b */
            public void a(@NotNull MfCashierServiceDelegate mfCashierServiceDelegate) {
                mfCashierServiceDelegate.q(this.f31904b, this.f31905c, this.f31906d);
            }
        }

        /* renamed from: com.pokerstars.mf.z$a$z  reason: collision with other inner class name */
        static final class C0491z extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ boolean f31907l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0491z(boolean z10) {
                super(0);
                this.f31907l = z10;
            }

            @NotNull
            public final String invoke() {
                String p10 = a3.p(Boolean.valueOf(this.f31907l));
                return "MfCashier - changed : MfCashier - changed : " + p10;
            }
        }

        a() {
        }

        /* access modifiers changed from: private */
        public static final void c(BalanceInfoEx balanceInfoEx) {
            z.f31853c.b(new k(balanceInfoEx));
        }

        /* access modifiers changed from: private */
        public static final void d(RefillPlayMoneyInfo refillPlayMoneyInfo) {
            z.f31853c.b(new c0(refillPlayMoneyInfo));
        }

        public void onBalanceExUpdated(long j10, @NotNull BalanceInfoEx balanceInfoEx) {
            z zVar = z.f31853c;
            BalanceInfoEx o10 = zVar.o();
            a3 a3Var = a3.f30956a;
            a3.J(a3Var, this, (f) null, (e) null, (f[]) null, C0490a.f31858l, 7, (Object) null);
            a3.J(a3Var, this, (f) null, (e) null, (f[]) null, b.f31860l, 7, (Object) null);
            a3.J(a3Var, this, (f) null, (e) null, (f[]) null, c.f31862l, 7, (Object) null);
            a3.J(a3Var, this, (f) null, (e) null, (f[]) null, d.f31864l, 7, (Object) null);
            a3.J(a3Var, this, (f) null, (e) null, (f[]) null, new e(balanceInfoEx), 7, (Object) null);
            a3.J(a3Var, this, (f) null, (e) null, (f[]) null, f.f31868l, 7, (Object) null);
            onBalanceUpdated(0, o10);
            if (zVar.i(o10, balanceInfoEx)) {
                o10.setPlayMoneyAllocated(balanceInfoEx.getPlayMoneyAllocated());
                o10.setRealMoneyAllocated(balanceInfoEx.getRealMoneyAllocated());
                o10.setFreeSpinsTotal(balanceInfoEx.getFreeSpinsTotal());
                o10.setInstantBonusTotal(balanceInfoEx.getInstantBonusTotal());
                o10.setInstantBonusCounter(balanceInfoEx.getInstantBonusCounter());
                o10.setPrizeGamesTotal(balanceInfoEx.getPrizeGamesTotal());
                o10.setFreeBetsTotal(balanceInfoEx.getFreeBetsTotal());
                o10.setBonusCashCounter(balanceInfoEx.getBonusCashCounter());
                o10.setIspFreeBetsCounter(balanceInfoEx.getIspFreeBetsCounter());
                MfLobbyService.n1().P();
                zVar.b(new g(o10));
                MfRAMService.R1().U0();
            }
        }

        public void onBalanceUpdated(long j10, @NotNull BalanceInfo balanceInfo) {
            z.f31857g = true;
            z zVar = z.f31853c;
            BalanceInfoEx o10 = zVar.o();
            if (zVar.h(o10, balanceInfo)) {
                if (o10.getRealMoneyBalance() != balanceInfo.getRealMoneyBalance()) {
                    a3.v(a3.f30956a, this, (f) null, (e) null, (f[]) null, new h(balanceInfo), 7, (Object) null);
                } else if (o10.getPlayMoneyBalance() != balanceInfo.getPlayMoneyBalance()) {
                    a3.v(a3.f30956a, this, (f) null, (e) null, (f[]) null, new i(balanceInfo), 7, (Object) null);
                } else if (o10.getFppBalance() != balanceInfo.getFppBalance()) {
                    a3.v(a3.f30956a, this, (f) null, (e) null, (f[]) null, new j(balanceInfo), 7, (Object) null);
                }
                o10.setDefaultCurrency(balanceInfo.getDefaultCurrency());
                o10.setFppBalance(balanceInfo.getFppBalance());
                o10.setPlayMoneyBalance(balanceInfo.getPlayMoneyBalance());
                o10.setRealMoneyBalance(balanceInfo.getRealMoneyBalance());
                MfLobbyService.n1().Q(new y(o10));
            }
        }

        public void onBalanceUpdatedError(@NotNull Error error) {
            a3.J(a3.f30956a, this, (f) null, (e) null, (f[]) null, new l(error), 7, (Object) null);
            super.onBalanceUpdatedError(error);
        }

        public void onFreeSpinsAcceptError(@NotNull Error error) {
            z.f31853c.b(new m(error));
        }

        public void onFreeSpinsAccepted(long j10, boolean z10) {
            MfLobbyService.n1().P();
            z.f31853c.b(new n(z10));
        }

        public void onFreeSpinsAwarded(int i10, @NotNull String str, @NotNull String str2) {
            MfLobbyService.n1().P();
            z.f31853c.b(new o(i10, str, str2));
        }

        public void onFreeSpinsExpiring(int i10, @NotNull String str, @NotNull String str2) {
            MfLobbyService.n1().P();
            z.f31853c.b(new p(i10, str, str2));
        }

        public void onInstantBonuseAcceptError(@NotNull Error error) {
            z.f31853c.b(new q(error));
        }

        public void onInstantBonuseAccepted(long j10, boolean z10) {
            MfLobbyService.n1().P();
            z.f31853c.b(new r(z10));
        }

        public void onInstantBonuseAwarded(int i10, @NotNull String str, @NotNull String str2) {
            MfLobbyService.n1().P();
            z.f31853c.b(new s(i10, str, str2));
        }

        public void onInstantBonuseCleared(@NotNull String str, @NotNull String str2) {
            MfLobbyService.n1().P();
            z.f31853c.b(new t(str, str2));
        }

        public void onInstantBonuseExpiring(int i10, @NotNull String str, @NotNull String str2) {
            MfLobbyService.n1().P();
            z.f31853c.b(new u(i10, str, str2));
        }

        public void onMiniGameTicketAcceptError(@NotNull Error error) {
            z.f31853c.b(new v(error));
        }

        public void onMiniGameTicketAccepted(long j10, boolean z10) {
            MfLobbyService.n1().P();
            z.f31853c.b(new w(z10));
        }

        public void onMiniGameTicketAwarded(@NotNull BigInteger bigInteger, long j10, long j11, boolean z10, @NotNull String str, @NotNull String str2, @NotNull String str3) {
            MfLobbyService.n1().P();
            z.f31853c.b(new x(bigInteger, str, str2));
        }

        public void onMiniGameTicketExpiring(@NotNull BigInteger bigInteger, @NotNull String str, @NotNull String str2) {
            MfLobbyService.n1().P();
            z.f31853c.b(new y(bigInteger, str, str2));
        }

        public void onRefillPlayMoneyError(@NotNull Error error) {
        }

        public void onRefillPlayMoneyInfoError(@NotNull Error error) {
        }

        public void onRefillPlayMoneyInfoUpdated(long j10, @NotNull RefillPlayMoneyInfo refillPlayMoneyInfo) {
            boolean z10;
            z zVar = z.f31853c;
            RefillPlayMoneyResult z11 = zVar.z();
            boolean e10 = zVar.j(z11, refillPlayMoneyInfo);
            a3 a3Var = a3.f30956a;
            a3.v(a3Var, this, (f) null, (e) null, (f[]) null, new C0491z(e10), 7, (Object) null);
            if (refillPlayMoneyInfo.getCurrentAllowed() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            a0 a0Var = new a0(z10);
            a3 a3Var2 = a3Var;
            a3.v(a3Var2, this, (f) null, (e) null, (f[]) null, a0Var, 7, (Object) null);
            a3.v(a3Var2, this, (f) null, (e) null, (f[]) null, new b0(refillPlayMoneyInfo), 7, (Object) null);
            if (e10) {
                z11.setAllowedForPeriod(refillPlayMoneyInfo.getAllowedForPeriod());
                z11.setCurrentAllowed(refillPlayMoneyInfo.getCurrentAllowed());
                z11.setNextRefillTimeStamp(refillPlayMoneyInfo.getNextRefillTimeStamp());
                z11.setPeriodSec(refillPlayMoneyInfo.getPeriodSec());
                z11.setTargetRefillAmnt(refillPlayMoneyInfo.getTargetRefillAmnt());
                MfLobbyService.n1().Q(new x(z11));
            }
        }

        public void onRefillPlayMoneyUpdated(long j10, @NotNull RefillPlayMoneyResult refillPlayMoneyResult) {
            boolean z10;
            z zVar = z.f31853c;
            RefillPlayMoneyResult z11 = zVar.z();
            if (zVar.j(z11, refillPlayMoneyResult) || zVar.k(z11, refillPlayMoneyResult)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                z11.setAllowedForPeriod(refillPlayMoneyResult.getAllowedForPeriod());
                z11.setCurrentAllowed(refillPlayMoneyResult.getCurrentAllowed());
                z11.setNextRefillTimeStamp(refillPlayMoneyResult.getNextRefillTimeStamp());
                z11.setPeriodSec(refillPlayMoneyResult.getPeriodSec());
                z11.setTargetRefillAmnt(refillPlayMoneyResult.getTargetRefillAmnt());
                z11.setStatus(refillPlayMoneyResult.getStatus());
                z11.setUpdatedBalance(refillPlayMoneyResult.getUpdatedBalance());
            }
            MfAppHealthClient.f23736g.g(new d0(refillPlayMoneyResult));
            MfLobbyService.n1().P();
            zVar.b(new e0(refillPlayMoneyResult));
        }

        public void onRequestDepositLimits(long j10, VectorLimitInfo vectorLimitInfo) {
            z.f31853c.b(new f0(j10, vectorLimitInfo));
        }

        public void onRequestDepositLimitsError(@NotNull Error error) {
            z.f31853c.b(new g0(error));
        }

        public void onSetDepositLimits(long j10, VectorLimitInfoUpdateReply vectorLimitInfoUpdateReply) {
            z.f31853c.b(new h0(j10, vectorLimitInfoUpdateReply));
        }

        public void onSetDepositLimitsError(@NotNull Error error) {
            z.f31853c.b(new i0(error));
        }
    }

    static {
        z zVar = new z();
        f31853c = zVar;
        zVar.l();
        j.e(f31856f);
    }

    private z() {
    }

    private final boolean B() {
        if (!MfRAMService.R1().B3() || q.f39874p0.c().s0()) {
            return false;
        }
        return true;
    }

    public static final void D() {
        if (f31853c.B()) {
            Cashier.requestBalanceEx();
        }
    }

    public static final void E() {
        if (f31853c.B()) {
            Cashier.requestDepositLimits();
        }
    }

    public static final void H() {
        if (f31853c.B()) {
            Cashier.requestRefillPlayMoneyInfo();
        }
    }

    public static final void I(@NotNull PYRNetDepositLimitUserChoice pYRNetDepositLimitUserChoice) {
        Cashier.saveNetDepositLimitChoice(pYRNetDepositLimitUserChoice);
    }

    /* access modifiers changed from: private */
    public final boolean h(BalanceInfo balanceInfo, BalanceInfo balanceInfo2) {
        return (balanceInfo.getRealMoneyBalance() == balanceInfo2.getRealMoneyBalance() && balanceInfo.getPlayMoneyBalance() == balanceInfo2.getPlayMoneyBalance() && balanceInfo.getFppBalance() == balanceInfo2.getFppBalance() && Intrinsics.a(balanceInfo.getDefaultCurrency(), balanceInfo2.getDefaultCurrency())) ? false : true;
    }

    /* access modifiers changed from: private */
    public final boolean j(RefillPlayMoneyInfo refillPlayMoneyInfo, RefillPlayMoneyInfo refillPlayMoneyInfo2) {
        if (refillPlayMoneyInfo != null && refillPlayMoneyInfo2 != null && refillPlayMoneyInfo.getAllowedForPeriod() == refillPlayMoneyInfo2.getAllowedForPeriod() && refillPlayMoneyInfo.getCurrentAllowed() == refillPlayMoneyInfo2.getCurrentAllowed() && refillPlayMoneyInfo.getNextRefillTimeStamp() == refillPlayMoneyInfo2.getNextRefillTimeStamp() && refillPlayMoneyInfo.getPeriodSec() == refillPlayMoneyInfo2.getPeriodSec() && refillPlayMoneyInfo.getTargetRefillAmnt() == refillPlayMoneyInfo2.getTargetRefillAmnt()) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final boolean k(RefillPlayMoneyResult refillPlayMoneyResult, RefillPlayMoneyResult refillPlayMoneyResult2) {
        boolean j10 = j(refillPlayMoneyResult, refillPlayMoneyResult2);
        if (j10 || refillPlayMoneyResult == null || refillPlayMoneyResult2 == null) {
            return j10;
        }
        if (refillPlayMoneyResult.getStatus() == refillPlayMoneyResult2.getStatus() && refillPlayMoneyResult.getUpdatedBalance() == refillPlayMoneyResult2.getUpdatedBalance()) {
            return false;
        }
        return true;
    }

    private final void l() {
        f31856f = new a();
    }

    public final boolean A() {
        return f31857g;
    }

    @NotNull
    public final String C() {
        return (!MfRAMService.R1().B3() || f31854d.getPrizeGamesTotal() <= 0) ? "" : String.valueOf(f31854d.getPrizeGamesTotal());
    }

    public final void G() {
        if (B()) {
            Cashier.requestRefillPlayMoney();
        }
    }

    public final boolean i(@NotNull BalanceInfoEx balanceInfoEx, @NotNull BalanceInfoEx balanceInfoEx2) {
        boolean z10;
        boolean h10 = h(balanceInfoEx, balanceInfoEx2);
        if (balanceInfoEx.getPlayMoneyAllocated() == balanceInfoEx2.getPlayMoneyAllocated() && balanceInfoEx.getRealMoneyAllocated() == balanceInfoEx2.getRealMoneyAllocated() && balanceInfoEx.getInstantBonusTotal() == balanceInfoEx2.getInstantBonusTotal() && balanceInfoEx.getInstantBonusCounter() == balanceInfoEx2.getInstantBonusCounter() && balanceInfoEx.getBonusCashCounter() == balanceInfoEx2.getBonusCashCounter() && balanceInfoEx.getFreeSpinsTotal() == balanceInfoEx2.getFreeSpinsTotal() && balanceInfoEx.getPrizeGamesTotal() == balanceInfoEx2.getPrizeGamesTotal() && balanceInfoEx.getFreeBetsTotal() == balanceInfoEx2.getFreeBetsTotal()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (h10 || z10) {
            return true;
        }
        return false;
    }

    public final void m() {
        f31857g = false;
        f31854d = new BalanceInfoEx();
        f31855e = new RefillPlayMoneyResult();
    }

    @NotNull
    public final String n() {
        if (!MfRAMService.R1().B3() || f31854d.getFreeBetsTotal() <= 0) {
            return "";
        }
        return f1.l((long) f31854d.getFreeBetsTotal(), e1.Companion.a(f31854d.getDefaultCurrency()), 1, 0, (q) null, false, 48, (Object) null);
    }

    @NotNull
    public final BalanceInfoEx o() {
        return f31854d;
    }

    @NotNull
    public final String p() {
        return MfRAMService.R1().B3() ? String.valueOf(f31854d.getInstantBonusCounter()) : "";
    }

    @NotNull
    public final e1 q() {
        if (MfRAMService.R1().B3()) {
            return e1.Companion.a(p1.C(f31854d.getDefaultCurrency()).toUpperCase(Locale.ROOT));
        }
        return e1.PLAY;
    }

    @NotNull
    public final String r() {
        return MfRAMService.R1().B3() ? f1.l(f31854d.getFppBalance(), e1.FPP, 1, 0, (q) null, false, 48, (Object) null) : "";
    }

    @NotNull
    public final String s() {
        return (!MfRAMService.R1().B3() || f31854d.getInstantBonusCounter() <= 0) ? "" : String.valueOf(f31854d.getInstantBonusCounter());
    }

    public final int t() {
        return f31854d.getFreeBetsTotal();
    }

    public final long u() {
        if (MfRAMService.R1().B3()) {
            return (long) f31854d.getFreeSpinsTotal();
        }
        return 0;
    }

    public final int v() {
        return f31854d.getInstantBonusCounter();
    }

    public final int w() {
        if (MfRAMService.R1().B3()) {
            return f31854d.getIspFreeBetsCounter();
        }
        return 0;
    }

    public final int x() {
        return f31854d.getPrizeGamesTotal();
    }

    public final int y() {
        if (MfRAMService.R1().B3()) {
            return f31854d.getBonusCashCounter();
        }
        return 0;
    }

    @NotNull
    public final RefillPlayMoneyResult z() {
        return f31855e;
    }
}
