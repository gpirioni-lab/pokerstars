package com.pokerstars.casinog.fragments;

import ae.u3;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.annotations.SerializedName;
import com.pokerstars.casinog.views.MfLinearLayoutManager;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfPokerDelegate;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.GameManager;
import com.pokerstars.mppoker.PKRPPPEntryStatus;
import com.pokerstars.mppoker.ProgressivePlusInfo;
import com.pokerstars.mppoker.ProgressivePlusProvider;
import com.pokerstars.mppoker.VectorBuyInTierInfo;
import com.pokerstars.mppoker.VectorProgressivePlusEntry;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import tf.q;
import vf.k0;
import we.o0;
import we.z0;

public final class PokerProgressiveListFragment extends Fragment {
    @NotNull
    public static final b Y = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public List<? extends Object> I = new ArrayList();
    @NotNull
    private final ProgressivePlusDataAdapter K = new ProgressivePlusDataAdapter();
    /* access modifiers changed from: private */
    public ProgressivePlusProvider L;
    /* access modifiers changed from: private */
    @NotNull
    public final a O = ((a) w1.j(MfLobbyService.n1().H1(), a.class));
    /* access modifiers changed from: private */
    public ProgressivePlusInfo P;
    /* access modifiers changed from: private */
    public VectorBuyInTierInfo Q;
    private VectorProgressivePlusEntry R;
    /* access modifiers changed from: private */
    public boolean S;
    private MfPokerDelegate T;
    private u3 X;

    private final class ProgressivePlusDataAdapter extends RecyclerView.h<a> {

        public final class BuyInViewHolder extends a {

            /* renamed from: h  reason: collision with root package name */
            private ProgressivePlusProvider.BuyInTierInfo f23808h;

            /* renamed from: i  reason: collision with root package name */
            private final TextView f23809i;

            /* renamed from: j  reason: collision with root package name */
            private final ImageView f23810j;

            /* renamed from: k  reason: collision with root package name */
            private final ImageView f23811k;

            public BuyInViewHolder(@NotNull View view) {
                super(view);
                String str;
                this.f23809i = (TextView) view.findViewById(m1.buyInPrice);
                this.f23810j = (ImageView) view.findViewById(m1.buyInPin);
                this.f23811k = (ImageView) view.findViewById(m1.ticket);
                this.itemView.setOnClickListener(new fb(this, PokerProgressiveListFragment.this));
                y7 e10 = y7.e();
                if (b2.h("withPPPKickOffPromoImages")) {
                    str = "@kick-off-buyin-style";
                } else {
                    str = "@grand-tour-buyin-style";
                }
                com.pokerstars.casinog.views.d.K(view, w1.L(e10.h(str)));
            }

            /* access modifiers changed from: private */
            public static final void _init_$lambda$1(BuyInViewHolder buyInViewHolder, PokerProgressiveListFragment pokerProgressiveListFragment, View view) {
                ProgressivePlusProvider E0;
                ProgressivePlusProvider.BuyInTierInfo buyInTierInfo = buyInViewHolder.f23808h;
                if (buyInTierInfo != null && !pokerProgressiveListFragment.H0(true) && (E0 = pokerProgressiveListFragment.L) != null) {
                    E0.startBuyin(buyInTierInfo.getBuyInTierId());
                }
            }

            public void m(int i10) {
                e1 e1Var;
                int i11;
                Object item = ProgressivePlusDataAdapter.this.getItem(i10);
                if (item instanceof ProgressivePlusProvider.BuyInTierInfo) {
                    ProgressivePlusProvider.BuyInTierInfo buyInTierInfo = (ProgressivePlusProvider.BuyInTierInfo) item;
                    this.f23808h = buyInTierInfo;
                    p(buyInTierInfo.getBuyInTierId() - 1);
                    ImageView imageView = this.f23810j;
                    if (imageView != null) {
                        imageView.setEnabled(!PokerProgressiveListFragment.this.S);
                    }
                    ImageView imageView2 = this.f23811k;
                    if (imageView2 != null) {
                        if (buyInTierInfo.getUserHasTicket()) {
                            i11 = 0;
                        } else {
                            i11 = 8;
                        }
                        imageView2.setVisibility(i11);
                    }
                    ProgressivePlusInfo D0 = PokerProgressiveListFragment.this.P;
                    if (D0 != null) {
                        if (D0.getIsPlayMoney()) {
                            e1Var = e1.PLAY;
                        } else {
                            e1Var = e1.Companion.a(D0.getCurrency());
                        }
                        e1 e1Var2 = e1Var;
                        TextView textView = this.f23809i;
                        if (textView != null) {
                            textView.setText(f1.l(buyInTierInfo.getBuyIn() + buyInTierInfo.getRake(), e1Var2, 2, 1, (q) null, false, 48, (Object) null));
                        }
                    }
                }
            }

