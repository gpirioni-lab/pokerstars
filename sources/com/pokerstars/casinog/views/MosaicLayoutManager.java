package com.pokerstars.casinog.views;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager;
import com.arasthel.spannedgridlayoutmanager.e;
import com.arasthel.spannedgridlayoutmanager.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.h0;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

public final class MosaicLayoutManager extends SpannedGridLayoutManager {
    public MosaicLayoutManager(@NotNull SpannedGridLayoutManager.c cVar, int i10) {
        super(cVar, i10);
    }

    private final int J(RecyclerView.b0 b0Var) {
        int l10 = l();
        int b10 = b0Var.b();
        while (true) {
            b10--;
            if (-1 >= b10) {
                return 0;
            }
            Rect rect = f().get(Integer.valueOf(b10));
            if (rect != null) {
                if (k() == SpannedGridLayoutManager.c.VERTICAL) {
                    return rect.bottom;
                }
                return rect.right + l10;
            }
        }
    }

    /* access modifiers changed from: protected */
    public int A(int i10, @NotNull RecyclerView.b0 b0Var) {
        int J = J(b0Var);
        F(p() - i10);
        if (p() < 0) {
            i10 += p();
            F(0);
        }
        if (J != 0 && p() + q() > J && h() + getChildCount() >= b0Var.b()) {
            i10 -= (J - p()) - q();
            F(J - q());
        }
        if (k() == SpannedGridLayoutManager.c.VERTICAL) {
            offsetChildrenVertical(i10);
        } else {
            offsetChildrenHorizontal(i10);
        }
        return i10;
    }

    public void onItemsRemoved(@NotNull RecyclerView recyclerView, int i10, int i11) {
        super.onItemsRemoved(recyclerView, i10, i11);
        F(0);
    }

    public void onLayoutChildren(@NotNull RecyclerView.w wVar, @NotNull RecyclerView.b0 b0Var) {
        int i10;
        Integer num;
        f fVar;
        E(new e(this, k()));
        C(m());
        if (p() != 0) {
            i10 = ((p() - j()) / o().d()) * o().d();
        } else {
            i10 = l();
        }
        B(i10);
        f().clear();
        detachAndScrapAttachedViews(wVar);
        int b10 = b0Var.b();
        boolean z10 = false;
        for (int i11 = 0; i11 < b10; i11++) {
            SpannedGridLayoutManager.e r10 = r();
            if (r10 == null || (fVar = r10.b(i11)) == null) {
                fVar = new f(1, 1);
            }
            o().h(i11, o().b(i11, fVar));
        }
        Integer n10 = n();
        if (!(getItemCount() == 0 || n10 == null || n10.intValue() < s())) {
            Map<Integer, Set<Integer>> f10 = o().f();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry next : f10.entrySet()) {
                if (((Set) next.getValue()).contains(n10)) {
                    linkedHashMap.put(next.getKey(), next.getValue());
                }
            }
            Integer num2 = (Integer) z.i0(linkedHashMap.keySet());
            if (num2 != null) {
                F(m() + (num2.intValue() * o().d()));
            }
            D((Integer) null);
        }
        if (o().d() > 0) {
            d(SpannedGridLayoutManager.b.END, wVar, b0Var);
        }
        z(SpannedGridLayoutManager.b.END, wVar);
        int p10 = ((p() + q()) - i()) - l();
        IntRange r11 = m.r(0, getChildCount());
        ArrayList arrayList = new ArrayList(s.u(r11, 10));
        Iterator it = r11.iterator();
        while (it.hasNext()) {
            View childAt = getChildAt(((h0) it).nextInt());
            if (childAt != null) {
                num = Integer.valueOf(getPosition(childAt));
            } else {
                num = null;
            }
            arrayList.add(num);
        }
        boolean contains = arrayList.contains(Integer.valueOf(getItemCount() - 1));
        if (getItemCount() == 0 || (h() == 0 && contains)) {
            z10 = true;
        }
        if (!z10 && p10 > 0 && o().d() > 0) {
            if (p10 > 0) {
                c(wVar);
            } else {
                b(wVar);
            }
        }
    }

    /* access modifiers changed from: protected */
    public int scrollBy(int i10, @NotNull RecyclerView.w wVar, @NotNull RecyclerView.b0 b0Var) {
        boolean z10;
        SpannedGridLayoutManager.b bVar;
        if (i10 == 0) {
            return 0;
        }
        boolean z11 = true;
        if (h() < 0 || p() <= 0 || i10 >= 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (i10 <= 0 || h() + getChildCount() > b0Var.b() || p() + q() >= J(b0Var)) {
            z11 = false;
        }
        if (!z10 && !z11) {
            return 0;
        }
        int A = A(-i10, b0Var);
        if (i10 > 0) {
            bVar = SpannedGridLayoutManager.b.END;
        } else {
            bVar = SpannedGridLayoutManager.b.START;
        }
        z(bVar, wVar);
        d(bVar, wVar, b0Var);
        return -A;
    }
}
