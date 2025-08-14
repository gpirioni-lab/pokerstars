package com.urbanairship.actions;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.Autopilot;
import com.urbanairship.R;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.activity.ThemedActivity;
import com.urbanairship.util.AppStoreUtils;

public class RateAppActivity extends ThemedActivity {

    /* renamed from: h  reason: collision with root package name */
    private AlertDialog f36379h;

    class a implements DialogInterface.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f36380a;

        a(Context context) {
            this.f36380a = context;
        }

        public void onClick(@NonNull DialogInterface dialogInterface, int i10) {
            try {
                UAirship shared = UAirship.shared();
                RateAppActivity.this.startActivity(AppStoreUtils.getAppStoreIntent(this.f36380a, shared.getPlatformType(), shared.getAirshipConfigOptions()));
            } catch (ActivityNotFoundException e10) {
                UALog.e(e10, "No web browser available to handle request to open the store link.", new Object[0]);
            }
            dialogInterface.cancel();
            RateAppActivity.this.finish();
        }
    }

    class b implements DialogInterface.OnClickListener {
        b() {
        }

        public void onClick(@NonNull DialogInterface dialogInterface, int i10) {
            dialogInterface.cancel();
            RateAppActivity.this.finish();
        }
    }

    class c implements DialogInterface.OnCancelListener {
        c() {
        }

        public void onCancel(@NonNull DialogInterface dialogInterface) {
            dialogInterface.cancel();
            RateAppActivity.this.finish();
        }
    }

    private void t() {
        AlertDialog alertDialog = this.f36379h;
        if (alertDialog == null || !alertDialog.isShowing()) {
            Intent intent = getIntent();
            if (intent == null) {
                UALog.e("RateAppActivity - Started activity with null intent.", new Object[0]);
                finish();
                return;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            if (intent.getStringExtra("title") != null) {
                builder.setTitle(intent.getStringExtra("title"));
            } else {
                builder.setTitle(getString(R.string.ua_rate_app_action_default_title, new Object[]{u()}));
            }
            if (intent.getStringExtra("body") != null) {
                builder.setMessage(intent.getStringExtra("body"));
            } else {
                String string = getString(R.string.ua_rate_app_action_default_rate_positive_button);
                builder.setMessage(getString(R.string.ua_rate_app_action_default_body, new Object[]{string}));
            }
            builder.setPositiveButton(getString(R.string.ua_rate_app_action_default_rate_positive_button), new a(this));
            builder.setNegativeButton(getString(R.string.ua_rate_app_action_default_rate_negative_button), new b());
            builder.setOnCancelListener(new c());
            AlertDialog create = builder.create();
            this.f36379h = create;
            create.setCancelable(true);
            this.f36379h.show();
        }
    }

    @NonNull
    private String u() {
        String packageName = UAirship.getApplicationContext().getPackageName();
        PackageManager packageManager = UAirship.getApplicationContext().getPackageManager();
        try {
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 128));
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    private void v(@Nullable Uri uri, @Nullable Bundle bundle) {
        UALog.d("Relaunching activity", new Object[0]);
        finish();
        Intent flags = new Intent().setClass(this, getClass()).setData(uri).setFlags(268435456);
        if (bundle != null) {
            flags.putExtras(bundle);
        }
        startActivity(flags);
    }

    public void onCloseButtonClick(@NonNull View view) {
        finish();
    }

    @SuppressLint({"NewApi"})
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Autopilot.automaticTakeOff(getApplication());
        if (!UAirship.isTakingOff() && !UAirship.isFlying()) {
            UALog.e("RateAppActivity - unable to create activity, takeOff not called.", new Object[0]);
            finish();
        }
    }

    public void onNewIntent(@NonNull Intent intent) {
        super.onNewIntent(intent);
        UALog.d("New intent received for rate app activity", new Object[0]);
        v(intent.getData(), intent.getExtras());
    }

    @SuppressLint({"NewApi"})
    public void onPause() {
        super.onPause();
    }

    @SuppressLint({"NewApi"})
    public void onResume() {
        super.onResume();
        t();
    }
}
