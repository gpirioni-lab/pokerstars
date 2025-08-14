package com.urbanairship.actions;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public final class ActionArguments {
    @NonNull
    public static final String ACTION_SCHEDULE_ID_METADATA = "com.urbanairship.ACTION_SCHEDULE_ID";
    @NonNull
    public static final String PUSH_MESSAGE_METADATA = "com.urbanairship.PUSH_MESSAGE";
    @NonNull
    public static final String REGISTRY_ACTION_NAME_METADATA = "com.urbanairship.REGISTRY_ACTION_NAME";
    @NonNull
    public static final String REMOTE_INPUT_METADATA = "com.urbanairship.REMOTE_INPUT";
    @NonNull
    public static final String RICH_PUSH_ID_METADATA = "com.urbanairship.RICH_PUSH_ID_METADATA";

    /* renamed from: a  reason: collision with root package name */
    private final int f36337a;

    /* renamed from: b  reason: collision with root package name */
    private final ActionValue f36338b;

    /* renamed from: c  reason: collision with root package name */
    private final Bundle f36339c;

    public ActionArguments(int i10, @Nullable ActionValue actionValue, @Nullable Bundle bundle) {
        Bundle bundle2;
        this.f36337a = i10;
        this.f36338b = actionValue == null ? new ActionValue() : actionValue;
        if (bundle != null) {
            bundle2 = new Bundle(bundle);
        }
        this.f36339c = bundle2;
    }

    @NonNull
    public Bundle getMetadata() {
        return this.f36339c;
    }

    public int getSituation() {
        return this.f36337a;
    }

    @NonNull
    public ActionValue getValue() {
        return this.f36338b;
    }

    @NonNull
    public String toString() {
        return "ActionArguments { situation: " + this.f36337a + ", value: " + this.f36338b + ", metadata: " + this.f36339c + " }";
    }
}
