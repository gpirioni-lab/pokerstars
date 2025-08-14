package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.o;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.d;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.b;
import androidx.core.app.f1;
import androidx.core.app.g1;
import androidx.core.app.i1;
import androidx.core.app.q1;
import androidx.core.app.r;
import androidx.core.content.j;
import androidx.core.content.k;
import androidx.core.view.a0;
import androidx.core.view.i;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public class s extends ComponentActivity implements b.e, b.g {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final x mFragmentLifecycleRegistry = new x(this);
    final v mFragments = v.b(new a());
    boolean mResumed;
    boolean mStopped = true;

    class a extends x<s> implements j, k, f1, g1, b1, o, d, b3.d, l0, i {
        public a() {
            super(s.this);
        }

        public void a(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
            s.this.onAttachFragment(fragment);
        }

        public void addMenuProvider(@NonNull a0 a0Var) {
            s.this.addMenuProvider(a0Var);
        }

        public void addOnConfigurationChangedListener(@NonNull androidx.core.util.a<Configuration> aVar) {
            s.this.addOnConfigurationChangedListener(aVar);
        }

        public void addOnMultiWindowModeChangedListener(@NonNull androidx.core.util.a<r> aVar) {
            s.this.addOnMultiWindowModeChangedListener(aVar);
        }

        public void addOnPictureInPictureModeChangedListener(@NonNull androidx.core.util.a<i1> aVar) {
            s.this.addOnPictureInPictureModeChangedListener(aVar);
        }

        public void addOnTrimMemoryListener(@NonNull androidx.core.util.a<Integer> aVar) {
            s.this.addOnTrimMemoryListener(aVar);
        }

        @Nullable
        public View c(int i10) {
            return s.this.findViewById(i10);
        }

        public boolean d() {
            Window window = s.this.getWindow();
            if (window == null || window.peekDecorView() == null) {
                return false;
            }
            return true;
        }

        @NonNull
        public ActivityResultRegistry getActivityResultRegistry() {
            return s.this.getActivityResultRegistry();
        }

        @NonNull
        public m getLifecycle() {
            return s.this.mFragmentLifecycleRegistry;
        }

        @NonNull
        public OnBackPressedDispatcher getOnBackPressedDispatcher() {
            return s.this.getOnBackPressedDispatcher();
        }

        @NonNull
        public androidx.savedstate.a getSavedStateRegistry() {
            return s.this.getSavedStateRegistry();
        }

        @NonNull
        public a1 getViewModelStore() {
            return s.this.getViewModelStore();
        }

        public void h(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
            s.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @NonNull
        public LayoutInflater j() {
            return s.this.getLayoutInflater().cloneInContext(s.this);
        }

        public boolean l(@NonNull String str) {
            return b.j(s.this, str);
        }

        public void o() {
            p();
        }

        public void p() {
            s.this.invalidateMenu();
        }

        /* renamed from: q */
        public s i() {
            return s.this;
        }

        public void removeMenuProvider(@NonNull a0 a0Var) {
            s.this.removeMenuProvider(a0Var);
        }

        public void removeOnConfigurationChangedListener(@NonNull androidx.core.util.a<Configuration> aVar) {
            s.this.removeOnConfigurationChangedListener(aVar);
        }

        public void removeOnMultiWindowModeChangedListener(@NonNull androidx.core.util.a<r> aVar) {
            s.this.removeOnMultiWindowModeChangedListener(aVar);
        }

        public void removeOnPictureInPictureModeChangedListener(@NonNull androidx.core.util.a<i1> aVar) {
            s.this.removeOnPictureInPictureModeChangedListener(aVar);
        }

        public void removeOnTrimMemoryListener(@NonNull androidx.core.util.a<Integer> aVar) {
            s.this.removeOnTrimMemoryListener(aVar);
        }
    }

    public s() {
        init();
    }

    private void init() {
        getSavedStateRegistry().h(LIFECYCLE_TAG, new o(this));
        addOnConfigurationChangedListener(new p(this));
        addOnNewIntentListener(new q(this));
        addOnContextAvailableListener(new r(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Bundle lambda$init$0() {
        markFragmentsCreated();
        this.mFragmentLifecycleRegistry.i(m.a.ON_STOP);
        return new Bundle();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$init$1(Configuration configuration) {
        this.mFragments.m();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$init$2(Intent intent) {
        this.mFragments.m();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$init$3(Context context) {
        this.mFragments.a((Fragment) null);
    }

    private static boolean markState(FragmentManager fragmentManager, m.b bVar) {
        boolean z10 = false;
        for (Fragment next : fragmentManager.A0()) {
            if (next != null) {
                if (next.getHost() != null) {
                    z10 |= markState(next.getChildFragmentManager(), bVar);
                }
                w0 w0Var = next.mViewLifecycleOwner;
                if (w0Var != null && w0Var.getLifecycle().b().isAtLeast(m.b.STARTED)) {
                    next.mViewLifecycleOwner.f(bVar);
                    z10 = true;
                }
                if (next.mLifecycleRegistry.b().isAtLeast(m.b.STARTED)) {
                    next.mLifecycleRegistry.o(bVar);
                    z10 = true;
                }
            }
        }
        return z10;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final View dispatchFragmentsOnCreateView(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return this.mFragments.n(view, str, context, attributeSet);
    }

    public void dump(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                androidx.loader.app.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
            }
            this.mFragments.l().a0(str, fileDescriptor, printWriter, strArr);
        }
    }

    @NonNull
    public FragmentManager getSupportFragmentManager() {
        return this.mFragments.l();
    }

    @NonNull
    @Deprecated
    public androidx.loader.app.a getSupportLoaderManager() {
        return androidx.loader.app.a.b(this);
    }

    /* access modifiers changed from: package-private */
    public void markFragmentsCreated() {
        do {
        } while (markState(getSupportFragmentManager(), m.b.CREATED));
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        this.mFragments.m();
        super.onActivityResult(i10, i11, intent);
    }

    @Deprecated
    public void onAttachFragment(@NonNull Fragment fragment) {
    }

    /* access modifiers changed from: protected */
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.i(m.a.ON_CREATE);
        this.mFragments.e();
    }

    @Nullable
    public View onCreateView(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.f();
        this.mFragmentLifecycleRegistry.i(m.a.ON_DESTROY);
    }

    public boolean onMenuItemSelected(int i10, @NonNull MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 6) {
            return this.mFragments.d(menuItem);
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.g();
        this.mFragmentLifecycleRegistry.i(m.a.ON_PAUSE);
    }

    /* access modifiers changed from: protected */
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    public void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        this.mFragments.m();
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        this.mFragments.m();
        super.onResume();
        this.mResumed = true;
        this.mFragments.k();
    }

    /* access modifiers changed from: protected */
    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.i(m.a.ON_RESUME);
        this.mFragments.h();
    }

    /* access modifiers changed from: protected */
    public void onStart() {
        this.mFragments.m();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.c();
        }
        this.mFragments.k();
        this.mFragmentLifecycleRegistry.i(m.a.ON_START);
        this.mFragments.i();
    }

    public void onStateNotSaved() {
        this.mFragments.m();
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.j();
        this.mFragmentLifecycleRegistry.i(m.a.ON_STOP);
    }

    public void setEnterSharedElementCallback(@Nullable q1 q1Var) {
        b.h(this, q1Var);
    }

    public void setExitSharedElementCallback(@Nullable q1 q1Var) {
        b.i(this, q1Var);
    }

    public void startActivityFromFragment(@NonNull Fragment fragment, @NonNull Intent intent, int i10) {
        startActivityFromFragment(fragment, intent, i10, (Bundle) null);
    }

    @Deprecated
    public void startIntentSenderFromFragment(@NonNull Fragment fragment, @NonNull IntentSender intentSender, int i10, @Nullable Intent intent, int i11, int i12, int i13, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
        if (i10 == -1) {
            b.l(this, intentSender, i10, intent, i11, i12, i13, bundle);
        } else {
            fragment.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        b.c(this);
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateMenu();
    }

    public void supportPostponeEnterTransition() {
        b.e(this);
    }

    public void supportStartPostponedEnterTransition() {
        b.m(this);
    }

    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i10) {
    }

    public void startActivityFromFragment(@NonNull Fragment fragment, @NonNull Intent intent, int i10, @Nullable Bundle bundle) {
        if (i10 == -1) {
            b.k(this, intent, -1, bundle);
        } else {
            fragment.startActivityForResult(intent, i10, bundle);
        }
    }

    @Nullable
    public View onCreateView(@NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView((View) null, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    public s(int i10) {
        super(i10);
        init();
    }
}
