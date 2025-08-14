package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

final class e extends RecyclerView.u {

    /* renamed from: a  reason: collision with root package name */
    private ViewPager2.i f7298a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final ViewPager2 f7299b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final RecyclerView f7300c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final LinearLayoutManager f7301d;

    /* renamed from: e  reason: collision with root package name */
    private int f7302e;

    /* renamed from: f  reason: collision with root package name */
    private int f7303f;

    /* renamed from: g  reason: collision with root package name */
    private a f7304g = new a();

    /* renamed from: h  reason: collision with root package name */
    private int f7305h;

    /* renamed from: i  reason: collision with root package name */
    private int f7306i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f7307j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f7308k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f7309l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f7310m;

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        int f7311a;

        /* renamed from: b  reason: collision with root package name */
        float f7312b;

        /* renamed from: c  reason: collision with root package name */
        int f7313c;

        a() {
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f7311a = -1;
            this.f7312b = 0.0f;
            this.f7313c = 0;
        }
    }

    e(@NonNull ViewPager2 viewPager2) {
        this.f7299b = viewPager2;
        RecyclerView recyclerView = viewPager2.f7257j;
        this.f7300c = recyclerView;
        this.f7301d = (LinearLayoutManager) recyclerView.getLayoutManager();
        l();
    }

    private void a(int i10, float f10, int i11) {
        ViewPager2.i iVar = this.f7298a;
        if (iVar != null) {
            iVar.onPageScrolled(i10, f10, i11);
        }
    }

    private void b(int i10) {
        ViewPager2.i iVar = this.f7298a;
        if (iVar != null) {
            iVar.onPageSelected(i10);
        }
    }

    private void c(int i10) {
        if ((this.f7302e != 3 || this.f7303f != 0) && this.f7303f != i10) {
            this.f7303f = i10;
            ViewPager2.i iVar = this.f7298a;
            if (iVar != null) {
                iVar.onPageScrollStateChanged(i10);
            }
        }
    }

    private int d() {
        return this.f7301d.findFirstVisibleItemPosition();
    }

    private boolean i() {
        int i10 = this.f7302e;
        return i10 == 1 || i10 == 4;
    }

    private void l() {
        this.f7302e = 0;
        this.f7303f = 0;
        this.f7304g.a();
        this.f7305h = -1;
        this.f7306i = -1;
        this.f7307j = false;
        this.f7308k = false;
        this.f7310m = false;
        this.f7309l = false;
    }

    private void n(boolean z10) {
        int i10;
        this.f7310m = z10;
        if (z10) {
            i10 = 4;
        } else {
            i10 = 1;
        }
        this.f7302e = i10;
        int i11 = this.f7306i;
        if (i11 != -1) {
            this.f7305h = i11;
            this.f7306i = -1;
        } else if (this.f7305h == -1) {
            this.f7305h = d();
        }
        c(1);
    }

    private void o() {
        boolean z10;
        int i10;
        float f10;
        a aVar = this.f7304g;
        int findFirstVisibleItemPosition = this.f7301d.findFirstVisibleItemPosition();
        aVar.f7311a = findFirstVisibleItemPosition;
        if (findFirstVisibleItemPosition == -1) {
            aVar.a();
            return;
        }
        View findViewByPosition = this.f7301d.findViewByPosition(findFirstVisibleItemPosition);
        if (findViewByPosition == null) {
            aVar.a();
            return;
        }
        int leftDecorationWidth = this.f7301d.getLeftDecorationWidth(findViewByPosition);
        int rightDecorationWidth = this.f7301d.getRightDecorationWidth(findViewByPosition);
        int topDecorationHeight = this.f7301d.getTopDecorationHeight(findViewByPosition);
        int bottomDecorationHeight = this.f7301d.getBottomDecorationHeight(findViewByPosition);
        ViewGroup.LayoutParams layoutParams = findViewByPosition.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = findViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
        int width = findViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
        if (this.f7301d.getOrientation() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i10 = (findViewByPosition.getLeft() - leftDecorationWidth) - this.f7300c.getPaddingLeft();
            if (this.f7299b.d()) {
                i10 = -i10;
            }
            height = width;
        } else {
            i10 = (findViewByPosition.getTop() - topDecorationHeight) - this.f7300c.getPaddingTop();
        }
        int i11 = -i10;
        aVar.f7313c = i11;
        if (i11 >= 0) {
            if (height == 0) {
                f10 = 0.0f;
            } else {
                f10 = ((float) i11) / ((float) height);
            }
            aVar.f7312b = f10;
        } else if (new a(this.f7301d).d()) {
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        } else {
            throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", new Object[]{Integer.valueOf(aVar.f7313c)}));
        }
    }

    /* access modifiers changed from: package-private */
    public double e() {
        o();
        a aVar = this.f7304g;
        return ((double) aVar.f7311a) + ((double) aVar.f7312b);
    }

    /* access modifiers changed from: package-private */
    public int f() {
        return this.f7303f;
    }

    /* access modifiers changed from: package-private */
    public boolean g() {
        return this.f7310m;
    }

    /* access modifiers changed from: package-private */
    public boolean h() {
        return this.f7303f == 0;
    }

    /* access modifiers changed from: package-private */
    public void j() {
        this.f7309l = true;
    }

    /* access modifiers changed from: package-private */
    public void k(int i10, boolean z10) {
        int i11;
        if (z10) {
            i11 = 2;
        } else {
            i11 = 3;
        }
        this.f7302e = i11;
        boolean z11 = false;
        this.f7310m = false;
        if (this.f7306i != i10) {
            z11 = true;
        }
        this.f7306i = i10;
        c(2);
        if (z11) {
            b(i10);
        }
    }

    /* access modifiers changed from: package-private */
    public void m(ViewPager2.i iVar) {
        this.f7298a = iVar;
    }

    public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i10) {
        boolean z10 = true;
        if (!(this.f7302e == 1 && this.f7303f == 1) && i10 == 1) {
            n(false);
        } else if (!i() || i10 != 2) {
            if (i() && i10 == 0) {
                o();
                if (!this.f7308k) {
                    int i11 = this.f7304g.f7311a;
                    if (i11 != -1) {
                        a(i11, 0.0f, 0);
                    }
                } else {
                    a aVar = this.f7304g;
                    if (aVar.f7313c == 0) {
                        int i12 = this.f7305h;
                        int i13 = aVar.f7311a;
                        if (i12 != i13) {
                            b(i13);
                        }
                    } else {
                        z10 = false;
                    }
                }
                if (z10) {
                    c(0);
                    l();
                }
            }
            if (this.f7302e == 2 && i10 == 0 && this.f7309l) {
                o();
                a aVar2 = this.f7304g;
                if (aVar2.f7313c == 0) {
                    int i14 = this.f7306i;
                    int i15 = aVar2.f7311a;
                    if (i14 != i15) {
                        if (i15 == -1) {
                            i15 = 0;
                        }
                        b(i15);
                    }
                    c(0);
                    l();
                }
            }
        } else if (this.f7308k) {
            c(2);
            this.f7307j = true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001d, code lost:
        if (r5 == r3.f7299b.d()) goto L_0x0022;
     */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0039  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onScrolled(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView r4, int r5, int r6) {
        /*
            r3 = this;
            r4 = 1
            r3.f7308k = r4
            r3.o()
            boolean r0 = r3.f7307j
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L_0x003d
            r3.f7307j = r2
            if (r6 > 0) goto L_0x0022
            if (r6 != 0) goto L_0x0020
            if (r5 >= 0) goto L_0x0016
            r5 = 1
            goto L_0x0017
        L_0x0016:
            r5 = 0
        L_0x0017:
            androidx.viewpager2.widget.ViewPager2 r6 = r3.f7299b
            boolean r6 = r6.d()
            if (r5 != r6) goto L_0x0020
            goto L_0x0022
        L_0x0020:
            r5 = 0
            goto L_0x0023
        L_0x0022:
            r5 = 1
        L_0x0023:
            if (r5 == 0) goto L_0x002f
            androidx.viewpager2.widget.e$a r5 = r3.f7304g
            int r6 = r5.f7313c
            if (r6 == 0) goto L_0x002f
            int r5 = r5.f7311a
            int r5 = r5 + r4
            goto L_0x0033
        L_0x002f:
            androidx.viewpager2.widget.e$a r5 = r3.f7304g
            int r5 = r5.f7311a
        L_0x0033:
            r3.f7306i = r5
            int r6 = r3.f7305h
            if (r6 == r5) goto L_0x004b
            r3.b(r5)
            goto L_0x004b
        L_0x003d:
            int r5 = r3.f7302e
            if (r5 != 0) goto L_0x004b
            androidx.viewpager2.widget.e$a r5 = r3.f7304g
            int r5 = r5.f7311a
            if (r5 != r1) goto L_0x0048
            r5 = 0
        L_0x0048:
            r3.b(r5)
        L_0x004b:
            androidx.viewpager2.widget.e$a r5 = r3.f7304g
            int r6 = r5.f7311a
            if (r6 != r1) goto L_0x0052
            r6 = 0
        L_0x0052:
            float r0 = r5.f7312b
            int r5 = r5.f7313c
            r3.a(r6, r0, r5)
            androidx.viewpager2.widget.e$a r5 = r3.f7304g
            int r6 = r5.f7311a
            int r0 = r3.f7306i
            if (r6 == r0) goto L_0x0063
            if (r0 != r1) goto L_0x0071
        L_0x0063:
            int r5 = r5.f7313c
            if (r5 != 0) goto L_0x0071
            int r5 = r3.f7303f
            if (r5 == r4) goto L_0x0071
            r3.c(r2)
            r3.l()
        L_0x0071:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.e.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
