package com.urbanairship;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.job.JobInfo;
import com.urbanairship.job.JobResult;
import com.urbanairship.json.JsonMap;
import java.util.concurrent.Executor;

public abstract class AirshipComponent {

    /* renamed from: a  reason: collision with root package name */
    private final PreferenceDataStore f36177a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final String f36178b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f36179c;

    /* renamed from: d  reason: collision with root package name */
    protected final Executor f36180d = AirshipExecutors.newSerialExecutor();

    class a implements PreferenceDataStore.PreferenceChangeListener {
        a() {
        }

        public void onPreferenceChange(@NonNull String str) {
            if (str.equals(AirshipComponent.this.f36178b)) {
                AirshipComponent airshipComponent = AirshipComponent.this;
                airshipComponent.onComponentEnableChange(airshipComponent.isComponentEnabled());
            }
        }
    }

    public AirshipComponent(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore) {
        this.f36179c = context.getApplicationContext();
        this.f36177a = preferenceDataStore;
        this.f36178b = "airshipComponent.enable_" + getClass().getName();
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Context b() {
        return this.f36179c;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public PreferenceDataStore c() {
        return this.f36177a;
    }

    /* access modifiers changed from: protected */
    public void d() {
        this.f36177a.addListener(new a());
    }

    /* access modifiers changed from: protected */
    public void e(@NonNull UAirship uAirship) {
    }

    public int getComponentGroup() {
        return -1;
    }

    @NonNull
    public Executor getJobExecutor(@NonNull JobInfo jobInfo) {
        return this.f36180d;
    }

    public boolean isComponentEnabled() {
        return this.f36177a.getBoolean(this.f36178b, true);
    }

    public boolean onAirshipDeepLink(@NonNull Uri uri) {
        return false;
    }

    /* access modifiers changed from: protected */
    public void onComponentEnableChange(boolean z10) {
    }

    public void onNewConfig(@Nullable JsonMap jsonMap) {
    }

    public JobResult onPerformJob(@NonNull UAirship uAirship, @NonNull JobInfo jobInfo) {
        return JobResult.SUCCESS;
    }

    public void onUrlConfigUpdated() {
    }

    public void setComponentEnabled(boolean z10) {
        if (isComponentEnabled() != z10) {
            this.f36177a.put(this.f36178b, z10);
        }
    }

    /* access modifiers changed from: protected */
    public void tearDown() {
    }
}
