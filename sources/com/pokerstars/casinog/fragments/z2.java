package com.pokerstars.casinog.fragments;

import ae.e1;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.fragment.app.s;
import com.google.android.material.textfield.TextInputEditText;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.Error;
import com.pokerstars.mppoker.HomeGamesProvider;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.UserInfo;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.i2;
import we.p1;

public final class z2 extends q implements NavigationBarDelegate {
    @NotNull
    public static final a Q = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public e1 O;
    private vf.c P = new b(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final z2 a(String str, String str2) {
            z2 z2Var = new z2();
            if (!(str == null || str2 == null)) {
                Bundle bundle = new Bundle();
                bundle.putString("ARG_CLUB_ID", str);
                bundle.putString("ARG_INVITE_CODE", str2);
                z2Var.setArguments(bundle);
            }
            return z2Var;
        }
    }

    public static final class b implements vf.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z2 f24802a;

        b(z2 z2Var) {
            this.f24802a = z2Var;
        }

        /* access modifiers changed from: private */
        public static final void e(z2 z2Var) {
            z2Var.shouldClose();
        }

        public void a() {
        }

        public void b(@NotNull Error error) {
            z2.S0(this.f24802a, error.getMessage(), (Runnable) null, 2, (Object) null);
        }

        public void c(long j10) {
            vf.e.f40132a.h();
            this.f24802a.R0(com.pokerstars.mf.z2.r("TXTMOB_Your_application_has_been_rece_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), new a3(this.f24802a));
        }
    }

    public static final class c extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z2 f24803a;

        c(z2 z2Var) {
            this.f24803a = z2Var;
        }

        public void a(@NotNull String str) {
            this.f24803a.P0();
        }
    }

    public static final class d extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z2 f24804a;

        d(z2 z2Var) {
            this.f24804a = z2Var;
        }

