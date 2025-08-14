package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageWriter;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.a3;
import androidx.camera.core.e2;
import androidx.camera.core.h2;
import androidx.camera.core.impl.n;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.p1;
import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.z0;
import androidx.camera.core.v1;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import n0.f0;
import z0.e;

@RequiresApi
final class t3 implements l3 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<Integer, Size> f2039a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final f0 f2040b;
    @VisibleForTesting
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    final e f2041c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f2042d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f2043e = false;

    /* renamed from: f  reason: collision with root package name */
    private boolean f2044f = false;

    /* renamed from: g  reason: collision with root package name */
    a3 f2045g;

    /* renamed from: h  reason: collision with root package name */
    private n f2046h;

    /* renamed from: i  reason: collision with root package name */
    private z0 f2047i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    ImageWriter f2048j;

    class a extends CameraCaptureSession.StateCallback {
        a() {
        }

        public void onConfigureFailed(@NonNull CameraCaptureSession cameraCaptureSession) {
        }

        public void onConfigured(@NonNull CameraCaptureSession cameraCaptureSession) {
            Surface a10 = cameraCaptureSession.getInputSurface();
            if (a10 != null) {
                t3.this.f2048j = w0.a.c(a10, 1);
            }
        }
    }

    t3(@NonNull f0 f0Var) {
        this.f2040b = f0Var;
        this.f2044f = v3.a(f0Var, 4);
        this.f2039a = k(f0Var);
        this.f2041c = new e(3, new r3());
    }

    private void j() {
        e eVar = this.f2041c;
        while (!eVar.isEmpty()) {
            ((v1) eVar.a()).close();
        }
        z0 z0Var = this.f2047i;
        if (z0Var != null) {
            a3 a3Var = this.f2045g;
            if (a3Var != null) {
                z0Var.i().addListener(new q3(a3Var), t0.a.d());
                this.f2045g = null;
            }
            z0Var.c();
            this.f2047i = null;
        }
        ImageWriter imageWriter = this.f2048j;
        if (imageWriter != null) {
            imageWriter.close();
            this.f2048j = null;
        }
    }

    @NonNull
    private Map<Integer, Size> k(@NonNull f0 f0Var) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) f0Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || streamConfigurationMap.getInputFormats() == null) {
            return new HashMap();
        }
        HashMap hashMap = new HashMap();
        for (int i10 : streamConfigurationMap.getInputFormats()) {
            Size[] a10 = streamConfigurationMap.getInputSizes(i10);
            if (a10 != null) {
                Arrays.sort(a10, new androidx.camera.core.impl.utils.e(true));
                hashMap.put(Integer.valueOf(i10), a10[0]);
            }
        }
        return hashMap;
    }

    private boolean l(@NonNull f0 f0Var, int i10) {
        int[] a10;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) f0Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || (a10 = streamConfigurationMap.getValidOutputFormatsForInput(i10)) == null) {
            return false;
        }
        for (int i11 : a10) {
            if (i11 == 256) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(p1 p1Var) {
        try {
            v1 b10 = p1Var.b();
            if (b10 != null) {
                this.f2041c.b(b10);
            }
        } catch (IllegalStateException e10) {
            e2.c("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e10.getMessage());
        }
    }

    public void a(@NonNull n2.b bVar) {
        j();
        if (!this.f2042d && this.f2044f && !this.f2039a.isEmpty() && this.f2039a.containsKey(34) && l(this.f2040b, 34)) {
            Size size = this.f2039a.get(34);
            h2 h2Var = new h2(size.getWidth(), size.getHeight(), 34, 9);
            this.f2046h = h2Var.m();
            this.f2045g = new a3(h2Var);
            h2Var.f(new p3(this), t0.a.c());
            q1 q1Var = new q1(this.f2045g.getSurface(), new Size(this.f2045g.getWidth(), this.f2045g.getHeight()), 34);
            this.f2047i = q1Var;
            a3 a3Var = this.f2045g;
            ListenableFuture<Void> i10 = q1Var.i();
            Objects.requireNonNull(a3Var);
            i10.addListener(new q3(a3Var), t0.a.d());
            bVar.k(this.f2047i);
            bVar.d(this.f2046h);
            bVar.j(new a());
            bVar.s(new InputConfiguration(this.f2045g.getWidth(), this.f2045g.getHeight(), this.f2045g.c()));
        }
    }

    public boolean b() {
        return this.f2042d;
    }

    public void c(boolean z10) {
        this.f2043e = z10;
    }

    public void d(boolean z10) {
        this.f2042d = z10;
    }

    @Nullable
    public v1 e() {
        try {
            return (v1) this.f2041c.a();
        } catch (NoSuchElementException unused) {
            e2.c("ZslControlImpl", "dequeueImageFromBuffer no such element");
            return null;
        }
    }

    public boolean f(@NonNull v1 v1Var) {
        ImageWriter imageWriter;
        Image L0 = v1Var.L0();
        if (!(Build.VERSION.SDK_INT < 23 || (imageWriter = this.f2048j) == null || L0 == null)) {
            try {
                w0.a.e(imageWriter, L0);
                return true;
            } catch (IllegalStateException e10) {
                e2.c("ZslControlImpl", "enqueueImageToImageWriter throws IllegalStateException = " + e10.getMessage());
            }
        }
        return false;
    }

    public boolean g() {
        return this.f2043e;
    }
}
