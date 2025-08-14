package com.urbanairship.actions;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.app.GlobalActivityMonitor;
import com.urbanairship.app.SimpleApplicationListener;
import com.urbanairship.base.Supplier;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonValue;
import com.urbanairship.permission.Permission;
import com.urbanairship.permission.PermissionRequestResult;
import com.urbanairship.permission.PermissionStatus;
import com.urbanairship.permission.PermissionsManager;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import mi.e;
import mi.f;
import mi.g;

public class PromptPermissionAction extends Action {
    @NonNull
    public static final String AFTER_PERMISSION_STATUS_RESULT_KEY = "after";
    @NonNull
    public static final String BEFORE_PERMISSION_STATUS_RESULT_KEY = "before";
    @NonNull
    public static final String DEFAULT_REGISTRY_NAME = "prompt_permission_action";
    @NonNull
    public static final String DEFAULT_REGISTRY_SHORT_NAME = "^pp";
    @NonNull
    public static final String ENABLE_AIRSHIP_USAGE_ARG_KEY = "enable_airship_usage";
    @NonNull
    public static final String FALLBACK_SYSTEM_SETTINGS_ARG_KEY = "fallback_system_settings";
    @NonNull
    public static final String PERMISSION_ARG_KEY = "permission";
    @NonNull
    public static final String PERMISSION_RESULT_KEY = "permission";
    public static final String RECEIVER_METADATA = "com.urbanairship.actions.PromptPermissionActionReceiver";

    /* renamed from: a  reason: collision with root package name */
    private final Supplier<PermissionsManager> f36372a;

    protected static class Args {
        public final boolean enableAirshipUsage;
        public final boolean fallbackSystemSettings;
        public final Permission permission;

        protected Args(@NonNull Permission permission2, boolean z10, boolean z11) {
            this.permission = permission2;
            this.enableAirshipUsage = z10;
            this.fallbackSystemSettings = z11;
        }

        @NonNull
        protected static Args a(JsonValue jsonValue) throws JsonException {
            return new Args(Permission.fromJson(jsonValue.requireMap().opt("permission")), jsonValue.requireMap().opt(PromptPermissionAction.ENABLE_AIRSHIP_USAGE_ARG_KEY).getBoolean(false), jsonValue.requireMap().opt(PromptPermissionAction.FALLBACK_SYSTEM_SETTINGS_ARG_KEY).getBoolean(false));
        }
    }

    class a extends SimpleApplicationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PermissionsManager f36373a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Args f36374b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ PermissionStatus f36375c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ResultReceiver f36376d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ GlobalActivityMonitor f36377e;

        a(PermissionsManager permissionsManager, Args args, PermissionStatus permissionStatus, ResultReceiver resultReceiver, GlobalActivityMonitor globalActivityMonitor) {
            this.f36373a = permissionsManager;
            this.f36374b = args;
            this.f36375c = permissionStatus;
            this.f36376d = resultReceiver;
            this.f36377e = globalActivityMonitor;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b(Args args, PermissionStatus permissionStatus, ResultReceiver resultReceiver, GlobalActivityMonitor globalActivityMonitor, PermissionStatus permissionStatus2) {
            PromptPermissionAction.this.sendResult(args.permission, permissionStatus, permissionStatus2, resultReceiver);
            globalActivityMonitor.removeApplicationListener(this);
        }

        public void onForeground(long j10) {
            PermissionsManager permissionsManager = this.f36373a;
            Args args = this.f36374b;
            permissionsManager.checkPermissionStatus(args.permission, new b(this, args, this.f36375c, this.f36376d, this.f36377e));
        }
    }

