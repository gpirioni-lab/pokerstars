package b1;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;
import com.google.auto.value.AutoValue;

@RequiresApi
@AutoValue
public abstract class t {
    @NonNull
    static t b(@NonNull Uri uri) {
        i.h(uri, "OutputUri cannot be null.");
        return new h(uri);
    }

    @NonNull
    public abstract Uri a();
}
