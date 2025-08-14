package com.ngapp.dependencies.urbanairship;

import android.content.Intent;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.urbanairship.UAirship;
import com.urbanairship.actions.ActionArguments;
import com.urbanairship.actions.ActionResult;
import com.urbanairship.actions.OpenExternalUrlAction;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import xc.a;

public final class DelayedExternalUrlAction extends OpenExternalUrlAction {
    /* access modifiers changed from: private */
    public static final void e(Intent intent) {
        UAirship.getApplicationContext().startActivity(intent);
    }

    @NotNull
    public ActionResult perform(@NotNull ActionArguments actionArguments) {
        Intent intent = new Intent("android.intent.action.VIEW", UrlUtils.safeParseUri("UrbanAirshipAutopilot", actionArguments.getValue().getString()));
        intent.addFlags(268435456);
        f0.M.postDelayed(new a(intent), 1000);
        return ActionResult.newResult(actionArguments.getValue());
    }
}
