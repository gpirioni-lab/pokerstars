package com.urbanairship.app;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.urbanairship.Predicate;
import java.util.List;

public interface ActivityMonitor {
    void addActivityListener(@NonNull ActivityListener activityListener);

    void addApplicationListener(@NonNull ApplicationListener applicationListener);

    @NonNull
    List<Activity> getResumedActivities();

    @NonNull
    List<Activity> getResumedActivities(@NonNull Predicate<Activity> predicate);

    boolean isAppForegrounded();

    void removeActivityListener(@NonNull ActivityListener activityListener);

    void removeApplicationListener(@NonNull ApplicationListener applicationListener);
}
