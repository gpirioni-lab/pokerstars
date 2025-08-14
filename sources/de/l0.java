package de;

import ae.r1;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.s;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfPokerDelegate;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.q3;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mppoker.ListProvider;
import com.pokerstars.mppoker.NGTournVariantTypes;
import com.pokerstars.mppoker.VectorTournVariantType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vf.q;
import we.g0;

public final class l0 extends h {
    @NotNull

    /* renamed from: w0  reason: collision with root package name */
    public static final a f25025w0 = new a((DefaultConstructorMarker) null);

    /* renamed from: r0  reason: collision with root package name */
    private MfPokerDelegate f25026r0;
    /* access modifiers changed from: private */

    /* renamed from: s0  reason: collision with root package name */
    public String f25027s0;
    @NotNull

    /* renamed from: t0  reason: collision with root package name */
    private ArrayList<NGTournVariantTypes> f25028t0 = new ArrayList<>();
    /* access modifiers changed from: private */

    /* renamed from: u0  reason: collision with root package name */
    public r1 f25029u0;

    /* renamed from: v0  reason: collision with root package name */
    private t6 f25030v0 = new c(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final l0 a(String str) {
            l0 l0Var = new l0();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_CATEGORY_ID", str);
            bundle.putBoolean("secondary", true);
            l0Var.setArguments(bundle);
            return l0Var;
        }
    }

    public static final class b extends MfPokerDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l0 f25031a;

        b(l0 l0Var) {
            this.f25031a = l0Var;
        }

        public void f(@NotNull q3 q3Var, long j10) {
            TextView textView;
            if (Intrinsics.a(q3Var.f(), this.f25031a.f25027s0)) {
                r1 H1 = this.f25031a.f25029u0;
                if (H1 != null) {
                    textView = H1.f20136j;
                } else {
                    textView = null;
                }
                if (textView != null) {
                    textView.setText(String.valueOf(j10));
                }
            }
        }

        public void i(int i10, @NotNull List<String> list, List<String> list2, boolean z10) {
            String I1 = this.f25031a.f25027s0;
            if (I1 != null) {
                q.p0(I1, i10, list, list2, z10);
            }
        }
    }

    public static final class c extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l0 f25032a;

        c(l0 l0Var) {
            this.f25032a = l0Var;
        }

        public void J() {
            if (k1.RESET_TO_LOBBY_ON_LOGOUT.off()) {
                g3.h(this.f25032a, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void J1(l0 l0Var, View view) {
        String str = l0Var.f25027s0;
        if (str != null) {
            q.Y(str);
            l0Var.y1(true);
            q.r0(str);
        }
        sd.c.f28159a.q("reset");
    }

    @NotNull
    public static final l0 L1(String str) {
        return f25025w0.a(str);
    }

    /* access modifiers changed from: private */
    public static final void M1(l0 l0Var, View view) {
        sd.c.f28159a.q("showGames");
        g3.h(l0Var, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
    }

    /* access modifiers changed from: protected */
    public boolean J0(@NotNull FragmentDelegate.DrawerType drawerType) {
        return false;
    }

    public final boolean K1() {
        String str = this.f25027s0;
        if (str != null && r.R(str, "poker-sng", false, 2, (Object) null)) {
            return true;
        }
        String str2 = this.f25027s0;
        return str2 != null && r.R(str2, "poker-pff-sng", false, 2, (Object) null);
    }

    @NotNull
    public List<View> getRightButtons() {
        ArrayList arrayList = new ArrayList();
        JsonElement jsonElement = this.Z.get("btnReset");
        if (jsonElement != null) {
            TextView textView = new TextView(getContext());
            d.h(textView, jsonElement);
            textView.setOnClickListener(new k0(this));
            arrayList.add(textView);
        }
        return arrayList;
    }

    @NotNull
    public String getTitleText() {
        return y6.f(i0());
    }

    @NotNull
    public String i0() {
        return "sn.branded.filter";
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String o1() {
        return "pkr-branded-lobby-filter";
    }

    public void onCreate(Bundle bundle) {
        String string;
        VectorTournVariantType<NGTournVariantTypes> negateTournVariantTypes;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("ARG_CATEGORY_ID")) != null) {
            this.f25027s0 = string;
            q.h0(string);
            ListProvider.Filter filter = q.f40310c.w().get(string);
            if (filter != null && (negateTournVariantTypes = filter.getNegateTournVariantTypes()) != null) {
                for (NGTournVariantTypes add : negateTournVariantTypes) {
                    this.f25028t0.add(add);
                }
            }
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r1 c10 = r1.c(layoutInflater, viewGroup, false);
        this.f25029u0 = c10;
        return c10.b();
    }

    public void onDestroy() {
        t6 t6Var = this.f25030v0;
        if (t6Var != null) {
            t6Var.b();
        }
        this.f25030v0 = null;
        super.onDestroy();
        q.k();
    }

    public void onDestroyView() {
        MfPokerDelegate mfPokerDelegate = this.f25026r0;
        if (mfPokerDelegate != null) {
            mfPokerDelegate.b();
        }
        this.f25026r0 = null;
        this.f25029u0 = null;
        super.onDestroyView();
    }

    public void onResume() {
        super.onResume();
        q.r0(this.f25027s0);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        Button button;
        super.onViewCreated(view, bundle);
        r1 r1Var = this.f25029u0;
        if (!(r1Var == null || (button = r1Var.f20131e) == null)) {
            button.setOnClickListener(new j0(this));
        }
        this.f25026r0 = new b(this);
        y0(view);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public JsonArray p1() {
        return w1.H(MfLobbyService.n1().C0().get(o1()));
    }

    @NotNull
    public String q1() {
        return "pkr-branded-filter-style";
    }

    public boolean showLeftBackButton() {
        return true;
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        d.K(view, w1.L(y7.e().h(q1())));
        s activity = getActivity();
        if (activity != null) {
            g0.f28667a.N(activity, view);
        }
    }
}
