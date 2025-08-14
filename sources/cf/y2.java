package cf;

import ae.x2;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfCasinoRacesServiceDelegate;
import com.pokerstars.mf.casinoraces.MfCasinoRacesProvider;
import com.pokerstars.mf.d1;
import de.c0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class y2 extends n implements View.OnAttachStateChangeListener {

    /* renamed from: e  reason: collision with root package name */
    private final String f30257e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final x2 f30258f;

    /* renamed from: g  reason: collision with root package name */
    private Fragment f30259g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f30260h;

    /* renamed from: i  reason: collision with root package name */
    private MfCasinoRacesServiceDelegate f30261i;

    public static final class a extends MfCasinoRacesServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ y2 f30262a;

        a(y2 y2Var) {
            this.f30262a = y2Var;
        }

        public void c() {
            this.f30262a.x();
        }
    }

    public y2(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f30257e = str;
        x2 a10 = x2.a(view);
        this.f30258f = a10;
        a10.b().addOnAttachStateChangeListener(this);
        a10.b().setId(View.generateViewId());
    }

    /* access modifiers changed from: private */
    public final void x() {
        Fragment u10;
        if (!this.f30260h) {
            List<mf.a> T = MfCasinoRacesProvider.f31049a.T();
            boolean z10 = false;
            if (!(T instanceof Collection) || !T.isEmpty()) {
                Iterator<T> it = T.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((mf.a) it.next()).v()) {
                            z10 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (z10 && (u10 = u()) != null && !u10.isDetached() && u10.isAdded() && this.f30258f.b().getParent() != null) {
                Fragment fragment = this.f30259g;
                if (fragment == null) {
                    c0.a aVar = c0.f24950m0;
                    String str = this.f30257e;
                    if (str == null) {
                        str = "";
                    }
                    fragment = c0.a.c(aVar, 0, (Long) null, true, str, 2, (Object) null);
                }
                this.f30259g = fragment;
                if (fragment != null) {
                    try {
                        u10.getChildFragmentManager().q().q(this.f30258f.b().getId(), fragment).l();
                        this.f30260h = true;
                    } catch (Exception e10) {
                        d1.f(e10);
                    }
                }
            }
        }
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
    }

    public void onViewAttachedToWindow(@NotNull View view) {
        this.f30261i = new a(this);
        x();
    }

    public void onViewDetachedFromWindow(@NotNull View view) {
        Fragment fragment;
        MfCasinoRacesServiceDelegate mfCasinoRacesServiceDelegate = this.f30261i;
        if (mfCasinoRacesServiceDelegate != null) {
            mfCasinoRacesServiceDelegate.b();
            this.f30261i = null;
        }
        Fragment u10 = u();
        if (u10 != null && this.f30260h && !u10.isDetached() && this.f30258f.b().getParent() != null && (fragment = this.f30259g) != null) {
            try {
                u10.getChildFragmentManager().q().p(fragment).l();
                this.f30260h = false;
            } catch (Exception e10) {
                d1.f(e10);
            }
            this.f30259g = null;
        }
    }
}
