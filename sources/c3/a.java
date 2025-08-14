package c3;

import android.annotation.SuppressLint;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\n\u0018\u0000 \u00132\u00020\u0001:\u0001\u0005B#\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0012\u0010\r\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0012J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R \u0010\r\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n\u0018\u00010\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00068VX\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u000e¨\u0006\u0014"}, d2 = {"Lc3/a;", "Lc3/m;", "Lc3/l;", "statement", "", "a", "", "Ljava/lang/String;", "query", "", "", "b", "[Ljava/lang/Object;", "bindArgs", "()Ljava/lang/String;", "sql", "<init>", "(Ljava/lang/String;[Ljava/lang/Object;)V", "(Ljava/lang/String;)V", "c", "sqlite_release"}, k = 1, mv = {1, 7, 1})
public final class a implements m {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final C0123a f8494c = new C0123a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f8495a;

    /* renamed from: b  reason: collision with root package name */
    private final Object[] f8496b;

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002J+\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\n\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lc3/a$a;", "", "Lc3/l;", "statement", "", "index", "arg", "", "a", "", "bindArgs", "b", "(Lc3/l;[Ljava/lang/Object;)V", "<init>", "()V", "sqlite_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: c3.a$a  reason: collision with other inner class name */
    public static final class C0123a {
        private C0123a() {
        }

        public /* synthetic */ C0123a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(l lVar, int i10, Object obj) {
            long j10;
            if (obj == null) {
                lVar.H0(i10);
            } else if (obj instanceof byte[]) {
                lVar.y0(i10, (byte[]) obj);
            } else if (obj instanceof Float) {
                lVar.x(i10, (double) ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                lVar.x(i10, ((Number) obj).doubleValue());
            } else if (obj instanceof Long) {
                lVar.w0(i10, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                lVar.w0(i10, (long) ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                lVar.w0(i10, (long) ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                lVar.w0(i10, (long) ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                lVar.o0(i10, (String) obj);
            } else if (obj instanceof Boolean) {
                if (((Boolean) obj).booleanValue()) {
                    j10 = 1;
                } else {
                    j10 = 0;
                }
                lVar.w0(i10, j10);
            } else {
                throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
            }
        }

        @SuppressLint({"SyntheticAccessor"})
        public final void b(@NotNull l lVar, Object[] objArr) {
            if (objArr != null) {
                int length = objArr.length;
                int i10 = 0;
                while (i10 < length) {
                    Object obj = objArr[i10];
                    i10++;
                    a(lVar, i10, obj);
                }
            }
        }
    }

    public a(@NotNull String str, Object[] objArr) {
        this.f8495a = str;
        this.f8496b = objArr;
    }

    public void a(@NotNull l lVar) {
        f8494c.b(lVar, this.f8496b);
    }

    @NotNull
    public String b() {
        return this.f8495a;
    }

    public a(@NotNull String str) {
        this(str, (Object[]) null);
    }
}
