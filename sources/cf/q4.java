package cf;

import android.view.View;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import le.a0;
import org.jetbrains.annotations.NotNull;
import tf.q;

public final class q4 extends i {

    /* renamed from: f  reason: collision with root package name */
    private t6 f29972f;

    public static final class a extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q4 f29973a;

        a(q4 q4Var) {
            this.f29973a = q4Var;
        }

        public void H(@NotNull String str) {
            this.f29973a.w();
        }

        public void J() {
            this.f29973a.w();
        }
    }

    public q4(@NotNull View view, @NotNull String str) {
        super(view, str);
    }

    public void n(@NotNull a0 a0Var) {
        super.n(a0Var);
        q.a aVar = q.f39874p0;
        if (aVar.c().I0() || (aVar.c().J0() && k1.SESSION_TIMER.on())) {
            this.f29972f = new a(this);
            w();
        }
    }
}