            public void q() {
                this.f23808h = null;
            }
        }

        public final class EntryViewHolder extends a {

            /* renamed from: h  reason: collision with root package name */
            private ProgressivePlusProvider.ProgressivePlusEntry f23813h;

            /* renamed from: i  reason: collision with root package name */
            private final TextView f23814i;

            public EntryViewHolder(@NotNull View view) {
                super(view);
                this.f23814i = (TextView) view.findViewById(m1.entryPrice);
                ViewGroup o10 = o();
                if (o10 != null) {
                    o10.setOnClickListener(new gb(this, PokerProgressiveListFragment.this));
                }
                com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("@grand-tour-entry-style")));
            }

            /* access modifiers changed from: private */
            public static final void _init_$lambda$2(EntryViewHolder entryViewHolder, PokerProgressiveListFragment pokerProgressiveListFragment, View view) {
                ProgressivePlusProvider E0;
                ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry = entryViewHolder.f23813h;
                if (progressivePlusEntry != null && (E0 = pokerProgressiveListFragment.L) != null) {
                    if (GameManager.findGame(E0.getTableDesc(progressivePlusEntry.getPppEntryId()), false) != 0 || !pokerProgressiveListFragment.H0(false)) {
                        E0.continuePlay(progressivePlusEntry.getPppEntryId());
                    }
                }
            }

