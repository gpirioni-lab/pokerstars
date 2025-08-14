package c3;

import android.content.Context;
import android.util.Log;
import androidx.annotation.RequiresApi;
import java.io.Closeable;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'J\b\u0010\u0006\u001a\u00020\u0004H&R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Lc3/k;", "Ljava/io/Closeable;", "", "enabled", "", "setWriteAheadLoggingEnabled", "close", "", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "Lc3/j;", "getWritableDatabase", "()Lc3/j;", "writableDatabase", "getReadableDatabase", "readableDatabase", "a", "b", "c", "sqlite_release"}, k = 1, mv = {1, 7, 1})
public interface k extends Closeable {

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\b&\u0018\u0000 \b2\u00020\u0001:\u0001\u0005B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&J \u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH&J \u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0014\u0010\u0012\u001a\u00020\n8\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lc3/k$a;", "", "", "fileName", "", "a", "Lc3/j;", "db", "b", "d", "", "oldVersion", "newVersion", "g", "e", "f", "c", "I", "version", "<init>", "(I)V", "sqlite_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class a {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final C0124a f8502b = new C0124a((DefaultConstructorMarker) null);

        /* renamed from: a  reason: collision with root package name */
        public final int f8503a;

        @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lc3/k$a$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "sqlite_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: c3.k$a$a  reason: collision with other inner class name */
        public static final class C0124a {
            private C0124a() {
            }

            public /* synthetic */ C0124a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public a(int i10) {
            this.f8503a = i10;
        }

        private final void a(String str) {
            int i10;
            boolean z10;
            boolean z11 = true;
            if (!r.B(str, ":memory:", true)) {
                int length = str.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length) {
                    if (!z12) {
                        i10 = i11;
                    } else {
                        i10 = length;
                    }
                    if (Intrinsics.b(str.charAt(i10), 32) <= 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z12) {
                        if (!z10) {
                            z12 = true;
                        } else {
                            i11++;
                        }
                    } else if (!z10) {
                        break;
                    } else {
                        length--;
                    }
                }
                if (str.subSequence(i11, length + 1).toString().length() != 0) {
                    z11 = false;
                }
                if (!z11) {
                    Log.w("SupportSQLite", "deleting the database file: " + str);
                    try {
                        b.c(new File(str));
                    } catch (Exception e10) {
                        Log.w("SupportSQLite", "delete failed: ", e10);
                    }
                }
            }
        }

        public void b(@NotNull j jVar) {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0037, code lost:
            if (r0 != null) goto L_0x0039;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0039, code lost:
            r3 = r0.iterator();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0041, code lost:
            if (r3.hasNext() != false) goto L_0x0043;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0043, code lost:
            a((java.lang.String) ((android.util.Pair) r3.next()).second);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x0051, code lost:
            r3 = r3.getPath();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0055, code lost:
            if (r3 != null) goto L_0x0057;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0057, code lost:
            a(r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x005a, code lost:
            throw r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0031, code lost:
            r1 = move-exception;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x005e  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x0076  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0031 A[ExcHandler: all (r1v3 'th' java.lang.Throwable A[CUSTOM_DECLARE]), PHI: r0 
          PHI: (r0v10 java.util.List<android.util.Pair<java.lang.String, java.lang.String>>) = (r0v3 java.util.List<android.util.Pair<java.lang.String, java.lang.String>>), (r0v4 java.util.List<android.util.Pair<java.lang.String, java.lang.String>>), (r0v4 java.util.List<android.util.Pair<java.lang.String, java.lang.String>>) binds: [B:6:0x002c, B:9:0x0033, B:10:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:6:0x002c] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void c(@org.jetbrains.annotations.NotNull c3.j r3) {
            /*
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Corruption reported by sqlite on database: "
                r0.append(r1)
                r0.append(r3)
                java.lang.String r1 = ".path"
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "SupportSQLite"
                android.util.Log.e(r1, r0)
                boolean r0 = r3.isOpen()
                if (r0 != 0) goto L_0x002b
                java.lang.String r3 = r3.getPath()
                if (r3 == 0) goto L_0x002a
                r2.a(r3)
            L_0x002a:
                return
            L_0x002b:
                r0 = 0
                java.util.List r0 = r3.n()     // Catch:{ SQLiteException -> 0x0033, all -> 0x0031 }
                goto L_0x0033
            L_0x0031:
                r1 = move-exception
                goto L_0x0037
            L_0x0033:
                r3.close()     // Catch:{ IOException -> 0x005b, all -> 0x0031 }
                goto L_0x005c
            L_0x0037:
                if (r0 == 0) goto L_0x0051
                java.util.Iterator r3 = r0.iterator()
            L_0x003d:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L_0x005a
                java.lang.Object r0 = r3.next()
                android.util.Pair r0 = (android.util.Pair) r0
                java.lang.Object r0 = r0.second
                java.lang.String r0 = (java.lang.String) r0
                r2.a(r0)
                goto L_0x003d
            L_0x0051:
                java.lang.String r3 = r3.getPath()
                if (r3 == 0) goto L_0x005a
                r2.a(r3)
            L_0x005a:
                throw r1
            L_0x005b:
            L_0x005c:
                if (r0 == 0) goto L_0x0076
                java.util.Iterator r3 = r0.iterator()
            L_0x0062:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L_0x007f
                java.lang.Object r0 = r3.next()
                android.util.Pair r0 = (android.util.Pair) r0
                java.lang.Object r0 = r0.second
                java.lang.String r0 = (java.lang.String) r0
                r2.a(r0)
                goto L_0x0062
            L_0x0076:
                java.lang.String r3 = r3.getPath()
                if (r3 == 0) goto L_0x007f
                r2.a(r3)
            L_0x007f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: c3.k.a.c(c3.j):void");
        }

        public abstract void d(@NotNull j jVar);

        public abstract void e(@NotNull j jVar, int i10, int i11);

        public void f(@NotNull j jVar) {
        }

        public abstract void g(@NotNull j jVar, int i10, int i11);
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \u00162\u00020\u0001:\u0002\u0003\u0007B5\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0006X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0006X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0017"}, d2 = {"Lc3/k$b;", "", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "", "b", "Ljava/lang/String;", "name", "Lc3/k$a;", "c", "Lc3/k$a;", "callback", "", "d", "Z", "useNoBackupDirectory", "e", "allowDataLossOnRecovery", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lc3/k$a;ZZ)V", "f", "sqlite_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        public static final C0125b f8504f = new C0125b((DefaultConstructorMarker) null);
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final Context f8505a;

        /* renamed from: b  reason: collision with root package name */
        public final String f8506b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public final a f8507c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f8508d;

        /* renamed from: e  reason: collision with root package name */
        public final boolean f8509e;

        @Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\nH\u0016R\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0014¨\u0006\u0017"}, d2 = {"Lc3/k$b$a;", "", "Lc3/k$b;", "b", "", "name", "d", "Lc3/k$a;", "callback", "c", "", "useNoBackupDirectory", "e", "allowDataLossOnRecovery", "a", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Ljava/lang/String;", "Lc3/k$a;", "Z", "<init>", "(Landroid/content/Context;)V", "sqlite_release"}, k = 1, mv = {1, 7, 1})
        public static class a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final Context f8510a;

            /* renamed from: b  reason: collision with root package name */
            private String f8511b;

            /* renamed from: c  reason: collision with root package name */
            private a f8512c;

            /* renamed from: d  reason: collision with root package name */
            private boolean f8513d;

            /* renamed from: e  reason: collision with root package name */
            private boolean f8514e;

            public a(@NotNull Context context) {
                this.f8510a = context;
            }

            @NotNull
            public a a(boolean z10) {
                this.f8514e = z10;
                return this;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:10:0x0018, code lost:
                if (r0 == false) goto L_0x001a;
             */
            @org.jetbrains.annotations.NotNull
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public c3.k.b b() {
                /*
                    r7 = this;
                    c3.k$a r3 = r7.f8512c
                    if (r3 == 0) goto L_0x0038
                    boolean r0 = r7.f8513d
                    r1 = 0
                    r2 = 1
                    if (r0 == 0) goto L_0x001a
                    java.lang.String r0 = r7.f8511b
                    if (r0 == 0) goto L_0x0017
                    int r0 = r0.length()
                    if (r0 != 0) goto L_0x0015
                    goto L_0x0017
                L_0x0015:
                    r0 = 0
                    goto L_0x0018
                L_0x0017:
                    r0 = 1
                L_0x0018:
                    if (r0 != 0) goto L_0x001b
                L_0x001a:
                    r1 = 1
                L_0x001b:
                    if (r1 == 0) goto L_0x002c
                    c3.k$b r6 = new c3.k$b
                    android.content.Context r1 = r7.f8510a
                    java.lang.String r2 = r7.f8511b
                    boolean r4 = r7.f8513d
                    boolean r5 = r7.f8514e
                    r0 = r6
                    r0.<init>(r1, r2, r3, r4, r5)
                    return r6
                L_0x002c:
                    java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                    java.lang.String r1 = "Must set a non-null database name to a configuration that uses the no backup directory."
                    java.lang.String r1 = r1.toString()
                    r0.<init>(r1)
                    throw r0
                L_0x0038:
                    java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                    java.lang.String r1 = "Must set a callback to create the configuration."
                    java.lang.String r1 = r1.toString()
                    r0.<init>(r1)
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: c3.k.b.a.b():c3.k$b");
            }

            @NotNull
            public a c(@NotNull a aVar) {
                this.f8512c = aVar;
                return this;
            }

            @NotNull
            public a d(String str) {
                this.f8511b = str;
                return this;
            }

            @NotNull
            public a e(boolean z10) {
                this.f8513d = z10;
                return this;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, d2 = {"Lc3/k$b$b;", "", "Landroid/content/Context;", "context", "Lc3/k$b$a;", "a", "<init>", "()V", "sqlite_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: c3.k$b$b  reason: collision with other inner class name */
        public static final class C0125b {
            private C0125b() {
            }

            public /* synthetic */ C0125b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final a a(@NotNull Context context) {
                return new a(context);
            }
        }

        public b(@NotNull Context context, String str, @NotNull a aVar, boolean z10, boolean z11) {
            this.f8505a = context;
            this.f8506b = str;
            this.f8507c = aVar;
            this.f8508d = z10;
            this.f8509e = z11;
        }

        @NotNull
        public static final a a(@NotNull Context context) {
            return f8504f.a(context);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lc3/k$c;", "", "Lc3/k$b;", "configuration", "Lc3/k;", "create", "sqlite_release"}, k = 1, mv = {1, 7, 1})
    public interface c {
        @NotNull
        k create(@NotNull b bVar);
    }

    void close();

    String getDatabaseName();

    @NotNull
    j getReadableDatabase();

    @NotNull
    j getWritableDatabase();

    @RequiresApi
    void setWriteAheadLoggingEnabled(boolean z10);
}
