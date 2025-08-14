package com.pokerstars.casinog.fragments;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import com.pokerstars.mpbba.api.FragmentTagDelegate;
import com.pokerstars.mpbba.api.Navigator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.o1;
import org.jetbrains.annotations.NotNull;

public final class o8 extends p implements FragmentTagDelegate {
    @NotNull
    public static final a K = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o8 f24324a;

        b(o8 o8Var) {
            this.f24324a = o8Var;
        }

        public void J() {
            if (k1.RESET_TO_LOBBY_ON_LOGOUT.off()) {
                g3.f(this.f24324a, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
            }
        }
    }

    @NotNull
    public String getUniqueCustomFragmentTag() {
        return "MfRewardWidgetDialog";
    }

    @NotNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(17170445);
            window.setGravity(17);
        }
        return onCreateDialog;
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(o1.reward_widget_dialog, viewGroup, false);
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 y0() {
        return new b(this);
    }
}
