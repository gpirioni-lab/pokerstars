package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import c3.j;
import c3.n;
import com.google.firebase.perf.FirebasePerformance;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u001b2\u00020\u0001:\u0004-2!$BS\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020,\u0012\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b01\u0012\u0018\u00106\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0501\u0012\u0012\u0010c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000b¢\u0006\u0004\bd\u0010eJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J'\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010!\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0017J\u0010\u0010\"\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0017J\u000f\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b$\u0010%J\b\u0010&\u001a\u00020\u0002H\u0016J#\u0010(\u001a\u00020\u00022\u0012\u0010'\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0007¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0004\b*\u0010\u0015J\u000f\u0010+\u001a\u00020\u0002H\u0000¢\u0006\u0004\b+\u0010\u001eR\u001a\u0010\u0013\u001a\u00020,8\u0000X\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b018\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103R&\u00106\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b05018\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u00103R&\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006018\u0000X\u0004¢\u0006\f\n\u0004\b$\u00103\u001a\u0004\b7\u00108R\"\u0010>\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n8\u0000X\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010?R\u001a\u0010E\u001a\u00020@8GX\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010FR$\u0010M\u001a\u0004\u0018\u00010H8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b7\u0010I\u001a\u0004\b:\u0010J\"\u0004\bK\u0010LR\u0014\u0010P\u001a\u00020N8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010OR\u0014\u0010S\u001a\u00020Q8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010RR&\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020U0T8\u0000X\u0004¢\u0006\f\n\u0004\b\u0003\u0010V\u001a\u0004\bA\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010ZR\u0014\u0010]\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010\\R\u0014\u0010^\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\\R\u001a\u0010b\u001a\u00020_8\u0006X\u0004¢\u0006\f\n\u0004\b\u0011\u0010`\u0012\u0004\ba\u0010\u001e¨\u0006f"}, d2 = {"Landroidx/room/q;", "", "", "l", "Lc3/j;", "db", "", "tableId", "t", "r", "", "", "names", "o", "([Ljava/lang/String;)[Ljava/lang/String;", "Landroidx/room/c;", "autoCloser", "p", "(Landroidx/room/c;)V", "database", "j", "(Lc3/j;)V", "Landroid/content/Context;", "context", "name", "Landroid/content/Intent;", "serviceIntent", "q", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V", "s", "()V", "Landroidx/room/q$c;", "observer", "c", "n", "", "d", "()Z", "m", "tables", "k", "([Ljava/lang/String;)V", "v", "u", "Landroidx/room/m0;", "a", "Landroidx/room/m0;", "f", "()Landroidx/room/m0;", "", "b", "Ljava/util/Map;", "shadowTablesMap", "", "viewTables", "i", "()Ljava/util/Map;", "tableIdLookup", "e", "[Ljava/lang/String;", "getTablesNames$room_runtime_release", "()[Ljava/lang/String;", "tablesNames", "Landroidx/room/c;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "g", "Ljava/util/concurrent/atomic/AtomicBoolean;", "h", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "pendingRefresh", "Z", "initialized", "Lc3/n;", "Lc3/n;", "()Lc3/n;", "setCleanupStatement$room_runtime_release", "(Lc3/n;)V", "cleanupStatement", "Landroidx/room/q$b;", "Landroidx/room/q$b;", "observedTableTracker", "Landroidx/room/o;", "Landroidx/room/o;", "invalidationLiveDataContainer", "Li0/b;", "Landroidx/room/q$d;", "Li0/b;", "()Li0/b;", "observerMap", "Landroidx/room/t;", "Landroidx/room/t;", "multiInstanceInvalidationClient", "Ljava/lang/Object;", "syncTriggersLock", "trackerLock", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "getRefreshRunnable$annotations", "refreshRunnable", "tableNames", "<init>", "(Landroidx/room/m0;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public class q {
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final a f6698q = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private static final String[] f6699r = {"UPDATE", FirebasePerformance.HttpMethod.DELETE, "INSERT"};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m0 f6700a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, String> f6701b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Set<String>> f6702c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, Integer> f6703d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String[] f6704e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public c f6705f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final AtomicBoolean f6706g = new AtomicBoolean(false);

    /* renamed from: h  reason: collision with root package name */
    private volatile boolean f6707h;

    /* renamed from: i  reason: collision with root package name */
    private volatile n f6708i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final b f6709j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final o f6710k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final i0.b<c, d> f6711l;

    /* renamed from: m  reason: collision with root package name */
    private t f6712m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final Object f6713n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final Object f6714o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public final Runnable f6715p;

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u0011J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u001a\u0010\u000f\u001a\u00020\u00028\u0000XT¢\u0006\f\n\u0004\b\u000f\u0010\r\u0012\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00028\u0000XT¢\u0006\f\n\u0004\b\u0012\u0010\r\u0012\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0018\u0010\r¨\u0006\u001a"}, d2 = {"Landroidx/room/q$a;", "", "", "tableName", "triggerType", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lc3/j;", "database", "", "a", "(Lc3/j;)V", "CREATE_TRACKING_TABLE_SQL", "Ljava/lang/String;", "INVALIDATED_COLUMN_NAME", "RESET_UPDATED_TABLES_SQL", "getRESET_UPDATED_TABLES_SQL$room_runtime_release$annotations", "()V", "SELECT_UPDATED_TABLES_SQL", "getSELECT_UPDATED_TABLES_SQL$room_runtime_release$annotations", "TABLE_ID_COLUMN_NAME", "", "TRIGGERS", "[Ljava/lang/String;", "UPDATE_TABLE_NAME", "<init>", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull j jVar) {
            if (jVar.P0()) {
                jVar.J();
            } else {
                jVar.l();
            }
        }

        @NotNull
        public final String b(@NotNull String str, @NotNull String str2) {
            return "`room_table_modification_trigger_" + str + '_' + str2 + '`';
        }
    }

    @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0002\b\u000f\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00020\u0002\"\u00020\u0003J\u0012\u0010\u0007\u001a\u00020\u00052\n\u0010\u0004\u001a\u00020\u0002\"\u00020\u0003J\u0006\u0010\t\u001a\u00020\bJ\n\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0007R\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\"\u0010\u001a\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001f"}, d2 = {"Landroidx/room/q$b;", "", "", "", "tableIds", "", "b", "c", "", "d", "a", "", "[J", "getTableObservers", "()[J", "tableObservers", "", "[Z", "triggerStates", "[I", "triggerStateChanges", "Z", "getNeedsSync", "()Z", "setNeedsSync", "(Z)V", "needsSync", "tableCount", "<init>", "(I)V", "e", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final a f6716e = new a((DefaultConstructorMarker) null);
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final long[] f6717a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final boolean[] f6718b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final int[] f6719c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f6720d;

        @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Landroidx/room/q$b$a;", "", "", "ADD", "I", "NO_OP", "REMOVE", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public b(int i10) {
            this.f6717a = new long[i10];
            this.f6718b = new boolean[i10];
            this.f6719c = new int[i10];
        }

        @VisibleForTesting
        public final int[] a() {
            boolean z10;
            synchronized (this) {
                if (!this.f6720d) {
                    return null;
                }
                long[] jArr = this.f6717a;
                int length = jArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = i11 + 1;
                    int i13 = 1;
                    if (jArr[i10] > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean[] zArr = this.f6718b;
                    if (z10 != zArr[i11]) {
                        int[] iArr = this.f6719c;
                        if (!z10) {
                            i13 = 2;
                        }
                        iArr[i11] = i13;
                    } else {
                        this.f6719c[i11] = 0;
                    }
                    zArr[i11] = z10;
                    i10++;
                    i11 = i12;
                }
                this.f6720d = false;
                int[] iArr2 = (int[]) this.f6719c.clone();
                return iArr2;
            }
        }

        public final boolean b(@NotNull int... iArr) {
            boolean z10;
            synchronized (this) {
                z10 = false;
                for (int i10 : iArr) {
                    long[] jArr = this.f6717a;
                    long j10 = jArr[i10];
                    jArr[i10] = 1 + j10;
                    if (j10 == 0) {
                        this.f6720d = true;
                        z10 = true;
                    }
                }
                Unit unit = Unit.f39065a;
            }
            return z10;
        }

        public final boolean c(@NotNull int... iArr) {
            boolean z10;
            synchronized (this) {
                z10 = false;
                for (int i10 : iArr) {
                    long[] jArr = this.f6717a;
                    long j10 = jArr[i10];
                    jArr[i10] = j10 - 1;
                    if (j10 == 1) {
                        this.f6720d = true;
                        z10 = true;
                    }
                }
                Unit unit = Unit.f39065a;
            }
            return z10;
        }

        public final void d() {
            synchronized (this) {
                Arrays.fill(this.f6718b, false);
                this.f6720d = true;
                Unit unit = Unit.f39065a;
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&R\"\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00078\u0000X\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8PX\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Landroidx/room/q$c;", "", "", "", "tables", "", "c", "", "a", "[Ljava/lang/String;", "()[Ljava/lang/String;", "", "b", "()Z", "isRemote", "<init>", "([Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String[] f6721a;

        public c(@NotNull String[] strArr) {
            this.f6721a = strArr;
        }

        @NotNull
        public final String[] a() {
            return this.f6721a;
        }

        public boolean b() {
            return false;
        }

        public abstract void c(@NotNull Set<String> set);
    }

    @Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u000e\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0000X\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00138\u0000X\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u000e\u0010\u0015R\u001c\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Landroidx/room/q$d;", "", "", "", "invalidatedTablesIds", "", "b", "(Ljava/util/Set;)V", "", "", "tables", "c", "([Ljava/lang/String;)V", "Landroidx/room/q$c;", "a", "Landroidx/room/q$c;", "getObserver$room_runtime_release", "()Landroidx/room/q$c;", "observer", "", "[I", "()[I", "tableIds", "[Ljava/lang/String;", "tableNames", "d", "Ljava/util/Set;", "singleTableSet", "<init>", "(Landroidx/room/q$c;[I[Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class d {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final c f6722a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final int[] f6723b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final String[] f6724c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final Set<String> f6725d;

        public d(@NotNull c cVar, @NotNull int[] iArr, @NotNull String[] strArr) {
            boolean z10;
            Set<String> set;
            this.f6722a = cVar;
            this.f6723b = iArr;
            this.f6724c = strArr;
            boolean z11 = true;
            if (strArr.length == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                set = s0.d(strArr[0]);
            } else {
                set = t0.e();
            }
            this.f6725d = set;
            if (!(iArr.length != strArr.length ? false : z11)) {
                throw new IllegalStateException("Check failed.".toString());
            }
        }

        @NotNull
        public final int[] a() {
            return this.f6723b;
        }

        public final void b(@NotNull Set<Integer> set) {
            Set<String> set2;
            int[] iArr = this.f6723b;
            int length = iArr.length;
            if (length != 0) {
                int i10 = 0;
                if (length != 1) {
                    Set b10 = s0.b();
                    int[] iArr2 = this.f6723b;
                    int length2 = iArr2.length;
                    int i11 = 0;
                    while (i10 < length2) {
                        int i12 = i11 + 1;
                        if (set.contains(Integer.valueOf(iArr2[i10]))) {
                            b10.add(this.f6724c[i11]);
                        }
                        i10++;
                        i11 = i12;
                    }
                    set2 = s0.a(b10);
                } else if (set.contains(Integer.valueOf(iArr[0]))) {
                    set2 = this.f6725d;
                } else {
                    set2 = t0.e();
                }
            } else {
                set2 = t0.e();
            }
            if (!set2.isEmpty()) {
                this.f6722a.c(set2);
            }
        }

        public final void c(@NotNull String[] strArr) {
            Set<String> set;
            int length = this.f6724c.length;
            if (length != 0) {
                boolean z10 = false;
                if (length != 1) {
                    Set b10 = s0.b();
                    for (String str : strArr) {
                        for (String str2 : this.f6724c) {
                            if (r.B(str2, str, true)) {
                                b10.add(str2);
                            }
                        }
                    }
                    set = s0.a(b10);
                } else {
                    int length2 = strArr.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length2) {
                            break;
                        } else if (r.B(strArr[i10], this.f6724c[0], true)) {
                            z10 = true;
                            break;
                        } else {
                            i10++;
                        }
                    }
                    if (z10) {
                        set = this.f6725d;
                    } else {
                        set = t0.e();
                    }
                }
            } else {
                set = t0.e();
            }
            if (!set.isEmpty()) {
                this.f6722a.c(set);
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"androidx/room/q$e", "Ljava/lang/Runnable;", "", "", "a", "", "run", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q f6726a;

        e(q qVar) {
            this.f6726a = qVar;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0068, code lost:
            r2 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0069, code lost:
            al.c.a(r0, r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x006c, code lost:
            throw r2;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final java.util.Set<java.lang.Integer> a() {
            /*
                r5 = this;
                androidx.room.q r0 = r5.f6726a
                java.util.Set r1 = kotlin.collections.s0.b()
                androidx.room.m0 r0 = r0.f()
                c3.a r2 = new c3.a
                java.lang.String r3 = "SELECT * FROM room_table_modification_log WHERE invalidated = 1;"
                r2.<init>(r3)
                r3 = 0
                r4 = 2
                android.database.Cursor r0 = androidx.room.m0.query$default(r0, r2, r3, r4, r3)
            L_0x0017:
                boolean r2 = r0.moveToNext()     // Catch:{ all -> 0x0066 }
                if (r2 == 0) goto L_0x002a
                r2 = 0
                int r2 = r0.getInt(r2)     // Catch:{ all -> 0x0066 }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0066 }
                r1.add(r2)     // Catch:{ all -> 0x0066 }
                goto L_0x0017
            L_0x002a:
                kotlin.Unit r2 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0066 }
                al.c.a(r0, r3)
                java.util.Set r0 = kotlin.collections.s0.a(r1)
                boolean r1 = r0.isEmpty()
                r1 = r1 ^ 1
                if (r1 == 0) goto L_0x0065
                androidx.room.q r1 = r5.f6726a
                c3.n r1 = r1.e()
                java.lang.String r2 = "Required value was null."
                if (r1 == 0) goto L_0x005b
                androidx.room.q r1 = r5.f6726a
                c3.n r1 = r1.e()
                if (r1 == 0) goto L_0x0051
                r1.v()
                goto L_0x0065
            L_0x0051:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = r2.toString()
                r0.<init>(r1)
                throw r0
            L_0x005b:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = r2.toString()
                r0.<init>(r1)
                throw r0
            L_0x0065:
                return r0
            L_0x0066:
                r1 = move-exception
                throw r1     // Catch:{ all -> 0x0068 }
            L_0x0068:
                r2 = move-exception
                al.c.a(r0, r1)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.q.e.a():java.util.Set");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0080, code lost:
            if (r0 != null) goto L_0x0082;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0082, code lost:
            r0.e();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x00a2, code lost:
            if (r0 == null) goto L_0x00bd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x00ba, code lost:
            if (r0 == null) goto L_0x00bd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:46:0x00c2, code lost:
            if ((!r3.isEmpty()) == false) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:47:0x00c4, code lost:
            r0 = r5.f6726a.g();
            r1 = r5.f6726a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:48:0x00cc, code lost:
            monitor-enter(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:50:?, code lost:
            r1 = r1.g().iterator();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:52:0x00d9, code lost:
            if (r1.hasNext() == false) goto L_0x00eb;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:53:0x00db, code lost:
            ((androidx.room.q.d) ((java.util.Map.Entry) r1.next()).getValue()).b(r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:54:0x00eb, code lost:
            r1 = kotlin.Unit.f39065a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:55:0x00ed, code lost:
            monitor-exit(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:70:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:71:?, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r5 = this;
                androidx.room.q r0 = r5.f6726a
                androidx.room.m0 r0 = r0.f()
                java.util.concurrent.locks.Lock r0 = r0.getCloseLock$room_runtime_release()
                r0.lock()
                r1 = 1
                androidx.room.q r2 = r5.f6726a     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                boolean r2 = r2.d()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                if (r2 != 0) goto L_0x0025
                r0.unlock()
                androidx.room.q r0 = r5.f6726a
                androidx.room.c r0 = r0.f6705f
                if (r0 == 0) goto L_0x0024
                r0.e()
            L_0x0024:
                return
            L_0x0025:
                androidx.room.q r2 = r5.f6726a     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                java.util.concurrent.atomic.AtomicBoolean r2 = r2.h()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                r3 = 0
                boolean r2 = r2.compareAndSet(r1, r3)     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                if (r2 != 0) goto L_0x0041
                r0.unlock()
                androidx.room.q r0 = r5.f6726a
                androidx.room.c r0 = r0.f6705f
                if (r0 == 0) goto L_0x0040
                r0.e()
            L_0x0040:
                return
            L_0x0041:
                androidx.room.q r2 = r5.f6726a     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                androidx.room.m0 r2 = r2.f()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                boolean r2 = r2.inTransaction()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                if (r2 == 0) goto L_0x005c
                r0.unlock()
                androidx.room.q r0 = r5.f6726a
                androidx.room.c r0 = r0.f6705f
                if (r0 == 0) goto L_0x005b
                r0.e()
            L_0x005b:
                return
            L_0x005c:
                androidx.room.q r2 = r5.f6726a     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                androidx.room.m0 r2 = r2.f()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                c3.k r2 = r2.getOpenHelper()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                c3.j r2 = r2.getWritableDatabase()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                r2.J()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                java.util.Set r3 = r5.a()     // Catch:{ all -> 0x0086 }
                r2.H()     // Catch:{ all -> 0x0086 }
                r2.Q()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                r0.unlock()
                androidx.room.q r0 = r5.f6726a
                androidx.room.c r0 = r0.f6705f
                if (r0 == 0) goto L_0x00bd
            L_0x0082:
                r0.e()
                goto L_0x00bd
            L_0x0086:
                r3 = move-exception
                r2.Q()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                throw r3     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
            L_0x008b:
                r1 = move-exception
                goto L_0x00f3
            L_0x008d:
                r2 = move-exception
                java.lang.String r3 = "ROOM"
                java.lang.String r4 = "Cannot run invalidation tracker. Is the db closed?"
                android.util.Log.e(r3, r4, r2)     // Catch:{ all -> 0x008b }
                java.util.Set r3 = kotlin.collections.t0.e()     // Catch:{ all -> 0x008b }
                r0.unlock()
                androidx.room.q r0 = r5.f6726a
                androidx.room.c r0 = r0.f6705f
                if (r0 == 0) goto L_0x00bd
                goto L_0x0082
            L_0x00a5:
                r2 = move-exception
                java.lang.String r3 = "ROOM"
                java.lang.String r4 = "Cannot run invalidation tracker. Is the db closed?"
                android.util.Log.e(r3, r4, r2)     // Catch:{ all -> 0x008b }
                java.util.Set r3 = kotlin.collections.t0.e()     // Catch:{ all -> 0x008b }
                r0.unlock()
                androidx.room.q r0 = r5.f6726a
                androidx.room.c r0 = r0.f6705f
                if (r0 == 0) goto L_0x00bd
                goto L_0x0082
            L_0x00bd:
                boolean r0 = r3.isEmpty()
                r0 = r0 ^ r1
                if (r0 == 0) goto L_0x00f2
                androidx.room.q r0 = r5.f6726a
                i0.b r0 = r0.g()
                androidx.room.q r1 = r5.f6726a
                monitor-enter(r0)
                i0.b r1 = r1.g()     // Catch:{ all -> 0x00ef }
                java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x00ef }
            L_0x00d5:
                boolean r2 = r1.hasNext()     // Catch:{ all -> 0x00ef }
                if (r2 == 0) goto L_0x00eb
                java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x00ef }
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch:{ all -> 0x00ef }
                java.lang.Object r2 = r2.getValue()     // Catch:{ all -> 0x00ef }
                androidx.room.q$d r2 = (androidx.room.q.d) r2     // Catch:{ all -> 0x00ef }
                r2.b(r3)     // Catch:{ all -> 0x00ef }
                goto L_0x00d5
            L_0x00eb:
                kotlin.Unit r1 = kotlin.Unit.f39065a     // Catch:{ all -> 0x00ef }
                monitor-exit(r0)
                goto L_0x00f2
            L_0x00ef:
                r1 = move-exception
                monitor-exit(r0)
                throw r1
            L_0x00f2:
                return
            L_0x00f3:
                r0.unlock()
                androidx.room.q r0 = r5.f6726a
                androidx.room.c r0 = r0.f6705f
                if (r0 == 0) goto L_0x0101
                r0.e()
            L_0x0101:
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.q.e.run():void");
        }
    }

    public q(@NotNull m0 m0Var, @NotNull Map<String, String> map, @NotNull Map<String, Set<String>> map2, @NotNull String... strArr) {
        String str;
        this.f6700a = m0Var;
        this.f6701b = map;
        this.f6702c = map2;
        this.f6709j = new b(strArr.length);
        this.f6710k = new o(m0Var);
        this.f6711l = new i0.b<>();
        this.f6713n = new Object();
        this.f6714o = new Object();
        this.f6703d = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str2 = strArr[i10];
            Locale locale = Locale.US;
            String lowerCase = str2.toLowerCase(locale);
            this.f6703d.put(lowerCase, Integer.valueOf(i10));
            String str3 = this.f6701b.get(strArr[i10]);
            if (str3 != null) {
                str = str3.toLowerCase(locale);
            } else {
                str = null;
            }
            if (str != null) {
                lowerCase = str;
            }
            strArr2[i10] = lowerCase;
        }
        this.f6704e = strArr2;
        for (Map.Entry next : this.f6701b.entrySet()) {
            Locale locale2 = Locale.US;
            String lowerCase2 = ((String) next.getValue()).toLowerCase(locale2);
            if (this.f6703d.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) next.getKey()).toLowerCase(locale2);
                Map<String, Integer> map3 = this.f6703d;
                map3.put(lowerCase3, n0.j(map3, lowerCase2));
            }
        }
        this.f6715p = new e(this);
    }

    /* access modifiers changed from: private */
    public final void l() {
        synchronized (this.f6714o) {
            this.f6707h = false;
            this.f6709j.d();
            n nVar = this.f6708i;
            if (nVar != null) {
                nVar.close();
                Unit unit = Unit.f39065a;
            }
        }
    }

    private final String[] o(String[] strArr) {
        Set b10 = s0.b();
        for (String str : strArr) {
            Map<String, Set<String>> map = this.f6702c;
            Locale locale = Locale.US;
            if (map.containsKey(str.toLowerCase(locale))) {
                b10.addAll(this.f6702c.get(str.toLowerCase(locale)));
            } else {
                b10.add(str);
            }
        }
        return (String[]) s0.a(b10).toArray(new String[0]);
    }

    private final void r(j jVar, int i10) {
        jVar.q("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i10 + ", 0)");
        String str = this.f6704e[i10];
        for (String str2 : f6699r) {
            jVar.q("CREATE TEMP TRIGGER IF NOT EXISTS " + f6698q.b(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE " + "room_table_modification_log" + " SET " + "invalidated" + " = 1" + " WHERE " + "table_id" + " = " + i10 + " AND " + "invalidated" + " = 0" + "; END");
        }
    }

    private final void t(j jVar, int i10) {
        String str = this.f6704e[i10];
        for (String str2 : f6699r) {
            jVar.q("DROP TRIGGER IF EXISTS " + f6698q.b(str, str2));
        }
    }

    @SuppressLint({"RestrictedApi"})
    public void c(@NotNull c cVar) {
        d g10;
        String[] o10 = o(cVar.a());
        ArrayList arrayList = new ArrayList(o10.length);
        int length = o10.length;
        int i10 = 0;
        while (i10 < length) {
            String str = o10[i10];
            Integer num = this.f6703d.get(str.toLowerCase(Locale.US));
            if (num != null) {
                arrayList.add(Integer.valueOf(num.intValue()));
                i10++;
            } else {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
        }
        int[] S0 = z.S0(arrayList);
        d dVar = new d(cVar, S0, o10);
        synchronized (this.f6711l) {
            g10 = this.f6711l.g(cVar, dVar);
        }
        if (g10 == null && this.f6709j.b(Arrays.copyOf(S0, S0.length))) {
            u();
        }
    }

    public final boolean d() {
        if (!this.f6700a.isOpenInternal()) {
            return false;
        }
        if (!this.f6707h) {
            this.f6700a.getOpenHelper().getWritableDatabase();
        }
        if (this.f6707h) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public final n e() {
        return this.f6708i;
    }

    @NotNull
    public final m0 f() {
        return this.f6700a;
    }

    @NotNull
    public final i0.b<c, d> g() {
        return this.f6711l;
    }

    @NotNull
    public final AtomicBoolean h() {
        return this.f6706g;
    }

    @NotNull
    public final Map<String, Integer> i() {
        return this.f6703d;
    }

    public final void j(@NotNull j jVar) {
        synchronized (this.f6714o) {
            if (this.f6707h) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            jVar.q("PRAGMA temp_store = MEMORY;");
            jVar.q("PRAGMA recursive_triggers='ON';");
            jVar.q("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            v(jVar);
            this.f6708i = jVar.p0("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
            this.f6707h = true;
            Unit unit = Unit.f39065a;
        }
    }

    @VisibleForTesting
    public final void k(@NotNull String... strArr) {
        synchronized (this.f6711l) {
            Iterator<T> it = this.f6711l.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                d dVar = (d) entry.getValue();
                if (!((c) entry.getKey()).b()) {
                    dVar.c(strArr);
                }
            }
            Unit unit = Unit.f39065a;
        }
    }

    public void m() {
        if (this.f6706g.compareAndSet(false, true)) {
            c cVar = this.f6705f;
            if (cVar != null) {
                cVar.j();
            }
            this.f6700a.getQueryExecutor().execute(this.f6715p);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public void n(@NotNull c cVar) {
        d h10;
        synchronized (this.f6711l) {
            h10 = this.f6711l.h(cVar);
        }
        if (h10 != null) {
            b bVar = this.f6709j;
            int[] a10 = h10.a();
            if (bVar.c(Arrays.copyOf(a10, a10.length))) {
                u();
            }
        }
    }

    public final void p(@NotNull c cVar) {
        this.f6705f = cVar;
        cVar.m(new p(this));
    }

    public final void q(@NotNull Context context, @NotNull String str, @NotNull Intent intent) {
        this.f6712m = new t(context, str, intent, this, this.f6700a.getQueryExecutor());
    }

    public final void s() {
        t tVar = this.f6712m;
        if (tVar != null) {
            tVar.o();
        }
        this.f6712m = null;
    }

    public final void u() {
        if (this.f6700a.isOpenInternal()) {
            v(this.f6700a.getOpenHelper().getWritableDatabase());
        }
    }

    /* JADX INFO: finally extract failed */
    public final void v(@NotNull j jVar) {
        if (!jVar.K0()) {
            try {
                Lock closeLock$room_runtime_release = this.f6700a.getCloseLock$room_runtime_release();
                closeLock$room_runtime_release.lock();
                try {
                    synchronized (this.f6713n) {
                        int[] a10 = this.f6709j.a();
                        if (a10 != null) {
                            f6698q.a(jVar);
                            try {
                                int length = a10.length;
                                int i10 = 0;
                                int i11 = 0;
                                while (i10 < length) {
                                    int i12 = a10[i10];
                                    int i13 = i11 + 1;
                                    if (i12 == 1) {
                                        r(jVar, i11);
                                    } else if (i12 == 2) {
                                        t(jVar, i11);
                                    }
                                    i10++;
                                    i11 = i13;
                                }
                                jVar.H();
                                jVar.Q();
                                Unit unit = Unit.f39065a;
                                closeLock$room_runtime_release.unlock();
                            } catch (Throwable th2) {
                                jVar.Q();
                                throw th2;
                            }
                        }
                    }
                } finally {
                    closeLock$room_runtime_release.unlock();
                }
            } catch (IllegalStateException e10) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
            } catch (SQLiteException e11) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e11);
            }
        }
    }
}
