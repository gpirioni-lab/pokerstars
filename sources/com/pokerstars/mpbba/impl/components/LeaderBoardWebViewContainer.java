package com.pokerstars.mpbba.impl.components;

import android.text.TextUtils;
import com.pokerstars.mpsrv.PYRWebTokenType;

public class LeaderBoardWebViewContainer extends BaseWebViewContainer {
    private static final String ICE_LEADER_BOARDS_TAG = "ice-leaderboards";
    private String params;

    protected LeaderBoardWebViewContainer() {
    }

    public static LeaderBoardWebViewContainer getLeaderBoardWebViewContainer(String str) {
        LeaderBoardWebViewContainer leaderBoardWebViewContainer = new LeaderBoardWebViewContainer();
        leaderBoardWebViewContainer.params = str;
        return leaderBoardWebViewContainer;
    }

    /* access modifiers changed from: protected */
    public void didFinishNavigation() {
        super.didFinishNavigation();
        hideLoadingView();
    }

    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        if (TextUtils.isEmpty(this.params)) {
            return ICE_LEADER_BOARDS_TAG;
        }
        return String.format("%s?%s", new Object[]{ICE_LEADER_BOARDS_TAG, this.params});
    }

    public boolean loadInitialURLWithToken() {
        return true;
    }
}
