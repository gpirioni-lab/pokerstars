package cf;

import ae.n;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.m3;
import com.pokerstars.mf.n3;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.w1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ld.m1;
import le.e;
import org.jetbrains.annotations.NotNull;

public final class e0 extends j {
    public e0(@NotNull n nVar, @NotNull JsonObject jsonObject, int i10, String str) {
        super(nVar.b(), jsonObject, i10, e.LIVE_CASINO);
        this.f29526g = new TextView[]{nVar.f19884m, nVar.f19885n, nVar.f19886o};
        I(str);
    }

    public void v(int i10, o3 o3Var, int i11) {
        String str;
        Long l10;
        Long l11;
        String str2;
        String str3;
        super.v(i10, o3Var, i11);
        boolean z10 = false;
        JsonElement jsonElement = null;
        if (o3Var != null) {
            m3 o10 = o3Var.o();
            str2 = d.y(this, o10, 0, 2, (Object) null);
            f.p(this, (Long) null, str2, (Function1) null, 8388613, 4, (Object) null);
            String E = o3Var.E();
            l10 = Long.valueOf(o3Var.w());
            l11 = null;
            str = E;
            jsonElement = o10.i();
        } else {
            str2 = "";
            l11 = 0L;
            l10 = null;
            str = null;
        }
        n3 n3Var = new n3(jsonElement);
        String d10 = n3Var.d();
        if (d10 == null || r.E(d10)) {
            z10 = true;
        }
        if (!z10) {
            str3 = n3Var.d();
        } else {
            str3 = str2;
        }
        K("", n3Var, l10, str, !Intrinsics.a(((ImageView) this.itemView.findViewById(m1.f26671f6)).getTag(), str3));
        f.q(this, l11, str3, (Function1) null, 8388613, true, w1.p(z(), "icon.picassoCenterCrop", true), 4, (Object) null);
    }
}
