package androidx.camera.video.internal.encoder;

import java.util.List;

public final /* synthetic */ class d0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f2929a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f2930b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Runnable f2931c;

    public /* synthetic */ d0(f0 f0Var, List list, Runnable runnable) {
        this.f2929a = f0Var;
        this.f2930b = list;
        this.f2931c = runnable;
    }

    public final void run() {
        this.f2929a.S(this.f2930b, this.f2931c);
    }
}
