package a1;

import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.e3;
import com.google.common.util.concurrent.ListenableFuture;
import u0.a;

public final /* synthetic */ class s implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u f105a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e3.b f106b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Size f107c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Rect f108d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f109e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f110f;

    public /* synthetic */ s(u uVar, e3.b bVar, Size size, Rect rect, int i10, boolean z10) {
        this.f105a = uVar;
        this.f106b = bVar;
        this.f107c = size;
        this.f108d = rect;
        this.f109e = i10;
        this.f110f = z10;
    }

    public final ListenableFuture apply(Object obj) {
        return this.f105a.E(this.f106b, this.f107c, this.f108d, this.f109e, this.f110f, (Surface) obj);
    }
}
