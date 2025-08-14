package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.l;
import androidx.lifecycle.m;
import androidx.lifecycle.o0;
import androidx.lifecycle.r0;
import androidx.lifecycle.x;
import androidx.lifecycle.x0;
import b3.c;
import b3.d;
import o2.a;

class w0 implements l, d, b1 {

    /* renamed from: a  reason: collision with root package name */
    private final Fragment f5828a;

    /* renamed from: b  reason: collision with root package name */
    private final a1 f5829b;

    /* renamed from: c  reason: collision with root package name */
    private final Runnable f5830c;

    /* renamed from: d  reason: collision with root package name */
    private x0.b f5831d;

    /* renamed from: e  reason: collision with root package name */
    private x f5832e = null;

    /* renamed from: f  reason: collision with root package name */
    private c f5833f = null;

    w0(@NonNull Fragment fragment, @NonNull a1 a1Var, @NonNull Runnable runnable) {
        this.f5828a = fragment;
        this.f5829b = a1Var;
        this.f5830c = runnable;
    }

    /* access modifiers changed from: package-private */
    public void a(@NonNull m.a aVar) {
        this.f5832e.i(aVar);
    }

    /* access modifiers changed from: package-private */
    public void b() {
        if (this.f5832e == null) {
            this.f5832e = new x(this);
            c a10 = c.a(this);
            this.f5833f = a10;
            a10.c();
            this.f5830c.run();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean c() {
        return this.f5832e != null;
    }

    /* access modifiers changed from: package-private */
    public void d(@Nullable Bundle bundle) {
        this.f5833f.d(bundle);
    }

    /* access modifiers changed from: package-private */
    public void e(@NonNull Bundle bundle) {
        this.f5833f.e(bundle);
    }

    /* access modifiers changed from: package-private */
    public void f(@NonNull m.b bVar) {
        this.f5832e.o(bVar);
    }

    @NonNull
    public a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f5828a.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            } else if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            } else {
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
        }
        o2.d dVar = new o2.d();
        if (application != null) {
            dVar.c(x0.a.f6020g, application);
        }
        dVar.c(o0.f5968a, this.f5828a);
        dVar.c(o0.f5969b, this);
        if (this.f5828a.getArguments() != null) {
            dVar.c(o0.f5970c, this.f5828a.getArguments());
        }
        return dVar;
    }

    @NonNull
    public x0.b getDefaultViewModelProviderFactory() {
        x0.b defaultViewModelProviderFactory = this.f5828a.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f5828a.mDefaultFactory)) {
            this.f5831d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f5831d == null) {
            Application application = null;
            Context context = this.f5828a.requireContext().getApplicationContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                } else if (context instanceof Application) {
                    application = (Application) context;
                    break;
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            Fragment fragment = this.f5828a;
            this.f5831d = new r0(application, fragment, fragment.getArguments());
        }
        return this.f5831d;
    }

    @NonNull
    public m getLifecycle() {
        b();
        return this.f5832e;
    }

    @NonNull
    public androidx.savedstate.a getSavedStateRegistry() {
        b();
        return this.f5833f.b();
    }

    @NonNull
    public a1 getViewModelStore() {
        b();
        return this.f5829b;
    }
}
