package da;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.a;
import ea.e;
import ea.f;
import ea.j;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import u9.d;
import w9.c;

public class b extends a implements a {

    /* renamed from: c  reason: collision with root package name */
    private Context f24837c;

    /* renamed from: d  reason: collision with root package name */
    private List<c> f24838d;

    /* renamed from: e  reason: collision with root package name */
    private e f24839e;

    /* renamed from: f  reason: collision with root package name */
    private ca.a f24840f;

    /* renamed from: g  reason: collision with root package name */
    private e f24841g = new ea.c();

    public b(Context context, List<c> list, e eVar, ca.a aVar) {
        this.f24837c = context;
        this.f24838d = list;
        this.f24839e = eVar;
        this.f24840f = aVar;
    }

    private int u() {
        return this.f24837c.getResources().getDisplayMetrics().widthPixels;
    }

    public void a(@NotNull ImageView imageView, @NotNull String str) {
        e eVar = this.f24839e;
        if (eVar != null) {
            eVar.a(imageView, str);
        }
    }

    public void b(ViewGroup viewGroup, int i10, @NonNull Object obj) {
        viewGroup.removeView((View) obj);
    }

    public int e() {
        return this.f24838d.size();
    }

    public float h(int i10) {
        float f10;
        DisplayMetrics displayMetrics = this.f24837c.getResources().getDisplayMetrics();
        TypedValue typedValue = new TypedValue();
        this.f24837c.getResources().getValue(d.structured_content_width_percent, typedValue, true);
        if (typedValue.type == 6) {
            f10 = typedValue.getFraction(1.0f, 1.0f);
        } else {
            f10 = 0.0f;
        }
        float u10 = (float) u();
        return ((((f10 * u10) / u10) + 0.1f) * displayMetrics.scaledDensity) / displayMetrics.density;
    }

    @NonNull
    public Object i(ViewGroup viewGroup, int i10) {
        j jVar = new j(this.f24837c, this.f24840f, this.f24841g, (f) null);
        jVar.M(this);
        this.f24838d.get(i10).a(jVar);
        viewGroup.addView(jVar.G());
        return jVar.G();
    }

    public boolean j(@NonNull View view, @NonNull Object obj) {
        return view == obj;
    }
}
