package com.urbanairship.analytics;

import android.app.NotificationChannelGroup;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.e1;
import com.urbanairship.UAirship;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.push.PushMessage;
import com.urbanairship.push.notifications.NotificationChannelCompat;
import com.urbanairship.util.UAStringUtil;

public class PushArrivedEvent extends Event {

    /* renamed from: c  reason: collision with root package name */
    private final PushMessage f36473c;

    /* renamed from: d  reason: collision with root package name */
    private final NotificationChannelCompat f36474d;

    public PushArrivedEvent(@NonNull PushMessage pushMessage) {
        this(pushMessage, (NotificationChannelCompat) null);
    }

    private void d(JsonMap.Builder builder) {
        JsonMap jsonMap;
        boolean z10;
        String e10 = e(this.f36474d.getImportance());
        String group = this.f36474d.getGroup();
        if (Build.VERSION.SDK_INT < 28 || group == null) {
            jsonMap = null;
        } else {
            NotificationChannelGroup f10 = e1.d(UAirship.getApplicationContext()).f(group);
            if (f10 == null || !f10.isBlocked()) {
                z10 = false;
            } else {
                z10 = true;
            }
            jsonMap = JsonMap.newBuilder().put("group", (JsonSerializable) JsonMap.newBuilder().putOpt("blocked", String.valueOf(z10)).build()).build();
        }
        builder.put("notification_channel", (JsonSerializable) JsonMap.newBuilder().put("identifier", this.f36474d.getId()).put("importance", e10).putOpt("group", jsonMap).build());
    }

    private String e(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? "UNKNOWN" : "MAX" : "HIGH" : "DEFAULT" : "LOW" : "MIN" : "NONE";
    }

    @NonNull
    public final JsonMap getEventData() {
        String str;
        JsonMap.Builder newBuilder = JsonMap.newBuilder();
        if (!UAStringUtil.isEmpty(this.f36473c.getSendId())) {
            str = this.f36473c.getSendId();
        } else {
            str = "MISSING_SEND_ID";
        }
        JsonMap.Builder put = newBuilder.put("push_id", str).put(TtmlNode.TAG_METADATA, this.f36473c.getMetadata()).put("connection_type", getConnectionType()).put("connection_subtype", getConnectionSubType()).put("carrier", a());
        if (this.f36474d != null) {
            d(put);
        }
        return put.build();
    }

    @NonNull
    public final String getType() {
        return "push_arrived";
    }

    public PushArrivedEvent(@NonNull PushMessage pushMessage, @Nullable NotificationChannelCompat notificationChannelCompat) {
        this.f36473c = pushMessage;
        this.f36474d = notificationChannelCompat;
    }
}
