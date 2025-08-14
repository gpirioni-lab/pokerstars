package com.pokerstars.casinog.fragments;

import ae.i2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.api.e;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.VectorString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import jf.t0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import ld.f0;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.z0;

public final class od extends q implements NavigationBarDelegate {
    @NotNull
    public static final a R = new a((DefaultConstructorMarker) null);
    private Authentication.Listener O;
    /* access modifiers changed from: private */
    public long P;
    private i2 Q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final od a(@NotNull ArrayList<String> arrayList) {
            od odVar = new od();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ARG_QUESTIONS", arrayList);
            odVar.setArguments(bundle);
            return odVar;
        }
    }

    public static final class b extends Authentication.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ od f24329a;

        public static final class a implements Navigator.OnCompletedListener {
            a() {
            }

            public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
                Authentication.relogin();
            }
        }

        b(od odVar) {
            this.f24329a = odVar;
        }

        public void onClearStrongAuth(long j10) {
            if (j10 == this.f24329a.P) {
                g3.f(this.f24329a, Navigator.AnimationType.SYMMETRIC, new a());
            }
        }

        public void onClearStrongAuthError(@NotNull Error error) {
            if (error.getRequestId() == this.f24329a.P) {
                this.f24329a.M0(error);
            }
        }

        public void onStrongAuthSecurityQuestionsError(@NotNull Error error) {
            if (error.getRequestId() == this.f24329a.P) {
                this.f24329a.M0(error);
            }
        }
    }

    public static final class c extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ od f24330a;

        c(od odVar) {
            this.f24330a = odVar;
        }

        public void H(@NotNull String str) {
            this.f24330a.J0();
        }
    }

    private final void I0() {
        this.O = new b(this);
    }

    /* access modifiers changed from: private */
    public final void J0() {
        g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: private */
    public static final void L0(i2 i2Var, od odVar, View view) {
        ViewGroup viewGroup;
        TextView textView;
        VectorString vectorString = new VectorString();
        int childCount = i2Var.f19655e.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = i2Var.f19655e.getChildAt(i10);
            if (childAt instanceof ViewGroup) {
                viewGroup = (ViewGroup) childAt;
            } else {
                viewGroup = null;
            }
            if (!(viewGroup == null || (textView = (TextView) viewGroup.findViewById(m1.inputText)) == null)) {
                vectorString.add(textView.getText().toString());
            }
        }
        odVar.P = Authentication.clearStrongAuth(vectorString, String.valueOf(i2Var.f19657g.getText()));
    }

    /* access modifiers changed from: private */
    public final void M0(Error error) {
        z0.i(error.getErrStr(), f0.A0().getAppName(), this, (String) null, false, (Navigator.OnCompletedListener) null, (MessageBoxFragment.AlertScreenButton) null, 120, (Object) null);
    }

    @NotNull
    /* renamed from: K0 */
    public od getNavigationBarDelegate() {
        return this;
    }

    public /* synthetic */ List getLeftButtons() {
        return e.a(this);
    }

    public /* synthetic */ List getRightButtons() {
        return e.b(this);
    }

    @NotNull
    public Class<t0> getStateToFinishOnDismiss() {
        return t0.class;
    }

    @NotNull
    public String getStyleName() {
        return g0.F() ? StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE : "@platform-screen-full-screen";
    }

    @NotNull
    public String getTitleText() {
        return y6.f(i0());
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    @NotNull
    public String i0() {
        return "sn.account-strong-auth";
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ArrayList<String> stringArrayList;
        i2 i2Var;
        ScrollView b10;
        ViewGroup viewGroup2;
        this.Q = i2.c(layoutInflater, viewGroup, false);
        Bundle arguments = getArguments();
        if (!(arguments == null || (stringArrayList = arguments.getStringArrayList("ARG_QUESTIONS")) == null || (i2Var = this.Q) == null || (b10 = i2Var.b()) == null || (viewGroup2 = (ViewGroup) b10.findViewById(m1.questionsList)) == null)) {
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                TextInputLayout textInputLayout = (TextInputLayout) layoutInflater.inflate(o1.strong_auth_item, viewGroup2, false);
                textInputLayout.setHint((CharSequence) it.next());
                viewGroup2.addView(textInputLayout);
            }
        }
        i2 i2Var2 = this.Q;
        if (i2Var2 != null) {
            return i2Var2.b();
        }
        return null;
    }

    public void onDestroyView() {
        Authentication.Listener listener = this.O;
        if (listener != null) {
            listener.delete();
        }
        this.O = null;
        this.Q = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        i2 i2Var = this.Q;
        if (i2Var != null) {
            TextView textView = i2Var.f19652b;
            s0 s0Var = s0.f39155a;
            textView.setText(String.format("%s %s", Arrays.copyOf(new Object[]{z2.r("TXTCLI_There_have_been_too_many_conse_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), z2.r("TXTCLI_For_added_securityX_you_must_c_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null)}, 2)));
            Button button = i2Var.f19654d;
            button.setText(z2.r("TXTCLI_Proceed", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            button.setOnClickListener(new nd(i2Var, this));
        }
        I0();
    }

    public boolean shouldClose() {
        return true;
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        i2 i2Var = this.Q;
        if (i2Var != null) {
            JsonObject L = w1.L(y7.e().h("strong-auth-style"));
            d.K(view, L);
            if (i2Var.f19655e.getChildCount() > 0) {
                JsonObject L2 = w1.L(L.getAsJsonObject("questionsItem"));
                int childCount = i2Var.f19655e.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    d.K(i2Var.f19655e.getChildAt(i10), L2);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new c(this);
    }
}
