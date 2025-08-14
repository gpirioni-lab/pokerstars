package androidx.camera.core;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.p1;
import androidx.camera.core.m0;
import java.util.concurrent.Executor;

@RequiresApi
public class a3 implements p1 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f2127a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private int f2128b = 0;

    /* renamed from: c  reason: collision with root package name */
    private boolean f2129c = false;

    /* renamed from: d  reason: collision with root package name */
    private final p1 f2130d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final Surface f2131e;

    /* renamed from: f  reason: collision with root package name */
    private m0.a f2132f;

    /* renamed from: g  reason: collision with root package name */
    private final m0.a f2133g = new y2(this);

    public a3(@NonNull p1 p1Var) {
        this.f2130d = p1Var;
        this.f2131e = p1Var.getSurface();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(v1 v1Var) {
        m0.a aVar;
        synchronized (this.f2127a) {
            int i10 = this.f2128b - 1;
            this.f2128b = i10;
            if (this.f2129c && i10 == 0) {
                close();
            }
            aVar = this.f2132f;
        }
        if (aVar != null) {
            aVar.a(v1Var);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(p1.a aVar, p1 p1Var) {
        aVar.a(this);
    }

    @Nullable
    private v1 n(@Nullable v1 v1Var) {
        if (v1Var == null) {
            return null;
        }
        this.f2128b++;
        d3 d3Var = new d3(v1Var);
        d3Var.a(this.f2133g);
        return d3Var;
    }

    @Nullable
    public v1 b() {
        v1 n10;
        synchronized (this.f2127a) {
            n10 = n(this.f2130d.b());
        }
        return n10;
    }

    public int c() {
        int c10;
        synchronized (this.f2127a) {
            c10 = this.f2130d.c();
        }
        return c10;
    }

    public void close() {
        synchronized (this.f2127a) {
            Surface surface = this.f2131e;
            if (surface != null) {
                surface.release();
            }
            this.f2130d.close();
        }
    }

    public void d() {
        synchronized (this.f2127a) {
            this.f2130d.d();
        }
    }

    public int e() {
        int e10;
        synchronized (this.f2127a) {
            e10 = this.f2130d.e();
        }
        return e10;
    }

    public void f(@NonNull p1.a aVar, @NonNull Executor executor) {
        synchronized (this.f2127a) {
            this.f2130d.f(new z2(this, aVar), executor);
        }
    }

    @Nullable
    public v1 g() {
        v1 n10;
        synchronized (this.f2127a) {
            n10 = n(this.f2130d.g());
        }
        return n10;
    }

    public int getHeight() {
        int height;
        synchronized (this.f2127a) {
            height = this.f2130d.getHeight();
        }
        return height;
    }

    @Nullable
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f2127a) {
            surface = this.f2130d.getSurface();
        }
        return surface;
    }

    public int getWidth() {
        int width;
        synchronized (this.f2127a) {
            width = this.f2130d.getWidth();
        }
        return width;
    }

    public int i() {
        int e10;
        synchronized (this.f2127a) {
            e10 = this.f2130d.e() - this.f2128b;
        }
        return e10;
    }

    public void l() {
        synchronized (this.f2127a) {
            this.f2129c = true;
            this.f2130d.d();
            if (this.f2128b == 0) {
                close();
            }
        }
    }

    public void m(@NonNull m0.a aVar) {
        synchronized (this.f2127a) {
            this.f2132f = aVar;
        }
    }
}
