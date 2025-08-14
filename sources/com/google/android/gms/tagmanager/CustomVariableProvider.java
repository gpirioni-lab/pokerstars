package com.google.android.gms.tagmanager;

import androidx.annotation.NonNull;
import java.util.Map;

public interface CustomVariableProvider {
    @NonNull
    String getValue(@NonNull Map<String, Object> map);
}
