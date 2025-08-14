package com.urbanairship;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import e3.a;
import java.util.Collections;
import java.util.List;

public class NoDependencyAirshipInitializer implements a<Boolean> {
    @NonNull
    public List<Class<? extends a<?>>> dependencies() {
        return Collections.emptyList();
    }

    @NonNull
    public Boolean create(@NonNull Context context) {
        boolean z10 = true;
        Autopilot.a((Application) context.getApplicationContext(), true);
        if (!UAirship.isTakingOff() && !UAirship.isFlying()) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
