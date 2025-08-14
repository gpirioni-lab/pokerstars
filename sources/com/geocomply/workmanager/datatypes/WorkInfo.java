package com.geocomply.workmanager.datatypes;

import androidx.annotation.NonNull;
import java.util.Objects;
import java.util.UUID;

public final class WorkInfo {
    private final UUID CancelReason;
    private final State getCode;
    private final Data valueOf;

    public enum State {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED;

        public final boolean isFinished() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }

    public WorkInfo(@NonNull UUID uuid, @NonNull State state, @NonNull Data data) {
        this.CancelReason = uuid;
        this.getCode = state;
        this.valueOf = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WorkInfo.class != obj.getClass()) {
            return false;
        }
        WorkInfo workInfo = (WorkInfo) obj;
        if (Objects.equals(this.CancelReason, workInfo.CancelReason) && this.getCode == workInfo.getCode) {
            return Objects.equals(this.valueOf, workInfo.valueOf);
        }
        return false;
    }

    public final UUID getId() {
        return this.CancelReason;
    }

    public final Data getOutputData() {
        return this.valueOf;
    }

    public final State getState() {
        return this.getCode;
    }

    public final int hashCode() {
        return (((this.CancelReason.hashCode() * 31) + this.getCode.hashCode()) * 31) + this.valueOf.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WorkInfo{mId='");
        sb2.append(this.CancelReason);
        sb2.append('\'');
        sb2.append(", mState=");
        sb2.append(this.getCode);
        sb2.append(", mOutputData=");
        sb2.append(this.valueOf);
        sb2.append('}');
        return sb2.toString();
    }
}
