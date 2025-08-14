package com.urbanairship.push;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import java.util.Calendar;
import java.util.Date;

class QuietTimeInterval implements JsonSerializable {

    /* renamed from: a  reason: collision with root package name */
    private final int f37559a;

    /* renamed from: b  reason: collision with root package name */
    private final int f37560b;

    /* renamed from: c  reason: collision with root package name */
    private final int f37561c;

    /* renamed from: d  reason: collision with root package name */
    private final int f37562d;

    public static class Builder {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public int f37563a = -1;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public int f37564b = -1;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f37565c = -1;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f37566d = -1;

        @NonNull
        public QuietTimeInterval build() {
            return new QuietTimeInterval(this);
        }

        @NonNull
        public Builder setEndHour(int i10) {
            this.f37565c = i10;
            return this;
        }

        @NonNull
        public Builder setEndMin(int i10) {
            this.f37566d = i10;
            return this;
        }

        @NonNull
        public Builder setQuietTimeInterval(@NonNull Date date, @NonNull Date date2) {
            Calendar instance = Calendar.getInstance();
            instance.setTime(date);
            this.f37563a = instance.get(11);
            this.f37564b = instance.get(12);
            Calendar instance2 = Calendar.getInstance();
            instance2.setTime(date2);
            this.f37565c = instance2.get(11);
            this.f37566d = instance2.get(12);
            return this;
        }

        @NonNull
        public Builder setStartHour(int i10) {
            this.f37563a = i10;
            return this;
        }

        @NonNull
        public Builder setStartMin(int i10) {
            this.f37564b = i10;
            return this;
        }
    }

    public static QuietTimeInterval a(@NonNull JsonValue jsonValue) throws JsonException {
        JsonMap optMap = jsonValue.optMap();
        if (!optMap.isEmpty()) {
            return new Builder().setStartHour(optMap.opt("start_hour").getInt(-1)).setStartMin(optMap.opt("start_min").getInt(-1)).setEndHour(optMap.opt("end_hour").getInt(-1)).setEndMin(optMap.opt("end_min").getInt(-1)).build();
        }
        throw new JsonException("Invalid quiet time interval: " + jsonValue);
    }

    public static Builder d() {
        return new Builder();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Date[] b() {
        if (this.f37559a == -1 || this.f37560b == -1 || this.f37561c == -1 || this.f37562d == -1) {
            return null;
        }
        Calendar instance = Calendar.getInstance();
        instance.set(11, this.f37559a);
        instance.set(12, this.f37560b);
        instance.set(13, 0);
        instance.set(14, 0);
        Calendar instance2 = Calendar.getInstance();
        instance2.set(11, this.f37561c);
        instance2.set(12, this.f37562d);
        instance2.set(13, 0);
        instance2.set(14, 0);
        return new Date[]{instance.getTime(), instance2.getTime()};
    }

    /* access modifiers changed from: package-private */
    public boolean c(@NonNull Calendar calendar) {
        Calendar instance = Calendar.getInstance();
        instance.set(11, this.f37559a);
        instance.set(12, this.f37560b);
        instance.set(13, 0);
        instance.set(14, 0);
        Calendar instance2 = Calendar.getInstance();
        instance2.set(11, this.f37561c);
        instance2.set(12, this.f37562d);
        instance2.set(13, 0);
        instance2.set(14, 0);
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        if (calendar2.compareTo(instance) == 0 || calendar2.compareTo(instance2) == 0) {
            return true;
        }
        if (instance2.compareTo(instance) == 0) {
            return false;
        }
        if (instance2.after(instance)) {
            if (!calendar2.after(instance) || !calendar2.before(instance2)) {
                return false;
            }
            return true;
        } else if (calendar2.before(instance2) || calendar2.after(instance)) {
            return true;
        } else {
            return false;
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        QuietTimeInterval quietTimeInterval = (QuietTimeInterval) obj;
        if (this.f37559a == quietTimeInterval.f37559a && this.f37560b == quietTimeInterval.f37560b && this.f37561c == quietTimeInterval.f37561c && this.f37562d == quietTimeInterval.f37562d) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((((this.f37559a * 31) + this.f37560b) * 31) + this.f37561c) * 31) + this.f37562d;
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonMap.newBuilder().put("start_hour", this.f37559a).put("start_min", this.f37560b).put("end_hour", this.f37561c).put("end_min", this.f37562d).build().toJsonValue();
    }

    @NonNull
    public String toString() {
        return "QuietTimeInterval{startHour=" + this.f37559a + ", startMin=" + this.f37560b + ", endHour=" + this.f37561c + ", endMin=" + this.f37562d + '}';
    }

    private QuietTimeInterval(Builder builder) {
        this.f37559a = builder.f37563a;
        this.f37560b = builder.f37564b;
        this.f37561c = builder.f37565c;
        this.f37562d = builder.f37566d;
    }
}
