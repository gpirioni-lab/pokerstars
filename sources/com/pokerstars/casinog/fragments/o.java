package com.pokerstars.casinog.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.activity.l;
import androidx.appcompat.app.n;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.s9;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.FragmentTagDelegate;
import com.pokerstars.mpbba.api.Navigator;
import org.jetbrains.annotations.NotNull;

public abstract class o extends n implements FragmentTagDelegate {
    private s9 I;
    private boolean K;
    @NotNull
    private final String L = getClass().getSimpleName();

    public static final class a extends BottomSheetDialog {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o f24300a;

        /* renamed from: com.pokerstars.casinog.fragments.o$a$a  reason: collision with other inner class name */
        public static final class C0346a extends l {

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ o f24301d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0346a(o oVar) {
                super(true);
                this.f24301d = oVar;
            }

            public void b() {
                this.f24301d.dismissAllowingStateLoss();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(o oVar, Context context, int i10) {
            super(context, i10);
            this.f24300a = oVar;
        }

        /* access modifiers changed from: private */
        public static final void c(o oVar) {
            oVar.dismissAllowingStateLoss();
        }

        /* access modifiers changed from: protected */
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            if (Build.VERSION.SDK_INT >= 33) {
                getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, new n(this.f24300a));
            } else {
                getOnBackPressedDispatcher().c(this, new C0346a(this.f24300a));
            }
        }
    }

    public static final class b implements s9 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o f24302a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f24303b;

        b(o oVar, View view) {
            this.f24302a = oVar;
            this.f24303b = view;
        }

        public void c0() {
            this.f24302a.z0(this.f24303b);
        }
    }

    /* access modifiers changed from: private */
    public static final void C0(o oVar, DialogInterface dialogInterface) {
        oVar.E0();
    }

    private final void E0() {
        BottomSheetDialog bottomSheetDialog;
        ViewParent viewParent;
        ViewParent parent;
        Dialog dialog = getDialog();
        View view = null;
        if (dialog instanceof BottomSheetDialog) {
            bottomSheetDialog = (BottomSheetDialog) dialog;
        } else {
            bottomSheetDialog = null;
        }
        if (bottomSheetDialog != null) {
            FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
            if (frameLayout != null) {
                BottomSheetBehavior from = BottomSheetBehavior.from(frameLayout);
                int i10 = (int) (((double) frameLayout.getResources().getDisplayMetrics().heightPixels) * 0.9d);
                from.setMaxHeight(i10);
                if (B0()) {
                    from.setPeekHeight(i10);
                    frameLayout.getLayoutParams().height = -1;
                } else {
                    from.setPeekHeight(frameLayout.getHeight());
                    frameLayout.getLayoutParams().height = -2;
                }
            }
            if (frameLayout != null) {
                viewParent = frameLayout.getParent();
            } else {
                viewParent = null;
            }
            if (viewParent instanceof View) {
                view = (View) viewParent;
            }
            if (view != null && (parent = view.getParent()) != null) {
                parent.requestLayout();
            }
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final String A0() {
        return this.L;
    }

    /* access modifiers changed from: protected */
    public boolean B0() {
        return this.K;
    }

    public void D0() {
        if (!g3.W(this.L)) {
            g3.H(this, Navigator.AnimationType.NONE, (Navigator.OnCompletedListener) null, 4, (Object) null);
        }
    }

    public String getUniqueCustomFragmentTag() {
        return this.L;
    }

    @NotNull
    public Dialog onCreateDialog(Bundle bundle) {
        return new a(this, requireContext(), getTheme());
    }

    public void onDestroyView() {
        y7.e().n(this.I);
        this.I = null;
        super.onDestroyView();
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.I == null) {
            this.I = new b(this, view);
        }
        y7.e().d(this.I);
        z0(view);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new m(this));
        }
    }

    public abstract void z0(@NotNull View view);
}
