package ee;

import android.view.ViewTreeObserver;
import android.widget.ScrollView;

public final /* synthetic */ class r implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u f25275a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ScrollView f25276b;

    public /* synthetic */ r(u uVar, ScrollView scrollView) {
        this.f25275a = uVar;
        this.f25276b = scrollView;
    }

    public final void onGlobalLayout() {
        u.V0(this.f25275a, this.f25276b);
    }
}
