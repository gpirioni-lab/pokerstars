package n0;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.util.ArrayMap;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.o;
import java.util.Map;
import java.util.concurrent.Executor;

@RequiresApi
public final class x0 {

    /* renamed from: a  reason: collision with root package name */
    private final b f12513a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, f0> f12514b = new ArrayMap(4);

    @RequiresApi
    static final class a extends CameraManager.AvailabilityCallback {

        /* renamed from: a  reason: collision with root package name */
        private final Executor f12515a;

        /* renamed from: b  reason: collision with root package name */
        final CameraManager.AvailabilityCallback f12516b;

        /* renamed from: c  reason: collision with root package name */
        private final Object f12517c = new Object();

        /* renamed from: d  reason: collision with root package name */
        private boolean f12518d = false;

        a(@NonNull Executor executor, @NonNull CameraManager.AvailabilityCallback availabilityCallback) {
            this.f12515a = executor;
            this.f12516b = availabilityCallback;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d() {
            i.a(this.f12516b);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(String str) {
            this.f12516b.onCameraAvailable(str);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void f(String str) {
            this.f12516b.onCameraUnavailable(str);
        }

        /* access modifiers changed from: package-private */
        public void g() {
            synchronized (this.f12517c) {
                this.f12518d = true;
            }
        }

        @RequiresApi
        public void onCameraAccessPrioritiesChanged() {
            synchronized (this.f12517c) {
                if (!this.f12518d) {
                    this.f12515a.execute(new u0(this));
                }
            }
        }

        public void onCameraAvailable(@NonNull String str) {
            synchronized (this.f12517c) {
                if (!this.f12518d) {
                    this.f12515a.execute(new w0(this, str));
                }
            }
        }

        public void onCameraUnavailable(@NonNull String str) {
            synchronized (this.f12517c) {
                if (!this.f12518d) {
                    this.f12515a.execute(new v0(this, str));
                }
            }
        }
    }

    public interface b {
        void a(@NonNull Executor executor, @NonNull CameraManager.AvailabilityCallback availabilityCallback);

        @NonNull
        CameraCharacteristics b(@NonNull String str) throws j;

        void c(@NonNull String str, @NonNull Executor executor, @NonNull CameraDevice.StateCallback stateCallback) throws j;

        @NonNull
        String[] d() throws j;

        void e(@NonNull CameraManager.AvailabilityCallback availabilityCallback);
    }

    private x0(b bVar) {
        this.f12513a = bVar;
    }

    @NonNull
    public static x0 a(@NonNull Context context) {
        return b(context, o.a());
    }

    @NonNull
    public static x0 b(@NonNull Context context, @NonNull Handler handler) {
        return new x0(y0.a(context, handler));
    }

    @NonNull
    public f0 c(@NonNull String str) throws j {
        f0 f0Var;
        synchronized (this.f12514b) {
            f0Var = this.f12514b.get(str);
            if (f0Var == null) {
                try {
                    f0Var = f0.c(this.f12513a.b(str));
                    this.f12514b.put(str, f0Var);
                } catch (AssertionError e10) {
                    throw new j(10002, e10.getMessage(), e10);
                }
            }
        }
        return f0Var;
    }

    @NonNull
    public String[] d() throws j {
        return this.f12513a.d();
    }

    public void e(@NonNull String str, @NonNull Executor executor, @NonNull CameraDevice.StateCallback stateCallback) throws j {
        this.f12513a.c(str, executor, stateCallback);
    }

    public void f(@NonNull Executor executor, @NonNull CameraManager.AvailabilityCallback availabilityCallback) {
        this.f12513a.a(executor, availabilityCallback);
    }

    public void g(@NonNull CameraManager.AvailabilityCallback availabilityCallback) {
        this.f12513a.e(availabilityCallback);
    }
}
