package com.urbanairship.actions;

import android.widget.Toast;
import androidx.annotation.NonNull;
import com.urbanairship.UAirship;

public class ToastAction extends Action {
    @NonNull
    public static final String DEFAULT_REGISTRY_NAME = "toast_action";
    @NonNull
    public static final String LENGTH_KEY = "length";
    @NonNull
    public static final String TEXT_KEY = "text";

    public boolean acceptsArguments(@NonNull ActionArguments actionArguments) {
        int situation = actionArguments.getSituation();
        if (situation != 0 && situation != 2 && situation != 3 && situation != 4 && situation != 5 && situation != 6) {
            return false;
        }
        if (actionArguments.getValue().getMap() != null) {
            return actionArguments.getValue().getMap().opt("text").isString();
        }
        if (actionArguments.getValue().getString() != null) {
            return true;
        }
        return false;
    }

    @NonNull
    public ActionResult perform(@NonNull ActionArguments actionArguments) {
        String str;
        int i10;
        if (actionArguments.getValue().getMap() != null) {
            i10 = actionArguments.getValue().getMap().opt("length").getInt(0);
            str = actionArguments.getValue().getMap().opt("text").getString();
        } else {
            str = actionArguments.getValue().getString();
            i10 = 0;
        }
        if (i10 == 1) {
            Toast.makeText(UAirship.getApplicationContext(), str, 1).show();
        } else {
            Toast.makeText(UAirship.getApplicationContext(), str, 0).show();
        }
        return ActionResult.newResult(actionArguments.getValue());
    }

    public boolean shouldRunOnMainThread() {
        return true;
    }
}
