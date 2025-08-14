package com.google.android.exoplayer2.upstream.crypto;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

@Deprecated
public final class AesFlushingCipher {
    private final int blockSize;
    private final Cipher cipher;
    private final byte[] flushedBlock;
    private int pendingXorBytes;
    private final byte[] zerosBlock;

    public AesFlushingCipher(int i10, byte[] bArr, @Nullable String str, long j10) {
        this(i10, bArr, getFNV64Hash(str), j10);
    }

    private static long getFNV64Hash(@Nullable String str) {
        long j10 = 0;
        if (str == null) {
            return 0;
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            long charAt = j10 ^ ((long) str.charAt(i10));
            j10 = charAt + (charAt << 1) + (charAt << 4) + (charAt << 5) + (charAt << 7) + (charAt << 8) + (charAt << 40);
        }
        return j10;
    }

    private byte[] getInitializationVector(long j10, long j11) {
        return ByteBuffer.allocate(16).putLong(j10).putLong(j11).array();
    }

    private int nonFlushingUpdate(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        try {
            return this.cipher.update(bArr, i10, i11, bArr2, i12);
        } catch (ShortBufferException e10) {
            throw new RuntimeException(e10);
        }
    }

    public void update(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        boolean z10;
        int i13 = i10;
        do {
            int i14 = this.pendingXorBytes;
            if (i14 > 0) {
                bArr2[i12] = (byte) (bArr[i13] ^ this.flushedBlock[this.blockSize - i14]);
                i12++;
                i13++;
                this.pendingXorBytes = i14 - 1;
                i11--;
            } else {
                int nonFlushingUpdate = nonFlushingUpdate(bArr, i13, i11, bArr2, i12);
                if (i11 != nonFlushingUpdate) {
                    int i15 = i11 - nonFlushingUpdate;
                    int i16 = 0;
                    boolean z11 = true;
                    if (i15 < this.blockSize) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    Assertions.checkState(z10);
                    int i17 = i12 + nonFlushingUpdate;
                    int i18 = this.blockSize - i15;
                    this.pendingXorBytes = i18;
                    if (nonFlushingUpdate(this.zerosBlock, 0, i18, this.flushedBlock, 0) != this.blockSize) {
                        z11 = false;
                    }
                    Assertions.checkState(z11);
                    while (i16 < i15) {
                        bArr2[i17] = this.flushedBlock[i16];
                        i16++;
                        i17++;
                    }
                    return;
                }
                return;
            }
        } while (i11 != 0);
    }

    public void updateInPlace(byte[] bArr, int i10, int i11) {
        update(bArr, i10, i11, bArr, i10);
    }

    public AesFlushingCipher(int i10, byte[] bArr, long j10, long j11) {
        try {
            Cipher instance = Cipher.getInstance("AES/CTR/NoPadding");
            this.cipher = instance;
            int blockSize2 = instance.getBlockSize();
            this.blockSize = blockSize2;
            this.zerosBlock = new byte[blockSize2];
            this.flushedBlock = new byte[blockSize2];
            int i11 = (int) (j11 % ((long) blockSize2));
            instance.init(i10, new SecretKeySpec(bArr, Util.splitAtFirst(instance.getAlgorithm(), "/")[0]), new IvParameterSpec(getInitializationVector(j10, j11 / ((long) blockSize2))));
            if (i11 != 0) {
                updateInPlace(new byte[i11], 0, i11);
            }
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e10) {
            throw new RuntimeException(e10);
        }
    }
}
