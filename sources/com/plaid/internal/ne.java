package com.plaid.internal;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class ne<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final List<T> f22940a;

    /* renamed from: b  reason: collision with root package name */
    public int f22941b;

    /* renamed from: c  reason: collision with root package name */
    public int f22942c;

    /* renamed from: d  reason: collision with root package name */
    public int f22943d;

    public ne(int i10) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < i10) {
            i11++;
            arrayList.add((Object) null);
        }
        this.f22940a = arrayList;
    }

    @NotNull
    public final List<T> a() {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        int i10 = this.f22942c;
        int i11 = this.f22941b;
        int i12 = 0;
        if (i10 > i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            int size = this.f22940a.size();
            while (i11 < size) {
                int i13 = i11 + 1;
                T t10 = this.f22940a.get(i11);
                if (t10 != null) {
                    arrayList.add(t10);
                }
                i11 = i13;
            }
            int i14 = this.f22942c;
            while (i12 < i14) {
                int i15 = i12 + 1;
                T t11 = this.f22940a.get(i12);
                if (t11 != null) {
                    arrayList.add(t11);
                }
                i12 = i15;
            }
        } else if (i11 <= i10) {
            while (true) {
                int i16 = i11 + 1;
                T t12 = this.f22940a.get(i11);
                if (t12 != null) {
                    arrayList.add(t12);
                }
                if (i11 == i10) {
                    break;
                }
                i11 = i16;
            }
        }
        return arrayList;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z.r0(a(), ", ", StyleConstants.SpecialSymbols.PLACEHOLDER_START, StyleConstants.SpecialSymbols.PLACEHOLDER_END, 0, (CharSequence) null, (Function1) null, 56, (Object) null));
        sb2.append(" [capacity=" + this.f22943d + ", H=" + this.f22941b + ", T=" + this.f22942c + ']');
        return sb2.toString();
    }
}
