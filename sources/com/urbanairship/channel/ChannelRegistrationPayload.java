package com.urbanairship.channel;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.c;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.urbanairship.UALog;
import com.urbanairship.actions.FetchDeviceInfoAction;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.UAStringUtil;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class ChannelRegistrationPayload implements JsonSerializable {
    @NonNull
    public static final String AMAZON_DEVICE_TYPE = "amazon";
    @NonNull
    public static final String ANDROID_DEVICE_TYPE = "android";
    public final String accengageDeviceId;
    public final Integer apiVersion;
    public final String appVersion;
    public final boolean backgroundEnabled;
    public final String carrier;
    public final String contactId;
    public final String country;
    public final String deliveryType;
    public final String deviceModel;
    public final String deviceType;
    public final boolean isActive;
    public final String language;
    public final Boolean locationSettings;
    public final boolean optIn;
    public final String pushAddress;
    public final String sdkVersion;
    public final boolean setTags;
    public final JsonMap tagChanges;
    public final Set<String> tags;
    public final String timezone;
    public final String userId;

    public static class Builder {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public boolean f36881a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public boolean f36882b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public String f36883c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public String f36884d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public boolean f36885e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public Set<String> f36886f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public JsonMap f36887g;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public String f36888h;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public String f36889i;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public String f36890j;
        /* access modifiers changed from: private */

        /* renamed from: k  reason: collision with root package name */
        public String f36891k;
        /* access modifiers changed from: private */

        /* renamed from: l  reason: collision with root package name */
        public Boolean f36892l;
        /* access modifiers changed from: private */

        /* renamed from: m  reason: collision with root package name */
        public String f36893m;
        /* access modifiers changed from: private */

        /* renamed from: n  reason: collision with root package name */
        public String f36894n;
        /* access modifiers changed from: private */

        /* renamed from: o  reason: collision with root package name */
        public String f36895o;
        /* access modifiers changed from: private */

        /* renamed from: p  reason: collision with root package name */
        public Integer f36896p;
        /* access modifiers changed from: private */

        /* renamed from: q  reason: collision with root package name */
        public String f36897q;
        /* access modifiers changed from: private */

        /* renamed from: r  reason: collision with root package name */
        public String f36898r;
        /* access modifiers changed from: private */

        /* renamed from: s  reason: collision with root package name */
        public String f36899s;
        /* access modifiers changed from: private */

        /* renamed from: t  reason: collision with root package name */
        public String f36900t;
        /* access modifiers changed from: private */

        /* renamed from: u  reason: collision with root package name */
        public boolean f36901u;

        public Builder() {
        }

        public Builder(@NonNull ChannelRegistrationPayload channelRegistrationPayload) {
            this.f36881a = channelRegistrationPayload.optIn;
            this.f36882b = channelRegistrationPayload.backgroundEnabled;
            this.f36883c = channelRegistrationPayload.deviceType;
            this.f36884d = channelRegistrationPayload.pushAddress;
            this.f36885e = channelRegistrationPayload.setTags;
            this.f36886f = channelRegistrationPayload.tags;
            this.f36887g = channelRegistrationPayload.tagChanges;
            this.f36888h = channelRegistrationPayload.userId;
            this.f36889i = channelRegistrationPayload.timezone;
            this.f36890j = channelRegistrationPayload.language;
            this.f36891k = channelRegistrationPayload.country;
            this.f36892l = channelRegistrationPayload.locationSettings;
            this.f36893m = channelRegistrationPayload.appVersion;
            this.f36894n = channelRegistrationPayload.sdkVersion;
            this.f36895o = channelRegistrationPayload.deviceModel;
            this.f36896p = channelRegistrationPayload.apiVersion;
            this.f36897q = channelRegistrationPayload.carrier;
            this.f36898r = channelRegistrationPayload.accengageDeviceId;
            this.f36899s = channelRegistrationPayload.deliveryType;
            this.f36900t = channelRegistrationPayload.contactId;
            this.f36901u = channelRegistrationPayload.isActive;
        }

        /* access modifiers changed from: private */
        @NonNull
        public Builder w(@Nullable JsonMap jsonMap) {
            this.f36887g = jsonMap;
            return this;
        }

        @NonNull
        public ChannelRegistrationPayload build() {
            return new ChannelRegistrationPayload(this);
        }

        @NonNull
        public Builder setAccengageDeviceId(@Nullable String str) {
            this.f36898r = str;
            return this;
        }

        @NonNull
        public Builder setApiVersion(@Nullable Integer num) {
            this.f36896p = num;
            return this;
        }

        @NonNull
        public Builder setAppVersion(@Nullable String str) {
            this.f36893m = str;
            return this;
        }

        @NonNull
        public Builder setBackgroundEnabled(boolean z10) {
            this.f36882b = z10;
            return this;
        }

        @NonNull
        public Builder setCarrier(@Nullable String str) {
            this.f36897q = str;
            return this;
        }

        @NonNull
        public Builder setContactId(@Nullable String str) {
            this.f36900t = str;
            return this;
        }

        @NonNull
        public Builder setCountry(@Nullable String str) {
            this.f36891k = str;
            return this;
        }

        @NonNull
        public Builder setDeliveryType(@Nullable String str) {
            this.f36899s = str;
            return this;
        }

        @NonNull
        public Builder setDeviceModel(@Nullable String str) {
            this.f36895o = str;
            return this;
        }

        @NonNull
        public Builder setDeviceType(@Nullable String str) {
            this.f36883c = str;
            return this;
        }

        @NonNull
        public Builder setIsActive(boolean z10) {
            this.f36901u = z10;
            return this;
        }

        @NonNull
        public Builder setLanguage(@Nullable String str) {
            this.f36890j = str;
            return this;
        }

        @NonNull
        public Builder setLocationSettings(@Nullable Boolean bool) {
            this.f36892l = bool;
            return this;
        }

        @NonNull
        public Builder setOptIn(boolean z10) {
            this.f36881a = z10;
            return this;
        }

        @NonNull
        public Builder setPushAddress(@Nullable String str) {
            this.f36884d = str;
            return this;
        }

        @NonNull
        public Builder setSdkVersion(@Nullable String str) {
            this.f36894n = str;
            return this;
        }

        @NonNull
        public Builder setTags(boolean z10, @Nullable Set<String> set) {
            this.f36885e = z10;
            this.f36886f = set;
            return this;
        }

        @NonNull
        public Builder setTimezone(@Nullable String str) {
            this.f36889i = str;
            return this;
        }

        @NonNull
        public Builder setUserId(@Nullable String str) {
            if (UAStringUtil.isEmpty(str)) {
                str = null;
            }
            this.f36888h = str;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DeviceType {
    }

    static ChannelRegistrationPayload a(JsonValue jsonValue) throws JsonException {
        Boolean bool;
        Integer num;
        JsonMap optMap = jsonValue.optMap();
        JsonMap optMap2 = optMap.opt(AppsFlyerProperties.CHANNEL).optMap();
        JsonMap optMap3 = optMap.opt("identity_hints").optMap();
        if (!optMap2.isEmpty() || !optMap3.isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator<JsonValue> it = optMap2.opt(FetchDeviceInfoAction.TAGS_KEY).optList().iterator();
            while (it.hasNext()) {
                JsonValue next = it.next();
                if (next.isString()) {
                    hashSet.add(next.getString());
                } else {
                    throw new JsonException("Invalid tag: " + next);
                }
            }
            JsonMap optMap4 = optMap2.opt("tag_changes").optMap();
            if (optMap2.containsKey("location_settings")) {
                bool = Boolean.valueOf(optMap2.opt("location_settings").getBoolean(false));
            } else {
                bool = null;
            }
            if (optMap2.containsKey("android_api_version")) {
                num = Integer.valueOf(optMap2.opt("android_api_version").getInt(-1));
            } else {
                num = null;
            }
            String string = optMap2.opt("android").optMap().opt("delivery_type").getString();
            Builder tags2 = new Builder().setOptIn(optMap2.opt("opt_in").getBoolean(false)).setBackgroundEnabled(optMap2.opt(StyleConstants.PropertyNames.BACKGROUND).getBoolean(false)).setDeviceType(optMap2.opt("device_type").getString()).setPushAddress(optMap2.opt("push_address").getString()).setLanguage(optMap2.opt("locale_language").getString()).setCountry(optMap2.opt("locale_country").getString()).setTimezone(optMap2.opt("timezone").getString()).setTags(optMap2.opt("set_tags").getBoolean(false), hashSet);
            if (optMap4.isEmpty()) {
                optMap4 = null;
            }
            return tags2.w(optMap4).setUserId(optMap3.opt("user_id").getString()).setAccengageDeviceId(optMap3.opt("accengage_device_id").getString()).setLocationSettings(bool).setAppVersion(optMap2.opt("app_version").getString()).setSdkVersion(optMap2.opt("sdk_version").getString()).setDeviceModel(optMap2.opt("device_model").getString()).setApiVersion(num).setCarrier(optMap2.opt("carrier").getString()).setDeliveryType(string).setContactId(optMap2.opt("contact_id").getString()).setIsActive(optMap2.opt("is_activity").getBoolean(false)).build();
        }
        throw new JsonException("Invalid channel payload: " + jsonValue);
    }

    @NonNull
    private JsonMap b(@NonNull Set<String> set) throws JsonException {
        HashSet hashSet = new HashSet();
        for (String next : this.tags) {
            if (!set.contains(next)) {
                hashSet.add(next);
            }
        }
        HashSet hashSet2 = new HashSet();
        for (String next2 : set) {
            if (!this.tags.contains(next2)) {
                hashSet2.add(next2);
            }
        }
        JsonMap.Builder newBuilder = JsonMap.newBuilder();
        if (!hashSet.isEmpty()) {
            newBuilder.put(ProductAction.ACTION_ADD, (JsonSerializable) JsonValue.wrap((Object) hashSet));
        }
        if (!hashSet2.isEmpty()) {
            newBuilder.put("remove", (JsonSerializable) JsonValue.wrap((Object) hashSet2));
        }
        return newBuilder.build();
    }

    public boolean equals(@Nullable ChannelRegistrationPayload channelRegistrationPayload, boolean z10) {
        if (channelRegistrationPayload == null) {
            return false;
        }
        if ((!z10 || channelRegistrationPayload.isActive == this.isActive) && this.optIn == channelRegistrationPayload.optIn && this.backgroundEnabled == channelRegistrationPayload.backgroundEnabled && this.setTags == channelRegistrationPayload.setTags && c.a(this.deviceType, channelRegistrationPayload.deviceType) && c.a(this.pushAddress, channelRegistrationPayload.pushAddress) && c.a(this.tags, channelRegistrationPayload.tags) && c.a(this.tagChanges, channelRegistrationPayload.tagChanges) && c.a(this.userId, channelRegistrationPayload.userId) && c.a(this.timezone, channelRegistrationPayload.timezone) && c.a(this.language, channelRegistrationPayload.language) && c.a(this.country, channelRegistrationPayload.country) && c.a(this.locationSettings, channelRegistrationPayload.locationSettings) && c.a(this.appVersion, channelRegistrationPayload.appVersion) && c.a(this.sdkVersion, channelRegistrationPayload.sdkVersion) && c.a(this.deviceModel, channelRegistrationPayload.deviceModel) && c.a(this.apiVersion, channelRegistrationPayload.apiVersion) && c.a(this.carrier, channelRegistrationPayload.carrier) && c.a(this.accengageDeviceId, channelRegistrationPayload.accengageDeviceId) && c.a(this.deliveryType, channelRegistrationPayload.deliveryType) && c.a(this.contactId, channelRegistrationPayload.contactId)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return c.b(Boolean.valueOf(this.optIn), Boolean.valueOf(this.backgroundEnabled), this.deviceType, this.pushAddress, Boolean.valueOf(this.setTags), this.tags, this.tagChanges, this.userId, this.timezone, this.language, this.country, this.locationSettings, this.appVersion, this.sdkVersion, this.deviceModel, this.apiVersion, this.carrier, this.accengageDeviceId, this.deliveryType, this.contactId);
    }

    @NonNull
    public ChannelRegistrationPayload minimizedPayload(@Nullable ChannelRegistrationPayload channelRegistrationPayload) {
        Set<String> set;
        if (channelRegistrationPayload == null) {
            return this;
        }
        Builder builder = new Builder(this);
        builder.setUserId((String) null);
        builder.setAccengageDeviceId((String) null);
        if (channelRegistrationPayload.setTags && this.setTags && (set = channelRegistrationPayload.tags) != null) {
            if (set.equals(this.tags)) {
                builder.setTags(false, (Set<String>) null);
            } else {
                try {
                    Builder unused = builder.w(b(channelRegistrationPayload.tags));
                } catch (JsonException e10) {
                    UALog.d(e10, "ChannelRegistrationPayload - Failed to wrap tag changes to JsonMap", new Object[0]);
                }
            }
        }
        String str = this.contactId;
        if (str == null || UAStringUtil.equals(channelRegistrationPayload.contactId, str)) {
            if (UAStringUtil.equals(channelRegistrationPayload.country, this.country)) {
                builder.setCountry((String) null);
            }
            if (UAStringUtil.equals(channelRegistrationPayload.language, this.language)) {
                builder.setLanguage((String) null);
            }
            if (UAStringUtil.equals(channelRegistrationPayload.timezone, this.timezone)) {
                builder.setTimezone((String) null);
            }
            Boolean bool = channelRegistrationPayload.locationSettings;
            if (bool != null && bool.equals(this.locationSettings)) {
                builder.setLocationSettings((Boolean) null);
            }
            if (UAStringUtil.equals(channelRegistrationPayload.appVersion, this.appVersion)) {
                builder.setAppVersion((String) null);
            }
            if (UAStringUtil.equals(channelRegistrationPayload.sdkVersion, this.sdkVersion)) {
                builder.setSdkVersion((String) null);
            }
            if (UAStringUtil.equals(channelRegistrationPayload.deviceModel, this.deviceModel)) {
                builder.setDeviceModel((String) null);
            }
            if (UAStringUtil.equals(channelRegistrationPayload.carrier, this.carrier)) {
                builder.setCarrier((String) null);
            }
            Integer num = channelRegistrationPayload.apiVersion;
            if (num != null && num.equals(this.apiVersion)) {
                builder.setApiVersion((Integer) null);
            }
        }
        return builder.build();
    }

    @NonNull
    public JsonValue toJsonValue() {
        JsonMap jsonMap;
        Set<String> set;
        JsonMap.Builder put = JsonMap.newBuilder().put("device_type", this.deviceType).put("set_tags", this.setTags).put("opt_in", this.optIn).put("push_address", this.pushAddress).put(StyleConstants.PropertyNames.BACKGROUND, this.backgroundEnabled).put("timezone", this.timezone).put("locale_language", this.language).put("locale_country", this.country).put("app_version", this.appVersion).put("sdk_version", this.sdkVersion).put("device_model", this.deviceModel).put("carrier", this.carrier).put("contact_id", this.contactId).put("is_activity", this.isActive);
        if ("android".equals(this.deviceType) && this.deliveryType != null) {
            put.put("android", (JsonSerializable) JsonMap.newBuilder().put("delivery_type", this.deliveryType).build());
        }
        Boolean bool = this.locationSettings;
        if (bool != null) {
            put.put("location_settings", bool.booleanValue());
        }
        Integer num = this.apiVersion;
        if (num != null) {
            put.put("android_api_version", num.intValue());
        }
        if (this.setTags && (set = this.tags) != null) {
            put.put(FetchDeviceInfoAction.TAGS_KEY, (JsonSerializable) JsonValue.wrapOpt(set).getList());
        }
        if (this.setTags && (jsonMap = this.tagChanges) != null) {
            put.put("tag_changes", (JsonSerializable) JsonValue.wrapOpt(jsonMap).getMap());
        }
        JsonMap.Builder put2 = JsonMap.newBuilder().put("user_id", this.userId).put("accengage_device_id", this.accengageDeviceId);
        JsonMap.Builder put3 = JsonMap.newBuilder().put(AppsFlyerProperties.CHANNEL, (JsonSerializable) put.build());
        JsonMap build = put2.build();
        if (!build.isEmpty()) {
            put3.put("identity_hints", (JsonSerializable) build);
        }
        return put3.build().toJsonValue();
    }

    @NonNull
    public String toString() {
        return "ChannelRegistrationPayload{optIn=" + this.optIn + ", backgroundEnabled=" + this.backgroundEnabled + ", deviceType='" + this.deviceType + '\'' + ", pushAddress='" + this.pushAddress + '\'' + ", setTags=" + this.setTags + ", tags=" + this.tags + ", tagChanges=" + this.tagChanges + ", userId='" + this.userId + '\'' + ", timezone='" + this.timezone + '\'' + ", language='" + this.language + '\'' + ", country='" + this.country + '\'' + ", locationSettings=" + this.locationSettings + ", appVersion='" + this.appVersion + '\'' + ", sdkVersion='" + this.sdkVersion + '\'' + ", deviceModel='" + this.deviceModel + '\'' + ", apiVersion=" + this.apiVersion + ", carrier='" + this.carrier + '\'' + ", accengageDeviceId='" + this.accengageDeviceId + '\'' + ", deliveryType='" + this.deliveryType + '\'' + ", contactId='" + this.contactId + '\'' + ", isActive=" + this.isActive + '}';
    }

    private ChannelRegistrationPayload(Builder builder) {
        this.optIn = builder.f36881a;
        this.backgroundEnabled = builder.f36882b;
        this.deviceType = builder.f36883c;
        this.pushAddress = builder.f36884d;
        this.setTags = builder.f36885e;
        this.tags = builder.f36885e ? builder.f36886f : null;
        this.tagChanges = builder.f36887g;
        this.userId = builder.f36888h;
        this.timezone = builder.f36889i;
        this.language = builder.f36890j;
        this.country = builder.f36891k;
        this.locationSettings = builder.f36892l;
        this.appVersion = builder.f36893m;
        this.sdkVersion = builder.f36894n;
        this.deviceModel = builder.f36895o;
        this.apiVersion = builder.f36896p;
        this.carrier = builder.f36897q;
        this.accengageDeviceId = builder.f36898r;
        this.deliveryType = builder.f36899s;
        this.contactId = builder.f36900t;
        this.isActive = builder.f36901u;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return equals((ChannelRegistrationPayload) obj, true);
    }
}
