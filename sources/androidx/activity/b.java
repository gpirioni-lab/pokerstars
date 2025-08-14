package androidx.activity;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f418a;

    public /* synthetic */ b(ComponentActivity componentActivity) {
        this.f418a = componentActivity;
    }

    public final void run() {
        this.f418a.invalidateMenu();
    }
}
