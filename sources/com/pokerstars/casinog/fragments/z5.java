package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import com.pokerstars.casinog.fragments.e7;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.z;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentTagDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.StarsWebMiniGameContainer;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.MiniGameInfo;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sd.c;
import vf.k0;
import we.b2;

public final class z5 extends w9 implements e7, FragmentTagDelegate {
    @NotNull
    public static final a K = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final HashMap<String, BaseWebViewContainer> L = new HashMap<>();
    @NotNull
    private final String I = b2.a();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            z5.L.clear();
        }
    }

    public static final class b extends StarsWebMiniGameContainer {

        /* renamed from: a  reason: collision with root package name */
        private boolean f24811a;

        public b(@NotNull String str) {
            super(str);
        }

        /* access modifiers changed from: protected */
        public boolean allowRecycling() {
            return this.f24811a;
        }

        public final void j(boolean z10) {
            this.f24811a = z10;
        }
    }

    private final void B0() {
        k0.l(3, (String) null, 2, (Object) null);
        b bVar = (b) L.remove(getParams());
        if (bVar != null) {
            bVar.j(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void E0(z5 z5Var) {
        z5Var.B0();
    }

    /* access modifiers changed from: private */
    public static final void F0() {
    }

    public String C0() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString(this.I);
        }
        return null;
    }

    @NotNull
    public final z5 D0(MiniGameInfo miniGameInfo, @NotNull String str) {
        z5 z5Var = new z5();
        Bundle arguments = z5Var.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString(z5Var.I, str);
        z5Var.setArguments(arguments);
        if (miniGameInfo == null || z5Var.init(miniGameInfo) == null) {
            z5Var.init();
        }
        return z5Var;
    }

    public void I() {
        e7.a.a(this);
    }

    public void R(boolean z10) {
        if (z10) {
            B0();
            return;
        }
        ArrayList arrayList = new ArrayList(2);
        MessageBoxFragment.AlertScreenButton alertScreenButton = new MessageBoxFragment.AlertScreenButton(z2.r("TXTMOB_Leave", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), WebComponentsConstants.LEAVE, new x5(this));
        MessageBoxFragment.AlertScreenButton alertScreenButton2 = new MessageBoxFragment.AlertScreenButton(z2.f31909a.b(), mpsrvConstants.PYRBEButtonNameCancel, new y5());
        arrayList.add(alertScreenButton);
        arrayList.add(alertScreenButton2);
        g3.F(b8.K0(new b8(), z2.r("TXTCLI_The_Deal", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), z2.r("TXTMOB_Are_you_sure_you_want_to_leave_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false, arrayList, Boolean.TRUE, 0, 32, (Object) null), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
        sd.a.h("sn.prompt.leave-table-prompt");
    }

    public void close() {
        B0();
    }

    public String getUniqueCustomFragmentTag() {
        return C0();
    }

    @NotNull
    public BaseWebViewContainer getWebViewContainer() {
        String params = getParams();
        HashMap<String, BaseWebViewContainer> hashMap = L;
        BaseWebViewContainer baseWebViewContainer = hashMap.get(params);
        if (baseWebViewContainer == null) {
            baseWebViewContainer = null;
        }
        if (baseWebViewContainer != null) {
            return baseWebViewContainer;
        }
        b bVar = new b(getParams());
        hashMap.put(params, bVar);
        return bVar;
    }

    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        if (bundle == null) {
            sd.a.h("sn.the-deal");
            if (MfRAMService.R1().P3()) {
                str = "pm";
            } else {
                str = "rm";
            }
            String lowerCase = z.f31853c.q().getCode().toLowerCase(Locale.ROOT);
            c cVar = c.f28159a;
            cVar.C("game-thedeal-" + str + "-" + lowerCase);
        }
    }

    public void onLogout() {
        K.a();
    }

    public void r0(boolean z10) {
    }
}
