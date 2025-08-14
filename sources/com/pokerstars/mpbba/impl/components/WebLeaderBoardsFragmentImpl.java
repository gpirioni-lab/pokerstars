package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.Translation;

public abstract class WebLeaderBoardsFragmentImpl extends BaseWebScreen {
    private static final String PARAMS = "WebLeaderBoardsScreen_PARAMS";
    private final NavigationBarDelegate navigationBarDelegate = new NavigationBarDelegate.BasicNavigationBarDelegate() {
        @Nullable
        public String getTitleText() {
            return Translation.translate("TXTCLI_Leader_Boards");
        }
    };

    public NavigationBarDelegate getNavigationBarDelegate() {
        return this.navigationBarDelegate;
    }

    @NonNull
    public String getScreenName() {
        return mpbbaConstants.PYRScreenId_LeaderBoards;
    }

    public String getStyleName() {
        return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        return LeaderBoardWebViewContainer.getLeaderBoardWebViewContainer(getArguments().getString(PARAMS));
    }

    /* access modifiers changed from: protected */
    public void initImpl(@Nullable String str) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString(PARAMS, str);
        setArguments(arguments);
    }
}
