package com.urbanairship.actions;

import androidx.annotation.NonNull;

public interface DeepLinkListener {
    boolean onDeepLink(@NonNull String str);
}
