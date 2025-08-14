package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.t6;
import org.jetbrains.annotations.NotNull;

public final class f4 extends v4 {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final a f29588h = new a(this);

    public static final class a extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f4 f29589a;

        a(f4 f4Var) {
            this.f29589a = f4Var;
        }

        public void F(long j10) {
            this.f29589a.G(j10 > 0);
        }

        public void H(@NotNull String str) {
            this.f29589a.G(MfRAMService.R1().O1() > 0);
        }

        public void J() {
            this.f29589a.G(false);
        }
    }

    public f4(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
    }

    public boolean E() {
        return MfRAMService.R1().O1() > 0;
    }
}
