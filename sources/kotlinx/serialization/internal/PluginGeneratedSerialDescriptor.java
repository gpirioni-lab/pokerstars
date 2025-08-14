package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.ranges.IntRange;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.i;
import kotlinx.serialization.descriptors.j;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.q;

@Metadata(bv = {}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0005\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u001d\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001e\u0012\u0006\u0010%\u001a\u00020\u0005¢\u0006\u0004\bJ\u0010KJ\u0014\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0002J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\bJ\u0010\u0010\r\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u0005H\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0005H\u0016J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\f\u001a\u00020\u0005H\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0005H\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0013\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u0018\u001a\u00020\u0004H\u0016R\u001a\u0010\u001d\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0017\u0010%\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010\"R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010(R\"\u0010,\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010*0'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010+R\u001e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010-R\u0014\u00101\u001a\u00020/8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u00100R\"\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u00102R%\u00109\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003040'8BX\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R!\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00010'8@X\u0002¢\u0006\f\n\u0004\b\u000b\u00106\u001a\u0004\b:\u0010;R\u001b\u0010?\u001a\u00020\u00058BX\u0002¢\u0006\f\n\u0004\b=\u00106\u001a\u0004\b>\u0010$R\u0014\u0010C\u001a\u00020@8VX\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8VX\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00040G8VX\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010H¨\u0006L"}, d2 = {"Lkotlinx/serialization/internal/PluginGeneratedSerialDescriptor;", "Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/internal/n;", "", "", "", "m", "name", "", "isOptional", "", "k", "index", "g", "i", "", "", "f", "e", "c", "", "other", "equals", "hashCode", "toString", "a", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "serialName", "Lkotlinx/serialization/internal/i0;", "b", "Lkotlinx/serialization/internal/i0;", "generatedSerializer", "I", "d", "()I", "elementsCount", "added", "", "[Ljava/lang/String;", "names", "", "[Ljava/util/List;", "propertiesAnnotations", "Ljava/util/List;", "classAnnotations", "", "[Z", "elementsOptionality", "Ljava/util/Map;", "indices", "Lwn/c;", "j", "Lsk/m;", "n", "()[Lwn/c;", "childSerializers", "o", "()[Lkotlinx/serialization/descriptors/f;", "typeParameterDescriptors", "l", "p", "_hashCode", "Lkotlinx/serialization/descriptors/i;", "getKind", "()Lkotlinx/serialization/descriptors/i;", "kind", "getAnnotations", "()Ljava/util/List;", "annotations", "", "()Ljava/util/Set;", "serialNames", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/internal/i0;I)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public class PluginGeneratedSerialDescriptor implements f, n {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f43448a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final i0<?> f43449b;

    /* renamed from: c  reason: collision with root package name */
    private final int f43450c;

    /* renamed from: d  reason: collision with root package name */
    private int f43451d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String[] f43452e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final List<Annotation>[] f43453f;

    /* renamed from: g  reason: collision with root package name */
    private List<Annotation> f43454g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final boolean[] f43455h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private Map<String, Integer> f43456i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final m f43457j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final m f43458k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final m f43459l;

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Lwn/c;", "b", "()[Lwn/c;"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function0<wn.c<?>[]> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ PluginGeneratedSerialDescriptor f43460l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
            super(0);
            this.f43460l = pluginGeneratedSerialDescriptor;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
            r0 = r0.childSerializers();
         */
        @org.jetbrains.annotations.NotNull
        /* renamed from: b */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final wn.c<?>[] invoke() {
            /*
                r1 = this;
                kotlinx.serialization.internal.PluginGeneratedSerialDescriptor r0 = r1.f43460l
                kotlinx.serialization.internal.i0 r0 = r0.f43449b
                if (r0 == 0) goto L_0x000e
                wn.c[] r0 = r0.childSerializers()
                if (r0 != 0) goto L_0x0010
            L_0x000e:
                wn.c<?>[] r0 = kotlinx.serialization.internal.r1.f43579a
            L_0x0010:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor.a.invoke():wn.c[]");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "i", "", "b", "(I)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 7, 1})
    static final class b extends t implements Function1<Integer, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ PluginGeneratedSerialDescriptor f43461l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
            super(1);
            this.f43461l = pluginGeneratedSerialDescriptor;
        }

        @NotNull
        public final CharSequence b(int i10) {
            return this.f43461l.e(i10) + ": " + this.f43461l.g(i10).h();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return b(((Number) obj).intValue());
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Lkotlinx/serialization/descriptors/f;", "b", "()[Lkotlinx/serialization/descriptors/f;"}, k = 3, mv = {1, 7, 1})
    static final class c extends t implements Function0<f[]> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ PluginGeneratedSerialDescriptor f43462l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
            super(0);
            this.f43462l = pluginGeneratedSerialDescriptor;
        }

        @NotNull
        /* renamed from: b */
        public final f[] invoke() {
            ArrayList arrayList;
            wn.c[] typeParametersSerializers;
            i0 j10 = this.f43462l.f43449b;
            if (j10 == null || (typeParametersSerializers = j10.typeParametersSerializers()) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(typeParametersSerializers.length);
                for (wn.c descriptor : typeParametersSerializers) {
                    arrayList.add(descriptor.getDescriptor());
                }
            }
            return o1.b(arrayList);
        }
    }

    public PluginGeneratedSerialDescriptor(@NotNull String str, i0<?> i0Var, int i10) {
        this.f43448a = str;
        this.f43449b = i0Var;
        this.f43450c = i10;
        this.f43451d = -1;
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = "[UNINITIALIZED]";
        }
        this.f43452e = strArr;
        int i12 = this.f43450c;
        this.f43453f = new List[i12];
        this.f43455h = new boolean[i12];
        this.f43456i = n0.i();
        q qVar = q.PUBLICATION;
        this.f43457j = o.b(qVar, new a(this));
        this.f43458k = o.b(qVar, new c(this));
        this.f43459l = o.b(qVar, new PluginGeneratedSerialDescriptor$_hashCode$2(this));
    }

    public static /* synthetic */ void l(PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor, String str, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            pluginGeneratedSerialDescriptor.k(str, z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addElement");
    }

    private final Map<String, Integer> m() {
        HashMap hashMap = new HashMap();
        int length = this.f43452e.length;
        for (int i10 = 0; i10 < length; i10++) {
            hashMap.put(this.f43452e[i10], Integer.valueOf(i10));
        }
        return hashMap;
    }

    private final wn.c<?>[] n() {
        return (wn.c[]) this.f43457j.getValue();
    }

    private final int p() {
        return ((Number) this.f43459l.getValue()).intValue();
    }

    @NotNull
    public Set<String> a() {
        return this.f43456i.keySet();
    }

    public boolean b() {
        return f.a.c(this);
    }

    public int c(@NotNull String str) {
        Integer num = this.f43456i.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public final int d() {
        return this.f43450c;
    }

    @NotNull
    public String e(int i10) {
        return this.f43452e[i10];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PluginGeneratedSerialDescriptor) {
            f fVar = (f) obj;
            if (Intrinsics.a(h(), fVar.h()) && Arrays.equals(o(), ((PluginGeneratedSerialDescriptor) obj).o()) && d() == fVar.d()) {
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
        List<Annotation> list = this.f43453f[i10];
        if (list == null) {
            return r.j();
        }
        return list;
    }

    @NotNull
    public f g(int i10) {
        return n()[i10].getDescriptor();
    }

    @NotNull
    public List<Annotation> getAnnotations() {
        List<Annotation> list = this.f43454g;
        return list == null ? r.j() : list;
    }

    @NotNull
    public i getKind() {
        return j.a.f43444a;
    }

    @NotNull
    public String h() {
        return this.f43448a;
    }

    public int hashCode() {
        return p();
    }

    public boolean i(int i10) {
        return this.f43455h[i10];
    }

    public boolean isInline() {
        return f.a.b(this);
    }

    public final void k(@NotNull String str, boolean z10) {
        String[] strArr = this.f43452e;
        int i10 = this.f43451d + 1;
        this.f43451d = i10;
        strArr[i10] = str;
        this.f43455h[i10] = z10;
        this.f43453f[i10] = null;
        if (i10 == this.f43450c - 1) {
            this.f43456i = m();
        }
    }

    @NotNull
    public final f[] o() {
        return (f[]) this.f43458k.getValue();
    }

    @NotNull
    public String toString() {
        IntRange r10 = m.r(0, this.f43450c);
        return z.r0(r10, ", ", h() + '(', ")", 0, (CharSequence) null, new b(this), 24, (Object) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PluginGeneratedSerialDescriptor(String str, i0 i0Var, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : i0Var, i10);
    }
}
