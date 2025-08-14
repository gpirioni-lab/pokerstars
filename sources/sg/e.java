package sg;

import java.util.concurrent.Callable;
import okhttp3.Request;

public final /* synthetic */ class e implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f39702a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Request f39703b;

    public /* synthetic */ e(f fVar, Request request) {
        this.f39702a = fVar;
        this.f39703b = request;
    }

    public final Object call() {
        return this.f39702a.f(this.f39703b);
    }
}
