package com.urbanairship.analytics;

import androidx.annotation.NonNull;
import com.urbanairship.analytics.location.RegionEvent;

public interface AnalyticsListener {
    void onCustomEventAdded(@NonNull CustomEvent customEvent);

    void onRegionEventAdded(@NonNull RegionEvent regionEvent);

    void onScreenTracked(@NonNull String str);
}
