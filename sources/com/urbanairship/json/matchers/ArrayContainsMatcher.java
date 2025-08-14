package com.urbanairship.json.matchers;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonPredicate;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.json.ValueMatcher;
import java.util.Iterator;

public class ArrayContainsMatcher extends ValueMatcher {
    @NonNull
    public static final String ARRAY_CONTAINS_KEY = "array_contains";
    @NonNull
    public static final String INDEX_KEY = "index";

    /* renamed from: a  reason: collision with root package name */
    private final Integer f37462a;

    /* renamed from: b  reason: collision with root package name */
    private final JsonPredicate f37463b;

    public ArrayContainsMatcher(@NonNull JsonPredicate jsonPredicate, @Nullable Integer num) {
        this.f37463b = jsonPredicate;
        this.f37462a = num;
    }

    /* access modifiers changed from: protected */
    public boolean b(@NonNull JsonValue jsonValue, boolean z10) {
        if (!jsonValue.isJsonList()) {
            return false;
        }
        JsonList optList = jsonValue.optList();
        Integer num = this.f37462a;
        if (num == null) {
            Iterator<JsonValue> it = optList.iterator();
            while (it.hasNext()) {
                if (this.f37463b.apply((JsonSerializable) it.next())) {
                    return true;
                }
            }
            return false;
        } else if (num.intValue() < 0 || this.f37462a.intValue() >= optList.size()) {
            return false;
        } else {
            return this.f37463b.apply((JsonSerializable) optList.get(this.f37462a.intValue()));
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ArrayContainsMatcher arrayContainsMatcher = (ArrayContainsMatcher) obj;
        Integer num = this.f37462a;
        if (num == null ? arrayContainsMatcher.f37462a == null : num.equals(arrayContainsMatcher.f37462a)) {
            return this.f37463b.equals(arrayContainsMatcher.f37463b);
        }
        return false;
    }

    public int hashCode() {
        int i10;
        Integer num = this.f37462a;
        if (num != null) {
            i10 = num.hashCode();
        } else {
            i10 = 0;
        }
        return (i10 * 31) + this.f37463b.hashCode();
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonMap.newBuilder().putOpt(ARRAY_CONTAINS_KEY, this.f37463b).putOpt("index", this.f37462a).build().toJsonValue();
    }
}
