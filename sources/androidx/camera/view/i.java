package androidx.camera.view;

import androidx.camera.core.o3;
import androidx.camera.view.PreviewView;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PreviewView.a f3117a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ o3 f3118b;

    public /* synthetic */ i(PreviewView.a aVar, o3 o3Var) {
        this.f3117a = aVar;
        this.f3118b = o3Var;
    }

    public final void run() {
        this.f3117a.e(this.f3118b);
    }
}
