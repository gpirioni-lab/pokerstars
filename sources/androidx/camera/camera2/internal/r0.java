package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.o0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import u0.a;

public final /* synthetic */ class r0 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o0.c f1973a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f1974b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f1975c;

    public /* synthetic */ r0(o0.c cVar, List list, int i10) {
        this.f1973a = cVar;
        this.f1974b = list;
        this.f1975c = i10;
    }

    public final ListenableFuture apply(Object obj) {
        return this.f1973a.m(this.f1974b, this.f1975c, (TotalCaptureResult) obj);
    }
}
