package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class k0 implements v {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final b f5935i = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final k0 f5936j = new k0();

    /* renamed from: a  reason: collision with root package name */
    private int f5937a;

    /* renamed from: b  reason: collision with root package name */
    private int f5938b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f5939c = true;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5940d = true;

    /* renamed from: e  reason: collision with root package name */
    private Handler f5941e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final x f5942f = new x(this);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Runnable f5943g = new i0(this);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final l0.a f5944h = new d(this);

    @RequiresApi
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f5945a = new a();

        private a() {
        }

        public static final void a(@NotNull Activity activity, @NotNull Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final v a() {
            return k0.f5936j;
        }

        public final void b(@NotNull Context context) {
            k0.f5936j.h(context);
        }
    }

    public static final class c extends j {
        final /* synthetic */ k0 this$0;

        public static final class a extends j {
            final /* synthetic */ k0 this$0;

            a(k0 k0Var) {
                this.this$0 = k0Var;
            }

            public void onActivityPostResumed(@NotNull Activity activity) {
                this.this$0.e();
            }

            public void onActivityPostStarted(@NotNull Activity activity) {
                this.this$0.f();
            }
        }

        c(k0 k0Var) {
            this.this$0 = k0Var;
        }

        public void onActivityCreated(@NotNull Activity activity, Bundle bundle) {
            if (Build.VERSION.SDK_INT < 29) {
                l0.f5947b.b(activity).f(this.this$0.f5944h);
            }
        }

        public void onActivityPaused(@NotNull Activity activity) {
            this.this$0.d();
        }

        @RequiresApi
        public void onActivityPreCreated(@NotNull Activity activity, Bundle bundle) {
            a.a(activity, new a(this.this$0));
        }

        public void onActivityStopped(@NotNull Activity activity) {
            this.this$0.g();
        }
    }

    public static final class d implements l0.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k0 f5946a;

        d(k0 k0Var) {
            this.f5946a = k0Var;
        }

        public void onCreate() {
        }

        public void onResume() {
            this.f5946a.e();
        }

        public void onStart() {
            this.f5946a.f();
        }
    }

    private k0() {
    }

    /* access modifiers changed from: private */
    public static final void i(k0 k0Var) {
        k0Var.j();
        k0Var.k();
    }

    @NotNull
    public static final v l() {
        return f5935i.a();
    }

    public final void d() {
        int i10 = this.f5938b - 1;
        this.f5938b = i10;
        if (i10 == 0) {
            this.f5941e.postDelayed(this.f5943g, 700);
        }
    }

    public final void e() {
        int i10 = this.f5938b + 1;
        this.f5938b = i10;
        if (i10 != 1) {
            return;
        }
        if (this.f5939c) {
            this.f5942f.i(m.a.ON_RESUME);
            this.f5939c = false;
            return;
        }
        this.f5941e.removeCallbacks(this.f5943g);
    }

    public final void f() {
        int i10 = this.f5937a + 1;
        this.f5937a = i10;
        if (i10 == 1 && this.f5940d) {
            this.f5942f.i(m.a.ON_START);
            this.f5940d = false;
        }
    }

    public final void g() {
        this.f5937a--;
        k();
    }

    @NotNull
    public m getLifecycle() {
        return this.f5942f;
    }

    public final void h(@NotNull Context context) {
        this.f5941e = new Handler();
        this.f5942f.i(m.a.ON_CREATE);
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new c(this));
    }

    public final void j() {
        if (this.f5938b == 0) {
            this.f5939c = true;
            this.f5942f.i(m.a.ON_PAUSE);
        }
    }

    public final void k() {
        if (this.f5937a == 0 && this.f5939c) {
            this.f5942f.i(m.a.ON_STOP);
            this.f5940d = true;
        }
    }
}