            public void m(int i10) {
                e1 e1Var;
                String str;
                TextView textView;
                String str2;
                Object item = ProgressivePlusDataAdapter.this.getItem(i10);
                if (item instanceof ProgressivePlusProvider.ProgressivePlusEntry) {
                    ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry = (ProgressivePlusProvider.ProgressivePlusEntry) item;
                    this.f23813h = progressivePlusEntry;
                    ProgressivePlusInfo D0 = PokerProgressiveListFragment.this.P;
                    if (D0 != null) {
                        if (D0.getIsPlayMoney()) {
                            e1Var = e1.PLAY;
                        } else {
                            e1Var = e1.Companion.a(D0.getCurrency());
                        }
                        String l10 = f1.l(progressivePlusEntry.getAmountOnHead(), e1Var, 2, 1, (q) null, false, 48, (Object) null);
                        TextView textView2 = this.f23814i;
                        if (textView2 != null) {
                            textView2.setText(l10);
                        }
                        TextView n10 = n();
                        if (n10 != null) {
                            if (progressivePlusEntry.getStatus() != PKRPPPEntryStatus.PKRPPPES_Inactive) {
                                String str3 = StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
                                textView = n10;
                                if (!progressivePlusEntry.getCanUnregister() && progressivePlusEntry.getStatus() == PKRPPPEntryStatus.PKRPPPES_InUse) {
                                    if (b2.h("withPPPKickOffPromoImages")) {
                                        str2 = "TXTCLI_You_are_currently_in_the_match_ELL";
                                    } else {
                                        str2 = "TXTCLI_You_are_currently_in_the_race__ELL";
                                    }
                                    str = z2.r(str2, l10, (String) null, (String) null, (String) null, (String) null, 60, (Object) null) + "\n" + z2.r("TXTCLI_Good_luckX_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                                } else if (!progressivePlusEntry.getCanUnregister() && progressivePlusEntry.getStatus() == PKRPPPEntryStatus.PKRPPPES_Ready) {
                                    str = z2.r("TXTCLI_YouXve_already_earned_N0_in_bo_ELL", f1.l(progressivePlusEntry.getAmountEarned(), e1Var, 2, 1, (q) null, false, 48, (Object) null), (String) null, (String) null, (String) null, (String) null, 60, (Object) null) + str3 + z2.r("TXTCLI_We_are_looking_for_worthy_oppo_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + str3 + z2.r("TXTCLI_Stay_tunedX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                                } else if (!progressivePlusEntry.getCanUnregister() || progressivePlusEntry.getStatus() != PKRPPPEntryStatus.PKRPPPES_Ready) {
                                    str = "";
                                } else {
                                    str = z2.r("TXTCLI_We_are_looking_for_worthy_oppo_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + "\n" + z2.r("TXTCLI_Get_readyX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                                }
                            } else if (b2.h("withPPPKickOffPromoImages")) {
                                str = z2.r("TXTCLI_Jump_back_into_the_match_with__ELL", l10, (String) null, (String) null, (String) null, (String) null, 60, (Object) null) + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + z2.r("TXTCLI_Collect_the_bounty_on_your_own_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                                textView = n10;
                            } else {
                                textView = n10;
                                str = z2.r("TXTCLI_Jump_back_into_the_race_with_y_ELL", l10, (String) null, (String) null, (String) null, (String) null, 60, (Object) null) + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + z2.r("TXTCLI_Win_a_sprint_when_your_value_i_ELL", f1.l(D0.getWinnerCashoutThreshold(), e1Var, 2, 0, (q) null, false, 56, (Object) null), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                            }
                            textView.setText(str);
                        }
                    }
                    p((long) PokerProgressiveListFragment.this.I0(progressivePlusEntry));
                }
            }

            public void q() {
                this.f23813h = null;
            }
        }

        public abstract class a extends RecyclerView.f0 {

            /* renamed from: d  reason: collision with root package name */
            private final ImageView f23816d;

            /* renamed from: e  reason: collision with root package name */
            private final ViewGroup f23817e;

            /* renamed from: f  reason: collision with root package name */
            private final TextView f23818f;

            public a(@NotNull View view) {
                super(view);
                this.f23816d = (ImageView) view.findViewById(m1.background);
                this.f23817e = (ViewGroup) view.findViewById(m1.mainLayout);
                this.f23818f = (TextView) view.findViewById(m1.C6);
            }

            public abstract void m(int i10);

            public final TextView n() {
                return this.f23818f;
            }

            public final ViewGroup o() {
                return this.f23817e;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:10:0x004a, code lost:
                if (r0 == null) goto L_0x004c;
             */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void p(long r6) {
                /*
                    r5 = this;
                    com.pokerstars.casinog.fragments.PokerProgressiveListFragment$ProgressivePlusDataAdapter r0 = com.pokerstars.casinog.fragments.PokerProgressiveListFragment.ProgressivePlusDataAdapter.this
                    com.pokerstars.casinog.fragments.PokerProgressiveListFragment r0 = com.pokerstars.casinog.fragments.PokerProgressiveListFragment.this
                    com.pokerstars.casinog.fragments.PokerProgressiveListFragment$a r0 = r0.O
                    java.util.ArrayList r0 = r0.c()
                    if (r0 == 0) goto L_0x004c
                    com.pokerstars.casinog.fragments.PokerProgressiveListFragment$ProgressivePlusDataAdapter r1 = com.pokerstars.casinog.fragments.PokerProgressiveListFragment.ProgressivePlusDataAdapter.this
                    com.pokerstars.casinog.fragments.PokerProgressiveListFragment r1 = com.pokerstars.casinog.fragments.PokerProgressiveListFragment.this
                    com.pokerstars.mppoker.VectorBuyInTierInfo r2 = r1.Q
                    r3 = 0
                    if (r2 == 0) goto L_0x001e
                    int r2 = r2.size()
                    goto L_0x001f
                L_0x001e:
                    r2 = 0
                L_0x001f:
                    int r4 = r0.size()
                    int r4 = r4 - r2
                    int r2 = (int) r6
                    int r2 = r2 + r4
                    int r4 = r0.size()
                    int r2 = r2 % r4
                    if (r2 >= 0) goto L_0x002e
                    goto L_0x002f
                L_0x002e:
                    r3 = r2
                L_0x002f:
                    com.pokerstars.casinog.fragments.PokerProgressiveListFragment$a r1 = r1.O
                    java.lang.String r1 = r1.b()
                    java.lang.Object r0 = r0.get(r3)
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder
                    r2.<init>()
                    r2.append(r1)
                    r2.append(r0)
                    java.lang.String r0 = r2.toString()
                    if (r0 != 0) goto L_0x004e
                L_0x004c:
                    java.lang.String r0 = ""
                L_0x004e:
                    we.o0 r1 = we.o0.f28741a
                    java.lang.Long r6 = java.lang.Long.valueOf(r6)
                    int r6 = r1.f(r6)
                    android.widget.ImageView r7 = r5.f23816d
                    we.o0.i(r7, r0, r6)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.PokerProgressiveListFragment.ProgressivePlusDataAdapter.a.p(long):void");
            }

            public abstract void q();
        }

        public ProgressivePlusDataAdapter() {
        }

        /* renamed from: E */
        public void onBindViewHolder(@NotNull a aVar, int i10) {
            aVar.m(i10);
        }

        @NotNull
        /* renamed from: F */
        public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
            LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
            if (i10 == 0) {
                return new BuyInViewHolder(from.inflate(o1.cell_progressive_buyin, viewGroup, false));
            }
            return new EntryViewHolder(from.inflate(o1.cell_progressive_entry, viewGroup, false));
        }

        /* renamed from: G */
        public void onViewRecycled(@NotNull a aVar) {
            aVar.q();
        }

        public final Object getItem(int i10) {
            if (i10 < getItemCount()) {
                return PokerProgressiveListFragment.this.I.get((getItemCount() - i10) - 1);
            }
            return null;
        }

        public int getItemCount() {
            return PokerProgressiveListFragment.this.I.size();
        }

        public int getItemViewType(int i10) {
            return (getItem(i10) instanceof ProgressivePlusProvider.BuyInTierInfo) ^ true ? 1 : 0;
        }
    }

    public final class a {
        @SerializedName("bg_path")

        /* renamed from: a  reason: collision with root package name */
        private final String f23820a;
        @SerializedName("buyin_bg")

        /* renamed from: b  reason: collision with root package name */
        private final ArrayList<String> f23821b;
        @SerializedName("bg_land")

        /* renamed from: c  reason: collision with root package name */
        private final String f23822c;

        public final String a() {
            return this.f23822c;
        }

        public final String b() {
            return this.f23820a;
        }

        public final ArrayList<String> c() {
            return this.f23821b;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class c extends MfPokerDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PokerProgressiveListFragment f23823a;

        c(PokerProgressiveListFragment pokerProgressiveListFragment) {
            this.f23823a = pokerProgressiveListFragment;
        }

        public void I(long j10) {
            this.f23823a.J0();
        }

        public void K() {
            this.f23823a.J0();
        }
    }

    public static final class d<T> implements Comparator {
        public final int compare(T t10, T t11) {
            Comparable comparable;
            int i10 = 0;
            if (t10 instanceof ProgressivePlusProvider.ProgressivePlusEntry) {
                comparable = Long.valueOf(((ProgressivePlusProvider.ProgressivePlusEntry) t10).getAmountOnHead());
            } else if (t10 instanceof ProgressivePlusProvider.BuyInTierInfo) {
                ProgressivePlusProvider.BuyInTierInfo buyInTierInfo = (ProgressivePlusProvider.BuyInTierInfo) t10;
                comparable = Long.valueOf(buyInTierInfo.getBuyIn() + buyInTierInfo.getRake());
            } else {
                comparable = 0;
            }
            if (t11 instanceof ProgressivePlusProvider.ProgressivePlusEntry) {
                i10 = Long.valueOf(((ProgressivePlusProvider.ProgressivePlusEntry) t11).getAmountOnHead());
            } else if (t11 instanceof ProgressivePlusProvider.BuyInTierInfo) {
                ProgressivePlusProvider.BuyInTierInfo buyInTierInfo2 = (ProgressivePlusProvider.BuyInTierInfo) t11;
                i10 = Long.valueOf(buyInTierInfo2.getBuyIn() + buyInTierInfo2.getRake());
            }
            return b.a(comparable, i10);
        }
    }

    /* access modifiers changed from: private */
    public final boolean H0(boolean z10) {
        boolean z11;
        String str = null;
        if (!z10 || !this.S) {
            k0 k0Var = k0.f40255a;
            if (k0Var.m(0) >= MfLobbyService.n1().G2() || k0Var.m(1) >= MfLobbyService.n1().F2()) {
                str = z2.r("TXTMOB_You_canXt_open_any_more_gamesX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            }
        } else if (b2.h("withPPPKickOffPromoImages")) {
            VectorProgressivePlusEntry vectorProgressivePlusEntry = this.R;
            if (vectorProgressivePlusEntry != null) {
                str = Integer.valueOf(vectorProgressivePlusEntry.size());
            }
            str = z2.r("TXTCLI_You_already_have_N0_games_in_p_ELL_2", String.valueOf(str), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        } else {
            VectorProgressivePlusEntry vectorProgressivePlusEntry2 = this.R;
            if (vectorProgressivePlusEntry2 != null) {
                str = Integer.valueOf(vectorProgressivePlusEntry2.size());
            }
            str = z2.r("TXTCLI_You_already_have_N0_games_in_p_ELL", String.valueOf(str), (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        }
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            return false;
        }
        z0.i(str2, f0.A0().getAppName(), (Fragment) null, (String) null, false, (Navigator.OnCompletedListener) null, (MessageBoxFragment.AlertScreenButton) null, 124, (Object) null);
        return true;
    }

    /* access modifiers changed from: private */
    public final int I0(ProgressivePlusProvider.ProgressivePlusEntry progressivePlusEntry) {
        Iterable Z0;
        List<IndexedValue> F0;
        VectorBuyInTierInfo vectorBuyInTierInfo = this.Q;
        if (vectorBuyInTierInfo == null || (Z0 = z.Z0(vectorBuyInTierInfo)) == null || (F0 = z.F0(Z0)) == null) {
            return 0;
        }
        for (IndexedValue indexedValue : F0) {
            ProgressivePlusProvider.BuyInTierInfo buyInTierInfo = (ProgressivePlusProvider.BuyInTierInfo) indexedValue.d();
            if (progressivePlusEntry.getAmountOnHead() >= buyInTierInfo.getBuyIn() + buyInTierInfo.getRake()) {
                return indexedValue.c();
            }
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public final void J0() {
        ProgressivePlusInfo progressivePlusInfo;
        VectorBuyInTierInfo vectorBuyInTierInfo;
        boolean z10;
        ProgressivePlusProvider progressivePlusProvider = this.L;
        VectorProgressivePlusEntry vectorProgressivePlusEntry = null;
        if (progressivePlusProvider != null) {
            progressivePlusInfo = progressivePlusProvider.getInfo();
        } else {
            progressivePlusInfo = null;
        }
        this.P = progressivePlusInfo;
        ProgressivePlusProvider progressivePlusProvider2 = this.L;
        if (progressivePlusProvider2 != null) {
            vectorBuyInTierInfo = progressivePlusProvider2.getBuyInTierInfo();
        } else {
            vectorBuyInTierInfo = null;
        }
        this.Q = vectorBuyInTierInfo;
        ProgressivePlusProvider progressivePlusProvider3 = this.L;
        if (progressivePlusProvider3 != null) {
            vectorProgressivePlusEntry = progressivePlusProvider3.getEntries();
        }
        this.R = vectorProgressivePlusEntry;
        ArrayList arrayList = new ArrayList();
        VectorBuyInTierInfo vectorBuyInTierInfo2 = this.Q;
        if (vectorBuyInTierInfo2 != null) {
            arrayList.addAll(vectorBuyInTierInfo2);
        }
        VectorProgressivePlusEntry vectorProgressivePlusEntry2 = this.R;
        if (vectorProgressivePlusEntry2 != null) {
            arrayList.addAll(vectorProgressivePlusEntry2);
            ProgressivePlusInfo progressivePlusInfo2 = this.P;
            if (progressivePlusInfo2 != null) {
                if (vectorProgressivePlusEntry2.size() >= progressivePlusInfo2.getMaxEntriesPerPlayer()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                this.S = z10;
            }
        }
        this.I = z.L0(arrayList, new d());
        this.K.notifyDataSetChanged();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.L = vf.q.f40310c.V();
        J0();
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        u3 c10 = u3.c(layoutInflater, viewGroup, false);
        this.X = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.X = null;
        MfPokerDelegate mfPokerDelegate = this.T;
        if (mfPokerDelegate != null) {
            mfPokerDelegate.b();
        }
        this.T = null;
        super.onDestroyView();
    }

    public void onResume() {
        super.onResume();
        ProgressivePlusProvider progressivePlusProvider = this.L;
        if (progressivePlusProvider != null) {
            progressivePlusProvider.requestEntries();
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        ImageView imageView;
        RecyclerView recyclerView;
        super.onViewCreated(view, bundle);
        u3 u3Var = this.X;
        if (!(u3Var == null || (recyclerView = u3Var.f20245c) == null)) {
            recyclerView.setHasFixedSize(true);
            recyclerView.setAdapter(this.K);
            recyclerView.setLayoutManager(new MfLinearLayoutManager(getActivity(), 1, false));
        }
        u3 u3Var2 = this.X;
        if (!(u3Var2 == null || (imageView = u3Var2.f20244b) == null)) {
            String b10 = this.O.b();
            String a10 = this.O.a();
            o0.j(imageView, b10 + a10, 0, 4, (Object) null);
        }
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("@grand-tour-list-style")));
        this.T = new c(this);
    }
}
