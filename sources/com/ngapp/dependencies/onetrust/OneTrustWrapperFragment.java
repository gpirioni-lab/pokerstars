package com.ngapp.dependencies.onetrust;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.m;
import androidx.fragment.app.s;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.pokerstars.casinog.fragments.q;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import gf.j;
import jf.l;
import jf.n0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import le.i0;
import org.jetbrains.annotations.NotNull;
import uk.pokerstars.casino.R;
import we.g0;
import we.z;

public final class OneTrustWrapperFragment extends q implements i0 {
    @NotNull
    public static final a S = new a((DefaultConstructorMarker) null);
    private boolean O;
    /* access modifiers changed from: private */
    @NotNull
    public final String P = "OT_";
    /* access modifiers changed from: private */
    @NotNull
    public final String Q = OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG;
    @NotNull
    private final FragmentManager.k R = new b(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OneTrustWrapperFragment a(boolean z10) {
            OneTrustWrapperFragment oneTrustWrapperFragment = new OneTrustWrapperFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("banner", z10);
            oneTrustWrapperFragment.setArguments(bundle);
            return oneTrustWrapperFragment;
        }
    }

    public static final class b extends FragmentManager.k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ OneTrustWrapperFragment f21287a;

        b(OneTrustWrapperFragment oneTrustWrapperFragment) {
            this.f21287a = oneTrustWrapperFragment;
        }

        /* access modifiers changed from: private */
        public static final void b(Fragment fragment, OneTrustWrapperFragment oneTrustWrapperFragment, Point point) {
            Window window;
            int i10;
            Window window2;
            WindowManager.LayoutParams attributes;
            Integer Y = d.Y(w1.L(y7.e().h("privacy-popup-style")), "width");
            if (Y != null) {
                int intValue = Y.intValue();
                Dialog dialog = ((m) fragment).getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    s activity = oneTrustWrapperFragment.getActivity();
                    if (activity == null || (window2 = activity.getWindow()) == null || (attributes = window2.getAttributes()) == null) {
                        i10 = point.y;
                    } else {
                        i10 = attributes.height;
                    }
                    window.setLayout(intValue, i10);
                }
            }
        }

        public void onFragmentViewCreated(@NotNull FragmentManager fragmentManager, @NotNull Fragment fragment, @NotNull View view, Bundle bundle) {
            boolean z10;
            View view2;
            String tag = fragment.getTag();
            boolean z11 = false;
            if (tag != null) {
                z10 = r.R(tag, this.f21287a.Q, false, 2, (Object) null);
            } else {
                z10 = false;
            }
            String tag2 = fragment.getTag();
            if (tag2 != null) {
                z11 = r.R(tag2, this.f21287a.P, false, 2, (Object) null);
            }
            if (!z11) {
                return;
            }
            if (g0.F() && !g0.z()) {
                View view3 = fragment.getView();
                if (view3 != null) {
                    OneTrustWrapperFragment oneTrustWrapperFragment = this.f21287a;
                    Point t10 = g0.t(view3.getContext());
                    if (fragment instanceof m) {
                        f0.M.post(new tc.b(fragment, oneTrustWrapperFragment, t10));
                    }
                    view3.setLayoutParams(new FrameLayout.LayoutParams(-1, t10.y, 49));
                }
            } else if (g0.D() && z10 && k1.DEVICE_IN_ONE_TRUST_DIALOG_SIZE_FIX_LIST.on() && (view2 = fragment.getView()) != null) {
                g0 g0Var = g0.f28667a;
                view2.setLayoutParams(new FrameLayout.LayoutParams(-1, g0Var.m(view2.getContext()).height() - g0Var.i(view2.getResources()), 49));
            }
        }
    }

    static final class c extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f21288l = new c();

        c() {
            super(0);
        }

        public final void invoke() {
            ke.a.f26474a.a();
        }
    }

    public void Q() {
        g3.h(this, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
    }

    @NotNull
    public String getStyleName() {
        return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
    }

    @NotNull
    public String i0() {
        return "sn.privacy-center";
    }

    public void onAttach(@NotNull Context context) {
        FragmentManager supportFragmentManager;
        requireActivity().getLifecycle().a(new OneTrustWrapperFragment$onAttach$1(ff.a.f38392a.a().k(), this));
        super.onAttach(context);
        s activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            supportFragmentManager.q1(this.R, false);
        }
    }

    public void onCreate(Bundle bundle) {
        boolean z10;
        Class<n0> cls = n0.class;
        super.onCreate(bundle);
        j k10 = ff.a.f38392a.a().k();
        if (k10 != null) {
            k10.b(this);
        }
        s activity = getActivity();
        if (activity != null && !this.O) {
            Bundle arguments = getArguments();
            boolean z11 = false;
            if (arguments == null || !arguments.getBoolean("banner", false)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                if (k10 != null && k10.f()) {
                    z11 = true;
                }
                if (z11) {
                    k10.e(activity);
                    z.b(c.f21288l);
                } else {
                    g3.h(this, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
                    l.a aVar = l.f38944o;
                    if (Intrinsics.a(aVar.a().i0(), cls)) {
                        aVar.a().g0(cls);
                    }
                }
            } else if (k10 != null) {
                k10.k(activity);
            }
            this.O = true;
        }
    }

    public void onDestroy() {
        j k10 = ff.a.f38392a.a().k();
        if (k10 != null) {
            k10.h(this);
        }
        super.onDestroy();
    }

    public void onDetach() {
        FragmentManager supportFragmentManager;
        s activity = getActivity();
        if (!(activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null)) {
            supportFragmentManager.J1(this.R);
        }
        super.onDetach();
    }

    public void onFragmentFocusChanged(boolean z10) {
        Window window;
        super.onFragmentFocusChanged(z10);
        s activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setNavigationBarColor(androidx.core.content.a.getColor(activity, R.color.starsBlack));
        }
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return null;
    }
}
