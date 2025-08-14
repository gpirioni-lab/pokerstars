package com.geocomply.workmanager;

import androidx.annotation.NonNull;
import com.geocomply.workmanager.WorkRequest;
import java.util.concurrent.TimeUnit;

public final class OneTimeWorkRequest extends WorkRequest {

    public static final class Builder extends WorkRequest.Builder<Builder, OneTimeWorkRequest> {
        public Builder(Class<? extends Worker> cls) {
            super(cls);
        }

        /* access modifiers changed from: package-private */
        public final /* synthetic */ WorkRequest BuildConfig() {
            return new OneTimeWorkRequest(this);
        }

        @NonNull
        public final Builder setInitialDelay(long j10, @NonNull TimeUnit timeUnit) {
            long millis = timeUnit.toMillis(j10);
            if (millis < 0) {
                millis = 0;
            }
            this.values.initialDelay = millis;
            return this;
        }

        /* access modifiers changed from: package-private */
        public final /* bridge */ /* synthetic */ WorkRequest.Builder valueOf() {
            return this;
        }
    }

    OneTimeWorkRequest(@NonNull Builder builder) {
        super(builder.BuildConfig, builder.values, builder.valueOf);
    }
}