    public PromptPermissionAction(@NonNull Supplier<PermissionsManager> supplier) {
        this.f36372a = supplier;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(Args args, PermissionsManager permissionsManager, PermissionStatus permissionStatus, ResultReceiver resultReceiver, PermissionRequestResult permissionRequestResult) {
        if (m(args, permissionRequestResult)) {
            h(args.permission);
            GlobalActivityMonitor shared = GlobalActivityMonitor.shared(UAirship.getApplicationContext());
            shared.addApplicationListener(new a(permissionsManager, args, permissionStatus, resultReceiver, shared));
            return;
        }
        sendResult(args.permission, permissionStatus, permissionRequestResult.getPermissionStatus(), resultReceiver);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(PermissionsManager permissionsManager, Args args, ResultReceiver resultReceiver, PermissionStatus permissionStatus) {
        permissionsManager.requestPermission(args.permission, args.enableAirshipUsage, new g(this, args, permissionsManager, permissionStatus, resultReceiver));
    }

    private static void h(@NonNull Permission permission) {
        if (permission == Permission.DISPLAY_NOTIFICATIONS) {
            j();
        } else {
            i();
        }
    }

    private static void i() {
        Context applicationContext = UAirship.getApplicationContext();
        Intent addFlags = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").addCategory("android.intent.category.DEFAULT").addFlags(268435456);
        try {
            applicationContext.startActivity(addFlags.setData(Uri.parse("package:" + UAirship.getPackageName())));
        } catch (ActivityNotFoundException e10) {
            UALog.e(e10, "Unable to launch settings details activity.", new Object[0]);
        }
        Intent addFlags2 = new Intent("android.settings.APPLICATION_SETTINGS").addCategory("android.intent.category.DEFAULT").addFlags(268435456);
        try {
            applicationContext.startActivity(addFlags2.setData(Uri.parse("package:" + UAirship.getPackageName())));
        } catch (ActivityNotFoundException e11) {
            UALog.e(e11, "Unable to launch settings activity.", new Object[0]);
        }
    }

    private static void j() {
        Context applicationContext = UAirship.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                applicationContext.startActivity(new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", UAirship.getPackageName()).addFlags(268435456));
                return;
            } catch (ActivityNotFoundException e10) {
                UALog.d(e10, "Failed to launch notification settings.", new Object[0]);
            }
        }
        try {
            applicationContext.startActivity(new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("app_package", UAirship.getPackageName()).addFlags(268435456).putExtra("app_uid", UAirship.getAppInfo().uid));
        } catch (ActivityNotFoundException e11) {
            UALog.d(e11, "Failed to launch notification settings.", new Object[0]);
            i();
        }
    }

    public boolean acceptsArguments(@NonNull ActionArguments actionArguments) {
        int situation = actionArguments.getSituation();
        return situation == 0 || situation == 6 || situation == 2 || situation == 3 || situation == 4;
    }

    /* access modifiers changed from: protected */
    public Args k(ActionArguments actionArguments) throws JsonException, IllegalArgumentException {
        return Args.a(actionArguments.getValue().toJsonValue());
    }

    /* access modifiers changed from: protected */
    public void l(@NonNull Args args, @Nullable ResultReceiver resultReceiver) throws ExecutionException, InterruptedException {
        PermissionsManager permissionsManager = this.f36372a.get();
        Objects.requireNonNull(permissionsManager);
        permissionsManager.checkPermissionStatus(args.permission, new e(this, permissionsManager, args, resultReceiver));
    }

    /* access modifiers changed from: package-private */
    public boolean m(@NonNull Args args, @NonNull PermissionRequestResult permissionRequestResult) {
        if (!args.fallbackSystemSettings || permissionRequestResult.getPermissionStatus() != PermissionStatus.DENIED || !permissionRequestResult.isSilentlyDenied()) {
            return false;
        }
        return true;
    }

    @NonNull
    public final ActionResult perform(@NonNull ActionArguments actionArguments) {
        try {
            l(k(actionArguments), (ResultReceiver) actionArguments.getMetadata().getParcelable(RECEIVER_METADATA));
            return ActionResult.newEmptyResult();
        } catch (Exception e10) {
            return ActionResult.newErrorResult(e10);
        }
    }

    public void sendResult(@NonNull Permission permission, @NonNull PermissionStatus permissionStatus, @NonNull PermissionStatus permissionStatus2, @Nullable ResultReceiver resultReceiver) {
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putString("permission", permission.toJsonValue().toString());
            bundle.putString("before", permissionStatus.toJsonValue().toString());
            bundle.putString("after", permissionStatus2.toJsonValue().toString());
            resultReceiver.send(-1, bundle);
        }
    }

    public boolean shouldRunOnMainThread() {
        return true;
    }

    @Keep
    public PromptPermissionAction() {
        this(new f());
    }
}
