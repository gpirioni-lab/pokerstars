package androidx.activity;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.m;
import androidx.lifecycle.s;
import androidx.lifecycle.v;
import java.util.Collection;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public final class OnBackPressedDispatcher {

    /* renamed from: a  reason: collision with root package name */
    private final Runnable f403a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final h<l> f404b = new h<>();

    /* renamed from: c  reason: collision with root package name */
    private Function0<Unit> f405c;

    /* renamed from: d  reason: collision with root package name */
    private OnBackInvokedCallback f406d;

    /* renamed from: e  reason: collision with root package name */
    private OnBackInvokedDispatcher f407e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f408f;

    private final class LifecycleOnBackPressedCancellable implements s, a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final m f409a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final l f410b;

        /* renamed from: c  reason: collision with root package name */
        private a f411c;

        public LifecycleOnBackPressedCancellable(@NotNull m mVar, @NotNull l lVar) {
            this.f409a = mVar;
            this.f410b = lVar;
            mVar.a(this);
        }

        public void cancel() {
            this.f409a.d(this);
            this.f410b.e(this);
            a aVar = this.f411c;
            if (aVar != null) {
                aVar.cancel();
            }
            this.f411c = null;
        }

        public void k(@NotNull v vVar, @NotNull m.a aVar) {
            if (aVar == m.a.ON_START) {
                this.f411c = OnBackPressedDispatcher.this.d(this.f410b);
            } else if (aVar == m.a.ON_STOP) {
                a aVar2 = this.f411c;
                if (aVar2 != null) {
                    aVar2.cancel();
                }
            } else if (aVar == m.a.ON_DESTROY) {
                cancel();
            }
        }
    }

    static final class a extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f413l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(OnBackPressedDispatcher onBackPressedDispatcher) {
            super(0);
            this.f413l = onBackPressedDispatcher;
        }

        public final void invoke() {
            this.f413l.h();
        }
    }

    static final class b extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f414l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(OnBackPressedDispatcher onBackPressedDispatcher) {
            super(0);
            this.f414l = onBackPressedDispatcher;
        }

        public final void invoke() {
            this.f414l.f();
        }
    }

    @RequiresApi
    public static final class c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final c f415a = new c();

        private c() {
        }

        /* access modifiers changed from: private */
        public static final void c(Function0 function0) {
            function0.invoke();
        }

        @NotNull
        public final OnBackInvokedCallback b(@NotNull Function0<Unit> function0) {
            return new m(function0);
        }

        public final void d(@NotNull Object obj, int i10, @NotNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i10, (OnBackInvokedCallback) obj2);
        }

        public final void e(@NotNull Object obj, @NotNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    private final class d implements a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final l f416a;

        public d(@NotNull l lVar) {
            this.f416a = lVar;
        }

        public void cancel() {
            OnBackPressedDispatcher.this.f404b.remove(this.f416a);
            this.f416a.e(this);
            if (Build.VERSION.SDK_INT >= 33) {
                this.f416a.g((Function0<Unit>) null);
                OnBackPressedDispatcher.this.h();
            }
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f403a = runnable;
        if (Build.VERSION.SDK_INT >= 33) {
            this.f405c = new a(this);
            this.f406d = c.f415a.b(new b(this));
        }
    }

    public final void b(@NotNull l lVar) {
        d(lVar);
    }

    public final void c(@NotNull v vVar, @NotNull l lVar) {
        m lifecycle = vVar.getLifecycle();
        if (lifecycle.b() != m.b.DESTROYED) {
            lVar.a(new LifecycleOnBackPressedCancellable(lifecycle, lVar));
            if (Build.VERSION.SDK_INT >= 33) {
                h();
                lVar.g(this.f405c);
            }
        }
    }

    @NotNull
    public final a d(@NotNull l lVar) {
        this.f404b.add(lVar);
        d dVar = new d(lVar);
        lVar.a(dVar);
        if (Build.VERSION.SDK_INT >= 33) {
            h();
            lVar.g(this.f405c);
        }
        return dVar;
    }

    public final boolean e() {
        h<l> hVar = this.f404b;
        if ((hVar instanceof Collection) && hVar.isEmpty()) {
            return false;
        }
        for (l c10 : hVar) {
            if (c10.c()) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        l lVar;
        h<l> hVar = this.f404b;
        ListIterator<l> listIterator = hVar.listIterator(hVar.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                lVar = null;
                break;
            }
            lVar = listIterator.previous();
            if (lVar.c()) {
                break;
            }
        }
        l lVar2 = lVar;
        if (lVar2 != null) {
            lVar2.b();
            return;
        }
        Runnable runnable = this.f403a;
        if (runnable != null) {
            runnable.run();
        }
    }

    @RequiresApi
    public final void g(@NotNull OnBackInvokedDispatcher onBackInvokedDispatcher) {
        this.f407e = onBackInvokedDispatcher;
        h();
    }

    @RequiresApi
    public final void h() {
        boolean e10 = e();
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f407e;
        OnBackInvokedCallback onBackInvokedCallback = this.f406d;
        if (onBackInvokedDispatcher != null && onBackInvokedCallback != null) {
            if (e10 && !this.f408f) {
                c.f415a.d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                this.f408f = true;
            } else if (!e10 && this.f408f) {
                c.f415a.e(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f408f = false;
            }
        }
    }
}
