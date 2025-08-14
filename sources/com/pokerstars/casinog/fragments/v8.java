package com.pokerstars.casinog.fragments;

import android.animation.LayoutTransition;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.views.CircularTimeBar;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.c8;
import com.pokerstars.mf.d8;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.t9;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mppoker.TournamentProvider;
import com.pokerstars.mpsrv.Configuration;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import tf.q;
import vf.g0;
import vf.r0;
import we.w1;

public final class v8 extends Fragment implements t9 {
    @NotNull
    public static final a M0 = new a((DefaultConstructorMarker) null);
    private ViewGroup A0;
    private TextView B0;
    private LinearLayout C0;
    private TextView D0;
    private ViewGroup E0;
    private TextView F0;
    private TextView G0;
    private TextView H0;
    private TextView I;
    private d8 I0;
    private final long J0 = MfLobbyService.n1().m1();
    private View K;
    private long K0;
    private View L;
    private int L0;
    private TextView O;
    private TextView P;
    private TextView Q;
    private TextView R;
    private TextView S;
    private TextView T;
    private TextView X;
    private TextView Y;
    private View Z;

    /* renamed from: a0  reason: collision with root package name */
    private TextView f24625a0;

    /* renamed from: f0  reason: collision with root package name */
    private TextView f24626f0;

    /* renamed from: g0  reason: collision with root package name */
    private TextView f24627g0;

    /* renamed from: h0  reason: collision with root package name */
    private TextView f24628h0;

    /* renamed from: i0  reason: collision with root package name */
    private TextView f24629i0;

    /* renamed from: j0  reason: collision with root package name */
    private CircularTimeBar f24630j0;

    /* renamed from: k0  reason: collision with root package name */
    private TextView f24631k0;

    /* renamed from: l0  reason: collision with root package name */
    private TextView f24632l0;

    /* renamed from: m0  reason: collision with root package name */
    private TextView f24633m0;

    /* renamed from: n0  reason: collision with root package name */
    private TextView f24634n0;

    /* renamed from: o0  reason: collision with root package name */
    private ViewGroup f24635o0;

    /* renamed from: p0  reason: collision with root package name */
    private TextView f24636p0;

    /* renamed from: q0  reason: collision with root package name */
    private TextView f24637q0;

    /* renamed from: r0  reason: collision with root package name */
    private TextView f24638r0;

    /* renamed from: s0  reason: collision with root package name */
    private TextView f24639s0;

    /* renamed from: t0  reason: collision with root package name */
    private TextView f24640t0;

    /* renamed from: u0  reason: collision with root package name */
    private View f24641u0;

    /* renamed from: v0  reason: collision with root package name */
    private TextView f24642v0;

    /* renamed from: w0  reason: collision with root package name */
    private TextView f24643w0;

    /* renamed from: x0  reason: collision with root package name */
    private TextView f24644x0;

    /* renamed from: y0  reason: collision with root package name */
    private TextView f24645y0;

