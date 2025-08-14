package com.urbanairship.actions;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.d0;
import com.google.firebase.perf.FirebasePerformance;
import com.urbanairship.AirshipExecutors;
import com.urbanairship.Autopilot;
import com.urbanairship.R;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.activity.ThemedActivity;
import com.urbanairship.http.Request;
import com.urbanairship.http.RequestException;
import com.urbanairship.http.Response;
import com.urbanairship.util.UAHttpStatusUtil;
import java.util.Map;
import mi.j;
import mi.k;

public class WalletLoadingActivity extends ThemedActivity {

    /* renamed from: h  reason: collision with root package name */
    private final d0<a> f36386h = new d0<>();

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        Uri f36387a;

        /* renamed from: b  reason: collision with root package name */
        Exception f36388b;

        public a(Uri uri, Exception exc) {
            this.f36387a = uri;
            this.f36388b = exc;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(a aVar) {
        if (aVar.f36388b != null || aVar.f36387a == null) {
            finish();
        } else {
            startActivity(new Intent("android.intent.action.VIEW", aVar.f36387a));
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String x(int i10, Map map, String str) throws Exception {
        if (UAHttpStatusUtil.inRedirectionRange(i10)) {
            return (String) map.get("Location");
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(Uri uri) {
        try {
            UALog.d("Runner starting", new Object[0]);
            Response execute = UAirship.shared().getRuntimeConfig().getRequestSession().execute(new Request(uri, FirebasePerformance.HttpMethod.GET, false), new k());
            if (execute.getResult() != null) {
                this.f36386h.postValue(new a(Uri.parse((String) execute.getResult()), (Exception) null));
                return;
            }
            UALog.w("No result found for Wallet URL, finishing action.", new Object[0]);
            this.f36386h.postValue(new a((Uri) null, (Exception) null));
        } catch (RequestException e10) {
            this.f36386h.postValue(new a((Uri) null, e10));
        }
    }

    private void z(@NonNull Uri uri) {
        AirshipExecutors.threadPoolExecutor().submit(new j(this, uri));
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.ua_activity_wallet_loading);
        Autopilot.automaticTakeOff(getApplication());
        Uri data = getIntent().getData();
        if (data == null) {
            UALog.w("User URI null, unable to process link.", new Object[0]);
            finish();
            return;
        }
        this.f36386h.observe(this, new c(this));
        z(data);
    }
}
