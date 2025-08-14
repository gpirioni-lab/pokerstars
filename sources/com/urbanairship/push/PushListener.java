package com.urbanairship.push;

import androidx.annotation.NonNull;

public interface PushListener {
    void onPushReceived(@NonNull PushMessage pushMessage, boolean z10);
}
