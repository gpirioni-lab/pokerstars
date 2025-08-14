package com.urbanairship.actions;

import androidx.annotation.NonNull;
import com.urbanairship.actions.PromptPermissionAction;
import com.urbanairship.base.Supplier;
import com.urbanairship.json.JsonException;
import com.urbanairship.modules.location.AirshipLocationClient;
import com.urbanairship.permission.Permission;
import com.urbanairship.permission.PermissionsManager;
import mi.b;
import mi.c;

public class EnableFeatureAction extends PromptPermissionAction {
    @NonNull
    public static final String DEFAULT_REGISTRY_NAME = "enable_feature";
    @NonNull
    public static final String DEFAULT_REGISTRY_SHORT_NAME = "^ef";
    @NonNull
    public static final String FEATURE_BACKGROUND_LOCATION = "background_location";
    @NonNull
    public static final String FEATURE_LOCATION = "location";
    @NonNull
    public static final String FEATURE_USER_NOTIFICATIONS = "user_notifications";

    /* renamed from: b  reason: collision with root package name */
    private final Supplier<AirshipLocationClient> f36370b;

    public EnableFeatureAction(@NonNull Supplier<PermissionsManager> supplier, @NonNull Supplier<AirshipLocationClient> supplier2) {
        super(supplier);
        this.f36370b = supplier2;
    }

    /* access modifiers changed from: protected */
    public PromptPermissionAction.Args k(ActionArguments actionArguments) throws JsonException, IllegalArgumentException {
        String requireString = actionArguments.getValue().toJsonValue().requireString();
        requireString.hashCode();
        char c10 = 65535;
        switch (requireString.hashCode()) {
            case 845239156:
                if (requireString.equals(FEATURE_USER_NOTIFICATIONS)) {
                    c10 = 0;
                    break;
                }
                break;
            case 954101670:
                if (requireString.equals(FEATURE_BACKGROUND_LOCATION)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1901043637:
                if (requireString.equals("location")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return new PromptPermissionAction.Args(Permission.DISPLAY_NOTIFICATIONS, true, true);
            case 1:
            case 2:
                return new PromptPermissionAction.Args(Permission.LOCATION, true, true);
            default:
                return super.k(actionArguments);
        }
    }

    public void onStart(@NonNull ActionArguments actionArguments) {
        AirshipLocationClient airshipLocationClient;
        super.onStart(actionArguments);
        if (FEATURE_BACKGROUND_LOCATION.equalsIgnoreCase(actionArguments.getValue().getString("")) && (airshipLocationClient = this.f36370b.get()) != null) {
            airshipLocationClient.setBackgroundLocationAllowed(true);
        }
    }

    public EnableFeatureAction() {
        this(new b(), new c());
    }
}
