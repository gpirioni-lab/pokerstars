package ag;

import androidx.fragment.app.Fragment;
import com.pokerstars.mf.MfTableServiceDelegate;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.api.Navigator;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vf.b;

public class t extends MfTableServiceDelegate {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<Fragment> f29212a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f29213b;

    /* renamed from: c  reason: collision with root package name */
    private Fragment f29214c;

    public t(@NotNull Fragment fragment) {
        WeakReference<Fragment> weakReference = new WeakReference<>(fragment);
        this.f29212a = weakReference;
        this.f29214c = weakReference.get();
    }

    private final void d() {
        this.f29213b = false;
        c();
    }

    /* access modifiers changed from: protected */
    public void c() {
        Fragment fragment = this.f29214c;
        if (fragment != null) {
            g3.h(fragment, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
        }
    }

    public void d0(@NotNull b bVar, int i10) {
        Fragment fragment = this.f29214c;
        if (fragment == null) {
            return;
        }
        if (Intrinsics.a(g3.r(), fragment)) {
            d();
        } else {
            this.f29213b = true;
        }
    }

    public void onFocusChanged(@NotNull Fragment fragment, boolean z10) {
        if (Intrinsics.a(fragment, this.f29214c) && z10 && this.f29213b) {
            d();
        }
    }
}
