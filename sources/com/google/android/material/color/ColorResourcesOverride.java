package com.google.android.material.color;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.Map;

public interface ColorResourcesOverride {
    boolean applyIfPossible(@NonNull Context context, @NonNull Map<Integer, Integer> map);

    @NonNull
    Context wrapContextIfPossible(@NonNull Context context, @NonNull Map<Integer, Integer> map);
}
