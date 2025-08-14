package com.pokerstars.mpbba.api;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.webkit.ValueCallback;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.activities.BaseActivity;
import com.pokerstars.mpbba.api.activities.DialogActivity;
import com.pokerstars.mpbba.api.activities.ModalActivity;
import com.pokerstars.mpbba.api.activities.OverlayActivity;
import com.pokerstars.mpbba.impl.activities.BaseActivityImpl;
import com.pokerstars.mpbba.impl.utils.NavigatorScreenNode;
import com.pokerstars.mpbba.impl.utils.NavigatorUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public interface Navigator {

    public enum ActionResult {
        NONE,
        SUCCESS,
        INVALID_PARENT,
        INVALID_FRAGMENT,
        FRAGMENT_NOT_ADDED,
        ALREADY_REQUESTED,
        CANCELED,
        CANNOT_DISMISS_TOP_FRAGMENT,
        NOT_A_SUPPORTED_PRESENTATION_REQUEST
    }

    public enum AnimationType {
        NONE,
        DELAY,
        DEFAULT,
        FADE_IN_OUT,
        SYMMETRIC
    }

    public static final class DefaultImpls {
        public static void addOnPresentationChangeListener(@NotNull Navigator navigator, @NotNull OnPresentationChangeListener onPresentationChangeListener) {
        }

        public static void addPendingScreenChangeRequest(@NotNull Navigator navigator, @NotNull PresentationChange presentationChange) {
        }

        public static void addUnmanagedScreenTag(@NotNull Navigator navigator, @NotNull String str) {
        }

        public static void checkOperationDone(@NotNull Navigator navigator, @NotNull BaseActivityImpl baseActivityImpl, boolean z10) {
        }

        public static void clearLastActivity(@NotNull Navigator navigator, @NotNull String str) {
        }

        public static void closeDrawer(@NotNull Navigator navigator, @NotNull Fragment fragment, OnCompletedListener onCompletedListener) {
        }

        public static NavigatorScreenDescription currentScreen(@NotNull Navigator navigator) {
            return null;
        }

        public static void destroy(@NotNull Navigator navigator) {
        }

        public static void disablePauseNavigatorOnLockScreen(@NotNull Navigator navigator) {
        }

        public static void dismiss(@NotNull Navigator navigator, Fragment fragment, @NotNull AnimationType animationType, OnCompletedListener onCompletedListener) {
        }

        public static void dismiss(@NotNull Navigator navigator, Fragment fragment, @NotNull AnimationType animationType, boolean z10, OnCompletedListener onCompletedListener) {
        }

        public static void dismiss(@NotNull Navigator navigator, @NotNull String str, @NotNull AnimationType animationType, OnCompletedListener onCompletedListener) {
        }

        public static void dismiss(@NotNull Navigator navigator, @NotNull String str, @NotNull AnimationType animationType, boolean z10, OnCompletedListener onCompletedListener) {
        }

        public static void dismissCascade(@NotNull Navigator navigator, @NotNull Fragment fragment, @NotNull AnimationType animationType, OnCompletedListener onCompletedListener) {
        }

        public static void dismissFloatingView(@NotNull Navigator navigator, @NotNull FloatingViewFactory floatingViewFactory, OnCompletedListener onCompletedListener) {
        }

        public static void dismissLastActivity(@NotNull Navigator navigator, @NotNull String str) {
        }

        public static void dismissPrevious(@NotNull Navigator navigator) {
        }

        public static void finishedScreenRequest(@NotNull Navigator navigator, @NotNull String str, @NotNull BaseActivityImpl baseActivityImpl) {
        }

        public static String getActivityCurrentScreenTag(@NotNull Navigator navigator, @NotNull String str) {
            return null;
        }

        public static AlertDialogBuilderFactory getAlertDialogBuilderFactory(@NotNull Navigator navigator) {
            return null;
        }

        public static Fragment getContentForDrawerMenu(@NotNull Navigator navigator, Fragment fragment) {
            return null;
        }

        public static NavigatorScreenNode getCurrentScreen(@NotNull Navigator navigator) {
            return null;
        }

        public static int getDefaultHandleRequestTimeout(@NotNull Navigator navigator) {
            return 2000;
        }

        public static boolean getEnableTopPaddingHandling(@NotNull Navigator navigator) {
            return false;
        }

        public static NavigatorUtils.ScreenData getFirstScreenForActivity(@NotNull Navigator navigator, @NotNull String str, int i10) {
            return null;
        }

        @NotNull
        public static Set<FloatingViewFactory> getFloatingViewFactories(@NotNull Navigator navigator) {
            return t0.e();
        }

        @NotNull
        public static HashMap<FloatingViewFactory, View> getFloatingViewsMap(@NotNull Navigator navigator) {
            return new HashMap<>();
        }

        public static Fragment getFragmentByTag(@NotNull Navigator navigator, String str) {
            return null;
        }

        public static Object getFragmentData(@NotNull Navigator navigator, @NotNull Fragment fragment) {
            return null;
        }

        public static Object getFragmentData(@NotNull Navigator navigator, String str) {
            return null;
        }

        public static Fragment getFragmentInFocus(@NotNull Navigator navigator) {
            return null;
        }

        public static String getFragmentTagFromPendingRequests(@NotNull Navigator navigator, @NotNull Fragment fragment) {
            return null;
        }

        public static Integer getListOfPushedScreensForTag(@NotNull Navigator navigator, @NotNull String str, @NotNull String str2, @NotNull ArrayList<String> arrayList) {
            return null;
        }

        @NotNull
        public static UUID getNavigatorId(@NotNull Navigator navigator) {
            return UUID.randomUUID();
        }

        @NotNull
        public static NavigatorScreenDescription getRootScreen(@NotNull Navigator navigator) {
            return new NavigatorScreenNode();
        }

        public static NavigatorScreenNode getScreenNodeWithTag(@NotNull Navigator navigator, String str) {
            return null;
        }

        public static NavigatorUtils.ScreenData getVisibleSecondaryScreenForActivityContainer(@NotNull Navigator navigator, @NotNull String str, int i10) {
            return null;
        }

        public static void handleImagePickerResult(@NotNull Navigator navigator, @NotNull Intent intent) {
        }

        public static void handleUserInteraction(@NotNull Navigator navigator) {
        }

        public static boolean isCurrentNodeActivityId(@NotNull Navigator navigator, @NotNull String str) {
            return false;
        }

        public static boolean isRootNavigatorNode(@NotNull Navigator navigator, @NotNull NavigatorScreenNode navigatorScreenNode) {
            return false;
        }

        public static void openDrawer(@NotNull Navigator navigator, @NotNull Fragment fragment, @NotNull FragmentDelegate.DrawerType drawerType, OnCompletedListener onCompletedListener) {
        }

        public static void presentDialog(@NotNull Navigator navigator, @NotNull Fragment fragment, Class<? extends DialogActivity> cls, Fragment fragment2, @NotNull DialogPriority dialogPriority, @NotNull AnimationType animationType, OnCompletedListener onCompletedListener) {
        }

        public static void presentFloatingView(@NotNull Navigator navigator, @NotNull FloatingViewFactory floatingViewFactory, OnCompletedListener onCompletedListener) {
        }

        public static void presentModal(@NotNull Navigator navigator, @NotNull Fragment fragment, Class<? extends ModalActivity> cls, @NotNull AnimationType animationType, OnCompletedListener onCompletedListener) {
        }

        public static void presentOverlay(@NotNull Navigator navigator, @NotNull Fragment fragment, Class<? extends OverlayActivity> cls, @NotNull AnimationType animationType, boolean z10, OnCompletedListener onCompletedListener) {
        }

        public static void presentSecondary(@NotNull Navigator navigator, @NotNull Fragment fragment, @NotNull Fragment fragment2, @NotNull AnimationType animationType, OnCompletedListener onCompletedListener) {
        }

        public static void presentTopLevel(@NotNull Navigator navigator, @NotNull Fragment fragment, Class<? extends BaseActivity> cls, boolean z10, @NotNull AnimationType animationType, OnCompletedListener onCompletedListener) {
        }

        public static void removeAllScreenForActivity(@NotNull Navigator navigator, @NotNull String str) {
        }

        public static void removeOnPresentationChangeListener(@NotNull Navigator navigator, @NotNull OnPresentationChangeListener onPresentationChangeListener) {
        }

        public static void removeUnmanagedScreenTag(@NotNull Navigator navigator, @NotNull String str) {
        }

        public static void reportExceptionAndRestart(@NotNull Navigator navigator, String str, Throwable th2) {
        }

        public static void reportFragmentFocusChanged(@NotNull Navigator navigator, Fragment fragment, boolean z10) {
        }

        public static void reportFragmentRemoved(@NotNull Navigator navigator, String str, boolean z10) {
        }

        public static void resetTo(@NotNull Navigator navigator, @NotNull String str, OnCompletedListener onCompletedListener) {
        }

        public static void setAlertDialogBuilderFactory(@NotNull Navigator navigator, AlertDialogBuilderFactory alertDialogBuilderFactory) {
        }

        public static void setDeviceLocked(@NotNull Navigator navigator, boolean z10) {
        }

        public static void setFragmentData(@NotNull Navigator navigator, @NotNull Fragment fragment, @NotNull Object obj) {
        }

        public static void setUserInteractionListener(@NotNull Navigator navigator, UserInteractionListener userInteractionListener) {
        }

        public static boolean showingTopMostScreen(@NotNull Navigator navigator) {
            return false;
        }

        public static void startImagePicker(@NotNull Navigator navigator, @NotNull ValueCallback<?> valueCallback) {
        }

        public static boolean tagInScreensOrPendingScreens(@NotNull Navigator navigator, String str) {
            return false;
        }

        public static void updateNavigationElements(@NotNull Navigator navigator, @NotNull Fragment fragment, OnCompletedListener onCompletedListener) {
        }
    }

    public enum DialogPriority {
        NONE,
        REGULAR,
        ELEVATED,
        HIGH,
        TOP
    }

    public interface OnCompletedListener {
        void onCompleted(@NotNull ActionResult actionResult);
    }

    public interface OnPresentationChangeListener {
        void onPresentationChange(@NotNull PresentationChange presentationChange);
    }

    public static final class PresentationChange {
        private final String screenName;
        @NotNull
        private final String screenTag;
        @NotNull
        private final PresentationChangeType type;

        public PresentationChange(@NotNull PresentationChangeType presentationChangeType, @NotNull String str, String str2) {
            this.type = presentationChangeType;
            this.screenTag = str;
            this.screenName = str2;
        }

        public static /* synthetic */ PresentationChange copy$default(PresentationChange presentationChange, PresentationChangeType presentationChangeType, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                presentationChangeType = presentationChange.type;
            }
            if ((i10 & 2) != 0) {
                str = presentationChange.screenTag;
            }
            if ((i10 & 4) != 0) {
                str2 = presentationChange.screenName;
            }
            return presentationChange.copy(presentationChangeType, str, str2);
        }

        @NotNull
        public final PresentationChangeType component1() {
            return this.type;
        }

        @NotNull
        public final String component2() {
            return this.screenTag;
        }

        public final String component3() {
            return this.screenName;
        }

        @NotNull
        public final PresentationChange copy(@NotNull PresentationChangeType presentationChangeType, @NotNull String str, String str2) {
            return new PresentationChange(presentationChangeType, str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PresentationChange)) {
                return false;
            }
            PresentationChange presentationChange = (PresentationChange) obj;
            return this.type == presentationChange.type && Intrinsics.a(this.screenTag, presentationChange.screenTag) && Intrinsics.a(this.screenName, presentationChange.screenName);
        }

        public final String getScreenName() {
            return this.screenName;
        }

        @NotNull
        public final String getScreenTag() {
            return this.screenTag;
        }

        @NotNull
        public final PresentationChangeType getType() {
            return this.type;
        }

        public int hashCode() {
            int hashCode = ((this.type.hashCode() * 31) + this.screenTag.hashCode()) * 31;
            String str = this.screenName;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            PresentationChangeType presentationChangeType = this.type;
            String str = this.screenTag;
            String str2 = this.screenName;
            return "PresentationChange(type=" + presentationChangeType + ", screenTag=" + str + ", screenName=" + str2 + ")";
        }
    }

    public enum PresentationChangeType {
        PRESENT,
        DISMISS
    }

    public static abstract class TaskActivityRunnable implements Runnable {
        @NotNull
        private WeakReference<Activity> activityWeakRef = new WeakReference<>((Object) null);

        public final Activity getActivity() {
            return this.activityWeakRef.get();
        }

        @NotNull
        public final WeakReference<Activity> getActivityWeakRef() {
            return this.activityWeakRef;
        }

        public final void setActivity(Activity activity) {
            this.activityWeakRef = new WeakReference<>(activity);
        }

        public final void setActivityWeakRef(@NotNull WeakReference<Activity> weakReference) {
            this.activityWeakRef = weakReference;
        }
    }

    public interface UserInteractionListener {
        void onUserInteraction();
    }

    void addOnPresentationChangeListener(@NotNull OnPresentationChangeListener onPresentationChangeListener);

    void addPendingScreenChangeRequest(@NotNull PresentationChange presentationChange);

    void addUnmanagedScreenTag(@NotNull String str);

    void checkOperationDone(@NotNull BaseActivityImpl baseActivityImpl, boolean z10);

    void clearLastActivity(@NotNull String str);

    void closeDrawer(@NotNull Fragment fragment, OnCompletedListener onCompletedListener);

    NavigatorScreenDescription currentScreen();

    void destroy();

    void disablePauseNavigatorOnLockScreen();

    void dismiss(Fragment fragment, @NotNull AnimationType animationType, OnCompletedListener onCompletedListener);

    void dismiss(Fragment fragment, @NotNull AnimationType animationType, boolean z10, OnCompletedListener onCompletedListener);

    void dismiss(@NotNull String str, @NotNull AnimationType animationType, OnCompletedListener onCompletedListener);

    void dismiss(@NotNull String str, @NotNull AnimationType animationType, boolean z10, OnCompletedListener onCompletedListener);

    void dismissCascade(@NotNull Fragment fragment, @NotNull AnimationType animationType, OnCompletedListener onCompletedListener);

    void dismissFloatingView(@NotNull FloatingViewFactory floatingViewFactory, OnCompletedListener onCompletedListener);

    void dismissLastActivity(@NotNull String str);

    void dismissPrevious();

    void finishedScreenRequest(@NotNull String str, @NotNull BaseActivityImpl baseActivityImpl);

    String getActivityCurrentScreenTag(@NotNull String str);

    AlertDialogBuilderFactory getAlertDialogBuilderFactory();

    Fragment getContentForDrawerMenu(Fragment fragment);

    NavigatorScreenNode getCurrentScreen();

    int getDefaultHandleRequestTimeout();

    boolean getEnableTopPaddingHandling();

    NavigatorUtils.ScreenData getFirstScreenForActivity(@NotNull String str, int i10);

    @NotNull
    Set<FloatingViewFactory> getFloatingViewFactories();

    @NotNull
    HashMap<FloatingViewFactory, View> getFloatingViewsMap();

    Fragment getFragmentByTag(String str);

    Object getFragmentData(@NotNull Fragment fragment);

    Object getFragmentData(String str);

    Fragment getFragmentInFocus();

    String getFragmentTagFromPendingRequests(@NotNull Fragment fragment);

    Integer getListOfPushedScreensForTag(@NotNull String str, @NotNull String str2, @NotNull ArrayList<String> arrayList);

    @NotNull
    UUID getNavigatorId();

    @NotNull
    NavigatorScreenDescription getRootScreen();

    NavigatorScreenNode getScreenNodeWithTag(String str);

    NavigatorUtils.ScreenData getVisibleSecondaryScreenForActivityContainer(@NotNull String str, int i10);

    @NotNull
    NavigatorUtils.ScreenData getWorkingScreenData();

    void handleImagePickerResult(@NotNull Intent intent);

    void handleUserInteraction();

    boolean isCurrentNodeActivityId(@NotNull String str);

    boolean isDialogContent(Fragment fragment);

    boolean isRootNavigatorNode(@NotNull NavigatorScreenNode navigatorScreenNode);

    void openDrawer(@NotNull Fragment fragment, @NotNull FragmentDelegate.DrawerType drawerType, OnCompletedListener onCompletedListener);

    String present(@NotNull PresentationRequest presentationRequest);

    void presentDialog(@NotNull Fragment fragment, Class<? extends DialogActivity> cls, Fragment fragment2, @NotNull DialogPriority dialogPriority, @NotNull AnimationType animationType, OnCompletedListener onCompletedListener);

    void presentFloatingView(@NotNull FloatingViewFactory floatingViewFactory, OnCompletedListener onCompletedListener);

    void presentModal(@NotNull Fragment fragment, Class<? extends ModalActivity> cls, @NotNull AnimationType animationType, OnCompletedListener onCompletedListener);

    void presentOverlay(@NotNull Fragment fragment, Class<? extends OverlayActivity> cls, @NotNull AnimationType animationType, boolean z10, OnCompletedListener onCompletedListener);

    void presentPrimary(@NotNull Fragment fragment, Class<? extends BaseActivity> cls, boolean z10, @NotNull AnimationType animationType, OnCompletedListener onCompletedListener);

    void presentSecondary(@NotNull Fragment fragment, @NotNull Fragment fragment2, @NotNull AnimationType animationType, OnCompletedListener onCompletedListener);

    void presentTopLevel(@NotNull Fragment fragment, Class<? extends BaseActivity> cls, boolean z10, @NotNull AnimationType animationType, OnCompletedListener onCompletedListener);

    void removeAllScreenForActivity(@NotNull String str);

    void removeOnPresentationChangeListener(@NotNull OnPresentationChangeListener onPresentationChangeListener);

    void removeUnmanagedScreenTag(@NotNull String str);

    void reportExceptionAndRestart(String str, Throwable th2);

    void reportFragmentFocusChanged(Fragment fragment, boolean z10);

    void reportFragmentRemoved(String str, boolean z10);

    void resetTo(@NotNull String str, OnCompletedListener onCompletedListener);

    void scheduleTask(@NotNull Runnable runnable, OnCompletedListener onCompletedListener);

    void setAlertDialogBuilderFactory(AlertDialogBuilderFactory alertDialogBuilderFactory);

    void setDeviceLocked(boolean z10);

    void setEnableTopPaddingHandling(boolean z10);

    void setFragmentData(@NotNull Fragment fragment, @NotNull Object obj);

    void setUserInteractionListener(UserInteractionListener userInteractionListener);

    boolean showingTopMostScreen();

    void startImagePicker(@NotNull ValueCallback<?> valueCallback);

    boolean tagInScreensOrPendingScreens(String str);

    void updateNavigationElements(@NotNull Fragment fragment, OnCompletedListener onCompletedListener);

    public static final class PresentationRequest {
        private final Class<? extends BaseActivityImpl> activityClass;
        @NotNull
        private final AnimationType animation;
        private boolean dismissAll;
        @NotNull
        private final Fragment fragment;
        private final OnCompletedListener onCompletedListener;
        private Fragment parentFragment;
        private String parentFragmentTag;
        @NotNull
        private DialogPriority priority;
        private final Object screenObject;
        @NotNull
        private final ScreenType screenType;

        public PresentationRequest(@NotNull ScreenType screenType2, @NotNull Fragment fragment2) {
            this(screenType2, fragment2, (AnimationType) null, (OnCompletedListener) null, (Class) null, (Object) null, 60, (DefaultConstructorMarker) null);
        }

        public PresentationRequest(@NotNull ScreenType screenType2, @NotNull Fragment fragment2, @NotNull AnimationType animationType) {
            this(screenType2, fragment2, animationType, (OnCompletedListener) null, (Class) null, (Object) null, 56, (DefaultConstructorMarker) null);
        }

        public PresentationRequest(@NotNull ScreenType screenType2, @NotNull Fragment fragment2, @NotNull AnimationType animationType, OnCompletedListener onCompletedListener2) {
            this(screenType2, fragment2, animationType, onCompletedListener2, (Class) null, (Object) null, 48, (DefaultConstructorMarker) null);
        }

        public PresentationRequest(@NotNull ScreenType screenType2, @NotNull Fragment fragment2, @NotNull AnimationType animationType, OnCompletedListener onCompletedListener2, Class<? extends BaseActivityImpl> cls) {
            this(screenType2, fragment2, animationType, onCompletedListener2, cls, (Object) null, 32, (DefaultConstructorMarker) null);
        }

        public PresentationRequest(@NotNull ScreenType screenType2, @NotNull Fragment fragment2, @NotNull AnimationType animationType, OnCompletedListener onCompletedListener2, Class<? extends BaseActivityImpl> cls, Object obj) {
            this.screenType = screenType2;
            this.fragment = fragment2;
            this.animation = animationType;
            this.onCompletedListener = onCompletedListener2;
            this.activityClass = cls;
            this.screenObject = obj;
            this.priority = DialogPriority.NONE;
        }

        public final Class<? extends BaseActivityImpl> getActivityClass() {
            return this.activityClass;
        }

        @NotNull
        public final AnimationType getAnimation() {
            return this.animation;
        }

        public final boolean getDismissAll() {
            return this.dismissAll;
        }

        @NotNull
        public final Fragment getFragment() {
            return this.fragment;
        }

        public final OnCompletedListener getOnCompletedListener() {
            return this.onCompletedListener;
        }

        public final Fragment getParentFragment() {
            return this.parentFragment;
        }

        public final String getParentFragmentTag() {
            return this.parentFragmentTag;
        }

        @NotNull
        public final DialogPriority getPriority() {
            return this.priority;
        }

        public final Object getScreenObject() {
            return this.screenObject;
        }

        @NotNull
        public final ScreenType getScreenType() {
            return this.screenType;
        }

        public final void setDismissAll(boolean z10) {
            this.dismissAll = z10;
        }

        public final void setParentFragment(Fragment fragment2) {
            this.parentFragment = fragment2;
        }

        public final void setParentFragmentTag(String str) {
            this.parentFragmentTag = str;
        }

        public final void setPriority(@NotNull DialogPriority dialogPriority) {
            this.priority = dialogPriority;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ PresentationRequest(ScreenType screenType2, Fragment fragment2, AnimationType animationType, OnCompletedListener onCompletedListener2, Class cls, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(screenType2, fragment2, (i10 & 4) != 0 ? AnimationType.DEFAULT : animationType, (i10 & 8) != 0 ? null : onCompletedListener2, (i10 & 16) != 0 ? null : cls, (i10 & 32) != 0 ? null : obj);
        }
    }
}
