package cf;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import ld.m1;
import org.jetbrains.annotations.NotNull;

public class b0 extends RecyclerView.f0 {

    /* renamed from: d  reason: collision with root package name */
    private final TextView f29404d;

    /* renamed from: e  reason: collision with root package name */
    private final ImageView f29405e;

    public b0(@NotNull View view) {
        super(view);
        this.f29404d = (TextView) view.findViewById(m1.Eg);
        this.f29405e = (ImageView) view.findViewById(m1.check);
        d.K(view, w1.L(y7.e().h("@sign-up-country-item-style")));
    }

    public final ImageView m() {
        return this.f29405e;
    }

    public final TextView n() {
        return this.f29404d;
    }
}
