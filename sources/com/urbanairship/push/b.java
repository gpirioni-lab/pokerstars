package com.urbanairship.push;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.core.app.e1;
import com.urbanairship.push.AirshipNotificationManager;

public final /* synthetic */ class b {

    class a implements AirshipNotificationManager {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e1 f37567a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f37568b;

        a(e1 e1Var, int i10) {
            this.f37567a = e1Var;
            this.f37568b = i10;
        }

        public boolean areChannelsCreated() {
            return !this.f37567a.i().isEmpty();
        }

        public boolean areNotificationsEnabled() {
            return this.f37567a.a();
        }

        @NonNull
        public AirshipNotificationManager.PromptSupport getPromptSupport() {
            if (Build.VERSION.SDK_INT < 33) {
                return AirshipNotificationManager.PromptSupport.NOT_SUPPORTED;
            }
            if (this.f37568b >= 33) {
                return AirshipNotificationManager.PromptSupport.SUPPORTED;
            }
            return AirshipNotificationManager.PromptSupport.COMPAT;
        }
    }

    public static AirshipNotificationManager a(@NonNull Context context) {
        return new a(e1.d(context), context.getApplicationInfo().targetSdkVersion);
    }
}
