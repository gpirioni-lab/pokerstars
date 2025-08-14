package com.pokerstars.mpbba.api.components;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

public interface ScreenReporter {
    void onFocusChanged(@NonNull Fragment fragment, boolean z10);
}
