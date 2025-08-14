package androidx.fragment.app;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

public final class z {
    public static final void b(@NotNull Fragment fragment, @NotNull String str) {
        fragment.getParentFragmentManager().w(str);
    }

    public static final void c(@NotNull Fragment fragment, @NotNull String str, @NotNull Bundle bundle) {
        fragment.getParentFragmentManager().B1(str, bundle);
    }

    public static final void d(@NotNull Fragment fragment, @NotNull String str, @NotNull Function2<? super String, ? super Bundle, Unit> function2) {
        fragment.getParentFragmentManager().C1(str, fragment, new y(function2));
    }

    /* access modifiers changed from: private */
    public static final void e(Function2 function2, String str, Bundle bundle) {
        function2.invoke(str, bundle);
    }
}
