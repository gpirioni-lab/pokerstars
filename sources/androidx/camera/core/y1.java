package androidx.camera.core;

import java.io.File;

public final /* synthetic */ class y1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b2 f2845a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ File f2846b;

    public /* synthetic */ y1(b2 b2Var, File file) {
        this.f2845a = b2Var;
        this.f2846b = file;
    }

    public final void run() {
        this.f2845a.m(this.f2846b);
    }
}
