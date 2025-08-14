package qg;

import android.util.Log;
import androidx.annotation.NonNull;

class d implements ug.d {
    d() {
    }

    public void a(@NonNull String str, @NonNull String str2) {
        Log.d(str, str2);
    }

    public void b(@NonNull String str, @NonNull String str2) {
        Log.v(str, str2);
    }

    public void c(@NonNull String str, @NonNull String str2) {
        Log.e(str, str2);
    }
}
