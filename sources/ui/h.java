package ui;

import androidx.core.util.a;
import com.urbanairship.permission.Permission;
import com.urbanairship.push.PushManager;

public final /* synthetic */ class h implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PushManager f40076a;

    public /* synthetic */ h(PushManager pushManager) {
        this.f40076a = pushManager;
    }

    public final void accept(Object obj) {
        this.f40076a.z((Permission) obj);
    }
}
