package com.urbanairship.actions;

import androidx.annotation.NonNull;

public interface ActionCompletionCallback {
    void onFinish(@NonNull ActionArguments actionArguments, @NonNull ActionResult actionResult);
}
