package p0;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import n0.f0;
import x0.e;

@RequiresApi
public final class x implements e {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<String> f13360a = new HashSet(Arrays.asList(new String[]{"heroqltevzw", "heroqltetmo", "k61v1_basic_ref"}));

    static boolean b(@NonNull f0 f0Var) {
        return f13360a.contains(Build.DEVICE.toLowerCase(Locale.US));
    }
}
