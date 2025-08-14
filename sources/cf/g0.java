package cf;

import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import bf.b;
import java.util.ArrayList;
import java.util.List;
import ld.m1;
import me.a;
import org.jetbrains.annotations.NotNull;
import ze.i;

public final class g0 extends n {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final LinearLayout f29601e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final List<o> f29602f = new ArrayList();

    public g0(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f29601e = (LinearLayout) view.findViewById(m1.swimLanesHolderLL);
    }

    public void o(@NotNull a aVar, int i10) {
        this.f29601e.setOrientation(1);
        this.f29602f.clear();
        ArrayList<a> m10 = aVar.m();
        if (m10 != null) {
            int i11 = 0;
            for (T next : m10) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    r.t();
                }
                a aVar2 = (a) next;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i10);
                sb2.append(i11);
                int parseInt = Integer.parseInt(sb2.toString());
                Fragment u10 = u();
                if (u10 != null) {
                    o b10 = b.b(aVar2, u10, this.f29601e);
                    this.f29602f.add(b10);
                    this.f29601e.addView(b10.itemView);
                    String f10 = aVar2.f();
                    if (f10 != null) {
                        List O0 = s.O0(f10, new String[]{"/"}, false, 0, 6, (Object) null);
                        int parseInt2 = Integer.parseInt((String) O0.get(0));
                        int parseInt3 = Integer.parseInt((String) O0.get(1));
                        b10.itemView.getLayoutParams().height = (this.itemView.getLayoutParams().height * parseInt2) / parseInt3;
                    }
                    i.f40865a.c(b10, aVar2, parseInt);
                }
                i11 = i12;
            }
        }
    }

    public void s(boolean z10) {
        for (o s10 : this.f29602f) {
            s10.s(z10);
        }
    }
}
