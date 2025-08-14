package o9;

import android.widget.ImageView;
import o9.f;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f.c f27536a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageView f27537b;

    public /* synthetic */ j(f.c cVar, ImageView imageView) {
        this.f27536a = cVar;
        this.f27537b = imageView;
    }

    public final void run() {
        this.f27536a.k(this.f27537b);
    }
}
