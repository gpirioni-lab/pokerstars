package androidx.room;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.database.SQLException;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import c3.f;
import c3.i;
import c3.j;
import c3.k;
import c3.m;
import c3.n;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\b\r\u0011B\u0017\u0012\u0006\u0010\u000b\u001a\u00020\u0001\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0001J\b\u0010\u0007\u001a\u00020\u0005H\u0016R\u001a\u0010\u000b\u001a\u00020\u00018\u0016X\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0000X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0016X\u0005¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188WX\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00188WX\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001a¨\u0006 "}, d2 = {"Landroidx/room/d;", "Lc3/k;", "Landroidx/room/i;", "", "enabled", "", "setWriteAheadLoggingEnabled", "close", "a", "Lc3/k;", "()Lc3/k;", "delegate", "Landroidx/room/c;", "b", "Landroidx/room/c;", "autoCloser", "Landroidx/room/d$a;", "c", "Landroidx/room/d$a;", "autoClosingDb", "", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "Lc3/j;", "getWritableDatabase", "()Lc3/j;", "writableDatabase", "getReadableDatabase", "readableDatabase", "<init>", "(Lc3/k;Landroidx/room/c;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class d implements k, i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final k f6572a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final c f6573b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f6574c;

    @Metadata(bv = {}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010(\u001a\u00020&¢\u0006\u0004\b5\u00106J\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0002H\u0016J\b\u0010\u000b\u001a\u00020\u0002H\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0011H\u0016J\u001a\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0017JE\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u001e\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J)\u0010#\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\"\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d0\u001cH\u0016¢\u0006\u0004\b#\u0010$J\b\u0010%\u001a\u00020\u0002H\u0016R\u0014\u0010(\u001a\u00020&8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010)\u001a\u00020\f8VX\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0016\u0010-\u001a\u0004\u0018\u00010\u00048VX\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\f8WX\u0004¢\u0006\u0006\u001a\u0004\b.\u0010*R(\u00104\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000401\u0018\u0001008VX\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00067"}, d2 = {"Landroidx/room/d$a;", "Lc3/j;", "", "a", "", "sql", "Lc3/n;", "p0", "l", "J", "Q", "H", "", "K0", "query", "Landroid/database/Cursor;", "B0", "Lc3/m;", "k", "Landroid/os/CancellationSignal;", "cancellationSignal", "S0", "table", "", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "whereClause", "", "", "whereArgs", "x0", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "q", "bindArgs", "I", "(Ljava/lang/String;[Ljava/lang/Object;)V", "close", "Landroidx/room/c;", "Landroidx/room/c;", "autoCloser", "isOpen", "()Z", "getPath", "()Ljava/lang/String;", "path", "P0", "isWriteAheadLoggingEnabled", "", "Landroid/util/Pair;", "n", "()Ljava/util/List;", "attachedDbs", "<init>", "(Landroidx/room/c;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements j {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final c f6575a;

        @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0005\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lc3/j;", "obj", "", "Landroid/util/Pair;", "", "a", "(Lc3/j;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
        /* renamed from: androidx.room.d$a$a  reason: collision with other inner class name */
        static final class C0096a extends t implements Function1<j, List<? extends Pair<String, String>>> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0096a f6576l = new C0096a();

            C0096a() {
                super(1);
            }

            /* renamed from: a */
            public final List<Pair<String, String>> invoke(@NotNull j jVar) {
                return jVar.n();
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc3/j;", "db", "", "a", "(Lc3/j;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1})
        static final class b extends t implements Function1<j, Object> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ String f6577l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(String str) {
                super(1);
                this.f6577l = str;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull j jVar) {
                jVar.q(this.f6577l);
                return null;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc3/j;", "db", "", "a", "(Lc3/j;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1})
        static final class c extends t implements Function1<j, Object> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ String f6578l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ Object[] f6579m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(String str, Object[] objArr) {
                super(1);
                this.f6578l = str;
                this.f6579m = objArr;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull j jVar) {
                jVar.I(this.f6578l, this.f6579m);
                return null;
            }
        }

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* renamed from: androidx.room.d$a$d  reason: collision with other inner class name */
        /* synthetic */ class C0097d extends p implements Function1<j, Boolean> {

            /* renamed from: a  reason: collision with root package name */
            public static final C0097d f6580a = new C0097d();

            C0097d() {
                super(1, j.class, "inTransaction", "inTransaction()Z", 0);
            }

            @NotNull
            /* renamed from: j */
            public final Boolean invoke(@NotNull j jVar) {
                return Boolean.valueOf(jVar.K0());
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc3/j;", "db", "", "a", "(Lc3/j;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
        static final class e extends t implements Function1<j, Boolean> {

            /* renamed from: l  reason: collision with root package name */
            public static final e f6581l = new e();

            e() {
                super(1);
            }

            @NotNull
            /* renamed from: a */
            public final Boolean invoke(@NotNull j jVar) {
                return Boolean.valueOf(jVar.P0());
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc3/j;", "obj", "", "a", "(Lc3/j;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
        static final class f extends t implements Function1<j, String> {

            /* renamed from: l  reason: collision with root package name */
            public static final f f6582l = new f();

            f() {
                super(1);
            }

            /* renamed from: a */
            public final String invoke(@NotNull j jVar) {
                return jVar.getPath();
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc3/j;", "it", "", "a", "(Lc3/j;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1})
        static final class g extends t implements Function1<j, Object> {

            /* renamed from: l  reason: collision with root package name */
            public static final g f6583l = new g();

            g() {
                super(1);
            }

            /* renamed from: a */
            public final Object invoke(@NotNull j jVar) {
                return null;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc3/j;", "db", "", "a", "(Lc3/j;)Ljava/lang/Integer;"}, k = 3, mv = {1, 7, 1})
        static final class h extends t implements Function1<j, Integer> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ String f6584l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ int f6585m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ ContentValues f6586n;

            /* renamed from: o  reason: collision with root package name */
            final /* synthetic */ String f6587o;

            /* renamed from: p  reason: collision with root package name */
            final /* synthetic */ Object[] f6588p;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            h(String str, int i10, ContentValues contentValues, String str2, Object[] objArr) {
                super(1);
                this.f6584l = str;
                this.f6585m = i10;
                this.f6586n = contentValues;
                this.f6587o = str2;
                this.f6588p = objArr;
            }

            @NotNull
            /* renamed from: a */
            public final Integer invoke(@NotNull j jVar) {
                return Integer.valueOf(jVar.x0(this.f6584l, this.f6585m, this.f6586n, this.f6587o, this.f6588p));
            }
        }

        public a(@NotNull c cVar) {
            this.f6575a = cVar;
        }

        @NotNull
        public Cursor B0(@NotNull String str) {
            try {
                return new c(this.f6575a.j().B0(str), this.f6575a);
            } catch (Throwable th2) {
                this.f6575a.e();
                throw th2;
            }
        }

        public void H() {
            Unit unit;
            j h10 = this.f6575a.h();
            if (h10 != null) {
                h10.H();
                unit = Unit.f39065a;
            } else {
                unit = null;
            }
            if (unit == null) {
                throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null".toString());
            }
        }

        public void I(@NotNull String str, @NotNull Object[] objArr) throws SQLException {
            this.f6575a.g(new c(str, objArr));
        }

        public void J() {
            try {
                this.f6575a.j().J();
            } catch (Throwable th2) {
                this.f6575a.e();
                throw th2;
            }
        }

        public boolean K0() {
            if (this.f6575a.h() == null) {
                return false;
            }
            return ((Boolean) this.f6575a.g(C0097d.f6580a)).booleanValue();
        }

        @RequiresApi
        public boolean P0() {
            return ((Boolean) this.f6575a.g(e.f6581l)).booleanValue();
        }

        public void Q() {
            if (this.f6575a.h() != null) {
                try {
                    this.f6575a.h().Q();
                } finally {
                    this.f6575a.e();
                }
            } else {
                throw new IllegalStateException("End transaction called but delegateDb is null".toString());
            }
        }

        @RequiresApi
        @NotNull
        public Cursor S0(@NotNull m mVar, CancellationSignal cancellationSignal) {
            try {
                return new c(this.f6575a.j().S0(mVar, cancellationSignal), this.f6575a);
            } catch (Throwable th2) {
                this.f6575a.e();
                throw th2;
            }
        }

        public final void a() {
            this.f6575a.g(g.f6583l);
        }

        public void close() throws IOException {
            this.f6575a.d();
        }

        public String getPath() {
            return (String) this.f6575a.g(f.f6582l);
        }

        public boolean isOpen() {
            j h10 = this.f6575a.h();
            if (h10 == null) {
                return false;
            }
            return h10.isOpen();
        }

        @NotNull
        public Cursor k(@NotNull m mVar) {
            try {
                return new c(this.f6575a.j().k(mVar), this.f6575a);
            } catch (Throwable th2) {
                this.f6575a.e();
                throw th2;
            }
        }

        public void l() {
            try {
                this.f6575a.j().l();
            } catch (Throwable th2) {
                this.f6575a.e();
                throw th2;
            }
        }

        public List<Pair<String, String>> n() {
            return (List) this.f6575a.g(C0096a.f6576l);
        }

        @NotNull
        public n p0(@NotNull String str) {
            return new b(str, this.f6575a);
        }

        public void q(@NotNull String str) throws SQLException {
            this.f6575a.g(new b(str));
        }

        public int x0(@NotNull String str, int i10, @NotNull ContentValues contentValues, String str2, Object[] objArr) {
            return ((Number) this.f6575a.g(new h(str, i10, contentValues, str2, objArr))).intValue();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u0018\u0012\u0006\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b(\u0010)J)\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0001H\u0002J\u001a\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u0018\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0011H\u0016J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0016H\u0016J\u0018\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0018H\u0016J\u0018\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u001aH\u0016R\u0014\u0010\u001e\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R(\u0010'\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\f0#j\n\u0012\u0006\u0012\u0004\u0018\u00010\f`$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006*"}, d2 = {"Landroidx/room/d$b;", "Lc3/n;", "T", "Lkotlin/Function1;", "block", "g", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "supportSQLiteStatement", "", "d", "", "bindIndex", "", "value", "m", "close", "v", "", "l0", "index", "H0", "w0", "", "x", "", "o0", "", "y0", "a", "Ljava/lang/String;", "sql", "Landroidx/room/c;", "b", "Landroidx/room/c;", "autoCloser", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "binds", "<init>", "(Ljava/lang/String;Landroidx/room/c;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    private static final class b implements n {
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final String f6589a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final c f6590b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final ArrayList<Object> f6591c = new ArrayList<>();

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc3/n;", "obj", "", "a", "(Lc3/n;)Ljava/lang/Long;"}, k = 3, mv = {1, 7, 1})
        static final class a extends t implements Function1<n, Long> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f6592l = new a();

            a() {
                super(1);
            }

            @NotNull
            /* renamed from: a */
            public final Long invoke(@NotNull n nVar) {
                return Long.valueOf(nVar.l0());
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lc3/j;", "db", "a", "(Lc3/j;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1})
        /* renamed from: androidx.room.d$b$b  reason: collision with other inner class name */
        static final class C0098b extends t implements Function1<j, T> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ b f6593l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ Function1<n, T> f6594m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0098b(b bVar, Function1<? super n, ? extends T> function1) {
                super(1);
                this.f6593l = bVar;
                this.f6594m = function1;
            }

            /* renamed from: a */
            public final T invoke(@NotNull j jVar) {
                n p02 = jVar.p0(this.f6593l.f6589a);
                this.f6593l.d(p02);
                return this.f6594m.invoke(p02);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lc3/n;", "obj", "", "a", "(Lc3/n;)Ljava/lang/Integer;"}, k = 3, mv = {1, 7, 1})
        static final class c extends t implements Function1<n, Integer> {

            /* renamed from: l  reason: collision with root package name */
            public static final c f6595l = new c();

            c() {
                super(1);
            }

            @NotNull
            /* renamed from: a */
            public final Integer invoke(@NotNull n nVar) {
                return Integer.valueOf(nVar.v());
            }
        }

        public b(@NotNull String str, @NotNull c cVar) {
            this.f6589a = str;
            this.f6590b = cVar;
        }

        /* access modifiers changed from: private */
        public final void d(n nVar) {
            Iterator<T> it = this.f6591c.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                it.next();
                int i11 = i10 + 1;
                if (i10 < 0) {
                    r.t();
                }
                Object obj = this.f6591c.get(i10);
                if (obj == null) {
                    nVar.H0(i11);
                } else if (obj instanceof Long) {
                    nVar.w0(i11, ((Number) obj).longValue());
                } else if (obj instanceof Double) {
                    nVar.x(i11, ((Number) obj).doubleValue());
                } else if (obj instanceof String) {
                    nVar.o0(i11, (String) obj);
                } else if (obj instanceof byte[]) {
                    nVar.y0(i11, (byte[]) obj);
                }
                i10 = i11;
            }
        }

        private final <T> T g(Function1<? super n, ? extends T> function1) {
            return this.f6590b.g(new C0098b(this, function1));
        }

        private final void m(int i10, Object obj) {
            int size;
            int i11 = i10 - 1;
            if (i11 >= this.f6591c.size() && (size = this.f6591c.size()) <= i11) {
                while (true) {
                    this.f6591c.add((Object) null);
                    if (size == i11) {
                        break;
                    }
                    size++;
                }
            }
            this.f6591c.set(i11, obj);
        }

        public void H0(int i10) {
            m(i10, (Object) null);
        }

        public void close() throws IOException {
        }

        public long l0() {
            return ((Number) g(a.f6592l)).longValue();
        }

        public void o0(int i10, @NotNull String str) {
            m(i10, str);
        }

        public int v() {
            return ((Number) g(c.f6595l)).intValue();
        }

        public void w0(int i10, long j10) {
            m(i10, Long.valueOf(j10));
        }

        public void x(int i10, double d10) {
            m(i10, Double.valueOf(d10));
        }

        public void y0(int i10, @NotNull byte[] bArr) {
            m(i10, bArr);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010G\u001a\u00020\u0001\u0012\u0006\u0010K\u001a\u00020H¢\u0006\u0004\bL\u0010MJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0001J\t\u0010\t\u001a\u00020\u0007H\u0001J\u0019\u0010\u000b\u001a\n \u0005*\u0004\u0018\u00010\n0\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\t\u0010\f\u001a\u00020\u0002H\u0001J\u0019\u0010\u000e\u001a\u00020\u00022\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\r0\rH\u0001J\u0019\u0010\u000f\u001a\u00020\u00022\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\r0\rH\u0001J\u0019\u0010\u0010\u001a\n \u0005*\u0004\u0018\u00010\r0\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J6\u0010\u0012\u001a(\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\r0\r \u0005*\u0014\u0012\u000e\b\u0001\u0012\n \u0005*\u0004\u0018\u00010\r0\r\u0018\u00010\u00110\u0011H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0014\u001a\u00020\u0002H\u0001J\u0011\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\u0011\u0010\u0018\u001a\n \u0005*\u0004\u0018\u00010\u00170\u0017H\u0001J\u0011\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\u0011\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\u0011\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\t\u0010\u001e\u001a\u00020\u0002H\u0001J\u0011\u0010 \u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\u0019\u0010!\u001a\n \u0005*\u0004\u0018\u00010\r0\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\u0011\u0010\"\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\t\u0010$\u001a\u00020#H\u0001J\t\u0010%\u001a\u00020#H\u0001J\t\u0010&\u001a\u00020#H\u0001J\t\u0010'\u001a\u00020#H\u0001J\t\u0010(\u001a\u00020#H\u0001J\t\u0010)\u001a\u00020#H\u0001J\u0011\u0010*\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\u0011\u0010+\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\t\u0010,\u001a\u00020#H\u0001J\t\u0010-\u001a\u00020#H\u0001J\t\u0010.\u001a\u00020#H\u0001J\u0011\u0010/\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\t\u00100\u001a\u00020#H\u0001J\u0019\u00102\u001a\u00020\u00072\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010101H\u0001J\u0019\u00104\u001a\u00020\u00072\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010303H\u0001J\t\u00105\u001a\u00020#H\u0001J!\u00106\u001a\n \u0005*\u0004\u0018\u00010\u00170\u00172\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00170\u0017H\u0001J)\u00109\u001a\u00020\u00072\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u000107072\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010808H\u0001J\u0019\u0010:\u001a\u00020\u00072\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010101H\u0001J\u0019\u0010;\u001a\u00020\u00072\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010303H\u0001J\b\u0010<\u001a\u00020\u0007H\u0016J\u001e\u0010@\u001a\u00020\u00072\u0006\u0010=\u001a\u0002072\f\u0010?\u001a\b\u0012\u0004\u0012\u0002080>H\u0017J\b\u0010A\u001a\u000208H\u0017J\u000e\u0010B\u001a\b\u0012\u0004\u0012\u0002080>H\u0017J\u0010\u0010D\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u0017H\u0017R\u0014\u0010G\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006N"}, d2 = {"Landroidx/room/d$c;", "Landroid/database/Cursor;", "", "p0", "Landroid/database/CharArrayBuffer;", "kotlin.jvm.PlatformType", "p1", "", "copyStringToBuffer", "deactivate", "", "getBlob", "getColumnCount", "", "getColumnIndex", "getColumnIndexOrThrow", "getColumnName", "", "getColumnNames", "()[Ljava/lang/String;", "getCount", "", "getDouble", "Landroid/os/Bundle;", "getExtras", "", "getFloat", "getInt", "", "getLong", "getPosition", "", "getShort", "getString", "getType", "", "getWantsAllOnMoveCalls", "isAfterLast", "isBeforeFirst", "isClosed", "isFirst", "isLast", "isNull", "move", "moveToFirst", "moveToLast", "moveToNext", "moveToPosition", "moveToPrevious", "Landroid/database/ContentObserver;", "registerContentObserver", "Landroid/database/DataSetObserver;", "registerDataSetObserver", "requery", "respond", "Landroid/content/ContentResolver;", "Landroid/net/Uri;", "setNotificationUri", "unregisterContentObserver", "unregisterDataSetObserver", "close", "cr", "", "uris", "setNotificationUris", "getNotificationUri", "getNotificationUris", "extras", "setExtras", "a", "Landroid/database/Cursor;", "delegate", "Landroidx/room/c;", "b", "Landroidx/room/c;", "autoCloser", "<init>", "(Landroid/database/Cursor;Landroidx/room/c;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    private static final class c implements Cursor {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Cursor f6596a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final c f6597b;

        public c(@NotNull Cursor cursor, @NotNull c cVar) {
            this.f6596a = cursor;
            this.f6597b = cVar;
        }

        public void close() {
            this.f6596a.close();
            this.f6597b.e();
        }

        public void copyStringToBuffer(int i10, CharArrayBuffer charArrayBuffer) {
            this.f6596a.copyStringToBuffer(i10, charArrayBuffer);
        }

        public void deactivate() {
            this.f6596a.deactivate();
        }

        public byte[] getBlob(int i10) {
            return this.f6596a.getBlob(i10);
        }

        public int getColumnCount() {
            return this.f6596a.getColumnCount();
        }

        public int getColumnIndex(String str) {
            return this.f6596a.getColumnIndex(str);
        }

        public int getColumnIndexOrThrow(String str) {
            return this.f6596a.getColumnIndexOrThrow(str);
        }

        public String getColumnName(int i10) {
            return this.f6596a.getColumnName(i10);
        }

        public String[] getColumnNames() {
            return this.f6596a.getColumnNames();
        }

        public int getCount() {
            return this.f6596a.getCount();
        }

        public double getDouble(int i10) {
            return this.f6596a.getDouble(i10);
        }

        public Bundle getExtras() {
            return this.f6596a.getExtras();
        }

        public float getFloat(int i10) {
            return this.f6596a.getFloat(i10);
        }

        public int getInt(int i10) {
            return this.f6596a.getInt(i10);
        }

        public long getLong(int i10) {
            return this.f6596a.getLong(i10);
        }

        @RequiresApi
        @NotNull
        public Uri getNotificationUri() {
            return c3.c.a(this.f6596a);
        }

        @RequiresApi
        @NotNull
        public List<Uri> getNotificationUris() {
            return i.a(this.f6596a);
        }

        public int getPosition() {
            return this.f6596a.getPosition();
        }

        public short getShort(int i10) {
            return this.f6596a.getShort(i10);
        }

        public String getString(int i10) {
            return this.f6596a.getString(i10);
        }

        public int getType(int i10) {
            return this.f6596a.getType(i10);
        }

        public boolean getWantsAllOnMoveCalls() {
            return this.f6596a.getWantsAllOnMoveCalls();
        }

        public boolean isAfterLast() {
            return this.f6596a.isAfterLast();
        }

        public boolean isBeforeFirst() {
            return this.f6596a.isBeforeFirst();
        }

        public boolean isClosed() {
            return this.f6596a.isClosed();
        }

        public boolean isFirst() {
            return this.f6596a.isFirst();
        }

        public boolean isLast() {
            return this.f6596a.isLast();
        }

        public boolean isNull(int i10) {
            return this.f6596a.isNull(i10);
        }

        public boolean move(int i10) {
            return this.f6596a.move(i10);
        }

        public boolean moveToFirst() {
            return this.f6596a.moveToFirst();
        }

        public boolean moveToLast() {
            return this.f6596a.moveToLast();
        }

        public boolean moveToNext() {
            return this.f6596a.moveToNext();
        }

        public boolean moveToPosition(int i10) {
            return this.f6596a.moveToPosition(i10);
        }

        public boolean moveToPrevious() {
            return this.f6596a.moveToPrevious();
        }

        public void registerContentObserver(ContentObserver contentObserver) {
            this.f6596a.registerContentObserver(contentObserver);
        }

        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.f6596a.registerDataSetObserver(dataSetObserver);
        }

        public boolean requery() {
            return this.f6596a.requery();
        }

        public Bundle respond(Bundle bundle) {
            return this.f6596a.respond(bundle);
        }

        @RequiresApi
        public void setExtras(@NotNull Bundle bundle) {
            f.a(this.f6596a, bundle);
        }

        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.f6596a.setNotificationUri(contentResolver, uri);
        }

        @RequiresApi
        public void setNotificationUris(@NotNull ContentResolver contentResolver, @NotNull List<? extends Uri> list) {
            i.b(this.f6596a, contentResolver, list);
        }

        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.f6596a.unregisterContentObserver(contentObserver);
        }

        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.f6596a.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public d(@NotNull k kVar, @NotNull c cVar) {
        this.f6572a = kVar;
        this.f6573b = cVar;
        cVar.k(a());
        this.f6574c = new a(cVar);
    }

    @NotNull
    public k a() {
        return this.f6572a;
    }

    public void close() {
        this.f6574c.close();
    }

    public String getDatabaseName() {
        return this.f6572a.getDatabaseName();
    }

    @RequiresApi
    @NotNull
    public j getReadableDatabase() {
        this.f6574c.a();
        return this.f6574c;
    }

    @RequiresApi
    @NotNull
    public j getWritableDatabase() {
        this.f6574c.a();
        return this.f6574c;
    }

    @RequiresApi
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f6572a.setWriteAheadLoggingEnabled(z10);
    }
}
