package com.pokerstars.mpbba.impl.activities;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.a;
import androidx.appcompat.app.b;
import androidx.appcompat.app.d;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.res.h;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.m;
import androidx.fragment.app.s0;
import androidx.vectordrawable.graphics.drawable.j;
import c0.e;
import com.pokerstars.mpbba.R;
import com.pokerstars.mpbba.api.FloatingViewFactory;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.ScreenType;
import com.pokerstars.mpbba.api.StyleManager;
import com.pokerstars.mpbba.api.components.starsweb.PlaidResultCallback;
import com.pokerstars.mpbba.api.utils.BundleCompat;
import com.pokerstars.mpbba.api.utils.ViewUtils;
import com.pokerstars.mpbba.impl.NavigatorImpl;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.StyleManagerImpl;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.impl.styler.StyleImpl;
import com.pokerstars.mpbba.impl.utils.DrawerArrowDrawableIcon;
import com.pokerstars.mpbba.impl.utils.MutableContextLayoutInflater;
import com.pokerstars.mpbba.impl.utils.NavigatorBundleUtils;
import com.pokerstars.mpbba.impl.utils.NavigatorUtils;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpbba.impl.utils.RightCloseButtonDrawable;
import com.pokerstars.mpbba.impl.utils.ScreenAnimHelper;
import com.pokerstars.mpbba.impl.views.CustomDrawerLayout;
import com.pokerstars.mpbba.impl.views.FloatingView;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.impl.ApplicationDelegate;
import com.pokerstars.mpsrv.impl.SrvApplicationImpl;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;

public class BaseActivityImpl extends d {
    public static final int BACK_BUTTON_RES_ID = e.f8272n;
    private static final String BASE_ACTIVITY_NAVIGATOR_ID = "BASE_ACTIVITY_NAVIGATOR_ID";
    private static final String CONTAINERS_SAVED_DATA_KEY = "CONTAINERS_SAVED_DATA_KEY";
    public static final int HANDLE_REQUEST_DELAY = 200;
    private static final String NAVIGATOR_ID_KEY = "NAVIGATOR_ID_KEY";
    private static final String PRIMARY_SCREEN_ID = "PrimaryScreenId";
    public static final int REQUEST_GOOGLE_PAYMENT = 1002;
    public static final int REQUEST_ID_PLAID = 3364;
    public static final int REQUEST_SELECT_IMAGE = 1001;
    private static boolean applicationRestartedCalled = false;
    private b actionBarDrawerToggle;
    protected View baseView;
    private View blackBgView = null;
    /* access modifiers changed from: private */
    public int concurrentRemoveSecondaryAnimations = 0;
    protected ViewGroup containersBaseView = null;
    private View currentContainerView = null;
    private String dialogFragmentTag;
    protected CustomDrawerLayout drawerLayout;
    private ViewGroup floatingViewsContainer = null;
    private ImageView floatingViewsContainerImageView = null;
    private int handleRequestTime = 0;
    /* access modifiers changed from: private */
    public final Handler handler = new Handler(Looper.getMainLooper());
    private boolean isUserLeaving;
    private ViewGroup leftButtonsContainer = null;
    private View leftDrawerContainerView;
    private String navigatorActivityId = null;
    private int originalToolbarContentInsetStartWithNavigation = 0;
    /* access modifiers changed from: private */
    public View.OnClickListener originalToolbarListener;
    private PlaidResultCallback plaidResultCallback = null;
    private String pushedScreenBeingRemovedTag = null;
    protected boolean reportFinishToNavigator;
    private ViewGroup rightButtonsContainer = null;
    private View rightDrawerContainerView;
    @Nullable
    protected View rootView;
    private boolean saveInstanceStatePerformed = false;
    private ScreenType screenType = null;
    private int selectedItem = 0;
    private ViewGroup titleCustomViewContainer = null;
    private TextView titleTextView = null;
    private Toolbar toolbar = null;
    private final View.OnClickListener toolbarNavigationOnClickListener = new View.OnClickListener() {
        public void onClick(View view) {
            if (BaseActivityImpl.this.hasLeftBackButton()) {
                BaseActivityImpl.this.onBackPressed();
            } else if (BaseActivityImpl.this.originalToolbarListener != null) {
                BaseActivityImpl.this.originalToolbarListener.onClick(view);
            }
        }
    };
    private final Runnable updateScreenRunnable = new f(this);

    /* renamed from: com.pokerstars.mpbba.impl.activities.BaseActivityImpl$6  reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$pokerstars$mpbba$api$ScreenType;
        static final /* synthetic */ int[] $SwitchMap$com$pokerstars$mpbba$impl$NavigatorImpl$NavigatorAction;
        static final /* synthetic */ int[] $SwitchMap$com$pokerstars$mpbba$impl$NavigatorImpl$UpdateScreenAction;

        /* JADX WARNING: Can't wrap try/catch for region: R(29:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|23|24|25|26|(2:27|28)|29|31|32|33|34|35|36|(3:37|38|40)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(33:0|1|2|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|23|24|25|26|27|28|29|31|32|33|34|35|36|37|38|40) */
        /* JADX WARNING: Can't wrap try/catch for region: R(34:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|28|29|31|32|33|34|35|36|37|38|40) */
        /* JADX WARNING: Can't wrap try/catch for region: R(35:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|28|29|31|32|33|34|35|36|37|38|40) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0058 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0062 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x006d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0089 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x0093 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x009d */
        static {
            /*
                com.pokerstars.mpbba.impl.NavigatorImpl$UpdateScreenAction[] r0 = com.pokerstars.mpbba.impl.NavigatorImpl.UpdateScreenAction.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$pokerstars$mpbba$impl$NavigatorImpl$UpdateScreenAction = r0
                r1 = 1
                com.pokerstars.mpbba.impl.NavigatorImpl$UpdateScreenAction r2 = com.pokerstars.mpbba.impl.NavigatorImpl.UpdateScreenAction.UPDATE_NAVIGATION_ELEMENTS     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = $SwitchMap$com$pokerstars$mpbba$impl$NavigatorImpl$UpdateScreenAction     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpbba.impl.NavigatorImpl$UpdateScreenAction r3 = com.pokerstars.mpbba.impl.NavigatorImpl.UpdateScreenAction.OPEN_LEFT_DRAWER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = $SwitchMap$com$pokerstars$mpbba$impl$NavigatorImpl$UpdateScreenAction     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.pokerstars.mpbba.impl.NavigatorImpl$UpdateScreenAction r4 = com.pokerstars.mpbba.impl.NavigatorImpl.UpdateScreenAction.OPEN_RIGHT_DRAWER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = $SwitchMap$com$pokerstars$mpbba$impl$NavigatorImpl$UpdateScreenAction     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.pokerstars.mpbba.impl.NavigatorImpl$UpdateScreenAction r5 = com.pokerstars.mpbba.impl.NavigatorImpl.UpdateScreenAction.CLOSE_DRAWERS     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                com.pokerstars.mpbba.api.ScreenType[] r4 = com.pokerstars.mpbba.api.ScreenType.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                $SwitchMap$com$pokerstars$mpbba$api$ScreenType = r4
                com.pokerstars.mpbba.api.ScreenType r5 = com.pokerstars.mpbba.api.ScreenType.TOP_LEVEL     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r4 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x004e }
                com.pokerstars.mpbba.api.ScreenType r5 = com.pokerstars.mpbba.api.ScreenType.PRIMARY     // Catch:{ NoSuchFieldError -> 0x004e }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r4[r5] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r4 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x0058 }
                com.pokerstars.mpbba.api.ScreenType r5 = com.pokerstars.mpbba.api.ScreenType.MODAL     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r4[r5] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                int[] r4 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x0062 }
                com.pokerstars.mpbba.api.ScreenType r5 = com.pokerstars.mpbba.api.ScreenType.DIALOG     // Catch:{ NoSuchFieldError -> 0x0062 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0062 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0062 }
            L_0x0062:
                int[] r4 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x006d }
                com.pokerstars.mpbba.api.ScreenType r5 = com.pokerstars.mpbba.api.ScreenType.OVERLAY     // Catch:{ NoSuchFieldError -> 0x006d }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x006d }
                r6 = 5
                r4[r5] = r6     // Catch:{ NoSuchFieldError -> 0x006d }
            L_0x006d:
                int[] r4 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.pokerstars.mpbba.api.ScreenType r5 = com.pokerstars.mpbba.api.ScreenType.SECONDARY     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r6 = 6
                r4[r5] = r6     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                com.pokerstars.mpbba.impl.NavigatorImpl$NavigatorAction[] r4 = com.pokerstars.mpbba.impl.NavigatorImpl.NavigatorAction.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                $SwitchMap$com$pokerstars$mpbba$impl$NavigatorImpl$NavigatorAction = r4
                com.pokerstars.mpbba.impl.NavigatorImpl$NavigatorAction r5 = com.pokerstars.mpbba.impl.NavigatorImpl.NavigatorAction.SHOW_SCREEN     // Catch:{ NoSuchFieldError -> 0x0089 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0089 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0089 }
            L_0x0089:
                int[] r1 = $SwitchMap$com$pokerstars$mpbba$impl$NavigatorImpl$NavigatorAction     // Catch:{ NoSuchFieldError -> 0x0093 }
                com.pokerstars.mpbba.impl.NavigatorImpl$NavigatorAction r4 = com.pokerstars.mpbba.impl.NavigatorImpl.NavigatorAction.DISMISS_SCREEN     // Catch:{ NoSuchFieldError -> 0x0093 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0093 }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x0093 }
            L_0x0093:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$NavigatorImpl$NavigatorAction     // Catch:{ NoSuchFieldError -> 0x009d }
                com.pokerstars.mpbba.impl.NavigatorImpl$NavigatorAction r1 = com.pokerstars.mpbba.impl.NavigatorImpl.NavigatorAction.UPDATE_SCREEN     // Catch:{ NoSuchFieldError -> 0x009d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009d }
            L_0x009d:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$NavigatorImpl$NavigatorAction     // Catch:{ NoSuchFieldError -> 0x00a7 }
                com.pokerstars.mpbba.impl.NavigatorImpl$NavigatorAction r1 = com.pokerstars.mpbba.impl.NavigatorImpl.NavigatorAction.PERFORM_TASK     // Catch:{ NoSuchFieldError -> 0x00a7 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a7 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x00a7 }
            L_0x00a7:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.activities.BaseActivityImpl.AnonymousClass6.<clinit>():void");
        }
    }

    private enum BackButtonType {
        NONE,
        LEFT_BACK,
        RIGHT_CLOSE
    }

    protected static class ContainerData implements Serializable {
        public static final long serialVersionUID = 0;

        /* renamed from: id  reason: collision with root package name */
        protected String f31973id;
        /* access modifiers changed from: private */
        public int position;
        /* access modifiers changed from: private */
        public int viewId;

        protected ContainerData(String str, int i10, int i11) {
            this.f31973id = str;
            this.position = i10;
            this.viewId = i11;
        }

        @NonNull
        public String toString() {
            return StyleConstants.SpecialSymbols.PLACEHOLDER_START + this.f31973id + ", " + this.position + " , " + this.viewId + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
        }
    }

