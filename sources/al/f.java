package al;

import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.io.FileWalkDirection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import sk.r;

public final class f implements Sequence<File> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final File f29229a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final FileWalkDirection f29230b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final Function1<File, Boolean> f29231c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final Function1<File, Unit> f29232d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final Function2<File, IOException, Unit> f29233e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final int f29234f;

    private static abstract class a extends c {
        public a(@NotNull File file) {
            super(file);
        }
    }

    private final class b extends kotlin.collections.b<File> {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final ArrayDeque<c> f29235c;

        private final class a extends a {

            /* renamed from: b  reason: collision with root package name */
            private boolean f29237b;

            /* renamed from: c  reason: collision with root package name */
            private File[] f29238c;

            /* renamed from: d  reason: collision with root package name */
            private int f29239d;

            /* renamed from: e  reason: collision with root package name */
            private boolean f29240e;

            public a(@NotNull File file) {
                super(file);
            }

            public File b() {
                if (!this.f29240e && this.f29238c == null) {
                    Function1 d10 = f.this.f29231c;
                    boolean z10 = false;
                    if (d10 != null && !((Boolean) d10.invoke(a())).booleanValue()) {
                        z10 = true;
                    }
                    if (z10) {
                        return null;
                    }
                    File[] listFiles = a().listFiles();
                    this.f29238c = listFiles;
                    if (listFiles == null) {
                        Function2 e10 = f.this.f29233e;
                        if (e10 != null) {
                            e10.invoke(a(), new a(a(), (File) null, "Cannot list files in a directory", 2, (DefaultConstructorMarker) null));
                        }
                        this.f29240e = true;
                    }
                }
                File[] fileArr = this.f29238c;
                if (fileArr != null && this.f29239d < fileArr.length) {
                    File[] fileArr2 = this.f29238c;
                    int i10 = this.f29239d;
                    this.f29239d = i10 + 1;
                    return fileArr2[i10];
                } else if (!this.f29237b) {
                    this.f29237b = true;
                    return a();
                } else {
                    Function1 f10 = f.this.f29232d;
                    if (f10 != null) {
                        f10.invoke(a());
                    }
                    return null;
                }
            }
        }

        /* renamed from: al.f$b$b  reason: collision with other inner class name */
        private final class C0463b extends c {

            /* renamed from: b  reason: collision with root package name */
            private boolean f29242b;

            public C0463b(@NotNull File file) {
                super(file);
            }

            public File b() {
                if (this.f29242b) {
                    return null;
                }
                this.f29242b = true;
                return a();
            }
        }

        private final class c extends a {

            /* renamed from: b  reason: collision with root package name */
            private boolean f29244b;

            /* renamed from: c  reason: collision with root package name */
            private File[] f29245c;

            /* renamed from: d  reason: collision with root package name */
            private int f29246d;

            public c(@NotNull File file) {
                super(file);
            }

            public File b() {
                Function2 e10;
                if (!this.f29244b) {
                    Function1 d10 = f.this.f29231c;
                    boolean z10 = false;
                    if (d10 != null && !((Boolean) d10.invoke(a())).booleanValue()) {
                        z10 = true;
                    }
                    if (z10) {
                        return null;
                    }
                    this.f29244b = true;
                    return a();
                }
                File[] fileArr = this.f29245c;
                if (fileArr == null || this.f29246d < fileArr.length) {
                    if (this.f29245c == null) {
                        File[] listFiles = a().listFiles();
                        this.f29245c = listFiles;
                        if (listFiles == null && (e10 = f.this.f29233e) != null) {
                            e10.invoke(a(), new a(a(), (File) null, "Cannot list files in a directory", 2, (DefaultConstructorMarker) null));
                        }
                        File[] fileArr2 = this.f29245c;
                        if (fileArr2 == null || fileArr2.length == 0) {
                            Function1 f10 = f.this.f29232d;
                            if (f10 != null) {
                                f10.invoke(a());
                            }
                            return null;
                        }
                    }
                    File[] fileArr3 = this.f29245c;
                    int i10 = this.f29246d;
                    this.f29246d = i10 + 1;
                    return fileArr3[i10];
                }
                Function1 f11 = f.this.f29232d;
                if (f11 != null) {
                    f11.invoke(a());
                }
                return null;
            }
        }

        public /* synthetic */ class d {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f29248a;

            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            static {
                /*
                    kotlin.io.FileWalkDirection[] r0 = kotlin.io.FileWalkDirection.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    kotlin.io.FileWalkDirection r1 = kotlin.io.FileWalkDirection.TOP_DOWN     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    kotlin.io.FileWalkDirection r1 = kotlin.io.FileWalkDirection.BOTTOM_UP     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    f29248a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: al.f.b.d.<clinit>():void");
            }
        }

        public b() {
            ArrayDeque<c> arrayDeque = new ArrayDeque<>();
            this.f29235c = arrayDeque;
            if (f.this.f29229a.isDirectory()) {
                arrayDeque.push(f(f.this.f29229a));
            } else if (f.this.f29229a.isFile()) {
                arrayDeque.push(new C0463b(f.this.f29229a));
            } else {
                c();
            }
        }

        private final a f(File file) {
            int i10 = d.f29248a[f.this.f29230b.ordinal()];
            if (i10 == 1) {
                return new c(file);
            }
            if (i10 == 2) {
                return new a(file);
            }
            throw new r();
        }

        private final File g() {
            File b10;
            while (true) {
                c peek = this.f29235c.peek();
                if (peek == null) {
                    return null;
                }
                b10 = peek.b();
                if (b10 == null) {
                    this.f29235c.pop();
                } else if (Intrinsics.a(b10, peek.a()) || !b10.isDirectory() || this.f29235c.size() >= f.this.f29234f) {
                    return b10;
                } else {
                    this.f29235c.push(f(b10));
                }
            }
            return b10;
        }

        /* access modifiers changed from: protected */
        public void b() {
            File g10 = g();
            if (g10 != null) {
                d(g10);
            } else {
                c();
            }
        }
    }

    private static abstract class c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final File f29249a;

        public c(@NotNull File file) {
            this.f29249a = file;
        }

        @NotNull
        public final File a() {
            return this.f29249a;
        }

        public abstract File b();
    }

    private f(File file, FileWalkDirection fileWalkDirection, Function1<? super File, Boolean> function1, Function1<? super File, Unit> function12, Function2<? super File, ? super IOException, Unit> function2, int i10) {
        this.f29229a = file;
        this.f29230b = fileWalkDirection;
        this.f29231c = function1;
        this.f29232d = function12;
        this.f29233e = function2;
        this.f29234f = i10;
    }

    @NotNull
    public Iterator<File> iterator() {
        return new b();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    /* synthetic */ f(File file, FileWalkDirection fileWalkDirection, Function1 function1, Function1 function12, Function2 function2, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i11 & 2) != 0 ? FileWalkDirection.TOP_DOWN : fileWalkDirection, function1, function12, function2, (i11 & 32) != 0 ? Integer.MAX_VALUE : i10);
    }

    public f(@NotNull File file, @NotNull FileWalkDirection fileWalkDirection) {
        this(file, fileWalkDirection, (Function1) null, (Function1) null, (Function2) null, 0, 32, (DefaultConstructorMarker) null);
    }
}
