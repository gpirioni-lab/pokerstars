package com.pokerstars.casinog.fragments;

import android.annotation.SuppressLint;
import android.graphics.Point;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.pokerstars.casinog.views.MfWebView;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.MfStarsCRM;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.q;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.utils.Finishable;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRUserPrivileges;
import com.pokerstars.mpsrv.UserInfo;
import hf.i;
import hf.u0;
import jf.d;
import ld.m1;
import ld.o1;
import we.g0;
import we.j;
import we.k2;
import we.p1;

public class l3 extends q implements View.OnClickListener {
    private final q O = new q();
    private t6 P;

    class a extends t6 {
        a() {
        }

        public void J() {
            if (k1.RESET_TO_LOBBY_ON_LOGOUT.off()) {
                g3.f(l3.this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
            }
        }
    }

    class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f24238a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f24239b;

        b(TextView textView, String str) {
            this.f24238a = textView;
            this.f24239b = str;
        }

        public void Z() {
            TextView textView = this.f24238a;
            if (textView != null) {
                l3.this.O0(textView, this.f24239b);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K0() {
        g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L0(MfWebView mfWebView, Object obj, Object obj2, Error error) {
        String str;
        if (error == null && j.f(p1.u(obj2)) && (str = (String) obj2) != null && !str.equals(mfWebView.getUrl())) {
            this.O.e(mfWebView);
            mfWebView.loadUrl(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M0(FrameLayout frameLayout, MfWebView mfWebView) {
        MfStarsCRM.o().E("WELCOMESCREEN", false, new Point(g0.G(frameLayout.getWidth()), g0.G(frameLayout.getHeight())), new k3(this, mfWebView));
    }

    @NonNull
    public static l3 N0() {
        return new l3();
    }

    /* access modifiers changed from: private */
    public void O0(@NonNull TextView textView, String str) {
        textView.setText(String.format("%s %s", new Object[]{z2.o("TXTCLI_Congratulations_N0X", MfRAMService.R1().x2()), str}));
    }

    @Nullable
    public Class<? extends Finishable> getStateToFinishOnDismiss() {
        return d.class;
    }

    @NonNull
    public String i0() {
        return "sn.native.account.created";
    }

    public void onClick(View view) {
        if (view.getId() == m1.account_created_positive_btn) {
            i.j().g((Fragment) null, u0.I("sn.deposit"));
        } else if (view.getId() == m1.account_created_negative_btn) {
            g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        boolean z10;
        int i10;
        int i11 = 0;
        View inflate = layoutInflater.inflate(o1.fragment_account_created, viewGroup, false);
        SwitchCompat switchCompat = (SwitchCompat) inflate.findViewById(m1.account_created_marketing_text);
        UserInfo F2 = MfRAMService.R1().F2();
        if (F2 == null || !F2.hasUserPrivileges(PYRUserPrivileges.PYRPRV_NoMailList)) {
            z10 = false;
        } else {
            z10 = true;
        }
        int i12 = 8;
        if (switchCompat != null) {
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            switchCompat.setVisibility(i10);
            if (z10) {
                switchCompat.setText(z2.n("TXTMOB_IXd_like_to_receive_details_of_ELL"));
                switchCompat.setOnCheckedChangeListener(new h3());
            }
        }
        TextView textView = (TextView) inflate.findViewById(m1.account_created_message);
        String n10 = z2.n("TXTMOB_You_have_successfully_created__ELL");
        if (MfRAMService.R1().x2().isEmpty() || textView == null) {
            this.P = new b(textView, n10);
        } else {
            O0(textView, n10);
        }
        com.pokerstars.casinog.views.d.K(inflate, w1.L(y7.e().h("account-created-style")));
        MfWebView mfWebView = (MfWebView) inflate.findViewById(m1.account_created_webview);
        mfWebView.setBackgroundColor(0);
        mfWebView.getSettings().setJavaScriptEnabled(true);
        mfWebView.setWebViewClient(k2.c(this, false, (k2.a) null));
        mfWebView.setWebViewCrashListener(new i3(this));
        boolean k32 = MfRAMService.k3();
        if (k32) {
            i12 = 0;
        }
        mfWebView.setVisibility(i12);
        if (k32) {
            FrameLayout frameLayout = (FrameLayout) inflate.findViewById(m1.account_created_webview_layout);
            frameLayout.post(new j3(this, frameLayout, mfWebView));
        }
        Button button = (Button) inflate.findViewById(m1.account_created_positive_btn);
        if (button != null) {
            button.setOnClickListener(this);
            button.setText(z2.n("TXTCLI_Make_a_Deposit"));
        }
        TextView textView2 = (TextView) inflate.findViewById(m1.account_created_negative_btn);
        if (textView2 != null) {
            textView2.setText(z2.n("TXTCLI_Explore_PokerStars"));
            textView2.setOnClickListener(this);
        }
        View findViewById = inflate.findViewById(m1.accountCreatedBadges);
        if (textView2 != null) {
            if (!k1.TRUST_ICON.on()) {
                i11 = 4;
            }
            findViewById.setVisibility(i11);
        }
        return inflate;
    }

    public void onDestroyView() {
        t6 t6Var = this.P;
        if (t6Var != null) {
            t6Var.b();
            this.P = null;
        }
        super.onDestroyView();
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        Window window;
        super.onViewCreated(view, bundle);
        s activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setBackgroundDrawableResource(17170445);
        }
    }

    public boolean shouldClose() {
        return true;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public t6 z0() {
        return new a();
    }
}
