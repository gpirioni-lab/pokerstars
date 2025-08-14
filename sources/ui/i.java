package ui;

import com.urbanairship.permission.OnPermissionStatusChangedListener;
import com.urbanairship.permission.Permission;
import com.urbanairship.permission.PermissionStatus;
import com.urbanairship.push.PushManager;

public final /* synthetic */ class i implements OnPermissionStatusChangedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PushManager f40077a;

    public /* synthetic */ i(PushManager pushManager) {
        this.f40077a = pushManager;
    }

    public final void onPermissionStatusChanged(Permission permission, PermissionStatus permissionStatus) {
        this.f40077a.A(permission, permissionStatus);
    }
}
