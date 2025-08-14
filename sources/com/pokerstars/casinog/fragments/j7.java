package com.pokerstars.casinog.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.c;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfPokerDelegate;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.api.utils.SharingUtilsKt;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.Engine;
import com.pokerstars.mppoker.GameManager;
import com.pokerstars.mppoker.PKRMessageActionType;
import com.pokerstars.mppoker.PKRTableBuyInType;
import com.pokerstars.mpsrv.Configuration;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import ld.m1;
import ld.o1;
import ld.s1;
import ln.c1;
import ln.i;
import ln.k2;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;
import vf.p0;
import vf.q;
import we.w1;

public final class j7 extends b8 {
    @NotNull
    public static final a Y = new a((DefaultConstructorMarker) null);
    @NotNull
    private static final int[] Z = {m1.ingameDialogBtn1, m1.ingameDialogBtn2, m1.ingameDialogBtn3};
    @NotNull

    /* renamed from: a0  reason: collision with root package name */
    private static final int[] f24171a0;
    @NotNull

    /* renamed from: f0  reason: collision with root package name */
    private static final int[] f24172f0;
    private View I;
    private String K;
    private MfPokerDelegate L;
    private boolean O;
    private String P;
    /* access modifiers changed from: private */
    public b Q;
    @NotNull
    private final d R = new d(this);
    private a.b S;
    private a.C0344a T;
    private boolean X;

    public static final class a {

        /* renamed from: com.pokerstars.casinog.fragments.j7$a$a  reason: collision with other inner class name */
        private interface C0344a {
            @NotNull
            CharSequence a(long j10);
        }

        private static final class b extends CountDownTimer {

            /* renamed from: a  reason: collision with root package name */
            private TextView f24173a;

            /* renamed from: b  reason: collision with root package name */
            private long f24174b;

            /* renamed from: c  reason: collision with root package name */
            private C0344a f24175c;
            @NotNull

            /* renamed from: d  reason: collision with root package name */
            private final WeakReference<Fragment> f24176d;

            /* JADX WARNING: Illegal instructions before constructor call */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public b(@org.jetbrains.annotations.NotNull androidx.fragment.app.Fragment r5, android.widget.TextView r6, long r7, com.pokerstars.casinog.fragments.j7.a.C0344a r9, boolean r10) {
                /*
                    r4 = this;
                    if (r10 != 0) goto L_0x0009
                    com.pokerstars.casinog.fragments.j7$a r10 = com.pokerstars.casinog.fragments.j7.Y
                    long r0 = r10.d(r7)
                    goto L_0x000f
                L_0x0009:
                    com.pokerstars.casinog.fragments.j7$a r10 = com.pokerstars.casinog.fragments.j7.Y
                    long r0 = r10.c(r7)
                L_0x000f:
                    r2 = 1000(0x3e8, double:4.94E-321)
                    r4.<init>(r0, r2)
                    r4.f24173a = r6
                    r4.f24174b = r7
                    r4.f24175c = r9
                    java.lang.ref.WeakReference r6 = new java.lang.ref.WeakReference
                    r6.<init>(r5)
                    r4.f24176d = r6
                    r5 = 0
                    r4.onTick(r5)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.j7.a.b.<init>(androidx.fragment.app.Fragment, android.widget.TextView, long, com.pokerstars.casinog.fragments.j7$a$a, boolean):void");
            }

            public void onFinish() {
                this.f24173a = null;
                this.f24175c = null;
                Fragment fragment = this.f24176d.get();
                if (fragment != null) {
                    g3.f(fragment, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
                }
            }

            public void onTick(long j10) {
                TextView textView = this.f24173a;
                if (textView != null) {
                    C0344a aVar = this.f24175c;
                    textView.setText(aVar != null ? aVar.a(this.f24174b) : null);
                }
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final long c(long j10) {
            return j10 * 1000;
        }

        /* access modifiers changed from: private */
        public final long d(long j10) {
            return (j10 - Configuration.getServerTime()) * 1000;
        }
    }

    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f24177a;

        /* renamed from: b  reason: collision with root package name */
        private final List<MessageBoxFragment.AlertScreenButton> f24178b;

        /* renamed from: c  reason: collision with root package name */
        private final Runnable f24179c;

        /* renamed from: d  reason: collision with root package name */
        private final int f24180d;

        /* renamed from: e  reason: collision with root package name */
        private final List<GameManager.MessageAction> f24181e;

        /* renamed from: f  reason: collision with root package name */
        private final long f24182f;

        /* renamed from: g  reason: collision with root package name */
        private final PKRTableBuyInType f24183g;

        /* renamed from: h  reason: collision with root package name */
        private String f24184h;

