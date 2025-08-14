package com.urbanairship.actions;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;

public class ActionValue implements JsonSerializable, Parcelable {
    @NonNull
    public static final Parcelable.Creator<ActionValue> CREATOR = new a();
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final JsonValue f36368a;

    class a implements Parcelable.Creator<ActionValue> {
        a() {
        }

        @NonNull
        /* renamed from: a */
        public ActionValue createFromParcel(@NonNull Parcel parcel) {
            return new ActionValue((JsonValue) parcel.readParcelable(JsonValue.class.getClassLoader()));
        }

        @NonNull
        /* renamed from: b */
        public ActionValue[] newArray(int i10) {
            return new ActionValue[i10];
        }
    }

    public ActionValue(@Nullable JsonValue jsonValue) {
        this.f36368a = jsonValue == null ? JsonValue.NULL : jsonValue;
    }

    @NonNull
    public static ActionValue wrap(@Nullable String str) {
        return new ActionValue(JsonValue.wrap(str));
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof ActionValue) {
            return this.f36368a.equals(((ActionValue) obj).f36368a);
        }
        return false;
    }

    public boolean getBoolean(boolean z10) {
        return this.f36368a.getBoolean(z10);
    }

    public double getDouble(double d10) {
        return this.f36368a.getDouble(d10);
    }

    public int getInt(int i10) {
        return this.f36368a.getInt(i10);
    }

    @Nullable
    public JsonList getList() {
        return this.f36368a.getList();
    }

    public long getLong(long j10) {
        return this.f36368a.getLong(j10);
    }

    @Nullable
    public JsonMap getMap() {
        return this.f36368a.getMap();
    }

    @Nullable
    public String getString() {
        return this.f36368a.getString();
    }

    public int hashCode() {
        return this.f36368a.hashCode();
    }

    public boolean isNull() {
        return this.f36368a.isNull();
    }

    @NonNull
    public JsonValue toJsonValue() {
        return this.f36368a;
    }

    @NonNull
    public String toString() {
        return this.f36368a.toString();
    }

    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeParcelable(this.f36368a, i10);
    }

    @NonNull
    public static ActionValue wrap(int i10) {
        return new ActionValue(JsonValue.wrap(i10));
    }

    @NonNull
    public String getString(@NonNull String str) {
        return this.f36368a.getString(str);
    }

    public ActionValue() {
        this.f36368a = JsonValue.NULL;
    }

    @NonNull
    public static ActionValue wrap(long j10) {
        return new ActionValue(JsonValue.wrap(j10));
    }

    @NonNull
    public static ActionValue wrap(char c10) {
        return new ActionValue(JsonValue.wrap(c10));
    }

    @NonNull
    public static ActionValue wrap(boolean z10) {
        return new ActionValue(JsonValue.wrap(z10));
    }

    @NonNull
    public static ActionValue wrap(@Nullable JsonSerializable jsonSerializable) {
        return new ActionValue(JsonValue.wrap(jsonSerializable));
    }

    @NonNull
    public static ActionValue wrap(@Nullable Object obj) throws ActionValueException {
        try {
            return new ActionValue(JsonValue.wrap(obj));
        } catch (JsonException e10) {
            throw new ActionValueException("Invalid ActionValue object: " + obj, e10);
        }
    }
}
