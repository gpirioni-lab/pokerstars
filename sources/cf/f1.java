package cf;

import ae.v;
import ae.w;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TableLayout;
import android.widget.TableRow;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import vf.r0;
import we.p1;

public final class f1 extends o {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private TableLayout f29572d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private JsonObject f29573e = new JsonObject();

    public f1(@NotNull View view, @NotNull String str) {
        super(view, str, false, 4, (DefaultConstructorMarker) null);
        this.f29572d = (TableLayout) view;
        this.f29572d.setStretchAllColumns(true);
        this.f29573e = w1.L(y7.e().h(str));
    }

    private final View u(TableRow tableRow, int i10, JsonObject jsonObject, boolean z10) {
        int i11;
        if (z10) {
            i11 = o1.cell_prize_position;
        } else {
            i11 = o1.cell_prize_position_land;
        }
        View inflate = LayoutInflater.from(tableRow.getContext()).inflate(i11, tableRow, false);
        String c10 = p1.c(p1.f28760a, i10 + 1, false, 2, (Object) null);
        CharSequence k32 = r0.f40477a.k3(i10);
        if (z10) {
            v a10 = v.a(inflate);
            a10.f20250d.setText(c10);
            a10.f20249c.setText(k32);
        } else {
            w a11 = w.a(inflate);
            a11.f20276d.setText(c10);
            a11.f20275c.setText(k32);
        }
        d.K(inflate, jsonObject);
        return inflate;
    }

    private final JsonObject v(JsonObject jsonObject, int i10) {
        int i11 = i10 % 3;
        String str = "firstPlaceCell";
        if (i11 == 0) {
            return w1.u(jsonObject, str);
        }
        if (i11 == 1) {
            r0 r0Var = r0.f40477a;
            if (!Intrinsics.a(r0Var.k3(1), r0Var.k3(0))) {
                str = "secondPlaceCell";
            }
            return w1.u(jsonObject, str);
        } else if (i11 != 2) {
            return w1.u(jsonObject, "thirdPlaceCell");
        } else {
            r0 r0Var2 = r0.f40477a;
            if (!Intrinsics.a(r0Var2.k3(2), r0Var2.k3(1))) {
                str = "thirdPlaceCell";
            } else if (!Intrinsics.a(r0Var2.k3(1), r0Var2.k3(0))) {
                str = "secondPlaceCell";
            }
            return w1.u(jsonObject, str);
        }
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        this.f29573e = y7.f(w1.z(jsonObject, TtmlNode.TAG_STYLE));
        w();
    }

    public final void w() {
        int i10;
        int i11;
        boolean p10 = w1.p(this.f29573e, "portraitOrientation", true);
        this.f29572d.removeAllViews();
        if (!p10) {
            this.f29572d.setGravity(17);
        }
        r0 r0Var = r0.f40477a;
        String z10 = w1.z(this.f29573e, "single-row-height");
        if (z10 != null) {
            i10 = d.f30691a.f0(z10);
        } else if (p10) {
            i10 = -2;
        } else {
            i10 = -1;
        }
        TableLayout.LayoutParams layoutParams = new TableLayout.LayoutParams(-1, -2);
        TableRow tableRow = new TableRow(this.f29572d.getContext());
        tableRow.setLayoutParams(layoutParams);
        if (r0Var.g1() > 2) {
            i11 = 3;
        } else {
            i11 = r0Var.g1();
        }
        for (int i12 = 0; i12 < i11; i12++) {
            View u10 = u(tableRow, i12, v(this.f29573e, i12), p10);
            u10.getLayoutParams().height = i10;
            tableRow.addView(u10);
            if (p10) {
                this.f29572d.addView(tableRow);
                if (i12 != i11 - 1) {
                    tableRow = new TableRow(this.f29572d.getContext());
                    tableRow.setLayoutParams(layoutParams);
                }
            } else if (i12 == i11 - 1) {
                this.f29572d.addView(tableRow);
            }
        }
    }
}
