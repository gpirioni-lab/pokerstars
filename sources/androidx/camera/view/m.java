package androidx.camera.view;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.i2;
import androidx.camera.core.impl.utils.q;

@RequiresApi
class m extends i2 {

    /* renamed from: d  reason: collision with root package name */
    static final PointF f3129d = new PointF(2.0f, 2.0f);
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final f f3130b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Matrix f3131c;

    m(@NonNull f fVar) {
        this.f3130b = fVar;
    }

    /* access modifiers changed from: package-private */
    public void a(@NonNull Size size, int i10) {
        q.a();
        synchronized (this) {
            if (size.getWidth() != 0) {
                if (size.getHeight() != 0) {
                    this.f3131c = this.f3130b.c(size, i10);
                    return;
                }
            }
            this.f3131c = null;
        }
    }
}
