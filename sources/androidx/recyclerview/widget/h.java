package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private static final Comparator<d> f6431a = new a();

    class a implements Comparator<d> {
        a() {
        }

        /* renamed from: a */
        public int compare(d dVar, d dVar2) {
            return dVar.f6434a - dVar2.f6434a;
        }
    }

    public static abstract class b {
        public abstract boolean areContentsTheSame(int i10, int i11);

        public abstract boolean areItemsTheSame(int i10, int i11);

        @Nullable
        public Object getChangePayload(int i10, int i11) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    static class c {

        /* renamed from: a  reason: collision with root package name */
        private final int[] f6432a;

        /* renamed from: b  reason: collision with root package name */
        private final int f6433b;

        c(int i10) {
            int[] iArr = new int[i10];
            this.f6432a = iArr;
            this.f6433b = iArr.length / 2;
        }

        /* access modifiers changed from: package-private */
        public int[] a() {
            return this.f6432a;
        }

        /* access modifiers changed from: package-private */
        public int b(int i10) {
            return this.f6432a[i10 + this.f6433b];
        }

        /* access modifiers changed from: package-private */
        public void c(int i10, int i11) {
            this.f6432a[i10 + this.f6433b] = i11;
        }
    }

    static class d {

        /* renamed from: a  reason: collision with root package name */
        public final int f6434a;

        /* renamed from: b  reason: collision with root package name */
        public final int f6435b;

        /* renamed from: c  reason: collision with root package name */
        public final int f6436c;

        d(int i10, int i11, int i12) {
            this.f6434a = i10;
            this.f6435b = i11;
            this.f6436c = i12;
        }

        /* access modifiers changed from: package-private */
        public int a() {
            return this.f6434a + this.f6436c;
        }

        /* access modifiers changed from: package-private */
        public int b() {
            return this.f6435b + this.f6436c;
        }
    }

    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private final List<d> f6437a;

        /* renamed from: b  reason: collision with root package name */
        private final int[] f6438b;

        /* renamed from: c  reason: collision with root package name */
        private final int[] f6439c;

        /* renamed from: d  reason: collision with root package name */
        private final b f6440d;

        /* renamed from: e  reason: collision with root package name */
        private final int f6441e;

        /* renamed from: f  reason: collision with root package name */
        private final int f6442f;

        /* renamed from: g  reason: collision with root package name */
        private final boolean f6443g;

        e(b bVar, List<d> list, int[] iArr, int[] iArr2, boolean z10) {
            this.f6437a = list;
            this.f6438b = iArr;
            this.f6439c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f6440d = bVar;
            this.f6441e = bVar.getOldListSize();
            this.f6442f = bVar.getNewListSize();
            this.f6443g = z10;
            a();
            e();
        }

        private void a() {
            d dVar;
            if (this.f6437a.isEmpty()) {
                dVar = null;
            } else {
                dVar = this.f6437a.get(0);
            }
            if (!(dVar != null && dVar.f6434a == 0 && dVar.f6435b == 0)) {
                this.f6437a.add(0, new d(0, 0, 0));
            }
            this.f6437a.add(new d(this.f6441e, this.f6442f, 0));
        }

        private void d(int i10) {
            int i11;
            int size = this.f6437a.size();
            int i12 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                d dVar = this.f6437a.get(i13);
                while (i12 < dVar.f6435b) {
                    if (this.f6439c[i12] != 0 || !this.f6440d.areItemsTheSame(i10, i12)) {
                        i12++;
                    } else {
                        if (this.f6440d.areContentsTheSame(i10, i12)) {
                            i11 = 8;
                        } else {
                            i11 = 4;
                        }
                        this.f6438b[i10] = (i12 << 4) | i11;
                        this.f6439c[i12] = (i10 << 4) | i11;
                        return;
                    }
                }
                i12 = dVar.b();
            }
        }

        private void e() {
            int i10;
            for (d next : this.f6437a) {
                for (int i11 = 0; i11 < next.f6436c; i11++) {
                    int i12 = next.f6434a + i11;
                    int i13 = next.f6435b + i11;
                    if (this.f6440d.areContentsTheSame(i12, i13)) {
                        i10 = 1;
                    } else {
                        i10 = 2;
                    }
                    this.f6438b[i12] = (i13 << 4) | i10;
                    this.f6439c[i13] = (i12 << 4) | i10;
                }
            }
            if (this.f6443g) {
                f();
            }
        }

        private void f() {
            int i10 = 0;
            for (d next : this.f6437a) {
                while (i10 < next.f6434a) {
                    if (this.f6438b[i10] == 0) {
                        d(i10);
                    }
                    i10++;
                }
                i10 = next.a();
            }
        }

        @Nullable
        private static g g(Collection<g> collection, int i10, boolean z10) {
            g gVar;
            Iterator<g> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    gVar = null;
                    break;
                }
                gVar = it.next();
                if (gVar.f6444a == i10 && gVar.f6446c == z10) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                g next = it.next();
                if (z10) {
                    next.f6445b--;
                } else {
                    next.f6445b++;
                }
            }
            return gVar;
        }

        public void b(@NonNull p pVar) {
            e eVar;
            int i10;
            if (pVar instanceof e) {
                eVar = (e) pVar;
            } else {
                eVar = new e(pVar);
            }
            int i11 = this.f6441e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i12 = this.f6441e;
            int i13 = this.f6442f;
            for (int size = this.f6437a.size() - 1; size >= 0; size--) {
                d dVar = this.f6437a.get(size);
                int a10 = dVar.a();
                int b10 = dVar.b();
                while (true) {
                    if (i12 <= a10) {
                        break;
                    }
                    i12--;
                    int i14 = this.f6438b[i12];
                    if ((i14 & 12) != 0) {
                        int i15 = i14 >> 4;
                        g g10 = g(arrayDeque, i15, false);
                        if (g10 != null) {
                            int i16 = (i11 - g10.f6445b) - 1;
                            eVar.d(i12, i16);
                            if ((i14 & 4) != 0) {
                                eVar.c(i16, 1, this.f6440d.getChangePayload(i12, i15));
                            }
                        } else {
                            arrayDeque.add(new g(i12, (i11 - i12) - 1, true));
                        }
                    } else {
                        eVar.b(i12, 1);
                        i11--;
                    }
                }
                while (i13 > b10) {
                    i13--;
                    int i17 = this.f6439c[i13];
                    if ((i17 & 12) != 0) {
                        int i18 = i17 >> 4;
                        g g11 = g(arrayDeque, i18, true);
                        if (g11 == null) {
                            arrayDeque.add(new g(i13, i11 - i12, false));
                        } else {
                            eVar.d((i11 - g11.f6445b) - 1, i12);
                            if ((i17 & 4) != 0) {
                                eVar.c(i12, 1, this.f6440d.getChangePayload(i18, i13));
                            }
                        }
                    } else {
                        eVar.a(i12, 1);
                        i11++;
                    }
                }
                int i19 = dVar.f6434a;
                int i20 = dVar.f6435b;
                for (i10 = 0; i10 < dVar.f6436c; i10++) {
                    if ((this.f6438b[i19] & 15) == 2) {
                        eVar.c(i19, 1, this.f6440d.getChangePayload(i19, i20));
                    }
                    i19++;
                    i20++;
                }
                i12 = dVar.f6434a;
                i13 = dVar.f6435b;
            }
            eVar.e();
        }

        public void c(@NonNull RecyclerView.h hVar) {
            b(new b(hVar));
        }
    }

    public static abstract class f<T> {
        public abstract boolean areContentsTheSame(@NonNull T t10, @NonNull T t11);

        public abstract boolean areItemsTheSame(@NonNull T t10, @NonNull T t11);

        @Nullable
        public Object getChangePayload(@NonNull T t10, @NonNull T t11) {
            return null;
        }
    }

    private static class g {

        /* renamed from: a  reason: collision with root package name */
        int f6444a;

        /* renamed from: b  reason: collision with root package name */
        int f6445b;

        /* renamed from: c  reason: collision with root package name */
        boolean f6446c;

        g(int i10, int i11, boolean z10) {
            this.f6444a = i10;
            this.f6445b = i11;
            this.f6446c = z10;
        }
    }

    /* renamed from: androidx.recyclerview.widget.h$h  reason: collision with other inner class name */
    static class C0095h {

        /* renamed from: a  reason: collision with root package name */
        int f6447a;

        /* renamed from: b  reason: collision with root package name */
        int f6448b;

        /* renamed from: c  reason: collision with root package name */
        int f6449c;

        /* renamed from: d  reason: collision with root package name */
        int f6450d;

        public C0095h() {
        }

        /* access modifiers changed from: package-private */
        public int a() {
            return this.f6450d - this.f6449c;
        }

        /* access modifiers changed from: package-private */
        public int b() {
            return this.f6448b - this.f6447a;
        }

        public C0095h(int i10, int i11, int i12, int i13) {
            this.f6447a = i10;
            this.f6448b = i11;
            this.f6449c = i12;
            this.f6450d = i13;
        }
    }

    static class i {

        /* renamed from: a  reason: collision with root package name */
        public int f6451a;

        /* renamed from: b  reason: collision with root package name */
        public int f6452b;

        /* renamed from: c  reason: collision with root package name */
        public int f6453c;

        /* renamed from: d  reason: collision with root package name */
        public int f6454d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f6455e;

        i() {
        }

        /* access modifiers changed from: package-private */
        public int a() {
            return Math.min(this.f6453c - this.f6451a, this.f6454d - this.f6452b);
        }

        /* access modifiers changed from: package-private */
        public boolean b() {
            return this.f6454d - this.f6452b != this.f6453c - this.f6451a;
        }

        /* access modifiers changed from: package-private */
        public boolean c() {
            return this.f6454d - this.f6452b > this.f6453c - this.f6451a;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public d d() {
            if (!b()) {
                int i10 = this.f6451a;
                return new d(i10, this.f6452b, this.f6453c - i10);
            } else if (this.f6455e) {
                return new d(this.f6451a, this.f6452b, a());
            } else {
                if (c()) {
                    return new d(this.f6451a, this.f6452b + 1, a());
                }
                return new d(this.f6451a + 1, this.f6452b, a());
            }
        }
    }

    @Nullable
    private static i a(C0095h hVar, b bVar, c cVar, c cVar2, int i10) {
        boolean z10;
        int i11;
        int i12;
        int i13;
        int i14;
        if ((hVar.b() - hVar.a()) % 2 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        int b10 = hVar.b() - hVar.a();
        int i15 = -i10;
        int i16 = i15;
        while (i16 <= i10) {
            if (i16 == i15 || (i16 != i10 && cVar2.b(i16 + 1) < cVar2.b(i16 - 1))) {
                i12 = cVar2.b(i16 + 1);
                i11 = i12;
            } else {
                i12 = cVar2.b(i16 - 1);
                i11 = i12 - 1;
            }
            int i17 = hVar.f6450d - ((hVar.f6448b - i11) - i16);
            if (i10 == 0 || i11 != i12) {
                i13 = i17;
            } else {
                i13 = i17 + 1;
            }
            while (i11 > hVar.f6447a && i17 > hVar.f6449c && bVar.areItemsTheSame(i11 - 1, i17 - 1)) {
                i11--;
                i17--;
            }
            cVar2.c(i16, i11);
            if (!z10 || (i14 = b10 - i16) < i15 || i14 > i10 || cVar.b(i14) < i11) {
                i16 += 2;
            } else {
                i iVar = new i();
                iVar.f6451a = i11;
                iVar.f6452b = i17;
                iVar.f6453c = i12;
                iVar.f6454d = i13;
                iVar.f6455e = true;
                return iVar;
            }
        }
        return null;
    }

    @NonNull
    public static e b(@NonNull b bVar) {
        return c(bVar, true);
    }

    @NonNull
    public static e c(@NonNull b bVar, boolean z10) {
        C0095h hVar;
        int oldListSize = bVar.getOldListSize();
        int newListSize = bVar.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C0095h(0, oldListSize, 0, newListSize));
        int i10 = ((((oldListSize + newListSize) + 1) / 2) * 2) + 1;
        c cVar = new c(i10);
        c cVar2 = new c(i10);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            C0095h hVar2 = (C0095h) arrayList2.remove(arrayList2.size() - 1);
            i e10 = e(hVar2, bVar, cVar, cVar2);
            if (e10 != null) {
                if (e10.a() > 0) {
                    arrayList.add(e10.d());
                }
                if (arrayList3.isEmpty()) {
                    hVar = new C0095h();
                } else {
                    hVar = (C0095h) arrayList3.remove(arrayList3.size() - 1);
                }
                hVar.f6447a = hVar2.f6447a;
                hVar.f6449c = hVar2.f6449c;
                hVar.f6448b = e10.f6451a;
                hVar.f6450d = e10.f6452b;
                arrayList2.add(hVar);
                hVar2.f6448b = hVar2.f6448b;
                hVar2.f6450d = hVar2.f6450d;
                hVar2.f6447a = e10.f6453c;
                hVar2.f6449c = e10.f6454d;
                arrayList2.add(hVar2);
            } else {
                arrayList3.add(hVar2);
            }
        }
        Collections.sort(arrayList, f6431a);
        return new e(bVar, arrayList, cVar.a(), cVar2.a(), z10);
    }

    @Nullable
    private static i d(C0095h hVar, b bVar, c cVar, c cVar2, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z10 = true;
        if (Math.abs(hVar.b() - hVar.a()) % 2 != 1) {
            z10 = false;
        }
        int b10 = hVar.b() - hVar.a();
        int i15 = -i10;
        int i16 = i15;
        while (i16 <= i10) {
            if (i16 == i15 || (i16 != i10 && cVar.b(i16 + 1) > cVar.b(i16 - 1))) {
                i12 = cVar.b(i16 + 1);
                i11 = i12;
            } else {
                i12 = cVar.b(i16 - 1);
                i11 = i12 + 1;
            }
            int i17 = (hVar.f6449c + (i11 - hVar.f6447a)) - i16;
            if (i10 == 0 || i11 != i12) {
                i13 = i17;
            } else {
                i13 = i17 - 1;
            }
            while (i11 < hVar.f6448b && i17 < hVar.f6450d && bVar.areItemsTheSame(i11, i17)) {
                i11++;
                i17++;
            }
            cVar.c(i16, i11);
            if (!z10 || (i14 = b10 - i16) < i15 + 1 || i14 > i10 - 1 || cVar2.b(i14) > i11) {
                i16 += 2;
            } else {
                i iVar = new i();
                iVar.f6451a = i12;
                iVar.f6452b = i13;
                iVar.f6453c = i11;
                iVar.f6454d = i17;
                iVar.f6455e = false;
                return iVar;
            }
        }
        return null;
    }

    @Nullable
    private static i e(C0095h hVar, b bVar, c cVar, c cVar2) {
        if (hVar.b() >= 1 && hVar.a() >= 1) {
            int b10 = ((hVar.b() + hVar.a()) + 1) / 2;
            cVar.c(1, hVar.f6447a);
            cVar2.c(1, hVar.f6448b);
            for (int i10 = 0; i10 < b10; i10++) {
                i d10 = d(hVar, bVar, cVar, cVar2, i10);
                if (d10 != null) {
                    return d10;
                }
                i a10 = a(hVar, bVar, cVar, cVar2, i10);
                if (a10 != null) {
                    return a10;
                }
            }
        }
        return null;
    }
}
