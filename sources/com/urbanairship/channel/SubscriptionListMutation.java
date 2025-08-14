package com.urbanairship.channel;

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
import java.util.Set;

public class SubscriptionListMutation implements JsonSerializable {
    public static final String ACTION_SUBSCRIBE = "subscribe";
    public static final String ACTION_UNSUBSCRIBE = "unsubscribe";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final String f36938a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final String f36939b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f36940c;

    public SubscriptionListMutation(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        this.f36938a = str;
        this.f36939b = str2;
        this.f36940c = str3;
    }

    public static List<SubscriptionListMutation> collapseMutations(List<SubscriptionListMutation> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList<SubscriptionListMutation> arrayList2 = new ArrayList<>(list);
        Collections.reverse(arrayList2);
        HashSet hashSet = new HashSet();
        for (SubscriptionListMutation subscriptionListMutation : arrayList2) {
            if (!hashSet.contains(subscriptionListMutation.f36939b)) {
                arrayList.add(0, subscriptionListMutation);
                hashSet.add(subscriptionListMutation.f36939b);
            }
        }
        return arrayList;
    }

    @NonNull
    public static List<SubscriptionListMutation> fromJsonList(@NonNull JsonList jsonList) {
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
    public static SubscriptionListMutation fromJsonValue(@NonNull JsonValue jsonValue) throws JsonException {
        JsonMap optMap = jsonValue.optMap();
        String string = optMap.opt("action").getString();
        String string2 = optMap.opt("list_id").getString();
        String string3 = optMap.opt("timestamp").getString();
        if (string != null && string2 != null) {
            return new SubscriptionListMutation(string, string2, string3);
        }
        throw new JsonException("Invalid subscription list mutation: " + optMap);
    }

    @NonNull
    public static SubscriptionListMutation newSubscribeMutation(@NonNull String str, long j10) {
        return new SubscriptionListMutation("subscribe", str, DateUtils.createIso8601TimeStamp(j10));
    }

    @NonNull
    public static SubscriptionListMutation newUnsubscribeMutation(@NonNull String str, long j10) {
        return new SubscriptionListMutation("unsubscribe", str, DateUtils.createIso8601TimeStamp(j10));
    }

    public void apply(Set<String> set) {
        if (getAction().equals("subscribe")) {
            set.add(getListId());
        } else {
            set.remove(getListId());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SubscriptionListMutation subscriptionListMutation = (SubscriptionListMutation) obj;
        if (!this.f36938a.equals(subscriptionListMutation.f36938a) || !this.f36939b.equals(subscriptionListMutation.f36939b) || !c.a(this.f36940c, subscriptionListMutation.f36940c)) {
            return false;
        }
        return true;
    }

    @NonNull
    public String getAction() {
        return this.f36938a;
    }

    @NonNull
    public String getListId() {
        return this.f36939b;
    }

    @Nullable
    public String getTimestamp() {
        return this.f36940c;
    }

    public int hashCode() {
        return c.b(this.f36938a, this.f36939b, this.f36940c);
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonMap.newBuilder().put("action", this.f36938a).put("list_id", this.f36939b).put("timestamp", this.f36940c).build().toJsonValue();
    }

    public String toString() {
        return "SubscriptionListMutation{action='" + this.f36938a + '\'' + ", listId='" + this.f36939b + '\'' + ", timestamp='" + this.f36940c + '\'' + '}';
    }
}
