package f6;

import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.IOException;
import n6.a;
import r5.c;
import r5.h;
import r5.k;
import u5.v;

public class d implements k<c> {
    @NonNull
    public c b(@NonNull h hVar) {
        return c.SOURCE;
    }

    /* renamed from: c */
    public boolean a(@NonNull v<c> vVar, @NonNull File file, @NonNull h hVar) {
        try {
            a.e(vVar.get().c(), file);
            return true;
        } catch (IOException e10) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e10);
            }
            return false;
        }
    }
}
