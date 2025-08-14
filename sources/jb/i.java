package jb;

import java.util.List;
import jb.k;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.a f26273a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Exception f26274b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f26275c;

    public /* synthetic */ i(k.a aVar, Exception exc, List list) {
        this.f26273a = aVar;
        this.f26274b = exc;
        this.f26275c = list;
    }

    public final void run() {
        this.f26273a.c(this.f26274b, this.f26275c);
    }
}
