package mi;

import com.urbanairship.UAirship;
import com.urbanairship.base.Supplier;

public final /* synthetic */ class c implements Supplier {
    public final Object get() {
        return UAirship.shared().getLocationClient();
    }
}
