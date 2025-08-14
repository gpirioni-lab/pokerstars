package com.pokerstars.mpbba.impl.components;

import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.api.components.starsweb.EulaAuthModule;
import com.pokerstars.mpsrv.PYRSWClientSWFlags;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class StarsWebEulaContainer extends StarsWebAccountManagementContainer {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private boolean avoidLogoutOnClose;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final StarsWebEulaContainer getStarsWebEulaContainer(@NotNull String str, boolean z10, int i10) {
            return new StarsWebEulaContainer(str, z10, i10);
        }
    }

    public StarsWebEulaContainer(@NotNull String str, boolean z10, int i10) {
        super(WebComponentsEnums.WebRamMode.EULA_SETTINGS, str, (long) PYRSWClientSWFlags.PYRSWC_Logout.ordinal(), (String) null, true, z10, i10, false);
    }

    public final boolean getAvoidLogoutOnClose() {
        return this.avoidLogoutOnClose;
    }

    /* access modifiers changed from: protected */
    public void initStarsWebModules() {
        super.initStarsWebModules();
        addStarsWebModule(new EulaAuthModule());
    }

    /* access modifiers changed from: protected */
    public void requestLogoutIfNeeded(boolean z10) {
        if (!this.avoidLogoutOnClose) {
            super.requestLogoutIfNeeded(z10);
        }
    }

    public final void setAvoidLogoutOnClose(boolean z10) {
        this.avoidLogoutOnClose = z10;
    }
}
