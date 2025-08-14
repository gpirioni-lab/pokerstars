package com.geocomply.workmanager;

import android.content.Context;
import androidx.annotation.NonNull;
import com.geocomply.workmanager.datatypes.Data;
import com.geocomply.workmanager.datatypes.WorkerParameters;
import java.util.Set;
import java.util.UUID;

public abstract class Worker {
    private final WorkerParameters BuildConfig;
    private volatile boolean CancelReason;
    private boolean getCode;
    private final Context valueOf;

    public static abstract class Result {
        protected Data getCode = Data.EMPTY;

        public static final class Failure extends Result {
            public Failure() {
                this(Data.EMPTY);
            }

            public final String toString() {
                return "Failure";
            }

            public Failure(Data data) {
                this.getCode = data;
            }
        }

        public static final class Retry extends Result {
            public final String toString() {
                return "Retry";
            }
        }

        public static final class Success extends Result {
            public Success() {
                this(Data.EMPTY);
            }

            public final String toString() {
                return "Success";
            }

            public Success(Data data) {
                this.getCode = data;
            }
        }

        protected Result() {
        }

        public static Result failure() {
            return new Failure();
        }

        public static Result retry() {
            return new Retry();
        }

        public static Result success() {
            return new Success();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.getCode.equals(((Result) obj).getOutputData());
        }

        public Data getOutputData() {
            return this.getCode;
        }

        public int hashCode() {
            return (getClass().getName().hashCode() * 31) + this.getCode.hashCode();
        }

        public static Result failure(Data data) {
            return new Failure(data);
        }

        public static Result success(Data data) {
            return new Success(data);
        }
    }

    public Worker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        this.valueOf = context.getApplicationContext();
        this.BuildConfig = workerParameters;
    }

    public abstract Result doWork();

    public final Context getApplicationContext() {
        return this.valueOf;
    }

    public final UUID getId() {
        return this.BuildConfig.getId();
    }

    public final Data getInputData() {
        return this.BuildConfig.getInputData();
    }

    public final int getRunAttemptCount() {
        return this.BuildConfig.getRunAttemptCount();
    }

    public final Set<String> getTags() {
        return this.BuildConfig.getTags();
    }

    public final boolean isStopped() {
        return this.CancelReason;
    }

    public final boolean isUsed() {
        return this.getCode;
    }

    public void onStopped() {
    }

    public final void setUsed() {
        this.getCode = true;
    }

    public final void stop() {
        this.CancelReason = true;
        onStopped();
    }
}
