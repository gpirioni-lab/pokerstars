package nd;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.f0;
import com.pokerstars.mf.MfLobbyService;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import le.f;
import org.jetbrains.annotations.NotNull;
import sk.r;

public abstract class t<VH extends RecyclerView.f0, HVH extends RecyclerView.f0> extends RecyclerView.h<VH> implements u<HVH> {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final a f27409m = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private List<f> f27410f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final j f27411g;

    /* renamed from: h  reason: collision with root package name */
    private final int f27412h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f27413i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final LinkedHashMap<String, Integer> f27414j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final LinkedHashMap<String, Integer> f27415k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final List<String> f27416l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f27417a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                nd.j[] r0 = nd.j.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                nd.j r1 = nd.j.CATEGORY_ID     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                nd.j r1 = nd.j.GTYPE_CATEGORY_ID     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f27417a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: nd.t.b.<clinit>():void");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(List list, j jVar, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new ArrayList() : list, jVar, i10, z10);
    }

    public final f E(int i10) {
        if (!this.f27413i) {
            return this.f27410f.get(i10);
        }
        ArrayList arrayList = new ArrayList(this.f27414j.values());
        ArrayList arrayList2 = new ArrayList(this.f27415k.values());
        int i11 = 0;
        int i12 = -1;
        for (int i13 = 0; i13 < arrayList.size() && i11 <= i10; i13++) {
            int intValue = ((Number) arrayList.get(i13)).intValue();
            int intValue2 = ((Number) arrayList2.get(i13)).intValue();
            while (intValue > 0 && i11 <= i10) {
                intValue--;
                i11++;
                i12++;
            }
            while (intValue2 > 0 && i11 <= i10) {
                intValue2--;
                i11++;
            }
        }
        return this.f27410f.get(i12);
    }

    @NotNull
    public final List<f> F() {
        return this.f27410f;
    }

    public final int G() {
        return this.f27412h;
    }

    public abstract int H(int i10);

    public final void I() {
        String str;
        Integer num;
        this.f27414j.clear();
        this.f27415k.clear();
        for (f fVar : this.f27410f) {
            if (fVar != null) {
                str = fVar.a();
            } else {
                str = null;
            }
            int i10 = 0;
            if (!this.f27414j.containsKey(str) || (num = this.f27414j.get(str)) == null) {
                num = 0;
            }
            int intValue = num.intValue() + 1;
            int i11 = this.f27412h;
            if (intValue % i11 != 0) {
                i10 = i11 - (intValue % i11);
            }
            this.f27414j.put(str, Integer.valueOf(intValue));
            if (this.f27413i) {
                this.f27415k.put(str, Integer.valueOf(i10));
            }
        }
    }

    public final void J() {
        int i10;
        if (this.f27413i) {
            i10 = 0;
            for (Integer intValue : this.f27415k.values()) {
                i10 += intValue.intValue();
            }
        } else {
            i10 = 0;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            this.f27410f.add((Object) null);
        }
    }

    public final void K(@NotNull List<f> list) {
        this.f27410f = list;
    }

    public long getItemId(int i10) {
        int i11;
        f E = E(i10);
        if (!hasStableIds()) {
            return -1;
        }
        long k10 = k(i10);
        int i12 = 0;
        if (getItemViewType(i10) == 0) {
            i11 = i10 % this.f27412h;
        } else {
            i11 = 0;
        }
        long j10 = k10 * 1000000000000000L;
        if (E != null) {
            i12 = E.hashCode();
        }
        return j10 + (((long) i12) * 1000000) + ((long) i11);
    }

    public int getItemViewType(int i10) {
        if (!this.f27413i) {
            return H(i10);
        }
        ArrayList arrayList = new ArrayList(this.f27414j.values());
        ArrayList arrayList2 = new ArrayList(this.f27415k.values());
        int size = arrayList.size();
        int i11 = i10;
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            int intValue = ((Number) arrayList.get(i13)).intValue();
            int intValue2 = ((Number) arrayList2.get(i13)).intValue();
            while (intValue > 0) {
                intValue--;
                if (i11 == 0) {
                    i12 = H(i10);
                }
                i11--;
            }
            while (intValue2 > 0) {
                intValue2--;
                if (i11 == 0) {
                    i12 = 0;
                }
                i11--;
            }
        }
        return i12;
    }

    public long k(int i10) {
        String str;
        f E = E(i10);
        if (E == null) {
            return -1;
        }
        int i11 = b.f27417a[this.f27411g.ordinal()];
        if (i11 == 1) {
            str = E.a();
        } else if (i11 == 2) {
            str = E.c().l();
        } else {
            throw new r();
        }
        return (long) this.f27416l.indexOf(str);
    }

    public t(@NotNull List<f> list, @NotNull j jVar, int i10, boolean z10) {
        this.f27410f = list;
        this.f27411g = jVar;
        this.f27412h = i10;
        this.f27413i = z10;
        this.f27414j = new LinkedHashMap<>();
        this.f27415k = new LinkedHashMap<>();
        List<String> U0 = MfLobbyService.n1().U0();
        this.f27416l = U0;
        U0.add((Object) null);
        setHasStableIds(true);
    }
}
