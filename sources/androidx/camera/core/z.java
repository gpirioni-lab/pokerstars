package androidx.camera.core;

import android.content.Context;
import androidx.concurrent.futures.c;
import java.util.concurrent.Executor;

public final /* synthetic */ class z implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b0 f2848a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f2849b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Executor f2850c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c.a f2851d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f2852e;

    public /* synthetic */ z(b0 b0Var, Context context, Executor executor, c.a aVar, long j10) {
        this.f2848a = b0Var;
        this.f2849b = context;
        this.f2850c = executor;
        this.f2851d = aVar;
        this.f2852e = j10;
    }

    public final void run() {
        this.f2848a.m(this.f2849b, this.f2850c, this.f2851d, this.f2852e);
    }
}
