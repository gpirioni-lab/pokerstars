package com.urbanairship.contacts;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.c;
import com.urbanairship.UALog;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.DateUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ScopedSubscriptionListMutation implements JsonSerializable {
    public static final String ACTION_SUBSCRIBE = "subscribe";
    public static final String ACTION_UNSUBSCRIBE = "unsubscribe";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final String f37212a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final String f37213b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final Scope f37214c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final String f37215d;

    ScopedSubscriptionListMutation(@NonNull String str, @NonNull String str2, @Nullable Scope scope, @Nullable String str3) {
        this.f37212a = str;
        this.f37213b = str2;
        this.f37214c = scope;
        this.f37215d = str3;
    }

    public static List<ScopedSubscriptionListMutation> collapseMutations(List<ScopedSubscriptionListMutation> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList<ScopedSubscriptionListMutation> arrayList2 = new ArrayList<>(list);
        Collections.reverse(arrayList2);
        HashSet hashSet = new HashSet();
        for (ScopedSubscriptionListMutation scopedSubscriptionListMutation : arrayList2) {
            String str = scopedSubscriptionListMutation.getScope() + ":" + scopedSubscriptionListMutation.getListId();
            if (!hashSet.contains(str)) {
                arrayList.add(0, scopedSubscriptionListMutation);
                hashSet.add(str);
            }
        }
        return arrayList;
    }

    @NonNull
    public static List<ScopedSubscriptionListMutation> fromJsonList(@NonNull JsonList jsonList) {
        ArrayList arrayList = new ArrayList();
        Iterator<JsonValue> it = jsonList.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(fromJsonValue(it.next()));
            } catch (JsonException e10) {
                UALog.e(e10, "Invalid subscription list mutation!", new Object[0]);
            }
        }
        return arrayList;
    }

    @NonNull
    public static ScopedSubscriptionListMutation fromJsonValue(@NonNull JsonValue jsonValue) throws JsonException {
        JsonMap optMap = jsonValue.optMap();
        String string = optMap.opt("action").getString();
        String string2 = optMap.opt("list_id").getString();
        String string3 = optMap.opt("timestamp").getString();
        Scope fromJson = Scope.fromJson(optMap.opt("scope"));
        if (string != null && string2 != null) {
            return new ScopedSubscriptionListMutation(string, string2, fromJson, string3);
        }
        throw new JsonException("Invalid subscription list mutation: " + optMap);
    }

    @NonNull
    public static ScopedSubscriptionListMutation newSubscribeMutation(@NonNull String str, @NonNull Scope scope, long j10) {
        return new ScopedSubscriptionListMutation("subscribe", str, scope, DateUtils.createIso8601TimeStamp(j10));
    }

    @NonNull
    public static ScopedSubscriptionListMutation newUnsubscribeMutation(@NonNull String str, @NonNull Scope scope, long j10) {
        return new ScopedSubscriptionListMutation("unsubscribe", str, scope, DateUtils.createIso8601TimeStamp(j10));
    }

    public void apply(Map<String, Set<Scope>> map) {
        Set set = map.get(this.f37213b);
        String str = this.f37212a;
        str.hashCode();
        if (str.equals("subscribe")) {
            if (set == null) {
                set = new HashSet();
                map.put(this.f37213b, set);
            }
            set.add(this.f37214c);
        } else if (str.equals("unsubscribe") && set != null) {
            set.remove(this.f37214c);
        }
        if (set == null || set.isEmpty()) {
            map.remove(this.f37213b);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ScopedSubscriptionListMutation scopedSubscriptionListMutation = (ScopedSubscriptionListMutation) obj;
        if (!c.a(this.f37212a, scopedSubscriptionListMutation.f37212a) || !c.a(this.f37213b, scopedSubscriptionListMutation.f37213b) || !c.a(this.f37214c, scopedSubscriptionListMutation.f37214c) || !c.a(this.f37215d, scopedSubscriptionListMutation.f37215d)) {
            return false;
        }
        return true;
    }

    @NonNull
    public String getAction() {
        return this.f37212a;
    }

    @NonNull
    public String getListId() {
        return this.f37213b;
    }

    @NonNull
    public Scope getScope() {
        return this.f37214c;
    }

    @Nullable
    public String getTimestamp() {
        return this.f37215d;
    }

    public int hashCode() {
        return c.b(this.f37212a, this.f37213b, this.f37215d, this.f37214c);
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonMap.newBuilder().put("action", this.f37212a).put("list_id", this.f37213b).put("scope", (JsonSerializable) this.f37214c).put("timestamp", this.f37215d).build().toJsonValue();
    }

    public String toString() {
        return "ScopedSubscriptionListMutation{action='" + this.f37212a + '\'' + ", listId='" + this.f37213b + '\'' + ", scope=" + this.f37214c + ", timestamp='" + this.f37215d + '\'' + '}';
    }
}
