package com.urbanairship.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class AssociatedIdentifiers implements JsonSerializable {
    public static final int MAX_CHARACTER_COUNT = 255;
    public static final int MAX_IDS = 100;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, String> f36431a;

    public static abstract class Editor {

        /* renamed from: a  reason: collision with root package name */
        private boolean f36432a = false;

        /* renamed from: b  reason: collision with root package name */
        private final Map<String, String> f36433b = new HashMap();

        /* renamed from: c  reason: collision with root package name */
        private final List<String> f36434c = new ArrayList();

        /* access modifiers changed from: package-private */
        public abstract void a(boolean z10, @NonNull Map<String, String> map, @NonNull List<String> list);

        @NonNull
        public Editor addIdentifier(@NonNull String str, @NonNull String str2) {
            this.f36434c.remove(str);
            this.f36433b.put(str, str2);
            return this;
        }

        public void apply() {
            a(this.f36432a, this.f36433b, this.f36434c);
        }

        @NonNull
        public Editor clear() {
            this.f36432a = true;
            return this;
        }

        @NonNull
        public Editor removeAdvertisingId() {
            removeIdentifier("com.urbanairship.aaid");
            removeIdentifier("com.urbanairship.limited_ad_tracking_enabled");
            return this;
        }

        @NonNull
        public Editor removeIdentifier(@NonNull String str) {
            this.f36433b.remove(str);
            this.f36434c.add(str);
            return this;
        }

        @NonNull
        public Editor setAdvertisingId(@NonNull String str, boolean z10) {
            String str2;
            addIdentifier("com.urbanairship.aaid", str);
            if (z10) {
                str2 = mpsrvConstants.PYRC2LTrue;
            } else {
                str2 = mpsrvConstants.PYRC2LFalse;
            }
            addIdentifier("com.urbanairship.limited_ad_tracking_enabled", str2);
            return this;
        }
    }

    AssociatedIdentifiers() {
        this.f36431a = new HashMap();
    }

    @NonNull
    public static AssociatedIdentifiers fromJson(@NonNull JsonValue jsonValue) throws JsonException {
        HashMap hashMap = new HashMap();
        if (jsonValue.isJsonMap()) {
            Iterator<Map.Entry<String, JsonValue>> it = jsonValue.optMap().iterator();
            while (it.hasNext()) {
                Map.Entry next = it.next();
                hashMap.put((String) next.getKey(), ((JsonValue) next.getValue()).optString());
            }
            return new AssociatedIdentifiers(hashMap);
        }
        throw new JsonException("Associated identifiers not found in JsonValue: " + jsonValue);
    }

    @Nullable
    public String getAdvertisingId() {
        return this.f36431a.get("com.urbanairship.aaid");
    }

    @NonNull
    public Map<String, String> getIds() {
        return Collections.unmodifiableMap(this.f36431a);
    }

    public boolean isLimitAdTrackingEnabled() {
        String str = this.f36431a.get("com.urbanairship.limited_ad_tracking_enabled");
        if (str == null || !str.equalsIgnoreCase(mpsrvConstants.PYRC2LTrue)) {
            return false;
        }
        return true;
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonValue.wrapOpt(this.f36431a);
    }

    AssociatedIdentifiers(Map<String, String> map) {
        this.f36431a = new HashMap(map);
    }
}
