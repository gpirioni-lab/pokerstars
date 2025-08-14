package ti;

import androidx.core.util.a;
import com.urbanairship.permission.PermissionRequestResult;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f39976a;

    public /* synthetic */ b(a aVar) {
        this.f39976a = aVar;
    }

    public final void run() {
        this.f39976a.accept(PermissionRequestResult.granted());
    }
}
