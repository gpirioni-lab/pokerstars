package com.plaid.internal;

import java.util.List;
import nn.a;
import on.d0;
import on.w;
import org.jetbrains.annotations.NotNull;

public final class r5<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final w<Integer> f23212a;

    /* renamed from: b  reason: collision with root package name */
    public int f23213b;

    /* renamed from: c  reason: collision with root package name */
    public List<? extends T> f23214c;

    public r5(List<? extends T> list) {
        w<Integer> b10 = d0.b(1, 0, a.DROP_OLDEST, 2, (Object) null);
        this.f23212a = b10;
        this.f23213b = -1;
        this.f23214c = list;
        if (list != null && (!list.isEmpty())) {
            this.f23213b = 0;
            b10.a(0);
        }
    }

    public final void a(List<? extends T> list) {
        if (this.f23214c != null) {
            throw new IllegalStateException("Values are already set");
        } else if (!list.isEmpty()) {
            this.f23214c = list;
            this.f23213b = 0;
            this.f23212a.a(0);
        } else {
            throw new IllegalArgumentException("Values must not be empty");
        }
    }

    public final boolean b() {
        int i10 = this.f23213b;
        List<? extends T> list = this.f23214c;
        return i10 < (list == null ? 0 : list.size()) - 1;
    }

    public final void c() {
        if (b()) {
            w<Integer> wVar = this.f23212a;
            int i10 = this.f23213b + 1;
            this.f23213b = i10;
            wVar.a(Integer.valueOf(i10));
            return;
        }
        throw new IndexOutOfBoundsException("Can't go to next - no more elements");
    }

    public /* synthetic */ r5(List list, int i10) {
        this((List) null);
    }

    public final T a() {
        List<? extends T> list = this.f23214c;
        if (list == null ? false : !list.isEmpty()) {
            return this.f23214c.get(this.f23213b);
        }
        throw new IllegalStateException("No values have been set");
    }
}
