package z4;

import androidx.annotation.NonNull;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.e;
import java.util.List;

public interface i {
    void onQueryPurchasesResponse(@NonNull e eVar, @NonNull List<Purchase> list);
}
