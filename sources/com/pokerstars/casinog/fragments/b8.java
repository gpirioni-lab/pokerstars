package com.pokerstars.casinog.fragments;

import com.pokerstars.mpbba.api.MessageBoxFragmentData;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.impl.components.MessageBoxFragmentImpl;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class b8 extends MessageBoxFragment {
    public static /* synthetic */ b8 I0(b8 b8Var, String str, String str2, String str3, boolean z10, MessageBoxFragment.AlertScreenButton alertScreenButton, int i10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 16) != 0) {
                alertScreenButton = MessageBoxFragmentImpl.CLOSE_ALERT_SCREEN_BUTTON;
            }
            return b8Var.D0(str, str2, str3, z10, alertScreenButton, (i11 & 32) != 0 ? 17 : i10);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: init");
    }

    public static /* synthetic */ b8 J0(b8 b8Var, String str, String str2, boolean z10, MessageBoxFragment.AlertScreenButton alertScreenButton, int i10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 8) != 0) {
                alertScreenButton = null;
            }
            return b8Var.F0(str, str2, z10, alertScreenButton, (i11 & 16) != 0 ? 17 : i10);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: init");
    }

    public static /* synthetic */ b8 K0(b8 b8Var, String str, String str2, boolean z10, List list, Boolean bool, int i10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 16) != 0) {
                bool = null;
            }
            return b8Var.H0(str, str2, z10, list, bool, (i11 & 32) != 0 ? 17 : i10);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: init");
    }

    private final MessageBoxFragmentData L0(String str, String str2, boolean z10) {
        return new MessageBoxFragmentData().setTitle(str).setMessage(str2).setAutoDismissOnLogout(z10);
    }

    @NotNull
    public final b8 D0(String str, String str2, String str3, boolean z10, @NotNull MessageBoxFragment.AlertScreenButton alertScreenButton, int i10) {
        MessageBoxFragmentData button = L0(str, str2, z10).setButton(alertScreenButton);
        if (str3 != null) {
            button.setScreenName(str3);
        }
        button.setGravity(i10);
        init(button);
        return this;
    }

    @NotNull
    public final b8 E0(String str, String str2, boolean z10, MessageBoxFragment.AlertScreenButton alertScreenButton) {
        return J0(this, str, str2, z10, alertScreenButton, 0, 16, (Object) null);
    }

    @NotNull
    public final b8 F0(String str, String str2, boolean z10, MessageBoxFragment.AlertScreenButton alertScreenButton, int i10) {
        MessageBoxFragmentData button = L0(str, str2, z10).setButton(alertScreenButton);
        button.setGravity(i10);
        init(button);
        return this;
    }

    @NotNull
    public final b8 G0(String str, String str2, boolean z10, @NotNull List<? extends MessageBoxFragment.AlertScreenButton> list, Boolean bool) {
        return K0(this, str, str2, z10, list, bool, 0, 32, (Object) null);
    }

    @NotNull
    public final b8 H0(String str, String str2, boolean z10, @NotNull List<? extends MessageBoxFragment.AlertScreenButton> list, Boolean bool, int i10) {
        MessageBoxFragmentData L0 = L0(str, str2, z10);
        if (bool != null) {
            L0.setCancelable(bool.booleanValue());
        }
        L0.setButtons(list);
        L0.setGravity(i10);
        init(L0);
        return this;
    }
}