        /* renamed from: i  reason: collision with root package name */
        private String f24185i;

        public b(List<String> list, List<? extends MessageBoxFragment.AlertScreenButton> list2, Runnable runnable, int i10, List<? extends GameManager.MessageAction> list3, long j10, PKRTableBuyInType pKRTableBuyInType, String str, String str2) {
            this.f24177a = list;
            this.f24178b = list2;
            this.f24179c = runnable;
            this.f24180d = i10;
            this.f24181e = list3;
            this.f24182f = j10;
            this.f24183g = pKRTableBuyInType;
            this.f24184h = str;
            this.f24185i = str2;
        }

        public final List<MessageBoxFragment.AlertScreenButton> a() {
            return this.f24178b;
        }

        public final long b() {
            return this.f24182f;
        }

        public final String c() {
            return this.f24184h;
        }

        public final String d() {
            return this.f24185i;
        }

        public final List<GameManager.MessageAction> e() {
            return this.f24181e;
        }

        public final Runnable f() {
            return this.f24179c;
        }

        public final PKRTableBuyInType g() {
            return this.f24183g;
        }

        public final int h() {
            return this.f24180d;
        }

        public final List<String> i() {
            return this.f24177a;
        }
    }

    public static final class c extends MfPokerDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j7 f24186a;

        c(j7 j7Var) {
            this.f24186a = j7Var;
        }

        public void g() {
            this.f24186a.u1();
        }

        public void w(long j10, GameManager.Message message) {
            b R0;
            GameManager.Message message2 = message;
            if (message2 != null) {
                if (Intrinsics.a(this.f24186a.getUniqueCustomFragmentTag(), p0.d(j10, message.getMessageId())) && (R0 = this.f24186a.c1()) != null) {
                    j7 j7Var = this.f24186a;
                    ArrayList<String> g10 = p0.f40305a.g(message2);
                    Pair<ArrayList<MessageBoxFragment.AlertScreenButton>, ArrayList<GameManager.MessageAction>> e10 = p0.e(j10, message);
                    Runnable f10 = R0.f();
                    int h10 = R0.h();
                    long expiresAt = message.getExpiresAt();
                    PKRTableBuyInType g11 = R0.g();
                    String c10 = R0.c();
                    String d10 = R0.d();
                    b bVar = r5;
                    b bVar2 = new b(g10, e10.c(), f10, h10, e10.d(), expiresAt, g11, c10, d10);
                    g3.T(j7Var, bVar);
                    j7Var.Q = bVar;
                    j7Var.r1();
                }
            }
        }
    }

    public static final class d extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j7 f24187a;

        d(j7 j7Var) {
            this.f24187a = j7Var;
        }

