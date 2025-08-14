package ti;

import com.urbanairship.permission.Permission;
import com.urbanairship.permission.PermissionDelegate;
import com.urbanairship.permission.PermissionsManager;
import j0.a;

public final /* synthetic */ class c implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PermissionsManager f39977a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Permission f39978b;

    public /* synthetic */ c(PermissionsManager permissionsManager, Permission permission) {
        this.f39977a = permissionsManager;
        this.f39978b = permission;
    }

    public final Object apply(Object obj) {
        return this.f39977a.m(this.f39978b, (PermissionDelegate) obj);
    }
}
