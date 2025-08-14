package com.pokerstars.casinog.fragments;

import ag.q;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.c;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.c;
import androidx.fragment.app.s;
import b0.f;
import b0.h;
import com.google.android.exoplayer2.C;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.pokerstars.mf.MfDialogServiceDelegate;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.o8;
import com.pokerstars.mf.s9;
import com.pokerstars.mf.t;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.StateFinishOnDismiss;
import com.pokerstars.mpbba.api.utils.Finishable;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.impl.SrvApplicationImpl;
import hf.i;
import hf.u0;
import java.util.Map;
import jf.j0;
import jf.k0;
import jf.l;
import kotlin.Pair;
import ld.f0;
import ld.j1;
import ld.m1;
import ld.o1;
import sf.e;
import we.g0;
import we.q0;

public class n2 extends p implements StateFinishOnDismiss {
    private MfDialogServiceDelegate K = null;
    /* access modifiers changed from: private */
    public FusedLocationProviderClient L;
    private s9 O = null;
    /* access modifiers changed from: private */
    public LocationCallback P;
    private Dialog Q;
    private Dialog R;
    /* access modifiers changed from: private */
    public Dialog S;
    /* access modifiers changed from: private */
    public Dialog T;
    private Dialog X;
    private Dialog Y;
    /* access modifiers changed from: private */
    public boolean Z;

    /* renamed from: a0  reason: collision with root package name */
    private boolean f24272a0;
    @Nullable

    /* renamed from: f0  reason: collision with root package name */
    private String f24273f0;
    /* access modifiers changed from: private */

    /* renamed from: g0  reason: collision with root package name */
    public boolean f24274g0 = false;

    /* renamed from: h0  reason: collision with root package name */
    private final c<Intent> f24275h0 = registerForActivityResult(new h(), new b());
    /* access modifiers changed from: private */

    /* renamed from: i0  reason: collision with root package name */
    public final c<String[]> f24276i0 = registerForActivityResult(new f(), new x1(this));

    class a extends MfDialogServiceDelegate {
        a() {
        }

        public void c(int i10, @NonNull String str) {
            if (i10 == 110) {
                str.hashCode();
                if (str.equals("EVENT_LEAVE_CANCELED")) {
                    n2.this.dismissAllowingStateLoss();
                } else if (str.equals("EVENT_LEAVE_ACCEPTED")) {
                    n2.this.f24276i0.a(q.q());
                }
            }
        }
    }

    class b implements androidx.activity.result.b<androidx.activity.result.a> {

        class a extends LocationCallback {
            a() {
            }

            public void onLocationResult(@NonNull LocationResult locationResult) {
                n2.this.L.removeLocationUpdates((LocationCallback) this);
                n2.this.P = null;
                n2.this.d1(locationResult.getLastLocation());
            }
        }

