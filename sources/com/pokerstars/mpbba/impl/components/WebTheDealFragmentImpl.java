package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.e;
import com.pokerstars.mpbba.api.utils.BundleCompat;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.PYRMiniGameType;
import com.pokerstars.mpsrv.impl.SrvApplicationImpl;
import java.util.List;

public abstract class WebTheDealFragmentImpl extends BaseWebScreen {
    private static final String MINI_GAME_TYPE = "WebTheDealFragment_MINI_GAME_TYPE";
    public static final NavigationBarDelegate NAVIGATION_BAR_DELEGATE = new NavigationBarDelegate() {
        public /* synthetic */ List getLeftButtons() {
            return e.a(this);
        }

        public /* synthetic */ List getRightButtons() {
            return e.b(this);
        }

        public /* synthetic */ String getTitleText() {
            return e.c(this);
        }

        public /* synthetic */ View getTitleView() {
            return e.d(this);
        }
    };
    private static final String PARAMS = "WebTheDealFragment_PARAMS";

    /* renamed from: com.pokerstars.mpbba.impl.components.WebTheDealFragmentImpl$2  reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$pokerstars$mpsrv$PYRMiniGameType;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.pokerstars.mpsrv.PYRMiniGameType[] r0 = com.pokerstars.mpsrv.PYRMiniGameType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$pokerstars$mpsrv$PYRMiniGameType = r0
                com.pokerstars.mpsrv.PYRMiniGameType r1 = com.pokerstars.mpsrv.PYRMiniGameType.PYRMT_TheDeal     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$pokerstars$mpsrv$PYRMiniGameType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpsrv.PYRMiniGameType r1 = com.pokerstars.mpsrv.PYRMiniGameType.PYRMT_TheDeal2     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.components.WebTheDealFragmentImpl.AnonymousClass2.<clinit>():void");
        }
    }

    /* access modifiers changed from: protected */
    public PYRMiniGameType getMiniGameType() {
        return (PYRMiniGameType) BundleCompat.getSerializable(getArguments(), MINI_GAME_TYPE, PYRMiniGameType.class, PYRMiniGameType.PYRMT_None);
    }

    @Nullable
    public NavigationBarDelegate getNavigationBarDelegate() {
        return NAVIGATION_BAR_DELEGATE;
    }

    @NonNull
    public String getParams() {
        String str;
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString(PARAMS);
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    @NonNull
    public String getScreenName() {
        return mpbbaConstants.PYRScreenId_TheDeal;
    }

    public String getStyleName() {
        return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        PYRMiniGameType miniGameType = getMiniGameType();
        int i10 = AnonymousClass2.$SwitchMap$com$pokerstars$mpsrv$PYRMiniGameType[miniGameType.ordinal()];
        if (i10 == 1) {
            return TheDealWebViewContainer.getTheDealWebViewContainer(getParams());
        }
        if (i10 == 2) {
            return StarsWebMiniGameContainer.getStarsWebMiniGameContainer(getParams());
        }
        SrvApplicationImpl instance = SrvApplicationImpl.getInstance();
        instance.reportNonFatalError("Unknown TheDeal Container for miniGameType " + miniGameType.name());
        return TheDealWebViewContainer.getTheDealWebViewContainer(getParams());
    }

    public void initImpl(String str, PYRMiniGameType pYRMiniGameType) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString(PARAMS, str);
        arguments.putSerializable(MINI_GAME_TYPE, pYRMiniGameType);
        setArguments(arguments);
    }
}
