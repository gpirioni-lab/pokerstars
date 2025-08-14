package com.urbanairship.permission;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.util.a;
import com.urbanairship.UALog;

public class SinglePermissionDelegate implements PermissionDelegate {

    /* renamed from: a  reason: collision with root package name */
    private final String f37498a;

    public SinglePermissionDelegate(@NonNull String str) {
        this.f37498a = str;
    }

    @NonNull
    public void checkPermissionStatus(@NonNull Context context, @NonNull a<PermissionStatus> aVar) {
        try {
            if (androidx.core.content.a.checkSelfPermission(context, this.f37498a) == 0) {
                aVar.accept(PermissionStatus.GRANTED);
            }
            aVar.accept(PermissionStatus.DENIED);
        } catch (Exception e10) {
            UALog.e(e10, "Failed to get permission status.", new Object[0]);
            aVar.accept(PermissionStatus.NOT_DETERMINED);
        }
    }

    public void requestPermission(@NonNull Context context, @NonNull a<PermissionRequestResult> aVar) {
        PermissionsActivity.requestPermission(context, this.f37498a, aVar);
    }
}