    protected static class ContainersData implements Serializable {
        public static final long serialVersionUID = 0;
        protected ArrayList<ContainerData> data;
        protected String visibleFragmentId;

        protected ContainersData() {
        }

        @NonNull
        public String toString() {
            return StyleConstants.SpecialSymbols.PLACEHOLDER_START + this.visibleFragmentId + ", " + this.data + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
        }
    }

    public enum OperationStatus {
        DONE,
        WAITING_FOR_COMPLETION
    }

    private boolean activityCreatedWithCurrentNavigator(@Nullable Bundle bundle) {
        if (bundle != null) {
            return PlatformApplicationImpl.navigator().getNavigatorId().equals(BundleCompat.getSerializable(bundle, NAVIGATOR_ID_KEY, UUID.class));
        }
        return true;
    }

    private void addAllFloatingViews() {
        Context baseContext;
        if (this.floatingViewsContainer != null) {
            NavigatorImpl.log("BaseActivityImpl.addAllFloatingViews() " + this.navigatorActivityId);
            removeFloatingViewContainerImageView();
            HashMap<FloatingViewFactory, View> floatingViewsMap = PlatformApplicationImpl.navigator().getFloatingViewsMap();
            ArrayList arrayList = new ArrayList();
            boolean z10 = false;
            for (FloatingViewFactory next : PlatformApplicationImpl.navigator().getFloatingViewFactories()) {
                View view = floatingViewsMap.get(next);
                if (view != null) {
                    if (!z10) {
                        Context context = view.getContext();
                        if ((context instanceof MutableContextWrapper) && (baseContext = ((MutableContextWrapper) context).getBaseContext()) != this && (baseContext instanceof BaseActivityImpl)) {
                            ((BaseActivityImpl) baseContext).showImageInsteadOfFloatingViews();
                            z10 = true;
                        }
                    }
                    showFloatingView(view);
                } else {
                    arrayList.add(next);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                presentFloatingView((FloatingViewFactory) it.next(), false);
            }
        }
    }

    private void addViewToParent(ViewGroup viewGroup, View view) {
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        viewGroup.addView(view);
    }

    private void attachDrawerToContainer(View view, Fragment fragment) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.m0(view.getId()) != fragment) {
            s0 q10 = supportFragmentManager.q();
            q10.q(view.getId(), fragment);
            q10.l();
        }
    }

    private void closeDrawers() {
        CustomDrawerLayout customDrawerLayout = this.drawerLayout;
        if (customDrawerLayout != null) {
            customDrawerLayout.closeDrawers();
        }
    }

    private void detachFloatingViews() {
        ViewGroup viewGroup = this.floatingViewsContainer;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < childCount; i10++) {
                arrayList.add(this.floatingViewsContainer.getChildAt(i10));
            }
            this.floatingViewsContainer.removeAllViews();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                disconnectFloatingView((View) it.next());
            }
        }
    }

    private void disconnectFloatingView(View view) {
        if (view != null) {
            if (view instanceof ViewGroup) {
                int i10 = 0;
                while (true) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    if (i10 >= viewGroup.getChildCount()) {
                        break;
                    }
                    disconnectFloatingView(viewGroup.getChildAt(i10));
                    i10++;
                }
            }
            Context context = view.getContext();
            if (context instanceof MutableContextWrapper) {
                MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) context;
                if (mutableContextWrapper.getBaseContext() == this) {
                    mutableContextWrapper.setBaseContext((Context) null);
                }
            }
        }
    }

    private void dismissCurrentActivity(NavigatorUtils.ScreenData screenData, String str) {
        String activityCurrentScreenTag = PlatformApplicationImpl.navigator().getActivityCurrentScreenTag(this.navigatorActivityId);
        ScreenAnimHelper buildAnimDataForActivity = ScreenAnimHelper.buildAnimDataForActivity(screenData.getTag(), screenData);
        PlatformApplicationImpl.navigator().reportFragmentRemoved(activityCurrentScreenTag, true);
        if (!str.equals(activityCurrentScreenTag)) {
            PlatformApplicationImpl.navigator().dismissPrevious();
        }
        this.reportFinishToNavigator = true;
        NavigatorImpl.log("BaseActivityImpl.dismissCurrentActivity() -> finish() " + this.navigatorActivityId);
        finish();
        if (buildAnimDataForActivity.isValid()) {
            overridePendingTransition(buildAnimDataForActivity.enterAnim, buildAnimDataForActivity.exitAnim);
        }
    }

    @SuppressLint({"RtlHardcoded"})
    private void enableDrawer(FragmentDelegate.DrawerType drawerType, boolean z10, boolean z11) {
        int i10;
        int i11;
        CustomDrawerLayout customDrawerLayout = this.drawerLayout;
        if (customDrawerLayout != null) {
            customDrawerLayout.setDisableGestures(z11);
            if (drawerType == FragmentDelegate.DrawerType.LEFT) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            if (getDrawerFragment(drawerType) == null || !z10) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            this.drawerLayout.setDrawerLockMode(i11, i10);
        }
    }

    @Nullable
    private ContainersData getContainersSavedData(@Nullable Bundle bundle) {
        return (ContainersData) BundleCompat.getSerializable(bundle, CONTAINERS_SAVED_DATA_KEY, ContainersData.class);
    }

    @Nullable
    private StyleManager.Style getCurrentFragmentBackButtonStyle() {
        StyleManager.Style fragmentStyle = getFragmentStyle();
        if (fragmentStyle != null) {
            return fragmentStyle.getStyle("close-button");
        }
        return null;
    }

    private NavigationBarDelegate getCurrentFragmentNavigationBarDelegate() {
        Boolean bool;
        FragmentDelegate currentFragmentDelegate = getCurrentFragmentDelegate();
        StyleManager.Style fragmentStyle = getFragmentStyle();
        if (currentFragmentDelegate == null) {
            return null;
        }
        if (fragmentStyle == null) {
            bool = null;
        } else {
            bool = fragmentStyle.getBoolean(StyleManager.buildPath(StyleConstants.StyleNames.NAVIGATION_BAR, StyleConstants.PropertyNames.HIDDEN));
        }
        if (bool == null || !bool.booleanValue()) {
            return currentFragmentDelegate.getNavigationBarDelegate();
        }
        return null;
    }

    @Nullable
    private Fragment getDrawerFragment(FragmentDelegate.DrawerType drawerType) {
        FragmentDelegate currentFragmentDelegate;
        ScreenType screenType2 = this.screenType;
        if (screenType2 == ScreenType.DIALOG || screenType2 == ScreenType.OVERLAY || (currentFragmentDelegate = getCurrentFragmentDelegate()) == null) {
            return null;
        }
        return currentFragmentDelegate.getDrawerFragment(drawerType);
    }

    @Nullable
    private Fragment getFragmentByContainerNumber(int i10) {
        View containerView = getContainerView(i10);
        if (containerView != null) {
            return getSupportFragmentManager().m0(containerView.getId());
        }
        return null;
    }

    private NavigatorUtils.ScreenData getVisibleSecondaryScreen() {
        return getVisibleSecondaryScreenForContainer(getSelectedItem());
    }

    private NavigatorUtils.ScreenData getVisibleSecondaryScreenForContainer(int i10) {
        return PlatformApplicationImpl.navigator().getVisibleSecondaryScreenForActivityContainer(this.navigatorActivityId, i10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0010, code lost:
        r2 = com.pokerstars.mpbba.impl.PlatformApplicationImpl.navigator().getActivityCurrentScreenTag(r5.navigatorActivityId);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.pokerstars.mpbba.impl.activities.BaseActivityImpl.OperationStatus handleDismissFragmentRequest(com.pokerstars.mpbba.impl.utils.NavigatorUtils.ScreenData r6) {
        /*
            r5 = this;
            com.pokerstars.mpbba.impl.activities.BaseActivityImpl$OperationStatus r0 = com.pokerstars.mpbba.impl.activities.BaseActivityImpl.OperationStatus.DONE
            java.lang.String r1 = r6.getTag()
            android.os.Bundle r2 = r6.getData()
            boolean r2 = com.pokerstars.mpbba.impl.utils.NavigatorBundleUtils.isCascadedDismiss(r2)
            if (r2 == 0) goto L_0x003b
            com.pokerstars.mpbba.api.Navigator r2 = com.pokerstars.mpbba.impl.PlatformApplicationImpl.navigator()
            java.lang.String r3 = r5.navigatorActivityId
            java.lang.String r2 = r2.getActivityCurrentScreenTag(r3)
            com.pokerstars.mpbba.api.Navigator r3 = com.pokerstars.mpbba.impl.PlatformApplicationImpl.navigator()
            com.pokerstars.mpbba.impl.utils.NavigatorScreenNode r3 = r3.getScreenNodeWithTag(r2)
            if (r3 == 0) goto L_0x003b
            com.pokerstars.mpbba.impl.utils.NavigatorScreenNode r3 = r3.getParent()
            if (r3 == 0) goto L_0x003b
            com.pokerstars.mpbba.impl.utils.NavigatorScreenNode r4 = r3.findPushedScreenWithTag(r1)
            if (r4 == 0) goto L_0x003b
            com.pokerstars.mpbba.api.Navigator r4 = com.pokerstars.mpbba.impl.PlatformApplicationImpl.navigator()
            boolean r3 = r4.isRootNavigatorNode(r3)
            if (r3 != 0) goto L_0x003b
            r1 = r2
        L_0x003b:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.pokerstars.mpbba.api.Navigator r3 = com.pokerstars.mpbba.impl.PlatformApplicationImpl.navigator()
            java.lang.String r4 = r5.navigatorActivityId
            java.lang.Integer r3 = r3.getListOfPushedScreensForTag(r4, r1, r2)
            if (r3 == 0) goto L_0x0066
            java.util.Iterator r1 = r2.iterator()
        L_0x0050:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x006b
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            com.pokerstars.mpbba.impl.activities.BaseActivityImpl$OperationStatus r2 = r5.removeSecondaryFragment(r2, r6)
            com.pokerstars.mpbba.impl.activities.BaseActivityImpl$OperationStatus r3 = com.pokerstars.mpbba.impl.activities.BaseActivityImpl.OperationStatus.WAITING_FOR_COMPLETION
            if (r2 != r3) goto L_0x0050
            r0 = r3
            goto L_0x0050
        L_0x0066:
            r5.dismissCurrentActivity(r6, r1)
            com.pokerstars.mpbba.impl.activities.BaseActivityImpl$OperationStatus r0 = com.pokerstars.mpbba.impl.activities.BaseActivityImpl.OperationStatus.WAITING_FOR_COMPLETION
        L_0x006b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.activities.BaseActivityImpl.handleDismissFragmentRequest(com.pokerstars.mpbba.impl.utils.NavigatorUtils$ScreenData):com.pokerstars.mpbba.impl.activities.BaseActivityImpl$OperationStatus");
    }

    private void handleRunTask(@NotNull NavigatorUtils.ScreenData screenData) {
        Runnable task = screenData.getTask();
        if (task instanceof Navigator.TaskActivityRunnable) {
            ((Navigator.TaskActivityRunnable) task).setActivity(this);
        }
        task.run();
        if (task instanceof Navigator.TaskActivityRunnable) {
            ((Navigator.TaskActivityRunnable) task).setActivity((Activity) null);
        }
    }

    private OperationStatus handleScreenRequest(@Nullable NavigatorUtils.ScreenData screenData) {
        NavigatorImpl.log("handleScreenRequest()" + screenData);
        OperationStatus operationStatus = OperationStatus.WAITING_FOR_COMPLETION;
        if (screenData != null) {
            switch (AnonymousClass6.$SwitchMap$com$pokerstars$mpbba$api$ScreenType[screenData.getType().ordinal()]) {
                case 1:
                case 2:
                    startNewActivity(screenData, true);
                    break;
                case 3:
                case 4:
                case 5:
                    Fragment fragment = screenData.getFragment();
                    if (fragment == null || fragment.isAdded()) {
                        if (this.handleRequestTime <= PlatformApplicationImpl.navigator().getDefaultHandleRequestTimeout()) {
                            NavigatorImpl.log("Postpone screen request");
                            PlatformApplication.getInstance().postDelayed(new e(this, screenData), 200);
                            break;
                        } else {
                            SrvApplicationImpl instance = SrvApplicationImpl.getInstance();
                            instance.reportNonFatalError("startNewActivity() after timeout. Screen data = " + screenData);
                            this.handleRequestTime = 0;
                            startNewActivity(screenData, false);
                            break;
                        }
                    } else {
                        this.handleRequestTime = 0;
                        startNewActivity(screenData, false);
                        break;
                    }
                    break;
                case 6:
                    pushSecondaryScreen();
                    break;
            }
        }
        return operationStatus;
    }

    private OperationStatus handleUpdateScreenRequest(NavigatorUtils.ScreenData screenData) {
        OperationStatus operationStatus = OperationStatus.DONE;
        int i10 = AnonymousClass6.$SwitchMap$com$pokerstars$mpbba$impl$NavigatorImpl$UpdateScreenAction[NavigatorBundleUtils.getUpdateScreenAction(screenData.getData()).ordinal()];
        if (i10 == 1) {
            updateScreen();
        } else if (i10 == 2) {
            openDrawer(FragmentDelegate.DrawerType.LEFT);
        } else if (i10 == 3) {
            openDrawer(FragmentDelegate.DrawerType.RIGHT);
        } else if (i10 == 4) {
            closeDrawers();
        }
        return operationStatus;
    }

    /* access modifiers changed from: private */
    public void handleUserInteraction() {
        if (!this.isUserLeaving) {
            PlatformApplicationImpl.navigator().handleUserInteraction();
        }
    }

    /* access modifiers changed from: private */
    public boolean hasLeftBackButton() {
        boolean z10;
        FragmentDelegate currentFragmentDelegate = getCurrentFragmentDelegate();
        if (currentFragmentDelegate == null || (!currentFragmentDelegate.showBackButtonInsteadOfLeftDrawerIcon() && !currentFragmentDelegate.showLeftBackButton())) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (getBackButtonType() != BackButtonType.LEFT_BACK || isBackButtonHidden() || (!z10 && !hasPushedScreens())) {
            return false;
        }
        return true;
    }

    private boolean hasPushedScreens() {
        return getVisibleSecondaryScreen() != null;
    }

    private ObjectAnimator inflateAnimator(int i10) {
        if (i10 == 0) {
            return null;
        }
        return (ObjectAnimator) AnimatorInflater.loadAnimator(this, i10);
    }

    private boolean isBackButtonHidden() {
        Boolean bool;
        StyleManager.Style currentFragmentBackButtonStyle = getCurrentFragmentBackButtonStyle();
        if (currentFragmentBackButtonStyle == null || (bool = currentFragmentBackButtonStyle.getBoolean(StyleConstants.PropertyNames.HIDDEN)) == null || !bool.booleanValue()) {
            return false;
        }
        return true;
    }

    private boolean isDisableDrawerGesture() {
        Boolean bool;
        StyleManager.Style fragmentStyle = getFragmentStyle();
        if (fragmentStyle == null || (bool = fragmentStyle.getBoolean(StyleManager.buildPath(StyleConstants.StyleNames.DRAWER, StyleConstants.PropertyNames.DISABLE_GESTURES))) == null || !bool.booleanValue()) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$createRightBackButton$5(View view) {
        FragmentDelegate currentFragmentDelegate = getCurrentFragmentDelegate();
        if (currentFragmentDelegate == null || currentFragmentDelegate.shouldClose()) {
            dismissCurrentFragment();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$doNavigatorOperation$2(NavigatorUtils.ScreenData screenData) {
        Navigator navigator = PlatformApplicationImpl.navigator();
        navigator.finishedScreenRequest("doNavigatorOperation() " + screenData, this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$handleScreenRequest$4(NavigatorUtils.ScreenData screenData) {
        this.handleRequestTime += 200;
        handleScreenRequest(screenData);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3() {
        try {
            if (!this.saveInstanceStatePerformed) {
                updateDrawer();
                updateActionBar();
                updateActivitySize();
            }
        } catch (Throwable th2) {
            reportExceptionAndRestart("updateScreenRunnable failed", th2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onResume$0() {
        if (this.reportFinishToNavigator) {
            this.reportFinishToNavigator = false;
            PlatformApplicationImpl.navigator().finishedScreenRequest("onResume()", this);
        }
        if (PlatformApplicationImpl.navigator().isCurrentNodeActivityId(this.navigatorActivityId) && !(getFragmentByContainerNumber(0) instanceof m)) {
            addAllFloatingViews();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$presentFloatingView$6(FloatingView floatingView, StyleManager.Style style, String str, boolean z10, FrameLayout frameLayout) {
        Boolean bool;
        boolean z11 = true;
        floatingView.setTranslationX(StyleManagerImpl.getStylePropertySizeWithSavedData(this, style, str, StyleConstants.PropertyNames.FLOATING_VIEW_OFFSET_X, true));
        floatingView.setTranslationY(StyleManagerImpl.getStylePropertySizeWithSavedData(this, style, str, StyleConstants.PropertyNames.FLOATING_VIEW_OFFSET_Y, false));
        if (style == null) {
            bool = null;
        } else {
            bool = style.getBoolean(StyleConstants.PropertyNames.FLOATING_VIEW_MOVABLE);
        }
        if (bool != null && !bool.booleanValue()) {
            z11 = false;
        }
        floatingView.setMovable(z11);
        if (z10) {
            frameLayout.setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$pushSecondaryScreen$1() {
        updateScreen();
        PlatformApplicationImpl.navigator().finishedScreenRequest("pushSecondaryScreen()", this);
    }

    private void openDrawer(FragmentDelegate.DrawerType drawerType) {
        View view;
        View view2;
        if (this.drawerLayout != null && getDrawerFragment(drawerType) != null) {
            FragmentDelegate.DrawerType drawerType2 = FragmentDelegate.DrawerType.LEFT;
            if (drawerType == drawerType2) {
                view = this.leftDrawerContainerView;
            } else {
                view = this.rightDrawerContainerView;
            }
            if (drawerType == drawerType2) {
                view2 = this.rightDrawerContainerView;
            } else {
                view2 = this.leftDrawerContainerView;
            }
            this.drawerLayout.closeDrawer(view2);
            this.drawerLayout.openDrawer(view);
        }
    }

    private void performPushSecondaryFadeAnimation() {
        setBlackBgVisibility(0);
        ObjectAnimator inflateAnimator = inflateAnimator(R.animator.fade_out);
        Objects.requireNonNull(inflateAnimator);
        ObjectAnimator objectAnimator = inflateAnimator;
        inflateAnimator.setTarget(this.baseView);
        inflateAnimator.addListener(new AnimatorListenerAdapter() {
            /* access modifiers changed from: private */
            public /* synthetic */ void lambda$onAnimationEnd$0() {
                BaseActivityImpl.this.updateScreen();
            }

            public void onAnimationEnd(Animator animator) {
                BaseActivityImpl.this.handler.post(new j(this));
            }
        });
        ObjectAnimator inflateAnimator2 = inflateAnimator(R.animator.fade_in);
        Objects.requireNonNull(inflateAnimator2);
        ObjectAnimator objectAnimator2 = inflateAnimator2;
        inflateAnimator2.setTarget(this.baseView);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setTarget(this.baseView);
        animatorSet.playSequentially(new Animator[]{inflateAnimator, inflateAnimator2});
        animatorSet.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                BaseActivityImpl.this.setBlackBgVisibility(8);
                PlatformApplicationImpl.navigator().finishedScreenRequest("performPushSecondaryFadeAnimation()", BaseActivityImpl.this);
                BaseActivityImpl.this.updateScreen();
            }
        });
        animatorSet.start();
    }

    /* access modifiers changed from: private */
    public boolean performRemovePushedFragment(String str, Fragment fragment) {
        if (!(this.saveInstanceStatePerformed || str == null || fragment == null)) {
            try {
                s0 q10 = getSupportFragmentManager().q();
                q10.p(fragment);
                q10.l();
                PlatformApplicationImpl.navigator().reportFragmentRemoved(str, false);
                this.pushedScreenBeingRemovedTag = null;
                return true;
            } catch (Throwable th2) {
                reportExceptionAndRestart("performRemovePushedFragment failed", th2);
            }
        }
        return false;
    }

    private void pushSecondaryScreen() {
        boolean z10;
        NavigatorUtils.ScreenData workingScreenData = PlatformApplicationImpl.navigator().getWorkingScreenData();
        if (workingScreenData != null) {
            String tag = workingScreenData.getTag();
            int selectedItem2 = getSelectedItem();
            s0 q10 = getSupportFragmentManager().q();
            View containerView = getContainerView(selectedItem2);
            if (workingScreenData.getAnimationType() == Navigator.AnimationType.FADE_IN_OUT) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                ScreenAnimHelper buildAnimDataForFragmentEnter = ScreenAnimHelper.buildAnimDataForFragmentEnter(workingScreenData);
                if (buildAnimDataForFragmentEnter.isValid() && !buildAnimDataForFragmentEnter.isNoAnimation()) {
                    q10.s(buildAnimDataForFragmentEnter.enterAnim, buildAnimDataForFragmentEnter.exitAnim);
                }
            }
            q10.c(containerView.getId(), workingScreenData.useFragment(), tag);
            q10.l();
            setActivityIdForScreenData(workingScreenData);
            if (z10) {
                performPushSecondaryFadeAnimation();
            } else {
                this.handler.post(new d(this));
            }
        } else {
            throw new RuntimeException("No secondary fragment available");
        }
    }

    /* access modifiers changed from: private */
    public void removeFloatingViewContainerImageView() {
        if (this.floatingViewsContainerImageView != null) {
            NavigatorImpl.log("BaseActivityImpl.removeFloatingViewContainerImageView() " + this.navigatorActivityId);
            this.floatingViewsContainer.removeView(this.floatingViewsContainerImageView);
            this.floatingViewsContainerImageView = null;
        }
    }

    private OperationStatus removeSecondaryFragment(final String str, NavigatorUtils.ScreenData screenData) {
        this.pushedScreenBeingRemovedTag = str;
        OperationStatus operationStatus = OperationStatus.WAITING_FOR_COMPLETION;
        if (str != null) {
            final Fragment n02 = getSupportFragmentManager().n0(str);
            if (n02 == null) {
                return operationStatus;
            }
            final Navigator.AnimationType dismissAnimationType = ScreenAnimHelper.getDismissAnimationType(str, screenData);
            ScreenAnimHelper buildAnimDataForFragmentDismiss = ScreenAnimHelper.buildAnimDataForFragmentDismiss(dismissAnimationType);
            View view = this.currentContainerView;
            View view2 = n02.getView();
            if (dismissAnimationType == Navigator.AnimationType.FADE_IN_OUT) {
                setBlackBgVisibility(0);
                view = this.baseView;
                view2 = view;
            }
            if (buildAnimDataForFragmentDismiss.isValid() && !buildAnimDataForFragmentDismiss.isNoAnimation() && view != null && view2 != null) {
                AnimatorSet animatorSet = new AnimatorSet();
                ObjectAnimator inflateAnimator = inflateAnimator(buildAnimDataForFragmentDismiss.exitAnim);
                if (inflateAnimator != null) {
                    inflateAnimator.setTarget(view2);
                    inflateAnimator.addListener(new AnimatorListenerAdapter() {
                        public void onAnimationEnd(Animator animator) {
                            if (dismissAnimationType == Navigator.AnimationType.FADE_IN_OUT) {
                                BaseActivityImpl.this.updateScreen();
                                boolean unused = BaseActivityImpl.this.performRemovePushedFragment(str, n02);
                            }
                        }
                    });
                }
                ObjectAnimator inflateAnimator2 = inflateAnimator(buildAnimDataForFragmentDismiss.enterAnim);
                if (inflateAnimator2 != null) {
                    inflateAnimator2.setTarget(view);
                }
                animatorSet.addListener(new AnimatorListenerAdapter() {
                    public void onAnimationEnd(Animator animator) {
                        if (dismissAnimationType != Navigator.AnimationType.FADE_IN_OUT) {
                            boolean unused = BaseActivityImpl.this.performRemovePushedFragment(str, n02);
                            BaseActivityImpl.this.updateScreen();
                        } else {
                            BaseActivityImpl.this.setBlackBgVisibility(8);
                        }
                        BaseActivityImpl baseActivityImpl = BaseActivityImpl.this;
                        baseActivityImpl.concurrentRemoveSecondaryAnimations = baseActivityImpl.concurrentRemoveSecondaryAnimations - 1;
                        if (BaseActivityImpl.this.concurrentRemoveSecondaryAnimations == 0) {
                            PlatformApplicationImpl.navigator().finishedScreenRequest("removeSecondaryFragment() animation end", BaseActivityImpl.this);
                        }
                    }
                });
                ArrayList arrayList = new ArrayList();
                if (inflateAnimator != null) {
                    arrayList.add(inflateAnimator);
                }
                if (inflateAnimator2 != null) {
                    arrayList.add(inflateAnimator2);
                }
                animatorSet.playSequentially(arrayList);
                this.concurrentRemoveSecondaryAnimations++;
                animatorSet.start();
                return operationStatus;
            } else if (performRemovePushedFragment(str, n02)) {
                return OperationStatus.DONE;
            } else {
                return operationStatus;
            }
        } else {
            NavigatorImpl.log("Did not find requested tag");
            return OperationStatus.DONE;
        }
    }

    /* access modifiers changed from: private */
    public void setBlackBgVisibility(int i10) {
        View view = this.blackBgView;
        if (view != null) {
            view.setVisibility(i10);
        }
    }

    @NonNull
    private void setDrawerDrawable(@Nullable Drawable drawable, StyleManager.Style style) {
        e0.d dVar;
        Integer color;
        DrawerArrowDrawableIcon drawerArrowDrawableIcon;
        if (drawable == null) {
            dVar = new e0.d(this);
        } else if (drawable instanceof e0.d) {
            dVar = (e0.d) drawable;
        } else {
            if (drawable instanceof BitmapDrawable) {
                drawerArrowDrawableIcon = new DrawerArrowDrawableIcon((Context) this, (BitmapDrawable) drawable);
            } else if (drawable instanceof StyleManagerImpl.CustomizedStateListDrawable) {
                drawerArrowDrawableIcon = new DrawerArrowDrawableIcon((Context) this, (StyleManagerImpl.CustomizedStateListDrawable) drawable);
            } else if (drawable instanceof VectorDrawable) {
                drawerArrowDrawableIcon = new DrawerArrowDrawableIcon((Context) this, (VectorDrawable) drawable);
            } else if (drawable instanceof j) {
                drawerArrowDrawableIcon = new DrawerArrowDrawableIcon((Context) this, (j) drawable);
            } else {
                throw new RuntimeException("Expecting DrawerArrowDrawable, CustomizedStateListDrawable, BitmapDrawable or VectorDrawableCompat");
            }
            dVar = drawerArrowDrawableIcon;
        }
        if (!(style == null || (color = style.getColor(StyleManager.buildPath(StyleConstants.StyleNames.DRAWER_BUTTON, "color"))) == null)) {
            if (dVar instanceof DrawerArrowDrawableIcon) {
                ((DrawerArrowDrawableIcon) dVar).setTintColor(color.intValue());
            } else {
                dVar.setColor(color.intValue());
            }
        }
        b bVar = this.actionBarDrawerToggle;
        if (bVar != null) {
            bVar.i(dVar);
            this.actionBarDrawerToggle.j(true);
        }
    }

    private void setLeftButtons(List<View> list) {
        boolean z10;
        int i10;
        if (this.toolbar != null) {
            this.leftButtonsContainer.removeAllViews();
            if (list == null || list.size() <= 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            ViewGroup viewGroup = this.leftButtonsContainer;
            if (z10) {
                i10 = this.rightButtonsContainer.getPaddingRight();
            } else {
                i10 = 0;
            }
            viewGroup.setPadding(0, 0, i10, 0);
            if (z10) {
                for (View addViewToParent : list) {
                    addViewToParent(this.leftButtonsContainer, addViewToParent);
                }
            }
        }
    }

    private void setRightButtons(List<View> list) {
        if (this.toolbar != null) {
            this.rightButtonsContainer.removeAllViews();
            if (list != null) {
                for (View addViewToParent : list) {
                    addViewToParent(this.rightButtonsContainer, addViewToParent);
                }
            }
            if (getBackButtonType() == BackButtonType.RIGHT_CLOSE && !isBackButtonHidden()) {
                addViewToParent(this.rightButtonsContainer, createRightBackButton());
            }
        }
    }

    private void setSaveInstanceStatePerformed(boolean z10) {
        this.saveInstanceStatePerformed = z10;
    }

    private void setTitleCustomView(View view) {
        if (this.toolbar != null) {
            this.titleCustomViewContainer.removeAllViews();
            if (view != null) {
                addViewToParent(this.titleCustomViewContainer, view);
            }
        }
    }

    private void setTitleText(String str, StyleManager.Style style) {
        if (this.toolbar == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.titleTextView.setVisibility(8);
            return;
        }
        this.titleTextView.setVisibility(0);
        this.titleTextView.setText(str);
        if (style != null) {
            applyStyle(style, StyleManager.buildPath(StyleConstants.StyleNames.NAVIGATION_BAR, StyleConstants.StyleNames.TITLE_TEXT), this.titleTextView);
        }
    }

    private void setViewMutableContext(View view) {
        Context context = view.getContext();
        if (context instanceof MutableContextWrapper) {
            ((MutableContextWrapper) context).setBaseContext(this);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    setViewMutableContext(viewGroup.getChildAt(i10));
                }
                return;
            }
            return;
        }
        throw new RuntimeException("View " + view + " doesn't have a MutableContextWrapper");
    }

    private void setupFragmentContainers(Bundle bundle) {
        ArrayList<ContainerData> arrayList;
        if (this.containersBaseView.getChildCount() == 0) {
            ContainersData containersSavedData = getContainersSavedData(bundle);
            if (containersSavedData == null || (arrayList = containersSavedData.data) == null) {
                int containersCount = getContainersCount();
                for (int i10 = 0; i10 < containersCount; i10++) {
                    addScreenContainer(getPrimaryScreenId(i10), i10, View.generateViewId());
                }
                return;
            }
            Iterator<ContainerData> it = arrayList.iterator();
            while (it.hasNext()) {
                ContainerData next = it.next();
                addScreenContainer(next.f31973id, next.position, next.viewId);
                if (next.f31973id.equals(containersSavedData.visibleFragmentId)) {
                    setSelectedItem(next.position);
                    showContainer(next.position);
                }
            }
        }
    }

    private void setupLeftDrawer(Fragment fragment) {
        attachDrawerToContainer(this.leftDrawerContainerView, fragment);
        if (this.actionBarDrawerToggle == null) {
            b bVar = new b(this, this.drawerLayout, getToolbarView(), 0, 0);
            this.actionBarDrawerToggle = bVar;
            this.originalToolbarListener = bVar.f();
            this.drawerLayout.addDrawerListener(this.actionBarDrawerToggle);
        }
    }

    private void setupToolbar() {
        Toolbar toolbar2 = (Toolbar) this.baseView.findViewById(R.id.base_activity_toolbar);
        this.toolbar = toolbar2;
        if (toolbar2 != null) {
            this.titleTextView = (TextView) toolbar2.findViewById(R.id.toolbar_title);
            this.titleCustomViewContainer = (ViewGroup) this.toolbar.findViewById(R.id.toolbar_title_custom_view_container);
            this.leftButtonsContainer = (ViewGroup) this.toolbar.findViewById(R.id.toolbar_left_buttons_container);
            this.rightButtonsContainer = (ViewGroup) this.toolbar.findViewById(R.id.toolbar_right_buttons_container);
            this.originalToolbarContentInsetStartWithNavigation = this.toolbar.getContentInsetStartWithNavigation();
        }
        setSupportActionBar(this.toolbar);
        Toolbar toolbar3 = this.toolbar;
        if (toolbar3 != null) {
            toolbar3.setVisibility(0);
            this.toolbar.setNavigationOnClickListener(this.toolbarNavigationOnClickListener);
        }
        updateActionBar();
    }

    private void startNewActivity(NavigatorUtils.ScreenData screenData, boolean z10) {
        NavigatorImpl.log("startNewActivity() from " + this.navigatorActivityId + " for screenData " + screenData);
        startActivity(NavigatorUtils.getNewActivityIntent(this, screenData, NavigatorBundleUtils.getOrientation(screenData.getData()), z10, screenData.getData()));
        if (z10) {
            finish();
        }
        ScreenAnimHelper buildAnimDataForActivity = ScreenAnimHelper.buildAnimDataForActivity(screenData.getTag(), screenData);
        if (buildAnimDataForActivity.isValid()) {
            overridePendingTransition(buildAnimDataForActivity.enterAnim, buildAnimDataForActivity.exitAnim);
        }
    }

    private void updateActionBar() {
        String str;
        NavigationBarDelegate currentFragmentNavigationBarDelegate = getCurrentFragmentNavigationBarDelegate();
        if (currentFragmentNavigationBarDelegate != null) {
            StyleManager.Style fragmentStyle = getFragmentStyle();
            boolean hasLeftBackButton = hasLeftBackButton();
            a supportActionBar = getSupportActionBar();
            supportActionBar.s(false);
            if (this.actionBarDrawerToggle != null) {
                updateActionBarDrawerToggle(hasLeftBackButton, fragmentStyle);
            } else {
                updateActionBarWithoutDrawerToggle(supportActionBar, hasLeftBackButton);
            }
            View titleView = currentFragmentNavigationBarDelegate.getTitleView();
            Drawable drawable = null;
            if (titleView != null) {
                str = null;
            } else {
                str = currentFragmentNavigationBarDelegate.getTitleText();
            }
            List<View> rightButtons = currentFragmentNavigationBarDelegate.getRightButtons();
            if (!hasLeftBackButton()) {
                if (fragmentStyle != null) {
                    drawable = fragmentStyle.getStateDrawable(StyleManager.buildPath(StyleConstants.StyleNames.DRAWER_BUTTON, "image"), StyleManager.buildPath(StyleConstants.StyleNames.DRAWER_BUTTON, StyleConstants.PropertyNames.IMAGE_PRESSED));
                }
                setDrawerDrawable(drawable, fragmentStyle);
            }
            setTitleText(str, fragmentStyle);
            setTitleCustomView(titleView);
            setLeftButtons(currentFragmentNavigationBarDelegate.getLeftButtons());
            setRightButtons(rightButtons);
            Toolbar toolbar2 = this.toolbar;
            if (toolbar2 != null) {
                toolbar2.setContentInsetStartWithNavigation(this.originalToolbarContentInsetStartWithNavigation);
            }
            if (fragmentStyle != null) {
                applyStyle(fragmentStyle, StyleConstants.StyleNames.NAVIGATION_BAR, this.toolbar);
            }
            showNavigationBar();
            return;
        }
        hideNavigationBar();
    }

    private void updateActionBarDrawerToggle(boolean z10, @Nullable StyleManager.Style style) {
        boolean z11;
        Drawable drawable;
        this.actionBarDrawerToggle.n();
        NavigationBarDelegate currentFragmentNavigationBarDelegate = getCurrentFragmentNavigationBarDelegate();
        if (z10 || currentFragmentNavigationBarDelegate == null) {
            z11 = false;
        } else {
            z11 = true;
        }
        this.actionBarDrawerToggle.j(z11);
        if (z10) {
            if (style == null) {
                drawable = null;
            } else {
                drawable = style.getDrawable(StyleManager.buildPath("close-button", "image"));
            }
            this.actionBarDrawerToggle.k(getBackButtonDrawable(style, drawable));
        }
        this.actionBarDrawerToggle.m(this.toolbarNavigationOnClickListener);
    }

    private void updateActionBarWithoutDrawerToggle(a aVar, boolean z10) {
        boolean z11;
        aVar.u(getBackButtonDrawable(getFragmentStyle(), (Drawable) null));
        aVar.r(z10);
        if (!z10 || !hasPushedScreens()) {
            z11 = false;
        } else {
            z11 = true;
        }
        aVar.v(z11);
    }

    /* access modifiers changed from: private */
    public void updateScreen() {
        View view = this.baseView;
        if (view != null) {
            view.removeCallbacks(this.updateScreenRunnable);
            if (!this.saveInstanceStatePerformed) {
                this.baseView.post(this.updateScreenRunnable);
            }
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public View addScreenContainer(String str, int i10, int i11) {
        View inflate = getLayoutInflater().inflate(R.layout.base_activity_container, this.containersBaseView, false);
        inflate.setId(i11);
        inflate.setTag(new ContainerData(str, i10, i11));
        this.containersBaseView.addView(inflate);
        return inflate;
    }

    /* access modifiers changed from: protected */
    public void applyStyle(StyleManager.Style style, String str, View view) {
        StyleManager.applyStyle(style, str, view, (Context) null);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public ContainersData buildContainersData() {
        ContainersData containersData = new ContainersData();
        ViewGroup viewGroup = this.containersBaseView;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            containersData.data = new ArrayList<>(childCount);
            int selectedItem2 = getSelectedItem();
            for (int i10 = 0; i10 < childCount; i10++) {
                ContainerData containerData = (ContainerData) this.containersBaseView.getChildAt(i10).getTag();
                containersData.data.add(containerData);
                if (containerData.position == selectedItem2) {
                    containersData.visibleFragmentId = containerData.f31973id;
                }
            }
        }
        return containersData;
    }

    public View createRightBackButton() {
        StyleManager.Style currentFragmentBackButtonStyle = getCurrentFragmentBackButtonStyle();
        ImageView imageView = new ImageView(this);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.right_button_min_size);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.right_button_padding);
        imageView.setMinimumWidth(dimensionPixelSize);
        imageView.setMinimumHeight(dimensionPixelSize);
        imageView.setPadding(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
        if (currentFragmentBackButtonStyle != null) {
            StyleImpl styleImpl = (StyleImpl) currentFragmentBackButtonStyle;
            Drawable stateListDrawable = StyleManagerImpl.getStateListDrawable(styleImpl.getValue(this, "image"), styleImpl.getValue(this, StyleConstants.PropertyNames.IMAGE_PRESSED));
            RightCloseButtonDrawable rightCloseButtonDrawable = stateListDrawable;
            if (stateListDrawable == null) {
                RightCloseButtonDrawable rightCloseButtonDrawable2 = new RightCloseButtonDrawable(this);
                rightCloseButtonDrawable = rightCloseButtonDrawable2;
                if (styleImpl.contains("color")) {
                    rightCloseButtonDrawable2.setColor(currentFragmentBackButtonStyle.getColor("color").intValue());
                    rightCloseButtonDrawable = rightCloseButtonDrawable2;
                }
            }
            imageView.setImageDrawable(rightCloseButtonDrawable);
            StyleImpl.StyleValue value = styleImpl.getValue(this, StyleConstants.PropertyNames.PADDING);
            if (value != null) {
                Rect parseRect = StyleImpl.parseRect(value.getString());
                StyleManagerImpl instance = StyleManagerImpl.getInstance();
                if (instance != null) {
                    instance.convertDpRectToPxRect(parseRect);
                    imageView.setPadding(parseRect.left, parseRect.top, parseRect.right, parseRect.bottom);
                }
            }
        } else {
            imageView.setImageDrawable(new RightCloseButtonDrawable(this));
        }
        imageView.setOnClickListener(new a(this));
        return imageView;
    }

    /* access modifiers changed from: protected */
    public void dismissCurrentFragment() {
        if (PlatformApplicationImpl.navigator().showingTopMostScreen()) {
            PlatformApplicationImpl.navigator().reportFragmentFocusChanged(getCurrentFragment(), false);
            PlatformApplicationImpl.navigator().dismissLastActivity(this.navigatorActivityId);
            super.onBackPressed();
            return;
        }
        PlatformApplicationImpl.navigator().dismiss(getCurrentFragment(), Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    public void dismissFloatingView(FloatingViewFactory floatingViewFactory) {
        if (floatingViewFactory != null && this.floatingViewsContainer != null) {
            NavigatorImpl.log("BaseActivityImpl.dismissFloatingView() " + this.navigatorActivityId);
            HashMap<FloatingViewFactory, View> floatingViewsMap = PlatformApplicationImpl.navigator().getFloatingViewsMap();
            View view = floatingViewsMap.get(floatingViewFactory);
            this.floatingViewsContainer.removeView(view);
            disconnectFloatingView(view);
            floatingViewsMap.remove(floatingViewFactory);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void doNavigatorOperation(com.pokerstars.mpbba.impl.NavigatorImpl.NavigatorAction r3, @androidx.annotation.Nullable com.pokerstars.mpbba.impl.utils.NavigatorUtils.ScreenData r4) {
        /*
            r2 = this;
            com.pokerstars.mpbba.impl.activities.BaseActivityImpl$OperationStatus r0 = com.pokerstars.mpbba.impl.activities.BaseActivityImpl.OperationStatus.DONE
            if (r4 == 0) goto L_0x002c
            int[] r1 = com.pokerstars.mpbba.impl.activities.BaseActivityImpl.AnonymousClass6.$SwitchMap$com$pokerstars$mpbba$impl$NavigatorImpl$NavigatorAction
            int r3 = r3.ordinal()
            r3 = r1[r3]
            r1 = 1
            if (r3 == r1) goto L_0x0027
            r1 = 2
            if (r3 == r1) goto L_0x0022
            r1 = 3
            if (r3 == r1) goto L_0x001d
            r1 = 4
            if (r3 == r1) goto L_0x0019
            goto L_0x002c
        L_0x0019:
            r2.handleRunTask(r4)
            goto L_0x002c
        L_0x001d:
            com.pokerstars.mpbba.impl.activities.BaseActivityImpl$OperationStatus r3 = r2.handleUpdateScreenRequest(r4)
            goto L_0x002d
        L_0x0022:
            com.pokerstars.mpbba.impl.activities.BaseActivityImpl$OperationStatus r3 = r2.handleDismissFragmentRequest(r4)
            goto L_0x002d
        L_0x0027:
            com.pokerstars.mpbba.impl.activities.BaseActivityImpl$OperationStatus r3 = r2.handleScreenRequest(r4)
            goto L_0x002d
        L_0x002c:
            r3 = r0
        L_0x002d:
            if (r3 != r0) goto L_0x0039
            android.os.Handler r3 = r2.handler
            com.pokerstars.mpbba.impl.activities.i r0 = new com.pokerstars.mpbba.impl.activities.i
            r0.<init>(r2, r4)
            r3.post(r0)
        L_0x0039:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.activities.BaseActivityImpl.doNavigatorOperation(com.pokerstars.mpbba.impl.NavigatorImpl$NavigatorAction, com.pokerstars.mpbba.impl.utils.NavigatorUtils$ScreenData):void");
    }

    public void finish() {
        super.finish();
        Navigator navigator = PlatformApplicationImpl.navigator();
        navigator.removeAllScreenForActivity(this.navigatorActivityId);
        if (this.reportFinishToNavigator) {
            this.reportFinishToNavigator = false;
            navigator.finishedScreenRequest("finish()", this);
        }
    }

    public Drawable getBackButtonDrawable(@Nullable StyleManager.Style style, @Nullable Drawable drawable) {
        Integer color;
        if (drawable == null) {
            drawable = h.f(this.baseView.getResources(), BACK_BUTTON_RES_ID, getTheme());
        }
        if (!(style == null || drawable == null || (color = style.getColor(StyleManager.buildPath("close-button", "color"))) == null)) {
            drawable.setColorFilter(new PorterDuffColorFilter(color.intValue(), PorterDuff.Mode.SRC_IN));
        }
        return drawable;
    }

    /* access modifiers changed from: protected */
    public BackButtonType getBackButtonType() {
        BackButtonType backButtonType = BackButtonType.NONE;
        FragmentDelegate currentFragmentDelegate = getCurrentFragmentDelegate();
        if (hasPushedScreens() || (currentFragmentDelegate != null && currentFragmentDelegate.showLeftBackButton())) {
            return BackButtonType.LEFT_BACK;
        }
        int i10 = AnonymousClass6.$SwitchMap$com$pokerstars$mpbba$api$ScreenType[this.screenType.ordinal()];
        if (i10 == 3 || i10 == 4 || i10 == 5) {
            return BackButtonType.RIGHT_CLOSE;
        }
        if (currentFragmentDelegate == null || !currentFragmentDelegate.showBackButtonInsteadOfLeftDrawerIcon() || currentFragmentDelegate.getDrawerFragment(FragmentDelegate.DrawerType.LEFT) == null) {
            return backButtonType;
        }
        return BackButtonType.LEFT_BACK;
    }

    @Nullable
    public View getBaseView() {
        return this.baseView;
    }

    /* access modifiers changed from: protected */
    public View getContainerView(String str) {
        ViewGroup viewGroup = this.containersBaseView;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = this.containersBaseView.getChildAt(i10);
            if (((ContainerData) childAt.getTag()).f31973id.equals(str)) {
                return childAt;
            }
        }
        return null;
    }

    public int getContainersCount() {
        return 1;
    }

    @Nullable
    public Fragment getContentForDrawerMenu(Fragment fragment) {
        Fragment contentForDrawerMenu = getContentForDrawerMenu(this.leftDrawerContainerView, fragment);
        return contentForDrawerMenu == null ? getContentForDrawerMenu(this.rightDrawerContainerView, fragment) : contentForDrawerMenu;
    }

    /* access modifiers changed from: protected */
    public int getContentViewLayoutResId() {
        return R.layout.base_activity_layout;
    }

    @Nullable
    public Fragment getCurrentFragment() {
        int selectedItem2 = getSelectedItem();
        String str = this.dialogFragmentTag;
        if (str == null) {
            NavigatorUtils.ScreenData visibleSecondaryScreenForContainer = getVisibleSecondaryScreenForContainer(selectedItem2);
            if (visibleSecondaryScreenForContainer == null) {
                str = null;
            } else {
                str = visibleSecondaryScreenForContainer.getTag();
            }
        }
        if (str != null) {
            return getSupportFragmentManager().n0(str);
        }
        return getFragmentByContainerNumber(selectedItem2);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public FragmentDelegate getCurrentFragmentDelegate() {
        Fragment currentFragment = getCurrentFragment();
        if (currentFragment instanceof FragmentDelegate) {
            return (FragmentDelegate) currentFragment;
        }
        return null;
    }

    @Nullable
    public StyleManager.Style getFragmentStyle() {
        FragmentDelegate currentFragmentDelegate = getCurrentFragmentDelegate();
        if (currentFragmentDelegate == null) {
            return null;
        }
        String styleName = currentFragmentDelegate.getStyleName();
        if (styleName == null) {
            styleName = StyleConstants.StyleNames.PLATFORM_STYLE;
        }
        return StyleManager.getStyle(styleName);
    }

    @NonNull
    public int[] getLocationInWindow() {
        int[] iArr = new int[2];
        View view = this.baseView;
        if (view != null) {
            view.getLocationInWindow(iArr);
        }
        return iArr;
    }

    @Nullable
    public String getNavigatorActivityId() {
        return this.navigatorActivityId;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public NavigatorUtils.ScreenData getPrimaryScreenData(int i10) {
        NavigatorUtils.ScreenData workingScreenData = PlatformApplicationImpl.navigator().getWorkingScreenData();
        setActivityIdForScreenData(workingScreenData);
        return workingScreenData;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public String getPrimaryScreenId(int i10) {
        return PRIMARY_SCREEN_ID;
    }

    /* access modifiers changed from: protected */
    public int getSelectedItem() {
        return this.selectedItem;
    }

    public Toolbar getToolbarView() {
        return this.toolbar;
    }

    /* access modifiers changed from: protected */
    public boolean hasTabBar() {
        return false;
    }

    public void hideNavigationBar() {
        this.toolbar.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public void initFragments() {
        int containersCount = getContainersCount();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        for (int i10 = 0; i10 < containersCount; i10++) {
            useFragmentFromScreenData(supportFragmentManager, getPrimaryScreenData(i10), i10);
        }
    }

    /* access modifiers changed from: protected */
    public void initFragmentsAndShowDefault(boolean z10) {
        int i10 = 0;
        if (z10) {
            Fragment currentFragment = getCurrentFragment();
            int rebuildFragmentsMap = rebuildFragmentsMap();
            Navigator navigator = PlatformApplicationImpl.navigator();
            Fragment fragmentInFocus = navigator.getFragmentInFocus();
            if (fragmentInFocus != currentFragment) {
                navigator.reportFragmentFocusChanged(currentFragment, false);
                navigator.reportFragmentFocusChanged(fragmentInFocus, true);
            }
            i10 = rebuildFragmentsMap;
        } else {
            initFragments();
        }
        setSelectedItem(i10);
        showContainer(i10);
    }

    /* access modifiers changed from: protected */
    public void initPrimaryScreens() {
        int childCount = this.containersBaseView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            this.containersBaseView.getChildAt(i10).setVisibility(8);
        }
        getContainerView(getSelectedItem()).setVisibility(0);
    }

    public boolean isLeftBackButtonVisible() {
        return hasLeftBackButton() && getCurrentFragmentNavigationBarDelegate() != null;
    }

    public boolean isSaveInstanceStatePerformed() {
        return this.saveInstanceStatePerformed;
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 1001) {
            PlatformApplicationImpl.navigator().handleImagePickerResult(intent);
        } else if (i10 == 1002) {
            Bundle bundle = new Bundle();
            bundle.putInt(Notifications.RESULT_CODE_KEY, i11);
            bundle.putParcelable(Notifications.INTENT_DATA_KEY, intent);
            Notifications.notify(Notifications.NotificationType.GOOGLE_PAY_RESPONSE, bundle);
        } else if (i10 != 3364) {
            super.onActivityResult(i10, i11, intent);
        } else {
            PlaidResultCallback plaidResultCallback2 = this.plaidResultCallback;
            if (plaidResultCallback2 != null && plaidResultCallback2.execute(i10, i11, intent)) {
                this.plaidResultCallback = null;
            }
        }
    }

    public void onBackPressed() {
        FragmentDelegate currentFragmentDelegate = getCurrentFragmentDelegate();
        if (currentFragmentDelegate == null || (!currentFragmentDelegate.onBackPressed() && currentFragmentDelegate.shouldClose())) {
            dismissCurrentFragment();
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(@Nullable Bundle bundle) {
        try {
            if (!activityCreatedWithCurrentNavigator(bundle)) {
                super.onCreate((Bundle) null);
                finish();
                if (!applicationRestartedCalled) {
                    Logger.logEvent("BBA", "onApplicationRestart()");
                    ApplicationDelegate applicationDelegate = SrvApplicationImpl.getInstance().applicationDelegate;
                    if (applicationDelegate != null) {
                        applicationDelegate.onApplicationRestart();
                    }
                    applicationRestartedCalled = true;
                    return;
                }
                return;
            }
            super.onCreate(bundle);
            setSaveInstanceStatePerformed(false);
            if (bundle == null) {
                this.navigatorActivityId = NavigatorUtils.createActivityId();
                this.reportFinishToNavigator = true;
            } else {
                this.navigatorActivityId = bundle.getString(BASE_ACTIVITY_NAVIGATOR_ID);
            }
            NavigatorImpl.log("BaseActivityImpl.onCreate() " + this.navigatorActivityId);
            Intent intent = getIntent();
            if (intent != null) {
                this.screenType = NavigatorBundleUtils.getScreenType(intent.getExtras());
            }
            if (this.navigatorActivityId != null) {
                performOnCreate(bundle);
            }
        } catch (Throwable th2) {
            reportExceptionAndRestart("onCreate() failed", th2);
        }
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        NavigatorImpl.log("BaseActivityImpl.onDestroy() " + this.navigatorActivityId);
        try {
            detachFloatingViews();
        } catch (Throwable th2) {
            reportExceptionAndRestart("onDestroy() failed", th2);
        }
        super.onDestroy();
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        NavigatorImpl.log("BaseActivityImpl.onPause() " + this.navigatorActivityId);
        super.onPause();
        try {
            if (!isFinishing()) {
                this.handler.postDelayed(new c(this), 400);
            }
            closeDrawers();
        } catch (Throwable th2) {
            reportExceptionAndRestart("onPause() failed", th2);
        }
        PlatformApplicationImpl.navigator().clearLastActivity(this.navigatorActivityId);
    }

    public void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        Bundle bundle = new Bundle();
        bundle.putStringArray(Notifications.PERMISSIONS_KEY, strArr);
        bundle.putIntArray(Notifications.GRANT_RESULTS_KEY, iArr);
        bundle.putInt(Notifications.PERMISSIONS_REQUEST_CODE_KEY, i10);
        Notifications.notify(Notifications.NotificationType.PERMISSION_RESPONSE, bundle);
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        setSaveInstanceStatePerformed(false);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        this.isUserLeaving = false;
        try {
            NavigatorImpl.log("BaseActivityImpl.onResume() " + this.navigatorActivityId);
            setSaveInstanceStatePerformed(false);
            PlatformApplicationImpl.navigator().checkOperationDone(this, false);
            this.handler.post(new h(this));
            updateScreen();
        } catch (Throwable th2) {
            reportExceptionAndRestart("onResume() failed", th2);
        }
    }

    /* access modifiers changed from: protected */
    public void onSaveInstanceState(Bundle bundle) {
        if (this.pushedScreenBeingRemovedTag != null) {
            performRemovePushedFragment(this.pushedScreenBeingRemovedTag, getSupportFragmentManager().n0(this.pushedScreenBeingRemovedTag));
        }
        super.onSaveInstanceState(bundle);
        String str = this.navigatorActivityId;
        if (str != null) {
            bundle.putString(BASE_ACTIVITY_NAVIGATOR_ID, str);
            bundle.putSerializable(CONTAINERS_SAVED_DATA_KEY, buildContainersData());
        }
        setSaveInstanceStatePerformed(true);
        bundle.putSerializable(NAVIGATOR_ID_KEY, PlatformApplicationImpl.navigator().getNavigatorId());
    }

    public void onUserInteraction() {
        super.onUserInteraction();
        this.handler.post(new b(this));
    }

    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        this.isUserLeaving = true;
    }

    /* access modifiers changed from: protected */
    public void performOnCreate(@Nullable Bundle bundle) {
        PlatformApplicationImpl.navigator().getWorkingScreenData();
        setContentView(getContentViewLayoutResId());
        setupViews(bundle);
        if (bundle == null) {
            initFragmentsAndShowDefault(false);
        }
    }

    public void presentFloatingView(FloatingViewFactory floatingViewFactory, boolean z10) {
        String str;
        NavigatorImpl.log("BaseActivityImpl.presentFloatingView() " + this.navigatorActivityId);
        if (floatingViewFactory != null && this.floatingViewsContainer != null) {
            MutableContextWrapper mutableContextWrapper = new MutableContextWrapper(this);
            FrameLayout frameLayout = new FrameLayout(mutableContextWrapper);
            FloatingView floatingView = new FloatingView(mutableContextWrapper);
            frameLayout.addView(floatingView, -2, -2);
            if (z10) {
                frameLayout.setVisibility(4);
            }
            View view = floatingViewFactory.getView(MutableContextLayoutInflater.createMutableContextLayoutInflater(mutableContextWrapper), floatingView);
            setViewMutableContext(view);
            if (view.getParent() == null) {
                floatingView.addView(view);
            }
            String styleName = floatingViewFactory.getStyleName();
            if (styleName == null) {
                str = StyleConstants.StyleNames.PLATFORM_DEFAULT_FLOATING_VIEW;
            } else {
                str = styleName;
            }
            StyleManager.Style style = StyleManager.getStyle(str);
            showFloatingView(frameLayout);
            floatingView.setStyleName(styleName);
            PlatformApplicationImpl.navigator().getFloatingViewsMap().put(floatingViewFactory, frameLayout);
            this.handler.post(new g(this, floatingView, style, styleName, z10, frameLayout));
        }
    }

    /* access modifiers changed from: protected */
    public int rebuildFragmentsMap() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public void reportExceptionAndRestart(@Nullable String str, @Nullable Throwable th2) {
        finish();
        Navigator navigator = PlatformApplicationImpl.navigator();
        navigator.reportExceptionAndRestart(getClass().getName() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str, th2);
    }

    /* access modifiers changed from: protected */
    public void setActivityIdForScreenData(@Nullable NavigatorUtils.ScreenData screenData) {
        if (screenData != null) {
            screenData.setActivityId(this.navigatorActivityId);
        }
    }

    public void setPlaidResultCallback(@Nullable PlaidResultCallback plaidResultCallback2) {
        this.plaidResultCallback = plaidResultCallback2;
    }

    public void setSelectedItem(int i10) {
        if (i10 != this.selectedItem) {
            this.selectedItem = i10;
        }
    }

    /* access modifiers changed from: protected */
    public void setupViews(Bundle bundle) {
        this.rootView = findViewById(R.id.base_activity_root);
        View findViewById = findViewById(R.id.base_activity_base_view);
        this.baseView = findViewById;
        if (this.rootView == null) {
            this.rootView = findViewById;
        }
        this.blackBgView = findViewById(R.id.base_activity_black_bg);
        this.containersBaseView = (ViewGroup) findViewById(R.id.base_activity_containers);
        this.drawerLayout = (CustomDrawerLayout) findViewById(R.id.base_activity_navigation_drawer);
        this.leftDrawerContainerView = findViewById(R.id.base_activity_left_drawer_container_view);
        this.rightDrawerContainerView = findViewById(R.id.base_activity_right_drawer_container_view);
        this.floatingViewsContainer = (ViewGroup) findViewById(R.id.base_activity_floating_views_container);
        setupToolbar();
        setupFragmentContainers(bundle);
        initPrimaryScreens();
    }

    /* access modifiers changed from: protected */
    public void showContainer(int i10) {
        View view = this.currentContainerView;
        if (view != null) {
            view.setVisibility(8);
        }
        View containerView = getContainerView(i10);
        this.currentContainerView = containerView;
        if (containerView != null) {
            containerView.setVisibility(0);
            updateScreen();
            return;
        }
        throw new RuntimeException("Container " + i10 + " not initialized");
    }

    public void showFloatingView(View view) {
        NavigatorImpl.log("BaseActivityImpl.showFloatingView() " + this.navigatorActivityId);
        if (view != null && this.floatingViewsContainer != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
            setViewMutableContext(view);
            this.floatingViewsContainer.addView(view);
        }
    }

    public void showImageInsteadOfFloatingViews() {
        NavigatorImpl.log("BaseActivityImpl.showImageInsteadOfFloatingViews() " + this.navigatorActivityId);
        removeFloatingViewContainerImageView();
        Bitmap viewBitmap = ViewUtils.getViewBitmap(this.floatingViewsContainer);
        ImageView imageView = new ImageView(this);
        this.floatingViewsContainerImageView = imageView;
        imageView.setImageDrawable(new BitmapDrawable(getResources(), viewBitmap));
        this.floatingViewsContainer.addView(this.floatingViewsContainerImageView, new FrameLayout.LayoutParams(-1, -1));
    }

    public void showNavigationBar() {
        this.toolbar.setVisibility(0);
    }

    public void startImagePicker() {
        if (androidx.core.content.a.checkSelfPermission(this, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
            androidx.core.app.b.g(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 0);
            PlatformApplicationImpl.navigator().handleImagePickerResult((Intent) null);
            return;
        }
        startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), 1001);
    }

    /* access modifiers changed from: protected */
    public void updateActivitySize() {
    }

    /* access modifiers changed from: protected */
    public void updateDrawer() {
        boolean z10;
        boolean z11;
        FragmentDelegate.DrawerType drawerType = FragmentDelegate.DrawerType.LEFT;
        Fragment drawerFragment = getDrawerFragment(drawerType);
        FragmentDelegate.DrawerType drawerType2 = FragmentDelegate.DrawerType.RIGHT;
        Fragment drawerFragment2 = getDrawerFragment(drawerType2);
        boolean z12 = true;
        boolean z13 = false;
        if (drawerFragment != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (drawerFragment2 != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z10 && !z11) {
            z12 = false;
        }
        if (z10) {
            setupLeftDrawer(drawerFragment);
        }
        if (z11) {
            attachDrawerToContainer(this.rightDrawerContainerView, drawerFragment2);
        }
        if (z12) {
            z13 = isDisableDrawerGesture();
        }
        enableDrawer(drawerType, z12, z13);
        enableDrawer(drawerType2, z12, z13);
        StyleManager.Style fragmentStyle = getFragmentStyle();
        if (fragmentStyle != null) {
            applyStyle(fragmentStyle, StyleConstants.StyleNames.DRAWER, this.leftDrawerContainerView);
            applyStyle(fragmentStyle, StyleConstants.StyleNames.DRAWER, this.rightDrawerContainerView);
            StyleManager.Style style = fragmentStyle.getStyle(StyleConstants.StyleNames.DRAWER);
            if (style != null) {
                HashMap<String, StyleImpl.StyleValue> styleDictionary = ((StyleImpl) style).getStyleDictionary();
                StyleManagerImpl.setViewWidth(this, this.leftDrawerContainerView, styleDictionary.get(StyleConstants.PropertyNames.LEFT_SIDE_WIDTH));
                StyleManagerImpl.setViewWidth(this, this.rightDrawerContainerView, styleDictionary.get(StyleConstants.PropertyNames.RIGHT_SIDE_WIDTH));
            }
        }
    }

    /* access modifiers changed from: protected */
    public void useFragmentFromScreenData(FragmentManager fragmentManager, NavigatorUtils.ScreenData screenData, int i10) {
        if (screenData != null) {
            s0 q10 = fragmentManager.q();
            Fragment useFragment = screenData.useFragment();
            ScreenType type = screenData.getType();
            if ((type == ScreenType.OVERLAY || type == ScreenType.DIALOG) && (useFragment instanceof m)) {
                this.baseView.setVisibility(8);
                String tag = screenData.getTag();
                this.dialogFragmentTag = tag;
                ((m) useFragment).show(q10, tag);
                detachFloatingViews();
                return;
            }
            q10.c(getContainerView(i10).getId(), useFragment, screenData.getTag());
            q10.l();
            return;
        }
        throw new RuntimeException("screenData is null");
    }

    @Nullable
    private Fragment getContentForDrawerMenu(View view, Fragment fragment) {
        NavigatorUtils.ScreenData firstScreenForActivity;
        if (!(fragment == null || view == null)) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (supportFragmentManager.m0(view.getId()) == fragment && (firstScreenForActivity = PlatformApplicationImpl.navigator().getFirstScreenForActivity(this.navigatorActivityId, getSelectedItem())) != null) {
                return supportFragmentManager.n0(firstScreenForActivity.getTag());
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public View getContainerView(int i10) {
        ViewGroup viewGroup = this.containersBaseView;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = this.containersBaseView.getChildAt(i11);
            if (((ContainerData) childAt.getTag()).position == i10) {
                return childAt;
            }
        }
        return null;
    }
}
