package androidx.lifecycle;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f5923a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f5924b;

    public /* synthetic */ h(i iVar, Runnable runnable) {
        this.f5923a = iVar;
        this.f5924b = runnable;
    }

    public final void run() {
        i.d(this.f5923a, this.f5924b);
    }
}
