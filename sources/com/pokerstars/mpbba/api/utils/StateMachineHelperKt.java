package com.pokerstars.mpbba.api.utils;

import androidx.fragment.app.Fragment;
import org.jetbrains.annotations.NotNull;

public final class StateMachineHelperKt {
    public static final void registerStateFinishOnDismiss(@NotNull Fragment fragment) {
        StateMachineHelper.Companion.registerStateFinishOnDismiss(fragment);
    }
}
