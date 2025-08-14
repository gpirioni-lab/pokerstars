package com.urbanairship.json;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.UALog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONStringer;

public class JsonList implements Iterable<JsonValue>, JsonSerializable {
    @NonNull
    public static final JsonList EMPTY_LIST = new JsonList((List<JsonValue>) null);

    /* renamed from: a  reason: collision with root package name */
    private final List<JsonValue> f37446a;

    public JsonList(@Nullable List<JsonValue> list) {
        ArrayList arrayList;
        if (list == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(list);
        }
        this.f37446a = arrayList;
    }

    /* access modifiers changed from: package-private */
    public void b(@NonNull JSONStringer jSONStringer) throws JSONException {
        jSONStringer.array();
        Iterator<JsonValue> it = iterator();
        while (it.hasNext()) {
            it.next().f(jSONStringer);
        }
        jSONStringer.endArray();
    }

    public boolean contains(@NonNull JsonValue jsonValue) {
        return this.f37446a.contains(jsonValue);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof JsonList) {
            return this.f37446a.equals(((JsonList) obj).f37446a);
        }
        return false;
    }

    @NonNull
    public JsonValue get(int i10) {
        return this.f37446a.get(i10);
    }

    @NonNull
    public List<JsonValue> getList() {
        return new ArrayList(this.f37446a);
    }

    public int hashCode() {
        return this.f37446a.hashCode();
    }

    public int indexOf(@NonNull JsonValue jsonValue) {
        return this.f37446a.indexOf(jsonValue);
    }

    public boolean isEmpty() {
        return this.f37446a.isEmpty();
    }

    @NonNull
    public Iterator<JsonValue> iterator() {
        return this.f37446a.iterator();
    }

    public int lastIndexOf(@NonNull JsonValue jsonValue) {
        return this.f37446a.indexOf(jsonValue);
    }

    public int size() {
        return this.f37446a.size();
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonValue.wrap((JsonSerializable) this);
    }

    @NonNull
    public String toString() {
        try {
            JSONStringer jSONStringer = new JSONStringer();
            b(jSONStringer);
            return jSONStringer.toString();
        } catch (StringIndexOutOfBoundsException | JSONException e10) {
            UALog.e(e10, "JsonList - Failed to create JSON String.", new Object[0]);
            return "";
        }
    }
}
