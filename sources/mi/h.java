package mi;

import com.urbanairship.UAirship;
import com.urbanairship.base.Supplier;

public final /* synthetic */ class h implements Supplier {
    public final Object get() {
        return UAirship.shared().getChannel().editSubscriptionLists();
    }
}
