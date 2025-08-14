package com.sumsub.sns.core.common;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.g;
import androidx.lifecycle.v;
import androidx.lifecycle.w;
import com.sumsub.log.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.c1;
import ln.m0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0019\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J(\u0010\f\u001a\u0004\u0018\u00018\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "Landroid/view/View;", "T", "Landroidx/lifecycle/g;", "Landroidx/lifecycle/v;", "owner", "", "onDestroy", "", "thisRef", "Lkotlin/reflect/l;", "property", "a", "(Ljava/lang/Object;Lkotlin/reflect/l;)Landroid/view/View;", "Landroidx/fragment/app/Fragment;", "Landroidx/fragment/app/Fragment;", "fragment", "", "b", "I", "viewId", "c", "Landroid/view/View;", "view", "<init>", "(Landroidx/fragment/app/Fragment;I)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class LifecycleAwareFindView<T extends View> implements g {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Fragment f33406a;

    /* renamed from: b  reason: collision with root package name */
    private final int f33407b;

    /* renamed from: c  reason: collision with root package name */
    private T f33408c;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H@"}, d2 = {"Landroid/view/View;", "T", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.core.common.LifecycleAwareFindView$getValue$1", f = "LifecycleAwareFindView.kt", l = {}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33409a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ LifecycleAwareFindView<T> f33410b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(LifecycleAwareFindView<T> lifecycleAwareFindView, d<? super a> dVar) {
            super(2, dVar);
            this.f33410b = lifecycleAwareFindView;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f33410b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f33409a == 0) {
                u.b(obj);
                try {
                    if (this.f33410b.f33406a.getView() != null) {
                        this.f33410b.f33406a.getViewLifecycleOwner().getLifecycle().a(this.f33410b);
                    }
                } catch (Throwable th2) {
                    com.sumsub.log.a.f32454a.e(c.a(this.f33410b), "Error adding lifecycle observer", th2);
                }
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public LifecycleAwareFindView(@NotNull Fragment fragment, int i10) {
        this.f33406a = fragment;
        this.f33407b = i10;
    }

    public /* synthetic */ void onCreate(v vVar) {
        androidx.lifecycle.f.a(this, vVar);
    }

    public void onDestroy(@NotNull v vVar) {
        this.f33408c = null;
    }

    public /* synthetic */ void onPause(v vVar) {
        androidx.lifecycle.f.c(this, vVar);
    }

    public /* synthetic */ void onResume(v vVar) {
        androidx.lifecycle.f.d(this, vVar);
    }

    public /* synthetic */ void onStart(v vVar) {
        androidx.lifecycle.f.e(this, vVar);
    }

    public /* synthetic */ void onStop(v vVar) {
        androidx.lifecycle.f.f(this, vVar);
    }

    public final T a(Object obj, @NotNull kotlin.reflect.l<?> lVar) {
        T t10 = null;
        if (this.f33408c == null && this.f33406a.getView() != null) {
            y1 unused = k.d(w.a(this.f33406a), c1.c().b1(), (o0) null, new a(this, (d<? super a>) null), 2, (Object) null);
        }
        if (this.f33406a.getView() == null) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String a10 = c.a(this);
            wg.a.b(aVar, a10, this.f33406a + ".view is null", (Throwable) null, 4, (Object) null);
            this.f33408c = null;
            return null;
        }
        if (this.f33408c == null) {
            View view = this.f33406a.getView();
            if (view != null) {
                t10 = view.findViewById(this.f33407b);
            }
            this.f33408c = t10;
        }
        return this.f33408c;
    }
}
