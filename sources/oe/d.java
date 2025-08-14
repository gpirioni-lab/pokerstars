package oe;

import android.text.TextUtils;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.pokerstars.mf.k1;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import we.w0;

public final class d {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f27606e = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c f27607a;

    /* renamed from: b  reason: collision with root package name */
    private final int f27608b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f27609c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final a[] f27610d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public d(@NotNull c cVar, @NotNull List<String> list, int i10, boolean z10) {
        this.f27607a = cVar;
        this.f27608b = i10;
        this.f27609c = z10;
        int size = list.size();
        a[] aVarArr = new a[size];
        for (int i11 = 0; i11 < size; i11++) {
            aVarArr[i11] = new a(this.f27607a, list.get(i11));
        }
        this.f27610d = aVarArr;
        if (this.f27607a == c.HORIZONTAL) {
            int length = aVarArr.length;
            for (int i12 = 0; i12 < length; i12++) {
                if (this.f27610d[i12].b() < d()) {
                    this.f27610d[i12] = new a(this.f27607a, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                }
            }
        }
    }

    @NotNull
    public final b a(int i10, int i11) {
        int e10 = i10 % e();
        int i12 = i11 - (i10 - e10);
        int d10 = d();
        a[] aVarArr = this.f27610d;
        int length = aVarArr.length;
        for (int i13 = 0; i13 < length; i13++) {
            a aVar = aVarArr[i13];
            int c10 = aVar.c();
            if (e10 < c10) {
                if (i12 < c10 && this.f27609c) {
                    aVar = aVar.d(i12);
                }
                return aVar.a(e10, i12, d10, this.f27609c);
            }
            e10 -= c10;
            i12 -= c10;
        }
        return new b(e.f27611e.d(), 1);
    }

    @NotNull
    public final c b() {
        return this.f27607a;
    }

    public final int c() {
        if (k1.NEW_LAYOUT.on()) {
            return Math.max(0, this.f27608b);
        }
        return Math.max(20, this.f27608b);
    }

    public final int d() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (a b10 : this.f27610d) {
            linkedHashSet.add(Integer.valueOf(b10.b()));
        }
        return w0.f28802a.c(linkedHashSet);
    }

    public final int e() {
        return toString().length();
    }

    @NotNull
    public String toString() {
        return TextUtils.join("", this.f27610d);
    }
}
