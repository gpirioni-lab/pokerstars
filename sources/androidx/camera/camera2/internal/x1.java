package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.j3;
import androidx.camera.core.n;
import androidx.concurrent.futures.c;
import m0.a;
import n0.f0;

@RequiresApi
final class x1 implements j3.b {

    /* renamed from: a  reason: collision with root package name */
    private final f0 f2076a;

    /* renamed from: b  reason: collision with root package name */
    private Rect f2077b = null;

    /* renamed from: c  reason: collision with root package name */
    private c.a<Void> f2078c;

    /* renamed from: d  reason: collision with root package name */
    private Rect f2079d = null;

    x1(@NonNull f0 f0Var) {
        this.f2076a = f0Var;
    }

    public void a(@NonNull TotalCaptureResult totalCaptureResult) {
        Rect rect;
        if (this.f2078c != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            if (request == null) {
                rect = null;
            } else {
                rect = (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            }
            Rect rect2 = this.f2079d;
            if (rect2 != null && rect2.equals(rect)) {
                this.f2078c.c(null);
                this.f2078c = null;
                this.f2079d = null;
            }
        }
    }

    public float b() {
        return 1.0f;
    }

    public void c(@NonNull a.C0162a aVar) {
        Rect rect = this.f2077b;
        if (rect != null) {
            aVar.e(CaptureRequest.SCALER_CROP_REGION, rect);
        }
    }

    public void d() {
        this.f2079d = null;
        this.f2077b = null;
        c.a<Void> aVar = this.f2078c;
        if (aVar != null) {
            aVar.f(new n.a("Camera is not active."));
            this.f2078c = null;
        }
    }

    public float e() {
        Float f10 = (Float) this.f2076a.a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f10 == null) {
            return 1.0f;
        }
        if (f10.floatValue() < b()) {
            return b();
        }
        return f10.floatValue();
    }
}
