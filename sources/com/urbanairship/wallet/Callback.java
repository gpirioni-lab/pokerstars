package com.urbanairship.wallet;

import androidx.annotation.NonNull;

public interface Callback {
    void onError(int i10);

    void onResult(@NonNull Pass pass);
}
