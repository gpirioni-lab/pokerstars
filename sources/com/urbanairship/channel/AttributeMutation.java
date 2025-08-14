package com.urbanairship.channel;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.UALog;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.DateUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public class AttributeMutation implements JsonSerializable {
    public static final String ATTRIBUTE_ACTION_REMOVE = "remove";
    public static final String ATTRIBUTE_ACTION_SET = "set";
    public final String action;
    public final String name;
    public final String timestamp;
    public final JsonValue value;

    AttributeMutation(@NonNull String str, @NonNull String str2, @Nullable JsonValue jsonValue, @Nullable String str3) {
        this.action = str;
        this.name = str2;
        this.value = jsonValue;
        this.timestamp = str3;
    }

    @NonNull
    static AttributeMutation a(@NonNull JsonValue jsonValue) throws JsonException {
        JsonMap optMap = jsonValue.optMap();
        String string = optMap.opt("action").getString();
        String string2 = optMap.opt("key").getString();
        JsonValue jsonValue2 = optMap.get("value");
        String string3 = optMap.opt("timestamp").getString();
        if (string != null && string2 != null && (jsonValue2 == null || b(jsonValue2))) {
            return new AttributeMutation(string, string2, jsonValue2, string3);
        }
        throw new JsonException("Invalid attribute mutation: " + optMap);
    }

    private static boolean b(@NonNull JsonValue jsonValue) {
        return !jsonValue.isNull() && !jsonValue.isJsonList() && !jsonValue.isJsonMap() && !jsonValue.isBoolean();
    }

    @NonNull
    public static List<AttributeMutation> collapseMutations(@NonNull List<AttributeMutation> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList<AttributeMutation> arrayList2 = new ArrayList<>(list);
        Collections.reverse(arrayList2);
        HashSet hashSet = new HashSet();
        for (AttributeMutation attributeMutation : arrayList2) {
            if (!hashSet.contains(attributeMutation.name)) {
                arrayList.add(0, attributeMutation);
                hashSet.add(attributeMutation.name);
            }
        }
        return arrayList;
    }

    @NonNull
    public static List<AttributeMutation> fromJsonList(@NonNull JsonList jsonList) {
        ArrayList arrayList = new ArrayList();
        Iterator<JsonValue> it = jsonList.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(a(it.next()));
            } catch (JsonException e10) {
                UALog.e(e10, "Invalid attribute.", new Object[0]);
            }
        }
        return arrayList;
    }

    @NonNull
    public static AttributeMutation newRemoveAttributeMutation(@NonNull String str, long j10) {
        return new AttributeMutation("remove", str, (JsonValue) null, DateUtils.createIso8601TimeStamp(j10));
    }

    @NonNull
    public static AttributeMutation newSetAttributeMutation(@NonNull String str, @NonNull JsonValue jsonValue, long j10) {
        if (!jsonValue.isNull() && !jsonValue.isJsonList() && !jsonValue.isJsonMap() && !jsonValue.isBoolean()) {
            return new AttributeMutation(ATTRIBUTE_ACTION_SET, str, jsonValue, DateUtils.createIso8601TimeStamp(j10));
        }
        throw new IllegalArgumentException("Invalid attribute value: " + jsonValue);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AttributeMutation attributeMutation = (AttributeMutation) obj;
        if (!this.action.equals(attributeMutation.action) || !this.name.equals(attributeMutation.name)) {
            return false;
        }
        JsonValue jsonValue = this.value;
        if (jsonValue == null ? attributeMutation.value == null : jsonValue.equals(attributeMutation.value)) {
            return this.timestamp.equals(attributeMutation.timestamp);
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int hashCode = ((this.action.hashCode() * 31) + this.name.hashCode()) * 31;
        JsonValue jsonValue = this.value;
        if (jsonValue != null) {
            i10 = jsonValue.hashCode();
        } else {
            i10 = 0;
        }
        return ((hashCode + i10) * 31) + this.timestamp.hashCode();
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonMap.newBuilder().put("action", this.action).put("key", this.name).put("value", (JsonSerializable) this.value).put("timestamp", this.timestamp).build().toJsonValue();
    }

    public String toString() {
        return "AttributeMutation{action='" + this.action + '\'' + ", name='" + this.name + '\'' + ", value=" + this.value + ", timestamp='" + this.timestamp + '\'' + '}';
    }
}
