package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.y7;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;

public abstract class n extends o {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private WeakReference<Fragment> f29897d;

    public n(@NotNull View view, String str, @NotNull Fragment fragment, boolean z10) {
        super(view, str, z10);
        this.f29897d = new WeakReference<>((Object) null);
        v(view, str, fragment, z10);
    }

    private final void v(View view, String str, Fragment fragment, boolean z10) {
        this.f29897d = new WeakReference<>(fragment);
        JsonObject f10 = y7.f(str);
        if (z10) {
            d.K(view, f10);
        } else {
            d.h(view, f10);
        }
    }

    public void p() {
        this.f29897d = new WeakReference<>((Object) null);
    }

    public final Fragment u() {
        return this.f29897d.get();
    }

    protected n(@NotNull View view, String str, @NotNull Fragment fragment) {
        this(view, str, fragment, true);
    }
}
