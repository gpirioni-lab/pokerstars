package androidx.camera.core.impl;

import androidx.concurrent.futures.c;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

public final /* synthetic */ class b1 implements c.C0032c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f2250a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ScheduledExecutorService f2251b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Executor f2252c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f2253d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f2254e;

    public /* synthetic */ b1(List list, ScheduledExecutorService scheduledExecutorService, Executor executor, long j10, boolean z10) {
        this.f2250a = list;
        this.f2251b = scheduledExecutorService;
        this.f2252c = executor;
        this.f2253d = j10;
        this.f2254e = z10;
    }

    public final Object a(c.a aVar) {
        return e1.j(this.f2250a, this.f2251b, this.f2252c, this.f2253d, this.f2254e, aVar);
    }
}
