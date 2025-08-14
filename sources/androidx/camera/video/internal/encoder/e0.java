package androidx.camera.video.internal.encoder;

public final /* synthetic */ class e0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f2935a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2936b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f2937c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Throwable f2938d;

    public /* synthetic */ e0(m mVar, int i10, String str, Throwable th2) {
        this.f2935a = mVar;
        this.f2936b = i10;
        this.f2937c = str;
        this.f2938d = th2;
    }

    public final void run() {
        this.f2935a.f(new g(this.f2936b, this.f2937c, this.f2938d));
    }
}
