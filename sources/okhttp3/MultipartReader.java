package okhttp3;

import android.support.v4.media.session.PlaybackStateCompat;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http1.HeadersReader;
import okio.c0;
import okio.d0;
import okio.e;
import okio.g;
import okio.h;
import okio.p;
import okio.s;
import org.jetbrains.annotations.NotNull;

public final class MultipartReader implements Closeable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final s afterBoundaryOptions;
    @NotNull
    private final String boundary;
    private boolean closed;
    @NotNull
    private final h crlfDashDashBoundary;
    /* access modifiers changed from: private */
    public PartSource currentPart;
    @NotNull
    private final h dashDashBoundary;
    private boolean noMoreParts;
    private int partCount;
    /* access modifiers changed from: private */
    @NotNull
    public final g source;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final s getAfterBoundaryOptions() {
            return MultipartReader.afterBoundaryOptions;
        }
    }

    public static final class Part implements Closeable {
        @NotNull
        private final g body;
        @NotNull
        private final Headers headers;

        public Part(@NotNull Headers headers2, @NotNull g gVar) {
            this.headers = headers2;
            this.body = gVar;
        }

        @NotNull
        public final g body() {
            return this.body;
        }

        public void close() {
            this.body.close();
        }

        @NotNull
        public final Headers headers() {
            return this.headers;
        }
    }

    private final class PartSource implements c0 {
        @NotNull
        private final d0 timeout = new d0();

        public PartSource() {
        }

        public void close() {
            if (Intrinsics.a(MultipartReader.this.currentPart, this)) {
                MultipartReader.this.currentPart = null;
            }
        }

        public long read(@NotNull e eVar, long j10) {
            boolean z10;
            long j11;
            long j12;
            e eVar2 = eVar;
            long j13 = j10;
            if (j13 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw new IllegalArgumentException(("byteCount < 0: " + j13).toString());
            } else if (Intrinsics.a(MultipartReader.this.currentPart, this)) {
                d0 timeout2 = MultipartReader.this.source.timeout();
                d0 d0Var = this.timeout;
                MultipartReader multipartReader = MultipartReader.this;
                long timeoutNanos = timeout2.timeoutNanos();
                long a10 = d0.Companion.a(d0Var.timeoutNanos(), timeout2.timeoutNanos());
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                timeout2.timeout(a10, timeUnit);
                if (timeout2.hasDeadline()) {
                    long deadlineNanoTime = timeout2.deadlineNanoTime();
                    if (d0Var.hasDeadline()) {
                        timeout2.deadlineNanoTime(Math.min(timeout2.deadlineNanoTime(), d0Var.deadlineNanoTime()));
                    }
                    try {
                        long access$currentPartBytesRemaining = multipartReader.currentPartBytesRemaining(j13);
                        if (access$currentPartBytesRemaining == 0) {
                            j12 = -1;
                        } else {
                            j12 = multipartReader.source.read(eVar2, access$currentPartBytesRemaining);
                        }
                        timeout2.timeout(timeoutNanos, timeUnit);
                        if (d0Var.hasDeadline()) {
                            timeout2.deadlineNanoTime(deadlineNanoTime);
                        }
                        return j12;
                    } catch (Throwable th2) {
                        timeout2.timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                        if (d0Var.hasDeadline()) {
                            timeout2.deadlineNanoTime(deadlineNanoTime);
                        }
                        throw th2;
                    }
                } else {
                    if (d0Var.hasDeadline()) {
                        timeout2.deadlineNanoTime(d0Var.deadlineNanoTime());
                    }
                    try {
                        long access$currentPartBytesRemaining2 = multipartReader.currentPartBytesRemaining(j13);
                        if (access$currentPartBytesRemaining2 == 0) {
                            j11 = -1;
                        } else {
                            j11 = multipartReader.source.read(eVar2, access$currentPartBytesRemaining2);
                        }
                        timeout2.timeout(timeoutNanos, timeUnit);
                        if (d0Var.hasDeadline()) {
                            timeout2.clearDeadline();
                        }
                        return j11;
                    } catch (Throwable th3) {
                        timeout2.timeout(timeoutNanos, TimeUnit.NANOSECONDS);
                        if (d0Var.hasDeadline()) {
                            timeout2.clearDeadline();
                        }
                        throw th3;
                    }
                }
            } else {
                throw new IllegalStateException("closed".toString());
            }
        }

        @NotNull
        public d0 timeout() {
            return this.timeout;
        }
    }

    static {
        s.a aVar = s.f44253d;
        h.a aVar2 = h.f44232d;
        afterBoundaryOptions = aVar.d(aVar2.d("\r\n"), aVar2.d("--"), aVar2.d(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX), aVar2.d("\t"));
    }

    public MultipartReader(@NotNull g gVar, @NotNull String str) throws IOException {
        this.source = gVar;
        this.boundary = str;
        this.dashDashBoundary = new e().O("--").O(str).F0();
        this.crlfDashDashBoundary = new e().O("\r\n--").O(str).F0();
    }

    /* access modifiers changed from: private */
    public final long currentPartBytesRemaining(long j10) {
        this.source.j0((long) this.crlfDashDashBoundary.size());
        long y10 = this.source.c().y(this.crlfDashDashBoundary);
        if (y10 == -1) {
            return Math.min(j10, (this.source.c().size() - ((long) this.crlfDashDashBoundary.size())) + 1);
        }
        return Math.min(j10, y10);
    }

    @NotNull
    public final String boundary() {
        return this.boundary;
    }

    public void close() throws IOException {
        if (!this.closed) {
            this.closed = true;
            this.currentPart = null;
            this.source.close();
        }
    }

    public final Part nextPart() throws IOException {
        if (!(!this.closed)) {
            throw new IllegalStateException("closed".toString());
        } else if (this.noMoreParts) {
            return null;
        } else {
            if (this.partCount != 0 || !this.source.P(0, this.dashDashBoundary)) {
                while (true) {
                    long currentPartBytesRemaining = currentPartBytesRemaining(PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                    if (currentPartBytesRemaining == 0) {
                        break;
                    }
                    this.source.skip(currentPartBytesRemaining);
                }
                this.source.skip((long) this.crlfDashDashBoundary.size());
            } else {
                this.source.skip((long) this.dashDashBoundary.size());
            }
            boolean z10 = false;
            while (true) {
                int W0 = this.source.W0(afterBoundaryOptions);
                if (W0 == -1) {
                    throw new ProtocolException("unexpected characters after boundary");
                } else if (W0 == 0) {
                    this.partCount++;
                    Headers readHeaders = new HeadersReader(this.source).readHeaders();
                    PartSource partSource = new PartSource();
                    this.currentPart = partSource;
                    return new Part(readHeaders, p.d(partSource));
                } else if (W0 != 1) {
                    if (W0 == 2 || W0 == 3) {
                        z10 = true;
                    }
                } else if (z10) {
                    throw new ProtocolException("unexpected characters after boundary");
                } else if (this.partCount != 0) {
                    this.noMoreParts = true;
                    return null;
                } else {
                    throw new ProtocolException("expected at least 1 part");
                }
            }
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MultipartReader(@org.jetbrains.annotations.NotNull okhttp3.ResponseBody r3) throws java.io.IOException {
        /*
            r2 = this;
            okio.g r0 = r3.source()
            okhttp3.MediaType r3 = r3.contentType()
            if (r3 == 0) goto L_0x0016
            java.lang.String r1 = "boundary"
            java.lang.String r3 = r3.parameter(r1)
            if (r3 == 0) goto L_0x0016
            r2.<init>(r0, r3)
            return
        L_0x0016:
            java.net.ProtocolException r3 = new java.net.ProtocolException
            java.lang.String r0 = "expected the Content-Type to have a boundary parameter"
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.MultipartReader.<init>(okhttp3.ResponseBody):void");
    }
}
