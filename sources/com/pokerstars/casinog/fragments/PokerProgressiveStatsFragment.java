package com.pokerstars.casinog.fragments;

import ae.v3;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.gson.annotations.SerializedName;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfPokerDelegate;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.s9;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mppoker.ProgressivePlusProvider;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import vf.q;
import we.g0;
import we.o0;

public final class PokerProgressiveStatsFragment extends Fragment implements s9 {
    private ProgressivePlusProvider I;
    private MfPokerDelegate K;
    @NotNull
    private final a L = ((a) w1.j(MfLobbyService.n1().H1(), a.class));
    private v3 O;
    private View P;
    private TextView Q;
    private TextView R;
    private TextView S;
    private TextView T;

    public final class a {
        @SerializedName("bg_path")

        /* renamed from: a  reason: collision with root package name */
        private final String f23824a;
        @SerializedName("bg_land")

        /* renamed from: b  reason: collision with root package name */
        private final String f23825b;

        public final String a() {
            return this.f23825b;
        }

        public final String b() {
            return this.f23824a;
        }
    }

    public static final class b extends MfPokerDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PokerProgressiveStatsFragment f23826a;

        b(PokerProgressiveStatsFragment pokerProgressiveStatsFragment) {
            this.f23826a = pokerProgressiveStatsFragment;
        }

        public void I(long j10) {
            this.f23826a.z0();
        }

