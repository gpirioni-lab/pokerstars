package s3;

import java.util.concurrent.Callable;

public final /* synthetic */ class h implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f14754a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f14755b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f14756c;

    public /* synthetic */ h(i iVar, int i10, int i11) {
        this.f14754a = iVar;
        this.f14755b = i10;
        this.f14756c = i11;
    }

    public final Object call() {
        return i.f(this.f14754a, this.f14755b, this.f14756c);
    }
}
