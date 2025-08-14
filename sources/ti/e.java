package ti;

import com.urbanairship.ResultCallback;
import com.urbanairship.permission.Permission;
import com.urbanairship.permission.PermissionRequestResult;
import com.urbanairship.permission.PermissionsManager;

public final /* synthetic */ class e implements ResultCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PermissionsManager f39981a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Permission f39982b;

    public /* synthetic */ e(PermissionsManager permissionsManager, Permission permission) {
        this.f39981a = permissionsManager;
        this.f39982b = permission;
    }

    public final void onResult(Object obj) {
        this.f39981a.q(this.f39982b, (PermissionRequestResult) obj);
    }
}
