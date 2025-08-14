package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    private final Context f4726a;

    /* renamed from: b  reason: collision with root package name */
    private a f4727b;

    /* renamed from: c  reason: collision with root package name */
    private C0054b f4728c;

    public interface a {
    }

    /* renamed from: androidx.core.view.b$b  reason: collision with other inner class name */
    public interface C0054b {
        void onActionProviderVisibilityChanged(boolean z10);
    }

    public b(@NonNull Context context) {
        this.f4726a = context;
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return true;
    }

    @NonNull
    public abstract View c();

    @NonNull
    public View d(@NonNull MenuItem menuItem) {
        return c();
    }

    public boolean e() {
        return false;
    }

    public void f(@NonNull SubMenu subMenu) {
    }

    public boolean g() {
        return false;
    }

    public void h() {
        this.f4728c = null;
        this.f4727b = null;
    }

    public void i(@Nullable a aVar) {
        this.f4727b = aVar;
    }

    public void j(@Nullable C0054b bVar) {
        if (!(this.f4728c == null || bVar == null)) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f4728c = bVar;
    }
}
