package com.urbanairship.push.fcm;

import androidx.annotation.NonNull;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

public class AirshipFirebaseMessagingService extends FirebaseMessagingService {
    public void onMessageReceived(@NonNull RemoteMessage remoteMessage) {
        AirshipFirebaseIntegration.processMessageSync(getApplicationContext(), remoteMessage);
    }

    public void onNewToken(@NonNull String str) {
        AirshipFirebaseIntegration.processNewToken(getApplicationContext(), str);
    }
}
