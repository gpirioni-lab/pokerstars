package l4;

import java.util.concurrent.atomic.AtomicBoolean;

public final /* synthetic */ class p implements l0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f12054a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f12055b;

    public /* synthetic */ p(String str, AtomicBoolean atomicBoolean) {
        this.f12054a = str;
        this.f12055b = atomicBoolean;
    }

    public final void onResult(Object obj) {
        t.F(this.f12054a, this.f12055b, (k) obj);
    }
}
