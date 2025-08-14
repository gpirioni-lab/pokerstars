package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.i;

public class v {

    /* renamed from: a  reason: collision with root package name */
    private final x<?> f5820a;

    private v(x<?> xVar) {
        this.f5820a = xVar;
    }

    @NonNull
    public static v b(@NonNull x<?> xVar) {
        return new v((x) i.h(xVar, "callbacks == null"));
    }

    public void a(@Nullable Fragment fragment) {
        x<?> xVar = this.f5820a;
        xVar.f5838e.o(xVar, xVar, fragment);
    }

    public void c() {
        this.f5820a.f5838e.B();
    }

    public boolean d(@NonNull MenuItem menuItem) {
        return this.f5820a.f5838e.E(menuItem);
    }

    public void e() {
        this.f5820a.f5838e.F();
    }

    public void f() {
        this.f5820a.f5838e.H();
    }

    public void g() {
        this.f5820a.f5838e.Q();
    }

    public void h() {
        this.f5820a.f5838e.U();
    }

    public void i() {
        this.f5820a.f5838e.V();
    }

    public void j() {
        this.f5820a.f5838e.X();
    }

    public boolean k() {
        return this.f5820a.f5838e.e0(true);
    }

    @NonNull
    public FragmentManager l() {
        return this.f5820a.f5838e;
    }

    public void m() {
        this.f5820a.f5838e.f1();
    }

    @Nullable
    public View n(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return this.f5820a.f5838e.C0().onCreateView(view, str, context, attributeSet);
    }
}
