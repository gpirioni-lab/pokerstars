package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.t6;
import org.jetbrains.annotations.NotNull;

public final class o4 extends v4 {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final a f29934h = new a(this);

    public static final class a extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o4 f29935a;

        a(o4 o4Var) {
            this.f29935a = o4Var;
        }

        public void U(int i10) {
            this.f29935a.G(i10 > 0);
        }
    }

    public o4(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
    }

    public boolean E() {
        return MfRAMService.R1().E2() > 0;
    }
}
