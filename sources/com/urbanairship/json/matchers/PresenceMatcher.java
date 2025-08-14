package com.urbanairship.json.matchers;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import com.urbanairship.json.ValueMatcher;

public class PresenceMatcher extends ValueMatcher {
    @NonNull
    public static final String IS_PRESENT_VALUE_KEY = "is_present";

    /* renamed from: a  reason: collision with root package name */
    private final boolean f37467a;

    public PresenceMatcher(boolean z10) {
        this.f37467a = z10;
    }

    /* access modifiers changed from: protected */
    public boolean b(@NonNull JsonValue jsonValue, boolean z10) {
        if (this.f37467a) {
            return !jsonValue.isNull();
        }
        return jsonValue.isNull();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && this.f37467a == ((PresenceMatcher) obj).f37467a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f37467a ? 1 : 0;
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonMap.newBuilder().putOpt(IS_PRESENT_VALUE_KEY, Boolean.valueOf(this.f37467a)).build().toJsonValue();
    }
}
