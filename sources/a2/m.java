package a2;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.t;
import ln.m0;
import ln.y1;
import ln.z;
import on.n0;
import on.x;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 S*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003\u0007%)Br\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0!\u0012\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000$\u00120\b\u0002\u0010P\u001a*\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000G\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030F\u0012\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000(\u0012\b\b\u0002\u0010/\u001a\u00020,ø\u0001\u0000¢\u0006\u0004\bQ\u0010RJ7\u0010\u0007\u001a\u00028\u00002\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\nH@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\nH@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\nH@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0016J\u0013\u0010\u0019\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0016J\u0013\u0010\u001a\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0016J?\u0010\u001d\u001a\u00028\u00002\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00032\u0006\u0010\u001c\u001a\u00020\u001bH@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\f\u0010 \u001a\u00020\n*\u00020\u001fH\u0002R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R \u00105\u001a\b\u0012\u0004\u0012\u00028\u0000008\u0016X\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002XD¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010>\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R&\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000@0?8\u0002X\u0004¢\u0006\f\n\u0004\bA\u0010B\u0012\u0004\bC\u0010DRC\u0010J\u001a,\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000G\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0018\u00010F8\u0002@\u0002X\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\bH\u0010IR \u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000L0K8\u0002X\u0004¢\u0006\u0006\n\u0004\bM\u0010N\u0002\u0004\n\u0002\b\u0019¨\u0006T"}, d2 = {"La2/m;", "T", "La2/f;", "Lkotlin/Function2;", "Lkotlin/coroutines/d;", "", "transform", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/d;)Ljava/lang/Object;", "newData", "", "z", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "La2/m$b$a;", "read", "r", "(La2/m$b$a;Lkotlin/coroutines/d;)Ljava/lang/Object;", "La2/m$b$b;", "update", "s", "(La2/m$b$b;Lkotlin/coroutines/d;)Ljava/lang/Object;", "u", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "v", "t", "x", "w", "Lkotlin/coroutines/CoroutineContext;", "callerContext", "y", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Ljava/io/File;", "p", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "produceFile", "La2/k;", "b", "La2/k;", "serializer", "La2/b;", "c", "La2/b;", "corruptionHandler", "Lln/m0;", "d", "Lln/m0;", "scope", "Lon/f;", "e", "Lon/f;", "getData", "()Lon/f;", "data", "", "f", "Ljava/lang/String;", "SCRATCH_SUFFIX", "g", "Lsk/m;", "q", "()Ljava/io/File;", "file", "Lon/x;", "La2/n;", "h", "Lon/x;", "getDownstreamFlow$annotations", "()V", "downstreamFlow", "", "La2/i;", "i", "Ljava/util/List;", "initTasks", "La2/l;", "La2/m$b;", "j", "La2/l;", "actor", "initTasksList", "<init>", "(Lkotlin/jvm/functions/Function0;La2/k;Ljava/util/List;La2/b;Lln/m0;)V", "k", "datastore-core"}, k = 1, mv = {1, 5, 1})
public final class m<T> implements f<T> {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final a f161k = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final Set<String> f162l = new LinkedHashSet();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final Object f163m = new Object();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Function0<File> f164a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final k<T> f165b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final b<T> f166c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final m0 f167d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final on.f<T> f168e = on.h.z(new g(this, (kotlin.coroutines.d<? super g>) null));
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f169f = ".tmp";
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final sk.m f170g = o.a(new h(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final x<n<T>> f171h = n0.a(o.f260a);

    /* renamed from: i  reason: collision with root package name */
    private List<? extends Function2<? super i<T>, ? super kotlin.coroutines.d<? super Unit>, ? extends Object>> f172i;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final l<b<T>> f173j;

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u00018\u0000X\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"La2/m$a;", "", "", "", "activeFiles", "Ljava/util/Set;", "a", "()Ljava/util/Set;", "activeFilesLock", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "<init>", "()V", "datastore-core"}, k = 1, mv = {1, 5, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Set<String> a() {
            return m.f162l;
        }

        @NotNull
        public final Object b() {
            return m.f163m;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"La2/m$b;", "T", "", "<init>", "()V", "a", "b", "La2/m$b$a;", "La2/m$b$b;", "datastore-core"}, k = 1, mv = {1, 5, 1})
    private static abstract class b<T> {

        @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B\u0017\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u00038\u0016X\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\n"}, d2 = {"La2/m$b$a;", "T", "La2/m$b;", "La2/n;", "a", "La2/n;", "()La2/n;", "lastState", "<init>", "(La2/n;)V", "datastore-core"}, k = 1, mv = {1, 5, 1})
        public static final class a<T> extends b<T> {

            /* renamed from: a  reason: collision with root package name */
            private final n<T> f174a;

            public a(n<T> nVar) {
                super((DefaultConstructorMarker) null);
                this.f174a = nVar;
            }

            public n<T> a() {
                return this.f174a;
            }
        }

        @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002BT\u0012\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u000b\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u0010\u0012\u0006\u0010\u0018\u001a\u00020\u0015ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aR6\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00038\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u0006\u0010\u000eR\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u00108\u0016X\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\f\u0010\u0017\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"La2/m$b$b;", "T", "La2/m$b;", "Lkotlin/Function2;", "Lkotlin/coroutines/d;", "", "a", "Lkotlin/jvm/functions/Function2;", "d", "()Lkotlin/jvm/functions/Function2;", "transform", "Lln/x;", "b", "Lln/x;", "()Lln/x;", "ack", "La2/n;", "c", "La2/n;", "()La2/n;", "lastState", "Lkotlin/coroutines/CoroutineContext;", "Lkotlin/coroutines/CoroutineContext;", "()Lkotlin/coroutines/CoroutineContext;", "callerContext", "<init>", "(Lkotlin/jvm/functions/Function2;Lln/x;La2/n;Lkotlin/coroutines/CoroutineContext;)V", "datastore-core"}, k = 1, mv = {1, 5, 1})
        /* renamed from: a2.m$b$b  reason: collision with other inner class name */
        public static final class C0002b<T> extends b<T> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final Function2<T, kotlin.coroutines.d<? super T>, Object> f175a;
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final ln.x<T> f176b;

            /* renamed from: c  reason: collision with root package name */
            private final n<T> f177c;
            @NotNull

            /* renamed from: d  reason: collision with root package name */
            private final CoroutineContext f178d;

            public C0002b(@NotNull Function2<? super T, ? super kotlin.coroutines.d<? super T>, ? extends Object> function2, @NotNull ln.x<T> xVar, n<T> nVar, @NotNull CoroutineContext coroutineContext) {
                super((DefaultConstructorMarker) null);
                this.f175a = function2;
                this.f176b = xVar;
                this.f177c = nVar;
                this.f178d = coroutineContext;
            }

            @NotNull
            public final ln.x<T> a() {
                return this.f176b;
            }

            @NotNull
            public final CoroutineContext b() {
                return this.f178d;
            }

            public n<T> c() {
                return this.f177c;
            }

            @NotNull
            public final Function2<T, kotlin.coroutines.d<? super T>, Object> d() {
                return this.f175a;
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0006H\u0016J \u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"La2/m$c;", "Ljava/io/OutputStream;", "", "b", "", "write", "", "bytes", "off", "len", "close", "flush", "Ljava/io/FileOutputStream;", "a", "Ljava/io/FileOutputStream;", "getFileOutputStream", "()Ljava/io/FileOutputStream;", "fileOutputStream", "<init>", "(Ljava/io/FileOutputStream;)V", "datastore-core"}, k = 1, mv = {1, 5, 1})
    private static final class c extends OutputStream {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final FileOutputStream f179a;

        public c(@NotNull FileOutputStream fileOutputStream) {
            this.f179a = fileOutputStream;
        }

        public void close() {
        }

        public void flush() {
            this.f179a.flush();
        }

        public void write(int i10) {
            this.f179a.write(i10);
        }

        public void write(@NotNull byte[] bArr) {
            this.f179a.write(bArr);
        }

        public void write(@NotNull byte[] bArr, int i10, int i11) {
            this.f179a.write(bArr, i10, i11);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"T", "", "it", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    static final class d extends t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ m<T> f180l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(m<T> mVar) {
            super(1);
            this.f180l = mVar;
        }

        public final void b(Throwable th2) {
            if (th2 != null) {
                this.f180l.f171h.setValue(new h(th2));
            }
            a aVar = m.f161k;
            Object b10 = aVar.b();
            m<T> mVar = this.f180l;
            synchronized (b10) {
                aVar.a().remove(mVar.q().getAbsolutePath());
                Unit unit = Unit.f39065a;
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Throwable) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"T", "La2/m$b;", "msg", "", "ex", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    static final class e extends t implements Function2<b<T>, Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final e f181l = new e();

        e() {
            super(2);
        }

        public final void a(@NotNull b<T> bVar, Throwable th2) {
            if (bVar instanceof b.C0002b) {
                ln.x a10 = ((b.C0002b) bVar).a();
                if (th2 == null) {
                    th2 = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                a10.b0(th2);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((b) obj, (Throwable) obj2);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H@"}, d2 = {"T", "La2/m$b;", "msg", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore$actor$3", f = "SingleProcessDataStore.kt", l = {239, 242}, m = "invokeSuspend")
    static final class f extends kotlin.coroutines.jvm.internal.l implements Function2<b<T>, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f182q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f183r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ m<T> f184s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(m<T> mVar, kotlin.coroutines.d<? super f> dVar) {
            super(2, dVar);
            this.f184s = mVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            f fVar = new f(this.f184s, dVar);
            fVar.f183r = obj;
            return fVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f182q;
            if (i10 == 0) {
                u.b(obj);
                b bVar = (b) this.f183r;
                if (bVar instanceof b.a) {
                    this.f182q = 1;
                    if (this.f184s.r((b.a) bVar, this) == f10) {
                        return f10;
                    }
                } else if (bVar instanceof b.C0002b) {
                    this.f182q = 2;
                    if (this.f184s.s((b.C0002b) bVar, this) == f10) {
                        return f10;
                    }
                }
            } else if (i10 == 1 || i10 == 2) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }

        /* renamed from: l */
        public final Object invoke(@NotNull b<T> bVar, kotlin.coroutines.d<? super Unit> dVar) {
            return ((f) create(bVar, dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H@"}, d2 = {"T", "Lon/g;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore$data$1", f = "SingleProcessDataStore.kt", l = {117}, m = "invokeSuspend")
    static final class g extends kotlin.coroutines.jvm.internal.l implements Function2<on.g<? super T>, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f185q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f186r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ m<T> f187s;

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H@"}, d2 = {"T", "La2/n;", "it", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
        @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore$data$1$1", f = "SingleProcessDataStore.kt", l = {}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<n<T>, kotlin.coroutines.d<? super Boolean>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f188q;

            /* renamed from: r  reason: collision with root package name */
            /* synthetic */ Object f189r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ n<T> f190s;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(n<T> nVar, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f190s = nVar;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                a aVar = new a(this.f190s, dVar);
                aVar.f189r = obj;
                return aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f188q == 0) {
                    u.b(obj);
                    n<T> nVar = (n) this.f189r;
                    n<T> nVar2 = this.f190s;
                    boolean z10 = false;
                    if (!(nVar2 instanceof c) && !(nVar2 instanceof h) && nVar == nVar2) {
                        z10 = true;
                    }
                    return kotlin.coroutines.jvm.internal.b.a(z10);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /* renamed from: l */
            public final Object invoke(@NotNull n<T> nVar, kotlin.coroutines.d<? super Boolean> dVar) {
                return ((a) create(nVar, dVar)).invokeSuspend(Unit.f39065a);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lon/f;", "Lon/g;", "collector", "", "collect", "(Lon/g;Lkotlin/coroutines/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
        public static final class b implements on.f<T> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ on.f f191a;

            @Metadata(bv = {}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lon/g;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
            public static final class a implements on.g<n<T>> {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ on.g f192a;

                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2", f = "SingleProcessDataStore.kt", l = {137}, m = "emit")
                /* renamed from: a2.m$g$b$a$a  reason: collision with other inner class name */
                public static final class C0003a extends kotlin.coroutines.jvm.internal.d {

                    /* renamed from: q  reason: collision with root package name */
                    /* synthetic */ Object f193q;

                    /* renamed from: r  reason: collision with root package name */
                    int f194r;

                    /* renamed from: s  reason: collision with root package name */
                    final /* synthetic */ a f195s;

                    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                    public C0003a(a aVar, kotlin.coroutines.d dVar) {
                        super(dVar);
                        this.f195s = aVar;
                    }

                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f193q = obj;
                        this.f194r |= Integer.MIN_VALUE;
                        return this.f195s.emit((Object) null, this);
                    }
                }

                public a(on.g gVar) {
                    this.f192a = gVar;
                }

                /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
                /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof a2.m.g.b.a.C0003a
                        if (r0 == 0) goto L_0x0013
                        r0 = r6
                        a2.m$g$b$a$a r0 = (a2.m.g.b.a.C0003a) r0
                        int r1 = r0.f194r
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L_0x0013
                        int r1 = r1 - r2
                        r0.f194r = r1
                        goto L_0x0018
                    L_0x0013:
                        a2.m$g$b$a$a r0 = new a2.m$g$b$a$a
                        r0.<init>(r4, r6)
                    L_0x0018:
                        java.lang.Object r6 = r0.f193q
                        java.lang.Object r1 = vk.d.f()
                        int r2 = r0.f194r
                        r3 = 1
                        if (r2 == 0) goto L_0x0031
                        if (r2 != r3) goto L_0x0029
                        sk.u.b(r6)
                        goto L_0x0053
                    L_0x0029:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L_0x0031:
                        sk.u.b(r6)
                        on.g r6 = r4.f192a
                        a2.n r5 = (a2.n) r5
                        boolean r2 = r5 instanceof a2.j
                        if (r2 != 0) goto L_0x0073
                        boolean r2 = r5 instanceof a2.h
                        if (r2 != 0) goto L_0x006c
                        boolean r2 = r5 instanceof a2.c
                        if (r2 == 0) goto L_0x0056
                        a2.c r5 = (a2.c) r5
                        java.lang.Object r5 = r5.b()
                        r0.f194r = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L_0x0053
                        return r1
                    L_0x0053:
                        kotlin.Unit r5 = kotlin.Unit.f39065a
                        return r5
                    L_0x0056:
                        boolean r5 = r5 instanceof a2.o
                        if (r5 == 0) goto L_0x0066
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
                        java.lang.String r6 = r6.toString()
                        r5.<init>(r6)
                        throw r5
                    L_0x0066:
                        sk.r r5 = new sk.r
                        r5.<init>()
                        throw r5
                    L_0x006c:
                        a2.h r5 = (a2.h) r5
                        java.lang.Throwable r5 = r5.a()
                        throw r5
                    L_0x0073:
                        a2.j r5 = (a2.j) r5
                        java.lang.Throwable r5 = r5.a()
                        throw r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: a2.m.g.b.a.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
                }
            }

            public b(on.f fVar) {
                this.f191a = fVar;
            }

            public Object collect(@NotNull on.g gVar, @NotNull kotlin.coroutines.d dVar) {
                Object collect = this.f191a.collect(new a(gVar), dVar);
                if (collect == d.f()) {
                    return collect;
                }
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(m<T> mVar, kotlin.coroutines.d<? super g> dVar) {
            super(2, dVar);
            this.f187s = mVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            g gVar = new g(this.f187s, dVar);
            gVar.f186r = obj;
            return gVar;
        }

        public final Object invoke(@NotNull on.g<? super T> gVar, kotlin.coroutines.d<? super Unit> dVar) {
            return ((g) create(gVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f185q;
            if (i10 == 0) {
                u.b(obj);
                on.g gVar = (on.g) this.f186r;
                n nVar = (n) this.f187s.f171h.getValue();
                if (!(nVar instanceof c)) {
                    this.f187s.f173j.e(new b.a(nVar));
                }
                b bVar = new b(on.h.s(this.f187s.f171h, new a(nVar, (kotlin.coroutines.d<? super a>) null)));
                this.f185q = 1;
                if (on.h.u(gVar, bVar, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n"}, d2 = {"T", "Ljava/io/File;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    static final class h extends t implements Function0<File> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ m<T> f196l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(m<T> mVar) {
            super(0);
            this.f196l = mVar;
        }

        @NotNull
        /* renamed from: b */
        public final File invoke() {
            File file = (File) this.f196l.f164a.invoke();
            String absolutePath = file.getAbsolutePath();
            a aVar = m.f161k;
            synchronized (aVar.b()) {
                if (!aVar.a().contains(absolutePath)) {
                    aVar.a().add(absolutePath);
                } else {
                    throw new IllegalStateException(("There are multiple DataStores active for the same file: " + file + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                }
            }
            return file;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {276, 281, 284}, m = "handleUpdate")
    static final class i extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f197q;

        /* renamed from: r  reason: collision with root package name */
        Object f198r;

        /* renamed from: s  reason: collision with root package name */
        Object f199s;

        /* renamed from: t  reason: collision with root package name */
        /* synthetic */ Object f200t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ m<T> f201u;

        /* renamed from: v  reason: collision with root package name */
        int f202v;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(m<T> mVar, kotlin.coroutines.d<? super i> dVar) {
            super(dVar);
            this.f201u = mVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f200t = obj;
            this.f202v |= Integer.MIN_VALUE;
            return this.f201u.s((b.C0002b) null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {322, 348, 505}, m = "readAndInit")
    static final class j extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f203q;

        /* renamed from: r  reason: collision with root package name */
        Object f204r;

        /* renamed from: s  reason: collision with root package name */
        Object f205s;

        /* renamed from: t  reason: collision with root package name */
        Object f206t;

        /* renamed from: u  reason: collision with root package name */
        Object f207u;

        /* renamed from: v  reason: collision with root package name */
        Object f208v;

        /* renamed from: w  reason: collision with root package name */
        /* synthetic */ Object f209w;

        /* renamed from: x  reason: collision with root package name */
        final /* synthetic */ m<T> f210x;

        /* renamed from: y  reason: collision with root package name */
        int f211y;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(m<T> mVar, kotlin.coroutines.d<? super j> dVar) {
            super(dVar);
            this.f210x = mVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f209w = obj;
            this.f211y |= Integer.MIN_VALUE;
            return this.f210x.t(this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J7\u0010\u0006\u001a\u00028\u00002\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"a2/m$k", "La2/i;", "Lkotlin/Function2;", "Lkotlin/coroutines/d;", "", "transform", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/d;)Ljava/lang/Object;", "datastore-core"}, k = 1, mv = {1, 5, 1})
    public static final class k implements i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ un.a f212a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ i0 f213b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.m0<T> f214c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ m<T> f215d;

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore$readAndInit$api$1", f = "SingleProcessDataStore.kt", l = {503, 337, 339}, m = "updateData")
        static final class a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: q  reason: collision with root package name */
            Object f216q;

            /* renamed from: r  reason: collision with root package name */
            Object f217r;

            /* renamed from: s  reason: collision with root package name */
            Object f218s;

            /* renamed from: t  reason: collision with root package name */
            Object f219t;

            /* renamed from: u  reason: collision with root package name */
            Object f220u;

            /* renamed from: v  reason: collision with root package name */
            /* synthetic */ Object f221v;

            /* renamed from: w  reason: collision with root package name */
            final /* synthetic */ k f222w;

            /* renamed from: x  reason: collision with root package name */
            int f223x;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(k kVar, kotlin.coroutines.d<? super a> dVar) {
                super(dVar);
                this.f222w = kVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                this.f221v = obj;
                this.f223x |= Integer.MIN_VALUE;
                return this.f222w.a((Function2) null, this);
            }
        }

        k(un.a aVar, i0 i0Var, kotlin.jvm.internal.m0<T> m0Var, m<T> mVar) {
            this.f212a = aVar;
            this.f213b = i0Var;
            this.f214c = m0Var;
            this.f215d = mVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:23:0x0076  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x009a A[Catch:{ all -> 0x00df }] */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x00ba A[Catch:{ all -> 0x0056 }] */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x00d0 A[Catch:{ all -> 0x003b }] */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x00d7 A[SYNTHETIC, Splitter:B:47:0x00d7] */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super T, ? super kotlin.coroutines.d<? super T>, ? extends java.lang.Object> r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super T> r12) {
            /*
                r10 = this;
                boolean r0 = r12 instanceof a2.m.k.a
                if (r0 == 0) goto L_0x0013
                r0 = r12
                a2.m$k$a r0 = (a2.m.k.a) r0
                int r1 = r0.f223x
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.f223x = r1
                goto L_0x0018
            L_0x0013:
                a2.m$k$a r0 = new a2.m$k$a
                r0.<init>(r10, r12)
            L_0x0018:
                java.lang.Object r12 = r0.f221v
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f223x
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L_0x0076
                if (r2 == r5) goto L_0x005a
                if (r2 == r4) goto L_0x0046
                if (r2 != r3) goto L_0x003e
                java.lang.Object r11 = r0.f218s
                java.lang.Object r1 = r0.f217r
                kotlin.jvm.internal.m0 r1 = (kotlin.jvm.internal.m0) r1
                java.lang.Object r0 = r0.f216q
                un.a r0 = (un.a) r0
                sk.u.b(r12)     // Catch:{ all -> 0x003b }
                goto L_0x00cc
            L_0x003b:
                r11 = move-exception
                goto L_0x00e1
            L_0x003e:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L_0x0046:
                java.lang.Object r11 = r0.f218s
                a2.m r11 = (a2.m) r11
                java.lang.Object r2 = r0.f217r
                kotlin.jvm.internal.m0 r2 = (kotlin.jvm.internal.m0) r2
                java.lang.Object r4 = r0.f216q
                un.a r4 = (un.a) r4
                sk.u.b(r12)     // Catch:{ all -> 0x0056 }
                goto L_0x00b2
            L_0x0056:
                r11 = move-exception
                r0 = r4
                goto L_0x00e1
            L_0x005a:
                java.lang.Object r11 = r0.f220u
                a2.m r11 = (a2.m) r11
                java.lang.Object r2 = r0.f219t
                kotlin.jvm.internal.m0 r2 = (kotlin.jvm.internal.m0) r2
                java.lang.Object r5 = r0.f218s
                kotlin.jvm.internal.i0 r5 = (kotlin.jvm.internal.i0) r5
                java.lang.Object r7 = r0.f217r
                un.a r7 = (un.a) r7
                java.lang.Object r8 = r0.f216q
                kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
                sk.u.b(r12)
                r12 = r7
                r9 = r8
                r8 = r11
                r11 = r9
                goto L_0x0096
            L_0x0076:
                sk.u.b(r12)
                un.a r12 = r10.f212a
                kotlin.jvm.internal.i0 r2 = r10.f213b
                kotlin.jvm.internal.m0<T> r7 = r10.f214c
                a2.m<T> r8 = r10.f215d
                r0.f216q = r11
                r0.f217r = r12
                r0.f218s = r2
                r0.f219t = r7
                r0.f220u = r8
                r0.f223x = r5
                java.lang.Object r5 = r12.b(r6, r0)
                if (r5 != r1) goto L_0x0094
                return r1
            L_0x0094:
                r5 = r2
                r2 = r7
            L_0x0096:
                boolean r5 = r5.f39142a     // Catch:{ all -> 0x00df }
                if (r5 != 0) goto L_0x00d7
                T r5 = r2.f39149a     // Catch:{ all -> 0x00df }
                r0.f216q = r12     // Catch:{ all -> 0x00df }
                r0.f217r = r2     // Catch:{ all -> 0x00df }
                r0.f218s = r8     // Catch:{ all -> 0x00df }
                r0.f219t = r6     // Catch:{ all -> 0x00df }
                r0.f220u = r6     // Catch:{ all -> 0x00df }
                r0.f223x = r4     // Catch:{ all -> 0x00df }
                java.lang.Object r11 = r11.invoke(r5, r0)     // Catch:{ all -> 0x00df }
                if (r11 != r1) goto L_0x00af
                return r1
            L_0x00af:
                r4 = r12
                r12 = r11
                r11 = r8
            L_0x00b2:
                T r5 = r2.f39149a     // Catch:{ all -> 0x0056 }
                boolean r5 = kotlin.jvm.internal.Intrinsics.a(r12, r5)     // Catch:{ all -> 0x0056 }
                if (r5 != 0) goto L_0x00d0
                r0.f216q = r4     // Catch:{ all -> 0x0056 }
                r0.f217r = r2     // Catch:{ all -> 0x0056 }
                r0.f218s = r12     // Catch:{ all -> 0x0056 }
                r0.f223x = r3     // Catch:{ all -> 0x0056 }
                java.lang.Object r11 = r11.z(r12, r0)     // Catch:{ all -> 0x0056 }
                if (r11 != r1) goto L_0x00c9
                return r1
            L_0x00c9:
                r11 = r12
                r1 = r2
                r0 = r4
            L_0x00cc:
                r1.f39149a = r11     // Catch:{ all -> 0x003b }
                r2 = r1
                goto L_0x00d1
            L_0x00d0:
                r0 = r4
            L_0x00d1:
                T r11 = r2.f39149a     // Catch:{ all -> 0x003b }
                r0.c(r6)
                return r11
            L_0x00d7:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00df }
                java.lang.String r0 = "InitializerApi.updateData should not be called after initialization is complete."
                r11.<init>(r0)     // Catch:{ all -> 0x00df }
                throw r11     // Catch:{ all -> 0x00df }
            L_0x00df:
                r11 = move-exception
                r0 = r12
            L_0x00e1:
                r0.c(r6)
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: a2.m.k.a(kotlin.jvm.functions.Function2, kotlin.coroutines.d):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {302}, m = "readAndInitOrPropagateAndThrowFailure")
    static final class l extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f224q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f225r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ m<T> f226s;

        /* renamed from: t  reason: collision with root package name */
        int f227t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(m<T> mVar, kotlin.coroutines.d<? super l> dVar) {
            super(dVar);
            this.f226s = mVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f225r = obj;
            this.f227t |= Integer.MIN_VALUE;
            return this.f226s.u(this);
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {311}, m = "readAndInitOrPropagateFailure")
    /* renamed from: a2.m$m  reason: collision with other inner class name */
    static final class C0004m extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f228q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f229r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ m<T> f230s;

        /* renamed from: t  reason: collision with root package name */
        int f231t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0004m(m<T> mVar, kotlin.coroutines.d<? super C0004m> dVar) {
            super(dVar);
            this.f230s = mVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f229r = obj;
            this.f231t |= Integer.MIN_VALUE;
            return this.f230s.v(this);
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {381}, m = "readData")
    static final class n extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f232q;

        /* renamed from: r  reason: collision with root package name */
        Object f233r;

        /* renamed from: s  reason: collision with root package name */
        Object f234s;

        /* renamed from: t  reason: collision with root package name */
        /* synthetic */ Object f235t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ m<T> f236u;

        /* renamed from: v  reason: collision with root package name */
        int f237v;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(m<T> mVar, kotlin.coroutines.d<? super n> dVar) {
            super(dVar);
            this.f236u = mVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f235t = obj;
            this.f237v |= Integer.MIN_VALUE;
            return this.f236u.w(this);
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {359, 362, 365}, m = "readDataOrHandleCorruption")
    static final class o extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f238q;

        /* renamed from: r  reason: collision with root package name */
        Object f239r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f240s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ m<T> f241t;

        /* renamed from: u  reason: collision with root package name */
        int f242u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(m<T> mVar, kotlin.coroutines.d<? super o> dVar) {
            super(dVar);
            this.f241t = mVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f240s = obj;
            this.f242u |= Integer.MIN_VALUE;
            return this.f241t.x(this);
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {402, 410}, m = "transformAndWrite")
    static final class p extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f243q;

        /* renamed from: r  reason: collision with root package name */
        Object f244r;

        /* renamed from: s  reason: collision with root package name */
        Object f245s;

        /* renamed from: t  reason: collision with root package name */
        /* synthetic */ Object f246t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ m<T> f247u;

        /* renamed from: v  reason: collision with root package name */
        int f248v;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p(m<T> mVar, kotlin.coroutines.d<? super p> dVar) {
            super(dVar);
            this.f247u = mVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f246t = obj;
            this.f248v |= Integer.MIN_VALUE;
            return this.f247u.y((Function2) null, (CoroutineContext) null, this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"T", "Lln/m0;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore$transformAndWrite$newData$1", f = "SingleProcessDataStore.kt", l = {402}, m = "invokeSuspend")
    static final class q extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super T>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f249q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ Function2<T, kotlin.coroutines.d<? super T>, Object> f250r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ T f251s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        q(Function2<? super T, ? super kotlin.coroutines.d<? super T>, ? extends Object> function2, T t10, kotlin.coroutines.d<? super q> dVar) {
            super(2, dVar);
            this.f250r = function2;
            this.f251s = t10;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new q(this.f250r, this.f251s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super T> dVar) {
            return ((q) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f249q;
            if (i10 == 0) {
                u.b(obj);
                Function2<T, kotlin.coroutines.d<? super T>, Object> function2 = this.f250r;
                T t10 = this.f251s;
                this.f249q = 1;
                obj = function2.invoke(t10, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {426}, m = "writeData$datastore_core")
    static final class r extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f252q;

        /* renamed from: r  reason: collision with root package name */
        Object f253r;

        /* renamed from: s  reason: collision with root package name */
        Object f254s;

        /* renamed from: t  reason: collision with root package name */
        Object f255t;

        /* renamed from: u  reason: collision with root package name */
        Object f256u;

        /* renamed from: v  reason: collision with root package name */
        /* synthetic */ Object f257v;

        /* renamed from: w  reason: collision with root package name */
        final /* synthetic */ m<T> f258w;

        /* renamed from: x  reason: collision with root package name */
        int f259x;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        r(m<T> mVar, kotlin.coroutines.d<? super r> dVar) {
            super(dVar);
            this.f258w = mVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f257v = obj;
            this.f259x |= Integer.MIN_VALUE;
            return this.f258w.z(null, this);
        }
    }

    public m(@NotNull Function0<? extends File> function0, @NotNull k<T> kVar, @NotNull List<? extends Function2<? super i<T>, ? super kotlin.coroutines.d<? super Unit>, ? extends Object>> list, @NotNull b<T> bVar, @NotNull m0 m0Var) {
        this.f164a = function0;
        this.f165b = kVar;
        this.f166c = bVar;
        this.f167d = m0Var;
        this.f172i = z.T0(list);
        this.f173j = new l<>(m0Var, new d(this), e.f181l, new f(this, (kotlin.coroutines.d<? super f>) null));
    }

    private final void p(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                throw new IOException(Intrinsics.i("Unable to create parent directories of ", file));
            }
        }
    }

    /* access modifiers changed from: private */
    public final File q() {
        return (File) this.f170g.getValue();
    }

    /* access modifiers changed from: private */
    public final Object r(b.a<T> aVar, kotlin.coroutines.d<? super Unit> dVar) {
        n<T> value = this.f171h.getValue();
        if (!(value instanceof c)) {
            if (value instanceof j) {
                if (value == aVar.a()) {
                    Object v10 = v(dVar);
                    if (v10 == d.f()) {
                        return v10;
                    }
                    return Unit.f39065a;
                }
            } else if (Intrinsics.a(value, o.f260a)) {
                Object v11 = v(dVar);
                if (v11 == d.f()) {
                    return v11;
                }
                return Unit.f39065a;
            } else if (value instanceof h) {
                throw new IllegalStateException("Can't read in final state.".toString());
            }
        }
        return Unit.f39065a;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00b7 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object s(a2.m.b.C0002b<T> r9, kotlin.coroutines.d<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof a2.m.i
            if (r0 == 0) goto L_0x0013
            r0 = r10
            a2.m$i r0 = (a2.m.i) r0
            int r1 = r0.f202v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f202v = r1
            goto L_0x0018
        L_0x0013:
            a2.m$i r0 = new a2.m$i
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.f200t
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f202v
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0055
            if (r2 == r5) goto L_0x004a
            if (r2 == r4) goto L_0x0038
            if (r2 != r3) goto L_0x0030
            java.lang.Object r9 = r0.f197q
            ln.x r9 = (ln.x) r9
            goto L_0x004e
        L_0x0030:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0038:
            java.lang.Object r9 = r0.f199s
            ln.x r9 = (ln.x) r9
            java.lang.Object r2 = r0.f198r
            a2.m r2 = (a2.m) r2
            java.lang.Object r4 = r0.f197q
            a2.m$b$b r4 = (a2.m.b.C0002b) r4
            sk.u.b(r10)     // Catch:{ all -> 0x0052 }
            r10 = r9
            r9 = r4
            goto L_0x00a0
        L_0x004a:
            java.lang.Object r9 = r0.f197q
            ln.x r9 = (ln.x) r9
        L_0x004e:
            sk.u.b(r10)     // Catch:{ all -> 0x0052 }
            goto L_0x00b8
        L_0x0052:
            r10 = move-exception
            goto L_0x00d9
        L_0x0055:
            sk.u.b(r10)
            ln.x r10 = r9.a()
            sk.t$a r2 = sk.t.f39789b     // Catch:{ all -> 0x00d5 }
            on.x<a2.n<T>> r2 = r8.f171h     // Catch:{ all -> 0x00d5 }
            java.lang.Object r2 = r2.getValue()     // Catch:{ all -> 0x00d5 }
            a2.n r2 = (a2.n) r2     // Catch:{ all -> 0x00d5 }
            boolean r6 = r2 instanceof a2.c     // Catch:{ all -> 0x00d5 }
            if (r6 == 0) goto L_0x0081
            kotlin.jvm.functions.Function2 r2 = r9.d()     // Catch:{ all -> 0x00d5 }
            kotlin.coroutines.CoroutineContext r9 = r9.b()     // Catch:{ all -> 0x00d5 }
            r0.f197q = r10     // Catch:{ all -> 0x00d5 }
            r0.f202v = r5     // Catch:{ all -> 0x00d5 }
            java.lang.Object r9 = r8.y(r2, r9, r0)     // Catch:{ all -> 0x00d5 }
            if (r9 != r1) goto L_0x007d
            return r1
        L_0x007d:
            r7 = r10
            r10 = r9
            r9 = r7
            goto L_0x00b8
        L_0x0081:
            boolean r6 = r2 instanceof a2.j     // Catch:{ all -> 0x00d5 }
            if (r6 == 0) goto L_0x0086
            goto L_0x0088
        L_0x0086:
            boolean r5 = r2 instanceof a2.o     // Catch:{ all -> 0x00d5 }
        L_0x0088:
            if (r5 == 0) goto L_0x00c4
            a2.n r5 = r9.c()     // Catch:{ all -> 0x00d5 }
            if (r2 != r5) goto L_0x00bd
            r0.f197q = r9     // Catch:{ all -> 0x00d5 }
            r0.f198r = r8     // Catch:{ all -> 0x00d5 }
            r0.f199s = r10     // Catch:{ all -> 0x00d5 }
            r0.f202v = r4     // Catch:{ all -> 0x00d5 }
            java.lang.Object r2 = r8.u(r0)     // Catch:{ all -> 0x00d5 }
            if (r2 != r1) goto L_0x009f
            return r1
        L_0x009f:
            r2 = r8
        L_0x00a0:
            kotlin.jvm.functions.Function2 r4 = r9.d()     // Catch:{ all -> 0x00d5 }
            kotlin.coroutines.CoroutineContext r9 = r9.b()     // Catch:{ all -> 0x00d5 }
            r0.f197q = r10     // Catch:{ all -> 0x00d5 }
            r5 = 0
            r0.f198r = r5     // Catch:{ all -> 0x00d5 }
            r0.f199s = r5     // Catch:{ all -> 0x00d5 }
            r0.f202v = r3     // Catch:{ all -> 0x00d5 }
            java.lang.Object r9 = r2.y(r4, r9, r0)     // Catch:{ all -> 0x00d5 }
            if (r9 != r1) goto L_0x007d
            return r1
        L_0x00b8:
            java.lang.Object r10 = sk.t.b(r10)     // Catch:{ all -> 0x0052 }
            goto L_0x00e3
        L_0x00bd:
            a2.j r2 = (a2.j) r2     // Catch:{ all -> 0x00d5 }
            java.lang.Throwable r9 = r2.a()     // Catch:{ all -> 0x00d5 }
            throw r9     // Catch:{ all -> 0x00d5 }
        L_0x00c4:
            boolean r9 = r2 instanceof a2.h     // Catch:{ all -> 0x00d5 }
            if (r9 == 0) goto L_0x00cf
            a2.h r2 = (a2.h) r2     // Catch:{ all -> 0x00d5 }
            java.lang.Throwable r9 = r2.a()     // Catch:{ all -> 0x00d5 }
            throw r9     // Catch:{ all -> 0x00d5 }
        L_0x00cf:
            sk.r r9 = new sk.r     // Catch:{ all -> 0x00d5 }
            r9.<init>()     // Catch:{ all -> 0x00d5 }
            throw r9     // Catch:{ all -> 0x00d5 }
        L_0x00d5:
            r9 = move-exception
            r7 = r10
            r10 = r9
            r9 = r7
        L_0x00d9:
            sk.t$a r0 = sk.t.f39789b
            java.lang.Object r10 = sk.u.a(r10)
            java.lang.Object r10 = sk.t.b(r10)
        L_0x00e3:
            ln.z.c(r9, r10)
            kotlin.Unit r9 = kotlin.Unit.f39065a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.m.s(a2.m$b$b, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00de  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0114 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object t(kotlin.coroutines.d<? super kotlin.Unit> r14) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof a2.m.j
            if (r0 == 0) goto L_0x0013
            r0 = r14
            a2.m$j r0 = (a2.m.j) r0
            int r1 = r0.f211y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f211y = r1
            goto L_0x0018
        L_0x0013:
            a2.m$j r0 = new a2.m$j
            r0.<init>(r13, r14)
        L_0x0018:
            java.lang.Object r14 = r0.f209w
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f211y
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L_0x007b
            if (r2 == r6) goto L_0x0067
            if (r2 == r4) goto L_0x004a
            if (r2 != r3) goto L_0x0042
            java.lang.Object r1 = r0.f206t
            un.a r1 = (un.a) r1
            java.lang.Object r2 = r0.f205s
            kotlin.jvm.internal.i0 r2 = (kotlin.jvm.internal.i0) r2
            java.lang.Object r3 = r0.f204r
            kotlin.jvm.internal.m0 r3 = (kotlin.jvm.internal.m0) r3
            java.lang.Object r0 = r0.f203q
            a2.m r0 = (a2.m) r0
            sk.u.b(r14)
            goto L_0x0117
        L_0x0042:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x004a:
            java.lang.Object r2 = r0.f208v
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r8 = r0.f207u
            a2.m$k r8 = (a2.m.k) r8
            java.lang.Object r9 = r0.f206t
            kotlin.jvm.internal.i0 r9 = (kotlin.jvm.internal.i0) r9
            java.lang.Object r10 = r0.f205s
            kotlin.jvm.internal.m0 r10 = (kotlin.jvm.internal.m0) r10
            java.lang.Object r11 = r0.f204r
            un.a r11 = (un.a) r11
            java.lang.Object r12 = r0.f203q
            a2.m r12 = (a2.m) r12
            sk.u.b(r14)
            goto L_0x00d8
        L_0x0067:
            java.lang.Object r2 = r0.f206t
            kotlin.jvm.internal.m0 r2 = (kotlin.jvm.internal.m0) r2
            java.lang.Object r8 = r0.f205s
            kotlin.jvm.internal.m0 r8 = (kotlin.jvm.internal.m0) r8
            java.lang.Object r9 = r0.f204r
            un.a r9 = (un.a) r9
            java.lang.Object r10 = r0.f203q
            a2.m r10 = (a2.m) r10
            sk.u.b(r14)
            goto L_0x00b8
        L_0x007b:
            sk.u.b(r14)
            on.x<a2.n<T>> r14 = r13.f171h
            java.lang.Object r14 = r14.getValue()
            a2.o r2 = a2.o.f260a
            boolean r14 = kotlin.jvm.internal.Intrinsics.a(r14, r2)
            if (r14 != 0) goto L_0x0099
            on.x<a2.n<T>> r14 = r13.f171h
            java.lang.Object r14 = r14.getValue()
            boolean r14 = r14 instanceof a2.j
            if (r14 == 0) goto L_0x0097
            goto L_0x0099
        L_0x0097:
            r14 = 0
            goto L_0x009a
        L_0x0099:
            r14 = 1
        L_0x009a:
            if (r14 == 0) goto L_0x0138
            un.a r9 = un.c.b(r5, r6, r7)
            kotlin.jvm.internal.m0 r2 = new kotlin.jvm.internal.m0
            r2.<init>()
            r0.f203q = r13
            r0.f204r = r9
            r0.f205s = r2
            r0.f206t = r2
            r0.f211y = r6
            java.lang.Object r14 = r13.x(r0)
            if (r14 != r1) goto L_0x00b6
            return r1
        L_0x00b6:
            r10 = r13
            r8 = r2
        L_0x00b8:
            r2.f39149a = r14
            kotlin.jvm.internal.i0 r14 = new kotlin.jvm.internal.i0
            r14.<init>()
            a2.m$k r2 = new a2.m$k
            r2.<init>(r9, r14, r8, r10)
            java.util.List<? extends kotlin.jvm.functions.Function2<? super a2.i<T>, ? super kotlin.coroutines.d<? super kotlin.Unit>, ? extends java.lang.Object>> r11 = r10.f172i
            if (r11 != 0) goto L_0x00ce
            r2 = r1
            r1 = r9
            r9 = r14
            r14 = r0
            r0 = r10
            goto L_0x00fe
        L_0x00ce:
            java.util.Iterator r11 = r11.iterator()
            r12 = r10
            r10 = r8
            r8 = r2
            r2 = r11
            r11 = r9
            r9 = r14
        L_0x00d8:
            boolean r14 = r2.hasNext()
            if (r14 == 0) goto L_0x00f9
            java.lang.Object r14 = r2.next()
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r0.f203q = r12
            r0.f204r = r11
            r0.f205s = r10
            r0.f206t = r9
            r0.f207u = r8
            r0.f208v = r2
            r0.f211y = r4
            java.lang.Object r14 = r14.invoke(r8, r0)
            if (r14 != r1) goto L_0x00d8
            return r1
        L_0x00f9:
            r14 = r0
            r2 = r1
            r8 = r10
            r1 = r11
            r0 = r12
        L_0x00fe:
            r0.f172i = r7
            r14.f203q = r0
            r14.f204r = r8
            r14.f205s = r9
            r14.f206t = r1
            r14.f207u = r7
            r14.f208v = r7
            r14.f211y = r3
            java.lang.Object r14 = r1.b(r7, r14)
            if (r14 != r2) goto L_0x0115
            return r2
        L_0x0115:
            r3 = r8
            r2 = r9
        L_0x0117:
            r2.f39142a = r6     // Catch:{ all -> 0x0133 }
            kotlin.Unit r14 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0133 }
            r1.c(r7)
            on.x<a2.n<T>> r14 = r0.f171h
            a2.c r0 = new a2.c
            T r1 = r3.f39149a
            if (r1 == 0) goto L_0x012a
            int r5 = r1.hashCode()
        L_0x012a:
            r0.<init>(r1, r5)
            r14.setValue(r0)
            kotlin.Unit r14 = kotlin.Unit.f39065a
            return r14
        L_0x0133:
            r14 = move-exception
            r1.c(r7)
            throw r14
        L_0x0138:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r14.<init>(r0)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.m.t(kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object u(kotlin.coroutines.d<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof a2.m.l
            if (r0 == 0) goto L_0x0013
            r0 = r5
            a2.m$l r0 = (a2.m.l) r0
            int r1 = r0.f227t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f227t = r1
            goto L_0x0018
        L_0x0013:
            a2.m$l r0 = new a2.m$l
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f225r
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f227t
            r3 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            java.lang.Object r0 = r0.f224q
            a2.m r0 = (a2.m) r0
            sk.u.b(r5)     // Catch:{ all -> 0x002d }
            goto L_0x0045
        L_0x002d:
            r5 = move-exception
            goto L_0x004a
        L_0x002f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0037:
            sk.u.b(r5)
            r0.f224q = r4     // Catch:{ all -> 0x0048 }
            r0.f227t = r3     // Catch:{ all -> 0x0048 }
            java.lang.Object r5 = r4.t(r0)     // Catch:{ all -> 0x0048 }
            if (r5 != r1) goto L_0x0045
            return r1
        L_0x0045:
            kotlin.Unit r5 = kotlin.Unit.f39065a
            return r5
        L_0x0048:
            r5 = move-exception
            r0 = r4
        L_0x004a:
            on.x<a2.n<T>> r0 = r0.f171h
            a2.j r1 = new a2.j
            r1.<init>(r5)
            r0.setValue(r1)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.m.u(kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object v(kotlin.coroutines.d<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof a2.m.C0004m
            if (r0 == 0) goto L_0x0013
            r0 = r5
            a2.m$m r0 = (a2.m.C0004m) r0
            int r1 = r0.f231t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f231t = r1
            goto L_0x0018
        L_0x0013:
            a2.m$m r0 = new a2.m$m
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f229r
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f231t
            r3 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            java.lang.Object r0 = r0.f228q
            a2.m r0 = (a2.m) r0
            sk.u.b(r5)     // Catch:{ all -> 0x002d }
            goto L_0x0051
        L_0x002d:
            r5 = move-exception
            goto L_0x0047
        L_0x002f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0037:
            sk.u.b(r5)
            r0.f228q = r4     // Catch:{ all -> 0x0045 }
            r0.f231t = r3     // Catch:{ all -> 0x0045 }
            java.lang.Object r5 = r4.t(r0)     // Catch:{ all -> 0x0045 }
            if (r5 != r1) goto L_0x0051
            return r1
        L_0x0045:
            r5 = move-exception
            r0 = r4
        L_0x0047:
            on.x<a2.n<T>> r0 = r0.f171h
            a2.j r1 = new a2.j
            r1.<init>(r5)
            r0.setValue(r1)
        L_0x0051:
            kotlin.Unit r5 = kotlin.Unit.f39065a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.m.v(kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0064, code lost:
        r6 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0069, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        al.c.a(r2, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x006d, code lost:
        throw r1;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:24:0x0060, B:30:0x0068] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object w(kotlin.coroutines.d<? super T> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof a2.m.n
            if (r0 == 0) goto L_0x0013
            r0 = r6
            a2.m$n r0 = (a2.m.n) r0
            int r1 = r0.f237v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f237v = r1
            goto L_0x0018
        L_0x0013:
            a2.m$n r0 = new a2.m$n
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f235t
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f237v
            r3 = 1
            if (r2 == 0) goto L_0x003f
            if (r2 != r3) goto L_0x0037
            java.lang.Object r1 = r0.f234s
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.Object r2 = r0.f233r
            java.io.Closeable r2 = (java.io.Closeable) r2
            java.lang.Object r0 = r0.f232q
            a2.m r0 = (a2.m) r0
            sk.u.b(r6)     // Catch:{ all -> 0x0035 }
            goto L_0x0060
        L_0x0035:
            r6 = move-exception
            goto L_0x0068
        L_0x0037:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x003f:
            sk.u.b(r6)
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x006e }
            java.io.File r6 = r5.q()     // Catch:{ FileNotFoundException -> 0x006e }
            r2.<init>(r6)     // Catch:{ FileNotFoundException -> 0x006e }
            r6 = 0
            a2.k<T> r4 = r5.f165b     // Catch:{ all -> 0x0066 }
            r0.f232q = r5     // Catch:{ all -> 0x0066 }
            r0.f233r = r2     // Catch:{ all -> 0x0066 }
            r0.f234s = r6     // Catch:{ all -> 0x0066 }
            r0.f237v = r3     // Catch:{ all -> 0x0066 }
            java.lang.Object r0 = r4.b(r2, r0)     // Catch:{ all -> 0x0066 }
            if (r0 != r1) goto L_0x005d
            return r1
        L_0x005d:
            r1 = r6
            r6 = r0
            r0 = r5
        L_0x0060:
            al.c.a(r2, r1)     // Catch:{ FileNotFoundException -> 0x0064 }
            return r6
        L_0x0064:
            r6 = move-exception
            goto L_0x0070
        L_0x0066:
            r6 = move-exception
            r0 = r5
        L_0x0068:
            throw r6     // Catch:{ all -> 0x0069 }
        L_0x0069:
            r1 = move-exception
            al.c.a(r2, r6)     // Catch:{ FileNotFoundException -> 0x0064 }
            throw r1     // Catch:{ FileNotFoundException -> 0x0064 }
        L_0x006e:
            r6 = move-exception
            r0 = r5
        L_0x0070:
            java.io.File r1 = r0.q()
            boolean r1 = r1.exists()
            if (r1 != 0) goto L_0x0081
            a2.k<T> r6 = r0.f165b
            java.lang.Object r6 = r6.getDefaultValue()
            return r6
        L_0x0081:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.m.w(kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0085 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object x(kotlin.coroutines.d<? super T> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof a2.m.o
            if (r0 == 0) goto L_0x0013
            r0 = r8
            a2.m$o r0 = (a2.m.o) r0
            int r1 = r0.f242u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f242u = r1
            goto L_0x0018
        L_0x0013:
            a2.m$o r0 = new a2.m$o
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f240s
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f242u
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0055
            if (r2 == r5) goto L_0x004b
            if (r2 == r4) goto L_0x003f
            if (r2 != r3) goto L_0x0037
            java.lang.Object r1 = r0.f239r
            java.lang.Object r0 = r0.f238q
            a2.a r0 = (a2.a) r0
            sk.u.b(r8)     // Catch:{ IOException -> 0x0035 }
            goto L_0x0087
        L_0x0035:
            r8 = move-exception
            goto L_0x008a
        L_0x0037:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x003f:
            java.lang.Object r2 = r0.f239r
            a2.a r2 = (a2.a) r2
            java.lang.Object r4 = r0.f238q
            a2.m r4 = (a2.m) r4
            sk.u.b(r8)
            goto L_0x0079
        L_0x004b:
            java.lang.Object r2 = r0.f238q
            a2.m r2 = (a2.m) r2
            sk.u.b(r8)     // Catch:{ a -> 0x0053 }
            goto L_0x0063
        L_0x0053:
            r8 = move-exception
            goto L_0x0066
        L_0x0055:
            sk.u.b(r8)
            r0.f238q = r7     // Catch:{ a -> 0x0064 }
            r0.f242u = r5     // Catch:{ a -> 0x0064 }
            java.lang.Object r8 = r7.w(r0)     // Catch:{ a -> 0x0064 }
            if (r8 != r1) goto L_0x0063
            return r1
        L_0x0063:
            return r8
        L_0x0064:
            r8 = move-exception
            r2 = r7
        L_0x0066:
            a2.b<T> r5 = r2.f166c
            r0.f238q = r2
            r0.f239r = r8
            r0.f242u = r4
            java.lang.Object r4 = r5.a(r8, r0)
            if (r4 != r1) goto L_0x0075
            return r1
        L_0x0075:
            r6 = r2
            r2 = r8
            r8 = r4
            r4 = r6
        L_0x0079:
            r0.f238q = r2     // Catch:{ IOException -> 0x0088 }
            r0.f239r = r8     // Catch:{ IOException -> 0x0088 }
            r0.f242u = r3     // Catch:{ IOException -> 0x0088 }
            java.lang.Object r0 = r4.z(r8, r0)     // Catch:{ IOException -> 0x0088 }
            if (r0 != r1) goto L_0x0086
            return r1
        L_0x0086:
            r1 = r8
        L_0x0087:
            return r1
        L_0x0088:
            r8 = move-exception
            r0 = r2
        L_0x008a:
            sk.f.a(r0, r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.m.x(kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object y(kotlin.jvm.functions.Function2<? super T, ? super kotlin.coroutines.d<? super T>, ? extends java.lang.Object> r8, kotlin.coroutines.CoroutineContext r9, kotlin.coroutines.d<? super T> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof a2.m.p
            if (r0 == 0) goto L_0x0013
            r0 = r10
            a2.m$p r0 = (a2.m.p) r0
            int r1 = r0.f248v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f248v = r1
            goto L_0x0018
        L_0x0013:
            a2.m$p r0 = new a2.m$p
            r0.<init>(r7, r10)
        L_0x0018:
            java.lang.Object r10 = r0.f246t
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f248v
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0049
            if (r2 == r5) goto L_0x003b
            if (r2 != r4) goto L_0x0033
            java.lang.Object r8 = r0.f244r
            java.lang.Object r9 = r0.f243q
            a2.m r9 = (a2.m) r9
            sk.u.b(r10)
            goto L_0x008e
        L_0x0033:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003b:
            java.lang.Object r8 = r0.f245s
            java.lang.Object r9 = r0.f244r
            a2.c r9 = (a2.c) r9
            java.lang.Object r2 = r0.f243q
            a2.m r2 = (a2.m) r2
            sk.u.b(r10)
            goto L_0x0073
        L_0x0049:
            sk.u.b(r10)
            on.x<a2.n<T>> r10 = r7.f171h
            java.lang.Object r10 = r10.getValue()
            a2.c r10 = (a2.c) r10
            r10.a()
            java.lang.Object r2 = r10.b()
            a2.m$q r6 = new a2.m$q
            r6.<init>(r8, r2, r3)
            r0.f243q = r7
            r0.f244r = r10
            r0.f245s = r2
            r0.f248v = r5
            java.lang.Object r8 = ln.i.g(r9, r6, r0)
            if (r8 != r1) goto L_0x006f
            return r1
        L_0x006f:
            r9 = r10
            r10 = r8
            r8 = r2
            r2 = r7
        L_0x0073:
            r9.a()
            boolean r9 = kotlin.jvm.internal.Intrinsics.a(r8, r10)
            if (r9 == 0) goto L_0x007d
            goto L_0x00a0
        L_0x007d:
            r0.f243q = r2
            r0.f244r = r10
            r0.f245s = r3
            r0.f248v = r4
            java.lang.Object r8 = r2.z(r10, r0)
            if (r8 != r1) goto L_0x008c
            return r1
        L_0x008c:
            r8 = r10
            r9 = r2
        L_0x008e:
            on.x<a2.n<T>> r9 = r9.f171h
            a2.c r10 = new a2.c
            if (r8 == 0) goto L_0x0099
            int r0 = r8.hashCode()
            goto L_0x009a
        L_0x0099:
            r0 = 0
        L_0x009a:
            r10.<init>(r8, r0)
            r9.setValue(r10)
        L_0x00a0:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.m.y(kotlin.jvm.functions.Function2, kotlin.coroutines.CoroutineContext, kotlin.coroutines.d):java.lang.Object");
    }

    public Object a(@NotNull Function2<? super T, ? super kotlin.coroutines.d<? super T>, ? extends Object> function2, @NotNull kotlin.coroutines.d<? super T> dVar) {
        ln.x b10 = z.b((y1) null, 1, (Object) null);
        this.f173j.e(new b.C0002b(function2, b10, this.f171h.getValue(), dVar.getContext()));
        return b10.L(dVar);
    }

    @NotNull
    public on.f<T> getData() {
        return this.f168e;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00c1, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:?, code lost:
        al.c.a(r2, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00c5, code lost:
        throw r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00c6, code lost:
        r8 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00c7, code lost:
        r9 = r3;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:26:0x0092, B:36:0x00c0] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a2 A[SYNTHETIC, Splitter:B:31:0x00a2] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object z(T r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof a2.m.r
            if (r0 == 0) goto L_0x0013
            r0 = r9
            a2.m$r r0 = (a2.m.r) r0
            int r1 = r0.f259x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f259x = r1
            goto L_0x0018
        L_0x0013:
            a2.m$r r0 = new a2.m$r
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.f257v
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f259x
            r3 = 1
            if (r2 == 0) goto L_0x0048
            if (r2 != r3) goto L_0x0040
            java.lang.Object r8 = r0.f256u
            java.io.FileOutputStream r8 = (java.io.FileOutputStream) r8
            java.lang.Object r1 = r0.f255t
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.Object r2 = r0.f254s
            java.io.Closeable r2 = (java.io.Closeable) r2
            java.lang.Object r3 = r0.f253r
            java.io.File r3 = (java.io.File) r3
            java.lang.Object r0 = r0.f252q
            a2.m r0 = (a2.m) r0
            sk.u.b(r9)     // Catch:{ all -> 0x003d }
            goto L_0x0089
        L_0x003d:
            r8 = move-exception
            goto L_0x00c0
        L_0x0040:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0048:
            sk.u.b(r9)
            java.io.File r9 = r7.q()
            r7.p(r9)
            java.io.File r9 = new java.io.File
            java.io.File r2 = r7.q()
            java.lang.String r2 = r2.getAbsolutePath()
            java.lang.String r4 = r7.f169f
            java.lang.String r2 = kotlin.jvm.internal.Intrinsics.i(r2, r4)
            r9.<init>(r2)
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x00c9 }
            r2.<init>(r9)     // Catch:{ IOException -> 0x00c9 }
            r4 = 0
            a2.k<T> r5 = r7.f165b     // Catch:{ all -> 0x00be }
            a2.m$c r6 = new a2.m$c     // Catch:{ all -> 0x00be }
            r6.<init>(r2)     // Catch:{ all -> 0x00be }
            r0.f252q = r7     // Catch:{ all -> 0x00be }
            r0.f253r = r9     // Catch:{ all -> 0x00be }
            r0.f254s = r2     // Catch:{ all -> 0x00be }
            r0.f255t = r4     // Catch:{ all -> 0x00be }
            r0.f256u = r2     // Catch:{ all -> 0x00be }
            r0.f259x = r3     // Catch:{ all -> 0x00be }
            java.lang.Object r8 = r5.a(r8, r6, r0)     // Catch:{ all -> 0x00be }
            if (r8 != r1) goto L_0x0085
            return r1
        L_0x0085:
            r0 = r7
            r3 = r9
            r8 = r2
            r1 = r4
        L_0x0089:
            java.io.FileDescriptor r8 = r8.getFD()     // Catch:{ all -> 0x003d }
            r8.sync()     // Catch:{ all -> 0x003d }
            kotlin.Unit r8 = kotlin.Unit.f39065a     // Catch:{ all -> 0x003d }
            al.c.a(r2, r1)     // Catch:{ IOException -> 0x00c6 }
            java.io.File r8 = r0.q()     // Catch:{ IOException -> 0x00c6 }
            boolean r8 = r3.renameTo(r8)     // Catch:{ IOException -> 0x00c6 }
            if (r8 == 0) goto L_0x00a2
            kotlin.Unit r8 = kotlin.Unit.f39065a
            return r8
        L_0x00a2:
            java.io.IOException r8 = new java.io.IOException     // Catch:{ IOException -> 0x00c6 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x00c6 }
            r9.<init>()     // Catch:{ IOException -> 0x00c6 }
            java.lang.String r0 = "Unable to rename "
            r9.append(r0)     // Catch:{ IOException -> 0x00c6 }
            r9.append(r3)     // Catch:{ IOException -> 0x00c6 }
            java.lang.String r0 = ".This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file."
            r9.append(r0)     // Catch:{ IOException -> 0x00c6 }
            java.lang.String r9 = r9.toString()     // Catch:{ IOException -> 0x00c6 }
            r8.<init>(r9)     // Catch:{ IOException -> 0x00c6 }
            throw r8     // Catch:{ IOException -> 0x00c6 }
        L_0x00be:
            r8 = move-exception
            r3 = r9
        L_0x00c0:
            throw r8     // Catch:{ all -> 0x00c1 }
        L_0x00c1:
            r9 = move-exception
            al.c.a(r2, r8)     // Catch:{ IOException -> 0x00c6 }
            throw r9     // Catch:{ IOException -> 0x00c6 }
        L_0x00c6:
            r8 = move-exception
            r9 = r3
            goto L_0x00ca
        L_0x00c9:
            r8 = move-exception
        L_0x00ca:
            boolean r0 = r9.exists()
            if (r0 == 0) goto L_0x00d3
            r9.delete()
        L_0x00d3:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.m.z(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
    }
}
