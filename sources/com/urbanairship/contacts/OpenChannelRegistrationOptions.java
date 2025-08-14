package com.urbanairship.contacts;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import java.util.HashMap;
import java.util.Map;

public class OpenChannelRegistrationOptions implements JsonSerializable {
    public static final String IDENTIFIERS_KEY = "identifiers";
    public static final String PLATFORM_NAME_KEY = "platform_name";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final String f37208a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, String> f37209b;

    private OpenChannelRegistrationOptions(@NonNull String str, @Nullable Map<String, String> map) {
        this.f37208a = str;
        this.f37209b = map;
    }

    static OpenChannelRegistrationOptions a(@NonNull JsonValue jsonValue) throws JsonException {
        HashMap hashMap;
        String requireString = jsonValue.optMap().opt(PLATFORM_NAME_KEY).requireString();
        JsonMap map = jsonValue.optMap().opt(IDENTIFIERS_KEY).getMap();
        if (map != null) {
            hashMap = new HashMap();
            for (Map.Entry next : map.entrySet()) {
                hashMap.put((String) next.getKey(), ((JsonValue) next.getValue()).requireString());
            }
        } else {
            hashMap = null;
        }
        return new OpenChannelRegistrationOptions(requireString, hashMap);
    }

    public static OpenChannelRegistrationOptions options(@NonNull String str, @Nullable Map<String, String> map) {
        return new OpenChannelRegistrationOptions(str, map);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Map<String, String> b() {
        return this.f37209b;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public String c() {
        return this.f37208a;
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonMap.newBuilder().put(PLATFORM_NAME_KEY, this.f37208a).putOpt(IDENTIFIERS_KEY, this.f37209b).build().toJsonValue();
    }

    public static OpenChannelRegistrationOptions options(@NonNull String str) {
        return new OpenChannelRegistrationOptions(str, (Map<String, String>) null);
    }
}
