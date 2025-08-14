package com.urbanairship.json.matchers;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import com.urbanairship.json.ValueMatcher;

public class NumberRangeMatcher extends ValueMatcher {
    @NonNull
    public static final String MAX_VALUE_KEY = "at_most";
    @NonNull
    public static final String MIN_VALUE_KEY = "at_least";
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Double f37465a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Double f37466b;

    public NumberRangeMatcher(@Nullable Double d10, @Nullable Double d11) {
        this.f37465a = d10;
        this.f37466b = d11;
    }

    /* access modifiers changed from: protected */
    public boolean b(@NonNull JsonValue jsonValue, boolean z10) {
        if (this.f37465a != null && (!jsonValue.isNumber() || jsonValue.getDouble(0.0d) < this.f37465a.doubleValue())) {
            return false;
        }
        if (this.f37466b == null || (jsonValue.isNumber() && jsonValue.getDouble(0.0d) <= this.f37466b.doubleValue())) {
            return true;
        }
        return false;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NumberRangeMatcher numberRangeMatcher = (NumberRangeMatcher) obj;
        Double d10 = this.f37465a;
        if (d10 == null ? numberRangeMatcher.f37465a != null : !d10.equals(numberRangeMatcher.f37465a)) {
            return false;
        }
        Double d11 = this.f37466b;
        Double d12 = numberRangeMatcher.f37466b;
        if (d11 != null) {
            return d11.equals(d12);
        }
        if (d12 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10;
        Double d10 = this.f37465a;
        int i11 = 0;
        if (d10 != null) {
            i10 = d10.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 * 31;
        Double d11 = this.f37466b;
        if (d11 != null) {
            i11 = d11.hashCode();
        }
        return i12 + i11;
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonMap.newBuilder().putOpt(MIN_VALUE_KEY, this.f37465a).putOpt(MAX_VALUE_KEY, this.f37466b).build().toJsonValue();
    }
}