        public void J() {
            this.f24187a.Y0();
        }
    }

    static final class e extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ URLSpan f24188l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ List<MessageBoxFragment.AlertScreenButton> f24189m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ j7 f24190n;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(URLSpan uRLSpan, List<? extends MessageBoxFragment.AlertScreenButton> list, j7 j7Var) {
            super(0);
            this.f24188l = uRLSpan;
            this.f24189m = list;
            this.f24190n = j7Var;
        }

        public final void invoke() {
            MessageBoxFragment.AlertScreenButton alertScreenButton;
            Runnable action;
            Engine.handlePokerURL(this.f24188l.getURL());
            List<MessageBoxFragment.AlertScreenButton> list = this.f24189m;
            if (!(list == null || (alertScreenButton = list.get(0)) == null || (action = alertScreenButton.getAction()) == null)) {
                action.run();
            }
            this.f24190n.dismissAllowingStateLoss();
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.casinog.fragments.MfInGameDialogFragment$shareTournamentMonetaryPrize$1", f = "MfInGameDialogFragment.kt", l = {196}, m = "invokeSuspend")
    static final class f extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f24191q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ j7 f24192r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ View f24193s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ String f24194t;

        @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.casinog.fragments.MfInGameDialogFragment$shareTournamentMonetaryPrize$1$2", f = "MfInGameDialogFragment.kt", l = {}, m = "invokeSuspend")
        static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f24195q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ j7 f24196r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ String f24197s;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(j7 j7Var, String str, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f24196r = j7Var;
                this.f24197s = str;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new a(this.f24196r, this.f24197s, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Context applicationContext;
                File cacheDir;
                Object unused = d.f();
                if (this.f24195q == 0) {
                    u.b(obj);
                    s activity = this.f24196r.getActivity();
                    if (!(activity == null || (applicationContext = activity.getApplicationContext()) == null || (cacheDir = applicationContext.getCacheDir()) == null)) {
                        j7 j7Var = this.f24196r;
                        String str = this.f24197s;
                        s activity2 = j7Var.getActivity();
                        if (activity2 != null) {
                            SharingUtilsKt.shareImageWithText(activity2, j7Var.requireContext(), cacheDir, "TournamentResults.png", str);
                        }
                    }
                    return Unit.f39065a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(j7 j7Var, View view, String str, kotlin.coroutines.d<? super f> dVar) {
            super(2, dVar);
            this.f24192r = j7Var;
            this.f24193s = view;
            this.f24194t = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new f(this.f24192r, this.f24193s, this.f24194t, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((f) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Context applicationContext;
            File cacheDir;
            Object f10 = d.f();
            int i10 = this.f24191q;
            if (i10 == 0) {
                u.b(obj);
                s activity = this.f24192r.getActivity();
                if (!(activity == null || (applicationContext = activity.getApplicationContext()) == null || (cacheDir = applicationContext.getCacheDir()) == null)) {
                    we.p0.a(this.f24193s, cacheDir, "TournamentResults.png");
                }
                k2 c10 = c1.c();
                a aVar = new a(this.f24192r, this.f24194t, (kotlin.coroutines.d<? super a>) null);
                this.f24191q = 1;
                if (i.g(c10, aVar, this) == f10) {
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

    public static final class g implements a.C0344a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PKRTableBuyInType f24198a;

        g(PKRTableBuyInType pKRTableBuyInType) {
            this.f24198a = pKRTableBuyInType;
        }

        @NotNull
        public CharSequence a(long j10) {
            String r10 = z2.r("TXTMOB_Play_again_inX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            String O = w1.O(q.f40310c.C(this.f24198a));
            return r10 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + O;
        }
    }

    public static final class h implements a.C0344a {
        h() {
        }

        @NotNull
        public CharSequence a(long j10) {
            return w1.B(j10);
        }
    }

    static {
        int i10 = m1.ingameDialogText1;
        int i11 = m1.ingameDialogText2;
        int i12 = m1.ingameDialogText3;
        f24171a0 = new int[]{i10, i11, i12};
        f24172f0 = new int[]{i10, m1.ingameDialogTextLex, i11, i12};
    }

    private final void V0() {
        a.b bVar = this.S;
        if (bVar != null) {
            bVar.cancel();
            this.S = null;
            this.T = null;
        }
    }

    private final void W0() {
        this.L = new c(this);
    }

    private final String X0(String str) {
        String str2;
        String str3;
        String str4 = str;
        StringBuilder sb2 = new StringBuilder();
        Regex regex = new Regex("<flutter:tourn-win-pos>(.+?)</flutter:tourn-win-pos>");
        Regex regex2 = new Regex("<flutter:tourn-win-amount>(.+?)</flutter:tourn-win-amount>");
        String Z0 = Z0(str4, regex);
        String str5 = "";
        if (Z0 == null) {
            str2 = str5;
        } else {
            str2 = Z0;
        }
        String Z02 = Z0(str4, regex2);
        if (Z02 != null) {
            str5 = Z02;
        }
        String D1 = MfLobbyService.n1().D1(tf.q.f39874p0.c().o());
        String a12 = a1(str);
        if (a12 == null) {
            a12 = SessionDescription.SUPPORTED_SDP_VERSION;
        }
        String r10 = z2.r("TXTCLI_I_finished_N0_of_N1_and_won_N2_ELL_1", str2, a12, str5, (String) null, (String) null, 48, (Object) null);
        if (Intrinsics.a(str5, "<flutter:tourn-win-ticket>")) {
            r10 = r.L(r10, "<flutter:tourn-win-ticket>", "🎟️", false, 4, (Object) null);
        }
        sb2.append(r10);
        sb2.append("\n");
        if (D1 != null) {
            str3 = z2.r("TXTMOB_Download_XXBrandXX_at_N0", D1, (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        } else {
            str3 = null;
        }
        sb2.append(str3);
        return sb2.toString();
    }

    /* access modifiers changed from: private */
    public final void Y0() {
        if (isResumed()) {
            dismiss();
        } else {
            this.X = true;
        }
    }

    private final String Z0(String str, Regex regex) {
        List<String> b10;
        MatchResult c10 = Regex.c(regex, str, 0, 2, (Object) null);
        if (c10 == null || (b10 = c10.b()) == null) {
            return null;
        }
        return b10.get(1);
    }

    private final String a1(String str) {
        String str2 = (String) s.t0(str).get(0);
        int l02 = s.l0(str, "</flutter:tourn-win-pos>", 0, false, 6, (Object) null);
        if (l02 <= 0) {
            return null;
        }
        List<String> i10 = new Regex("\\s").i(str2.substring(l02 + 24), 0);
        if (i10.size() > 2) {
            return i10.get(2);
        }
        return null;
    }

    private final String b1(String str) {
        return r.J(r.J(r.J(r.J(r.J(r.J(r.J(r.J(r.J(r.J(r.J(r.J(r.J(r.J(r.J(r.J(r.J(r.J(r.J(r.J(str, "<flutter:tourn-win-pos>", "<big><big><b>", true), "</flutter:tourn-win-pos>", "</b></big></big>", true), "<flutter:tourn-win-amount>", "<big><b>", true), "</flutter:tourn-win-amount>", "</b></big>", true), "\n", "<br>", true), "<flutter:tourn-win-ticket>", "🎟️", true), "<flutter:phase-tourn-stack-caption>", "<big><b>", true), "</flutter:phase-tourn-stack-caption>", "</b></big>", true), "<flutter:phase-tourn-stack>", "<big><big><b>", true), "</flutter:phase-tourn-stack>", "</b></big></big>", true), "<flutter:phase-win-amount-caption>", "<b>", true), "</flutter:phase-win-amount-caption>", "</b>", true), "<flutter:phase-win-amount>", "<b>", true), "</flutter:phase-win-amount>", "</b>", true), "<flutter:tourn-phase-date-caption>", "<b>", true), "</flutter:tourn-phase-date-caption>", "</b>", true), "<flutter:tourn-phase-date>", "<b>", true), "</flutter:tourn-phase-date>", "</b>", true), "<flutter:phase-of-tourn-finish>", "<b>", true), "</flutter:phase-of-tourn-finish>", "</b>", true);
    }

    /* access modifiers changed from: private */
    public final b c1() {
        Object q10 = g3.q(this);
        if (q10 != null) {
            return (b) q10;
        }
        return this.Q;
    }

    private final JsonObject d1(Integer num) {
        String str;
        if (h1(num)) {
            str = "pkr-game-dialog-tourn-style";
        } else if (num != null && num.intValue() == 2) {
            str = "pkr-game-dialog-win-style";
        } else {
            str = "pkr-game-dialog-default-style";
        }
        return com.pokerstars.mf.w1.L(y7.e().h(str));
    }

    private final String e1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("ARG_UNIQUE_DIALOG_ID");
        }
        return null;
    }

    public static /* synthetic */ j7 g1(j7 j7Var, List list, List list2, String str, int i10, Runnable runnable, List list3, long j10, PKRTableBuyInType pKRTableBuyInType, String str2, String str3, int i11, Object obj) {
        int i12 = i11;
        return j7Var.f1(list, list2, str, i10, (i12 & 16) != 0 ? null : runnable, (i12 & 32) != 0 ? null : list3, j10, pKRTableBuyInType, (i12 & 256) != 0 ? null : str2, (i12 & 512) != 0 ? null : str3);
    }

    private final boolean h1(Integer num) {
        return (num != null && num.intValue() == 3) || (num != null && num.intValue() == 4);
    }

    /* access modifiers changed from: private */
    public static final void i1(Runnable runnable, j7 j7Var, DialogInterface dialogInterface, int i10) {
        if (runnable != null) {
            runnable.run();
        }
        j7Var.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void j1(j7 j7Var, Runnable runnable, View view) {
        j7Var.dismiss();
        if (runnable != null) {
            runnable.run();
        }
    }

    private final void k1(View view, Integer num, int[] iArr, List<String> list, List<? extends MessageBoxFragment.AlertScreenButton> list2, boolean z10, String str) {
        l1(num, view, str, true);
        View findViewById = view.findViewById(m1.btnClose);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        n1(view, iArr, list, list2, z10);
        ImageButton imageButton = (ImageButton) view.findViewById(m1.shareButton);
        if (imageButton != null) {
            imageButton.setVisibility(8);
        }
        for (int findViewById2 : Z) {
            Button button = (Button) view.findViewById(findViewById2);
            if (button != null) {
                button.setVisibility(8);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0015, code lost:
        if (r0 == true) goto L_0x0019;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void l1(java.lang.Integer r6, android.view.View r7, java.lang.String r8, boolean r9) {
        /*
            r5 = this;
            boolean r0 = r5.h1(r6)
            if (r0 == 0) goto L_0x0055
            java.lang.String r0 = r5.K
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0018
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0014
            r0 = 1
            goto L_0x0015
        L_0x0014:
            r0 = 0
        L_0x0015:
            if (r0 != r1) goto L_0x0018
            goto L_0x0019
        L_0x0018:
            r1 = 0
        L_0x0019:
            if (r1 == 0) goto L_0x001d
            if (r9 == 0) goto L_0x002a
        L_0x001d:
            int r0 = ld.m1.ingameDialogBgMid
            android.view.View r0 = r7.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            int r3 = ld.k1.bg_tournament
            we.o0.i(r0, r8, r3)
        L_0x002a:
            int r8 = ld.m1.ingameDialogBgGradient
            android.view.View r0 = r7.findViewById(r8)
            if (r0 != 0) goto L_0x0033
            goto L_0x0047
        L_0x0033:
            r3 = 4
            if (r6 != 0) goto L_0x0037
            goto L_0x003d
        L_0x0037:
            int r4 = r6.intValue()
            if (r4 == r3) goto L_0x0042
        L_0x003d:
            if (r1 == 0) goto L_0x0040
            goto L_0x0042
        L_0x0040:
            r3 = 0
            goto L_0x0044
        L_0x0042:
            r3 = 8
        L_0x0044:
            r0.setVisibility(r3)
        L_0x0047:
            if (r9 == 0) goto L_0x0055
            if (r1 == 0) goto L_0x0055
            android.view.View r8 = r7.findViewById(r8)
            if (r8 != 0) goto L_0x0052
            goto L_0x0055
        L_0x0052:
            r8.setVisibility(r2)
        L_0x0055:
            com.google.gson.JsonObject r6 = r5.d1(r6)
            com.pokerstars.casinog.views.d.K(r7, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.j7.l1(java.lang.Integer, android.view.View, java.lang.String, boolean):void");
    }

    static /* synthetic */ void m1(j7 j7Var, Integer num, View view, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        j7Var.l1(num, view, str, z10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0093 A[LOOP:1: B:36:0x0091->B:37:0x0093, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void n1(android.view.View r19, int[] r20, java.util.List<java.lang.String> r21, java.util.List<? extends com.pokerstars.mpbba.api.components.MessageBoxFragment.AlertScreenButton> r22, boolean r23) {
        /*
            r18 = this;
            r0 = r18
            r1 = r20
            r2 = r21
            r3 = 0
            if (r2 == 0) goto L_0x000e
            int r4 = r21.size()
            goto L_0x000f
        L_0x000e:
            r4 = 0
        L_0x000f:
            int r5 = r1.length
            r6 = 0
        L_0x0011:
            if (r6 >= r5) goto L_0x00f9
            r7 = r1[r6]
            r8 = r19
            android.view.View r7 = r8.findViewById(r7)
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x00e7
            r9 = 1
            if (r6 >= r4) goto L_0x003c
            if (r2 == 0) goto L_0x002b
            java.lang.Object r10 = r2.get(r6)
            java.lang.String r10 = (java.lang.String) r10
            goto L_0x002c
        L_0x002b:
            r10 = 0
        L_0x002c:
            if (r10 == 0) goto L_0x0037
            int r10 = r10.length()
            if (r10 != 0) goto L_0x0035
            goto L_0x0037
        L_0x0035:
            r10 = 0
            goto L_0x0038
        L_0x0037:
            r10 = 1
        L_0x0038:
            if (r10 != 0) goto L_0x003c
            r10 = 1
            goto L_0x003d
        L_0x003c:
            r10 = 0
        L_0x003d:
            if (r10 == 0) goto L_0x0041
            r11 = 0
            goto L_0x0043
        L_0x0041:
            r11 = 8
        L_0x0043:
            r7.setVisibility(r11)
            if (r10 == 0) goto L_0x00e7
            if (r2 == 0) goto L_0x00e7
            java.lang.Object r10 = r2.get(r6)
            java.lang.String r10 = (java.lang.String) r10
            if (r10 == 0) goto L_0x00e7
            kotlin.text.Regex r11 = new kotlin.text.Regex
            java.lang.String r12 = "<flutter:tourn-win-amount>(.+?)</flutter:tourn-win-amount>"
            r11.<init>((java.lang.String) r12)
            java.lang.String r11 = r0.Z0(r10, r11)
            if (r11 == 0) goto L_0x0060
            goto L_0x0061
        L_0x0060:
            r9 = 0
        L_0x0061:
            r0.O = r9
            if (r9 == 0) goto L_0x006b
            java.lang.String r9 = r0.X0(r10)
            r0.P = r9
        L_0x006b:
            java.lang.String r9 = r0.b1(r10)
            android.text.Spanned r9 = we.p1.n(r9)
            r7.setText(r9)
            android.text.method.MovementMethod r9 = android.text.method.LinkMovementMethod.getInstance()
            r7.setMovementMethod(r9)
            java.lang.CharSequence r9 = r7.getText()
            android.text.SpannableString r9 = (android.text.SpannableString) r9
            int r10 = r9.length()
            java.lang.Class<android.text.style.URLSpan> r11 = android.text.style.URLSpan.class
            java.lang.Object[] r10 = r9.getSpans(r3, r10, r11)
            android.text.style.URLSpan[] r10 = (android.text.style.URLSpan[]) r10
            int r11 = r10.length
            r12 = 0
        L_0x0091:
            if (r12 >= r11) goto L_0x00c4
            r13 = r10[r12]
            int r14 = r9.getSpanStart(r13)
            int r15 = r9.getSpanEnd(r13)
            r9.removeSpan(r13)
            we.m1 r3 = new we.m1
            java.lang.String r2 = r13.getURL()
            r16 = r4
            com.pokerstars.casinog.fragments.j7$e r4 = new com.pokerstars.casinog.fragments.j7$e
            r17 = r5
            r5 = r22
            r4.<init>(r13, r5, r0)
            java.lang.String r13 = "//tournament/"
            r3.<init>(r2, r13, r0, r4)
            r2 = 0
            r9.setSpan(r3, r14, r15, r2)
            int r12 = r12 + 1
            r2 = r21
            r4 = r16
            r5 = r17
            r3 = 0
            goto L_0x0091
        L_0x00c4:
            r16 = r4
            r17 = r5
            r2 = 0
            r5 = r22
            boolean r3 = we.g0.d()
            if (r3 == 0) goto L_0x00ee
            if (r23 == 0) goto L_0x00ee
            r3 = r1[r6]
            int r4 = ld.m1.ingameDialogText1
            if (r3 != r4) goto L_0x00ee
            androidx.fragment.app.s r3 = r18.requireActivity()
            int r4 = ld.j1.starsBlack
            int r3 = androidx.core.content.a.getColor(r3, r4)
            r7.setTextColor(r3)
            goto L_0x00ee
        L_0x00e7:
            r16 = r4
            r17 = r5
            r2 = 0
            r5 = r22
        L_0x00ee:
            int r6 = r6 + 1
            r2 = r21
            r4 = r16
            r5 = r17
            r3 = 0
            goto L_0x0011
        L_0x00f9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.j7.n1(android.view.View, int[], java.util.List, java.util.List, boolean):void");
    }

    private final void o1(TextView textView, long j10, a.C0344a aVar, boolean z10) {
        V0();
        this.T = aVar;
        a.b bVar = new a.b(this, textView, j10, aVar, z10);
        this.S = bVar;
        bVar.start();
    }

    static /* synthetic */ void p1(j7 j7Var, TextView textView, long j10, a.C0344a aVar, boolean z10, int i10, Object obj) {
        j7Var.o1(textView, j10, aVar, (i10 & 8) != 0 ? false : z10);
    }

    private final void q1(View view, String str) {
        y1 unused = k.d(n0.a(c1.b()), (CoroutineContext) null, (o0) null, new f(this, view, str, (kotlin.coroutines.d<? super f>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void r1() {
        List<GameManager.MessageAction> list;
        long j10;
        PKRTableBuyInType pKRTableBuyInType;
        Integer num;
        List<MessageBoxFragment.AlertScreenButton> list2;
        int i10;
        ArrayList arrayList;
        String str;
        boolean z10;
        int[] iArr;
        int i11;
        ImageButton imageButton;
        boolean z11;
        int i12;
        boolean z12;
        String str2;
        Runnable runnable;
        MessageBoxFragment.AlertScreenButton alertScreenButton;
        List<String> i13;
        View view = this.I;
        if (view != null) {
            b c12 = c1();
            if (c12 != null) {
                list = c12.e();
            } else {
                list = null;
            }
            b c13 = c1();
            if (c13 != null) {
                j10 = c13.b();
            } else {
                j10 = 0;
            }
            b c14 = c1();
            if (c14 != null) {
                pKRTableBuyInType = c14.g();
            } else {
                pKRTableBuyInType = null;
            }
            b c15 = c1();
            if (c15 != null) {
                num = Integer.valueOf(c15.h());
            } else {
                num = null;
            }
            b c16 = c1();
            if (c16 != null) {
                list2 = c16.a();
            } else {
                list2 = null;
            }
            if (list2 != null) {
                i10 = list2.size();
            } else {
                i10 = 0;
            }
            b c17 = c1();
            if (c17 == null || (i13 = c17.i()) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(i13);
            }
            int i14 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
            if (i14 > 0 && arrayList != null) {
                arrayList.add(arrayList.size(), z2.r("TXTMOB_Time_left_to_Re_enterX_N0", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            b c18 = c1();
            if (c18 != null) {
                str = c18.d();
            } else {
                str = null;
            }
            View inflate = requireActivity().getLayoutInflater().inflate(o1.fragment_tourn_finish_dialog, (ViewGroup) null);
            View findViewById = view.findViewById(m1.ingameDialogBg);
            if (findViewById == null || findViewById.getVisibility() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            View view2 = inflate;
            ArrayList arrayList2 = arrayList;
            int i15 = i10;
            m1(this, num, view, str, false, 8, (Object) null);
            if (num != null && num.intValue() == 4) {
                iArr = f24172f0;
            } else {
                iArr = f24171a0;
            }
            int[] iArr2 = iArr;
            n1(view, iArr2, arrayList2, list2, z10);
            if (arrayList2 == null || arrayList2.size() <= 0) {
                i11 = 0;
            } else {
                i11 = arrayList2.size() - 1;
            }
            TextView textView = (TextView) view.findViewById(iArr2[i11]);
            if (textView != null) {
                if (pKRTableBuyInType != null) {
                    o1(textView, q.f40310c.C(pKRTableBuyInType), new g(pKRTableBuyInType), true);
                } else if (i14 > 0) {
                    p1(this, textView, j10, new h(), false, 8, (Object) null);
                }
            }
            boolean h12 = h1(num);
            if (h12) {
                k1(view2, num, iArr2, arrayList2, list2, z10, str);
            }
            JsonObject d12 = d1(num);
            int length = Z.length;
            for (int i16 = 0; i16 < length; i16++) {
                if (i16 < i15) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                Button button = (Button) view.findViewById(Z[i16]);
                if (button != null) {
                    if (z11) {
                        i12 = 0;
                    } else {
                        i12 = 8;
                    }
                    button.setVisibility(i12);
                    if (z11) {
                        if (i16 == i15 - 1) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            str2 = "primaryButton";
                        } else {
                            str2 = "hollowButton";
                        }
                        com.pokerstars.casinog.views.d.h(button, com.pokerstars.mf.w1.L(d12.get(str2)));
                        if (h12) {
                            com.pokerstars.casinog.views.d.h(button, com.pokerstars.mf.w1.L(d12.get("tournFinishButton")));
                        }
                        if (list2 != null) {
                            button.setText(list2.get(i16).getText());
                        }
                        if (list2 == null || (alertScreenButton = list2.get(i16)) == null) {
                            runnable = null;
                        } else {
                            runnable = alertScreenButton.getAction();
                        }
                        if (!l1.i() && k1.POKER_RE_REGISTER.off() && list != null && i16 < list.size() && list.get(i16).getActionId() != PKRMessageActionType.PKRMA_Dismiss && list.get(i16).getActionId() != PKRMessageActionType.PKRMA_ForceClose) {
                            button.setEnabled(false);
                            if (!z12 && !h12) {
                                button.setAlpha(0.4f);
                            }
                        }
                        button.setOnClickListener(new h7(button, runnable, this));
                    }
                }
            }
            if (this.O && (imageButton = (ImageButton) view.findViewById(m1.shareButton)) != null) {
                com.pokerstars.casinog.views.d.h(imageButton, com.pokerstars.mf.w1.L(d12.get("shareButton")));
                imageButton.setVisibility(0);
                imageButton.setOnClickListener(new i7(this, view2));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void s1(Button button, Runnable runnable, j7 j7Var, View view) {
        button.setEnabled(false);
        if (runnable != null) {
            runnable.run();
        }
        j7Var.dismissAllowingStateLoss();
    }

    private final void setAlertScreenButton(c.a aVar, int i10, DialogInterface.OnClickListener onClickListener, String str) {
        if (i10 == 0) {
            aVar.setPositiveButton((CharSequence) str, onClickListener);
        } else if (i10 == 1) {
            aVar.setNegativeButton((CharSequence) str, onClickListener);
        } else if (i10 == 2) {
            aVar.setNeutralButton((CharSequence) str, onClickListener);
        } else {
            throw new IllegalArgumentException("Only 3 buttons are allowed for message box");
        }
    }

    /* access modifiers changed from: private */
    public static final void t1(j7 j7Var, View view, View view2) {
        String str = j7Var.P;
        if (str != null) {
            j7Var.q1(view, str);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000f, code lost:
        if (r0 == true) goto L_0x0013;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u1() {
        /*
            r5 = this;
            java.lang.String r0 = r5.K
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0012
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x000e
            r0 = 1
            goto L_0x000f
        L_0x000e:
            r0 = 0
        L_0x000f:
            if (r0 != r1) goto L_0x0012
            goto L_0x0013
        L_0x0012:
            r1 = 0
        L_0x0013:
            if (r1 == 0) goto L_0x0060
            android.view.View r0 = r5.I
            if (r0 == 0) goto L_0x0060
            int r1 = ld.m1.buyInMiniGameView
            android.view.View r0 = r0.findViewById(r1)
            if (r0 == 0) goto L_0x0060
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto L_0x0060
            com.pokerstars.mppoker.WebWidgetView r1 = new com.pokerstars.mppoker.WebWidgetView
            android.content.Context r3 = r5.getContext()
            java.lang.String r4 = r5.K
            r1.<init>((android.content.Context) r3, (java.lang.String) r4)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r0.addView(r1)
            r1.startSession()
            r0.setVisibility(r2)
            android.view.View r0 = r5.I
            r1 = 0
            if (r0 == 0) goto L_0x0047
            int r2 = ld.m1.ingameDialogBgRef
            android.view.View r0 = r0.findViewById(r2)
            goto L_0x0048
        L_0x0047:
            r0 = r1
        L_0x0048:
            r2 = 8
            if (r0 != 0) goto L_0x004d
            goto L_0x0050
        L_0x004d:
            r0.setVisibility(r2)
        L_0x0050:
            android.view.View r0 = r5.I
            if (r0 == 0) goto L_0x005a
            int r1 = ld.m1.ingameDialogBg
            android.view.View r1 = r0.findViewById(r1)
        L_0x005a:
            if (r1 != 0) goto L_0x005d
            goto L_0x0060
        L_0x005d:
            r1.setVisibility(r2)
        L_0x0060:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.j7.u1():void");
    }

    @NotNull
    public final j7 f1(@NotNull List<String> list, @NotNull List<? extends MessageBoxFragment.AlertScreenButton> list2, String str, int i10, Runnable runnable, List<? extends GameManager.MessageAction> list3, long j10, PKRTableBuyInType pKRTableBuyInType, String str2, String str3) {
        String str4 = str;
        if (str4 != null) {
            Bundle bundle = new Bundle();
            bundle.putString("ARG_UNIQUE_DIALOG_ID", str4);
            setArguments(bundle);
        }
        b bVar = new b(list, list2, runnable, i10, list3, j10, pKRTableBuyInType, str2, str3);
        g3.T(this, bVar);
        this.Q = bVar;
        return this;
    }

    @NotNull
    public String getStyleName() {
        return "@platform-screen-full-screen";
    }

    public String getUniqueCustomFragmentTag() {
        return e1();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(false);
    }

    @NotNull
    public Dialog onCreateDialog(Bundle bundle) {
        Integer num;
        c.a aVar;
        String str;
        Runnable runnable;
        Window window;
        int i10;
        List<MessageBoxFragment.AlertScreenButton> a10;
        List<String> i11;
        s requireActivity = requireActivity();
        b c12 = c1();
        String str2 = null;
        if (c12 != null) {
            num = Integer.valueOf(c12.h());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 0) {
            aVar = new c.a(requireActivity);
        } else {
            aVar = new c.a(requireActivity, s1.TransparentAlertDialog);
        }
        aVar.setCancelable(false);
        b c13 = c1();
        if (c13 != null) {
            str = c13.c();
        } else {
            str = null;
        }
        this.K = str;
        b c14 = c1();
        if (c14 != null) {
            runnable = c14.f();
        } else {
            runnable = null;
        }
        if (num != null && num.intValue() == 0) {
            b c15 = c1();
            if (!(c15 == null || (i11 = c15.i()) == null)) {
                str2 = i11.get(0);
            }
            aVar.setMessage((CharSequence) str2);
            b c16 = c1();
            if (!(c16 == null || (a10 = c16.a()) == null)) {
                int size = a10.size();
                for (int i12 = 0; i12 < size; i12++) {
                    setAlertScreenButton(aVar, i12, new f7(a10.get(i12).getAction(), this), a10.get(i12).getText());
                }
            }
        } else {
            if (h1(num)) {
                i10 = o1.fragment_tourn_finish_dialog;
            } else {
                i10 = o1.fragment_ingame_dialog;
            }
            View inflate = requireActivity.getLayoutInflater().inflate(i10, (ViewGroup) null);
            this.I = inflate;
            aVar.setView(inflate);
            View findViewById = inflate.findViewById(m1.btnClose);
            if (findViewById != null) {
                findViewById.setOnClickListener(new g7(this, runnable));
            }
            r1();
            u1();
        }
        androidx.appcompat.app.c create = aVar.create();
        create.requestWindowFeature(1);
        if ((num == null || num.intValue() != 0) && (window = create.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 17;
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        W0();
        return create;
    }

    public void onDestroy() {
        this.R.b();
        super.onDestroy();
    }

    public void onDestroyView() {
        V0();
        super.onDestroyView();
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        MfPokerDelegate mfPokerDelegate = this.L;
        if (mfPokerDelegate != null) {
            mfPokerDelegate.b();
        }
        this.L = null;
        super.onDismiss(dialogInterface);
    }

    public void onResume() {
        super.onResume();
        if (this.X) {
            dismiss();
        }
    }
}
