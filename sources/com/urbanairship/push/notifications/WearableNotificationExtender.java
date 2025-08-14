package com.urbanairship.push.notifications;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.app.a0;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.UAStringUtil;

public class WearableNotificationExtender implements a0.f {

    /* renamed from: a  reason: collision with root package name */
    private final Context f37701a;

    /* renamed from: b  reason: collision with root package name */
    private final NotificationArguments f37702b;

    public WearableNotificationExtender(@NonNull Context context, @NonNull NotificationArguments notificationArguments) {
        this.f37701a = context.getApplicationContext();
        this.f37702b = notificationArguments;
    }

    @NonNull
    public a0.e extend(@NonNull a0.e eVar) {
        NotificationActionButtonGroup notificationActionGroup;
        String wearablePayload = this.f37702b.getMessage().getWearablePayload();
        if (wearablePayload == null) {
            return eVar;
        }
        try {
            JsonMap optMap = JsonValue.parseString(wearablePayload).optMap();
            a0.i iVar = new a0.i();
            String string = optMap.opt("interactive_type").getString();
            String jsonValue = optMap.opt("interactive_actions").toString();
            if (UAStringUtil.isEmpty(jsonValue)) {
                jsonValue = this.f37702b.getMessage().getInteractiveActionsPayload();
            }
            if (!UAStringUtil.isEmpty(string) && (notificationActionGroup = UAirship.shared().getPushManager().getNotificationActionGroup(string)) != null) {
                iVar.a(notificationActionGroup.a(this.f37701a, this.f37702b, jsonValue));
            }
            eVar.d(iVar);
            return eVar;
        } catch (JsonException e10) {
            UALog.e(e10, "Failed to parse wearable payload.", new Object[0]);
            return eVar;
        }
    }
}
