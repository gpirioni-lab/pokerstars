package com.urbanairship.push.fcm;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.messaging.RemoteMessage;
import com.urbanairship.PendingResult;
import com.urbanairship.push.PushMessage;
import com.urbanairship.push.PushProviderBridge;
import java.util.concurrent.Future;

public class AirshipFirebaseIntegration {

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PendingResult f37609a;

        a(PendingResult pendingResult) {
            this.f37609a = pendingResult;
        }

        public void run() {
            this.f37609a.setResult(null);
        }
    }

    public static boolean isAirshipPush(@NonNull RemoteMessage remoteMessage) {
        return new PushMessage(remoteMessage.getData()).isAirshipPush();
    }

    @NonNull
    public static Future<Void> processMessage(@NonNull Context context, @NonNull RemoteMessage remoteMessage) {
        PendingResult pendingResult = new PendingResult();
        PushProviderBridge.processPush(FcmPushProvider.class, new PushMessage(remoteMessage.getData())).execute(context, new a(pendingResult));
        return pendingResult;
    }

    public static void processMessageSync(@NonNull Context context, @NonNull RemoteMessage remoteMessage) {
        PushProviderBridge.processPush(FcmPushProvider.class, new PushMessage(remoteMessage.getData())).executeSync(context);
    }

    @Deprecated
    public static void processNewToken(@NonNull Context context) {
        processNewToken(context, (String) null);
    }

    public static void processNewToken(@NonNull Context context, @Nullable String str) {
        PushProviderBridge.requestRegistrationUpdate(context, FcmPushProvider.class, str);
    }
}
