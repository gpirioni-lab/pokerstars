package z4;

import androidx.annotation.NonNull;
import com.android.billingclient.api.e;

public interface d {
    void onBillingServiceDisconnected();

    void onBillingSetupFinished(@NonNull e eVar);
}
