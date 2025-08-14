package com.urbanairship.push;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.urbanairship.BuildConfig;
import com.urbanairship.UALog;
import com.urbanairship.actions.ActionValue;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.UAMathUtil;
import com.urbanairship.util.UAStringUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class PushMessage implements Parcelable, JsonSerializable {
    @NonNull
    public static final Parcelable.Creator<PushMessage> CREATOR = new a();
    @NonNull
    public static final String EXTRA_ACTIONS = "com.urbanairship.actions";
    @NonNull
    public static final String EXTRA_ALERT = "com.urbanairship.push.ALERT";
    @NonNull
    public static final String EXTRA_CATEGORY = "com.urbanairship.category";
    @NonNull
    public static final String EXTRA_DELIVERY_PRIORITY = "com.urbanairship.priority";
    @NonNull
    public static final String EXTRA_EXPIRATION = "com.urbanairship.push.EXPIRATION";
    @NonNull
    public static final String EXTRA_FOREGROUND_DISPLAY = "com.urbanairship.foreground_display";
    @NonNull
    public static final String EXTRA_ICON = "com.urbanairship.icon";
    @NonNull
    public static final String EXTRA_ICON_COLOR = "com.urbanairship.icon_color";
    @NonNull
    public static final String EXTRA_INTERACTIVE_ACTIONS = "com.urbanairship.interactive_actions";
    @NonNull
    public static final String EXTRA_INTERACTIVE_TYPE = "com.urbanairship.interactive_type";
    @NonNull
    public static final String EXTRA_IN_APP_MESSAGE = "com.urbanairship.in_app";
    @NonNull
    public static final String EXTRA_LIVE_UPDATE = "com.urbanairship.live_update";
    @NonNull
    public static final String EXTRA_LOCAL_ONLY = "com.urbanairship.local_only";
    @NonNull
    public static final String EXTRA_METADATA = "com.urbanairship.metadata";
    @NonNull
    public static final String EXTRA_NOTIFICATION_CHANNEL = "com.urbanairship.notification_channel";
    @NonNull
    public static final String EXTRA_NOTIFICATION_TAG = "com.urbanairship.notification_tag";
    @NonNull
    public static final String EXTRA_PRIORITY = "com.urbanairship.priority";
    @NonNull
    public static final String EXTRA_PUBLIC_NOTIFICATION = "com.urbanairship.public_notification";
    @NonNull
    public static final String EXTRA_PUSH_ID = "com.urbanairship.push.CANONICAL_PUSH_ID";
    @NonNull
    public static final String EXTRA_RICH_PUSH_ID = "_uamid";
    @NonNull
    public static final String EXTRA_SEND_ID = "com.urbanairship.push.PUSH_ID";
    @NonNull
    @Deprecated
    public static final String EXTRA_SOUND = "com.urbanairship.sound";
    @NonNull
    public static final String EXTRA_STYLE = "com.urbanairship.style";
    @NonNull
    public static final String EXTRA_SUMMARY = "com.urbanairship.summary";
    @NonNull
    public static final String EXTRA_TITLE = "com.urbanairship.title";
    @NonNull
    public static final String EXTRA_VISIBILITY = "com.urbanairship.visibility";
    @NonNull
    public static final String EXTRA_WEARABLE = "com.urbanairship.wearable";
    @NonNull
    public static final String PRIORITY_HIGH = "high";
    @VisibleForTesting
    public static final String REMOTE_DATA_UPDATE_KEY = "com.urbanairship.remote-data.update";

    /* renamed from: a  reason: collision with root package name */
    private Bundle f37533a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, String> f37534b;

    /* renamed from: c  reason: collision with root package name */
    private Uri f37535c = null;

    class a implements Parcelable.Creator<PushMessage> {
        a() {
        }

        @NonNull
        /* renamed from: a */
        public PushMessage createFromParcel(@NonNull Parcel parcel) {
            Bundle readBundle = parcel.readBundle(PushMessage.class.getClassLoader());
            if (readBundle == null) {
                readBundle = new Bundle();
            }
            return new PushMessage(readBundle);
        }

        @NonNull
        /* renamed from: b */
        public PushMessage[] newArray(int i10) {
            return new PushMessage[i10];
        }
    }

    public PushMessage(@NonNull Bundle bundle) {
        this.f37533a = bundle;
        this.f37534b = new HashMap();
        for (String next : bundle.keySet()) {
            Object obj = bundle.get(next);
            if (obj != null) {
                this.f37534b.put(next, String.valueOf(obj));
            }
        }
    }

    @Nullable
    public static PushMessage fromIntent(@Nullable Intent intent) {
        if (intent == null) {
            return null;
        }
        try {
            Bundle bundleExtra = intent.getBundleExtra(PushManager.EXTRA_PUSH_MESSAGE_BUNDLE);
            if (bundleExtra == null) {
                return null;
            }
            return new PushMessage(bundleExtra);
        } catch (BadParcelableException e10) {
            UALog.e(e10, "Failed to parse push message from intent.", new Object[0]);
            return null;
        }
    }

    @NonNull
    public static PushMessage fromJsonValue(@NonNull JsonValue jsonValue) {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : jsonValue.optMap().entrySet()) {
            if (((JsonValue) next.getValue()).isString()) {
                hashMap.put((String) next.getKey(), ((JsonValue) next.getValue()).optString());
            } else {
                hashMap.put((String) next.getKey(), ((JsonValue) next.getValue()).toString());
            }
        }
        return new PushMessage((Map<String, String>) hashMap);
    }

    /* access modifiers changed from: package-private */
    public boolean a() {
        String str = this.f37534b.get(EXTRA_EXPIRATION);
        if (!UAStringUtil.isEmpty(str)) {
            UALog.v("Notification expiration time is \"%s\"", str);
            try {
                if (Long.parseLong(str) * 1000 < System.currentTimeMillis()) {
                    return true;
                }
            } catch (NumberFormatException e10) {
                UALog.d(e10, "Ignoring malformed expiration time.", new Object[0]);
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean b() {
        return this.f37534b.containsKey("com.urbanairship.push.PING");
    }

    public boolean containsAirshipKeys() {
        for (String startsWith : this.f37534b.keySet()) {
            if (startsWith.startsWith(BuildConfig.LIBRARY_PACKAGE_NAME)) {
                return true;
            }
        }
        return false;
    }

    public boolean containsKey(@NonNull String str) {
        return this.f37534b.containsKey(str);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f37534b.equals(((PushMessage) obj).f37534b);
    }

    @NonNull
    public Map<String, ActionValue> getActions() {
        String str = this.f37534b.get(EXTRA_ACTIONS);
        HashMap hashMap = new HashMap();
        try {
            JsonMap map = JsonValue.parseString(str).getMap();
            if (map != null) {
                Iterator<Map.Entry<String, JsonValue>> it = map.iterator();
                while (it.hasNext()) {
                    Map.Entry next = it.next();
                    hashMap.put((String) next.getKey(), new ActionValue((JsonValue) next.getValue()));
                }
            }
            if (!UAStringUtil.isEmpty(getRichPushMessageId())) {
                hashMap.put("^mc", ActionValue.wrap(getRichPushMessageId()));
            }
            return hashMap;
        } catch (JsonException unused) {
            UALog.e("Unable to parse action payload: %s", str);
            return hashMap;
        }
    }

    @Nullable
    public String getAlert() {
        return this.f37534b.get(EXTRA_ALERT);
    }

    @Nullable
    public String getCanonicalPushId() {
        return this.f37534b.get(EXTRA_PUSH_ID);
    }

    @Nullable
    public String getCategory() {
        return this.f37534b.get(EXTRA_CATEGORY);
    }

    @Nullable
    public String getExtra(@NonNull String str) {
        return this.f37534b.get(str);
    }

    public int getIcon(@NonNull Context context, int i10) {
        String str = this.f37534b.get(EXTRA_ICON);
        if (str != null) {
            int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
            if (identifier != 0) {
                return identifier;
            }
            UALog.w("PushMessage - unable to find icon drawable with name: %s. Using default icon: %s", str, Integer.valueOf(i10));
        }
        return i10;
    }

    public int getIconColor(int i10) {
        String str = this.f37534b.get(EXTRA_ICON_COLOR);
        if (str != null) {
            try {
                return Color.parseColor(str);
            } catch (IllegalArgumentException unused) {
                UALog.w("Unrecognized icon color string: %s. Using default color: %s", str, Integer.valueOf(i10));
            }
        }
        return i10;
    }

    @Nullable
    public String getInteractiveActionsPayload() {
        return this.f37534b.get(EXTRA_INTERACTIVE_ACTIONS);
    }

    @Nullable
    public String getInteractiveNotificationType() {
        return this.f37534b.get(EXTRA_INTERACTIVE_TYPE);
    }

    @Nullable
    public String getLiveUpdatePayload() {
        return this.f37534b.get(EXTRA_LIVE_UPDATE);
    }

    @Nullable
    public String getMetadata() {
        return this.f37534b.get(EXTRA_METADATA);
    }

    @Nullable
    public String getNotificationChannel() {
        return this.f37534b.get(EXTRA_NOTIFICATION_CHANNEL);
    }

    @Nullable
    public String getNotificationTag() {
        return this.f37534b.get(EXTRA_NOTIFICATION_TAG);
    }

    public int getPriority() {
        try {
            String str = this.f37534b.get("com.urbanairship.priority");
            if (UAStringUtil.isEmpty(str)) {
                return 0;
            }
            return UAMathUtil.constrain(Integer.parseInt(str), -2, 2);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    @Nullable
    public String getPublicNotificationPayload() {
        return this.f37534b.get(EXTRA_PUBLIC_NOTIFICATION);
    }

    @NonNull
    public Bundle getPushBundle() {
        if (this.f37533a == null) {
            this.f37533a = new Bundle();
            for (Map.Entry next : this.f37534b.entrySet()) {
                this.f37533a.putString((String) next.getKey(), (String) next.getValue());
            }
        }
        return this.f37533a;
    }

    @Nullable
    public String getRichPushMessageId() {
        return this.f37534b.get(EXTRA_RICH_PUSH_ID);
    }

    @Nullable
    public String getSendId() {
        return this.f37534b.get(EXTRA_SEND_ID);
    }

    @Deprecated
    @Nullable
    public Uri getSound(@NonNull Context context) {
        if (this.f37535c == null && this.f37534b.get(EXTRA_SOUND) != null) {
            String str = this.f37534b.get(EXTRA_SOUND);
            int identifier = context.getResources().getIdentifier(str, "raw", context.getPackageName());
            if (identifier != 0) {
                this.f37535c = Uri.parse("android.resource://" + context.getPackageName() + "/" + identifier);
            } else if (!StyleConstants.SystemFontNames.DEFAULT.equals(str)) {
                UALog.w("PushMessage - unable to find notification sound with name: %s", str);
            }
        }
        return this.f37535c;
    }

    @Nullable
    public String getStylePayload() {
        return this.f37534b.get(EXTRA_STYLE);
    }

    @Nullable
    public String getSummary() {
        return this.f37534b.get(EXTRA_SUMMARY);
    }

    @Nullable
    public String getTitle() {
        return this.f37534b.get(EXTRA_TITLE);
    }

    public int getVisibility() {
        try {
            String str = this.f37534b.get(EXTRA_VISIBILITY);
            if (UAStringUtil.isEmpty(str)) {
                return 1;
            }
            return UAMathUtil.constrain(Integer.parseInt(str), -1, 1);
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    @Nullable
    public String getWearablePayload() {
        return this.f37534b.get(EXTRA_WEARABLE);
    }

    public int hashCode() {
        return this.f37534b.hashCode();
    }

    public boolean isAccengagePush() {
        return this.f37534b.containsKey("a4sid");
    }

    public boolean isAccengageVisiblePush() {
        return this.f37534b.containsKey("a4scontent");
    }

    public boolean isAirshipPush() {
        return this.f37534b.containsKey(EXTRA_SEND_ID) || this.f37534b.containsKey(EXTRA_PUSH_ID) || this.f37534b.containsKey(EXTRA_METADATA);
    }

    @Nullable
    public boolean isForegroundDisplayable() {
        String str = this.f37534b.get(EXTRA_FOREGROUND_DISPLAY);
        if (str != null) {
            return Boolean.parseBoolean(str);
        }
        return true;
    }

    public boolean isLocalOnly() {
        return Boolean.parseBoolean(this.f37534b.get(EXTRA_LOCAL_ONLY));
    }

    public boolean isRemoteDataUpdate() {
        return this.f37534b.containsKey(REMOTE_DATA_UPDATE_KEY);
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonValue.wrapOpt(this.f37534b);
    }

    @NonNull
    public String toString() {
        return this.f37534b.toString();
    }

    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeBundle(getPushBundle());
    }

    @NonNull
    public String getExtra(@NonNull String str, @NonNull String str2) {
        String extra = getExtra(str);
        return extra == null ? str2 : extra;
    }

    @Nullable
    public String getNotificationChannel(@Nullable String str) {
        String str2 = this.f37534b.get(EXTRA_NOTIFICATION_CHANNEL);
        return str2 == null ? str : str2;
    }

    public PushMessage(@NonNull Map<String, String> map) {
        this.f37534b = new HashMap(map);
    }
}
