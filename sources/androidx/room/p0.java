package androidx.room;

import androidx.annotation.VisibleForTesting;
import c3.l;
import c3.m;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0010\u0013\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\r\b\u0007\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b;\u0010<J\u0016\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0007J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0005H\u0016J\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0011H\u0016J\u0018\u0010\u0013\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u0018\u0010\u0015\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0007H\u0016R\u001a\u0010\u001a\u001a\u00020\u00058\u0006X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\"\u001a\u00020\u001d8\u0006X\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b \u0010!R\u001a\u0010'\u001a\u00020#8\u0006X\u0004¢\u0006\f\n\u0004\b$\u0010%\u0012\u0004\b&\u0010!R\"\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030(8\u0006X\u0004¢\u0006\f\n\u0004\b)\u0010*\u0012\u0004\b+\u0010!R\"\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140(8\u0006X\u0004¢\u0006\f\n\u0004\b-\u0010.\u0012\u0004\b/\u0010!R\u001a\u00105\u001a\u0002018\u0002X\u0004¢\u0006\f\n\u0004\b2\u00103\u0012\u0004\b4\u0010!R$\u00108\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u00058\u0016@RX\u000e¢\u0006\f\n\u0004\b7\u0010\u0017\u001a\u0004\b2\u0010\u0019R\u0014\u0010:\u001a\u00020\u00038VX\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u00109¨\u0006>"}, d2 = {"Landroidx/room/p0;", "Lc3/m;", "Lc3/l;", "", "query", "", "initArgCount", "", "m", "release", "statement", "a", "index", "H0", "", "value", "w0", "", "x", "o0", "", "y0", "close", "I", "getCapacity", "()I", "capacity", "b", "Ljava/lang/String;", "", "c", "[J", "getLongBindings$annotations", "()V", "longBindings", "", "d", "[D", "getDoubleBindings$annotations", "doubleBindings", "", "e", "[Ljava/lang/String;", "getStringBindings$annotations", "stringBindings", "f", "[[B", "getBlobBindings$annotations", "blobBindings", "", "g", "[I", "getBindingTypes$annotations", "bindingTypes", "<set-?>", "h", "argCount", "()Ljava/lang/String;", "sql", "<init>", "(I)V", "i", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class p0 implements m, l {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f6688i = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final TreeMap<Integer, p0> f6689j = new TreeMap<>();
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    private final int f6690a;

    /* renamed from: b  reason: collision with root package name */
    private volatile String f6691b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final long[] f6692c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final double[] f6693d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final String[] f6694e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final byte[][] f6695f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final int[] f6696g;

    /* renamed from: h  reason: collision with root package name */
    private int f6697h;

    @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\nJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u00048\u0006XT¢\u0006\f\n\u0004\b\r\u0010\f\u0012\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u0011\u0010\fR\u001a\u0010\u0012\u001a\u00020\u00048\u0006XT¢\u0006\f\n\u0004\b\u0012\u0010\f\u0012\u0004\b\u0013\u0010\nR\u0014\u0010\u0014\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\fR&\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00158\u0006X\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u0018\u0010\n¨\u0006\u001a"}, d2 = {"Landroidx/room/p0$a;", "", "", "query", "", "argumentCount", "Landroidx/room/p0;", "a", "", "b", "()V", "BLOB", "I", "DESIRED_POOL_SIZE", "getDESIRED_POOL_SIZE$annotations", "DOUBLE", "LONG", "NULL", "POOL_LIMIT", "getPOOL_LIMIT$annotations", "STRING", "Ljava/util/TreeMap;", "queryPool", "Ljava/util/TreeMap;", "getQueryPool$annotations", "<init>", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final p0 a(@NotNull String str, int i10) {
            TreeMap<Integer, p0> treeMap = p0.f6689j;
            synchronized (treeMap) {
                Map.Entry<Integer, p0> ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i10));
                if (ceilingEntry != null) {
                    treeMap.remove(ceilingEntry.getKey());
                    p0 value = ceilingEntry.getValue();
                    value.m(str, i10);
                    return value;
                }
                Unit unit = Unit.f39065a;
                p0 p0Var = new p0(i10, (DefaultConstructorMarker) null);
                p0Var.m(str, i10);
                return p0Var;
            }
        }

        public final void b() {
            TreeMap<Integer, p0> treeMap = p0.f6689j;
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator<Integer> it = treeMap.descendingKeySet().iterator();
                while (true) {
                    int i10 = size - 1;
                    if (size > 0) {
                        it.next();
                        it.remove();
                        size = i10;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    private p0(int i10) {
        this.f6690a = i10;
        int i11 = i10 + 1;
        this.f6696g = new int[i11];
        this.f6692c = new long[i11];
        this.f6693d = new double[i11];
        this.f6694e = new String[i11];
        this.f6695f = new byte[i11][];
    }

    public /* synthetic */ p0(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    @NotNull
    public static final p0 d(@NotNull String str, int i10) {
        return f6688i.a(str, i10);
    }

    public void H0(int i10) {
        this.f6696g[i10] = 1;
    }

    public void a(@NotNull l lVar) {
        int g10 = g();
        if (1 <= g10) {
            int i10 = 1;
            while (true) {
                int i11 = this.f6696g[i10];
                if (i11 == 1) {
                    lVar.H0(i10);
                } else if (i11 == 2) {
                    lVar.w0(i10, this.f6692c[i10]);
                } else if (i11 == 3) {
                    lVar.x(i10, this.f6693d[i10]);
                } else if (i11 == 4) {
                    String str = this.f6694e[i10];
                    if (str != null) {
                        lVar.o0(i10, str);
                    } else {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                } else if (i11 == 5) {
                    byte[] bArr = this.f6695f[i10];
                    if (bArr != null) {
                        lVar.y0(i10, bArr);
                    } else {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                }
                if (i10 != g10) {
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    @NotNull
    public String b() {
        String str = this.f6691b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public void close() {
    }

    public int g() {
        return this.f6697h;
    }

    public final void m(@NotNull String str, int i10) {
        this.f6691b = str;
        this.f6697h = i10;
    }

    public void o0(int i10, @NotNull String str) {
        this.f6696g[i10] = 4;
        this.f6694e[i10] = str;
    }

    public final void release() {
        TreeMap<Integer, p0> treeMap = f6689j;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f6690a), this);
            f6688i.b();
            Unit unit = Unit.f39065a;
        }
    }

    public void w0(int i10, long j10) {
        this.f6696g[i10] = 2;
        this.f6692c[i10] = j10;
    }

    public void x(int i10, double d10) {
        this.f6696g[i10] = 3;
        this.f6693d[i10] = d10;
    }

    public void y0(int i10, @NotNull byte[] bArr) {
        this.f6696g[i10] = 5;
        this.f6695f[i10] = bArr;
    }
}
