package com.urbanairship.remoteconfig;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonPredicate;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.IvyVersionMatcher;
import com.urbanairship.util.VersionUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

class DisableInfo implements JsonSerializable {

    /* renamed from: a  reason: collision with root package name */
    private final Set<String> f37809a;

    /* renamed from: b  reason: collision with root package name */
    private final long f37810b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<String> f37811c;

    /* renamed from: d  reason: collision with root package name */
    private final JsonPredicate f37812d;

    public static class Builder {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final Set<String> f37813a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public long f37814b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public Set<String> f37815c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public JsonPredicate f37816d;

        @NonNull
        public DisableInfo build() {
            return new DisableInfo(this);
        }

        @NonNull
        public Builder setAppVersionPredicate(@Nullable JsonPredicate jsonPredicate) {
            this.f37816d = jsonPredicate;
            return this;
        }

        @NonNull
        public Builder setDisabledModules(@Nullable Collection<String> collection) {
            this.f37813a.clear();
            if (collection != null) {
                this.f37813a.addAll(collection);
            }
            return this;
        }

        @NonNull
        public Builder setRemoteDataInterval(long j10) {
            this.f37814b = j10;
            return this;
        }

        @NonNull
        public Builder setSDKVersionConstraints(@Nullable Collection<String> collection) {
            this.f37815c = collection == null ? null : new HashSet(collection);
            return this;
        }

        private Builder() {
            this.f37813a = new HashSet();
        }
    }

    @NonNull
    public static List<DisableInfo> a(@NonNull Collection<DisableInfo> collection, @NonNull String str, long j10) {
        JsonSerializable createVersionObject = VersionUtils.createVersionObject(j10);
        ArrayList arrayList = new ArrayList();
        for (DisableInfo next : collection) {
            Set<String> set = next.f37811c;
            if (set != null) {
                boolean z10 = false;
                Iterator<String> it = set.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (IvyVersionMatcher.newMatcher(it.next()).apply(str)) {
                            z10 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (!z10) {
                }
            }
            JsonPredicate jsonPredicate = next.f37812d;
            if (jsonPredicate == null || jsonPredicate.apply(createVersionObject)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @NonNull
    public static DisableInfo b(@NonNull JsonValue jsonValue) throws JsonException {
        JsonMap optMap = jsonValue.optMap();
        Builder e10 = e();
        if (optMap.containsKey("modules")) {
            HashSet hashSet = new HashSet();
            if ("all".equals(optMap.opt("modules").getString())) {
                hashSet.addAll(b.f37835a);
            } else {
                JsonList list = optMap.opt("modules").getList();
                if (list != null) {
                    Iterator<JsonValue> it = list.iterator();
                    while (it.hasNext()) {
                        JsonValue next = it.next();
                        if (next.isString()) {
                            if (b.f37835a.contains(next.getString())) {
                                hashSet.add(next.getString());
                            }
                        } else {
                            throw new JsonException("Modules must be an array of strings: " + optMap.opt("modules"));
                        }
                    }
                } else {
                    throw new JsonException("Modules must be an array of strings: " + optMap.opt("modules"));
                }
            }
            e10.setDisabledModules(hashSet);
        }
        if (optMap.containsKey("remote_data_refresh_interval")) {
            if (optMap.opt("remote_data_refresh_interval").isNumber()) {
                e10.setRemoteDataInterval(TimeUnit.SECONDS.toMillis(optMap.opt("remote_data_refresh_interval").getLong(0)));
            } else {
                throw new IllegalArgumentException("Remote data refresh interval must be a number: " + optMap.get("remote_data_refresh_interval"));
            }
        }
        if (optMap.containsKey("sdk_versions")) {
            HashSet hashSet2 = new HashSet();
            JsonList list2 = optMap.opt("sdk_versions").getList();
            if (list2 != null) {
                Iterator<JsonValue> it2 = list2.iterator();
                while (it2.hasNext()) {
                    JsonValue next2 = it2.next();
                    if (next2.isString()) {
                        hashSet2.add(next2.getString());
                    } else {
                        throw new JsonException("SDK Versions must be an array of strings: " + optMap.opt("sdk_versions"));
                    }
                }
                e10.setSDKVersionConstraints(hashSet2);
            } else {
                throw new JsonException("SDK Versions must be an array of strings: " + optMap.opt("sdk_versions"));
            }
        }
        if (optMap.containsKey("app_versions")) {
            e10.setAppVersionPredicate(JsonPredicate.parse(optMap.get("app_versions")));
        }
        return e10.build();
    }

    public static Builder e() {
        return new Builder();
    }

    @NonNull
    public Set<String> c() {
        return this.f37809a;
    }

    public long d() {
        return this.f37810b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DisableInfo disableInfo = (DisableInfo) obj;
        if (this.f37810b != disableInfo.f37810b || !this.f37809a.equals(disableInfo.f37809a)) {
            return false;
        }
        Set<String> set = this.f37811c;
        if (set == null ? disableInfo.f37811c != null : !set.equals(disableInfo.f37811c)) {
            return false;
        }
        JsonPredicate jsonPredicate = this.f37812d;
        JsonPredicate jsonPredicate2 = disableInfo.f37812d;
        if (jsonPredicate != null) {
            return jsonPredicate.equals(jsonPredicate2);
        }
        if (jsonPredicate2 == null) {
            return true;
        }
        return false;
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonMap.newBuilder().putOpt("modules", this.f37809a).putOpt("remote_data_refresh_interval", Long.valueOf(this.f37810b)).putOpt("sdk_versions", this.f37811c).putOpt("app_versions", this.f37812d).build().toJsonValue();
    }

    private DisableInfo(@NonNull Builder builder) {
        this.f37809a = builder.f37813a;
        this.f37810b = builder.f37814b;
        this.f37811c = builder.f37815c;
        this.f37812d = builder.f37816d;
    }
}
