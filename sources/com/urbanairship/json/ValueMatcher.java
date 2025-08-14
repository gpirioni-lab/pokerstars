package com.urbanairship.json;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.Predicate;
import com.urbanairship.json.matchers.ArrayContainsMatcher;
import com.urbanairship.json.matchers.ExactValueMatcher;
import com.urbanairship.json.matchers.NumberRangeMatcher;
import com.urbanairship.json.matchers.PresenceMatcher;
import com.urbanairship.json.matchers.VersionMatcher;
import com.urbanairship.util.IvyVersionMatcher;

public abstract class ValueMatcher implements JsonSerializable, Predicate<JsonSerializable> {
    protected ValueMatcher() {
    }

    @NonNull
    public static ValueMatcher newArrayContainsMatcher(@NonNull JsonPredicate jsonPredicate, int i10) {
        return new ArrayContainsMatcher(jsonPredicate, Integer.valueOf(i10));
    }

    @NonNull
    public static ValueMatcher newIsAbsentMatcher() {
        return new PresenceMatcher(false);
    }

    @NonNull
    public static ValueMatcher newIsPresentMatcher() {
        return new PresenceMatcher(true);
    }

    @NonNull
    public static ValueMatcher newNumberRangeMatcher(@Nullable Double d10, @Nullable Double d11) {
        if (d10 == null || d11 == null || d11.doubleValue() >= d10.doubleValue()) {
            return new NumberRangeMatcher(d10, d11);
        }
        throw new IllegalArgumentException();
    }

    @NonNull
    public static ValueMatcher newValueMatcher(@NonNull JsonValue jsonValue) {
        return new ExactValueMatcher(jsonValue);
    }

    @NonNull
    public static ValueMatcher newVersionMatcher(@NonNull String str) {
        return new VersionMatcher(IvyVersionMatcher.newMatcher(str));
    }

    @NonNull
    public static ValueMatcher parse(@Nullable JsonValue jsonValue) throws JsonException {
        JsonMap jsonMap;
        Double d10;
        if (jsonValue == null) {
            jsonMap = JsonMap.EMPTY_MAP;
        } else {
            jsonMap = jsonValue.optMap();
        }
        if (jsonMap.containsKey(ExactValueMatcher.EQUALS_VALUE_KEY)) {
            return newValueMatcher(jsonMap.opt(ExactValueMatcher.EQUALS_VALUE_KEY));
        }
        if (jsonMap.containsKey(NumberRangeMatcher.MIN_VALUE_KEY) || jsonMap.containsKey(NumberRangeMatcher.MAX_VALUE_KEY)) {
            Double d11 = null;
            if (jsonMap.containsKey(NumberRangeMatcher.MIN_VALUE_KEY)) {
                d10 = Double.valueOf(jsonMap.opt(NumberRangeMatcher.MIN_VALUE_KEY).getDouble(0.0d));
            } else {
                d10 = null;
            }
            if (jsonMap.containsKey(NumberRangeMatcher.MAX_VALUE_KEY)) {
                d11 = Double.valueOf(jsonMap.opt(NumberRangeMatcher.MAX_VALUE_KEY).getDouble(0.0d));
            }
            try {
                return newNumberRangeMatcher(d10, d11);
            } catch (Exception e10) {
                throw new JsonException("Invalid range matcher: " + jsonValue, e10);
            }
        } else if (jsonMap.containsKey(PresenceMatcher.IS_PRESENT_VALUE_KEY)) {
            if (jsonMap.opt(PresenceMatcher.IS_PRESENT_VALUE_KEY).getBoolean(false)) {
                return newIsPresentMatcher();
            }
            return newIsAbsentMatcher();
        } else if (jsonMap.containsKey(VersionMatcher.VERSION_KEY)) {
            try {
                return newVersionMatcher(jsonMap.opt(VersionMatcher.VERSION_KEY).optString());
            } catch (Exception e11) {
                throw new JsonException("Invalid version constraint: " + jsonMap.opt(VersionMatcher.VERSION_KEY), e11);
            }
        } else if (jsonMap.containsKey(VersionMatcher.ALTERNATE_VERSION_KEY)) {
            try {
                return newVersionMatcher(jsonMap.opt(VersionMatcher.ALTERNATE_VERSION_KEY).optString());
            } catch (Exception e12) {
                throw new JsonException("Invalid version constraint: " + jsonMap.opt(VersionMatcher.ALTERNATE_VERSION_KEY), e12);
            }
        } else if (jsonMap.containsKey(ArrayContainsMatcher.ARRAY_CONTAINS_KEY)) {
            JsonPredicate parse = JsonPredicate.parse(jsonMap.get(ArrayContainsMatcher.ARRAY_CONTAINS_KEY));
            if (!jsonMap.containsKey("index")) {
                return newArrayContainsMatcher(parse);
            }
            int i10 = jsonMap.opt("index").getInt(-1);
            if (i10 != -1) {
                return newArrayContainsMatcher(parse, i10);
            }
            throw new JsonException("Invalid index for array_contains matcher: " + jsonMap.get("index"));
        } else {
            throw new JsonException("Unknown value matcher: " + jsonValue);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean a(@Nullable JsonSerializable jsonSerializable, boolean z10) {
        JsonValue jsonValue;
        if (jsonSerializable == null) {
            jsonValue = JsonValue.NULL;
        } else {
            jsonValue = jsonSerializable.toJsonValue();
        }
        return b(jsonValue, z10);
    }

    /* access modifiers changed from: protected */
    public abstract boolean b(@NonNull JsonValue jsonValue, boolean z10);

    @NonNull
    public String toString() {
        return toJsonValue().toString();
    }

    @NonNull
    public static ValueMatcher newArrayContainsMatcher(@NonNull JsonPredicate jsonPredicate) {
        return new ArrayContainsMatcher(jsonPredicate, (Integer) null);
    }

    public boolean apply(@Nullable JsonSerializable jsonSerializable) {
        return a(jsonSerializable, false);
    }
}
