package mi;

import com.urbanairship.UAirship;
import com.urbanairship.base.Supplier;

public final /* synthetic */ class i implements Supplier {
    public final Object get() {
        return UAirship.shared().getContact().editSubscriptionLists();
    }
}
