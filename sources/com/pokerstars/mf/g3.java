package com.pokerstars.mf;

import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.activities.AdaptiveDialogActivity;
import com.pokerstars.mpbba.api.AlertDialogBuilderFactory;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.NavigatorScreenDescription;
import com.pokerstars.mpbba.api.activities.BaseActivity;
import com.pokerstars.mpbba.api.activities.DialogActivity;
import com.pokerstars.mpbba.api.activities.ModalActivity;
import com.pokerstars.mpbba.api.activities.OverlayActivity;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import org.jetbrains.annotations.NotNull;

public final class g3 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final g3 f31177a = new g3();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f31178b;

    public static final class a implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Navigator.OnCompletedListener f31179a;

        a(Navigator.OnCompletedListener onCompletedListener) {
            this.f31179a = onCompletedListener;
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            boolean z10;
            g3 g3Var = g3.f31177a;
            if (actionResult == Navigator.ActionResult.SUCCESS) {
                z10 = true;
            } else {
                z10 = false;
            }
            g3Var.U(z10);
            Navigator.OnCompletedListener onCompletedListener = this.f31179a;
            if (onCompletedListener != null) {
                onCompletedListener.onCompleted(actionResult);
            }
        }
    }

    private g3() {
    }

    public static final void A(@NotNull Fragment fragment, Fragment fragment2, @NotNull Navigator.DialogPriority dialogPriority, @NotNull Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener) {
        PlatformApplicationImpl.navigator().presentDialog(fragment, (Class<? extends DialogActivity>) null, fragment2, dialogPriority, animationType, onCompletedListener);
    }

    public static /* synthetic */ void B(Fragment fragment, Fragment fragment2, Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            onCompletedListener = null;
        }
        z(fragment, fragment2, animationType, onCompletedListener);
    }

    public static /* synthetic */ void C(Fragment fragment, Fragment fragment2, Navigator.DialogPriority dialogPriority, Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            onCompletedListener = null;
        }
        A(fragment, fragment2, dialogPriority, animationType, onCompletedListener);
    }

    public static final void D(@NotNull Fragment fragment, @NotNull Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener) {
        PlatformApplicationImpl.navigator().presentModal(fragment, (Class<? extends ModalActivity>) null, animationType, onCompletedListener);
    }

    public static final void E(@NotNull Fragment fragment, Class<? extends ModalActivity> cls, @NotNull Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener) {
        PlatformApplicationImpl.navigator().presentModal(fragment, cls, animationType, onCompletedListener);
    }

    public static final void F(@NotNull Fragment fragment, @NotNull Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener) {
        G(fragment, animationType, true, onCompletedListener);
    }

    public static final void G(@NotNull Fragment fragment, @NotNull Navigator.AnimationType animationType, boolean z10, Navigator.OnCompletedListener onCompletedListener) {
        PlatformApplicationImpl.navigator().presentOverlay(fragment, (Class<? extends OverlayActivity>) null, animationType, z10, onCompletedListener);
    }

    public static /* synthetic */ void H(Fragment fragment, Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            onCompletedListener = null;
        }
        F(fragment, animationType, onCompletedListener);
    }

    public static final void I(@NotNull Fragment fragment, Class<? extends BaseActivity> cls, boolean z10, @NotNull Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener) {
        PlatformApplicationImpl.navigator().presentPrimary(fragment, cls, z10, animationType, onCompletedListener);
    }

    public static final void J(@NotNull Fragment fragment, @NotNull Fragment fragment2, @NotNull Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener) {
        PlatformApplicationImpl.navigator().presentSecondary(fragment, fragment2, animationType, onCompletedListener);
    }

    public static final void K(@NotNull Fragment fragment, Fragment fragment2, @NotNull Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener) {
        PlatformApplicationImpl.navigator().presentDialog(fragment, (Class<? extends DialogActivity>) null, fragment2, Navigator.DialogPriority.TOP, animationType, onCompletedListener);
    }

    public static final void L(@NotNull Fragment fragment, boolean z10, @NotNull Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener) {
        PlatformApplicationImpl.navigator().presentTopLevel(fragment, (Class<? extends BaseActivity>) null, z10, animationType, new a(onCompletedListener));
    }

    public static final void M(@NotNull String str) {
        PlatformApplicationImpl.navigator().removeUnmanagedScreenTag(str);
    }

    public static final void N(@NotNull String str, Navigator.OnCompletedListener onCompletedListener) {
        PlatformApplicationImpl.navigator().resetTo(str, onCompletedListener);
    }

    public static final void O(@NotNull Runnable runnable) {
        Q(runnable, (Navigator.OnCompletedListener) null, 2, (Object) null);
    }

    public static final void P(@NotNull Runnable runnable, Navigator.OnCompletedListener onCompletedListener) {
        PlatformApplicationImpl.navigator().scheduleTask(runnable, onCompletedListener);
    }

    public static /* synthetic */ void Q(Runnable runnable, Navigator.OnCompletedListener onCompletedListener, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            onCompletedListener = null;
        }
        P(runnable, onCompletedListener);
    }

    public static final void R(@NotNull AlertDialogBuilderFactory alertDialogBuilderFactory) {
        PlatformApplicationImpl.navigator().setAlertDialogBuilderFactory(alertDialogBuilderFactory);
    }

    public static final void S(boolean z10) {
        PlatformApplicationImpl.navigator().setEnableTopPaddingHandling(z10);
    }

    public static final void T(@NotNull Fragment fragment, @NotNull Object obj) {
        PlatformApplicationImpl.navigator().setFragmentData(fragment, obj);
    }

    public static final void V(Navigator.UserInteractionListener userInteractionListener) {
        PlatformApplicationImpl.navigator().setUserInteractionListener(userInteractionListener);
    }

    public static final boolean W(String str) {
        return PlatformApplicationImpl.navigator().tagInScreensOrPendingScreens(str);
    }

    public static final void X(@NotNull Fragment fragment, Navigator.OnCompletedListener onCompletedListener) {
        PlatformApplicationImpl.navigator().updateNavigationElements(fragment, onCompletedListener);
    }

    public static /* synthetic */ void Y(Fragment fragment, Navigator.OnCompletedListener onCompletedListener, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            onCompletedListener = null;
        }
        X(fragment, onCompletedListener);
    }

    public static final void a(@NotNull String str) {
        PlatformApplicationImpl.navigator().addUnmanagedScreenTag(str);
    }

    public static final void b(@NotNull Fragment fragment, Navigator.OnCompletedListener onCompletedListener) {
        PlatformApplicationImpl.navigator().closeDrawer(fragment, onCompletedListener);
    }

    public static final void c() {
        PlatformApplicationImpl.navigator().disablePauseNavigatorOnLockScreen();
    }

    public static final void d(@NotNull Fragment fragment) {
        h(fragment, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
    }

    public static final void e(@NotNull Fragment fragment, @NotNull Navigator.AnimationType animationType) {
        h(fragment, animationType, (Navigator.OnCompletedListener) null, 4, (Object) null);
    }

    public static final void f(@NotNull Fragment fragment, @NotNull Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener) {
        PlatformApplicationImpl.navigator().dismiss(fragment, animationType, onCompletedListener);
    }

    public static final void g(@NotNull String str, @NotNull Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener) {
        PlatformApplicationImpl.navigator().dismiss(str, animationType, onCompletedListener);
    }

    public static /* synthetic */ void h(Fragment fragment, Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            animationType = Navigator.AnimationType.SYMMETRIC;
        }
        if ((i10 & 4) != 0) {
            onCompletedListener = null;
        }
        f(fragment, animationType, onCompletedListener);
    }

    public static /* synthetic */ void i(String str, Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            animationType = Navigator.AnimationType.SYMMETRIC;
        }
        if ((i10 & 4) != 0) {
            onCompletedListener = null;
        }
        g(str, animationType, onCompletedListener);
    }

    public static final void j(@NotNull Fragment fragment) {
        l(fragment, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
    }

    public static final void k(@NotNull Fragment fragment, @NotNull Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener) {
        PlatformApplicationImpl.navigator().dismissCascade(fragment, animationType, onCompletedListener);
    }

    public static /* synthetic */ void l(Fragment fragment, Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            animationType = Navigator.AnimationType.SYMMETRIC;
        }
        if ((i10 & 4) != 0) {
            onCompletedListener = null;
        }
        k(fragment, animationType, onCompletedListener);
    }

    public static final Fragment m() {
        String str;
        NavigatorScreenDescription currentScreen = PlatformApplicationImpl.navigator().currentScreen();
        if (currentScreen != null) {
            str = currentScreen.getScreenTag();
        } else {
            str = null;
        }
        return PlatformApplicationImpl.navigator().getFragmentByTag(str);
    }

    public static final String n() {
        NavigatorScreenDescription currentScreen = PlatformApplicationImpl.navigator().currentScreen();
        if (currentScreen != null) {
            return currentScreen.getScreenName();
        }
        return null;
    }

    public static final String o() {
        NavigatorScreenDescription currentScreen = PlatformApplicationImpl.navigator().currentScreen();
        if (currentScreen != null) {
            return currentScreen.getScreenTag();
        }
        return null;
    }

    public static final Fragment p(String str) {
        return PlatformApplicationImpl.navigator().getFragmentByTag(str);
    }

    public static final Object q(@NotNull Fragment fragment) {
        return PlatformApplicationImpl.navigator().getFragmentData(fragment);
    }

    public static final Fragment r() {
        return PlatformApplicationImpl.navigator().getFragmentInFocus();
    }

    @NotNull
    public static final NavigatorScreenDescription s() {
        return PlatformApplicationImpl.navigator().getRootScreen();
    }

    public static final boolean u(@NotNull Fragment fragment) {
        return PlatformApplicationImpl.navigator().isDialogContent(fragment);
    }

    public static final void v(@NotNull Fragment fragment, @NotNull FragmentDelegate.DrawerType drawerType, Navigator.OnCompletedListener onCompletedListener) {
        PlatformApplicationImpl.navigator().openDrawer(fragment, drawerType, onCompletedListener);
    }

    public static final String w(@NotNull Navigator.PresentationRequest presentationRequest) {
        return PlatformApplicationImpl.navigator().present(presentationRequest);
    }

    public static final void x(@NotNull Fragment fragment, Fragment fragment2, @NotNull Navigator.DialogPriority dialogPriority, @NotNull Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener) {
        PlatformApplicationImpl.navigator().presentDialog(fragment, AdaptiveDialogActivity.class, fragment2, dialogPriority, animationType, onCompletedListener);
    }

    public static /* synthetic */ void y(Fragment fragment, Fragment fragment2, Navigator.DialogPriority dialogPriority, Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            onCompletedListener = null;
        }
        x(fragment, fragment2, dialogPriority, animationType, onCompletedListener);
    }

    public static final void z(@NotNull Fragment fragment, Fragment fragment2, @NotNull Navigator.AnimationType animationType, Navigator.OnCompletedListener onCompletedListener) {
        A(fragment, fragment2, Navigator.DialogPriority.REGULAR, animationType, onCompletedListener);
    }

    public final void U(boolean z10) {
        f31178b = z10;
    }

    public final boolean t() {
        return f31178b;
    }
}
