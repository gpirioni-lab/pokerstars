package com.urbanairship.push.notifications;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.a0;
import com.urbanairship.UALog;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import com.urbanairship.push.PushMessage;
import com.urbanairship.util.UAStringUtil;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;

public class StyleNotificationExtender implements a0.f {

    /* renamed from: a  reason: collision with root package name */
    private final PushMessage f37698a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f37699b;

    /* renamed from: c  reason: collision with root package name */
    private a0.h f37700c;

    public StyleNotificationExtender(@NonNull Context context, @NonNull PushMessage pushMessage) {
        this.f37699b = context.getApplicationContext();
        this.f37698a = pushMessage;
    }

    private boolean a(@NonNull a0.e eVar, @NonNull JsonMap jsonMap) {
        a0.b bVar = new a0.b();
        String string = jsonMap.opt("title").getString();
        String string2 = jsonMap.opt("summary").getString();
        try {
            Bitmap fetchBigImage = NotificationUtils.fetchBigImage(this.f37699b, new URL(jsonMap.opt("big_picture").optString()));
            if (fetchBigImage == null) {
                return false;
            }
            bVar.i(fetchBigImage);
            bVar.h((Bitmap) null);
            eVar.w(fetchBigImage);
            if (!UAStringUtil.isEmpty(string)) {
                bVar.j(string);
            }
            if (!UAStringUtil.isEmpty(string2)) {
                bVar.k(string2);
            }
            eVar.I(bVar);
            return true;
        } catch (MalformedURLException e10) {
            UALog.e(e10, "Malformed big picture URL.", new Object[0]);
            return false;
        }
    }

    private boolean b(@NonNull a0.e eVar, @NonNull JsonMap jsonMap) {
        a0.c cVar = new a0.c();
        String string = jsonMap.opt("title").getString();
        String string2 = jsonMap.opt("summary").getString();
        String string3 = jsonMap.opt("big_text").getString();
        if (!UAStringUtil.isEmpty(string3)) {
            cVar.h(string3);
        }
        if (!UAStringUtil.isEmpty(string)) {
            cVar.i(string);
        }
        if (!UAStringUtil.isEmpty(string2)) {
            cVar.j(string2);
        }
        eVar.I(cVar);
        return true;
    }

    private void c(@NonNull a0.e eVar, @NonNull JsonMap jsonMap) {
        a0.g gVar = new a0.g();
        String string = jsonMap.opt("title").getString();
        String string2 = jsonMap.opt("summary").getString();
        Iterator<JsonValue> it = jsonMap.opt("lines").optList().iterator();
        while (it.hasNext()) {
            String string3 = it.next().getString();
            if (!UAStringUtil.isEmpty(string3)) {
                gVar.h(string3);
            }
        }
        if (!UAStringUtil.isEmpty(string)) {
            gVar.i(string);
        }
        if (!UAStringUtil.isEmpty(string2)) {
            gVar.j(string2);
        }
        eVar.I(gVar);
    }

    private boolean d(@NonNull a0.e eVar) {
        String stylePayload = this.f37698a.getStylePayload();
        if (stylePayload == null) {
            return false;
        }
        try {
            JsonMap optMap = JsonValue.parseString(stylePayload).optMap();
            String optString = optMap.opt(SessionDescription.ATTR_TYPE).optString();
            optString.hashCode();
            char c10 = 65535;
            switch (optString.hashCode()) {
                case 100344454:
                    if (optString.equals("inbox")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 735420684:
                    if (optString.equals("big_text")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 1129611455:
                    if (optString.equals("big_picture")) {
                        c10 = 2;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    c(eVar, optMap);
                    return true;
                case 1:
                    b(eVar, optMap);
                    return true;
                case 2:
                    return a(eVar, optMap);
                default:
                    UALog.e("Unrecognized notification style type: %s", optString);
                    return false;
            }
        } catch (JsonException e10) {
            UALog.e(e10, "Failed to parse notification style payload.", new Object[0]);
            return false;
        }
    }

    @NonNull
    public a0.e extend(@NonNull a0.e eVar) {
        a0.h hVar;
        if (!d(eVar) && (hVar = this.f37700c) != null) {
            eVar.I(hVar);
        }
        return eVar;
    }

    @NonNull
    public StyleNotificationExtender setDefaultStyle(@Nullable a0.h hVar) {
        this.f37700c = hVar;
        return this;
    }
}
