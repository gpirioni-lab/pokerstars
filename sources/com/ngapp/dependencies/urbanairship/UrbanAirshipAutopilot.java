package com.ngapp.dependencies.urbanairship;

import android.content.Context;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.urbanairship.AirshipConfigOptions;
import com.urbanairship.Autopilot;
import com.urbanairship.UAirship;
import com.urbanairship.actions.ActionRegistry;
import com.urbanairship.actions.OpenExternalUrlAction;
import kc.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import uk.pokerstars.casino.R;

public final class UrbanAirshipAutopilot extends Autopilot {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f21305c = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AirshipConfigOptions createAirshipConfigOptions(@NotNull Context context) {
        AirshipConfigOptions.Builder builder = new AirshipConfigOptions.Builder();
        builder.setInProduction(true);
        b b10 = b.f26461i.b(context);
        builder.setProductionAppKey(b10.a());
        builder.setProductionAppSecret(b10.e());
        builder.setUrlAllowList(context.getResources().getStringArray(R.array.airshipUrlAllowList));
        builder.setNotificationIcon(R.drawable.ic_statusbar);
        builder.setNotificationAccentColor(androidx.core.content.a.getColor(context, R.color.notification_red));
        builder.setNotificationChannel(OTVendorListMode.GENERAL);
        builder.setAnalyticsEnabled(true);
        return builder.build();
    }

    public void onAirshipReady(@NotNull UAirship uAirship) {
        ActionRegistry.Entry entry = uAirship.getActionRegistry().getEntry(OpenExternalUrlAction.DEFAULT_REGISTRY_NAME);
        if (entry != null) {
            entry.setDefaultAction(new DelayedExternalUrlAction());
        }
        xc.b bVar = new xc.b();
        uAirship.getPushManager().addPushTokenListener(bVar);
        uAirship.getPushManager().setNotificationListener(bVar);
        uAirship.getChannel().addChannelListener(bVar);
        uAirship.getPrivacyManager().enable(64);
    }
}
