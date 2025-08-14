package okhttp3.internal.cache2;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okio.c0;
import okio.d0;
import okio.e;
import okio.h;
import org.jetbrains.annotations.NotNull;

public final class Relay {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final long FILE_HEADER_SIZE = 32;
    @NotNull
    public static final h PREFIX_CLEAN;
    @NotNull
    public static final h PREFIX_DIRTY;
    private static final int SOURCE_FILE = 2;
    private static final int SOURCE_UPSTREAM = 1;
    @NotNull
    private final e buffer;
    private final long bufferMaxSize;
    private boolean complete;
    private RandomAccessFile file;
    @NotNull
    private final h metadata;
    private int sourceCount;
    private c0 upstream;
    @NotNull
    private final e upstreamBuffer;
    private long upstreamPos;
    private Thread upstreamReader;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Relay edit(@NotNull File file, @NotNull c0 c0Var, @NotNull h hVar, long j10) throws IOException {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            Relay relay = new Relay(randomAccessFile, c0Var, 0, hVar, j10, (DefaultConstructorMarker) null);
            randomAccessFile.setLength(0);
            relay.writeHeader(Relay.PREFIX_DIRTY, -1, -1);
            return relay;
        }

        @NotNull
        public final Relay read(@NotNull File file) throws IOException {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            FileOperator fileOperator = new FileOperator(randomAccessFile.getChannel());
            e eVar = new e();
            fileOperator.read(0, eVar, 32);
            h hVar = Relay.PREFIX_CLEAN;
            if (Intrinsics.a(eVar.n0((long) hVar.size()), hVar)) {
                long readLong = eVar.readLong();
                long readLong2 = eVar.readLong();
                e eVar2 = new e();
                fileOperator.read(readLong + 32, eVar2, readLong2);
                return new Relay(randomAccessFile, (c0) null, readLong, eVar2.F0(), 0, (DefaultConstructorMarker) null);
            }
            throw new IOException("unreadable cache file");
        }
    }

    public final class RelaySource implements c0 {
        private FileOperator fileOperator;
        private long sourcePos;
        @NotNull
        private final d0 timeout = new d0();

        public RelaySource() {
            this.fileOperator = new FileOperator(Relay.this.getFile().getChannel());
        }

        public void close() throws IOException {
            if (this.fileOperator != null) {
                RandomAccessFile randomAccessFile = null;
                this.fileOperator = null;
                Relay relay = Relay.this;
                synchronized (relay) {
                    relay.setSourceCount(relay.getSourceCount() - 1);
                    if (relay.getSourceCount() == 0) {
                        RandomAccessFile file = relay.getFile();
                        relay.setFile((RandomAccessFile) null);
                        randomAccessFile = file;
                    }
                    Unit unit = Unit.f39065a;
                }
                if (randomAccessFile != null) {
                    Util.closeQuietly((Closeable) randomAccessFile);
                }
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:19:0x003a, code lost:
            r6 = r5.getUpstreamPos() - r5.getBuffer().size();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x004b, code lost:
            if (r1.sourcePos >= r6) goto L_0x0135;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x004d, code lost:
            r4 = 2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0051, code lost:
            if (r4 != 2) goto L_0x0072;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0053, code lost:
            r2 = java.lang.Math.min(r2, r1.this$0.getUpstreamPos() - r1.sourcePos);
            r1.fileOperator.read(r1.sourcePos + 32, r19, r2);
            r1.sourcePos += r2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0071, code lost:
            return r2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
            r7 = r1.this$0.getUpstream().read(r1.this$0.getUpstreamBuffer(), r1.this$0.getBufferMaxSize());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x008b, code lost:
            if (r7 != -1) goto L_0x00a6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x008d, code lost:
            r0 = r1.this$0;
            r0.commit(r0.getUpstreamPos());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x0096, code lost:
            r2 = r1.this$0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x0098, code lost:
            monitor-enter(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
            r2.setUpstreamReader((java.lang.Thread) null);
            r2.notifyAll();
            r0 = kotlin.Unit.f39065a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x00a1, code lost:
            monitor-exit(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x00a2, code lost:
            return -1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:?, code lost:
            r2 = java.lang.Math.min(r7, r2);
            r1.this$0.getUpstreamBuffer().u(r19, 0, r2);
            r1.sourcePos += r2;
            r1.fileOperator.write(r1.this$0.getUpstreamPos() + 32, r1.this$0.getUpstreamBuffer().clone(), r7);
            r5 = r1.this$0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x00d8, code lost:
            monitor-enter(r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:46:?, code lost:
            r5.getBuffer().write(r5.getUpstreamBuffer(), r7);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:47:0x00f2, code lost:
            if (r5.getBuffer().size() <= r5.getBufferMaxSize()) goto L_0x0108;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:48:0x00f4, code lost:
            r5.getBuffer().skip(r5.getBuffer().size() - r5.getBufferMaxSize());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:49:0x0108, code lost:
            r5.setUpstreamPos(r5.getUpstreamPos() + r7);
            r0 = kotlin.Unit.f39065a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
            monitor-exit(r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:52:0x0113, code lost:
            r5 = r1.this$0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:53:0x0115, code lost:
            monitor-enter(r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:55:?, code lost:
            r5.setUpstreamReader((java.lang.Thread) null);
            r5.notifyAll();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:56:0x011c, code lost:
            monitor-exit(r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:57:0x011d, code lost:
            return r2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:65:0x0124, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:66:0x0125, code lost:
            r2 = r1.this$0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:67:0x0127, code lost:
            monitor-enter(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:69:?, code lost:
            r2.setUpstreamReader((java.lang.Thread) null);
            r2.notifyAll();
            r3 = kotlin.Unit.f39065a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:71:0x0131, code lost:
            throw r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:76:?, code lost:
            r2 = java.lang.Math.min(r2, r5.getUpstreamPos() - r1.sourcePos);
            r5.getBuffer().u(r19, r1.sourcePos - r6, r2);
            r1.sourcePos += r2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:78:0x0154, code lost:
            return r2;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public long read(@org.jetbrains.annotations.NotNull okio.e r19, long r20) throws java.io.IOException {
            /*
                r18 = this;
                r1 = r18
                r2 = r20
                okhttp3.internal.cache2.FileOperator r0 = r1.fileOperator
                r4 = 1
                if (r0 == 0) goto L_0x000b
                r0 = 1
                goto L_0x000c
            L_0x000b:
                r0 = 0
            L_0x000c:
                if (r0 == 0) goto L_0x0158
                okhttp3.internal.cache2.Relay r5 = okhttp3.internal.cache2.Relay.this
                monitor-enter(r5)
            L_0x0011:
                long r6 = r5.getUpstreamPos()     // Catch:{ all -> 0x0155 }
                long r8 = r1.sourcePos     // Catch:{ all -> 0x0155 }
                r0 = 2
                r10 = -1
                int r12 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                if (r12 != 0) goto L_0x003a
                boolean r6 = r5.getComplete()     // Catch:{ all -> 0x0155 }
                if (r6 == 0) goto L_0x0026
                monitor-exit(r5)
                return r10
            L_0x0026:
                java.lang.Thread r6 = r5.getUpstreamReader()     // Catch:{ all -> 0x0155 }
                if (r6 == 0) goto L_0x0032
                okio.d0 r0 = r1.timeout     // Catch:{ all -> 0x0155 }
                r0.waitUntilNotified(r5)     // Catch:{ all -> 0x0155 }
                goto L_0x0011
            L_0x0032:
                java.lang.Thread r6 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0155 }
                r5.setUpstreamReader(r6)     // Catch:{ all -> 0x0155 }
                goto L_0x004e
            L_0x003a:
                long r6 = r5.getUpstreamPos()     // Catch:{ all -> 0x0155 }
                okio.e r4 = r5.getBuffer()     // Catch:{ all -> 0x0155 }
                long r8 = r4.size()     // Catch:{ all -> 0x0155 }
                long r6 = r6 - r8
                long r8 = r1.sourcePos     // Catch:{ all -> 0x0155 }
                int r4 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                if (r4 >= 0) goto L_0x0135
                r4 = 2
            L_0x004e:
                monitor-exit(r5)
                r5 = 32
                if (r4 != r0) goto L_0x0072
                okhttp3.internal.cache2.Relay r0 = okhttp3.internal.cache2.Relay.this
                long r7 = r0.getUpstreamPos()
                long r9 = r1.sourcePos
                long r7 = r7 - r9
                long r2 = java.lang.Math.min(r2, r7)
                okhttp3.internal.cache2.FileOperator r9 = r1.fileOperator
                long r7 = r1.sourcePos
                long r10 = r7 + r5
                r12 = r19
                r13 = r2
                r9.read(r10, r12, r13)
                long r4 = r1.sourcePos
                long r4 = r4 + r2
                r1.sourcePos = r4
                return r2
            L_0x0072:
                r4 = 0
                okhttp3.internal.cache2.Relay r0 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0124 }
                okio.c0 r0 = r0.getUpstream()     // Catch:{ all -> 0x0124 }
                okhttp3.internal.cache2.Relay r7 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0124 }
                okio.e r7 = r7.getUpstreamBuffer()     // Catch:{ all -> 0x0124 }
                okhttp3.internal.cache2.Relay r8 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0124 }
                long r8 = r8.getBufferMaxSize()     // Catch:{ all -> 0x0124 }
                long r7 = r0.read(r7, r8)     // Catch:{ all -> 0x0124 }
                int r0 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
                if (r0 != 0) goto L_0x00a6
                okhttp3.internal.cache2.Relay r0 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0124 }
                long r2 = r0.getUpstreamPos()     // Catch:{ all -> 0x0124 }
                r0.commit(r2)     // Catch:{ all -> 0x0124 }
                okhttp3.internal.cache2.Relay r2 = okhttp3.internal.cache2.Relay.this
                monitor-enter(r2)
                r2.setUpstreamReader(r4)     // Catch:{ all -> 0x00a3 }
                r2.notifyAll()     // Catch:{ all -> 0x00a3 }
                kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x00a3 }
                monitor-exit(r2)
                return r10
            L_0x00a3:
                r0 = move-exception
                monitor-exit(r2)
                throw r0
            L_0x00a6:
                long r2 = java.lang.Math.min(r7, r2)     // Catch:{ all -> 0x0124 }
                okhttp3.internal.cache2.Relay r0 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0124 }
                okio.e r9 = r0.getUpstreamBuffer()     // Catch:{ all -> 0x0124 }
                r11 = 0
                r10 = r19
                r13 = r2
                r9.u(r10, r11, r13)     // Catch:{ all -> 0x0124 }
                long r9 = r1.sourcePos     // Catch:{ all -> 0x0124 }
                long r9 = r9 + r2
                r1.sourcePos = r9     // Catch:{ all -> 0x0124 }
                okhttp3.internal.cache2.FileOperator r12 = r1.fileOperator     // Catch:{ all -> 0x0124 }
                okhttp3.internal.cache2.Relay r0 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0124 }
                long r9 = r0.getUpstreamPos()     // Catch:{ all -> 0x0124 }
                long r13 = r9 + r5
                okhttp3.internal.cache2.Relay r0 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0124 }
                okio.e r0 = r0.getUpstreamBuffer()     // Catch:{ all -> 0x0124 }
                okio.e r15 = r0.clone()     // Catch:{ all -> 0x0124 }
                r16 = r7
                r12.write(r13, r15, r16)     // Catch:{ all -> 0x0124 }
                okhttp3.internal.cache2.Relay r5 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0124 }
                monitor-enter(r5)     // Catch:{ all -> 0x0124 }
                okio.e r0 = r5.getBuffer()     // Catch:{ all -> 0x0121 }
                okio.e r6 = r5.getUpstreamBuffer()     // Catch:{ all -> 0x0121 }
                r0.write(r6, r7)     // Catch:{ all -> 0x0121 }
                okio.e r0 = r5.getBuffer()     // Catch:{ all -> 0x0121 }
                long r9 = r0.size()     // Catch:{ all -> 0x0121 }
                long r11 = r5.getBufferMaxSize()     // Catch:{ all -> 0x0121 }
                int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                if (r0 <= 0) goto L_0x0108
                okio.e r0 = r5.getBuffer()     // Catch:{ all -> 0x0121 }
                okio.e r6 = r5.getBuffer()     // Catch:{ all -> 0x0121 }
                long r9 = r6.size()     // Catch:{ all -> 0x0121 }
                long r11 = r5.getBufferMaxSize()     // Catch:{ all -> 0x0121 }
                long r9 = r9 - r11
                r0.skip(r9)     // Catch:{ all -> 0x0121 }
            L_0x0108:
                long r9 = r5.getUpstreamPos()     // Catch:{ all -> 0x0121 }
                long r9 = r9 + r7
                r5.setUpstreamPos(r9)     // Catch:{ all -> 0x0121 }
                kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0121 }
                monitor-exit(r5)     // Catch:{ all -> 0x0124 }
                okhttp3.internal.cache2.Relay r5 = okhttp3.internal.cache2.Relay.this
                monitor-enter(r5)
                r5.setUpstreamReader(r4)     // Catch:{ all -> 0x011e }
                r5.notifyAll()     // Catch:{ all -> 0x011e }
                monitor-exit(r5)
                return r2
            L_0x011e:
                r0 = move-exception
                monitor-exit(r5)
                throw r0
            L_0x0121:
                r0 = move-exception
                monitor-exit(r5)     // Catch:{ all -> 0x0124 }
                throw r0     // Catch:{ all -> 0x0124 }
            L_0x0124:
                r0 = move-exception
                okhttp3.internal.cache2.Relay r2 = okhttp3.internal.cache2.Relay.this
                monitor-enter(r2)
                r2.setUpstreamReader(r4)     // Catch:{ all -> 0x0132 }
                r2.notifyAll()     // Catch:{ all -> 0x0132 }
                kotlin.Unit r3 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0132 }
                monitor-exit(r2)
                throw r0
            L_0x0132:
                r0 = move-exception
                monitor-exit(r2)
                throw r0
            L_0x0135:
                long r8 = r5.getUpstreamPos()     // Catch:{ all -> 0x0155 }
                long r10 = r1.sourcePos     // Catch:{ all -> 0x0155 }
                long r8 = r8 - r10
                long r2 = java.lang.Math.min(r2, r8)     // Catch:{ all -> 0x0155 }
                okio.e r10 = r5.getBuffer()     // Catch:{ all -> 0x0155 }
                long r8 = r1.sourcePos     // Catch:{ all -> 0x0155 }
                long r12 = r8 - r6
                r11 = r19
                r14 = r2
                r10.u(r11, r12, r14)     // Catch:{ all -> 0x0155 }
                long r6 = r1.sourcePos     // Catch:{ all -> 0x0155 }
                long r6 = r6 + r2
                r1.sourcePos = r6     // Catch:{ all -> 0x0155 }
                monitor-exit(r5)
                return r2
            L_0x0155:
                r0 = move-exception
                monitor-exit(r5)
                throw r0
            L_0x0158:
                java.lang.String r0 = "Check failed."
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r0 = r0.toString()
                r2.<init>(r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache2.Relay.RelaySource.read(okio.e, long):long");
        }

        @NotNull
        public d0 timeout() {
            return this.timeout;
        }
    }

    static {
        h.a aVar = h.f44232d;
        PREFIX_CLEAN = aVar.d("OkHttp cache v1\n");
        PREFIX_DIRTY = aVar.d("OkHttp DIRTY :(\n");
    }

    private Relay(RandomAccessFile randomAccessFile, c0 c0Var, long j10, h hVar, long j11) {
        boolean z10;
        this.file = randomAccessFile;
        this.upstream = c0Var;
        this.upstreamPos = j10;
        this.metadata = hVar;
        this.bufferMaxSize = j11;
        this.upstreamBuffer = new e();
        if (this.upstream == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.complete = z10;
        this.buffer = new e();
    }

    public /* synthetic */ Relay(RandomAccessFile randomAccessFile, c0 c0Var, long j10, h hVar, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(randomAccessFile, c0Var, j10, hVar, j11);
    }

    /* access modifiers changed from: private */
    public final void writeHeader(h hVar, long j10, long j11) throws IOException {
        boolean z10;
        e eVar = new e();
        eVar.O0(hVar);
        eVar.h1(j10);
        eVar.h1(j11);
        if (eVar.size() == 32) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            new FileOperator(this.file.getChannel()).write(0, eVar, 32);
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private final void writeMetadata(long j10) throws IOException {
        e eVar = new e();
        eVar.O0(this.metadata);
        new FileOperator(this.file.getChannel()).write(32 + j10, eVar, (long) this.metadata.size());
    }

    public final void commit(long j10) throws IOException {
        writeMetadata(j10);
        this.file.getChannel().force(false);
        writeHeader(PREFIX_CLEAN, j10, (long) this.metadata.size());
        this.file.getChannel().force(false);
        synchronized (this) {
            this.complete = true;
            Unit unit = Unit.f39065a;
        }
        c0 c0Var = this.upstream;
        if (c0Var != null) {
            Util.closeQuietly((Closeable) c0Var);
        }
        this.upstream = null;
    }

    @NotNull
    public final e getBuffer() {
        return this.buffer;
    }

    public final long getBufferMaxSize() {
        return this.bufferMaxSize;
    }

    public final boolean getComplete() {
        return this.complete;
    }

    public final RandomAccessFile getFile() {
        return this.file;
    }

    public final int getSourceCount() {
        return this.sourceCount;
    }

    public final c0 getUpstream() {
        return this.upstream;
    }

    @NotNull
    public final e getUpstreamBuffer() {
        return this.upstreamBuffer;
    }

    public final long getUpstreamPos() {
        return this.upstreamPos;
    }

    public final Thread getUpstreamReader() {
        return this.upstreamReader;
    }

    public final boolean isClosed() {
        return this.file == null;
    }

    @NotNull
    public final h metadata() {
        return this.metadata;
    }

    public final c0 newSource() {
        synchronized (this) {
            if (this.file == null) {
                return null;
            }
            this.sourceCount++;
            return new RelaySource();
        }
    }

    public final void setComplete(boolean z10) {
        this.complete = z10;
    }

    public final void setFile(RandomAccessFile randomAccessFile) {
        this.file = randomAccessFile;
    }

    public final void setSourceCount(int i10) {
        this.sourceCount = i10;
    }

    public final void setUpstream(c0 c0Var) {
        this.upstream = c0Var;
    }

    public final void setUpstreamPos(long j10) {
        this.upstreamPos = j10;
    }

    public final void setUpstreamReader(Thread thread) {
        this.upstreamReader = thread;
    }
}