        public void a(@NotNull String str) {
            this.f24804a.P0();
        }
    }

    public static final class e extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z2 f24805a;

        e(z2 z2Var) {
            this.f24805a = z2Var;
        }

        public void a(@NotNull String str) {
            this.f24805a.P0();
        }
    }

    public static final class f implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z2 f24806a;

        f(z2 z2Var) {
            this.f24806a = z2Var;
        }

        /* access modifiers changed from: private */
        public static final void c(Object obj, View view) {
            nf.d.o(obj.toString());
        }

        public void a(Object obj, Object obj2, com.pokerstars.mpsrv.Error error) {
            e1 I0;
            TextView textView;
            if (error == null && obj2 != null && this.f24806a.isResumed() && (I0 = this.f24806a.O) != null && (textView = I0.f19408p) != null) {
                textView.setOnClickListener(new b3(obj2));
            }
        }
    }

    @NotNull
    public static final z2 L0(String str, String str2) {
        return Q.a(str, str2);
    }

    /* access modifiers changed from: private */
    public static final void M0(z2 z2Var, CompoundButton compoundButton, boolean z10) {
        z2Var.P0();
    }

    /* access modifiers changed from: private */
    public static final void N0(e1 e1Var, z2 z2Var, View view) {
        long j10;
        try {
            j10 = Long.parseLong(String.valueOf(e1Var.f19397e.getText()));
        } catch (NumberFormatException unused) {
            j10 = 0;
        }
        String valueOf = String.valueOf(e1Var.f19398f.getText());
        String valueOf2 = String.valueOf(e1Var.f19399g.getText());
        HomeGamesProvider e10 = vf.e.f40132a.e(z2Var.P);
        if (e10 != null) {
            e10.joinHomeClub(j10, valueOf, valueOf2);
        }
    }

    /* access modifiers changed from: private */
    public static final void O0(z2 z2Var, View view) {
        z2Var.shouldClose();
    }

    /* access modifiers changed from: private */
    public final void P0() {
        boolean z10;
        boolean z11;
        e1 e1Var = this.O;
        if (e1Var != null) {
            Button button = e1Var.f19395c;
            Editable text = e1Var.f19397e.getText();
            boolean z12 = false;
            if (text == null || r.E(text)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                Editable text2 = e1Var.f19398f.getText();
                if (text2 == null || r.E(text2)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11 && e1Var.f19406n.isChecked()) {
                    z12 = true;
                }
            }
            button.setEnabled(z12);
        }
    }

    /* access modifiers changed from: private */
    public static final void Q0(z2 z2Var) {
        g3.h(z2Var, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void R0(String str, Runnable runnable) {
        MessageBoxFragment.AlertScreenButton alertScreenButton = new MessageBoxFragment.AlertScreenButton(com.pokerstars.mf.z2.r("TXTCLI_OK", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), mpsrvConstants.PYRBEButtonNameOk, runnable);
        ArrayList arrayList = new ArrayList();
        arrayList.add(alertScreenButton);
        g3.B(new MessageBoxFragment().init((String) null, str, (List<MessageBoxFragment.AlertScreenButton>) arrayList, ""), this, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, 8, (Object) null);
    }

    static /* synthetic */ void S0(z2 z2Var, String str, Runnable runnable, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            runnable = null;
        }
        z2Var.R0(str, runnable);
    }

    public /* synthetic */ List getLeftButtons() {
        return com.pokerstars.mpbba.api.e.a(this);
    }

    public NavigationBarDelegate getNavigationBarDelegate() {
        return this;
    }

    public /* synthetic */ List getRightButtons() {
        return com.pokerstars.mpbba.api.e.b(this);
    }

    @NotNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return FragmentDelegate.ScreenOrientation.DEFAULT;
    }

    @NotNull
    public String getStyleName() {
        return g0.F() ? StyleConstants.StyleNames.PLATFORM_STYLE : "@platform-screen-full-screen";
    }

    public String getTitleText() {
        return com.pokerstars.mf.z2.r("TXTCLI_Join_a_Poker_Club", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    public /* synthetic */ View getTitleView() {
        return com.pokerstars.mpbba.api.e.d(this);
    }

    @NotNull
    public String i0() {
        return "sn.join.club";
    }

    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        s activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(4);
        }
    }

    @NotNull
    @SuppressLint({"ClickableViewAccessibility"})
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        e1 c10 = e1.c(layoutInflater, viewGroup, false);
        this.O = c10;
        return c10.b();
    }

    public void onDestroyView() {
        if (this.O != null) {
            i2.l(getView());
        }
        this.P = null;
        this.O = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        String str;
        String string;
        String string2;
        super.onViewCreated(view, bundle);
        P0();
        e1 e1Var = this.O;
        if (e1Var != null) {
            e1Var.f19397e.setHint(com.pokerstars.mf.z2.r("TXTCLI_Club_ID", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            e1Var.f19397e.addTextChangedListener(new c(this));
            e1Var.f19398f.setHint(com.pokerstars.mf.z2.r("TXTCLI_Invitation_Code", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            e1Var.f19398f.addTextChangedListener(new d(this));
            TextInputEditText textInputEditText = e1Var.f19399g;
            String r10 = com.pokerstars.mf.z2.r("TXTCLI_Your_Name", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            String r11 = com.pokerstars.mf.z2.r("TXTCLI_Optional", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            textInputEditText.setHint(r10 + " (" + r11 + ")");
            e1Var.f19399g.addTextChangedListener(new e(this));
        }
        g9.n().x("home-games-terms", PYRWebTokenType.PYRT_None, new f(this));
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 != null) {
            str = F2.getUserId();
        } else {
            str = null;
        }
        String L = r.L(com.pokerstars.mf.z2.r("TXTCLI_XbXPrivacy_NoteXX_bX_Your_name_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "</b>", "</b><br><br>", false, 4, (Object) null);
        String r12 = com.pokerstars.mf.z2.r("TXTCLI_Your_identity_to_all_club_memb_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String L2 = r.L(r12, "<b></b>", "<b>" + str + "</b>", false, 4, (Object) null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<br><br>");
        sb2.append(L2);
        String sb3 = sb2.toString();
        e1 e1Var2 = this.O;
        if (e1Var2 != null) {
            TextView textView = e1Var2.f19407o;
            textView.setText(p1.n(L + sb3));
            e1Var2.f19406n.setOnCheckedChangeListener(new w2(this));
            e1Var2.f19395c.setText(com.pokerstars.mf.z2.r("TXTCLI_Join_Club", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            e1Var2.f19394b.setText(com.pokerstars.mf.z2.r("TXTCLI_Cancel", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            e1Var2.f19395c.setOnClickListener(new x2(e1Var2, this));
            e1Var2.f19394b.setOnClickListener(new y2(this));
            Bundle arguments = getArguments();
            if (!(arguments == null || (string2 = arguments.getString("ARG_CLUB_ID")) == null)) {
                e1Var2.f19397e.setText(string2);
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null && (string = arguments2.getString("ARG_INVITE_CODE")) != null) {
                e1Var2.f19398f.setText(string);
            }
        }
    }

    public boolean shouldClose() {
        f0.M.postDelayed(new v2(this), 500);
        return true;
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("@join-club-style")));
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return null;
    }
}
