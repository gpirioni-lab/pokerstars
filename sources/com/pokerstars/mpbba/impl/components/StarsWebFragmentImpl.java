package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.e;
import com.pokerstars.mpbba.mpbbaConstants;
import java.lang.ref.WeakReference;
import java.util.List;

public abstract class StarsWebFragmentImpl extends BaseWebScreen {
    private static final String AUTH_ARG = "StarsWebFragmentImpl_AUTH_ARG";
    private static final String NAME_ARG = "StarsWebFragmentImpl_NAME_ARG";
    private static final String URL_ARG = "StarsWebFragmentImpl_URL_ARG";
    private static final String WEB_TAG_ARG = "StarsWebFragmentImpl_WEB_TAG_ARG";
    private NavigationBarDelegate navigationBarDelegate;

    protected static class StarsWebNavigationBarDelegate implements NavigationBarDelegate {
        final WeakReference<StarsWebFragmentImpl> starsWebFragmentWeakReference;

        protected StarsWebNavigationBarDelegate(StarsWebFragmentImpl starsWebFragmentImpl) {
            this.starsWebFragmentWeakReference = new WeakReference<>(starsWebFragmentImpl);
        }

        public /* synthetic */ List getLeftButtons() {
            return e.a(this);
        }

        public /* synthetic */ List getRightButtons() {
            return e.b(this);
        }

        public String getTitleText() {
            StarsWebFragmentImpl starsWebFragmentImpl = this.starsWebFragmentWeakReference.get();
            if (starsWebFragmentImpl != null) {
                return starsWebFragmentImpl.getTitle();
            }
            return null;
        }

        public /* synthetic */ View getTitleView() {
            return e.d(this);
        }
    }

    public boolean getDepositBonusVisibility() {
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer != null) {
            return baseWebViewContainer.getDepositBonusVisibility();
        }
        return false;
    }

    public NavigationBarDelegate getNavigationBarDelegate() {
        if (this.navigationBarDelegate == null) {
            this.navigationBarDelegate = new StarsWebNavigationBarDelegate(this);
        }
        return this.navigationBarDelegate;
    }

    @NonNull
    public String getScreenName() {
        return mpbbaConstants.PYRScreenId_StarsWeb;
    }

    /* access modifiers changed from: protected */
    public float getSetSizeHeightOffset() {
        return 0.02f;
    }

    public String getStyleName() {
        return BaseWebScreen.getStyleName(this);
    }

    /* access modifiers changed from: protected */
    public String getTitle() {
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer != null) {
            return baseWebViewContainer.getWebViewTitle();
        }
        return null;
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        return initStarsWebContainer(StarsWebViewContainer.getStarsWebViewContainer());
    }

    /* access modifiers changed from: protected */
    public void initImpl(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        if (str != null) {
            arguments.putString(WEB_TAG_ARG, str);
        }
        if (str2 != null) {
            arguments.putString(URL_ARG, str2);
        }
        if (str3 != null) {
            arguments.putString(NAME_ARG, str3);
        }
        arguments.putBoolean(AUTH_ARG, z10);
        setArguments(arguments);
    }

    /* access modifiers changed from: protected */
    public StarsWebViewContainer initStarsWebContainer(StarsWebViewContainer starsWebViewContainer) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(WEB_TAG_ARG);
            if (!TextUtils.isEmpty(string)) {
                starsWebViewContainer.setWebTag(string);
            }
            if (arguments.getString(URL_ARG) != null) {
                starsWebViewContainer.setBaseUrl(arguments.getString(URL_ARG));
            }
            if (arguments.getBoolean(AUTH_ARG, false)) {
                starsWebViewContainer.setAuthenticatedContainer();
            }
        }
        return starsWebViewContainer;
    }

    public void onWebViewTitleUpdated() {
        updateNavigationElements();
    }
}
