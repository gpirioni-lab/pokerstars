package androidx.sqlite.db.framework;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import androidx.annotation.RequiresApi;
import c3.d;
import c3.j;
import c3.k;
import java.io.File;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 /2\u00020\u0001:\u0003\b\f0B7\b\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b-\u0010.J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017J\b\u0010\u0006\u001a\u00020\u0004H\u0016R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0014R\u001b\u0010#\u001a\u00020\u00198BX\u0002¢\u0006\f\u001a\u0004\b\u001f\u0010 *\u0004\b!\u0010\"R\u0016\u0010&\u001a\u0004\u0018\u00010\u000b8VX\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8VX\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020'8VX\u0004¢\u0006\u0006\u001a\u0004\b+\u0010)¨\u00061"}, d2 = {"Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper;", "Lc3/k;", "", "enabled", "", "setWriteAheadLoggingEnabled", "close", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "", "b", "Ljava/lang/String;", "name", "Lc3/k$a;", "c", "Lc3/k$a;", "callback", "d", "Z", "useNoBackupDirectory", "e", "allowDataLossOnRecovery", "Lsk/m;", "Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper;", "f", "Lsk/m;", "lazyDelegate", "g", "writeAheadLoggingEnabled", "u", "()Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper;", "getDelegate$delegate", "(Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper;)Ljava/lang/Object;", "delegate", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "Lc3/j;", "getWritableDatabase", "()Lc3/j;", "writableDatabase", "getReadableDatabase", "readableDatabase", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lc3/k$a;ZZ)V", "h", "OpenHelper", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1})
public final class FrameworkSQLiteOpenHelper implements k {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f6786h = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Context f6787a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final String f6788b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final k.a f6789c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final boolean f6790d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final boolean f6791e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final m<OpenHelper> f6792f = o.a(new c(this));
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f6793g;

