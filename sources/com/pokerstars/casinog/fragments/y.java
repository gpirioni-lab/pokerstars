package com.pokerstars.casinog.fragments;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.z;
import be.d;
import com.plaid.internal.f;
import com.pokerstars.casinog.views.MfInfoLabelView;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import od.i;
import org.jetbrains.annotations.NotNull;
import we.f0;

public final class y extends d {
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    public static final a f24751g0 = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final y a(@NotNull wf.b bVar) {
            y yVar = new y();
            Bundle bundle = new Bundle();
            bundle.putSerializable("ARG_DOCUMENT_TYPE", bVar);
            yVar.setArguments(bundle);
            return yVar;
        }
    }

    static final class b extends t implements Function1<wf.b, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ y f24752l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(y yVar) {
            super(1);
            this.f24752l = yVar;
        }

        public final void a(@NotNull wf.b bVar) {
            z.c(this.f24752l, "blacklistCheckRequestKey", androidx.core.os.d.a(sk.y.a("SELECTED_DOCUMENT_TYPE", bVar)));
            g3.h(this.f24752l, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((wf.b) obj);
            return Unit.f39065a;
        }
    }

    static final class c extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ y f24753l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(y yVar) {
            super(0);
            this.f24753l = yVar;
        }

        public final void invoke() {
            this.f24753l.f1();
        }
    }

    private final ArrayList<wf.b> c1() {
        ArrayList<wf.b> arrayList = new ArrayList<>();
        arrayList.add(wf.b.UnifiedCivilNumber);
        arrayList.add(wf.b.PersonalIdentificationNumber);
        arrayList.add(wf.b.PersonalNumberOfForeigner);
        return arrayList;
    }

    private final wf.b d1() {
        Object obj;
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            obj = arguments.getSerializable("ARG_DOCUMENT_TYPE", wf.b.class);
        } else {
            Serializable serializable2 = arguments.getSerializable("ARG_DOCUMENT_TYPE");
            if (serializable2 instanceof wf.b) {
                serializable = serializable2;
            }
            obj = (wf.b) serializable;
        }
        return (wf.b) obj;
    }

    /* access modifiers changed from: private */
    public static final void e1(y yVar) {
        g3.h(yVar, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void f1() {
        f0.k(f0.f28664a, z2.r("TXTCLI_UCN_EGNX_For_permanent_residen_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10 + 10 + z2.r("TXTCLI_PNF_LNCHX_If_you_are_not_a_lon_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10 + 10 + z2.r("TXTCLI_PINX_This_is_a_number_issued_t_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), true, z2.r("TXTCLI_PIN_types", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false, false, "@info-dialog-style", getTag(), (Navigator.DialogPriority) null, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BANK_VALUE, (Object) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public od.b<?> I0() {
        return new i(c1(), d1(), (Object) null, new b(this), 4, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    public od.b<?> J0() {
        return null;
    }

    public boolean Z0() {
        return false;
    }

    @NotNull
    public String getTitleText() {
        return z2.r("TXTCLI_Your_PIN_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    @NotNull
    public String i0() {
        return "sn.native.signup.blacklistcheck.documenttypepick";
    }

    public boolean onBackPressed() {
        ld.f0.M.postDelayed(new x(this), 25);
        return true;
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        MfInfoLabelView N0 = N0();
        if (N0 != null) {
            N0.setVisibility(0);
            N0.b(z2.r("TXTCLI_Personal_Identification_Number_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), new c(this));
        }
    }
}
