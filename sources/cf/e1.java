package cf;

import ae.x3;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;
import vf.r0;
import we.g0;
import ze.i;

public final class e1 extends n {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final x3 f29552e;

    public e1(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f29552e = x3.a(view);
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        String str;
        super.m(jsonObject, i10);
        int size = r0.f40477a.r0().size();
        for (int i11 = 0; i11 < size; i11++) {
            Fragment u10 = u();
            if (u10 != null) {
                i.a aVar = i.f40865a;
                if (g0.z()) {
                    str = "prize-line-style";
                } else {
                    str = "prize-line-style-land";
                }
                o d10 = aVar.d("prize-line-widget", str, this.f29552e.f20321b, u10);
                d10.m(jsonObject, i11);
                this.f29552e.f20321b.addView(d10.itemView);
            }
        }
    }
}
