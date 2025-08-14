package androidx.appcompat.widget;

public final /* synthetic */ class j2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Toolbar f1332a;

    public /* synthetic */ j2(Toolbar toolbar) {
        this.f1332a = toolbar;
    }

    public final void run() {
        this.f1332a.invalidateMenu();
    }
}
