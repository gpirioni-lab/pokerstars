package com.pokerstars.casinog.fragments;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebChromeClient;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.pokerstars.casinog.views.MfWebView;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.MfStarsCRM;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.q;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.utils.Finishable;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.Error;
import hf.i;
import hf.u0;
import java.lang.ref.WeakReference;
import jf.h0;
import ld.m1;
import ld.o1;
import we.g0;
import we.i2;
import we.j;
import we.k2;
import we.p1;

public class h8 extends q implements View.OnClickListener {
    private final q O = new q();
    private MfWebView P;

    class a extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WeakReference f24104a;

        a(WeakReference weakReference) {
            this.f24104a = weakReference;
        }

        public void J() {
            h8 h8Var;
            if (k1.RESET_TO_LOBBY_ON_LOGOUT.off() && (h8Var = (h8) this.f24104a.get()) != null) {
                g3.f(h8Var, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H0() {
        g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I0(Object obj, Object obj2, Error error) {
        String str;
        if (error == null && j.f(p1.u(obj2)) && (str = (String) obj2) != null && !str.equals(this.P.getUrl())) {
            this.P.loadUrl(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J0(String str) {
        MfStarsCRM.o().C(str, new Point(g0.G(this.P.getWidth()), g0.G(this.P.getHeight())), new g8(this));
    }

    public static h8 K0() {
        return new h8();
    }

    private void L0(Context context) {
        MfWebView mfWebView = this.P;
        if (mfWebView != null && mfWebView.getHasCrashed()) {
            this.P = i2.m(this.P, context, this);
        }
    }

    @NonNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return FragmentDelegate.ScreenOrientation.DEFAULT;
    }

    @Nullable
    public Class<? extends Finishable> getStateToFinishOnDismiss() {
        return h0.class;
    }

    @NonNull
    public String i0() {
        return "sn.deposit-postlogin";
    }

    @SuppressLint({"NonConstantResourceId"})
    public void onClick(View view) {
        if (view.getId() == m1.plp_btn_deposit) {
            i.j().g((Fragment) null, u0.I("sn.deposit"));
        } else if (view.getId() == m1.plp_btn_cancel) {
            g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!MfRAMService.R1().B3()) {
            g3.e(this, Navigator.AnimationType.NONE);
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 0;
        View inflate = layoutInflater.inflate(o1.fragment_post_login_popup, viewGroup, false);
        MfWebView mfWebView = (MfWebView) inflate.findViewById(m1.plp_promo);
        this.P = mfWebView;
        if (mfWebView != null) {
            if (k1.PLP_PROMO.off()) {
                this.P.setVisibility(8);
            } else {
                this.P.getSettings().setJavaScriptEnabled(true);
                this.P.setWebViewClient(k2.c(this, false, (k2.a) null));
                this.P.setWebChromeClient(new WebChromeClient());
                this.P.setWebViewCrashListener(new e8(this));
                this.O.e(this.P);
                String Z2 = MfLobbyService.n1().Z2();
                if (Z2 != null) {
                    this.P.post(new f8(this, Z2));
                }
            }
        }
        TextView textView = (TextView) inflate.findViewById(m1.plp_title);
        if (textView != null) {
            textView.setText(z2.n("TXTCLI_WELCOME_BACK"));
        }
        TextView textView2 = (TextView) inflate.findViewById(m1.plp_username);
        if (textView2 != null) {
            textView2.setText(MfRAMService.R1().x2());
        }
        TextView textView3 = (TextView) inflate.findViewById(m1.plp_info);
        String charSequence = f1.f(z.f31853c.o(), true).toString();
        if (textView3 != null) {
            textView3.setText(z2.o("TXTMOB_Your_balance_is_N0_Would_you_l_ELL", charSequence));
        }
        Button button = (Button) inflate.findViewById(m1.plp_btn_deposit);
        if (button != null) {
            button.setText(z2.n("TXTCLI_Deposit"));
            button.setOnClickListener(this);
        }
        Button button2 = (Button) inflate.findViewById(m1.plp_btn_cancel);
        if (button2 != null) {
            button2.setText(z2.n("TXTCLI_Not_Now"));
            button2.setOnClickListener(this);
        }
        View findViewById = inflate.findViewById(m1.postLoginBadges);
        if (findViewById != null) {
            if (!k1.TRUST_ICON.on()) {
                i10 = 4;
            }
            findViewById.setVisibility(i10);
        }
        d.L(inflate.findViewById(m1.plp_main_layout), w1.L(y7.e().h("post-login-popup-style")), true);
        return inflate;
    }

    public void onDestroyView() {
        this.O.e((MfWebView) null);
        this.P.stopLoading();
        this.P.loadUrl(WebComponentsConstants.ABOUT_BLANK);
        super.onDestroyView();
    }

    public void onResume() {
        super.onResume();
        L0(getContext());
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        Window window;
        super.onViewCreated(view, bundle);
        s activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setBackgroundDrawableResource(17301673);
        }
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return new a(new WeakReference(this));
    }
}
