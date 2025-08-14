package com.onetrust.otpublishers.headless.UI.Helper;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.e0;
import androidx.lifecycle.f;
import androidx.lifecycle.g;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import fl.c;
import j3.a;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u0016\u0010\u0017J$\u0010\b\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00028\u00000\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/Helper/FragmentViewBindingDelegate;", "Lj3/a;", "T", "Lfl/c;", "Landroidx/fragment/app/Fragment;", "thisRef", "Lkotlin/reflect/l;", "property", "getValue", "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/l;)Lj3/a;", "binding", "Lj3/a;", "fragment", "Landroidx/fragment/app/Fragment;", "getFragment", "()Landroidx/fragment/app/Fragment;", "Lkotlin/Function1;", "Landroid/view/View;", "viewBindingFactory", "Lkotlin/jvm/functions/Function1;", "getViewBindingFactory", "()Lkotlin/jvm/functions/Function1;", "<init>", "(Landroidx/fragment/app/Fragment;Lkotlin/jvm/functions/Function1;)V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0})
public final class FragmentViewBindingDelegate<T extends a> implements c<Fragment, T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Fragment f21429a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Function1<View, T> f21430b;

    /* renamed from: c  reason: collision with root package name */
    public T f21431c;

    public FragmentViewBindingDelegate(@NotNull Fragment fragment, @NotNull Function1<? super View, ? extends T> function1) {
        this.f21429a = fragment;
        this.f21430b = function1;
        fragment.getLifecycle().a(new g(this) {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public final e0<v> f21432a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ FragmentViewBindingDelegate<T> f21433b;

            {
                this.f21433b = r2;
                this.f21432a = new gd.a(r2);
            }

            public static final void a(FragmentViewBindingDelegate fragmentViewBindingDelegate, v vVar) {
                if (vVar != null) {
                    vVar.getLifecycle().a(new FragmentViewBindingDelegate$1$viewLifecycleOwnerLiveDataObserver$1$1(fragmentViewBindingDelegate));
                }
            }

            public void onCreate(@NotNull v vVar) {
                this.f21433b.f21429a.getViewLifecycleOwnerLiveData().observeForever(this.f21432a);
            }

            public void onDestroy(@NotNull v vVar) {
                this.f21433b.f21429a.getViewLifecycleOwnerLiveData().removeObserver(this.f21432a);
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
        });
    }

    @NotNull
    /* renamed from: c */
    public T a(@NotNull Fragment fragment, @NotNull l<?> lVar) {
        T t10 = this.f21431c;
        if (t10 != null) {
            return t10;
        }
        if (this.f21429a.getViewLifecycleOwner().getLifecycle().b().isAtLeast(m.b.INITIALIZED)) {
            T t11 = (a) this.f21430b.invoke(fragment.requireView());
            this.f21431c = t11;
            return t11;
        }
        throw new IllegalStateException("Should not attempt to get bindings when Fragment views are destroyed.");
    }
}