        b() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void g(DialogInterface dialogInterface, int i10) {
            n2.this.dismissAllowingStateLoss();
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void h() {
            if (n2.this.P != null) {
                e.j(n2.this.T);
                n2.this.T = null;
                n2.this.L.removeLocationUpdates(n2.this.P);
                s activity = n2.this.getActivity();
                if (activity != null) {
                    q.y(activity, (String) null, z2.n("TXTMOB_Cannot_detect_device_locationX_ELL")).setPositiveButton(17039370, (DialogInterface.OnClickListener) new s2(this)).show();
                }
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void i(Location location) {
            if (location != null) {
                n2.this.d1(location);
            } else if (n2.this.P == null) {
                n2.this.P = new a();
                s activity = n2.this.getActivity();
                if (activity != null) {
                    n2 n2Var = n2.this;
                    n2Var.T = n2Var.x1(activity);
                    n2.this.T.show();
                    f0.M.postDelayed(new r2(this), C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
                    n2.this.L.requestLocationUpdates(q.z(), n2.this.P, (Looper) null);
                }
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void j(DialogInterface dialogInterface, int i10) {
            n2.this.dismissAllowingStateLoss();
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void k(DialogInterface dialogInterface, int i10) {
            n2.this.f24274g0 = true;
            n2.this.f1();
        }

        /* renamed from: l */
        public void a(androidx.activity.result.a aVar) {
            n2.this.Z = false;
            if (aVar.b() != -1) {
                boolean h10 = b2.h("countries.rationale_cancellable");
                c.a y10 = q.y(n2.this.requireContext(), (String) null, z2.n("TXTMOB_You_must_enable_device_locatio_ELL"));
                if (h10) {
                    y10.setNegativeButton(17039360, (DialogInterface.OnClickListener) new p2(this));
                }
                n2.this.S = y10.setPositiveButton(17039370, (DialogInterface.OnClickListener) new q2(this)).create();
                n2.this.S.show();
            } else if (n2.this.L != null && androidx.core.content.a.checkSelfPermission(n2.this.requireContext(), "android.permission.ACCESS_FINE_LOCATION") == 0) {
                n2.this.L.getLastLocation().addOnSuccessListener(new o2(this));
            }
        }
    }

    private void A1() {
        if (androidx.core.app.b.j(requireActivity(), "android.permission.ACCESS_FINE_LOCATION")) {
            boolean h10 = b2.h("countries.rationale_cancellable");
            c.a y10 = q.y(requireContext(), (String) null, z2.n("TXTMOB_You_must_accept_the_permission_ELL"));
            if (h10) {
                y10.setNegativeButton(17039360, (DialogInterface.OnClickListener) new f2(this));
            }
            y10.setPositiveButton(17039370, (DialogInterface.OnClickListener) null);
            androidx.appcompat.app.c create = y10.create();
            this.Q = create;
            create.setOnShowListener(new g2(this));
            this.Q.show();
            return;
        }
        androidx.appcompat.app.c create2 = q.y(requireContext(), (String) null, z2.n("TXTMOB_You_must_enable_the_Location_p_ELL")).setNegativeButton(17039360, (DialogInterface.OnClickListener) new h2(this)).setPositiveButton(17039370, (DialogInterface.OnClickListener) null).create();
        this.R = create2;
        create2.setOnShowListener(new i2(this));
        this.R.show();
    }

    private void c1(View view) {
        s activity = getActivity();
        if (activity != null) {
            g0.M(activity, view, j1.lobby_tab_background, g0.d());
        }
    }

    /* access modifiers changed from: private */
    public void d1(@Nullable Location location) {
        s activity = getActivity();
        if (activity != null && !this.f24272a0) {
            this.f24272a0 = true;
            SrvApplicationImpl.executeAsync(new k2(this, activity, location), (Runnable) null);
        }
    }

    private void e1() {
        if (getActivity() != null) {
            String str = this.f24273f0;
            if (str == null) {
                if (t.C()) {
                    Logger.log(false, "GeolocationFragment: OnePlus issue -- Geocoder has stopped working.");
                }
                if (this.X == null) {
                    androidx.appcompat.app.c create = q.y(getActivity(), (String) null, z2.n("TXTMOB_Error_retrieving_device_locati_ELL")).setPositiveButton(17039370, (DialogInterface.OnClickListener) new d2(this)).create();
                    this.X = create;
                    create.show();
                }
            } else if (b2.s(str)) {
                dismissAllowingStateLoss();
                l j02 = l.j0();
                if (i1()) {
                    if (!k1.UNI_CLIENT.on() || o8.u()) {
                        j02.X();
                    } else {
                        j02.Z();
                    }
                } else if (h1()) {
                    j02.F();
                }
            } else if (this.Y == null) {
                androidx.appcompat.app.c create2 = q.y(getActivity(), (String) null, z2.n("TXTMOB_SorryX_your_country_is_restric_ELL")).setPositiveButton(17039370, (DialogInterface.OnClickListener) new c2(this)).create();
                this.Y = create2;
                create2.show();
            }
        }
        if (k1.UNI_CLIENT.on() && q0.c()) {
            o8.H();
        }
    }

    /* access modifiers changed from: private */
    public void f1() {
        s activity = getActivity();
        if (activity != null) {
            String[] q10 = q.q();
            if (!q.F(activity, q10)) {
                this.S = null;
                q.j(this, this.f24275h0);
                this.Z = true;
            } else if (!MfRAMService.R1().A3()) {
                z1();
            } else if (this.f24274g0) {
                this.f24276i0.a(q10);
            }
        }
    }

    private void g1() {
        if (this.Q == null && this.R == null && this.S == null && this.T == null && this.X == null && !this.Z && !this.f24272a0 && this.P == null && this.Y == null) {
            f1();
        }
    }

    private boolean h1() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("ARG_IS_LOGIN")) {
            return false;
        }
        return true;
    }

    private boolean i1() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("ARG_IS_SIGN_UP")) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j1(Object obj, Object obj2, Error error) {
        if (error != null) {
            a3.f30956a.r(this, com.pokerstars.mf.f.GEO_LOC, com.pokerstars.mf.e.ERROR, new b2(error));
        } else if (obj2 instanceof String) {
            this.f24273f0 = (String) obj2;
            this.f24272a0 = false;
            e1();
            a3.f30956a.r(this, com.pokerstars.mf.f.GEO_LOC, com.pokerstars.mf.e.SUCCESS, new z1(this));
        } else {
            a3.f30956a.r(this, com.pokerstars.mf.f.GEO_LOC, com.pokerstars.mf.e.ERROR, new a2());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k1(Activity activity, Location location) {
        q.t(activity, location, new y1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String l1() {
        return "Geolocation successful. countryCode = " + this.f24273f0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0() {
        View view = getView();
        if (view != null) {
            c1(view);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String m1() {
        return "`responseObject` is not a String";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n1(DialogInterface dialogInterface, int i10) {
        dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o1(DialogInterface dialogInterface, int i10) {
        dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p1(Map map) {
        if (!map.containsValue(Boolean.FALSE)) {
            g1();
            return;
        }
        this.R = null;
        A1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q1(DialogInterface dialogInterface, int i10) {
        LocationCallback locationCallback;
        FusedLocationProviderClient fusedLocationProviderClient = this.L;
        if (!(fusedLocationProviderClient == null || (locationCallback = this.P) == null)) {
            fusedLocationProviderClient.removeLocationUpdates(locationCallback);
            this.P = null;
        }
        dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r1(DialogInterface dialogInterface, int i10) {
        dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s1(View view) {
        this.f24274g0 = true;
        f1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t1(DialogInterface dialogInterface) {
        ((androidx.appcompat.app.c) dialogInterface).b(-1).setOnClickListener(new j2(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u1(DialogInterface dialogInterface, int i10) {
        dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v1(View view) {
        if (isAdded()) {
            q.B(requireActivity());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w1(DialogInterface dialogInterface) {
        ((androidx.appcompat.app.c) dialogInterface).b(-1).setOnClickListener(new m2(this));
    }

    /* access modifiers changed from: private */
    @NonNull
    public Dialog x1(@NonNull Context context) {
        View inflate = LayoutInflater.from(context).inflate(o1.fragment_dialog_progress, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(m1.dialog_progress_message);
        if (textView != null) {
            textView.setText(z2.n("TXTMOB_Checking_your_locationX"));
        }
        return q.x(context, -1).setNegativeButton(17039360, (DialogInterface.OnClickListener) new l2(this)).setView(inflate).create();
    }

    @NonNull
    public static n2 y1(int i10) {
        boolean z10;
        n2 n2Var = new n2();
        Bundle bundle = new Bundle();
        boolean z11 = false;
        if (i10 == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        bundle.putBoolean("ARG_IS_SIGN_UP", z10);
        if (i10 == 1) {
            z11 = true;
        }
        bundle.putBoolean("ARG_IS_LOGIN", z11);
        n2Var.setArguments(bundle);
        return n2Var;
    }

    private void z1() {
        MfRAMService.R1().n6(true);
        i.j().g(this, u0.I("sn.prompt-justify-geo-location"));
    }

    public void dismissAllowingStateLoss() {
        super.dismissAllowingStateLoss();
        g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    @Nullable
    public Class<? extends Finishable> getStateToFinishOnDismiss() {
        if (!i1() && !h1()) {
            return null;
        }
        if (i1()) {
            return k0.class;
        }
        return j0.class;
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(false);
        s activity = getActivity();
        if (activity != null) {
            this.L = LocationServices.getFusedLocationProviderClient((Activity) activity);
        }
        sd.c.f28159a.D("sn.prompt-justify-geo-location", (Pair<String, ? extends Object>) null);
        this.K = new a();
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(o1.fragment_geolocation, viewGroup, false);
    }

    public void onDestroy() {
        MfDialogServiceDelegate mfDialogServiceDelegate = this.K;
        if (mfDialogServiceDelegate != null) {
            mfDialogServiceDelegate.b();
            this.K = null;
        }
        LocationCallback locationCallback = this.P;
        if (locationCallback != null) {
            FusedLocationProviderClient fusedLocationProviderClient = this.L;
            if (fusedLocationProviderClient != null) {
                fusedLocationProviderClient.removeLocationUpdates(locationCallback);
            }
            this.P = null;
        }
        super.onDestroy();
    }

    public void onDestroyView() {
        super.onDestroyView();
        if (this.O != null) {
            y7.e().n(this.O);
            this.O = null;
        }
    }

    public void onResume() {
        Dialog dialog;
        super.onResume();
        if (!q.F(requireContext(), q.q())) {
            e.j(this.Q);
            this.Q = null;
            e.j(this.R);
            this.R = null;
        }
        g1();
        if (g0.F() && k1.RESPONSIVE_TABLET_ORIENTATION.on() && (dialog = this.Y) != null && dialog.isShowing()) {
            e.j(this.Y);
            this.Y.show();
        }
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.O = new e2(this);
        y7.e().d(this.O);
        c1(view);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public t6 y0() {
        return null;
    }
}