    @Metadata(bv = {}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u0000 72\u00020\u0001:\u0003\u0018\b#B1\u0012\u0006\u0010\u001c\u001a\u00020\u0017\u0012\b\u00104\u001a\u0004\u0018\u000103\u0012\u0006\u0010!\u001a\u00020\u001d\u0012\u0006\u0010'\u001a\u00020\"\u0012\u0006\u0010+\u001a\u00020\u0002¢\u0006\u0004\b5\u00106J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0004H\u0016J \u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0004H\u0016J \u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0004H\u0016J\b\u0010\u0016\u001a\u00020\fH\u0016R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010!\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010'\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010+\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010(R\u0014\u00101\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010(¨\u00068"}, d2 = {"Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper;", "Landroid/database/sqlite/SQLiteOpenHelper;", "", "writable", "Landroid/database/sqlite/SQLiteDatabase;", "m", "g", "Lc3/j;", "b", "sqLiteDatabase", "Landroidx/sqlite/db/framework/c;", "d", "", "onCreate", "", "oldVersion", "newVersion", "onUpgrade", "db", "onConfigure", "onDowngrade", "onOpen", "close", "Landroid/content/Context;", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$b;", "Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$b;", "getDbRef", "()Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$b;", "dbRef", "Lc3/k$a;", "c", "Lc3/k$a;", "getCallback", "()Lc3/k$a;", "callback", "Z", "getAllowDataLossOnRecovery", "()Z", "allowDataLossOnRecovery", "e", "migrated", "Ld3/a;", "f", "Ld3/a;", "lock", "opened", "", "name", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$b;Lc3/k$a;Z)V", "h", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1})
    private static final class OpenHelper extends SQLiteOpenHelper {
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        public static final c f6794h = new c((DefaultConstructorMarker) null);
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Context f6795a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final b f6796b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final k.a f6797c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f6798d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f6799e;
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        private final d3.a f6800f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f6801g;

        @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\b\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0016X\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$a;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$b;", "a", "Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$b;", "()Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$b;", "callbackName", "", "b", "Ljava/lang/Throwable;", "getCause", "()Ljava/lang/Throwable;", "cause", "<init>", "(Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$b;Ljava/lang/Throwable;)V", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1})
        private static final class a extends RuntimeException {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final b f6802a;
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final Throwable f6803b;

            public a(@NotNull b bVar, @NotNull Throwable th2) {
                super(th2);
                this.f6802a = bVar;
                this.f6803b = th2;
            }

            @NotNull
            public final b a() {
                return this.f6802a;
            }

            @NotNull
            public Throwable getCause() {
                return this.f6803b;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$b;", "", "<init>", "(Ljava/lang/String;I)V", "ON_CONFIGURE", "ON_CREATE", "ON_UPGRADE", "ON_DOWNGRADE", "ON_OPEN", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1})
        public enum b {
            ON_CONFIGURE,
            ON_CREATE,
            ON_UPGRADE,
            ON_DOWNGRADE,
            ON_OPEN
        }

        @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$c;", "", "Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$b;", "refHolder", "Landroid/database/sqlite/SQLiteDatabase;", "sqLiteDatabase", "Landroidx/sqlite/db/framework/c;", "a", "<init>", "()V", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1})
        public static final class c {
            private c() {
            }

            public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final c a(@NotNull b bVar, @NotNull SQLiteDatabase sQLiteDatabase) {
                c a10 = bVar.a();
                if (a10 != null && a10.d(sQLiteDatabase)) {
                    return a10;
                }
                c cVar = new c(sQLiteDatabase);
                bVar.b(cVar);
                return cVar;
            }
        }

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class d {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f6804a;

            /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|3|4|5|6|7|8|9|10|11|13) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
            static {
                /*
                    androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$b[] r0 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.OpenHelper.b.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$b r1 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.OpenHelper.b.ON_CONFIGURE     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$b r1 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.OpenHelper.b.ON_CREATE     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$b r1 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.OpenHelper.b.ON_UPGRADE     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$b r1 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.OpenHelper.b.ON_DOWNGRADE     // Catch:{ NoSuchFieldError -> 0x002b }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                    r2 = 4
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
                L_0x002b:
                    androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$b r1 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.OpenHelper.b.ON_OPEN     // Catch:{ NoSuchFieldError -> 0x0034 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                    r2 = 5
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
                L_0x0034:
                    f6804a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.OpenHelper.d.<clinit>():void");
            }
        }

        public OpenHelper(@NotNull Context context, String str, @NotNull b bVar, @NotNull k.a aVar, boolean z10) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, aVar.f8503a, new d(aVar, bVar));
            this.f6795a = context;
            this.f6796b = bVar;
            this.f6797c = aVar;
            this.f6798d = z10;
            this.f6800f = new d3.a(str == null ? UUID.randomUUID().toString() : str, context.getCacheDir(), false);
        }

        /* access modifiers changed from: private */
        public static final void _init_$lambda$0(k.a aVar, b bVar, SQLiteDatabase sQLiteDatabase) {
            aVar.c(f6794h.a(bVar, sQLiteDatabase));
        }

        private final SQLiteDatabase g(boolean z10) {
            if (z10) {
                return super.getWritableDatabase();
            }
            return super.getReadableDatabase();
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(7:12|11|13|14|15|16|17) */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0042 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final android.database.sqlite.SQLiteDatabase m(boolean r5) {
            /*
                r4 = this;
                java.lang.String r0 = r4.getDatabaseName()
                boolean r1 = r4.f6801g
                if (r0 == 0) goto L_0x0035
                if (r1 != 0) goto L_0x0035
                android.content.Context r1 = r4.f6795a
                java.io.File r1 = r1.getDatabasePath(r0)
                java.io.File r1 = r1.getParentFile()
                if (r1 == 0) goto L_0x0035
                r1.mkdirs()
                boolean r2 = r1.isDirectory()
                if (r2 != 0) goto L_0x0035
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = "Invalid database parent file, not a directory: "
                r2.append(r3)
                r2.append(r1)
                java.lang.String r1 = r2.toString()
                java.lang.String r2 = "SupportSQLite"
                android.util.Log.w(r2, r1)
            L_0x0035:
                android.database.sqlite.SQLiteDatabase r5 = r4.g(r5)     // Catch:{ all -> 0x003a }
                return r5
            L_0x003a:
                super.close()
                r1 = 500(0x1f4, double:2.47E-321)
                java.lang.Thread.sleep(r1)     // Catch:{ InterruptedException -> 0x0042 }
            L_0x0042:
                android.database.sqlite.SQLiteDatabase r5 = r4.g(r5)     // Catch:{ all -> 0x0047 }
                return r5
            L_0x0047:
                r1 = move-exception
                super.close()
                boolean r2 = r1 instanceof androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.OpenHelper.a
                if (r2 == 0) goto L_0x0074
                androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$a r1 = (androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.OpenHelper.a) r1
                java.lang.Throwable r2 = r1.getCause()
                androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper$b r1 = r1.a()
                int[] r3 = androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.OpenHelper.d.f6804a
                int r1 = r1.ordinal()
                r1 = r3[r1]
                r3 = 1
                if (r1 == r3) goto L_0x0073
                r3 = 2
                if (r1 == r3) goto L_0x0073
                r3 = 3
                if (r1 == r3) goto L_0x0073
                r3 = 4
                if (r1 == r3) goto L_0x0073
                boolean r1 = r2 instanceof android.database.sqlite.SQLiteException
                if (r1 == 0) goto L_0x0072
                goto L_0x007e
            L_0x0072:
                throw r2
            L_0x0073:
                throw r2
            L_0x0074:
                boolean r2 = r1 instanceof android.database.sqlite.SQLiteException
                if (r2 == 0) goto L_0x008f
                if (r0 == 0) goto L_0x008e
                boolean r2 = r4.f6798d
                if (r2 == 0) goto L_0x008e
            L_0x007e:
                android.content.Context r1 = r4.f6795a
                r1.deleteDatabase(r0)
                android.database.sqlite.SQLiteDatabase r5 = r4.g(r5)     // Catch:{ a -> 0x0088 }
                return r5
            L_0x0088:
                r5 = move-exception
                java.lang.Throwable r5 = r5.getCause()
                throw r5
            L_0x008e:
                throw r1
            L_0x008f:
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.OpenHelper.m(boolean):android.database.sqlite.SQLiteDatabase");
        }

        @NotNull
        public final j b(boolean z10) {
            boolean z11;
            try {
                d3.a aVar = this.f6800f;
                if (this.f6801g || getDatabaseName() == null) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                aVar.b(z11);
                this.f6799e = false;
                SQLiteDatabase m10 = m(z10);
                if (this.f6799e) {
                    close();
                    return b(z10);
                }
                c d10 = d(m10);
                this.f6800f.d();
                return d10;
            } finally {
                this.f6800f.d();
            }
        }

        public void close() {
            try {
                d3.a.c(this.f6800f, false, 1, (Object) null);
                super.close();
                this.f6796b.b((c) null);
                this.f6801g = false;
            } finally {
                this.f6800f.d();
            }
        }

        @NotNull
        public final c d(@NotNull SQLiteDatabase sQLiteDatabase) {
            return f6794h.a(this.f6796b, sQLiteDatabase);
        }

        public void onConfigure(@NotNull SQLiteDatabase sQLiteDatabase) {
            if (!this.f6799e && this.f6797c.f8503a != sQLiteDatabase.getVersion()) {
                sQLiteDatabase.setMaxSqlCacheSize(1);
            }
            try {
                this.f6797c.b(d(sQLiteDatabase));
            } catch (Throwable th2) {
                throw new a(b.ON_CONFIGURE, th2);
            }
        }

        public void onCreate(@NotNull SQLiteDatabase sQLiteDatabase) {
            try {
                this.f6797c.d(d(sQLiteDatabase));
            } catch (Throwable th2) {
                throw new a(b.ON_CREATE, th2);
            }
        }

        public void onDowngrade(@NotNull SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            this.f6799e = true;
            try {
                this.f6797c.e(d(sQLiteDatabase), i10, i11);
            } catch (Throwable th2) {
                throw new a(b.ON_DOWNGRADE, th2);
            }
        }

        public void onOpen(@NotNull SQLiteDatabase sQLiteDatabase) {
            if (!this.f6799e) {
                try {
                    this.f6797c.f(d(sQLiteDatabase));
                } catch (Throwable th2) {
                    throw new a(b.ON_OPEN, th2);
                }
            }
            this.f6801g = true;
        }

        public void onUpgrade(@NotNull SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            this.f6799e = true;
            try {
                this.f6797c.g(d(sQLiteDatabase), i10, i11);
            } catch (Throwable th2) {
                throw new a(b.ON_UPGRADE, th2);
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\u0007R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$b;", "", "Landroidx/sqlite/db/framework/c;", "a", "Landroidx/sqlite/db/framework/c;", "()Landroidx/sqlite/db/framework/c;", "b", "(Landroidx/sqlite/db/framework/c;)V", "db", "<init>", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1})
    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        private c f6805a;

        public b(c cVar) {
            this.f6805a = cVar;
        }

        public final c a() {
            return this.f6805a;
        }

        public final void b(c cVar) {
            this.f6805a = cVar;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper;", "b", "()Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper;"}, k = 3, mv = {1, 7, 1})
    static final class c extends t implements Function0<OpenHelper> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ FrameworkSQLiteOpenHelper f6806l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper) {
            super(0);
            this.f6806l = frameworkSQLiteOpenHelper;
        }

        @NotNull
        /* renamed from: b */
        public final OpenHelper invoke() {
            OpenHelper openHelper;
            if (Build.VERSION.SDK_INT < 23 || this.f6806l.f6788b == null || !this.f6806l.f6790d) {
                openHelper = new OpenHelper(this.f6806l.f6787a, this.f6806l.f6788b, new b((c) null), this.f6806l.f6789c, this.f6806l.f6791e);
            } else {
                openHelper = new OpenHelper(this.f6806l.f6787a, new File(d.a(this.f6806l.f6787a), this.f6806l.f6788b).getAbsolutePath(), new b((c) null), this.f6806l.f6789c, this.f6806l.f6791e);
            }
            c3.b.f(openHelper, this.f6806l.f6793g);
            return openHelper;
        }
    }

    public FrameworkSQLiteOpenHelper(@NotNull Context context, String str, @NotNull k.a aVar, boolean z10, boolean z11) {
        this.f6787a = context;
        this.f6788b = str;
        this.f6789c = aVar;
        this.f6790d = z10;
        this.f6791e = z11;
    }

    private final OpenHelper u() {
        return this.f6792f.getValue();
    }

    public void close() {
        if (this.f6792f.isInitialized()) {
            u().close();
        }
    }

    public String getDatabaseName() {
        return this.f6788b;
    }

    @NotNull
    public j getReadableDatabase() {
        return u().b(false);
    }

    @NotNull
    public j getWritableDatabase() {
        return u().b(true);
    }

    @RequiresApi
    public void setWriteAheadLoggingEnabled(boolean z10) {
        if (this.f6792f.isInitialized()) {
            c3.b.f(u(), z10);
        }
        this.f6793g = z10;
    }
}
