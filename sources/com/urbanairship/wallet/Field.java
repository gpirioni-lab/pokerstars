package com.urbanairship.wallet;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;

public class Field implements JsonSerializable {

    /* renamed from: a  reason: collision with root package name */
    private final String f38090a;

    /* renamed from: b  reason: collision with root package name */
    private final String f38091b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f38092c;

    public static class Builder {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public String f38093a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public String f38094b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public Object f38095c;

        @NonNull
        public Field build() {
            if (!TextUtils.isEmpty(this.f38093a) && (this.f38095c != null || !TextUtils.isEmpty(this.f38094b))) {
                return new Field(this);
            }
            throw new IllegalStateException("The field must have a name and either a value or label.");
        }

        @NonNull
        public Builder setLabel(@Nullable String str) {
            this.f38094b = str;
            return this;
        }

        @NonNull
        public Builder setName(@NonNull String str) {
            this.f38093a = str;
            return this;
        }

        @NonNull
        public Builder setValue(@Nullable String str) {
            this.f38095c = str;
            return this;
        }

        @NonNull
        public Builder setValue(int i10) {
            this.f38095c = Integer.valueOf(i10);
            return this;
        }
    }

    Field(@NonNull Builder builder) {
        this.f38090a = builder.f38093a;
        this.f38091b = builder.f38094b;
        this.f38092c = builder.f38095c;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public String a() {
        return this.f38090a;
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonMap.newBuilder().putOpt("label", this.f38091b).putOpt("value", this.f38092c).build().toJsonValue();
    }

    @NonNull
    public String toString() {
        return toJsonValue().toString();
    }
}
