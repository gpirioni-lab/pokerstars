package com.urbanairship.analytics;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.offline.DownloadService;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.push.NotificationActionButtonInfo;
import com.urbanairship.push.NotificationInfo;

public class InteractiveNotificationEvent extends Event {

    /* renamed from: c  reason: collision with root package name */
    private final String f36455c;

    /* renamed from: d  reason: collision with root package name */
    private final String f36456d;

    /* renamed from: e  reason: collision with root package name */
    private final String f36457e;

    /* renamed from: f  reason: collision with root package name */
    private final String f36458f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f36459g;

    /* renamed from: h  reason: collision with root package name */
    private final Bundle f36460h;

    public InteractiveNotificationEvent(@NonNull NotificationInfo notificationInfo, @NonNull NotificationActionButtonInfo notificationActionButtonInfo) {
        this.f36455c = notificationInfo.getMessage().getSendId();
        this.f36456d = notificationInfo.getMessage().getInteractiveNotificationType();
        this.f36457e = notificationActionButtonInfo.getButtonId();
        this.f36458f = notificationActionButtonInfo.getDescription();
        this.f36459g = notificationActionButtonInfo.isForeground();
        this.f36460h = notificationActionButtonInfo.getRemoteInput();
    }

    @NonNull
    public final JsonMap getEventData() {
        JsonMap.Builder put = JsonMap.newBuilder().put("send_id", this.f36455c).put("button_group", this.f36456d).put("button_id", this.f36457e).put("button_description", this.f36458f).put(DownloadService.KEY_FOREGROUND, this.f36459g);
        Bundle bundle = this.f36460h;
        if (bundle != null && !bundle.isEmpty()) {
            JsonMap.Builder newBuilder = JsonMap.newBuilder();
            for (String next : this.f36460h.keySet()) {
                newBuilder.put(next, this.f36460h.getString(next));
            }
            put.put("user_input", (JsonSerializable) newBuilder.build());
        }
        return put.build();
    }

    @NonNull
    public final String getType() {
        return "interactive_notification_action";
    }
}
