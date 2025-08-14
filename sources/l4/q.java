package l4;

import java.util.concurrent.atomic.AtomicBoolean;

public final /* synthetic */ class q implements l0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f12058a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f12059b;

    public /* synthetic */ q(String str, AtomicBoolean atomicBoolean) {
        this.f12058a = str;
        this.f12059b = atomicBoolean;
    }

    public final void onResult(Object obj) {
        t.G(this.f12058a, this.f12059b, (Throwable) obj);
    }
}
