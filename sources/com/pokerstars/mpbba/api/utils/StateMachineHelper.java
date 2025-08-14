package com.pokerstars.mpbba.api.utils;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.impl.utils.Notifications;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class StateMachineHelper {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void registerStateFinishOnDismiss(@NotNull Fragment fragment) {
            if (fragment instanceof FragmentDelegate) {
                Notifications.notify(Notifications.NotificationType.REGISTER_STATE_MACHINE, (Bundle) null, fragment);
            }
        }
    }

    public static final void registerStateFinishOnDismiss(@NotNull Fragment fragment) {
        Companion.registerStateFinishOnDismiss(fragment);
    }
}
