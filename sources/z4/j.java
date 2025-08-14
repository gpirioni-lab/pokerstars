package z4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.e;
import java.util.List;

public interface j {
    void onPurchasesUpdated(@NonNull e eVar, @Nullable List<Purchase> list);
}
