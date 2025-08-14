package com.urbanairship.contacts;

import androidx.annotation.NonNull;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;

public class SmsRegistrationOptions implements JsonSerializable {
    public static final String SENDER_ID_KEY = "sender_id";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final String f37216a;

    private SmsRegistrationOptions(@NonNull String str) {
        this.f37216a = str;
    }

    @NonNull
    static SmsRegistrationOptions a(@NonNull JsonValue jsonValue) throws JsonException {
        return new SmsRegistrationOptions(jsonValue.optMap().opt(SENDER_ID_KEY).requireString());
    }

    @NonNull
    public static SmsRegistrationOptions options(@NonNull String str) {
        return new SmsRegistrationOptions(str);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public String b() {
        return this.f37216a;
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonMap.newBuilder().put(SENDER_ID_KEY, this.f37216a).build().toJsonValue();
    }
}
