package com.urbanairship.contacts;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import java.util.Date;

public class EmailRegistrationOptions implements JsonSerializable {
    public static final String COMMERCIAL_OPTED_IN_KEY = "commercial_opted_in";
    public static final String DOUBLE_OPT_IN_KEY = "double_opt_in";
    public static final String PROPERTIES_KEY = "properties";
    public static final String TRANSACTIONAL_OPTED_IN_KEY = "transactional_opted_in";

    /* renamed from: a  reason: collision with root package name */
    private final long f37204a;

    /* renamed from: b  reason: collision with root package name */
    private final long f37205b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f37206c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final JsonMap f37207d;

    private EmailRegistrationOptions(@Nullable long j10, @Nullable long j11, @Nullable JsonMap jsonMap, boolean z10) {
        this.f37204a = j10;
        this.f37205b = j11;
        this.f37207d = jsonMap;
        this.f37206c = z10;
    }

    @NonNull
    static EmailRegistrationOptions a(@NonNull JsonValue jsonValue) {
        JsonMap optMap = jsonValue.optMap();
        return new EmailRegistrationOptions(optMap.opt(TRANSACTIONAL_OPTED_IN_KEY).getLong(-1), optMap.opt(COMMERCIAL_OPTED_IN_KEY).getLong(-1), optMap.opt("properties").getMap(), optMap.opt(DOUBLE_OPT_IN_KEY).getBoolean(false));
    }

    @NonNull
    public static EmailRegistrationOptions commercialOptions(@Nullable Date date, @Nullable Date date2, @Nullable JsonMap jsonMap) {
        long j10;
        long j11;
        if (date2 == null) {
            j10 = -1;
        } else {
            j10 = date2.getTime();
        }
        if (date == null) {
            j11 = -1;
        } else {
            j11 = date.getTime();
        }
        return new EmailRegistrationOptions(j10, j11, jsonMap, false);
    }

    @NonNull
    public static EmailRegistrationOptions options(@Nullable Date date, @Nullable JsonMap jsonMap, boolean z10) {
        long j10;
        if (date == null) {
            j10 = -1;
        } else {
            j10 = date.getTime();
        }
        return new EmailRegistrationOptions(j10, -1, jsonMap, z10);
    }

    /* access modifiers changed from: package-private */
    public long b() {
        return this.f37205b;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public JsonMap c() {
        return this.f37207d;
    }

    /* access modifiers changed from: package-private */
    public long d() {
        return this.f37204a;
    }

    /* access modifiers changed from: package-private */
    public boolean e() {
        return this.f37206c;
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonMap.newBuilder().put(TRANSACTIONAL_OPTED_IN_KEY, this.f37204a).put(COMMERCIAL_OPTED_IN_KEY, this.f37205b).put("properties", (JsonSerializable) this.f37207d).put(DOUBLE_OPT_IN_KEY, this.f37206c).build().toJsonValue();
    }

    @NonNull
    public static EmailRegistrationOptions options(@Nullable JsonMap jsonMap, boolean z10) {
        return new EmailRegistrationOptions(-1, -1, jsonMap, z10);
    }
}
