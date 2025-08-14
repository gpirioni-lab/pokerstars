package ti;

import androidx.core.util.a;
import com.urbanairship.permission.Permission;
import com.urbanairship.permission.PermissionStatus;
import com.urbanairship.permission.PermissionsManager;

public final /* synthetic */ class h implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PermissionsManager f39985a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Permission f39986b;

    public /* synthetic */ h(PermissionsManager permissionsManager, Permission permission) {
        this.f39985a = permissionsManager;
        this.f39986b = permission;
    }

    public final void accept(Object obj) {
        this.f39985a.r(this.f39986b, (PermissionStatus) obj);
    }
}
