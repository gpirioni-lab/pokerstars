package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.utils.BundleCompat;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.PYRMiniGameType;
import com.pokerstars.mpsrv.SrvDelegate;

public abstract class WebMiniGameFragmentImpl extends BaseWebScreen {
    private static final String MINI_GAME_TYPE = "WebMiniGameFragment_MINI_GAME_TYPE";
    private static final String TAG = "WebMiniGameFragment_TAG";
    private NavigationBarDelegate navigationBarDelegate;

    /* renamed from: com.pokerstars.mpbba.impl.components.WebMiniGameFragmentImpl$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$pokerstars$mpsrv$PYRMiniGameType;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.pokerstars.mpsrv.PYRMiniGameType[] r0 = com.pokerstars.mpsrv.PYRMiniGameType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$pokerstars$mpsrv$PYRMiniGameType = r0
                com.pokerstars.mpsrv.PYRMiniGameType r1 = com.pokerstars.mpsrv.PYRMiniGameType.PYRMT_BonusWheel     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$pokerstars$mpsrv$PYRMiniGameType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpsrv.PYRMiniGameType r1 = com.pokerstars.mpsrv.PYRMiniGameType.PYRMT_SingleReel     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$pokerstars$mpsrv$PYRMiniGameType     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.pokerstars.mpsrv.PYRMiniGameType r1 = com.pokerstars.mpsrv.PYRMiniGameType.PYRMT_PickAnObject     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$pokerstars$mpsrv$PYRMiniGameType     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.pokerstars.mpsrv.PYRMiniGameType r1 = com.pokerstars.mpsrv.PYRMiniGameType.PYRMT_MatchDayMillions     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.components.WebMiniGameFragmentImpl.AnonymousClass1.<clinit>():void");
        }
    }

    /* access modifiers changed from: protected */
    public PYRMiniGameType getMiniGameType() {
        return (PYRMiniGameType) BundleCompat.getSerializable(getArguments(), MINI_GAME_TYPE, PYRMiniGameType.class, PYRMiniGameType.PYRMT_None);
    }

    public NavigationBarDelegate getNavigationBarDelegate() {
        int i10;
        if (!(this.navigationBarDelegate != null || (i10 = AnonymousClass1.$SwitchMap$com$pokerstars$mpsrv$PYRMiniGameType[getMiniGameType().ordinal()]) == 1 || i10 == 2 || i10 == 3)) {
            this.navigationBarDelegate = NavigationBarDelegate.BASIC_NAVIGATION_BA_BAR_DELEGATE;
        }
        return this.navigationBarDelegate;
    }

    @NonNull
    public String getScreenName() {
        int i10 = AnonymousClass1.$SwitchMap$com$pokerstars$mpsrv$PYRMiniGameType[getMiniGameType().ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? mpbbaConstants.PYRScreenId_Unknown : mpbbaConstants.PYRScreenId_MatchDayMillions : mpbbaConstants.PYRScreenId_PickAnObject : mpbbaConstants.PYRScreenId_SingleReel : mpbbaConstants.PYRScreenId_BonusWheel;
    }

    public String getStyleName() {
        return getNavigationBarDelegate() == null ? StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_NO_NAVIGATION_BAR_STYLE : StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        String string = getArguments().getString(TAG, "");
        int i10 = AnonymousClass1.$SwitchMap$com$pokerstars$mpsrv$PYRMiniGameType[getMiniGameType().ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            SrvDelegate srvDelegate = PlatformApplication.getInstance().getSrvDelegate();
            boolean z10 = false;
            if (srvDelegate != null) {
                z10 = srvDelegate.getAppCfgBool("sw-miniGames.on", false);
            }
            if (z10) {
                return StarsWebMiniGameContainer.getStarsWebMiniGameContainer(string);
            }
            return MiniGameWebViewContainer.getMiniGameWebViewContainer(string);
        } else if (i10 != 4) {
            return null;
        } else {
            return StarsWebMiniGameContainer.getStarsWebMiniGameContainer(string);
        }
    }

    public void initImpl(String str, PYRMiniGameType pYRMiniGameType) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString(TAG, str);
        arguments.putSerializable(MINI_GAME_TYPE, pYRMiniGameType);
        setArguments(arguments);
    }
}
