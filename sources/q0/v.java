package q0;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.k0;
import androidx.camera.camera2.internal.r2;
import androidx.camera.core.impl.j2;
import androidx.camera.core.impl.z0;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import o0.k;
import p0.i;
import u0.d;
import u0.f;

@RequiresApi
public class v {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f13769a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f13770b = new Object();
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final ListenableFuture<Void> f13771c;

    /* renamed from: d  reason: collision with root package name */
    c.a<Void> f13772d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f13773e;

    /* renamed from: f  reason: collision with root package name */
    private final CameraCaptureSession.CaptureCallback f13774f = new a();

    class a extends CameraCaptureSession.CaptureCallback {
        a() {
        }

        public void onCaptureSequenceAborted(@NonNull CameraCaptureSession cameraCaptureSession, int i10) {
            c.a<Void> aVar = v.this.f13772d;
            if (aVar != null) {
                aVar.d();
                v.this.f13772d = null;
            }
        }

        public void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
            c.a<Void> aVar = v.this.f13772d;
            if (aVar != null) {
                aVar.c(null);
                v.this.f13772d = null;
            }
        }
    }

    @FunctionalInterface
    public interface b {
        @NonNull
        ListenableFuture<Void> a(@NonNull CameraDevice cameraDevice, @NonNull k kVar, @NonNull List<z0> list);
    }

    @FunctionalInterface
    public interface c {
        int a(@NonNull CaptureRequest captureRequest, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;
    }

    public v(@NonNull j2 j2Var) {
        this.f13769a = j2Var.a(i.class);
        if (i()) {
            this.f13771c = androidx.concurrent.futures.c.a(new t(this));
        } else {
            this.f13771c = f.h(null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object d(c.a aVar) throws Exception {
        this.f13772d = aVar;
        return "WaitForRepeatingRequestStart[" + this + "]";
    }

    @NonNull
    public ListenableFuture<Void> c() {
        return f.j(this.f13771c);
    }

    public void f() {
        synchronized (this.f13770b) {
            if (i() && !this.f13773e) {
                this.f13771c.cancel(true);
            }
        }
    }

    @NonNull
    public ListenableFuture<Void> g(@NonNull CameraDevice cameraDevice, @NonNull k kVar, @NonNull List<z0> list, @NonNull List<r2> list2, @NonNull b bVar) {
        ArrayList arrayList = new ArrayList();
        for (r2 n10 : list2) {
            arrayList.add(n10.n());
        }
        return d.a(f.n(arrayList)).e(new u(bVar, cameraDevice, kVar, list), t0.a.a());
    }

    public int h(@NonNull CaptureRequest captureRequest, @NonNull CameraCaptureSession.CaptureCallback captureCallback, @NonNull c cVar) throws CameraAccessException {
        int a10;
        synchronized (this.f13770b) {
            if (i()) {
                captureCallback = k0.b(this.f13774f, captureCallback);
                this.f13773e = true;
            }
            a10 = cVar.a(captureRequest, captureCallback);
        }
        return a10;
    }

    public boolean i() {
        return this.f13769a;
    }
}
