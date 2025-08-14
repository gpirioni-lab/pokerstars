package ao;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.j;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001J\u0006\u0010\f\u001a\u00020\u0002J\u0006\u0010\r\u001a\u00020\u0002J\u0006\u0010\u000f\u001a\u00020\u000eJ\b\u0010\u0010\u001a\u00020\u000eH\u0016R\u001e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017¨\u0006\u001b"}, d2 = {"Lao/d0;", "", "", "e", "Lkotlinx/serialization/descriptors/f;", "sd", "c", "", "index", "g", "key", "f", "d", "b", "", "a", "toString", "", "[Ljava/lang/Object;", "currentObjectPath", "", "[I", "indicies", "I", "currentDepth", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public final class d0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private Object[] f41185a = new Object[8];
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private int[] f41186b;

    /* renamed from: c  reason: collision with root package name */
    private int f41187c;

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lao/d0$a;", "", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f41188a = new a();

        private a() {
        }
    }

    public d0() {
        int[] iArr = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = -1;
        }
        this.f41186b = iArr;
        this.f41187c = -1;
    }

    private final void e() {
        int i10 = this.f41187c * 2;
        this.f41185a = Arrays.copyOf(this.f41185a, i10);
        this.f41186b = Arrays.copyOf(this.f41186b, i10);
    }

    @NotNull
    public final String a() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("$");
        int i10 = this.f41187c + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = this.f41185a[i11];
            if (obj instanceof f) {
                f fVar = (f) obj;
                if (!Intrinsics.a(fVar.getKind(), j.b.f43445a)) {
                    int i12 = this.f41186b[i11];
                    if (i12 >= 0) {
                        sb2.append(".");
                        sb2.append(fVar.e(i12));
                    }
                } else if (this.f41186b[i11] != -1) {
                    sb2.append("[");
                    sb2.append(this.f41186b[i11]);
                    sb2.append("]");
                }
            } else if (obj != a.f41188a) {
                sb2.append("[");
                sb2.append("'");
                sb2.append(obj);
                sb2.append("'");
                sb2.append("]");
            }
        }
        return sb2.toString();
    }

    public final void b() {
        int i10 = this.f41187c;
        int[] iArr = this.f41186b;
        if (iArr[i10] == -2) {
            iArr[i10] = -1;
            this.f41187c = i10 - 1;
        }
        int i11 = this.f41187c;
        if (i11 != -1) {
            this.f41187c = i11 - 1;
        }
    }

    public final void c(@NotNull f fVar) {
        int i10 = this.f41187c + 1;
        this.f41187c = i10;
        if (i10 == this.f41185a.length) {
            e();
        }
        this.f41185a[i10] = fVar;
    }

    public final void d() {
        int[] iArr = this.f41186b;
        int i10 = this.f41187c;
        if (iArr[i10] == -2) {
            this.f41185a[i10] = a.f41188a;
        }
    }

    public final void f(Object obj) {
        int[] iArr = this.f41186b;
        int i10 = this.f41187c;
        if (iArr[i10] != -2) {
            int i11 = i10 + 1;
            this.f41187c = i11;
            if (i11 == this.f41185a.length) {
                e();
            }
        }
        Object[] objArr = this.f41185a;
        int i12 = this.f41187c;
        objArr[i12] = obj;
        this.f41186b[i12] = -2;
    }

    public final void g(int i10) {
        this.f41186b[this.f41187c] = i10;
    }

    @NotNull
    public String toString() {
        return a();
    }
}
