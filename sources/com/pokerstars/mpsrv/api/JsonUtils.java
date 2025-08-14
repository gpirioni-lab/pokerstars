package com.pokerstars.mpsrv.api;

import androidx.annotation.NonNull;
import com.pokerstars.mpsrv.Error;
import org.json.JSONObject;

public class JsonUtils {
    public static JSONObject errorInfoToJsonObject(@NonNull Error error) {
        return new JSONObject(error.getInfo());
    }
}
