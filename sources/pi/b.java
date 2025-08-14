package pi;

import com.urbanairship.PreferenceDataStore;
import com.urbanairship.PrivacyManager;
import com.urbanairship.channel.AirshipChannel;

public final /* synthetic */ class b implements PrivacyManager.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AirshipChannel f39457a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PreferenceDataStore f39458b;

    public /* synthetic */ b(AirshipChannel airshipChannel, PreferenceDataStore preferenceDataStore) {
        this.f39457a = airshipChannel;
        this.f39458b = preferenceDataStore;
    }

    public final void onEnabledFeaturesChanged() {
        AirshipChannel.m68_init_$lambda3(this.f39457a, this.f39458b);
    }
}
