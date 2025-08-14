package com.urbanairship.json.matchers;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import com.urbanairship.json.ValueMatcher;
import com.urbanairship.util.IvyVersionMatcher;

public class VersionMatcher extends ValueMatcher {
    @NonNull
    public static final String ALTERNATE_VERSION_KEY = "version";
    @NonNull
    public static final String VERSION_KEY = "version_matches";

    /* renamed from: a  reason: collision with root package name */
    private final IvyVersionMatcher f37468a;

    public VersionMatcher(@NonNull IvyVersionMatcher ivyVersionMatcher) {
        this.f37468a = ivyVersionMatcher;
    }

    /* access modifiers changed from: protected */
    public boolean b(@NonNull JsonValue jsonValue, boolean z10) {
        return jsonValue.isString() && this.f37468a.apply(jsonValue.getString());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f37468a.equals(((VersionMatcher) obj).f37468a);
    }

    public int hashCode() {
        return this.f37468a.hashCode();
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonMap.newBuilder().putOpt(VERSION_KEY, this.f37468a).build().toJsonValue();
    }
}
