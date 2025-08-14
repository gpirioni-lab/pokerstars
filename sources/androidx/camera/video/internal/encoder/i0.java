package androidx.camera.video.internal.encoder;

import androidx.camera.core.impl.d2;
import d1.l;
import java.util.Map;

public final /* synthetic */ class i0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Map.Entry f2998a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ l.a f2999b;

    public /* synthetic */ i0(Map.Entry entry, l.a aVar) {
        this.f2998a = entry;
        this.f2999b = aVar;
    }

    public final void run() {
        ((d2.a) this.f2998a.getKey()).a(this.f2999b);
    }
}
