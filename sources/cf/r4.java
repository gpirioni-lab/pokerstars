package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.pokerstars.mf.t6;
import org.jetbrains.annotations.NotNull;
import vf.q;

public final class r4 extends v4 {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final a f30010h = new a(this);

    public static final class a extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r4 f30011a;

        a(r4 r4Var) {
            this.f30011a = r4Var;
        }

        public void J() {
            this.f30011a.G(false);
        }

        public void Y() {
            this.f30011a.G(!q.E().isEmpty());
        }
    }

    public r4(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
    }

    public boolean E() {
        return !q.E().isEmpty();
    }
}
