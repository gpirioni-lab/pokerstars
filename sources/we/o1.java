package we;

import com.pokerstars.casinog.fragments.u7;
import com.pokerstars.casinog.fragments.x7;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.v1;
import com.pokerstars.mf.w;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class o1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final o1 f28755a = new o1();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f28756b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static Boolean f28757c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final a f28758d = new a();

    public static final class a implements Runnable {
        a() {
        }

        public void run() {
            if (!Intrinsics.a(o1.f28757c, Boolean.valueOf(v1.e())) && k1.DYNAMIC_TAB_BAR.on()) {
                x7.b bVar = x7.A0;
                if (bVar.c() instanceof u7) {
                    o1.f28757c = Boolean.valueOf(v1.e());
                    ((u7) bVar.c()).B2();
                }
            }
            f0.M.postDelayed(this, 5000);
        }
    }

    private o1() {
    }

    public final void c() {
        f28757c = Boolean.valueOf(v1.e());
        if (w.f31748c.m() && !f28756b) {
            f28756b = true;
            f0.M.post(f28758d);
        }
    }
}
