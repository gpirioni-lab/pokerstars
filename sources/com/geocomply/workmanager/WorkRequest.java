package com.geocomply.workmanager;

import androidx.annotation.NonNull;
import com.geocomply.workmanager.datatypes.Data;
import com.geocomply.workmanager.datatypes.WorkSpec;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public abstract class WorkRequest {
    private final Set<String> BuildConfig;
    private final UUID getCode;
    private final WorkSpec valueOf;

    public static abstract class Builder<B extends Builder, W extends WorkRequest> {
        UUID BuildConfig;
        Set<String> valueOf = new HashSet();
        WorkSpec values;

        Builder(Class<? extends Worker> cls) {
            UUID randomUUID = UUID.randomUUID();
            this.BuildConfig = randomUUID;
            this.values = new WorkSpec(randomUUID.toString(), cls.getName());
            addTag(cls.getName());
        }

        /* access modifiers changed from: package-private */
        public abstract W BuildConfig();

        public final B addTag(String str) {
            this.valueOf.add(str);
            return valueOf();
        }

        public final W build() {
            W BuildConfig2 = BuildConfig();
            this.BuildConfig = UUID.randomUUID();
            WorkSpec workSpec = new WorkSpec(this.values);
            this.values = workSpec;
            workSpec.f10660id = this.BuildConfig.toString();
            return BuildConfig2;
        }

        public final B setInputData(Data data) {
            this.values.input = data;
            return valueOf();
        }

        /* access modifiers changed from: package-private */
        public abstract B valueOf();
    }

    protected WorkRequest(@NonNull UUID uuid, @NonNull WorkSpec workSpec, Set<String> set) {
        this.getCode = uuid;
        this.valueOf = workSpec;
        this.BuildConfig = set;
    }

    public UUID getId() {
        return this.getCode;
    }

    public String getStringId() {
        return this.getCode.toString();
    }

    public Set<String> getTags() {
        return this.BuildConfig;
    }

    public WorkSpec getWorkSpec() {
        return this.valueOf;
    }
}
