package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v0 f5678a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f5679b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Rect f5680c;

    public /* synthetic */ f(v0 v0Var, View view, Rect rect) {
        this.f5678a = v0Var;
        this.f5679b = view;
        this.f5680c = rect;
    }

    public final void run() {
        k.M(this.f5678a, this.f5679b, this.f5680c);
    }
}
