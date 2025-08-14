package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.ranges.IntRange;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.n;
import kotlinx.serialization.internal.o1;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0018\u001a\u00020\u0005\u0012\u0006\u0010\u001e\u001a\u00020\u0019\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00010\t\u0012\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\f\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0013\u0010\u0011\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016R\u001a\u0010\u0018\u001a\u00020\u00058\u0016X\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u00198\u0016X\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\u00020\u00038\u0016X\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!R \u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0004¢\u0006\f\n\u0004\b \u0010#\u001a\u0004\b$\u0010%R \u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050'8\u0016X\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b\u0014\u0010)R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00050+8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010,R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00010+8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010.R \u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0+8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u00100R\u0014\u00104\u001a\u0002028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u00103R \u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0003058\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00010+8\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u0010.R\u001b\u0010=\u001a\u00020\u00038BX\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b9\u0010!¨\u0006C"}, d2 = {"Lkotlinx/serialization/descriptors/SerialDescriptorImpl;", "Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/internal/n;", "", "index", "", "e", "name", "c", "", "", "f", "g", "", "i", "", "other", "equals", "hashCode", "toString", "a", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "serialName", "Lkotlinx/serialization/descriptors/i;", "b", "Lkotlinx/serialization/descriptors/i;", "getKind", "()Lkotlinx/serialization/descriptors/i;", "kind", "I", "d", "()I", "elementsCount", "Ljava/util/List;", "getAnnotations", "()Ljava/util/List;", "annotations", "", "Ljava/util/Set;", "()Ljava/util/Set;", "serialNames", "", "[Ljava/lang/String;", "elementNames", "[Lkotlinx/serialization/descriptors/f;", "elementDescriptors", "[Ljava/util/List;", "elementAnnotations", "", "[Z", "elementOptionality", "", "j", "Ljava/util/Map;", "name2Index", "k", "typeParametersDescriptors", "l", "Lsk/m;", "_hashCode", "typeParameters", "Lkotlinx/serialization/descriptors/a;", "builder", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/i;ILjava/util/List;Lkotlinx/serialization/descriptors/a;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class SerialDescriptorImpl implements f, n {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f43401a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final i f43402b;

    /* renamed from: c  reason: collision with root package name */
    private final int f43403c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final List<Annotation> f43404d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Set<String> f43405e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String[] f43406f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final f[] f43407g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final List<Annotation>[] f43408h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final boolean[] f43409i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final Map<String, Integer> f43410j;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final f[] f43411k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final m f43412l;

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "b", "(I)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function1<Integer, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ SerialDescriptorImpl f43413l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(SerialDescriptorImpl serialDescriptorImpl) {
            super(1);
            this.f43413l = serialDescriptorImpl;
        }

        @NotNull
        public final CharSequence b(int i10) {
            return this.f43413l.e(i10) + ": " + this.f43413l.g(i10).h();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return b(((Number) obj).intValue());
        }
    }

    public SerialDescriptorImpl(@NotNull String str, @NotNull i iVar, int i10, @NotNull List<? extends f> list, @NotNull a aVar) {
        this.f43401a = str;
        this.f43402b = iVar;
        this.f43403c = i10;
        this.f43404d = aVar.c();
        this.f43405e = z.R0(aVar.f());
        String[] strArr = (String[]) aVar.f().toArray(new String[0]);
        this.f43406f = strArr;
        this.f43407g = o1.b(aVar.e());
        this.f43408h = (List[]) aVar.d().toArray(new List[0]);
        this.f43409i = z.O0(aVar.g());
        Iterable<IndexedValue> F0 = m.F0(strArr);
        ArrayList arrayList = new ArrayList(s.u(F0, 10));
        for (IndexedValue indexedValue : F0) {
            arrayList.add(y.a(indexedValue.d(), Integer.valueOf(indexedValue.c())));
        }
        this.f43410j = n0.t(arrayList);
        this.f43411k = o1.b(list);
        this.f43412l = o.a(new SerialDescriptorImpl$_hashCode$2(this));
    }

    private final int k() {
        return ((Number) this.f43412l.getValue()).intValue();
    }

    @NotNull
    public Set<String> a() {
        return this.f43405e;
    }

    public boolean b() {
        return f.a.c(this);
    }

    public int c(@NotNull String str) {
        Integer num = this.f43410j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public int d() {
        return this.f43403c;
    }

    @NotNull
    public String e(int i10) {
        return this.f43406f[i10];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SerialDescriptorImpl) {
            f fVar = (f) obj;
            if (Intrinsics.a(h(), fVar.h()) && Arrays.equals(this.f43411k, ((SerialDescriptorImpl) obj).f43411k) && d() == fVar.d()) {
                int d10 = d();
                int i10 = 0;
                while (i10 < d10) {
                    if (Intrinsics.a(g(i10).h(), fVar.g(i10).h()) && Intrinsics.a(g(i10).getKind(), fVar.g(i10).getKind())) {
                        i10++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @NotNull
    public List<Annotation> f(int i10) {
        return this.f43408h[i10];
    }

    @NotNull
    public f g(int i10) {
        return this.f43407g[i10];
    }

    @NotNull
    public List<Annotation> getAnnotations() {
        return this.f43404d;
    }

    @NotNull
    public i getKind() {
        return this.f43402b;
    }

    @NotNull
    public String h() {
        return this.f43401a;
    }

    public int hashCode() {
        return k();
    }

    public boolean i(int i10) {
        return this.f43409i[i10];
    }

    public boolean isInline() {
        return f.a.b(this);
    }

    @NotNull
    public String toString() {
        IntRange r10 = m.r(0, d());
        return z.r0(r10, ", ", h() + '(', ")", 0, (CharSequence) null, new a(this), 24, (Object) null);
    }
}
