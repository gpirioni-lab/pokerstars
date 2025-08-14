package com.pokerstars.casinog.fragments;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.c;
import androidx.fragment.app.s;
import com.pokerstars.casinog.views.SwipeMaterialCardView;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.s9;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.MessageBoxFragmentData;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.Regex;
import ld.m1;
import ld.o1;
import ld.s1;
import org.jetbrains.annotations.NotNull;
import we.a1;
import we.m0;
import we.p1;
import we.q1;

public class o7 extends b8 {
    @NotNull
    public static final a O = new a((DefaultConstructorMarker) null);
    private s9 I;
    private b K;
    @NotNull
    private final int[] L = {m1.btnAction1, m1.btnAction2, m1.btnAction3};

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static class b extends MessageBoxFragmentData {

        /* renamed from: a  reason: collision with root package name */
        private CharSequence f24311a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f24312b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f24313c = true;

        /* renamed from: d  reason: collision with root package name */
        private boolean f24314d = true;

        /* renamed from: e  reason: collision with root package name */
        private boolean f24315e = true;

        /* renamed from: f  reason: collision with root package name */
        private Function0<Unit> f24316f;

        /* renamed from: g  reason: collision with root package name */
        private String f24317g;

        /* renamed from: h  reason: collision with root package name */
        private String f24318h;

        /* renamed from: i  reason: collision with root package name */
        private boolean f24319i = true;

        public final CharSequence a() {
            return this.f24311a;
        }

        public final boolean b() {
            return this.f24319i;
        }

        public final String c() {
            return this.f24318h;
        }

        public final Function0<Unit> d() {
            return this.f24316f;
        }

        public final String e() {
            return this.f24317g;
        }

        public final boolean f() {
            return this.f24312b;
        }

        public final boolean g() {
            return this.f24314d;
        }

        public final boolean h() {
            return this.f24313c;
        }

        public final boolean i() {
            return this.f24315e;
        }

        public final boolean j() {
            Boolean isCancelable = super.isCancelable();
            if (isCancelable == null) {
                return true;
            }
            return isCancelable.booleanValue();
        }

        public final void k(boolean z10) {
            super.setCancelable(z10);
        }

        public final void l(CharSequence charSequence) {
            this.f24311a = charSequence;
        }

        public final void m(boolean z10) {
            this.f24319i = z10;
        }

        public final void n(String str) {
            this.f24318h = str;
        }

        public final void o(Function0<Unit> function0) {
            this.f24316f = function0;
        }

        public final void p(String str) {
            this.f24317g = str;
        }

        public final void q(boolean z10) {
            this.f24312b = z10;
        }

        public final void r(boolean z10) {
            this.f24314d = z10;
        }

        public final void s(boolean z10) {
            this.f24313c = z10;
        }

        public final void t(boolean z10) {
            this.f24315e = z10;
        }
    }

    public static final class c implements s9 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o7 f24320a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SwipeMaterialCardView f24321b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f24322c;

        c(o7 o7Var, SwipeMaterialCardView swipeMaterialCardView, String str) {
            this.f24320a = o7Var;
            this.f24321b = swipeMaterialCardView;
            this.f24322c = str;
        }

