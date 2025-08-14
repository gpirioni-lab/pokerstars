package com.pokerstars.casinog.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.google.gson.JsonObject;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.r8;
import com.pokerstars.mf.s8;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.v;
import com.pokerstars.mf.w;
import com.pokerstars.mf.x8;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import java.net.URL;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.q0;

public final class xd extends q {
    @NotNull
    public static final a Q = new a((DefaultConstructorMarker) null);
    private JsonObject O;
    private int P;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final xd a() {
            return new xd();
        }
    }

    public static final class b extends x8.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f24749a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ xd f24750b;

        b(boolean z10, xd xdVar) {
            this.f24749a = z10;
            this.f24750b = xdVar;
        }

        /* access modifiers changed from: private */
        public static final void d(xd xdVar) {
            g3.f(xdVar, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
        }

        private final void e(AlertDialog alertDialog, int i10, String str) {
            Button button = alertDialog.getButton(i10);
            if (button != null) {
                button.setText(z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
        }

        public void a(@NotNull v vVar) {
            this.f24750b.shouldClose();
            f0.M.postDelayed(new yd(this.f24750b), 25);
        }

        public void b(@NotNull v vVar) {
            if (this.f24749a) {
                e(vVar, -2, "TXTCLI_Cancel");
            }
            e(vVar, -3, "TXTCLI_Retry");
            e(vVar, -1, "TXTCLI_Install");
        }
    }

    private final x8 E0() {
        List<URL> e10 = r8.e(this.O);
        boolean z10 = true;
        if (!(!e10.isEmpty())) {
            return null;
        }
        if (this.P != 1) {
            z10 = false;
        }
        x8 x8Var = new x8(requireContext(), z10, e10, new b(z10, this));
        x8Var.setTitle(z2.r("TXTMOB_Update_is_available", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        return x8Var;
    }

    @NotNull
    public static final xd F0() {
        return Q.a();
    }

    @NotNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return FragmentDelegate.ScreenOrientation.DEFAULT;
    }

    @NotNull
    public String i0() {
        return "sn.update.download";
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        JsonObject b10 = s8.f31657a.b(requireContext());
        this.O = b10;
        this.P = r8.b(b10);
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (!q0.d()) {
            x8 E0 = E0();
            if (E0 != null) {
                E0.show();
                E0.s();
            }
        } else if (w.f31748c.r()) {
            q0.g(requireContext());
            if (this.P != 2) {
                g3.h(this, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
            }
        }
        return null;
    }

    public boolean shouldClose() {
        return this.P != 2;
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return null;
    }
}
