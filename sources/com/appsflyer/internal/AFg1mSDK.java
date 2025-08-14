package com.appsflyer.internal;

import com.google.common.primitives.UnsignedBytes;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class AFg1mSDK extends FilterInputStream {
    private long[] AFInAppEventParameterName;
    private long[] AFInAppEventType;
    private short AFKeystoreWrapper;
    private int afDebugLog = Integer.MAX_VALUE;
    private int afErrorLog;
    private int afRDLog;
    private final int valueOf;
    private byte[] values;

    public AFg1mSDK(InputStream inputStream, int i10, int i11, short s10, int i12, int i13) throws IOException {
        super(inputStream);
        int min = Math.min(Math.max(s10, 4), 8);
        this.valueOf = min;
        this.values = new byte[min];
        this.AFInAppEventParameterName = new long[4];
        this.AFInAppEventType = new long[4];
        this.afErrorLog = min;
        this.afRDLog = min;
        this.AFInAppEventParameterName = AFg1nSDK.AFInAppEventParameterName(i10 ^ i13, min ^ i13);
        this.AFInAppEventType = AFg1nSDK.AFInAppEventParameterName(i11 ^ i13, i12 ^ i13);
    }

    private int AFInAppEventParameterName() throws IOException {
        int read;
        int i10;
        if (this.afDebugLog == Integer.MAX_VALUE) {
            this.afDebugLog = this.in.read();
        }
        if (this.afErrorLog == this.valueOf) {
            byte[] bArr = this.values;
            int i11 = this.afDebugLog;
            bArr[0] = (byte) i11;
            if (i11 >= 0) {
                int i12 = 1;
                do {
                    read = this.in.read(this.values, i12, this.valueOf - i12);
                    if (read <= 0 || (i12 = i12 + read) >= this.valueOf) {
                    }
                    read = this.in.read(this.values, i12, this.valueOf - i12);
                    break;
                } while ((i12 = i12 + read) >= this.valueOf);
                if (i12 >= this.valueOf) {
                    AFKeystoreWrapper();
                    int read2 = this.in.read();
                    this.afDebugLog = read2;
                    this.afErrorLog = 0;
                    if (read2 < 0) {
                        int i13 = this.valueOf;
                        i10 = i13 - (this.values[i13 - 1] & UnsignedBytes.MAX_VALUE);
                    } else {
                        i10 = this.valueOf;
                    }
                    this.afRDLog = i10;
                } else {
                    throw new IllegalStateException("unexpected block size");
                }
            } else {
                throw new IllegalStateException("unexpected block size");
            }
        }
        return this.afRDLog;
    }

    private void AFKeystoreWrapper() {
        long[] jArr = this.AFInAppEventParameterName;
        long[] jArr2 = this.AFInAppEventType;
        short s10 = this.AFKeystoreWrapper;
        long j10 = jArr2[(s10 + 2) % 4];
        int i10 = (s10 + 3) % 4;
        jArr2[i10] = ((jArr[i10] * 2147483085) + j10) / 2147483647L;
        jArr[i10] = ((jArr[s10 % 4] * 2147483085) + j10) % 2147483647L;
        for (int i11 = 0; i11 < this.valueOf; i11++) {
            byte[] bArr = this.values;
            bArr[i11] = (byte) ((int) (((long) bArr[i11]) ^ ((this.AFInAppEventParameterName[this.AFKeystoreWrapper] >> (i11 << 3)) & 255)));
        }
        this.AFKeystoreWrapper = (short) ((this.AFKeystoreWrapper + 1) % 4);
    }

    public final int available() throws IOException {
        AFInAppEventParameterName();
        return this.afRDLog - this.afErrorLog;
    }

    public final boolean markSupported() {
        return false;
    }

    public final int read() throws IOException {
        AFInAppEventParameterName();
        int i10 = this.afErrorLog;
        if (i10 >= this.afRDLog) {
            return -1;
        }
        byte[] bArr = this.values;
        this.afErrorLog = i10 + 1;
        return bArr[i10] & UnsignedBytes.MAX_VALUE;
    }

    public final long skip(long j10) throws IOException {
        long j11 = 0;
        while (j11 < j10 && read() != -1) {
            j11++;
        }
        return j11;
    }

    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = i10 + i11;
        int i13 = i10;
        while (i13 < i12) {
            AFInAppEventParameterName();
            int i14 = this.afErrorLog;
            if (i14 < this.afRDLog) {
                byte[] bArr2 = this.values;
                this.afErrorLog = i14 + 1;
                bArr[i13] = bArr2[i14];
                i13++;
            } else if (i13 == i10) {
                return -1;
            } else {
                return i11 - (i12 - i13);
            }
        }
        return i11;
    }
}
