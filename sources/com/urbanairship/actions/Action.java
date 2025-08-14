package com.urbanairship.actions;

import androidx.annotation.NonNull;
import com.urbanairship.UALog;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public abstract class Action {
    public static final int SITUATION_AUTOMATION = 6;
    public static final int SITUATION_BACKGROUND_NOTIFICATION_ACTION_BUTTON = 5;
    public static final int SITUATION_FOREGROUND_NOTIFICATION_ACTION_BUTTON = 4;
    public static final int SITUATION_MANUAL_INVOCATION = 0;
    public static final int SITUATION_PUSH_OPENED = 2;
    public static final int SITUATION_PUSH_RECEIVED = 1;
    public static final int SITUATION_WEB_VIEW_INVOCATION = 3;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Situation {
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public final ActionResult a(@NonNull ActionArguments actionArguments) {
        try {
            if (!acceptsArguments(actionArguments)) {
                UALog.d("Action %s is unable to accept arguments: %s", this, actionArguments);
                return ActionResult.a(2);
            }
            UALog.i("Running action: %s arguments: %s", this, actionArguments);
            onStart(actionArguments);
            ActionResult perform = perform(actionArguments);
            if (perform == null) {
                perform = ActionResult.newEmptyResult();
            }
            onFinish(actionArguments, perform);
            return perform;
        } catch (Exception e10) {
            UALog.e(e10, "Failed to run action %s", this);
            return ActionResult.newErrorResult(e10);
        }
    }

    public boolean acceptsArguments(@NonNull ActionArguments actionArguments) {
        return true;
    }

    public void onFinish(@NonNull ActionArguments actionArguments, @NonNull ActionResult actionResult) {
    }

    public void onStart(@NonNull ActionArguments actionArguments) {
    }

    @NonNull
    public abstract ActionResult perform(@NonNull ActionArguments actionArguments);

    public boolean shouldRunOnMainThread() {
        return false;
    }
}
