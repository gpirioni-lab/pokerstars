package cf;

import ae.m4;
import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import androidx.core.text.d;
import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import we.p1;

public final class k1 extends o {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final m4 f29806d;

    public k1(@NotNull View view, @NotNull String str) {
        super(view, str, false, 4, (DefaultConstructorMarker) null);
        this.f29806d = m4.a(view);
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        JsonObject u10 = w1.u(jsonObject, "custom");
        String z10 = w1.z(u10, "title");
        if (z10 == null) {
            z10 = "";
        }
        boolean p10 = w1.p(u10, "excludeLink", false);
        CharSequence a10 = d.a(z10, 63);
        TextView textView = this.f29806d.f19871c;
        if (p10) {
            a10 = p1.z(SpannableString.valueOf(a10));
        }
        textView.setText(a10);
    }
}
