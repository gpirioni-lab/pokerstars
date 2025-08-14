package cf;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.y7;
import ld.m1;
import le.r;
import org.jetbrains.annotations.NotNull;
import we.o0;
import we.p1;

public final class w1 extends s {

    /* renamed from: e  reason: collision with root package name */
    private final ImageView f30173e;

    /* renamed from: f  reason: collision with root package name */
    private final TextView f30174f;

    public w1(@NotNull View view) {
        super(view);
        this.f30173e = (ImageView) view.findViewById(m1.f26671f6);
        this.f30174f = (TextView) view.findViewById(m1.Eg);
    }

    public void u(Fragment fragment) {
        String a10;
        boolean z10 = false;
        if (p1.u(p().d())) {
            TextView textView = this.f30174f;
            if (textView != null) {
                textView.setText(p().d());
            }
            TextView textView2 = this.f30174f;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
        r s10 = p().s();
        if (!(s10 == null || (a10 = s10.a()) == null)) {
            ImageView imageView = this.f30173e;
            if (imageView != null) {
                imageView.setImageResource(o0.m(a10));
            }
            ImageView imageView2 = this.f30173e;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
        }
        String c10 = p().c();
        if (c10 != null) {
            d.h(this.itemView, com.pokerstars.mf.w1.L(y7.e().h(c10)));
        }
        View view = this.itemView;
        if (p().n() != null) {
            z10 = true;
        }
        view.setClickable(z10);
    }
}
