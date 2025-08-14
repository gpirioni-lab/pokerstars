package mi;

import android.os.ResultReceiver;
import androidx.core.util.a;
import com.urbanairship.actions.PromptPermissionAction;
import com.urbanairship.permission.PermissionRequestResult;
import com.urbanairship.permission.PermissionStatus;
import com.urbanairship.permission.PermissionsManager;

public final /* synthetic */ class g implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PromptPermissionAction f39354a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PromptPermissionAction.Args f39355b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PermissionsManager f39356c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ PermissionStatus f39357d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ ResultReceiver f39358e;

    public /* synthetic */ g(PromptPermissionAction promptPermissionAction, PromptPermissionAction.Args args, PermissionsManager permissionsManager, PermissionStatus permissionStatus, ResultReceiver resultReceiver) {
        this.f39354a = promptPermissionAction;
        this.f39355b = args;
        this.f39356c = permissionsManager;
        this.f39357d = permissionStatus;
        this.f39358e = resultReceiver;
    }

    public final void accept(Object obj) {
        this.f39354a.f(this.f39355b, this.f39356c, this.f39357d, this.f39358e, (PermissionRequestResult) obj);
    }
}
