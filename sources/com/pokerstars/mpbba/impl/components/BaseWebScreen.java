package com.pokerstars.mpbba.impl.components;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.pokerstars.mpbba.R;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.LoadingScreenInterface;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.b;
import com.pokerstars.mpbba.api.components.BaseWebScreenInterface;
import com.pokerstars.mpbba.api.g;
import com.pokerstars.mpbba.api.utils.MessageBoxUtils;
import com.pokerstars.mpbba.api.utils.StateMachineHelper;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.activities.BaseActivityImpl;
import com.pokerstars.mpbba.impl.components.WebComponentVisualInterface;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.impl.utils.DisplayUtils;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.Translation;

public abstract class BaseWebScreen extends Fragment implements BaseWebScreenInterface, WebComponentVisualInterface {
    public static final String NAVIGATOR_TAG = "BaseWebScreen_NAVIGATOR_TAG";
    protected static final float SET_SIZE_OFFSET_PERCENT = 0.02f;
    public static final String STYLE_NAME = "WebComponentsConstants.StyleName";
    @Nullable
    protected LoadingScreenInterface loadingScreenInterface;
    @Nullable
    private ViewGroup loadingViewContainer;
    protected float minimumHeightPercent = 0.0f;
    protected float minimumWidthPercent = 0.0f;
    @Nullable
    private WebComponentVisualInterface.SetSizeData sizeData = null;
    @Nullable
    private ViewGroup topRightOverlayContainer;
    @Nullable
    protected BaseWebViewContainer webViewContainer;
    @Nullable
    private ViewGroup webViewParentView;

    @NonNull
    public static String getStyleName(@NonNull Fragment fragment, @Nullable String str) {
        Bundle arguments = fragment.getArguments();
        String str2 = null;
        if (arguments != null) {
            str2 = arguments.getString(STYLE_NAME, (String) null);
        }
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        return str != null ? str : StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
    }

    public void attach(@NonNull WebView webView) {
        ViewGroup viewGroup = this.webViewParentView;
        if (viewGroup != null) {
            viewGroup.addView(webView);
        }
    }

    public void close() {
        PlatformApplicationImpl.navigator().dismiss((Fragment) this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    public void computeMinimumSizes(@NonNull Point point) {
        Toolbar toolbarView;
        WebComponentVisualInterface.SetSizeData setSizeData = this.sizeData;
        if (setSizeData == null || (setSizeData.requestedHeight <= 0.0f && setSizeData.requestedWidth <= 0.0f)) {
            this.minimumHeightPercent = 0.0f;
            this.minimumWidthPercent = 0.0f;
        } else if (point.y > 0 && point.x > 0) {
            int i10 = 0;
            s activity = getActivity();
            if ((activity instanceof BaseActivityImpl) && (toolbarView = ((BaseActivityImpl) activity).getToolbarView()) != null) {
                i10 = toolbarView.getMeasuredHeight();
            }
            this.minimumHeightPercent = Math.min(1.0f, (((float) (((int) DisplayUtils.webPointsToDp(getContext(), this.sizeData.requestedHeight)) + i10)) / ((float) point.y)) + getSetSizeHeightOffset());
            this.minimumWidthPercent = Math.min(1.0f, ((float) ((int) DisplayUtils.webPointsToDp(getContext(), this.sizeData.requestedWidth))) / ((float) point.x));
        }
    }

    /* access modifiers changed from: protected */
    public void createOverlayCloseButton(@NonNull ViewGroup viewGroup) {
        s activity = getActivity();
        if (activity instanceof BaseActivityImpl) {
            View createRightBackButton = ((BaseActivityImpl) activity).createRightBackButton();
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.overlay_right_button_padding);
            createRightBackButton.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            viewGroup.addView(createRightBackButton);
        }
    }

    public /* synthetic */ boolean forceDialogPresentationOfChildren() {
        return b.b(this);
    }

    public /* synthetic */ Fragment getDrawerFragment(FragmentDelegate.DrawerType drawerType) {
        return b.c(this, drawerType);
    }

    public Fragment getFragment() {
        return this;
    }

    public /* synthetic */ NavigationBarDelegate getNavigationBarDelegate() {
        return b.d(this);
    }

    public float getRequestedMinimumHeightPercent() {
        return this.minimumHeightPercent;
    }

    public float getRequestedMinimumWidthPercent() {
        return this.minimumWidthPercent;
    }

    public /* synthetic */ FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return b.g(this);
    }

