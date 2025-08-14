package com.urbanairship.push.notifications;

import android.content.Context;
import android.graphics.BitmapFactory;
import androidx.annotation.NonNull;
import androidx.core.app.a0;
import com.urbanairship.UALog;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.UAStringUtil;

public class PublicNotificationExtender implements a0.f {

    /* renamed from: a  reason: collision with root package name */
    private final Context f37693a;

    /* renamed from: b  reason: collision with root package name */
    private final NotificationArguments f37694b;

    /* renamed from: c  reason: collision with root package name */
    private int f37695c;

    /* renamed from: d  reason: collision with root package name */
    private int f37696d;

    /* renamed from: e  reason: collision with root package name */
    private int f37697e;

    public PublicNotificationExtender(@NonNull Context context, @NonNull NotificationArguments notificationArguments) {
        this.f37693a = context;
        this.f37694b = notificationArguments;
        this.f37696d = context.getApplicationInfo().icon;
    }

    @NonNull
    public a0.e extend(@NonNull a0.e eVar) {
        if (UAStringUtil.isEmpty(this.f37694b.getMessage().getPublicNotificationPayload())) {
            return eVar;
        }
        try {
            JsonMap optMap = JsonValue.parseString(this.f37694b.getMessage().getPublicNotificationPayload()).optMap();
            a0.e G = new a0.e(this.f37693a, this.f37694b.getNotificationChannelId()).p(optMap.opt("title").optString()).o(optMap.opt("alert").optString()).l(this.f37695c).h(true).G(this.f37696d);
            if (this.f37697e != 0) {
                G.w(BitmapFactory.decodeResource(this.f37693a.getResources(), this.f37697e));
            }
            if (optMap.containsKey("summary")) {
                G.J(optMap.opt("summary").optString());
            }
            eVar.E(G.c());
        } catch (JsonException e10) {
            UALog.e(e10, "Failed to parse public notification.", new Object[0]);
        }
        return eVar;
    }

    @NonNull
    public PublicNotificationExtender setAccentColor(int i10) {
        this.f37695c = i10;
        return this;
    }

    @NonNull
    public PublicNotificationExtender setLargeIcon(int i10) {
        this.f37697e = i10;
        return this;
    }

    @NonNull
    public PublicNotificationExtender setSmallIcon(int i10) {
        this.f37696d = i10;
        return this;
    }
}
