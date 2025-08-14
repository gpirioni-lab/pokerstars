package com.urbanairship.json;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.UALog;
import com.urbanairship.util.UAStringUtil;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;
import org.json.JSONTokener;

public class JsonValue implements Parcelable, JsonSerializable {
    @NonNull
    public static final Parcelable.Creator<JsonValue> CREATOR = new a();
    @NonNull
    public static final JsonValue NULL = new JsonValue((Object) null);

    /* renamed from: a  reason: collision with root package name */
    private final Object f37461a;

    class a implements Parcelable.Creator<JsonValue> {
        a() {
        }

        @NonNull
        /* renamed from: a */
        public JsonValue createFromParcel(@NonNull Parcel parcel) {
            try {
                return JsonValue.parseString(parcel.readString());
            } catch (JsonException e10) {
                UALog.e(e10, "JsonValue - Unable to create JsonValue from parcel.", new Object[0]);
                return JsonValue.NULL;
            }
        }

        @NonNull
        /* renamed from: b */
        public JsonValue[] newArray(int i10) {
            return new JsonValue[i10];
        }
    }

    private JsonValue(@Nullable Object obj) {
        this.f37461a = obj;
    }

    private static JsonValue a(@NonNull Object obj) throws JsonException {
        int length = Array.getLength(obj);
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            Object obj2 = Array.get(obj, i10);
            if (obj2 != null) {
                arrayList.add(wrap(obj2));
            }
        }
        return new JsonValue(new JsonList(arrayList));
    }

    private static JsonValue b(@NonNull Collection collection) throws JsonException {
        ArrayList arrayList = new ArrayList();
        for (Object next : collection) {
            if (next != null) {
                arrayList.add(wrap(next));
            }
        }
        return new JsonValue(new JsonList(arrayList));
    }

    private static JsonValue c(@NonNull JSONArray jSONArray) throws JsonException {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            if (!jSONArray.isNull(i10)) {
                arrayList.add(wrap(jSONArray.opt(i10)));
            }
        }
        return new JsonValue(new JsonList(arrayList));
    }

    private static JsonValue d(@NonNull JSONObject jSONObject) throws JsonException {
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!jSONObject.isNull(next)) {
                hashMap.put(next, wrap(jSONObject.opt(next)));
            }
        }
        return new JsonValue(new JsonMap(hashMap));
    }

    private static JsonValue e(@NonNull Map<?, ?> map) throws JsonException {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : map.entrySet()) {
            if (!(next.getKey() instanceof String)) {
                throw new JsonException("Only string map keys are accepted.");
            } else if (next.getValue() != null) {
                hashMap.put((String) next.getKey(), wrap(next.getValue()));
            }
        }
        return new JsonValue(new JsonMap(hashMap));
    }

    @NonNull
    public static JsonValue parseString(@Nullable String str) throws JsonException {
        if (UAStringUtil.isEmpty(str)) {
            return NULL;
        }
        try {
            return wrap(new JSONTokener(str).nextValue());
        } catch (JSONException e10) {
            throw new JsonException("Unable to parse string", e10);
        }
    }

    @NonNull
    public static JsonValue wrap(@Nullable String str) {
        return wrapOpt(str);
    }

    @NonNull
    public static JsonValue wrapOpt(@Nullable Object obj) {
        return wrap(obj, NULL);
    }

    @Nullable
    public String coerceString() {
        Object obj = this.f37461a;
        if (obj == null || obj == NULL || (obj instanceof JsonMap) || (obj instanceof JsonList)) {
            return null;
        }
        if (isString()) {
            return (String) this.f37461a;
        }
        if (!isNumber()) {
            return String.valueOf(this.f37461a);
        }
        try {
            return JSONObject.numberToString((Number) this.f37461a);
        } catch (JSONException e10) {
            UALog.e(e10, "JsonValue - Failed to coerce JSON Number into String.", new Object[0]);
            return null;
        }
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof JsonValue)) {
            return false;
        }
        JsonValue jsonValue = (JsonValue) obj;
        if (this.f37461a == null) {
            return jsonValue.isNull();
        }
        if (!isNumber() || !jsonValue.isNumber()) {
            return this.f37461a.equals(jsonValue.f37461a);
        }
        if (isDouble() || jsonValue.isDouble()) {
            if (Double.compare(getDouble(0.0d), jsonValue.getDouble(0.0d)) == 0) {
                return true;
            }
            return false;
        } else if (isFloat() || jsonValue.isFloat()) {
            if (Float.compare(getFloat(0.0f), jsonValue.getFloat(0.0f)) == 0) {
                return true;
            }
            return false;
        } else if (getLong(0) == jsonValue.getLong(0)) {
            return true;
        } else {
            return false;
        }
    }

    /* access modifiers changed from: package-private */
    public void f(@NonNull JSONStringer jSONStringer) throws JSONException {
        if (isNull()) {
            jSONStringer.value((Object) null);
            return;
        }
        Object obj = this.f37461a;
        if (obj instanceof JsonList) {
            ((JsonList) obj).b(jSONStringer);
        } else if (obj instanceof JsonMap) {
            ((JsonMap) obj).b(jSONStringer);
        } else {
            jSONStringer.value(obj);
        }
    }

    public boolean getBoolean(boolean z10) {
        return (this.f37461a != null && isBoolean()) ? ((Boolean) this.f37461a).booleanValue() : z10;
    }

    public double getDouble(double d10) {
        if (this.f37461a == null) {
            return d10;
        }
        if (isDouble()) {
            return ((Double) this.f37461a).doubleValue();
        }
        if (isNumber()) {
            return ((Number) this.f37461a).doubleValue();
        }
        return d10;
    }

    public float getFloat(float f10) {
        if (this.f37461a == null) {
            return f10;
        }
        if (isFloat()) {
            return ((Float) this.f37461a).floatValue();
        }
        if (isNumber()) {
            return ((Number) this.f37461a).floatValue();
        }
        return f10;
    }

    public int getInt(int i10) {
        if (this.f37461a == null) {
            return i10;
        }
        if (isInteger()) {
            return ((Integer) this.f37461a).intValue();
        }
        if (isNumber()) {
            return ((Number) this.f37461a).intValue();
        }
        return i10;
    }

    @Nullable
    public Integer getInteger() {
        if (isInteger()) {
            return (Integer) this.f37461a;
        }
        if (isNumber()) {
            return Integer.valueOf(((Number) this.f37461a).intValue());
        }
        return null;
    }

    @Nullable
    public JsonList getList() {
        if (this.f37461a != null && isJsonList()) {
            return (JsonList) this.f37461a;
        }
        return null;
    }

    public long getLong(long j10) {
        if (this.f37461a == null) {
            return j10;
        }
        if (isLong()) {
            return ((Long) this.f37461a).longValue();
        }
        if (isNumber()) {
            return ((Number) this.f37461a).longValue();
        }
        return j10;
    }

    @Nullable
    public JsonMap getMap() {
        if (this.f37461a != null && isJsonMap()) {
            return (JsonMap) this.f37461a;
        }
        return null;
    }

    @Nullable
    public Number getNumber() {
        if (this.f37461a != null && isNumber()) {
            return (Number) this.f37461a;
        }
        return null;
    }

    @Nullable
    public String getString() {
        if (this.f37461a != null && isString()) {
            return (String) this.f37461a;
        }
        return null;
    }

    @Nullable
    public Object getValue() {
        return this.f37461a;
    }

    public int hashCode() {
        Object obj = this.f37461a;
        if (obj != null) {
            return 527 + obj.hashCode();
        }
        return 17;
    }

    public boolean isBoolean() {
        return this.f37461a instanceof Boolean;
    }

    public boolean isDouble() {
        return this.f37461a instanceof Double;
    }

    public boolean isFloat() {
        return this.f37461a instanceof Float;
    }

    public boolean isInteger() {
        return this.f37461a instanceof Integer;
    }

    public boolean isJsonList() {
        return this.f37461a instanceof JsonList;
    }

    public boolean isJsonMap() {
        return this.f37461a instanceof JsonMap;
    }

    public boolean isLong() {
        return this.f37461a instanceof Long;
    }

    public boolean isNull() {
        return this.f37461a == null;
    }

    public boolean isNumber() {
        return this.f37461a instanceof Number;
    }

    public boolean isString() {
        return this.f37461a instanceof String;
    }

    @NonNull
    public JsonList optList() {
        JsonList list = getList();
        if (list == null) {
            return JsonList.EMPTY_LIST;
        }
        return list;
    }

    @NonNull
    public JsonMap optMap() {
        JsonMap map = getMap();
        if (map == null) {
            return JsonMap.EMPTY_MAP;
        }
        return map;
    }

    @NonNull
    public String optString() {
        return getString("");
    }

    @NonNull
    public JsonList requireList() throws JsonException {
        JsonList list = getList();
        if (list != null) {
            return list;
        }
        throw new JsonException("Expected list: " + this);
    }

    @NonNull
    public JsonMap requireMap() throws JsonException {
        JsonMap map = getMap();
        if (map != null) {
            return map;
        }
        throw new JsonException("Expected map: " + this);
    }

    @NonNull
    public String requireString() throws JsonException {
        String string = getString();
        if (string != null) {
            return string;
        }
        throw new JsonException("Expected string: " + this);
    }

    @NonNull
    public JsonValue toJsonValue() {
        return this;
    }

    @NonNull
    public String toString() {
        if (isNull()) {
            return "null";
        }
        try {
            Object obj = this.f37461a;
            if (obj instanceof String) {
                return JSONObject.quote((String) obj);
            }
            if (obj instanceof Number) {
                return JSONObject.numberToString((Number) obj);
            }
            if (!(obj instanceof JsonMap)) {
                if (!(obj instanceof JsonList)) {
                    return String.valueOf(obj);
                }
            }
            return obj.toString();
        } catch (JSONException e10) {
            UALog.e(e10, "JsonValue - Failed to create JSON String.", new Object[0]);
            return "";
        }
    }

    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeString(toString());
    }

    @NonNull
    public static JsonValue wrap(char c10) {
        return wrapOpt(Character.valueOf(c10));
    }

    @NonNull
    public static JsonValue wrap(int i10) {
        return wrapOpt(Integer.valueOf(i10));
    }

    @NonNull
    public static JsonValue wrap(long j10) {
        return wrapOpt(Long.valueOf(j10));
    }

    @Nullable
    public Boolean getBoolean() {
        if (this.f37461a != null && isBoolean()) {
            return (Boolean) this.f37461a;
        }
        return null;
    }

    @NonNull
    public String getString(@NonNull String str) {
        String string = getString();
        return string == null ? str : string;
    }

    @NonNull
    public static JsonValue wrap(boolean z10) {
        return wrapOpt(Boolean.valueOf(z10));
    }

    @NonNull
    public static JsonValue wrap(double d10) {
        Double valueOf = Double.valueOf(d10);
        if (valueOf.isInfinite() || valueOf.isNaN()) {
            return NULL;
        }
        return wrapOpt(Double.valueOf(d10));
    }

    @NonNull
    public static JsonValue wrap(@Nullable JsonSerializable jsonSerializable) {
        return wrapOpt(jsonSerializable);
    }

    @NonNull
    public static JsonValue wrap(@Nullable Object obj, @NonNull JsonValue jsonValue) {
        try {
            return wrap(obj);
        } catch (JsonException unused) {
            return jsonValue;
        }
    }

    @NonNull
    public static JsonValue wrap(@Nullable Object obj) throws JsonException {
        if (obj == null || obj == JSONObject.NULL) {
            return NULL;
        }
        if (obj instanceof JsonValue) {
            return (JsonValue) obj;
        }
        if ((obj instanceof JsonMap) || (obj instanceof JsonList) || (obj instanceof Boolean) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof String)) {
            return new JsonValue(obj);
        }
        if (obj instanceof JsonSerializable) {
            return ((JsonSerializable) obj).toJsonValue();
        }
        if ((obj instanceof Byte) || (obj instanceof Short)) {
            return new JsonValue(Integer.valueOf(((Number) obj).intValue()));
        }
        if (obj instanceof Character) {
            return new JsonValue(((Character) obj).toString());
        }
        if (obj instanceof Float) {
            return new JsonValue(Double.valueOf(((Number) obj).doubleValue()));
        }
        if (obj instanceof Double) {
            Double d10 = (Double) obj;
            if (!d10.isInfinite() && !d10.isNaN()) {
                return new JsonValue(obj);
            }
            throw new JsonException("Invalid Double value: " + d10);
        }
        try {
            if (obj instanceof JSONArray) {
                return c((JSONArray) obj);
            }
            if (obj instanceof JSONObject) {
                return d((JSONObject) obj);
            }
            if (obj instanceof Collection) {
                return b((Collection) obj);
            }
            if (obj.getClass().isArray()) {
                return a(obj);
            }
            if (obj instanceof Map) {
                return e((Map) obj);
            }
            throw new JsonException("Illegal object: " + obj);
        } catch (JsonException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new JsonException("Failed to wrap value.", e11);
        }
    }
}
