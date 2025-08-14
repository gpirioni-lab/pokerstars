package com.pokerstars.mpbba.impl.utils;

import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.PYRWebClientDialogType;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class ScreenUtils {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final HashMap<Integer, GenericDialogInfo> genericScreensInfo = n0.k(y.a(Integer.valueOf(PYRWebClientDialogType.PYRW_SetPokerPlayingTimeLimit.swigValue()), new GenericDialogInfo(mpbbaConstants.PYRScreenId_SetPokerPlayingTimeLimit, mpbbaConstants.PYRScreenId_SetPokerPlayingTimeLimit_Settings, true, false, false)), y.a(Integer.valueOf(PYRWebClientDialogType.PYRW_SelfExcluded.swigValue()), new GenericDialogInfo(mpbbaConstants.PYRScreenId_SelfEclusionWelcomeMsg, mpbbaConstants.PYRScreenId_SelfEclusionWelcomeMsg, false, false, false)), y.a(Integer.valueOf(PYRWebClientDialogType.PYRW_SelfExclusionExpired.swigValue()), new GenericDialogInfo(mpbbaConstants.PYRScreenId_SelfEclusionExpiredMsg, mpbbaConstants.PYRScreenId_SelfEclusionExpiredMsg, false, true, false)));

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HashMap<Integer, GenericDialogInfo> getGenericScreensInfo() {
            return ScreenUtils.genericScreensInfo;
        }
    }
}
