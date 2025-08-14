package com.urbanairship.permission;

import androidx.annotation.NonNull;

public interface OnPermissionStatusChangedListener {
    void onPermissionStatusChanged(@NonNull Permission permission, @NonNull PermissionStatus permissionStatus);
}
