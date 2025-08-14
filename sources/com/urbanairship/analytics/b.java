package com.urbanairship.analytics;

import android.content.pm.PackageInfo;
import android.os.Build;
import androidx.annotation.NonNull;
import com.urbanairship.UAirship;
import com.urbanairship.json.JsonMap;

class b extends Event {
    b(long j10) {
        super(j10);
    }

    @NonNull
    public final JsonMap getEventData() {
        String str;
        PackageInfo packageInfo = UAirship.getPackageInfo();
        JsonMap.Builder put = JsonMap.newBuilder().put("connection_type", getConnectionType()).put("connection_subtype", getConnectionSubType()).put("carrier", a()).put("time_zone", b()).put("daylight_savings", c()).put("os_version", Build.VERSION.RELEASE).put("lib_version", UAirship.getVersion());
        if (packageInfo != null) {
            str = packageInfo.versionName;
        } else {
            str = null;
        }
        return put.putOpt("package_version", str).put("push_id", UAirship.shared().getAnalytics().getConversionSendId()).put(TtmlNode.TAG_METADATA, UAirship.shared().getAnalytics().getConversionMetadata()).put("last_metadata", UAirship.shared().getPushManager().getLastReceivedMetadata()).build();
    }

    @NonNull
    public final String getType() {
        return "app_foreground";
    }
}
