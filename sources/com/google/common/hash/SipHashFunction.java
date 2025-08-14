package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;

@ElementTypesAreNonnullByDefault
@Immutable
final class SipHashFunction extends AbstractHashFunction implements Serializable {
    static final HashFunction SIP_HASH_24 = new SipHashFunction(2, 4, 506097522914230528L, 1084818905618843912L);
    private static final long serialVersionUID = 0;

    /* renamed from: c  reason: collision with root package name */
    private final int f17667c;

    /* renamed from: d  reason: collision with root package name */
    private final int f17668d;

    /* renamed from: k0  reason: collision with root package name */
    private final long f17669k0;

    /* renamed from: k1  reason: collision with root package name */
    private final long f17670k1;

    private static final class SipHasher extends AbstractStreamingHasher {
        private static final int CHUNK_SIZE = 8;

        /* renamed from: b  reason: collision with root package name */
        private long f17671b = 0;

        /* renamed from: c  reason: collision with root package name */
        private final int f17672c;

        /* renamed from: d  reason: collision with root package name */
        private final int f17673d;
        private long finalM = 0;

        /* renamed from: v0  reason: collision with root package name */
        private long f17674v0;

        /* renamed from: v1  reason: collision with root package name */
        private long f17675v1;

        /* renamed from: v2  reason: collision with root package name */
        private long f17676v2;

        /* renamed from: v3  reason: collision with root package name */
        private long f17677v3;

        SipHasher(int i10, int i11, long j10, long j11) {
            super(8);
            this.f17672c = i10;
            this.f17673d = i11;
            this.f17674v0 = 8317987319222330741L ^ j10;
            this.f17675v1 = 7237128888997146477L ^ j11;
            this.f17676v2 = 7816392313619706465L ^ j10;
            this.f17677v3 = 8387220255154660723L ^ j11;
        }

        private void processM(long j10) {
            this.f17677v3 ^= j10;
            sipRound(this.f17672c);
            this.f17674v0 = j10 ^ this.f17674v0;
        }

        private void sipRound(int i10) {
            for (int i11 = 0; i11 < i10; i11++) {
                long j10 = this.f17674v0;
                long j11 = this.f17675v1;
                this.f17674v0 = j10 + j11;
                this.f17676v2 += this.f17677v3;
                this.f17675v1 = Long.rotateLeft(j11, 13);
                long rotateLeft = Long.rotateLeft(this.f17677v3, 16);
                long j12 = this.f17675v1;
                long j13 = this.f17674v0;
                this.f17675v1 = j12 ^ j13;
                this.f17677v3 = rotateLeft ^ this.f17676v2;
                long rotateLeft2 = Long.rotateLeft(j13, 32);
                long j14 = this.f17676v2;
                long j15 = this.f17675v1;
                this.f17676v2 = j14 + j15;
                this.f17674v0 = rotateLeft2 + this.f17677v3;
                this.f17675v1 = Long.rotateLeft(j15, 17);
                long rotateLeft3 = Long.rotateLeft(this.f17677v3, 21);
                long j16 = this.f17675v1;
                long j17 = this.f17676v2;
                this.f17675v1 = j16 ^ j17;
                this.f17677v3 = rotateLeft3 ^ this.f17674v0;
                this.f17676v2 = Long.rotateLeft(j17, 32);
            }
        }

        /* access modifiers changed from: protected */
        public HashCode makeHash() {
            long j10 = this.finalM ^ (this.f17671b << 56);
            this.finalM = j10;
            processM(j10);
            this.f17676v2 ^= 255;
            sipRound(this.f17673d);
            return HashCode.fromLong(((this.f17674v0 ^ this.f17675v1) ^ this.f17676v2) ^ this.f17677v3);
        }

        /* access modifiers changed from: protected */
        public void process(ByteBuffer byteBuffer) {
            this.f17671b += 8;
            processM(byteBuffer.getLong());
        }

        /* access modifiers changed from: protected */
        public void processRemaining(ByteBuffer byteBuffer) {
            this.f17671b += (long) byteBuffer.remaining();
            int i10 = 0;
            while (byteBuffer.hasRemaining()) {
                this.finalM ^= (((long) byteBuffer.get()) & 255) << i10;
                i10 += 8;
            }
        }
    }

    SipHashFunction(int i10, int i11, long j10, long j11) {
        boolean z10;
        boolean z11 = true;
        if (i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10, "The number of SipRound iterations (c=%s) during Compression must be positive.", i10);
        Preconditions.checkArgument(i11 <= 0 ? false : z11, "The number of SipRound iterations (d=%s) during Finalization must be positive.", i11);
        this.f17667c = i10;
        this.f17668d = i11;
        this.f17669k0 = j10;
        this.f17670k1 = j11;
    }

    public int bits() {
        return 64;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SipHashFunction)) {
            return false;
        }
        SipHashFunction sipHashFunction = (SipHashFunction) obj;
        if (this.f17667c == sipHashFunction.f17667c && this.f17668d == sipHashFunction.f17668d && this.f17669k0 == sipHashFunction.f17669k0 && this.f17670k1 == sipHashFunction.f17670k1) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (int) ((((long) ((SipHashFunction.class.hashCode() ^ this.f17667c) ^ this.f17668d)) ^ this.f17669k0) ^ this.f17670k1);
    }

    public Hasher newHasher() {
        return new SipHasher(this.f17667c, this.f17668d, this.f17669k0, this.f17670k1);
    }

    public String toString() {
        int i10 = this.f17667c;
        int i11 = this.f17668d;
        long j10 = this.f17669k0;
        long j11 = this.f17670k1;
        StringBuilder sb2 = new StringBuilder(81);
        sb2.append("Hashing.sipHash");
        sb2.append(i10);
        sb2.append(i11);
        sb2.append("(");
        sb2.append(j10);
        sb2.append(", ");
        sb2.append(j11);
        sb2.append(")");
        return sb2.toString();
    }
}
