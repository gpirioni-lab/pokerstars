package com.arasthel.spannedgridlayoutmanager;

import android.graphics.Rect;
import com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.r;

@Metadata(bv = {}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010#\u001a\u00020\u001e\u0012\u0006\u0010'\u001a\u00020$¢\u0006\u0004\b,\u0010-J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J\u0016\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006J\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\f\u001a\u00020\u0002J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0006H\u0014R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R)\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\r0\u00148\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010'\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b\u0016\u0010%\u001a\u0004\b\u001f\u0010&R\u0011\u0010*\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0011\u0010+\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001b\u0010)¨\u0006."}, d2 = {"Lcom/arasthel/spannedgridlayoutmanager/e;", "", "", "position", "Lcom/arasthel/spannedgridlayoutmanager/f;", "spanSize", "Landroid/graphics/Rect;", "b", "c", "rect", "", "h", "rowPosition", "", "a", "subtractedRect", "i", "Ljava/util/Comparator;", "Ljava/util/Comparator;", "rectComparator", "", "Ljava/util/Map;", "f", "()Ljava/util/Map;", "rows", "rectsCache", "", "d", "Ljava/util/List;", "freeRects", "Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager;", "e", "Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager;", "getLayoutManager", "()Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager;", "layoutManager", "Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$c;", "Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$c;", "()Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$c;", "orientation", "g", "()I", "size", "itemSize", "<init>", "(Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager;Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$c;)V", "spannedgridlayoutmanager_release"}, k = 1, mv = {1, 4, 0})
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final Comparator<Rect> f8817a = new a(this);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<Integer, Set<Integer>> f8818b = new LinkedHashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Map<Integer, Rect> f8819c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    private final List<Rect> f8820d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final SpannedGridLayoutManager f8821e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final SpannedGridLayoutManager.c f8822f;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroid/graphics/Rect;", "kotlin.jvm.PlatformType", "rect1", "rect2", "", "a", "(Landroid/graphics/Rect;Landroid/graphics/Rect;)I"}, k = 3, mv = {1, 4, 0})
    static final class a<T> implements Comparator<Rect> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f8823a;

        a(e eVar) {
            this.f8823a = eVar;
        }

        /* renamed from: a */
        public final int compare(Rect rect, Rect rect2) {
            int i10 = d.f8816a[this.f8823a.e().ordinal()];
            if (i10 == 1) {
                int i11 = rect.top;
                int i12 = rect2.top;
                if (i11 == i12) {
                    if (rect.left < rect2.left) {
                        return -1;
                    }
                } else if (i11 < i12) {
                    return -1;
                }
            } else if (i10 == 2) {
                int i13 = rect.left;
                int i14 = rect2.left;
                if (i13 == i14) {
                    if (rect.top < rect2.top) {
                        return -1;
                    }
                } else if (i13 < i14) {
                    return -1;
                }
            } else {
                throw new r();
            }
            return 1;
        }
    }

    public e(@NotNull SpannedGridLayoutManager spannedGridLayoutManager, @NotNull SpannedGridLayoutManager.c cVar) {
        Rect rect;
        this.f8821e = spannedGridLayoutManager;
        this.f8822f = cVar;
        ArrayList arrayList = new ArrayList();
        this.f8820d = arrayList;
        if (cVar == SpannedGridLayoutManager.c.VERTICAL) {
            rect = new Rect(0, 0, spannedGridLayoutManager.s(), Integer.MAX_VALUE);
        } else {
            rect = new Rect(0, 0, Integer.MAX_VALUE, spannedGridLayoutManager.s());
        }
        arrayList.add(rect);
    }

    @NotNull
    public final Set<Integer> a(int i10) {
        Set<Integer> set = this.f8818b.get(Integer.valueOf(i10));
        return set != null ? set : t0.e();
    }

    @NotNull
    public final Rect b(int i10, @NotNull f fVar) {
        Rect rect = this.f8819c.get(Integer.valueOf(i10));
        return rect != null ? rect : c(fVar);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Rect c(@NotNull f fVar) {
        for (Rect rect : this.f8820d) {
            int i10 = rect.left;
            if (rect.contains(new Rect(i10, rect.top, fVar.b() + i10, rect.top + fVar.a()))) {
                int i11 = rect.left;
                return new Rect(i11, rect.top, fVar.b() + i11, rect.top + fVar.a());
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final int d() {
        return g() / this.f8821e.s();
    }

    @NotNull
    public final SpannedGridLayoutManager.c e() {
        return this.f8822f;
    }

    @NotNull
    public final Map<Integer, Set<Integer>> f() {
        return this.f8818b;
    }

    public final int g() {
        int i10;
        int i11;
        if (this.f8822f == SpannedGridLayoutManager.c.VERTICAL) {
            i11 = this.f8821e.getWidth() - this.f8821e.getPaddingLeft();
            i10 = this.f8821e.getPaddingRight();
        } else {
            i11 = this.f8821e.getHeight() - this.f8821e.getPaddingTop();
            i10 = this.f8821e.getPaddingBottom();
        }
        return i11 - i10;
    }

    public final void h(int i10, @NotNull Rect rect) {
        int i11;
        Set set;
        int i12;
        Set set2;
        SpannedGridLayoutManager.c cVar = this.f8822f;
        SpannedGridLayoutManager.c cVar2 = SpannedGridLayoutManager.c.VERTICAL;
        if (cVar == cVar2) {
            i11 = rect.top;
        } else {
            i11 = rect.left;
        }
        Set set3 = this.f8818b.get(Integer.valueOf(i11));
        if (set3 == null || (set = z.W0(set3)) == null) {
            set = new LinkedHashSet();
        }
        set.add(Integer.valueOf(i10));
        this.f8818b.put(Integer.valueOf(i11), set);
        if (this.f8822f == cVar2) {
            i12 = rect.bottom;
        } else {
            i12 = rect.right;
        }
        int i13 = i12 - 1;
        Set set4 = this.f8818b.get(Integer.valueOf(i13));
        if (set4 == null || (set2 = z.W0(set4)) == null) {
            set2 = new LinkedHashSet();
        }
        set2.add(Integer.valueOf(i10));
        this.f8818b.put(Integer.valueOf(i13), set2);
        this.f8819c.put(Integer.valueOf(i10), rect);
        i(rect);
    }

    /* access modifiers changed from: protected */
    public void i(@NotNull Rect rect) {
        Object obj;
        Object obj2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        List<Rect> list = this.f8820d;
        ArrayList<Rect> arrayList = new ArrayList<>();
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z14 = false;
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            Rect rect2 = (Rect) next;
            if (c.b(rect2, rect) || c.a(rect2, rect)) {
                z14 = true;
            }
            if (z14) {
                arrayList.add(next);
            }
        }
        ArrayList<Rect> arrayList2 = new ArrayList<>();
        ArrayList arrayList3 = new ArrayList();
        for (Rect rect3 : arrayList) {
            if (!c.b(rect3, rect) || rect.contains(rect3)) {
                this.f8820d.remove(rect3);
                if (rect3.left < rect.left) {
                    arrayList2.add(new Rect(rect3.left, rect3.top, rect.left, rect3.bottom));
                }
                if (rect3.right > rect.right) {
                    arrayList2.add(new Rect(rect.right, rect3.top, rect3.right, rect3.bottom));
                }
                if (rect3.top < rect.top) {
                    arrayList2.add(new Rect(rect3.left, rect3.top, rect3.right, rect.top));
                }
                if (rect3.bottom > rect.bottom) {
                    arrayList2.add(new Rect(rect3.left, rect.bottom, rect3.right, rect3.bottom));
                }
            } else {
                arrayList3.add(rect3);
            }
        }
        for (Rect rect4 : arrayList2) {
            Iterator it2 = arrayList3.iterator();
            while (true) {
                obj = null;
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                Rect rect5 = (Rect) obj2;
                if (!(!Intrinsics.a(rect5, rect4)) || !rect5.contains(rect4)) {
                    z13 = false;
                    continue;
                } else {
                    z13 = true;
                    continue;
                }
                if (z13) {
                    break;
                }
            }
            if (obj2 != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                Iterator it3 = arrayList2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next2 = it3.next();
                    Rect rect6 = (Rect) next2;
                    if (!(!Intrinsics.a(rect6, rect4)) || !rect6.contains(rect4)) {
                        z12 = false;
                        continue;
                    } else {
                        z12 = true;
                        continue;
                    }
                    if (z12) {
                        obj = next2;
                        break;
                    }
                }
                if (obj != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    this.f8820d.add(rect4);
                }
            }
        }
        v.y(this.f8820d, this.f8817a);
    }
}
