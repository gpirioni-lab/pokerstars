package androidx.camera.video.internal.encoder;

public final /* synthetic */ class b0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f2894a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f2895b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f2896c;

    public /* synthetic */ b0(f0 f0Var, long j10, long j11) {
        this.f2894a = f0Var;
        this.f2895b = j10;
        this.f2896c = j11;
    }

    public final void run() {
        this.f2894a.R(this.f2895b, this.f2896c);
    }
}
