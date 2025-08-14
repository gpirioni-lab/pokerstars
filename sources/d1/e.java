package d1;

import d1.h;
import java.util.concurrent.Executor;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f10800a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f10801b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ h.e f10802c;

    public /* synthetic */ e(h hVar, Executor executor, h.e eVar) {
        this.f10800a = hVar;
        this.f10801b = executor;
        this.f10802c = eVar;
    }

    public final void run() {
        this.f10800a.s(this.f10801b, this.f10802c);
    }
}
