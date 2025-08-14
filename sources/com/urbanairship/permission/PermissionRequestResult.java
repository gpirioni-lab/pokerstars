package com.urbanairship.permission;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

public class PermissionRequestResult {

    /* renamed from: a  reason: collision with root package name */
    private PermissionStatus f37477a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f37478b;

    @VisibleForTesting
    PermissionRequestResult(@NonNull PermissionStatus permissionStatus, boolean z10) {
        this.f37477a = permissionStatus;
        this.f37478b = z10;
    }

    @NonNull
    public static PermissionRequestResult denied(boolean z10) {
        return new PermissionRequestResult(PermissionStatus.DENIED, z10);
    }

    @NonNull
    public static PermissionRequestResult granted() {
        return new PermissionRequestResult(PermissionStatus.GRANTED, false);
    }

    @NonNull
    public static PermissionRequestResult notDetermined() {
        return new PermissionRequestResult(PermissionStatus.NOT_DETERMINED, false);
    }

    @NonNull
    public PermissionStatus getPermissionStatus() {
        return this.f37477a;
    }

    public boolean isSilentlyDenied() {
        return this.f37478b;
    }

    public String toString() {
        return "PermissionRequestResult{permissionStatus=" + this.f37477a + ", isSilentlyDenied=" + this.f37478b + '}';
    }
}
