package com.urbanairship.json;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.Predicate;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class JsonPredicate implements JsonSerializable, Predicate<JsonSerializable> {
    @NonNull
    public static final String AND_PREDICATE_TYPE = "and";
    @NonNull
    public static final String NOT_PREDICATE_TYPE = "not";
    @NonNull
    public static final String OR_PREDICATE_TYPE = "or";

    /* renamed from: a  reason: collision with root package name */
    private final List<Predicate<JsonSerializable>> f37457a;

    /* renamed from: b  reason: collision with root package name */
    private final String f37458b;

    public static class Builder {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public String f37459a = JsonPredicate.OR_PREDICATE_TYPE;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final List<Predicate<JsonSerializable>> f37460b = new ArrayList();

        @NonNull
        public Builder addMatcher(@NonNull JsonMatcher jsonMatcher) {
            this.f37460b.add(jsonMatcher);
            return this;
        }

        @NonNull
        public Builder addPredicate(@NonNull JsonPredicate jsonPredicate) {
            this.f37460b.add(jsonPredicate);
            return this;
        }

        @NonNull
        public JsonPredicate build() {
            if (this.f37459a.equals(JsonPredicate.NOT_PREDICATE_TYPE) && this.f37460b.size() > 1) {
                throw new IllegalArgumentException("`NOT` predicate type only supports a single matcher or predicate.");
            } else if (!this.f37460b.isEmpty()) {
                return new JsonPredicate(this);
            } else {
                throw new IllegalArgumentException("Predicate must contain at least 1 matcher or child predicate.");
            }
        }

        @NonNull
        public Builder setPredicateType(@NonNull String str) {
            this.f37459a = str;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface PredicateType {
    }

    @Nullable
    private static String a(@NonNull JsonMap jsonMap) {
        if (jsonMap.containsKey(AND_PREDICATE_TYPE)) {
            return AND_PREDICATE_TYPE;
        }
        if (jsonMap.containsKey(OR_PREDICATE_TYPE)) {
            return OR_PREDICATE_TYPE;
        }
        if (jsonMap.containsKey(NOT_PREDICATE_TYPE)) {
            return NOT_PREDICATE_TYPE;
        }
        return null;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    @NonNull
    public static JsonPredicate parse(@Nullable JsonValue jsonValue) throws JsonException {
        if (jsonValue == null || !jsonValue.isJsonMap() || jsonValue.optMap().isEmpty()) {
            throw new JsonException("Unable to parse empty JsonValue: " + jsonValue);
        }
        JsonMap optMap = jsonValue.optMap();
        Builder newBuilder = newBuilder();
        String a10 = a(optMap);
        if (a10 != null) {
            newBuilder.setPredicateType(a10);
            Iterator<JsonValue> it = optMap.opt(a10).optList().iterator();
            while (it.hasNext()) {
                JsonValue next = it.next();
                if (next.isJsonMap()) {
                    if (a(next.optMap()) != null) {
                        newBuilder.addPredicate(parse(next));
                    } else {
                        newBuilder.addMatcher(JsonMatcher.parse(next));
                    }
                }
            }
        } else {
            newBuilder.addMatcher(JsonMatcher.parse(jsonValue));
        }
        try {
            return newBuilder.build();
        } catch (IllegalArgumentException e10) {
            throw new JsonException("Unable to parse JsonPredicate.", e10);
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        JsonPredicate jsonPredicate = (JsonPredicate) obj;
        List<Predicate<JsonSerializable>> list = this.f37457a;
        if (list == null ? jsonPredicate.f37457a != null : !list.equals(jsonPredicate.f37457a)) {
            return false;
        }
        String str = this.f37458b;
        String str2 = jsonPredicate.f37458b;
        if (str != null) {
            return str.equals(str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10;
        List<Predicate<JsonSerializable>> list = this.f37457a;
        int i11 = 0;
        if (list != null) {
            i10 = list.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 * 31;
        String str = this.f37458b;
        if (str != null) {
            i11 = str.hashCode();
        }
        return i12 + i11;
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonMap.newBuilder().put(this.f37458b, (JsonSerializable) JsonValue.wrapOpt(this.f37457a)).build().toJsonValue();
    }

    private JsonPredicate(Builder builder) {
        this.f37457a = builder.f37460b;
        this.f37458b = builder.f37459a;
    }

    public boolean apply(@Nullable JsonSerializable jsonSerializable) {
        if (this.f37457a.size() == 0) {
            return true;
        }
        String str = this.f37458b;
        char c10 = 65535;
        int hashCode = str.hashCode();
        if (hashCode != 3555) {
            if (hashCode != 96727) {
                if (hashCode == 109267 && str.equals(NOT_PREDICATE_TYPE)) {
                    c10 = 0;
                }
            } else if (str.equals(AND_PREDICATE_TYPE)) {
                c10 = 1;
            }
        } else if (str.equals(OR_PREDICATE_TYPE)) {
            c10 = 2;
        }
        if (c10 == 0) {
            return !this.f37457a.get(0).apply(jsonSerializable);
        }
        if (c10 != 1) {
            for (Predicate<JsonSerializable> apply : this.f37457a) {
                if (apply.apply(jsonSerializable)) {
                    return true;
                }
            }
            return false;
        }
        for (Predicate<JsonSerializable> apply2 : this.f37457a) {
            if (!apply2.apply(jsonSerializable)) {
                return false;
            }
        }
        return true;
    }
}
