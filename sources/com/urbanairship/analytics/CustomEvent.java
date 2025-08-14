package com.urbanairship.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.push.PushMessage;
import com.urbanairship.util.UAStringUtil;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class CustomEvent extends Event implements JsonSerializable {
    @NonNull
    public static final String CONVERSION_METADATA = "conversion_metadata";
    @NonNull
    public static final String CONVERSION_SEND_ID = "conversion_send_id";
    @NonNull
    public static final String EVENT_NAME = "event_name";
    @NonNull
    public static final String EVENT_VALUE = "event_value";
    @NonNull
    public static final String INTERACTION_ID = "interaction_id";
    @NonNull
    public static final String INTERACTION_TYPE = "interaction_type";
    @NonNull
    public static final String LAST_RECEIVED_METADATA = "last_received_metadata";
    public static final int MAX_CHARACTER_LENGTH = 255;
    public static final int MAX_TOTAL_PROPERTIES_SIZE = 65536;
    @NonNull
    public static final String MCRAP_TRANSACTION_TYPE = "ua_mcrap";
    @NonNull
    public static final String PROPERTIES = "properties";
    @NonNull
    public static final String TEMPLATE_TYPE = "template_type";
    @NonNull
    public static final String TRANSACTION_ID = "transaction_id";

    /* renamed from: k  reason: collision with root package name */
    private static final BigDecimal f36435k = new BigDecimal(Integer.MAX_VALUE);

    /* renamed from: l  reason: collision with root package name */
    private static final BigDecimal f36436l = new BigDecimal(Integer.MIN_VALUE);
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final String f36437c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final BigDecimal f36438d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final String f36439e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private final String f36440f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private final String f36441g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private final String f36442h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private final String f36443i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    private final JsonMap f36444j;

    public static class Builder {
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        public final String f36445a;
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public BigDecimal f36446b;
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        public String f36447c;
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        public String f36448d;
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        public String f36449e;
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        public String f36450f;
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        public String f36451g;
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: h  reason: collision with root package name */
        public Map<String, JsonValue> f36452h = new HashMap();

        public Builder(@NonNull String str) {
            this.f36445a = str;
        }

        @NonNull
        public Builder addProperty(@NonNull String str, @NonNull JsonSerializable jsonSerializable) {
            this.f36452h.put(str, jsonSerializable.toJsonValue());
            return this;
        }

        @NonNull
        public CustomEvent build() {
            return new CustomEvent(this);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public Builder i(String str) {
            this.f36451g = str;
            return this;
        }

        @NonNull
        public Builder setAttribution(@Nullable PushMessage pushMessage) {
            if (pushMessage != null) {
                this.f36450f = pushMessage.getSendId();
            }
            return this;
        }

        @NonNull
        public Builder setEventValue(@Nullable BigDecimal bigDecimal) {
            if (bigDecimal == null) {
                this.f36446b = null;
                return this;
            }
            this.f36446b = bigDecimal;
            return this;
        }

        @NonNull
        public Builder setInteraction(@Nullable String str, @Nullable String str2) {
            this.f36449e = str2;
            this.f36448d = str;
            return this;
        }

        @NonNull
        public Builder setMessageCenterInteraction(@NonNull String str) {
            this.f36448d = CustomEvent.MCRAP_TRANSACTION_TYPE;
            this.f36449e = str;
            return this;
        }

        @NonNull
        public Builder setProperties(@Nullable JsonMap jsonMap) {
            if (jsonMap == null) {
                this.f36452h.clear();
                return this;
            }
            this.f36452h = jsonMap.getMap();
            return this;
        }

        @NonNull
        public Builder setTransactionId(@Nullable String str) {
            this.f36447c = str;
            return this;
        }

        @NonNull
        public Builder addProperty(@NonNull String str, @NonNull String str2) {
            this.f36452h.put(str, JsonValue.wrap(str2));
            return this;
        }

        @NonNull
        public Builder addProperty(@NonNull String str, int i10) {
            this.f36452h.put(str, JsonValue.wrap(i10));
            return this;
        }

        @NonNull
        public Builder setEventValue(double d10) {
            return setEventValue(BigDecimal.valueOf(d10));
        }

        @NonNull
        public Builder addProperty(@NonNull String str, long j10) {
            this.f36452h.put(str, JsonValue.wrap(j10));
            return this;
        }

        @NonNull
        public Builder setEventValue(@Nullable String str) {
            if (!UAStringUtil.isEmpty(str)) {
                return setEventValue(new BigDecimal(str));
            }
            this.f36446b = null;
            return this;
        }

        @NonNull
        public Builder addProperty(@NonNull String str, double d10) {
            if (Double.isNaN(d10) || Double.isInfinite(d10)) {
                throw new NumberFormatException("Infinity or NaN: " + d10);
            }
            this.f36452h.put(str, JsonValue.wrap(d10));
            return this;
        }

        @NonNull
        public Builder setEventValue(int i10) {
            return setEventValue(new BigDecimal(i10));
        }

        @NonNull
        public Builder addProperty(@NonNull String str, boolean z10) {
            this.f36452h.put(str, JsonValue.wrap(z10));
            return this;
        }
    }

    @NonNull
    public static Builder newBuilder(@NonNull String str) {
        return new Builder(str);
    }

    @NonNull
    public final JsonMap getEventData() {
        JsonMap.Builder newBuilder = JsonMap.newBuilder();
        String conversionSendId = UAirship.shared().getAnalytics().getConversionSendId();
        String conversionMetadata = UAirship.shared().getAnalytics().getConversionMetadata();
        newBuilder.put(EVENT_NAME, this.f36437c);
        newBuilder.put(INTERACTION_ID, this.f36441g);
        newBuilder.put(INTERACTION_TYPE, this.f36440f);
        newBuilder.put("transaction_id", this.f36439e);
        newBuilder.put(TEMPLATE_TYPE, this.f36443i);
        BigDecimal bigDecimal = this.f36438d;
        if (bigDecimal != null) {
            newBuilder.put(EVENT_VALUE, bigDecimal.movePointRight(6).longValue());
        }
        if (!UAStringUtil.isEmpty(this.f36442h)) {
            newBuilder.put(CONVERSION_SEND_ID, this.f36442h);
        } else {
            newBuilder.put(CONVERSION_SEND_ID, conversionSendId);
        }
        if (conversionMetadata != null) {
            newBuilder.put(CONVERSION_METADATA, conversionMetadata);
        } else {
            newBuilder.put(LAST_RECEIVED_METADATA, UAirship.shared().getPushManager().getLastReceivedMetadata());
        }
        if (this.f36444j.getMap().size() > 0) {
            newBuilder.put("properties", (JsonSerializable) this.f36444j);
        }
        return newBuilder.build();
    }

    @NonNull
    public String getEventName() {
        return this.f36437c;
    }

    @Nullable
    public BigDecimal getEventValue() {
        return this.f36438d;
    }

    @Nullable
    public String getInteractionId() {
        return this.f36441g;
    }

    @Nullable
    public String getInteractionType() {
        return this.f36440f;
    }

    @NonNull
    public JsonMap getProperties() {
        return this.f36444j;
    }

    @Nullable
    public String getTransactionId() {
        return this.f36439e;
    }

    @NonNull
    public final String getType() {
        return "enhanced_custom_event";
    }

    public boolean isValid() {
        boolean z10;
        if (UAStringUtil.isEmpty(this.f36437c) || this.f36437c.length() > 255) {
            UALog.e("Event name must not be null, empty, or larger than %s characters.", 255);
            z10 = false;
        } else {
            z10 = true;
        }
        BigDecimal bigDecimal = this.f36438d;
        if (bigDecimal != null) {
            BigDecimal bigDecimal2 = f36435k;
            if (bigDecimal.compareTo(bigDecimal2) > 0) {
                UALog.e("Event value is bigger than %s", bigDecimal2);
            } else {
                BigDecimal bigDecimal3 = this.f36438d;
                BigDecimal bigDecimal4 = f36436l;
                if (bigDecimal3.compareTo(bigDecimal4) < 0) {
                    UALog.e("Event value is smaller than %s", bigDecimal4);
                }
            }
            z10 = false;
        }
        String str = this.f36439e;
        if (str != null && str.length() > 255) {
            UALog.e("Transaction ID is larger than %s characters.", 255);
            z10 = false;
        }
        String str2 = this.f36441g;
        if (str2 != null && str2.length() > 255) {
            UALog.e("Interaction ID is larger than %s characters.", 255);
            z10 = false;
        }
        String str3 = this.f36440f;
        if (str3 != null && str3.length() > 255) {
            UALog.e("Interaction type is larger than %s characters.", 255);
            z10 = false;
        }
        String str4 = this.f36443i;
        if (str4 != null && str4.length() > 255) {
            UALog.e("Template type is larger than %s characters.", 255);
            z10 = false;
        }
        int length = this.f36444j.toJsonValue().toString().getBytes().length;
        if (length <= 65536) {
            return z10;
        }
        UALog.e("Total custom properties size (%s bytes) exceeds maximum size of %s bytes.", Integer.valueOf(length), 65536);
        return false;
    }

    @NonNull
    public JsonValue toJsonValue() {
        JsonMap.Builder put = JsonMap.newBuilder().put(EVENT_NAME, this.f36437c).put(INTERACTION_ID, this.f36441g).put(INTERACTION_TYPE, this.f36440f).put("transaction_id", this.f36439e).put("properties", (JsonSerializable) JsonValue.wrapOpt(this.f36444j));
        BigDecimal bigDecimal = this.f36438d;
        if (bigDecimal != null) {
            put.putOpt(EVENT_VALUE, Double.valueOf(bigDecimal.doubleValue()));
        }
        return put.build().toJsonValue();
    }

    @NonNull
    public CustomEvent track() {
        UAirship.shared().getAnalytics().addEvent(this);
        return this;
    }

    private CustomEvent(@NonNull Builder builder) {
        this.f36437c = builder.f36445a;
        this.f36438d = builder.f36446b;
        String str = null;
        this.f36439e = UAStringUtil.isEmpty(builder.f36447c) ? null : builder.f36447c;
        this.f36440f = UAStringUtil.isEmpty(builder.f36448d) ? null : builder.f36448d;
        this.f36441g = !UAStringUtil.isEmpty(builder.f36449e) ? builder.f36449e : str;
        this.f36442h = builder.f36450f;
        this.f36443i = builder.f36451g;
        this.f36444j = new JsonMap(builder.f36452h);
    }
}
