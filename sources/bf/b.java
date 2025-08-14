package bf;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import cf.o;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import me.a;
import org.jetbrains.annotations.NotNull;
import ze.i;

public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f29256a = new b();

    private b() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0019  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0083  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final android.view.ViewGroup.LayoutParams a(me.a r11, int r12) {
        /*
            r10 = this;
            java.lang.String r0 = r11.g()
            r6 = 1
            r7 = 0
            if (r0 == 0) goto L_0x0015
            int r1 = r0.length()
            if (r1 <= 0) goto L_0x0010
            r1 = 1
            goto L_0x0011
        L_0x0010:
            r1 = 0
        L_0x0011:
            if (r1 != r6) goto L_0x0015
            r1 = 1
            goto L_0x0016
        L_0x0015:
            r1 = 0
        L_0x0016:
            r8 = -2
            if (r1 == 0) goto L_0x0083
            java.lang.String r9 = "/"
            java.lang.String[] r1 = new java.lang.String[]{r9}
            r2 = 0
            r3 = 0
            r4 = 6
            r5 = 0
            java.util.List r0 = kotlin.text.s.O0(r0, r1, r2, r3, r4, r5)
            java.lang.Object r1 = r0.get(r7)
            java.lang.String r1 = (java.lang.String) r1
            int r1 = java.lang.Integer.parseInt(r1)
            java.lang.Object r0 = r0.get(r6)
            java.lang.String r0 = (java.lang.String) r0
            int r0 = java.lang.Integer.parseInt(r0)
            int r12 = r12 / r0
            int r12 = r12 * r1
            java.lang.String r0 = r11.b()
            if (r0 == 0) goto L_0x0051
            int r11 = r0.length()
            if (r11 <= 0) goto L_0x004c
            r11 = 1
            goto L_0x004d
        L_0x004c:
            r11 = 0
        L_0x004d:
            if (r11 != r6) goto L_0x0051
            r11 = 1
            goto L_0x0052
        L_0x0051:
            r11 = 0
        L_0x0052:
            if (r11 == 0) goto L_0x0078
            java.lang.String[] r1 = new java.lang.String[]{r9}
            r2 = 0
            r3 = 0
            r4 = 6
            r5 = 0
            java.util.List r11 = kotlin.text.s.O0(r0, r1, r2, r3, r4, r5)
            java.lang.Object r0 = r11.get(r7)
            java.lang.String r0 = (java.lang.String) r0
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.Object r11 = r11.get(r6)
            java.lang.String r11 = (java.lang.String) r11
            int r11 = java.lang.Integer.parseInt(r11)
            int r0 = r12 / r0
            int r8 = r0 * r11
        L_0x0078:
            com.google.android.flexbox.FlexboxLayout$LayoutParams r11 = new com.google.android.flexbox.FlexboxLayout$LayoutParams
            r11.<init>((int) r12, (int) r8)
            r12 = 1065353216(0x3f800000, float:1.0)
            r11.setFlexGrow(r12)
            return r11
        L_0x0083:
            android.widget.LinearLayout$LayoutParams r11 = new android.widget.LinearLayout$LayoutParams
            r12 = -1
            r11.<init>(r12, r8)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: bf.b.a(me.a, int):android.view.ViewGroup$LayoutParams");
    }

    @NotNull
    public static final o b(@NotNull a aVar, @NotNull Fragment fragment, @NotNull ViewGroup viewGroup) {
        b bVar = f29256a;
        o c10 = bVar.c(aVar, fragment, viewGroup);
        c10.itemView.setLayoutParams(bVar.a(aVar, fragment.getResources().getDisplayMetrics().widthPixels));
        c10.itemView.setTag(aVar);
        return c10;
    }

    private final o c(a aVar, Fragment fragment, ViewGroup viewGroup) {
        i.a aVar2 = i.f40865a;
        String k10 = aVar.k();
        if (k10 == null) {
            k10 = StyleConstants.SystemFontNames.DEFAULT;
        }
        String j10 = aVar.j();
        if (j10 == null) {
            j10 = "";
        }
        o d10 = aVar2.d(k10, j10, viewGroup, fragment);
        if (d10.itemView.getId() == -1) {
            d10.itemView.setId(View.generateViewId());
        }
        return d10;
    }
}
