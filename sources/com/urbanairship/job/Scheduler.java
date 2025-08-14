package com.urbanairship.job;

import android.content.Context;
import androidx.annotation.NonNull;

public interface Scheduler {
    void schedule(@NonNull Context context, @NonNull JobInfo jobInfo, long j10) throws SchedulerException;
}