    /* access modifiers changed from: protected */
    public float getSetSizeHeightOffset() {
        return 0.0f;
    }

    public /* synthetic */ Class getStateToFinishOnDismiss() {
        return g.a(this);
    }

    public /* synthetic */ String getStyleName() {
        return b.h(this);
    }

    @Nullable
    public Context getVisualInterfaceContext() {
        return getActivity();
    }

    public /* synthetic */ boolean handleBackPressed() {
        return h0.c(this);
    }

    public void hideOverlayCloseButton() {
        ViewGroup viewGroup = this.topRightOverlayContainer;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
            this.topRightOverlayContainer.removeAllViews();
        }
    }

    public boolean isLeftBackButtonVisible() {
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer != null) {
            return baseWebViewContainer.isBackButtonVisible();
        }
        return false;
    }

    public /* synthetic */ boolean isTabBarVisible() {
        return b.i(this);
    }

    public boolean onBackPressed() {
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer != null) {
            return baseWebViewContainer.onBackPressed();
        }
        return false;
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        StateMachineHelper.registerStateFinishOnDismiss(this);
    }

    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.webview_screen, viewGroup, false);
        this.loadingScreenInterface = PlatformApplication.getInstance().getLoadingScreenInterface(this);
        ViewGroup viewGroup3 = (ViewGroup) viewGroup2.findViewById(R.id.webview_screen_loading_container);
        this.loadingViewContainer = viewGroup3;
        if (viewGroup3 != null) {
            viewGroup3.addView(this.loadingScreenInterface.onCreateView(this, layoutInflater, viewGroup3, bundle));
        }
        this.webViewParentView = (ViewGroup) viewGroup2.findViewById(R.id.webview_screen_web_view_parent);
        this.topRightOverlayContainer = (ViewGroup) viewGroup2.findViewById(R.id.webview_screen_top_right_overlay_container);
        return viewGroup2;
    }

    public void onDestroy() {
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer != null) {
            baseWebViewContainer.disconnectWebView(this);
            if (isRemoving() || getActivity() == null || getActivity().isFinishing()) {
                this.webViewContainer.recycleContainer();
            }
            this.webViewContainer = null;
        }
        super.onDestroy();
    }

    public void onDestroyView() {
        super.onDestroyView();
        LoadingScreenInterface loadingScreenInterface2 = this.loadingScreenInterface;
        if (loadingScreenInterface2 != null) {
            loadingScreenInterface2.onDestroy(this);
        }
        this.loadingViewContainer = null;
        this.webViewParentView = null;
        this.topRightOverlayContainer = null;
    }

    public void onDetach() {
        super.onDetach();
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer != null) {
            baseWebViewContainer.onDetachFromActivity();
        }
    }

    public void onError(@NonNull Error error) {
        LoadingScreenInterface loadingScreenInterface2 = this.loadingScreenInterface;
        if (loadingScreenInterface2 != null) {
            loadingScreenInterface2.onError(this, error);
        }
        MessageBoxUtils.showErrorMessage(error, true, this);
    }

    public /* synthetic */ void onExpandRequest() {
        h0.f(this);
    }

    public void onFragmentFocusChanged(boolean z10) {
        LoadingScreenInterface loadingScreenInterface2 = this.loadingScreenInterface;
        if (loadingScreenInterface2 != null) {
            loadingScreenInterface2.onFragmentFocusChanged(this, z10);
        }
    }

    public void onLogout() {
        PlatformApplicationImpl.navigator().dismiss((Fragment) this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    public /* synthetic */ void onNavigationElementsUpdated() {
        b.l(this);
    }

    public void onPause() {
        super.onPause();
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer != null) {
            baseWebViewContainer.onPause();
        }
        LoadingScreenInterface loadingScreenInterface2 = this.loadingScreenInterface;
        if (loadingScreenInterface2 != null) {
            loadingScreenInterface2.onPause(this);
        }
    }

    public /* synthetic */ void onPerformLogin(String str, String str2) {
        h0.g(this, str, str2);
    }

    public void onResume() {
        super.onResume();
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer != null) {
            baseWebViewContainer.onResume();
        }
        LoadingScreenInterface loadingScreenInterface2 = this.loadingScreenInterface;
        if (loadingScreenInterface2 != null) {
            loadingScreenInterface2.onResume(this);
        }
    }

    public void onSetSize(@NonNull WebComponentVisualInterface.SetSizeData setSizeData) {
        this.sizeData = setSizeData;
        computeMinimumSizes(DisplayUtils.getScreenSize(getContext()));
        updateNavigationElements();
    }

    public void onStart() {
        super.onStart();
        if (this.webViewContainer == null) {
            this.webViewContainer = (BaseWebViewContainer) PlatformApplicationImpl.navigator().getFragmentData((Fragment) this);
        }
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer == null) {
            this.webViewContainer = getWebViewContainer();
        } else if (baseWebViewContainer.isDestroyed()) {
            BaseWebViewContainer webViewContainer2 = getWebViewContainer();
            this.webViewContainer = webViewContainer2;
            webViewContainer2.webLog(true, "onStart()", "Destroyed container was used, created a new one instead");
        }
        if (this.webViewContainer != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.webViewContainer.setNavigatorTag(arguments.getString(NAVIGATOR_TAG));
            }
            this.webViewContainer.connectScreen(this);
            this.webViewContainer.loadUrl();
            return;
        }
        MessageBoxUtils.showErrorMessage(Translation.translate("TXTCLI_Error"), Translation.translate("TXTCLI_This_feature_is_currently_unav_ELL"), true, this);
    }

    public void onStop() {
        super.onStop();
        if (this.webViewContainer != null) {
            PlatformApplicationImpl.navigator().setFragmentData(this, this.webViewContainer);
        }
    }

    public /* synthetic */ void onUpdateMinHeight(float f10) {
        h0.i(this, f10);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        LoadingScreenInterface loadingScreenInterface2 = this.loadingScreenInterface;
        if (loadingScreenInterface2 != null) {
            loadingScreenInterface2.onViewCreated(view, bundle, this);
        }
    }

    public /* synthetic */ void onWebViewTitleUpdated() {
        h0.j(this);
    }

    public void setBgColor(int i10) {
        View view = getView();
        if (view != null) {
            view.setBackgroundColor(i10);
        }
    }

    public void setNavigatorTag(@Nullable String str) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString(NAVIGATOR_TAG, str);
        setArguments(arguments);
    }

    public boolean shouldClose() {
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        return baseWebViewContainer == null || baseWebViewContainer.shouldClose();
    }

    public /* synthetic */ boolean showBackButtonInsteadOfLeftDrawerIcon() {
        return b.n(this);
    }

    public boolean showLeftBackButton() {
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer != null) {
            return baseWebViewContainer.showLeftBackButton();
        }
        return false;
    }

    public void showLoadingViewVisible(boolean z10) {
        ViewGroup viewGroup;
        LoadingScreenInterface loadingScreenInterface2 = this.loadingScreenInterface;
        if (loadingScreenInterface2 != null && (viewGroup = this.loadingViewContainer) != null) {
            loadingScreenInterface2.showLoadingViewVisible(this, viewGroup, z10);
        }
    }

    public void showOverlayCloseButton() {
        ViewGroup viewGroup = this.topRightOverlayContainer;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            createOverlayCloseButton(this.topRightOverlayContainer);
            this.topRightOverlayContainer.setVisibility(0);
        }
    }

    public void updateNavigationElements() {
        PlatformApplicationImpl.navigator().updateNavigationElements(this, (Navigator.OnCompletedListener) null);
    }

    public /* synthetic */ boolean useParentForDeepLink() {
        return b.p(this);
    }

    @NonNull
    public static String getStyleName(@NonNull Fragment fragment) {
        return getStyleName(fragment, (String) null);
    }
}
