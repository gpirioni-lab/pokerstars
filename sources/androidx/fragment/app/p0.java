package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.n0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.SpecialEffectsController;
import androidx.lifecycle.b1;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.urbanairship.util.PlatformUtils;
import k2.d;

class p0 {

    /* renamed from: a  reason: collision with root package name */
    private final b0 f5744a;

    /* renamed from: b  reason: collision with root package name */
    private final r0 f5745b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final Fragment f5746c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5747d = false;

    /* renamed from: e  reason: collision with root package name */
    private int f5748e = -1;

    class a implements View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f5749a;

        a(View view) {
            this.f5749a = view;
        }

        public void onViewAttachedToWindow(View view) {
            this.f5749a.removeOnAttachStateChangeListener(this);
            n0.s0(this.f5749a);
        }

        public void onViewDetachedFromWindow(View view) {
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f5751a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                androidx.lifecycle.m$b[] r0 = androidx.lifecycle.m.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f5751a = r0
                androidx.lifecycle.m$b r1 = androidx.lifecycle.m.b.RESUMED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f5751a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.lifecycle.m$b r1 = androidx.lifecycle.m.b.STARTED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f5751a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.lifecycle.m$b r1 = androidx.lifecycle.m.b.CREATED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f5751a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.lifecycle.m$b r1 = androidx.lifecycle.m.b.INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.p0.b.<clinit>():void");
        }
    }

    p0(@NonNull b0 b0Var, @NonNull r0 r0Var, @NonNull Fragment fragment) {
        this.f5744a = b0Var;
        this.f5745b = r0Var;
        this.f5746c = fragment;
    }

    private boolean l(@NonNull View view) {
        if (view == this.f5746c.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f5746c.mView) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void a() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f5746c);
        }
        Bundle bundle = null;
        Bundle bundle2 = this.f5746c.mSavedFragmentState;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        }
        this.f5746c.performActivityCreated(bundle);
        this.f5744a.a(this.f5746c, bundle, false);
    }

    /* access modifiers changed from: package-private */
    public void b() {
        Fragment q02 = FragmentManager.q0(this.f5746c.mContainer);
        Fragment parentFragment = this.f5746c.getParentFragment();
        if (q02 != null && !q02.equals(parentFragment)) {
            Fragment fragment = this.f5746c;
            d.q(fragment, q02, fragment.mContainerId);
        }
        int j10 = this.f5745b.j(this.f5746c);
        Fragment fragment2 = this.f5746c;
        fragment2.mContainer.addView(fragment2.mView, j10);
    }

    /* access modifiers changed from: package-private */
    public void c() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f5746c);
        }
        Fragment fragment = this.f5746c;
        Fragment fragment2 = fragment.mTarget;
        p0 p0Var = null;
        if (fragment2 != null) {
            p0 n10 = this.f5745b.n(fragment2.mWho);
            if (n10 != null) {
                Fragment fragment3 = this.f5746c;
                fragment3.mTargetWho = fragment3.mTarget.mWho;
                fragment3.mTarget = null;
                p0Var = n10;
            } else {
                throw new IllegalStateException("Fragment " + this.f5746c + " declared target fragment " + this.f5746c.mTarget + " that does not belong to this FragmentManager!");
            }
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (p0Var = this.f5745b.n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f5746c + " declared target fragment " + this.f5746c.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (p0Var != null) {
            p0Var.m();
        }
        Fragment fragment4 = this.f5746c;
        fragment4.mHost = fragment4.mFragmentManager.B0();
        Fragment fragment5 = this.f5746c;
        fragment5.mParentFragment = fragment5.mFragmentManager.E0();
        this.f5744a.g(this.f5746c, false);
        this.f5746c.performAttach();
        this.f5744a.b(this.f5746c, false);
    }

    /* access modifiers changed from: package-private */
    public int d() {
        Fragment fragment = this.f5746c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int i10 = this.f5748e;
        int i11 = b.f5751a[fragment.mMaxState.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                i10 = Math.min(i10, 5);
            } else if (i11 == 3) {
                i10 = Math.min(i10, 1);
            } else if (i11 != 4) {
                i10 = Math.min(i10, -1);
            } else {
                i10 = Math.min(i10, 0);
            }
        }
        Fragment fragment2 = this.f5746c;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                i10 = Math.max(this.f5748e, 2);
                View view = this.f5746c.mView;
                if (view != null && view.getParent() == null) {
                    i10 = Math.min(i10, 2);
                }
            } else {
                i10 = this.f5748e < 4 ? Math.min(i10, fragment2.mState) : Math.min(i10, 1);
            }
        }
        if (!this.f5746c.mAdded) {
            i10 = Math.min(i10, 1);
        }
        SpecialEffectsController.Operation.a aVar = null;
        Fragment fragment3 = this.f5746c;
        ViewGroup viewGroup = fragment3.mContainer;
        if (viewGroup != null) {
            aVar = SpecialEffectsController.r(viewGroup, fragment3.getParentFragmentManager()).p(this);
        }
        if (aVar == SpecialEffectsController.Operation.a.ADDING) {
            i10 = Math.min(i10, 6);
        } else if (aVar == SpecialEffectsController.Operation.a.REMOVING) {
            i10 = Math.max(i10, 3);
        } else {
            Fragment fragment4 = this.f5746c;
            if (fragment4.mRemoving) {
                if (fragment4.isInBackStack()) {
                    i10 = Math.min(i10, 1);
                } else {
                    i10 = Math.min(i10, -1);
                }
            }
        }
        Fragment fragment5 = this.f5746c;
        if (fragment5.mDeferStart && fragment5.mState < 5) {
            i10 = Math.min(i10, 4);
        }
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i10 + " for " + this.f5746c);
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public void e() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f5746c);
        }
        Bundle bundle = null;
        Bundle bundle2 = this.f5746c.mSavedFragmentState;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        }
        Fragment fragment = this.f5746c;
        if (!fragment.mIsCreated) {
            this.f5744a.h(fragment, bundle, false);
            this.f5746c.performCreate(bundle);
            this.f5744a.c(this.f5746c, bundle, false);
            return;
        }
        fragment.mState = 1;
        fragment.restoreChildFragmentState();
    }

    /* access modifiers changed from: package-private */
    public void f() {
        Bundle bundle;
        String str;
        if (!this.f5746c.mFromLayout) {
            if (FragmentManager.O0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f5746c);
            }
            Bundle bundle2 = this.f5746c.mSavedFragmentState;
            ViewGroup viewGroup = null;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            LayoutInflater performGetLayoutInflater = this.f5746c.performGetLayoutInflater(bundle);
            Fragment fragment = this.f5746c;
            ViewGroup viewGroup2 = fragment.mContainer;
            if (viewGroup2 != null) {
                viewGroup = viewGroup2;
            } else {
                int i10 = fragment.mContainerId;
                if (i10 != 0) {
                    if (i10 != -1) {
                        viewGroup = (ViewGroup) fragment.mFragmentManager.w0().c(this.f5746c.mContainerId);
                        if (viewGroup == null) {
                            Fragment fragment2 = this.f5746c;
                            if (!fragment2.mRestored) {
                                try {
                                    str = fragment2.getResources().getResourceName(this.f5746c.mContainerId);
                                } catch (Resources.NotFoundException unused) {
                                    str = PlatformUtils.UNKNOWN;
                                }
                                throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f5746c.mContainerId) + " (" + str + ") for fragment " + this.f5746c);
                            }
                        } else if (!(viewGroup instanceof FragmentContainerView)) {
                            d.p(this.f5746c, viewGroup);
                        }
                    } else {
                        throw new IllegalArgumentException("Cannot create fragment " + this.f5746c + " for a container view with no id");
                    }
                }
            }
            Fragment fragment3 = this.f5746c;
            fragment3.mContainer = viewGroup;
            fragment3.performCreateView(performGetLayoutInflater, viewGroup, bundle);
            if (this.f5746c.mView != null) {
                if (FragmentManager.O0(3)) {
                    Log.d("FragmentManager", "moveto VIEW_CREATED: " + this.f5746c);
                }
                this.f5746c.mView.setSaveFromParentEnabled(false);
                Fragment fragment4 = this.f5746c;
                fragment4.mView.setTag(j2.b.f11743a, fragment4);
                if (viewGroup != null) {
                    b();
                }
                Fragment fragment5 = this.f5746c;
                if (fragment5.mHidden) {
                    fragment5.mView.setVisibility(8);
                }
                if (n0.Y(this.f5746c.mView)) {
                    n0.s0(this.f5746c.mView);
                } else {
                    View view = this.f5746c.mView;
                    view.addOnAttachStateChangeListener(new a(view));
                }
                this.f5746c.performViewCreated();
                b0 b0Var = this.f5744a;
                Fragment fragment6 = this.f5746c;
                b0Var.m(fragment6, fragment6.mView, bundle, false);
                int visibility = this.f5746c.mView.getVisibility();
                this.f5746c.setPostOnViewCreatedAlpha(this.f5746c.mView.getAlpha());
                Fragment fragment7 = this.f5746c;
                if (fragment7.mContainer != null && visibility == 0) {
                    View findFocus = fragment7.mView.findFocus();
                    if (findFocus != null) {
                        this.f5746c.setFocusedView(findFocus);
                        if (FragmentManager.O0(2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + this.f5746c);
                        }
                    }
                    this.f5746c.mView.setAlpha(0.0f);
                }
            }
            this.f5746c.mState = 2;
        }
    }

    /* access modifiers changed from: package-private */
    public void g() {
        boolean z10;
        boolean z11;
        Fragment f10;
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f5746c);
        }
        Fragment fragment = this.f5746c;
        boolean z12 = true;
        if (!fragment.mRemoving || fragment.isInBackStack()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            Fragment fragment2 = this.f5746c;
            if (!fragment2.mBeingSaved) {
                this.f5745b.B(fragment2.mWho, (Bundle) null);
            }
        }
        if (z10 || this.f5745b.p().G(this.f5746c)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            x<?> xVar = this.f5746c.mHost;
            if (xVar instanceof b1) {
                z12 = this.f5745b.p().D();
            } else if (xVar.f() instanceof Activity) {
                z12 = true ^ ((Activity) xVar.f()).isChangingConfigurations();
            }
            if ((z10 && !this.f5746c.mBeingSaved) || z12) {
                this.f5745b.p().b(this.f5746c);
            }
            this.f5746c.performDestroy();
            this.f5744a.d(this.f5746c, false);
            for (p0 next : this.f5745b.k()) {
                if (next != null) {
                    Fragment k10 = next.k();
                    if (this.f5746c.mWho.equals(k10.mTargetWho)) {
                        k10.mTarget = this.f5746c;
                        k10.mTargetWho = null;
                    }
                }
            }
            Fragment fragment3 = this.f5746c;
            String str = fragment3.mTargetWho;
            if (str != null) {
                fragment3.mTarget = this.f5745b.f(str);
            }
            this.f5745b.s(this);
            return;
        }
        String str2 = this.f5746c.mTargetWho;
        if (!(str2 == null || (f10 = this.f5745b.f(str2)) == null || !f10.mRetainInstance)) {
            this.f5746c.mTarget = f10;
        }
        this.f5746c.mState = 0;
    }

    /* access modifiers changed from: package-private */
    public void h() {
        View view;
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f5746c);
        }
        Fragment fragment = this.f5746c;
        ViewGroup viewGroup = fragment.mContainer;
        if (!(viewGroup == null || (view = fragment.mView) == null)) {
            viewGroup.removeView(view);
        }
        this.f5746c.performDestroyView();
        this.f5744a.n(this.f5746c, false);
        Fragment fragment2 = this.f5746c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.setValue(null);
        this.f5746c.mInLayout = false;
    }

    /* access modifiers changed from: package-private */
    public void i() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f5746c);
        }
        this.f5746c.performDetach();
        boolean z10 = false;
        this.f5744a.e(this.f5746c, false);
        Fragment fragment = this.f5746c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if (fragment.mRemoving && !fragment.isInBackStack()) {
            z10 = true;
        }
        if (z10 || this.f5745b.p().G(this.f5746c)) {
            if (FragmentManager.O0(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + this.f5746c);
            }
            this.f5746c.initState();
        }
    }

    /* access modifiers changed from: package-private */
    public void j() {
        Bundle bundle;
        Fragment fragment = this.f5746c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManager.O0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f5746c);
            }
            Bundle bundle2 = this.f5746c.mSavedFragmentState;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            Fragment fragment2 = this.f5746c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(bundle), (ViewGroup) null, bundle);
            View view = this.f5746c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f5746c;
                fragment3.mView.setTag(j2.b.f11743a, fragment3);
                Fragment fragment4 = this.f5746c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.f5746c.performViewCreated();
                b0 b0Var = this.f5744a;
                Fragment fragment5 = this.f5746c;
                b0Var.m(fragment5, fragment5.mView, bundle, false);
                this.f5746c.mState = 2;
            }
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Fragment k() {
        return this.f5746c;
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: package-private */
    public void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (!this.f5747d) {
            try {
                this.f5747d = true;
                boolean z10 = false;
                while (true) {
                    int d10 = d();
                    Fragment fragment = this.f5746c;
                    int i10 = fragment.mState;
                    if (d10 != i10) {
                        if (d10 <= i10) {
                            switch (i10 - 1) {
                                case -1:
                                    i();
                                    break;
                                case 0:
                                    if (fragment.mBeingSaved && this.f5745b.q(fragment.mWho) == null) {
                                        this.f5745b.B(this.f5746c.mWho, r());
                                    }
                                    g();
                                    break;
                                case 1:
                                    h();
                                    this.f5746c.mState = 1;
                                    break;
                                case 2:
                                    fragment.mInLayout = false;
                                    fragment.mState = 2;
                                    break;
                                case 3:
                                    if (FragmentManager.O0(3)) {
                                        Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f5746c);
                                    }
                                    Fragment fragment2 = this.f5746c;
                                    if (fragment2.mBeingSaved) {
                                        this.f5745b.B(fragment2.mWho, r());
                                    } else if (fragment2.mView != null && fragment2.mSavedViewState == null) {
                                        s();
                                    }
                                    Fragment fragment3 = this.f5746c;
                                    if (!(fragment3.mView == null || (viewGroup2 = fragment3.mContainer) == null)) {
                                        SpecialEffectsController.r(viewGroup2, fragment3.getParentFragmentManager()).h(this);
                                    }
                                    this.f5746c.mState = 3;
                                    break;
                                case 4:
                                    v();
                                    break;
                                case 5:
                                    fragment.mState = 5;
                                    break;
                                case 6:
                                    n();
                                    break;
                            }
                        } else {
                            switch (i10 + 1) {
                                case 0:
                                    c();
                                    break;
                                case 1:
                                    e();
                                    break;
                                case 2:
                                    j();
                                    f();
                                    break;
                                case 3:
                                    a();
                                    break;
                                case 4:
                                    if (!(fragment.mView == null || (viewGroup3 = fragment.mContainer) == null)) {
                                        SpecialEffectsController.r(viewGroup3, fragment.getParentFragmentManager()).f(SpecialEffectsController.Operation.b.from(this.f5746c.mView.getVisibility()), this);
                                    }
                                    this.f5746c.mState = 4;
                                    break;
                                case 5:
                                    u();
                                    break;
                                case 6:
                                    fragment.mState = 6;
                                    break;
                                case 7:
                                    p();
                                    break;
                            }
                        }
                        z10 = true;
                    } else {
                        if (!z10 && i10 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.f5746c.mBeingSaved) {
                            if (FragmentManager.O0(3)) {
                                Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f5746c);
                            }
                            this.f5745b.p().b(this.f5746c);
                            this.f5745b.s(this);
                            if (FragmentManager.O0(3)) {
                                Log.d("FragmentManager", "initState called for fragment: " + this.f5746c);
                            }
                            this.f5746c.initState();
                        }
                        Fragment fragment4 = this.f5746c;
                        if (fragment4.mHiddenChanged) {
                            if (!(fragment4.mView == null || (viewGroup = fragment4.mContainer) == null)) {
                                SpecialEffectsController r10 = SpecialEffectsController.r(viewGroup, fragment4.getParentFragmentManager());
                                if (this.f5746c.mHidden) {
                                    r10.g(this);
                                } else {
                                    r10.i(this);
                                }
                            }
                            Fragment fragment5 = this.f5746c;
                            FragmentManager fragmentManager = fragment5.mFragmentManager;
                            if (fragmentManager != null) {
                                fragmentManager.M0(fragment5);
                            }
                            Fragment fragment6 = this.f5746c;
                            fragment6.mHiddenChanged = false;
                            fragment6.onHiddenChanged(fragment6.mHidden);
                            this.f5746c.mChildFragmentManager.M();
                        }
                        this.f5747d = false;
                        return;
                    }
                }
            } catch (Throwable th2) {
                this.f5747d = false;
                throw th2;
            }
        } else if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
        }
    }

    /* access modifiers changed from: package-private */
    public void n() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f5746c);
        }
        this.f5746c.performPause();
        this.f5744a.f(this.f5746c, false);
    }

    /* access modifiers changed from: package-private */
    public void o(@NonNull ClassLoader classLoader) {
        Bundle bundle = this.f5746c.mSavedFragmentState;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (this.f5746c.mSavedFragmentState.getBundle("savedInstanceState") == null) {
                this.f5746c.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
            }
            Fragment fragment = this.f5746c;
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            Fragment fragment2 = this.f5746c;
            fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("viewRegistryState");
            n0 n0Var = (n0) this.f5746c.mSavedFragmentState.getParcelable(RemoteConfigConstants.ResponseFieldKey.STATE);
            if (n0Var != null) {
                Fragment fragment3 = this.f5746c;
                fragment3.mTargetWho = n0Var.f5739l;
                fragment3.mTargetRequestCode = n0Var.f5740m;
                Boolean bool = fragment3.mSavedUserVisibleHint;
                if (bool != null) {
                    fragment3.mUserVisibleHint = bool.booleanValue();
                    this.f5746c.mSavedUserVisibleHint = null;
                } else {
                    fragment3.mUserVisibleHint = n0Var.f5741n;
                }
            }
            Fragment fragment4 = this.f5746c;
            if (!fragment4.mUserVisibleHint) {
                fragment4.mDeferStart = true;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void p() {
        String str;
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f5746c);
        }
        View focusedView = this.f5746c.getFocusedView();
        if (focusedView != null && l(focusedView)) {
            boolean requestFocus = focusedView.requestFocus();
            if (FragmentManager.O0(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("requestFocus: Restoring focused view ");
                sb2.append(focusedView);
                sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                if (requestFocus) {
                    str = "succeeded";
                } else {
                    str = "failed";
                }
                sb2.append(str);
                sb2.append(" on Fragment ");
                sb2.append(this.f5746c);
                sb2.append(" resulting in focused view ");
                sb2.append(this.f5746c.mView.findFocus());
                Log.v("FragmentManager", sb2.toString());
            }
        }
        this.f5746c.setFocusedView((View) null);
        this.f5746c.performResume();
        this.f5744a.i(this.f5746c, false);
        this.f5745b.B(this.f5746c.mWho, (Bundle) null);
        Fragment fragment = this.f5746c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Fragment.n q() {
        if (this.f5746c.mState > -1) {
            return new Fragment.n(r());
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Bundle r() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f5746c;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable(RemoteConfigConstants.ResponseFieldKey.STATE, new n0(this.f5746c));
        if (this.f5746c.mState > -1) {
            Bundle bundle3 = new Bundle();
            this.f5746c.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f5744a.j(this.f5746c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f5746c.mSavedStateRegistryController.e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle x12 = this.f5746c.mChildFragmentManager.W0();
            if (!x12.isEmpty()) {
                bundle2.putBundle("childFragmentManager", x12);
            }
            if (this.f5746c.mView != null) {
                s();
            }
            SparseArray<Parcelable> sparseArray = this.f5746c.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f5746c.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f5746c.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    /* access modifiers changed from: package-private */
    public void s() {
        if (this.f5746c.mView != null) {
            if (FragmentManager.O0(2)) {
                Log.v("FragmentManager", "Saving view state for fragment " + this.f5746c + " with view " + this.f5746c.mView);
            }
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f5746c.mView.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                this.f5746c.mSavedViewState = sparseArray;
            }
            Bundle bundle = new Bundle();
            this.f5746c.mViewLifecycleOwner.e(bundle);
            if (!bundle.isEmpty()) {
                this.f5746c.mSavedViewRegistryState = bundle;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void t(int i10) {
        this.f5748e = i10;
    }

    /* access modifiers changed from: package-private */
    public void u() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f5746c);
        }
        this.f5746c.performStart();
        this.f5744a.k(this.f5746c, false);
    }

    /* access modifiers changed from: package-private */
    public void v() {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f5746c);
        }
        this.f5746c.performStop();
        this.f5744a.l(this.f5746c, false);
    }

    p0(@NonNull b0 b0Var, @NonNull r0 r0Var, @NonNull ClassLoader classLoader, @NonNull w wVar, @NonNull Bundle bundle) {
        this.f5744a = b0Var;
        this.f5745b = r0Var;
        Fragment a10 = ((n0) bundle.getParcelable(RemoteConfigConstants.ResponseFieldKey.STATE)).a(wVar, classLoader);
        this.f5746c = a10;
        a10.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a10.setArguments(bundle2);
        if (FragmentManager.O0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a10);
        }
    }

    p0(@NonNull b0 b0Var, @NonNull r0 r0Var, @NonNull Fragment fragment, @NonNull Bundle bundle) {
        this.f5744a = b0Var;
        this.f5745b = r0Var;
        this.f5746c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle("arguments");
    }
}
