package ti;

import androidx.core.util.a;
import com.urbanairship.PendingResult;
import com.urbanairship.permission.Permission;
import com.urbanairship.permission.PermissionDelegate;
import com.urbanairship.permission.PermissionRequestResult;
import com.urbanairship.permission.PermissionsManager;

public final /* synthetic */ class k implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PermissionsManager f39995a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Permission f39996b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PendingResult f39997c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ PermissionDelegate f39998d;

    public /* synthetic */ k(PermissionsManager permissionsManager, Permission permission, PendingResult pendingResult, PermissionDelegate permissionDelegate) {
        this.f39995a = permissionsManager;
        this.f39996b = permission;
        this.f39997c = pendingResult;
        this.f39998d = permissionDelegate;
    }

    public final void accept(Object obj) {
        this.f39995a.n(this.f39996b, this.f39997c, this.f39998d, (PermissionRequestResult) obj);
    }
}
