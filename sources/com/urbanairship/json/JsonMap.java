package com.urbanairship.json;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.UALog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONStringer;

public class JsonMap implements Iterable<Map.Entry<String, JsonValue>>, JsonSerializable {
    @NonNull
    public static final JsonMap EMPTY_MAP = new JsonMap((Map<String, JsonValue>) null);

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, JsonValue> f37447a;

    public static class Builder {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, JsonValue> f37448a;

        @NonNull
        public JsonMap build() {
            return new JsonMap(this.f37448a);
        }

        @NonNull
        public Builder put(@NonNull String str, @Nullable JsonSerializable jsonSerializable) {
            if (jsonSerializable == null) {
                this.f37448a.remove(str);
            } else {
                JsonValue jsonValue = jsonSerializable.toJsonValue();
                if (jsonValue.isNull()) {
                    this.f37448a.remove(str);
                } else {
                    this.f37448a.put(str, jsonValue);
                }
            }
            return this;
        }

        @NonNull
        public Builder putAll(@NonNull JsonMap jsonMap) {
            for (Map.Entry next : jsonMap.entrySet()) {
                put((String) next.getKey(), (JsonSerializable) next.getValue());
            }
            return this;
        }

        @NonNull
        public Builder putOpt(@NonNull String str, @Nullable Object obj) {
            put(str, (JsonSerializable) JsonValue.wrapOpt(obj));
            return this;
        }

        private Builder() {
            this.f37448a = new HashMap();
        }

        @NonNull
        public Builder put(@NonNull String str, @Nullable String str2) {
            if (str2 != null) {
                put(str, (JsonSerializable) JsonValue.wrap(str2));
            } else {
                this.f37448a.remove(str);
            }
            return this;
        }

        @NonNull
        public Builder put(@NonNull String str, boolean z10) {
            return put(str, (JsonSerializable) JsonValue.wrap(z10));
        }

        @NonNull
        public Builder put(@NonNull String str, int i10) {
            return put(str, (JsonSerializable) JsonValue.wrap(i10));
        }

        @NonNull
        public Builder put(@NonNull String str, long j10) {
            return put(str, (JsonSerializable) JsonValue.wrap(j10));
        }

        @NonNull
        public Builder put(@NonNull String str, double d10) {
            return put(str, (JsonSerializable) JsonValue.wrap(d10));
        }

        @NonNull
        public Builder put(@NonNull String str, char c10) {
            return put(str, (JsonSerializable) JsonValue.wrap(c10));
        }
    }

    public JsonMap(@Nullable Map<String, JsonValue> map) {
        HashMap hashMap;
        if (map == null) {
            hashMap = new HashMap();
        } else {
            hashMap = new HashMap(map);
        }
        this.f37447a = hashMap;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    /* access modifiers changed from: package-private */
    public void b(@NonNull JSONStringer jSONStringer) throws JSONException {
        jSONStringer.object();
        for (Map.Entry next : entrySet()) {
            jSONStringer.key((String) next.getKey());
            ((JsonValue) next.getValue()).f(jSONStringer);
        }
        jSONStringer.endObject();
    }

    public boolean containsKey(@NonNull String str) {
        return this.f37447a.containsKey(str);
    }

    public boolean containsValue(@NonNull JsonValue jsonValue) {
        return this.f37447a.containsValue(jsonValue);
    }

    @NonNull
    public Set<Map.Entry<String, JsonValue>> entrySet() {
        return this.f37447a.entrySet();
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof JsonMap) {
            return this.f37447a.equals(((JsonMap) obj).f37447a);
        }
        if (obj instanceof JsonValue) {
            return this.f37447a.equals(((JsonValue) obj).optMap().f37447a);
        }
        return false;
    }

    @Nullable
    public JsonValue get(@NonNull String str) {
        return this.f37447a.get(str);
    }

    @NonNull
    public Map<String, JsonValue> getMap() {
        return new HashMap(this.f37447a);
    }

    public int hashCode() {
        return this.f37447a.hashCode();
    }

    public boolean isEmpty() {
        return this.f37447a.isEmpty();
    }

    @NonNull
    public Iterator<Map.Entry<String, JsonValue>> iterator() {
        return entrySet().iterator();
    }

    @NonNull
    public Set<String> keySet() {
        return this.f37447a.keySet();
    }

    @NonNull
    public JsonValue opt(@NonNull String str) {
        JsonValue jsonValue = get(str);
        if (jsonValue != null) {
            return jsonValue;
        }
        return JsonValue.NULL;
    }

    @NonNull
    public JsonValue require(@NonNull String str) throws JsonException {
        JsonValue jsonValue = get(str);
        if (jsonValue != null) {
            return jsonValue;
        }
        throw new JsonException("Expected value for key: " + str);
    }

    public int size() {
        return this.f37447a.size();
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonValue.wrap((JsonSerializable) this);
    }

    @NonNull
    public String toString() {
        try {
            JSONStringer jSONStringer = new JSONStringer();
            b(jSONStringer);
            return jSONStringer.toString();
        } catch (StringIndexOutOfBoundsException | JSONException e10) {
            UALog.e(e10, "JsonMap - Failed to create JSON String.", new Object[0]);
            return "";
        }
    }

    @NonNull
    public Collection<JsonValue> values() {
        return new ArrayList(this.f37447a.values());
    }
}
