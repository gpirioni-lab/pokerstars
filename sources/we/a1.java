package we;

import android.os.Build;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.k1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public final class a1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a1 f28614a = new a1();

    /* renamed from: b  reason: collision with root package name */
    private static long f28615b;

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f28616l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "haptic feedback throttle";
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ boolean f28617l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(boolean z10) {
            super(0);
            this.f28617l = z10;
        }

        @NotNull
        public final String invoke() {
            String p10 = a3.p(Boolean.valueOf(this.f28617l));
            return p10 + " haptic feedback ";
        }
    }

    private a1() {
    }

    public final void a(boolean z10, @NotNull Fragment fragment) {
        int i10;
        boolean z11 = z10;
        if (Build.VERSION.SDK_INT >= 30 && k1.HAPTIC_FEEDBACK.on()) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - f28615b < 1000) {
                a3.f(a3.f30956a, this, (f) null, (e) null, (f[]) null, a.f28616l, 7, (Object) null);
                return;
            }
            f28615b = currentTimeMillis;
            a3.f(a3.f30956a, this, (f) null, (e) null, (f[]) null, new b(z11), 7, (Object) null);
            View view = fragment.getView();
            if (view != null) {
                view.setHapticFeedbackEnabled(true);
                if (z11) {
                    i10 = 16;
                } else {
                    i10 = 17;
                }
                view.performHapticFeedback(i10, 2);
            }
        }
    }
}
