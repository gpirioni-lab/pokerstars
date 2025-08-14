package com.urbanairship.permission;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.util.a;

public interface PermissionDelegate {
    void checkPermissionStatus(@NonNull Context context, @NonNull a<PermissionStatus> aVar);

    void requestPermission(@NonNull Context context, @NonNull a<PermissionRequestResult> aVar);
}