        public void c0() {
            this.f24320a.Q0(this.f24321b, this.f24322c);
        }
    }

    public static final class d extends q1 {

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ o7 f24323f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(o7 o7Var, Context context) {
            super(context);
            this.f24323f = o7Var;
        }

        public void c() {
            this.f24323f.dismiss();
        }

        public void d() {
            this.f24323f.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public final void Q0(View view, String str) {
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h(str)));
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void R0(View view, b bVar) {
        List<MessageBoxFragment.AlertScreenButton> list;
        int i10;
        boolean z10;
        String str;
        MessageBoxFragment.AlertScreenButton alertScreenButton;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        int i13;
        boolean z13;
        int i14;
        CharSequence charSequence;
        String str2;
        Regex regex;
        boolean z14;
        int i15;
        String str3;
        TextView textView = (TextView) view.findViewById(m1.tvTitle);
        if (textView != null) {
            if (bVar == null || bVar.i()) {
                z14 = false;
            } else {
                z14 = true;
            }
            if (!z14) {
                i15 = 0;
            } else {
                i15 = 8;
            }
            textView.setVisibility(i15);
            if (bVar == null || (str3 = bVar.getTitle()) == null) {
                str3 = "";
            }
            textView.setText(str3);
        }
        TextView textView2 = (TextView) view.findViewById(m1.tvDescription);
        if (textView2 != null) {
            if (bVar == null || bVar.g()) {
                z13 = false;
            } else {
                z13 = true;
            }
            if (!z13) {
                i14 = 0;
            } else {
                i14 = 8;
            }
            textView2.setVisibility(i14);
            if (bVar == null || (charSequence = bVar.a()) == null) {
                m0 m0Var = m0.f28724a;
                if (bVar != null) {
                    str2 = bVar.c();
                } else {
                    str2 = null;
                }
                String O1 = MfLobbyService.n1().O1();
                if (O1 != null) {
                    regex = new Regex(O1);
                } else {
                    regex = null;
                }
                charSequence = m0Var.h(this, str2, regex);
            }
            textView2.setText(charSequence);
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
            textView2.setHighlightColor(0);
        }
        ImageView imageView = (ImageView) view.findViewById(m1.ivClose);
        if (imageView != null) {
            if (bVar == null || bVar.f()) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (!z12) {
                i13 = 0;
            } else {
                i13 = 8;
            }
            imageView.setVisibility(i13);
            imageView.setOnClickListener(new m7(this, bVar));
        }
        ImageView imageView2 = (ImageView) view.findViewById(m1.ivIcon);
        if (imageView2 != null) {
            if (bVar == null || bVar.h()) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (!z11) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            imageView2.setVisibility(i12);
        }
        b U0 = U0();
        if (U0 != null) {
            list = U0.getButtons();
        } else {
            list = null;
        }
        if (list != null) {
            i10 = list.size();
        } else {
            i10 = 0;
        }
        int length = this.L.length;
        for (int i16 = 0; i16 < length; i16++) {
            Button button = (Button) view.findViewById(this.L[i16]);
            if (i16 < i10) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (button != null) {
                if (z10) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                button.setVisibility(i11);
            }
            if (z10 && button != null) {
                if (list == null || (alertScreenButton = list.get(i16)) == null) {
                    str = null;
                } else {
                    str = alertScreenButton.getText();
                }
                button.setText(p1.C(str));
                button.setOnClickListener(new n7(list, i16, bVar, this));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void S0(List list, int i10, b bVar, o7 o7Var, View view) {
        MessageBoxFragment.AlertScreenButton alertScreenButton;
        Runnable action;
        boolean z10 = false;
        view.setEnabled(false);
        if (!(list == null || (alertScreenButton = (MessageBoxFragment.AlertScreenButton) list.get(i10)) == null || (action = alertScreenButton.getAction()) == null)) {
            action.run();
        }
        if (bVar != null && bVar.b()) {
            z10 = true;
        }
        if (z10) {
            o7Var.dismissAllowingStateLoss();
        }
    }

    /* access modifiers changed from: private */
    public static final void T0(o7 o7Var, b bVar, View view) {
        Function0<Unit> d10;
        o7Var.dismiss();
        if (bVar != null && (d10 = bVar.d()) != null) {
            d10.invoke();
        }
    }

    private final b U0() {
        Object q10 = g3.q(this);
        if (q10 != null) {
            return (b) q10;
        }
        return this.K;
    }

    private final String V0() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("ARG_UNIQUE_DIALOG_ID");
        }
        return null;
    }

    public static /* synthetic */ o7 X0(o7 o7Var, b bVar, String str, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                str = null;
            }
            return o7Var.W0(bVar, str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: init");
    }

    /* access modifiers changed from: private */
    public static final boolean Y0(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        return i10 == 4;
    }

    @NotNull
    public final o7 W0(@NotNull b bVar, String str) {
        a1.f28614a.a(false, this);
        if (str != null) {
            Bundle bundle = new Bundle();
            bundle.putString("ARG_UNIQUE_DIALOG_ID", str);
            setArguments(bundle);
        }
        g3.T(this, bVar);
        this.K = bVar;
        return this;
    }

    public final void Z0(boolean z10) {
        Button button;
        int length = this.L.length;
        for (int i10 = 0; i10 < length; i10++) {
            Dialog dialog = getDialog();
            if (dialog != null) {
                button = (Button) dialog.findViewById(this.L[i10]);
            } else {
                button = null;
            }
            if (button != null) {
                button.setEnabled(z10);
            }
        }
    }

    public String getUniqueCustomFragmentTag() {
        return V0();
    }

    @NotNull
    @SuppressLint({"ClickableViewAccessibility"})
    public Dialog onCreateDialog(Bundle bundle) {
        boolean z10;
        s requireActivity = requireActivity();
        b U0 = U0();
        if (U0 != null) {
            z10 = U0.j();
        } else {
            z10 = true;
        }
        String str = null;
        SwipeMaterialCardView swipeMaterialCardView = (SwipeMaterialCardView) requireActivity.getLayoutInflater().inflate(o1.fragment_info_dialog, (ViewGroup) null);
        b U02 = U0();
        if (U02 != null) {
            str = U02.e();
        }
        String C = p1.C(str);
        if (this.I == null) {
            this.I = new c(this, swipeMaterialCardView, C);
        }
        y7.e().d(this.I);
        Q0(swipeMaterialCardView, C);
        R0(swipeMaterialCardView, U0());
        androidx.appcompat.app.c create = new c.a(requireActivity, s1.TransparentAlertDialog).setView((View) swipeMaterialCardView).create();
        create.setCanceledOnTouchOutside(z10);
        create.setCancelable(z10);
        if (!z10) {
            create.setOnKeyListener(new l7());
        }
        create.requestWindowFeature(1);
        int Q = com.pokerstars.casinog.views.d.f30691a.Q(y7.e().h(C).getAsJsonObject(), 17);
        Window window = create.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = Q;
            attributes.width = -2;
            attributes.height = -1;
            window.setAttributes(attributes);
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            if (attributes2 != null) {
                attributes2.windowAnimations = s1.f26687d;
            }
        }
        if (z10) {
            swipeMaterialCardView.setSwipeListener(new d(this, getContext()));
        }
        return create;
    }
}