    /* renamed from: z0  reason: collision with root package name */
    private ConstraintLayout f24646z0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final v8 a() {
            v8 v8Var = new v8();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_TOURNAMENT_DESC", r0.l2());
            v8Var.setArguments(bundle);
            return v8Var;
        }
    }

    public static final class b extends d8 {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ v8 f24647b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(String str, v8 v8Var) {
            super(str);
            this.f24647b = v8Var;
        }

        public void c(long j10) {
            v8.C0(this.f24647b, false, 1, (Object) null);
        }

        public void d() {
            v8.C0(this.f24647b, false, 1, (Object) null);
        }

        public void e() {
            v8.C0(this.f24647b, false, 1, (Object) null);
        }

        public void f() {
            v8.C0(this.f24647b, false, 1, (Object) null);
        }

        public void k() {
            v8.C0(this.f24647b, false, 1, (Object) null);
        }

        public void l() {
            v8.C0(this.f24647b, false, 1, (Object) null);
        }
    }

    private final void A0() {
        this.I = null;
        this.K = null;
        this.L = null;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = null;
        this.S = null;
        this.T = null;
        this.X = null;
        this.Y = null;
        this.Z = null;
        this.f24625a0 = null;
        this.f24626f0 = null;
        this.f24627g0 = null;
        this.f24628h0 = null;
        this.f24629i0 = null;
        this.f24630j0 = null;
        this.f24631k0 = null;
        this.f24632l0 = null;
        this.f24633m0 = null;
        this.f24634n0 = null;
        this.f24635o0 = null;
        this.f24636p0 = null;
        this.f24637q0 = null;
        this.f24638r0 = null;
        this.f24639s0 = null;
        this.f24640t0 = null;
        this.f24641u0 = null;
        this.f24642v0 = null;
        this.f24643w0 = null;
        this.f24644x0 = null;
        this.f24645y0 = null;
        this.f24646z0 = null;
        this.A0 = null;
        this.B0 = null;
        this.C0 = null;
        this.D0 = null;
        this.E0 = null;
        this.F0 = null;
        this.G0 = null;
        this.H0 = null;
    }

    private final void B0(boolean z10) {
        CharSequence charSequence;
        boolean z11;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        TextView textView7;
        if (z10) {
            this.K0 = 0;
        }
        if (this.I0 != null && getView() != null && isResumed()) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.K0 >= this.J0) {
                r0 r0Var = r0.f40477a;
                TournamentProvider Y2 = r0Var.Y();
                if (Y2 != null) {
                    Y2.requestPlayerInfo();
                }
                this.K0 = currentTimeMillis;
                boolean z12 = r0Var.X2() && r0Var.f3();
                boolean K2 = r0Var.K2();
                e1 e1Var = e1.ALL;
                View view = this.K;
                int i10 = 8;
                if (view != null) {
                    view.setVisibility(z12 ? 0 : 8);
                }
                View view2 = this.L;
                if (view2 != null) {
                    view2.setVisibility(!z12 ? 0 : 8);
                }
                long U = r0Var.U();
                if (!z12) {
                    TextView textView8 = this.O;
                    if (textView8 != null) {
                        s0 s0Var = s0.f39155a;
                        textView8.setText(String.format("%d / %d", Arrays.copyOf(new Object[]{Long.valueOf(U), Long.valueOf(r0Var.b0())}, 2)));
                    }
                } else if (r0Var.P2()) {
                    TournamentProvider.PlayerInfo i12 = r0Var.i1();
                    long place = i12 != null ? i12.getPlace() : 0;
                    TextView textView9 = this.I;
                    if (textView9 != null) {
                        s0 s0Var2 = s0.f39155a;
                        textView9.setText(String.format("%d / %d", Arrays.copyOf(new Object[]{Long.valueOf(place), Long.valueOf(U)}, 2)));
                    }
                }
                boolean z13 = r0Var.N0() == r0Var.A0();
                TextView textView10 = this.Q;
                if (textView10 != null) {
                    textView10.setVisibility(z13 ? 8 : 0);
                }
                TextView textView11 = this.P;
                if (textView11 != null) {
                    textView11.setVisibility(z13 ? 0 : 8);
                }
                TextView textView12 = this.Q;
                if (textView12 != null) {
                    int visibility = textView12.getVisibility();
                    TextView textView13 = this.R;
                    if (textView13 != null) {
                        textView13.setVisibility(visibility);
                    }
                }
                TextView textView14 = this.P;
                if (textView14 != null) {
                    int visibility2 = textView14.getVisibility();
                    TextView textView15 = this.S;
                    if (textView15 != null) {
                        textView15.setVisibility(visibility2);
                    }
                }
                TextView textView16 = this.T;
                if (textView16 != null) {
                    if (z13) {
                        textView7 = textView16;
                    } else {
                        if (textView16 == null) {
                            textView7 = textView16;
                        } else {
                            textView7 = textView16;
                            textView7.setText(f1.l(r0Var.N0(), e1Var, 0, 0, (q) null, false, 56, (Object) null));
                        }
                        i10 = 0;
                    }
                    textView7.setVisibility(i10);
                }
                TextView textView17 = this.X;
                if (textView17 != null) {
                    textView17.setVisibility(z13 ? 8 : 0);
                }
                TextView textView18 = this.Y;
                if (textView18 != null) {
                    textView18.setText(f1.l(r0Var.A0(), e1Var, 0, 0, (q) null, false, 56, (Object) null));
                }
                boolean x02 = r0Var.x0();
                View view3 = this.Z;
                if (view3 != null) {
                    view3.setVisibility((x02 || K2) ? 0 : 8);
                }
                if (x02) {
                    if (z13 || (textView6 = this.X) == null) {
                        charSequence = "---";
                    } else {
                        charSequence = "---";
                        textView6.setText(f1.l(r0Var.O0(), e1Var, 0, 0, (q) null, false, 56, (Object) null));
                    }
                    TextView textView19 = this.f24625a0;
                    if (textView19 != null) {
                        textView19.setText(f1.l(r0Var.B0(), e1Var, 0, 0, (q) null, false, 56, (Object) null));
                    }
                } else {
                    charSequence = "---";
                    if (K2) {
                        if (!z13 && (textView5 = this.X) != null) {
                            textView5.setText(charSequence);
                        }
                        TextView textView20 = this.f24625a0;
                        if (textView20 != null) {
                            textView20.setText(charSequence);
                        }
                    }
                }
                boolean z14 = r0Var.v() > 0;
                int i11 = z14 ? 0 : 4;
                TextView textView21 = this.f24626f0;
                if (textView21 != null) {
                    textView21.setVisibility(i11);
                }
                TextView textView22 = this.f24627g0;
                if (textView22 != null) {
                    textView22.setVisibility(i11);
                }
                if (z14 && (textView4 = this.f24627g0) != null) {
                    textView4.setText(f1.l(r0Var.v(), e1Var, 0, 0, (q) null, false, 56, (Object) null));
                }
                boolean z15 = r0Var.w() > 0;
                int i13 = (z15 || K2) ? 0 : 4;
                TextView textView23 = this.f24629i0;
                if (textView23 != null) {
                    textView23.setVisibility(i13);
                }
                TextView textView24 = this.f24628h0;
                if (textView24 != null) {
                    textView24.setVisibility(i13);
                }
                if (z15) {
                    TextView textView25 = this.f24629i0;
                    if (textView25 != null) {
                        textView25.setText(f1.l(r0Var.w(), e1Var, 0, 0, (q) null, false, 56, (Object) null));
                    }
                } else if (K2 && (textView3 = this.f24629i0) != null) {
                    textView3.setText(charSequence);
                }
                CircularTimeBar circularTimeBar = this.f24630j0;
                if (circularTimeBar == null) {
                    z11 = true;
                } else {
                    s0 s0Var3 = s0.f39155a;
                    z11 = true;
                    circularTimeBar.setTitleText(String.format("%s %d", Arrays.copyOf(new Object[]{z2.r("TXTCLI_Level", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), Short.valueOf(r0Var.T())}, 2)));
                }
                TextView textView26 = this.f24631k0;
                if (textView26 != null) {
                    textView26.setText(f1.l(r0Var.T0(), e1Var, 0, 2, (q) null, false, 48, (Object) null));
                }
                TextView textView27 = this.f24632l0;
                if (textView27 != null) {
                    textView27.setText(f1.l(r0Var.A(), e1Var, 0, 2, (q) null, false, 48, (Object) null));
                }
                TextView textView28 = this.f24633m0;
                if (textView28 != null) {
                    textView28.setText(f1.l(r0Var.V0(), e1Var, 0, 2, (q) null, false, 48, (Object) null));
                }
                int i14 = r0Var.F2() ? 0 : 8;
                int i15 = r0Var.J2() ? 0 : 8;
                ViewGroup viewGroup = this.f24635o0;
                if (viewGroup != null) {
                    viewGroup.setVisibility(!r0Var.J2() ? i14 : 0);
                }
                TextView textView29 = this.f24634n0;
                if (textView29 != null) {
                    textView29.setVisibility(i14);
                }
                TextView textView30 = this.f24636p0;
                if (textView30 != null) {
                    textView30.setVisibility(i14);
                }
                TextView textView31 = this.f24637q0;
                if (textView31 != null) {
                    textView31.setVisibility(i15);
                }
                TextView textView32 = this.f24638r0;
                if (textView32 != null) {
                    textView32.setVisibility(i15);
                }
                if (r0Var.F2() && (textView2 = this.f24634n0) != null) {
                    textView2.setText(r0Var.K0());
                }
                TextView textView33 = this.f24639s0;
                if (textView33 != null) {
                    textView33.setText(r0Var.p1(g0.TOTAL_PRIZE_POOL, false));
                }
                TextView textView34 = this.f24640t0;
                if (textView34 != null) {
                    textView34.setText(String.valueOf(r0Var.g1()));
                }
                if (r0Var.f1() <= 0) {
                    z11 = false;
                }
                View view4 = this.f24641u0;
                if (view4 != null) {
                    view4.setVisibility(z11 ? 0 : 8);
                }
                if (z11 && (textView = this.f24642v0) != null) {
                    textView.setText(f1.l(r0Var.f1(), e1Var, 2, 0, (q) null, false, 56, (Object) null));
                }
                TextView textView35 = this.f24643w0;
                if (textView35 != null) {
                    textView35.setText(r0Var.e2());
                }
                TextView textView36 = this.f24644x0;
                if (K2) {
                    if (textView36 != null) {
                        textView36.setVisibility(4);
                    }
                    TextView textView37 = this.f24645y0;
                    if (textView37 != null) {
                        textView37.setVisibility(0);
                        return;
                    }
                    return;
                }
                if (textView36 != null) {
                    textView36.setVisibility(0);
                }
                TextView textView38 = this.f24645y0;
                if (textView38 != null) {
                    textView38.setVisibility(8);
                }
            }
        }
    }

    static /* synthetic */ void C0(v8 v8Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        v8Var.B0(z10);
    }

    private final void D0(boolean z10) {
        long j10;
        String str;
        long j11;
        boolean z11;
        TextView textView;
        boolean z12;
        int i10;
        boolean z13;
        long j12;
        boolean z14;
        TextView textView2;
        int i11;
        int i12;
        TextView textView3;
        String str2;
        int i13;
        int i14;
        long serverTime = Configuration.getServerTime();
        r0 r0Var = r0.f40477a;
        long a22 = serverTime - r0Var.a2();
        boolean S2 = r0Var.S2();
        ConstraintLayout constraintLayout = this.f24646z0;
        if (constraintLayout != null) {
            if (S2) {
                i14 = 0;
            } else {
                i14 = 8;
            }
            constraintLayout.setVisibility(i14);
        }
        long j13 = 0;
        if (S2) {
            if (r0Var.c1() > 0 || r0Var.c1() == -1) {
                z13 = true;
            } else {
                z13 = false;
            }
            ViewGroup viewGroup = this.A0;
            if (viewGroup != null) {
                if (z13) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                viewGroup.setVisibility(i13);
            }
            if (z13 && (textView3 = this.B0) != null) {
                if (r0Var.c1() == -1) {
                    str2 = "∞";
                } else {
                    str2 = String.valueOf(r0Var.c1());
                }
                textView3.setText(str2);
            }
            LinearLayout linearLayout = this.C0;
            if (linearLayout != null) {
                if (r0Var.u0()) {
                    i12 = 0;
                } else {
                    i12 = 8;
                }
                linearLayout.setVisibility(i12);
            }
            if (r0Var.u0()) {
                TextView textView4 = this.D0;
                if (textView4 != null) {
                    textView4.setText(String.valueOf(r0Var.b1()));
                }
                if (!z13) {
                    d dVar = new d();
                    dVar.n(this.f24646z0);
                    LinearLayout linearLayout2 = this.C0;
                    if (linearLayout2 != null) {
                        dVar.l(linearLayout2.getId(), 2);
                    }
                    dVar.i(this.f24646z0);
                    LinearLayout linearLayout3 = this.C0;
                    if (linearLayout3 != null) {
                        linearLayout3.setGravity(8388611);
                    }
                }
            }
            if (r0Var.A1() > 0) {
                j12 = r0Var.A1() * 60;
            } else {
                j12 = 0;
            }
            long j14 = j12 - a22;
            if (j14 > 0) {
                z14 = true;
            } else {
                z14 = false;
            }
            ViewGroup viewGroup2 = this.E0;
            if (viewGroup2 != null) {
                if (z14) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                viewGroup2.setVisibility(i11);
            }
            if (z14 && (textView2 = this.F0) != null) {
                textView2.setText(w1.O(j14));
            }
        }
        TextView textView5 = this.G0;
        if (textView5 != null) {
            textView5.setText(r0Var.Z1());
        }
        short T2 = r0Var.T();
        if (r0Var.K2() || (i10 = T2 + 1) >= r0Var.L0().size()) {
            j10 = 0;
        } else {
            j10 = r0Var.L0().get(i10).c() - r0Var.L0().get(T2).c();
        }
        long a12 = r0Var.a1() - serverTime;
        CircularTimeBar circularTimeBar = this.f24630j0;
        if (circularTimeBar != null) {
            if (!z10 || this.L0 != T2) {
                z12 = false;
            } else {
                z12 = true;
            }
            circularTimeBar.g(a12, j10, z12);
        }
        if (r0Var.F2() && (textView = this.f24636p0) != null) {
            textView.setText(r0Var.G0());
        }
        if (r0Var.J2()) {
            int j02 = r0Var.j0() + 1;
            if (j02 == 1) {
                j11 = r0Var.a2();
            } else {
                j11 = r0Var.o0();
            }
            long g02 = (j11 + r0Var.g0()) - serverTime;
            if (g02 > 0) {
                TextView textView6 = this.f24637q0;
                if (textView6 != null) {
                    textView6.setVisibility(0);
                }
                TextView textView7 = this.f24638r0;
                if (textView7 != null) {
                    textView7.setVisibility(0);
                }
                TextView textView8 = this.f24637q0;
                if (textView8 != null) {
                    textView8.setText(z2.r("TXTMOB_Day_N0_ends", String.valueOf(j02), (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
                }
                TextView textView9 = this.f24638r0;
                if (textView9 != null) {
                    if (g02 < 3600) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    textView9.setText(w1.L(g02, z11));
                }
            } else {
                C0(this, false, 1, (Object) null);
                TextView textView10 = this.f24637q0;
                if (textView10 != null) {
                    textView10.setVisibility(8);
                }
                TextView textView11 = this.f24638r0;
                if (textView11 != null) {
                    textView11.setVisibility(8);
                }
            }
        }
        if (r0Var.X2() && r0Var.f3() && r0Var.P2()) {
            TournamentProvider.PlayerInfo i15 = r0Var.i1();
            if (i15 != null) {
                j13 = i15.getPlace();
            }
            TextView textView12 = this.I;
            if (textView12 != null) {
                s0 s0Var = s0.f39155a;
                textView12.setText(String.format("%d / %d", Arrays.copyOf(new Object[]{Long.valueOf(j13), Long.valueOf(r0Var.U())}, 2)));
            }
        }
        TextView textView13 = this.H0;
        if (textView13 != null) {
            if (r0Var.K2()) {
                str = r0Var.I();
            } else {
                str = w1.R(300);
            }
            textView13.setText(str);
        }
        this.L0 = T2;
    }

    private final void y0() {
        String z02 = z0();
        if (z02 != null) {
            this.I0 = new b(z02, this);
        }
    }

    private final String z0() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("ARG_TOURNAMENT_DESC");
        }
        return null;
    }

    public void F() {
        D0(true);
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        if (we.g0.z()) {
            i10 = o1.fragment_poker_tournament_inplay;
        } else {
            i10 = o1.fragment_poker_tournament_inplay_land;
        }
        TournamentProvider Y2 = r0.f40477a.Y();
        if (Y2 != null) {
            Y2.requestPlayerInfo();
        }
        return layoutInflater.inflate(i10, viewGroup, false);
    }

    public void onDestroyView() {
        d8 d8Var = this.I0;
        if (d8Var != null) {
            d8Var.a();
        }
        this.I0 = null;
        A0();
        super.onDestroyView();
    }

    public void onPause() {
        c8.f31045a.d(this);
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        D0(false);
        B0(true);
        c8.f31045a.b(this);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        String str;
        super.onViewCreated(view, bundle);
        this.K = view.findViewById(m1.playerPosition);
        this.L = view.findViewById(m1.playersRemaining);
        this.O = (TextView) view.findViewById(m1.playersRemainingValue);
        this.I = (TextView) view.findViewById(m1.playerPositionValue);
        this.P = (TextView) view.findViewById(m1.buttonBlindTitle);
        this.Q = (TextView) view.findViewById(m1.blindsTitle);
        this.R = (TextView) view.findViewById(m1.nextBlindsTitle);
        this.S = (TextView) view.findViewById(m1.nextButtonBlindTitle);
        this.T = (TextView) view.findViewById(m1.sbValue);
        this.X = (TextView) view.findViewById(m1.nextSbValue);
        this.Y = (TextView) view.findViewById(m1.bbValue);
        this.Z = view.findViewById(m1.nextBlindsLayout);
        this.f24625a0 = (TextView) view.findViewById(m1.nextBbValue);
        this.f24626f0 = (TextView) view.findViewById(m1.anteTitle);
        this.f24627g0 = (TextView) view.findViewById(m1.anteValue);
        this.f24628h0 = (TextView) view.findViewById(m1.nextAnteTitle);
        this.f24629i0 = (TextView) view.findViewById(m1.nextAnteValue);
        this.f24630j0 = (CircularTimeBar) view.findViewById(m1.levelTimebar);
        this.f24631k0 = (TextView) view.findViewById(m1.stacksLeaderValue);
        this.f24632l0 = (TextView) view.findViewById(m1.stacksAverageValue);
        this.f24633m0 = (TextView) view.findViewById(m1.stacksSmallestValue);
        this.f24634n0 = (TextView) view.findViewById(m1.statusTitle);
        this.f24635o0 = (ViewGroup) view.findViewById(m1.statusLayout);
        this.f24636p0 = (TextView) view.findViewById(m1.statusValue);
        this.f24637q0 = (TextView) view.findViewById(m1.dayEndTitle);
        this.f24638r0 = (TextView) view.findViewById(m1.dayEndValue);
        this.f24639s0 = (TextView) view.findViewById(m1.prizepoolValue);
        this.f24640t0 = (TextView) view.findViewById(m1.placesPaidValue);
        this.f24641u0 = view.findViewById(m1.paidOutGroup);
        this.f24642v0 = (TextView) view.findViewById(m1.paidOutValue);
        this.f24643w0 = (TextView) view.findViewById(m1.runningTitle);
        this.f24644x0 = (TextView) view.findViewById(m1.nextBreakTitle);
        this.f24645y0 = (TextView) view.findViewById(m1.onBreakTitle);
        this.f24646z0 = (ConstraintLayout) view.findViewById(m1.rebuyAddonLayout);
        this.A0 = (ViewGroup) view.findViewById(m1.rebuysLayout);
        this.B0 = (TextView) view.findViewById(m1.rebuyValue);
        this.C0 = (LinearLayout) view.findViewById(m1.addonsLayout);
        this.D0 = (TextView) view.findViewById(m1.addonsValue);
        this.E0 = (ViewGroup) view.findViewById(m1.rebuysEndLayout);
        this.F0 = (TextView) view.findViewById(m1.rebuyEndsValue);
        this.G0 = (TextView) view.findViewById(m1.runningValue);
        this.H0 = (TextView) view.findViewById(m1.nextBreakValue);
        TextView textView = (TextView) view.findViewById(m1.nextLevelTitle);
        if (textView != null) {
            textView.setText(z2.w("TXTCLI_Next_levelX", true));
        }
        y7 e10 = y7.e();
        if (we.g0.z()) {
            str = "poker-tournament-inplay-style";
        } else {
            str = "poker-tournament-inplay-style-land";
        }
        com.pokerstars.casinog.views.d.K(view, com.pokerstars.mf.w1.L(e10.h(str)));
        LinearLayout linearLayout = (LinearLayout) view.findViewById(m1.mainLayout);
        if (linearLayout != null) {
            linearLayout.setLayoutTransition(new LayoutTransition());
        }
        y0();
    }
}
