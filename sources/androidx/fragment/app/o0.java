package androidx.fragment.app;

import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Nullable;

public class o0 {
    public static void a(@Nullable Fragment fragment) {
        Bundle bundle;
        if (Build.VERSION.SDK_INT == 29 && fragment != null && (bundle = fragment.mSavedFragmentState) != null) {
            bundle.setClassLoader(fragment.getClass().getClassLoader());
        }
    }
}
