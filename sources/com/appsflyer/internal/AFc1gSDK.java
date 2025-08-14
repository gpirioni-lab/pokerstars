package com.appsflyer.internal;

import androidx.annotation.NonNull;
import org.json.JSONException;

public interface AFc1gSDK<ResponseType> {
    @NonNull
    ResponseType values(String str) throws JSONException;
}
