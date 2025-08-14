package nc;

import android.os.Bundle;
import com.google.firebase.analytics.ktx.AnalyticsKt;
import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.ktx.Firebase;
import gf.d;
import org.jetbrains.annotations.NotNull;

public final class a implements d {
    @NotNull
    public String a() {
        return FirebaseInstallations.getInstance().getId().toString();
    }

    public void logEvent(@NotNull String str, @NotNull Bundle bundle) {
        AnalyticsKt.getAnalytics(Firebase.INSTANCE).logEvent(str, bundle);
    }
}
