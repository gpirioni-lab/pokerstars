package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import androidx.core.os.q;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

final class k implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    static final ThreadLocal<k> f6490e = new ThreadLocal<>();

    /* renamed from: f  reason: collision with root package name */
    static Comparator<c> f6491f = new a();

    /* renamed from: a  reason: collision with root package name */
    ArrayList<RecyclerView> f6492a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    long f6493b;

    /* renamed from: c  reason: collision with root package name */
    long f6494c;

    /* renamed from: d  reason: collision with root package name */
    private ArrayList<c> f6495d = new ArrayList<>();

    class a implements Comparator<c> {
        a() {
        }

        /* renamed from: a */
        public int compare(c cVar, c cVar2) {
            boolean z10;
            boolean z11;
            RecyclerView recyclerView = cVar.f6503d;
            if (recyclerView == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (cVar2.f6503d == null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z10 == z11) {
                boolean z12 = cVar.f6500a;
                if (z12 == cVar2.f6500a) {
                    int i10 = cVar2.f6501b - cVar.f6501b;
                    if (i10 != 0) {
                        return i10;
                    }
                    int i11 = cVar.f6502c - cVar2.f6502c;
                    if (i11 != 0) {
                        return i11;
                    }
                    return 0;
                } else if (z12) {
                    return -1;
                } else {
                    return 1;
                }
            } else if (recyclerView == null) {
                return 1;
            } else {
                return -1;
            }
        }
    }

    @SuppressLint({"VisibleForTests"})
    static class b implements RecyclerView.p.c {

        /* renamed from: a  reason: collision with root package name */
        int f6496a;

        /* renamed from: b  reason: collision with root package name */
        int f6497b;

        /* renamed from: c  reason: collision with root package name */
        int[] f6498c;

        /* renamed from: d  reason: collision with root package name */
        int f6499d;

        b() {
        }

        public void a(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            } else if (i11 >= 0) {
                int i12 = this.f6499d * 2;
                int[] iArr = this.f6498c;
                if (iArr == null) {
                    int[] iArr2 = new int[4];
                    this.f6498c = iArr2;
                    Arrays.fill(iArr2, -1);
                } else if (i12 >= iArr.length) {
                    int[] iArr3 = new int[(i12 * 2)];
                    this.f6498c = iArr3;
                    System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                }
                int[] iArr4 = this.f6498c;
                iArr4[i12] = i10;
                iArr4[i12 + 1] = i11;
                this.f6499d++;
            } else {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            int[] iArr = this.f6498c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f6499d = 0;
        }

        /* access modifiers changed from: package-private */
        public void c(RecyclerView recyclerView, boolean z10) {
            this.f6499d = 0;
            int[] iArr = this.f6498c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.p pVar = recyclerView.mLayout;
            if (recyclerView.mAdapter != null && pVar != null && pVar.isItemPrefetchEnabled()) {
                if (z10) {
                    if (!recyclerView.mAdapterHelper.p()) {
                        pVar.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                    }
                } else if (!recyclerView.hasPendingAdapterUpdates()) {
                    pVar.collectAdjacentPrefetchPositions(this.f6496a, this.f6497b, recyclerView.mState, this);
                }
                int i10 = this.f6499d;
                if (i10 > pVar.mPrefetchMaxCountObserved) {
                    pVar.mPrefetchMaxCountObserved = i10;
                    pVar.mPrefetchMaxObservedInInitialPrefetch = z10;
                    recyclerView.mRecycler.Q();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public boolean d(int i10) {
            if (this.f6498c != null) {
                int i11 = this.f6499d * 2;
                for (int i12 = 0; i12 < i11; i12 += 2) {
                    if (this.f6498c[i12] == i10) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* access modifiers changed from: package-private */
        public void e(int i10, int i11) {
            this.f6496a = i10;
            this.f6497b = i11;
        }
    }

    static class c {

        /* renamed from: a  reason: collision with root package name */
        public boolean f6500a;

        /* renamed from: b  reason: collision with root package name */
        public int f6501b;

        /* renamed from: c  reason: collision with root package name */
        public int f6502c;

        /* renamed from: d  reason: collision with root package name */
        public RecyclerView f6503d;

        /* renamed from: e  reason: collision with root package name */
        public int f6504e;

        c() {
        }

        public void a() {
            this.f6500a = false;
            this.f6501b = 0;
            this.f6502c = 0;
            this.f6503d = null;
            this.f6504e = 0;
        }
    }

    k() {
    }

    private void b() {
        c cVar;
        boolean z10;
        int size = this.f6492a.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView = this.f6492a.get(i11);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.mPrefetchRegistry.c(recyclerView, false);
                i10 += recyclerView.mPrefetchRegistry.f6499d;
            }
        }
        this.f6495d.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView2 = this.f6492a.get(i13);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.mPrefetchRegistry;
                int abs = Math.abs(bVar.f6496a) + Math.abs(bVar.f6497b);
                for (int i14 = 0; i14 < bVar.f6499d * 2; i14 += 2) {
                    if (i12 >= this.f6495d.size()) {
                        cVar = new c();
                        this.f6495d.add(cVar);
                    } else {
                        cVar = this.f6495d.get(i12);
                    }
                    int[] iArr = bVar.f6498c;
                    int i15 = iArr[i14 + 1];
                    if (i15 <= abs) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    cVar.f6500a = z10;
                    cVar.f6501b = abs;
                    cVar.f6502c = i15;
                    cVar.f6503d = recyclerView2;
                    cVar.f6504e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(this.f6495d, f6491f);
    }

    private void c(c cVar, long j10) {
        long j11;
        if (cVar.f6500a) {
            j11 = Long.MAX_VALUE;
        } else {
            j11 = j10;
        }
        RecyclerView.f0 i10 = i(cVar.f6503d, cVar.f6504e, j11);
        if (i10 != null && i10.mNestedRecyclerView != null && i10.isBound() && !i10.isInvalid()) {
            h(i10.mNestedRecyclerView.get(), j10);
        }
    }

    private void d(long j10) {
        int i10 = 0;
        while (i10 < this.f6495d.size()) {
            c cVar = this.f6495d.get(i10);
            if (cVar.f6503d != null) {
                c(cVar, j10);
                cVar.a();
                i10++;
            } else {
                return;
            }
        }
    }

    static boolean e(RecyclerView recyclerView, int i10) {
        int j10 = recyclerView.mChildHelper.j();
        for (int i11 = 0; i11 < j10; i11++) {
            RecyclerView.f0 childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.i(i11));
            if (childViewHolderInt.mPosition == i10 && !childViewHolderInt.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    private void h(@Nullable RecyclerView recyclerView, long j10) {
        if (recyclerView != null) {
            if (recyclerView.mDataSetHasChangedAfterLayout && recyclerView.mChildHelper.j() != 0) {
                recyclerView.removeAndRecycleViews();
            }
            b bVar = recyclerView.mPrefetchRegistry;
            bVar.c(recyclerView, true);
            if (bVar.f6499d != 0) {
                try {
                    q.a("RV Nested Prefetch");
                    recyclerView.mState.f(recyclerView.mAdapter);
                    for (int i10 = 0; i10 < bVar.f6499d * 2; i10 += 2) {
                        i(recyclerView, bVar.f6498c[i10], j10);
                    }
                } finally {
                    q.b();
                }
            }
        }
    }

    private RecyclerView.f0 i(RecyclerView recyclerView, int i10, long j10) {
        if (e(recyclerView, i10)) {
            return null;
        }
        RecyclerView.w wVar = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.f0 O = wVar.O(i10, false, j10);
            if (O != null) {
                if (!O.isBound() || O.isInvalid()) {
                    wVar.a(O, false);
                } else {
                    wVar.H(O.itemView);
                }
            }
            return O;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    public void a(RecyclerView recyclerView) {
        if (!RecyclerView.sDebugAssertionsEnabled || !this.f6492a.contains(recyclerView)) {
            this.f6492a.add(recyclerView);
            return;
        }
        throw new IllegalStateException("RecyclerView already present in worker list!");
    }

    /* access modifiers changed from: package-private */
    public void f(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.sDebugAssertionsEnabled && !this.f6492a.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            } else if (this.f6493b == 0) {
                this.f6493b = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        recyclerView.mPrefetchRegistry.e(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public void g(long j10) {
        b();
        d(j10);
    }

    public void j(RecyclerView recyclerView) {
        boolean remove = this.f6492a.remove(recyclerView);
        if (RecyclerView.sDebugAssertionsEnabled && !remove) {
            throw new IllegalStateException("RecyclerView removal failed!");
        }
    }

    public void run() {
        try {
            q.a("RV Prefetch");
            if (!this.f6492a.isEmpty()) {
                int size = this.f6492a.size();
                long j10 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    RecyclerView recyclerView = this.f6492a.get(i10);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j10 = Math.max(recyclerView.getDrawingTime(), j10);
                    }
                }
                if (j10 != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(j10) + this.f6494c);
                    this.f6493b = 0;
                    q.b();
                }
            }
        } finally {
            this.f6493b = 0;
            q.b();
        }
    }
}
