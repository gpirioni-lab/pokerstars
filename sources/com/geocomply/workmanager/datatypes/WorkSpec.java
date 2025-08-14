package com.geocomply.workmanager.datatypes;

import androidx.annotation.NonNull;
import com.geocomply.workmanager.datatypes.WorkInfo;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

public class WorkSpec {

    /* renamed from: id  reason: collision with root package name */
    public String f10660id;
    public long initialDelay;
    public Data input;
    public Data output;
    public WorkInfo.State state = WorkInfo.State.ENQUEUED;
    public String workerClassName;

    public WorkSpec(@NonNull String str, @NonNull String str2) {
        Data data = Data.EMPTY;
        this.input = data;
        this.output = data;
        this.initialDelay = 0;
        this.f10660id = str;
        this.workerClassName = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        WorkSpec workSpec = (WorkSpec) obj;
        if (this.f10660id.equals(workSpec.f10660id) && this.state == workSpec.state && this.workerClassName.equals(workSpec.workerClassName) && this.input.equals(workSpec.input) && this.initialDelay == workSpec.initialDelay) {
            return this.output.equals(workSpec.output);
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.initialDelay;
        return (((((((((this.f10660id.hashCode() * 31) + this.state.hashCode()) * 31) + this.workerClassName.hashCode()) * 31) + this.input.hashCode()) * 31) + this.output.hashCode()) * 31) + ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("{WorkSpec: ");
        sb2.append(this.f10660id);
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
        return sb2.toString();
    }

    public WorkSpec(@NonNull WorkSpec workSpec) {
        Data data = Data.EMPTY;
        this.input = data;
        this.output = data;
        this.initialDelay = 0;
        this.f10660id = workSpec.f10660id;
        this.workerClassName = workSpec.workerClassName;
        this.state = workSpec.state;
        this.input = new Data(workSpec.input);
        this.output = new Data(workSpec.output);
        this.initialDelay = workSpec.initialDelay;
    }
}