        public void J() {
            this.f23826a.z0();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x016a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z0() {
        /*
            r30 = this;
            r0 = r30
            com.pokerstars.mppoker.ProgressivePlusProvider r1 = r0.I
            if (r1 == 0) goto L_0x0238
            com.pokerstars.mppoker.ProgressivePlusInfo r2 = r1.getInfo()
            if (r2 == 0) goto L_0x0011
            boolean r2 = r2.getIsPlayMoney()
            goto L_0x0012
        L_0x0011:
            r2 = 0
        L_0x0012:
            if (r2 == 0) goto L_0x0016
            r4 = 0
            goto L_0x0017
        L_0x0016:
            r4 = 2
        L_0x0017:
            if (r2 == 0) goto L_0x001c
            com.pokerstars.mf.e1 r2 = com.pokerstars.mf.e1.PLAY
            goto L_0x002a
        L_0x001c:
            com.pokerstars.mf.e1$a r2 = com.pokerstars.mf.e1.Companion
            com.pokerstars.mppoker.ProgressivePlusInfo r5 = r1.getInfo()
            java.lang.String r5 = r5.getCurrency()
            com.pokerstars.mf.e1 r2 = r2.a(r5)
        L_0x002a:
            com.pokerstars.mppoker.ProgressivePlusProvider$Featured r14 = r1.getFeatured()
            java.lang.String r15 = "\n\n"
            if (r14 == 0) goto L_0x01eb
            java.lang.String r16 = "withPPPKickOffPromoImages"
            boolean r5 = com.pokerstars.mf.b2.h(r16)
            if (r5 == 0) goto L_0x00da
            com.pokerstars.mppoker.VectorProgressivePlusFeaturedKO r5 = r14.getKoHallOfFame()
            android.widget.TextView r13 = r0.Q
            if (r13 != 0) goto L_0x0044
            goto L_0x00da
        L_0x0044:
            if (r5 == 0) goto L_0x004b
            int r6 = r5.size()
            goto L_0x004c
        L_0x004b:
            r6 = 0
        L_0x004c:
            if (r6 != 0) goto L_0x0067
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 62
            r24 = 0
            java.lang.String r17 = "TXTCLI_EMPTY"
            java.lang.String r5 = com.pokerstars.mf.z2.r(r17, r18, r19, r20, r21, r22, r23, r24)
            r19 = r1
            r1 = r13
            goto L_0x00d6
        L_0x0067:
            java.lang.StringBuffer r12 = new java.lang.StringBuffer
            r12.<init>()
            if (r5 == 0) goto L_0x00c6
            java.util.Iterator r17 = r5.iterator()
        L_0x0072:
            boolean r5 = r17.hasNext()
            if (r5 == 0) goto L_0x00c6
            java.lang.Object r5 = r17.next()
            r18 = r5
            com.pokerstars.mppoker.ProgressivePlusProvider$FeaturedKO r18 = (com.pokerstars.mppoker.ProgressivePlusProvider.FeaturedKO) r18
            java.math.BigInteger r5 = r18.getWinAmount()
            long r5 = r5.longValue()
            r9 = 1
            r10 = 0
            r11 = 0
            r19 = 48
            r20 = 0
            r7 = r2
            r8 = r4
            r3 = r12
            r12 = r19
            r19 = r1
            r1 = r13
            r13 = r20
            java.lang.String r24 = com.pokerstars.mf.f1.l(r5, r7, r8, r9, r10, r11, r12, r13)
            java.math.BigInteger r5 = r18.getKoTime_t()
            long r5 = r5.longValue()
            java.lang.String r25 = we.w1.f(r5)
            java.lang.String r23 = r18.getUserId()
            r26 = 0
            r27 = 0
            r28 = 48
            r29 = 0
            java.lang.String r22 = "TXTMOB_N0_won_N1_on_N2"
            java.lang.String r5 = com.pokerstars.mf.z2.r(r22, r23, r24, r25, r26, r27, r28, r29)
            r3.append(r5)
            r3.append(r15)
            r13 = r1
            r12 = r3
            r1 = r19
            goto L_0x0072
        L_0x00c6:
            r19 = r1
            r3 = r12
            r1 = r13
            java.lang.String r3 = r3.toString()
            java.lang.CharSequence r3 = kotlin.text.s.n1(r3)
            java.lang.String r5 = r3.toString()
        L_0x00d6:
            r1.setText(r5)
            goto L_0x00dc
        L_0x00da:
            r19 = r1
        L_0x00dc:
            com.pokerstars.mppoker.VectorProgressivePlusFeaturedKO r1 = r14.getFeaturedKOs()
            android.widget.TextView r3 = r0.R
            if (r3 != 0) goto L_0x00e6
            goto L_0x0160
        L_0x00e6:
            if (r1 == 0) goto L_0x00ed
            int r5 = r1.size()
            goto L_0x00ee
        L_0x00ed:
            r5 = 0
        L_0x00ee:
            if (r5 != 0) goto L_0x00ff
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 62
            r13 = 0
            java.lang.String r6 = "TXTCLI_EMPTY"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r6, r7, r8, r9, r10, r11, r12, r13)
            goto L_0x015d
        L_0x00ff:
            java.lang.StringBuffer r13 = new java.lang.StringBuffer
            r13.<init>()
            if (r1 == 0) goto L_0x0150
            java.util.Iterator r1 = r1.iterator()
        L_0x010a:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L_0x0150
            java.lang.Object r5 = r1.next()
            r17 = r5
            com.pokerstars.mppoker.ProgressivePlusProvider$FeaturedKO r17 = (com.pokerstars.mppoker.ProgressivePlusProvider.FeaturedKO) r17
            java.math.BigInteger r5 = r17.getWinAmount()
            long r5 = r5.longValue()
            r9 = 1
            r10 = 0
            r11 = 0
            r12 = 48
            r18 = 0
            r7 = r2
            r8 = r4
            r20 = r1
            r1 = r13
            r13 = r18
            java.lang.String r24 = com.pokerstars.mf.f1.l(r5, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r23 = r17.getUserId()
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 56
            r29 = 0
            java.lang.String r22 = "TXTCLI_N0_won_N1"
            java.lang.String r5 = com.pokerstars.mf.z2.r(r22, r23, r24, r25, r26, r27, r28, r29)
            r1.append(r5)
            r1.append(r15)
            r13 = r1
            r1 = r20
            goto L_0x010a
        L_0x0150:
            r1 = r13
            java.lang.String r1 = r1.toString()
            java.lang.CharSequence r1 = kotlin.text.s.n1(r1)
            java.lang.String r1 = r1.toString()
        L_0x015d:
            r3.setText(r1)
        L_0x0160:
            com.pokerstars.mppoker.VectorProgressivePlusFeaturedFinisher r1 = r14.getFeaturedFinishers()
            android.widget.TextView r3 = r0.S
            if (r3 != 0) goto L_0x016a
            goto L_0x01ed
        L_0x016a:
            if (r1 == 0) goto L_0x0171
            int r4 = r1.size()
            goto L_0x0172
        L_0x0171:
            r4 = 0
        L_0x0172:
            if (r4 != 0) goto L_0x0183
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 62
            r12 = 0
            java.lang.String r5 = "TXTCLI_EMPTY"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L_0x01e7
        L_0x0183:
            java.lang.StringBuffer r4 = new java.lang.StringBuffer
            r4.<init>()
            boolean r5 = com.pokerstars.mf.b2.h(r16)
            if (r5 == 0) goto L_0x0191
            java.lang.String r5 = "TXTMOB_N0_finished_the_match_with_a_v_ELL"
            goto L_0x0193
        L_0x0191:
            java.lang.String r5 = "TXTCLI_N0_finished_the_race_with_a_va_ELL"
        L_0x0193:
            r14 = r5
            if (r1 == 0) goto L_0x01db
            java.util.Iterator r1 = r1.iterator()
        L_0x019a:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L_0x01db
            java.lang.Object r5 = r1.next()
            r16 = r5
            com.pokerstars.mppoker.ProgressivePlusProvider$FeaturedFinisher r16 = (com.pokerstars.mppoker.ProgressivePlusProvider.FeaturedFinisher) r16
            java.math.BigInteger r5 = r16.getTotalKOAmount()
            long r5 = r5.longValue()
            r8 = 2
            r9 = 1
            r10 = 0
            r11 = 0
            r12 = 48
            r13 = 0
            r7 = r2
            java.lang.String r17 = com.pokerstars.mf.f1.l(r5, r7, r8, r9, r10, r11, r12, r13)
            java.math.BigInteger r5 = r16.getCashoutAmount()
            long r5 = r5.longValue()
            java.lang.String r8 = com.pokerstars.mf.f1.l(r5, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r7 = r16.getUserId()
            r11 = 0
            r6 = r14
            r9 = r17
            java.lang.String r5 = com.pokerstars.mf.z2.r(r6, r7, r8, r9, r10, r11, r12, r13)
            r4.append(r5)
            r4.append(r15)
            goto L_0x019a
        L_0x01db:
            java.lang.String r1 = r4.toString()
            java.lang.CharSequence r1 = kotlin.text.s.n1(r1)
            java.lang.String r1 = r1.toString()
        L_0x01e7:
            r3.setText(r1)
            goto L_0x01ed
        L_0x01eb:
            r19 = r1
        L_0x01ed:
            com.pokerstars.mppoker.VectorString r1 = r19.getPersonalBests()
            if (r1 == 0) goto L_0x0238
            android.widget.TextView r2 = r0.T
            if (r2 != 0) goto L_0x01f8
            goto L_0x0238
        L_0x01f8:
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L_0x020d
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 62
            r11 = 0
            java.lang.String r4 = "TXTCLI_EMPTY"
            java.lang.String r1 = com.pokerstars.mf.z2.r(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L_0x0235
        L_0x020d:
            java.lang.StringBuffer r3 = new java.lang.StringBuffer
            r3.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x0216:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x0229
            java.lang.Object r4 = r1.next()
            java.lang.String r4 = (java.lang.String) r4
            r3.append(r4)
            r3.append(r15)
            goto L_0x0216
        L_0x0229:
            java.lang.String r1 = r3.toString()
            java.lang.CharSequence r1 = kotlin.text.s.n1(r1)
            java.lang.String r1 = r1.toString()
        L_0x0235:
            r2.setText(r1)
        L_0x0238:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.PokerProgressiveStatsFragment.z0():void");
    }

    public void c0() {
        View view = getView();
        if (view != null) {
            d.K(view, w1.L(y7.e().h("@grand-tour-stats-style")));
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.I = q.f40310c.V();
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        v3 c10 = v3.c(layoutInflater, viewGroup, false);
        this.O = c10;
        return c10.b();
    }

    public void onDestroyView() {
        MfPokerDelegate mfPokerDelegate = this.K;
        if (mfPokerDelegate != null) {
            mfPokerDelegate.b();
        }
        this.K = null;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = null;
        this.S = null;
        this.T = null;
        y7.e().n(this);
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        v3 v3Var;
        ImageView imageView;
        super.onViewCreated(view, bundle);
        this.P = view.findViewById(m1.hallOfFameLayout);
        this.Q = (TextView) view.findViewById(m1.hallOfFameInfo);
        this.R = (TextView) view.findViewById(m1.largestKOInfo);
        this.S = (TextView) view.findViewById(m1.finishedRaceInfo);
        this.T = (TextView) view.findViewById(m1.personalBestInfo);
        this.K = new b(this);
        if (!(g0.d() || (v3Var = this.O) == null || (imageView = v3Var.f20271b) == null)) {
            String b10 = this.L.b();
            String a10 = this.L.a();
            o0.j(imageView, b10 + a10, 0, 4, (Object) null);
        }
        if (b2.h("withPPPKickOffPromoImages")) {
            View view2 = this.P;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        } else {
            View view3 = this.P;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        }
        z0();
        y7.e().d(this);
        c0();
    }
}
