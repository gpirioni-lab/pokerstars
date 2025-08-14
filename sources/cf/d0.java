package cf;

import ae.m;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.pokerstars.mf.o3;
import kotlin.jvm.functions.Function1;
import le.e;
import org.jetbrains.annotations.NotNull;

public final class d0 extends e {
    public d0(@NotNull m mVar, @NotNull JsonObject jsonObject, int i10, String str) {
        super(mVar.b(), jsonObject, i10, e.DEFAULT);
        this.f29526g = new TextView[]{mVar.f19840i, mVar.f19841j, mVar.f19842k};
        I(str);
    }

    public void v(int i10, o3 o3Var, int i11) {
        super.v(i10, o3Var, i11);
        if (o3Var != null) {
            f.p(this, (Long) null, d.y(this, o3Var.o(), 0, 2, (Object) null), (Function1) null, 8388613, 4, (Object) null);
        }
    }
}
