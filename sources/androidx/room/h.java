package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.room.m0;
import c3.k;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import z2.a;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001BÏ\u0001\b\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u0005\u0012\u0006\u0010!\u001a\u00020\u001e\u0012\u0006\u0010%\u001a\u00020\"\u0012\u0006\u0010'\u001a\u00020\"\u0012\b\u0010+\u001a\u0004\u0018\u00010(\u0012\u0006\u0010-\u001a\u00020\u0005\u0012\u0006\u0010/\u001a\u00020\u0005\u0012\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u000100\u0012\b\u00105\u001a\u0004\u0018\u00010\n\u0012\b\u00109\u001a\u0004\u0018\u000106\u0012\u000e\u0010>\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010:\u0012\b\u0010G\u001a\u0004\u0018\u00010F\u0012\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016\u0012\f\u0010C\u001a\b\u0012\u0004\u0012\u00020A0\u0016¢\u0006\u0004\bH\u0010IJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016R\u0014\u0010\t\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\bR\u0016\u0010\r\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0006X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0006X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0006X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\"8\u0006X\u0004¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010+\u001a\u0004\u0018\u00010(8\u0006X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b,\u0010\u001cR\u0014\u0010/\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\b.\u0010\u001cR\u001c\u00103\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0006\n\u0004\b4\u0010\fR\u0016\u00109\u001a\u0004\u0018\u0001068\u0006X\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001c\u0010>\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010:8\u0006X\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00010\u00168\u0006X\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0019R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020A0\u00168\u0006X\u0004¢\u0006\u0006\n\u0004\bB\u0010\u0019R\u0014\u0010E\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0006\n\u0004\bD\u0010\u001c¨\u0006J"}, d2 = {"Landroidx/room/h;", "", "", "fromVersion", "toVersion", "", "a", "Landroid/content/Context;", "Landroid/content/Context;", "context", "", "b", "Ljava/lang/String;", "name", "Lc3/k$c;", "c", "Lc3/k$c;", "sqliteOpenHelperFactory", "Landroidx/room/m0$e;", "d", "Landroidx/room/m0$e;", "migrationContainer", "", "Landroidx/room/m0$b;", "e", "Ljava/util/List;", "callbacks", "f", "Z", "allowMainThreadQueries", "Landroidx/room/m0$d;", "g", "Landroidx/room/m0$d;", "journalMode", "Ljava/util/concurrent/Executor;", "h", "Ljava/util/concurrent/Executor;", "queryExecutor", "i", "transactionExecutor", "Landroid/content/Intent;", "j", "Landroid/content/Intent;", "multiInstanceInvalidationServiceIntent", "k", "requireMigration", "l", "allowDestructiveMigrationOnDowngrade", "", "m", "Ljava/util/Set;", "migrationNotRequiredFrom", "n", "copyFromAssetPath", "Ljava/io/File;", "o", "Ljava/io/File;", "copyFromFile", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "p", "Ljava/util/concurrent/Callable;", "copyFromInputStream", "q", "typeConverters", "Lz2/a;", "r", "autoMigrationSpecs", "s", "multiInstanceInvalidation", "Landroidx/room/m0$f;", "prepackagedDatabaseCallback", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lc3/k$c;Landroidx/room/m0$e;Ljava/util/List;ZLandroidx/room/m0$d;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Landroid/content/Intent;ZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Landroidx/room/m0$f;Ljava/util/List;Ljava/util/List;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public class h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Context f6620a;

    /* renamed from: b  reason: collision with root package name */
    public final String f6621b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final k.c f6622c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final m0.e f6623d;

    /* renamed from: e  reason: collision with root package name */
    public final List<m0.b> f6624e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f6625f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final m0.d f6626g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final Executor f6627h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final Executor f6628i;

    /* renamed from: j  reason: collision with root package name */
    public final Intent f6629j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f6630k;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f6631l;

    /* renamed from: m  reason: collision with root package name */
    private final Set<Integer> f6632m;

    /* renamed from: n  reason: collision with root package name */
    public final String f6633n;

    /* renamed from: o  reason: collision with root package name */
    public final File f6634o;

    /* renamed from: p  reason: collision with root package name */
    public final Callable<InputStream> f6635p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public final List<Object> f6636q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public final List<a> f6637r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f6638s;

    @SuppressLint({"LambdaLast"})
    public h(@NotNull Context context, String str, @NotNull k.c cVar, @NotNull m0.e eVar, List<? extends m0.b> list, boolean z10, @NotNull m0.d dVar, @NotNull Executor executor, @NotNull Executor executor2, Intent intent, boolean z11, boolean z12, Set<Integer> set, String str2, File file, Callable<InputStream> callable, m0.f fVar, @NotNull List<? extends Object> list2, @NotNull List<? extends a> list3) {
        Intent intent2 = intent;
        this.f6620a = context;
        this.f6621b = str;
        this.f6622c = cVar;
        this.f6623d = eVar;
        this.f6624e = list;
        this.f6625f = z10;
        this.f6626g = dVar;
        this.f6627h = executor;
        this.f6628i = executor2;
        this.f6629j = intent2;
        this.f6630k = z11;
        this.f6631l = z12;
        this.f6632m = set;
        this.f6633n = str2;
        this.f6634o = file;
        this.f6635p = callable;
        this.f6636q = list2;
        this.f6637r = list3;
        this.f6638s = intent2 != null;
    }

    public boolean a(int i10, int i11) {
        boolean z10;
        Set<Integer> set;
        if (i10 > i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        if ((!z10 || !this.f6631l) && this.f6630k && ((set = this.f6632m) == null || !set.contains(Integer.valueOf(i10)))) {
            return true;
        }
        return false;
    }
}
