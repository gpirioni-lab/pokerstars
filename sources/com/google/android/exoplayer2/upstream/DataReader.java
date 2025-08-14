package com.google.android.exoplayer2.upstream;

import java.io.IOException;

@Deprecated
public interface DataReader {
    int read(byte[] bArr, int i10, int i11) throws IOException;
}
