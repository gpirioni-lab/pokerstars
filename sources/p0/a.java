package p0;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.i2;
import n0.f0;

@RequiresApi
public class a implements i2 {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Range<Integer> f13340a;

    public a(@NonNull f0 f0Var) {
        this.f13340a = e((Range[]) f0Var.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES));
    }

    @NonNull
    private Range<Integer> b(@NonNull Range<Integer> range) {
        int intValue = range.getUpper().intValue();
        int intValue2 = range.getLower().intValue();
        if (range.getUpper().intValue() >= 1000) {
            intValue = range.getUpper().intValue() / 1000;
        }
        if (range.getLower().intValue() >= 1000) {
            intValue2 = range.getLower().intValue() / 1000;
        }
        return new Range<>(Integer.valueOf(intValue2), Integer.valueOf(intValue));
    }

    static boolean d(@NonNull f0 f0Var) {
        Integer num = (Integer) f0Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num == null || num.intValue() != 2) {
            return false;
        }
        return true;
    }

    @Nullable
    private Range<Integer> e(@Nullable Range<Integer>[] rangeArr) {
        Range<Integer> range = null;
        if (!(rangeArr == null || rangeArr.length == 0)) {
            for (Range<Integer> b10 : rangeArr) {
                Range<Integer> b11 = b(b10);
                if (b11.getUpper().intValue() == 30 && (range == null || b11.getLower().intValue() < range.getLower().intValue())) {
                    range = b11;
                }
            }
        }
        return range;
    }

    @Nullable
    public Range<Integer> c() {
        return this.f13340a;
    }
}
