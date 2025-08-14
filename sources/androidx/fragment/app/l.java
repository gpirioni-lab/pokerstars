package androidx.fragment.app;

import android.view.View;
import androidx.fragment.app.k;

public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f5718a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f5719b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k.a f5720c;

    public /* synthetic */ l(k kVar, View view, k.a aVar) {
        this.f5718a = kVar;
        this.f5719b = view;
        this.f5720c = aVar;
    }

    public final void run() {
        k.f.b(this.f5718a, this.f5719b, this.f5720c);
    }
}
