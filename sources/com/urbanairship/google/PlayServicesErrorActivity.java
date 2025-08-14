package com.urbanairship.google;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.m;
import androidx.fragment.app.s;
import com.google.android.gms.common.GoogleApiAvailability;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;

public class PlayServicesErrorActivity extends s {

    public static class ErrorDialogFragment extends m {
        @NonNull
        public static ErrorDialogFragment createInstance(int i10) {
            ErrorDialogFragment errorDialogFragment = new ErrorDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("dialog_error", i10);
            errorDialogFragment.setArguments(bundle);
            return errorDialogFragment;
        }

        public void onCancel(@NonNull DialogInterface dialogInterface) {
            super.onCancel(dialogInterface);
            if (getActivity() != null) {
                getActivity().finish();
            }
        }

        @NonNull
        public Dialog onCreateDialog(@Nullable Bundle bundle) {
            int i10;
            if (getArguments() != null) {
                i10 = getArguments().getInt("dialog_error");
            } else {
                i10 = 0;
            }
            return GoogleApiAvailability.getInstance().getErrorDialog((Activity) getActivity(), i10, 1000);
        }
    }

    private void s() {
        UALog.i("Checking Google Play services.", new Object[0]);
        int isGooglePlayServicesAvailable = GooglePlayServicesUtilWrapper.isGooglePlayServicesAvailable(this);
        if (isGooglePlayServicesAvailable == 0) {
            UALog.d("Google Play services available!", new Object[0]);
            finish();
        } else if (GooglePlayServicesUtilWrapper.isUserRecoverableError(isGooglePlayServicesAvailable)) {
            UALog.d("Google Play services recoverable error: %s", Integer.valueOf(isGooglePlayServicesAvailable));
            ErrorDialogFragment.createInstance(isGooglePlayServicesAvailable).show(getSupportFragmentManager(), "error_dialog");
        } else {
            UALog.e("Unrecoverable Google Play services error: %s", Integer.valueOf(isGooglePlayServicesAvailable));
            finish();
        }
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 != 1000) {
            return;
        }
        if (i11 == -1) {
            UALog.d("Google Play services resolution received result ok.", new Object[0]);
            s();
            return;
        }
        UALog.d("Google Play services resolution canceled.", new Object[0]);
        finish();
    }

    /* access modifiers changed from: protected */
    public void onStart() {
        super.onStart();
        if (getSupportFragmentManager().n0("error_dialog") == null) {
            s();
        }
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        if (isFinishing() && GooglePlayServicesUtilWrapper.isGooglePlayServicesAvailable(this) == 0 && UAirship.shared().getPushManager().isPushEnabled()) {
            UAirship.shared().getChannel().updateRegistration();
        }
    }
}
