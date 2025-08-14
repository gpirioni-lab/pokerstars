package com.onetrust.otpublishers.headless.UI.Helper;

import androidx.lifecycle.f;
import androidx.lifecycle.g;
import androidx.lifecycle.v;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/onetrust/otpublishers/headless/UI/Helper/FragmentViewBindingDelegate$1$viewLifecycleOwnerLiveDataObserver$1$1", "Landroidx/lifecycle/g;", "Landroidx/lifecycle/v;", "owner", "", "onDestroy", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
public final class FragmentViewBindingDelegate$1$viewLifecycleOwnerLiveDataObserver$1$1 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentViewBindingDelegate<T> f21434a;

    public FragmentViewBindingDelegate$1$viewLifecycleOwnerLiveDataObserver$1$1(FragmentViewBindingDelegate<T> fragmentViewBindingDelegate) {
        this.f21434a = fragmentViewBindingDelegate;
    }

    public /* synthetic */ void onCreate(v vVar) {
        f.a(this, vVar);
    }

    public void onDestroy(@NotNull v vVar) {
        this.f21434a.f21431c = null;
    }

    public /* synthetic */ void onPause(v vVar) {
        f.c(this, vVar);
    }

    public /* synthetic */ void onResume(v vVar) {
        f.d(this, vVar);
    }

    public /* synthetic */ void onStart(v vVar) {
        f.e(this, vVar);
    }

    public /* synthetic */ void onStop(v vVar) {
        f.f(this, vVar);
    }
}
