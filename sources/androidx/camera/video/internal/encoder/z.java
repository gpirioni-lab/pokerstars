package androidx.camera.video.internal.encoder;

public final /* synthetic */ class z implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f3063a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f3064b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f3065c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Throwable f3066d;

    public /* synthetic */ z(f0 f0Var, int i10, String str, Throwable th2) {
        this.f3063a = f0Var;
        this.f3064b = i10;
        this.f3065c = str;
        this.f3066d = th2;
    }

    public final void run() {
        this.f3063a.G(this.f3064b, this.f3065c, this.f3066d);
    }
}
