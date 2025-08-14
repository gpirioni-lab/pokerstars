package com.pokerstars.casinog.fragments;

import ag.q;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.s;
import b0.f;
import b0.h;
import com.pokerstars.mf.MfDialogServiceDelegate;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.ScreenType;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.mpsrvConstants;
import hf.i;
import hf.u0;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.o1;
import org.jetbrains.annotations.NotNull;

public final class w1 extends p {
    @NotNull
    public static final a Q = new a((DefaultConstructorMarker) null);
    private static int R;
    private MfDialogServiceDelegate K;
    private boolean L;
    @NotNull
    private final androidx.activity.result.c<String[]> O = registerForActivityResult(new f(), new p1(this));
    @NotNull
    private androidx.activity.result.c<Intent> P = registerForActivityResult(new h(), new q1(this));

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Navigator.PresentationRequest a() {
            return new Navigator.PresentationRequest(ScreenType.DIALOG, new w1(), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, (Class) null, (Object) null, 56, (DefaultConstructorMarker) null);
        }
    }

    public static final class b extends MfDialogServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w1 f24677a;

        b(w1 w1Var) {
            this.f24677a = w1Var;
        }

        public void c(int i10, @NotNull String str) {
            if (i10 != 110) {
                return;
            }
            if (Intrinsics.a(str, "EVENT_LEAVE_ACCEPTED")) {
                this.f24677a.O0();
            } else if (Intrinsics.a(str, "EVENT_LEAVE_CANCELED")) {
                this.f24677a.dismissAllowingStateLoss();
            }
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ w1 f24678l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(w1 w1Var) {
            super(0);
            this.f24678l = w1Var;
        }

        @NotNull
        public final String invoke() {
            ArrayList H0 = this.f24678l.M0();
            return "Permission request stack overflow: " + H0;
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ boolean f24679l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Map.Entry<String, Boolean> f24680m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(boolean z10, Map.Entry<String, Boolean> entry) {
            super(0);
            this.f24679l = z10;
            this.f24680m = entry;
        }

        @NotNull
        public final String invoke() {
            String str = this.f24679l ? "granted" : "declined";
            String key = this.f24680m.getKey();
            return "Permission " + str + ": " + key;
        }
    }

    private final void J0() {
        s activity = getActivity();
        if (activity == null) {
            return;
        }
        if (!q.E(activity, M0())) {
            q.j(this, this.P);
            this.L = true;
        } else if (!MfRAMService.R1().A3()) {
            S0();
        } else {
            O0();
        }
    }

    private final void K0() {
        if (!this.L && !g3.W("geo-permission-dialog-tag") && !g3.W("location-settings-dialog-tag")) {
            J0();
        }
    }

    /* access modifiers changed from: private */
    public final ArrayList<String> M0() {
        ArrayList<String> arrayList = new ArrayList<>();
        s activity = getActivity();
        if (activity != null) {
            for (String str : com.pokerstars.mpsrv.impl.a.a()) {
                if (androidx.core.content.a.checkSelfPermission(activity, str) != 0) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    private final void N0() {
        dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public final void O0() {
        if (R > 4) {
            T0(true);
            a3.J(a3.f30956a, this, (com.pokerstars.mf.f) null, (e) null, (com.pokerstars.mf.f[]) null, new c(this), 7, (Object) null);
            return;
        }
        this.O.a(M0().toArray(new String[0]));
    }

    /* access modifiers changed from: private */
    public static final void P0(w1 w1Var, Map map) {
        boolean z10 = true;
        for (Map.Entry entry : map.entrySet()) {
            boolean booleanValue = ((Boolean) entry.getValue()).booleanValue();
            if (!z10 || !booleanValue) {
                z10 = false;
            } else {
                z10 = true;
            }
            a3.v(a3.f30956a, w1Var, com.pokerstars.mf.f.GEO_LOC, (e) null, (com.pokerstars.mf.f[]) null, new d(booleanValue, entry), 6, (Object) null);
        }
        if (z10) {
            R++;
            w1Var.K0();
            R--;
            return;
        }
        w1Var.X0();
    }

    /* access modifiers changed from: private */
    public static final void Q0(w1 w1Var, androidx.activity.result.a aVar) {
        if (aVar.b() == -1) {
            w1Var.L = false;
            if (aVar.b() == -1) {
                Authorization.missingLocationPermissionResolved();
                w1Var.dismissAllowingStateLoss();
                return;
            }
            U0(w1Var, false, 1, (Object) null);
        }
    }

    private final boolean R0(s sVar, ArrayList<String> arrayList) {
        for (String j10 : arrayList) {
            if (androidx.core.app.b.j(sVar, j10)) {
                return true;
            }
        }
        return false;
    }

    private final void S0() {
        MfRAMService.R1().n6(true);
        if (!(g3.m() instanceof n1)) {
            i.j().g(this, u0.I("sn.prompt-justify-geo-location"));
        }
    }

    private final void T0(boolean z10) {
        s activity = getActivity();
        if (activity != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.f31909a.b(), mpsrvConstants.PYRBEButtonNameCancel, new r1(this)));
            arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Settings", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "settings", new s1(z10, activity, this)));
            b8 K0 = b8.K0(new b8(), f0.A0().getAppName(), z2.r("TXTMOB_Location_Services_on_your_devi_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), true, arrayList, Boolean.FALSE, 0, 32, (Object) null);
            K0.setUniqueCustomFragmentTag("location-settings-dialog-tag");
            g3.K(K0, this, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
        }
    }

    static /* synthetic */ void U0(w1 w1Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        w1Var.T0(z10);
    }

    /* access modifiers changed from: private */
    public static final void V0(w1 w1Var) {
        w1Var.N0();
    }

    /* access modifiers changed from: private */
    public static final void W0(boolean z10, s sVar, w1 w1Var) {
        if (z10) {
            q.B(sVar);
        } else {
            w1Var.J0();
        }
    }

    private final void X0() {
        boolean z10;
        String str;
        String str2;
        String str3;
        s activity = getActivity();
        if (activity != null) {
            ArrayList<String> M0 = M0();
            String appName = f0.A0().getAppName();
            if (M0.contains("android.permission.ACCESS_FINE_LOCATION") || M0.contains("android.permission.ACCESS_COARSE_LOCATION")) {
                z10 = true;
            } else {
                z10 = false;
            }
            ArrayList arrayList = new ArrayList();
            if (R0(activity, M0)) {
                arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.f31909a.k(), mpsrvConstants.PYRBEButtonNameOk, new t1(this)));
                if (z10) {
                    str3 = "TXTMOB_Your_location_can_then_be_used_ELL";
                } else {
                    str3 = "TXTMOB_Nearby_devices_can_be_used_to__ELL";
                }
                str = z2.r(str3, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            } else {
                arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Settings", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "settings", new u1(activity)));
                if (z10) {
                    str2 = "TXTMOB_Location_Services_on_your_devi_ELL";
                } else {
                    str2 = "TXTMOB_Nearby_Device_Permission_has_n_ELL";
                }
                str = z2.r(str2, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            }
            arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.f31909a.b(), mpsrvConstants.PYRBEButtonNameCancel, new v1(this)));
            b8 K0 = b8.K0(new b8(), appName, str, true, arrayList, Boolean.FALSE, 0, 32, (Object) null);
            K0.setUniqueCustomFragmentTag("geo-permission-dialog-tag");
            g3.K(K0, this, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void Y0(w1 w1Var) {
        w1Var.J0();
    }

    /* access modifiers changed from: private */
    public static final void Z0(s sVar) {
        q.B(sVar);
    }

    /* access modifiers changed from: private */
    public static final void a1(w1 w1Var) {
        w1Var.N0();
    }

    @NotNull
    public final String L0() {
        return "sn.prompt-geo-location";
    }

    public void dismissAllowingStateLoss() {
        super.dismissAllowingStateLoss();
        g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.K = new b(this);
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        sd.a.h(L0());
        return layoutInflater.inflate(o1.fragment_geolocation, viewGroup, false);
    }

    public void onDestroy() {
        MfDialogServiceDelegate mfDialogServiceDelegate = this.K;
        if (mfDialogServiceDelegate != null) {
            mfDialogServiceDelegate.b();
        }
        this.K = null;
        super.onDestroy();
    }

    public void onResume() {
        super.onResume();
        K0();
    }

    /* access modifiers changed from: protected */
    public t6 y0() {
        return null;
    }
}
