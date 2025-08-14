package ti;

import com.urbanairship.PendingResult;
import com.urbanairship.permission.Permission;
import com.urbanairship.permission.PermissionDelegate;
import com.urbanairship.permission.PermissionsManager;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PermissionsManager f39991a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PermissionDelegate f39992b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Permission f39993c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ PendingResult f39994d;

    public /* synthetic */ j(PermissionsManager permissionsManager, PermissionDelegate permissionDelegate, Permission permission, PendingResult pendingResult) {
        this.f39991a = permissionsManager;
        this.f39992b = permissionDelegate;
        this.f39993c = permission;
        this.f39994d = pendingResult;
    }

    public final void run() {
        this.f39991a.o(this.f39992b, this.f39993c, this.f39994d);
    }
}
