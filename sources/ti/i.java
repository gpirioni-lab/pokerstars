package ti;

import com.urbanairship.PendingResult;
import com.urbanairship.permission.Permission;
import com.urbanairship.permission.PermissionDelegate;
import com.urbanairship.permission.PermissionsManager;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PermissionsManager f39987a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PermissionDelegate f39988b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Permission f39989c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ PendingResult f39990d;

    public /* synthetic */ i(PermissionsManager permissionsManager, PermissionDelegate permissionDelegate, Permission permission, PendingResult pendingResult) {
        this.f39987a = permissionsManager;
        this.f39988b = permissionDelegate;
        this.f39989c = permission;
        this.f39990d = pendingResult;
    }

    public final void run() {
        this.f39987a.l(this.f39988b, this.f39989c, this.f39990d);
    }
}
