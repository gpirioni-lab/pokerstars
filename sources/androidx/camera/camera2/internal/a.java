package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.j3;
import androidx.camera.core.n;
import androidx.concurrent.futures.c;
import m0.a;
import n0.f0;

@RequiresApi
final class a implements j3.b {

    /* renamed from: a  reason: collision with root package name */
    private final f0 f1651a;

    /* renamed from: b  reason: collision with root package name */
    private final Range<Float> f1652b;

    /* renamed from: c  reason: collision with root package name */
    private float f1653c = 1.0f;

    /* renamed from: d  reason: collision with root package name */
    private c.a<Void> f1654d;

    /* renamed from: e  reason: collision with root package name */
    private float f1655e = 1.0f;

    a(@NonNull f0 f0Var) {
        this.f1651a = f0Var;
        this.f1652b = (Range) f0Var.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
    }

    public void a(@NonNull TotalCaptureResult totalCaptureResult) {
        Float f10;
        if (this.f1654d != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            if (request == null) {
                f10 = null;
            } else {
                f10 = (Float) request.get(CaptureRequest.CONTROL_ZOOM_RATIO);
            }
            if (f10 != null) {
                if (this.f1655e == f10.floatValue()) {
                    this.f1654d.c(null);
                    this.f1654d = null;
                }
            }
        }
    }

    public float b() {
        return this.f1652b.getLower().floatValue();
    }

    public void c(@NonNull a.C0162a aVar) {
        aVar.e(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(this.f1653c));
    }

    public void d() {
        this.f1653c = 1.0f;
        c.a<Void> aVar = this.f1654d;
        if (aVar != null) {
            aVar.f(new n.a("Camera is not active."));
            this.f1654d = null;
        }
    }

    public float e() {
        return this.f1652b.getUpper().floatValue();
    }
}
