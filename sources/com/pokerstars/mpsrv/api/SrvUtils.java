package com.pokerstars.mpsrv.api;

import androidx.annotation.NonNull;
import com.pokerstars.mpsrv.PYRAppFeatures;
import com.pokerstars.mpsrv.Settings;
import java.util.List;

public class SrvUtils {
    public static void setAppFeatures(@NonNull Settings settings, @NonNull List<PYRAppFeatures> list) {
        long j10 = 0;
        for (PYRAppFeatures swigValue : list) {
            j10 |= (long) swigValue.swigValue();
        }
        settings.setAppFeatures(j10);
    }
}
