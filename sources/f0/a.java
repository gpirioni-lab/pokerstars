package f0;

import android.content.res.Resources;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi
public class a {
    public static void a(@NonNull Resources resources, int i10, int i11, @NonNull TypedValue typedValue, boolean z10) {
        resources.getValueForDensity(i10, i11, typedValue, z10);
    }
}
