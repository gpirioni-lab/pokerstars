package cf;

import ae.p;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.m3;
import com.pokerstars.mf.n3;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.w1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.m1;
import le.e;
import org.jetbrains.annotations.NotNull;

public final class h1 extends j {
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final p f29691v;

    static final class a extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ h1 f29692l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ m3 f29693m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(h1 h1Var, m3 m3Var) {
            super(1);
            this.f29692l = h1Var;
            this.f29693m = m3Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            p V = this.f29692l.V();
            m3 m3Var = this.f29693m;
            TextView textView = V.f19988e;
            String str = "";
            if (z10) {
                textView.setVisibility(8);
                textView.setText(str);
            } else {
                textView.setVisibility(0);
                String k10 = m3Var.k();
                if (k10 != null) {
                    str = k10;
                }
                textView.setText(str);
            }
            V.b().requestLayout();
        }
    }

    public h1(@NotNull p pVar, @NotNull JsonObject jsonObject, int i10, String str) {
        super(pVar.b(), jsonObject, i10, e.LIVE_CASINO);
        this.f29691v = pVar;
        this.f29526g = new TextView[]{pVar.f19997n, pVar.f19998o, pVar.f19999p};
        I(str);
    }

    @NotNull
    public final p V() {
        return this.f29691v;
    }

    public void v(int i10, o3 o3Var, int i11) {
        String str;
        super.v(i10, o3Var, i11);
        if (o3Var != null) {
            m3 o10 = o3Var.o();
            String E = o3Var.E();
            boolean z10 = false;
            String y10 = d.y(this, o10, 0, 2, (Object) null);
            o10.q();
            String k10 = o10.k();
            if (k10 == null) {
                k10 = "";
            }
            String str2 = k10;
            long w10 = o3Var.w();
            JsonElement i12 = o10.i();
            a aVar = new a(this, o10);
            n3 n3Var = new n3(i12);
            String d10 = n3Var.d();
            if (d10 == null || r.E(d10)) {
                z10 = true;
            }
            if (!z10) {
                str = n3Var.d();
            } else {
                str = y10;
            }
            Long valueOf = Long.valueOf(w10);
            K(str2, n3Var, valueOf, E, !Intrinsics.a(((ImageView) this.itemView.findViewById(m1.f26671f6)).getTag(), str));
            f.q(this, (Long) null, str, aVar, 0, true, w1.p(z(), "icon.picassoCenterCrop", true), 8, (Object) null);
        }
    }
}
