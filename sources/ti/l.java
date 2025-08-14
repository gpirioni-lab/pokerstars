package ti;

import androidx.core.util.a;
import com.urbanairship.PendingResult;
import com.urbanairship.permission.Permission;
import com.urbanairship.permission.PermissionDelegate;
import com.urbanairship.permission.PermissionStatus;
import com.urbanairship.permission.PermissionsManager;

public final /* synthetic */ class l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PermissionsManager f39999a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Permission f40000b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PendingResult f40001c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ PermissionDelegate f40002d;

    public /* synthetic */ l(PermissionsManager permissionsManager, Permission permission, PendingResult pendingResult, PermissionDelegate permissionDelegate) {
        this.f39999a = permissionsManager;
        this.f40000b = permission;
        this.f40001c = pendingResult;
        this.f40002d = permissionDelegate;
    }

    public final void accept(Object obj) {
        this.f39999a.k(this.f40000b, this.f40001c, this.f40002d, (PermissionStatus) obj);
    }
}
