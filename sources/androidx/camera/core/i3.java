package androidx.camera.core;

import androidx.concurrent.futures.c;
import java.util.concurrent.atomic.AtomicReference;

public final /* synthetic */ class i3 implements c.C0032c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f2235a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f2236b;

    public /* synthetic */ i3(AtomicReference atomicReference, String str) {
        this.f2235a = atomicReference;
        this.f2236b = str;
    }

    public final Object a(c.a aVar) {
        return this.f2235a.set(aVar);
    }
}
