package j5;

import android.support.v4.media.session.PlaybackStateCompat;
import c5.e;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.c0;
import okio.d0;
import okio.g;
import okio.h;
import okio.p;
import okio.s;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 .2\u00060\u0001j\u0002`\u0002:\u0003\u000b\u000f\u0015B\u0017\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b,\u0010-J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\b\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u001c\u0010'\u001a\b\u0018\u00010$R\u00020\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006/"}, d2 = {"Lj5/i;", "Ljava/io/Closeable;", "Lokio/Closeable;", "", "maxResult", "m", "Lj5/i$b;", "p", "", "close", "Lokio/g;", "a", "Lokio/g;", "source", "", "b", "Ljava/lang/String;", "getBoundary", "()Ljava/lang/String;", "boundary", "Lokio/h;", "c", "Lokio/h;", "dashDashBoundary", "d", "crlfDashDashBoundary", "", "e", "I", "partCount", "", "f", "Z", "closed", "g", "noMoreParts", "Lj5/i$c;", "h", "Lj5/i$c;", "currentPart", "Lokio/s;", "i", "Lokio/s;", "afterBoundaryOptions", "<init>", "(Lokio/g;Ljava/lang/String;)V", "j", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class i implements Closeable {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final a f11787j = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final g f11788a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f11789b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final h f11790c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final h f11791d;

    /* renamed from: e  reason: collision with root package name */
    private int f11792e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f11793f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f11794g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public c f11795h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final s f11796i;

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¨\u0006\t"}, d2 = {"Lj5/i$a;", "", "Lokio/g;", "source", "", "Lc5/e;", "b", "<init>", "()V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final List<e> b(g gVar) {
            boolean z10;
            ArrayList arrayList = new ArrayList();
            while (true) {
                String Z = gVar.Z();
                boolean z11 = true;
                if (Z.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    return arrayList;
                }
                int k02 = s.k0(Z, ':', 0, false, 6, (Object) null);
                if (k02 == -1) {
                    z11 = false;
                }
                if (z11) {
                    arrayList.add(new e(s.n1(Z.substring(0, k02)).toString(), s.n1(Z.substring(k02 + 1)).toString()));
                } else {
                    throw new IllegalStateException(("Unexpected header: " + Z).toString());
                }
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001d\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0004\u001a\u00020\u0003H\u0001R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u0007\u0010\u000f¨\u0006\u0013"}, d2 = {"Lj5/i$b;", "Ljava/io/Closeable;", "Lokio/Closeable;", "", "close", "", "Lc5/e;", "a", "Ljava/util/List;", "getHeaders", "()Ljava/util/List;", "headers", "Lokio/g;", "b", "Lokio/g;", "()Lokio/g;", "body", "<init>", "(Ljava/util/List;Lokio/g;)V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
    public static final class b implements Closeable {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final List<e> f11797a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final g f11798b;

        public b(@NotNull List<e> list, @NotNull g gVar) {
            this.f11797a = list;
            this.f11798b = gVar;
        }

        @NotNull
        public final g a() {
            return this.f11798b;
        }

        public void close() {
            this.f11798b.close();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\tH\u0016¨\u0006\r"}, d2 = {"Lj5/i$c;", "Lokio/c0;", "", "close", "Lokio/e;", "sink", "", "byteCount", "read", "Lokio/d0;", "timeout", "<init>", "(Lj5/i;)V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
    private final class c implements c0 {
        public c() {
        }

        public void close() {
            if (Intrinsics.a(i.this.f11795h, this)) {
                i.this.f11795h = null;
            }
        }

        public long read(@NotNull okio.e eVar, long j10) {
            boolean z10;
            if (j10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            } else if (Intrinsics.a(i.this.f11795h, this)) {
                long a10 = i.this.m(j10);
                if (a10 == 0) {
                    return -1;
                }
                return i.this.f11788a.read(eVar, a10);
            } else {
                throw new IllegalStateException("closed".toString());
            }
        }

        @NotNull
        public d0 timeout() {
            return i.this.f11788a.timeout();
        }
    }

    public i(@NotNull g gVar, @NotNull String str) {
        this.f11788a = gVar;
        this.f11789b = str;
        this.f11790c = new okio.e().O("--").O(str).F0();
        this.f11791d = new okio.e().O("\r\n--").O(str).F0();
        s.a aVar = s.f44253d;
        h.a aVar2 = h.f44232d;
        this.f11796i = aVar.d(aVar2.d("\r\n--" + str + "--"), aVar2.d("\r\n"), aVar2.d("--"), aVar2.d(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX), aVar2.d("\t"));
    }

    /* access modifiers changed from: private */
    public final long m(long j10) {
        this.f11788a.j0((long) this.f11791d.size());
        long y10 = this.f11788a.c().y(this.f11791d);
        if (y10 == -1) {
            return Math.min(j10, (this.f11788a.c().size() - ((long) this.f11791d.size())) + 1);
        }
        return Math.min(j10, y10);
    }

    public void close() {
        if (!this.f11793f) {
            this.f11793f = true;
            this.f11795h = null;
            this.f11788a.close();
        }
    }

    public final b p() {
        if (!(!this.f11793f)) {
            throw new IllegalStateException("closed".toString());
        } else if (this.f11794g) {
            return null;
        } else {
            if (this.f11792e != 0 || !this.f11788a.P(0, this.f11790c)) {
                while (true) {
                    long m10 = m(PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                    if (m10 == 0) {
                        break;
                    }
                    this.f11788a.skip(m10);
                }
                this.f11788a.skip((long) this.f11791d.size());
            } else {
                this.f11788a.skip((long) this.f11790c.size());
            }
            boolean z10 = false;
            while (true) {
                int W0 = this.f11788a.W0(this.f11796i);
                if (W0 == -1) {
                    throw new h5.a("unexpected characters after boundary", (Throwable) null, 2, (DefaultConstructorMarker) null);
                } else if (W0 != 0) {
                    if (W0 == 1) {
                        this.f11792e++;
                        List a10 = f11787j.b(this.f11788a);
                        c cVar = new c();
                        this.f11795h = cVar;
                        return new b(a10, p.d(cVar));
                    } else if (W0 != 2) {
                        if (W0 == 3 || W0 == 4) {
                            z10 = true;
                        }
                    } else if (z10) {
                        throw new h5.a("unexpected characters after boundary", (Throwable) null, 2, (DefaultConstructorMarker) null);
                    } else if (this.f11792e != 0) {
                        this.f11794g = true;
                        return null;
                    } else {
                        throw new h5.a("expected at least 1 part", (Throwable) null, 2, (DefaultConstructorMarker) null);
                    }
                } else if (this.f11792e != 0) {
                    this.f11794g = true;
                    return null;
                } else {
                    throw new h5.a("expected at least 1 part", (Throwable) null, 2, (DefaultConstructorMarker) null);
                }
            }
        }
    }
}
