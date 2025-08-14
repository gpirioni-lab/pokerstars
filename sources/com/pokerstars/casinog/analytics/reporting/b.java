package com.pokerstars.casinog.analytics.reporting;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public enum b {
    AppLaunchTime((String) null, 1, (String) null),
    AppUpdated((String) null, 1, (String) null),
    ShareApp((String) null, 1, (String) null),
    AppRestarted((String) null, 1, (String) null),
    Login((String) null, 1, (String) null),
    Logout((String) null, 1, (String) null),
    AutoLogout((String) null, 1, (String) null),
    RealMoneySpins((String) null, 1, (String) null),
    PlayMoneySpins((String) null, 1, (String) null),
    PkrRMShowdown((String) null, 1, (String) null),
    PkrPMShowdown((String) null, 1, (String) null),
    Rmok((String) null, 1, (String) null),
    ConnectionResumed((String) null, 1, (String) null),
    ConnectionPaused((String) null, 1, (String) null),
    ConnectionLost((String) null, 1, (String) null),
    SystemMaintenance((String) null, 1, (String) null),
    AppTransparency((String) null, 1, (String) null),
    DocumentFetched((String) null, 1, (String) null),
    PushNotifications((String) null, 1, (String) null),
    PkrPlayMoneyModeEnabled((String) null, 1, (String) null),
    DarkMode((String) null, 1, (String) null),
    PanicButton((String) null, 1, (String) null),
    LaunchGame((String) null, 1, (String) null),
    Rest((String) null, 1, (String) null),
    RefillChips((String) null, 1, (String) null),
    UpdaterError((String) null, 1, (String) null),
    Error((String) null, 1, (String) null),
    Show((String) null, 1, (String) null),
    Crashed((String) null, 1, (String) null),
    StyleSheetError((String) null, 1, (String) null),
    Ram1ScreenShown((String) null, 1, (String) null),
    NONE((String) null, 1, (String) null);
    
    @NotNull
    public static final a Companion = null;
    @NotNull
    private String forcedDescription;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b a(@NotNull String str) {
            b bVar;
            b[] values = b.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    bVar = null;
                    break;
                }
                bVar = values[i10];
                if (Intrinsics.a(bVar.description(), str)) {
                    break;
                }
                i10++;
            }
            if (bVar != null) {
                return bVar;
            }
            b bVar2 = b.NONE;
            bVar2.setForcedDescription(str);
            return bVar2;
        }
    }

    static {
        Companion = new a((DefaultConstructorMarker) null);
    }

    private b(String str) {
        this.forcedDescription = str;
    }

    @NotNull
    public static final b safeValueOf(@NotNull String str) {
        return Companion.a(str);
    }

    @NotNull
    public final String description() {
        if (this == NONE) {
            return this.forcedDescription;
        }
        char lowerCase = Character.toLowerCase(name().charAt(0));
        String substring = name().substring(1);
        return lowerCase + substring;
    }

    @NotNull
    public final String getForcedDescription() {
        return this.forcedDescription;
    }

    public final void setForcedDescription(@NotNull String str) {
        this.forcedDescription = str;
    }
}
