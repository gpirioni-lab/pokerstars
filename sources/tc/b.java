package tc;

import android.graphics.Point;
import androidx.fragment.app.Fragment;
import com.ngapp.dependencies.onetrust.OneTrustWrapperFragment;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Fragment f28387a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OneTrustWrapperFragment f28388b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Point f28389c;

    public /* synthetic */ b(Fragment fragment, OneTrustWrapperFragment oneTrustWrapperFragment, Point point) {
        this.f28387a = fragment;
        this.f28388b = oneTrustWrapperFragment;
        this.f28389c = point;
    }

    public final void run() {
        OneTrustWrapperFragment.b.b(this.f28387a, this.f28388b, this.f28389c);
    }
}
