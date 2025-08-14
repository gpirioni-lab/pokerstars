package we;

import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.o3;
import com.pokerstars.mpbba.api.FragmentDelegate;
import org.jetbrains.annotations.NotNull;

public final class l0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final l0 f28719a = new l0();

    private l0() {
    }

    public static final int a() {
        if (MfRAMService.R1().W6()) {
            return 8;
        }
        if (l1.g("sports")) {
            return 6;
        }
        if (l1.g("casino")) {
            return 7;
        }
        if (l1.g("poker")) {
            return 2;
        }
        j.g(false, "An unrecognized flavor is being used please update the host table.");
        return 7;
    }

    @NotNull
    public static final FragmentDelegate.ScreenOrientation b(@NotNull o3 o3Var) {
        boolean c10 = c(o3Var);
        if (c10 && !o3Var.Q()) {
            return FragmentDelegate.ScreenOrientation.SENSOR;
        }
        if (c10 && o3Var.Q()) {
            return FragmentDelegate.ScreenOrientation.PORTRAIT;
        }
        if (!c10 && !o3Var.Q()) {
            return FragmentDelegate.ScreenOrientation.LANDSCAPE;
        }
        String E = o3Var.E();
        d1.f(new IllegalStateException("Both Portrait and Landscape orientations are disabled - " + E));
        return FragmentDelegate.ScreenOrientation.LANDSCAPE;
    }

    public static final boolean c(@NotNull o3 o3Var) {
        return !o3Var.S() && k1.PYR_69010.on();
    }
}
