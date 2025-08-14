package com.google.android.gms.gcm;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.iid.InstanceID;
import java.io.IOException;
import java.util.regex.Pattern;

@Deprecated
public class GcmPubSub {
    private static GcmPubSub zzo;
    private static final Pattern zzq = Pattern.compile("/topics/[a-zA-Z0-9-_.~%]{1,900}");
    private InstanceID zzp;

    private GcmPubSub(Context context) {
        this.zzp = InstanceID.getInstance(context);
    }

    @Deprecated
    public static synchronized GcmPubSub getInstance(Context context) {
        GcmPubSub gcmPubSub;
        synchronized (GcmPubSub.class) {
            if (zzo == null) {
                GoogleCloudMessaging.zze(context);
                zzo = new GcmPubSub(context);
            }
            gcmPubSub = zzo;
        }
        return gcmPubSub;
    }

    @Deprecated
    public void subscribe(String str, String str2, Bundle bundle) throws IOException {
        String str3;
        String str4;
        if (str == null || str.isEmpty()) {
            String valueOf = String.valueOf(str);
            if (valueOf.length() != 0) {
                str3 = "Invalid appInstanceToken: ".concat(valueOf);
            } else {
                str3 = new String("Invalid appInstanceToken: ");
            }
            throw new IllegalArgumentException(str3);
        } else if (str2 == null || !zzq.matcher(str2).matches()) {
            String valueOf2 = String.valueOf(str2);
            if (valueOf2.length() != 0) {
                str4 = "Invalid topic name: ".concat(valueOf2);
            } else {
                str4 = new String("Invalid topic name: ");
            }
            throw new IllegalArgumentException(str4);
        } else {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putString("gcm.topic", str2);
            this.zzp.getToken(str, str2, bundle);
        }
    }

    @Deprecated
    public void unsubscribe(String str, String str2) throws IOException {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", str2);
        this.zzp.zzd(str, str2, bundle);
    }
}
