package com.pokerstars.mpbba.impl;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.pokerstars.mpbba.api.AlertDialogBuilderFactory;
import com.pokerstars.mpbba.api.FloatingViewFactory;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.NavigatorScreenDescription;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.ScreenType;
import com.pokerstars.mpbba.api.activities.BaseActivity;
import com.pokerstars.mpbba.api.activities.DialogActivity;
import com.pokerstars.mpbba.api.activities.ModalActivity;
import com.pokerstars.mpbba.api.activities.OverlayActivity;
import com.pokerstars.mpbba.impl.activities.BaseActivityImpl;
import com.pokerstars.mpbba.impl.activities.FirstNavigatorActivityImpl;
import com.pokerstars.mpbba.impl.utils.NavigatorActivityHolder;
import com.pokerstars.mpbba.impl.utils.NavigatorBundleUtils;
import com.pokerstars.mpbba.impl.utils.NavigatorScreenNode;
import com.pokerstars.mpbba.impl.utils.NavigatorUtils;
import com.pokerstars.mpsrv.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public class NavigatorImpl implements Navigator {
    @NonNull
    private final NavigatorActivityHolder activityHolder;
    private AlertDialogBuilderFactory alertDialogBuilderFactory;
    /* access modifiers changed from: private */
    @Nullable
    public NavigatorScreenNode currentNode;
    private int defaultHandleRequestTimeout;
    private boolean disablePauseNavigatorOnLockScreen;
    @Nullable
    private String dismissLastActivity;
    private final Set<FloatingViewFactory> floatingViewFactories;
    private final HashMap<FloatingViewFactory, View> floatingViewFactoriesToViewsMap;
    private final HashMap<String, Object> fragmentsData;
    private ValueCallback imagePickerCallback;
    private boolean isDeviceLocked;
    private boolean lastOperationIsDismiss;
    private final UUID navigatorId;
    private final HashSet<WeakReference<Navigator.OnPresentationChangeListener>> onPresentationChangeListeners;
    private final NavigatorUtils.FragmentsToDataMap pendingFragmentsData;
    private final ArrayDeque<NavigatorUtils.ScreenData> pendingScreenRequests;
    private final PlatformApplicationImpl platformApplication;
    private final ArrayDeque<Navigator.PresentationChange> presentationChanges;
    boolean reinsertedDismissRequest;
    /* access modifiers changed from: private */
    public final Runnable reportFragmentFocusChangedRunnable;
    /* access modifiers changed from: private */
    @NonNull
    public final NavigatorScreenNode rootNode;
    private final BroadcastReceiver screenOnOffReceiver;
    private NavigatorState state = NavigatorState.IDLE;
    private final ArrayDeque<NavigatorUtils.ScreenData> toBeAddedScreenRequests;
    /* access modifiers changed from: private */
    public final Handler uiThreadHandler;
    private final Set<String> unmanagedScreenTags;
    private Navigator.UserInteractionListener userInteractionListener;
    private boolean withTopPaddingHandling;
    @Nullable
    private NavigatorUtils.ScreenData workingScreenRequest;

    /* renamed from: com.pokerstars.mpbba.impl.NavigatorImpl$8  reason: invalid class name */
    static /* synthetic */ class AnonymousClass8 {
        static final /* synthetic */ int[] $SwitchMap$com$pokerstars$mpbba$api$ScreenType;

        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|(3:21|22|24)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(24:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|24) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.pokerstars.mpbba.api.ScreenType[] r0 = com.pokerstars.mpbba.api.ScreenType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$pokerstars$mpbba$api$ScreenType = r0
                com.pokerstars.mpbba.api.ScreenType r1 = com.pokerstars.mpbba.api.ScreenType.TOP_LEVEL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpbba.api.ScreenType r1 = com.pokerstars.mpbba.api.ScreenType.PRIMARY     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.pokerstars.mpbba.api.ScreenType r1 = com.pokerstars.mpbba.api.ScreenType.SECONDARY     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.pokerstars.mpbba.api.ScreenType r1 = com.pokerstars.mpbba.api.ScreenType.MODAL     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x003e }
                com.pokerstars.mpbba.api.ScreenType r1 = com.pokerstars.mpbba.api.ScreenType.DIALOG     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.pokerstars.mpbba.api.ScreenType r1 = com.pokerstars.mpbba.api.ScreenType.OVERLAY     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.pokerstars.mpbba.api.ScreenType r1 = com.pokerstars.mpbba.api.ScreenType.DISMISS     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.pokerstars.mpbba.api.ScreenType r1 = com.pokerstars.mpbba.api.ScreenType.UPDATE_NAVIGATION_OPERATION     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x006c }
                com.pokerstars.mpbba.api.ScreenType r1 = com.pokerstars.mpbba.api.ScreenType.TASK     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.pokerstars.mpbba.api.ScreenType r1 = com.pokerstars.mpbba.api.ScreenType.INVALID     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$ScreenType     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.pokerstars.mpbba.api.ScreenType r1 = com.pokerstars.mpbba.api.ScreenType.RESET_TO     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.NavigatorImpl.AnonymousClass8.<clinit>():void");
        }
    }

    public enum NavigatorAction {
        SHOW_SCREEN,
        DISMISS_SCREEN,
        UPDATE_SCREEN,
        PERFORM_TASK
    }

    private enum NavigatorState {
        IDLE,
        PAUSED,
        WORKING
    }

    private class OnResetCompletedListener implements Navigator.OnCompletedListener {
        private int counter;
        @Nullable
        private Navigator.OnCompletedListener onCompletedListener;

        public OnResetCompletedListener(@Nullable Navigator.OnCompletedListener onCompletedListener2) {
            this.onCompletedListener = onCompletedListener2;
        }

        /* access modifiers changed from: private */
        public boolean hasRequests() {
            return this.counter > 0;
        }

        public void addRequest() {
            this.counter++;
        }

        public void onCompleted(@NonNull Navigator.ActionResult actionResult) {
            Navigator.OnCompletedListener onCompletedListener2;
            int i10 = this.counter - 1;
            this.counter = i10;
            if (i10 <= 0 && (onCompletedListener2 = this.onCompletedListener) != null) {
                onCompletedListener2.onCompleted(Navigator.ActionResult.SUCCESS);
            }
        }
    }

    public enum UpdateScreenAction {
        NONE,
        UPDATE_NAVIGATION_ELEMENTS,
        OPEN_LEFT_DRAWER,
        OPEN_RIGHT_DRAWER,
        CLOSE_DRAWERS
    }

    NavigatorImpl(@NonNull PlatformApplicationImpl platformApplicationImpl) {
        NavigatorActivityHolder navigatorActivityHolder = new NavigatorActivityHolder();
        this.activityHolder = navigatorActivityHolder;
        this.defaultHandleRequestTimeout = 2000;
        this.onPresentationChangeListeners = new HashSet<>();
        this.presentationChanges = new ArrayDeque<>();
        NavigatorScreenNode navigatorScreenNode = new NavigatorScreenNode();
        this.rootNode = navigatorScreenNode;
        this.workingScreenRequest = null;
        this.reinsertedDismissRequest = false;
        this.pendingScreenRequests = new ArrayDeque<>();
        this.toBeAddedScreenRequests = new ArrayDeque<>();
        this.fragmentsData = new HashMap<>();
        this.pendingFragmentsData = new NavigatorUtils.FragmentsToDataMap();
        this.unmanagedScreenTags = new HashSet();
        this.floatingViewFactories = new HashSet();
        this.floatingViewFactoriesToViewsMap = new HashMap<>();
        this.alertDialogBuilderFactory = null;
        this.isDeviceLocked = false;
        this.disablePauseNavigatorOnLockScreen = false;
        this.withTopPaddingHandling = false;
        this.dismissLastActivity = null;
        this.screenOnOffReceiver = new BroadcastReceiver() {
            public void onReceive(Context context, Intent intent) {
                String action = intent.getAction();
                KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                if (keyguardManager != null) {
                    action.hashCode();
                    char c10 = 65535;
                    switch (action.hashCode()) {
                        case -2128145023:
                            if (action.equals("android.intent.action.SCREEN_OFF")) {
                                c10 = 0;
                                break;
                            }
                            break;
                        case -1454123155:
                            if (action.equals("android.intent.action.SCREEN_ON")) {
                                c10 = 1;
                                break;
                            }
                            break;
                        case 823795052:
                            if (action.equals("android.intent.action.USER_PRESENT")) {
                                c10 = 2;
                                break;
                            }
                            break;
                    }
                    switch (c10) {
                        case 0:
                        case 1:
                        case 2:
                            NavigatorImpl.this.setDeviceLocked(keyguardManager.isKeyguardLocked());
                            return;
                        default:
                            return;
                    }
                }
            }
        };
        this.reportFragmentFocusChangedRunnable = new Runnable() {
            public void run() {
                Fragment fragmentInFocus = NavigatorImpl.this.getFragmentInFocus();
                if (fragmentInFocus != null) {
                    NavigatorImpl.this.reportFragmentFocusChanged(fragmentInFocus, true);
                } else {
                    NavigatorImpl.this.uiThreadHandler.postDelayed(NavigatorImpl.this.reportFragmentFocusChangedRunnable, 50);
                }
            }
        };
        this.platformApplication = platformApplicationImpl;
        this.uiThreadHandler = new Handler(platformApplicationImpl.getApplicationContext().getMainLooper());
        setCurrentNode(navigatorScreenNode);
        registerBroadcastReceiver();
        UUID randomUUID = UUID.randomUUID();
        this.navigatorId = randomUUID;
        navigatorActivityHolder.init(platformApplicationImpl);
        log("NavigatorImpl() navigatorId -" + randomUUID);
    }

    private void addPendingRequest(NavigatorUtils.ScreenData screenData) {
        NavigatorUtils.ScreenData parentScreenData;
        log("addPendingRequest() " + screenData);
        if (screenData.getType() == ScreenType.RESET_TO) {
            resetRequests(false);
            log("reset navigator to " + screenData.getTag());
            dismissChildNodes(this.rootNode, true, screenData.getTag(), new OnResetCompletedListener(screenData.getOnCompletedListener()));
            return;
        }
        String parentFragmentTag = screenData.getParentFragmentTag();
        if (!(parentFragmentTag == null || (parentScreenData = getParentScreenData(parentFragmentTag)) == null)) {
            screenData.setPriority(Math.max(screenData.getPriority(), parentScreenData.getPriority()));
        }
        if (screenData.hasResetData()) {
            resetRequests(true);
        }
        this.pendingScreenRequests.add(screenData);
    }

    @Nullable
    private String addScreenRequest(@NonNull ScreenType screenType, @Nullable Fragment fragment, @Nullable Fragment fragment2, @Nullable Class<? extends BaseActivityImpl> cls, Navigator.DialogPriority dialogPriority, @NonNull Navigator.AnimationType animationType, Bundle bundle, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        return addScreenRequest(new NavigatorUtils.ScreenData(screenType, fragment, fragment2, cls, animationType, bundle, dialogPriority, (Object) null), onCompletedListener);
    }

    private void addScreenRequests() {
        if (this.state != NavigatorState.WORKING) {
            boolean z10 = false;
            while (this.toBeAddedScreenRequests.size() > 0) {
                NavigatorUtils.ScreenData remove = this.toBeAddedScreenRequests.remove();
                Navigator.ActionResult isAllowedToAddScreenRequest = isAllowedToAddScreenRequest(remove);
                if (isAllowedToAddScreenRequest != Navigator.ActionResult.NONE) {
                    notifyScreenRequestCompleted(isAllowedToAddScreenRequest, remove);
                } else {
                    addPendingRequest(remove);
                    z10 = true;
                }
            }
            if (z10 || this.pendingScreenRequests.size() > 0) {
                performNextOperation();
            }
        }
    }

    private boolean allowedToPerformDismissScreen(NavigatorUtils.ScreenData screenData) {
        NavigatorScreenNode navigatorScreenNode = this.currentNode;
        String tag = screenData.getTag();
        while (navigatorScreenNode.getParent() != this.rootNode) {
            NavigatorUtils.ScreenData screenData2 = navigatorScreenNode.getScreenData();
            String tag2 = screenData2.getTag();
            if (tag2 != null && tag2.equals(tag)) {
                return true;
            }
            navigatorScreenNode = navigatorScreenNode.getParent();
            if (tag == null || navigatorScreenNode.findPushedScreenWithTag(tag) == null) {
                if (screenData2.getParentFragmentTag() == null) {
                    break;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    private boolean allowedToPerformUpdateNavigationOperation(NavigatorUtils.ScreenData screenData) {
        NavigatorScreenNode navigatorScreenNode = this.currentNode;
        return (navigatorScreenNode == null || navigatorScreenNode.getScreenData() == null || screenData.getTag() == null || !screenData.getTag().equals(this.currentNode.getScreenData().getTag())) ? false : true;
    }

    private boolean canPutScreenOnCurrentScreen(NavigatorUtils.ScreenData screenData) {
        boolean z10;
        boolean z11;
        String parentFragmentTag;
        int i10;
        ScreenType type = screenData.getType();
        boolean z12 = true;
        if (!hasTypeInVisibleStack(ScreenType.DIALOG) || (i10 = AnonymousClass8.$SwitchMap$com$pokerstars$mpbba$api$ScreenType[type.ordinal()]) == 3 || i10 == 5 || i10 == 6) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 || (parentFragmentTag = screenData.getParentFragmentTag()) == null) {
            z11 = false;
        } else {
            z10 = parentFragmentTag.equals(this.currentNode.getScreenDataTag());
            z11 = z10;
        }
        if (!z10 || z11) {
            return z10;
        }
        int priority = this.currentNode.getPriority();
        if (priority != 0 && priority >= screenData.getPriority()) {
            z12 = false;
        }
        return z12;
    }

    private boolean checkDeviceLock() {
        KeyguardManager keyguardManager = (KeyguardManager) PlatformApplication.getInstance().getApplicationContext().getSystemService("keyguard");
        if (keyguardManager != null) {
            if (keyguardManager.inKeyguardRestrictedInputMode()) {
                return true;
            }
            PowerManager powerManager = (PowerManager) PlatformApplication.getInstance().getApplicationContext().getSystemService("power");
            if (powerManager != null) {
                return true ^ powerManager.isInteractive();
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public void checkFragmentFocusChange(Fragment fragment) {
        if (fragment != getFragmentInFocus()) {
            reportFragmentFocusChanged(fragment, false);
            this.uiThreadHandler.post(this.reportFragmentFocusChangedRunnable);
        }
    }

    private void cleanupFragmentData() {
        this.pendingFragmentsData.removeInvalidFragments();
        for (String str : new ArrayList(this.fragmentsData.keySet())) {
            if (!tagInScreensOrPendingScreens(str) && !this.unmanagedScreenTags.contains(str)) {
                this.fragmentsData.remove(str);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x000b A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean cleanupInvalidPendingRequests() {
        /*
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayDeque<com.pokerstars.mpbba.impl.utils.NavigatorUtils$ScreenData> r1 = r6.pendingScreenRequests
            java.util.Iterator r1 = r1.iterator()
        L_0x000b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0063
            java.lang.Object r2 = r1.next()
            com.pokerstars.mpbba.impl.utils.NavigatorUtils$ScreenData r2 = (com.pokerstars.mpbba.impl.utils.NavigatorUtils.ScreenData) r2
            com.pokerstars.mpbba.api.Navigator$ActionResult r3 = com.pokerstars.mpbba.api.Navigator.ActionResult.NONE
            int[] r4 = com.pokerstars.mpbba.impl.NavigatorImpl.AnonymousClass8.$SwitchMap$com$pokerstars$mpbba$api$ScreenType
            com.pokerstars.mpbba.api.ScreenType r5 = r2.getType()
            int r5 = r5.ordinal()
            r4 = r4[r5]
            r5 = 3
            if (r4 == r5) goto L_0x004a
            r5 = 5
            if (r4 == r5) goto L_0x004a
            r5 = 7
            if (r4 == r5) goto L_0x0041
            r5 = 8
            if (r4 == r5) goto L_0x0034
        L_0x0032:
            r4 = r3
            goto L_0x0058
        L_0x0034:
            java.lang.String r4 = r2.getTag()
            boolean r4 = r6.tagInScreensOrPendingScreens(r4)
            if (r4 != 0) goto L_0x0032
            com.pokerstars.mpbba.api.Navigator$ActionResult r4 = com.pokerstars.mpbba.api.Navigator.ActionResult.INVALID_FRAGMENT
            goto L_0x0058
        L_0x0041:
            boolean r4 = r6.shouldCleanInvalidDismissPendingRequests(r2)
            if (r4 == 0) goto L_0x0032
            com.pokerstars.mpbba.api.Navigator$ActionResult r4 = com.pokerstars.mpbba.api.Navigator.ActionResult.INVALID_FRAGMENT
            goto L_0x0058
        L_0x004a:
            java.lang.String r4 = r2.getParentFragmentTag()
            if (r4 == 0) goto L_0x0032
            boolean r4 = r6.tagInScreensOrPendingScreens(r4)
            if (r4 != 0) goto L_0x0032
            com.pokerstars.mpbba.api.Navigator$ActionResult r4 = com.pokerstars.mpbba.api.Navigator.ActionResult.INVALID_PARENT
        L_0x0058:
            if (r4 == r3) goto L_0x000b
            androidx.core.util.d r3 = new androidx.core.util.d
            r3.<init>(r2, r4)
            r0.add(r3)
            goto L_0x000b
        L_0x0063:
            java.util.Iterator r1 = r0.iterator()
        L_0x0067:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00ac
            java.lang.Object r2 = r1.next()
            androidx.core.util.d r2 = (androidx.core.util.d) r2
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "cleanupInvalidPendingRequests() - Cleanup request "
            r3.append(r4)
            F r4 = r2.f4668a
            r3.append(r4)
            java.lang.String r4 = " due to "
            r3.append(r4)
            S r4 = r2.f4669b
            com.pokerstars.mpbba.api.Navigator$ActionResult r4 = (com.pokerstars.mpbba.api.Navigator.ActionResult) r4
            java.lang.String r4 = r4.name()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            log(r3)
            S r3 = r2.f4669b
            com.pokerstars.mpbba.api.Navigator$ActionResult r3 = (com.pokerstars.mpbba.api.Navigator.ActionResult) r3
            F r4 = r2.f4668a
            com.pokerstars.mpbba.impl.utils.NavigatorUtils$ScreenData r4 = (com.pokerstars.mpbba.impl.utils.NavigatorUtils.ScreenData) r4
            r6.notifyScreenRequestCompleted((com.pokerstars.mpbba.api.Navigator.ActionResult) r3, (com.pokerstars.mpbba.impl.utils.NavigatorUtils.ScreenData) r4)
            java.util.ArrayDeque<com.pokerstars.mpbba.impl.utils.NavigatorUtils$ScreenData> r3 = r6.pendingScreenRequests
            F r2 = r2.f4668a
            r3.remove(r2)
            goto L_0x0067
        L_0x00ac:
            int r0 = r0.size()
            if (r0 <= 0) goto L_0x00b4
            r0 = 1
            goto L_0x00b5
        L_0x00b4:
            r0 = 0
        L_0x00b5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.NavigatorImpl.cleanupInvalidPendingRequests():boolean");
    }

    private boolean currentNodeIsOverlay() {
        NavigatorUtils.ScreenData screenData = this.currentNode.getScreenData();
        if (screenData == null || screenData.getType() != ScreenType.OVERLAY) {
            return false;
        }
        return true;
    }

    private boolean dismissChildNodes(@NonNull NavigatorScreenNode navigatorScreenNode, boolean z10, @NonNull String str, @NonNull OnResetCompletedListener onResetCompletedListener) {
        boolean z11;
        String str2;
        boolean z12;
        boolean z13;
        String screenTag = navigatorScreenNode.getScreenTag();
        if (screenTag == null || !str.equals(screenTag)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (("resetting node: " + screenTag) == null) {
            str2 = "root";
        } else {
            str2 = screenTag + " skip = " + z10;
        }
        log(str2);
        if (z11) {
            z12 = false;
        } else {
            z12 = z10;
        }
        Iterator<NavigatorScreenNode> it = navigatorScreenNode.getChildren().iterator();
        while (it.hasNext()) {
            if (dismissChildNodes(it.next(), z12, str, onResetCompletedListener)) {
                z12 = false;
            }
        }
        if (z11) {
            z13 = false;
        } else {
            z13 = z10;
        }
        Iterator<NavigatorScreenNode> it2 = navigatorScreenNode.getPushed().iterator();
        while (it2.hasNext()) {
            if (dismissChildNodes(it2.next(), z13, str, onResetCompletedListener)) {
                z13 = false;
            }
        }
        if (!z10) {
            onResetCompletedListener.addRequest();
            dismiss(screenTag, Navigator.AnimationType.NONE, (Navigator.OnCompletedListener) onResetCompletedListener);
        }
        if (screenTag == null && !onResetCompletedListener.hasRequests()) {
            onResetCompletedListener.onCompleted(Navigator.ActionResult.SUCCESS);
        }
        return z11;
    }

    @NonNull
    private ArrayList<NavigatorScreenNode> getActivityBaseNavigatorScreenNodes(String str) {
        ArrayList<NavigatorScreenNode> arrayList = new ArrayList<>();
        this.rootNode.getActivityBaseNodes(str, arrayList);
        return arrayList;
    }

    @Nullable
    private String getCurrentNodeActivityId() {
        NavigatorUtils.ScreenData screenData;
        NavigatorScreenNode navigatorScreenNode = this.currentNode;
        if (navigatorScreenNode != null) {
            screenData = navigatorScreenNode.getScreenData();
        } else {
            screenData = null;
        }
        if (screenData != null) {
            return screenData.getActivityId();
        }
        return null;
    }

    @Nullable
    private Fragment getFragmentByTagFromScreenData(@NonNull String str, @Nullable NavigatorUtils.ScreenData screenData) {
        if (screenData == null) {
            return null;
        }
        Fragment fragment = screenData.getFragment();
        if (!str.equals(screenData.getTag()) || fragment == null) {
            return null;
        }
        return fragment;
    }

    @Nullable
    private Fragment getFragmentFromArray(@NonNull String str, ArrayDeque<NavigatorUtils.ScreenData> arrayDeque) {
        Iterator<NavigatorUtils.ScreenData> it = arrayDeque.iterator();
        while (it.hasNext()) {
            Fragment fragmentByTagFromScreenData = getFragmentByTagFromScreenData(str, it.next());
            if (fragmentByTagFromScreenData != null) {
                return fragmentByTagFromScreenData;
            }
        }
        return null;
    }

    @Nullable
    private String getFragmentTag(Fragment fragment) {
        String pendingRequestTagForFragment = getPendingRequestTagForFragment(fragment);
        if (pendingRequestTagForFragment == null) {
            return getNodeTagForFragment(fragment);
        }
        return pendingRequestTagForFragment;
    }

    @Nullable
    private String getNodeTagForFragment(@Nullable Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        String tagFromFragment = NavigatorUtils.getTagFromFragment(fragment);
        if (this.rootNode.findScreenWithTag(tagFromFragment) == null) {
            return null;
        }
        return tagFromFragment;
    }

    private NavigatorUtils.ScreenData getParentScreenData(String str) {
        NavigatorScreenNode findScreenWithTag = this.rootNode.findScreenWithTag(str);
        if (findScreenWithTag == null) {
            return getPendingScreenPresentRequestWithTag(str);
        }
        return findScreenWithTag.getScreenData();
    }

    @Nullable
    private String getPendingRequestTagForFragment(Fragment fragment) {
        Iterator<NavigatorUtils.ScreenData> it = this.pendingScreenRequests.iterator();
        while (it.hasNext()) {
            NavigatorUtils.ScreenData next = it.next();
            if (next.hasFragment(fragment)) {
                return next.getTag();
            }
        }
        return null;
    }

    private NavigatorUtils.ScreenData getPendingScreenPresentRequestWithTag(String str) {
        Iterator<NavigatorUtils.ScreenData> it = this.pendingScreenRequests.iterator();
        while (it.hasNext()) {
            NavigatorUtils.ScreenData next = it.next();
            String tag = next.getTag();
            if (tag != null && tag.equals(str)) {
                switch (AnonymousClass8.$SwitchMap$com$pokerstars$mpbba$api$ScreenType[next.getType().ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return next;
                }
            }
        }
        return null;
    }

    private void handleScreenRequest(NavigatorUtils.ScreenData screenData) {
        log("handleScreenRequest() " + screenData.toString() + " before " + this.rootNode);
        ScreenType type = screenData.getType();
        setState(NavigatorState.WORKING, "handleScreenRequest()");
        setWorkingScreenRequest(screenData);
        this.lastOperationIsDismiss = false;
        final Fragment fragmentInFocus = getFragmentInFocus();
        switch (AnonymousClass8.$SwitchMap$com$pokerstars$mpbba$api$ScreenType[type.ordinal()]) {
            case 1:
            case 2:
                screenData.setPerformWhenDoneRunnable(new NavigatorUtils.PerformWhenDoneRunnable() {
                    /* access modifiers changed from: protected */
                    public void run(NavigatorUtils.ScreenData screenData) {
                        NavigatorImpl.this.rootNode.clearAllNodes();
                        NavigatorImpl navigatorImpl = NavigatorImpl.this;
                        navigatorImpl.setCurrentNode(navigatorImpl.rootNode.addChild(screenData));
                        NavigatorImpl.this.currentNode.getParent().setCurrentChild(0);
                        NavigatorImpl.this.checkFragmentFocusChange(fragmentInFocus);
                    }
                });
                performShowScreenRequestOnActivity(screenData);
                return;
            case 3:
                screenData.setPerformWhenDoneRunnable(new NavigatorUtils.PerformWhenDoneRunnable() {
                    /* access modifiers changed from: protected */
                    public void run(NavigatorUtils.ScreenData screenData) {
                        NavigatorScreenNode parent = NavigatorImpl.this.currentNode.getParent();
                        if (parent == null || !parent.getPushed().contains(NavigatorImpl.this.currentNode)) {
                            parent = NavigatorImpl.this.currentNode;
                        }
                        NavigatorImpl.this.setCurrentNode(parent.addPushed(screenData));
                        NavigatorImpl.this.checkFragmentFocusChange(fragmentInFocus);
                    }
                });
                performShowScreenRequestOnActivity(screenData);
                return;
            case 4:
            case 5:
            case 6:
                screenData.setPerformWhenDoneRunnable(new NavigatorUtils.PerformWhenDoneRunnable() {
                    /* access modifiers changed from: protected */
                    public void run(NavigatorUtils.ScreenData screenData) {
                        NavigatorImpl navigatorImpl = NavigatorImpl.this;
                        navigatorImpl.setCurrentNode(navigatorImpl.currentNode.addChild(screenData));
                        NavigatorImpl.this.checkFragmentFocusChange(fragmentInFocus);
                    }
                });
                performShowScreenRequestOnActivity(screenData);
                return;
            case 7:
                final NavigatorScreenNode prevNode = this.currentNode.getPrevNode();
                this.lastOperationIsDismiss = true;
                screenData.setPerformWhenDoneRunnable(new NavigatorUtils.PerformWhenDoneRunnable() {
                    /* access modifiers changed from: protected */
                    public void run(NavigatorUtils.ScreenData screenData) {
                        if (NavigatorImpl.this.rootNode.findScreenWithTag(prevNode.getScreenDataTag()) != null) {
                            NavigatorImpl.this.setCurrentNode(prevNode);
                        }
                        BaseActivityImpl activity = getActivity();
                        if (activity != null) {
                            NavigatorImpl.this.checkOperationDone(activity, true);
                        }
                        NavigatorImpl.this.checkFragmentFocusChange(fragmentInFocus);
                    }
                });
                performDismissFragmentWithTag(screenData);
                return;
            case 8:
                performUpdateNavigationRequestOnActivity(screenData);
                screenData.setPerformWhenDoneRunnable(new NavigatorUtils.PerformWhenDoneRunnable() {
                    /* access modifiers changed from: protected */
                    public void run(NavigatorUtils.ScreenData screenData) {
                        if (screenData != null) {
                            Fragment fragment = screenData.getFragment();
                            if (fragment instanceof FragmentDelegate) {
                                ((FragmentDelegate) fragment).onNavigationElementsUpdated();
                            }
                        }
                    }
                });
                return;
            case 9:
                performTaskOnActivity(screenData);
                return;
            default:
                throw new IllegalArgumentException("Not expecting type " + type.name());
        }
    }

    private boolean hasPendingScreenWithTag(@NonNull ArrayDeque<NavigatorUtils.ScreenData> arrayDeque, @NonNull String str) {
        Iterator<NavigatorUtils.ScreenData> it = arrayDeque.iterator();
        while (it.hasNext()) {
            if (isPendingScreenDataTag(it.next(), str)) {
                return true;
            }
        }
        return false;
    }

    private boolean hasPresentRequestInQueue() {
        Iterator<NavigatorUtils.ScreenData> it = this.pendingScreenRequests.iterator();
        while (it.hasNext()) {
            if (NavigatorUtils.ScreenData.isPresentRequestType(it.next().getType())) {
                return true;
            }
        }
        Iterator<NavigatorUtils.ScreenData> it2 = this.toBeAddedScreenRequests.iterator();
        while (it2.hasNext()) {
            if (NavigatorUtils.ScreenData.isPresentRequestType(it2.next().getType())) {
                return true;
            }
        }
        return false;
    }

    private boolean hasTypeInVisibleStack(ScreenType screenType) {
        for (NavigatorScreenNode navigatorScreenNode = this.currentNode; navigatorScreenNode != null; navigatorScreenNode = navigatorScreenNode.getParent()) {
            NavigatorUtils.ScreenData screenData = navigatorScreenNode.getScreenData();
            if (screenData != null && screenType == screenData.getType()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.pokerstars.mpbba.api.Navigator.ActionResult isAllowedToAddScreenRequest(com.pokerstars.mpbba.impl.utils.NavigatorUtils.ScreenData r5) {
        /*
            r4 = this;
            com.pokerstars.mpbba.api.Navigator$ActionResult r0 = com.pokerstars.mpbba.api.Navigator.ActionResult.NONE
            com.pokerstars.mpbba.impl.utils.NavigatorScreenNode r1 = r4.rootNode
            com.pokerstars.mpbba.impl.utils.NavigatorScreenNode r1 = r1.findScreenWithData(r5)
            if (r1 == 0) goto L_0x000c
            r1 = 1
            goto L_0x000d
        L_0x000c:
            r1 = 0
        L_0x000d:
            java.util.ArrayDeque<com.pokerstars.mpbba.impl.utils.NavigatorUtils$ScreenData> r2 = r4.pendingScreenRequests
            boolean r2 = r2.contains(r5)
            if (r2 != 0) goto L_0x0093
            int[] r2 = com.pokerstars.mpbba.impl.NavigatorImpl.AnonymousClass8.$SwitchMap$com$pokerstars$mpbba$api$ScreenType
            com.pokerstars.mpbba.api.ScreenType r3 = r5.getType()
            int r3 = r3.ordinal()
            r2 = r2[r3]
            switch(r2) {
                case 1: goto L_0x008e;
                case 2: goto L_0x0093;
                case 3: goto L_0x0077;
                case 4: goto L_0x008e;
                case 5: goto L_0x005e;
                case 6: goto L_0x008e;
                case 7: goto L_0x0035;
                case 8: goto L_0x0026;
                default: goto L_0x0024;
            }
        L_0x0024:
            goto L_0x0093
        L_0x0026:
            java.lang.String r1 = r5.getTag()
            boolean r1 = r4.tagInScreensOrPendingScreens(r1)
            if (r1 == 0) goto L_0x0032
            goto L_0x0093
        L_0x0032:
            com.pokerstars.mpbba.api.Navigator$ActionResult r1 = com.pokerstars.mpbba.api.Navigator.ActionResult.FRAGMENT_NOT_ADDED
            goto L_0x0094
        L_0x0035:
            androidx.fragment.app.Fragment r1 = r5.getFragment()
            java.lang.String r1 = r4.getFragmentTag(r1)
            if (r1 != 0) goto L_0x0043
            java.lang.String r1 = r5.getTag()
        L_0x0043:
            if (r1 != 0) goto L_0x0048
            com.pokerstars.mpbba.api.Navigator$ActionResult r1 = com.pokerstars.mpbba.api.Navigator.ActionResult.FRAGMENT_NOT_ADDED
            goto L_0x0094
        L_0x0048:
            com.pokerstars.mpbba.impl.utils.NavigatorScreenNode r2 = r4.rootNode
            com.pokerstars.mpbba.impl.utils.NavigatorScreenNode r1 = r2.findScreenWithTag(r1)
            if (r1 != 0) goto L_0x0053
            com.pokerstars.mpbba.api.Navigator$ActionResult r1 = com.pokerstars.mpbba.api.Navigator.ActionResult.FRAGMENT_NOT_ADDED
            goto L_0x0094
        L_0x0053:
            com.pokerstars.mpbba.impl.utils.NavigatorScreenNode r1 = r1.getParent()
            com.pokerstars.mpbba.impl.utils.NavigatorScreenNode r2 = r4.rootNode
            if (r1 != r2) goto L_0x0093
            com.pokerstars.mpbba.api.Navigator$ActionResult r1 = com.pokerstars.mpbba.api.Navigator.ActionResult.CANNOT_DISMISS_TOP_FRAGMENT
            goto L_0x0094
        L_0x005e:
            java.lang.String r2 = r5.getParentFragmentTag()
            if (r1 == 0) goto L_0x0067
            com.pokerstars.mpbba.api.Navigator$ActionResult r1 = com.pokerstars.mpbba.api.Navigator.ActionResult.ALREADY_REQUESTED
            goto L_0x0094
        L_0x0067:
            if (r2 == 0) goto L_0x0093
            boolean r1 = r4.tagInScreensOrPendingScreens(r2)
            if (r1 != 0) goto L_0x0093
            java.lang.String r1 = "Cannot present dialog as parent has no tag"
            log(r1)
            com.pokerstars.mpbba.api.Navigator$ActionResult r1 = com.pokerstars.mpbba.api.Navigator.ActionResult.INVALID_PARENT
            goto L_0x0094
        L_0x0077:
            java.lang.String r2 = r5.getParentFragmentTag()
            if (r1 == 0) goto L_0x0080
            com.pokerstars.mpbba.api.Navigator$ActionResult r1 = com.pokerstars.mpbba.api.Navigator.ActionResult.ALREADY_REQUESTED
            goto L_0x0094
        L_0x0080:
            com.pokerstars.mpbba.impl.utils.NavigatorUtils$ScreenData r1 = r4.getParentScreenData(r2)
            if (r1 != 0) goto L_0x0093
            java.lang.String r1 = "Cannot present secondary as parent has no tag"
            log(r1)
            com.pokerstars.mpbba.api.Navigator$ActionResult r1 = com.pokerstars.mpbba.api.Navigator.ActionResult.INVALID_PARENT
            goto L_0x0094
        L_0x008e:
            if (r1 == 0) goto L_0x0093
            com.pokerstars.mpbba.api.Navigator$ActionResult r1 = com.pokerstars.mpbba.api.Navigator.ActionResult.ALREADY_REQUESTED
            goto L_0x0094
        L_0x0093:
            r1 = r0
        L_0x0094:
            if (r1 == r0) goto L_0x00b6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "Not allowed to add screen request  "
            r0.append(r2)
            r0.append(r5)
            java.lang.String r5 = " due to "
            r0.append(r5)
            java.lang.String r5 = r1.name()
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            log(r5)
        L_0x00b6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.NavigatorImpl.isAllowedToAddScreenRequest(com.pokerstars.mpbba.impl.utils.NavigatorUtils$ScreenData):com.pokerstars.mpbba.api.Navigator$ActionResult");
    }

    /* JADX WARNING: Removed duplicated region for block: B:2:0x0011 A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean isAllowedToPerformScreenRequest(com.pokerstars.mpbba.impl.utils.NavigatorUtils.ScreenData r4) {
        /*
            r3 = this;
            int[] r0 = com.pokerstars.mpbba.impl.NavigatorImpl.AnonymousClass8.$SwitchMap$com$pokerstars$mpbba$api$ScreenType
            com.pokerstars.mpbba.api.ScreenType r1 = r4.getType()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            r2 = 0
            switch(r0) {
                case 1: goto L_0x0028;
                case 2: goto L_0x0028;
                case 3: goto L_0x0028;
                case 4: goto L_0x0028;
                case 5: goto L_0x0028;
                case 6: goto L_0x0034;
                case 7: goto L_0x0023;
                case 8: goto L_0x001e;
                case 9: goto L_0x0013;
                default: goto L_0x0011;
            }
        L_0x0011:
            r1 = 0
            goto L_0x0034
        L_0x0013:
            com.pokerstars.mpbba.impl.utils.NavigatorScreenNode r4 = r3.currentNode
            if (r4 == 0) goto L_0x0011
            com.pokerstars.mpbba.impl.utils.NavigatorUtils$ScreenData r4 = r4.getScreenData()
            if (r4 == 0) goto L_0x0011
            goto L_0x0034
        L_0x001e:
            boolean r1 = r3.allowedToPerformUpdateNavigationOperation(r4)
            goto L_0x0034
        L_0x0023:
            boolean r1 = r3.allowedToPerformDismissScreen(r4)
            goto L_0x0034
        L_0x0028:
            boolean r0 = r3.currentNodeIsOverlay()
            if (r0 != 0) goto L_0x0011
            boolean r4 = r3.canPutScreenOnCurrentScreen(r4)
            if (r4 == 0) goto L_0x0011
        L_0x0034:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.NavigatorImpl.isAllowedToPerformScreenRequest(com.pokerstars.mpbba.impl.utils.NavigatorUtils$ScreenData):boolean");
    }

    private boolean isPendingScreenDataTag(@Nullable NavigatorUtils.ScreenData screenData, @NonNull String str) {
        String tag;
        if (screenData == null || (tag = screenData.getTag()) == null || !tag.equals(str) || screenData.getType() == ScreenType.UPDATE_NAVIGATION_OPERATION) {
            return false;
        }
        return true;
    }

    private boolean isTherePresentScreenRequest(NavigatorUtils.ScreenData screenData) {
        Iterator<NavigatorUtils.ScreenData> it = this.pendingScreenRequests.iterator();
        while (it.hasNext()) {
            NavigatorUtils.ScreenData next = it.next();
            if (next.getFragment() == screenData.getFragment() || (screenData.getTag() != null && screenData.getTag().equals(next.getTag()))) {
                int i10 = AnonymousClass8.$SwitchMap$com$pokerstars$mpbba$api$ScreenType[next.getType().ordinal()];
                if (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isViewWithMutableContextWrapper(@NonNull View view) {
        if (!(view.getContext() instanceof MutableContextWrapper)) {
            return false;
        }
        if (!(view instanceof ViewGroup)) {
            return true;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (!isViewWithMutableContextWrapper(viewGroup.getChildAt(i10))) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$dismissFloatingView$3(FloatingViewFactory floatingViewFactory) {
        if (this.floatingViewFactories.remove(floatingViewFactory)) {
            this.activityHolder.getCurrentActivity().dismissFloatingView(floatingViewFactory);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyPresentationChanges$1(Navigator.OnPresentationChangeListener onPresentationChangeListener, Navigator.PresentationChange presentationChange) {
        log("notifyPresentationChange() run presentationChange " + onPresentationChangeListener.getClass().getName());
        onPresentationChangeListener.onPresentationChange(presentationChange);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyScreenRequestCompleted$0(Navigator.OnCompletedListener onCompletedListener, Navigator.ActionResult actionResult) {
        log("notifyScreenRequestCompleted() run onCompletedListener " + onCompletedListener.getClass().getName());
        onCompletedListener.onCompleted(actionResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$presentFloatingView$2(FloatingViewFactory floatingViewFactory) {
        if (this.floatingViewFactories.add(floatingViewFactory)) {
            this.activityHolder.getCurrentActivity().presentFloatingView(floatingViewFactory, true);
        }
    }

    public static void log(String str) {
        Logger.log(true, "NavigatorLog " + str);
    }

    private void logSetCurrentNode(NavigatorScreenNode navigatorScreenNode, NavigatorScreenNode navigatorScreenNode2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("setCurrentNode() from ");
        if (navigatorScreenNode == null) {
            sb2.append("null");
        } else {
            navigatorScreenNode.getScreenDataString(sb2);
        }
        sb2.append(" to ");
        navigatorScreenNode2.getScreenDataString(sb2);
        log(sb2.toString());
    }

    private void notifyPresentationChanges() {
        Iterator<WeakReference<Navigator.OnPresentationChangeListener>> it = this.onPresentationChangeListeners.iterator();
        while (it.hasNext()) {
            Navigator.OnPresentationChangeListener onPresentationChangeListener = (Navigator.OnPresentationChangeListener) it.next().get();
            if (onPresentationChangeListener != null) {
                Iterator<Navigator.PresentationChange> it2 = this.presentationChanges.iterator();
                while (it2.hasNext()) {
                    this.uiThreadHandler.post(new i(onPresentationChangeListener, it2.next()));
                }
            }
        }
        this.presentationChanges.clear();
    }

    private void notifyScreenRequestCompleted(@NonNull Navigator.ActionResult actionResult, NavigatorUtils.ScreenData screenData) {
        notifyScreenRequestCompleted(actionResult, screenData.getOnCompletedListener());
    }

    private void onOperationDone() {
        if (this.lastOperationIsDismiss) {
            this.lastOperationIsDismiss = false;
            reportFragmentFocusChanged(getFragmentInFocus(), true);
        }
        if (this.state == NavigatorState.PAUSED) {
            setState(NavigatorState.IDLE, "setCurrentActivity()");
            performNextOperation();
        }
    }

    private void performDismissFragmentWithTag(NavigatorUtils.ScreenData screenData) {
        performOnActivity(screenData, NavigatorAction.DISMISS_SCREEN);
    }

    private void performNextOperation() {
        try {
            if (this.state == NavigatorState.IDLE) {
                log("performNextOperation()");
                boolean hasCurrentActivity = this.activityHolder.hasCurrentActivity();
                if (hasCurrentActivity || !this.rootNode.getChildren().isEmpty()) {
                    if (!hasCurrentActivity || this.dismissLastActivity != null || (!this.disablePauseNavigatorOnLockScreen && (this.isDeviceLocked || checkDeviceLock()))) {
                        setState(NavigatorState.PAUSED, "performNextOperation()");
                    } else {
                        performPendingScreenRequest();
                    }
                } else if (hasPresentRequestInQueue()) {
                    startFirstNavigatorActivity();
                }
            }
        } catch (Throwable th2) {
            reportExceptionAndRestart("performNextOperation() failed", th2);
        }
    }

    private void performOnActivity(NavigatorUtils.ScreenData screenData, NavigatorAction navigatorAction) {
        this.activityHolder.doOperationOnCurrentActivity(navigatorAction, screenData);
    }

    private void performPendingScreenRequest() {
        log("performPendingScreenRequest()");
        Iterator<NavigatorUtils.ScreenData> it = this.pendingScreenRequests.iterator();
        while (it.hasNext()) {
            NavigatorUtils.ScreenData next = it.next();
            if (isAllowedToPerformScreenRequest(next)) {
                handleScreenRequest(next);
                return;
            }
        }
    }

    private void performShowScreenRequestOnActivity(NavigatorUtils.ScreenData screenData) {
        performOnActivity(screenData, NavigatorAction.SHOW_SCREEN);
    }

    private void performTaskOnActivity(NavigatorUtils.ScreenData screenData) {
        performOnActivity(screenData, NavigatorAction.PERFORM_TASK);
    }

    private void performUpdateNavigationRequestOnActivity(NavigatorUtils.ScreenData screenData) {
        performOnActivity(screenData, NavigatorAction.UPDATE_SCREEN);
    }

    private void registerBroadcastReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        if (Build.VERSION.SDK_INT >= 33) {
            Intent unused = PlatformApplication.getInstance().getApplicationContext().registerReceiver(this.screenOnOffReceiver, intentFilter, 2);
        } else {
            PlatformApplication.getInstance().getApplicationContext().registerReceiver(this.screenOnOffReceiver, intentFilter);
        }
    }

    private void removePendingScreenRequest(NavigatorUtils.ScreenData screenData) {
        if (screenData != null) {
            this.pendingScreenRequests.remove(screenData);
        }
    }

    private boolean removeTagFromList(@NonNull String str, @NonNull ArrayList<NavigatorScreenNode> arrayList) {
        Iterator<NavigatorScreenNode> it = arrayList.iterator();
        while (it.hasNext()) {
            NavigatorScreenNode next = it.next();
            if (next != null && str.equals(next.getScreenTag())) {
                log("removeFromList() - " + next.getScreenTag());
                arrayList.remove(next);
                return true;
            }
        }
        return false;
    }

    private void resetRequests(boolean z10) {
        Iterator<NavigatorUtils.ScreenData> it = this.pendingScreenRequests.iterator();
        while (it.hasNext()) {
            notifyScreenRequestCompleted(Navigator.ActionResult.CANCELED, it.next());
        }
        this.pendingScreenRequests.clear();
        this.floatingViewFactories.clear();
        if (z10) {
            this.toBeAddedScreenRequests.clear();
        }
    }

    private void runAndCleanWhenDone(NavigatorUtils.ScreenData screenData, @NonNull BaseActivityImpl baseActivityImpl) {
        log("runAndCleanWhenDone() - " + screenData);
        screenData.getPerformWhenDoneRunnable(baseActivityImpl).run();
        setWorkingScreenRequest((NavigatorUtils.ScreenData) null);
        updateFragmentDataWhenDone(screenData);
        removePendingScreenRequest(screenData);
        do {
        } while (cleanupInvalidPendingRequests());
        cleanupFragmentData();
        if (!this.reinsertedDismissRequest) {
            notifyScreenRequestCompleted(Navigator.ActionResult.SUCCESS, screenData);
            notifyPresentationChanges();
        }
        this.reinsertedDismissRequest = false;
    }

    /* access modifiers changed from: private */
    public void setCurrentNode(NavigatorScreenNode navigatorScreenNode) {
        NavigatorScreenNode navigatorScreenNode2 = this.currentNode;
        if (navigatorScreenNode == null) {
            navigatorScreenNode = this.rootNode;
        }
        logSetCurrentNode(navigatorScreenNode2, navigatorScreenNode);
        this.currentNode = navigatorScreenNode;
    }

    private void setState(NavigatorState navigatorState, String str) {
        log("setState() from " + this.state + " to " + navigatorState + " - " + str);
        this.state = navigatorState;
        addScreenRequests();
    }

    private void setWorkingScreenRequest(NavigatorUtils.ScreenData screenData) {
        log("setWorkingScreenRequest() to " + screenData);
        this.workingScreenRequest = screenData;
    }

    private boolean shouldCleanInvalidDismissPendingRequests(NavigatorUtils.ScreenData screenData) {
        NavigatorScreenNode findScreenWithTag = this.rootNode.findScreenWithTag(screenData.getTag());
        if ((findScreenWithTag != null || isTherePresentScreenRequest(screenData)) && (findScreenWithTag == null || findScreenWithTag.getParent() != this.rootNode)) {
            return false;
        }
        return true;
    }

    private void startFirstNavigatorActivity() {
        log("startFirstNavigatorActivity()");
        setState(NavigatorState.PAUSED, "startFirstNavigatorActivity()");
        Intent intent = new Intent(this.platformApplication.getApplicationContext(), FirstNavigatorActivityImpl.class);
        intent.setFlags(268533760);
        this.platformApplication.getApplicationContext().startActivity(intent);
    }

    private void updateFragmentDataWhenDone(NavigatorUtils.ScreenData screenData) {
        Fragment fragment = screenData.getFragment();
        Object dataForFragment = this.pendingFragmentsData.getDataForFragment(fragment);
        if (dataForFragment != null) {
            setFragmentData(fragment, screenData.getTag(), dataForFragment);
        }
    }

    public void addOnPresentationChangeListener(@NonNull Navigator.OnPresentationChangeListener onPresentationChangeListener) {
        Iterator<WeakReference<Navigator.OnPresentationChangeListener>> it = this.onPresentationChangeListeners.iterator();
        while (it.hasNext()) {
            if (it.next().get() == onPresentationChangeListener) {
                log("addOnPresentationChangeListener() got request to add listener that has already been added");
                return;
            }
        }
        this.onPresentationChangeListeners.add(new WeakReference(onPresentationChangeListener));
    }

    public void addPendingScreenChangeRequest(@NonNull Navigator.PresentationChange presentationChange) {
        this.presentationChanges.add(presentationChange);
    }

    public void addUnmanagedScreenTag(@NonNull String str) {
        this.unmanagedScreenTags.add(str);
        Object dataForFragment = this.pendingFragmentsData.getDataForFragment(str);
        if (dataForFragment != null) {
            this.pendingFragmentsData.removeDataForTag(str);
            this.fragmentsData.put(str, dataForFragment);
        }
    }

    public void checkOperationDone(@NonNull BaseActivityImpl baseActivityImpl, boolean z10) {
        NavigatorUtils.ScreenData screenData = this.workingScreenRequest;
        String str = null;
        if (screenData != null) {
            switch (AnonymousClass8.$SwitchMap$com$pokerstars$mpbba$api$ScreenType[screenData.getType().ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    if (z10) {
                        str = getCurrentNodeActivityId();
                        break;
                    }
                    break;
                case 8:
                case 9:
                case 10:
                    return;
            }
        } else if (this.state == NavigatorState.PAUSED) {
            str = getCurrentNodeActivityId();
        }
        if ((baseActivityImpl instanceof FirstNavigatorActivityImpl) || (str != null && str.equals(baseActivityImpl.getNavigatorActivityId()))) {
            onOperationDone();
        }
    }

    public void clearLastActivity(@NonNull String str) {
        if (str.equals(this.dismissLastActivity)) {
            this.dismissLastActivity = null;
        }
    }

    public void closeDrawer(@NonNull Fragment fragment, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        addScreenRequest(new NavigatorUtils.ScreenData(fragment, UpdateScreenAction.CLOSE_DRAWERS), onCompletedListener);
    }

    @Nullable
    public NavigatorScreenDescription currentScreen() {
        return getCurrentScreen();
    }

    public void destroy() {
        log("NavigatorImpl.destroy() navigatorId - " + this.navigatorId);
        this.state = NavigatorState.IDLE;
        this.activityHolder.destroy(this.platformApplication);
        this.userInteractionListener = null;
        this.rootNode.clearAllNodes();
        this.workingScreenRequest = null;
        this.pendingScreenRequests.clear();
        this.toBeAddedScreenRequests.clear();
        this.fragmentsData.clear();
        this.pendingFragmentsData.clear();
        this.floatingViewFactories.clear();
        this.floatingViewFactoriesToViewsMap.clear();
        this.imagePickerCallback = null;
        PlatformApplication.getInstance().getApplicationContext().unregisterReceiver(this.screenOnOffReceiver);
    }

    public void disablePauseNavigatorOnLockScreen() {
        this.disablePauseNavigatorOnLockScreen = true;
    }

    public void dismiss(@Nullable Fragment fragment, @NonNull Navigator.AnimationType animationType, boolean z10, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        Bundle bundle = new Bundle();
        NavigatorBundleUtils.setCascadedDismiss(bundle, z10);
        addScreenRequest(new NavigatorUtils.ScreenData(ScreenType.DISMISS, fragment, (Fragment) null, (Class<? extends BaseActivityImpl>) null, animationType, bundle, (Navigator.DialogPriority) null, (Object) null), onCompletedListener);
    }

    public void dismissCascade(@NonNull Fragment fragment, @NonNull Navigator.AnimationType animationType, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        dismiss(fragment, animationType, true, onCompletedListener);
    }

    public void dismissFloatingView(@NonNull FloatingViewFactory floatingViewFactory, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        scheduleTask(new j(this, floatingViewFactory), onCompletedListener);
    }

    public void dismissLastActivity(@NonNull String str) {
        this.dismissLastActivity = str;
    }

    public void dismissPrevious() {
        this.reinsertedDismissRequest = false;
        NavigatorUtils.ScreenData screenData = this.workingScreenRequest;
        if (screenData != null && screenData.getType() == ScreenType.DISMISS) {
            this.pendingScreenRequests.addFirst(this.workingScreenRequest);
            this.reinsertedDismissRequest = true;
        }
    }

    public void finishedScreenRequest(String str, @NonNull BaseActivityImpl baseActivityImpl) {
        try {
            log("finishedScreenRequest() - " + str);
            NavigatorUtils.ScreenData screenData = this.workingScreenRequest;
            if (screenData != null) {
                runAndCleanWhenDone(screenData, baseActivityImpl);
            }
            setState(NavigatorState.IDLE, "finishedScreenRequest()");
            performNextOperation();
        } catch (Throwable th2) {
            reportExceptionAndRestart("finishedScreenRequest() failed " + str, th2);
        }
    }

    @Nullable
    public String getActivityCurrentScreenTag(String str) {
        ArrayList<NavigatorScreenNode> activityBaseNavigatorScreenNodes = getActivityBaseNavigatorScreenNodes(str);
        if (activityBaseNavigatorScreenNodes.size() <= 0) {
            return null;
        }
        NavigatorScreenNode parent = activityBaseNavigatorScreenNodes.get(0).getParent();
        return parent.childAt(parent.getCurrentChild()).getScreenDataTag();
    }

    @Nullable
    public AlertDialogBuilderFactory getAlertDialogBuilderFactory() {
        return this.alertDialogBuilderFactory;
    }

    @Nullable
    public Fragment getContentForDrawerMenu(Fragment fragment) {
        if (fragment != null) {
            s activity = fragment.getActivity();
            if (activity instanceof BaseActivity) {
                return ((BaseActivity) activity).getContentForDrawerMenu(fragment);
            }
        }
        return null;
    }

    @Nullable
    public NavigatorScreenNode getCurrentScreen() {
        return this.currentNode;
    }

    public int getDefaultHandleRequestTimeout() {
        return this.defaultHandleRequestTimeout;
    }

    public boolean getEnableTopPaddingHandling() {
        return this.withTopPaddingHandling;
    }

    @Nullable
    public NavigatorUtils.ScreenData getFirstScreenForActivity(String str, int i10) {
        ArrayList<NavigatorScreenNode> activityBaseNavigatorScreenNodes = getActivityBaseNavigatorScreenNodes(str);
        if (activityBaseNavigatorScreenNodes.size() > i10) {
            return activityBaseNavigatorScreenNodes.get(i10).getScreenData();
        }
        return null;
    }

    public Set<FloatingViewFactory> getFloatingViewFactories() {
        return this.floatingViewFactories;
    }

    public HashMap<FloatingViewFactory, View> getFloatingViewsMap() {
        return this.floatingViewFactoriesToViewsMap;
    }

    @Nullable
    public Fragment getFragmentByTag(@Nullable String str) {
        if (str != null) {
            NavigatorScreenNode findScreenWithTag = this.rootNode.findScreenWithTag(str);
            if (findScreenWithTag != null) {
                NavigatorUtils.ScreenData screenData = findScreenWithTag.getScreenData();
                if (screenData != null) {
                    return this.activityHolder.getFragmentByActivityIdAndFragmentTag(screenData.getActivityId(), str);
                }
            } else {
                Fragment fragmentFromArray = getFragmentFromArray(str, this.pendingScreenRequests);
                if (fragmentFromArray == null) {
                    fragmentFromArray = getFragmentFromArray(str, this.toBeAddedScreenRequests);
                }
                if (fragmentFromArray == null) {
                    return getFragmentByTagFromScreenData(str, this.workingScreenRequest);
                }
                return fragmentFromArray;
            }
        }
        return null;
    }

    @Nullable
    public Object getFragmentData(@NonNull Fragment fragment) {
        String tagFromFragment = NavigatorUtils.getTagFromFragment(fragment);
        Object obj = tagFromFragment != null ? this.fragmentsData.get(tagFromFragment) : null;
        return obj == null ? this.pendingFragmentsData.getDataForFragment(fragment) : obj;
    }

    @Nullable
    public Fragment getFragmentInFocus() {
        BaseActivityImpl currentActivity = this.activityHolder.getCurrentActivity();
        if (currentActivity != null) {
            return currentActivity.getCurrentFragment();
        }
        return null;
    }

    @Nullable
    public String getFragmentTagFromPendingRequests(Fragment fragment) {
        Iterator<NavigatorUtils.ScreenData> it = this.pendingScreenRequests.iterator();
        while (it.hasNext()) {
            NavigatorUtils.ScreenData next = it.next();
            if (fragment == next.getFragment()) {
                return next.getTag();
            }
        }
        Iterator<NavigatorUtils.ScreenData> it2 = this.toBeAddedScreenRequests.iterator();
        while (it2.hasNext()) {
            NavigatorUtils.ScreenData next2 = it2.next();
            if (fragment == next2.getFragment()) {
                return next2.getTag();
            }
        }
        NavigatorUtils.ScreenData screenData = this.workingScreenRequest;
        if (screenData == null || screenData.getFragment() != fragment) {
            return null;
        }
        return this.workingScreenRequest.getTag();
    }

    @Nullable
    public Integer getListOfPushedScreensForTag(String str, String str2, ArrayList<String> arrayList) {
        Iterator<NavigatorScreenNode> it = getActivityBaseNavigatorScreenNodes(str).iterator();
        boolean z10 = false;
        Integer num = null;
        while (it.hasNext()) {
            Iterator<NavigatorScreenNode> it2 = it.next().getPushed().iterator();
            while (it2.hasNext()) {
                NavigatorScreenNode next = it2.next();
                NavigatorUtils.ScreenData screenData = next.getScreenData();
                if (!(screenData == null || screenData.getTag() == null || !screenData.getTag().equals(str2))) {
                    z10 = true;
                    num = Integer.valueOf(next.getParent().getCurrentChild());
                }
                if (z10) {
                    arrayList.add(screenData.getTag());
                }
            }
            if (z10) {
                return num;
            }
        }
        return null;
    }

    @NonNull
    public UUID getNavigatorId() {
        return this.navigatorId;
    }

    @Nullable
    public NavigatorScreenNode getScreenNodeWithTag(@Nullable String str) {
        return this.rootNode.findScreenWithTag(str);
    }

    @Nullable
    public NavigatorUtils.ScreenData getVisibleSecondaryScreenForActivityContainer(String str, int i10) {
        ArrayList<NavigatorScreenNode> activityBaseNavigatorScreenNodes = getActivityBaseNavigatorScreenNodes(str);
        if (i10 >= 0 && activityBaseNavigatorScreenNodes.size() > i10) {
            ArrayList<NavigatorScreenNode> pushed = activityBaseNavigatorScreenNodes.get(i10).getPushed();
            if (pushed.size() > 0) {
                return pushed.get(pushed.size() - 1).getScreenData();
            }
        }
        return null;
    }

    @Nullable
    public NavigatorUtils.ScreenData getWorkingScreenData() {
        return this.workingScreenRequest;
    }

    public void handleImagePickerResult(Intent intent) {
        Uri uri;
        if (this.imagePickerCallback != null) {
            if (intent != null) {
                uri = intent.getData();
            } else {
                uri = null;
            }
            if (uri != null) {
                this.imagePickerCallback.onReceiveValue(new Uri[]{uri});
            } else {
                this.imagePickerCallback.onReceiveValue((Object) null);
            }
            this.imagePickerCallback = null;
        }
    }

    public void handleUserInteraction() {
        Navigator.UserInteractionListener userInteractionListener2 = this.userInteractionListener;
        if (userInteractionListener2 != null) {
            userInteractionListener2.onUserInteraction();
        }
    }

    public boolean isCurrentNodeActivityId(String str) {
        NavigatorUtils.ScreenData screenData;
        NavigatorScreenNode navigatorScreenNode = this.currentNode;
        if (navigatorScreenNode == null || str == null || (screenData = navigatorScreenNode.getScreenData()) == null) {
            return false;
        }
        return str.equals(screenData.getActivityId());
    }

    public boolean isDialogContent(@Nullable Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        for (NavigatorScreenNode findScreenWithTag = this.rootNode.findScreenWithTag(NavigatorUtils.getTagFromFragment(fragment)); findScreenWithTag != null; findScreenWithTag = findScreenWithTag.getParent()) {
            if (findScreenWithTag.getScreenData() != null && findScreenWithTag.getScreenData().getType() == ScreenType.DIALOG) {
                return true;
            }
        }
        return false;
    }

    public boolean isRootNavigatorNode(NavigatorScreenNode navigatorScreenNode) {
        return this.rootNode.equals(navigatorScreenNode);
    }

    public void openDrawer(@NonNull Fragment fragment, @NonNull FragmentDelegate.DrawerType drawerType, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        UpdateScreenAction updateScreenAction;
        if (drawerType == FragmentDelegate.DrawerType.LEFT) {
            updateScreenAction = UpdateScreenAction.OPEN_LEFT_DRAWER;
        } else {
            updateScreenAction = UpdateScreenAction.OPEN_RIGHT_DRAWER;
        }
        addScreenRequest(new NavigatorUtils.ScreenData(fragment, updateScreenAction), onCompletedListener);
    }

    @Nullable
    public String present(@NonNull Navigator.PresentationRequest presentationRequest) {
        switch (AnonymousClass8.$SwitchMap$com$pokerstars$mpbba$api$ScreenType[presentationRequest.getScreenType().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                Bundle resetActivities = NavigatorBundleUtils.setResetActivities((Bundle) null, presentationRequest.getDismissAll());
                if (presentationRequest.getParentFragment() == null && presentationRequest.getParentFragmentTag() != null && NavigatorUtils.ScreenData.usesParent(presentationRequest.getScreenType())) {
                    resetActivities = NavigatorBundleUtils.setParentFragmentTag(resetActivities, presentationRequest.getParentFragmentTag());
                }
                return addScreenRequest(new NavigatorUtils.ScreenData(presentationRequest.getScreenType(), presentationRequest.getFragment(), presentationRequest.getParentFragment(), presentationRequest.getActivityClass(), presentationRequest.getAnimation(), resetActivities, presentationRequest.getPriority(), presentationRequest.getScreenObject()), presentationRequest.getOnCompletedListener());
            default:
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Not allowed to present screen ");
                sb2.append(presentationRequest.getFragment());
                sb2.append(" due to ");
                Navigator.ActionResult actionResult = Navigator.ActionResult.NOT_A_SUPPORTED_PRESENTATION_REQUEST;
                sb2.append(actionResult.name());
                log(sb2.toString());
                notifyScreenRequestCompleted(actionResult, presentationRequest.getOnCompletedListener());
                return null;
        }
    }

    public void presentDialog(@NonNull Fragment fragment, @Nullable Class<? extends DialogActivity> cls, @Nullable Fragment fragment2, @NonNull Navigator.DialogPriority dialogPriority, @NonNull Navigator.AnimationType animationType, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        addScreenRequest(ScreenType.DIALOG, fragment, fragment2, cls, dialogPriority, animationType, new Bundle(), onCompletedListener);
    }

    public void presentFloatingView(@NonNull FloatingViewFactory floatingViewFactory, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        scheduleTask(new h(this, floatingViewFactory), onCompletedListener);
    }

    public void presentModal(@NonNull Fragment fragment, @Nullable Class<? extends ModalActivity> cls, @NonNull Navigator.AnimationType animationType, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        addScreenRequest(new NavigatorUtils.ScreenData(ScreenType.MODAL, cls, animationType, fragment, (Navigator.DialogPriority) null), onCompletedListener);
    }

    public void presentOverlay(@NonNull Fragment fragment, @Nullable Class<? extends OverlayActivity> cls, @NonNull Navigator.AnimationType animationType, boolean z10, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        Bundle bundle = new Bundle();
        NavigatorBundleUtils.setUseFormPresentation(bundle, z10);
        addScreenRequest(new NavigatorUtils.ScreenData(ScreenType.OVERLAY, fragment, (Fragment) null, cls, animationType, bundle, (Navigator.DialogPriority) null, (Object) null), onCompletedListener);
    }

    public void presentPrimary(@NonNull Fragment fragment, @Nullable Class<? extends BaseActivity> cls, boolean z10, @NonNull Navigator.AnimationType animationType, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        addScreenRequest(ScreenType.PRIMARY, fragment, (Fragment) null, cls, (Navigator.DialogPriority) null, animationType, NavigatorBundleUtils.setResetActivities((Bundle) null, z10), onCompletedListener);
    }

    public void presentSecondary(@NonNull Fragment fragment, @NonNull Fragment fragment2, @NonNull Navigator.AnimationType animationType, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        addScreenRequest(ScreenType.SECONDARY, fragment, fragment2, (Class<? extends BaseActivityImpl>) null, (Navigator.DialogPriority) null, animationType, new Bundle(), onCompletedListener);
    }

    public void presentTopLevel(@NonNull Fragment fragment, @Nullable Class<? extends BaseActivity> cls, boolean z10, @NonNull Navigator.AnimationType animationType, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        addScreenRequest(ScreenType.TOP_LEVEL, fragment, (Fragment) null, cls, (Navigator.DialogPriority) null, animationType, NavigatorBundleUtils.setResetActivities((Bundle) null, z10), onCompletedListener);
    }

    public void removeAllScreenForActivity(String str) {
        Iterator<NavigatorScreenNode> it = getActivityBaseNavigatorScreenNodes(str).iterator();
        while (it.hasNext()) {
            this.rootNode.remove(it.next().getScreenDataTag());
        }
    }

    public void removeOnPresentationChangeListener(@NonNull Navigator.OnPresentationChangeListener onPresentationChangeListener) {
        ArrayList arrayList = new ArrayList();
        Iterator<WeakReference<Navigator.OnPresentationChangeListener>> it = this.onPresentationChangeListeners.iterator();
        while (it.hasNext()) {
            WeakReference next = it.next();
            Navigator.OnPresentationChangeListener onPresentationChangeListener2 = (Navigator.OnPresentationChangeListener) next.get();
            if (onPresentationChangeListener2 == onPresentationChangeListener || onPresentationChangeListener2 == null) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            this.onPresentationChangeListeners.remove((WeakReference) it2.next());
        }
    }

    public void removeUnmanagedScreenTag(@NonNull String str) {
        this.unmanagedScreenTags.remove(str);
        cleanupFragmentData();
    }

    public void reportExceptionAndRestart(@Nullable String str, @Nullable Throwable th2) {
        String str2;
        PlatformApplicationImpl platformApplicationImpl = this.platformApplication;
        StringBuilder sb2 = new StringBuilder();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str + "\n";
        }
        sb2.append(str2);
        sb2.append(toString());
        platformApplicationImpl.onLogCustomKey("NavigatorStateOnException", sb2.toString());
        this.platformApplication.onReportError("Critical Navigator Error: " + str, th2);
        this.platformApplication.destroyNavigator();
        Logger.logEvent("BBA", "onNavigatorRestart()");
        Handler handler = this.uiThreadHandler;
        PlatformApplicationImpl platformApplicationImpl2 = this.platformApplication;
        Objects.requireNonNull(platformApplicationImpl2);
        handler.post(new k(platformApplicationImpl2));
    }

    public void reportFragmentFocusChanged(@Nullable Fragment fragment, boolean z10) {
        if (fragment != null) {
            this.platformApplication.onFocusChanged(fragment, z10);
            if (fragment instanceof FragmentDelegate) {
                ((FragmentDelegate) fragment).onFragmentFocusChanged(z10);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002a, code lost:
        r4 = r0.getPushed();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void reportFragmentRemoved(@androidx.annotation.Nullable java.lang.String r3, boolean r4) {
        /*
            r2 = this;
            if (r3 == 0) goto L_0x0045
            com.pokerstars.mpbba.impl.utils.NavigatorScreenNode r0 = r2.rootNode
            com.pokerstars.mpbba.impl.utils.NavigatorScreenNode r0 = r0.findScreenWithTag(r3)
            if (r0 == 0) goto L_0x0040
            com.pokerstars.mpbba.impl.utils.NavigatorScreenNode r1 = r2.currentNode
            if (r1 == 0) goto L_0x0040
            java.lang.String r1 = r1.getScreenDataTag()
            com.pokerstars.mpbba.impl.utils.NavigatorScreenNode r1 = r0.findScreenWithTag(r1)
            if (r1 == 0) goto L_0x0040
            com.pokerstars.mpbba.impl.utils.NavigatorScreenNode r0 = r0.getParent()
            if (r4 != 0) goto L_0x003d
            if (r0 == 0) goto L_0x003d
            java.util.ArrayList r4 = r0.getPushed()
            boolean r4 = r2.removeTagFromList(r3, r4)
            if (r4 == 0) goto L_0x003d
            java.util.ArrayList r4 = r0.getPushed()
            int r1 = r4.size()
            if (r1 <= 0) goto L_0x003d
            int r1 = r1 + -1
            java.lang.Object r4 = r4.get(r1)
            r0 = r4
            com.pokerstars.mpbba.impl.utils.NavigatorScreenNode r0 = (com.pokerstars.mpbba.impl.utils.NavigatorScreenNode) r0
        L_0x003d:
            r2.setCurrentNode(r0)
        L_0x0040:
            com.pokerstars.mpbba.impl.utils.NavigatorScreenNode r4 = r2.rootNode
            r4.remove(r3)
        L_0x0045:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.NavigatorImpl.reportFragmentRemoved(java.lang.String, boolean):void");
    }

    public void resetTo(@NonNull String str, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        addScreenRequest(new NavigatorUtils.ScreenData(ScreenType.RESET_TO, Navigator.AnimationType.NONE, (Fragment) null, (Fragment) null, (Bundle) null, str, (Navigator.DialogPriority) null, (Class<? extends BaseActivityImpl>) null, (Object) null), onCompletedListener);
    }

    public void scheduleTask(@NonNull Runnable runnable, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        addScreenRequest(new NavigatorUtils.ScreenData(runnable), onCompletedListener);
    }

    public void setAlertDialogBuilderFactory(@Nullable AlertDialogBuilderFactory alertDialogBuilderFactory2) {
        this.alertDialogBuilderFactory = alertDialogBuilderFactory2;
    }

    public void setDeviceLocked(boolean z10) {
        log("setDeviceLocked() " + z10);
        this.isDeviceLocked = z10;
        if (!this.disablePauseNavigatorOnLockScreen && !z10 && this.state == NavigatorState.PAUSED && this.activityHolder.hasCurrentActivity()) {
            setState(NavigatorState.IDLE, "setDeviceLocked()");
        }
    }

    public void setEnableTopPaddingHandling(boolean z10) {
        this.withTopPaddingHandling = z10;
    }

    public void setFragmentData(@NonNull Fragment fragment, @NonNull Object obj) {
        String tagFromFragment = NavigatorUtils.getTagFromFragment(fragment);
        if (tagFromFragment != null) {
            setFragmentData(fragment, tagFromFragment, obj);
        } else {
            this.pendingFragmentsData.addData(fragment, obj);
        }
    }

    public void setUserInteractionListener(Navigator.UserInteractionListener userInteractionListener2) {
        this.userInteractionListener = userInteractionListener2;
    }

    public boolean showingTopMostScreen() {
        NavigatorScreenNode navigatorScreenNode = this.currentNode;
        return navigatorScreenNode == this.rootNode || navigatorScreenNode.getParent() == this.rootNode;
    }

    public void startImagePicker(ValueCallback valueCallback) {
        if (this.activityHolder.getCurrentActivity() != null) {
            this.imagePickerCallback = valueCallback;
            this.activityHolder.getCurrentActivity().startImagePicker();
            return;
        }
        this.imagePickerCallback = null;
    }

    public boolean tagInScreensOrPendingScreens(@Nullable String str) {
        if ((str == null || this.rootNode.findScreenWithTag(str) == null) && !isPendingScreenDataTag(this.workingScreenRequest, str) && !hasPendingScreenWithTag(this.pendingScreenRequests, str) && !hasPendingScreenWithTag(this.toBeAddedScreenRequests, str)) {
            return false;
        }
        return true;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Navigator state ");
        sb2.append(this.state);
        sb2.append("\n");
        sb2.append(this.rootNode.toString());
        sb2.append("\nCurrent node - ");
        this.currentNode.getScreenDataString(sb2);
        if (this.pendingScreenRequests.size() > 0) {
            sb2.append("\nQueue: ");
            Iterator<NavigatorUtils.ScreenData> it = this.pendingScreenRequests.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().toString());
                sb2.append("; ");
            }
        }
        return sb2.toString();
    }

    public void updateNavigationElements(@NonNull Fragment fragment, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        addScreenRequest(new NavigatorUtils.ScreenData(fragment, UpdateScreenAction.UPDATE_NAVIGATION_ELEMENTS), onCompletedListener);
    }

    @Nullable
    private String addScreenRequest(NavigatorUtils.ScreenData screenData, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        log("addScreenRequest() " + screenData);
        NavigatorUtils.checkUniqueCustomFragmentTag(screenData.getFragment());
        screenData.setOnCompletedListener(onCompletedListener);
        this.toBeAddedScreenRequests.add(screenData);
        addScreenRequests();
        return screenData.getTag();
    }

    private void notifyScreenRequestCompleted(@NonNull Navigator.ActionResult actionResult, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        if (onCompletedListener != null) {
            this.uiThreadHandler.post(new g(onCompletedListener, actionResult));
        }
    }

    @NonNull
    public NavigatorScreenNode getRootScreen() {
        return this.rootNode;
    }

    private void setFragmentData(@NonNull Fragment fragment, @NonNull String str, @NonNull Object obj) {
        this.pendingFragmentsData.removeDataForFragment(fragment);
        this.fragmentsData.put(str, obj);
    }

    public void dismiss(@NonNull String str, @NonNull Navigator.AnimationType animationType, boolean z10, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        Bundle bundle = new Bundle();
        NavigatorBundleUtils.setCascadedDismiss(bundle, z10);
        addScreenRequest(new NavigatorUtils.ScreenData(ScreenType.DISMISS, animationType, (Fragment) null, (Fragment) null, bundle, str, (Navigator.DialogPriority) null, (Class<? extends BaseActivityImpl>) null, (Object) null), onCompletedListener);
    }

    @Nullable
    public Object getFragmentData(@Nullable String str) {
        if (str != null) {
            return this.fragmentsData.get(str);
        }
        return null;
    }

    public void dismiss(@NonNull String str, @NonNull Navigator.AnimationType animationType, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        dismiss(str, animationType, false, onCompletedListener);
    }

    public void dismiss(@Nullable Fragment fragment, @NonNull Navigator.AnimationType animationType, @Nullable Navigator.OnCompletedListener onCompletedListener) {
        dismiss(fragment, animationType, false, onCompletedListener);
    }
}
