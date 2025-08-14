package androidx.camera.core;

import androidx.concurrent.futures.c;
import java.util.concurrent.atomic.AtomicReference;

public final /* synthetic */ class g3 implements c.C0032c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f2202a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f2203b;

    public /* synthetic */ g3(AtomicReference atomicReference, String str) {
        this.f2202a = atomicReference;
        this.f2203b = str;
    }

    public final Object a(c.a aVar) {
        return this.f2202a.set(aVar);
    }
}
