package cf;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.fragments.r;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import ld.m1;
import le.a0;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.p1;

public final class p4 extends i {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Fragment f29949f;

    /* renamed from: g  reason: collision with root package name */
    private TextView f29950g;

    /* renamed from: h  reason: collision with root package name */
    private t6 f29951h;

    public static final class a extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p4 f29952a;

        a(p4 p4Var) {
            this.f29952a = p4Var;
        }

        public void H(@NotNull String str) {
            this.f29952a.w();
        }

        public void J() {
            this.f29952a.w();
        }
    }

    public p4(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str);
        this.f29949f = fragment;
        this.f29950g = (TextView) view.findViewById(m1.navbar_textview);
    }

    public void n(@NotNull a0 a0Var) {
        String str;
        TextView textView;
        Fragment fragment = this.f29949f;
        if (fragment instanceof r) {
            r rVar = (r) fragment;
            if (rVar != null) {
                str = rVar.getTitleText();
            } else {
                str = null;
            }
            if (p1.u(str) && (textView = this.f29950g) != null) {
                textView.setText(str);
            }
            q.a aVar = q.f39874p0;
            if (aVar.c().I0() || (aVar.c().J0() && k1.SESSION_TIMER.on())) {
                this.f29951h = new a(this);
                w();
            }
        }
    }
}
