package com.google.android.gms.ads.h5;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi
public interface OnH5AdsEventListener {
    void onH5AdsEvent(@NonNull String str);
}
