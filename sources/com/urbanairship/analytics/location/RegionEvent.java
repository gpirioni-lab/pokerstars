package com.urbanairship.analytics.location;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.UALog;
import com.urbanairship.analytics.Event;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.Checks;
import com.urbanairship.util.UAStringUtil;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;

public class RegionEvent extends Event implements JsonSerializable {
    public static final int BOUNDARY_EVENT_ENTER = 1;
    public static final int BOUNDARY_EVENT_EXIT = 2;
    public static final int MAX_CHARACTER_LENGTH = 255;
    public static final double MAX_LATITUDE = 90.0d;
    public static final double MAX_LONGITUDE = 180.0d;
    public static final double MIN_LATITUDE = -90.0d;
    public static final double MIN_LONGITUDE = -180.0d;
    @NonNull
    public static final String REGION_ID = "region_id";
    @NonNull
    public static final String TYPE = "region_event";

    /* renamed from: c  reason: collision with root package name */
    private final String f36548c;

    /* renamed from: d  reason: collision with root package name */
    private final String f36549d;

    /* renamed from: e  reason: collision with root package name */
    private final int f36550e;

    /* renamed from: f  reason: collision with root package name */
    private final CircularRegion f36551f;

    /* renamed from: g  reason: collision with root package name */
    private final ProximityRegion f36552g;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Boundary {
    }

    public static class Builder {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public String f36553a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public String f36554b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f36555c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public CircularRegion f36556d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public ProximityRegion f36557e;

        @NonNull
        public RegionEvent build() {
            boolean z10;
            Checks.checkNotNull(this.f36553a, "Region identifier must not be null");
            Checks.checkNotNull(this.f36554b, "Region event source must not be null");
            Checks.checkArgument(!UAStringUtil.isEmpty(this.f36553a), "Region identifier must be greater than 0 characters.");
            boolean z11 = false;
            if (this.f36553a.length() <= 255) {
                z10 = true;
            } else {
                z10 = false;
            }
            Checks.checkArgument(z10, "Region identifier exceeds max identifier length: 255");
            Checks.checkArgument(!UAStringUtil.isEmpty(this.f36554b), "Source must be greater than 0 characters.");
            if (this.f36554b.length() <= 255) {
                z11 = true;
            }
            Checks.checkArgument(z11, "Source exceeds max source length: 255");
            int i10 = this.f36555c;
            if (i10 >= 1 && i10 <= 2) {
                return new RegionEvent(this);
            }
            throw new IllegalArgumentException("The boundary event must either be an entrance (1) or an exit (2).");
        }

        @NonNull
        public Builder setBoundaryEvent(int i10) {
            this.f36555c = i10;
            return this;
        }

        @NonNull
        public Builder setCircularRegion(@Nullable CircularRegion circularRegion) {
            this.f36556d = circularRegion;
            return this;
        }

        @NonNull
        public Builder setProximityRegion(@Nullable ProximityRegion proximityRegion) {
            this.f36557e = proximityRegion;
            return this;
        }

        @NonNull
        public Builder setRegionId(@NonNull String str) {
            this.f36553a = str;
            return this;
        }

        @NonNull
        public Builder setSource(@NonNull String str) {
            this.f36554b = str;
            return this;
        }

        private Builder() {
        }
    }

    static boolean d(@NonNull String str) {
        return str.length() <= 255 && str.length() > 0;
    }

    static boolean e(@NonNull Double d10) {
        return d10.doubleValue() <= 90.0d && d10.doubleValue() >= -90.0d;
    }

    static boolean f(@NonNull Double d10) {
        return d10.doubleValue() <= 180.0d && d10.doubleValue() >= -180.0d;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    public int getBoundaryEvent() {
        return this.f36550e;
    }

    @NonNull
    public final JsonMap getEventData() {
        String str;
        JsonMap.Builder put = JsonMap.newBuilder().put(REGION_ID, this.f36549d).put("source", this.f36548c);
        if (this.f36550e == 1) {
            str = "enter";
        } else {
            str = "exit";
        }
        JsonMap.Builder put2 = put.put("action", str);
        ProximityRegion proximityRegion = this.f36552g;
        if (proximityRegion != null && proximityRegion.isValid()) {
            JsonMap.Builder putOpt = JsonMap.newBuilder().put("proximity_id", this.f36552g.getProximityId()).put("major", this.f36552g.getMajor()).put("minor", this.f36552g.getMinor()).putOpt("rssi", this.f36552g.getRssi());
            if (this.f36552g.getLatitude() != null) {
                putOpt.put("latitude", Double.toString(this.f36552g.getLatitude().doubleValue()));
            }
            if (this.f36552g.getLongitude() != null) {
                putOpt.put("longitude", Double.toString(this.f36552g.getLongitude().doubleValue()));
            }
            put2.put("proximity", (JsonSerializable) putOpt.build());
        }
        CircularRegion circularRegion = this.f36551f;
        if (circularRegion != null && circularRegion.isValid()) {
            JsonMap.Builder newBuilder = JsonMap.newBuilder();
            Locale locale = Locale.US;
            put2.put("circular_region", (JsonSerializable) newBuilder.put("radius", String.format(locale, "%.1f", new Object[]{Double.valueOf(this.f36551f.getRadius())})).put("latitude", String.format(locale, "%.7f", new Object[]{Double.valueOf(this.f36551f.getLatitude())})).put("longitude", String.format(locale, "%.7f", new Object[]{Double.valueOf(this.f36551f.getLongitude())})).build());
        }
        return put2.build();
    }

    public int getPriority() {
        return 2;
    }

    @NonNull
    public final String getType() {
        return TYPE;
    }

    public boolean isValid() {
        String str = this.f36549d;
        if (str == null || this.f36548c == null) {
            UALog.e("The region ID and source must not be null.", new Object[0]);
            return false;
        } else if (!d(str)) {
            UALog.e("The region ID must not be greater than %s or less than %s characters in length.", 255, 1);
            return false;
        } else if (!d(this.f36548c)) {
            UALog.e("The source must not be greater than %s or less than %s characters in length.", 255, 1);
            return false;
        } else {
            int i10 = this.f36550e;
            if (i10 >= 1 && i10 <= 2) {
                return true;
            }
            UALog.e("The boundary event must either be an entrance (%s) or an exit (%s).", 1, 2);
            return false;
        }
    }

    @NonNull
    public JsonValue toJsonValue() {
        return getEventData().toJsonValue();
    }

    private RegionEvent(@NonNull Builder builder) {
        this.f36549d = builder.f36553a;
        this.f36548c = builder.f36554b;
        this.f36550e = builder.f36555c;
        this.f36551f = builder.f36556d;
        this.f36552g = builder.f36557e;
    }
}
