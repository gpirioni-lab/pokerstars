package cf;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import ld.m1;
import org.jetbrains.annotations.NotNull;

public final class v0 extends RecyclerView.f0 {

    /* renamed from: d  reason: collision with root package name */
    public TextView f30107d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f30108e;

    public v0(@NotNull View view) {
        super(view);
        this.f30107d = (TextView) view.findViewById(m1.search_result_header_title);
        this.f30108e = (TextView) view.findViewById(m1.search_result_header_count);
        d.K(view, w1.L(y7.e().h("search-result-item-header-style")));
    }
}
