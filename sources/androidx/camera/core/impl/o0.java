package androidx.camera.core.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.v;

@RequiresApi
public final class o0 {

    public static class a extends Exception {
        public a(@Nullable String str, @Nullable Throwable th2) {
            super(str, th2);
        }
    }

    public static void a(@NonNull Context context, @NonNull k0 k0Var, @Nullable v vVar) throws a {
        Integer num;
        if (vVar != null) {
            try {
                num = vVar.d();
                if (num == null) {
                    e2.l("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e10) {
                e2.d("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e10);
                return;
            }
        } else {
            num = null;
        }
        e2.a("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + num);
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (vVar == null || num.intValue() == 1)) {
                v.f2785c.e(k0Var.a());
            }
            if (!packageManager.hasSystemFeature("android.hardware.camera.front")) {
                return;
            }
            if (vVar == null || num.intValue() == 0) {
                v.f2784b.e(k0Var.a());
            }
        } catch (IllegalArgumentException e11) {
            e2.c("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + k0Var.a());
            throw new a("Expected camera missing from device.", e11);
        }
    }
}
