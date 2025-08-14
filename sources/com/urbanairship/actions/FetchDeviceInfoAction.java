package com.urbanairship.actions;

import androidx.annotation.NonNull;
import com.urbanairship.UAirship;
import com.urbanairship.actions.ActionRegistry;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.modules.location.AirshipLocationClient;
import java.util.Set;

public class FetchDeviceInfoAction extends Action {
    @NonNull
    public static final String CHANNEL_ID_KEY = "channel_id";
    @NonNull
    public static final String DEFAULT_REGISTRY_NAME = "fetch_device_info";
    @NonNull
    public static final String DEFAULT_REGISTRY_SHORT_NAME = "^fdi";
    @NonNull
    public static final String LOCATION_ENABLED_KEY = "location_enabled";
    @NonNull
    public static final String NAMED_USER_ID_KEY = "named_user";
    @NonNull
    public static final String PUSH_OPT_IN_KEY = "push_opt_in";
    @NonNull
    public static final String TAGS_KEY = "tags";

    public static class FetchDeviceInfoPredicate implements ActionRegistry.Predicate {
        public boolean apply(@NonNull ActionArguments actionArguments) {
            if (actionArguments.getSituation() == 3 || actionArguments.getSituation() == 0) {
                return true;
            }
            return false;
        }
    }

    @NonNull
    public ActionResult perform(@NonNull ActionArguments actionArguments) {
        boolean z10;
        AirshipLocationClient locationClient = UAirship.shared().getLocationClient();
        JsonMap.Builder put = JsonMap.newBuilder().put("channel_id", UAirship.shared().getChannel().getId()).put(PUSH_OPT_IN_KEY, UAirship.shared().getPushManager().isOptIn());
        if (locationClient == null || !locationClient.isLocationUpdatesEnabled()) {
            z10 = false;
        } else {
            z10 = true;
        }
        JsonMap.Builder putOpt = put.put(LOCATION_ENABLED_KEY, z10).putOpt(NAMED_USER_ID_KEY, UAirship.shared().getContact().getNamedUserId());
        Set<String> tags = UAirship.shared().getChannel().getTags();
        if (!tags.isEmpty()) {
            putOpt.put(TAGS_KEY, (JsonSerializable) JsonValue.wrapOpt(tags));
        }
        return ActionResult.newResult(new ActionValue(putOpt.build().toJsonValue()));
    }
}
