package com.urbanairship.job;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.c;
import com.urbanairship.AirshipComponent;
import com.urbanairship.json.JsonMap;
import com.urbanairship.util.Checks;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class JobInfo {
    public static final int APPEND = 1;
    public static final int KEEP = 2;
    public static final int REPLACE = 0;

    /* renamed from: a  reason: collision with root package name */
    private final String f37419a;

    /* renamed from: b  reason: collision with root package name */
    private final String f37420b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f37421c;

    /* renamed from: d  reason: collision with root package name */
    private final long f37422d;

    /* renamed from: e  reason: collision with root package name */
    private final int f37423e;

    /* renamed from: f  reason: collision with root package name */
    private final long f37424f;

    /* renamed from: g  reason: collision with root package name */
    private final JsonMap f37425g;

    /* renamed from: h  reason: collision with root package name */
    private final Set<String> f37426h;

    public static class Builder {

        /* renamed from: a  reason: collision with root package name */
        private final long f37427a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public String f37428b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public String f37429c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public boolean f37430d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public JsonMap f37431e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public int f37432f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public long f37433g;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public long f37434h;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public Set<String> f37435i;

        @NonNull
        public Builder addRateLimit(@NonNull String str) {
            this.f37435i.add(str);
            return this;
        }

        @NonNull
        public JobInfo build() {
            Checks.checkNotNull(this.f37428b, "Missing action.");
            return new JobInfo(this);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public Builder i(@Nullable String str) {
            this.f37429c = str;
            return this;
        }

        @NonNull
        public Builder setAction(@Nullable String str) {
            this.f37428b = str;
            return this;
        }

        @NonNull
        public Builder setAirshipComponent(@NonNull Class<? extends AirshipComponent> cls) {
            this.f37429c = cls.getName();
            return this;
        }

        @NonNull
        public Builder setConflictStrategy(int i10) {
            this.f37432f = i10;
            return this;
        }

        @NonNull
        public Builder setExtras(@NonNull JsonMap jsonMap) {
            this.f37431e = jsonMap;
            return this;
        }

        @NonNull
        public Builder setInitialBackOff(long j10, @NonNull TimeUnit timeUnit) {
            this.f37433g = Math.max(30000, timeUnit.toMillis(j10));
            return this;
        }

        @NonNull
        public Builder setMinDelay(long j10, @NonNull TimeUnit timeUnit) {
            this.f37434h = timeUnit.toMillis(j10);
            return this;
        }

        @NonNull
        public Builder setNetworkAccessRequired(boolean z10) {
            this.f37430d = z10;
            return this;
        }

        private Builder() {
            this.f37427a = 30000;
            this.f37432f = 0;
            this.f37433g = 30000;
            this.f37434h = 0;
            this.f37435i = new HashSet();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ConflictStrategy {
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        JobInfo jobInfo = (JobInfo) obj;
        if (this.f37421c != jobInfo.f37421c || this.f37422d != jobInfo.f37422d || this.f37423e != jobInfo.f37423e || this.f37424f != jobInfo.f37424f || !c.a(this.f37425g, jobInfo.f37425g) || !c.a(this.f37419a, jobInfo.f37419a) || !c.a(this.f37420b, jobInfo.f37420b) || !c.a(this.f37426h, jobInfo.f37426h)) {
            return false;
        }
        return true;
    }

    @NonNull
    public String getAction() {
        return this.f37419a;
    }

    @NonNull
    public String getAirshipComponentName() {
        return this.f37420b;
    }

    public int getConflictStrategy() {
        return this.f37423e;
    }

    @NonNull
    public JsonMap getExtras() {
        return this.f37425g;
    }

    public long getInitialBackOffMs() {
        return this.f37424f;
    }

    public long getMinDelayMs() {
        return this.f37422d;
    }

    @NonNull
    public Set<String> getRateLimitIds() {
        return this.f37426h;
    }

    public int hashCode() {
        return c.b(this.f37425g, this.f37419a, this.f37420b, Boolean.valueOf(this.f37421c), Long.valueOf(this.f37422d), Integer.valueOf(this.f37423e), Long.valueOf(this.f37424f), this.f37426h);
    }

    public boolean isNetworkAccessRequired() {
        return this.f37421c;
    }

    public String toString() {
        return "JobInfo{action='" + this.f37419a + '\'' + ", airshipComponentName='" + this.f37420b + '\'' + ", isNetworkAccessRequired=" + this.f37421c + ", minDelayMs=" + this.f37422d + ", conflictStrategy=" + this.f37423e + ", initialBackOffMs=" + this.f37424f + ", extras=" + this.f37425g + ", rateLimitIds=" + this.f37426h + '}';
    }

    private JobInfo(@NonNull Builder builder) {
        this.f37419a = builder.f37428b;
        this.f37420b = builder.f37429c == null ? "" : builder.f37429c;
        this.f37425g = builder.f37431e != null ? builder.f37431e : JsonMap.EMPTY_MAP;
        this.f37421c = builder.f37430d;
        this.f37422d = builder.f37434h;
        this.f37423e = builder.f37432f;
        this.f37424f = builder.f37433g;
        this.f37426h = new HashSet(builder.f37435i);
    }
}
