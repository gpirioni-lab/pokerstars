package l4;

import java.util.concurrent.Callable;

public final /* synthetic */ class h implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f11941a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f11942b;

    public /* synthetic */ h(j jVar, String str) {
        this.f11941a = jVar;
        this.f11942b = str;
    }

    public final Object call() {
        return this.f11941a.s(this.f11942b);
    }
}
