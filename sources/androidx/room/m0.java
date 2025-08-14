package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import c3.j;
import c3.k;
import c3.m;
import c3.n;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u001f\b&\u0018\u0000 z2\u00020\u0001:\t{|}~\u0001\u0001B\u0007¢\u0006\u0004\by\u0010DJ-\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\tH\u0002J\u000f\u0010\u000f\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0017J*\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u001a\u0010\u0018\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u0003\u0012\u0004\u0012\u00020\u00170\u0016H\u0017J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0013H$J\b\u0010\u001f\u001a\u00020\u001eH$J\"\u0010 \u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00190\u0016H\u0015J\u0016\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u00030!H\u0017J\b\u0010#\u001a\u00020\tH'J\b\u0010$\u001a\u00020\tH\u0016J\b\u0010%\u001a\u00020\tH\u0017J\b\u0010&\u001a\u00020\tH\u0017J+\u0010(\u001a\u00020+2\u0006\u0010(\u001a\u00020'2\u0012\u0010*\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010)H\u0016¢\u0006\u0004\b(\u0010,J\u001c\u0010(\u001a\u00020+2\u0006\u0010(\u001a\u00020-2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.H\u0017J\u0010\u00102\u001a\u0002012\u0006\u00100\u001a\u00020'H\u0016J\b\u00103\u001a\u00020\tH\u0017J\b\u00104\u001a\u00020\tH\u0017J\b\u00105\u001a\u00020\tH\u0017J\u0010\u00108\u001a\u00020\t2\u0006\u00107\u001a\u000206H\u0016J#\u00108\u001a\u00028\u0000\"\u0004\b\u0000\u001092\f\u00107\u001a\b\u0012\u0004\u0012\u00028\u00000:H\u0016¢\u0006\u0004\b8\u0010;J\u0010\u0010>\u001a\u00020\t2\u0006\u0010=\u001a\u00020<H\u0014J\b\u0010@\u001a\u00020?H\u0016R\u001e\u0010A\u001a\u0004\u0018\u00010<8\u0004@\u0004X\u000e¢\u0006\f\n\u0004\bA\u0010B\u0012\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bH\u0010GR\u0016\u0010I\u001a\u00020\u00058\u0002@\u0002X.¢\u0006\u0006\n\u0004\bI\u0010JR\u001a\u0010K\u001a\u00020\u001e8\u0016X\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0016\u0010O\u001a\u00020?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010Q\u001a\u00020?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010PR$\u0010S\u001a\n\u0012\u0004\u0012\u00020R\u0018\u00010\u00198\u0004@\u0004X\u000e¢\u0006\f\n\u0004\bS\u0010T\u0012\u0004\bU\u0010DR6\u0010\u0018\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u0003\u0012\u0004\u0012\u00020\u00170V8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0014\u0010]\u001a\u00020\\8\u0002X\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010`\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u001d\u0010d\u001a\b\u0012\u0004\u0012\u00020c0b8G¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR#\u0010h\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00010V8G¢\u0006\f\n\u0004\bh\u0010W\u001a\u0004\bi\u0010YR$\u0010j\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00010V8\u0002X\u0004¢\u0006\u0006\n\u0004\bj\u0010WR\u0014\u0010m\u001a\u00020E8VX\u0004¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0014\u0010o\u001a\u00020E8VX\u0004¢\u0006\u0006\u001a\u0004\bn\u0010lR\u0014\u0010\u0006\u001a\u00020\u00058VX\u0004¢\u0006\u0006\u001a\u0004\bp\u0010qR\u001a\u0010r\u001a\u00020?8VX\u0004¢\u0006\f\u0012\u0004\bt\u0010D\u001a\u0004\br\u0010sR\u0017\u0010u\u001a\u00020?8G¢\u0006\f\u0012\u0004\bv\u0010D\u001a\u0004\bu\u0010sR\u0014\u0010x\u001a\u00020?8@X\u0004¢\u0006\u0006\u001a\u0004\bw\u0010s¨\u0006\u0001"}, d2 = {"Landroidx/room/m0;", "", "T", "Ljava/lang/Class;", "clazz", "Lc3/k;", "openHelper", "unwrapOpenHelper", "(Ljava/lang/Class;Lc3/k;)Ljava/lang/Object;", "", "internalBeginTransaction", "internalEndTransaction", "Ljava/util/concurrent/locks/Lock;", "getCloseLock$room_runtime_release", "()Ljava/util/concurrent/locks/Lock;", "getCloseLock", "klass", "getTypeConverter", "(Ljava/lang/Class;)Ljava/lang/Object;", "Landroidx/room/h;", "configuration", "init", "", "Lz2/a;", "autoMigrationSpecs", "", "Lz2/b;", "getAutoMigrations", "config", "createOpenHelper", "Landroidx/room/q;", "createInvalidationTracker", "getRequiredTypeConverters", "", "getRequiredAutoMigrationSpecs", "clearAllTables", "close", "assertNotMainThread", "assertNotSuspendingTransaction", "", "query", "", "args", "Landroid/database/Cursor;", "(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;", "Lc3/m;", "Landroid/os/CancellationSignal;", "signal", "sql", "Lc3/n;", "compileStatement", "beginTransaction", "endTransaction", "setTransactionSuccessful", "Ljava/lang/Runnable;", "body", "runInTransaction", "V", "Ljava/util/concurrent/Callable;", "(Ljava/util/concurrent/Callable;)Ljava/lang/Object;", "Lc3/j;", "db", "internalInitInvalidationTracker", "", "inTransaction", "mDatabase", "Lc3/j;", "getMDatabase$annotations", "()V", "Ljava/util/concurrent/Executor;", "internalQueryExecutor", "Ljava/util/concurrent/Executor;", "internalTransactionExecutor", "internalOpenHelper", "Lc3/k;", "invalidationTracker", "Landroidx/room/q;", "getInvalidationTracker", "()Landroidx/room/q;", "allowMainThreadQueries", "Z", "writeAheadLoggingEnabled", "Landroidx/room/m0$b;", "mCallbacks", "Ljava/util/List;", "getMCallbacks$annotations", "", "Ljava/util/Map;", "getAutoMigrationSpecs", "()Ljava/util/Map;", "setAutoMigrationSpecs", "(Ljava/util/Map;)V", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "readWriteLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "Landroidx/room/c;", "autoCloser", "Landroidx/room/c;", "Ljava/lang/ThreadLocal;", "", "suspendingTransactionId", "Ljava/lang/ThreadLocal;", "getSuspendingTransactionId", "()Ljava/lang/ThreadLocal;", "backingFieldMap", "getBackingFieldMap", "typeConverters", "getQueryExecutor", "()Ljava/util/concurrent/Executor;", "queryExecutor", "getTransactionExecutor", "transactionExecutor", "getOpenHelper", "()Lc3/k;", "isOpen", "()Z", "isOpen$annotations", "isOpenInternal", "isOpenInternal$annotations", "isMainThread$room_runtime_release", "isMainThread", "<init>", "Companion", "a", "b", "c", "d", "e", "f", "g", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public abstract class m0 {
    @NotNull
    public static final c Companion = new c((DefaultConstructorMarker) null);
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean allowMainThreadQueries;
    private c autoCloser;
    @NotNull
    private Map<Class<? extends z2.a>, z2.a> autoMigrationSpecs = new LinkedHashMap();
    @NotNull
    private final Map<String, Object> backingFieldMap = Collections.synchronizedMap(new LinkedHashMap());
    private k internalOpenHelper;
    private Executor internalQueryExecutor;
    private Executor internalTransactionExecutor;
    @NotNull
    private final q invalidationTracker = createInvalidationTracker();
    protected List<? extends b> mCallbacks;
    protected volatile j mDatabase;
    @NotNull
    private final ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock();
    @NotNull
    private final ThreadLocal<Integer> suspendingTransactionId = new ThreadLocal<>();
    @NotNull
    private final Map<Class<?>, Object> typeConverters = new LinkedHashMap();
    private boolean writeAheadLoggingEnabled;

    @Metadata(bv = {}, d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B)\b\u0000\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b_\u0010`J\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J)\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u000f\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120 8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010&R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030 8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010!R\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020)0 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010!R\u0018\u0010,\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010&R\u0018\u0010.\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010&R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u0002018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u00103R\u0016\u0010@\u001a\u0002018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u00103R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u00020N0M8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001e\u0010S\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010M8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010\u001eR\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u001e\u0010^\u001a\n\u0012\u0004\u0012\u00020[\u0018\u00010Z8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006a"}, d2 = {"Landroidx/room/m0$a;", "Landroidx/room/m0;", "T", "", "Lc3/k$c;", "factory", "g", "", "Lz2/b;", "migrations", "b", "([Lz2/b;)Landroidx/room/m0$a;", "c", "Ljava/util/concurrent/Executor;", "executor", "h", "e", "f", "Landroidx/room/m0$b;", "callback", "a", "d", "()Landroidx/room/m0;", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Ljava/lang/Class;", "Ljava/lang/Class;", "klass", "", "Ljava/lang/String;", "name", "", "Ljava/util/List;", "callbacks", "Landroidx/room/m0$g;", "Landroidx/room/m0$g;", "queryCallback", "Ljava/util/concurrent/Executor;", "queryCallbackExecutor", "typeConverters", "Lz2/a;", "autoMigrationSpecs", "i", "queryExecutor", "j", "transactionExecutor", "k", "Lc3/k$c;", "", "l", "Z", "allowMainThreadQueries", "Landroidx/room/m0$d;", "m", "Landroidx/room/m0$d;", "journalMode", "Landroid/content/Intent;", "n", "Landroid/content/Intent;", "multiInstanceInvalidationIntent", "o", "requireMigration", "p", "allowDestructiveMigrationOnDowngrade", "", "q", "J", "autoCloseTimeout", "Ljava/util/concurrent/TimeUnit;", "r", "Ljava/util/concurrent/TimeUnit;", "autoCloseTimeUnit", "Landroidx/room/m0$e;", "s", "Landroidx/room/m0$e;", "migrationContainer", "", "", "t", "Ljava/util/Set;", "migrationsNotRequiredFrom", "u", "migrationStartAndEndVersions", "v", "copyFromAssetPath", "Ljava/io/File;", "w", "Ljava/io/File;", "copyFromFile", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "x", "Ljava/util/concurrent/Callable;", "copyFromInputStream", "<init>", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static class a<T extends m0> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Context f6650a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Class<T> f6651b;

        /* renamed from: c  reason: collision with root package name */
        private final String f6652c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final List<b> f6653d = new ArrayList();

        /* renamed from: e  reason: collision with root package name */
        private g f6654e;

        /* renamed from: f  reason: collision with root package name */
        private Executor f6655f;
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        private final List<Object> f6656g = new ArrayList();
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        private List<z2.a> f6657h = new ArrayList();

        /* renamed from: i  reason: collision with root package name */
        private Executor f6658i;

        /* renamed from: j  reason: collision with root package name */
        private Executor f6659j;

        /* renamed from: k  reason: collision with root package name */
        private k.c f6660k;

        /* renamed from: l  reason: collision with root package name */
        private boolean f6661l;
        @NotNull

        /* renamed from: m  reason: collision with root package name */
        private d f6662m = d.AUTOMATIC;

        /* renamed from: n  reason: collision with root package name */
        private Intent f6663n;

        /* renamed from: o  reason: collision with root package name */
        private boolean f6664o = true;

        /* renamed from: p  reason: collision with root package name */
        private boolean f6665p;

        /* renamed from: q  reason: collision with root package name */
        private long f6666q = -1;

        /* renamed from: r  reason: collision with root package name */
        private TimeUnit f6667r;
        @NotNull

        /* renamed from: s  reason: collision with root package name */
        private final e f6668s = new e();
        @NotNull

        /* renamed from: t  reason: collision with root package name */
        private Set<Integer> f6669t = new LinkedHashSet();

        /* renamed from: u  reason: collision with root package name */
        private Set<Integer> f6670u;

        /* renamed from: v  reason: collision with root package name */
        private String f6671v;

        /* renamed from: w  reason: collision with root package name */
        private File f6672w;

        /* renamed from: x  reason: collision with root package name */
        private Callable<InputStream> f6673x;

        public a(@NotNull Context context, @NotNull Class<T> cls, String str) {
            this.f6650a = context;
            this.f6651b = cls;
            this.f6652c = str;
        }

        @NotNull
        public a<T> a(@NotNull b bVar) {
            this.f6653d.add(bVar);
            return this;
        }

        @NotNull
        public a<T> b(@NotNull z2.b... bVarArr) {
            if (this.f6670u == null) {
                this.f6670u = new HashSet();
            }
            for (z2.b bVar : bVarArr) {
                this.f6670u.add(Integer.valueOf(bVar.startVersion));
                this.f6670u.add(Integer.valueOf(bVar.endVersion));
            }
            this.f6668s.b((z2.b[]) Arrays.copyOf(bVarArr, bVarArr.length));
            return this;
        }

        @NotNull
        public a<T> c() {
            this.f6661l = true;
            return this;
        }

        @NotNull
        public T d() {
            r0 r0Var;
            int i10;
            int i11;
            int i12;
            Executor executor = this.f6658i;
            if (executor == null && this.f6659j == null) {
                Executor f10 = h0.c.f();
                this.f6659j = f10;
                this.f6658i = f10;
            } else if (executor != null && this.f6659j == null) {
                this.f6659j = executor;
            } else if (executor == null) {
                this.f6658i = this.f6659j;
            }
            Set<Integer> set = this.f6670u;
            boolean z10 = true;
            if (set != null) {
                for (Integer intValue : set) {
                    int intValue2 = intValue.intValue();
                    if (!(!this.f6669t.contains(Integer.valueOf(intValue2)))) {
                        throw new IllegalArgumentException(("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + intValue2).toString());
                    }
                }
            }
            e eVar = this.f6660k;
            if (eVar == null) {
                eVar = new androidx.sqlite.db.framework.e();
            }
            if (eVar != null) {
                if (this.f6666q > 0) {
                    if (this.f6652c != null) {
                        long j10 = this.f6666q;
                        TimeUnit timeUnit = this.f6667r;
                        if (timeUnit != null) {
                            Executor executor2 = this.f6658i;
                            if (executor2 != null) {
                                eVar = new e(eVar, new c(j10, timeUnit, executor2));
                            } else {
                                throw new IllegalArgumentException("Required value was null.".toString());
                            }
                        } else {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                    } else {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.".toString());
                    }
                }
                String str = this.f6671v;
                if (!(str == null && this.f6672w == null && this.f6673x == null)) {
                    if (this.f6652c != null) {
                        if (str == null) {
                            i10 = 0;
                        } else {
                            i10 = 1;
                        }
                        File file = this.f6672w;
                        if (file == null) {
                            i11 = 0;
                        } else {
                            i11 = 1;
                        }
                        Callable<InputStream> callable = this.f6673x;
                        if (callable == null) {
                            i12 = 0;
                        } else {
                            i12 = 1;
                        }
                        if (i10 + i11 + i12 != 1) {
                            z10 = false;
                        }
                        if (z10) {
                            eVar = new r0(str, file, callable, eVar);
                        } else {
                            throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.".toString());
                        }
                    } else {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.".toString());
                    }
                }
            } else {
                eVar = null;
            }
            if (eVar != null) {
                g gVar = this.f6654e;
                if (gVar != null) {
                    Executor executor3 = this.f6655f;
                    if (executor3 == null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    } else if (gVar != null) {
                        r0Var = new g0(eVar, executor3, gVar);
                    } else {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                } else {
                    r0Var = eVar;
                }
                Context context = this.f6650a;
                String str2 = this.f6652c;
                e eVar2 = this.f6668s;
                List<b> list = this.f6653d;
                boolean z11 = this.f6661l;
                d resolve$room_runtime_release = this.f6662m.resolve$room_runtime_release(context);
                Executor executor4 = this.f6658i;
                if (executor4 != null) {
                    Executor executor5 = this.f6659j;
                    if (executor5 != null) {
                        h hVar = new h(context, str2, r0Var, eVar2, list, z11, resolve$room_runtime_release, executor4, executor5, this.f6663n, this.f6664o, this.f6665p, this.f6669t, this.f6671v, this.f6672w, this.f6673x, (f) null, this.f6656g, this.f6657h);
                        T t10 = (m0) l0.b(this.f6651b, "_Impl");
                        t10.init(hVar);
                        return t10;
                    }
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }

        @NotNull
        public a<T> e() {
            this.f6664o = false;
            this.f6665p = true;
            return this;
        }

        @NotNull
        public a<T> f() {
            this.f6664o = true;
            this.f6665p = true;
            return this;
        }

        @NotNull
        public a<T> g(k.c cVar) {
            this.f6660k = cVar;
            return this;
        }

        @NotNull
        public a<T> h(@NotNull Executor executor) {
            this.f6658i = executor;
            return this;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Landroidx/room/m0$b;", "", "Lc3/j;", "db", "", "a", "c", "b", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class b {
        public void a(@NotNull j jVar) {
        }

        public void b(@NotNull j jVar) {
        }

        public void c(@NotNull j jVar) {
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Landroidx/room/m0$c;", "", "", "MAX_BIND_PARAMETER_CNT", "I", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0017\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\tj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Landroidx/room/m0$d;", "", "Landroid/app/ActivityManager;", "activityManager", "", "isLowRamDevice", "Landroid/content/Context;", "context", "resolve$room_runtime_release", "(Landroid/content/Context;)Landroidx/room/m0$d;", "resolve", "<init>", "(Ljava/lang/String;I)V", "AUTOMATIC", "TRUNCATE", "WRITE_AHEAD_LOGGING", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public enum d {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private final boolean isLowRamDevice(ActivityManager activityManager) {
            return c3.c.b(activityManager);
        }

        @NotNull
        public final d resolve$room_runtime_release(@NotNull Context context) {
            if (this != AUTOMATIC) {
                return this;
            }
            if (!isLowRamDevice((ActivityManager) context.getSystemService("activity"))) {
                return WRITE_AHEAD_LOGGING;
            }
            return TRUNCATE;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J6\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002J#\u0010\u0011\u001a\u00020\u00042\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u000f\"\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0014\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00020\u00130\u0013H\u0016J \u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016J\u0016\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\nR,\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00020\u001a0\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001b¨\u0006\u001e"}, d2 = {"Landroidx/room/m0$e;", "", "Lz2/b;", "migration", "", "a", "", "result", "", "upgrade", "", "start", "end", "", "e", "", "migrations", "b", "([Lz2/b;)V", "", "f", "d", "startVersion", "endVersion", "c", "", "Ljava/util/TreeMap;", "Ljava/util/Map;", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static class e {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Map<Integer, TreeMap<Integer, z2.b>> f6674a = new LinkedHashMap();

        private final void a(z2.b bVar) {
            int i10 = bVar.startVersion;
            int i11 = bVar.endVersion;
            Map<Integer, TreeMap<Integer, z2.b>> map = this.f6674a;
            Integer valueOf = Integer.valueOf(i10);
            TreeMap<Integer, z2.b> treeMap = map.get(valueOf);
            if (treeMap == null) {
                treeMap = new TreeMap<>();
                map.put(valueOf, treeMap);
            }
            TreeMap treeMap2 = treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i11))) {
                Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i11)) + " with " + bVar);
            }
            treeMap2.put(Integer.valueOf(i11), bVar);
        }

        private final List<z2.b> e(List<z2.b> list, boolean z10, int i10, int i11) {
            boolean z11;
            boolean z12;
            Set set;
            boolean z13;
            int intValue;
            int intValue2;
            do {
                z11 = true;
                if (!z10 ? i10 <= i11 : i10 >= i11) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (z12) {
                    TreeMap treeMap = this.f6674a.get(Integer.valueOf(i10));
                    if (treeMap != null) {
                        if (z10) {
                            set = treeMap.descendingKeySet();
                        } else {
                            set = treeMap.keySet();
                        }
                        Iterator it = set.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z11 = false;
                                continue;
                                break;
                            }
                            Integer num = (Integer) it.next();
                            if (!z10 ? i11 > (intValue = num.intValue()) || intValue >= i10 : i10 + 1 > (intValue2 = num.intValue()) || intValue2 > i11) {
                                z13 = false;
                                continue;
                            } else {
                                z13 = true;
                                continue;
                            }
                            if (z13) {
                                list.add(treeMap.get(num));
                                i10 = num.intValue();
                                continue;
                                break;
                            }
                        }
                    } else {
                        return null;
                    }
                } else {
                    return list;
                }
            } while (z11);
            return null;
        }

        public void b(@NotNull z2.b... bVarArr) {
            for (z2.b a10 : bVarArr) {
                a(a10);
            }
        }

        public final boolean c(int i10, int i11) {
            Map<Integer, Map<Integer, z2.b>> f10 = f();
            if (!f10.containsKey(Integer.valueOf(i10))) {
                return false;
            }
            Map map = f10.get(Integer.valueOf(i10));
            if (map == null) {
                map = n0.i();
            }
            return map.containsKey(Integer.valueOf(i11));
        }

        public List<z2.b> d(int i10, int i11) {
            boolean z10;
            if (i10 == i11) {
                return r.j();
            }
            if (i11 > i10) {
                z10 = true;
            } else {
                z10 = false;
            }
            return e(new ArrayList(), z10, i10, i11);
        }

        @NotNull
        public Map<Integer, Map<Integer, z2.b>> f() {
            return this.f6674a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/m0$f;", "", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class f {
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/room/m0$g;", "", "", "sqlQuery", "", "bindArgs", "", "a", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public interface g {
        void a(@NotNull String str, @NotNull List<? extends Object> list);
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc3/j;", "it", "", "a", "(Lc3/j;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1})
    static final class h extends t implements Function1<j, Object> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ m0 f6675l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(m0 m0Var) {
            super(1);
            this.f6675l = m0Var;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull j jVar) {
            this.f6675l.internalBeginTransaction();
            return null;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc3/j;", "it", "", "a", "(Lc3/j;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1})
    static final class i extends t implements Function1<j, Object> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ m0 f6676l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(m0 m0Var) {
            super(1);
            this.f6676l = m0Var;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull j jVar) {
            this.f6676l.internalEndTransaction();
            return null;
        }
    }

    protected static /* synthetic */ void getMCallbacks$annotations() {
    }

    protected static /* synthetic */ void getMDatabase$annotations() {
    }

    /* access modifiers changed from: private */
    public final void internalBeginTransaction() {
        assertNotMainThread();
        j writableDatabase = getOpenHelper().getWritableDatabase();
        getInvalidationTracker().v(writableDatabase);
        if (writableDatabase.P0()) {
            writableDatabase.J();
        } else {
            writableDatabase.l();
        }
    }

    /* access modifiers changed from: private */
    public final void internalEndTransaction() {
        getOpenHelper().getWritableDatabase().Q();
        if (!inTransaction()) {
            getInvalidationTracker().m();
        }
    }

    public static /* synthetic */ void isOpen$annotations() {
    }

    public static /* synthetic */ void isOpenInternal$annotations() {
    }

    public static /* synthetic */ Cursor query$default(m0 m0Var, m mVar, CancellationSignal cancellationSignal, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                cancellationSignal = null;
            }
            return m0Var.query(mVar, cancellationSignal);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
    }

    private final <T> T unwrapOpenHelper(Class<T> cls, k kVar) {
        if (cls.isInstance(kVar)) {
            return kVar;
        }
        if (kVar instanceof i) {
            return unwrapOpenHelper(cls, ((i) kVar).a());
        }
        return null;
    }

    public void assertNotMainThread() {
        if (!this.allowMainThreadQueries && !(!isMainThread$room_runtime_release())) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.".toString());
        }
    }

    public void assertNotSuspendingTransaction() {
        if (!(inTransaction() || this.suspendingTransactionId.get() == null)) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.".toString());
        }
    }

    public void beginTransaction() {
        assertNotMainThread();
        c cVar = this.autoCloser;
        if (cVar == null) {
            internalBeginTransaction();
        } else {
            cVar.g(new h(this));
        }
    }

    public abstract void clearAllTables();

    public void close() {
        if (isOpen()) {
            ReentrantReadWriteLock.WriteLock writeLock = this.readWriteLock.writeLock();
            writeLock.lock();
            try {
                getInvalidationTracker().s();
                getOpenHelper().close();
            } finally {
                writeLock.unlock();
            }
        }
    }

    @NotNull
    public n compileStatement(@NotNull String str) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().getWritableDatabase().p0(str);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract q createInvalidationTracker();

    /* access modifiers changed from: protected */
    @NotNull
    public abstract k createOpenHelper(@NotNull h hVar);

    public void endTransaction() {
        c cVar = this.autoCloser;
        if (cVar == null) {
            internalEndTransaction();
        } else {
            cVar.g(new i(this));
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final Map<Class<? extends z2.a>, z2.a> getAutoMigrationSpecs() {
        return this.autoMigrationSpecs;
    }

    @NotNull
    public List<z2.b> getAutoMigrations(@NotNull Map<Class<? extends z2.a>, z2.a> map) {
        return r.j();
    }

    @NotNull
    public final Map<String, Object> getBackingFieldMap() {
        return this.backingFieldMap;
    }

    @NotNull
    public final Lock getCloseLock$room_runtime_release() {
        return this.readWriteLock.readLock();
    }

    @NotNull
    public q getInvalidationTracker() {
        return this.invalidationTracker;
    }

    @NotNull
    public k getOpenHelper() {
        k kVar = this.internalOpenHelper;
        if (kVar == null) {
            return null;
        }
        return kVar;
    }

    @NotNull
    public Executor getQueryExecutor() {
        Executor executor = this.internalQueryExecutor;
        if (executor == null) {
            return null;
        }
        return executor;
    }

    @NotNull
    public Set<Class<? extends z2.a>> getRequiredAutoMigrationSpecs() {
        return t0.e();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return n0.i();
    }

    @NotNull
    public final ThreadLocal<Integer> getSuspendingTransactionId() {
        return this.suspendingTransactionId;
    }

    @NotNull
    public Executor getTransactionExecutor() {
        Executor executor = this.internalTransactionExecutor;
        if (executor == null) {
            return null;
        }
        return executor;
    }

    public <T> T getTypeConverter(@NotNull Class<T> cls) {
        return this.typeConverters.get(cls);
    }

    public boolean inTransaction() {
        return getOpenHelper().getWritableDatabase().K0();
    }

    public void init(@NotNull h hVar) {
        boolean z10;
        boolean z11;
        this.internalOpenHelper = createOpenHelper(hVar);
        Set<Class<? extends z2.a>> requiredAutoMigrationSpecs = getRequiredAutoMigrationSpecs();
        BitSet bitSet = new BitSet();
        Iterator<Class<? extends z2.a>> it = requiredAutoMigrationSpecs.iterator();
        while (true) {
            boolean z12 = true;
            int i10 = -1;
            if (it.hasNext()) {
                Class next = it.next();
                int size = hVar.f6637r.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i11 = size - 1;
                        if (next.isAssignableFrom(hVar.f6637r.get(size).getClass())) {
                            bitSet.set(size);
                            i10 = size;
                            break;
                        } else if (i11 < 0) {
                            break;
                        } else {
                            size = i11;
                        }
                    }
                }
                if (i10 < 0) {
                    z12 = false;
                }
                if (z12) {
                    this.autoMigrationSpecs.put(next, hVar.f6637r.get(i10));
                } else {
                    throw new IllegalArgumentException(("A required auto migration spec (" + next.getCanonicalName() + ") is missing in the database configuration.").toString());
                }
            } else {
                int size2 = hVar.f6637r.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i12 = size2 - 1;
                        if (!bitSet.get(size2)) {
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.".toString());
                        } else if (i12 < 0) {
                            break;
                        } else {
                            size2 = i12;
                        }
                    }
                }
                for (z2.b next2 : getAutoMigrations(this.autoMigrationSpecs)) {
                    if (!hVar.f6623d.c(next2.startVersion, next2.endVersion)) {
                        hVar.f6623d.b(next2);
                    }
                }
                q0 q0Var = (q0) unwrapOpenHelper(q0.class, getOpenHelper());
                if (q0Var != null) {
                    q0Var.g(hVar);
                }
                d dVar = (d) unwrapOpenHelper(d.class, getOpenHelper());
                if (dVar != null) {
                    this.autoCloser = dVar.f6573b;
                    getInvalidationTracker().p(dVar.f6573b);
                }
                if (hVar.f6626g == d.WRITE_AHEAD_LOGGING) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                getOpenHelper().setWriteAheadLoggingEnabled(z10);
                this.mCallbacks = hVar.f6624e;
                this.internalQueryExecutor = hVar.f6627h;
                this.internalTransactionExecutor = new v0(hVar.f6628i);
                this.allowMainThreadQueries = hVar.f6625f;
                this.writeAheadLoggingEnabled = z10;
                if (hVar.f6629j != null) {
                    if (hVar.f6621b != null) {
                        getInvalidationTracker().q(hVar.f6620a, hVar.f6621b, hVar.f6629j);
                    } else {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                }
                Map<Class<?>, List<Class<?>>> requiredTypeConverters = getRequiredTypeConverters();
                BitSet bitSet2 = new BitSet();
                for (Map.Entry next3 : requiredTypeConverters.entrySet()) {
                    Class cls = (Class) next3.getKey();
                    Iterator it2 = ((List) next3.getValue()).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Class cls2 = (Class) it2.next();
                            int size3 = hVar.f6636q.size() - 1;
                            if (size3 >= 0) {
                                while (true) {
                                    int i13 = size3 - 1;
                                    if (cls2.isAssignableFrom(hVar.f6636q.get(size3).getClass())) {
                                        bitSet2.set(size3);
                                        break;
                                    } else if (i13 < 0) {
                                        break;
                                    } else {
                                        size3 = i13;
                                    }
                                }
                            }
                            size3 = -1;
                            if (size3 >= 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                this.typeConverters.put(cls2, hVar.f6636q.get(size3));
                            } else {
                                throw new IllegalArgumentException(("A required type converter (" + cls2 + ") for " + cls.getCanonicalName() + " is missing in the database configuration.").toString());
                            }
                        }
                    }
                }
                int size4 = hVar.f6636q.size() - 1;
                if (size4 >= 0) {
                    while (true) {
                        int i14 = size4 - 1;
                        if (!bitSet2.get(size4)) {
                            throw new IllegalArgumentException("Unexpected type converter " + hVar.f6636q.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                        } else if (i14 >= 0) {
                            size4 = i14;
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void internalInitInvalidationTracker(@NotNull j jVar) {
        getInvalidationTracker().j(jVar);
    }

    public final boolean isMainThread$room_runtime_release() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean isOpen() {
        Boolean bool;
        boolean isOpen;
        c cVar = this.autoCloser;
        if (cVar != null) {
            isOpen = cVar.l();
        } else {
            j jVar = this.mDatabase;
            if (jVar != null) {
                isOpen = jVar.isOpen();
            } else {
                bool = null;
                return Intrinsics.a(bool, Boolean.TRUE);
            }
        }
        bool = Boolean.valueOf(isOpen);
        return Intrinsics.a(bool, Boolean.TRUE);
    }

    public final boolean isOpenInternal() {
        j jVar = this.mDatabase;
        return jVar != null && jVar.isOpen();
    }

    @NotNull
    public final Cursor query(@NotNull m mVar) {
        return query$default(this, mVar, (CancellationSignal) null, 2, (Object) null);
    }

    @NotNull
    public Cursor query(@NotNull String str, Object[] objArr) {
        return getOpenHelper().getWritableDatabase().k(new c3.a(str, objArr));
    }

    public void runInTransaction(@NotNull Runnable runnable) {
        beginTransaction();
        try {
            runnable.run();
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    /* access modifiers changed from: protected */
    public final void setAutoMigrationSpecs(@NotNull Map<Class<? extends z2.a>, z2.a> map) {
        this.autoMigrationSpecs = map;
    }

    public void setTransactionSuccessful() {
        getOpenHelper().getWritableDatabase().H();
    }

    @NotNull
    public Cursor query(@NotNull m mVar, CancellationSignal cancellationSignal) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        if (cancellationSignal != null) {
            return getOpenHelper().getWritableDatabase().S0(mVar, cancellationSignal);
        }
        return getOpenHelper().getWritableDatabase().k(mVar);
    }

    public <V> V runInTransaction(@NotNull Callable<V> callable) {
        beginTransaction();
        try {
            V call = callable.call();
            setTransactionSuccessful();
            return call;
        } finally {
            endTransaction();
        }
    }
}
