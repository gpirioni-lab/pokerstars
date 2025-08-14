package com.urbanairship.actions;

import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.base.Supplier;
import com.urbanairship.push.PushManager;
import com.urbanairship.push.PushMessage;
import com.urbanairship.util.Checks;

public class DeepLinkAction extends Action {
    @NonNull
    public static final String DEFAULT_REGISTRY_NAME = "deep_link_action";
    @NonNull
    public static final String DEFAULT_REGISTRY_SHORT_NAME = "^d";

    /* renamed from: a  reason: collision with root package name */
    private final Supplier<UAirship> f36369a;

    class a implements Supplier<UAirship> {
        a() {
        }

        /* renamed from: a */
        public UAirship get() {
            return UAirship.shared();
        }
    }

    public DeepLinkAction() {
        this(new a());
    }

    public boolean acceptsArguments(@NonNull ActionArguments actionArguments) {
        int situation = actionArguments.getSituation();
        if ((situation == 0 || situation == 6 || situation == 2 || situation == 3 || situation == 4) && actionArguments.getValue().getString() != null) {
            return true;
        }
        return false;
    }

    @NonNull
    public ActionResult perform(@NonNull ActionArguments actionArguments) {
        String string = actionArguments.getValue().getString();
        UAirship uAirship = this.f36369a.get();
        Checks.checkNotNull(string, "Missing feature.");
        Checks.checkNotNull(uAirship, "Missing airship.");
        UALog.i("Deep linking: %s", string);
        if (!uAirship.deepLink(string)) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(string)).addFlags(268435456).setPackage(UAirship.getPackageName());
            PushMessage pushMessage = (PushMessage) actionArguments.getMetadata().getParcelable(ActionArguments.PUSH_MESSAGE_METADATA);
            if (pushMessage != null) {
                intent.putExtra(PushManager.EXTRA_PUSH_MESSAGE_BUNDLE, pushMessage.getPushBundle());
            }
            UAirship.getApplicationContext().startActivity(intent);
        }
        return ActionResult.newResult(actionArguments.getValue());
    }

    public boolean shouldRunOnMainThread() {
        return true;
    }

    @VisibleForTesting
    DeepLinkAction(@NonNull Supplier<UAirship> supplier) {
        this.f36369a = supplier;
    }
}
