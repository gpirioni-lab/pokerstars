package com.urbanairship.actions;

import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.k;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.UrlAllowList;
import com.urbanairship.util.UriUtils;
import mi.d;

public class OpenExternalUrlAction extends Action {
    @NonNull
    public static final String DEFAULT_REGISTRY_NAME = "open_external_url_action";
    @NonNull
    public static final String DEFAULT_REGISTRY_SHORT_NAME = "^u";

    /* renamed from: a  reason: collision with root package name */
    private k<UrlAllowList> f36371a;

    public OpenExternalUrlAction() {
        this(new d());
    }

    public boolean acceptsArguments(@NonNull ActionArguments actionArguments) {
        int situation = actionArguments.getSituation();
        if ((situation == 0 || situation == 6 || situation == 2 || situation == 3 || situation == 4) && UriUtils.parse(actionArguments.getValue().getString()) != null) {
            return this.f36371a.get().isAllowed(actionArguments.getValue().getString(), 2);
        }
        return false;
    }

    @NonNull
    public ActionResult perform(@NonNull ActionArguments actionArguments) {
        Uri parse = UriUtils.parse(actionArguments.getValue().getString());
        UALog.i("Opening URI: %s", parse);
        Intent intent = new Intent("android.intent.action.VIEW", parse);
        intent.addFlags(268435456);
        UAirship.getApplicationContext().startActivity(intent);
        return ActionResult.newResult(actionArguments.getValue());
    }

    public boolean shouldRunOnMainThread() {
        return true;
    }

    @VisibleForTesting
    OpenExternalUrlAction(@NonNull k<UrlAllowList> kVar) {
        this.f36371a = kVar;
    }
}
