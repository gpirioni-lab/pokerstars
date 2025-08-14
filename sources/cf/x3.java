package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.f4;
import com.pokerstars.mpbba.impl.views.BaseWebViewHolderView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import we.g0;

public class x3 extends s {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f30221g = new a((DefaultConstructorMarker) null);

    /* renamed from: e  reason: collision with root package name */
    private final boolean f30222e = true;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private WeakReference<Fragment> f30223f = new WeakReference<>((Object) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public x3(@NotNull View view) {
        super(view);
    }

    private final void x(Fragment fragment) {
        BaseWebViewHolderView baseWebViewHolderView = (BaseWebViewHolderView) this.itemView.findViewById(m1.webStars);
        if (baseWebViewHolderView != null) {
            y(baseWebViewHolderView, fragment);
        }
    }

    private final void y(BaseWebViewHolderView baseWebViewHolderView, Fragment fragment) {
        baseWebViewHolderView.setVisibility(0);
        baseWebViewHolderView.setFragment(fragment);
        if (w()) {
            baseWebViewHolderView.onUpdateMinHeight((float) f4.f31157e.a().n("mfprefs_app_mystars_height"));
            baseWebViewHolderView.addOnLayoutChangeListener(new w3());
        }
    }

    /* access modifiers changed from: private */
    public static final void z(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        f4.f31157e.a().B("mfprefs_app_mystars_height", (long) g0.G(i13 - i11));
    }

    public void n(Fragment fragment) {
        super.n(fragment);
        this.f30223f = new WeakReference<>(fragment);
        x(fragment);
    }

    public void q() {
        super.q();
        x(this.f30223f.get());
    }

    public void r() {
        super.r();
        x((Fragment) null);
    }

    public void u(Fragment fragment) {
        int i10;
        this.f30223f = new WeakReference<>(fragment);
        View view = this.itemView;
        x(fragment);
        if (view.findViewById(m1.mainLayout) != null) {
            if (!w() || MfRAMService.R1().j4()) {
                i10 = 0;
            } else {
                i10 = g0.e(view.getContext(), 10.0f);
            }
            view.setPadding(i10, 0, i10, 0);
        }
    }

    public boolean w() {
        return this.f30222e;
    }
}
