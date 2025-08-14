package com.urbanairship.actions;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public final class ActionResult {
    public static final int STATUS_ACTION_NOT_FOUND = 3;
    public static final int STATUS_COMPLETED = 1;
    public static final int STATUS_EXECUTION_ERROR = 4;
    public static final int STATUS_REJECTED_ARGUMENTS = 2;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Exception f36346a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final ActionValue f36347b;

    /* renamed from: c  reason: collision with root package name */
    private final int f36348c;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Status {
    }

    ActionResult(@Nullable ActionValue actionValue, @Nullable Exception exc, int i10) {
        this.f36347b = actionValue == null ? new ActionValue() : actionValue;
        this.f36346a = exc;
        this.f36348c = i10;
    }

    @NonNull
    static ActionResult a(int i10) {
        return new ActionResult((ActionValue) null, (Exception) null, i10);
    }

    @NonNull
    public static ActionResult newEmptyResult() {
        return new ActionResult((ActionValue) null, (Exception) null, 1);
    }

    @NonNull
    public static ActionResult newErrorResult(@Nullable Exception exc) {
        return new ActionResult((ActionValue) null, exc, 4);
    }

    @NonNull
    public static ActionResult newResult(@Nullable ActionValue actionValue) {
        return new ActionResult(actionValue, (Exception) null, 1);
    }

    @Nullable
    public Exception getException() {
        return this.f36346a;
    }

    public int getStatus() {
        return this.f36348c;
    }

    @NonNull
    public ActionValue getValue() {
        return this.f36347b;
    }
}
