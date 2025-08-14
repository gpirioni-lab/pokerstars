package com.pokerstars.casinog.activities;

import ag.q;
import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.location.LocationManager;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.d;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import md.e;

public class CheckLocationSettingsActivity extends d {

    /* renamed from: f  reason: collision with root package name */
    LocationManager f23720f;

    /* renamed from: g  reason: collision with root package name */
    boolean f23721g;

    /* renamed from: h  reason: collision with root package name */
    boolean f23722h;

    private void u(int i10, Intent intent) {
        setResult(i10, intent);
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(LocationSettingsResponse locationSettingsResponse) {
        u(-1, (Intent) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(Exception exc) {
        if (exc instanceof ResolvableApiException) {
            try {
                ((ResolvableApiException) exc).startResolutionForResult(this, 1);
            } catch (IntentSender.SendIntentException unused) {
                u(0, (Intent) null);
            }
        } else if (((ApiException) exc).getStatusCode() != 10) {
            u(0, (Intent) null);
        } else if (this.f23721g || this.f23722h) {
            u(-1, (Intent) null);
        } else {
            startActivityForResult(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 2);
        }
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        if (i10 == 1) {
            u(i11, intent);
        } else if (i10 == 2) {
            u(-1, intent);
        } else {
            super.onActivityResult(i10, i11, intent);
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        LocationManager locationManager = (LocationManager) getSystemService("location");
        this.f23720f = locationManager;
        this.f23722h = locationManager.isProviderEnabled("gps");
        this.f23721g = this.f23720f.isProviderEnabled("network");
        LocationServices.getSettingsClient((Activity) this).checkLocationSettings(new LocationSettingsRequest.Builder().addLocationRequest(q.z()).setAlwaysShow(true).build()).addOnSuccessListener(new md.d(this)).addOnFailureListener(new e(this));
    }
}
