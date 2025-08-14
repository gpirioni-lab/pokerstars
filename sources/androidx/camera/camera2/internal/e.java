package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CaptureResult;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.utils.k;
import androidx.camera.core.impl.v;
import androidx.camera.core.impl.v2;
import androidx.camera.core.impl.w;
import java.nio.BufferUnderflowException;

@RequiresApi
public class e implements w {

    /* renamed from: a  reason: collision with root package name */
    private final v2 f1706a;

    /* renamed from: b  reason: collision with root package name */
    private final CaptureResult f1707b;

    public e(@NonNull v2 v2Var, @NonNull CaptureResult captureResult) {
        this.f1706a = v2Var;
        this.f1707b = captureResult;
    }

    public void a(@NonNull k.b bVar) {
        Integer num;
        v.a(this, bVar);
        Rect rect = (Rect) this.f1707b.get(CaptureResult.SCALER_CROP_REGION);
        if (rect != null) {
            bVar.j(rect.width()).i(rect.height());
        }
        try {
            Integer num2 = (Integer) this.f1707b.get(CaptureResult.JPEG_ORIENTATION);
            if (num2 != null) {
                bVar.m(num2.intValue());
            }
        } catch (BufferUnderflowException unused) {
            e2.l("C2CameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l10 = (Long) this.f1707b.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l10 != null) {
            bVar.f(l10.longValue());
        }
        Float f10 = (Float) this.f1707b.get(CaptureResult.LENS_APERTURE);
        if (f10 != null) {
            bVar.l(f10.floatValue());
        }
        Integer num3 = (Integer) this.f1707b.get(CaptureResult.SENSOR_SENSITIVITY);
        if (num3 != null) {
            if (Build.VERSION.SDK_INT >= 24 && (num = (Integer) this.f1707b.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST)) != null) {
                num3 = Integer.valueOf(num3.intValue() * ((int) (((float) num.intValue()) / 100.0f)));
            }
            bVar.k(num3.intValue());
        }
        Float f11 = (Float) this.f1707b.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f11 != null) {
            bVar.h(f11.floatValue());
        }
        Integer num4 = (Integer) this.f1707b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num4 != null) {
            k.c cVar = k.c.AUTO;
            if (num4.intValue() == 0) {
                cVar = k.c.MANUAL;
            }
            bVar.n(cVar);
        }
    }

    @NonNull
    public v2 b() {
        return this.f1706a;
    }

    @NonNull
    public u c() {
        Integer num = (Integer) this.f1707b.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return u.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue == 0 || intValue == 1) {
            return u.NONE;
        }
        if (intValue == 2) {
            return u.READY;
        }
        if (intValue == 3 || intValue == 4) {
            return u.FIRED;
        }
        e2.c("C2CameraCaptureResult", "Undefined flash state: " + num);
        return u.UNKNOWN;
    }

    @NonNull
    public CaptureResult d() {
        return this.f1707b;
    }

    @NonNull
    public s e() {
        Integer num = (Integer) this.f1707b.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return s.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return s.INACTIVE;
            case 1:
            case 3:
                return s.SCANNING;
            case 2:
                return s.PASSIVE_FOCUSED;
            case 4:
                return s.LOCKED_FOCUSED;
            case 5:
                return s.LOCKED_NOT_FOCUSED;
            case 6:
                return s.PASSIVE_NOT_FOCUSED;
            default:
                e2.c("C2CameraCaptureResult", "Undefined af state: " + num);
                return s.UNKNOWN;
        }
    }

    @NonNull
    public t f() {
        Integer num = (Integer) this.f1707b.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return t.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue == 0) {
            return t.INACTIVE;
        }
        if (intValue == 1) {
            return t.METERING;
        }
        if (intValue == 2) {
            return t.CONVERGED;
        }
        if (intValue == 3) {
            return t.LOCKED;
        }
        e2.c("C2CameraCaptureResult", "Undefined awb state: " + num);
        return t.UNKNOWN;
    }

    @NonNull
    public q g() {
        Integer num = (Integer) this.f1707b.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return q.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue == 0) {
            return q.INACTIVE;
        }
        if (intValue != 1) {
            if (intValue == 2) {
                return q.CONVERGED;
            }
            if (intValue == 3) {
                return q.LOCKED;
            }
            if (intValue == 4) {
                return q.FLASH_REQUIRED;
            }
            if (intValue != 5) {
                e2.c("C2CameraCaptureResult", "Undefined ae state: " + num);
                return q.UNKNOWN;
            }
        }
        return q.SEARCHING;
    }

    public long getTimestamp() {
        Long l10 = (Long) this.f1707b.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l10 == null) {
            return -1;
        }
        return l10.longValue();
    }

    @NonNull
    public r h() {
        Integer num = (Integer) this.f1707b.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return r.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue == 1 || intValue == 2) {
                return r.ON_MANUAL_AUTO;
            }
            if (intValue == 3 || intValue == 4) {
                return r.ON_CONTINUOUS_AUTO;
            }
            if (intValue != 5) {
                e2.c("C2CameraCaptureResult", "Undefined af mode: " + num);
                return r.UNKNOWN;
            }
        }
        return r.OFF;
    }

    public e(@NonNull CaptureResult captureResult) {
        this(v2.a(), captureResult);
    }
}
