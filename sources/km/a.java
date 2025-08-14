package km;

import com.urbanairship.util.PlatformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public abstract class a {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final C0776a f42479f = new C0776a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final int[] f42480a;

    /* renamed from: b  reason: collision with root package name */
    private final int f42481b;

    /* renamed from: c  reason: collision with root package name */
    private final int f42482c;

    /* renamed from: d  reason: collision with root package name */
    private final int f42483d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final List<Integer> f42484e;

    /* renamed from: km.a$a  reason: collision with other inner class name */
    public static final class C0776a {
        private C0776a() {
        }

        public /* synthetic */ C0776a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public a(@NotNull int... iArr) {
        int i10;
        int i11;
        List<Integer> list;
        this.f42480a = iArr;
        Integer L = m.L(iArr, 0);
        int i12 = -1;
        if (L != null) {
            i10 = L.intValue();
        } else {
            i10 = -1;
        }
        this.f42481b = i10;
        Integer L2 = m.L(iArr, 1);
        if (L2 != null) {
            i11 = L2.intValue();
        } else {
            i11 = -1;
        }
        this.f42482c = i11;
        Integer L3 = m.L(iArr, 2);
        this.f42483d = L3 != null ? L3.intValue() : i12;
        if (iArr.length <= 3) {
            list = r.j();
        } else if (iArr.length <= 1024) {
            list = z.T0(l.c(iArr).subList(3, iArr.length));
        } else {
            throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + iArr.length + '.');
        }
        this.f42484e = list;
    }

    public final int a() {
        return this.f42481b;
    }

    public final int b() {
        return this.f42482c;
    }

    public final boolean c(int i10, int i11, int i12) {
        int i13 = this.f42481b;
        if (i13 > i10) {
            return true;
        }
        if (i13 < i10) {
            return false;
        }
        int i14 = this.f42482c;
        if (i14 > i11) {
            return true;
        }
        if (i14 >= i11 && this.f42483d >= i12) {
            return true;
        }
        return false;
    }

    public final boolean d(@NotNull a aVar) {
        return c(aVar.f42481b, aVar.f42482c, aVar.f42483d);
    }

    public final boolean e(int i10, int i11, int i12) {
        int i13 = this.f42481b;
        if (i13 < i10) {
            return true;
        }
        if (i13 > i10) {
            return false;
        }
        int i14 = this.f42482c;
        if (i14 < i11) {
            return true;
        }
        if (i14 <= i11 && this.f42483d <= i12) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj != null && Intrinsics.a(getClass(), obj.getClass())) {
            a aVar = (a) obj;
            if (this.f42481b == aVar.f42481b && this.f42482c == aVar.f42482c && this.f42483d == aVar.f42483d && Intrinsics.a(this.f42484e, aVar.f42484e)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x001c A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean f(@org.jetbrains.annotations.NotNull km.a r5) {
        /*
            r4 = this;
            int r0 = r4.f42481b
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x0011
            int r0 = r5.f42481b
            if (r0 != 0) goto L_0x001c
            int r0 = r4.f42482c
            int r5 = r5.f42482c
            if (r0 != r5) goto L_0x001c
            goto L_0x001d
        L_0x0011:
            int r3 = r5.f42481b
            if (r0 != r3) goto L_0x001c
            int r0 = r4.f42482c
            int r5 = r5.f42482c
            if (r0 > r5) goto L_0x001c
            goto L_0x001d
        L_0x001c:
            r1 = 0
        L_0x001d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: km.a.f(km.a):boolean");
    }

    @NotNull
    public final int[] g() {
        return this.f42480a;
    }

    public int hashCode() {
        int i10 = this.f42481b;
        int i11 = i10 + (i10 * 31) + this.f42482c;
        int i12 = i11 + (i11 * 31) + this.f42483d;
        return i12 + (i12 * 31) + this.f42484e.hashCode();
    }

    @NotNull
    public String toString() {
        boolean z10;
        int[] g10 = g();
        ArrayList arrayList = new ArrayList();
        for (int i10 : g10) {
            if (i10 != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                break;
            }
            arrayList.add(Integer.valueOf(i10));
        }
        if (arrayList.isEmpty()) {
            return PlatformUtils.UNKNOWN;
        }
        return z.r0(arrayList, ".", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
