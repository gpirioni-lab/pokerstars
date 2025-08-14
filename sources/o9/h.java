package o9;

import android.widget.ImageView;
import o9.f;
import s9.l0;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f.c f27532a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ l0 f27533b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ImageView f27534c;

    public /* synthetic */ h(f.c cVar, l0 l0Var, ImageView imageView) {
        this.f27532a = cVar;
        this.f27533b = l0Var;
        this.f27534c = imageView;
    }

    public final void run() {
        this.f27532a.m(this.f27533b, this.f27534c);
    }
}
