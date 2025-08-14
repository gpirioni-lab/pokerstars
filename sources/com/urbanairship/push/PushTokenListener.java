package com.urbanairship.push;

import androidx.annotation.NonNull;

public interface PushTokenListener {
    void onPushTokenUpdated(@NonNull String str);
}
