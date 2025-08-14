package mi;

import android.os.ResultReceiver;
import androidx.core.util.a;
import com.urbanairship.actions.PromptPermissionAction;
import com.urbanairship.permission.PermissionStatus;
import com.urbanairship.permission.PermissionsManager;

public final /* synthetic */ class e implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PromptPermissionAction f39350a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PermissionsManager f39351b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PromptPermissionAction.Args f39352c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ResultReceiver f39353d;

    public /* synthetic */ e(PromptPermissionAction promptPermissionAction, PermissionsManager permissionsManager, PromptPermissionAction.Args args, ResultReceiver resultReceiver) {
        this.f39350a = promptPermissionAction;
        this.f39351b = permissionsManager;
        this.f39352c = args;
        this.f39353d = resultReceiver;
    }

    public final void accept(Object obj) {
        this.f39350a.g(this.f39351b, this.f39352c, this.f39353d, (PermissionStatus) obj);
    }
}
