package com.pokerstars.mpbba.api.components;

import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.components.StarsWebFragmentImpl;

public class StarsWebFragment extends StarsWebFragmentImpl {
    public StarsWebFragment initUrl(@NonNull String str, @NonNull String str2) {
        initImpl((String) null, str, str2, false);
        return this;
    }

    public StarsWebFragment initWebTag(@NonNull String str, @NonNull String str2) {
        initImpl(str, (String) null, str2, false);
        return this;
    }

    public StarsWebFragment initWebTag(@NonNull String str, @NonNull String str2, boolean z10) {
        initImpl(str, (String) null, str2, z10);
        return this;
    }
}
