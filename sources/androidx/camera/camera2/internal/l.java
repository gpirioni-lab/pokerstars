package androidx.camera.camera2.internal;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import u0.a;

public final /* synthetic */ class l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f1868a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f1869b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f1870c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1871d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f1872e;

    public /* synthetic */ l(t tVar, List list, int i10, int i11, int i12) {
        this.f1868a = tVar;
        this.f1869b = list;
        this.f1870c = i10;
        this.f1871d = i11;
        this.f1872e = i12;
    }

    public final ListenableFuture apply(Object obj) {
        return this.f1868a.T(this.f1869b, this.f1870c, this.f1871d, this.f1872e, (Void) obj);
    }
}
