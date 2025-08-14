package nd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.m8;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;

public final class v0 extends BaseAdapter {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<m8> f27446a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final JsonObject f27447b = w1.L(y7.e().h("@sign-up-province-item-style"));

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final TextView f27448a;

        /* renamed from: b  reason: collision with root package name */
        private final ImageView f27449b;

        public a(View view) {
            TextView textView;
            ImageView imageView;
            ImageView imageView2 = null;
            if (view != null) {
                textView = (TextView) view.findViewById(m1.Eg);
            } else {
                textView = null;
            }
            this.f27448a = !(textView instanceof TextView) ? null : textView;
            if (view != null) {
                imageView = (ImageView) view.findViewById(m1.check);
            } else {
                imageView = null;
            }
            this.f27449b = imageView instanceof ImageView ? imageView : imageView2;
        }

        public final ImageView a() {
            return this.f27449b;
        }

        public final TextView b() {
            return this.f27448a;
        }
    }

    public v0(@NotNull List<m8> list) {
        this.f27446a = list;
    }

    @NotNull
    /* renamed from: a */
    public m8 getItem(int i10) {
        return this.f27446a.get(i10);
    }

    public int getCount() {
        return this.f27446a.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public View getView(int i10, View view, @NotNull ViewGroup viewGroup) {
        a aVar;
        int i11 = 0;
        if (view == null) {
            view = LayoutInflater.from(f0.y0()).inflate(o1.row_province, viewGroup, false);
            aVar = new a(view);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        m8 m8Var = this.f27446a.get(i10);
        TextView b10 = aVar.b();
        if (b10 != null) {
            b10.setText(m8Var.b());
        }
        ImageView a10 = aVar.a();
        if (a10 != null) {
            if (!Intrinsics.a(m8Var, MfRAMService.R1().s2())) {
                i11 = 8;
            }
            a10.setVisibility(i11);
        }
        d.K(view, this.f27447b);
        return view;
    }
}
