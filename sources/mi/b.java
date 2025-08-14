package mi;

import com.urbanairship.UAirship;
import com.urbanairship.base.Supplier;

public final /* synthetic */ class b implements Supplier {
    public final Object get() {
        return UAirship.shared().getPermissionsManager();
    }
}
