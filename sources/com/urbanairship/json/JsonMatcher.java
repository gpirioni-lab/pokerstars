package com.urbanairship.json;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.Predicate;
import java.util.ArrayList;
import java.util.List;

public class JsonMatcher implements JsonSerializable, Predicate<JsonSerializable> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f37449a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f37450b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final ValueMatcher f37451c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final Boolean f37452d;

    public static class Builder {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public ValueMatcher f37453a;
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        public List<String> f37454b;
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        public String f37455c;
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        public Boolean f37456d;

        @NonNull
        public JsonMatcher build() {
            return new JsonMatcher(this);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public Builder e(boolean z10) {
            this.f37456d = Boolean.valueOf(z10);
            return this;
        }

        @NonNull
        public Builder setKey(@Nullable String str) {
            this.f37455c = str;
            return this;
        }

        @NonNull
        public Builder setScope(@Nullable List<String> list) {
            ArrayList arrayList = new ArrayList();
            this.f37454b = arrayList;
            if (list != null) {
                arrayList.addAll(list);
            }
            return this;
        }

        @NonNull
        public Builder setValueMatcher(@Nullable ValueMatcher valueMatcher) {
            this.f37453a = valueMatcher;
            return this;
        }

        private Builder() {
            this.f37454b = new ArrayList(1);
        }

        @NonNull
        public Builder setScope(@NonNull String str) {
            ArrayList arrayList = new ArrayList();
            this.f37454b = arrayList;
            arrayList.add(str);
            return this;
        }
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    @NonNull
    public static JsonMatcher parse(@Nullable JsonValue jsonValue) throws JsonException {
        if (jsonValue == null || !jsonValue.isJsonMap() || jsonValue.optMap().isEmpty()) {
            throw new JsonException("Unable to parse empty JsonValue: " + jsonValue);
        }
        JsonMap optMap = jsonValue.optMap();
        if (optMap.containsKey("value")) {
            Builder valueMatcher = newBuilder().setKey(optMap.opt("key").getString()).setValueMatcher(ValueMatcher.parse(optMap.get("value")));
            JsonValue opt = optMap.opt("scope");
            if (opt.isString()) {
                valueMatcher.setScope(opt.optString());
            } else if (opt.isJsonList()) {
                ArrayList arrayList = new ArrayList();
                for (JsonValue string : opt.optList().getList()) {
                    arrayList.add(string.getString());
                }
                valueMatcher.setScope((List<String>) arrayList);
            }
            if (optMap.containsKey("ignore_case")) {
                valueMatcher.e(optMap.opt("ignore_case").getBoolean(false));
            }
            return valueMatcher.build();
        }
        throw new JsonException("JsonMatcher must contain a value matcher.");
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        JsonMatcher jsonMatcher = (JsonMatcher) obj;
        String str = this.f37449a;
        if (str == null ? jsonMatcher.f37449a != null : !str.equals(jsonMatcher.f37449a)) {
            return false;
        }
        if (!this.f37450b.equals(jsonMatcher.f37450b)) {
            return false;
        }
        Boolean bool = this.f37452d;
        if (bool == null ? jsonMatcher.f37452d == null : bool.equals(jsonMatcher.f37452d)) {
            return this.f37451c.equals(jsonMatcher.f37451c);
        }
        return false;
    }

    public int hashCode() {
        int i10;
        String str = this.f37449a;
        int i11 = 0;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int hashCode = ((((i10 * 31) + this.f37450b.hashCode()) * 31) + this.f37451c.hashCode()) * 31;
        Boolean bool = this.f37452d;
        if (bool != null) {
            i11 = bool.hashCode();
        }
        return hashCode + i11;
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonMap.newBuilder().putOpt("key", this.f37449a).putOpt("scope", this.f37450b).put("value", (JsonSerializable) this.f37451c).putOpt("ignore_case", this.f37452d).build().toJsonValue();
    }

    private JsonMatcher(@NonNull Builder builder) {
        this.f37449a = builder.f37455c;
        this.f37450b = builder.f37454b;
        this.f37451c = builder.f37453a == null ? ValueMatcher.newIsPresentMatcher() : builder.f37453a;
        this.f37452d = builder.f37456d;
    }

    public boolean apply(@Nullable JsonSerializable jsonSerializable) {
        JsonValue jsonValue = jsonSerializable == null ? JsonValue.NULL : jsonSerializable.toJsonValue();
        for (String opt : this.f37450b) {
            jsonValue = jsonValue.optMap().opt(opt);
            if (jsonValue.isNull()) {
                break;
            }
        }
        if (this.f37449a != null) {
            jsonValue = jsonValue.optMap().opt(this.f37449a);
        }
        ValueMatcher valueMatcher = this.f37451c;
        Boolean bool = this.f37452d;
        return valueMatcher.b(jsonValue, bool != null && bool.booleanValue());
    }
}
